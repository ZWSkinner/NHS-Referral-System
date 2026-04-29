import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;
import javax.imageio.*;
import javax.swing.border.LineBorder;
import javax.swing.JTextField;
import java.io.*;
import java.time.LocalDate.*;

import java.util.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;

public class GUI
{
    // image path declaration and assignment
    
    //Paths
    //#"PathToPicture"
    //#"PathToPicture"
    //#"PathToPicture"
    String nhsLogoPath = "PathToPicture";
    
    //JFrame declarations
    JFrame loginWindow = new JFrame();

    JFrame staffWindow = new JFrame();
    JFrame adminWindow = new JFrame();

    JFrame addingPatientWindow = new JFrame();
    JFrame addingReferralWindow = new JFrame();
    JFrame addingReferrerWindow = new JFrame();
    JFrame addingStaffWindow = new JFrame();
    JFrame addingTestWindow = new JFrame();
    JFrame addingHospitalWindow = new JFrame();

    JFrame updatingPatientWindow = new JFrame();

    //log out buttons
    JButton btnAdminMenuLO = new JButton();
    JButton btnStaffMenuLO = new JButton();

    //Class object declarations
    Patient patient = new Patient();
    PatientList PatientList = new PatientList();

    Referrer referrer = new Referrer();
    ReferrerList ReferrerList = new ReferrerList();

    Referral referral = new Referral();
    ReferralList referralList = new ReferralList();

    Staff staff = new Staff();
    StaffList StaffList = new StaffList();

    Test test = new Test();
    TestList TestList = new TestList();

    Hospital hospital = new Hospital();
    HospitalList HospitalList = new HospitalList();

    Validation val = new Validation();

    IDGenerator idg = new IDGenerator();

    Encryption e = new Encryption();

    JTabbedPane theTabs = new JTabbedPane();

    CardLayout cardLayout = new CardLayout();

    //Colours
    Color nhsGrey = new Color(240, 244, 245);
    Color hoverGrey = new Color(117,117,117);
    Color nhsBlue = new Color(0, 100, 183);
    Color hoverGreen = new Color(0, 102, 47);
    Color standardGreen = new Color(0, 127, 59);
    Color hoverPurple = new Color(124, 40, 85);
    Color standardBlue = new Color(0, 94, 184);
    //Font
    Font forgotPFont = new Font("SansSerif",Font.PLAIN, 10);
    Font WelcomeFont = new Font("Segoe UI",Font.PLAIN, 80);

    //JPanel Declarations
    JPanel cardPanel = new JPanel(cardLayout);

    JPanel loginPanel = new JPanel(null);

    JPanel staffMenuPanel = new JPanel(null);
    JPanel staffPatientPanel = new JPanel(null);
    JPanel staffReferralPanel = new JPanel(null);
    JPanel staffReferrerPanel = new JPanel(null);

    JPanel adminMenuPanel = new JPanel(null);
    JPanel adminMenuBannerPanel = new JPanel(null);

    JPanel adminPatientPanel = new JPanel(null);
    JPanel adminPatientBannerPanel = new JPanel(null);
    JPanel adminReferralPanel = new JPanel(null);
    JPanel adminReferralBannerPanel = new JPanel(null);
    JPanel adminReferrerPanel = new JPanel(null);
    JPanel adminReferrerBannerPanel = new JPanel(null);
    JPanel adminTestPanel = new JPanel(null);
    JPanel adminTestBannerPanel = new JPanel(null);
    JPanel adminStaffPanel = new JPanel(null);
    JPanel adminStaffBannerPanel = new JPanel(null);
    JPanel adminHospitalPanel = new JPanel(null);
    JPanel adminHospitalBannerPanel = new JPanel(null);

    JPanel addingPatientPanel = new JPanel(null);
    JPanel addingReferralPanel = new JPanel(null);
    JPanel addingReferrerPanel = new JPanel(null);
    JPanel addingStaffPanel = new JPanel(null);
    JPanel addingTestPanel = new JPanel(null);
    JPanel addingHospitalPanel = new JPanel(null);

    JPanel updatingPatientPanel = new JPanel(null);

    //log out button
    JButton btnAdminMenuLogOut = new JButton();
    JButton btnAdminPatientLogOut = new JButton();
    JButton btnAdminReferralLogOut = new JButton();
    JButton btnAdminReferrerLogOut = new JButton();
    JButton btnAdminStaffLogOut = new JButton();
    JButton btnStaffMenuLogOut = new JButton();
    JButton btnStaffPatientLogOut = new JButton();
    JButton btnStaffReferralLogOut = new JButton();
    JButton btnStaffReferrerLogOut = new JButton();

    /**
     * constructor for card panel and Listener
     */
    public GUI()
    {
        
        // card panel declarations
        cardPanel.add(loginPanel, "LoginPanel");

        cardPanel.add(staffMenuPanel, "StaffMenuPanel");
        cardPanel.add(staffPatientPanel, "StaffPatientPanel");
        cardPanel.add(staffReferralPanel, "StaffReferralPanel");
        cardPanel.add(staffReferrerPanel, "staffReferrerPanel");

        cardPanel.add(adminMenuPanel, "adminMenuPanel");

        cardPanel.add(adminPatientPanel, "adminPatientPanel");
        cardPanel.add(adminReferralPanel, "adminReferralPanel");
        cardPanel.add(adminReferrerPanel, "adminReferrerPanel");
        cardPanel.add(adminTestPanel, "adminTestPanel");
        cardPanel.add(adminStaffPanel, "adminStaffPanel");
        cardPanel.add(adminHospitalPanel, "adminHospitalPanel");
        
        
        //action listener Declarations
        
        //login screen buttons
        btnLogin.addActionListener(e->btnLoginAction_Click());
        btnForgotPword.addActionListener(e->btnForgotPword_Click());
        
        //menu buttons
        btnAdminPatient.addActionListener(e->{cardLayout.show(cardPanel, "adminPatientPanel");
                                              adminPatientScreenComponents();
                                              });
        btnAdminReferrals.addActionListener(e->{cardLayout.show(cardPanel, "adminReferralPanel");
                                                adminReferralScreenComponents();
                                                });
        btnAdminReferrers.addActionListener(e->{cardLayout.show(cardPanel, "adminReferrerPanel");
                                                adminReferrerScreenComponents();
                                                });
        btnAdminStaff.addActionListener(e->{cardLayout.show(cardPanel, "adminStaffPanel");
                                            adminStaffScreenComponents();
                                            });
        btnAdminTest.addActionListener(e->{cardLayout.show(cardPanel, "adminTestPanel");
                                           adminTestScreenComponents();
                                           });                                        
        btnAdminHospital.addActionListener(e->{cardLayout.show(cardPanel, "adminHospitalPanel");
                                               adminHospitalScreenComponents();
                                               });                                        
        btnAdminMenuLO.addActionListener(e->logOut());
        
        // Patient screen buttons                                        
        btnAdminResetTable.addActionListener(e->adminPatientResetTable_Click());
        btnAdminSearchPatient.addActionListener(e->adminPatientSearchTable_Click());
        btnAdminSortPatient.addActionListener(e->adminPatientSortTable_Click());
        btnAdminAddPatient.addActionListener(e->{
                    addPatientButtonPressed = true;
                    addingPatientFrame();
            });
        btnAdminUpdatePatient.addActionListener(e->{
                    addPatientButtonPressed = false;
                    addingPatientFrame();
            });
        btnAdminDeletePatient.addActionListener(e->adminPatientDeletePatient_Click());
        btnAddPatientItems.addActionListener(e->addingPatientValues_Click());
        btnUpdatePatientItems.addActionListener(e->updatingPatientValues_Click());
        btnBackAP.addActionListener(e->{cardLayout.show(cardPanel, "adminMenuPanel");
                    adminMenuComponents();
            });
        
        // referral screen buttons
        btnAdminReferralResetTable.addActionListener(e->adminReferralResetTable_Click());
        btnAdminSearchReferral.addActionListener(e->adminReferralSearchTable_Click());
        btnAdminSortReferral.addActionListener(e->adminReferralSortTable_Click());
        btnAdminAddReferral.addActionListener(e->{ addReferralButtonPressed = true;
                    addingReferralFrame();
            });
        btnAdminUpdateReferral.addActionListener(e->{ addReferralButtonPressed = false;
                    addingReferralFrame();
            });
        btnAdminDeleteReferral.addActionListener(e->adminReferralDeletePatient_Click());
        btnAddReferralItems.addActionListener(e->addingReferralValues());
        btnUpdateReferralItems.addActionListener(e->updatingReferralValues());
        btnBackARl.addActionListener(e->cardLayout.show(cardPanel, "adminMenuPanel"));
        
        // referrer screen buttons
        btnAdminReferrerResetTable.addActionListener(e->adminReferrerResetTable_Click());
        btnAdminSearchReferrer.addActionListener(e->adminReferrerSearchTable_Click());
        btnAdminSortReferrer.addActionListener(e->adminReferrerSortTable_Click());
        btnAdminAddReferrer.addActionListener(e->{ addReferrerButtonPressed = true;
                    addingReferrersFrame();
            });
        btnAdminUpdateReferrer.addActionListener(e->{ addReferrerButtonPressed = false;
                    addingReferrersFrame();
            });
        btnAdminDeleteReferrer.addActionListener(e->adminReferrerDelete_Click());
        btnAddReferrerItems.addActionListener(e->addingReferrerValues());
        btnUpdateReferrerItems.addActionListener(e->updateReferrerValues());
        btnBackARr.addActionListener(e->cardLayout.show(cardPanel, "adminMenuPanel"));
        
        //staff screen button
        btnAdminStaffResetTable.addActionListener(e->adminStaffResetTable_Click());
        btnAdminStaffSearchStaff.addActionListener(e->adminStaffSearchTable_Click());
        btnAdminStaffSortStaff.addActionListener(e->adminStaffSortTable_Click());
        btnAdminStaffAddStaff.addActionListener(e->{addStaffButtonPressed = true;
                                                    addingStaffWindow();
                                                   });
        btnAdminStaffUpdateStaff.addActionListener(e->{ addStaffButtonPressed = false;
                    addingStaffWindow();
            });
        btnAdminStaffDeleteStaff.addActionListener(e->adminStaffDeleteStaff_Click());
        btnAddStaffItems.addActionListener(e->addingStaffValues());
        btnUpdateStaffItems.addActionListener(e->updatingStaffValues());
        btnBackAS.addActionListener(e->cardLayout.show(cardPanel,"adminMenuPanel"));
        
        // hospital screen buttons
        btnAdminHospitalResetTable.addActionListener(e->adminHospitalResetTable_Click());
        btnAdminHospitalSearchHospital.addActionListener(e->btnHospitalSearchTable_Click());
        btnAdminHospitalSortHospital.addActionListener(e->btnHospitalSortTable_Click());
        btnAdminHospitalAddHospital.addActionListener(e->addingHospitalFrame());
        btnAdminHospitalDeleteHospital.addActionListener(e->adminHospitalDeleteHospital_Click());
        btnAddHospitalItems.addActionListener(e->addingHospitalValues());
        btnBackAH.addActionListener(e->cardLayout.show(cardPanel, "adminMenuPanel"));
        
        //test screen buttons
        btnAdminTestResetTable.addActionListener(e->adminTestResetTable_Click());
        btnAdminTestSearchTest.addActionListener(e->btnTestSearchTable_Click());
        btnAdminTestSortTest.addActionListener(e->btnTestSortTable_Click());
        btnAdminTestAddTest.addActionListener(e->{ addTestButtonPressed = true;
                    addingTestFrame();
            });
        btnAdminTestUpdateTest.addActionListener(e->{ addTestButtonPressed = false;
                    addingTestFrame();
            });
        btnAdminTestDeleteTest.addActionListener(e->adminTestDeleteTest_Click());
        btnAddTestItems.addActionListener(e->addingTestValues());
        btnUpdateTestItems.addActionListener(e->updatingTestValues());
        btnBackAT.addActionListener(e->cardLayout.show(cardPanel, "adminMenuPanel"));
    }
    //Notification area and Panels declaration
    JPanel adminMenuNotificationPanel = new JPanel(null);
    JLabel lblAdminMenuNotificationArea = new JLabel();
    JPanel adminPatientNotificationPanel = new JPanel(null);
    JLabel lblAdminPatientNotificationArea = new JLabel();
    JPanel adminReferralNotificationPanel = new JPanel(null);
    JLabel lblAdminReferralNotificationArea = new JLabel();
    JPanel adminReferrerNotificationPanel = new JPanel(null);
    JLabel lblAdminReferrerNotificationArea = new JLabel();
    JPanel adminTestNotificationPanel = new JPanel(null);
    JLabel lblAdminTestNotificationArea = new JLabel();
    JPanel adminStaffNotificationPanel = new JPanel(null);
    JLabel lblAdminStaffNotificationArea = new JLabel();
    JPanel adminHospitalNotificationPanel = new JPanel(null);
    JLabel lblAdminHospitalNotificationArea = new JLabel();

    String currentNotification = "";

    //NHS logo icons
    JLabel lblLoginLogo = new JLabel();
    JLabel lblAdminMenuLogo = new JLabel();
    JLabel lblPatientLogo = new JLabel();
    JLabel lblReferralLogo = new JLabel();
    JLabel lblReferrerLogo = new JLabel();
    JLabel lblStaffLogo = new JLabel();
    JLabel lblHospitalLogo = new JLabel();
    JLabel lblTestLogo = new JLabel();
    
    //Login components
    JButton btnLogin = new JButton();    
    JTextField tfUsernameInput = new JTextField();
    JPasswordField tfPasswordInput = new JPasswordField();
    JLabel lblUsername = new JLabel();
    JLabel lblPassword = new JLabel();
    JLabel lblLogin = new JLabel();
    JLabel lblBanner = new JLabel();

    JButton btnForgotPword = new JButton();
    String loggedInUserID = "";
    boolean loggedInUserIsAdmin = false;
    
    //Staff menu buttons
    JLabel lblStaffWelcome = new JLabel();
    JButton btnStaffPatient = new JButton();
    JButton btnStaffReferral = new JButton();
    JButton btnStaffReferrer = new JButton();

    //Staff patient screen
    JLabel lblStaffPatient = new JLabel();
    JButton btnStaffResetTable = new JButton();
    JButton btnStaffSearchPatient = new JButton();
    JButton btnStaffSortPatient = new JButton();
    JButton btnBackSP = new JButton();

    //Staff Referral screen
    JLabel lblStaffReferral = new JLabel();
    JButton btnStaffReferralResetTable = new JButton();
    JButton btnStaffSearchReferral = new JButton();
    JButton btnStaffSortReferral = new JButton();
    JButton btnStaffAddReferral = new JButton();
    JButton btnBackSRl = new JButton();

    //Staff Referrer screen
    JLabel lblStaffReferrer = new JLabel();
    JButton btnStaffReferrerResetTable = new JButton();
    JButton btnStaffReferrerSearchTable = new JButton();
    JButton btnStaffReferrerSortTable = new JButton();
    JButton btnBackSRr = new JButton();

    //Admin menu panel
    JLabel lblAdminLabel = new JLabel();
    JLabel lblStaffLabel = new JLabel();

    JLabel lblAdminWelcome = new JLabel();
    JButton btnAdminPatient = new JButton();
    JButton btnAdminReferrals = new JButton();
    JButton btnAdminReferrers = new JButton();
    JButton btnAdminTests = new JButton();
    JButton btnAdminStaff = new JButton();
    JButton btnAdminTest = new JButton();
    JButton btnAdminHospital = new JButton();

    //#Admin Patient Screen
    JLabel lblAdminPatientLabel = new JLabel();
    JLabel lblStaffPatientLabel = new JLabel();
    JLabel lblAdminPatient = new JLabel();
    JButton btnAdminResetTable = new JButton();
    JButton btnAdminSearchPatient = new JButton();
    JButton btnAdminSortPatient = new JButton();
    JButton btnAdminAddPatient = new JButton();
    JButton btnAdminUpdatePatient = new JButton();
    JButton btnAdminDeletePatient = new JButton();
    JButton btnBackAP = new JButton();

    JRadioButton rbPatientSortAscending = new JRadioButton("Ascending");
    JRadioButton rbPatientSortDescending = new JRadioButton("Descending");
    ButtonGroup sortPatientMethodGroup = new ButtonGroup();
    
    
    String[] sortArray = {"Surname","Date of Birth"};
    JComboBox cbxSortParameter = new JComboBox <String> (sortArray);
    
    JLabel lblPatientsWithActiveReferrals = new JLabel();
    JTextField tfNumberOfPatientsWithActiveReferrals = new JTextField();

    JLabel lblPatientSearchStatus = new JLabel();
    
    boolean adminPatientSortSurnameDoubleClick = false;
    boolean adminPatientSortDOBDoubleClick = false;

    //Admin Referral Screen
    JLabel lblAdminReferralLabel = new JLabel();
    JLabel lblStaffReferralLabel = new JLabel();
    JLabel lblAdminReferral = new JLabel();
    JButton btnAdminReferralResetTable = new JButton();
    JButton btnAdminSearchReferral = new JButton();
    JButton btnAdminSortReferral = new JButton();
    JButton btnAdminAddReferral = new JButton();
    JButton btnAdminUpdateReferral = new JButton();
    JButton btnAdminDeleteReferral = new JButton();
    JButton btnBackARl = new JButton();

    JLabel lblNumberOfIncompleteReferrals = new JLabel();
    JTextField tfIncompleteReferrals = new JTextField();
    JLabel lblOldestReferral = new JLabel();
    JTextField tfOldestReferral = new JTextField();
    JLabel lblUrgent3Referrals = new JLabel();
    JTextField tfUrgentReferralID1 = new JTextField();
    JTextField tfUrgentReferralID2 = new JTextField();
    JTextField tfUrgentReferralID3 = new JTextField();
    
    JLabel lblReferralSearchStatus = new JLabel();
    
    String[] sortReferralArray = {"NHS ID","Date"};
    JComboBox cbxSortReferralsParameter = new JComboBox <String> (sortReferralArray);
    
    boolean adminReferralSortSurnameDoubleClick = false;
    boolean adminReferralSortDateDoubleClick = false;

    JRadioButton rbReferralSortAscending = new JRadioButton("Ascending");
    JRadioButton rbReferralSortDescending = new JRadioButton("Descending");
    ButtonGroup sortReferralMethodGroup = new ButtonGroup();
    
    //Admin Referrer Screen
    JLabel lblAdminReferrerLabel = new JLabel();
    JLabel lblStaffReferrerLabel = new JLabel();
    JLabel lblAdminReferrer = new JLabel();
    JButton btnAdminReferrerResetTable = new JButton();
    JButton btnAdminSearchReferrer = new JButton();
    JButton btnAdminSortReferrer = new JButton();
    JButton btnAdminAddReferrer = new JButton();
    JButton btnAdminUpdateReferrer = new JButton();
    JButton btnAdminDeleteReferrer = new JButton();
    JButton btnBackARr = new JButton();

    JLabel lblReferrerSearchStatus = new JLabel();
    
    boolean referrerSortDoubleClick = false;

    // Admin Staff Screen
    JLabel lblAdminStaffLabel = new JLabel();
    JLabel lblStaffStaffLabel = new JLabel();
    JLabel lblAdminStaff = new JLabel();
    JButton btnAdminStaffResetTable = new JButton();
    JButton btnAdminStaffAddStaff = new JButton();
    JButton btnAdminStaffSearchStaff = new JButton();
    JButton btnAdminStaffSortStaff = new JButton();
    JButton btnAdminStaffUpdateStaff = new JButton();
    JButton btnAdminStaffDeleteStaff = new JButton();
    JButton btnBackAS = new JButton();

    String[] sortStaffArray = {"Staff ID","Surname","Date"};
    JComboBox cbxSortStaffParameter = new JComboBox <String> (sortStaffArray);
    
    JRadioButton rbStaffSortAscending = new JRadioButton("Ascending");
    JRadioButton rbStaffSortDescending = new JRadioButton("Descending");
    ButtonGroup sortStaffMethodGroup = new ButtonGroup();
        
    boolean passwordReset = false;
    
    JLabel lblStaffSearchStatus = new JLabel();
    boolean staffSortDoubleClick = false;

    JLabel lblTotalNoStaff = new JLabel();
    JTextField tfTotalNoStaff = new JTextField();

    // Admin Hospital Screen
    JLabel lblAdminHospitalLabel = new JLabel();
    JLabel lblStaffHospitalLabel = new JLabel();
    JLabel lblAdminHospital = new JLabel();
    JButton btnAdminHospitalResetTable = new JButton();
    JButton btnAdminHospitalSearchHospital = new JButton();
    JButton btnAdminHospitalSortHospital = new JButton();
    JButton btnAdminHospitalAddHospital = new JButton();
    JButton btnAdminHospitalDeleteHospital = new JButton();
    JButton btnAdminHospitalUpdateHospital = new JButton();
    JButton btnBackAH = new JButton();

    JLabel lblHospitalSearchStatus = new JLabel();
    boolean hospitalSortDoubleClick = false;

    
    
    //admin test Screen
    JLabel lblAdminTestLabel = new JLabel();
    JLabel lblAdminTest = new JLabel();
    JButton btnAdminTestResetTable = new JButton();
    JButton btnAdminTestSearchTest = new JButton();
    JButton btnAdminTestSortTest = new JButton();
    JButton btnAdminTestAddTest = new JButton();
    JButton btnAdminTestDeleteTest = new JButton();
    JButton btnAdminTestUpdateTest = new JButton();
    JButton btnBackAT = new JButton();

    JLabel lblTestSearchStatus = new JLabel();
    boolean testSortDoubleClick = false;

    JButton btnLogout = new JButton();
    
    JRadioButton rbTestSortAscending = new JRadioButton("Ascending");
    JRadioButton rbTestSortDescending = new JRadioButton("Descending");
    ButtonGroup sortTestMethodGroup = new ButtonGroup();
    
    
    String[] sortTestArray = {"Test ID","Name"};
    JComboBox cbxSortTestParameter = new JComboBox <String> (sortArray);
    
    //addingPatientWindow
    JButton btnAddPatientItems = new JButton();
    JButton btnUpdatePatientItems = new JButton();

    boolean addPatientButtonPressed = false;

    //DatePicker chooseDate = new DatePicker(); 

    JLabel lblNhsID = new JLabel();
    JLabel lblPatientForename = new JLabel();
    JLabel lblPatientSurname = new JLabel();
    JLabel lblPatientDOB = new JLabel();
    JLabel lblPatientTitle = new JLabel();
    JLabel lblPatientHospitalReferredFrom = new JLabel();
    JLabel lblPatientTest = new JLabel();
    JLabel lblPatientError = new JLabel();

    JTextField tfNhsIDInput = new JTextField();
    JTextField tfPatientForenameInput = new JTextField();
    JTextField tfPatientSurnameInput = new JTextField();
    JTextField tfPatientDOBInput = new JTextField();
    JTextField tfPatientTitleInput = new JTextField();
    JTextField tfPatientHospitalReferredFromInput = new JTextField();
    JTextField tfPatientTestInput = new JTextField();

    String[] hospitalsArray = new String[] {"Please Select","Internal", "Arrowe Park", "Beardwood",
            "Beaumont", "Blackpool Victoria", "BMI Alexandra", "Chorley",
            "Countess of chester", "Fairfield", "Furness", "Lancaster", "Leigh",
            "Leighton", "Macclesfield", "Morecombe", "Oakloands",  "Rochdale",
            "RAEI", "Royal Blackburn", "Royal Bolton", "Royal Liverpool","Royal Oldham",
            "Stepping Hill", "Tameside", "Wythenshaw", "Other"};
    JComboBox<String> cbxHospital = new JComboBox<String> (hospitalsArray);

    JLabel lblPatientOtherTxtInput = new JLabel();

    int selectedPatientUpdateRow;

    //addingReferralWindow
    JButton btnAddReferralItems = new JButton();
    JButton btnUpdateReferralItems = new JButton();

    boolean addReferralButtonPressed = false;

    JLabel lblReferralID = new JLabel();
    JLabel lblReferralNhsID = new JLabel();
    JLabel lblReferralReferrerID = new JLabel();
    JLabel lblReferralDate = new JLabel();
    JLabel lblReferralRAG = new JLabel();
    JLabel lblReferralDone = new JLabel();
    JLabel lblReferralError = new JLabel();

    JTextField tfReferralIDInput = new JTextField();
    JTextField tfReferralNhsIDInput = new JTextField();
    JTextField tfReferralReferrerIDInput = new JTextField();
    JTextField tfReferralDateInput = new JTextField();
    JTextField tfReferralDoneInput = new JTextField();

    String[] RAGArray = new String[] {"Please Select","RED", "AMBER", "GREEN"};
    JComboBox<String> cbxReferralRAG= new JComboBox<String> (RAGArray);

    ButtonGroup ReferralCompletionGroup = new ButtonGroup();
    JCheckBox cbReferralComplete = new JCheckBox();
    JCheckBox cbReferralIncomplete = new JCheckBox();

    int selectedReferralUpdateRow;

    //addingReferrerWindow
    JButton btnAddReferrerItems = new JButton();
    JButton btnUpdateReferrerItems = new JButton();

    boolean addReferrerButtonPressed = false;

    JLabel lblReferrerID = new JLabel();
    JLabel lblReferrerForename = new JLabel();
    JLabel lblReferrerSurname = new JLabel();
    JLabel lblReferrerRole = new JLabel();
    JLabel lblReferrerTitle = new JLabel();
    JLabel lblReferrerHospital = new JLabel();
    JLabel lblReferrerDepartment = new JLabel();
    JLabel lblReferrerError = new JLabel();

    JTextField tfReferrerIDInput = new JTextField();
    JTextField tfReferrerForenameInput = new JTextField();
    JTextField tfReferrerSurnameInput = new JTextField();
    JTextField tfReferrerRoleInput = new JTextField();
    JTextField tfReferrerTitleInput = new JTextField();
    JTextField tfReferrerHospitalInput = new JTextField();
    JTextField tfReferrerDepartmentInput = new JTextField();

    int selectedReferrerUpdateRow;

    //addingStaffWindow
    JButton btnAddStaffItems = new JButton();
    JButton btnUpdateStaffItems = new JButton();

    int selectedStaffUpdateRow;
    boolean addStaffButtonPressed = false;

    JLabel lblStaffID = new JLabel();
    JLabel lblStaffForename = new JLabel();
    JLabel lblStaffSurname = new JLabel();
    JLabel lblStaffDOB = new JLabel();
    JLabel lblStaffEmail = new JLabel();
    JLabel lblStaffAddress = new JLabel();
    JLabel lblStaffRole = new JLabel();
    JLabel lblStaffTitle = new JLabel();
    JLabel lblStaffPhoneNumber = new JLabel();
    JLabel lblStaffPassword = new JLabel();
    JLabel lblStaffAdmin = new JLabel();
    JLabel lblStaffError = new JLabel();

    JTextField tfStaffIDInput = new JTextField();
    JTextField tfStaffForenameInput = new JTextField();
    JTextField tfStaffSurnameInput = new JTextField();
    JTextField tfStaffDOBInput = new JTextField();
    JTextField tfStaffEmailInput = new JTextField();
    JTextField tfStaffAddressInput = new JTextField();
    JTextField tfStaffRoleInput = new JTextField();
    JTextField tfStaffTitleInput = new JTextField();
    JTextField tfStaffPhoneNumberInput = new JTextField();
    JTextField tfStaffPasswordInput = new JTextField();

    ButtonGroup staffAdminStatus = new ButtonGroup();
    JRadioButton rbAdminTrue = new JRadioButton("Admin");
    JRadioButton rbAdminFalse = new JRadioButton("Standard");

    // staffAdminStatus.add(rbTrue);
    // staffAdminStatus.add(rbFalse);

    boolean staffIsAdmin = false;

    //addingTest
    JButton btnAddTestItems = new JButton();
    JButton btnUpdateTestItems = new JButton();

    int selectedTestUpdateRow;
    boolean addTestButtonPressed = false;

    JLabel lblTestID = new JLabel();
    JLabel lblTestName = new JLabel();
    JLabel lblTestRoom = new JLabel();
    JLabel lblTypeOfTest = new JLabel();
    JLabel lblTestError = new JLabel();

    JTextField tfTestIDInput = new JTextField();
    JTextField tfTestNameInput = new JTextField();
    JTextField tfTestRoomInput = new JTextField();
    JTextField tfTypeOfTestInput = new JTextField();

    //adding hospital
    JButton btnAddHospitalItems = new JButton();
    JButton btnUpdateHospitalItems = new JButton();

    boolean addHospitalButtonPressed = false;

    JLabel lblHospitalID = new JLabel();
    JLabel lblHospitalName = new JLabel();
    JLabel lblHospitalAddress = new JLabel();
    JLabel lblHospitalPhoneNumber = new JLabel();
    JLabel lblHospitalError = new JLabel();

    JTextField tfHospitalIDInput = new JTextField();
    JTextField tfHospitalNameInput = new JTextField();
    JTextField tfHospitalAddressInput = new JTextField();
    JTextField tfHospitalPhoneNumberInput = new JTextField();

    // creates objects of other classes allowing methods inside them to be called

    Validation v = new Validation();

    //Model Declarations
    String[] staffPatientHeadings = {"NHSID","Forename","Surname","Date of Birth","Title","Hospital Referred From","Test"};
    DefaultTableModel staffPatientModel = new DefaultTableModel(staffPatientHeadings, 0);
    JTable staffPatientDemoTable = new JTable(staffPatientModel);
    JScrollPane staffPatientDemoTableScroll = new JScrollPane(staffPatientDemoTable);

    String[] staffReferralHeadings = {"ReferralID","NHSID","ReferrerID","Date of Referral","RAG"};
    DefaultTableModel staffReferralModel = new DefaultTableModel(staffReferralHeadings, 0);
    JTable staffReferralDemoTable = new JTable(staffReferralModel);
    JScrollPane staffReferralDemoTableScroll = new JScrollPane(staffReferralDemoTable);

    String[] staffReferrerHeadings = {"ReferrerID","Forename","Surname","Role","Title","Hospital","Department"};
    DefaultTableModel staffReferrerModel = new DefaultTableModel(staffReferrerHeadings, 0);
    JTable staffReferrerDemoTable = new JTable(staffReferrerModel);
    JScrollPane staffReferrerDemoTableScroll = new JScrollPane(staffReferrerDemoTable);

    DefaultListModel<String> listModel = new DefaultListModel<>();
    JList<String> listAll= new JList<>(listModel);

    String[] adminPatientHeadings = {"NHSID","Forename","Surname","Date of Birth","Title","Hospital Referred From","Test"};
    DefaultTableModel adminPatientModel = new DefaultTableModel(adminPatientHeadings, 0);
    JTable adminPatientDemoTable = new JTable(adminPatientModel);
    JScrollPane adminPatientDemoTableScroll = new JScrollPane(adminPatientDemoTable);

    String[] adminReferralHeadings = {"ReferralID","NHSID","ReferrerID","Date of Referral","RAG","Done?"};
    DefaultTableModel adminReferralModel = new DefaultTableModel(adminReferralHeadings, 0);
    JTable adminReferralDemoTable = new JTable(adminReferralModel);
    JScrollPane adminReferralDemoTableScroll = new JScrollPane(adminReferralDemoTable);

    String[] adminReferrerHeadings = {"ReferrerID","Forename","Surname","Role","Title","Hospital","Department"};
    DefaultTableModel adminReferrerModel = new DefaultTableModel(adminReferrerHeadings, 0);
    JTable adminReferrerDemoTable = new JTable(adminReferrerModel);
    JScrollPane adminReferrerDemoTableScroll = new JScrollPane(adminReferrerDemoTable);

    String[] adminStaffHeadings = {"StaffID","Forename","Surname","Date of Birth","Email","Address","Role","Title","Phone number","Admin"};
    DefaultTableModel adminStaffModel = new DefaultTableModel(adminStaffHeadings, 0);
    JTable adminStaffDemoTable = new JTable(adminStaffModel);
    JScrollPane adminStaffDemoTableScroll = new JScrollPane(adminStaffDemoTable);

    String[] adminTestHeadings = {"TestID","Name","Room","Type of test"};
    DefaultTableModel adminTestModel = new DefaultTableModel(adminTestHeadings, 0);
    JTable adminTestDemoTable = new JTable(adminTestModel);
    JScrollPane adminTestDemoTableScroll = new JScrollPane(adminTestDemoTable);

    String[] adminHospitalHeadings = {"HospitalID","Name","Address","Phone Number"};
    DefaultTableModel adminHospitalModel = new DefaultTableModel(adminHospitalHeadings, 0);
    JTable adminHospitalDemoTable = new JTable(adminHospitalModel);
    JScrollPane adminHospitalDemoTableScroll = new JScrollPane(adminHospitalDemoTable);

    /**
     * defines login frame and calls the components
     */
    public void loginFrame()
    {
        cardLayout.show(cardPanel, "LoginPanel");

        //////////////////////////////////////////sets characteristics of window
        loginWindow.setLayout(new GridLayout(1,1));
        loginWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginWindow.setSize(500,600);
        loginWindow.setLocation(700,200);

        loginComponents(); // calls method to set components 

        loginWindow.add(cardPanel); // adds panel to window
        loginWindow.setLocationRelativeTo(null);
        loginWindow.setVisible(true); // makes window visible
    }

    /**
     * defines the components for login page
     */
    public void loginComponents()
    {       
        loginPanel.removeAll();
        
        //lblLogo properties
        lblLoginLogo.setIcon( new ImageIcon(nhsLogoPath) );
        ImageIcon largeLogo = new ImageIcon(nhsLogoPath);
        Image largeLogoImg = largeLogo.getImage();
        Image smallLogoImg = largeLogoImg.getScaledInstance(250,100,0);
        ImageIcon smallLogo = new ImageIcon(smallLogoImg);
        lblLoginLogo.setIcon(smallLogo);
        lblLoginLogo.setLocation(0,0);
        lblLoginLogo.setSize(250,100);
        lblLoginLogo.setOpaque(true);
        lblLoginLogo.setBackground(nhsBlue);
        loginPanel.add(lblLoginLogo);

        //lblBanner properties
        lblBanner.setSize(500,100);
        lblBanner.setLocation(0,0);
        lblBanner.setOpaque(true);
        lblBanner.setBackground(nhsBlue);
        loginPanel.add(lblBanner);

        //lblLogin properties
        lblLogin.setBorder(new LineBorder(Color.BLACK, 1));
        lblLogin.setLocation(200,120);
        lblLogin.setSize(100,50);
        lblLogin.setOpaque(true);
        lblLogin.setText("         LOGIN");
        lblLogin.setBackground(nhsGrey);
        loginPanel.add(lblLogin);

        //lblUsername properties
        lblUsername.setLocation(50,210);
        lblUsername.setSize(100,50);
        lblUsername.setOpaque(true);
        lblUsername.setText("Username:");
        lblUsername.setBackground(nhsGrey);
        loginPanel.add(lblUsername);

        //tfUsernameInput properties
        tfUsernameInput.setLocation(150,225);
        tfUsernameInput.setSize(200,25);
        loginPanel.add(tfUsernameInput);

        //lblPassword properties
        lblPassword.setLocation(50,275);
        lblPassword.setSize(100,50);
        lblPassword.setOpaque(true);
        lblPassword.setText("Password:");
        lblPassword.setBackground(nhsGrey);
        loginPanel.add(lblPassword);

        //tfPassword properties
        tfPasswordInput.setLocation(150,290);
        tfPasswordInput.setSize(200,25);
        loginPanel.add(tfPasswordInput);

        //btnLogin properties
        btnLogin.setLocation(195,380);
        btnLogin.setSize(100,50);
        btnLogin.setBackground(standardGreen);
        btnLogin.addMouseListener(new MouseAdapter()     // changes colour of button based on if its being highlighted
            {
                public void mouseEntered(MouseEvent e)
                {
                    btnLogin.setBackground(hoverGreen);
                }

                public void mouseExited(MouseEvent e)
                {
                    btnLogin.setBackground(standardGreen);
                }
            }
        );
        btnLogin.setText("Login");
        loginPanel.add(btnLogin);

        //btnForgotPword properties
        btnForgotPword.setLocation(16,320);
        btnForgotPword.setSize(150,25);
        btnForgotPword.setBackground(nhsGrey);
        btnForgotPword.setForeground(standardBlue);
        btnForgotPword.addMouseListener(new MouseAdapter()     // changes colour of button based on if its being highlighted
            {

                public void mouseEntered(MouseEvent e)
                {
                    btnForgotPword.setForeground(hoverPurple);
                }

                public void mouseExited(MouseEvent e)
                {
                    btnForgotPword.setForeground(standardBlue);
                }
            }
        );

        //btnForgotPword properties
        btnForgotPword.setText("Forgot Password?");
        btnForgotPword.setFont(forgotPFont);
        btnForgotPword.setBorderPainted(false);
        loginPanel.add(btnForgotPword);

        loginPanel.setBackground(nhsGrey);
        
        loginPanel.revalidate();
        loginPanel.repaint();
    }

    /**
     * gives functionality for the forgot password button
     * finds resets password and prompts for new password
     */
    public void btnForgotPword_Click()
    {
        boolean found = false;
        StaffList.readStaffDataFromFile();
        try
        {
            // loops through each item in the staff file and compares ID value to the input value
            // if a match is found then that record'a password is set to 'pass123'
            for (int i=0; i<StaffList.totalStaff; i++)
            {
                if(StaffList.allStaff[i].staffID.equals(tfUsernameInput.getText().trim()))
                {
                    StaffList.allStaff[i].staffPassword = "pass123";

                    found = true;
                    break;
                }
            }

            //rewrites the file with the new password and informs the user if a match (and password update was made)
            if (found == true)
            {

                StaffList.updateFileToResetPassword();
                JOptionPane.showMessageDialog(null, "Password reset to 'pass123'.");
                passwordReset = true;
            }
            else
            {
                JOptionPane.showMessageDialog(null, "Username not found.");
            }

        }
        catch (Exception e)
        {
            System.out.println(e);
        }

    }

    /**
     * gives functionality to login button. determines if user is admin and staff
     */
    public void btnLoginAction_Click()
    {
        // determines if the the user has not entered a value for a password or username and prompts for input if not.
        if (((tfUsernameInput.getText()).trim()).isEmpty())
        {
            tfUsernameInput.setText(JOptionPane.showInputDialog(loginWindow, "You have not entered a username, please enter one to proceed:"));
        }
        if (((tfPasswordInput.getText()).trim()).isEmpty())
        {
            tfPasswordInput.setText(JOptionPane.showInputDialog(loginWindow, "You have not entered a password, please enter one to proceed:"));
        }

        //determines if the password entered is correct and opens the menu screen if so
        String correctPassword = StaffList.findLoginDetails(tfUsernameInput.getText().trim()); //# gets password for entered ID
        String isAdmin = StaffList.findAdminStatus(tfUsernameInput.getText().trim()); //# gets admin status for entered ID
        if(correctPassword.equals((tfPasswordInput.getText()).trim()))
        {
            if (isAdmin.equals("Admin"))
            {
                loggedInUserID = tfUsernameInput.getText().trim();
                System.out.println(loggedInUserID);
                loggedInUserIsAdmin = true;
                adminMenuFrame();
                loginWindow.dispose();
                //System.out.println(isAdmin);
            }
            else
            {
                loggedInUserIsAdmin = false;
                adminMenuFrame();
                loggedInUserID = tfUsernameInput.getText().trim();
                loginWindow.dispose();
                System.out.println(isAdmin);
            }
        }
        else
        {
            JOptionPane.showMessageDialog(null,"Incorrect username or password, please try again.");
            tfUsernameInput.setText("");
            tfPasswordInput.setText("");
        }

        // String foundPassword = findPassword();
        // if (foundPassword == null)
        // {
        // JOptionPane.showMessageDialog(loginWindow, "User not found");
        // }
        // else if ((tfPasswordInput.getText()).equals(foundPassword))
        // {
        // staffMenuFrame();
        // loginWindow.dispose();
        // }
        // else
        // {
        // JOptionPane.showMessageDialog(loginWindow, "Incorrect password");
        // }
    }

    /**
     * iterates through each staff in the allStaff Array and finds the password for the given username
     */
    public String findPassword()
    {
        String findPass = tfUsernameInput.getText();

        // compares each iterative item in allStaff array and compares to search term - if a match is found then the index is recorded
        int foundAtArrayLocation = -1;
        Staff currentItemBeingComparedFromStaffList = new Staff();
        for (int i=0; i<StaffList.totalStaff;i++)
        {
            currentItemBeingComparedFromStaffList = StaffList.allStaff[i]; // assigns StaffID in index point [i] to currentItemBeingComparedFromReferrerList
            if (currentItemBeingComparedFromStaffList.staffID.equals(findPass)) // compares findPass of currentItem with searchReferrer
            {
                foundAtArrayLocation = i; // assigns index point of match to foundAtArrayLocation
            }
        }

        String foundPassword = StaffList.allStaff[foundAtArrayLocation].staffPassword; // adds staffPassword of found Search value to array
        return foundPassword;
    }

    // public int findPasswordRecord()
    // {
    // String findPass = tfUsernameInput.getText();

    // // compares each iterative item in allStaff array and compares to search term - if a match is found then the index is recorded
    // int foundAtArrayLocation = -1;
    // Staff currentItemBeingComparedFromStaffList = new Staff();
    // for (int i=0; i<StaffList.totalStaff;i++)
    // {
    // currentItemBeingComparedFromStaffList = StaffList.allStaff[i]; // assigns StaffID in index point [i] to currentItemBeingComparedFromReferrerList
    // if (currentItemBeingComparedFromStaffList.staffID.equals(findPass)) // compares findPass of currentItem with searchReferrer
    // {
    // foundAtArrayLocation = i; // assigns index point of match to foundAtArrayLocation
    // }
    // }

    // return foundAtArrayLocation;
    // }

    ////////////////////////////////////////////////admin//////////////////////////
    /**
     * defines properties of admin menu frame
     */
    public void adminMenuFrame()
    {
        //removes all panels from the admin window
        cardLayout.show(cardPanel, "adminMenuPanel");

        //adminWindow properties
        adminWindow.setLayout(new GridLayout(1,1));
        adminWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        adminWindow.setSize(1200,765);
        adminWindow.setLocation(400,250);

        adminMenuComponents();

        adminWindow.add(cardPanel);
        adminWindow.setLocationRelativeTo(null);
        adminWindow.setVisible(true);
    }

    /**
     * defines properties of components in for admin menu panel
     */
    public void adminMenuComponents()
    {
        adminMenuPanel.removeAll();
        adminMenuBannerPanel.removeAll();
        
        //Banner Panel properties
        adminMenuBannerPanel.setBackground(Color.WHITE);
        adminMenuBannerPanel.setSize(950,100);
        adminMenuBannerPanel.setLocation(250,0);
        adminMenuBannerPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK,2));

        //lblAdminLabel properties
        lblAdminLabel.setLocation(0,1);
        lblAdminLabel.setSize(250,99);
        lblAdminLabel.setText("Admin");
        lblAdminLabel.setOpaque(true);
        lblAdminLabel.setVisible(loggedInUserIsAdmin);
        lblAdminLabel.setBackground(Color.WHITE);
        lblAdminLabel.setFont(WelcomeFont);
        lblAdminLabel.setBackground(Color.WHITE);
        lblAdminLabel.setBorder(BorderFactory.createMatteBorder(1,2,2,0,Color.BLACK));
        lblAdminLabel.setVerticalAlignment(SwingConstants.TOP);

        //lblStaffLabel properties
        lblStaffLabel.setLocation(0,1);
        lblStaffLabel.setSize(250,99);
        lblStaffLabel.setText("Staff");
        lblStaffLabel.setOpaque(true);
        lblStaffLabel.setVisible(loggedInUserIsAdmin == false);
        lblStaffLabel.setBackground(Color.WHITE);
        lblStaffLabel.setFont(WelcomeFont);
        lblStaffLabel.setBackground(Color.WHITE);
        lblStaffLabel.setBorder(BorderFactory.createMatteBorder(1,2,2,0,Color.BLACK));
        lblStaffLabel.setVerticalAlignment(SwingConstants.TOP);

        if (loggedInUserIsAdmin == true)
        {
            adminMenuBannerPanel.add(lblAdminLabel);
        }
        else
        {
            adminMenuBannerPanel.add(lblStaffLabel);
        }

        //lblLogo proerties
        lblAdminMenuLogo.setIcon( new ImageIcon(nhsLogoPath));
        ImageIcon largeLogo = new ImageIcon(nhsLogoPath);
        Image largeLogoImg = largeLogo.getImage();
        Image smallLogoImg = largeLogoImg.getScaledInstance(250,100,0);
        ImageIcon smallLogo = new ImageIcon(smallLogoImg);
        lblAdminMenuLogo.setIcon(smallLogo);
        lblAdminMenuLogo.setLocation(0,0);
        lblAdminMenuLogo.setSize(250,100);
        lblAdminMenuLogo.setOpaque(true);
        lblAdminMenuLogo.setBackground(nhsBlue);
        adminMenuPanel.add(lblAdminMenuLogo);

        //password reset
        if (passwordReset == true)
        {
            String newPassword = JOptionPane.showInputDialog(null, "Password reset, Please enter a new one:").trim();
            StaffList.postResetPasswordInput(newPassword, loggedInUserID);
            passwordReset = false;
        }
        System.out.println(loggedInUserID);

        //defines lblAdminWelcome properties
        lblAdminWelcome.setLocation(400,170);
        lblAdminWelcome.setSize(350,100);
        lblAdminWelcome.setOpaque(true);
        lblAdminWelcome.setText("Welcome");
        lblAdminWelcome.setOpaque(false);
        lblAdminWelcome.setFont(WelcomeFont);
        lblAdminWelcome. setBackground(Color.WHITE);
        lblAdminWelcome. setBorder (BorderFactory. createMatteBorder(2,2,2,2,Color.BLACK));
        lblAdminWelcome. setVerticalAlignment (SwingConstants. TOP);
        adminMenuPanel.add(lblAdminWelcome);

        //defines btnAdminPatient properties
        if (loggedInUserIsAdmin == true)
        {
            btnAdminPatient.setLocation(100,350);
            btnAdminPatient.setSize(150,100);
        }
        else
        {
            btnAdminPatient.setLocation(250,350);
            btnAdminPatient.setSize(150,100);
        }
        btnAdminPatient.setText("Patient");
        btnAdminPatient.setBackground(standardGreen);
        btnAdminPatient.setForeground(Color.WHITE);
        btnAdminPatient.addMouseListener(new MouseAdapter()     // changes colour of button based on if its being highlighted
            {

                public void mouseEntered(MouseEvent e)
                {
                    btnAdminPatient.setBackground(hoverGreen);
                }

                public void mouseExited(MouseEvent e)
                {
                    btnAdminPatient.setBackground(standardGreen);
                }
                });
        adminMenuPanel.add(btnAdminPatient);

        //defines btnAdminReferrals properties
        if (loggedInUserIsAdmin == true)
        {
            btnAdminReferrals.setLocation(350,350);
            btnAdminReferrals.setSize(150,100);
        }
        else
        {
            btnAdminReferrals.setLocation(500,350);
            btnAdminReferrals.setSize(150,100);
        }
        btnAdminReferrals.setText("Referrals");
        btnAdminReferrals.setBackground(standardGreen);
        btnAdminReferrals.setForeground(Color.WHITE);
        btnAdminReferrals.addMouseListener(new MouseAdapter()     // changes colour of button based on if its being highlighted
            {

                public void mouseEntered(MouseEvent e)
                {
                    btnAdminReferrals.setBackground(hoverGreen);
                }

                public void mouseExited(MouseEvent e)
                {
                    btnAdminReferrals.setBackground(standardGreen);
                }
            });
        adminMenuPanel.add(btnAdminReferrals);

        //defines btnAdminReferrers properties
        if (loggedInUserIsAdmin)
        {
            btnAdminReferrers.setLocation(600,350);
            btnAdminReferrers.setSize(150,100);
        }
        else
        {
            btnAdminReferrers.setLocation(750,350);
            btnAdminReferrers.setSize(150,100);
        }
        
        
        btnAdminReferrers.setText("Referrers");
        btnAdminReferrers.setBackground(standardGreen);
        btnAdminReferrers.setForeground(Color.WHITE);
        btnAdminReferrers.addMouseListener(new MouseAdapter()     // changes colour of button based on if its being highlighted
            {

                public void mouseEntered(MouseEvent e)
                {
                    btnAdminReferrers.setBackground(hoverGreen);
                }

                public void mouseExited(MouseEvent e)
                {
                    btnAdminReferrers.setBackground(standardGreen);
                }
            });
        adminMenuPanel.add(btnAdminReferrers);

        //defines btnAdminStaff properties
        btnAdminStaff.setLocation(850,350);
        btnAdminStaff.setSize(150,100);
        
        btnAdminStaff.setText("Staff");
        btnAdminStaff.setBackground(standardGreen);
        btnAdminStaff.setForeground(Color.WHITE);
        btnAdminStaff.addMouseListener(new MouseAdapter()     // changes colour of button based on if its being highlighted
            {

                public void mouseEntered(MouseEvent e)
                {
                    btnAdminStaff.setBackground(hoverGreen);
                }

                public void mouseExited(MouseEvent e)
                {
                    btnAdminStaff.setBackground(standardGreen);
                }
            });

        //defines btnAdminTest Properties
        btnAdminTest.setLocation(350,550);
        btnAdminTest.setSize(150,100);
        
        btnAdminTest.setText("Test");
        btnAdminTest.setBackground(standardGreen);
        btnAdminTest.setForeground(Color.WHITE);
        btnAdminTest.addMouseListener(new MouseAdapter()     // changes colour of button based on if its being highlighted
            {

                public void mouseEntered(MouseEvent e)
                {
                    btnAdminTest.setBackground(hoverGreen);
                }

                public void mouseExited(MouseEvent e)
                {
                    btnAdminTest.setBackground(standardGreen);
                }
            });

        //defines btnAdminHospital Properties
        btnAdminHospital.setLocation(600,550);
        btnAdminHospital.setSize(150,100);
        
        btnAdminHospital.setText("Hospital");
        btnAdminHospital.setBackground(standardGreen);
        btnAdminHospital.setForeground(Color.WHITE);
        btnAdminHospital.addMouseListener(new MouseAdapter()     // changes colour of button based on if its being highlighted
            {

                public void mouseEntered(MouseEvent e)
                {
                    btnAdminHospital.setBackground(hoverGreen);
                }

                public void mouseExited(MouseEvent e)
                {
                    btnAdminHospital.setBackground(standardGreen);
                }
            });

        if (loggedInUserIsAdmin == true)
        {
            adminMenuPanel.add(btnAdminStaff);
            adminMenuPanel.add(btnAdminTest); 
            adminMenuPanel.add(btnAdminHospital);
        }

        //log out button
        btnAdminMenuLO.setLocation(1050,120);
        btnAdminMenuLO.setSize(100,50);
        btnAdminMenuLO.setText("Log Out");
        btnAdminMenuLO.setBackground(standardBlue);
        btnAdminMenuLO.setForeground(Color.WHITE);
        adminMenuPanel.add(btnAdminMenuLO);

        
        // notification panel properties
        adminMenuNotificationPanel.setLocation(0,700);
        adminMenuNotificationPanel.setSize(400,25);
        adminMenuNotificationPanel.setBackground(Color.WHITE);
        adminMenuNotificationPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK,1));
        adminMenuPanel.add(adminMenuNotificationPanel);

        //notification area label properties
        lblAdminMenuNotificationArea.setLocation(1,1);
        lblAdminMenuNotificationArea.setSize(398,23);
        // lblAdminMenuNotificationArea.setText("TEST");
        lblAdminMenuNotificationArea.setOpaque(true);
        lblAdminMenuNotificationArea.setBackground(Color.WHITE);
        lblAdminMenuNotificationArea.setHorizontalAlignment(SwingConstants.LEFT);

        lblAdminMenuNotificationArea.setText(currentNotification);
        adminMenuNotificationPanel.add(lblAdminMenuNotificationArea);

        adminMenuPanel.add(adminMenuBannerPanel);
        adminMenuPanel.setBackground(nhsGrey);
        
        adminMenuBannerPanel.revalidate();
        adminMenuBannerPanel.repaint();
        
        adminMenuPanel.revalidate();
        adminMenuPanel.repaint();
    }

    /**
     * defines properties for admin patients screen
     */
    public void btnAdminPatientsScreen_Click()
    {
        cardLayout.show(cardPanel, "adminPatientPanel");

        //adminPatientWindow settings
        adminWindow.setLayout(new GridLayout(1,1));
        adminWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        adminWindow.setSize(1200,765);
        adminWindow.setLocation(400,250);

        adminPatientScreenComponents();

        adminWindow.add(adminPatientPanel);

        adminWindow.setVisible(true);
    }

    /**
     * defines properties of patients screen components
     */
    public void adminPatientScreenComponents()
    {
        adminPatientPanel.removeAll();
        adminPatientBannerPanel.removeAll();
        
        
        //Banner Panel properties
        adminPatientBannerPanel.setBackground(Color.WHITE);
        adminPatientBannerPanel.setSize(950,100);
        adminPatientBannerPanel.setLocation(250,0);
        adminPatientBannerPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK,2));

        //logo properties
        lblPatientLogo.setIcon( new ImageIcon(nhsLogoPath) );
        ImageIcon largeLogo = new ImageIcon(nhsLogoPath);
        Image largeLogoImg = largeLogo.getImage();
        Image smallLogoImg = largeLogoImg.getScaledInstance(250,100,0);
        ImageIcon smallLogo = new ImageIcon(smallLogoImg);
        lblPatientLogo.setIcon(smallLogo);
        lblPatientLogo.setIcon(smallLogo);
        lblPatientLogo.setLocation(0,0);
        lblPatientLogo.setSize(250,100);
        lblPatientLogo.setOpaque(true);
        lblPatientLogo.setBackground(nhsBlue);
        adminPatientPanel.add(lblPatientLogo);

        //lblAdminPatientLabel properties
        lblAdminPatientLabel.setLocation(890,75);
        lblAdminPatientLabel.setSize(60,25);
        lblAdminPatientLabel.setText("Admin");
        lblAdminPatientLabel.setOpaque(true);
        lblAdminPatientLabel.setBackground(Color.WHITE);
        lblAdminPatientLabel.setBorder(BorderFactory.createMatteBorder(0,0,2,2,Color.BLACK));

        //lblStaffPatientLabel properties
        lblStaffPatientLabel.setLocation(890,75);
        lblStaffPatientLabel.setSize(60,25);
        lblStaffPatientLabel.setText("Staff");
        lblStaffPatientLabel.setOpaque(true);
        lblStaffPatientLabel.setBackground(Color.WHITE);
        lblStaffPatientLabel.setBorder(BorderFactory.createMatteBorder(0,0,2,2,Color.BLACK));

        if (loggedInUserIsAdmin == true)
        {
            adminPatientBannerPanel.add(lblAdminPatientLabel);
        }
        else
        {
            adminPatientBannerPanel.add(lblStaffPatientLabel);
        }

        // defines lblAdminPatient properties
        lblAdminPatient.setLocation(0,1);
        lblAdminPatient.setSize(250,99);
        lblAdminPatient.setText("Patient");
        lblAdminPatient.setOpaque(true);
        lblAdminPatient.setFont(WelcomeFont);
        lblAdminPatient.setBackground(Color.WHITE);
        lblAdminPatient.setBorder(BorderFactory.createMatteBorder(1,2,2,0,Color.BLACK));
        lblAdminPatient.setVerticalAlignment(SwingConstants.TOP);
        adminPatientBannerPanel.add(lblAdminPatient);

        // defines btnAdminResetTable properties
        btnAdminResetTable.setLocation(250,150);
        btnAdminResetTable.setSize(100,25);
        btnAdminResetTable.setText("Reset");
        btnAdminResetTable.setBackground(standardBlue);
        btnAdminResetTable.setForeground(Color.WHITE);
        adminPatientPanel.add(btnAdminResetTable);

        // defines btnAdminSearchPatient properties
        btnAdminSearchPatient.setLocation(400,150);
        btnAdminSearchPatient.setSize(100,25);
        btnAdminSearchPatient.setText("Search");
        btnAdminSearchPatient.setBackground(standardBlue);
        btnAdminSearchPatient.setForeground(Color.WHITE);
        adminPatientPanel.add(btnAdminSearchPatient);

        // defines lblPatientSearchStatus properties
        lblPatientSearchStatus.setLocation(385,160);
        lblPatientSearchStatus.setSize(7,7);
        lblPatientSearchStatus.setOpaque(true);
        lblPatientSearchStatus.setBorder(BorderFactory.createMatteBorder(1,1,1,1,Color.BLACK));
        adminPatientPanel.add(lblPatientSearchStatus);
        
        
        // defines btnAdminSortPatient properties
        btnAdminSortPatient.setLocation(275,560);
        btnAdminSortPatient.setSize(110,40);
        btnAdminSortPatient.setText("Sort");
        btnAdminSortPatient.setBackground(standardBlue);
        btnAdminSortPatient.setForeground(Color.WHITE);
        adminPatientPanel.add(btnAdminSortPatient);

        cbxSortParameter.setLocation(400,565);
        cbxSortParameter.setSize(100,25);
        adminPatientPanel.add(cbxSortParameter);
        
        
        sortPatientMethodGroup.add(rbPatientSortAscending);
        sortPatientMethodGroup.add(rbPatientSortDescending);
        
        rbPatientSortAscending.setLocation(525,550);
        rbPatientSortAscending.setSize(100,25);
        rbPatientSortAscending.setBackground(nhsGrey);
        adminPatientPanel.add(rbPatientSortAscending);
        
        rbPatientSortDescending.setLocation(525,575);
        rbPatientSortDescending.setSize(100,25);
        rbPatientSortDescending.setBackground(nhsGrey);
        adminPatientPanel.add(rbPatientSortDescending);
        
        // defines btnAdminAddPatient properties
        btnAdminAddPatient.setLocation(550,150);
        btnAdminAddPatient.setSize(100,25);
        
        btnAdminAddPatient.setText("Add");
        btnAdminAddPatient.setBackground(standardBlue);
        btnAdminAddPatient.setForeground(Color.WHITE);
        adminPatientPanel.add(btnAdminAddPatient);

        // defines btnAdminUpdatePatient properties
        btnAdminUpdatePatient.setLocation(700,150);
        btnAdminUpdatePatient.setSize(100,25);
        
        btnAdminUpdatePatient.setText("Update");
        btnAdminUpdatePatient.setBackground(standardBlue);
        btnAdminUpdatePatient.setForeground(Color.WHITE);

        // defines btnAdminDeletePatient properties
        btnAdminDeletePatient.setLocation(850,150);
        btnAdminDeletePatient.setSize(100,25);
        btnAdminDeletePatient.setText("Delete");
        btnAdminDeletePatient.setBackground(standardBlue);
        btnAdminDeletePatient.setForeground(Color.WHITE);

        if (loggedInUserIsAdmin == true)
        {
            adminPatientPanel.add(btnAdminDeletePatient);
            adminPatientPanel.add(btnAdminUpdatePatient);
        }

        // defines btnBackAP properties
        btnBackAP.setLocation(100,120);
        btnBackAP.setSize(70,25);
        
        btnBackAP.setText("⬅");
        btnBackAP.setBackground(standardBlue);
        btnBackAP.setForeground(Color.WHITE);
        adminPatientPanel.add(btnBackAP);

        //defines adminPatientDemoTableScroll properties
        adminPatientDemoTableScroll.setSize(700,350); 
        adminPatientDemoTableScroll.setLocation(250,200); 
        adminPatientPanel.add(adminPatientDemoTableScroll);
        adminPatientResetTable_Click();

        // notification panel properties
        adminPatientNotificationPanel.setLocation(0,700);
        adminPatientNotificationPanel.setSize(400,25);
        adminPatientNotificationPanel.setBackground(Color.WHITE);
        adminPatientNotificationPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK,1));
        adminPatientPanel.add(adminPatientNotificationPanel);

        //notification area label properties
        lblAdminPatientNotificationArea.setLocation(1,1);
        lblAdminPatientNotificationArea.setSize(398,23);
        lblAdminPatientNotificationArea.setText(lblAdminMenuNotificationArea.getText());
        lblAdminPatientNotificationArea.setOpaque(true);
        lblAdminPatientNotificationArea.setText(currentNotification);
        lblAdminPatientNotificationArea.setBackground(Color.WHITE);
        lblAdminPatientNotificationArea.setHorizontalAlignment(SwingConstants.LEFT);
        adminPatientNotificationPanel.add(lblAdminPatientNotificationArea);

        adminPatientPanel.add(adminPatientBannerPanel);
        adminPatientPanel.setBackground(nhsGrey);
        
        adminPatientPanel.revalidate();
        adminPatientPanel.repaint();
        
        adminPatientBannerPanel.revalidate();
        adminPatientBannerPanel.repaint();
    }

    /**
     * removes all rows in the admin view patient table
     */
    public void removeAllAdminPatientRows()
    {
        int numOfRows = adminPatientModel.getRowCount(); // gets number of rows from table
        numOfRows = numOfRows - 1; // removes 1 from numOfRows
        for (int i=numOfRows; i>=0;i--)
        {
            adminPatientModel.removeRow(i); // removes row from table
        }
    }

    /**
     * adds all rows to the admin patient table
     */
    public void adminPatientAddAllRows()
    {
        int numberOfPatients = PatientList.totalPatient;
        for(int i=0; i<numberOfPatients; i++)
        {
            Patient tempP = new Patient();
            tempP = PatientList.allPatient[i];
            String[] tempPatientData = new String[7];
            tempPatientData[0] = tempP.nhsID;
            tempPatientData[1] = tempP.patientForename;
            tempPatientData[2] = tempP.patientSurname;
            tempPatientData[3] = tempP.patientDOB;
            tempPatientData[4] = tempP.patientTitle;
            tempPatientData[5] = tempP.patientHospitalReferredFrom;
            tempPatientData[6] = tempP.patientTest;
            adminPatientModel.addRow(tempPatientData);
        }
    }

    /**
     * resets admin patient table
     */
    public void adminPatientResetTable_Click()
    {
        removeAllAdminPatientRows(); // calls method to remove all rows

        PatientList.readPatientDataFromFile(); // calls method to read data from file

        adminPatientAddAllRows(); // calls method to ad rows to table

        lblAdminPatientNotificationArea.setText("Reset patient table");
        currentNotification = ("Reset patient table");
        lblPatientSearchStatus.setBackground(Color.WHITE);
    }

    /**
     * allows user to enter an item to search through
     */
    public void adminPatientSearchTable_Click()
    {
        String error;

        String searchPatient = JOptionPane.showInputDialog("Search Patient ID:").trim();
        System.out.println("search patient start: " + System.nanoTime());
        System.out.println(searchPatient);
        error = val.LengthCheckError(searchPatient, "SearchValue");
        System.out.println(error);

        // compares each iterative item in allStaff array and compares to search term - if a match is found then the index is recorded
        if (error == null)
        {
            int foundAtArrayLocation = PatientList.searchByPatientID(searchPatient);
            System.out.println(foundAtArrayLocation);
            if (foundAtArrayLocation == -1)
            {
                JOptionPane.showMessageDialog(null,"Record not found");
            }
            else
            {
                removeAllAdminPatientRows();

                // assigns value to array to add to model
                String[] tempPatientSearchValue = new String[7];
                tempPatientSearchValue[0] = PatientList.allPatient[foundAtArrayLocation].nhsID;
                tempPatientSearchValue[1] = PatientList.allPatient[foundAtArrayLocation].patientForename;
                tempPatientSearchValue[2] = PatientList.allPatient[foundAtArrayLocation].patientSurname;
                tempPatientSearchValue[3] = PatientList.allPatient[foundAtArrayLocation].patientDOB;
                tempPatientSearchValue[4] = PatientList.allPatient[foundAtArrayLocation].patientTitle;
                tempPatientSearchValue[5] = PatientList.allPatient[foundAtArrayLocation].patientHospitalReferredFrom;
                tempPatientSearchValue[6] = PatientList.allPatient[foundAtArrayLocation].patientTest;

                adminPatientModel. addRow(tempPatientSearchValue);
                System.out.println("search patient end: " + System.nanoTime());
                lblAdminPatientNotificationArea.setText("Searched patient table for patient ID: " + searchPatient);
                currentNotification = ("Searched patient table for patient ID: " + searchPatient);
                lblPatientSearchStatus.setBackground(Color.GREEN);
            }
        }
        else
        {
            if (searchPatient.equals(""))
            {
                JOptionPane.showInputDialog(error).trim();
                error = val.LengthCheckError(searchPatient, "SearchValue");

                // compares each iterative item in allPatient array and compares to search term - if a match is found then the index is recorded
                if (error == null)
                {
                    int foundAtArrayLocation = PatientList.searchByPatientID(searchPatient);

                    if (foundAtArrayLocation == -1)
                    {
                        JOptionPane.showMessageDialog(null,"Record not found");
                    }
                    else
                    {
                        removeAllAdminPatientRows();

                        // assigns value to array to add to model
                        String[] tempPatientSearchValue = new String[7];
                        tempPatientSearchValue[0] = PatientList.allPatient[foundAtArrayLocation].nhsID;
                        tempPatientSearchValue[1] = PatientList.allPatient[foundAtArrayLocation].patientForename;
                        tempPatientSearchValue[2] = PatientList.allPatient[foundAtArrayLocation].patientSurname;
                        tempPatientSearchValue[3] = PatientList.allPatient[foundAtArrayLocation].patientDOB;
                        tempPatientSearchValue[4] = PatientList.allPatient[foundAtArrayLocation].patientTitle;
                        tempPatientSearchValue[5] = PatientList.allPatient[foundAtArrayLocation].patientHospitalReferredFrom;
                        tempPatientSearchValue[6] = PatientList.allPatient[foundAtArrayLocation].patientTest;

                        adminPatientModel. addRow(tempPatientSearchValue);
                        lblAdminPatientNotificationArea.setText("Searched patient table for patient ID: " + searchPatient);
                        currentNotification = ("Searched patient table for patient ID: " + searchPatient);
                        lblPatientSearchStatus.setBackground(Color.GREEN);
                    }

                }
                else
                {
                    JOptionPane.showMessageDialog(null, error);
                }
            }
        }
    }

    /**
     * gives functionality to the sort patient function for admin view
     */
    public void adminPatientSortTable_Click()
    {
        removeAllAdminPatientRows();
        
        //determines what the selected parameter is and if its for ascending or descending
        if(cbxSortParameter.getSelectedItem().equals("Surname"))
        {
            if (rbPatientSortDescending.isSelected())
            {
                PatientList.sortBySurnameDescending();
            }
            else if (rbPatientSortAscending.isSelected())
            {
                PatientList.sortBySurnameAscending();
            }
        }
        
        //determines what the selected parameter is and if its for ascending or descending
        if(cbxSortParameter.getSelectedItem().equals("Date of Birth"))
        {
            if (rbPatientSortDescending.isSelected())
            {
                PatientList.sortByPatientDOBDescending();
            }
            else if (rbPatientSortAscending.isSelected())
            {
                PatientList.sortByPatientDOBAscending();
            }
        }

        adminPatientAddAllRows();
        lblAdminPatientNotificationArea.setText("Sorted table");
        currentNotification = ("Sorted table");
    }

    /**
     * defines properties for addingPatientFrame
     */
    public void addingPatientFrame()
    {
        //////////////////////////////////////////sets characteristics of window
        addingPatientWindow.setLayout(new GridLayout(1,1));
        addingPatientWindow.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        addingPatientWindow.setSize(700,600);
        addingPatientWindow.setLocation(700,200);

        addingPatientFrameComponents(); // calls method to set components 

        addingPatientWindow.add(addingPatientPanel); // adds panel to window

        addingPatientWindow.setVisible(true); // makes window visible
    }

    /**
     * defines properties for patient frame components
     */
    public void addingPatientFrameComponents()
    {
        addingPatientPanel.removeAll();

        //lblNhsID properties
        lblNhsID.setLocation(100,50);
        lblNhsID.setSize(100,25);
        lblNhsID.setText("NHS ID:");
        lblNhsID.setOpaque(true);
        lblNhsID.setBackground(nhsGrey);
        addingPatientPanel.add(lblNhsID);

        //tfNhsIDInput properties
        tfNhsIDInput.setLocation(225,50);
        tfNhsIDInput.setSize(200,25);
        addingPatientPanel.add(tfNhsIDInput);

        //lblPatientForename properties
        lblPatientForename.setLocation(100,100);
        lblPatientForename.setSize(100,25);
        lblPatientForename.setText("Forename:");
        lblPatientForename.setOpaque(true);
        lblPatientForename.setBackground(nhsGrey);
        addingPatientPanel.add(lblPatientForename);

        //tfPatientForenameInput properties
        tfPatientForenameInput.setLocation(225,100);
        tfPatientForenameInput.setSize(200,25);
        addingPatientPanel.add(tfPatientForenameInput);

        //lblPatientSurname properties
        lblPatientSurname.setLocation(100,150);
        lblPatientSurname.setSize(100,25);
        lblPatientSurname.setText("Surname:");
        lblPatientSurname.setOpaque(true);
        lblPatientSurname.setBackground(nhsGrey);
        addingPatientPanel.add(lblPatientSurname);

        //tfPatientSurnameInput properties
        tfPatientSurnameInput.setLocation(225,150);
        tfPatientSurnameInput.setSize(200,25);
        addingPatientPanel.add(tfPatientSurnameInput);

        //lblPatientDOB properties
        lblPatientDOB.setLocation(100,200);
        lblPatientDOB.setSize(100,25);
        lblPatientDOB.setText("Date of Birth:");
        lblPatientDOB.setOpaque(true);
        lblPatientDOB.setBackground(nhsGrey);
        addingPatientPanel.add(lblPatientDOB);

        //datePicker properties        
        // chooseDate.setLocation(225,200);
        // chooseDate.setSize(200,25);
        // chooseDate.setOpaque(true);
        // addingPatientPanel.add(chooseDate);

        //tfPatientDOBInput properties
        tfPatientDOBInput.setLocation(225,200);
        tfPatientDOBInput.setSize(200,25);
        addingPatientPanel.add(tfPatientDOBInput);

        //lblPatientTitle properties
        lblPatientTitle.setLocation(100,250);
        lblPatientTitle.setSize(100,25);
        lblPatientTitle.setText("Title:");
        lblPatientTitle.setOpaque(true);
        lblPatientTitle.setBackground(nhsGrey);
        addingPatientPanel.add(lblPatientTitle);

        //tfPatientTitleInput properties
        tfPatientTitleInput.setLocation(225,250);
        tfPatientTitleInput.setSize(200,25);
        addingPatientPanel.add(tfPatientTitleInput);

        //lblPatientHospitalReferredFrom properties
        lblPatientHospitalReferredFrom.setLocation(60,300);
        lblPatientHospitalReferredFrom.setSize(140,25);
        lblPatientHospitalReferredFrom.setText("Hospital Referred From:");
        lblPatientHospitalReferredFrom.setOpaque(true);
        lblPatientHospitalReferredFrom.setBackground(nhsGrey);
        addingPatientPanel.add(lblPatientHospitalReferredFrom);

        //cbxHospital properties
        cbxHospital.setLocation(225,300);
        cbxHospital.setSize(200,25);
        addingPatientPanel.add(cbxHospital);

        //lblPatientTest
        lblPatientTest.setLocation(100,350);
        lblPatientTest.setSize(100,25);
        lblPatientTest.setText("Test:");
        lblPatientTest.setOpaque(true);
        lblPatientTest.setBackground(nhsGrey);
        addingPatientPanel.add(lblPatientTest);

        //tfPatientTestInput
        tfPatientTestInput.setLocation(225,350);
        tfPatientTestInput.setSize(200,25);
        addingPatientPanel.add(tfPatientTestInput);

        //btnAddPatient properties
        btnAddPatientItems.setLocation(260,400);
        btnAddPatientItems.setSize(100,50);
        btnAddPatientItems.setText("Save");
        btnAddPatientItems.setBackground(standardGreen);

        btnUpdatePatientItems.setLocation(260,400);
        btnUpdatePatientItems.setSize(100,50);
        btnUpdatePatientItems.setText("Update");
        btnUpdatePatientItems.setBackground(standardGreen);

        if (addPatientButtonPressed == true)
        {
            addingPatientPanel.add(btnAddPatientItems);

            //ensures fields are empty upon opening the window
            tfNhsIDInput.setText("");
            tfPatientForenameInput.setText("");
            tfPatientSurnameInput.setText("");
            tfPatientDOBInput.setText("");
            tfPatientTitleInput.setText("");
            cbxHospital.setSelectedItem("Please Select");
            tfPatientTestInput.setText("");
            
            addingPatientPanel.revalidate();
            addingPatientPanel.repaint();
        }
        else
        {
            addingPatientPanel.add(btnUpdatePatientItems);

            //determines the selected row and retrieves the record in that position
            selectedPatientUpdateRow = adminPatientDemoTable.getSelectedRow();
            String tempID = (String) adminPatientDemoTable.getValueAt(selectedPatientUpdateRow, 0);
            System.out.println(tempID);
            int selectedPatientRowID = PatientList.searchByPatientID(tempID);
            Patient tempUpdatePatient = PatientList.allPatient[selectedPatientRowID];
            
            //fills updared records data
            tfNhsIDInput.setText(tempUpdatePatient.nhsID);
            tfPatientForenameInput.setText(tempUpdatePatient.patientForename);
            tfPatientSurnameInput.setText(tempUpdatePatient.patientSurname);
            tfPatientDOBInput.setText(tempUpdatePatient.patientDOB);
            tfPatientTitleInput.setText(tempUpdatePatient.patientTitle);
            cbxHospital.setSelectedItem(tempUpdatePatient.patientHospitalReferredFrom);
            tfPatientTestInput.setText(tempUpdatePatient.patientTest);
            
            addingPatientPanel.revalidate();
            addingPatientPanel.repaint();
        }

        //lblPatientError properties
        lblPatientError.setSize(200,25);
        lblPatientError.setOpaque(true);
        lblPatientError.setBackground(nhsGrey);
        addingPatientPanel.add(lblPatientError);

        addingPatientPanel.setBackground(nhsGrey);
    }

    /**
     * adds values from input, validates, adds to file, and displays on table
     */
    public void addingPatientValues_Click()
    {
        System.out.println("addingPatientValues_Click() Run");
        System.out.println("add patient start: " + System.nanoTime());

        
        //SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
        //storing the data input in the input screen and running a string type check/conversion on all input data
        String nhsID = tfNhsIDInput.getText().trim() + "";
        String patientForename = tfPatientForenameInput.getText().trim() + "";
        String patientSurname = tfPatientSurnameInput.getText().trim() + "";
        String patientDOB = tfPatientDOBInput.getText().trim() + "";
        //String patientDOB = formatter.format(chooseDate.getDate());
        System.out.println(patientDOB);
        String patientTitle = tfPatientTitleInput.getText().trim() + "";
        String patientHospitalReferredFrom = cbxHospital.getSelectedItem() + "";
        String patientTest = tfPatientTestInput.getText().trim() + "";

        String addingPatientError;

        //presence checks
        addingPatientError = val.PresenceCheckError(nhsID, "nhsID");
        if (addingPatientError!= null)
        {
            lblPatientError.setText(addingPatientError);
            lblPatientError.setLocation(450,50);
            return;
        }
        addingPatientError = val.PresenceCheckError(patientForename, "patientForename");
        if (addingPatientError!= null)
        {
            lblPatientError.setText(addingPatientError);
            lblPatientError.setLocation(450,100);
            return;
        }
        addingPatientError = val.PresenceCheckError(patientSurname,"patientSurname");
        if (addingPatientError!= null)
        {
            lblPatientError.setText(addingPatientError);
            lblPatientError.setLocation(450,150);
            return;
        }
        addingPatientError = val.PresenceCheckError(patientDOB, "patientDOB");
        if (addingPatientError!= null)
        {
            lblPatientError.setText(addingPatientError);
            lblPatientError.setLocation(450,200);
            return;
        }
        addingPatientError = val.PresenceCheckError(patientTitle, "patientTitle");
        if (addingPatientError!= null)
        {
            lblPatientError.setText(addingPatientError);
            lblPatientError.setLocation(450,250);
            return;
        }
        addingPatientError = val.PresenceCheckError(patientHospitalReferredFrom,"patientHospitalReferredFrom");
        if (addingPatientError!= null)
        {
            lblPatientError.setText(addingPatientError);
            lblPatientError.setLocation(450,300);
            return;
        }
        addingPatientError = val.PresenceCheckError(patientTest, "patientTest");
        if (addingPatientError!= null)
        {
            lblPatientError.setText(addingPatientError);
            lblPatientError.setLocation(450,350);
            return;
        }

        //name length error
        addingPatientError = val.LengthCheckError(patientForename, "PatientForename");
        if (addingPatientError!= null)
        {
            lblPatientError.setText(addingPatientError);
            lblPatientError.setLocation(450,100);
            return;
        }

        addingPatientError = val.LengthCheckError(patientSurname, "patientSurname");
        if (addingPatientError!= null)
        {
            lblPatientError.setText(addingPatientError);
            lblPatientError.setLocation(450,150);
            return;
        }

        addingPatientError = val.LengthCheckError(nhsID, "nhsID");
        if (addingPatientError != null)
        {
            lblPatientError.setText(addingPatientError);
            lblPatientError.setLocation(450,50);
            return;
        }
        
        addingPatientError = val.dateLengthCheckError(patientDOB, "patientDOB");
        if (addingPatientError != null)
        {
            lblPatientError.setText(addingPatientError);
            lblPatientError.setLocation(450,200);
            return;
        }
        
        if (patientHospitalReferredFrom.equals("Please Select"))
        {
            lblPatientError.setText("Please select a hospital");
            lblPatientError.setLocation(450,300);
            return;
        }
        // stores inside patient object
        patient.nhsID = nhsID;
        patient.patientForename = patientForename;
        patient.patientSurname = patientSurname;
        patient.patientDOB = patientDOB;
        patient.patientTitle = patientTitle;
        patient.patientHospitalReferredFrom = patientHospitalReferredFrom;
        patient.patientTest = patientTest;

        //stores data in array, writes to file and updates/reloads the table
        PatientList.addPatientToList(patient);
        PatientList.writePatientDataToFile();
        adminPatientResetTable_Click();

        //sets textfield values back to nothing
        tfNhsIDInput.setText("");
        tfPatientForenameInput.setText("");
        tfPatientSurnameInput.setText("");
        tfPatientDOBInput.setText("");
        tfPatientTitleInput.setText("");
        cbxHospital.setSelectedItem("Please Select");
        tfPatientTestInput.setText("");
        lblPatientError.setText("");

        lblAdminPatientNotificationArea.setText("Added new patient");
        currentNotification = ("Added new patient");
        addingPatientWindow.dispose();
        System.out.println("Write patient end: " + System.nanoTime());
    }

    /**
     * adds values from input, validates, adds to file, and displays on table
     */
    public void updatingPatientValues_Click()
    {
        System.out.println("updatingPatientValues_Click() Run");
        System.out.println("update patient start: " + System.nanoTime());

        //storing the data input in the input screen and running a string type check/conversion on all input data
        String tempNhsID = tfNhsIDInput.getText().trim() + "";
        String tempPatientForename = tfPatientForenameInput.getText().trim() + "";
        String tempPatientSurname = tfPatientSurnameInput.getText().trim() + "";
        String tempPatientDOB = tfPatientDOBInput.getText().trim() + "";
        //String patientDOB = formatter.format(chooseDate.getDate());
        System.out.println(tempPatientDOB);
        String tempPatientTitle = tfPatientTitleInput.getText().trim() + "";
        String tempPatientHospitalReferredFrom = cbxHospital.getSelectedItem()+ "";
        String tempPatientTest = tfPatientTestInput.getText() .trim()+ "";

        String updatingPatientError;

        //presence checks
        updatingPatientError = val.PresenceCheckError(tempNhsID, "nhsID");
        if (updatingPatientError!= null)
        {
            lblPatientError.setText(updatingPatientError);
            lblPatientError.setLocation(450,50);
            return;
        }
        updatingPatientError = val.PresenceCheckError(tempPatientForename, "patientForename");
        if (updatingPatientError!= null)
        {
            lblPatientError.setText(updatingPatientError);
            lblPatientError.setLocation(450,100);
            return;
        }
        updatingPatientError = val.PresenceCheckError(tempPatientSurname,"patientSurname");
        if (updatingPatientError!= null)
        {
            lblPatientError.setText(updatingPatientError);
            lblPatientError.setLocation(450,150);
            return;
        }
        updatingPatientError = val.PresenceCheckError(tempPatientDOB, "patientDOB");
        if (updatingPatientError!= null)
        {
            lblPatientError.setText(updatingPatientError);
            lblPatientError.setLocation(450,200);
            return;
        }
        updatingPatientError = val.PresenceCheckError(tempPatientTitle, "patientTitle");
        if (updatingPatientError!= null)
        {
            lblPatientError.setText(updatingPatientError);
            lblPatientError.setLocation(450,250);
            return;
        }
        updatingPatientError = val.PresenceCheckError(tempPatientHospitalReferredFrom,"patientHospitalReferredFrom");
        if (updatingPatientError!= null)
        {
            lblPatientError.setText(updatingPatientError);
            lblPatientError.setLocation(450,300);
            return;
        }
        updatingPatientError = val.PresenceCheckError(tempPatientTest, "patientTest");
        if (updatingPatientError!= null)
        {
            lblPatientError.setText(updatingPatientError);
            lblPatientError.setLocation(450,350);
            return;
        }

        //name length error
        updatingPatientError = val.LengthCheckError(tempPatientForename, "PatientForename");
        if (updatingPatientError!= null)
        {
            lblPatientError.setText(updatingPatientError);
            lblPatientError.setLocation(450,100);
            return;
        }

        updatingPatientError = val.LengthCheckError(tempPatientSurname, "patientSurname");
        if (updatingPatientError!= null)
        {
            lblPatientError.setText(updatingPatientError);
            lblPatientError.setLocation(450,150);
            return;
        }

        updatingPatientError = val.dateLengthCheckError(tempPatientDOB, "patientDOB");
        if (updatingPatientError != null)
        {
            lblPatientError.setText(updatingPatientError);
            lblPatientError.setLocation(450,200);
            return;
        }
        
        if(tempPatientHospitalReferredFrom.equals("Please Select"))
        {
            lblPatientError.setText("Please select a hospital");
            lblPatientError.setLocation(450,300);
            return;
        }
        // stores inside patient object
        Patient tempPatient = new Patient();
        tempPatient.nhsID = tempNhsID;
        tempPatient.patientForename = tempPatientForename;
        tempPatient.patientSurname = tempPatientSurname;
        tempPatient.patientDOB = tempPatientDOB;
        tempPatient.patientTitle = tempPatientTitle;
        tempPatient.patientHospitalReferredFrom = tempPatientHospitalReferredFrom;
        tempPatient.patientTest = tempPatientTest;

        //stores data in array, writes to file and updates/reloads the table
        PatientList.allPatient[selectedPatientUpdateRow] = tempPatient;
        PatientList.updatePatientDataToFile(selectedPatientUpdateRow);
        adminPatientResetTable_Click();

        //sets textfield values back to nothing
        tfNhsIDInput.setText("");
        tfPatientForenameInput.setText("");
        tfPatientSurnameInput.setText("");
        tfPatientDOBInput.setText("");
        tfPatientTitleInput.setText("");
        cbxHospital.setSelectedItem("Please Select");
        tfPatientTestInput.setText("");
        lblPatientError.setText("");

        lblAdminPatientNotificationArea.setText("Updated patient:" + tempNhsID);
        currentNotification = ("Updated patient");
        System.out.println("update patient end: " + System.nanoTime());
        addingPatientWindow.dispose();
    }


    /**
     * finds the selected row and deletes it from the table
     */
    public void adminPatientDeletePatient_Click()
    {
        int selectedRow = adminPatientDemoTable.getSelectedRow();

        PatientList.deletePatientDataFromFile(selectedRow);

        removeAllAdminPatientRows();

        adminPatientResetTable_Click();

        lblAdminPatientNotificationArea.setText("Deleted patient");
        currentNotification = ("Deleted patient");
    }

    /////////////////////Admin Referrals Screen//////////////////////////////
    /**
     * defines the window properties of the referral screen.
     */
    public void btnAdminReferralScreen_Click()
    {
        System.out.println("referral window set");
        cardLayout.show(cardPanel, "adminReferralPanel");

        adminWindow.setLayout(new GridLayout(1,1));
        adminWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        adminWindow.setSize(1200,765);
        adminWindow.setLocation(400,250);

        adminReferralScreenComponents();

        adminWindow.add(adminReferralPanel);

        adminWindow.setVisible(true);
    }

    /**
     * defines referral screen component settings
     */
    public void adminReferralScreenComponents()
    {
        adminReferralPanel.removeAll();
        adminReferralBannerPanel.removeAll();
        
        System.out.println("sets referral components");
        //defines adminReferralDemo table properties
        adminReferralDemoTableScroll.setSize(650,350); 
        adminReferralDemoTableScroll.setLocation(190,250); 
        adminReferralPanel.add(adminReferralDemoTableScroll);
        adminReferralResetTable_Click();
        System.out.println("checkpoint 1");
        //Banner Panel properties
        adminReferralBannerPanel.setBackground(Color.WHITE);
        adminReferralBannerPanel.setSize(950,100);
        adminReferralBannerPanel.setLocation(250,0);
        adminReferralBannerPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK,2));
        adminReferralPanel.add(adminReferralBannerPanel);

        //logo properties
        lblReferralLogo.setIcon( new ImageIcon(nhsLogoPath));
        ImageIcon largeLogo = new ImageIcon(nhsLogoPath);
        Image largeLogoImg = largeLogo.getImage();
        Image smallLogoImg = largeLogoImg.getScaledInstance(250,100,0);
        ImageIcon smallLogo = new ImageIcon(smallLogoImg);
        lblReferralLogo.setIcon(smallLogo);
        lblReferralLogo.setIcon(smallLogo);
        lblReferralLogo.setLocation(0,0);
        lblReferralLogo.setSize(250,100);
        lblReferralLogo.setOpaque(true);
        lblReferralLogo.setBackground(nhsBlue);
        adminReferralPanel.add(lblReferralLogo);

        //lblStaffReferralLabel properties
        lblStaffReferralLabel.setLocation(890,75);
        lblStaffReferralLabel.setSize(60,25);
        lblStaffReferralLabel.setText("Staff");
        lblStaffReferralLabel.setOpaque(true);
        lblStaffReferralLabel.setVisible(loggedInUserIsAdmin == false);
        lblStaffReferralLabel.setBackground(Color.WHITE);
        lblStaffReferralLabel.setBorder(BorderFactory.createMatteBorder(0,0,2,2,Color.BLACK));

        //lblAdminReferralLabel properties
        lblAdminReferralLabel.setLocation(890,75);
        lblAdminReferralLabel.setSize(60,25);
        lblAdminReferralLabel.setText("Admin");
        lblAdminReferralLabel.setOpaque(false);
        lblAdminReferralLabel.setVisible(loggedInUserIsAdmin);
        lblAdminReferralLabel.setBackground(Color.WHITE);
        lblAdminReferralLabel.setBorder(BorderFactory.createMatteBorder(0,0,2,2,Color.BLACK));
        System.out.println("checkpoint 2");
        if (loggedInUserIsAdmin == true)
        {
            adminReferralBannerPanel.add(lblAdminReferralLabel);
        }
        else
        {
            adminReferralBannerPanel.add(lblStaffReferralLabel);
        }

        // defines lblAdminReferral properties
        lblAdminReferral.setLocation(0,1);
        lblAdminReferral.setSize(320,99);
        lblAdminReferral.setText("Referrals");
        lblAdminReferral.setOpaque(false);
        lblAdminReferral.setFont(WelcomeFont);
        lblAdminReferral.setBackground(Color.WHITE);
        lblAdminReferral.setBorder(BorderFactory.createMatteBorder(0,2,2,0,Color.BLACK));
        lblAdminReferral.setVerticalAlignment(SwingConstants.TOP);
        adminReferralBannerPanel.add(lblAdminReferral);

        // defines btnAdminReferralResetTable properties
        btnAdminReferralResetTable.setLocation(80,250);
        btnAdminReferralResetTable.setSize(100,40);
        btnAdminReferralResetTable.setText("Reset");
        btnAdminReferralResetTable.setBackground(standardBlue);
        btnAdminReferralResetTable.setForeground(Color.WHITE);
        adminReferralPanel.add(btnAdminReferralResetTable);

        //defines btnAdminSearchReferral properties
        btnAdminSearchReferral.setLocation(80,330);
        btnAdminSearchReferral.setSize(100,40);
        btnAdminSearchReferral.setText("Search");
        btnAdminSearchReferral.setBackground(standardBlue);
        btnAdminSearchReferral.setForeground(Color.WHITE);
        adminReferralPanel.add(btnAdminSearchReferral);

        // defines lblReferralSearchStatus properties
        lblReferralSearchStatus.setLocation(65,347);
        lblReferralSearchStatus.setSize(7,7);
        lblReferralSearchStatus.setOpaque(true);
        lblReferralSearchStatus.setBorder(BorderFactory.createMatteBorder(1,1,1,1,Color.BLACK));
        adminReferralPanel.add(lblReferralSearchStatus);
        
        //defines btnAdminSortReferral properties
        btnAdminSortReferral.setLocation(850,410);
        btnAdminSortReferral.setSize(75,30);
        btnAdminSortReferral.setText("Sort");
        btnAdminSortReferral.setBackground(standardBlue);
        btnAdminSortReferral.setForeground(Color.WHITE);
        adminReferralPanel.add(btnAdminSortReferral);

        System.out.println("checkpoint 3");
        cbxSortReferralsParameter.setLocation(840,450);
        cbxSortReferralsParameter.setSize(100,25);
        adminReferralPanel.add(cbxSortReferralsParameter);
        
        sortReferralMethodGroup.add(rbReferralSortAscending);
        sortReferralMethodGroup.add(rbReferralSortDescending);
        
        rbReferralSortAscending.setLocation(845,490);
        rbReferralSortAscending.setSize(100,25);
        rbReferralSortAscending.setBackground(nhsGrey);
        adminReferralPanel.add(rbReferralSortAscending);
        
        rbReferralSortDescending.setLocation(845,530);
        rbReferralSortDescending.setSize(100,25);
        rbReferralSortDescending.setBackground(nhsGrey);
        adminReferralPanel.add(rbReferralSortDescending);
        
        System.out.println("checkpoint 4");
        //defines btnAdminAddReferral properties
        btnAdminAddReferral.setLocation(80,405);
        btnAdminAddReferral.setSize(100,40);
        btnAdminAddReferral.setText("Add");
        btnAdminAddReferral.setBackground(standardBlue);
        btnAdminAddReferral.setForeground(Color.WHITE);
        adminReferralPanel.add(btnAdminAddReferral);

        //defines btnAdminUpdateReferral properties
        btnAdminUpdateReferral.setLocation(80,481);
        btnAdminUpdateReferral.setSize(100,40);
        btnAdminUpdateReferral.setText("Update");
        btnAdminUpdateReferral.setBackground(standardBlue);
        btnAdminUpdateReferral.setForeground(Color.WHITE);

        //defines btnAdminDeleteReferral properties
        btnAdminDeleteReferral.setLocation(80,560);
        btnAdminDeleteReferral.setSize(100,40);
        btnAdminDeleteReferral.setText("Delete");
        btnAdminDeleteReferral.setBackground(standardBlue);
        btnAdminDeleteReferral.setForeground(Color.WHITE);

        System.out.println("checkpoint 5");
        if (loggedInUserIsAdmin == true)
        {
            adminReferralPanel.add(btnAdminUpdateReferral);
            adminReferralPanel.add(btnAdminDeleteReferral);
        }

        //defines btnBackARl properties
        btnBackARl.setLocation(100,120);
        btnBackARl.setSize(70,25);
        btnBackARl.setText("⬅");
        btnBackARl.setBackground(standardBlue);
        btnBackARl.setForeground(Color.WHITE);
        adminReferralPanel.add(btnBackARl);

        //defines lblNumberOfIncompleteReferrals properties
        lblNumberOfIncompleteReferrals.setLocation(900,150);
        lblNumberOfIncompleteReferrals.setSize(125,25);
        lblNumberOfIncompleteReferrals.setText("Incomplete Referrals:");
        lblNumberOfIncompleteReferrals.setOpaque(true);
        lblNumberOfIncompleteReferrals.setBackground(nhsGrey);
        lblNumberOfIncompleteReferrals.setBorder(BorderFactory.createLineBorder(Color.BLACK,1));
        adminReferralPanel.add(lblNumberOfIncompleteReferrals);
        System.out.println("checkpoint 5.1");
        
        //defines tfIncompleteReferrals properties and functionality
        tfIncompleteReferrals.setLocation(1050,150);
        tfIncompleteReferrals.setSize(30,25);
        referralList.readReferralDataFromFile();
        tfIncompleteReferrals.setText(referralList.searchByReferralDone() + "");

        adminReferralPanel.add(tfIncompleteReferrals);
        System.out.println("checkpoint 5.2");
        //defines lblOldestReferral properties
        lblOldestReferral.setLocation(900,200);
        lblOldestReferral.setSize(100,25);
        lblOldestReferral.setText("Oldest Referral:");
        lblOldestReferral.setOpaque(true);
        lblOldestReferral.setBackground(nhsGrey);
        lblOldestReferral.setBorder(BorderFactory.createLineBorder(Color.BLACK,1));
        adminReferralPanel.add(lblOldestReferral);
        System.out.println("checkpoint 5.3");
        
        //defines tfOldestReferral properties
        tfOldestReferral.setLocation(1050,200);
        tfOldestReferral.setSize(50,25);
        referralList.sortByDateAscending();
        tfOldestReferral.setText(referralList.allReferral[0].referralID); //#add result
        adminReferralPanel.add(tfOldestReferral);
        System.out.println("checkpoint 5.4");
        
        //defines lblUrgent3Referrals properties
        lblUrgent3Referrals.setLocation(900,250);
        lblUrgent3Referrals.setSize(115,25);
        lblUrgent3Referrals.setText("Top 3 Most urgent:");
        lblUrgent3Referrals.setOpaque(true);
        lblUrgent3Referrals.setBackground(nhsGrey);
        lblUrgent3Referrals.setBorder(BorderFactory.createLineBorder(Color.BLACK,1));
        adminReferralPanel.add(lblUrgent3Referrals);
        System.out.println("checkpoint 5.5");
        
        //defined urgent Referral textfield properties and functionality
        System.out.println("checkpoint 6");
        String[] splitData = referralList.findFirst3ReferralUrgent().split(","); // iterate through each and find first 3 'not done' and RED referrals
        System.out.println("checkpoint 6.1");
        tfUrgentReferralID1.setLocation(1000,285);
        tfUrgentReferralID1.setSize(100,25);
        tfUrgentReferralID1.setText(splitData[1] + "");
        adminReferralPanel.add(tfUrgentReferralID1);
        
        System.out.println("checkpoint 6.2");
        tfUrgentReferralID2.setLocation(1000,320);
        tfUrgentReferralID2.setSize(100,25);
        tfUrgentReferralID2.setText(splitData[2]);
        adminReferralPanel.add(tfUrgentReferralID2);

        tfUrgentReferralID3.setLocation(1000,355);
        tfUrgentReferralID3.setSize(100,25);
        tfUrgentReferralID3.setText(splitData[3]);
        adminReferralPanel.add(tfUrgentReferralID3);
        System.out.println("checkpoint 7");
        
        // notification panel properties
        adminReferralNotificationPanel.setLocation(0,700);
        adminReferralNotificationPanel.setSize(400,25);
        adminReferralNotificationPanel.setBackground(Color.WHITE);
        adminReferralNotificationPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK,1));
        adminReferralPanel.add(adminReferralNotificationPanel);
        System.out.println("checkpoint 8");

        //notification area label properties
        lblAdminReferralNotificationArea.setLocation(1,1);
        lblAdminReferralNotificationArea.setSize(398,23);
        lblAdminReferralNotificationArea.setText(lblAdminMenuNotificationArea.getText());
        lblAdminReferralNotificationArea.setOpaque(true);
        lblAdminReferralNotificationArea.setText(currentNotification);
        lblAdminReferralNotificationArea.setBackground(Color.WHITE);
        lblAdminReferralNotificationArea.setHorizontalAlignment(SwingConstants.LEFT);
        adminReferralNotificationPanel.add(lblAdminReferralNotificationArea);        
        System.out.println("checkpoint 9");
        adminReferralPanel.setBackground(nhsGrey);
        
        adminReferralPanel.revalidate();
        adminReferralPanel.repaint();
        
        adminReferralBannerPanel.revalidate();
        adminReferralBannerPanel.repaint();
        
        System.out.println("end of component method");
    }

    /**
     * allows for back button to work for staff referral screen
     */
    public void btnBackARlFunctionality()
    {
        cardLayout.show(cardPanel, "adminMenuPanel");
    }

    /**
     * removes rows from referral table
     */
    public void removeAllAdminReferralRows()
    {
        System.out.println("removes all referral rows");
        int numOfRows = adminReferralModel.getRowCount(); // gets number of rows from table
        numOfRows = numOfRows - 1; // removes 1 from numOfRows
        for (int i=numOfRows; i>=0;i--)
        {
            adminReferralModel.removeRow(i); // removes row from table
        }
    }

    /**
     *  adds rows to referral table
     */
    public void addAllAdminReferralRows()
    {
        System.out.println("add all admin rows");
        int numberOfReferrals = referralList.totalReferral; // retrives number of referrals
        for(int i=0; i<numberOfReferrals; i++)
        {
            Referral tempAR = new Referral();
            tempAR = referralList.allReferral[i];
            String[] tempReferralData = new String[6];
            // adds values to temporary array to be added to model
            tempReferralData[0] = tempAR.referralID;
            tempReferralData[1] = tempAR.referralNhsID;
            tempReferralData[2] = tempAR.referralReferrerID;
            tempReferralData[3] = tempAR.referralDate;
            tempReferralData[4] = tempAR.referralRAG;
            tempReferralData[5] = tempAR.referralDone;

            adminReferralModel.addRow(tempReferralData);
        }
    }

    /**
     * resets referral Table
     */
    public void adminReferralResetTable_Click()
    {
        System.out.println("Reset referral table");
        removeAllAdminReferralRows(); // calls method to remove all rows

        referralList.readReferralDataFromFile(); // calls method to read data from file

        addAllAdminReferralRows(); // calls method to add rows to table

        lblAdminReferralNotificationArea.setText("Reset referral table");
        currentNotification = ("Reset referral table");
        lblReferralSearchStatus.setBackground(Color.WHITE);
    }

    /**
     * searches referral table for matching value
     */
    public void adminReferralSearchTable_Click()
    {
        String error;

        String searchReferral = JOptionPane.showInputDialog("Search Referral ID:").trim();
        System.out.println("search referral start: " + System.nanoTime());
        System.out.println(searchReferral);
        error = val.LengthCheckError(searchReferral, "SearchValue");
        System.out.println(error);

        // compares each iterative item in allStaff array and compares to search term - if a match is found then the index is recorded
        if (error == null)
        {
            int foundAtArrayLocation = referralList.searchByReferralID(searchReferral);
            System.out.println(foundAtArrayLocation);
            if (foundAtArrayLocation == -1)
            {
                JOptionPane.showMessageDialog(null,"Record not found");
            }
            else
            {
                removeAllAdminReferralRows();

                // assigns value to array to add to model
                String[] tempReferralSearchValue = new String[6];
                tempReferralSearchValue[0] = referralList.allReferral[foundAtArrayLocation].referralID;
                tempReferralSearchValue[1] = referralList.allReferral[foundAtArrayLocation].referralNhsID;
                tempReferralSearchValue[2] = referralList.allReferral[foundAtArrayLocation].referralReferrerID;
                tempReferralSearchValue[3] = referralList.allReferral[foundAtArrayLocation].referralDate;
                tempReferralSearchValue[4] = referralList.allReferral[foundAtArrayLocation].referralRAG;
                tempReferralSearchValue[5] = referralList.allReferral[foundAtArrayLocation].referralDone;

                adminReferralModel. addRow(tempReferralSearchValue);
                System.out.println("search referral end: " + System.nanoTime());
                lblAdminReferralNotificationArea.setText("Searched referral table for referral ID: " + searchReferral);
                currentNotification = ("Searched referral table for referral ID: " + searchReferral);
                lblReferralSearchStatus.setBackground(Color.GREEN);
            }
        }
        else
        {
            if (searchReferral.equals(""))
            {
                JOptionPane.showInputDialog(error).trim();
                error = val.LengthCheckError(searchReferral, "SearchValue");

                // compares each iterative item in allStaff array and compares to search term - if a match is found then the index is recorded
                int foundAtArrayLocation = referralList.searchByReferralID(searchReferral);
                System.out.println(foundAtArrayLocation);
                if (foundAtArrayLocation == -1)
                {
                    JOptionPane.showMessageDialog(null,"Record not found");
                }
                else
                {
                    removeAllAdminReferralRows();

                    // assigns value to array to add to model
                    String[] tempReferralSearchValue = new String[6];
                    tempReferralSearchValue[0] = referralList.allReferral[foundAtArrayLocation].referralID;
                    tempReferralSearchValue[1] = referralList.allReferral[foundAtArrayLocation].referralNhsID;
                    tempReferralSearchValue[2] = referralList.allReferral[foundAtArrayLocation].referralReferrerID;
                    tempReferralSearchValue[3] = referralList.allReferral[foundAtArrayLocation].referralDate;
                    tempReferralSearchValue[4] = referralList.allReferral[foundAtArrayLocation].referralRAG;
                    tempReferralSearchValue[5] = referralList.allReferral[foundAtArrayLocation].referralDone;

                    adminPatientModel. addRow(tempReferralSearchValue);
                    System.out.println("search referral end: " + System.nanoTime());
                    lblAdminReferralNotificationArea.setText("Searched referral table for referral ID: " + searchReferral);
                    currentNotification = ("Searched referral table for referral ID: " + searchReferral);
                    lblReferralSearchStatus.setBackground(Color.GREEN);
                }   
            }
            else
            {
                JOptionPane.showMessageDialog(null, error);
            }
        }
    }


    int adminReferralSortDoubleClick = 0;
    /**
     * sorts referral Table
     */
    public void adminReferralSortTable_Click()
    {
        removeAllAdminReferralRows();

        //determines what the selected parameter is and if its for ascending or descending
        if(cbxSortReferralsParameter.getSelectedItem().equals("NHS ID"))
        {
            if (rbReferralSortDescending.isSelected())
            {
                referralList.sortByReferralNhsIDDescending();
            }
            else if (rbReferralSortAscending.isSelected())
            {
                referralList.sortByReferralNhsIDAscending();
            }
        }
        
        //determines what the selected parameter is and if its for ascending or descending
        if(cbxSortReferralsParameter.getSelectedItem().equals("Date"))
        {
            if (rbReferralSortDescending.isSelected())
            {
                referralList.sortByDateDescending();
            }
            else if (rbReferralSortAscending.isSelected())
            {
                referralList.sortByDateAscending();
            }
        }

        addAllAdminReferralRows();
    }

    /**
     * defines properties of addingReferralWindow
     */
    public void addingReferralFrame()
    {
        addingReferralWindow.setLayout(new GridLayout(1,1));
        addingReferralWindow.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        addingReferralWindow.setSize(700,600);
        addingReferralWindow.setLocation(700,200);

        addingReferralComponents(); // calls method to set components 

        addingReferralWindow.add(addingReferralPanel); // adds panel to window

        addingReferralWindow.setVisible(true); // makes window visible
    }

    /**
     * defines properties of addingReferralWindow components
     */
    public void addingReferralComponents()
    {
        addingReferralPanel.removeAll();
        
        String referralIDTemp = idg.referralIDGenerator();
        System.out.println(referralIDTemp);
        String referralIDAutoFill = referralList.compareReferralID(referralIDTemp);

        //lblReferralID properties
        lblReferralID.setLocation(100,50);
        lblReferralID.setSize(100,25);
        lblReferralID.setText("Referral ID:");
        lblReferralID.setOpaque(true);
        lblReferralID.setBackground(nhsGrey);
        addingReferralPanel.add(lblReferralID);

        // tfReferralIDInput properties
        tfReferralIDInput.setLocation(225,50);
        tfReferralIDInput.setSize(200,25);
        tfReferralIDInput.setText(referralIDAutoFill);
        addingReferralPanel.add(tfReferralIDInput);

        // lblReferralNhsID properties
        lblReferralNhsID.setLocation(100,100);
        lblReferralNhsID.setSize(100,25);
        lblReferralNhsID.setText("NHS ID:");
        lblReferralNhsID.setOpaque(true);
        lblReferralNhsID.setBackground(nhsGrey);
        addingReferralPanel.add(lblReferralNhsID);

        // tfReferralNhsIDInput properties
        tfReferralNhsIDInput.setLocation(225,100);
        tfReferralNhsIDInput.setSize(200,25);
        addingReferralPanel.add(tfReferralNhsIDInput);

        // lblReferralReferrerID properties
        lblReferralReferrerID.setLocation(100,150);
        lblReferralReferrerID.setSize(100,25);
        lblReferralReferrerID.setText("Referrer ID:");
        lblReferralReferrerID.setOpaque(true);
        lblReferralReferrerID.setBackground(nhsGrey);
        addingReferralPanel.add(lblReferralReferrerID);

        // tfReferralReferrerIDInput properties
        tfReferralReferrerIDInput.setLocation(225,150);
        tfReferralReferrerIDInput.setSize(200,25);
        addingReferralPanel.add(tfReferralReferrerIDInput);

        // lblReferralDate properties
        lblReferralDate.setLocation(100,200);
        lblReferralDate.setSize(100,25);
        lblReferralDate.setText("Referral Date:");
        lblReferralDate.setOpaque(true);
        lblReferralDate.setBackground(nhsGrey);
        addingReferralPanel.add(lblReferralDate);

        // tfReferralDateInput properties
        tfReferralDateInput.setLocation(225,200);
        tfReferralDateInput.setSize(200,25);
        addingReferralPanel.add(tfReferralDateInput);

        // lblReferralRAG properties
        lblReferralRAG.setLocation(100,250);
        lblReferralRAG.setSize(100,25);
        lblReferralRAG.setText("RAG Rating:");
        lblReferralRAG.setOpaque(true);
        lblReferralRAG.setBackground(nhsGrey);
        addingReferralPanel.add(lblReferralRAG);

        // tfReferralRAGInput properties
        cbxReferralRAG.setLocation(225,250);
        cbxReferralRAG.setSize(200,25);
        addingReferralPanel.add(cbxReferralRAG);


        if (addReferralButtonPressed == true)
        {
                       
            
            // btnAddReferralItems properties
            btnAddReferralItems.setLocation(275,325);
            btnAddReferralItems.setSize(100,50);
            btnAddReferralItems.setText("Save");
            btnAddReferralItems.setBackground(standardGreen);
            addingReferralPanel.add(btnAddReferralItems);

            
            tfReferralNhsIDInput.setText("");
            tfReferralReferrerIDInput.setText("");
            tfReferralDateInput.setText("");
            cbxReferralRAG.setSelectedItem("Please Select");
            
            addingReferralPanel.revalidate();
            addingReferralPanel.repaint();
        }
        else
        {
            
            
            // lblReferralDone properties
            lblReferralDone.setLocation(100,300);
            lblReferralDone.setSize(100,25);
            lblReferralDone.setText("Completed?");
            lblReferralDone.setOpaque(true);
            lblReferralDone.setBackground(nhsGrey);
            addingReferralPanel.add(lblReferralDone);

            // Check box properties
            ReferralCompletionGroup.add(cbReferralComplete);
            ReferralCompletionGroup.add(cbReferralIncomplete);

            cbReferralComplete.setLocation(225,300);
            cbReferralComplete.setSize(100,25);
            cbReferralComplete.setText("Done");
            addingReferralPanel.add(cbReferralComplete);

            cbReferralIncomplete.setLocation(375,300);
            cbReferralIncomplete.setSize(100,25);
            cbReferralIncomplete.setText("Not Done");
            addingReferralPanel.add(cbReferralIncomplete);

            selectedReferralUpdateRow = adminReferralDemoTable.getSelectedRow();
            String tempID = (String) adminReferralDemoTable.getValueAt(selectedReferralUpdateRow, 0);
            System.out.println(tempID);
            int selectedReferralRowID = referralList.searchByReferralID(tempID);
            Referral tempUpdateReferral = referralList.allReferral[selectedReferralRowID];

            tfReferralIDInput.setText(tempUpdateReferral.referralID);
            tfReferralNhsIDInput.setText(tempUpdateReferral.referralNhsID);
            tfReferralReferrerIDInput.setText(tempUpdateReferral.referralReferrerID);
            tfReferralDateInput.setText(tempUpdateReferral.referralDate);
            cbxReferralRAG.setSelectedItem("Please Select");

            btnUpdateReferralItems.setLocation(275,425);
            btnUpdateReferralItems.setSize(100,50);
            btnUpdateReferralItems.setText("Update");
            btnUpdateReferralItems.setBackground(standardGreen);
            addingReferralPanel.add(btnUpdateReferralItems);
            
            addingReferralPanel.revalidate();
            addingReferralPanel.repaint();
        }

        // lblError properties
        lblReferralError.setSize(200,25);
        lblReferralError.setOpaque(true);
        lblReferralError.setBackground(nhsGrey);
        addingReferralPanel.add(lblReferralError);

        addingReferralPanel.setBackground(nhsGrey);
    }

    /**
     * adds a new record to table
     */
    public void addingReferralValues()
    {
        System.out.println("add referral start: " + System.nanoTime());

        // takes input
        String referralID = tfReferralIDInput.getText().trim();
        String referralNhsID = tfReferralNhsIDInput.getText().trim();
        String referralReferrerID = tfReferralReferrerIDInput.getText().trim();
        String referralDate = tfReferralDateInput.getText().trim();
        String referralRAG = cbxReferralRAG.getSelectedItem() + "";
        String referralDone = "Not Done";

        String addReferralError;

        //validates input
        addReferralError = val.PresenceCheckError(referralID, "referralID");
        if (addReferralError!= null)
        {
            lblReferralError.setText(addReferralError);
            lblReferralError.setLocation(450,50);
            return;
        }
        addReferralError = val.PresenceCheckError(referralNhsID, "referralNhsID");
        if (addReferralError!= null)
        {
            lblReferralError.setText(addReferralError);
            lblReferralError.setLocation(450,100);
            return;
        }
        addReferralError = val.PresenceCheckError(referralReferrerID,"referralReferrerID");
        if (addReferralError!= null)
        {
            lblReferralError.setText(addReferralError);
            lblReferralError.setLocation(450,150);
            return;
        }
        addReferralError = val.PresenceCheckError(referralDate, "referralDate");
        if (addReferralError!= null)
        {
            lblReferralError.setText(addReferralError);
            lblReferralError.setLocation(450,200);
            return;
        }

        addReferralError = val.PresenceCheckError(referralRAG, "referralRAG");
        if (addReferralError!= null)
        {
            lblReferralError.setText(addReferralError);
            lblReferralError.setLocation(450,200);
            return;
        }

        addReferralError = val.dateLengthCheckError(referralDate, "referralDate");
        if (addReferralError != null)
        {
            lblReferralError.setText(addReferralError);
            lblReferralError.setLocation(450,200);
            return;
        }
        
        if (referralRAG.equals("Please Select"))
        {
            lblReferralError.setText("Please select a RAG rating");
            lblReferralError.setLocation(450,200);
            return;
        }

        // adds input value to Referral class
        referral.referralID = referralID;
        referral.referralNhsID = referralNhsID;
        referral.referralReferrerID = referralReferrerID;
        referral.referralDate = referralDate;
        referral.referralRAG = referralRAG;
        referral.referralDone = referralDone;

        referralList.addReferralToList(referral);
        referralList.writeReferralDataToFile();
        adminReferralResetTable_Click();

        //clears value of text field to reset for next input.
        tfReferralIDInput.setText("");
        tfReferralNhsIDInput.setText("");
        tfReferralReferrerIDInput.setText("");
        tfReferralDateInput.setText("");
        cbxReferralRAG.setSelectedItem("Please Select");
        lblReferralError.setText("");

        lblAdminReferralNotificationArea.setText("Added new referral");
        currentNotification = ("Added new referral");
        System.out.println("add referral end: " + System.nanoTime());
        addingReferralWindow.dispose();
    }

    /**
     * takes the values in the update window text fields, validates and (if successful)
     * updates the record and rewrite the file
     */ 
    public void updatingReferralValues()
    {
        System.out.println("update referral start: " + System.nanoTime());
        // takes input
        String referralID = tfReferralIDInput.getText().trim();
        String referralNhsID = tfReferralNhsIDInput.getText().trim();
        String referralReferrerID = tfReferralReferrerIDInput.getText().trim();
        String referralDate = tfReferralDateInput.getText().trim();
        String referralRAG = cbxReferralRAG.getSelectedItem() + "";
        String referralDone;
        // determines what the selected item is and assigns the correct value to the variable to be validated
        if (cbReferralComplete.isSelected())
        {
            referralDone = "Done";
        }
        else
        {
            referralDone = "Not Done";
        }

        String updatingReferralError;

        //validates input
        updatingReferralError = val.PresenceCheckError(referralID, "referralID");
        if (updatingReferralError!= null)
        {
            lblReferralError.setText(updatingReferralError);
            lblReferralError.setLocation(450,50);
            return;
        }
        updatingReferralError = val.PresenceCheckError(referralNhsID, "referralNhsID");
        if (updatingReferralError!= null)
        {
            lblReferralError.setText(updatingReferralError);
            lblReferralError.setLocation(450,100);
            return;
        }
        updatingReferralError = val.PresenceCheckError(referralReferrerID,"referralReferrerID");
        if (updatingReferralError!= null)
        {
            lblReferralError.setText(updatingReferralError);
            lblReferralError.setLocation(450,150);
            return;
        }
        updatingReferralError = val.PresenceCheckError(referralDate, "referralDate");
        if (updatingReferralError!= null)
        {
            lblReferralError.setText(updatingReferralError);
            lblReferralError.setLocation(450,200);
            return;
        }
        updatingReferralError = val.PresenceCheckError(referralRAG, "referralRAG");
        if (updatingReferralError!= null)
        {
            lblReferralError.setText(updatingReferralError);
            lblReferralError.setLocation(450,200);
            return;
        }
        
        updatingReferralError = val.dateLengthCheckError(referralDate, "updatingReferralError");
        if (updatingReferralError != null)
        {
            lblReferralError.setText(updatingReferralError);
            lblReferralError.setLocation(450,200);
            return;
        }
        
        if (referralRAG.equals("Please Select"))
        {
            lblReferralError.setText("you have not selected a RAG rating");
            lblReferralError.setLocation(450,200);
            return;
        }

        // adds input value to Referral class
        Referral tempReferral = new Referral();
        tempReferral.referralID = referralID;
        tempReferral.referralNhsID = referralNhsID;
        tempReferral.referralReferrerID = referralReferrerID;
        tempReferral.referralDate = referralDate;
        tempReferral.referralRAG = referralRAG;
        tempReferral.referralDone = referralDone;

        // overwrites the record in the file and then passes the row number into the update method in the referralList class which rewrites the file
        referralList.allReferral[selectedReferralUpdateRow] = tempReferral;
        referralList.updateReferralDataToFile(selectedReferralUpdateRow);
        adminReferralResetTable_Click();

        //clears value of text field to reset for next input.
        tfReferralIDInput.setText("");
        tfReferralNhsIDInput.setText("");
        tfReferralReferrerIDInput.setText("");
        tfReferralDateInput.setText("");
        cbxReferralRAG.setSelectedItem("Please Select");
        cbReferralComplete.setSelected(false);
        cbReferralIncomplete.setSelected(false);
        lblReferralError.setText("");

        //updates notification centre
        lblAdminPatientNotificationArea.setText("Updated referral:" + referralID);
        currentNotification = ("Updated referral");
        System.out.println("update referral end: " + System.nanoTime());
        addingReferralWindow.dispose();
    }

    /**
     * deletes records from the file
     */
    public void adminReferralDeletePatient_Click()
    {
        int selectedRow = adminReferralDemoTable.getSelectedRow();

        referralList.deleteReferralDataFromFile(selectedRow);

        removeAllAdminReferralRows();

        adminReferralResetTable_Click();

        lblAdminReferralNotificationArea.setText("Deleted referral");
        currentNotification = ("Deleted referral");
    }

    ////////////////////Admin Referrer Screen//////////////////////////////
    /**
     * defines referrer screen properties
     */
    public void btnAdminReferrerScreen_Click()
    {
        cardLayout.show(cardPanel, "AdminReferrerPanel");

        //defines adminReferrerWindow properties
        adminWindow.setLayout(new GridLayout(1,1));
        adminWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        adminWindow.setSize(1200,765);
        adminWindow.setLocation(400,250);

        adminReferrerScreenComponents();

        adminWindow.add(adminReferrerPanel);

        adminWindow.setVisible(true);
    }

    /**
     * defines components for referrer screen
     */
    public void adminReferrerScreenComponents()
    {
        adminReferrerPanel.removeAll();
        adminReferrerBannerPanel.removeAll();
        
        //Banner Panel properties
        adminReferrerBannerPanel.setBackground(Color.WHITE);
        adminReferrerBannerPanel.setSize(950,100);
        adminReferrerBannerPanel.setLocation(250,0);
        adminReferrerBannerPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK,2));
        adminReferrerPanel.add(adminReferrerBannerPanel);

        //logo properties
        lblReferrerLogo.setIcon( new ImageIcon(nhsLogoPath));
        ImageIcon largeLogo = new ImageIcon(nhsLogoPath);
        Image largeLogoImg = largeLogo.getImage();
        Image smallLogoImg = largeLogoImg.getScaledInstance(250,100,0);
        ImageIcon smallLogo = new ImageIcon(smallLogoImg);
        lblReferrerLogo.setIcon(smallLogo);
        lblReferrerLogo.setIcon(smallLogo);
        lblReferrerLogo.setLocation(0,0);
        lblReferrerLogo.setSize(250,100);
        lblReferrerLogo.setOpaque(true);
        lblReferrerLogo.setBackground(nhsBlue);
        adminReferrerPanel.add(lblReferrerLogo);

        //lblAdminReferrerLabel properties
        lblAdminReferrerLabel.setLocation(890,75);
        lblAdminReferrerLabel.setSize(60,25);
        lblAdminReferrerLabel.setText("Admin");
        lblAdminReferrerLabel.setOpaque(true);
        lblAdminReferrerLabel.setVisible(loggedInUserIsAdmin);
        lblAdminReferrerLabel.setBackground(Color.WHITE);
        lblAdminReferrerLabel.setBorder(BorderFactory.createMatteBorder(0,0,2,2,Color.BLACK));

        //lblStaffReferrerLabel properties
        lblStaffReferrerLabel.setLocation(890,75);
        lblStaffReferrerLabel.setSize(60,25);
        lblStaffReferrerLabel.setText("Staff");
        lblStaffReferrerLabel.setOpaque(true);
        lblStaffReferrerLabel.setVisible(loggedInUserIsAdmin == false);
        lblStaffReferrerLabel.setBackground(Color.WHITE);
        lblStaffReferrerLabel.setBorder(BorderFactory.createMatteBorder(0,0,2,2,Color.BLACK));

        if (loggedInUserIsAdmin == true)
        {
            adminReferrerBannerPanel.add(lblAdminReferrerLabel);
        }
        else
        {
            adminReferrerBannerPanel.add(lblStaffReferrerLabel);
        }

        // defines lblAdminReferrer properties
        lblAdminReferrer.setLocation(0,1);
        lblAdminReferrer.setSize(320,99);
        lblAdminReferrer.setText("Referrers");
        lblAdminReferrer.setOpaque(false);
        lblAdminReferrer.setFont(WelcomeFont);
        lblAdminReferrer.setBackground(Color.WHITE);
        lblAdminReferrer.setBorder(BorderFactory.createMatteBorder(0,2,2,0,Color.BLACK));
        lblAdminReferrer.setVerticalAlignment(SwingConstants.TOP);
        adminReferrerBannerPanel.add(lblAdminReferrer);

        //btnAdminReferrerResetTable settings
        btnAdminReferrerResetTable.setLocation(250,150);
        btnAdminReferrerResetTable.setSize(100,25);
        btnAdminReferrerResetTable.setText("Reset");
        btnAdminReferrerResetTable.setBackground(standardBlue);
        btnAdminReferrerResetTable.setForeground(Color.WHITE);
        adminReferrerPanel.add(btnAdminReferrerResetTable);

        //btnAdminSearchReferrer settings
        btnAdminSearchReferrer.setLocation(375,150);
        btnAdminSearchReferrer.setSize(100,25);
        btnAdminSearchReferrer.setText("Search");
        btnAdminSearchReferrer.setBackground(standardBlue);
        btnAdminSearchReferrer.setForeground(Color.WHITE);
        adminReferrerPanel.add(btnAdminSearchReferrer);
        
        // defines lblReferrerSearchStatus properties
        lblReferrerSearchStatus.setLocation(421,140);
        lblReferrerSearchStatus.setSize(7,7);
        lblReferrerSearchStatus.setOpaque(true);
        lblReferrerSearchStatus.setBorder(BorderFactory.createMatteBorder(1,1,1,1,Color.BLACK));
        adminReferrerPanel.add(lblReferrerSearchStatus);

        //btnAdminSortReferrer settings
        btnAdminSortReferrer.setLocation(500,150);
        btnAdminSortReferrer.setSize(100,25);
        btnAdminSortReferrer.setText("Sort");
        btnAdminSortReferrer.setBackground(standardBlue);
        btnAdminSortReferrer.setForeground(Color.WHITE);
        adminReferrerPanel.add(btnAdminSortReferrer);

        //btnAdminAddReferrer settings
        btnAdminAddReferrer.setLocation(625,150);
        btnAdminAddReferrer.setSize(100,25);
        btnAdminAddReferrer.setText("Add");
        btnAdminAddReferrer.setBackground(standardBlue);
        btnAdminAddReferrer.setForeground(Color.WHITE);
        adminReferrerPanel.add(btnAdminAddReferrer);

        //btnAdminUpdateReferrer properties
        btnAdminUpdateReferrer.setLocation(750,150);
        btnAdminUpdateReferrer.setSize(100,25);
        btnAdminUpdateReferrer.setText("Update");
        btnAdminUpdateReferrer.setBackground(standardBlue);
        btnAdminUpdateReferrer.setForeground(Color.WHITE);

        if (loggedInUserIsAdmin == true)
        {
            adminReferrerPanel.add(btnAdminDeleteReferrer);
            adminReferrerPanel.add(btnAdminUpdateReferrer);
        }

        //btnAdminDeleteReferrer settings
        btnAdminDeleteReferrer.setLocation(875,150);
        btnAdminDeleteReferrer.setSize(100,25);
        btnAdminDeleteReferrer.setText("Delete");
        btnAdminDeleteReferrer.setBackground(standardBlue);
        btnAdminDeleteReferrer.setForeground(Color.WHITE);

        
        //defines btnBackARr properties
        btnBackARr.setLocation(100,120);
        btnBackARr.setSize(70,25);
        btnBackARr.setText("⬅");
        btnBackARr.setBackground(standardBlue);
        btnBackARr.setForeground(Color.WHITE);
        adminReferrerPanel.add(btnBackARr);

        //adds panel to table
        adminReferrerDemoTableScroll.setSize(700,350); 
        adminReferrerDemoTableScroll.setLocation(250,200); 
        adminReferrerPanel.add(adminReferrerDemoTableScroll);
        adminReferrerResetTable_Click();

        // notification panel properties
        adminReferrerNotificationPanel.setLocation(0,700);
        adminReferrerNotificationPanel.setSize(400,25);
        adminReferrerNotificationPanel.setBackground(Color.WHITE);
        adminReferrerNotificationPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK,1));
        adminReferrerPanel.add(adminReferrerNotificationPanel);

        //notification area label properties
        lblAdminReferrerNotificationArea.setLocation(1,1);
        lblAdminReferrerNotificationArea.setSize(398,23);
        lblAdminReferrerNotificationArea.setText(lblAdminMenuNotificationArea.getText());
        lblAdminReferrerNotificationArea.setOpaque(true);
        lblAdminReferrerNotificationArea.setText(currentNotification);
        lblAdminReferrerNotificationArea.setBackground(Color.WHITE);
        lblAdminReferrerNotificationArea.setHorizontalAlignment(SwingConstants.LEFT);
        adminReferrerNotificationPanel.add(lblAdminReferrerNotificationArea);

        adminReferrerPanel.revalidate();
        adminReferrerPanel.repaint();
        
        adminReferrerBannerPanel.revalidate();
        adminReferrerBannerPanel.repaint();
        
        adminReferrerPanel.setBackground(nhsGrey);
    }

    /**
     * allows for back button to work for admin referrer screen
     */
    public void btnBackARrFunctionality()
    {
        cardLayout.show(cardPanel, "adminMenuPanel");
    }

    /**
     * removes rows from table
     */
    public void removeAllAdminReferrerRows()
    {
        int numOfRows = adminReferrerModel.getRowCount();
        numOfRows = numOfRows - 1;
        for (int i=numOfRows; i>=0;i--)
        {
            adminReferrerModel.removeRow(i);
        }
    }

    /**
     * adds rows to table
     */
    public void adminReferrerAddAllRows()
    {
        int numberOfReferrers = ReferrerList.totalReferrer;
        for(int i=0; i<numberOfReferrers; i++)
        {
            Referrer tempRe = new Referrer();
            tempRe = ReferrerList.allReferrer[i];
            String[] tempReferrerData = new String[7];
            tempReferrerData[0] = tempRe.referrerID;
            tempReferrerData[1] = tempRe.referrerForename;
            tempReferrerData[2] = tempRe.referrerSurname;
            tempReferrerData[3] = tempRe.referrerRole;
            tempReferrerData[4] = tempRe.referrerTitle;
            tempReferrerData[5] = tempRe.referrerHospital;
            tempReferrerData[6] = tempRe.referrerDepartment;

            adminReferrerModel.addRow(tempReferrerData);
        }
    }

    /**
     * resets the table
     */
    public void adminReferrerResetTable_Click()
    {
        removeAllAdminReferrerRows();

        ReferrerList.readReferrerDataFromFile();

        adminReferrerAddAllRows();

        lblAdminReferrerNotificationArea.setText("Reset Table");
        currentNotification = ("Reset Table");
        lblReferrerSearchStatus.setBackground(Color.WHITE);
    }

    /**
     * Searches table for specific value
     */
    public void adminReferrerSearchTable_Click()
    {
        String error;

        String searchReferrer = JOptionPane.showInputDialog("Search Referrer ID:").trim();
        System.out.println("search referrer start: " + System.nanoTime());
        System.out.println(searchReferrer);
        error = val.LengthCheckError(searchReferrer, "SearchValue");
        System.out.println(error);

        // compares each iterative item in allStaff array and compares to search term - if a match is found then the index is recorded
        if (error == null)
        {
            int foundAtArrayLocation = PatientList.searchByPatientID(searchReferrer);
            System.out.println(foundAtArrayLocation);
            if (foundAtArrayLocation == -1)
            {
                JOptionPane.showMessageDialog(null,"Record not found");
            }
            else
            {
                removeAllAdminReferrerRows();

                // assigns value to array to add to model
                String[] tempReferrerSearchValue = new String[7];
                tempReferrerSearchValue[0] = ReferrerList.allReferrer[foundAtArrayLocation].referrerID;
                tempReferrerSearchValue[1] = ReferrerList.allReferrer[foundAtArrayLocation].referrerForename;
                tempReferrerSearchValue[2] = ReferrerList.allReferrer[foundAtArrayLocation].referrerSurname;
                tempReferrerSearchValue[3] = ReferrerList.allReferrer[foundAtArrayLocation].referrerRole;
                tempReferrerSearchValue[4] = ReferrerList.allReferrer[foundAtArrayLocation].referrerTitle;
                tempReferrerSearchValue[5] = ReferrerList.allReferrer[foundAtArrayLocation].referrerHospital;
                tempReferrerSearchValue[6] = ReferrerList.allReferrer[foundAtArrayLocation].referrerDepartment;

                adminPatientModel. addRow(tempReferrerSearchValue);
                System.out.println("search referrer end: " + System.nanoTime());
                lblAdminReferrerNotificationArea.setText("Searched referrer table for referrer ID: " + searchReferrer);
                currentNotification = ("Searched referrer table for referrer ID: " + searchReferrer);
                lblReferrerSearchStatus.setBackground(Color.GREEN);
            }
        }
        else
        {
            if (searchReferrer.equals(""))
            {
                JOptionPane.showInputDialog(error).trim();
                error = val.LengthCheckError(searchReferrer, "SearchValue");

                // compares each iterative item in allStaff array and compares to search term - if a match is found then the index is recorded
                if (error == null)
                {
                    int foundAtArrayLocation = ReferrerList.searchByReferrerID(searchReferrer);
                    System.out.println(foundAtArrayLocation);
                    if (foundAtArrayLocation == -1)
                    {
                        JOptionPane.showMessageDialog(null,"Record not found");
                    }
                    else
                    {
                        removeAllAdminReferrerRows();

                        // assigns value to array to add to model
                        String[] tempReferrerSearchValue = new String[7];
                        tempReferrerSearchValue[0] = ReferrerList.allReferrer[foundAtArrayLocation].referrerID;
                        tempReferrerSearchValue[1] = ReferrerList.allReferrer[foundAtArrayLocation].referrerForename;
                        tempReferrerSearchValue[2] = ReferrerList.allReferrer[foundAtArrayLocation].referrerSurname;
                        tempReferrerSearchValue[3] = ReferrerList.allReferrer[foundAtArrayLocation].referrerRole;
                        tempReferrerSearchValue[4] = ReferrerList.allReferrer[foundAtArrayLocation].referrerTitle;
                        tempReferrerSearchValue[5] = ReferrerList.allReferrer[foundAtArrayLocation].referrerHospital;
                        tempReferrerSearchValue[6] = ReferrerList.allReferrer[foundAtArrayLocation].referrerDepartment;

                        adminPatientModel. addRow(tempReferrerSearchValue);
                        System.out.println("search referrer end: " + System.nanoTime());
                        lblAdminReferrerNotificationArea.setText("Searched referrer table for referrer ID: " + searchReferrer);
                        currentNotification = ("Searched referrer table for referrer ID: " + searchReferrer);
                        lblReferrerSearchStatus.setBackground(Color.GREEN);
                    }
                }
                else
                {
                    JOptionPane.showMessageDialog(null, error);
                }
            }
        }
    }

    /**
     * Sorts the table in ascending or descending order of surname
     */
    public void adminReferrerSortTable_Click()
    {
        removeAllAdminReferrerRows();

        if (referrerSortDoubleClick == false)
        {
            ReferrerList.sortBySurnameDescending();
            referrerSortDoubleClick = true;
        }
        else if (referrerSortDoubleClick == true)
        {
            ReferrerList.sortBySurnameAscending();
            referrerSortDoubleClick = false;
        }

        adminReferrerAddAllRows();
    }

    /**
     * Adds a new record
     */
    public void adminReferrerAdd_Click()
    {
        // Takes input for new record
        String referrerID = JOptionPane.showInputDialog("What is the Referrer ID?");
        String referrerForename = JOptionPane.showInputDialog("What is the First Name?");
        String referrerSurname = JOptionPane.showInputDialog("What is the Surname?");
        String referrerRole = JOptionPane.showInputDialog("What is their Role?");
        String referrerTitle = JOptionPane.showInputDialog("What is their title");
        String referrerHospital = JOptionPane.showInputDialog("What is their hospital?");
        String referrerDepartment = JOptionPane.showInputDialog("What is their department");

        // validates the input
        referrerID = val.PresenceCheckError(referrerID, "referrerID");
        referrerForename = val.PresenceCheckError(referrerForename, "referrerForename");
        referrerSurname = val.PresenceCheckError(referrerSurname,"referrerSurname");
        referrerRole = val.PresenceCheckError(referrerRole, "referrerRole");
        referrerTitle = val.PresenceCheckError(referrerTitle, "referrerTitle");
        referrerHospital = val.PresenceCheckError(referrerHospital,"referrerHospital");
        referrerDepartment = val.PresenceCheckError(referrerDepartment, "referrerDepartment");

        //adds to Referrer Variables
        Referrer referrer = new Referrer();
        referrer.referrerID = referrerID;
        referrer.referrerForename = referrerForename;
        referrer.referrerSurname = referrerSurname;
        referrer.referrerRole = referrerRole;
        referrer.referrerTitle = referrerTitle;
        referrer.referrerHospital = referrerHospital;
        referrer.referrerDepartment = referrerDepartment;

        ReferrerList.addReferrerToList(referrer);

        ReferrerList.writeReferrerDataToFile();

        adminReferrerResetTable_Click();

        lblAdminReferrerNotificationArea.setText("Added new referrer");
        currentNotification = ("Added new referrer");
    }

    /**
     * deletes a record
     */
    public void adminReferrerDelete_Click()
    {
        int selectedRow = adminReferrerDemoTable.getSelectedRow();

        ReferrerList.deleteReferrerDataFromFile(selectedRow);

        removeAllAdminReferrerRows();

        adminReferrerResetTable_Click();

        lblAdminReferrerNotificationArea.setText("Deleted referrer");
        currentNotification = ("Deleted Referrer");
    }

    /**
     * defines properties of addingReferrerWindow
     */
    public void addingReferrersFrame()
    {
        addingReferrerWindow.setLayout(new GridLayout(1,1));
        addingReferrerWindow.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        addingReferrerWindow.setSize(700,600);
        addingReferrerWindow.setLocation(700,200);

        addingReferrerComponents(); // calls method to set components 

        addingReferrerWindow.add(addingReferrerPanel); // adds panel to window

        addingReferrerWindow.setVisible(true); // makes window visible
    }

    /**
     * defines properties of addingReferrerWindow properties
     */
    public void addingReferrerComponents()
    {
        addingReferrerPanel.removeAll();
        
        String referrerIDTemp = idg.referrerIDGenerator();
        ReferrerList.compareReferrerID(referrerIDTemp);

        try
        {
            BufferedReader br = new BufferedReader(new FileReader("ReferrerData.txt"));
            String tempString = br.readLine();
            while(tempString != null)
            {
                String DecryptedData = e.decryption(tempString);
                String[] splitData = DecryptedData.split(",");
                while(referrerIDTemp.equals(splitData[0]))
                {
                    referrerIDTemp = idg.referrerIDGenerator();
                }
                tempString = br.readLine();
            }
        }
        catch (Exception e)
        {
            System.out.println("An error occured while trying to read the referrer data file during the ID check process.");
            System.out.println(e);
        }

        // lblReferrerID properties
        lblReferrerID.setLocation(100,50);
        lblReferrerID.setSize(100,25);
        lblReferrerID.setText("Referrer ID:");
        lblReferrerID.setOpaque(true);
        lblReferrerID.setBackground(nhsGrey);
        addingReferrerPanel.add(lblReferrerID);

        // tfReferrerIDInput properties
        tfReferrerIDInput.setLocation(225,50);
        tfReferrerIDInput.setSize(200,25);
        tfReferrerIDInput.setText(referrerIDTemp);
        addingReferrerPanel.add(tfReferrerIDInput);

        // lblReferrerForename properties
        lblReferrerForename.setLocation(100,100);
        lblReferrerForename.setSize(100,25);
        lblReferrerForename.setText("Forename:");
        lblReferrerForename.setOpaque(true);
        lblReferrerForename.setBackground(nhsGrey);
        addingReferrerPanel.add(lblReferrerForename);

        // tfReferrerForenameInput properties
        tfReferrerForenameInput.setLocation(225,100);
        tfReferrerForenameInput.setSize(200,25);
        addingReferrerPanel.add(tfReferrerForenameInput);

        // lblReferrerSurname properties
        lblReferrerSurname.setLocation(100,150);
        lblReferrerSurname.setSize(100,25);
        lblReferrerSurname.setText("Surname:");
        lblReferrerSurname.setOpaque(true);
        lblReferrerSurname.setBackground(nhsGrey);
        addingReferrerPanel.add(lblReferrerSurname);

        // tfReferrerSurnameInput properties
        tfReferrerSurnameInput.setLocation(225,150);
        tfReferrerSurnameInput.setSize(200,25);
        addingReferrerPanel.add(tfReferrerSurnameInput);

        // lblReferrerRole properties
        lblReferrerRole.setLocation(100,200);
        lblReferrerRole.setSize(100,25);
        lblReferrerRole.setText("Role");
        lblReferrerRole.setOpaque(true);
        lblReferrerRole.setBackground(nhsGrey);
        addingReferrerPanel.add(lblReferrerRole);

        // tfReferrerRoleInput properties
        tfReferrerRoleInput.setLocation(225,200);
        tfReferrerRoleInput.setSize(200,25);
        addingReferrerPanel.add(tfReferrerRoleInput);

        // lblReferrerTitle properties
        lblReferrerTitle.setLocation(100,250);
        lblReferrerTitle.setSize(100,25);
        lblReferrerTitle.setText("Title");
        lblReferrerTitle.setOpaque(true);
        lblReferrerTitle.setBackground(nhsGrey);
        addingReferrerPanel.add(lblReferrerTitle);

        // tfReferrerTitleInput properties
        tfReferrerTitleInput.setLocation(225,250);
        tfReferrerTitleInput.setSize(200,25);
        addingReferrerPanel.add(tfReferrerTitleInput);

        // lblReferrerHospital properties
        lblReferrerHospital.setLocation(100,300);
        lblReferrerHospital.setSize(100,25);
        lblReferrerHospital.setText("Hospital");
        lblReferrerHospital.setOpaque(true);
        lblReferrerHospital.setBackground(nhsGrey);
        addingReferrerPanel.add(lblReferrerHospital);

        // tfReferrerHospitalInput properties
        tfReferrerHospitalInput.setLocation(225,300);
        tfReferrerHospitalInput.setSize(200,25);
        addingReferrerPanel.add(tfReferrerHospitalInput);

        // lblReferrerDepartment properties
        lblReferrerDepartment.setLocation(100,350);
        lblReferrerDepartment.setSize(100,25);
        lblReferrerDepartment.setText("Department:");
        lblReferrerDepartment.setOpaque(true);
        lblReferrerDepartment.setBackground(nhsGrey);
        addingReferrerPanel.add(lblReferrerDepartment);

        // tfReferrerDepartmentInput properties
        tfReferrerDepartmentInput.setLocation(225,350);
        tfReferrerDepartmentInput.setSize(200,25);
        addingReferrerPanel.add(tfReferrerDepartmentInput);

        //changes the view of the panel depending on what button has been pressed
        if (addReferrerButtonPressed == true)
        {
            // btnAddReferrerItems properties
            btnAddReferrerItems.setLocation(275,425);
            btnAddReferrerItems.setSize(100,50);
            btnAddReferrerItems.setText("Save");
            btnAddReferrerItems.setBackground(standardGreen);
            addingReferrerPanel.add(btnAddReferrerItems);
            
            addingReferrerPanel.revalidate();
            addingReferrerPanel.repaint();
        }
        else
        {
            btnUpdateReferrerItems.setLocation(275,425);
            btnUpdateReferrerItems.setSize(100,50);
            btnUpdateReferrerItems.setText("Update");
            btnUpdateReferrerItems.setBackground(standardGreen);
            addingReferrerPanel.add(btnUpdateReferrerItems);

            // determines location of and retrieves the data of that record
            selectedReferrerUpdateRow = adminReferrerDemoTable.getSelectedRow();
            String tempID = (String) adminReferrerDemoTable.getValueAt(selectedReferrerUpdateRow, 0);
            System.out.println(tempID);
            int selectedReferrerRowID = ReferrerList.searchByReferrerID(tempID);
            Referrer tempUpdateReferrer = ReferrerList.allReferrer[selectedReferrerRowID];

            // fills in the updated record's data
            tfReferrerIDInput.setText(tempUpdateReferrer.referrerID);
            tfReferrerForenameInput.setText(tempUpdateReferrer.referrerForename);
            tfReferrerSurnameInput.setText(tempUpdateReferrer.referrerSurname);
            tfReferrerRoleInput.setText(tempUpdateReferrer.referrerRole);
            tfReferrerTitleInput.setText(tempUpdateReferrer.referrerTitle);
            tfReferrerHospitalInput.setText(tempUpdateReferrer.referrerHospital);
            tfReferrerDepartmentInput.setText(tempUpdateReferrer.referrerDepartment);
            
            addingReferrerPanel.revalidate();
            addingReferrerPanel.repaint();
        }

        //lbl Error properties
        lblReferrerError.setSize(200,25);
        lblReferrerError.setOpaque(true);
        lblReferrerError.setBackground(nhsGrey);
        addingReferrerPanel.add(lblReferrerError);

        addingReferrerPanel.setBackground(nhsGrey);
    }

    /**
     * adds values to object and adds to table while resetting textfield values
     */
    public void addingReferrerValues()
    {
        System.out.println("add referrer start: " + System.nanoTime());
        //takes values from the text fields and stores then in local variables
        String referrerID = tfReferrerIDInput.getText();
        String referrerForename = tfReferrerForenameInput.getText().trim();
        String referrerSurname = tfReferrerSurnameInput.getText().trim();
        String referrerRole = tfReferrerRoleInput.getText().trim();
        String referrerTitle = tfReferrerTitleInput.getText().trim();
        String referrerHospital = tfReferrerHospitalInput.getText().trim();
        String referrerDepartment = tfReferrerDepartmentInput.getText().trim();

        String addingReferrerError;

        //presence checks to make sure that data is input
        addingReferrerError = val.PresenceCheckError(referrerID,"referrerID");
        if (addingReferrerError!= null)
        {
            lblReferrerError.setText(addingReferrerError);
            lblReferrerError.setLocation(450,50);
            return;
        }

        addingReferrerError = val.PresenceCheckError(referrerForename,"referrerForename");
        if (addingReferrerError!= null)
        {
            lblReferrerError.setText(addingReferrerError);
            lblReferrerError.setLocation(450,100);
            return;
        }

        addingReferrerError = val.PresenceCheckError(referrerSurname,"referrerSurname");
        if (addingReferrerError!= null)
        {
            lblReferrerError.setText(addingReferrerError);
            lblReferrerError.setLocation(450,150);
            return;
        }

        addingReferrerError = val.PresenceCheckError(referrerRole,"referrerRole");
        if (addingReferrerError!= null)
        {
            lblReferrerError.setText(addingReferrerError);
            lblReferrerError.setLocation(450,200);
            return;
        }

        addingReferrerError = val.PresenceCheckError(referrerTitle,"referrerTitle");
        if (addingReferrerError!= null)
        {
            lblReferrerError.setText(addingReferrerError);
            lblReferrerError.setLocation(450,250);
            return;
        }

        addingReferrerError = val.PresenceCheckError(referrerHospital,"referrerHospital");
        if (addingReferrerError!= null)
        {
            lblReferrerError.setText(addingReferrerError);
            lblReferrerError.setLocation(450,300);
            return;
        }

        addingReferrerError = val.PresenceCheckError(referrerDepartment,"referrerDepartment");
        if (addingReferrerError!= null)
        {
            lblReferrerError.setText(addingReferrerError);
            lblReferrerError.setLocation(450,350);
            return;
        }

        //stores validated data in object
        referrer.referrerID = referrerID;
        referrer.referrerForename = referrerForename;
        referrer.referrerSurname = referrerSurname;
        referrer.referrerRole = referrerRole;
        referrer.referrerTitle = referrerTitle;
        referrer.referrerHospital = referrerHospital;
        referrer.referrerDepartment = referrerDepartment;

        //adds to list and writes to txt file for long term storage
        ReferrerList.addReferrerToList(referrer);
        ReferrerList.writeReferrerDataToFile();
        adminReferrerResetTable_Click();

        //resets the values of the text fields
        tfReferrerIDInput.setText("");
        tfReferrerForenameInput.setText("");
        tfReferrerSurnameInput.setText("");
        tfReferrerRoleInput.setText("");
        tfReferrerTitleInput.setText("");
        tfReferrerHospitalInput.setText("");
        tfReferrerDepartmentInput.setText("");
        lblReferrerError.setText("");

        addingReferrerWindow.dispose();
        System.out.println("add referrer end: " + System.nanoTime());
        lblAdminReferrerNotificationArea.setText("Added new referrer");
        currentNotification = ("Added new referrer");
    }

    /**
     * takes thew values of the textfields, validates and (if successful), adds to the file
     */
    public void updateReferrerValues()
    {
        System.out.println("update referrer start: " + System.nanoTime());

        //takes values from the text fields and stores then in local variables
        String referrerID = tfReferrerIDInput.getText().trim();
        String referrerForename = tfReferrerForenameInput.getText().trim();
        String referrerSurname = tfReferrerSurnameInput.getText().trim();
        String referrerRole = tfReferrerRoleInput.getText().trim();
        String referrerTitle = tfReferrerTitleInput.getText().trim();
        String referrerHospital = tfReferrerHospitalInput.getText().trim();
        String referrerDepartment = tfReferrerDepartmentInput.getText();

        String updatingReferrerError;

        //presence checks to make sure that data is input
        updatingReferrerError = val.PresenceCheckError(referrerID,"referrerID");
        if (updatingReferrerError!= null)
        {
            lblReferrerError.setText(updatingReferrerError);
            lblReferrerError.setLocation(450,50);
            return;
        }

        updatingReferrerError = val.PresenceCheckError(referrerForename,"referrerForename");
        if (updatingReferrerError!= null)
        {
            lblReferrerError.setText(updatingReferrerError);
            lblReferrerError.setLocation(450,100);
            return;
        }

        updatingReferrerError = val.PresenceCheckError(referrerSurname,"referrerSurname");
        if (updatingReferrerError!= null)
        {
            lblReferrerError.setText(updatingReferrerError);
            lblReferrerError.setLocation(450,150);
            return;
        }

        updatingReferrerError = val.PresenceCheckError(referrerRole,"referrerRole");
        if (updatingReferrerError!= null)
        {
            lblReferrerError.setText(updatingReferrerError);
            lblReferrerError.setLocation(450,200);
            return;
        }

        updatingReferrerError = val.PresenceCheckError(referrerTitle,"referrerTitle");
        if (updatingReferrerError!= null)
        {
            lblReferrerError.setText(updatingReferrerError);
            lblReferrerError.setLocation(450,250);
            return;
        }

        updatingReferrerError = val.PresenceCheckError(referrerHospital,"referrerHospital");
        if (updatingReferrerError!= null)
        {
            lblReferrerError.setText(updatingReferrerError);
            lblReferrerError.setLocation(450,300);
            return;
        }

        updatingReferrerError = val.PresenceCheckError(referrerDepartment,"referrerDepartment");
        if (updatingReferrerError!= null)
        {
            lblReferrerError.setText(updatingReferrerError);
            lblReferrerError.setLocation(450,350);
            return;
        }

        //stores validated data in object
        Referrer tempUpdateReferrer = new Referrer();
        tempUpdateReferrer.referrerID = referrerID;
        tempUpdateReferrer.referrerForename = referrerForename;
        tempUpdateReferrer.referrerSurname = referrerSurname;
        tempUpdateReferrer.referrerRole = referrerRole;
        tempUpdateReferrer.referrerTitle = referrerTitle;
        tempUpdateReferrer.referrerHospital = referrerHospital;
        tempUpdateReferrer.referrerDepartment = referrerDepartment;

        //adds to list and writes to txt file for long term storage
        ReferrerList.allReferrer[selectedReferrerUpdateRow] = tempUpdateReferrer;
        ReferrerList.updateReferrerDataToFile(selectedReferrerUpdateRow);
        adminReferrerResetTable_Click();

        //resets the values of the text fields
        tfReferrerIDInput.setText("");
        tfReferrerForenameInput.setText("");
        tfReferrerSurnameInput.setText("");
        tfReferrerRoleInput.setText("");
        tfReferrerTitleInput.setText("");
        tfReferrerHospitalInput.setText("");
        tfReferrerDepartmentInput.setText("");
        lblReferrerError.setText("");
        addingReferrerWindow.dispose();

        System.out.println("update referrer end: " + System.nanoTime());
        lblAdminReferrerNotificationArea.setText("Added new referrer");
        currentNotification = ("Added new referrer");
    }

    
    //////////////////////Admin Staff Screen//////////////////////////////////
    /**
     * defines the window properties and calls the methods to add the panel
     */
    public void btnAdminStaffScreen_Click()
    {
        cardLayout.show(cardPanel, "adminStaffPanel");

        //defines adminStaffWindow properties
        adminWindow.setLayout(new GridLayout(1,1));
        adminWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        adminWindow.setSize(1200,765);
        adminWindow.setLocation(400,250);

        adminStaffScreenComponents();

        adminWindow.add(adminStaffPanel);

        adminWindow.setVisible(true);
    }

    /**
     * defines the properties of the components to be added to the staff panel 
     */
    public void adminStaffScreenComponents()
    {
        adminStaffPanel.removeAll();
        adminStaffBannerPanel.removeAll();
        
        //Banner Panel properties
        adminStaffBannerPanel.setBackground(Color.WHITE);
        adminStaffBannerPanel.setSize(950,100);
        adminStaffBannerPanel.setLocation(250,0);
        adminStaffBannerPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK,2));
        adminStaffPanel.add(adminStaffBannerPanel);

        //logo properties
        lblStaffLogo.setIcon( new ImageIcon(nhsLogoPath));
        ImageIcon largeLogo = new ImageIcon(nhsLogoPath);
        Image largeLogoImg = largeLogo.getImage();
        Image smallLogoImg = largeLogoImg.getScaledInstance(250,100,0);
        ImageIcon smallLogo = new ImageIcon(smallLogoImg);
        lblStaffLogo.setIcon(smallLogo);
        lblStaffLogo.setIcon(smallLogo);
        lblStaffLogo.setLocation(0,0);
        lblStaffLogo.setSize(250,100);
        lblStaffLogo.setOpaque(true);
        lblStaffLogo.setBackground(nhsBlue);
        adminStaffPanel.add(lblStaffLogo);

        //lblAdminStaffLabel properties
        lblAdminStaffLabel.setLocation(890,75);
        lblAdminStaffLabel.setSize(60,25);
        lblAdminStaffLabel.setText("Admin");
        lblAdminStaffLabel.setOpaque(true);
        lblAdminStaffLabel.setBackground(Color.WHITE);
        lblAdminStaffLabel.setBorder(BorderFactory.createMatteBorder(0,0,2,2,Color.BLACK));
        adminStaffBannerPanel.add(lblAdminStaffLabel);

        // defines lblAdminStaff properties
        lblAdminStaff.setLocation(0,1);
        lblAdminStaff.setSize(320,99);
        lblAdminStaff.setText("Staff");
        lblAdminStaff.setOpaque(false);
        lblAdminStaff.setFont(WelcomeFont);
        lblAdminStaff.setBackground(Color.WHITE);
        lblAdminStaff.setBorder(BorderFactory.createMatteBorder(0,2,2,0,Color.BLACK));
        lblAdminStaff.setVerticalAlignment(SwingConstants.TOP);
        adminStaffBannerPanel.add(lblAdminStaff);

        // defines btnAdminStaffResetTable properties
        btnAdminStaffResetTable.setLocation(275,150);
        btnAdminStaffResetTable.setSize(100,25);
        btnAdminStaffResetTable.setText("Reset");
        btnAdminStaffResetTable.setBackground(standardBlue);
        btnAdminStaffResetTable.setForeground(Color.WHITE);
        adminStaffPanel.add(btnAdminStaffResetTable);

        //defines btnAdminStaffSearchStaff properties
        btnAdminStaffSearchStaff.setLocation(410,150);
        btnAdminStaffSearchStaff.setSize(100,25);
        btnAdminStaffSearchStaff.setText("Search");
        btnAdminStaffSearchStaff.setBackground(standardBlue);
        btnAdminStaffSearchStaff.setForeground(Color.WHITE);
        adminStaffPanel.add(btnAdminStaffSearchStaff);

        //defines lblStaffSearchStatus properties
        lblStaffSearchStatus.setLocation(455,140);
        lblStaffSearchStatus.setSize(7,7);
        lblStaffSearchStatus.setOpaque(true);
        lblStaffSearchStatus.setBorder(BorderFactory.createMatteBorder(1,1,1,1,Color.BLACK));
        adminStaffPanel.add(lblStaffSearchStatus);
        
        //defines btnAdminStaffSortStaff properties
        btnAdminStaffSortStaff.setLocation(280,565);
        btnAdminStaffSortStaff.setSize(100,25);
        btnAdminStaffSortStaff.setText("Sort");
        btnAdminStaffSortStaff.setBackground(standardBlue);
        btnAdminStaffSortStaff.setForeground(Color.WHITE);
        adminStaffPanel.add(btnAdminStaffSortStaff);

        cbxSortStaffParameter.setLocation(400,565);
        cbxSortStaffParameter.setSize(100,25);
        adminStaffPanel.add(cbxSortStaffParameter);
        
        sortStaffMethodGroup.add(rbStaffSortAscending);
        sortStaffMethodGroup.add(rbStaffSortDescending);
        
        rbStaffSortAscending.setLocation(525,550);
        rbStaffSortAscending.setSize(100,25);
        rbStaffSortAscending.setBackground(nhsGrey);
        adminStaffPanel.add(rbStaffSortAscending);
        
        rbStaffSortDescending.setLocation(525,575);
        rbStaffSortDescending.setSize(100,25);
        rbStaffSortDescending.setBackground(nhsGrey);
        adminStaffPanel.add(rbStaffSortDescending);
        
        
        // defines btnAdminStaffAddStaff properties
        btnAdminStaffAddStaff.setLocation(545,150);
        btnAdminStaffAddStaff.setSize(100,25);
        btnAdminStaffAddStaff.setText("Add");
        btnAdminStaffAddStaff.setBackground(standardBlue);
        btnAdminStaffAddStaff.setForeground(Color.WHITE);
        adminStaffPanel.add(btnAdminStaffAddStaff);

        //defines btnAdminStaffUpdateStaff properties
        btnAdminStaffUpdateStaff.setLocation(680,150);
        btnAdminStaffUpdateStaff.setSize(100,25);
        
        btnAdminStaffUpdateStaff.setText("Update");
        btnAdminStaffUpdateStaff.setBackground(standardBlue);
        btnAdminStaffUpdateStaff.setForeground(Color.WHITE);
        adminStaffPanel.add(btnAdminStaffUpdateStaff);

        //defines btnAdminStaffDeleteStaff properties
        btnAdminStaffDeleteStaff.setLocation(815,150);
        btnAdminStaffDeleteStaff.setSize(100,25);
        btnAdminStaffDeleteStaff.setText("Delete");
        btnAdminStaffDeleteStaff.setBackground(standardBlue);
        btnAdminStaffDeleteStaff.setForeground(Color.WHITE);
        adminStaffPanel.add(btnAdminStaffDeleteStaff);

        
        //defines btnBackAS properties
        btnBackAS.setLocation(100,120);
        btnBackAS.setSize(70,25);
        btnBackAS.setText("⬅");
        btnBackAS.setBackground(standardBlue);
        btnBackAS.setForeground(Color.WHITE);
        adminStaffPanel.add(btnBackAS);

        //defines adminStaffDemoTable properties
        adminStaffDemoTableScroll.setSize(700,350); 
        adminStaffDemoTableScroll.setLocation(250,200); 
        adminStaffPanel.add(adminStaffDemoTableScroll);
        adminStaffResetTable_Click();

        // notification panel properties
        adminStaffNotificationPanel.setLocation(0,700);
        adminStaffNotificationPanel.setSize(400,25);
        adminStaffNotificationPanel.setBackground(Color.WHITE);
        adminStaffNotificationPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK,1));
        adminStaffPanel.add(adminStaffNotificationPanel);

        //notification area label properties
        lblAdminStaffNotificationArea.setLocation(1,1);
        lblAdminStaffNotificationArea.setSize(398,23);
        lblAdminStaffNotificationArea.setText(lblAdminMenuNotificationArea.getText());
        lblAdminStaffNotificationArea.setOpaque(true);
        lblAdminStaffNotificationArea.setText(currentNotification);
        lblAdminStaffNotificationArea.setBackground(Color.WHITE);
        lblAdminStaffNotificationArea.setHorizontalAlignment(SwingConstants.LEFT);
        adminStaffNotificationPanel.add(lblAdminStaffNotificationArea);

        adminStaffPanel.revalidate();
        adminStaffPanel.repaint();
        
        adminStaffBannerPanel.revalidate();
        adminStaffBannerPanel.repaint();
        
        adminStaffPanel.setBackground(nhsGrey);
    }

    /**
     * allows for back button to work for admin staff screen
     */
    public void btnBackASFunctionality()
    {
        cardLayout.show(cardPanel, "AdminStaffPanel");
    }

    /**
     * removes all of the rows from the table
     */
    public void removeAllAdminStaffRows()
    {
        int numOfRows = adminStaffModel.getRowCount();
        numOfRows = numOfRows - 1;
        for (int i=numOfRows; i>=0;i--)
        {
            adminStaffModel.removeRow(i);
        }
    }

    /**
     * adds all of the files in the text file and adds to the table
     */
    public void adminStaffAddAllRows()
    {
        int numberOfStaff = StaffList.totalStaff;

        // iterates through the array and adds to the staff model
        for(int i=0; i<numberOfStaff; i++)
        {
            Staff tempS = new Staff();
            tempS = StaffList.allStaff[i];
            String[] tempStaffData = new String[10];
            tempStaffData[0] = tempS.staffID;
            tempStaffData[1] = tempS.staffForename;
            tempStaffData[2] = tempS.staffSurname;
            tempStaffData[3] = tempS.staffDOB;
            tempStaffData[4] = tempS.staffEmail;
            tempStaffData[5] = tempS.staffAddress;
            tempStaffData[6] = tempS.staffRole;
            tempStaffData[7] = tempS.staffTitle;
            tempStaffData[8] = tempS.staffPhoneNumber;
            tempStaffData[9] = tempS.staffAdmin;

            adminStaffModel.addRow(tempStaffData);
        }
    }

    /**
     * resets the table by removing the rows, rereading the file and adding all of the rows back
     */
    public void adminStaffResetTable_Click()
    {
        removeAllAdminStaffRows();

        StaffList.readStaffDataFromFile();

        adminStaffAddAllRows();

        lblAdminStaffNotificationArea.setText("Reset staff table");
        currentNotification = ("Reset staff table");
        lblStaffSearchStatus.setBackground(Color.WHITE);
    }

    /**
     * takes a value, validates, and calls the linear search method. Then stores the record at the returned index value and adds to the table
     */
    public void adminStaffSearchTable_Click()
    {
        String error;

        String searchStaff = JOptionPane.showInputDialog("Search Staff ID:").trim();
        System.out.println(searchStaff);
        error = val.LengthCheckError(searchStaff, "SearchValue");
        System.out.println(error);

        // compares each iterative item in allStaff array and compares to search term - if a match is found then the index is recorded
        if (error == null)
        {
            System.out.println("search staff start: " + System.nanoTime());

            int foundAtArrayLocation = StaffList.searchByStaffID(searchStaff);
            System.out.println(foundAtArrayLocation);
            if (foundAtArrayLocation == -1)
            {
                JOptionPane.showMessageDialog(null,"Record not found");
            }
            else
            {
                removeAllAdminStaffRows();

                // assigns value to array to add to model
                String[] tempStaffSearchValue = new String[10];
                tempStaffSearchValue[0] = StaffList.allStaff[foundAtArrayLocation].staffID;
                tempStaffSearchValue[1] = StaffList.allStaff[foundAtArrayLocation].staffForename;
                tempStaffSearchValue[2] = StaffList.allStaff[foundAtArrayLocation].staffSurname;
                tempStaffSearchValue[3] = StaffList.allStaff[foundAtArrayLocation].staffDOB;
                tempStaffSearchValue[4] = StaffList.allStaff[foundAtArrayLocation].staffEmail;
                tempStaffSearchValue[5] = StaffList.allStaff[foundAtArrayLocation].staffAddress;
                tempStaffSearchValue[6] = StaffList.allStaff[foundAtArrayLocation].staffRole;
                tempStaffSearchValue[7] = StaffList.allStaff[foundAtArrayLocation].staffTitle;
                tempStaffSearchValue[8] = StaffList.allStaff[foundAtArrayLocation].staffPhoneNumber;
                tempStaffSearchValue[9] = StaffList.allStaff[foundAtArrayLocation].staffAdmin;

                adminStaffModel. addRow(tempStaffSearchValue);
                System.out.println("search staff end: " + System.nanoTime());
                lblAdminStaffNotificationArea.setText("Searched staff table for staff ID: " + searchStaff);
                currentNotification = ("Searched staff table for staff ID: " + searchStaff);
                lblStaffSearchStatus.setBackground(Color.GREEN);
            }
        }
        else
        {
            if (searchStaff.equals(""))
            {
                JOptionPane.showInputDialog(error).trim();
                error = val.LengthCheckError(searchStaff, "SearchValue");

                // compares each iterative item in allStaff array and compares to search term - if a match is found then the index is recorded
                if (error == null)
                {
                    int foundAtArrayLocation = StaffList.searchByStaffID(searchStaff);
                    System.out.println(foundAtArrayLocation);
                    if (foundAtArrayLocation == -1)
                    {
                        JOptionPane.showMessageDialog(null,"Record not found");
                    }
                    else
                    {
                        removeAllAdminStaffRows();

                        // assigns value to array to add to model
                        String[] tempStaffSearchValue = new String[10];
                        tempStaffSearchValue[0] = StaffList.allStaff[foundAtArrayLocation].staffID;
                        tempStaffSearchValue[1] = StaffList.allStaff[foundAtArrayLocation].staffForename;
                        tempStaffSearchValue[2] = StaffList.allStaff[foundAtArrayLocation].staffSurname;
                        tempStaffSearchValue[3] = StaffList.allStaff[foundAtArrayLocation].staffDOB;
                        tempStaffSearchValue[4] = StaffList.allStaff[foundAtArrayLocation].staffEmail;
                        tempStaffSearchValue[5] = StaffList.allStaff[foundAtArrayLocation].staffAddress;
                        tempStaffSearchValue[6] = StaffList.allStaff[foundAtArrayLocation].staffRole;
                        tempStaffSearchValue[7] = StaffList.allStaff[foundAtArrayLocation].staffTitle;
                        tempStaffSearchValue[8] = StaffList.allStaff[foundAtArrayLocation].staffPhoneNumber;
                        tempStaffSearchValue[9] = StaffList.allStaff[foundAtArrayLocation].staffAdmin;

                        adminStaffModel. addRow(tempStaffSearchValue);
                        lblAdminStaffNotificationArea.setText("Searched staff table for staff ID: " + searchStaff);
                        currentNotification = ("Searched staff table for staff ID: " + searchStaff);
                        lblStaffSearchStatus.setBackground(Color.GREEN);
                    }

                }
                else
                {
                    JOptionPane.showMessageDialog(null, error);
                }
            }
            else
            {
                JOptionPane.showMessageDialog(null, error);
            }
        }
    }

    /**
     * calls the sort button and swaps between ascending and descending sorts
     */
    public void adminStaffSortTable_Click()
    {
        removeAllAdminStaffRows();
        
        //determines what the selected parameter is and if its for ascending or descending
        if(cbxSortStaffParameter.getSelectedItem().equals("Staff ID"))
        {
            if (rbStaffSortDescending.isSelected())
            {
                StaffList.sortByStaffIDDescending();
            }
            else if (rbReferralSortAscending.isSelected())
            {
                StaffList.sortByStaffIDAscending();
            }
        }
        
        //determines what the selected parameter is and if its for ascending or descending
        if(cbxSortStaffParameter.getSelectedItem().equals("Surname"))
        {
            if (rbStaffSortDescending.isSelected())
            {
                StaffList.sortBySurnameDescending();
            }
            else if (rbStaffSortAscending.isSelected())
            {
                StaffList.sortBySurnameAscending();
            }
        }
        
        //determines what the selected parameter is and if its for ascending or descending
        if(cbxSortStaffParameter.getSelectedItem().equals("Date"))
        {
            if (rbStaffSortDescending.isSelected())
            {
                StaffList.sortByStaffDateDescending();
            }
            else if (rbStaffSortAscending.isSelected())
            {
                StaffList.sortByStaffDateAscending();
            }
        }

        adminStaffAddAllRows();
    }
    // public void adminStaffAddStaff_Click()
    // {
    // // Takes input for new record
    // String staffID = JOptionPane.showInputDialog("What is the Staff ID?");
    // String staffForename = JOptionPane.showInputDialog("What is the First Name?");
    // String staffSurname = JOptionPane.showInputDialog("What is the Surname?");
    // String staffDOB = JOptionPane.showInputDialog("What is their Date Of Birth?");
    // String staffEmail = JOptionPane.showInputDialog("What is their Email?");
    // String staffAddress = JOptionPane.showInputDialog("What is their Address?");
    // String staffRole = JOptionPane.showInputDialog("What is their Role?");
    // String staffTitle = JOptionPane.showInputDialog("What is their Title?");
    // String staffPhoneNumber = JOptionPane.showInputDialog("What is their Phone Number?");

    // // validates the input
    // staffID = val.PresenceCheckError(staffID, "staffID");
    // staffForename = val.PresenceCheckError(staffForename, "staffForename");
    // staffSurname = val.PresenceCheckError(staffSurname,"staffSurname");
    // staffDOB = val.PresenceCheckError(staffDOB, "staffDOB");
    // staffEmail = val.PresenceCheckError(staffEmail, "staffTitleEmail");
    // staffAddress = val.PresenceCheckError(staffAddress,"staffAddress");
    // staffRole = val.PresenceCheckError(staffRole, "staffRole");
    // staffTitle = val.PresenceCheckError(staffTitle, "staffTitle");
    // staffPhoneNumber = val.PresenceCheckError(staffPhoneNumber, "staffPhoneNumber");

    // //adds to Referrer Variables
    // Staff staff = new Staff();
    // staff.staffID = staffID;
    // staff.staffForename = staffForename;
    // staff.staffSurname = staffSurname;
    // staff.staffDOB = staffDOB;
    // staff.staffEmail = staffEmail;
    // staff.staffAddress = staffAddress;
    // staff.staffRole = staffRole;
    // staff.staffTitle = staffTitle;
    // staff.staffPhoneNumber = staffPhoneNumber;

    // StaffList.addStaffToList(staff);

    // StaffList.writeStaffDataToFile();

    // adminStaffResetTable_Click();
    // }

    /**
     * gets the index of the selected row and deletes the record
     */
    public void adminStaffDeleteStaff_Click()
    {
        int selectedRow = adminStaffDemoTable.getSelectedRow();

        StaffList.deleteStaffDataFromFile(selectedRow);

        removeAllAdminStaffRows();

        adminStaffResetTable_Click();

        lblAdminStaffNotificationArea.setText("Deleted staff member");
        currentNotification = ("Deleted staff member");
    }

    /**
     * defines properties for addingStaffWindow
     */
    public void addingStaffWindow()
    {
        addingStaffWindow.setLayout(new GridLayout(1,1));
        addingStaffWindow.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        addingStaffWindow.setSize(800,600);
        addingStaffWindow.setLocation(700,200);

        addingStaffComponents(); // calls method to set components 

        addingStaffWindow.add(addingStaffPanel); // adds panel to window

        addingStaffWindow.setVisible(true); // makes window visible
    }

    /**
     * defines properties for addingStaffWindow components
     */
    public void addingStaffComponents()
    {
        addingStaffPanel.removeAll();
        
        String staffIDTemp = idg.staffIDGenerator();
        String staffID = StaffList.compareStaffID(staffIDTemp);

        //lblStaffID properties
        lblStaffID.setLocation(50,50);
        lblStaffID.setSize(75,25);
        lblStaffID.setText("Staff ID:");
        lblStaffID.setOpaque(true);
        lblStaffID.setBackground(nhsGrey);
        addingStaffPanel.add(lblStaffID);

        //tfStaffIDInput properties
        tfStaffIDInput.setLocation(160,50);
        tfStaffIDInput.setSize(200,25);
        tfStaffIDInput.setText(staffID);
        addingStaffPanel.add(tfStaffIDInput);

        //lblStaffForename properties
        lblStaffForename.setLocation(50,100);
        lblStaffForename.setSize(100,25);
        lblStaffForename.setText("Forename:");
        lblStaffForename.setOpaque(true);
        lblStaffForename.setBackground(nhsGrey);
        addingStaffPanel.add(lblStaffForename);

        //tfStaffForenameInput properties
        tfStaffForenameInput.setLocation(160,100);
        tfStaffForenameInput.setSize(200,25);
        addingStaffPanel.add(tfStaffForenameInput);

        //lblStaffSurname properties
        lblStaffSurname.setLocation(50,150);
        lblStaffSurname.setSize(100,25);
        lblStaffSurname.setText("Surname:");
        lblStaffSurname.setOpaque(true);
        lblStaffSurname.setBackground(nhsGrey);
        addingStaffPanel.add(lblStaffSurname);

        //tfStaffSurnameInput properties
        tfStaffSurnameInput.setLocation(160,150);
        tfStaffSurnameInput.setSize(200,25);
        addingStaffPanel.add(tfStaffSurnameInput);

        //lblStaffDOB properties
        lblStaffDOB.setLocation(50,200);
        lblStaffDOB.setSize(100,25);
        lblStaffDOB.setText("Date of Birth:");
        lblStaffDOB.setOpaque(true);
        lblStaffDOB.setBackground(nhsGrey);
        addingStaffPanel.add(lblStaffDOB);

        //tfStaffDOBInput properties
        tfStaffDOBInput.setLocation(160,200);
        tfStaffDOBInput.setSize(200,25);
        addingStaffPanel.add(tfStaffDOBInput);

        //lblStaffEmail properties
        lblStaffEmail.setLocation(50,250);
        lblStaffEmail.setSize(100,25);
        lblStaffEmail.setText("Email:");
        lblStaffEmail.setOpaque(true);
        lblStaffEmail.setBackground(nhsGrey);
        addingStaffPanel.add(lblStaffEmail);

        //tfStaffEmailInput properties
        tfStaffEmailInput.setLocation(160,250);
        tfStaffEmailInput.setSize(200,25);
        addingStaffPanel.add(tfStaffEmailInput);

        //lblStaffAddress properties
        lblStaffAddress.setLocation(50,300);
        lblStaffAddress.setSize(100,25);
        lblStaffAddress.setText("Address:");
        lblStaffAddress.setOpaque(true);
        lblStaffAddress.setBackground(nhsGrey);
        addingStaffPanel.add(lblStaffAddress);

        //tfStaffAddressInput
        tfStaffAddressInput.setLocation(160,300);
        tfStaffAddressInput.setSize(200,25);
        addingStaffPanel.add(tfStaffAddressInput);

        //lblStaffRole properties
        lblStaffRole.setLocation(50,350);
        lblStaffRole.setSize(100,25);
        lblStaffRole.setText("Role:");
        lblStaffRole.setOpaque(true);
        lblStaffRole.setBackground(nhsGrey);
        addingStaffPanel.add(lblStaffRole);

        //tfStaffRoleInput properties
        tfStaffRoleInput.setLocation(160,350);
        tfStaffRoleInput.setSize(200,25);
        addingStaffPanel.add(tfStaffRoleInput);

        //lblStaffTitle properties
        lblStaffTitle.setLocation(400,50);
        lblStaffTitle.setSize(100,25);
        lblStaffTitle.setText("Title:");
        lblStaffTitle.setOpaque(true);
        lblStaffTitle.setBackground(nhsGrey);
        addingStaffPanel.add(lblStaffTitle);

        //tfStaffTitleInput properties
        tfStaffTitleInput.setLocation(500,50);
        tfStaffTitleInput.setSize(200,25);
        addingStaffPanel.add(tfStaffTitleInput);

        //lblStaffPhoneNumber Properties
        lblStaffPhoneNumber.setLocation(400,100);
        lblStaffPhoneNumber.setSize(100,25);
        lblStaffPhoneNumber.setText("Phone Number:");
        lblStaffPhoneNumber.setOpaque(true);
        lblStaffPhoneNumber.setBackground(nhsGrey);
        addingStaffPanel.add(lblStaffPhoneNumber);

        //tfStaffPhoneNumberInput properties
        tfStaffPhoneNumberInput.setLocation(500,100);
        tfStaffPhoneNumberInput.setSize(200,25);
        addingStaffPanel.add(tfStaffPhoneNumberInput);

        //lblStaffPassword properties
        lblStaffPassword.setLocation(400,150);
        lblStaffPassword.setSize(100,25);
        lblStaffPassword.setText("Password:");
        lblStaffPassword.setOpaque(true);
        lblStaffPassword.setBackground(nhsGrey);
        addingStaffPanel.add(lblStaffPassword);

        //tfStaffPasswordInput properties
        tfStaffPasswordInput.setLocation(500,150);
        tfStaffPasswordInput.setSize(200,25);
        addingStaffPanel.add(tfStaffPasswordInput);

        //lblStaffAdmin properties
        lblStaffAdmin.setLocation(400,200);
        lblStaffAdmin.setSize(100,25);
        lblStaffAdmin.setText("Admin?:");
        lblStaffAdmin.setOpaque(true);
        lblStaffAdmin.setBackground(nhsGrey);
        addingStaffPanel.add(lblStaffAdmin);

        //Admin radio button properties
        staffAdminStatus.add(rbAdminTrue);
        staffAdminStatus.add(rbAdminFalse);

        rbAdminTrue.setLocation(500,200);
        rbAdminTrue.setSize(100,25);
        addingStaffPanel.add(rbAdminTrue);

        rbAdminFalse.setLocation(625,200);
        rbAdminFalse.setSize(100,25);
        addingStaffPanel.add(rbAdminFalse);

        if (addStaffButtonPressed == true)
        {

            btnAddStaffItems.setLocation(450,475);
            btnAddStaffItems.setSize(100,50);
            btnAddStaffItems.setText("Save");
            btnAddStaffItems.setBackground(standardGreen);
            addingStaffPanel.add(btnAddStaffItems);
            
            addingStaffPanel.revalidate();
            addingStaffPanel.repaint();
        }
        else
        {
            btnUpdateStaffItems.setLocation(450,475);
            btnUpdateStaffItems.setSize(100,50);
            btnUpdateStaffItems.setText("Update");
            btnUpdateStaffItems.setBackground(standardGreen);
            addingStaffPanel.add(btnUpdateStaffItems);

            selectedStaffUpdateRow = adminStaffDemoTable.getSelectedRow();
            String tempID = (String) adminStaffDemoTable.getValueAt(selectedStaffUpdateRow, 0);
            System.out.println(tempID);
            int selectedStaffRowID =StaffList.searchByStaffID(tempID);
            Staff tempStaffUpdate = StaffList.allStaff[selectedStaffRowID];

            tfStaffIDInput.setText(tempStaffUpdate.staffID);
            tfStaffForenameInput.setText(tempStaffUpdate.staffForename);
            tfStaffSurnameInput.setText(tempStaffUpdate.staffSurname);
            tfStaffDOBInput.setText(tempStaffUpdate.staffDOB);
            tfStaffEmailInput.setText(tempStaffUpdate.staffEmail);
            tfStaffAddressInput.setText(tempStaffUpdate.staffAddress);
            tfStaffRoleInput.setText(tempStaffUpdate.staffRole);
            tfStaffTitleInput.setText(tempStaffUpdate.staffTitle);
            tfStaffPhoneNumberInput.setText(tempStaffUpdate.staffPhoneNumber);
            tfStaffPasswordInput.setText(tempStaffUpdate.staffPassword);
            
            addingStaffPanel.revalidate();
            addingStaffPanel.repaint();
        }

        //lbl Error properties
        lblStaffError.setSize(300,25);
        lblStaffError.setOpaque(true);
        lblStaffError.setBackground(nhsGrey);
        addingStaffPanel.add(lblStaffError);

        addingStaffPanel.setBackground(nhsGrey);
    }

    /**
     * adds values to object and adds to table while resetting textfield values
     */
    public void addingStaffValues()
    {
        System.out.println("add staff start: " + System.nanoTime());

        //takes values from the text fields and stores then in local variables
        String staffID = tfStaffIDInput.getText().trim();
        String staffForename = tfStaffForenameInput.getText().trim();
        String staffSurname = tfStaffSurnameInput.getText().trim();
        String staffDOB = tfStaffDOBInput.getText().trim();
        String staffEmail = tfStaffEmailInput.getText().trim();
        String staffAddress = tfStaffAddressInput.getText().trim();
        String staffRole = tfStaffRoleInput.getText().trim();
        String staffTitle = tfStaffTitleInput.getText().trim();
        String staffPhoneNumber = tfStaffPhoneNumberInput.getText().trim();
        String staffPassword = tfStaffPasswordInput.getText().trim();
        // String testingRBwork = staffIsAdmin + "";
        // System.out.println(testingRBwork);
        if(rbAdminTrue.isSelected())
        {
            staffIsAdmin = true;
        }
        else
        {
            staffIsAdmin = false;
        }
        String staffAdmin = staffIsAdmin + "";

        String addingStaffError;

        //presence checks to make sure that data is input
        addingStaffError = val.PresenceCheckError(staffID,"staffID");
        if (addingStaffError!= null)
        {
            lblStaffError.setText(addingStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        addingStaffError = val.PresenceCheckError(staffForename,"staffForename");
        if (addingStaffError != null)
        {
            lblStaffError.setText(addingStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        addingStaffError = val.PresenceCheckError(staffSurname,"staffSurname");
        if (addingStaffError!= null)
        {
            lblStaffError.setText(addingStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        addingStaffError = val.PresenceCheckError(staffDOB,"staffDOB");
        if (addingStaffError!= null)
        {
            lblStaffError.setText(addingStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        addingStaffError = val.PresenceCheckError(staffEmail,"staffEmail");
        if (addingStaffError!= null)
        {
            lblStaffError.setText(addingStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        addingStaffError = val.PresenceCheckError(staffAddress,"staffAddress");
        if (addingStaffError!= null)
        {
            lblStaffError.setText(addingStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        addingStaffError = val.PresenceCheckError(staffRole,"staffRole");
        if (addingStaffError!= null)
        {
            lblStaffError.setText(addingStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        addingStaffError = val.PresenceCheckError(staffTitle,"staffTitle");
        if (addingStaffError!= null)
        {
            lblStaffError.setText(addingStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        addingStaffError = val.PresenceCheckError(staffPhoneNumber,"staffPhoneNumber");
        if (addingStaffError!= null)
        {
            lblStaffError.setText(addingStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        addingStaffError = val.PresenceCheckError(staffPassword,"staffPassword");
        if (addingStaffError!= null)
        {
            lblStaffError.setText(addingStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        addingStaffError = val.emailFormatCheckError(staffEmail, "staffEmail");
        if (addingStaffError!= null)
        {
            lblStaffError.setText(addingStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        addingStaffError = val.dateLengthCheckError(staffDOB, "staffDOB");
        if (addingStaffError != null)
        {
            lblStaffError.setText(addingStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }
        
        //stores validated data in object
        Staff tempAddStaff = new Staff();
        tempAddStaff.staffID = staffID;
        tempAddStaff.staffForename = staffForename;
        tempAddStaff.staffSurname = staffSurname;
        tempAddStaff.staffDOB = staffDOB;
        tempAddStaff.staffEmail = staffEmail;
        tempAddStaff.staffAddress = staffAddress;
        tempAddStaff.staffRole = staffRole;
        tempAddStaff.staffTitle = staffTitle;
        tempAddStaff.staffPhoneNumber = staffPhoneNumber;
        if (staffAdmin.equals("false"))
        {
            tempAddStaff.staffAdmin = "Not Admin";
        }
        else
        {
            tempAddStaff.staffAdmin = "Admin";
        }
        tempAddStaff.staffPassword = staffPassword;

        //adds to list and writes to txt file for long term storage
        StaffList.addStaffToList(tempAddStaff);
        StaffList.writeStaffDataToFile();
        adminStaffResetTable_Click();

        //#resets the values of the text fields
        tfStaffIDInput.setText("");
        tfStaffForenameInput.setText("");
        tfStaffSurnameInput.setText("");
        tfStaffDOBInput.setText("");
        tfStaffEmailInput.setText("");
        tfStaffAddressInput.setText("");
        tfStaffRoleInput.setText("");
        tfStaffTitleInput.setText("");
        tfStaffPhoneNumberInput.setText("");
        lblStaffError.setText("");

        
        lblAdminStaffNotificationArea.setText("Added new staff member");
        currentNotification = ("Added new staff member");
        System.out.println("add staff end: " + System.nanoTime());
        addingStaffWindow.dispose();
    }

    /**
     * takes the input from the update window, validates, overwrites the record in the array then overwrites the file if successful
     */
    public void updatingStaffValues()
    {
        System.out.println("update staff start: " + System.nanoTime());

        //takes values from the text fields and stores then in local variables
        String staffID = tfStaffIDInput.getText().trim();
        String staffForename = tfStaffForenameInput.getText().trim();
        String staffSurname = tfStaffSurnameInput.getText().trim();
        String staffDOB = tfStaffDOBInput.getText().trim();
        String staffEmail = tfStaffEmailInput.getText().trim();
        String staffAddress = tfStaffAddressInput.getText().trim();
        String staffRole = tfStaffRoleInput.getText().trim();
        String staffTitle = tfStaffTitleInput.getText().trim();
        String staffPhoneNumber = tfStaffPhoneNumberInput.getText().trim();
        String staffPassword = tfStaffPasswordInput.getText().trim();
        // String testingRBwork = staffIsAdmin + "";
        // System.out.println(testingRBwork);
        String staffAdmin;
        if(rbAdminTrue.isSelected())
        {
            staffAdmin = "Admin";
        }
        else
        {
            staffAdmin = "Not Admin";
        }

        String updateStaffError;
        //presence checks to make sure that data is input
        updateStaffError = val.PresenceCheckError(staffID,"staffID");
        if (updateStaffError!= null)
        {
            lblStaffError.setText(updateStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        updateStaffError = val.PresenceCheckError(staffForename,"staffForename");
        if (updateStaffError!= null)
        {
            lblStaffError.setText(updateStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        updateStaffError = val.PresenceCheckError(staffSurname,"staffSurname");
        if (updateStaffError!= null)
        {
            lblStaffError.setText(updateStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        updateStaffError = val.PresenceCheckError(staffDOB,"staffDOB");
        if (updateStaffError!= null)
        {
            lblStaffError.setText(updateStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        updateStaffError = val.PresenceCheckError(staffEmail,"staffEmail");
        if (updateStaffError!= null)
        {
            lblStaffError.setText(updateStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        updateStaffError = val.PresenceCheckError(staffAddress,"staffAddress");
        if (updateStaffError!= null)
        {
            lblStaffError.setText(updateStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        updateStaffError = val.PresenceCheckError(staffRole,"staffRole");
        if (updateStaffError!= null)
        {
            lblStaffError.setText(updateStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        updateStaffError = val.PresenceCheckError(staffTitle,"staffTitle");
        if (updateStaffError!= null)
        {
            lblStaffError.setText(updateStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        updateStaffError = val.PresenceCheckError(staffPhoneNumber,"staffPhoneNumber");
        if (updateStaffError!= null)
        {
            lblStaffError.setText(updateStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        updateStaffError = val.PresenceCheckError(staffPassword,"staffPassword");
        if (updateStaffError!= null)
        {
            lblStaffError.setText(updateStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        updateStaffError = val.emailFormatCheckError(staffEmail, "staffEmail");
        if (updateStaffError!= null)
        {
            lblStaffError.setText(updateStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }

        updateStaffError = val.dateLengthCheckError(staffDOB, "staffDOB");
        if (updateStaffError!= null)
        {
            lblStaffError.setText(updateStaffError);
            lblStaffError.setLocation(500,250);
            return;
        }
        
        //stores validated data in object
        Staff tempStaffUpdate = new Staff();
        tempStaffUpdate.staffID = staffID;
        tempStaffUpdate.staffForename = staffForename;
        tempStaffUpdate.staffSurname = staffSurname;
        tempStaffUpdate.staffDOB = staffDOB;
        tempStaffUpdate.staffEmail = staffEmail;
        tempStaffUpdate.staffAddress = staffAddress;
        tempStaffUpdate.staffRole = staffRole;
        tempStaffUpdate.staffTitle = staffTitle;
        tempStaffUpdate.staffPhoneNumber = staffPhoneNumber;
        tempStaffUpdate.staffAdmin = staffAdmin;
        tempStaffUpdate.staffPassword = staffPassword;

        //adds to list and writes to txt file for long term storage
        StaffList.allStaff[selectedStaffUpdateRow] = tempStaffUpdate;
        StaffList.updateStaffDataToFile(selectedStaffUpdateRow);
        adminStaffResetTable_Click();

        //#resets the values of the text fields
        tfStaffIDInput.setText("");
        tfStaffForenameInput.setText("");
        tfStaffSurnameInput.setText("");
        tfStaffDOBInput.setText("");
        tfStaffEmailInput.setText("");
        tfStaffAddressInput.setText("");
        tfStaffRoleInput.setText("");
        tfStaffTitleInput.setText("");
        tfStaffPhoneNumberInput.setText("");
        lblStaffError.setText("");

        lblAdminStaffNotificationArea.setText("updated staff member");
        currentNotification = ("updated staff member");
        System.out.println("add staff end: " + System.nanoTime());
        addingStaffWindow.dispose();
    }


    //////////////////////////Hospital///////////////////////////////
    /**
     * defines the properties of the hospital window and calls the relevant methods
     */
    public void btnAdminHospitalScreen_Click()
    {
        cardLayout.show(cardPanel, "adminHospitalPanel");

        //defines adminStaffWindow properties
        adminWindow.setLayout(new GridLayout(1,1));
        adminWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        adminWindow.setSize(1200,765);
        adminWindow.setLocation(400,250);

        adminHospitalScreenComponents();

        adminWindow.add(adminHospitalPanel);

        adminWindow.setVisible(true);
    }

    /**
     * defines the properties of the components for the hospital screen 
     */
    public void adminHospitalScreenComponents()
    {
        adminHospitalPanel.removeAll();
        adminHospitalBannerPanel.removeAll();
        
        //Banner Panel properties
        adminHospitalBannerPanel.setBackground(Color.WHITE);
        adminHospitalBannerPanel.setSize(950,100);
        adminHospitalBannerPanel.setLocation(250,0);
        adminHospitalBannerPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK,2));

        //logo properties
        lblHospitalLogo.setIcon( new ImageIcon(nhsLogoPath));
        ImageIcon largeLogo = new ImageIcon(nhsLogoPath);
        Image largeLogoImg = largeLogo.getImage();
        Image smallLogoImg = largeLogoImg.getScaledInstance(250,100,0);
        ImageIcon smallLogo = new ImageIcon(smallLogoImg);
        lblHospitalLogo.setIcon(smallLogo);
        lblHospitalLogo.setIcon(smallLogo);
        lblHospitalLogo.setLocation(0,0);
        lblHospitalLogo.setSize(250,100);
        lblHospitalLogo.setOpaque(true);
        lblHospitalLogo.setBackground(nhsBlue);
        adminHospitalPanel.add(lblHospitalLogo);

        String hospitalIDTemp = idg.hospitalIDGenerator();

        //lblAdminHospitalLabel properties
        lblAdminHospitalLabel.setLocation(890,75);
        lblAdminHospitalLabel.setSize(60,25);
        lblAdminHospitalLabel.setText("Admin");
        lblAdminHospitalLabel.setOpaque(true);
        lblAdminHospitalLabel.setBackground(Color.WHITE);
        lblAdminHospitalLabel.setBorder(BorderFactory.createMatteBorder(0,0,2,2,Color.BLACK));
        adminHospitalBannerPanel.add(lblAdminHospitalLabel);

        //lblAdminHospital properties
        lblAdminHospital.setLocation(0,1);
        lblAdminHospital.setSize(500,99);
        lblAdminHospital.setText("Hospital");
        lblAdminHospital.setOpaque(true);
        lblAdminHospital.setFont(WelcomeFont);
        lblAdminHospital.setBackground(Color.WHITE);
        lblAdminHospital.setBorder(BorderFactory. createMatteBorder(1,2,2,0,Color.BLACK));
        lblAdminHospital.setVerticalAlignment(SwingConstants. TOP);
        adminHospitalBannerPanel.add(lblAdminHospital);

        //btnAdminHopsitalResetTable properties
        btnAdminHospitalResetTable.setLocation(250,150);
        btnAdminHospitalResetTable.setSize(100,25);
        btnAdminHospitalResetTable.setText("Reset");
        btnAdminHospitalResetTable.setBackground(standardBlue);
        btnAdminHospitalResetTable.setForeground(Color.WHITE);
        adminHospitalPanel.add(btnAdminHospitalResetTable);

        //btnAdminHospitalSearchHospital properties
        btnAdminHospitalSearchHospital.setLocation(375,150);
        btnAdminHospitalSearchHospital.setSize(100,25);
        btnAdminHospitalSearchHospital.setText("Search");
        btnAdminHospitalSearchHospital.setBackground(standardBlue);
        btnAdminHospitalSearchHospital.setForeground(Color.WHITE);
        adminHospitalPanel.add(btnAdminHospitalSearchHospital);

        //lblHospitalSearchStatus properties
        lblHospitalSearchStatus.setLocation(421,140);
        lblHospitalSearchStatus.setSize(7,7);
        lblHospitalSearchStatus.setOpaque(true);
        lblHospitalSearchStatus.setBorder(BorderFactory.createMatteBorder(1,1,1,1,Color.BLACK));
        adminHospitalPanel.add(lblHospitalSearchStatus);
        
        //btnAdminHospitalSortHospital properties
        btnAdminHospitalSortHospital.setLocation(500,150);
        btnAdminHospitalSortHospital.setSize(100,25);
        btnAdminHospitalSortHospital.setText("Sort");
        btnAdminHospitalSortHospital.setBackground(standardBlue);
        btnAdminHospitalSortHospital.setForeground(Color.WHITE);
        adminHospitalPanel.add(btnAdminHospitalSortHospital);

        
        
        //btnAdminHospitalAddHospital properties
        btnAdminHospitalAddHospital.setLocation(625,150);
        btnAdminHospitalAddHospital.setSize(100,25);
        btnAdminHospitalAddHospital.setText("Add");
        btnAdminHospitalAddHospital.setBackground(standardBlue);
        btnAdminHospitalAddHospital.setForeground(Color.WHITE);
        adminHospitalPanel.add( btnAdminHospitalAddHospital);

        //btnAdminHospitalDeleteHospital properties
        btnAdminHospitalDeleteHospital.setLocation(750,150);
        btnAdminHospitalDeleteHospital.setSize(100,25);
        btnAdminHospitalDeleteHospital.setText("Delete");
        btnAdminHospitalDeleteHospital.setBackground(standardBlue);
        btnAdminHospitalDeleteHospital.setForeground(Color.WHITE);
        adminHospitalPanel.add(btnAdminHospitalDeleteHospital);

        // defines btnBackAH properties
        btnBackAH.setLocation(100,120);
        btnBackAH.setSize(70,25);
        btnBackAH.setText("⬅");
        btnBackAH.setBackground(standardBlue);
        btnBackAH.setForeground(Color.WHITE);
        adminHospitalPanel.add(btnBackAH);

        //adminHospitalDemoTable properties
        adminHospitalDemoTableScroll.setSize(700,350);
        adminHospitalDemoTableScroll.setLocation(250,200);
        adminHospitalPanel.add(adminHospitalDemoTableScroll);
        adminHospitalResetTable_Click();

        // notification panel properties
        adminHospitalNotificationPanel.setLocation(0,700);
        adminHospitalNotificationPanel.setSize(400,25);
        adminHospitalNotificationPanel.setBackground(Color.WHITE);
        adminHospitalNotificationPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK,1));
        adminHospitalPanel.add(adminHospitalNotificationPanel);

        //notification area label properties
        lblAdminHospitalNotificationArea.setLocation(1,1);
        lblAdminHospitalNotificationArea.setSize(398,23);
        lblAdminHospitalNotificationArea.setText(lblAdminMenuNotificationArea.getText());
        lblAdminHospitalNotificationArea.setOpaque(true);
        lblAdminHospitalNotificationArea.setText(currentNotification);
        lblAdminHospitalNotificationArea.setBackground(Color.WHITE);
        lblAdminHospitalNotificationArea.setHorizontalAlignment(SwingConstants.LEFT);
        adminHospitalNotificationPanel.add(lblAdminHospitalNotificationArea);

        adminHospitalPanel.revalidate();
        adminHospitalPanel.repaint();
        
        adminHospitalBannerPanel.revalidate();
        adminHospitalBannerPanel.repaint();
        
        adminHospitalPanel.add(adminHospitalBannerPanel);
        adminHospitalPanel.setBackground(nhsGrey);
    }

    /**
     * removes the rows from the table
     */
    public void removeAllAdminHospitalRows()
    {
        int numOfRows = adminHospitalModel.getRowCount();
        numOfRows = numOfRows - 1;
        for (int i=numOfRows; i>=0;i--)
        {
            adminHospitalModel.removeRow(i);
        }
    }

    /**
     * adds the rows to the table
     */
    public void adminHospitalAddAllRows()
    {
        int numberOfHospital = HospitalList.totalHospital;
        // iterates through the number of the hospitals, fills a temp array and adds to the table
        for(int i=0; i<numberOfHospital; i++)
        {
            Hospital tempH = new Hospital();
            tempH = HospitalList.allHospital[i];
            String[] tempHospitalData = new String[4];
            tempHospitalData[0] = tempH.hospitalID;
            tempHospitalData[1] = tempH.hospitalName;
            tempHospitalData[2] = tempH.hospitalAddress;
            tempHospitalData[3] = tempH.hospitalPhoneNumber;

            adminHospitalModel.addRow(tempHospitalData);
        }
    }

    /**
     * resets hospital table
     */
    public void adminHospitalResetTable_Click()
    {
        removeAllAdminHospitalRows();

        HospitalList.readHospitalDataFromFile();

        adminHospitalAddAllRows();

        lblAdminHospitalNotificationArea.setText("Reset hospital table");
        currentNotification = ("Reset hospital table");
        lblHospitalSearchStatus.setBackground(Color.WHITE);
    }

    /**
     * takes selected row and passes into delete method to delete item
     */
    public void adminHospitalDeleteHospital_Click()
    {
        int selectedRow = adminHospitalDemoTable.getSelectedRow();

        HospitalList.deleteHospitalDataFromFile(selectedRow);

        removeAllAdminHospitalRows();

        adminHospitalResetTable_Click();

        lblAdminHospitalNotificationArea.setText("Deleted hospital");
        currentNotification = ("Deleted Hospital");
    }

    /**
     * allows for back button to work for admin staff screen
     */
    public void btnBackAHFunctionality()
    {
        cardLayout.show(cardPanel, "adminHospital");
    }

    /**
     * takes a search value and calls the search method, returns the index location and fills a temp array, then it adds to the table.
     */
    public void btnHospitalSearchTable_Click()
    {
        String error;

        String searchHospital = JOptionPane.showInputDialog("Search Hospital Name:").trim();
        System.out.println(searchHospital);
        error = val.LengthCheckError(searchHospital, "SearchValue");
        System.out.println(error);
        
        // compares each iterative item in allHospital array and compares to search term - if a match is found then the index is recorded
        if (error == null)
        {
            System.out.println("search hospital start: " + System.nanoTime());
            int foundAtArrayLocation = HospitalList.searchByHospitalName(searchHospital);
            System.out.println(foundAtArrayLocation);
            if (foundAtArrayLocation == -1)
            {
                JOptionPane.showMessageDialog(null,"Record not found");
            }
            else
            {
                removeAllAdminHospitalRows();

                // assigns value to array to add to model
                String[] tempHospitalSearchValue = new String[4];
                tempHospitalSearchValue[0] = HospitalList.allHospital[foundAtArrayLocation]. hospitalID;
                tempHospitalSearchValue[1] = HospitalList.allHospital[foundAtArrayLocation]. hospitalName;
                tempHospitalSearchValue[2] = HospitalList.allHospital[foundAtArrayLocation]. hospitalAddress;
                tempHospitalSearchValue[3] = HospitalList.allHospital[foundAtArrayLocation]. hospitalPhoneNumber;

                adminHospitalModel. addRow(tempHospitalSearchValue);
                System.out.println("search hospital end: " + System.nanoTime());
                lblAdminTestNotificationArea.setText("Searched hospital table for hospital Name: " + searchHospital);
                currentNotification = ("Searched hospital table for hospital Name: " + searchHospital);
                lblHospitalSearchStatus.setBackground(Color.GREEN);
            }
        }
        else
        {
            if (searchHospital.equals(""))
            {
                JOptionPane.showInputDialog(error).trim();
                error = val.LengthCheckError(searchHospital, "SearchValue");
                JOptionPane.showMessageDialog(null, error);
                // compares each iterative item in allStaff array and compares to search term - if a match is found then the index is recorded
                if (error == null)
                {
                    int foundAtArrayLocation = HospitalList.searchByHospitalName(searchHospital);

                    if (foundAtArrayLocation == -1)
                    {
                        JOptionPane.showMessageDialog(null,"Record not found");
                    }
                    else
                    {
                        removeAllAdminHospitalRows();

                        // assigns value to array to add to model
                        String[] tempHospitalSearchValue = new String[4];
                        tempHospitalSearchValue[0] = HospitalList.allHospital[foundAtArrayLocation]. hospitalID;
                        tempHospitalSearchValue[1] = HospitalList.allHospital[foundAtArrayLocation]. hospitalName;
                        tempHospitalSearchValue[2] = HospitalList.allHospital[foundAtArrayLocation]. hospitalAddress;
                        tempHospitalSearchValue[3] = HospitalList.allHospital[foundAtArrayLocation]. hospitalPhoneNumber;

                        adminHospitalModel. addRow(tempHospitalSearchValue);
                        lblAdminTestNotificationArea.setText("Searched hospital table for hospital Name: " + searchHospital);
                        currentNotification = ("Searched hospital table for hospital Name: " + searchHospital);
                        lblHospitalSearchStatus.setBackground(Color.GREEN);
                    }

                }
                else
                {
                    JOptionPane.showMessageDialog(null, error);
                }
            }
        }
    }

    /**
     * swaps between the ascending and descending sorts
     */
    public void btnHospitalSortTable_Click()
    {
        removeAllAdminHospitalRows();
        
        if (hospitalSortDoubleClick == false)
        {
            HospitalList.sortByNameDescending();
            hospitalSortDoubleClick = true;
        }
        else
        {
            HospitalList.sortByNameAscending();
            hospitalSortDoubleClick = false;
        }
        
        adminHospitalAddAllRows();
    }

    /**
     * defines the properties of the window for adding (and updating) the hospital and calls the relevant methods
     */
    public void addingHospitalFrame()
    {
        addingHospitalWindow.setLayout(new GridLayout(1,1));
        addingHospitalWindow.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        addingHospitalWindow.setSize(700,600);
        addingHospitalWindow.setLocation(700,200);

        addingHospitalComponents(); // calls method to set components 

        addingHospitalWindow.add(addingHospitalPanel); // adds panel to window

        addingHospitalWindow.setVisible(true); // makes window visible
    }

    /**
     * defines the properties of the components to be added to the addingHospitalPanel
     */
    public void addingHospitalComponents()
    {
        String hospitalIDTemp = idg.hospitalIDGenerator();
        HospitalList.compareHospitalID(hospitalIDTemp);

        //lblHospitalID properties
        lblHospitalID.setLocation(100,50);
        lblHospitalID.setSize(100,25);
        lblHospitalID.setText("Hospital ID:");
        lblHospitalID.setOpaque(true);
        lblHospitalID.setBackground(nhsGrey);
        addingHospitalPanel.add(lblHospitalID);

        //tfHospitalIDInput properties
        tfHospitalIDInput.setLocation(225,50);
        tfHospitalIDInput.setSize(200,25);
        tfHospitalIDInput.setText(hospitalIDTemp);
        addingHospitalPanel.add(tfHospitalIDInput);

        //lblHospitalName properties
        lblHospitalName.setLocation(100,100);
        lblHospitalName.setSize(100,25);
        lblHospitalName.setText("Name:");
        lblHospitalName.setOpaque(true);
        lblHospitalName.setBackground(nhsGrey);
        addingHospitalPanel.add(lblHospitalName);

        //tfHospitalNameInput properties
        tfHospitalNameInput.setLocation(225,100);
        tfHospitalNameInput.setSize(100,25);
        addingHospitalPanel.add(tfHospitalNameInput);

        //lblHospitalAddress
        lblHospitalAddress.setLocation(100,150);
        lblHospitalAddress.setSize(100,25);
        lblHospitalAddress.setText("Address:");
        lblHospitalAddress.setOpaque(true);
        lblHospitalAddress.setBackground(nhsGrey);
        addingHospitalPanel.add(lblHospitalAddress);

        //tfHospitalAddressInput properties
        tfHospitalAddressInput.setLocation(225,150);
        tfHospitalAddressInput.setSize(200,25);
        addingHospitalPanel.add(tfHospitalAddressInput);

        //lblHospitalPhoneNumber properties
        lblHospitalPhoneNumber.setLocation(100,200);
        lblHospitalPhoneNumber.setSize(100,25);
        lblHospitalPhoneNumber.setText("Phone Number:");
        lblHospitalPhoneNumber.setOpaque(true);
        lblHospitalPhoneNumber.setBackground(nhsGrey);
        addingHospitalPanel.add(lblHospitalPhoneNumber);

        //tfHospitalPhoneNumberInput properties
        tfHospitalPhoneNumberInput.setLocation(225,200);
        tfHospitalPhoneNumberInput.setSize(200,25);
        addingHospitalPanel.add(tfHospitalPhoneNumberInput);

        //btnAddHospital properties
        btnAddHospitalItems.setLocation(275,250);
        btnAddHospitalItems.setSize(100,50);
        btnAddHospitalItems.setText("Save");
        btnAddHospitalItems.setBackground(standardGreen);
        addingHospitalPanel.add(btnAddHospitalItems);

        //lbl Error properties
        lblHospitalError.setSize(200,25);
        lblHospitalError.setOpaque(true);
        lblHospitalError.setBackground(nhsGrey);
        addingHospitalPanel.add(lblHospitalError);

        addingHospitalPanel.setBackground(nhsGrey);
    }

    /**
     * takes the value of the text inputs and validates them then adds to the file if it passes validation
     */
    public void addingHospitalValues()
    {
        System.out.println("add hospital start: " + System.nanoTime());

        // take input from add hospital panel
        String hospitalID = tfHospitalIDInput.getText().trim();
        String hospitalName = tfHospitalNameInput.getText().trim();
        String hospitalAddress = tfHospitalAddressInput.getText().trim();
        String hospitalPhoneNumber = tfHospitalPhoneNumberInput.getText().trim();

        String error;

        error = val.PresenceCheckError(hospitalID, "hospitalID");
        if (error != null)
        {
            lblHospitalError.setText(error);
            lblHospitalError.setLocation(450,50);
            return;
        }

        error = val.PresenceCheckError(hospitalName, "hospitalName");
        if (error != null)
        {
            lblHospitalError.setText(error);
            lblHospitalError.setLocation(450,100);
            return;
        }

        error = val.PresenceCheckError(hospitalAddress, "hospitalAddress");
        if (error != null)
        {
            lblHospitalError.setText(error);
            lblHospitalError.setLocation(450,150);
            return;
        }

        error = val.PresenceCheckError(hospitalPhoneNumber, "hospitalPhoneNumber");
        if (error != null)
        {
            lblHospitalError.setText(error);
            lblHospitalError.setLocation(450,200);
            return;
        }

        error = val.LengthCheckError(hospitalPhoneNumber, "hospitalPhonenNumber");
        if (error != null)
        {
            lblHospitalError.setText(error);
            lblHospitalError.setLocation(450,200);
            return;
        }

        Hospital tempAddingHospital = new Hospital();
        tempAddingHospital.hospitalID = hospitalID;
        tempAddingHospital.hospitalName = hospitalName;
        tempAddingHospital.hospitalAddress = hospitalAddress;
        tempAddingHospital.hospitalPhoneNumber = hospitalPhoneNumber;

        HospitalList.addHospitalToList(tempAddingHospital);
        HospitalList.writeHospitalDataToFile();
        adminHospitalResetTable_Click();

        System.out.println(HospitalList.allHospital[HospitalList.totalHospital]);

        //#reset values for text input just before closing
        tfHospitalIDInput.setText("");
        tfHospitalNameInput.setText("");
        tfHospitalAddressInput.setText("");
        tfHospitalPhoneNumberInput.setText("");
        lblHospitalError.setText("");

        lblAdminHospitalNotificationArea.setText("Added new hospital");
        currentNotification = ("Added new hospital");
        System.out.println("add hospital end: " + System.nanoTime());
        addingHospitalWindow.dispose();
    }

    ///////////////////test///////////////////
    /**
     * defines window for test panel
     */
    public void btnAdminTestScreen_Click()
    {
        cardLayout.show(cardPanel, "adminTestPanel");

        //defines adminStaffWindow properties
        adminWindow.setLayout(new GridLayout(1,1));
        adminWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        adminWindow.setSize(1200,765);
        adminWindow.setLocation(400,250);

        adminTestScreenComponents();

        adminWindow.add(adminTestPanel);

        adminWindow.setVisible(true);
    }

    /**
     * adds and defines components for test screen
     */
    public void adminTestScreenComponents()
    {
        adminTestPanel.removeAll();
        adminTestBannerPanel.removeAll();
        
        
        
        //Banner Panel properties
        adminTestBannerPanel.setBackground(Color.WHITE);
        adminTestBannerPanel.setSize(950,100);
        adminTestBannerPanel.setLocation(250,0);
        adminTestBannerPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK,2));

        //logo properties
        lblTestLogo.setIcon( new ImageIcon(nhsLogoPath));
        ImageIcon largeLogo = new ImageIcon(nhsLogoPath);
        Image largeLogoImg = largeLogo.getImage();
        Image smallLogoImg = largeLogoImg.getScaledInstance(250,100,0);
        ImageIcon smallLogo = new ImageIcon(smallLogoImg);
        lblTestLogo.setIcon(smallLogo);
        lblTestLogo.setIcon(smallLogo);
        lblTestLogo.setLocation(0,0);
        lblTestLogo.setSize(250,100);
        lblTestLogo.setOpaque(true);
        lblTestLogo.setBackground(nhsBlue);
        adminTestPanel.add(lblTestLogo);

        //lblAdminTestLabel properties
        lblAdminTestLabel.setLocation(890,75);
        lblAdminTestLabel.setSize(60,25);
        lblAdminTestLabel.setText("Admin");
        lblAdminTestLabel.setOpaque(true);
        lblAdminTestLabel.setBackground(Color.WHITE);
        lblAdminTestLabel.setBorder(BorderFactory.createMatteBorder(0,0,2,2,Color.BLACK));
        adminTestBannerPanel.add(lblAdminTestLabel);

        //lblAdminTest properties
        lblAdminTest.setLocation(0,1);
        lblAdminTest.setSize(150,99);
        lblAdminTest.setText("Test");
        lblAdminTest.setOpaque(true);
        lblAdminTest.setFont(WelcomeFont);
        lblAdminTest.setBackground(Color.WHITE);
        lblAdminTest.setBorder(BorderFactory.createMatteBorder(1,2,2,0,Color.BLACK));
        lblAdminTest.setVerticalAlignment(SwingConstants.TOP);
        adminTestBannerPanel.add(lblAdminTest);

        //btnAdminTestResetTable properties
        btnAdminTestResetTable.setLocation(250,150);
        btnAdminTestResetTable.setSize(100,25);
        btnAdminTestResetTable.setText("Reset");
        btnAdminTestResetTable.setBackground(standardBlue);
        btnAdminTestResetTable.setForeground(Color.WHITE);
        adminTestPanel.add(btnAdminTestResetTable);

        btnAdminTestSearchTest.setLocation(375,150);
        btnAdminTestSearchTest.setSize(100,25);
        
        btnAdminTestSearchTest.setText("Search");
        btnAdminTestSearchTest.setBackground(standardBlue);
        btnAdminTestSearchTest.setForeground(Color.WHITE);
        adminTestPanel.add(btnAdminTestSearchTest);

        // lblTestSearchStatus properties
        lblTestSearchStatus.setLocation(421,140);
        lblTestSearchStatus.setSize(7,7);
        lblTestSearchStatus.setOpaque(true);
        lblTestSearchStatus.setBorder(BorderFactory.createMatteBorder(1,1,1,1,Color.BLACK));
        adminTestPanel.add(lblTestSearchStatus);
        
        btnAdminTestSortTest.setLocation(500,150);
        btnAdminTestSortTest.setSize(100,25);
        btnAdminTestSortTest.setText("Sort");
        btnAdminTestSortTest.setBackground(standardBlue);
        btnAdminTestSortTest.setForeground(Color.WHITE);
        adminTestPanel.add(btnAdminTestSortTest);
        
        //btnAdminTestAddTest properties
        btnAdminTestAddTest.setLocation(625,150);
        btnAdminTestAddTest.setSize(100,25);
        btnAdminTestAddTest.setText("Add");
        btnAdminTestAddTest.setBackground(standardBlue);
        btnAdminTestAddTest.setForeground(Color.WHITE);
        adminTestPanel.add(btnAdminTestAddTest);

        //btnAdminTestUpdateTest
        btnAdminTestUpdateTest.setLocation(750,150);
        btnAdminTestUpdateTest.setSize(100,25);
        btnAdminTestUpdateTest.setText("Update");
        btnAdminTestUpdateTest.setBackground(standardBlue);
        btnAdminTestUpdateTest.setForeground(Color.WHITE);
        adminTestPanel.add(btnAdminTestUpdateTest);

        //btnAdminTestDeleteTest properties
        btnAdminTestDeleteTest.setLocation(875,150);
        btnAdminTestDeleteTest.setSize(100,25);
        btnAdminTestDeleteTest.setText("Delete");
        btnAdminTestDeleteTest.setBackground(standardBlue);
        btnAdminTestDeleteTest.setForeground(Color.WHITE);
        adminTestPanel.add(btnAdminTestDeleteTest);

        // defines btnBackAT properties
        btnBackAT.setLocation(100,120);
        btnBackAT.setSize(70,25);
        btnBackAT.setText("⬅");
        btnBackAT.setBackground(standardBlue);
        btnBackAT.setForeground(Color.WHITE);
        adminTestPanel.add(btnBackAT);

        //adminTestDemoTable properties
        adminTestDemoTableScroll.setSize(700,350);
        adminTestDemoTableScroll.setLocation(250,200);
        adminTestPanel.add(adminTestDemoTableScroll);
        adminTestResetTable_Click();

        // notification panel properties
        adminTestNotificationPanel.setLocation(0,700);
        adminTestNotificationPanel.setSize(400,25);
        adminTestNotificationPanel.setBackground(Color.WHITE);
        adminTestNotificationPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK,1));
        adminTestPanel.add(adminTestNotificationPanel);

        //notification area label properties
        lblAdminTestNotificationArea.setLocation(1,1);
        lblAdminTestNotificationArea.setSize(398,23);
        lblAdminTestNotificationArea.setText(lblAdminMenuNotificationArea.getText());
        lblAdminTestNotificationArea.setOpaque(true);
        lblAdminTestNotificationArea.setText(currentNotification);
        lblAdminTestNotificationArea.setBackground(Color.WHITE);
        lblAdminTestNotificationArea.setHorizontalAlignment(SwingConstants.LEFT);
        adminTestNotificationPanel.add(lblAdminTestNotificationArea);

        adminTestPanel.revalidate();
        adminTestPanel.repaint();
        
        adminTestBannerPanel.revalidate();
        adminTestBannerPanel.repaint();
        
        adminTestPanel.add(adminTestBannerPanel);
        adminTestPanel.setBackground(nhsGrey);
    }

    /**
     * removes all rows of the table
     */
    public void removeAllAdminTestRows()
    {
        int numOfRows = adminTestModel.getRowCount();
        numOfRows = numOfRows - 1;
        for (int i=numOfRows; i>=0;i--)
        {
            adminTestModel.removeRow(i);
        }
    }

    /**
     * iterates through each record in file and adds rows to the table
     */
    public void adminTestAddAllRows()
    {
        int numberOfTest = TestList.totalTest;
        for(int i=0; i<numberOfTest; i++)
        {
            Test tempT = new Test();
            tempT = TestList.allTest[i];
            String[] tempTestData = new String[4];
            tempTestData[0] = tempT.testID;
            tempTestData[1] = tempT.testName;
            tempTestData[2] = tempT.testRoom;
            tempTestData[3] = tempT.typeOfTest;

            adminTestModel.addRow(tempTestData);
        }
    }

    /**
     * resets table by removing and adding table records
     */
    public void adminTestResetTable_Click()
    {
        removeAllAdminTestRows();

        TestList.readTestDataFromFile();

        adminTestAddAllRows();

        lblAdminTestNotificationArea.setText("Reset test table");
        currentNotification = ("Reset test table");
        lblTestSearchStatus.setBackground(Color.WHITE);
    }

    /**
     * calls delete record method
     */
    public void adminTestDeleteTest_Click()
    {
        int selectedRow = adminTestDemoTable.getSelectedRow();

        TestList.deleteTestDataFromFile(selectedRow);

        removeAllAdminTestRows();

        adminTestResetTable_Click();

        lblAdminTestNotificationArea.setText("Deleted test");
        currentNotification = ("Deleted test");
    }

    /**
     * allows for back button to work for admin test screen
     */
    public void btnBackATFunctionality()
    {
        cardLayout.show(cardPanel, "adminMenuPanel");
    }

    /**
     * provides functionality for searching the table via testID
     */
    public void btnTestSearchTable_Click()
    {
        String error;

        String searchTest = JOptionPane.showInputDialog("Search Test ID:").trim();
        System.out.println(searchTest);
        error = val.LengthCheckError(searchTest, "SearchValue");

        // compares each iterative item in allStaff array and compares to search term - if a match is found then the index is recorded
        if (error == null)
        {
            System.out.println("search hospital start: " + System.nanoTime());
            int foundAtArrayLocation = TestList.searchByTestID(searchTest);

            if (foundAtArrayLocation == -1)
            {
                JOptionPane.showMessageDialog(null,"Record not found");
            }
            else
            {
                removeAllAdminTestRows();

                // assigns value to array to add to model
                String[] tempTestSearchValue = new String[4];
                tempTestSearchValue[0] = TestList.allTest[foundAtArrayLocation]. testID;
                tempTestSearchValue[1] = TestList.allTest[foundAtArrayLocation]. testName;
                tempTestSearchValue[2] = TestList.allTest[foundAtArrayLocation]. testRoom;
                tempTestSearchValue[3] = TestList.allTest[foundAtArrayLocation]. typeOfTest;

                adminTestModel. addRow(tempTestSearchValue);
                System.out.println("search hospital end: " + System.nanoTime());
                lblAdminTestNotificationArea.setText("Searched test table for test ID: " + searchTest);
                currentNotification = ("Searched test table for test ID: " + searchTest);
                lblTestSearchStatus.setBackground(Color.GREEN);
            }
        }
        else
        {
            if (searchTest.equals(""))
            {
                JOptionPane.showInputDialog(error).trim();
                error = val.LengthCheckError(searchTest, "SearchValue");

                // compares each iterative item in allStaff array and compares to search term - if a match is found then the index is recorded
                if (error == null)
                {
                    int foundAtArrayLocation = TestList.searchByTestID(searchTest);

                    if (foundAtArrayLocation == -1)
                    {
                        JOptionPane.showMessageDialog(null,"Record not found");
                    }
                    else
                    {
                        removeAllAdminTestRows();

                        // assigns value to array to add to model
                        String[] tempTestSearchValue = new String[4];
                        tempTestSearchValue[0] = TestList.allTest[foundAtArrayLocation]. testID;
                        tempTestSearchValue[1] = TestList.allTest[foundAtArrayLocation]. testName;
                        tempTestSearchValue[2] = TestList.allTest[foundAtArrayLocation]. testRoom;
                        tempTestSearchValue[3] = TestList.allTest[foundAtArrayLocation]. typeOfTest;

                        adminTestModel. addRow(tempTestSearchValue);
                        lblAdminTestNotificationArea.setText("Searched test table for test ID: " + searchTest);
                        currentNotification = ("Searched test table for test ID: " + searchTest);
                        lblTestSearchStatus.setBackground(Color.GREEN);
                    }

                }
                else
                {
                    JOptionPane.showMessageDialog(null, error);
                }
            }
        }
    }

    public void btnTestSortTable_Click()
    {
        removeAllAdminTestRows();

        if (testSortDoubleClick == false)
        {
            TestList.sortByTestNameDescending();
            testSortDoubleClick = true;
        }
        else
        {
            TestList.sortByTestNameAscending();
            testSortDoubleClick = false;
        }

        adminTestAddAllRows();
    }

    /**
     * Creates the frame to add values for new entries
     */
    public void addingTestFrame()
    {
        addingTestWindow.setLayout(new GridLayout(1,1));
        addingTestWindow.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        addingTestWindow.setSize(700,600);
        addingTestWindow.setLocation(700,200);

        addingTestComponents(); // calls method to set components 

        addingTestWindow.add(addingTestPanel); // adds panel to window

        addingTestWindow.setVisible(true); // makes window visible
    }

    /**
     * adds components to panel
     */
    public void addingTestComponents()
    {
        addingTestPanel.removeAll();
        
        String testIDTemp = idg.testIDGenerator();
        TestList.compareTestID(testIDTemp);

        //lbltestID properties
        lblTestID.setLocation(100,50);
        lblTestID.setSize(100,25);
        lblTestID.setText("Test ID:");
        lblTestID.setOpaque(true);
        lblTestID.setBackground(nhsGrey);
        addingTestPanel.add(lblTestID);

        //tfTestIDInput properties
        tfTestIDInput.setLocation(225,50);
        tfTestIDInput.setSize(200,25);
        tfTestIDInput.setText(testIDTemp);
        addingTestPanel.add(tfTestIDInput);

        //lblTestName properties
        lblTestName.setLocation(100,100);
        lblTestName.setSize(100,25);
        lblTestName.setText("Test Name:");
        lblTestName.setOpaque(true);
        lblTestName.setBackground(nhsGrey);
        addingTestPanel.add(lblTestName);

        //tfTestName properties
        tfTestNameInput.setLocation(225,100);
        tfTestNameInput.setSize(200,25);
        addingTestPanel.add(tfTestNameInput);

        //lblTestRoom properties
        lblTestRoom.setLocation(100,150);
        lblTestRoom.setSize(100,25);
        lblTestRoom.setText("Room:");
        lblTestRoom.setOpaque(true);
        lblTestRoom.setBackground(nhsGrey);
        addingTestPanel.add(lblTestRoom);

        //tfTestRoomInput properties
        tfTestRoomInput.setLocation(225,150);
        tfTestRoomInput.setSize(200,25);
        addingTestPanel.add(tfTestRoomInput);

        //lblTestType
        lblTypeOfTest.setLocation(100,200);
        lblTypeOfTest.setSize(100,25);
        lblTypeOfTest.setText("Type of Test:");
        lblTypeOfTest.setOpaque(true);
        lblTypeOfTest.setBackground(nhsGrey);
        addingTestPanel.add(lblTypeOfTest);

        //tfTestTypeInput properties
        tfTypeOfTestInput.setLocation(225,200);
        tfTypeOfTestInput.setSize(200,25);
        addingTestPanel.add(tfTypeOfTestInput);

        //btnAddTest properties
        btnAddTestItems.setLocation(275,250);
        btnAddTestItems.setSize(100,50);
        btnAddTestItems.setText("Save");
        btnAddTestItems.setBackground(standardGreen);

        //btnUpdateTestItems properties
        btnUpdateTestItems.setLocation(275,250);
        btnUpdateTestItems.setSize(100,50);
        btnUpdateTestItems.setText("Update");
        btnUpdateTestItems.setBackground(standardGreen);

        if (addTestButtonPressed == true)
        {
            addingTestPanel.add(btnAddTestItems);

            tfTestIDInput.setText("");
            tfTestNameInput.setText("");
            tfTestRoomInput.setText("");
            tfTypeOfTestInput.setText("");
            
            addingTestPanel.revalidate();
            addingTestPanel.repaint();
        }
        else
        {
            addingTestPanel.add(btnUpdateTestItems);

            selectedTestUpdateRow = adminTestDemoTable.getSelectedRow();
            String tempID = (String) adminTestDemoTable.getValueAt(selectedTestUpdateRow, 0);
            System.out.println(tempID);
            int selectedTestRowID = TestList.searchByTestID(tempID);
            Test tempUpdateTest = TestList.allTest[selectedTestRowID];

            tfTestIDInput.setText(tempUpdateTest.testID);
            tfTestNameInput.setText(tempUpdateTest.testName);
            tfTestRoomInput.setText(tempUpdateTest.testRoom);
            tfTypeOfTestInput.setText(tempUpdateTest.typeOfTest);
            
            addingTestPanel.revalidate();
            addingTestPanel.repaint();
        }

        //lbl Error properties
        lblTestError.setSize(200,25);
        lblTestError.setOpaque(true);
        lblTestError.setBackground(nhsGrey);
        addingTestPanel.add(lblTestError);

        addingTestPanel.setBackground(nhsGrey);
    }

    /**
     * Recieves data input and writes to the file
     */
    public void updatingTestValues()
    {
        System.out.println("update test start: " + System.nanoTime());

        String testID = tfTestIDInput.getText().trim();
        String testName = tfTestNameInput.getText().trim();
        String testRoom = tfTestRoomInput.getText().trim();
        String typeOfTest = tfTypeOfTestInput.getText().trim();

        String error;

        error = val.PresenceCheckError(testID, "testID");
        if (error != null)
        {
            lblTestError.setText(error);
            lblTestError.setLocation(450,50);
            return;
        }

        error = val.PresenceCheckError(testName, "testName");
        if (error != null)
        {
            lblTestError.setText(error);
            lblTestError.setLocation(450,100);
            return;
        }

        error = val.PresenceCheckError(testRoom, "testRoom");
        if (error != null)
        {
            lblTestError.setText(error);
            lblTestError.setLocation(450,150);
            return;
        }

        error = val.PresenceCheckError(typeOfTest, "typeOfTest");
        if (error != null)
        {
            lblTestError.setText(error);
            lblTestError.setLocation(450,200);
            return;
        }

        //adds values to object
        Test tempUpdateTest = new Test();
        tempUpdateTest.testID = testID;
        tempUpdateTest.testName = testName;
        tempUpdateTest.testRoom = testRoom;
        tempUpdateTest.typeOfTest = typeOfTest;

        //displays on table
        TestList.allTest[selectedTestUpdateRow] = tempUpdateTest;
        TestList.updateTestDataToFile(selectedTestUpdateRow);
        adminTestResetTable_Click();

        //clears textfield value
        tfTestIDInput.setText("");
        tfTestNameInput.setText("");
        tfTestRoomInput.setText("");
        tfTypeOfTestInput.setText("");
        lblTestError.setText("");

        lblAdminTestNotificationArea.setText("Added new test");
        currentNotification = ("Added new test");
        System.out.println("update test end: " + System.nanoTime());
        addingTestWindow.dispose();
    }

    /**
     * takes the value of the textfields, validates them and, if successful, writes them to the file and resets the table
     */
    public void addingTestValues()
    {
        System.out.println("add test start: " + System.nanoTime());

        String testID = tfTestIDInput.getText().trim();
        String testName = tfTestNameInput.getText().trim();
        String testRoom = tfTestRoomInput.getText().trim();
        String typeOfTest = tfTypeOfTestInput.getText().trim();

        String error;

        error = val.PresenceCheckError(testID, "testID");
        if (error != null)
        {
            lblTestError.setText(error);
            lblTestError.setLocation(450,50);
            return;
        }

        error = val.PresenceCheckError(testName, "testName");
        if (error != null)
        {
            lblTestError.setText(error);
            lblTestError.setLocation(450,100);
            return;
        }

        error = val.PresenceCheckError(testRoom, "testRoom");
        if (error != null)
        {
            lblTestError.setText(error);
            lblTestError.setLocation(450,150);
            return;
        }

        error = val.PresenceCheckError(typeOfTest, "typeOfTest");
        if (error != null)
        {
            lblTestError.setText(error);
            lblTestError.setLocation(450,200);
            return;
        }

        //adds values to object
        test.testID = testID;
        test.testName = testName;
        test.testRoom = testRoom;
        test.typeOfTest = typeOfTest;

        //displays on table
        TestList.addTestToList(test);
        TestList.writeTestDataToFile();
        adminTestResetTable_Click();

        //clears textfield value
        tfTestIDInput.setText("");
        tfTestNameInput.setText("");
        tfTestRoomInput.setText("");
        tfTypeOfTestInput.setText("");
        lblTestError.setText("");

        lblAdminTestNotificationArea.setText("updated test:" + testID);
        currentNotification = ("updated test:" + testID);
        System.out.println("add test end: " + System.nanoTime());
        addingTestWindow.dispose();
    }

    /**
     * disposes all of the windows and opens the login window
     */
    public void logOut()
    {
        adminWindow.dispose();
        staffWindow.dispose();
        addingPatientWindow.dispose();
        addingReferralWindow.dispose();
        addingReferrerWindow.dispose();
        addingStaffWindow.dispose();
        addingTestWindow.dispose();
        addingHospitalWindow.dispose();

        tfUsernameInput.setText("");
        tfPasswordInput.setText("");
        loginFrame();
    }

    public static void main (String [] args)
    {
        GUI pg = new GUI();
        pg.loginFrame();
    }
}