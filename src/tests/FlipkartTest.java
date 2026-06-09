package tests;

import base.Base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.FlipkartPage;
import utils.ExcelUtils;
import utils.ListenerClass;

import org.testng.annotations.*;
import org.testng.annotations.Listeners;
import org.testng.Assert;

import java.time.Duration;


@Listeners(ListenerClass.class)

public class FlipkartTest extends Base {

    @Test(priority = 1)
    public void test1_fullFlow() throws Exception {

        String data = ExcelUtils.getData();

        fp.closePopup();
        fp.searchProduct(data);


        fp.validatePrice();
    }

    @Test(priority = 2, dependsOnMethods = "test1_fullFlow")
    public void test2_filterFlow() {

        fp.moveSlider();
        fp.applyFilters();
        fp.sortByNewest();
        fp.printMobiles();


    }

    @Test(priority = 3, dependsOnMethods = "test2_filterFlow")
    public void test3_finalValidation() {

        Assert.assertTrue(fp.validateFirstMobile());
    }
}