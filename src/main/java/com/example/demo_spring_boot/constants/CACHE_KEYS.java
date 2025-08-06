package com.example.demo_spring_boot.constants;

public final class CACHE_KEYS {

  private CACHE_KEYS() {}

  public static final String USER_ROLES = "USER_ROLES";
  public static final String CFM_USER_ROLE = "CFM_USER_ROLE";
  public static final String CFM_BLOCK_TOKEN_KEY = "CFM_BLOCK_TOKEN";
  public static final String CFM_BLOCK_REFRESH_TOKEN = "CFM_BLOCK_REFRESH_TOKEN";
  public static final String EXPENSE_LIST = "EXPENSE_LIST";
  public static final String REVENUE_LIST = "REVENUE_LIST";
  public static final String REQUEST_LIST = "REQUEST_LIST";

  public static class NOTIFICATION {
    public static final String NOTIFICATION_ID = "notification_id";
    public static final String NOTIFICATION_ALL_MOBILE_CHANGED = "notification_all_mobile_changed";
    public static final String NOTIFICATION_ALL_WEB_UNREAD_CHANGED =
        "notification_all_web_unread_changed";
    public static final String NOTIFICATION_ALL_WEB_LIST_CHANGED =
        "notification_all_web_list_changed";
    public static final String NOTIFICATION_UNREAD_CHANGED_WEB =
        "notification_unread_changed_web_{user}";
    public static final String NOTIFICATION_LIST_CHANGED_WEB =
        "notification_list_changed_web_{user}";
    public static final String NOTIFICATION_CHANGED_MOBILE = "notification_changed_mobile_{user}";
    public static final String NOTIFICATION_LIST_ON_WEB = "notification_list_web_{user}";
    public static final String NOTIFICATION_UNREAD_ON_WEB = "notification_unread_web_{user}";
    public static final String NOTIFICATION_LIST_ON_MOBILE = "notification_list_mobile_{user}";
    public static final String NOTIFY_IN_OUT = "notify_in_out";
    public static final String NOTIFY_LIST = "notify_list";
    public static final String NOTIFY_IN_OUT_USER = "notify_user";
    public static final String ILVG_NOTIFY = "ilvg_notify";
    public static final String NOTIFICATION_TYPE = "notification_type";
  }
}
