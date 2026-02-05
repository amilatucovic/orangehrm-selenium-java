package org.example.tests;

import org.example.pages.CandidatesPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CandidatesTest extends BaseTest {
    private CandidatesPage candidatesPage;

    @BeforeMethod
    public void setUpCandidatesPage() {
        candidatesPage = new CandidatesPage(driver);
        candidatesPage.navigateToCandidates();
    }

    @Test(description = "OHRM-8: Verify search functionality by single filter (Vacancy)")
    public void testSearchByVacancy() {
        String vacancyName = "Senior QA Lead";

        candidatesPage.searchByVacancy(vacancyName);

        Assert.assertTrue(candidatesPage.getRecordsCount() > 0,
                "Expected at least 1 record for vacancy: " + vacancyName);


        candidatesPage.verifyAllRowsMatchVacancy(vacancyName);
    }

    @Test(description = "OHRM-25: Verify search with non-matching criteria returns zero results")
    public void testSearchWithNoResults() {
        String vacancyName = "test";

        candidatesPage.searchByVacancy(vacancyName);

        Assert.assertTrue(candidatesPage.isNoRecordsMessageDisplayed(),
                "No records message should be displayed");

        Assert.assertTrue(candidatesPage.isToastContaining("No Records Found"),
                "Toast should contain 'No Records Found'");
    }
}
