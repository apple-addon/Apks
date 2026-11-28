package com.apple.mediaservices.amskit.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b(\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/AccountProperties;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "ActiveIdentifiers", "", "ActiveMediaTypes", "AltDSID", "AutomaticDownloadKinds", "BiometricsState", "Cookies", "ContinuationKeyToken", "Credits", "DemoAccountRawPassword", "DidAgreeToTerms", "DisableAccountFlagsSync", "DisablePrivacyAcknowledgementSync", "DSID", "FirstName", "Flags", "FreePasswordPromptSetting", "HeartBeatToken", "HomeIdentifier", "HomeUserIdentifiers", "iCloudFamily", "InGoodStanding", "IsBundleOwner", "IsDemoAccount", "IsManagedAppleAccount", "IsPrivateListeningEnabled", "IsPrivateListeningEnabledForHomeUsers", "LastName", "LastAuthenticationCredentialSource", "LastAuthenticationServerResponse", "LastRestrictedRegionSyncTimestamp", "LastLivenessTimestamp", "LocalIdentifiers", "MergedPrivacyAcknowledgement", "PaidPasswordPromptSetting", "PasswordToken", "PrivacyAcknowledgement", "PushRegistrationThrottleMap", "RegisterSuccessCriteria", "Storefronts", "ValidPayment", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountProperties extends org.bytedeco.javacpp.Pointer {
    public static final java.lang.String ActiveIdentifiers = "activeIdentifiers";
    public static final java.lang.String ActiveMediaTypes = "activeMediaTypes";
    public static final java.lang.String AltDSID = "altDSID";
    public static final java.lang.String AutomaticDownloadKinds = "automaticDownloadKinds";
    public static final java.lang.String BiometricsState = "biometricsState";
    public static final java.lang.String ContinuationKeyToken = "com.apple.gs.ck";
    public static final java.lang.String Cookies = "cookies";
    public static final java.lang.String Credits = "accountCredits";
    public static final java.lang.String DSID = "dsid";
    public static final java.lang.String DemoAccountRawPassword = "demoAccountRawPassword";
    public static final java.lang.String DidAgreeToTerms = "didAgreeToTerms";
    public static final java.lang.String DisableAccountFlagsSync = "disableAccountFlagsSync";
    public static final java.lang.String DisablePrivacyAcknowledgementSync = "disablePrivacyAcknowledgementSync";
    public static final java.lang.String FirstName = "firstName";
    public static final java.lang.String Flags = "accountFlags";
    public static final java.lang.String FreePasswordPromptSetting = "freeDownloadsPasswordSetting";
    public static final java.lang.String HeartBeatToken = "com.apple.gs.idms.hb";
    public static final java.lang.String HomeIdentifier = "homeIdentifier";
    public static final java.lang.String HomeUserIdentifiers = "homeUserIdentifiers";
    public static final com.apple.mediaservices.amskit.accounts.AccountProperties INSTANCE = null;
    public static final java.lang.String InGoodStanding = "inGoodStanding";
    public static final java.lang.String IsBundleOwner = "isBundleOwner";
    public static final java.lang.String IsDemoAccount = "isDemoAccount";
    public static final java.lang.String IsManagedAppleAccount = "isManagedAppleID";
    public static final java.lang.String IsPrivateListeningEnabled = "musicPrivateListeningEnabled";
    public static final java.lang.String IsPrivateListeningEnabledForHomeUsers = "musicPrivateListeningEnabledForHomeUsers";
    public static final java.lang.String LastAuthenticationCredentialSource = "lastAuthenticateCredentialSource";
    public static final java.lang.String LastAuthenticationServerResponse = "lastAuthenticationServerResponse";
    public static final java.lang.String LastLivenessTimestamp = "lastLivenessTimestamp";
    public static final java.lang.String LastName = "lastName";
    public static final java.lang.String LastRestrictedRegionSyncTimestamp = "lastRestrictedRegionSyncTimestamp";
    public static final java.lang.String LocalIdentifiers = "localIdentifiers";
    public static final java.lang.String MergedPrivacyAcknowledgement = "mergedPrivacyAcknowledgements";
    public static final java.lang.String PaidPasswordPromptSetting = "paidPurchasesPasswordSetting";
    public static final java.lang.String PasswordToken = "passwordtoken";
    public static final java.lang.String PrivacyAcknowledgement = "privacyAcknowledgement";
    public static final java.lang.String PushRegistrationThrottleMap = "pushRegistrationThrottleMap";
    public static final java.lang.String RegisterSuccessCriteria = "registerSuccessCriteria";
    public static final java.lang.String Storefronts = "storefronts";
    public static final java.lang.String ValidPayment = "validPayment";
    public static final java.lang.String iCloudFamily = "iCloudFamily";

    static {
            com.apple.mediaservices.amskit.accounts.AccountProperties r0 = new com.apple.mediaservices.amskit.accounts.AccountProperties
            r0.<init>()
            com.apple.mediaservices.amskit.accounts.AccountProperties.INSTANCE = r0
            return
    }

    private AccountProperties() {
            r0 = this;
            r0.<init>()
            return
    }
}
