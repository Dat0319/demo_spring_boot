package com.example.demo_spring_boot.constants;

import java.util.Arrays;
import java.util.List;

public final class Constants {

  private Constants() {} // Prevent instantiation

  public static final int ADMIN_ROLE_ID = 3;
  public static final int SUPER_ADMIN_ROLE_ID = 2;
  public static final int USER_ROLE_ID = 1;

  public static final int RESPONSE_CODE_STATUS_FORBID = 403;
  public static final String REQUEST_ERROR_FORBID = "Forbidden!";

  // Mulesoft Backend
  public static final String MULE_BACKEND_SEARCH_EMPID =
      "/sap/hcm/v1/ws/backend/hrms/employee/search/empid";
  public static final String MULE_BACKEND_SEARCH_ORG_LEVEL =
      "/sap/hcm/v2/ws/masterdata/organization/structure/levels";
  public static final String MULE_BACKEND_USER_PROFILE = "/sap/hcm/v2/ws/user/profile";

  public static final String ACCEPT_EXTENSION_FILE =
      ".xls, .xlsx, .doc, .docx, .png, .jpg, .jpeg, .pdf, .csv, .txt, .pptx, .heic, .heif, .msg, .tif, .tiff";

  public static final String ACCEPT_EXTENSION_VIDEO =
      ".wav, .mid, .midi, .wma, .mp3, .ogg, .rma, .avi, .mp4, .divx, .wmv, .mov, .mpeg, .ogv, .webm, .3gp, .3g2";

  public static final String ENGLISH_CODE = "en";

  public static class CONFIGS {
    public static final String REVENUE_TIME = "REVENUE_TIME";
    public static final String EXPENSE_TIME = "EXPENSE_TIME";
  }

  public static class CURD {
    public static final String CREATE = "CREATE";
    public static final String UPDATE = "UPDATE";
    public static final String READ = "READ";
    public static final String DELETE = "DELETE";
  }

  public static class JWTTYPE {
    public static final String ACCESS_TOKEN = "access_token";
    public static final String REFRESH_TOKEN = "refresh_token";
  }

  public static final String TOKEN_TYPE = "tokenType";
  public static final String USER_ID_CLAIM = "userId";
  public static final String SYSTEM = "system";

  public static class Platform {
    public static final String ANDROID = "Android";
    public static final String IOS = "Ios";
    public static final String WEB = "Web";

    public static final List<String> MOBILE_PLATFORM = Arrays.asList(ANDROID, IOS);

    public static boolean isMobile(String platform) {
      return MOBILE_PLATFORM.stream()
          .anyMatch(
              p ->
                  platform != null
                      && (platform.trim().equalsIgnoreCase(p)
                          || platform.toLowerCase().contains(p.toLowerCase())));
    }
  }
}
