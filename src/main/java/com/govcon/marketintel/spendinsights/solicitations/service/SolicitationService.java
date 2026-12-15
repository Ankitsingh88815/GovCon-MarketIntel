package com.govcon.marketintel.spendinsights.solicitations.service;

import com.govcon.marketintel.spendinsights.solicitations.dto.SolicitationDto;
import com.govcon.marketintel.spendinsights.solicitations.model.Solicitation;
import com.govcon.marketintel.spendinsights.solicitations.repository.SolicitationRepository;
import com.govcon.marketintel.shared.filtering.AccountScopedSearchService;
import com.govcon.marketintel.shared.filtering.FieldRegistry;
import com.govcon.marketintel.shared.account.CurrentAccount;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class SolicitationService extends AccountScopedSearchService<Solicitation, SolicitationDto> {

    /** Allow-list for filtering AND sorting. Nothing outside this list can reach a query. */
    private static final FieldRegistry FIELDS = FieldRegistry.builder()
            // Existing fields
            .string("solicitationNumber")
            .string("title")
            .longValue("topOfficeId")
            .string("topOfficeName")
            .date("postedDate")
            .string("setAside")
            .string("solicitationType")
            .dateTime("responseDueDate")
            .string("naics")
            .string("psc")
            .string("department")

            // Additional API fields
            .string("noticeId")
            .string("subTier")
            .string("fpdsCode")
            .string("office")
            .string("type")
            .string("baseType")
            .string("archiveType")
            .date("archiveDate")
            .string("setAsideCode")
            .date("responseDeadline")
            .string("naicsCode")
            .string("classificationCode")
            .string("popStreetAddress")
            .string("popCity")
            .string("popState")
            .string("popZip")
            .string("popCountry")
            .string("active")
            .string("awardNumber")
            .date("awardDate")
            .decimal("awardAmount")
            .string("awardee")
            .string("primaryContactTitle")
            .string("primaryContactFullName")
            .string("primaryContactEmail")
            .string("primaryContactPhone")
            .string("primaryContactFax")
            .string("secondaryContactTitle")
            .string("secondaryContactFullName")
            .string("secondaryContactEmail")
            .string("secondaryContactPhone")
            .string("secondaryContactFax")
            .string("organizationType")
            .string("state")
            .string("city")
            .string("zipCode")
            .string("countryCode")
            .string("additionalInfoLink")
            .string("link")
            .string("description")
            .longValue("departmentOrgKey")
            .longValue("subtierOrgKey")
            .longValue("officeOrgKey")
            .string("isLatest")
            .string("naicsDescription")
            .string("pscDescription")
            .build();

    private static final List<String> KEYWORD_FIELDS = List.of(
            "title",
            "solicitationNumber",
            "noticeId",
            "department",
            "subTier",
            "office",
            "description",
            "awardNumber",
            "awardee",
            "primaryContactFullName",
            "secondaryContactFullName",
            "naicsCode",
            "naicsDescription",
            "pscDescription"
    );

    public SolicitationService(
            SolicitationRepository repository,
            CurrentAccount currentAccount
    ) {
        super(
                repository,
                currentAccount,
                FIELDS,
                KEYWORD_FIELDS,
                Sort.by(Sort.Order.desc("responseDueDate")),
                "Solicitation",
                SolicitationDto::from
        );
    }

    /** Detail lookup by the record's own unique key (solicitationNumber) rather than the database id. */
    public SolicitationDto getBySolicitationNumber(String solicitationNumber) {
        return getByKey("solicitationNumber", solicitationNumber);
    }
}