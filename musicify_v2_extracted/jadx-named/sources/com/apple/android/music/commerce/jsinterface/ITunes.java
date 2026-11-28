package com.apple.android.music.commerce.jsinterface;

import android.os.Build;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import com.apple.android.music.commerce.events.ExplicitSettingsUpdateEvent;
import com.apple.android.music.commerce.events.ExplicitTimeStampUpdatedEvent;
import com.apple.android.music.commerce.jsinterface.account.PrimaryAccount;
import com.apple.android.music.commerce.jsinterface.account.SubscriptionStatusCoordinator;
import com.apple.android.music.commerce.jsinterface.app.LocalStorage;
import com.apple.android.music.commerce.jsinterface.helper.FairPlayContext;
import com.apple.android.music.commerce.jsinterface.helper.Telephony;
import com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener;
import com.apple.android.music.commerce.jsinterface.toolbar.ScriptButton;
import com.apple.android.music.model.subscription.MusicEnumsKt;
import com.apple.android.music.model.subscription.MusicReason;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.model.BagConfigKt;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.google.gson.Gson;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import la.C20236f0;
import org.json.JSONArray;
import org.json.JSONObject;
import p000A.C0001b;
import p067D1.C0767v;
import p118F9.C1361g;
import p118F9.C1364j;
import p137G7.C1573a;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p195J3.C2454F;
import p195J3.C2505j;
import p306Oc.C4446c;
import p712ja.C19388L0;
import p712ja.C19404U;
import p753lh.C20390b;
import p952xb.C25083c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ITunes {
    private static final String TAG = "ITunes";
    private volatile Bag bag;
    private final String baseURL;
    private FairPlayContext fairplayContext;
    private volatile LocalStorage localStorage;
    private volatile PrimaryAccount primaryAccount;
    private String protocolString;
    private StoreEventsListener storeEventsListener;
    private volatile String subscriptionOffers;
    private volatile SubscriptionStatusCoordinator subscriptionStatusCoordinator;
    private volatile Telephony telephony;
    private volatile String userDsId;
    private volatile UserInfo userInfo = new UserInfo(0);
    private volatile String userInfoString;

    /* JADX INFO: compiled from: MusicApp */
    public enum Buttons {
        SYSTEM_BUTTON_CANCEL("cancel"),
        SYSTEM_BUTTON_DONE("done"),
        SYSTEM_BUTTON_ACTION("action"),
        SYSTEM_BUTTON_FLEXIBLE_SPACE("flexible");

        private final String label;

        Buttons(String str) {
            this.label = str;
        }

        public static Buttons getByName(String str) {
            for (Buttons buttons : values()) {
                if (buttons.name().equals(str)) {
                    return buttons;
                }
            }
            throw new IllegalArgumentException(C0001b.m5e("Invalid name: ", str));
        }

        public String getLabel() {
            return this.label;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class CarrierWrapper extends SubscriptionWrapper {
        private String carrierBundlingStatus;
        private String carrierError;
        private String carrierSubscriptionUrl;
        private boolean isCarrierFamily;
        private boolean isFinal = false;
        private String sessionIdentifier;

        public CarrierWrapper(SubscriptionWrapper subscriptionWrapper) {
            this.rawResponseData = subscriptionWrapper.getRawResponseData();
            this.isSubscribed = subscriptionWrapper.isSubscribed;
            this.familySubscription = subscriptionWrapper.familySubscription;
            this.isPurchaser = subscriptionWrapper.isPurchaser;
            this.isUnlinked = subscriptionWrapper.isUnlinked;
        }

        public void setCarrierBundlingStatus(String str) {
            this.carrierBundlingStatus = str;
        }

        public void setCarrierResponseError(String str) {
            this.carrierError = str;
        }

        public void setCarrierSubscriptionUrl(String str) {
            this.carrierSubscriptionUrl = str;
        }

        public void setFinal(boolean z10) {
            this.isFinal = z10;
        }

        public void setIsCarrierFamily(boolean z10) {
            this.isCarrierFamily = z10;
        }

        public void setSessionIdentifier(String str) {
            this.sessionIdentifier = str;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum JSButtons {
        SYSTEM_BUTTON_CANCEL("cancel"),
        SYSTEM_BUTTON_UP("back");

        private String actionOnClick;
        private final String label;

        JSButtons(String str) {
            this.label = str;
        }

        public static JSButtons getByLabel(String str) {
            for (JSButtons jSButtons : values()) {
                if (jSButtons.getLabel().equalsIgnoreCase(str)) {
                    return jSButtons;
                }
            }
            throw new IllegalArgumentException(C0001b.m5e("Invalid name: ", str));
        }

        public String getActionOnClick() {
            return this.actionOnClick;
        }

        public String getLabel() {
            return this.label;
        }

        public void setActionOnClick(String str) {
            this.actionOnClick = str;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum JSButtonsAction {
        CREATE,
        REMOVE,
        DISABLE
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class SubscriptionWrapper {
        private String accountStatus;
        protected boolean familySubscription;
        protected boolean isPurchaser;
        protected boolean isSubscribed;
        protected boolean isUnlinked;
        protected String rawResponseData;

        public String getAccountStatus() {
            return this.accountStatus;
        }

        public String getRawResponseData() {
            return this.rawResponseData;
        }

        public void setAccountStatus(String str) {
            this.accountStatus = str;
        }

        public void setFamilySubscription(boolean z10) {
            this.familySubscription = z10;
        }

        public void setIsPurchaser(boolean z10) {
            this.isPurchaser = z10;
        }

        public void setIsSubscribed(boolean z10) {
            this.isSubscribed = z10;
        }

        public void setIsUnlinked(boolean z10) {
            this.isUnlinked = z10;
        }

        public void setRawResponseData(String str) {
            this.rawResponseData = str;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class UserInfo {
        private String currentTab;
        private Map<String, String> loc;
        private String originalUrl;
        private String reason;
        private String storePlatformData;

        public /* synthetic */ UserInfo(int i10) {
            this();
        }

        public Map<String, String> getLoc() {
            return this.loc;
        }

        public String getStorePlatformData() {
            return this.storePlatformData;
        }

        public void setCurrentTab(String str) {
            this.currentTab = str;
        }

        public void setLoc(Map<String, String> map) {
            this.loc = map;
        }

        public void setOriginalUrl(String str) {
            this.originalUrl = str;
        }

        public void setReason(String str) {
            this.reason = str;
        }

        public void setStorePlatformData(String str) {
            this.storePlatformData = str;
        }

        private UserInfo() {
        }
    }

    public ITunes(String str, StoreEventsListener storeEventsListener) {
        this.baseURL = str;
        this.storeEventsListener = storeEventsListener;
    }

    private void closePage(String str) {
        Bundle bundleM2291d = C1361g.m2291d("key_contextstring", str);
        bundleM2291d.putString("key_protocolstring", this.protocolString);
        postMessageInMainThread(0, bundleM2291d);
    }

    public static String getCarrierResponseWrapped(CarrierWrapper carrierWrapper, String str, String str2, boolean z10, String str3, String str4) {
        if (carrierWrapper == null) {
            return null;
        }
        carrierWrapper.setCarrierBundlingStatus(str);
        carrierWrapper.setSessionIdentifier(str2);
        carrierWrapper.setFinal(true);
        carrierWrapper.setIsCarrierFamily(z10);
        if (str4 != null && !str4.isEmpty()) {
            carrierWrapper.setCarrierSubscriptionUrl(str4);
        }
        if (!str3.isEmpty()) {
            carrierWrapper.setCarrierResponseError(str3);
        }
        return new Gson().toJson(carrierWrapper);
    }

    private Map<String, String> getHeadersMap() {
        String[] strArr = {AppleHeaderName.XAppleAMD, AppleHeaderName.XAppleAMD, AppleHeaderName.XAppleAMDM, AppleHeaderName.XDsid, AppleHeaderName.XToken};
        String[] strArr2 = {AppleHeaderName.AcceptLanguage, AppleHeaderName.XAppleStoreFront};
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < 2; i10++) {
            String str = strArr2[i10];
            String str2 = C25083c.m31178a(C0767v.m1394e()).get(str);
            if (str2 == null || str2.isEmpty()) {
                str.getClass();
                if (str.equals(AppleHeaderName.AcceptLanguage)) {
                    String strM26782g = C4446c.m6770h().m26782g();
                    if (C1708A.m2849F(strM26782g, "_", false)) {
                        strM26782g = C1732w.m2970B(strM26782g, "_", "-");
                        if (strM26782g.equalsIgnoreCase("zh-CN")) {
                            strM26782g = "zh-Hans";
                        } else if (strM26782g.equalsIgnoreCase("zh-TW") || strM26782g.equalsIgnoreCase("zh-HK")) {
                            strM26782g = "zh-Hant";
                        }
                    }
                    map.put(str, strM26782g);
                } else if (str.equals(AppleHeaderName.XAppleStoreFront)) {
                    C0767v.m1394e().m26799k();
                    map.put(str, C0767v.m1394e().m26799k());
                }
            } else {
                map.put(str, str2);
            }
        }
        for (int i11 = 0; i11 < 5; i11++) {
            String str3 = strArr[i11];
            String str4 = C25083c.m31178a(C0767v.m1394e()).get(str3);
            if (str4 != null && !str4.isEmpty()) {
                map.put(str3, str4);
            }
        }
        C15564i.m19439v(this.storeEventsListener.getAppContext());
        if (C15564i.m19439v(this.storeEventsListener.getAppContext())) {
            map.put("x-android-apple-music-source", "GooglePlay");
        }
        return map;
    }

    public static String getSubscriptionResponseWrapped(SubscriptionStatus subscriptionStatus) {
        return new Gson().toJson(getSubscriptionWrapper(subscriptionStatus));
    }

    public static SubscriptionWrapper getSubscriptionWrapper(SubscriptionStatus subscriptionStatus) {
        String json = new Gson().toJson(subscriptionStatus);
        SubscriptionWrapper subscriptionWrapper = new SubscriptionWrapper();
        String strQuote = JSONObject.quote(json);
        subscriptionWrapper.setRawResponseData(strQuote.substring(1, strQuote.length() - 1));
        if (subscriptionStatus != null && subscriptionStatus.getMusic() != null) {
            MusicStatus musicStatus = MusicEnumsKt.toMusicStatus(subscriptionStatus.getMusic());
            subscriptionWrapper.setIsSubscribed(musicStatus == MusicStatus.ENABLED || musicStatus == MusicStatus.UNLINKED);
            subscriptionWrapper.setAccountStatus(getUserAccountStatus(subscriptionStatus));
            subscriptionWrapper.setFamilySubscription(subscriptionStatus.getFamily() != null && subscriptionStatus.getFamily().getHasFamily());
            subscriptionWrapper.setIsPurchaser(Boolean.TRUE.equals(subscriptionStatus.getMusic().isPurchaser()));
            subscriptionWrapper.setIsUnlinked(musicStatus == MusicStatus.UNLINKED);
        }
        return subscriptionWrapper;
    }

    private static String getUserAccountStatus(SubscriptionStatus subscriptionStatus) {
        MusicReason musicReason = MusicEnumsKt.toMusicReason(subscriptionStatus.getMusic());
        MusicStatus musicStatus = MusicEnumsKt.toMusicStatus(subscriptionStatus.getMusic());
        if (musicReason == MusicReason.INVALID_TOKEN || musicReason == MusicReason.NOT_LOGGED_IN) {
            subscriptionStatus.getMusic().getReason();
            return "Needs Authentication";
        }
        if (musicStatus == MusicStatus.ENABLED) {
            return "Subscribed";
        }
        return musicStatus == MusicStatus.DISABLED ? "Not Subscribed" : "Unknown";
    }

    private void postJS(String str) {
        postMessage(16, C1361g.m2291d("key_stringJs", str));
    }

    private void postMessage(int i10, Bundle bundle) {
        Objects.toString(bundle);
        StoreEventsListener storeEventsListener = this.storeEventsListener;
        if (storeEventsListener != null) {
            storeEventsListener.handleMessage(i10, bundle);
        }
    }

    private void postMessageInMainThread(int i10, Bundle bundle) {
        StoreEventsListener storeEventsListener = this.storeEventsListener;
        if (storeEventsListener != null) {
            storeEventsListener.handleMessageInMainThread(i10, bundle);
        }
    }

    @JavascriptInterface
    public void addEventListener(String str, String str2) {
        str.getClass();
    }

    @JavascriptInterface
    public void addProtocol(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.protocolString = str;
        postMessageInMainThread(5, C1361g.m2291d("key_protocolstring", str));
    }

    @JavascriptInterface
    public void alert(String str, String str2) {
    }

    @JavascriptInterface
    public void androidTest(String str) {
        postJS(C1364j.m2297c("javascript:", str, "();"));
    }

    @JavascriptInterface
    public void androidTest2(String str, Object obj) {
        postJS("javascript:" + str + "( " + obj + ");");
    }

    @JavascriptInterface
    public void authenticate(String str) {
        postMessageInMainThread(10, C1361g.m2291d("key_string_callback", str));
    }

    @JavascriptInterface
    public void buyAction(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("key_buy_params", str);
        bundle.putString("key_string_callback", str2);
        postMessage(3, bundle);
    }

    @JavascriptInterface
    public boolean canSetAllowExplicit() {
        return true;
    }

    @JavascriptInterface
    public boolean confirm(String str, String str2, String str3, String str4, String str5) {
        Bundle bundle = new Bundle();
        bundle.putString("key_message", str);
        bundle.putString("key_title", str2);
        bundle.putString("key_positivebuttontitle", str3);
        bundle.putString("key_negativebuttontitle", str4);
        bundle.putString("key_positivebuttoncallback", str5);
        postMessageInMainThread(4, bundle);
        return false;
    }

    @JavascriptInterface
    public void createAccount() {
        postMessageInMainThread(13, null);
    }

    @JavascriptInterface
    public Object createButton(String str, String str2) {
        ScriptButton scriptButton = new ScriptButton();
        scriptButton.setTitle(str);
        return scriptButton;
    }

    @JavascriptInterface
    public void createCarrierBundleSubscriptionStatusRequest(String str, String str2) {
        Bundle bundleM2291d = C1361g.m2291d("key_string_callback", str);
        bundleM2291d.putBoolean("key_isdeeplink", str2.equals("true"));
        postMessageInMainThread(9, bundleM2291d);
    }

    @JavascriptInterface
    public void createDialog() {
        postMessageInMainThread(6, null);
    }

    @JavascriptInterface
    public void createNavigationButton(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putString("key_button_label", str);
        bundle.putString("key_button_actiononclick", str2);
        bundle.putString("key_button_position", str3);
        this.storeEventsListener.handleMessageInMainThread(1, bundle);
    }

    @JavascriptInterface
    public void createSubscriptionStatusRequest(String str) {
        createSubscriptionStatusRequest(str, false);
    }

    @JavascriptInterface
    @Deprecated
    public Object createSystemButton(String str) {
        return new ScriptButton();
    }

    @JavascriptInterface
    public void dismiss(Object obj) {
        closePage(null);
    }

    @JavascriptInterface
    public void dismissCurrentPage() {
        closePage(null);
    }

    @JavascriptInterface
    public void dismissSheet() {
        closePage(null);
    }

    @JavascriptInterface
    public void dismissSheetWithAction(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putString("key_contextstring", str);
        bundle.putString("key_close_action_type", str2);
        bundle.putString("key_close_action_details", str3);
        postMessageInMainThread(0, bundle);
    }

    @JavascriptInterface
    public FairPlayContext getAccountCreationSecureContext() {
        if (this.fairplayContext == null) {
            this.fairplayContext = new FairPlayContext();
        }
        return this.fairplayContext;
    }

    @JavascriptInterface
    public String getAppData() {
        return this.userInfoString;
    }

    @JavascriptInterface
    public String getApplicationIdentifier() {
        return this.storeEventsListener.getAppContext().getPackageName();
    }

    @JavascriptInterface
    public String getApplicationVersion() {
        C4446c.m6770h().m26786l();
        return "7.0.3";
    }

    @JavascriptInterface
    public String getBagValue(String[] strArr) {
        if (strArr != null && this.bag != null) {
            Arrays.toString(strArr);
            Object objValueFromPath = this.bag.valueFromPath((Object) null, strArr);
            if (objValueFromPath instanceof Map) {
                return new JSONObject((Map) objValueFromPath).toString();
            }
            if (objValueFromPath instanceof Collection) {
                return new JSONArray((Collection) objValueFromPath).toString();
            }
            if (objValueFromPath != null) {
                return BagConfigKt.replaceCookie(objValueFromPath.toString());
            }
        }
        return null;
    }

    @JavascriptInterface
    public String getBaseURL() {
        return this.baseURL;
    }

    @JavascriptInterface
    public String getBillingSource() {
        return C15564i.m19439v(this.storeEventsListener.getAppContext()) ? "GooglePlay" : "Apple";
    }

    @JavascriptInterface
    public String getHttpHeaders() {
        return new JSONObject(getHeadersMap()).toString();
    }

    @JavascriptInterface
    public LocalStorage getLocalStorage() {
        if (this.localStorage == null) {
            this.localStorage = LocalStorage.newInstance(this.storeEventsListener.getAppContext().getApplicationContext());
        }
        return this.localStorage;
    }

    @JavascriptInterface
    public String getMachineGUID() {
        return C20236f0.m26744z().m6894a().m16345a();
    }

    @JavascriptInterface
    public String getMachineSerialNumber() {
        return Build.SERIAL;
    }

    @JavascriptInterface
    public Object getNavigationBar() {
        return null;
    }

    @JavascriptInterface
    public PrimaryAccount getPrimaryAccount() {
        if (this.primaryAccount == null) {
            this.primaryAccount = new PrimaryAccount(this.storeEventsListener.getAppContext());
        }
        return this.primaryAccount;
    }

    public String getProtocolString() {
        return this.protocolString;
    }

    @JavascriptInterface
    public String getRawSubscriptionOffers() {
        return this.subscriptionOffers;
    }

    @JavascriptInterface
    public String getStoreFront() {
        return C0767v.m1394e().m26799k();
    }

    @JavascriptInterface
    public void getStorePlatformData(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("key_id", str);
        bundle.putString("key_string_callback", str2);
        postMessage(17, bundle);
    }

    @JavascriptInterface
    public String getStringForSystemButton(String str) {
        return Buttons.getByName(str).getLabel();
    }

    @JavascriptInterface
    public String getSubscriptionOffers() {
        return this.subscriptionOffers;
    }

    @JavascriptInterface
    public SubscriptionStatusCoordinator getSubscriptionStatusCoordinator() {
        if (this.subscriptionStatusCoordinator == null) {
            this.subscriptionStatusCoordinator = new SubscriptionStatusCoordinator();
        }
        return this.subscriptionStatusCoordinator;
    }

    @JavascriptInterface
    public Telephony getTelephony() {
        if (this.telephony == null) {
            this.telephony = Telephony.newInstance(this.storeEventsListener.getAppContext().getApplicationContext());
        }
        return this.telephony;
    }

    @JavascriptInterface
    public String getUserAppleID() {
        return getPrimaryAccount().getAppleId();
    }

    @JavascriptInterface
    public String getUserDSID() {
        if (!C0001b.m7g()) {
            return "0";
        }
        if (this.userDsId == null) {
            this.userDsId = String.valueOf(Long.valueOf(C0767v.m1394e().m26791a().dsid()));
        }
        return this.userDsId;
    }

    @JavascriptInterface
    public String getUserFullName() {
        return getPrimaryAccount().getUserName();
    }

    @JavascriptInterface
    @Deprecated
    public Object getViewController() {
        return null;
    }

    public void init() {
        this.userInfoString = new Gson().toJson(this.userInfo);
    }

    @JavascriptInterface
    public boolean isExplicitAllowed() {
        return C19404U.m25731c();
    }

    @JavascriptInterface
    public boolean isTablet() {
        return C15557f1.m19406j(this.storeEventsListener.getAppContext());
    }

    @JavascriptInterface
    public void launchNativeBuyFlow(String str) {
        postMessage(22, null);
    }

    @JavascriptInterface
    public boolean loggingEnabled() {
        return true;
    }

    @JavascriptInterface
    public void makeHttpRequest(String str, String str2, String str3, String str4) {
        Bundle bundle = new Bundle();
        bundle.putString("key_method", str3);
        bundle.putString("key_data", str2);
        bundle.putString("key_url", str);
        bundle.putString("key_string_callback", str4);
        postMessage(15, bundle);
    }

    @JavascriptInterface
    public void notifySMSCodeRequested() {
        postMessage(20, null);
    }

    @JavascriptInterface
    public void openExternalURL(String str, String str2, String str3) {
        SingleLiveEventObservable<C1573a> singleLiveEventObservable = StoreListener.f52551a;
        StoreListener.m19378b(new C1573a(str, str2, str3, true));
    }

    @JavascriptInterface
    public void openURL(String str) {
        toString();
        Bundle bundle = new Bundle();
        bundle.putString("key_externalurl", str);
        postMessageInMainThread(7, bundle);
    }

    @JavascriptInterface
    public void processXML(String str) {
        this.protocolString = str;
    }

    @JavascriptInterface
    public void recordMetricEvent(String str) {
        postMessage(21, C1361g.m2291d("key_json_string_metric_event", str));
    }

    @JavascriptInterface
    public void removeNavigationButton(String str) {
        this.storeEventsListener.handleMessageInMainThread(2, C1361g.m2291d("key_button_position", str));
    }

    @JavascriptInterface
    public void setAgeVerificationExpirationDate(long j10, String str) {
        C20390b.m26863b().m26867f(new ExplicitTimeStampUpdatedEvent());
    }

    @JavascriptInterface
    public void setAllowExplicit(boolean z10) {
        C19388L0.m25700g(z10);
        C20390b c20390bM26863b = C20390b.m26863b();
        ExplicitSettingsUpdateEvent explicitSettingsUpdateEvent = new ExplicitSettingsUpdateEvent();
        explicitSettingsUpdateEvent.f41220a = z10;
        c20390bM26863b.m26867f(explicitSettingsUpdateEvent);
    }

    public void setBag(Bag bag) {
        this.bag = bag;
    }

    public void setCurrentTab(String str) {
        if (this.userInfo == null) {
            this.userInfo = new UserInfo(0);
        }
        this.userInfo.setCurrentTab(str);
    }

    public void setOriginalUrl(String str) {
        if (this.userInfo == null) {
            this.userInfo = new UserInfo(0);
        }
        this.userInfo.setOriginalUrl(str);
    }

    @JavascriptInterface
    public void setPageReady() {
        postMessage(11, null);
    }

    @JavascriptInterface
    public void setPageTitle(String str) {
        postMessageInMainThread(19, C1361g.m2291d("key_page_title", str));
    }

    public void setReason(String str) {
        if (this.userInfo == null) {
            this.userInfo = new UserInfo(0);
        }
        this.userInfo.setReason(str);
    }

    public void setStoreLocString(Map<String, String> map) {
        if (this.userInfo == null) {
            this.userInfo = new UserInfo(0);
        }
        this.userInfo.setLoc(map);
    }

    public void setStorePlatformData(String str) {
        if (this.userInfo == null) {
            this.userInfo = new UserInfo(0);
        }
        this.userInfo.setStorePlatformData(str);
    }

    public void setSubscriptionOffers(String str) {
        this.subscriptionOffers = str;
    }

    @JavascriptInterface
    public void setUserSelectedPhoneNumber(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        getTelephony().setPhoneNumber(str);
    }

    @JavascriptInterface
    public void signOut() {
        postMessage(18, null);
    }

    @JavascriptInterface
    public void sonosIntentError(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("key_string_callback", null);
        bundle.putString("key_errormessage", str);
        bundle.putBoolean("key_status", false);
        postMessage(14, bundle);
    }

    @JavascriptInterface
    public void sonosIntentResponse(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("key_string_callback", str);
        bundle.putString("key_errormessage", null);
        bundle.putBoolean("key_status", true);
        postMessage(14, bundle);
    }

    @JavascriptInterface
    public String systemVersion() {
        return Build.VERSION.RELEASE;
    }

    @JavascriptInterface
    public String toString() {
        return "iTunes";
    }

    @JavascriptInterface
    @Deprecated
    public Object toolbarItems() {
        return null;
    }

    @JavascriptInterface
    public void updateLastKnownCarrierBundleStatus(String str) {
        postMessage(12, C1361g.m2291d("key_carrierbundlestatus", str));
    }

    public void updateStoreEventsListener(StoreEventsListener storeEventsListener) {
        this.storeEventsListener = storeEventsListener;
    }

    @JavascriptInterface
    public void alert(String str, String str2, String str3) {
    }

    @JavascriptInterface
    public void createAccount(String str) {
        postMessageInMainThread(13, str != null ? C1361g.m2291d("key_create_account_type", str) : null);
    }

    @JavascriptInterface
    public void createDialog(String str, String str2, String str3, String str4) {
        Bundle bundle = new Bundle();
        bundle.putString("key_message", str2);
        bundle.putString("key_title", str);
        bundle.putString("key_positivebuttontitle", str3);
        bundle.putString("key_positivebuttoncallback", str4);
        postMessageInMainThread(4, bundle);
    }

    @JavascriptInterface
    public void createSubscriptionStatusRequest(String str, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString("key_string_callback", str);
        bundle.putBoolean("key_forcecheck_subscriptionstatus", z10);
        postMessage(8, bundle);
    }

    @JavascriptInterface
    public void dismissSheet(String str) {
        closePage(str);
    }

    @JavascriptInterface
    public void androidTest2(String str, String str2) {
        postJS(C2505j.m3999e("javascript:", str, "('", str2, "');"));
    }

    @JavascriptInterface
    @Deprecated
    public Object createButton(String str) {
        return new ScriptButton();
    }

    @JavascriptInterface
    public String getHttpHeaders(String str) {
        Map<String, String> headersMap = getHeadersMap();
        headersMap.put(AppleHeaderName.Cookie, C0767v.m1394e().m26793e().getCookieForHttpHeader(str, C2454F.m3864b(), null));
        return new JSONObject(headersMap).toString();
    }

    @JavascriptInterface
    @Deprecated
    public Object createButton() {
        return new ScriptButton();
    }

    @JavascriptInterface
    public void openURL(String str, boolean z10) {
        SingleLiveEventObservable<C1573a> singleLiveEventObservable = StoreListener.f52551a;
        StoreListener.m19378b(new C1573a(str, !z10));
    }

    @JavascriptInterface
    public void makeHttpRequest(String str, String str2, String str3, String str4, String str5) {
        Bundle bundle = new Bundle();
        bundle.putString("key_method", str3);
        bundle.putString("key_post_method_type", str4);
        bundle.putString("key_data", str2);
        bundle.putString("key_url", str);
        bundle.putString("key_string_callback", str5);
        postMessage(15, bundle);
    }

    @JavascriptInterface
    public boolean confirm(String str, String str2, String str3, String str4) {
        Bundle bundle = new Bundle();
        bundle.putString("key_positivebuttontitle", str3);
        bundle.putString("key_negativebuttontitle", str4);
        postMessageInMainThread(4, bundle);
        return true;
    }

    @JavascriptInterface
    public void createCarrierBundleSubscriptionStatusRequest(String str, String str2, String str3) {
        Bundle bundleM2291d = C1361g.m2291d("key_string_callback", str);
        bundleM2291d.putBoolean("key_isdeeplink", str2.equalsIgnoreCase("true"));
        bundleM2291d.putBoolean("key_isinternallink", str3.equalsIgnoreCase("true"));
        postMessageInMainThread(9, bundleM2291d);
    }

    @JavascriptInterface
    public void createDialog(String str, String str2, String str3, String str4, String str5, String str6) {
        Bundle bundle = new Bundle();
        bundle.putString("key_message", str2);
        bundle.putString("key_title", str);
        bundle.putString("key_positivebuttontitle", str3);
        bundle.putString("key_positivebuttoncallback", str4);
        bundle.putString("key_negativebuttontitle", str5);
        bundle.putString("key_negativebuttoncallback", str6);
        postMessageInMainThread(4, bundle);
    }

    @JavascriptInterface
    public void createDialog(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        Bundle bundle = new Bundle();
        bundle.putString("key_message", str2);
        bundle.putString("key_title", str);
        bundle.putString("key_positivebuttontitle", str3);
        bundle.putString("key_positivebuttoncallback", str4);
        bundle.putString("key_negativebuttontitle", str5);
        bundle.putString("key_negativebuttoncallback", str6);
        bundle.putString("key_neutralbuttontitle", str7);
        bundle.putString("key_neutralbuttoncallback", str8);
        postMessageInMainThread(4, bundle);
    }

    @JavascriptInterface
    public void getBag() {
    }

    @JavascriptInterface
    public void createTextField(String str) {
    }

    @JavascriptInterface
    public void createTracklist(String str) {
    }

    @JavascriptInterface
    public void disableNavigationButton(String str) {
    }

    @JavascriptInterface
    public void log(String str) {
    }

    @JavascriptInterface
    public void onLoaded(String str) {
    }

    @JavascriptInterface
    public void removeEventListener(String str, String str2) {
    }
}
