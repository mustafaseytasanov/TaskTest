package ru.project.wallets.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;
import ru.project.wallets.dto.OperationType;
import ru.project.wallets.dto.WalletDTO;
import ru.project.wallets.dto.WalletOperationDTO;
import ru.project.wallets.service.impl.WalletServiceImpl;



import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import static org.hamcrest.CoreMatchers.is;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;

/**
 * Class WalletControllerUnitTests.
 * @author Mustafa
 * @version 1.0.
 */
@WebMvcTest(WalletController.class)
@AutoConfigureMockMvc(addFilters = false)
@ExtendWith(MockitoExtension.class)
public class WalletControllerUnitTests {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private WalletServiceImpl walletService;

    @Autowired
    private ObjectMapper objectMapper;

    /**
     * Unit test of controller method.
     */
    @Test
    public void getWalletBalanceTestShouldReturnNull() throws Exception {
        // Precondition
        UUID uuid = UUID.randomUUID();
        given(walletService.getWalletBalance(uuid)).willReturn(null);

        // Action
        ResultActions response = mockMvc.perform(get("/api/v1/wallets/"
                + uuid));

        // Verify
        response.andExpect(status().isNotFound())
                .andDo(print());;
    }

    /**
     * Unit test of controller method.
     */
    @Test
    public void getWalletBalanceTestShouldReturnWalletDTO() throws Exception {
        // Precondition
        UUID uuid = UUID.randomUUID();
        WalletDTO walletDTO = new WalletDTO(uuid, 500);
        given(walletService.getWalletBalance(uuid)).willReturn(walletDTO);

        // Action
        ResultActions response = mockMvc.perform(get("/api/v1/wallets/" + uuid));

        // Verify
        response.andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$.uuid", is(walletDTO.getUuid().toString())))
                .andExpect(jsonPath("$.balance", is(walletDTO.getBalance())));
    }

    /**
     * Unit test of controller method.
     */
    @Test
    public void changeBalanceTestShouldReturnNotFound() throws Exception {
        // Precondition
        UUID uuid = UUID.randomUUID();
        WalletOperationDTO walletOperationDTO = new WalletOperationDTO(
                uuid, OperationType.DEPOSIT, 500
        );
        given(walletService.changeBalance(walletOperationDTO)).willReturn(1);

        // Action
        ResultActions response = mockMvc
                .perform(post("/api/v1/wallet")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(walletOperationDTO)));

        // Verify
        response.andExpect(status().isNotFound())
                .andDo(print());
    }

    /**
     * Unit test of controller method.
     */
    @Test
    public void changeBalanceTestShouldReturnOk() throws Exception {
        // Precondition
        UUID uuid = UUID.randomUUID();
        WalletOperationDTO walletOperationDTO = new WalletOperationDTO(
                uuid, OperationType.DEPOSIT, 500
        );
        given(walletService.changeBalance(walletOperationDTO)).willReturn(2);

        // Action
        ResultActions response = mockMvc
                .perform(post("/api/v1/wallet")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(walletOperationDTO)));

        // Verify
        response.andExpect(status().isOk())
                .andDo(print());
    }

    /**
     * Unit test of controller method.
     */
    @Test
    public void changeBalanceTestShouldReturnBadRequest() throws Exception {
        // Precondition
        UUID uuid = UUID.randomUUID();
        WalletOperationDTO walletOperationDTO = new WalletOperationDTO(
                uuid, OperationType.WITHDRAW, 500
        );
        given(walletService.changeBalance(walletOperationDTO)).willReturn(4);

        // Action
        ResultActions response = mockMvc
                .perform(post("/api/v1/wallet")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(walletOperationDTO)));

        // Verify
        response.andExpect(status().isBadRequest())
                .andDo(print());
    }

}
