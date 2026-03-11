package com.jsp.esop.service;

import com.jsp.esop.dto.AppResponseDTO;
import com.jsp.esop.dto.GrantDTO;
import com.jsp.esop.entity.GrantEntity;
import com.jsp.esop.repository.GrantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class GrantServiceImpl implements  GrantService{

    @Autowired
    private GrantRepository grantRepository;

    @Override
    public AppResponseDTO processUploadGrant(List<GrantDTO> grantDTOList) {
        AppResponseDTO appResponseDTO =null;
        try{
            List<GrantEntity> grantEntityList = grantDTOList.stream()
                    .map(GrantEntity :: new)
                    .collect(Collectors.toList());
            grantEntityList = grantRepository.saveAll(grantEntityList);
            appResponseDTO
                = new AppResponseDTO("200", null, "SUCCESS", grantEntityList);

        } catch (Exception exception) {
        appResponseDTO
                = new AppResponseDTO("500", "ERROR", exception.getMessage(),null);
    }
        return appResponseDTO;
    }


    @Override
    public AppResponseDTO processGetAllRecords() {
        AppResponseDTO appResponseDTO =null;
        try{
            List<GrantEntity> grantEntityList = grantRepository.findAll();

            appResponseDTO
                    = new AppResponseDTO("200", null, "SUCCESS", grantEntityList);


        } catch (Exception exception) {
            appResponseDTO
                    = new AppResponseDTO("500", "ERROR", exception.getMessage(),null);
        }
        return appResponseDTO;
    }


    @Override
    public AppResponseDTO processGetGrantById(BigInteger altkey) {
        AppResponseDTO appResponseDTO =null;
        try{
            Optional<GrantEntity> grantEntityOptional = grantRepository.findById(altkey);

            appResponseDTO
                    = new AppResponseDTO("200", null, "SUCCESS", grantEntityOptional.get());


        } catch (Exception exception) {
            appResponseDTO
                    = new AppResponseDTO("500", "ERROR", exception.getMessage(),null);
        }

        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processGetPlanIdAndGsAndAs(BigInteger planId, String grantStatus, String allocationStatus) {
        AppResponseDTO appResponseDTO =null;
        try{
            List<GrantEntity> grantEntityList = grantRepository.getGrantPlanIdGrantStatusAllocationStatus(planId,grantStatus,allocationStatus);

            appResponseDTO
                    = new AppResponseDTO("200", null, "SUCCESS", grantEntityList);

        } catch (Exception exception) {
            appResponseDTO
                    = new AppResponseDTO("500", "ERROR", exception.getMessage(),null);
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processGetGrantPlanId(BigInteger planId) {
        AppResponseDTO appResponseDTO = null;
        try {
            List<GrantEntity> grantEntityList = grantRepository.getGrantsByPlanId(planId);
            appResponseDTO = new AppResponseDTO("200",null,"SUCCESS",grantEntityList);
        } catch (Exception exception) {
            appResponseDTO = new AppResponseDTO("500","ERROR",exception.getMessage(),null);
        }
        return appResponseDTO;
    }


    @Override
    public AppResponseDTO processupdateValue(List<BigInteger> altKey) {
        AppResponseDTO appResponseDTO =null;
        try{
            grantRepository.updateGrantStatusAndGrantDate("APPROVED", new Date(), altKey);

            appResponseDTO
                    = new AppResponseDTO("200", null, "SUCCESS", null);

        } catch (Exception exception) {
            appResponseDTO
                    = new AppResponseDTO("500", "ERROR", exception.getMessage(),null);
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processUpdateApproval(List<BigInteger> altKey) {
        AppResponseDTO appResponseDTO =null;
        try{
            grantRepository.updateApprovalGrantStatus("YES", new Date(), altKey);

            appResponseDTO
                    = new AppResponseDTO("200", null, "SUCCESS", null);

        } catch (Exception exception) {
            appResponseDTO
                    = new AppResponseDTO("500", "ERROR", exception.getMessage(),null);
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processGetAllocationStatus(List<BigInteger> altkey) {
        AppResponseDTO appResponseDTO =null;
        try {
            grantRepository.getAllocationStatus("APPROVED","PENDING", "YES");

                    appResponseDTO
                            = new AppResponseDTO("200", null, "SUCCESS", null);

        } catch (Exception exception) {
            appResponseDTO
                    = new AppResponseDTO("500", "ERROR", exception.getMessage(),null);
        }
        return appResponseDTO;
    }


}
