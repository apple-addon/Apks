package com.apple.mediaservices.amskit.accounts;

import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b(\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006-"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/accounts/AccountProperties;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "ActiveIdentifiers", "", "ActiveMediaTypes", "AltDSID", "AutomaticDownloadKinds", "BiometricsState", "Cookies", "ContinuationKeyToken", "Credits", "DemoAccountRawPassword", "DidAgreeToTerms", "DisableAccountFlagsSync", "DisablePrivacyAcknowledgementSync", "DSID", "FirstName", "Flags", "FreePasswordPromptSetting", "HeartBeatToken", "HomeIdentifier", "HomeUserIdentifiers", AccountProperties.iCloudFamily, "InGoodStanding", "IsBundleOwner", "IsDemoAccount", "IsManagedAppleAccount", "IsPrivateListeningEnabled", "IsPrivateListeningEnabledForHomeUsers", "LastName", "LastAuthenticationCredentialSource", "LastAuthenticationServerResponse", "LastRestrictedRegionSyncTimestamp", "LastLivenessTimestamp", "LocalIdentifiers", "MergedPrivacyAcknowledgement", "PaidPasswordPromptSetting", "PasswordToken", "PrivacyAcknowledgement", "PushRegistrationThrottleMap", "RegisterSuccessCriteria", "Storefronts", "ValidPayment", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountProperties extends Pointer {
    public static final String ActiveIdentifiers = "activeIdentifiers";
    public static final String ActiveMediaTypes = "activeMediaTypes";
    public static final String AltDSID = "altDSID";
    public static final String AutomaticDownloadKinds = "automaticDownloadKinds";
    public static final String BiometricsState = "biometricsState";
    public static final String ContinuationKeyToken = "com.apple.gs.ck";
    public static final String Cookies = "cookies";
    public static final String Credits = "accountCredits";
    public static final String DSID = "dsid";
    public static final String DemoAccountRawPassword = "demoAccountRawPassword";
    public static final String DidAgreeToTerms = "didAgreeToTerms";
    public static final String DisableAccountFlagsSync = "disableAccountFlagsSync";
    public static final String DisablePrivacyAcknowledgementSync = "disablePrivacyAcknowledgementSync";
    public static final String FirstName = "firstName";
    public static final String Flags = "accountFlags";
    public static final String FreePasswordPromptSetting = "freeDownloadsPasswordSetting";
    public static final String HeartBeatToken = "com.apple.gs.idms.hb";
    public static final String HomeIdentifier = "homeIdentifier";
    public static final String HomeUserIdentifiers = "homeUserIdentifiers";
    public static final AccountProperties INSTANCE = new AccountProperties();
    public static final String InGoodStanding = "inGoodStanding";
    public static final String IsBundleOwner = "isBundleOwner";
    public static final String IsDemoAccount = "isDemoAccount";
    public static final String IsManagedAppleAccount = "isManagedAppleID";
    public static final String IsPrivateListeningEnabled = "musicPrivateListeningEnabled";
    public static final String IsPrivateListeningEnabledForHomeUsers = "musicPrivateListeningEnabledForHomeUsers";
    public static final String LastAuthenticationCredentialSource = "lastAuthenticateCredentialSource";
    public static final String LastAuthenticationServerResponse = "lastAuthenticationServerResponse";
    public static final String LastLivenessTimestamp = "lastLivenessTimestamp";
    public static final String LastName = "lastName";
    public static final String LastRestrictedRegionSyncTimestamp = "lastRestrictedRegionSyncTimestamp";
    public static final String LocalIdentifiers = "localIdentifiers";
    public static final String MergedPrivacyAcknowledgement = "mergedPrivacyAcknowledgements";
    public static final String PaidPasswordPromptSetting = "paidPurchasesPasswordSetting";
    public static final String PasswordToken = "passwordtoken";
    public static final String PrivacyAcknowledgement = "privacyAcknowledgement";
    public static final String PushRegistrationThrottleMap = "pushRegistrationThrottleMap";
    public static final String RegisterSuccessCriteria = "registerSuccessCriteria";
    public static final String Storefronts = "storefronts";
    public static final String ValidPayment = "validPayment";
    public static final String iCloudFamily = "iCloudFamily";

    private AccountProperties() {
    }
}
