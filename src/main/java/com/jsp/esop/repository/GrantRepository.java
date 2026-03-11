package com.jsp.esop.repository;

import com.jsp.esop.entity.GrantEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;

public interface GrantRepository extends JpaRepository<GrantEntity, BigInteger> {


    @Query(value = "from GrantEntity where planId = :planId ")
    List<GrantEntity> getGrantsByPlanId(BigInteger planId);

    @Query(value = "from GrantEntity  where planId =: planId and  grantStatus =:Gs and allocationStatus =:as")
    List<GrantEntity> getGrantPlanIdGrantStatusAllocationStatus(@Param("planId") BigInteger planId,
                                                                @Param("Gs") String grantStatus,
                                                                @Param("as") String allocationStatus);


    @Transactional
    @Modifying
    @Query(value = " update GrantEntity  set grantStatus =: grantStatus, grantDate =: grantDate  where altKey in : altKeyList")
     void  updateGrantStatusAndGrantDate(@Param("grantStatus") String grantStatus,
                                                    @Param("grantDate") Date grantDate,
                                                    @Param("altKey") List<BigInteger> altKeyList);


    @Transactional
    @Modifying
    @Query(value = "update GrantEntity set isAccepted =: acceptValue, grantDate =: acceptedDate where  altKey in: altKeyList")
    void updateApprovalGrantStatus(@Param("grantStatus") String acceptValue,
                                                @Param("grantDate") Date acceptedDate,
                                                @Param("altKey") List<BigInteger> altKeyList);
    @Transactional
    @Modifying
    @Query(value= "from GrantEntity where grantStatus=: gs and allocationStatus =: as and isAccepted =: isAccepted")
    void  getAllocationStatus(@Param("grantStatus") String gs,
                            @Param("allocationStatus") String as,
                            @Param("isAccepted") String isAccepted);

}