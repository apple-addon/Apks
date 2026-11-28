package com.apple.android.music.commerce.jsinterface;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ITunes {
    private static final java.lang.String TAG = "ITunes";
    private volatile com.apple.android.music.storeapi.model.Bag bag;
    private final java.lang.String baseURL;
    private com.apple.android.music.commerce.jsinterface.helper.FairPlayContext fairplayContext;
    private volatile com.apple.android.music.commerce.jsinterface.app.LocalStorage localStorage;
    private volatile com.apple.android.music.commerce.jsinterface.account.PrimaryAccount primaryAccount;
    private java.lang.String protocolString;
    private com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener storeEventsListener;
    private volatile java.lang.String subscriptionOffers;
    private volatile com.apple.android.music.commerce.jsinterface.account.SubscriptionStatusCoordinator subscriptionStatusCoordinator;
    private volatile com.apple.android.music.commerce.jsinterface.helper.Telephony telephony;
    private volatile java.lang.String userDsId;
    private volatile com.apple.android.music.commerce.jsinterface.ITunes.UserInfo userInfo;
    private volatile java.lang.String userInfoString;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum Buttons extends java.lang.Enum<com.apple.android.music.commerce.jsinterface.ITunes.Buttons> {
        private static final /* synthetic */ com.apple.android.music.commerce.jsinterface.ITunes.Buttons[] $VALUES = null;
        public static final com.apple.android.music.commerce.jsinterface.ITunes.Buttons SYSTEM_BUTTON_ACTION = null;
        public static final com.apple.android.music.commerce.jsinterface.ITunes.Buttons SYSTEM_BUTTON_CANCEL = null;
        public static final com.apple.android.music.commerce.jsinterface.ITunes.Buttons SYSTEM_BUTTON_DONE = null;
        public static final com.apple.android.music.commerce.jsinterface.ITunes.Buttons SYSTEM_BUTTON_FLEXIBLE_SPACE = null;
        private final java.lang.String label;

        private static /* synthetic */ com.apple.android.music.commerce.jsinterface.ITunes.Buttons[] $values() {
                com.apple.android.music.commerce.jsinterface.ITunes$Buttons r0 = com.apple.android.music.commerce.jsinterface.ITunes.Buttons.SYSTEM_BUTTON_CANCEL
                com.apple.android.music.commerce.jsinterface.ITunes$Buttons r1 = com.apple.android.music.commerce.jsinterface.ITunes.Buttons.SYSTEM_BUTTON_DONE
                com.apple.android.music.commerce.jsinterface.ITunes$Buttons r2 = com.apple.android.music.commerce.jsinterface.ITunes.Buttons.SYSTEM_BUTTON_ACTION
                com.apple.android.music.commerce.jsinterface.ITunes$Buttons r3 = com.apple.android.music.commerce.jsinterface.ITunes.Buttons.SYSTEM_BUTTON_FLEXIBLE_SPACE
                com.apple.android.music.commerce.jsinterface.ITunes$Buttons[] r0 = new com.apple.android.music.commerce.jsinterface.ITunes.Buttons[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.android.music.commerce.jsinterface.ITunes$Buttons r0 = new com.apple.android.music.commerce.jsinterface.ITunes$Buttons
                r1 = 0
                java.lang.String r2 = "cancel"
                java.lang.String r3 = "SYSTEM_BUTTON_CANCEL"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.commerce.jsinterface.ITunes.Buttons.SYSTEM_BUTTON_CANCEL = r0
                com.apple.android.music.commerce.jsinterface.ITunes$Buttons r0 = new com.apple.android.music.commerce.jsinterface.ITunes$Buttons
                r1 = 1
                java.lang.String r2 = "done"
                java.lang.String r3 = "SYSTEM_BUTTON_DONE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.commerce.jsinterface.ITunes.Buttons.SYSTEM_BUTTON_DONE = r0
                com.apple.android.music.commerce.jsinterface.ITunes$Buttons r0 = new com.apple.android.music.commerce.jsinterface.ITunes$Buttons
                r1 = 2
                java.lang.String r2 = "action"
                java.lang.String r3 = "SYSTEM_BUTTON_ACTION"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.commerce.jsinterface.ITunes.Buttons.SYSTEM_BUTTON_ACTION = r0
                com.apple.android.music.commerce.jsinterface.ITunes$Buttons r0 = new com.apple.android.music.commerce.jsinterface.ITunes$Buttons
                r1 = 3
                java.lang.String r2 = "flexible"
                java.lang.String r3 = "SYSTEM_BUTTON_FLEXIBLE_SPACE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.commerce.jsinterface.ITunes.Buttons.SYSTEM_BUTTON_FLEXIBLE_SPACE = r0
                com.apple.android.music.commerce.jsinterface.ITunes$Buttons[] r0 = $values()
                com.apple.android.music.commerce.jsinterface.ITunes.Buttons.$VALUES = r0
                return
        }

        private Buttons(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.label = r3
                return
        }

        public static com.apple.android.music.commerce.jsinterface.ITunes.Buttons getByName(java.lang.String r5) {
                com.apple.android.music.commerce.jsinterface.ITunes$Buttons[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L18
                r3 = r0[r2]
                java.lang.String r4 = r3.name()
                boolean r4 = r4.equals(r5)
                if (r4 == 0) goto L15
                return r3
            L15:
                int r2 = r2 + 1
                goto L6
            L18:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Invalid name: "
                java.lang.String r5 = A.b.e(r1, r5)
                r0.<init>(r5)
                throw r0
        }

        public static com.apple.android.music.commerce.jsinterface.ITunes.Buttons valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.commerce.jsinterface.ITunes$Buttons> r0 = com.apple.android.music.commerce.jsinterface.ITunes.Buttons.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.commerce.jsinterface.ITunes$Buttons r1 = (com.apple.android.music.commerce.jsinterface.ITunes.Buttons) r1
                return r1
        }

        public static com.apple.android.music.commerce.jsinterface.ITunes.Buttons[] values() {
                com.apple.android.music.commerce.jsinterface.ITunes$Buttons[] r0 = com.apple.android.music.commerce.jsinterface.ITunes.Buttons.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.commerce.jsinterface.ITunes$Buttons[] r0 = (com.apple.android.music.commerce.jsinterface.ITunes.Buttons[]) r0
                return r0
        }

        public java.lang.String getLabel() {
                r0 = this;
                java.lang.String r0 = r0.label
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class CarrierWrapper extends com.apple.android.music.commerce.jsinterface.ITunes.SubscriptionWrapper {
        private java.lang.String carrierBundlingStatus;
        private java.lang.String carrierError;
        private java.lang.String carrierSubscriptionUrl;
        private boolean isCarrierFamily;
        private boolean isFinal;
        private java.lang.String sessionIdentifier;

        public CarrierWrapper(com.apple.android.music.commerce.jsinterface.ITunes.SubscriptionWrapper r2) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.isFinal = r0
                java.lang.String r0 = r2.getRawResponseData()
                r1.rawResponseData = r0
                boolean r0 = r2.isSubscribed
                r1.isSubscribed = r0
                boolean r0 = r2.familySubscription
                r1.familySubscription = r0
                boolean r0 = r2.isPurchaser
                r1.isPurchaser = r0
                boolean r2 = r2.isUnlinked
                r1.isUnlinked = r2
                return
        }

        public void setCarrierBundlingStatus(java.lang.String r1) {
                r0 = this;
                r0.carrierBundlingStatus = r1
                return
        }

        public void setCarrierResponseError(java.lang.String r1) {
                r0 = this;
                r0.carrierError = r1
                return
        }

        public void setCarrierSubscriptionUrl(java.lang.String r1) {
                r0 = this;
                r0.carrierSubscriptionUrl = r1
                return
        }

        public void setFinal(boolean r1) {
                r0 = this;
                r0.isFinal = r1
                return
        }

        public void setIsCarrierFamily(boolean r1) {
                r0 = this;
                r0.isCarrierFamily = r1
                return
        }

        public void setSessionIdentifier(java.lang.String r1) {
                r0 = this;
                r0.sessionIdentifier = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum JSButtons extends java.lang.Enum<com.apple.android.music.commerce.jsinterface.ITunes.JSButtons> {
        private static final /* synthetic */ com.apple.android.music.commerce.jsinterface.ITunes.JSButtons[] $VALUES = null;
        public static final com.apple.android.music.commerce.jsinterface.ITunes.JSButtons SYSTEM_BUTTON_CANCEL = null;
        public static final com.apple.android.music.commerce.jsinterface.ITunes.JSButtons SYSTEM_BUTTON_UP = null;
        private java.lang.String actionOnClick;
        private final java.lang.String label;

        private static /* synthetic */ com.apple.android.music.commerce.jsinterface.ITunes.JSButtons[] $values() {
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtons r0 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtons.SYSTEM_BUTTON_CANCEL
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtons r1 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtons.SYSTEM_BUTTON_UP
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtons[] r0 = new com.apple.android.music.commerce.jsinterface.ITunes.JSButtons[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtons r0 = new com.apple.android.music.commerce.jsinterface.ITunes$JSButtons
                r1 = 0
                java.lang.String r2 = "cancel"
                java.lang.String r3 = "SYSTEM_BUTTON_CANCEL"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.commerce.jsinterface.ITunes.JSButtons.SYSTEM_BUTTON_CANCEL = r0
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtons r0 = new com.apple.android.music.commerce.jsinterface.ITunes$JSButtons
                r1 = 1
                java.lang.String r2 = "back"
                java.lang.String r3 = "SYSTEM_BUTTON_UP"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.commerce.jsinterface.ITunes.JSButtons.SYSTEM_BUTTON_UP = r0
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtons[] r0 = $values()
                com.apple.android.music.commerce.jsinterface.ITunes.JSButtons.$VALUES = r0
                return
        }

        private JSButtons(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.label = r3
                return
        }

        public static com.apple.android.music.commerce.jsinterface.ITunes.JSButtons getByLabel(java.lang.String r5) {
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtons[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L18
                r3 = r0[r2]
                java.lang.String r4 = r3.getLabel()
                boolean r4 = r4.equalsIgnoreCase(r5)
                if (r4 == 0) goto L15
                return r3
            L15:
                int r2 = r2 + 1
                goto L6
            L18:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Invalid name: "
                java.lang.String r5 = A.b.e(r1, r5)
                r0.<init>(r5)
                throw r0
        }

        public static com.apple.android.music.commerce.jsinterface.ITunes.JSButtons valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.commerce.jsinterface.ITunes$JSButtons> r0 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtons.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtons r1 = (com.apple.android.music.commerce.jsinterface.ITunes.JSButtons) r1
                return r1
        }

        public static com.apple.android.music.commerce.jsinterface.ITunes.JSButtons[] values() {
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtons[] r0 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtons.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtons[] r0 = (com.apple.android.music.commerce.jsinterface.ITunes.JSButtons[]) r0
                return r0
        }

        public java.lang.String getActionOnClick() {
                r0 = this;
                java.lang.String r0 = r0.actionOnClick
                return r0
        }

        public java.lang.String getLabel() {
                r0 = this;
                java.lang.String r0 = r0.label
                return r0
        }

        public void setActionOnClick(java.lang.String r1) {
                r0 = this;
                r0.actionOnClick = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum JSButtonsAction extends java.lang.Enum<com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction> {
        private static final /* synthetic */ com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction[] $VALUES = null;
        public static final com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction CREATE = null;
        public static final com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction DISABLE = null;
        public static final com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction REMOVE = null;

        private static /* synthetic */ com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction[] $values() {
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction r0 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction.CREATE
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction r1 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction.REMOVE
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction r2 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction.DISABLE
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction[] r0 = new com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction r0 = new com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction
                java.lang.String r1 = "CREATE"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction.CREATE = r0
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction r0 = new com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction
                java.lang.String r1 = "REMOVE"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction.REMOVE = r0
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction r0 = new com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction
                java.lang.String r1 = "DISABLE"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction.DISABLE = r0
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction[] r0 = $values()
                com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction.$VALUES = r0
                return
        }

        private JSButtonsAction(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction> r0 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction r1 = (com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction) r1
                return r1
        }

        public static com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction[] values() {
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction[] r0 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.commerce.jsinterface.ITunes$JSButtonsAction[] r0 = (com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class SubscriptionWrapper {
        private java.lang.String accountStatus;
        protected boolean familySubscription;
        protected boolean isPurchaser;
        protected boolean isSubscribed;
        protected boolean isUnlinked;
        protected java.lang.String rawResponseData;

        public SubscriptionWrapper() {
                r0 = this;
                r0.<init>()
                return
        }

        public java.lang.String getAccountStatus() {
                r0 = this;
                java.lang.String r0 = r0.accountStatus
                return r0
        }

        public java.lang.String getRawResponseData() {
                r0 = this;
                java.lang.String r0 = r0.rawResponseData
                return r0
        }

        public void setAccountStatus(java.lang.String r1) {
                r0 = this;
                r0.accountStatus = r1
                return
        }

        public void setFamilySubscription(boolean r1) {
                r0 = this;
                r0.familySubscription = r1
                return
        }

        public void setIsPurchaser(boolean r1) {
                r0 = this;
                r0.isPurchaser = r1
                return
        }

        public void setIsSubscribed(boolean r1) {
                r0 = this;
                r0.isSubscribed = r1
                return
        }

        public void setIsUnlinked(boolean r1) {
                r0 = this;
                r0.isUnlinked = r1
                return
        }

        public void setRawResponseData(java.lang.String r1) {
                r0 = this;
                r0.rawResponseData = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class UserInfo {
        private java.lang.String currentTab;
        private java.util.Map<java.lang.String, java.lang.String> loc;
        private java.lang.String originalUrl;
        private java.lang.String reason;
        private java.lang.String storePlatformData;

        private UserInfo() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ UserInfo(int r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public java.util.Map<java.lang.String, java.lang.String> getLoc() {
                r0 = this;
                java.util.Map<java.lang.String, java.lang.String> r0 = r0.loc
                return r0
        }

        public java.lang.String getStorePlatformData() {
                r0 = this;
                java.lang.String r0 = r0.storePlatformData
                return r0
        }

        public void setCurrentTab(java.lang.String r1) {
                r0 = this;
                r0.currentTab = r1
                return
        }

        public void setLoc(java.util.Map<java.lang.String, java.lang.String> r1) {
                r0 = this;
                r0.loc = r1
                return
        }

        public void setOriginalUrl(java.lang.String r1) {
                r0 = this;
                r0.originalUrl = r1
                return
        }

        public void setReason(java.lang.String r1) {
                r0 = this;
                r0.reason = r1
                return
        }

        public void setStorePlatformData(java.lang.String r1) {
                r0 = this;
                r0.storePlatformData = r1
                return
        }
    }

    public ITunes(java.lang.String r1, com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener r2) {
            r0 = this;
            r0.<init>()
            r0.baseURL = r1
            r0.storeEventsListener = r2
            com.apple.android.music.commerce.jsinterface.ITunes$UserInfo r1 = new com.apple.android.music.commerce.jsinterface.ITunes$UserInfo
            r2 = 0
            r1.<init>(r2)
            r0.userInfo = r1
            return
    }

    private void closePage(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "key_contextstring"
            android.os.Bundle r3 = F9.g.d(r0, r3)
            java.lang.String r0 = "key_protocolstring"
            java.lang.String r1 = r2.protocolString
            r3.putString(r0, r1)
            r0 = 0
            r2.postMessageInMainThread(r0, r3)
            return
    }

    public static java.lang.String getCarrierResponseWrapped(com.apple.android.music.commerce.jsinterface.ITunes.CarrierWrapper r0, java.lang.String r1, java.lang.String r2, boolean r3, java.lang.String r4, java.lang.String r5) {
            if (r0 == 0) goto L2d
            r0.setCarrierBundlingStatus(r1)
            r0.setSessionIdentifier(r2)
            r1 = 1
            r0.setFinal(r1)
            r0.setIsCarrierFamily(r3)
            if (r5 == 0) goto L1a
            boolean r1 = r5.isEmpty()
            if (r1 != 0) goto L1a
            r0.setCarrierSubscriptionUrl(r5)
        L1a:
            boolean r1 = r4.isEmpty()
            if (r1 != 0) goto L23
            r0.setCarrierResponseError(r4)
        L23:
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            java.lang.String r0 = r1.toJson(r0)
            return r0
        L2d:
            r0 = 0
            return r0
    }

    private java.util.Map<java.lang.String, java.lang.String> getHeadersMap() {
            r11 = this;
            java.lang.String r0 = "X-Apple-AMD"
            java.lang.String r1 = "X-Apple-AMD-M"
            java.lang.String r2 = "X-Dsid"
            java.lang.String r3 = "X-Token"
            java.lang.String[] r0 = new java.lang.String[]{r0, r0, r1, r2, r3}
            java.lang.String r1 = "Accept-Language"
            java.lang.String r2 = "X-Apple-Store-Front"
            java.lang.String[] r3 = new java.lang.String[]{r1, r2}
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r5 = 0
            r6 = r5
        L1b:
            r7 = 2
            if (r6 >= r7) goto L96
            r7 = r3[r6]
            lb.b r8 = D1.v.e()
            java.util.Map r8 = p476xb.c.a(r8)
            java.lang.Object r8 = r8.get(r7)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L3a
            boolean r9 = r8.isEmpty()
            if (r9 != 0) goto L3a
            r4.put(r7, r8)
            goto L93
        L3a:
            r7.getClass()
            boolean r8 = r7.equals(r1)
            if (r8 != 0) goto L5d
            boolean r8 = r7.equals(r2)
            if (r8 != 0) goto L4a
            goto L93
        L4a:
            lb.b r8 = D1.v.e()
            r8.k()
            lb.b r8 = D1.v.e()
            java.lang.String r8 = r8.k()
            r4.put(r7, r8)
            goto L93
        L5d:
            lb.a r8 = Oc.c.h()
            java.lang.String r8 = r8.g()
            java.lang.String r9 = "_"
            boolean r10 = Gj.A.F(r8, r9, r5)
            if (r10 == 0) goto L90
            java.lang.String r10 = "-"
            java.lang.String r8 = Gj.w.B(r8, r9, r10)
            java.lang.String r9 = "zh-CN"
            boolean r9 = r8.equalsIgnoreCase(r9)
            if (r9 == 0) goto L7e
            java.lang.String r8 = "zh-Hans"
            goto L90
        L7e:
            java.lang.String r9 = "zh-TW"
            boolean r9 = r8.equalsIgnoreCase(r9)
            if (r9 != 0) goto L8e
            java.lang.String r9 = "zh-HK"
            boolean r9 = r8.equalsIgnoreCase(r9)
            if (r9 == 0) goto L90
        L8e:
            java.lang.String r8 = "zh-Hant"
        L90:
            r4.put(r7, r8)
        L93:
            int r6 = r6 + 1
            goto L1b
        L96:
            r1 = 5
            if (r5 >= r1) goto Lb7
            r1 = r0[r5]
            lb.b r2 = D1.v.e()
            java.util.Map r2 = p476xb.c.a(r2)
            java.lang.Object r2 = r2.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto Lb4
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto Lb4
            r4.put(r1, r2)
        Lb4:
            int r5 = r5 + 1
            goto L96
        Lb7:
            com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener r0 = r11.storeEventsListener
            android.content.Context r0 = r0.getAppContext()
            com.apple.android.music.utils.C4153i.v(r0)
            com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener r11 = r11.storeEventsListener
            android.content.Context r11 = r11.getAppContext()
            boolean r11 = com.apple.android.music.utils.C4153i.v(r11)
            if (r11 == 0) goto Ld3
            java.lang.String r11 = "x-android-apple-music-source"
            java.lang.String r0 = "GooglePlay"
            r4.put(r11, r0)
        Ld3:
            return r4
    }

    public static java.lang.String getSubscriptionResponseWrapped(com.apple.android.music.storeapi.model.responses.SubscriptionStatus r1) {
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            com.apple.android.music.commerce.jsinterface.ITunes$SubscriptionWrapper r1 = getSubscriptionWrapper(r1)
            java.lang.String r1 = r0.toJson(r1)
            return r1
    }

    public static com.apple.android.music.commerce.jsinterface.ITunes.SubscriptionWrapper getSubscriptionWrapper(com.apple.android.music.storeapi.model.responses.SubscriptionStatus r5) {
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            java.lang.String r0 = r0.toJson(r5)
            com.apple.android.music.commerce.jsinterface.ITunes$SubscriptionWrapper r1 = new com.apple.android.music.commerce.jsinterface.ITunes$SubscriptionWrapper
            r1.<init>()
            java.lang.String r0 = org.json.JSONObject.quote(r0)
            int r2 = r0.length()
            r3 = 1
            int r2 = r2 - r3
            java.lang.String r0 = r0.substring(r3, r2)
            r1.setRawResponseData(r0)
            if (r5 == 0) goto L76
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r0 = r5.getMusic()
            if (r0 == 0) goto L76
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r0 = r5.getMusic()
            com.apple.android.music.model.subscription.MusicStatus r0 = com.apple.android.music.model.subscription.MusicEnumsKt.toMusicStatus(r0)
            com.apple.android.music.model.subscription.MusicStatus r2 = com.apple.android.music.model.subscription.MusicStatus.ENABLED
            r4 = 0
            if (r0 == r2) goto L3b
            com.apple.android.music.model.subscription.MusicStatus r2 = com.apple.android.music.model.subscription.MusicStatus.UNLINKED
            if (r0 != r2) goto L39
            goto L3b
        L39:
            r2 = r4
            goto L3c
        L3b:
            r2 = r3
        L3c:
            r1.setIsSubscribed(r2)
            java.lang.String r2 = getUserAccountStatus(r5)
            r1.setAccountStatus(r2)
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r2 = r5.getFamily()
            if (r2 == 0) goto L58
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r2 = r5.getFamily()
            boolean r2 = r2.getHasFamily()
            if (r2 == 0) goto L58
            r2 = r3
            goto L59
        L58:
            r2 = r4
        L59:
            r1.setFamilySubscription(r2)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r5 = r5.getMusic()
            java.lang.Boolean r5 = r5.isPurchaser()
            boolean r5 = r2.equals(r5)
            r1.setIsPurchaser(r5)
            com.apple.android.music.model.subscription.MusicStatus r5 = com.apple.android.music.model.subscription.MusicStatus.UNLINKED
            if (r0 != r5) goto L72
            goto L73
        L72:
            r3 = r4
        L73:
            r1.setIsUnlinked(r3)
        L76:
            return r1
    }

    private static java.lang.String getUserAccountStatus(com.apple.android.music.storeapi.model.responses.SubscriptionStatus r3) {
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r0 = r3.getMusic()
            com.apple.android.music.model.subscription.MusicReason r0 = com.apple.android.music.model.subscription.MusicEnumsKt.toMusicReason(r0)
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r1 = r3.getMusic()
            com.apple.android.music.model.subscription.MusicStatus r1 = com.apple.android.music.model.subscription.MusicEnumsKt.toMusicStatus(r1)
            com.apple.android.music.model.subscription.MusicReason r2 = com.apple.android.music.model.subscription.MusicReason.INVALID_TOKEN
            if (r0 == r2) goto L2a
            com.apple.android.music.model.subscription.MusicReason r2 = com.apple.android.music.model.subscription.MusicReason.NOT_LOGGED_IN
            if (r0 != r2) goto L19
            goto L2a
        L19:
            com.apple.android.music.model.subscription.MusicStatus r3 = com.apple.android.music.model.subscription.MusicStatus.ENABLED
            if (r1 != r3) goto L20
            java.lang.String r3 = "Subscribed"
            return r3
        L20:
            com.apple.android.music.model.subscription.MusicStatus r3 = com.apple.android.music.model.subscription.MusicStatus.DISABLED
            if (r1 != r3) goto L27
            java.lang.String r3 = "Not Subscribed"
            return r3
        L27:
            java.lang.String r3 = "Unknown"
            return r3
        L2a:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r3 = r3.getMusic()
            r3.getReason()
            java.lang.String r3 = "Needs Authentication"
            return r3
    }

    private void postJS(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key_stringJs"
            android.os.Bundle r2 = F9.g.d(r0, r2)
            r0 = 16
            r1.postMessage(r0, r2)
            return
    }

    private void postMessage(int r1, android.os.Bundle r2) {
            r0 = this;
            java.util.Objects.toString(r2)
            com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener r0 = r0.storeEventsListener
            if (r0 == 0) goto La
            r0.handleMessage(r1, r2)
        La:
            return
    }

    private void postMessageInMainThread(int r1, android.os.Bundle r2) {
            r0 = this;
            com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener r0 = r0.storeEventsListener
            if (r0 == 0) goto L7
            r0.handleMessageInMainThread(r1, r2)
        L7:
            return
    }

    @android.webkit.JavascriptInterface
    public void addEventListener(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r1.getClass()
            return
    }

    @android.webkit.JavascriptInterface
    public void addProtocol(java.lang.String r2) {
            r1 = this;
            if (r2 == 0) goto L14
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L14
            r1.protocolString = r2
            java.lang.String r0 = "key_protocolstring"
            android.os.Bundle r2 = F9.g.d(r0, r2)
            r0 = 5
            r1.postMessageInMainThread(r0, r2)
        L14:
            return
    }

    @android.webkit.JavascriptInterface
    public void alert(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            return
    }

    @android.webkit.JavascriptInterface
    public void alert(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            return
    }

    @android.webkit.JavascriptInterface
    public void androidTest(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "javascript:"
            java.lang.String r1 = "();"
            java.lang.String r3 = F9.j.c(r0, r3, r1)
            r2.postJS(r3)
            return
    }

    @android.webkit.JavascriptInterface
    public void androidTest2(java.lang.String r3, java.lang.Object r4) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "javascript:"
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = "( "
            r0.append(r3)
            r0.append(r4)
            java.lang.String r3 = ");"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.postJS(r3)
            return
    }

    @android.webkit.JavascriptInterface
    public void androidTest2(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            java.lang.String r0 = "javascript:"
            java.lang.String r1 = "('"
            java.lang.String r2 = "');"
            java.lang.String r4 = J3.C1344j.e(r0, r4, r1, r5, r2)
            r3.postJS(r4)
            return
    }

    @android.webkit.JavascriptInterface
    public void authenticate(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key_string_callback"
            android.os.Bundle r2 = F9.g.d(r0, r2)
            r0 = 10
            r1.postMessageInMainThread(r0, r2)
            return
    }

    @android.webkit.JavascriptInterface
    public void buyAction(java.lang.String r3, java.lang.String r4) {
            r2 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "key_buy_params"
            r0.putString(r1, r3)
            java.lang.String r3 = "key_string_callback"
            r0.putString(r3, r4)
            r3 = 3
            r2.postMessage(r3, r0)
            return
    }

    @android.webkit.JavascriptInterface
    public boolean canSetAllowExplicit() {
            r0 = this;
            r0 = 1
            return r0
    }

    @android.webkit.JavascriptInterface
    public boolean confirm(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r2 = "key_positivebuttontitle"
            r1.putString(r2, r3)
            java.lang.String r2 = "key_negativebuttontitle"
            r1.putString(r2, r4)
            r2 = 4
            r0.postMessageInMainThread(r2, r1)
            r0 = 1
            return r0
    }

    @android.webkit.JavascriptInterface
    public boolean confirm(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
            r2 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "key_message"
            r0.putString(r1, r3)
            java.lang.String r3 = "key_title"
            r0.putString(r3, r4)
            java.lang.String r3 = "key_positivebuttontitle"
            r0.putString(r3, r5)
            java.lang.String r3 = "key_negativebuttontitle"
            r0.putString(r3, r6)
            java.lang.String r3 = "key_positivebuttoncallback"
            r0.putString(r3, r7)
            r3 = 4
            r2.postMessageInMainThread(r3, r0)
            r2 = 0
            return r2
    }

    @android.webkit.JavascriptInterface
    public void createAccount() {
            r2 = this;
            r0 = 13
            r1 = 0
            r2.postMessageInMainThread(r0, r1)
            return
    }

    @android.webkit.JavascriptInterface
    public void createAccount(java.lang.String r2) {
            r1 = this;
            if (r2 == 0) goto L9
            java.lang.String r0 = "key_create_account_type"
            android.os.Bundle r2 = F9.g.d(r0, r2)
            goto La
        L9:
            r2 = 0
        La:
            r0 = 13
            r1.postMessageInMainThread(r0, r2)
            return
    }

    @android.webkit.JavascriptInterface
    @java.lang.Deprecated
    public java.lang.Object createButton() {
            r0 = this;
            com.apple.android.music.commerce.jsinterface.toolbar.ScriptButton r0 = new com.apple.android.music.commerce.jsinterface.toolbar.ScriptButton
            r0.<init>()
            return r0
    }

    @android.webkit.JavascriptInterface
    @java.lang.Deprecated
    public java.lang.Object createButton(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.commerce.jsinterface.toolbar.ScriptButton r0 = new com.apple.android.music.commerce.jsinterface.toolbar.ScriptButton
            r0.<init>()
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.Object createButton(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            com.apple.android.music.commerce.jsinterface.toolbar.ScriptButton r0 = new com.apple.android.music.commerce.jsinterface.toolbar.ScriptButton
            r0.<init>()
            r0.setTitle(r1)
            return r0
    }

    @android.webkit.JavascriptInterface
    public void createCarrierBundleSubscriptionStatusRequest(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "key_string_callback"
            android.os.Bundle r2 = F9.g.d(r0, r2)
            java.lang.String r0 = "true"
            boolean r3 = r3.equals(r0)
            java.lang.String r0 = "key_isdeeplink"
            r2.putBoolean(r0, r3)
            r3 = 9
            r1.postMessageInMainThread(r3, r2)
            return
    }

    @android.webkit.JavascriptInterface
    public void createCarrierBundleSubscriptionStatusRequest(java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            r2 = this;
            java.lang.String r0 = "key_string_callback"
            android.os.Bundle r3 = F9.g.d(r0, r3)
            java.lang.String r0 = "true"
            boolean r4 = r4.equalsIgnoreCase(r0)
            java.lang.String r1 = "key_isdeeplink"
            r3.putBoolean(r1, r4)
            boolean r4 = r5.equalsIgnoreCase(r0)
            java.lang.String r5 = "key_isinternallink"
            r3.putBoolean(r5, r4)
            r4 = 9
            r2.postMessageInMainThread(r4, r3)
            return
    }

    @android.webkit.JavascriptInterface
    public void createDialog() {
            r2 = this;
            r0 = 6
            r1 = 0
            r2.postMessageInMainThread(r0, r1)
            return
    }

    @android.webkit.JavascriptInterface
    public void createDialog(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            r2 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "key_message"
            r0.putString(r1, r4)
            java.lang.String r4 = "key_title"
            r0.putString(r4, r3)
            java.lang.String r3 = "key_positivebuttontitle"
            r0.putString(r3, r5)
            java.lang.String r3 = "key_positivebuttoncallback"
            r0.putString(r3, r6)
            r3 = 4
            r2.postMessageInMainThread(r3, r0)
            return
    }

    @android.webkit.JavascriptInterface
    public void createDialog(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
            r2 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "key_message"
            r0.putString(r1, r4)
            java.lang.String r4 = "key_title"
            r0.putString(r4, r3)
            java.lang.String r3 = "key_positivebuttontitle"
            r0.putString(r3, r5)
            java.lang.String r3 = "key_positivebuttoncallback"
            r0.putString(r3, r6)
            java.lang.String r3 = "key_negativebuttontitle"
            r0.putString(r3, r7)
            java.lang.String r3 = "key_negativebuttoncallback"
            r0.putString(r3, r8)
            r3 = 4
            r2.postMessageInMainThread(r3, r0)
            return
    }

    @android.webkit.JavascriptInterface
    public void createDialog(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10) {
            r2 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "key_message"
            r0.putString(r1, r4)
            java.lang.String r4 = "key_title"
            r0.putString(r4, r3)
            java.lang.String r3 = "key_positivebuttontitle"
            r0.putString(r3, r5)
            java.lang.String r3 = "key_positivebuttoncallback"
            r0.putString(r3, r6)
            java.lang.String r3 = "key_negativebuttontitle"
            r0.putString(r3, r7)
            java.lang.String r3 = "key_negativebuttoncallback"
            r0.putString(r3, r8)
            java.lang.String r3 = "key_neutralbuttontitle"
            r0.putString(r3, r9)
            java.lang.String r3 = "key_neutralbuttoncallback"
            r0.putString(r3, r10)
            r3 = 4
            r2.postMessageInMainThread(r3, r0)
            return
    }

    @android.webkit.JavascriptInterface
    public void createNavigationButton(java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            r2 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "key_button_label"
            r0.putString(r1, r3)
            java.lang.String r3 = "key_button_actiononclick"
            r0.putString(r3, r4)
            java.lang.String r3 = "key_button_position"
            r0.putString(r3, r5)
            com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener r2 = r2.storeEventsListener
            r3 = 1
            r2.handleMessageInMainThread(r3, r0)
            return
    }

    @android.webkit.JavascriptInterface
    public void createSubscriptionStatusRequest(java.lang.String r2) {
            r1 = this;
            r0 = 0
            r1.createSubscriptionStatusRequest(r2, r0)
            return
    }

    @android.webkit.JavascriptInterface
    public void createSubscriptionStatusRequest(java.lang.String r3, boolean r4) {
            r2 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "key_string_callback"
            r0.putString(r1, r3)
            java.lang.String r3 = "key_forcecheck_subscriptionstatus"
            r0.putBoolean(r3, r4)
            r3 = 8
            r2.postMessage(r3, r0)
            return
    }

    @android.webkit.JavascriptInterface
    @java.lang.Deprecated
    public java.lang.Object createSystemButton(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.commerce.jsinterface.toolbar.ScriptButton r0 = new com.apple.android.music.commerce.jsinterface.toolbar.ScriptButton
            r0.<init>()
            return r0
    }

    @android.webkit.JavascriptInterface
    public void createTextField(java.lang.String r1) {
            r0 = this;
            return
    }

    @android.webkit.JavascriptInterface
    public void createTracklist(java.lang.String r1) {
            r0 = this;
            return
    }

    @android.webkit.JavascriptInterface
    public void disableNavigationButton(java.lang.String r1) {
            r0 = this;
            return
    }

    @android.webkit.JavascriptInterface
    public void dismiss(java.lang.Object r1) {
            r0 = this;
            r1 = 0
            r0.closePage(r1)
            return
    }

    @android.webkit.JavascriptInterface
    public void dismissCurrentPage() {
            r1 = this;
            r0 = 0
            r1.closePage(r0)
            return
    }

    @android.webkit.JavascriptInterface
    public void dismissSheet() {
            r1 = this;
            r0 = 0
            r1.closePage(r0)
            return
    }

    @android.webkit.JavascriptInterface
    public void dismissSheet(java.lang.String r1) {
            r0 = this;
            r0.closePage(r1)
            return
    }

    @android.webkit.JavascriptInterface
    public void dismissSheetWithAction(java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            r2 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "key_contextstring"
            r0.putString(r1, r3)
            java.lang.String r3 = "key_close_action_type"
            r0.putString(r3, r4)
            java.lang.String r3 = "key_close_action_details"
            r0.putString(r3, r5)
            r3 = 0
            r2.postMessageInMainThread(r3, r0)
            return
    }

    @android.webkit.JavascriptInterface
    public com.apple.android.music.commerce.jsinterface.helper.FairPlayContext getAccountCreationSecureContext() {
            r1 = this;
            com.apple.android.music.commerce.jsinterface.helper.FairPlayContext r0 = r1.fairplayContext
            if (r0 != 0) goto Lb
            com.apple.android.music.commerce.jsinterface.helper.FairPlayContext r0 = new com.apple.android.music.commerce.jsinterface.helper.FairPlayContext
            r0.<init>()
            r1.fairplayContext = r0
        Lb:
            com.apple.android.music.commerce.jsinterface.helper.FairPlayContext r1 = r1.fairplayContext
            return r1
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getAppData() {
            r0 = this;
            java.lang.String r0 = r0.userInfoString
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getApplicationIdentifier() {
            r0 = this;
            com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener r0 = r0.storeEventsListener
            android.content.Context r0 = r0.getAppContext()
            java.lang.String r0 = r0.getPackageName()
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getApplicationVersion() {
            r0 = this;
            lb.a r0 = Oc.c.h()
            r0.l()
            java.lang.String r0 = "7.0.3"
            return r0
    }

    @android.webkit.JavascriptInterface
    public void getBag() {
            r0 = this;
            return
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getBagValue(java.lang.String[] r3) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L3b
            com.apple.android.music.storeapi.model.Bag r1 = r2.bag
            if (r1 == 0) goto L3b
            java.util.Arrays.toString(r3)
            com.apple.android.music.storeapi.model.Bag r2 = r2.bag
            java.lang.Object r2 = r2.valueFromPath(r0, r3)
            boolean r3 = r2 instanceof java.util.Map
            if (r3 == 0) goto L20
            org.json.JSONObject r3 = new org.json.JSONObject
            java.util.Map r2 = (java.util.Map) r2
            r3.<init>(r2)
            java.lang.String r2 = r3.toString()
            return r2
        L20:
            boolean r3 = r2 instanceof java.util.Collection
            if (r3 == 0) goto L30
            org.json.JSONArray r3 = new org.json.JSONArray
            java.util.Collection r2 = (java.util.Collection) r2
            r3.<init>(r2)
            java.lang.String r2 = r3.toString()
            return r2
        L30:
            if (r2 == 0) goto L3b
            java.lang.String r2 = r2.toString()
            java.lang.String r2 = com.apple.android.music.storeapi.model.BagConfigKt.replaceCookie(r2)
            return r2
        L3b:
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getBaseURL() {
            r0 = this;
            java.lang.String r0 = r0.baseURL
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getBillingSource() {
            r0 = this;
            com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener r0 = r0.storeEventsListener
            android.content.Context r0 = r0.getAppContext()
            boolean r0 = com.apple.android.music.utils.C4153i.v(r0)
            if (r0 == 0) goto Lf
            java.lang.String r0 = "GooglePlay"
            return r0
        Lf:
            java.lang.String r0 = "Apple"
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getHttpHeaders() {
            r1 = this;
            java.util.Map r1 = r1.getHeadersMap()
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getHttpHeaders(java.lang.String r5) {
            r4 = this;
            java.util.Map r4 = r4.getHeadersMap()
            long r0 = J3.F.b()
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r2 = r2.e()
            r3 = 0
            java.lang.String r5 = r2.getCookieForHttpHeader(r5, r0, r3)
            java.lang.String r0 = "Cookie"
            r4.put(r0, r5)
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>(r4)
            java.lang.String r4 = r5.toString()
            return r4
    }

    @android.webkit.JavascriptInterface
    public com.apple.android.music.commerce.jsinterface.app.LocalStorage getLocalStorage() {
            r1 = this;
            com.apple.android.music.commerce.jsinterface.app.LocalStorage r0 = r1.localStorage
            if (r0 != 0) goto L14
            com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener r0 = r1.storeEventsListener
            android.content.Context r0 = r0.getAppContext()
            android.content.Context r0 = r0.getApplicationContext()
            com.apple.android.music.commerce.jsinterface.app.LocalStorage r0 = com.apple.android.music.commerce.jsinterface.app.LocalStorage.newInstance(r0)
            r1.localStorage = r0
        L14:
            com.apple.android.music.commerce.jsinterface.app.LocalStorage r1 = r1.localStorage
            return r1
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getMachineGUID() {
            r0 = this;
            P8.a r0 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r0 = r0.a()
            java.lang.String r0 = r0.a()
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getMachineSerialNumber() {
            r0 = this;
            java.lang.String r0 = android.os.Build.SERIAL
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.Object getNavigationBar() {
            r0 = this;
            r0 = 0
            return r0
    }

    @android.webkit.JavascriptInterface
    public com.apple.android.music.commerce.jsinterface.account.PrimaryAccount getPrimaryAccount() {
            r2 = this;
            com.apple.android.music.commerce.jsinterface.account.PrimaryAccount r0 = r2.primaryAccount
            if (r0 != 0) goto L11
            com.apple.android.music.commerce.jsinterface.account.PrimaryAccount r0 = new com.apple.android.music.commerce.jsinterface.account.PrimaryAccount
            com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener r1 = r2.storeEventsListener
            android.content.Context r1 = r1.getAppContext()
            r0.<init>(r1)
            r2.primaryAccount = r0
        L11:
            com.apple.android.music.commerce.jsinterface.account.PrimaryAccount r2 = r2.primaryAccount
            return r2
    }

    public java.lang.String getProtocolString() {
            r0 = this;
            java.lang.String r0 = r0.protocolString
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getRawSubscriptionOffers() {
            r0 = this;
            java.lang.String r0 = r0.subscriptionOffers
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getStoreFront() {
            r0 = this;
            lb.b r0 = D1.v.e()
            java.lang.String r0 = r0.k()
            return r0
    }

    @android.webkit.JavascriptInterface
    public void getStorePlatformData(java.lang.String r3, java.lang.String r4) {
            r2 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "key_id"
            r0.putString(r1, r3)
            java.lang.String r3 = "key_string_callback"
            r0.putString(r3, r4)
            r3 = 17
            r2.postMessage(r3, r0)
            return
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getStringForSystemButton(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.commerce.jsinterface.ITunes$Buttons r0 = com.apple.android.music.commerce.jsinterface.ITunes.Buttons.getByName(r1)
            java.lang.String r0 = r0.getLabel()
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getSubscriptionOffers() {
            r0 = this;
            java.lang.String r0 = r0.subscriptionOffers
            return r0
    }

    @android.webkit.JavascriptInterface
    public com.apple.android.music.commerce.jsinterface.account.SubscriptionStatusCoordinator getSubscriptionStatusCoordinator() {
            r1 = this;
            com.apple.android.music.commerce.jsinterface.account.SubscriptionStatusCoordinator r0 = r1.subscriptionStatusCoordinator
            if (r0 != 0) goto Lb
            com.apple.android.music.commerce.jsinterface.account.SubscriptionStatusCoordinator r0 = new com.apple.android.music.commerce.jsinterface.account.SubscriptionStatusCoordinator
            r0.<init>()
            r1.subscriptionStatusCoordinator = r0
        Lb:
            com.apple.android.music.commerce.jsinterface.account.SubscriptionStatusCoordinator r1 = r1.subscriptionStatusCoordinator
            return r1
    }

    @android.webkit.JavascriptInterface
    public com.apple.android.music.commerce.jsinterface.helper.Telephony getTelephony() {
            r1 = this;
            com.apple.android.music.commerce.jsinterface.helper.Telephony r0 = r1.telephony
            if (r0 != 0) goto L14
            com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener r0 = r1.storeEventsListener
            android.content.Context r0 = r0.getAppContext()
            android.content.Context r0 = r0.getApplicationContext()
            com.apple.android.music.commerce.jsinterface.helper.Telephony r0 = com.apple.android.music.commerce.jsinterface.helper.Telephony.newInstance(r0)
            r1.telephony = r0
        L14:
            com.apple.android.music.commerce.jsinterface.helper.Telephony r1 = r1.telephony
            return r1
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getUserAppleID() {
            r0 = this;
            com.apple.android.music.commerce.jsinterface.account.PrimaryAccount r0 = r0.getPrimaryAccount()
            java.lang.String r0 = r0.getAppleId()
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getUserDSID() {
            r2 = this;
            boolean r0 = A.b.g()
            if (r0 == 0) goto L23
            java.lang.String r0 = r2.userDsId
            if (r0 != 0) goto L20
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            long r0 = r0.dsid()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2.userDsId = r0
        L20:
            java.lang.String r2 = r2.userDsId
            return r2
        L23:
            java.lang.String r2 = "0"
            return r2
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getUserFullName() {
            r0 = this;
            com.apple.android.music.commerce.jsinterface.account.PrimaryAccount r0 = r0.getPrimaryAccount()
            java.lang.String r0 = r0.getUserName()
            return r0
    }

    @android.webkit.JavascriptInterface
    @java.lang.Deprecated
    public java.lang.Object getViewController() {
            r0 = this;
            r0 = 0
            return r0
    }

    public void init() {
            r2 = this;
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            com.apple.android.music.commerce.jsinterface.ITunes$UserInfo r1 = r2.userInfo
            java.lang.String r0 = r0.toJson(r1)
            r2.userInfoString = r0
            return
    }

    @android.webkit.JavascriptInterface
    public boolean isExplicitAllowed() {
            r0 = this;
            boolean r0 = p202ja.U.c()
            return r0
    }

    @android.webkit.JavascriptInterface
    public boolean isTablet() {
            r0 = this;
            com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener r0 = r0.storeEventsListener
            android.content.Context r0 = r0.getAppContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            return r0
    }

    @android.webkit.JavascriptInterface
    public void launchNativeBuyFlow(java.lang.String r2) {
            r1 = this;
            r2 = 22
            r0 = 0
            r1.postMessage(r2, r0)
            return
    }

    @android.webkit.JavascriptInterface
    public void log(java.lang.String r1) {
            r0 = this;
            return
    }

    @android.webkit.JavascriptInterface
    public boolean loggingEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @android.webkit.JavascriptInterface
    public void makeHttpRequest(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            r2 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "key_method"
            r0.putString(r1, r5)
            java.lang.String r5 = "key_data"
            r0.putString(r5, r4)
            java.lang.String r4 = "key_url"
            r0.putString(r4, r3)
            java.lang.String r3 = "key_string_callback"
            r0.putString(r3, r6)
            r3 = 15
            r2.postMessage(r3, r0)
            return
    }

    @android.webkit.JavascriptInterface
    public void makeHttpRequest(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
            r2 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "key_method"
            r0.putString(r1, r5)
            java.lang.String r5 = "key_post_method_type"
            r0.putString(r5, r6)
            java.lang.String r5 = "key_data"
            r0.putString(r5, r4)
            java.lang.String r4 = "key_url"
            r0.putString(r4, r3)
            java.lang.String r3 = "key_string_callback"
            r0.putString(r3, r7)
            r3 = 15
            r2.postMessage(r3, r0)
            return
    }

    @android.webkit.JavascriptInterface
    public void notifySMSCodeRequested() {
            r2 = this;
            r0 = 20
            r1 = 0
            r2.postMessage(r0, r1)
            return
    }

    @android.webkit.JavascriptInterface
    public void onLoaded(java.lang.String r1) {
            r0 = this;
            return
    }

    @android.webkit.JavascriptInterface
    public void openExternalURL(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r1 = com.apple.android.music.utils.StoreListener.f51171a
            G7.a r1 = new G7.a
            r0 = 1
            r1.<init>(r2, r3, r4, r0)
            com.apple.android.music.utils.StoreListener.b(r1)
            return
    }

    @android.webkit.JavascriptInterface
    public void openURL(java.lang.String r3) {
            r2 = this;
            r2.toString()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "key_externalurl"
            r0.putString(r1, r3)
            r3 = 7
            r2.postMessageInMainThread(r3, r0)
            return
    }

    @android.webkit.JavascriptInterface
    public void openURL(java.lang.String r1, boolean r2) {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r0 = com.apple.android.music.utils.StoreListener.f51171a
            G7.a r0 = new G7.a
            r2 = r2 ^ 1
            r0.<init>(r1, r2)
            com.apple.android.music.utils.StoreListener.b(r0)
            return
    }

    @android.webkit.JavascriptInterface
    public void processXML(java.lang.String r1) {
            r0 = this;
            r0.protocolString = r1
            return
    }

    @android.webkit.JavascriptInterface
    public void recordMetricEvent(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key_json_string_metric_event"
            android.os.Bundle r2 = F9.g.d(r0, r2)
            r0 = 21
            r1.postMessage(r0, r2)
            return
    }

    @android.webkit.JavascriptInterface
    public void removeEventListener(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            return
    }

    @android.webkit.JavascriptInterface
    public void removeNavigationButton(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key_button_position"
            android.os.Bundle r2 = F9.g.d(r0, r2)
            com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener r1 = r1.storeEventsListener
            r0 = 2
            r1.handleMessageInMainThread(r0, r2)
            return
    }

    @android.webkit.JavascriptInterface
    public void setAgeVerificationExpirationDate(long r1, java.lang.String r3) {
            r0 = this;
            lh.b r0 = p248lh.b.b()
            com.apple.android.music.commerce.events.ExplicitTimeStampUpdatedEvent r1 = new com.apple.android.music.commerce.events.ExplicitTimeStampUpdatedEvent
            r1.<init>()
            r0.f(r1)
            return
    }

    @android.webkit.JavascriptInterface
    public void setAllowExplicit(boolean r2) {
            r1 = this;
            p202ja.L0.g(r2)
            lh.b r1 = p248lh.b.b()
            com.apple.android.music.commerce.events.ExplicitSettingsUpdateEvent r0 = new com.apple.android.music.commerce.events.ExplicitSettingsUpdateEvent
            r0.<init>()
            r0.f40040a = r2
            r1.f(r0)
            return
    }

    public void setBag(com.apple.android.music.storeapi.model.Bag r1) {
            r0 = this;
            r0.bag = r1
            return
    }

    public void setCurrentTab(java.lang.String r3) {
            r2 = this;
            com.apple.android.music.commerce.jsinterface.ITunes$UserInfo r0 = r2.userInfo
            if (r0 != 0) goto Lc
            com.apple.android.music.commerce.jsinterface.ITunes$UserInfo r0 = new com.apple.android.music.commerce.jsinterface.ITunes$UserInfo
            r1 = 0
            r0.<init>(r1)
            r2.userInfo = r0
        Lc:
            com.apple.android.music.commerce.jsinterface.ITunes$UserInfo r2 = r2.userInfo
            r2.setCurrentTab(r3)
            return
    }

    public void setOriginalUrl(java.lang.String r3) {
            r2 = this;
            com.apple.android.music.commerce.jsinterface.ITunes$UserInfo r0 = r2.userInfo
            if (r0 != 0) goto Lc
            com.apple.android.music.commerce.jsinterface.ITunes$UserInfo r0 = new com.apple.android.music.commerce.jsinterface.ITunes$UserInfo
            r1 = 0
            r0.<init>(r1)
            r2.userInfo = r0
        Lc:
            com.apple.android.music.commerce.jsinterface.ITunes$UserInfo r2 = r2.userInfo
            r2.setOriginalUrl(r3)
            return
    }

    @android.webkit.JavascriptInterface
    public void setPageReady() {
            r2 = this;
            r0 = 11
            r1 = 0
            r2.postMessage(r0, r1)
            return
    }

    @android.webkit.JavascriptInterface
    public void setPageTitle(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key_page_title"
            android.os.Bundle r2 = F9.g.d(r0, r2)
            r0 = 19
            r1.postMessageInMainThread(r0, r2)
            return
    }

    public void setReason(java.lang.String r3) {
            r2 = this;
            com.apple.android.music.commerce.jsinterface.ITunes$UserInfo r0 = r2.userInfo
            if (r0 != 0) goto Lc
            com.apple.android.music.commerce.jsinterface.ITunes$UserInfo r0 = new com.apple.android.music.commerce.jsinterface.ITunes$UserInfo
            r1 = 0
            r0.<init>(r1)
            r2.userInfo = r0
        Lc:
            com.apple.android.music.commerce.jsinterface.ITunes$UserInfo r2 = r2.userInfo
            r2.setReason(r3)
            return
    }

    public void setStoreLocString(java.util.Map<java.lang.String, java.lang.String> r3) {
            r2 = this;
            com.apple.android.music.commerce.jsinterface.ITunes$UserInfo r0 = r2.userInfo
            if (r0 != 0) goto Lc
            com.apple.android.music.commerce.jsinterface.ITunes$UserInfo r0 = new com.apple.android.music.commerce.jsinterface.ITunes$UserInfo
            r1 = 0
            r0.<init>(r1)
            r2.userInfo = r0
        Lc:
            com.apple.android.music.commerce.jsinterface.ITunes$UserInfo r2 = r2.userInfo
            r2.setLoc(r3)
            return
    }

    public void setStorePlatformData(java.lang.String r3) {
            r2 = this;
            com.apple.android.music.commerce.jsinterface.ITunes$UserInfo r0 = r2.userInfo
            if (r0 != 0) goto Lc
            com.apple.android.music.commerce.jsinterface.ITunes$UserInfo r0 = new com.apple.android.music.commerce.jsinterface.ITunes$UserInfo
            r1 = 0
            r0.<init>(r1)
            r2.userInfo = r0
        Lc:
            com.apple.android.music.commerce.jsinterface.ITunes$UserInfo r2 = r2.userInfo
            r2.setStorePlatformData(r3)
            return
    }

    public void setSubscriptionOffers(java.lang.String r1) {
            r0 = this;
            r0.subscriptionOffers = r1
            return
    }

    @android.webkit.JavascriptInterface
    public void setUserSelectedPhoneNumber(java.lang.String r2) {
            r1 = this;
            if (r2 == 0) goto Lf
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Lf
            com.apple.android.music.commerce.jsinterface.helper.Telephony r1 = r1.getTelephony()
            r1.setPhoneNumber(r2)
        Lf:
            return
    }

    @android.webkit.JavascriptInterface
    public void signOut() {
            r2 = this;
            r0 = 18
            r1 = 0
            r2.postMessage(r0, r1)
            return
    }

    @android.webkit.JavascriptInterface
    public void sonosIntentError(java.lang.String r4) {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "key_string_callback"
            r2 = 0
            r0.putString(r1, r2)
            java.lang.String r1 = "key_errormessage"
            r0.putString(r1, r4)
            java.lang.String r4 = "key_status"
            r1 = 0
            r0.putBoolean(r4, r1)
            r4 = 14
            r3.postMessage(r4, r0)
            return
    }

    @android.webkit.JavascriptInterface
    public void sonosIntentResponse(java.lang.String r3) {
            r2 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "key_string_callback"
            r0.putString(r1, r3)
            java.lang.String r3 = "key_errormessage"
            r1 = 0
            r0.putString(r3, r1)
            java.lang.String r3 = "key_status"
            r1 = 1
            r0.putBoolean(r3, r1)
            r3 = 14
            r2.postMessage(r3, r0)
            return
    }

    @android.webkit.JavascriptInterface
    public java.lang.String systemVersion() {
            r0 = this;
            java.lang.String r0 = android.os.Build.VERSION.RELEASE
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "iTunes"
            return r0
    }

    @android.webkit.JavascriptInterface
    @java.lang.Deprecated
    public java.lang.Object toolbarItems() {
            r0 = this;
            r0 = 0
            return r0
    }

    @android.webkit.JavascriptInterface
    public void updateLastKnownCarrierBundleStatus(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key_carrierbundlestatus"
            android.os.Bundle r2 = F9.g.d(r0, r2)
            r0 = 12
            r1.postMessage(r0, r2)
            return
    }

    public void updateStoreEventsListener(com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener r1) {
            r0 = this;
            r0.storeEventsListener = r1
            return
    }
}
