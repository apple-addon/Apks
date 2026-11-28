package com.apple.android.music.common.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ±\u00012\u00020\u0001:\u0002²\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\n2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\n¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010$\u001a\u00020\u0013¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010'\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)J\u001d\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\n2\u0006\u0010*\u001a\u00020\u0013¢\u0006\u0004\b,\u0010&J\u001b\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\n2\u0006\u0010*\u001a\u00020\u0013¢\u0006\u0004\b.\u0010&JI\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010/\u001a\u00020\u00132\b\b\u0002\u00100\u001a\u00020\u000e2\b\b\u0002\u00101\u001a\u00020\u000e2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060\n¢\u0006\u0004\b7\u0010#J\u0015\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080\n¢\u0006\u0004\b9\u0010#J\u001d\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0\n2\u0006\u0010/\u001a\u00020\u0013¢\u0006\u0004\b;\u0010&J\u001b\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\n2\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b?\u0010@J%\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0\n2\u0006\u0010/\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\u0013¢\u0006\u0004\bB\u0010CJ\u001b\u0010G\u001a\b\u0012\u0004\u0012\u00020F0\n2\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bG\u0010HJ\u0015\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0\n¢\u0006\u0004\bJ\u0010#J3\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010M0\n2\u0006\u0010=\u001a\u00020<2\u0014\u0010L\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010K¢\u0006\u0004\bN\u0010OJ\u001d\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Q0\n2\u0006\u0010P\u001a\u00020D¢\u0006\u0004\bR\u0010HJO\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010S\u001a\u00020\u00132\u0006\u0010T\u001a\u00020\u00132\u0006\u0010U\u001a\u00020\u00132\u0006\u0010V\u001a\u00020\u00132\u0006\u0010W\u001a\u00020\u00132\b\u0010X\u001a\u0004\u0018\u00010\u000e2\u0006\u0010Y\u001a\u00020\u000e¢\u0006\u0004\bZ\u0010[J%\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\\0\n2\u0006\u0010S\u001a\u00020\u00132\u0006\u0010T\u001a\u00020\u0013¢\u0006\u0004\b]\u0010CJ\r\u0010^\u001a\u00020\u0010¢\u0006\u0004\b^\u0010_J\u0015\u0010b\u001a\u00020\u00102\u0006\u0010a\u001a\u00020`¢\u0006\u0004\bb\u0010cJ\u0019\u0010f\u001a\u0004\u0018\u00010e2\b\u0010d\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020\u0010H\u0014¢\u0006\u0004\bh\u0010_J\u0017\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\nH\u0002¢\u0006\u0004\bi\u0010#J-\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\n2\b\b\u0002\u0010j\u001a\u00020\u000e2\n\b\u0002\u0010k\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\bl\u0010mJ-\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\n2\b\b\u0002\u0010j\u001a\u00020\u000e2\n\b\u0002\u0010k\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\bn\u0010mJ)\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010o\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\bp\u0010\rJ\u000f\u0010q\u001a\u00020\u0013H\u0002¢\u0006\u0004\bq\u0010rJ\u0010\u0010s\u001a\u00020\u000eH\u0082@¢\u0006\u0004\bs\u0010tJ\u0010\u0010u\u001a\u00020\u000eH\u0082@¢\u0006\u0004\bu\u0010tJ%\u0010w\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010v*\b\u0012\u0004\u0012\u00028\u00000\nH\u0002¢\u0006\u0004\bw\u0010xJ\u0013\u0010z\u001a\u00020\u000e*\u00020yH\u0002¢\u0006\u0004\bz\u0010{J\u0010\u0010|\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b|\u0010tR\u0014\u0010~\u001a\u00020}8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001e\u0010\u0080\u0001\u001a\u00020\u00138\u0006X\u0086D¢\u0006\u000f\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0005\b\u0082\u0001\u0010rR\u001e\u0010\u0083\u0001\u001a\u00020\u00138\u0006X\u0086D¢\u0006\u000f\n\u0006\b\u0083\u0001\u0010\u0081\u0001\u001a\u0005\b\u0084\u0001\u0010rR)\u0010o\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bo\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R*\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R+\u0010\u0091\u0001\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0099\u0001R\"\u0010\u009c\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001e\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001f\u0010£\u0001\u001a\n\u0012\u0005\u0012\u00030¢\u00010¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\"\u0010¥\u0001\u001a\t\u0012\u0005\u0012\u00030¢\u00010\n8\u0006¢\u0006\u000f\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0005\b§\u0001\u0010#R%\u0010©\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001e0¨\u00018\u0006¢\u0006\u0010\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001R\u001d\u0010\u00ad\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010¦\u0001R#\u0010®\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006¢\u0006\u000f\n\u0006\b®\u0001\u0010¦\u0001\u001a\u0005\b¯\u0001\u0010#R#\u0010°\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n8\u0006¢\u0006\u000f\n\u0006\b°\u0001\u0010¦\u0001\u001a\u0005\b°\u0001\u0010#¨\u0006³\u0001"}, d2 = {"Lcom/apple/android/music/common/viewmodel/FamilyViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "dsid", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;", "userAction", "LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;", "getSharedPaymentDetailsWithUserAction", "(JLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;)LQj/g;", "", "forceCheck", "", "checkSubscriptionStatus", "(Z)V", "", "verificationType", "isCVVValidation", "(Ljava/lang/String;)Z", "iTunesAccountPaymentInfo", "cvv", "Lcom/apple/android/music/storeapi/model/responses/icloud/VerifyCVVResponse;", "verifyCVV", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;Ljava/lang/String;)LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "familyMember", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;", "updateFamilyMember", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/LeaveFamilyResponse;", "leaveFamily", "()LQj/g;", "cancelInviteForEmailID", "cancelFamilyInvitation", "(Ljava/lang/String;)LQj/g;", "familyMemberDsid", "removeMemberFromFamily", "(J)LQj/g;", "inviteCode", "Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse;", "acceptInvitation", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;", "declineInvitation", "emailId", "isResend", "isAskToBuy", "membershipStatus", "cvvVerificationToken", "sendInvitation", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse;", "checkEligibilityToOrganizeFamily", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse;", "createFamilyIfEligible", "Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;", "checkIfICloudMember", "Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;", "tosData", "Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse;", "getParentalDisclosure", "(Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;)LQj/g;", "tosVersion", "sendTOS", "(Ljava/lang/String;Ljava/lang/String;)LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;", "account", "Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse;", "checkAppleIDAvailability", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/SecurityQuestionsResponse;", "getChildSecurityQuestions", "", "params", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;", "getCreateChildTermsAndConditions", "(Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;Ljava/util/Map;)LQj/g;", "childAccount", "Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse;", "createChildAccount", "appleId", "password", "appleIdForPurchases", "appleIdForPurchasesPassword", "verificationToken", "hasAskToBuyEnabled", "mandateAskToBuy", "addMemberToFamily", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse;", "validateAppleId", "refreshFamilyMemberDetails", "()V", "", "throwable", "handleCommonError", "(Ljava/lang/Throwable;)V", "body", "LY8/a;", "parseErrorFromBody", "(Ljava/lang/String;)LY8/a;", "onCleared", "getICloudLoginToken", "isSignInComplete", "passwordString", "loginToICloud", "(ZLjava/lang/String;)LQj/g;", "loginToICloudUnreported", "organizerDsid", "fetchSharedPaymentDetails", "getOrganizerStoreFront", "()Ljava/lang/String;", "awaitICloudReauth", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performICloudReauth", "T", "retryOnICloudUnauthorized", "(LQj/g;)LQj/g;", "Ltb/g;", "isRejectedICloudToken", "(Ltb/g;)Z", "cleanupOnAccountChange", "Lgk/c;", "json", "Lgk/c;", "BAG_VALUE_FAMILY_SETUP_LEARN_MORE", "Ljava/lang/String;", "getBAG_VALUE_FAMILY_SETUP_LEARN_MORE", "BAG_VALUE_CHILDTRANSFER_LEARN_MORE", "getBAG_VALUE_CHILDTRANSFER_LEARN_MORE", "Ljava/lang/Long;", "getOrganizerDsid", "()Ljava/lang/Long;", "setOrganizerDsid", "(Ljava/lang/Long;)V", "", "maximumChildAge", "I", "getMaximumChildAge", "()I", "setMaximumChildAge", "(I)V", "childAccountToCreate", "Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;", "getChildAccountToCreate", "()Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;", "setChildAccountToCreate", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)V", "LZj/a;", "icloudLoginMutex", "LZj/a;", "icloudReAuthMutex", "LNj/N;", "icloudReAuthDeferred", "LNj/N;", "LQj/i0;", "_refreshFamilyMemberDetailsFlow", "LQj/i0;", "LPj/h;", "Lcom/apple/android/music/common/viewmodel/a;", "_icloudUIError", "LPj/h;", "icloudUIError", "LQj/g;", "getIcloudUIError", "LQj/x0;", "familyMemberDetailsFlow", "LQj/x0;", "getFamilyMemberDetailsFlow", "()LQj/x0;", "organizerDsidFlow", "sharedPaymentDetailsFlow", "getSharedPaymentDetailsFlow", "isRestrictedAccountFlow", "Companion", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FamilyViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.common.viewmodel.FamilyViewModel.C3498b Companion = null;
    public static final java.lang.String ICLOUD_VERIFICATIONTYPE_PUSH = "Push";
    public static final java.lang.String ICLOUD_VERIFICATIONTYPE_SKIP = "SKIP";
    public static final java.lang.String ICLOUD_VERIFICATIONTYPE_SMS = "SMS";
    private static final java.lang.String TAG = "FamilyViewModel";
    private final java.lang.String BAG_VALUE_CHILDTRANSFER_LEARN_MORE;
    private final java.lang.String BAG_VALUE_FAMILY_SETUP_LEARN_MORE;
    private final Pj.h<com.apple.android.music.common.viewmodel.a> _icloudUIError;
    private final Qj.i0<kotlin.Unit> _refreshFamilyMemberDetailsFlow;
    private com.apple.android.music.storeapi.model.responses.icloud.ChildAccount childAccountToCreate;
    private final Qj.x0<com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> familyMemberDetailsFlow;
    private final Zj.a icloudLoginMutex;
    private Nj.N<java.lang.Boolean> icloudReAuthDeferred;
    private final Zj.a icloudReAuthMutex;
    private final Qj.InterfaceC1832g<com.apple.android.music.common.viewmodel.a> icloudUIError;
    private final Qj.InterfaceC1832g<java.lang.Boolean> isRestrictedAccountFlow;
    private final gk.AbstractC5005c json;
    private int maximumChildAge;
    private java.lang.Long organizerDsid;
    private final Qj.InterfaceC1832g<java.lang.Long> organizerDsidFlow;
    private final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse> sharedPaymentDetailsFlow;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createChildAccount$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class A extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f41792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41793b;

        public A(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.A> r2) {
                r0 = this;
                r0.f41793b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$A r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$A
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f41793b
                r1.<init>(r0, r3)
                r1.f41792a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f41792a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f41793b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$validateAppleId$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class A0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41794a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f41795b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41796c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41797d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41798e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41799f;

        public A0(com.apple.android.music.common.viewmodel.FamilyViewModel r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f41797d = r2
                r0.f41798e = r3
                r0.f41799f = r1
                r1 = 3
                r0.<init>(r1, r4)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse> r4, java.lang.String r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                r3 = this;
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                com.apple.android.music.common.viewmodel.FamilyViewModel$A0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$A0
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r3.f41799f
                java.lang.String r2 = r3.f41797d
                java.lang.String r3 = r3.f41798e
                r0.<init>(r1, r2, r3, r6)
                r0.f41795b = r4
                r0.f41796c = r5
                kotlin.Unit r3 = kotlin.Unit.f62964a
                java.lang.Object r3 = r0.invokeSuspend(r3)
                return r3
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f41794a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r10)
                goto L39
            Ld:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L15:
                p020ai.r.b(r10)
                Qj.h r10 = r9.f41795b
                java.lang.Object r1 = r9.f41796c
                r4 = r1
                java.lang.String r4 = (java.lang.String) r4
                com.apple.android.music.common.viewmodel.FamilyViewModel$B0 r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$B0
                com.apple.android.music.common.viewmodel.FamilyViewModel r7 = r9.f41799f
                java.lang.String r5 = r9.f41797d
                java.lang.String r6 = r9.f41798e
                r8 = 0
                r3.<init>(r4, r5, r6, r7, r8)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r9.f41794a = r2
                java.lang.Object r9 = com.apple.android.music.library3.Q0.q(r10, r1, r9)
                if (r9 != r0) goto L39
                return r0
            L39:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createFamilyIfEligible$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class B extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f41801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41802c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41803d;

        public B(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f41803d = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse> r2, java.lang.String r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.common.viewmodel.FamilyViewModel$B r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$B
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f41803d
                r0.<init>(r1, r4)
                r0.f41801b = r2
                r0.f41802c = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f41800a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L34
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                Qj.h r7 = r6.f41801b
                java.lang.Object r1 = r6.f41802c
                java.lang.String r1 = (java.lang.String) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel$C r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$C
                com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r6.f41803d
                r5 = 0
                r3.<init>(r4, r1, r5)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r6.f41800a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.q(r7, r1, r6)
                if (r6 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$validateAppleId$1$1", f = "FamilyViewModel.kt", l = {879, 879, 884}, m = "invokeSuspend")
    public static final class B0 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.InterfaceC1833h f41804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41805b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41806c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41807d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41808e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41809f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41810g;

        public B0(java.lang.String r1, java.lang.String r2, java.lang.String r3, com.apple.android.music.common.viewmodel.FamilyViewModel r4, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.B0> r5) {
                r0 = this;
                r0.f41807d = r1
                r0.f41808e = r2
                r0.f41809f = r3
                r0.f41810g = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$B0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$B0
                java.lang.String r3 = r6.f41809f
                com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r6.f41810g
                java.lang.String r1 = r6.f41807d
                java.lang.String r2 = r6.f41808e
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.f41806c = r7
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$B0 r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.B0) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f41805b
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2b
                if (r1 == r4) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                goto L1d
            L11:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L19:
                java.lang.Object r7 = r7.f41806c
                Qj.h r7 = (Qj.InterfaceC1833h) r7
            L1d:
                p020ai.r.b(r8)
                goto L71
            L21:
                Qj.h r1 = r7.f41804a
                java.lang.Object r2 = r7.f41806c
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r8)
                goto L4b
            L2b:
                p020ai.r.b(r8)
                java.lang.Object r8 = r7.f41806c
                r1 = r8
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.String r8 = r7.f41807d
                if (r8 == 0) goto L58
                Fb.v r2 = Fb.v.f4339a
                r7.f41806c = r1
                r7.f41804a = r1
                r7.f41805b = r4
                java.lang.String r4 = r7.f41808e
                java.lang.String r6 = r7.f41809f
                java.lang.Object r8 = r2.u(r8, r4, r6, r7)
                if (r8 != r0) goto L4a
                goto L70
            L4a:
                r2 = r1
            L4b:
                r7.f41806c = r2
                r7.f41804a = r5
                r7.f41805b = r3
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto L71
                goto L70
            L58:
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel r8 = r7.f41810g
                Pj.h r8 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r8)
                com.apple.android.music.common.viewmodel.a$c r1 = new com.apple.android.music.common.viewmodel.a$c
                r1.<init>()
                r7.f41806c = r5
                r7.f41805b = r2
                java.lang.Object r7 = r8.I(r1, r7)
                if (r7 != r0) goto L71
            L70:
                return r0
            L71:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createFamilyIfEligible$1$1", f = "FamilyViewModel.kt", l = {632, 631, 636}, m = "invokeSuspend")
    public static final class C extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.InterfaceC1833h f41811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41814d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41815e;

        public C(com.apple.android.music.common.viewmodel.FamilyViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f41814d = r2
                r0.f41815e = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$C r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$C
                java.lang.String r1 = r2.f41814d
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r2.f41815e
                r0.<init>(r2, r1, r4)
                r0.f41813c = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$C r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.C) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f41812b
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2b
                if (r1 == r4) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                goto L1d
            L11:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L19:
                java.lang.Object r6 = r6.f41813c
                Qj.h r6 = (Qj.InterfaceC1833h) r6
            L1d:
                p020ai.r.b(r7)
                goto L6d
            L21:
                Qj.h r1 = r6.f41811a
                java.lang.Object r2 = r6.f41813c
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r7)
                goto L47
            L2b:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f41813c
                r1 = r7
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.String r7 = r6.f41814d
                if (r7 == 0) goto L54
                Fb.v r2 = Fb.v.f4339a
                r6.f41813c = r1
                r6.f41811a = r1
                r6.f41812b = r4
                java.lang.Object r7 = r2.h(r7, r6)
                if (r7 != r0) goto L46
                goto L6c
            L46:
                r2 = r1
            L47:
                r6.f41813c = r2
                r6.f41811a = r5
                r6.f41812b = r3
                java.lang.Object r6 = r1.emit(r7, r6)
                if (r6 != r0) goto L6d
                goto L6c
            L54:
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel r7 = r6.f41815e
                Pj.h r7 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r7)
                com.apple.android.music.common.viewmodel.a$c r1 = new com.apple.android.music.common.viewmodel.a$c
                r1.<init>()
                r6.f41813c = r5
                r6.f41812b = r2
                java.lang.Object r6 = r7.I(r1, r6)
                if (r6 != r0) goto L6d
            L6c:
                return r0
            L6d:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$validateAppleId$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class C0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f41816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41817b;

        public C0(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.C0> r2) {
                r0 = this;
                r0.f41817b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$C0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$C0
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f41817b
                r1.<init>(r0, r3)
                r1.f41816a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f41816a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f41817b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createFamilyIfEligible$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class D extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f41818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41819b;

        public D(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.D> r2) {
                r0 = this;
                r0.f41819b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$D r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$D
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f41819b
                r1.<init>(r0, r3)
                r1.f41818a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f41818a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f41819b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$verifyCVV$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class D0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f41821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41822c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse f41823d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41824e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41825f;

        public D0(kotlin.coroutines.Continuation r1, com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r2, java.lang.String r3, com.apple.android.music.common.viewmodel.FamilyViewModel r4) {
                r0 = this;
                r0.f41823d = r2
                r0.f41824e = r3
                r0.f41825f = r4
                r2 = 3
                r0.<init>(r2, r1)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse> r4, java.lang.String r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                r3 = this;
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                com.apple.android.music.common.viewmodel.FamilyViewModel$D0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$D0
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r3.f41825f
                com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r2 = r3.f41823d
                java.lang.String r3 = r3.f41824e
                r0.<init>(r6, r2, r3, r1)
                r0.f41821b = r4
                r0.f41822c = r5
                kotlin.Unit r3 = kotlin.Unit.f62964a
                java.lang.Object r3 = r0.invokeSuspend(r3)
                return r3
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f41820a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r10)
                goto L39
            Ld:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L15:
                p020ai.r.b(r10)
                Qj.h r10 = r9.f41821b
                java.lang.Object r1 = r9.f41822c
                r4 = r1
                java.lang.String r4 = (java.lang.String) r4
                com.apple.android.music.common.viewmodel.FamilyViewModel$E0 r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$E0
                com.apple.android.music.common.viewmodel.FamilyViewModel r7 = r9.f41825f
                com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r5 = r9.f41823d
                java.lang.String r6 = r9.f41824e
                r8 = 0
                r3.<init>(r4, r5, r6, r7, r8)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r9.f41820a = r2
                java.lang.Object r9 = com.apple.android.music.library3.Q0.q(r10, r1, r9)
                if (r9 != r0) goto L39
                return r0
            L39:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$declineInvitation$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class E extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f41827b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41828c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41829d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41830e;

        public E(com.apple.android.music.common.viewmodel.FamilyViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f41829d = r2
                r0.f41830e = r1
                r1 = 3
                r0.<init>(r1, r3)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse> r3, java.lang.String r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
                r2 = this;
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                com.apple.android.music.common.viewmodel.FamilyViewModel$E r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$E
                java.lang.String r1 = r2.f41829d
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r2.f41830e
                r0.<init>(r2, r1, r5)
                r0.f41827b = r3
                r0.f41828c = r4
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r2 = r0.invokeSuspend(r2)
                return r2
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f41826a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L36
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                Qj.h r8 = r7.f41827b
                java.lang.Object r1 = r7.f41828c
                java.lang.String r1 = (java.lang.String) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel$F r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$F
                com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r7.f41830e
                java.lang.String r5 = r7.f41829d
                r6 = 0
                r3.<init>(r4, r1, r5, r6)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r7.f41826a = r2
                java.lang.Object r7 = com.apple.android.music.library3.Q0.q(r8, r1, r7)
                if (r7 != r0) goto L36
                return r0
            L36:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$verifyCVV$1$1", f = "FamilyViewModel.kt", l = {384, 384, 395}, m = "invokeSuspend")
    public static final class E0 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.InterfaceC1833h f41831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41833c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41834d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse f41835e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41836f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41837g;

        public E0(java.lang.String r1, com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r2, java.lang.String r3, com.apple.android.music.common.viewmodel.FamilyViewModel r4, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.E0> r5) {
                r0 = this;
                r0.f41834d = r1
                r0.f41835e = r2
                r0.f41836f = r3
                r0.f41837g = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$E0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$E0
                java.lang.String r3 = r6.f41836f
                com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r6.f41837g
                java.lang.String r1 = r6.f41834d
                com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r2 = r6.f41835e
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.f41833c = r7
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$E0 r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.E0) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r14.f41832b
                r1 = 3
                r11 = 2
                r2 = 1
                r12 = 0
                if (r0 == 0) goto L2e
                if (r0 == r2) goto L22
                if (r0 == r11) goto L19
                if (r0 != r1) goto L11
                goto L1d
            L11:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L19:
                java.lang.Object r0 = r14.f41833c
                Qj.h r0 = (Qj.InterfaceC1833h) r0
            L1d:
                p020ai.r.b(r15)
                goto L93
            L22:
                Qj.h r0 = r14.f41831a
                java.lang.Object r1 = r14.f41833c
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r15)
                r13 = r0
                r0 = r15
                goto L6d
            L2e:
                p020ai.r.b(r15)
                java.lang.Object r0 = r14.f41833c
                r13 = r0
                Qj.h r13 = (Qj.InterfaceC1833h) r13
                r0 = r1
                java.lang.String r1 = r14.f41834d
                if (r1 == 0) goto L7a
                Fb.v r0 = Fb.v.f4339a
                com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r3 = r14.f41835e
                java.lang.String r4 = r3.getCreditCardId()
                r5 = r3
                java.lang.String r3 = r5.getCreditCardLastFourDigits()
                r6 = r5
                java.lang.String r5 = r6.getBillingType()
                r7 = r6
                java.lang.String r6 = r7.getVerificationType()
                r8 = r7
                java.lang.String r7 = r8.getSmsSessionID()
                java.lang.String r8 = r8.getLiteSMSSessionID()
                r14.f41833c = r13
                r14.f41831a = r13
                r14.f41832b = r2
                r2 = r4
                java.lang.String r4 = r14.f41836f
                r9 = r14
                java.lang.Object r0 = r0.v(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                if (r0 != r10) goto L6c
                goto L92
            L6c:
                r1 = r13
            L6d:
                r14.f41833c = r1
                r14.f41831a = r12
                r14.f41832b = r11
                java.lang.Object r0 = r13.emit(r0, r14)
                if (r0 != r10) goto L93
                goto L92
            L7a:
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r14.f41837g
                Pj.h r1 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r1)
                com.apple.android.music.common.viewmodel.a$c r2 = new com.apple.android.music.common.viewmodel.a$c
                r2.<init>()
                r14.f41833c = r12
                r14.f41832b = r0
                java.lang.Object r0 = r1.I(r2, r14)
                if (r0 != r10) goto L93
            L92:
                return r10
            L93:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$declineInvitation$1$1", f = "FamilyViewModel.kt", l = {542, 542, 546}, m = "invokeSuspend")
    public static final class F extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.InterfaceC1833h f41838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41839b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41840c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41841d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41842e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41843f;

        public F(com.apple.android.music.common.viewmodel.FamilyViewModel r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f41841d = r2
                r0.f41842e = r3
                r0.f41843f = r1
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$F r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$F
                java.lang.String r1 = r3.f41842e
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r3.f41843f
                java.lang.String r3 = r3.f41841d
                r0.<init>(r2, r3, r1, r5)
                r0.f41840c = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$F r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.F) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f41839b
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2b
                if (r1 == r4) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                goto L1d
            L11:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L19:
                java.lang.Object r6 = r6.f41840c
                Qj.h r6 = (Qj.InterfaceC1833h) r6
            L1d:
                p020ai.r.b(r7)
                goto L6f
            L21:
                Qj.h r1 = r6.f41838a
                java.lang.Object r2 = r6.f41840c
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r7)
                goto L49
            L2b:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f41840c
                r1 = r7
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.String r7 = r6.f41841d
                if (r7 == 0) goto L56
                Fb.v r2 = Fb.v.f4339a
                r6.f41840c = r1
                r6.f41838a = r1
                r6.f41839b = r4
                java.lang.String r4 = r6.f41842e
                java.lang.Object r7 = r2.i(r7, r4, r6)
                if (r7 != r0) goto L48
                goto L6e
            L48:
                r2 = r1
            L49:
                r6.f41840c = r2
                r6.f41838a = r5
                r6.f41839b = r3
                java.lang.Object r6 = r1.emit(r7, r6)
                if (r6 != r0) goto L6f
                goto L6e
            L56:
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel r7 = r6.f41843f
                Pj.h r7 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r7)
                com.apple.android.music.common.viewmodel.a$c r1 = new com.apple.android.music.common.viewmodel.a$c
                r1.<init>()
                r6.f41840c = r5
                r6.f41839b = r2
                java.lang.Object r6 = r7.I(r1, r6)
                if (r6 != r0) goto L6f
            L6e:
                return r0
            L6f:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$verifyCVV$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class F0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f41844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41845b;

        public F0(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.F0> r2) {
                r0 = this;
                r0.f41845b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$F0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$F0
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f41845b
                r1.<init>(r0, r3)
                r1.f41844a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f41844a
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                java.util.Objects.toString(r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f41845b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$declineInvitation$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class G extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f41846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41847b;

        public G(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.G> r2) {
                r0 = this;
                r0.f41847b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$G r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$G
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f41847b
                r1.<init>(r0, r3)
                r1.f41846a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f41846a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f41847b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$familyMemberDetailsFlow$1$1$1", f = "FamilyViewModel.kt", l = {211, 214, 211}, m = "invokeSuspend")
    public static final class H extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.InterfaceC1833h f41848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41850c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41851d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41852e;

        public H(com.apple.android.music.common.viewmodel.FamilyViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f41851d = r2
                r0.f41852e = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$H r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$H
                java.lang.String r1 = r2.f41851d
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r2.f41852e
                r0.<init>(r2, r1, r4)
                r0.f41850c = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$H r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.H) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f41849b
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2e
                if (r1 == r4) goto L24
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                p020ai.r.b(r8)
                goto L79
            L14:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1c:
                java.lang.Object r1 = r7.f41850c
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r8)
                goto L6b
            L24:
                Qj.h r1 = r7.f41848a
                java.lang.Object r4 = r7.f41850c
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                p020ai.r.b(r8)
                goto L4c
            L2e:
                p020ai.r.b(r8)
                java.lang.Object r8 = r7.f41850c
                r1 = r8
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                java.lang.String r8 = r7.f41851d
                if (r8 == 0) goto L50
                Fb.v r6 = Fb.v.f4339a
                r7.f41850c = r1
                r7.f41848a = r1
                r7.f41849b = r4
                java.lang.Object r8 = r6.l(r8, r7)
                if (r8 != r0) goto L4c
                goto L78
            L4c:
                com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r8 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse) r8
                if (r8 != 0) goto L6c
            L50:
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel r8 = r7.f41852e
                Pj.h r8 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r8)
                com.apple.android.music.common.viewmodel.a$c r4 = new com.apple.android.music.common.viewmodel.a$c
                r4.<init>()
                r7.f41850c = r1
                r7.f41848a = r5
                r7.f41849b = r3
                java.lang.Object r8 = r8.I(r4, r7)
                if (r8 != r0) goto L6b
                goto L78
            L6b:
                r8 = r5
            L6c:
                r7.f41850c = r5
                r7.f41848a = r5
                r7.f41849b = r2
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto L79
            L78:
                return r0
            L79:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$familyMemberDetailsFlow$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class I extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f41853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41854b;

        public I(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.I> r2) {
                r0 = this;
                r0.f41854b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$I r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$I
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f41854b
                r1.<init>(r0, r3)
                r1.f41853a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f41853a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f41854b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$familyMemberDetailsFlow$lambda$3$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class J extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f41856b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41857c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41858d;

        public J(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f41858d = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r2, java.lang.String r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.common.viewmodel.FamilyViewModel$J r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$J
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f41858d
                r0.<init>(r1, r4)
                r0.f41856b = r2
                r0.f41857c = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f41855a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L37
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                Qj.h r7 = r6.f41856b
                java.lang.Object r1 = r6.f41857c
                java.lang.String r1 = (java.lang.String) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel$H r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$H
                com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r6.f41858d
                r5 = 0
                r3.<init>(r4, r1, r5)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r6.f41855a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.q(r7, r1, r6)
                if (r6 != r0) goto L37
                return r0
            L37:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$fetchSharedPaymentDetails$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class K extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse>, java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f41860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41861c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41862d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f41863e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction f41864f;

        public K(long r1, com.apple.android.music.common.viewmodel.FamilyViewModel r3, com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r4, kotlin.coroutines.Continuation r5) {
                r0 = this;
                r0.f41862d = r3
                r0.f41863e = r1
                r0.f41864f = r4
                r1 = 3
                r0.<init>(r1, r5)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse> r7, java.lang.Boolean r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
                r6 = this;
                Qj.h r7 = (Qj.InterfaceC1833h) r7
                r5 = r9
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                com.apple.android.music.common.viewmodel.FamilyViewModel$K r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$K
                com.apple.android.music.common.viewmodel.FamilyViewModel r3 = r6.f41862d
                long r1 = r6.f41863e
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r4 = r6.f41864f
                r0.<init>(r1, r3, r4, r5)
                r0.f41860b = r7
                r0.f41861c = r8
                kotlin.Unit r6 = kotlin.Unit.f62964a
                java.lang.Object r6 = r0.invokeSuspend(r6)
                return r6
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f41859a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r11)
                goto L54
            Ld:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L15:
                p020ai.r.b(r11)
                Qj.h r11 = r10.f41860b
                java.lang.Object r1 = r10.f41861c
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                java.lang.Boolean r3 = java.lang.Boolean.TRUE
                boolean r3 = kotlin.jvm.internal.l.c(r1, r3)
                if (r3 != 0) goto L3e
                if (r1 != 0) goto L29
                goto L3e
            L29:
                com.apple.android.music.common.viewmodel.FamilyViewModel r7 = r10.f41862d
                Qj.g r1 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$getICloudLoginToken(r7)
                com.apple.android.music.common.viewmodel.FamilyViewModel$O r4 = new com.apple.android.music.common.viewmodel.FamilyViewModel$O
                r9 = 0
                long r5 = r10.f41863e
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r8 = r10.f41864f
                r4.<init>(r5, r7, r8, r9)
                Rj.k r1 = com.apple.android.music.library3.Q0.H(r1, r4)
                goto L4b
            L3e:
                com.apple.android.music.common.viewmodel.FamilyViewModel$L r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$L
                r3 = 2
                r4 = 0
                r1.<init>(r3, r4)
                Qj.m0 r3 = new Qj.m0
                r3.<init>(r1)
                r1 = r3
            L4b:
                r10.f41859a = r2
                java.lang.Object r10 = com.apple.android.music.library3.Q0.q(r11, r1, r10)
                if (r10 != r0) goto L54
                return r0
            L54:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$fetchSharedPaymentDetails$1$1", f = "FamilyViewModel.kt", l = {283}, m = "invokeSuspend")
    public static final class L extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41866b;

        public L() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$L r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$L
                r0 = 2
                r1.<init>(r0, r3)
                r1.f41866b = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$L r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.L) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f41865a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L26
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.f41866b
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                r3.f41865a = r2
                r1 = 0
                java.lang.Object r3 = r4.emit(r1, r3)
                if (r3 != r0) goto L26
                return r0
            L26:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$fetchSharedPaymentDetails$1$2$1", f = "FamilyViewModel.kt", l = {289, 295, 288}, m = "invokeSuspend")
    public static final class M extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.InterfaceC1833h f41867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41869c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41870d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f41871e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction f41872f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41873g;

        public M(java.lang.String r1, long r2, com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r4, com.apple.android.music.common.viewmodel.FamilyViewModel r5, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.M> r6) {
                r0 = this;
                r0.f41870d = r1
                r0.f41871e = r2
                r0.f41872f = r4
                r0.f41873g = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$M r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$M
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r4 = r7.f41872f
                com.apple.android.music.common.viewmodel.FamilyViewModel r5 = r7.f41873g
                java.lang.String r1 = r7.f41870d
                long r2 = r7.f41871e
                r6 = r9
                r0.<init>(r1, r2, r4, r5, r6)
                r0.f41869c = r8
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$M r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.M) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.f41868b
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L31
                if (r1 == r4) goto L26
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                p020ai.r.b(r14)
                goto L92
            L15:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L1d:
                java.lang.Object r1 = r13.f41869c
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r14)
                r12 = r13
                goto L84
            L26:
                Qj.h r1 = r13.f41867a
                java.lang.Object r4 = r13.f41869c
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                p020ai.r.b(r14)
                r12 = r13
                goto L63
            L31:
                p020ai.r.b(r14)
                java.lang.Object r14 = r13.f41869c
                r1 = r14
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.String r7 = r13.f41870d
                if (r7 == 0) goto L68
                Fb.v r6 = Fb.v.f4339a
                Qb.a r14 = Qb.a.f15781a
                r14.getClass()
                boolean r10 = Qb.a.j()
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r14 = r13.f41872f
                if (r14 == 0) goto L52
                java.lang.String r14 = r14.name()
                r11 = r14
                goto L53
            L52:
                r11 = r5
            L53:
                r13.f41869c = r1
                r13.f41867a = r1
                r13.f41868b = r4
                long r8 = r13.f41871e
                r12 = r13
                java.lang.Object r14 = r6.n(r7, r8, r10, r11, r12)
                if (r14 != r0) goto L63
                goto L91
            L63:
                com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r14 = (com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse) r14
                if (r14 != 0) goto L85
                goto L69
            L68:
                r12 = r13
            L69:
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel r13 = r12.f41873g
                Pj.h r13 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r13)
                com.apple.android.music.common.viewmodel.a$c r14 = new com.apple.android.music.common.viewmodel.a$c
                r14.<init>()
                r12.f41869c = r1
                r12.f41867a = r5
                r12.f41868b = r3
                java.lang.Object r13 = r13.I(r14, r12)
                if (r13 != r0) goto L84
                goto L91
            L84:
                r14 = r5
            L85:
                r12.f41869c = r5
                r12.f41867a = r5
                r12.f41868b = r2
                java.lang.Object r13 = r1.emit(r14, r12)
                if (r13 != r0) goto L92
            L91:
                return r0
            L92:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$fetchSharedPaymentDetails$2", f = "FamilyViewModel.kt", l = {309}, m = "invokeSuspend")
    public static final class N extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f41875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41876c;

        public N(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.N> r2) {
                r0 = this;
                r0.f41876c = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$N r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$N
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f41876c
                r1.<init>(r0, r3)
                r1.f41875b = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f41874a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L42
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                java.lang.Throwable r7 = r6.f41875b
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r6.f41876c
                Pj.h r3 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r1)
                boolean r4 = r7 instanceof p400tb.g
                r5 = 0
                if (r4 == 0) goto L2b
                tb.g r7 = (p400tb.g) r7
                goto L2c
            L2b:
                r7 = r5
            L2c:
                if (r7 == 0) goto L34
                java.lang.String r7 = r7.f76214c
                Y8.a r5 = r1.parseErrorFromBody(r7)
            L34:
                com.apple.android.music.common.viewmodel.a$f r7 = new com.apple.android.music.common.viewmodel.a$f
                r7.<init>(r5)
                r6.f41874a = r2
                java.lang.Object r6 = r3.I(r7, r6)
                if (r6 != r0) goto L42
                return r0
            L42:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$fetchSharedPaymentDetails$lambda$6$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class O extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f41878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41879c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f41880d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction f41881e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41882f;

        public O(long r1, com.apple.android.music.common.viewmodel.FamilyViewModel r3, com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r4, kotlin.coroutines.Continuation r5) {
                r0 = this;
                r0.f41880d = r1
                r0.f41881e = r4
                r0.f41882f = r3
                r1 = 3
                r0.<init>(r1, r5)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse> r7, java.lang.String r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
                r6 = this;
                Qj.h r7 = (Qj.InterfaceC1833h) r7
                r5 = r9
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                com.apple.android.music.common.viewmodel.FamilyViewModel$O r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$O
                com.apple.android.music.common.viewmodel.FamilyViewModel r3 = r6.f41882f
                long r1 = r6.f41880d
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r4 = r6.f41881e
                r0.<init>(r1, r3, r4, r5)
                r0.f41878b = r7
                r0.f41879c = r8
                kotlin.Unit r6 = kotlin.Unit.f62964a
                java.lang.Object r6 = r0.invokeSuspend(r6)
                return r6
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f41877a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r11)
                goto L3c
            Ld:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L15:
                p020ai.r.b(r11)
                Qj.h r11 = r10.f41878b
                java.lang.Object r1 = r10.f41879c
                r4 = r1
                java.lang.String r4 = (java.lang.String) r4
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel$M r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$M
                com.apple.android.music.common.viewmodel.FamilyViewModel r8 = r10.f41882f
                long r5 = r10.f41880d
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r7 = r10.f41881e
                r9 = 0
                r3.<init>(r4, r5, r7, r8, r9)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r10.f41877a = r2
                java.lang.Object r10 = com.apple.android.music.library3.Q0.q(r11, r1, r10)
                if (r10 != r0) goto L3c
                return r0
            L3c:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getChildSecurityQuestions$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class P extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f41884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41885c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41886d;

        public P(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f41886d = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse> r2, java.lang.String r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.common.viewmodel.FamilyViewModel$P r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$P
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f41886d
                r0.<init>(r1, r4)
                r0.f41884b = r2
                r0.f41885c = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f41883a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L34
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                Qj.h r7 = r6.f41884b
                java.lang.Object r1 = r6.f41885c
                java.lang.String r1 = (java.lang.String) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel$Q r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$Q
                com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r6.f41886d
                r5 = 0
                r3.<init>(r4, r1, r5)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r6.f41883a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.q(r7, r1, r6)
                if (r6 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getChildSecurityQuestions$1$1", f = "FamilyViewModel.kt", l = {746, 746, 749}, m = "invokeSuspend")
    public static final class Q extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.InterfaceC1833h f41887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41889c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41890d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41891e;

        public Q(com.apple.android.music.common.viewmodel.FamilyViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f41890d = r2
                r0.f41891e = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$Q r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$Q
                java.lang.String r1 = r2.f41890d
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r2.f41891e
                r0.<init>(r2, r1, r4)
                r0.f41889c = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$Q r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.Q) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f41888b
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2b
                if (r1 == r4) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                goto L1d
            L11:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L19:
                java.lang.Object r6 = r6.f41889c
                Qj.h r6 = (Qj.InterfaceC1833h) r6
            L1d:
                p020ai.r.b(r7)
                goto L6d
            L21:
                Qj.h r1 = r6.f41887a
                java.lang.Object r2 = r6.f41889c
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r7)
                goto L47
            L2b:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f41889c
                r1 = r7
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.String r7 = r6.f41890d
                if (r7 == 0) goto L54
                Fb.v r2 = Fb.v.f4339a
                r6.f41889c = r1
                r6.f41887a = r1
                r6.f41888b = r4
                java.lang.Object r7 = r2.j(r7, r6)
                if (r7 != r0) goto L46
                goto L6c
            L46:
                r2 = r1
            L47:
                r6.f41889c = r2
                r6.f41887a = r5
                r6.f41888b = r3
                java.lang.Object r6 = r1.emit(r7, r6)
                if (r6 != r0) goto L6d
                goto L6c
            L54:
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel r7 = r6.f41891e
                Pj.h r7 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r7)
                com.apple.android.music.common.viewmodel.a$c r1 = new com.apple.android.music.common.viewmodel.a$c
                r1.<init>()
                r6.f41889c = r5
                r6.f41888b = r2
                java.lang.Object r6 = r7.I(r1, r6)
                if (r6 != r0) goto L6d
            L6c:
                return r0
            L6d:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getChildSecurityQuestions$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class R extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f41892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41893b;

        public R(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.R> r2) {
                r0 = this;
                r0.f41893b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$R r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$R
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f41893b
                r1.<init>(r0, r3)
                r1.f41892a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f41892a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f41893b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getCreateChildTermsAndConditions$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class S extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f41895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41896c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41897d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest f41898e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.util.Map f41899f;

        public S(kotlin.coroutines.Continuation r1, com.apple.android.music.common.viewmodel.FamilyViewModel r2, com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest r3, java.util.Map r4) {
                r0 = this;
                r0.f41897d = r2
                r0.f41898e = r3
                r0.f41899f = r4
                r2 = 3
                r0.<init>(r2, r1)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse> r4, java.lang.String r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                r3 = this;
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                com.apple.android.music.common.viewmodel.FamilyViewModel$S r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$S
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r3.f41897d
                com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest r2 = r3.f41898e
                java.util.Map r3 = r3.f41899f
                r0.<init>(r6, r1, r2, r3)
                r0.f41895b = r4
                r0.f41896c = r5
                kotlin.Unit r3 = kotlin.Unit.f62964a
                java.lang.Object r3 = r0.invokeSuspend(r3)
                return r3
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f41894a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r10)
                goto L39
            Ld:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L15:
                p020ai.r.b(r10)
                Qj.h r10 = r9.f41895b
                java.lang.Object r1 = r9.f41896c
                r4 = r1
                java.lang.String r4 = (java.lang.String) r4
                com.apple.android.music.common.viewmodel.FamilyViewModel$T r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$T
                com.apple.android.music.common.viewmodel.FamilyViewModel r5 = r9.f41897d
                com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest r6 = r9.f41898e
                java.util.Map r7 = r9.f41899f
                r8 = 0
                r3.<init>(r4, r5, r6, r7, r8)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r9.f41894a = r2
                java.lang.Object r9 = com.apple.android.music.library3.Q0.q(r10, r1, r9)
                if (r9 != r0) goto L39
                return r0
            L39:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getCreateChildTermsAndConditions$1$1", f = "FamilyViewModel.kt", l = {781, 780, 787}, m = "invokeSuspend")
    public static final class T extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.InterfaceC1833h f41900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41901b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41902c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41903d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41904e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest f41905f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> f41906g;

        public T(java.lang.String r1, com.apple.android.music.common.viewmodel.FamilyViewModel r2, com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest r3, java.util.Map<java.lang.String, java.lang.String> r4, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.T> r5) {
                r0 = this;
                r0.f41903d = r1
                r0.f41904e = r2
                r0.f41905f = r3
                r0.f41906g = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$T r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$T
                com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest r3 = r6.f41905f
                java.util.Map<java.lang.String, java.lang.String> r4 = r6.f41906g
                java.lang.String r1 = r6.f41903d
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r6.f41904e
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.f41902c = r7
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$T r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.T) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f41901b
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2c
                if (r1 == r4) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                goto L1d
            L11:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L19:
                java.lang.Object r12 = r12.f41902c
                Qj.h r12 = (Qj.InterfaceC1833h) r12
            L1d:
                p020ai.r.b(r13)
                goto L89
            L21:
                Qj.h r1 = r12.f41900a
                java.lang.Object r2 = r12.f41902c
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r13)
                r11 = r12
                goto L64
            L2c:
                p020ai.r.b(r13)
                java.lang.Object r13 = r12.f41902c
                r1 = r13
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel r13 = r12.f41904e
                java.lang.String r7 = r12.f41903d
                if (r7 == 0) goto L71
                Fb.v r6 = Fb.v.f4339a
                gk.c r2 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$getJson$p(r13)
                r2.getClass()
                com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest$Companion r8 = com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest.Companion
                bk.c r8 = r8.serializer()
                com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest r9 = r12.f41905f
                java.lang.String r9 = r2.d(r8, r9)
                java.lang.String r8 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$getOrganizerStoreFront(r13)
                r12.f41902c = r1
                r12.f41900a = r1
                r12.f41901b = r4
                java.util.Map<java.lang.String, java.lang.String> r10 = r12.f41906g
                r11 = r12
                java.lang.Object r13 = r6.k(r7, r8, r9, r10, r11)
                if (r13 != r0) goto L63
                goto L88
            L63:
                r2 = r1
            L64:
                r11.f41902c = r2
                r11.f41900a = r5
                r11.f41901b = r3
                java.lang.Object r12 = r1.emit(r13, r11)
                if (r12 != r0) goto L89
                goto L88
            L71:
                r11 = r12
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                Pj.h r12 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r13)
                com.apple.android.music.common.viewmodel.a$c r13 = new com.apple.android.music.common.viewmodel.a$c
                r13.<init>()
                r11.f41902c = r5
                r11.f41901b = r2
                java.lang.Object r12 = r12.I(r13, r11)
                if (r12 != r0) goto L89
            L88:
                return r0
            L89:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getCreateChildTermsAndConditions$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class U extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f41907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41908b;

        public U(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.U> r2) {
                r0 = this;
                r0.f41908b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$U r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$U
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f41908b
                r1.<init>(r0, r3)
                r1.f41907a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f41907a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f41908b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getICloudLoginToken$1", f = "FamilyViewModel.kt", l = {1097, 128, 131, 134}, m = "invokeSuspend")
    public static final class V extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super java.lang.String>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Zj.a f41909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.common.viewmodel.FamilyViewModel f41910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f41911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41912d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41913e;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h<java.lang.String> f41914a;

            public a(Qj.InterfaceC1833h<? super java.lang.String> r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f41914a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    java.lang.String r1 = (java.lang.String) r1
                    Qj.h<java.lang.String> r0 = r0.f41914a
                    java.lang.Object r0 = r0.emit(r1, r2)
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    if (r0 != r1) goto Ld
                    return r0
                Ld:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public V(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.V> r2) {
                r0 = this;
                r0.f41913e = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$V r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$V
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f41913e
                r0.<init>(r1, r3)
                r0.f41912d = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super java.lang.String> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$V r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.V) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f41911c
                r2 = 4
                r3 = 2
                r4 = 1
                r5 = 3
                r6 = 0
                if (r1 == 0) goto L49
                if (r1 == r4) goto L3c
                if (r1 == r3) goto L2c
                if (r1 == r5) goto L27
                if (r1 != r2) goto L1f
                java.lang.Object r9 = r9.f41912d
                Zj.a r9 = (Zj.a) r9
            L17:
                p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L1c
                goto Lb5
            L1c:
                r10 = move-exception
                goto Lc5
            L1f:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L27:
                java.lang.Object r9 = r9.f41912d
                Zj.a r9 = (Zj.a) r9
                goto L17
            L2c:
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r9.f41910b
                Zj.a r3 = r9.f41909a
                java.lang.Object r4 = r9.f41912d
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L38
                goto L84
            L38:
                r10 = move-exception
                r9 = r3
                goto Lc5
            L3c:
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r9.f41910b
                Zj.a r4 = r9.f41909a
                java.lang.Object r7 = r9.f41912d
                Qj.h r7 = (Qj.InterfaceC1833h) r7
                p020ai.r.b(r10)
                r10 = r7
                goto L66
            L49:
                p020ai.r.b(r10)
                java.lang.Object r10 = r9.f41912d
                Qj.h r10 = (Qj.InterfaceC1833h) r10
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r9.f41913e
                Zj.a r7 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$getIcloudLoginMutex$p(r1)
                r9.f41912d = r10
                r9.f41909a = r7
                r9.f41910b = r1
                r9.f41911c = r4
                java.lang.Object r4 = r7.a(r9)
                if (r4 != r0) goto L65
                goto Lb4
            L65:
                r4 = r7
            L66:
                ja.c r7 = p202ja.C5107c.f60731a     // Catch: java.lang.Throwable -> Lc3
                r9.f41912d = r10     // Catch: java.lang.Throwable -> Lc3
                r9.f41909a = r4     // Catch: java.lang.Throwable -> Lc3
                r9.f41910b = r1     // Catch: java.lang.Throwable -> Lc3
                r9.f41911c = r3     // Catch: java.lang.Throwable -> Lc3
                r7.getClass()     // Catch: java.lang.Throwable -> Lbf
                ja.E0 r3 = p202ja.C5107c.f()     // Catch: java.lang.Throwable -> Lbf
                O2.e$a<java.lang.String> r7 = p202ja.C5107c.f60754q     // Catch: java.lang.Throwable -> Lbf
                java.lang.Object r3 = r3.f(r7, r9)     // Catch: java.lang.Throwable -> Lbf
                if (r3 != r0) goto L80
                goto Lb4
            L80:
                r8 = r4
                r4 = r10
                r10 = r3
                r3 = r8
            L84:
                java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Throwable -> L38
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()     // Catch: java.lang.Throwable -> L38
                if (r10 != 0) goto La6
                r10 = 0
                Qj.g r10 = com.apple.android.music.common.viewmodel.FamilyViewModel.loginToICloud$default(r1, r10, r6, r5, r6)     // Catch: java.lang.Throwable -> L38
                com.apple.android.music.common.viewmodel.FamilyViewModel$V$a r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$V$a     // Catch: java.lang.Throwable -> L38
                r1.<init>(r4)     // Catch: java.lang.Throwable -> L38
                r9.f41912d = r3     // Catch: java.lang.Throwable -> L38
                r9.f41909a = r6     // Catch: java.lang.Throwable -> L38
                r9.f41910b = r6     // Catch: java.lang.Throwable -> L38
                r9.f41911c = r5     // Catch: java.lang.Throwable -> L38
                java.lang.Object r9 = r10.collect(r1, r9)     // Catch: java.lang.Throwable -> L38
                if (r9 != r0) goto La4
                goto Lb4
            La4:
                r9 = r3
                goto Lb5
            La6:
                r9.f41912d = r3     // Catch: java.lang.Throwable -> L38
                r9.f41909a = r6     // Catch: java.lang.Throwable -> L38
                r9.f41910b = r6     // Catch: java.lang.Throwable -> L38
                r9.f41911c = r2     // Catch: java.lang.Throwable -> L38
                java.lang.Object r9 = r4.emit(r10, r9)     // Catch: java.lang.Throwable -> L38
                if (r9 != r0) goto La4
            Lb4:
                return r0
            Lb5:
                kotlin.Unit r10 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1c
                r9.b(r6)
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
            Lbd:
                r10 = r9
                goto Lc1
            Lbf:
                r9 = move-exception
                goto Lbd
            Lc1:
                r9 = r4
                goto Lc5
            Lc3:
                r10 = move-exception
                goto Lc1
            Lc5:
                r9.b(r6)
                throw r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getParentalDisclosure$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class W extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f41916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41917c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41918d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest f41919e;

        public W(kotlin.coroutines.Continuation r1, com.apple.android.music.common.viewmodel.FamilyViewModel r2, com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest r3) {
                r0 = this;
                r0.f41918d = r2
                r0.f41919e = r3
                r2 = 3
                r0.<init>(r2, r1)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse> r3, java.lang.String r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
                r2 = this;
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                com.apple.android.music.common.viewmodel.FamilyViewModel$W r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$W
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r2.f41918d
                com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest r2 = r2.f41919e
                r0.<init>(r5, r1, r2)
                r0.f41916b = r3
                r0.f41917c = r4
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r2 = r0.invokeSuspend(r2)
                return r2
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f41915a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L36
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                Qj.h r8 = r7.f41916b
                java.lang.Object r1 = r7.f41917c
                java.lang.String r1 = (java.lang.String) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel$X r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$X
                com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest r4 = r7.f41919e
                com.apple.android.music.common.viewmodel.FamilyViewModel r5 = r7.f41918d
                r6 = 0
                r3.<init>(r1, r5, r4, r6)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r7.f41915a = r2
                java.lang.Object r7 = com.apple.android.music.library3.Q0.q(r8, r1, r7)
                if (r7 != r0) goto L36
                return r0
            L36:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getParentalDisclosure$1$1", f = "FamilyViewModel.kt", l = {675, 675}, m = "invokeSuspend")
    public static final class X extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41921b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41922c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41923d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest f41924e;

        public X(java.lang.String r1, com.apple.android.music.common.viewmodel.FamilyViewModel r2, com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest r3, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.X> r4) {
                r0 = this;
                r0.f41922c = r1
                r0.f41923d = r2
                r0.f41924e = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$X r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$X
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r3.f41923d
                com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest r2 = r3.f41924e
                java.lang.String r3 = r3.f41922c
                r0.<init>(r3, r1, r2, r5)
                r0.f41921b = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$X r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.X) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f41920a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r9)
                goto L5a
            L10:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L18:
                java.lang.Object r1 = r8.f41921b
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r9)
                goto L4e
            L20:
                p020ai.r.b(r9)
                java.lang.Object r9 = r8.f41921b
                r1 = r9
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.String r9 = r8.f41922c
                if (r9 == 0) goto L5a
                Fb.v r4 = Fb.v.f4339a
                com.apple.android.music.common.viewmodel.FamilyViewModel r5 = r8.f41923d
                gk.c r5 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$getJson$p(r5)
                r5.getClass()
                com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest$Companion r6 = com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest.Companion
                bk.c r6 = r6.serializer()
                com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest r7 = r8.f41924e
                java.lang.String r5 = r5.d(r6, r7)
                r8.f41921b = r1
                r8.f41920a = r3
                java.lang.Object r9 = r4.m(r9, r5, r8)
                if (r9 != r0) goto L4e
                goto L59
            L4e:
                r3 = 0
                r8.f41921b = r3
                r8.f41920a = r2
                java.lang.Object r8 = r1.emit(r9, r8)
                if (r8 != r0) goto L5a
            L59:
                return r0
            L5a:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getParentalDisclosure$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class Y extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f41925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41926b;

        public Y(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.Y> r2) {
                r0 = this;
                r0.f41926b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$Y r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$Y
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f41926b
                r1.<init>(r0, r3)
                r1.f41925a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f41925a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f41926b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$handleCommonError$1$1", f = "FamilyViewModel.kt", l = {958}, m = "invokeSuspend")
    public static final class Z extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41927a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41928b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.a f41929c;

        public Z(com.apple.android.music.common.viewmodel.FamilyViewModel r1, com.apple.android.music.common.viewmodel.a r2, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.Z> r3) {
                r0 = this;
                r0.f41928b = r1
                r0.f41929c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$Z r2 = new com.apple.android.music.common.viewmodel.FamilyViewModel$Z
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r1.f41928b
                com.apple.android.music.common.viewmodel.a r1 = r1.f41929c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$Z r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.Z) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f41927a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r3.f41928b
                Pj.h r4 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r4)
                r3.f41927a = r2
                com.apple.android.music.common.viewmodel.a r1 = r3.f41929c
                java.lang.Object r3 = r4.I(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$1", f = "FamilyViewModel.kt", l = {115}, m = "invokeSuspend")
    public static final class C3496a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41931b;

        /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0507a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41932a;

            public C0507a(com.apple.android.music.common.viewmodel.FamilyViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f41932a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    P9.a r1 = (P9.a) r1
                    com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f41932a
                    java.lang.Object r0 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$cleanupOnAccountChange(r0, r2)
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    if (r0 != r1) goto Ld
                    return r0
                Ld:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public C3496a(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.C3496a> r2) {
                r0 = this;
                r0.f41931b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$a r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$a
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f41931b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$a r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.C3496a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f41930a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L3b
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                P9.f r5 = P9.f.f15333a
                r5.getClass()
                Qj.k0 r5 = P9.f.f15342j
                com.apple.android.music.common.viewmodel.FamilyViewModel$a$a r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$a$a
                com.apple.android.music.common.viewmodel.FamilyViewModel r3 = r4.f41931b
                r1.<init>(r3)
                r4.f41930a = r2
                i8.a r2 = new i8.a
                r2.<init>(r1)
                Qj.i0 r5 = r5.f16132a
                java.lang.Object r4 = r5.collect(r2, r4)
                if (r4 != r0) goto L36
                goto L38
            L36:
                kotlin.Unit r4 = kotlin.Unit.f62964a
            L38:
                if (r4 != r0) goto L3b
                return r0
            L3b:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$a0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$isRestrictedAccountFlow$1", f = "FamilyViewModel.kt", l = {323, 327, 332, 336}, m = "invokeSuspend")
    public static final class C3497a0 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super java.lang.Boolean>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f41933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41934b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41935c;

        public C3497a0() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$a0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$a0
                r0 = 2
                r1.<init>(r0, r3)
                r1.f41935c = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super java.lang.Boolean> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$a0 r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.C3497a0) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f41934b
                r2 = 0
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L42
                if (r1 == r6) goto L3a
                if (r1 == r5) goto L2d
                if (r1 == r4) goto L20
                if (r1 != r3) goto L18
                p020ai.r.b(r11)
                goto L108
            L18:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L20:
                java.lang.Object r1 = r10.f41933a
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                java.lang.Object r4 = r10.f41935c
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                p020ai.r.b(r11)
                goto Lde
            L2d:
                java.lang.Object r1 = r10.f41933a
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r5 = r10.f41935c
                Qj.h r5 = (Qj.InterfaceC1833h) r5
                p020ai.r.b(r11)
                goto La6
            L3a:
                java.lang.Object r1 = r10.f41935c
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r11)
                goto L5e
            L42:
                p020ai.r.b(r11)
                java.lang.Object r11 = r10.f41935c
                r1 = r11
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                ja.L0 r11 = p202ja.L0.f60507a
                r10.f41935c = r1
                r10.f41934b = r6
                ja.E0 r11 = p202ja.L0.a()
                O2.e$a<java.lang.String> r6 = p202ja.L0.f60516j
                java.lang.Object r11 = r11.f(r6, r10)
                if (r11 != r0) goto L5e
                goto L107
            L5e:
                java.lang.String r11 = (java.lang.String) r11
                if (r11 != 0) goto Lef
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.AppleMusicApplication r6 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r6 = com.apple.android.music.AppleMusicApplication.a.a()
                android.content.Context r7 = com.apple.android.music.AppleMusicApplication.a.a()
                boolean r7 = com.apple.android.music.utils.C4153i.v(r7)
                J7.b.f9237c = r7
                java.lang.Class<J7.b> r7 = J7.b.class
                kotlin.jvm.internal.H r8 = kotlin.jvm.internal.G.f62970a
                vi.d r7 = r8.b(r7)
                monitor-enter(r7)
                J7.b r8 = J7.b.f9238d     // Catch: java.lang.Throwable -> L8a
                if (r8 != 0) goto L8d
                J7.b r8 = new J7.b     // Catch: java.lang.Throwable -> L8a
                r8.<init>(r6)     // Catch: java.lang.Throwable -> L8a
                J7.b.f9238d = r8     // Catch: java.lang.Throwable -> L8a
                goto L8d
            L8a:
                r10 = move-exception
                goto Led
            L8d:
                kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L8a
                monitor-exit(r7)
                J7.b r6 = J7.b.f9238d
                if (r6 == 0) goto Le7
                r10.f41935c = r1
                r10.f41933a = r11
                r10.f41934b = r5
                java.lang.Object r5 = r6.isUserRestrictedAccount(r10)
                if (r5 != r0) goto La2
                goto L107
            La2:
                r9 = r1
                r1 = r11
                r11 = r5
                r5 = r9
            La6:
                com.apple.android.music.commerce.model.CommerceBaseResponse r11 = (com.apple.android.music.commerce.model.CommerceBaseResponse) r11
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                java.util.Objects.toString(r11)
                java.lang.String r6 = "null cannot be cast to non-null type com.apple.android.music.commerce.model.SecurityTypeResponse"
                kotlin.jvm.internal.l.e(r11, r6)
                com.apple.android.music.commerce.model.SecurityTypeResponse r11 = (com.apple.android.music.commerce.model.SecurityTypeResponse) r11
                java.lang.Boolean r11 = r11.isRestrictedAccount()
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                if (r11 == 0) goto Le4
                ja.L0 r1 = p202ja.L0.f60507a
                java.lang.String r1 = r11.toString()
                r10.f41935c = r5
                r10.f41933a = r11
                r10.f41934b = r4
                ja.E0 r4 = p202ja.L0.a()
                O2.e$a<java.lang.String> r6 = p202ja.L0.f60516j
                java.lang.Object r1 = r4.g(r6, r1, r10)
                if (r1 != r0) goto Ld7
                goto Ld9
            Ld7:
                kotlin.Unit r1 = kotlin.Unit.f62964a
            Ld9:
                if (r1 != r0) goto Ldc
                goto L107
            Ldc:
                r1 = r11
                r4 = r5
            Lde:
                java.lang.String r11 = r1.toString()
                r1 = r4
                goto Lef
            Le4:
                r11 = r1
                r1 = r5
                goto Lef
            Le7:
                java.lang.String r10 = "INSTANCE"
                kotlin.jvm.internal.l.m(r10)
                throw r2
            Led:
                monitor-exit(r7)
                throw r10
            Lef:
                if (r11 == 0) goto Lfa
                boolean r11 = java.lang.Boolean.parseBoolean(r11)
                java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
                goto Lfb
            Lfa:
                r11 = r2
            Lfb:
                r10.f41935c = r2
                r10.f41933a = r2
                r10.f41934b = r3
                java.lang.Object r10 = r1.emit(r11, r10)
                if (r10 != r0) goto L108
            L107:
                return r0
            L108:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3498b {
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$b0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$isRestrictedAccountFlow$2", f = "FamilyViewModel.kt", l = {343}, m = "invokeSuspend")
    public static final class C3499b0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super java.lang.Boolean>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f41937b;

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super java.lang.Boolean> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$b0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$b0
                r2 = 3
                r0.<init>(r2, r3)
                r0.f41937b = r1
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f41936a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Qj.h r4 = r3.f41937b
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                r1 = 0
                r3.f41937b = r1
                r3.f41936a = r2
                java.lang.Object r3 = r4.emit(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$acceptInvitation$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class C3500c extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f41939b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41940c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41941d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41942e;

        public C3500c(com.apple.android.music.common.viewmodel.FamilyViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f41941d = r2
                r0.f41942e = r1
                r1 = 3
                r0.<init>(r1, r3)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse> r3, java.lang.String r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
                r2 = this;
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                com.apple.android.music.common.viewmodel.FamilyViewModel$c r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$c
                java.lang.String r1 = r2.f41941d
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r2.f41942e
                r0.<init>(r2, r1, r5)
                r0.f41939b = r3
                r0.f41940c = r4
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r2 = r0.invokeSuspend(r2)
                return r2
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f41938a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L36
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                Qj.h r8 = r7.f41939b
                java.lang.Object r1 = r7.f41940c
                java.lang.String r1 = (java.lang.String) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel$d r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$d
                com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r7.f41942e
                java.lang.String r5 = r7.f41941d
                r6 = 0
                r3.<init>(r4, r1, r5, r6)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r7.f41938a = r2
                java.lang.Object r7 = com.apple.android.music.library3.Q0.q(r8, r1, r7)
                if (r7 != r0) goto L36
                return r0
            L36:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$c0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$leaveFamily$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class C3501c0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f41944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41945c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41946d;

        public C3501c0(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f41946d = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse> r2, java.lang.String r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.common.viewmodel.FamilyViewModel$c0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$c0
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f41946d
                r0.<init>(r1, r4)
                r0.f41944b = r2
                r0.f41945c = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f41943a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L34
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                Qj.h r7 = r6.f41944b
                java.lang.Object r1 = r6.f41945c
                java.lang.String r1 = (java.lang.String) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel$d0 r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$d0
                com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r6.f41946d
                r5 = 0
                r3.<init>(r4, r1, r5)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r6.f41943a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.q(r7, r1, r6)
                if (r6 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$acceptInvitation$1$1", f = "FamilyViewModel.kt", l = {514, 514, 521}, m = "invokeSuspend")
    public static final class C3502d extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.InterfaceC1833h f41947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41948b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41949c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41950d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41951e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41952f;

        public C3502d(com.apple.android.music.common.viewmodel.FamilyViewModel r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f41950d = r2
                r0.f41951e = r3
                r0.f41952f = r1
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$d r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$d
                java.lang.String r1 = r3.f41951e
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r3.f41952f
                java.lang.String r3 = r3.f41950d
                r0.<init>(r2, r3, r1, r5)
                r0.f41949c = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$d r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.C3502d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f41948b
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2c
                if (r1 == r4) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                goto L1d
            L11:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L19:
                java.lang.Object r12 = r12.f41949c
                Qj.h r12 = (Qj.InterfaceC1833h) r12
            L1d:
                p020ai.r.b(r13)
                goto L7f
            L21:
                Qj.h r1 = r12.f41947a
                java.lang.Object r2 = r12.f41949c
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r13)
                r11 = r12
                goto L58
            L2c:
                p020ai.r.b(r13)
                java.lang.Object r13 = r12.f41949c
                r1 = r13
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.String r7 = r12.f41950d
                if (r7 == 0) goto L65
                lb.b r13 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r13 = r13.a()
                java.lang.String r9 = r13.userEmail()
                Fb.v r6 = Fb.v.f4339a
                r12.f41949c = r1
                r12.f41947a = r1
                r12.f41948b = r4
                java.lang.String r8 = r12.f41951e
                r10 = r7
                r11 = r12
                java.lang.Object r13 = r6.a(r7, r8, r9, r10, r11)
                if (r13 != r0) goto L57
                goto L7e
            L57:
                r2 = r1
            L58:
                r11.f41949c = r2
                r11.f41947a = r5
                r11.f41948b = r3
                java.lang.Object r12 = r1.emit(r13, r11)
                if (r12 != r0) goto L7f
                goto L7e
            L65:
                r11 = r12
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel r12 = r11.f41952f
                Pj.h r12 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r12)
                com.apple.android.music.common.viewmodel.a$c r13 = new com.apple.android.music.common.viewmodel.a$c
                r13.<init>()
                r11.f41949c = r5
                r11.f41948b = r2
                java.lang.Object r12 = r12.I(r13, r11)
                if (r12 != r0) goto L7f
            L7e:
                return r0
            L7f:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$d0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$leaveFamily$1$1", f = "FamilyViewModel.kt", l = {441, 441, 444}, m = "invokeSuspend")
    public static final class C3503d0 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.InterfaceC1833h f41953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41954b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41955c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41956d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41957e;

        public C3503d0(com.apple.android.music.common.viewmodel.FamilyViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f41956d = r2
                r0.f41957e = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$d0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$d0
                java.lang.String r1 = r2.f41956d
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r2.f41957e
                r0.<init>(r2, r1, r4)
                r0.f41955c = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$d0 r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.C3503d0) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f41954b
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2b
                if (r1 == r4) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                goto L1d
            L11:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L19:
                java.lang.Object r6 = r6.f41955c
                Qj.h r6 = (Qj.InterfaceC1833h) r6
            L1d:
                p020ai.r.b(r7)
                goto L6d
            L21:
                Qj.h r1 = r6.f41953a
                java.lang.Object r2 = r6.f41955c
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r7)
                goto L47
            L2b:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f41955c
                r1 = r7
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.String r7 = r6.f41956d
                if (r7 == 0) goto L54
                Fb.v r2 = Fb.v.f4339a
                r6.f41955c = r1
                r6.f41953a = r1
                r6.f41954b = r4
                java.lang.Object r7 = r2.o(r7, r6)
                if (r7 != r0) goto L46
                goto L6c
            L46:
                r2 = r1
            L47:
                r6.f41955c = r2
                r6.f41953a = r5
                r6.f41954b = r3
                java.lang.Object r6 = r1.emit(r7, r6)
                if (r6 != r0) goto L6d
                goto L6c
            L54:
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel r7 = r6.f41957e
                Pj.h r7 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r7)
                com.apple.android.music.common.viewmodel.a$c r1 = new com.apple.android.music.common.viewmodel.a$c
                r1.<init>()
                r6.f41955c = r5
                r6.f41954b = r2
                java.lang.Object r6 = r7.I(r1, r6)
                if (r6 != r0) goto L6d
            L6c:
                return r0
            L6d:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$acceptInvitation$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class C3504e extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f41958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41959b;

        public C3504e(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.C3504e> r2) {
                r0 = this;
                r0.f41959b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$e r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$e
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f41959b
                r1.<init>(r0, r3)
                r1.f41958a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f41958a
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f41959b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$e0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$leaveFamily$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class C3505e0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f41960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41961b;

        public C3505e0(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.C3505e0> r2) {
                r0 = this;
                r0.f41961b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$e0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$e0
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f41961b
                r1.<init>(r0, r3)
                r1.f41960a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f41960a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f41961b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$addMemberToFamily$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class C3506f extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f41963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41964c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41965d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41966e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41967f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41968g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41969h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ boolean f41970j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ java.lang.Boolean f41971k;
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel l;

        public C3506f(kotlin.coroutines.Continuation r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, boolean r7, java.lang.Boolean r8, com.apple.android.music.common.viewmodel.FamilyViewModel r9) {
                r0 = this;
                r0.f41965d = r2
                r0.f41966e = r3
                r0.f41967f = r4
                r0.f41968g = r5
                r0.f41969h = r6
                r0.f41970j = r7
                r0.f41971k = r8
                r0.l = r9
                r2 = 3
                r0.<init>(r2, r1)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r11, java.lang.String r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
                r10 = this;
                Qj.h r11 = (Qj.InterfaceC1833h) r11
                r1 = r13
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel$f r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$f
                java.lang.String r6 = r10.f41969h
                java.lang.String r2 = r10.f41965d
                java.lang.String r3 = r10.f41966e
                java.lang.String r4 = r10.f41967f
                java.lang.String r5 = r10.f41968g
                com.apple.android.music.common.viewmodel.FamilyViewModel r9 = r10.l
                boolean r7 = r10.f41970j
                java.lang.Boolean r8 = r10.f41971k
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                r0.f41963b = r11
                r0.f41964c = r12
                kotlin.Unit r10 = kotlin.Unit.f62964a
                java.lang.Object r10 = r0.invokeSuspend(r10)
                return r10
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r14.f41962a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r15)
                goto L43
            Ld:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L15:
                p020ai.r.b(r15)
                Qj.h r15 = r14.f41963b
                java.lang.Object r1 = r14.f41964c
                r4 = r1
                java.lang.String r4 = (java.lang.String) r4
                com.apple.android.music.common.viewmodel.FamilyViewModel$g r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$g
                com.apple.android.music.common.viewmodel.FamilyViewModel r12 = r14.l
                java.lang.String r5 = r14.f41965d
                java.lang.String r6 = r14.f41966e
                java.lang.String r7 = r14.f41967f
                java.lang.String r8 = r14.f41968g
                java.lang.String r9 = r14.f41969h
                boolean r10 = r14.f41970j
                java.lang.Boolean r11 = r14.f41971k
                r13 = 0
                r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r14.f41962a = r2
                java.lang.Object r14 = com.apple.android.music.library3.Q0.q(r15, r1, r14)
                if (r14 != r0) goto L43
                return r0
            L43:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$f0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$loginToICloud$1", f = "FamilyViewModel.kt", l = {158}, m = "invokeSuspend")
    public static final class C3507f0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super java.lang.String>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f41973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41974c;

        public C3507f0(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.C3507f0> r2) {
                r0 = this;
                r0.f41974c = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super java.lang.String> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$f0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$f0
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f41974c
                r1.<init>(r0, r3)
                r1.f41973b = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f41972a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L39
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                java.lang.Throwable r5 = r4.f41973b
                boolean r1 = r5 instanceof p400tb.g
                com.apple.android.music.common.viewmodel.FamilyViewModel r3 = r4.f41974c
                if (r1 == 0) goto L24
                r3.handleCommonError(r5)
                goto L39
            L24:
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                Pj.h r5 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r3)
                com.apple.android.music.common.viewmodel.a$c r1 = new com.apple.android.music.common.viewmodel.a$c
                r1.<init>()
                r4.f41972a = r2
                java.lang.Object r4 = r5.I(r1, r4)
                if (r4 != r0) goto L39
                return r0
            L39:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$addMemberToFamily$1$1", f = "FamilyViewModel.kt", l = {853, 853, 863}, m = "invokeSuspend")
    public static final class C3508g extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.InterfaceC1833h f41975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41976b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41977c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41978d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41979e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41980f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41981g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41982h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41983j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ boolean f41984k;
        public final /* synthetic */ java.lang.Boolean l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41985x;

        public C3508g(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, boolean r7, java.lang.Boolean r8, com.apple.android.music.common.viewmodel.FamilyViewModel r9, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.C3508g> r10) {
                r0 = this;
                r0.f41978d = r1
                r0.f41979e = r2
                r0.f41980f = r3
                r0.f41981g = r4
                r0.f41982h = r5
                r0.f41983j = r6
                r0.f41984k = r7
                r0.l = r8
                r0.f41985x = r9
                r1 = 2
                r0.<init>(r1, r10)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r12, kotlin.coroutines.Continuation<?> r13) {
                r11 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$g r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$g
                java.lang.Boolean r8 = r11.l
                com.apple.android.music.common.viewmodel.FamilyViewModel r9 = r11.f41985x
                java.lang.String r1 = r11.f41978d
                java.lang.String r2 = r11.f41979e
                java.lang.String r3 = r11.f41980f
                java.lang.String r4 = r11.f41981g
                java.lang.String r5 = r11.f41982h
                java.lang.String r6 = r11.f41983j
                boolean r7 = r11.f41984k
                r10 = r13
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                r0.f41977c = r12
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$g r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.C3508g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r13.f41976b
                r1 = 3
                r10 = 2
                r2 = 1
                r11 = 0
                if (r0 == 0) goto L2e
                if (r0 == r2) goto L22
                if (r0 == r10) goto L19
                if (r0 != r1) goto L11
                goto L1d
            L11:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L19:
                java.lang.Object r0 = r13.f41977c
                Qj.h r0 = (Qj.InterfaceC1833h) r0
            L1d:
                p020ai.r.b(r14)
                goto L85
            L22:
                Qj.h r0 = r13.f41975a
                java.lang.Object r1 = r13.f41977c
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r14)
                r12 = r0
                r0 = r14
                goto L5f
            L2e:
                p020ai.r.b(r14)
                java.lang.Object r0 = r13.f41977c
                r12 = r0
                Qj.h r12 = (Qj.InterfaceC1833h) r12
                r0 = r1
                java.lang.String r1 = r13.f41978d
                if (r1 == 0) goto L6c
                Fb.v r0 = Fb.v.f4339a
                boolean r3 = r13.f41984k
                if (r3 != r2) goto L45
                java.lang.Boolean r3 = r13.l
                r7 = r3
                goto L46
            L45:
                r7 = r11
            L46:
                r13.f41977c = r12
                r13.f41975a = r12
                r13.f41976b = r2
                java.lang.String r2 = r13.f41979e
                java.lang.String r3 = r13.f41980f
                java.lang.String r4 = r13.f41981g
                java.lang.String r5 = r13.f41982h
                java.lang.String r6 = r13.f41983j
                r8 = r13
                java.lang.Object r0 = r0.b(r1, r2, r3, r4, r5, r6, r7, r8)
                if (r0 != r9) goto L5e
                goto L84
            L5e:
                r1 = r12
            L5f:
                r13.f41977c = r1
                r13.f41975a = r11
                r13.f41976b = r10
                java.lang.Object r0 = r12.emit(r0, r13)
                if (r0 != r9) goto L85
                goto L84
            L6c:
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r13.f41985x
                Pj.h r1 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r1)
                com.apple.android.music.common.viewmodel.a$c r2 = new com.apple.android.music.common.viewmodel.a$c
                r2.<init>()
                r13.f41977c = r11
                r13.f41976b = r0
                java.lang.Object r0 = r1.I(r2, r13)
                if (r0 != r9) goto L85
            L84:
                return r9
            L85:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$loginToICloudUnreported$1", f = "FamilyViewModel.kt", l = {173, 175, 177}, m = "invokeSuspend")
    public static final class g0 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super java.lang.String>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f41986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41987b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41988c;

        public g0() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$g0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$g0
                r0 = 2
                r1.<init>(r0, r3)
                r1.f41988c = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super java.lang.String> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$g0 r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.g0) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f41987b
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2e
                if (r1 == r4) goto L26
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                p020ai.r.b(r7)
                goto L7a
            L14:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1c:
                java.lang.String r1 = r6.f41986a
                java.lang.Object r3 = r6.f41988c
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                p020ai.r.b(r7)
                goto L6a
            L26:
                java.lang.Object r1 = r6.f41988c
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r7)
                goto L47
            L2e:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f41988c
                Qj.h r7 = (Qj.InterfaceC1833h) r7
                com.apple.mediaservices.amsfacade.AmsApi r1 = com.apple.mediaservices.amsfacade.AmsApiKt.getAmsApi()
                r6.f41988c = r7
                r6.f41987b = r4
                java.lang.Object r1 = r1.loginToICloud(r6)
                if (r1 != r0) goto L44
                goto L79
            L44:
                r5 = r1
                r1 = r7
                r7 = r5
            L47:
                java.lang.String r7 = (java.lang.String) r7
                if (r7 == 0) goto L6c
                ja.c r4 = p202ja.C5107c.f60731a
                r6.f41988c = r1
                r6.f41986a = r7
                r6.f41987b = r3
                r4.getClass()
                ja.E0 r3 = p202ja.C5107c.f()
                O2.e$a<java.lang.String> r4 = p202ja.C5107c.f60754q
                java.lang.Object r3 = r3.g(r4, r7, r6)
                if (r3 != r0) goto L63
                goto L65
            L63:
                kotlin.Unit r3 = kotlin.Unit.f62964a
            L65:
                if (r3 != r0) goto L68
                goto L79
            L68:
                r3 = r1
                r1 = r7
            L6a:
                r7 = r1
                r1 = r3
            L6c:
                r3 = 0
                r6.f41988c = r3
                r6.f41986a = r3
                r6.f41987b = r2
                java.lang.Object r6 = r1.emit(r7, r6)
                if (r6 != r0) goto L7a
            L79:
                return r0
            L7a:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$addMemberToFamily$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class C3509h extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f41989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41990b;

        public C3509h(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.C3509h> r2) {
                r0 = this;
                r0.f41990b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$h r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$h
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f41990b
                r1.<init>(r0, r3)
                r1.f41989a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f41989a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f41990b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$organizerDsidFlow$1", f = "FamilyViewModel.kt", l = {236, 238}, m = "invokeSuspend")
    public static final class h0 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super java.lang.Long>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41992b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41993c;

        public h0(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.h0> r2) {
                r0 = this;
                r0.f41993c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$h0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$h0
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f41993c
                r0.<init>(r1, r3)
                r0.f41992b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super java.lang.Long> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$h0 r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.h0) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f41991a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 == r3) goto L15
                if (r1 != r2) goto Ld
                goto L15
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                goto L6d
            L19:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.f41992b
                Qj.h r6 = (Qj.InterfaceC1833h) r6
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r5.f41993c
                java.lang.Long r4 = r1.getOrganizerDsid()
                if (r4 == 0) goto L43
                java.lang.Long r1 = r1.getOrganizerDsid()
                if (r1 == 0) goto L33
                long r1 = r1.longValue()
                goto L35
            L33:
                r1 = 0
            L35:
                java.lang.Long r4 = new java.lang.Long
                r4.<init>(r1)
                r5.f41991a = r3
                java.lang.Object r5 = r6.emit(r4, r5)
                if (r5 != r0) goto L6d
                goto L6c
            L43:
                Qj.x0 r3 = r1.getFamilyMemberDetailsFlow()
                r5.f41991a = r2
                boolean r2 = r6 instanceof Qj.E0
                if (r2 != 0) goto L70
                i8.b r2 = new i8.b
                r2.<init>(r6, r1)
                Qj.a0$a r6 = new Qj.a0$a
                r6.<init>(r2)
                java.lang.Object r5 = r3.collect(r6, r5)
                if (r5 != r0) goto L5e
                goto L60
            L5e:
                kotlin.Unit r5 = kotlin.Unit.f62964a
            L60:
                if (r5 != r0) goto L63
                goto L65
            L63:
                kotlin.Unit r5 = kotlin.Unit.f62964a
            L65:
                if (r5 != r0) goto L68
                goto L6a
            L68:
                kotlin.Unit r5 = kotlin.Unit.f62964a
            L6a:
                if (r5 != r0) goto L6d
            L6c:
                return r0
            L6d:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            L70:
                Qj.E0 r6 = (Qj.E0) r6
                java.lang.Throwable r5 = r6.f15956a
                throw r5
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel", f = "FamilyViewModel.kt", l = {1097, 984}, m = "awaitICloudReauth")
    public static final class C3510i extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.common.viewmodel.FamilyViewModel f41994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Zj.a f41995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41996c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f41997d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f41998e;

        public C3510i(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.C3510i> r2) {
                r0 = this;
                r0.f41997d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f41996c = r2
                int r2 = r1.f41998e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f41998e = r2
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r1.f41997d
                java.lang.Object r1 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$awaitICloudReauth(r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel", f = "FamilyViewModel.kt", l = {1000, 1003, 1005}, m = "performICloudReauth")
    public static final class i0 extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.common.viewmodel.FamilyViewModel f41999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42001c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f42002d;

        public i0(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.i0> r2) {
                r0 = this;
                r0.f42001c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f42000b = r2
                int r2 = r1.f42002d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f42002d = r2
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r1.f42001c
                java.lang.Object r1 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$performICloudReauth(r2, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$awaitICloudReauth$reauth$1$3", f = "FamilyViewModel.kt", l = {981}, m = "invokeSuspend")
    public static final class C3511j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42004b;

        public C3511j(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.C3511j> r2) {
                r0 = this;
                r0.f42004b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$j r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$j
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f42004b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$j r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.C3511j) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f42003a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f42003a = r2
                com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r3.f42004b
                java.lang.Object r3 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$performICloudReauth(r4, r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j0<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.common.viewmodel.FamilyViewModel.j0<T> f42005a = null;

        static {
                com.apple.android.music.common.viewmodel.FamilyViewModel$j0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$j0
                r0.<init>()
                com.apple.android.music.common.viewmodel.FamilyViewModel.j0.f42005a = r0
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                java.lang.String r1 = (java.lang.String) r1
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$cancelFamilyInvitation$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class C3512k extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f42007b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42008c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42009d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42010e;

        public C3512k(com.apple.android.music.common.viewmodel.FamilyViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f42009d = r2
                r0.f42010e = r1
                r1 = 3
                r0.<init>(r1, r3)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r3, java.lang.String r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
                r2 = this;
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                com.apple.android.music.common.viewmodel.FamilyViewModel$k r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$k
                java.lang.String r1 = r2.f42009d
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r2.f42010e
                r0.<init>(r2, r1, r5)
                r0.f42007b = r3
                r0.f42008c = r4
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r2 = r0.invokeSuspend(r2)
                return r2
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f42006a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L36
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                Qj.h r8 = r7.f42007b
                java.lang.Object r1 = r7.f42008c
                java.lang.String r1 = (java.lang.String) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel$l r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$l
                com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r7.f42010e
                java.lang.String r5 = r7.f42009d
                r6 = 0
                r3.<init>(r4, r1, r5, r6)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r7.f42006a = r2
                java.lang.Object r7 = com.apple.android.music.library3.Q0.q(r8, r1, r7)
                if (r7 != r0) goto L36
                return r0
            L36:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$refreshFamilyMemberDetails$1", f = "FamilyViewModel.kt", l = {897}, m = "invokeSuspend")
    public static final class k0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42012b;

        public k0(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.k0> r2) {
                r0 = this;
                r0.f42012b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$k0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$k0
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f42012b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$k0 r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.k0) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f42011a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r3.f42012b
                Qj.i0 r4 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_refreshFamilyMemberDetailsFlow$p(r4)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r3.f42011a = r2
                java.lang.Object r3 = r4.emit(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$cancelFamilyInvitation$1$1", f = "FamilyViewModel.kt", l = {465, 465, 468}, m = "invokeSuspend")
    public static final class C3513l extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.InterfaceC1833h f42013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f42014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42015c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42016d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42017e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42018f;

        public C3513l(com.apple.android.music.common.viewmodel.FamilyViewModel r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f42016d = r2
                r0.f42017e = r3
                r0.f42018f = r1
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$l r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$l
                java.lang.String r1 = r3.f42017e
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r3.f42018f
                java.lang.String r3 = r3.f42016d
                r0.<init>(r2, r3, r1, r5)
                r0.f42015c = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$l r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.C3513l) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f42014b
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2b
                if (r1 == r4) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                goto L1d
            L11:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L19:
                java.lang.Object r6 = r6.f42015c
                Qj.h r6 = (Qj.InterfaceC1833h) r6
            L1d:
                p020ai.r.b(r7)
                goto L6f
            L21:
                Qj.h r1 = r6.f42013a
                java.lang.Object r2 = r6.f42015c
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r7)
                goto L49
            L2b:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f42015c
                r1 = r7
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.String r7 = r6.f42016d
                if (r7 == 0) goto L56
                Fb.v r2 = Fb.v.f4339a
                r6.f42015c = r1
                r6.f42013a = r1
                r6.f42014b = r4
                java.lang.String r4 = r6.f42017e
                java.lang.Object r7 = r2.c(r7, r4, r6)
                if (r7 != r0) goto L48
                goto L6e
            L48:
                r2 = r1
            L49:
                r6.f42015c = r2
                r6.f42013a = r5
                r6.f42014b = r3
                java.lang.Object r6 = r1.emit(r7, r6)
                if (r6 != r0) goto L6f
                goto L6e
            L56:
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel r7 = r6.f42018f
                Pj.h r7 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r7)
                com.apple.android.music.common.viewmodel.a$c r1 = new com.apple.android.music.common.viewmodel.a$c
                r1.<init>()
                r6.f42015c = r5
                r6.f42014b = r2
                java.lang.Object r6 = r7.I(r1, r6)
                if (r6 != r0) goto L6f
            L6e:
                return r0
            L6f:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$removeMemberFromFamily$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class l0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f42020b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42021c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f42022d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42023e;

        public l0(kotlin.coroutines.Continuation r1, long r2, com.apple.android.music.common.viewmodel.FamilyViewModel r4) {
                r0 = this;
                r0.f42022d = r2
                r0.f42023e = r4
                r2 = 3
                r0.<init>(r2, r1)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r5, java.lang.String r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                r4 = this;
                Qj.h r5 = (Qj.InterfaceC1833h) r5
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                com.apple.android.music.common.viewmodel.FamilyViewModel$l0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$l0
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r4.f42023e
                long r2 = r4.f42022d
                r0.<init>(r7, r2, r1)
                r0.f42020b = r5
                r0.f42021c = r6
                kotlin.Unit r4 = kotlin.Unit.f62964a
                java.lang.Object r4 = r0.invokeSuspend(r4)
                return r4
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f42019a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r10)
                goto L37
            Ld:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L15:
                p020ai.r.b(r10)
                Qj.h r10 = r9.f42020b
                java.lang.Object r1 = r9.f42021c
                r4 = r1
                java.lang.String r4 = (java.lang.String) r4
                com.apple.android.music.common.viewmodel.FamilyViewModel$m0 r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$m0
                com.apple.android.music.common.viewmodel.FamilyViewModel r7 = r9.f42023e
                r8 = 0
                long r5 = r9.f42022d
                r3.<init>(r4, r5, r7, r8)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r9.f42019a = r2
                java.lang.Object r9 = com.apple.android.music.library3.Q0.q(r10, r1, r9)
                if (r9 != r0) goto L37
                return r0
            L37:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$cancelFamilyInvitation$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class C3514m extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f42024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42025b;

        public C3514m(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.C3514m> r2) {
                r0 = this;
                r0.f42025b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$m r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$m
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f42025b
                r1.<init>(r0, r3)
                r1.f42024a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f42024a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f42025b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$removeMemberFromFamily$1$1", f = "FamilyViewModel.kt", l = {489, 489, 492}, m = "invokeSuspend")
    public static final class m0 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.InterfaceC1833h f42026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f42027b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42028c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42029d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f42030e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42031f;

        public m0(java.lang.String r1, long r2, com.apple.android.music.common.viewmodel.FamilyViewModel r4, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.m0> r5) {
                r0 = this;
                r0.f42029d = r1
                r0.f42030e = r2
                r0.f42031f = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$m0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$m0
                long r2 = r6.f42030e
                com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r6.f42031f
                java.lang.String r1 = r6.f42029d
                r5 = r8
                r0.<init>(r1, r2, r4, r5)
                r0.f42028c = r7
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$m0 r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.m0) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f42027b
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2b
                if (r1 == r4) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                goto L1d
            L11:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L19:
                java.lang.Object r8 = r8.f42028c
                Qj.h r8 = (Qj.InterfaceC1833h) r8
            L1d:
                p020ai.r.b(r9)
                goto L6f
            L21:
                Qj.h r1 = r8.f42026a
                java.lang.Object r2 = r8.f42028c
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r9)
                goto L49
            L2b:
                p020ai.r.b(r9)
                java.lang.Object r9 = r8.f42028c
                r1 = r9
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.String r9 = r8.f42029d
                if (r9 == 0) goto L56
                Fb.v r2 = Fb.v.f4339a
                r8.f42028c = r1
                r8.f42026a = r1
                r8.f42027b = r4
                long r6 = r8.f42030e
                java.lang.Object r9 = r2.q(r6, r8, r9)
                if (r9 != r0) goto L48
                goto L6e
            L48:
                r2 = r1
            L49:
                r8.f42028c = r2
                r8.f42026a = r5
                r8.f42027b = r3
                java.lang.Object r8 = r1.emit(r9, r8)
                if (r8 != r0) goto L6f
                goto L6e
            L56:
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel r9 = r8.f42031f
                Pj.h r9 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r9)
                com.apple.android.music.common.viewmodel.a$c r1 = new com.apple.android.music.common.viewmodel.a$c
                r1.<init>()
                r8.f42028c = r5
                r8.f42027b = r2
                java.lang.Object r8 = r9.I(r1, r8)
                if (r8 != r0) goto L6f
            L6e:
                return r0
            L6f:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkAppleIDAvailability$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class C3515n extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f42033b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42034c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ChildAccount f42035d;

        public C3515n(kotlin.coroutines.Continuation r1, com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r2) {
                r0 = this;
                r0.f42035d = r2
                r2 = 3
                r0.<init>(r2, r1)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse> r2, java.lang.String r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.common.viewmodel.FamilyViewModel$n r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$n
                com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r1 = r1.f42035d
                r0.<init>(r4, r1)
                r0.f42033b = r2
                r0.f42034c = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f42032a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L34
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                Qj.h r7 = r6.f42033b
                java.lang.Object r1 = r6.f42034c
                java.lang.String r1 = (java.lang.String) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel$o r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$o
                com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r4 = r6.f42035d
                r5 = 0
                r3.<init>(r1, r4, r5)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r6.f42032a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.q(r7, r1, r6)
                if (r6 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$removeMemberFromFamily$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class n0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f42036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42037b;

        public n0(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.n0> r2) {
                r0 = this;
                r0.f42037b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$n0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$n0
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f42037b
                r1.<init>(r0, r3)
                r1.f42036a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f42036a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f42037b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkAppleIDAvailability$1$1", f = "FamilyViewModel.kt", l = {722, 722}, m = "invokeSuspend")
    public static final class C3516o extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42040c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ChildAccount f42041d;

        public C3516o(java.lang.String r1, com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r2, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.C3516o> r3) {
                r0 = this;
                r0.f42040c = r1
                r0.f42041d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$o r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$o
                java.lang.String r1 = r2.f42040c
                com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r2 = r2.f42041d
                r0.<init>(r1, r2, r4)
                r0.f42039b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$o r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.C3516o) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f42038a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L21
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r12)
                goto L51
            L10:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L18:
                java.lang.Object r1 = r11.f42039b
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r12)
                r10 = r11
                goto L45
            L21:
                p020ai.r.b(r12)
                java.lang.Object r12 = r11.f42039b
                r1 = r12
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.String r5 = r11.f42040c
                if (r5 == 0) goto L51
                Fb.v r4 = Fb.v.f4339a
                com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r12 = r11.f42041d
                java.lang.String r6 = r12.appleId
                java.lang.String r7 = r12.firstName
                java.lang.String r8 = r12.lastName
                java.lang.String r9 = r12.password
                r11.f42039b = r1
                r11.f42038a = r3
                r10 = r11
                java.lang.Object r12 = r4.d(r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L45
                goto L50
            L45:
                r11 = 0
                r10.f42039b = r11
                r10.f42038a = r2
                java.lang.Object r11 = r1.emit(r12, r10)
                if (r11 != r0) goto L51
            L50:
                return r0
            L51:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$retryOnICloudUnauthorized$1", f = "FamilyViewModel.kt", l = {1020}, m = "invokeSuspend")
    public static final class o0<T> extends p150gi.i implements p308oi.r<Qj.InterfaceC1833h<? super T>, java.lang.Throwable, java.lang.Long, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f42043b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ long f42044c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42045d;

        public o0(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.o0> r2) {
                r0 = this;
                r0.f42045d = r1
                r1 = 4
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.r
        public final java.lang.Object invoke(java.lang.Object r3, java.lang.Throwable r4, java.lang.Long r5, kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
                r2 = this;
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                java.lang.Throwable r4 = (java.lang.Throwable) r4
                java.lang.Number r5 = (java.lang.Number) r5
                long r0 = r5.longValue()
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                com.apple.android.music.common.viewmodel.FamilyViewModel$o0 r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$o0
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r2.f42045d
                r3.<init>(r2, r6)
                r3.f42043b = r4
                r3.f42044c = r0
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r2 = r3.invokeSuspend(r2)
                return r2
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f42042a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L40
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                java.lang.Throwable r8 = r7.f42043b
                long r3 = r7.f42044c
                r5 = 0
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 != 0) goto L47
                boolean r1 = r8 instanceof p400tb.g
                if (r1 == 0) goto L29
                tb.g r8 = (p400tb.g) r8
                goto L2a
            L29:
                r8 = 0
            L2a:
                if (r8 == 0) goto L47
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r7.f42045d
                boolean r8 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$isRejectedICloudToken(r1, r8)
                if (r8 != r2) goto L47
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                r7.f42042a = r2
                java.lang.Object r8 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$awaitICloudReauth(r1, r7)
                if (r8 != r0) goto L40
                return r0
            L40:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r7 = r8.booleanValue()
                goto L48
            L47:
                r7 = 0
            L48:
                java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
                return r7
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkAppleIDAvailability$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class C3517p extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f42046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42047b;

        public C3517p(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.C3517p> r2) {
                r0 = this;
                r0.f42047b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$p r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$p
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f42047b
                r1.<init>(r0, r3)
                r1.f42046a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f42046a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f42047b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendInvitation$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class p0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f42049b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42050c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42051d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42052e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f42053f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f42054g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42055h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42056j;

        public p0(kotlin.coroutines.Continuation r1, java.lang.String r2, java.lang.String r3, boolean r4, boolean r5, java.lang.String r6, com.apple.android.music.common.viewmodel.FamilyViewModel r7) {
                r0 = this;
                r0.f42051d = r2
                r0.f42052e = r3
                r0.f42053f = r4
                r0.f42054g = r5
                r0.f42055h = r6
                r0.f42056j = r7
                r2 = 3
                r0.<init>(r2, r1)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r9, java.lang.String r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
                r8 = this;
                Qj.h r9 = (Qj.InterfaceC1833h) r9
                r1 = r11
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel$p0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$p0
                java.lang.String r2 = r8.f42051d
                com.apple.android.music.common.viewmodel.FamilyViewModel r7 = r8.f42056j
                java.lang.String r3 = r8.f42052e
                boolean r4 = r8.f42053f
                boolean r5 = r8.f42054g
                java.lang.String r6 = r8.f42055h
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                r0.f42049b = r9
                r0.f42050c = r10
                kotlin.Unit r8 = kotlin.Unit.f62964a
                java.lang.Object r8 = r0.invokeSuspend(r8)
                return r8
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f42048a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r13)
                goto L3f
            Ld:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L15:
                p020ai.r.b(r13)
                Qj.h r13 = r12.f42049b
                java.lang.Object r1 = r12.f42050c
                r4 = r1
                java.lang.String r4 = (java.lang.String) r4
                com.apple.android.music.common.viewmodel.FamilyViewModel$q0 r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$q0
                com.apple.android.music.common.viewmodel.FamilyViewModel r10 = r12.f42056j
                java.lang.String r5 = r12.f42051d
                boolean r8 = r12.f42054g
                java.lang.String r9 = r12.f42055h
                java.lang.String r6 = r12.f42052e
                boolean r7 = r12.f42053f
                r11 = 0
                r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r12.f42048a = r2
                java.lang.Object r12 = com.apple.android.music.library3.Q0.q(r13, r1, r12)
                if (r12 != r0) goto L3f
                return r0
            L3f:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkEligibilityToOrganizeFamily$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class C3518q extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f42058b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42059c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42060d;

        public C3518q(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f42060d = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse> r2, java.lang.String r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.common.viewmodel.FamilyViewModel$q r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$q
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f42060d
                r0.<init>(r1, r4)
                r0.f42058b = r2
                r0.f42059c = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f42057a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L34
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                Qj.h r7 = r6.f42058b
                java.lang.Object r1 = r6.f42059c
                java.lang.String r1 = (java.lang.String) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel$r r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$r
                com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r6.f42060d
                r5 = 0
                r3.<init>(r4, r1, r5)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r6.f42057a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.q(r7, r1, r6)
                if (r6 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendInvitation$1$1", f = "FamilyViewModel.kt", l = {578, 578, 586}, m = "invokeSuspend")
    public static final class q0 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.InterfaceC1833h f42061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f42062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42063c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42064d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42065e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42066f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f42067g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ boolean f42068h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42069j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42070k;

        public q0(java.lang.String r1, java.lang.String r2, java.lang.String r3, boolean r4, boolean r5, java.lang.String r6, com.apple.android.music.common.viewmodel.FamilyViewModel r7, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.q0> r8) {
                r0 = this;
                r0.f42064d = r1
                r0.f42065e = r2
                r0.f42066f = r3
                r0.f42067g = r4
                r0.f42068h = r5
                r0.f42069j = r6
                r0.f42070k = r7
                r1 = 2
                r0.<init>(r1, r8)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
                r9 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$q0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$q0
                java.lang.String r6 = r9.f42069j
                com.apple.android.music.common.viewmodel.FamilyViewModel r7 = r9.f42070k
                java.lang.String r1 = r9.f42064d
                java.lang.String r2 = r9.f42065e
                java.lang.String r3 = r9.f42066f
                boolean r4 = r9.f42067g
                boolean r5 = r9.f42068h
                r8 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                r0.f42063c = r10
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$q0 r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.q0) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r14.f42062b
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2c
                if (r1 == r4) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                goto L1d
            L11:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L19:
                java.lang.Object r14 = r14.f42063c
                Qj.h r14 = (Qj.InterfaceC1833h) r14
            L1d:
                p020ai.r.b(r15)
                goto L7a
            L21:
                Qj.h r1 = r14.f42061a
                java.lang.Object r2 = r14.f42063c
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r15)
                r13 = r14
                goto L53
            L2c:
                p020ai.r.b(r15)
                java.lang.Object r15 = r14.f42063c
                r1 = r15
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.String r7 = r14.f42064d
                if (r7 == 0) goto L60
                Fb.v r6 = Fb.v.f4339a
                r14.f42063c = r1
                r14.f42061a = r1
                r14.f42062b = r4
                java.lang.String r8 = r14.f42065e
                boolean r11 = r14.f42068h
                java.lang.String r12 = r14.f42069j
                java.lang.String r9 = r14.f42066f
                boolean r10 = r14.f42067g
                r13 = r14
                java.lang.Object r15 = r6.r(r7, r8, r9, r10, r11, r12, r13)
                if (r15 != r0) goto L52
                goto L79
            L52:
                r2 = r1
            L53:
                r13.f42063c = r2
                r13.f42061a = r5
                r13.f42062b = r3
                java.lang.Object r14 = r1.emit(r15, r13)
                if (r14 != r0) goto L7a
                goto L79
            L60:
                r13 = r14
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel r14 = r13.f42070k
                Pj.h r14 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r14)
                com.apple.android.music.common.viewmodel.a$c r15 = new com.apple.android.music.common.viewmodel.a$c
                r15.<init>()
                r13.f42063c = r5
                r13.f42062b = r2
                java.lang.Object r14 = r14.I(r15, r13)
                if (r14 != r0) goto L7a
            L79:
                return r0
            L7a:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkEligibilityToOrganizeFamily$1$1", f = "FamilyViewModel.kt", l = {608, 607, 612}, m = "invokeSuspend")
    public static final class C3519r extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.InterfaceC1833h f42071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f42072b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42073c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42074d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42075e;

        public C3519r(com.apple.android.music.common.viewmodel.FamilyViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f42074d = r2
                r0.f42075e = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$r r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$r
                java.lang.String r1 = r2.f42074d
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r2.f42075e
                r0.<init>(r2, r1, r4)
                r0.f42073c = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$r r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.C3519r) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f42072b
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2b
                if (r1 == r4) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                goto L1d
            L11:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L19:
                java.lang.Object r6 = r6.f42073c
                Qj.h r6 = (Qj.InterfaceC1833h) r6
            L1d:
                p020ai.r.b(r7)
                goto L6d
            L21:
                Qj.h r1 = r6.f42071a
                java.lang.Object r2 = r6.f42073c
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r7)
                goto L47
            L2b:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f42073c
                r1 = r7
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.String r7 = r6.f42074d
                if (r7 == 0) goto L54
                Fb.v r2 = Fb.v.f4339a
                r6.f42073c = r1
                r6.f42071a = r1
                r6.f42072b = r4
                java.lang.Object r7 = r2.e(r7, r6)
                if (r7 != r0) goto L46
                goto L6c
            L46:
                r2 = r1
            L47:
                r6.f42073c = r2
                r6.f42071a = r5
                r6.f42072b = r3
                java.lang.Object r6 = r1.emit(r7, r6)
                if (r6 != r0) goto L6d
                goto L6c
            L54:
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel r7 = r6.f42075e
                Pj.h r7 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r7)
                com.apple.android.music.common.viewmodel.a$c r1 = new com.apple.android.music.common.viewmodel.a$c
                r1.<init>()
                r6.f42073c = r5
                r6.f42072b = r2
                java.lang.Object r6 = r7.I(r1, r6)
                if (r6 != r0) goto L6d
            L6c:
                return r0
            L6d:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendInvitation$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class r0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f42076a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42077b;

        public r0(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.r0> r2) {
                r0 = this;
                r0.f42077b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$r0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$r0
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f42077b
                r1.<init>(r0, r3)
                r1.f42076a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f42076a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f42077b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkEligibilityToOrganizeFamily$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class C3520s extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f42078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42079b;

        public C3520s(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.C3520s> r2) {
                r0 = this;
                r0.f42079b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$s r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$s
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f42079b
                r1.<init>(r0, r3)
                r1.f42078a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f42078a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f42079b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendTOS$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class s0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f42081b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42082c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42083d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42084e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42085f;

        public s0(com.apple.android.music.common.viewmodel.FamilyViewModel r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f42083d = r2
                r0.f42084e = r3
                r0.f42085f = r1
                r1 = 3
                r0.<init>(r1, r4)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse> r4, java.lang.String r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                r3 = this;
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                com.apple.android.music.common.viewmodel.FamilyViewModel$s0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$s0
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r3.f42085f
                java.lang.String r2 = r3.f42083d
                java.lang.String r3 = r3.f42084e
                r0.<init>(r1, r2, r3, r6)
                r0.f42081b = r4
                r0.f42082c = r5
                kotlin.Unit r3 = kotlin.Unit.f62964a
                java.lang.Object r3 = r0.invokeSuspend(r3)
                return r3
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f42080a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r10)
                goto L39
            Ld:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L15:
                p020ai.r.b(r10)
                Qj.h r10 = r9.f42081b
                java.lang.Object r1 = r9.f42082c
                r4 = r1
                java.lang.String r4 = (java.lang.String) r4
                com.apple.android.music.common.viewmodel.FamilyViewModel$t0 r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$t0
                com.apple.android.music.common.viewmodel.FamilyViewModel r7 = r9.f42085f
                java.lang.String r5 = r9.f42083d
                java.lang.String r6 = r9.f42084e
                r8 = 0
                r3.<init>(r4, r5, r6, r7, r8)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r9.f42080a = r2
                java.lang.Object r9 = com.apple.android.music.library3.Q0.q(r10, r1, r9)
                if (r9 != r0) goto L39
                return r0
            L39:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkIfICloudMember$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class C3521t extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f42087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42088c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42089d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42090e;

        public C3521t(com.apple.android.music.common.viewmodel.FamilyViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f42089d = r2
                r0.f42090e = r1
                r1 = 3
                r0.<init>(r1, r3)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse> r3, java.lang.String r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
                r2 = this;
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                com.apple.android.music.common.viewmodel.FamilyViewModel$t r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$t
                java.lang.String r1 = r2.f42089d
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r2.f42090e
                r0.<init>(r2, r1, r5)
                r0.f42087b = r3
                r0.f42088c = r4
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r2 = r0.invokeSuspend(r2)
                return r2
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f42086a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L36
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                Qj.h r8 = r7.f42087b
                java.lang.Object r1 = r7.f42088c
                java.lang.String r1 = (java.lang.String) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel$u r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$u
                com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r7.f42090e
                java.lang.String r5 = r7.f42089d
                r6 = 0
                r3.<init>(r4, r1, r5, r6)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r7.f42086a = r2
                java.lang.Object r7 = com.apple.android.music.library3.Q0.q(r8, r1, r7)
                if (r7 != r0) goto L36
                return r0
            L36:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendTOS$1$1", f = "FamilyViewModel.kt", l = {692, 692}, m = "invokeSuspend")
    public static final class t0 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42093c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42094d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42095e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42096f;

        public t0(java.lang.String r1, java.lang.String r2, java.lang.String r3, com.apple.android.music.common.viewmodel.FamilyViewModel r4, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.t0> r5) {
                r0 = this;
                r0.f42093c = r1
                r0.f42094d = r2
                r0.f42095e = r3
                r0.f42096f = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$t0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$t0
                java.lang.String r3 = r6.f42095e
                com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r6.f42096f
                java.lang.String r1 = r6.f42093c
                java.lang.String r2 = r6.f42094d
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.f42092b = r7
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$t0 r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.t0) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f42091a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L21
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r11)
                goto L51
            L10:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L18:
                java.lang.Object r1 = r10.f42092b
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r11)
                r9 = r10
                goto L45
            L21:
                p020ai.r.b(r11)
                java.lang.Object r11 = r10.f42092b
                r1 = r11
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.String r5 = r10.f42093c
                if (r5 == 0) goto L51
                Fb.v r4 = Fb.v.f4339a
                com.apple.android.music.common.viewmodel.FamilyViewModel r11 = r10.f42096f
                java.lang.String r8 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$getOrganizerStoreFront(r11)
                r10.f42092b = r1
                r10.f42091a = r3
                java.lang.String r6 = r10.f42094d
                java.lang.String r7 = r10.f42095e
                r9 = r10
                java.lang.Object r11 = r4.s(r5, r6, r7, r8, r9)
                if (r11 != r0) goto L45
                goto L50
            L45:
                r10 = 0
                r9.f42092b = r10
                r9.f42091a = r2
                java.lang.Object r10 = r1.emit(r11, r9)
                if (r10 != r0) goto L51
            L50:
                return r0
            L51:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkIfICloudMember$1$1", f = "FamilyViewModel.kt", l = {657, 657, 660}, m = "invokeSuspend")
    public static final class C3522u extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.InterfaceC1833h f42097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f42098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42099c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42100d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42101e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42102f;

        public C3522u(com.apple.android.music.common.viewmodel.FamilyViewModel r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f42100d = r2
                r0.f42101e = r3
                r0.f42102f = r1
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$u r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$u
                java.lang.String r1 = r3.f42101e
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r3.f42102f
                java.lang.String r3 = r3.f42100d
                r0.<init>(r2, r3, r1, r5)
                r0.f42099c = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$u r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.C3522u) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f42098b
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2b
                if (r1 == r4) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                goto L1d
            L11:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L19:
                java.lang.Object r6 = r6.f42099c
                Qj.h r6 = (Qj.InterfaceC1833h) r6
            L1d:
                p020ai.r.b(r7)
                goto L6f
            L21:
                Qj.h r1 = r6.f42097a
                java.lang.Object r2 = r6.f42099c
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r7)
                goto L49
            L2b:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f42099c
                r1 = r7
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.String r7 = r6.f42100d
                if (r7 == 0) goto L56
                Fb.v r2 = Fb.v.f4339a
                r6.f42099c = r1
                r6.f42097a = r1
                r6.f42098b = r4
                java.lang.String r4 = r6.f42101e
                java.lang.Object r7 = r2.f(r7, r4, r6)
                if (r7 != r0) goto L48
                goto L6e
            L48:
                r2 = r1
            L49:
                r6.f42099c = r2
                r6.f42097a = r5
                r6.f42098b = r3
                java.lang.Object r6 = r1.emit(r7, r6)
                if (r6 != r0) goto L6f
                goto L6e
            L56:
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel r7 = r6.f42102f
                Pj.h r7 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r7)
                com.apple.android.music.common.viewmodel.a$c r1 = new com.apple.android.music.common.viewmodel.a$c
                r1.<init>()
                r6.f42099c = r5
                r6.f42098b = r2
                java.lang.Object r6 = r7.I(r1, r6)
                if (r6 != r0) goto L6f
            L6e:
                return r0
            L6f:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendTOS$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class u0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f42103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42104b;

        public u0(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.u0> r2) {
                r0 = this;
                r0.f42104b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$u0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$u0
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f42104b
                r1.<init>(r0, r3)
                r1.f42103a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f42103a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f42104b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkIfICloudMember$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class C3523v extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f42105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42106b;

        public C3523v(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.C3523v> r2) {
                r0 = this;
                r0.f42106b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$v r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$v
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f42106b
                r1.<init>(r0, r3)
                r1.f42105a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f42105a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f42106b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$special$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class v0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, kotlin.Unit, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f42108b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42109c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42110d;

        public v0(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f42110d = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r2, kotlin.Unit r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.common.viewmodel.FamilyViewModel$v0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$v0
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f42110d
                r0.<init>(r1, r4)
                r0.f42108b = r2
                r0.f42109c = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f42107a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L37
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                Qj.h r7 = r6.f42108b
                java.lang.Object r1 = r6.f42109c
                kotlin.Unit r1 = (kotlin.Unit) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r6.f42110d
                Qj.g r3 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$getICloudLoginToken(r1)
                com.apple.android.music.common.viewmodel.FamilyViewModel$J r4 = new com.apple.android.music.common.viewmodel.FamilyViewModel$J
                r5 = 0
                r4.<init>(r1, r5)
                Rj.k r1 = com.apple.android.music.library3.Q0.H(r3, r4)
                r6.f42107a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.q(r7, r1, r6)
                if (r6 != r0) goto L37
                return r0
            L37:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$w, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkSubscriptionStatus$1", f = "FamilyViewModel.kt", l = {352}, m = "invokeSuspend")
    public static final class C3524w extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f42112b;

        public C3524w(boolean r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.C3524w> r2) {
                r0 = this;
                r0.f42112b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$w r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$w
                boolean r0 = r0.f42112b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$w r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.C3524w) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f42111a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L26
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Qb.a r4 = Qb.a.f15781a
                r3.f42111a = r2
                boolean r1 = r3.f42112b
                r2 = 2
                java.lang.Object r3 = Qb.a.d(r4, r1, r3, r2)
                if (r3 != r0) goto L26
                return r0
            L26:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$special$$inlined$flatMapLatest$2", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class w0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse>, java.lang.Long, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f42114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42115c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42116d;

        public w0(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f42116d = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse> r2, java.lang.Long r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.common.viewmodel.FamilyViewModel$w0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$w0
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f42116d
                r0.<init>(r1, r4)
                r0.f42114b = r2
                r0.f42115c = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f42113a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L32
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                Qj.h r7 = r6.f42114b
                java.lang.Object r1 = r6.f42115c
                java.lang.Number r1 = (java.lang.Number) r1
                long r3 = r1.longValue()
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r6.f42116d
                r5 = 0
                Qj.g r1 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$fetchSharedPaymentDetails(r1, r3, r5)
                r6.f42113a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.q(r7, r1, r6)
                if (r6 != r0) goto L32
                return r0
            L32:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$x, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel", f = "FamilyViewModel.kt", l = {1065, 1066}, m = "cleanupOnAccountChange")
    public static final class C3525x extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.common.viewmodel.FamilyViewModel f42117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42119c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f42120d;

        public C3525x(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.C3525x> r2) {
                r0 = this;
                r0.f42119c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f42118b = r2
                int r2 = r1.f42120d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f42120d = r2
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r1.f42119c
                java.lang.Object r1 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$cleanupOnAccountChange(r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$updateFamilyMember$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class x0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f42122b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42123c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember f42124d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42125e;

        public x0(kotlin.coroutines.Continuation r1, com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r2, com.apple.android.music.common.viewmodel.FamilyViewModel r3) {
                r0 = this;
                r0.f42124d = r2
                r0.f42125e = r3
                r2 = 3
                r0.<init>(r2, r1)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r3, java.lang.String r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
                r2 = this;
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                com.apple.android.music.common.viewmodel.FamilyViewModel$x0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$x0
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r1 = r2.f42124d
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r2.f42125e
                r0.<init>(r5, r1, r2)
                r0.f42122b = r3
                r0.f42123c = r4
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r2 = r0.invokeSuspend(r2)
                return r2
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f42121a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L36
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                Qj.h r8 = r7.f42122b
                java.lang.Object r1 = r7.f42123c
                java.lang.String r1 = (java.lang.String) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel$y0 r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$y0
                com.apple.android.music.common.viewmodel.FamilyViewModel r4 = r7.f42125e
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r5 = r7.f42124d
                r6 = 0
                r3.<init>(r1, r5, r4, r6)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r7.f42121a = r2
                java.lang.Object r7 = com.apple.android.music.library3.Q0.q(r8, r1, r7)
                if (r7 != r0) goto L36
                return r0
            L36:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$y, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createChildAccount$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class C3526y extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse>, java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f42127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42128c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42129d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ChildAccount f42130e;

        public C3526y(kotlin.coroutines.Continuation r1, com.apple.android.music.common.viewmodel.FamilyViewModel r2, com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r3) {
                r0 = this;
                r0.f42129d = r2
                r0.f42130e = r3
                r2 = 3
                r0.<init>(r2, r1)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse> r3, java.lang.String r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
                r2 = this;
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                com.apple.android.music.common.viewmodel.FamilyViewModel$y r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$y
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r2.f42129d
                com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r2 = r2.f42130e
                r0.<init>(r5, r1, r2)
                r0.f42127b = r3
                r0.f42128c = r4
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r2 = r0.invokeSuspend(r2)
                return r2
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f42126a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L36
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                Qj.h r8 = r7.f42127b
                java.lang.Object r1 = r7.f42128c
                java.lang.String r1 = (java.lang.String) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel$z r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$z
                com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r4 = r7.f42130e
                com.apple.android.music.common.viewmodel.FamilyViewModel r5 = r7.f42129d
                r6 = 0
                r3.<init>(r1, r5, r4, r6)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r7.f42126a = r2
                java.lang.Object r7 = com.apple.android.music.library3.Q0.q(r8, r1, r7)
                if (r7 != r0) goto L36
                return r0
            L36:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$updateFamilyMember$1$1", f = "FamilyViewModel.kt", l = {417, 417, 421}, m = "invokeSuspend")
    public static final class y0 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.InterfaceC1833h f42131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f42132b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42133c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42134d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember f42135e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42136f;

        public y0(java.lang.String r1, com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r2, com.apple.android.music.common.viewmodel.FamilyViewModel r3, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.y0> r4) {
                r0 = this;
                r0.f42134d = r1
                r0.f42135e = r2
                r0.f42136f = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$y0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$y0
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r1 = r3.f42135e
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r3.f42136f
                java.lang.String r3 = r3.f42134d
                r0.<init>(r3, r1, r2, r5)
                r0.f42133c = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$y0 r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.y0) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f42132b
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2b
                if (r1 == r4) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                goto L1d
            L11:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L19:
                java.lang.Object r9 = r9.f42133c
                Qj.h r9 = (Qj.InterfaceC1833h) r9
            L1d:
                p020ai.r.b(r10)
                goto L7e
            L21:
                Qj.h r1 = r9.f42131a
                java.lang.Object r2 = r9.f42133c
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r10)
                goto L58
            L2b:
                p020ai.r.b(r10)
                java.lang.Object r10 = r9.f42133c
                r1 = r10
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.String r10 = r9.f42134d
                if (r10 == 0) goto L65
                Fb.v r2 = Fb.v.f4339a
                gk.c$a r6 = gk.AbstractC5005c.f58899d
                r6.getClass()
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember$Companion r7 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember.Companion
                bk.c r7 = r7.serializer()
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r8 = r9.f42135e
                java.lang.String r6 = r6.d(r7, r8)
                r9.f42133c = r1
                r9.f42131a = r1
                r9.f42132b = r4
                java.lang.Object r10 = r2.t(r10, r6, r9)
                if (r10 != r0) goto L57
                goto L7d
            L57:
                r2 = r1
            L58:
                r9.f42133c = r2
                r9.f42131a = r5
                r9.f42132b = r3
                java.lang.Object r9 = r1.emit(r10, r9)
                if (r9 != r0) goto L7e
                goto L7d
            L65:
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                com.apple.android.music.common.viewmodel.FamilyViewModel r10 = r9.f42136f
                Pj.h r10 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r10)
                com.apple.android.music.common.viewmodel.a$c r1 = new com.apple.android.music.common.viewmodel.a$c
                r1.<init>()
                r9.f42133c = r5
                r9.f42132b = r2
                java.lang.Object r9 = r10.I(r1, r9)
                if (r9 != r0) goto L7e
            L7d:
                return r0
            L7e:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$z, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createChildAccount$1$1", f = "FamilyViewModel.kt", l = {816, 815, 820}, m = "invokeSuspend")
    public static final class C3527z extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.InterfaceC1833h f42137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f42138b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42139c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42140d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42141e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ChildAccount f42142f;

        public C3527z(java.lang.String r1, com.apple.android.music.common.viewmodel.FamilyViewModel r2, com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r3, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.C3527z> r4) {
                r0 = this;
                r0.f42140d = r1
                r0.f42141e = r2
                r0.f42142f = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.android.music.common.viewmodel.FamilyViewModel$z r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$z
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r3.f42141e
                com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r2 = r3.f42142f
                java.lang.String r3 = r3.f42140d
                r0.<init>(r3, r1, r2, r5)
                r0.f42139c = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.viewmodel.FamilyViewModel$z r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.C3527z) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f42138b
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2b
                if (r1 == r4) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                goto L1d
            L11:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L19:
                java.lang.Object r9 = r9.f42139c
                Qj.h r9 = (Qj.InterfaceC1833h) r9
            L1d:
                p020ai.r.b(r10)
                goto L80
            L21:
                Qj.h r1 = r9.f42137a
                java.lang.Object r2 = r9.f42139c
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r10)
                goto L5c
            L2b:
                p020ai.r.b(r10)
                java.lang.Object r10 = r9.f42139c
                r1 = r10
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                com.apple.android.music.common.viewmodel.FamilyViewModel r10 = r9.f42141e
                java.lang.String r6 = r9.f42140d
                if (r6 == 0) goto L69
                Fb.v r2 = Fb.v.f4339a
                gk.c r10 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$getJson$p(r10)
                r10.getClass()
                com.apple.android.music.storeapi.model.responses.icloud.ChildAccount$Companion r7 = com.apple.android.music.storeapi.model.responses.icloud.ChildAccount.Companion
                bk.c r7 = r7.serializer()
                com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r8 = r9.f42142f
                java.lang.String r10 = r10.d(r7, r8)
                r9.f42139c = r1
                r9.f42137a = r1
                r9.f42138b = r4
                java.lang.Object r10 = r2.g(r6, r10, r9)
                if (r10 != r0) goto L5b
                goto L7f
            L5b:
                r2 = r1
            L5c:
                r9.f42139c = r2
                r9.f42137a = r5
                r9.f42138b = r3
                java.lang.Object r9 = r1.emit(r10, r9)
                if (r9 != r0) goto L80
                goto L7f
            L69:
                com.apple.android.music.common.viewmodel.FamilyViewModel.access$getTAG$cp()
                Pj.h r10 = com.apple.android.music.common.viewmodel.FamilyViewModel.access$get_icloudUIError$p(r10)
                com.apple.android.music.common.viewmodel.a$c r1 = new com.apple.android.music.common.viewmodel.a$c
                r1.<init>()
                r9.f42139c = r5
                r9.f42138b = r2
                java.lang.Object r9 = r10.I(r1, r9)
                if (r9 != r0) goto L80
            L7f:
                return r0
            L80:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$updateFamilyMember$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class z0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f42143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f42144b;

        public z0(com.apple.android.music.common.viewmodel.FamilyViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.viewmodel.FamilyViewModel.z0> r2) {
                r0 = this;
                r0.f42144b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.common.viewmodel.FamilyViewModel$z0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$z0
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.f42144b
                r1.<init>(r0, r3)
                r1.f42143a = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Throwable r2 = r1.f42143a
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.f42144b
                r1.handleCommonError(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    static {
            com.apple.android.music.common.viewmodel.FamilyViewModel$b r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$b
            r0.<init>()
            com.apple.android.music.common.viewmodel.FamilyViewModel.Companion = r0
            return
    }

    public FamilyViewModel(android.app.Application r6) {
            r5 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r6, r0)
            r5.<init>(r6)
            K.f1 r6 = new K.f1
            r0 = 4
            r6.<init>(r0)
            gk.r r6 = gk.s.a(r6)
            r5.json = r6
            java.lang.String r6 = "https://support.apple.com/kb/HT201060"
            r5.BAG_VALUE_FAMILY_SETUP_LEARN_MORE = r6
            java.lang.String r6 = "https://support.apple.com/kb/ht201080"
            r5.BAG_VALUE_CHILDTRANSFER_LEARN_MORE = r6
            Zj.c r6 = Zj.d.a()
            r5.icloudLoginMutex = r6
            Zj.c r6 = Zj.d.a()
            r5.icloudReAuthMutex = r6
            r6 = 1
            r0 = 0
            r1 = 0
            r2 = 6
            Qj.o0 r6 = Qj.q0.b(r6, r0, r1, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r6.a(r0)
            r5._refreshFamilyMemberDetailsFlow = r6
            r0 = -2
            Pj.c r0 = Pj.k.a(r0, r2, r1)
            r5._icloudUIError = r0
            Qj.c r0 = com.apple.android.music.library3.Q0.D(r0)
            r5.icloudUIError = r0
            u3.a r0 = androidx.lifecycle.c0.a(r5)
            com.apple.android.music.common.viewmodel.FamilyViewModel$a r2 = new com.apple.android.music.common.viewmodel.FamilyViewModel$a
            r2.<init>(r5, r1)
            r3 = 3
            Nj.C1699g.c(r0, r1, r1, r2, r3)
            com.apple.android.music.common.viewmodel.FamilyViewModel$v0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$v0
            r0.<init>(r5, r1)
            Rj.k r6 = com.apple.android.music.library3.Q0.H(r6, r0)
            Xj.b r0 = Xj.b.f26480b
            Qj.g r6 = com.apple.android.music.library3.Q0.z(r6, r0)
            Qj.g r6 = r5.retryOnICloudUnauthorized(r6)
            com.apple.android.music.common.viewmodel.FamilyViewModel$I r2 = new com.apple.android.music.common.viewmodel.FamilyViewModel$I
            r2.<init>(r5, r1)
            Qj.z r4 = new Qj.z
            r4.<init>(r6, r2)
            u3.a r6 = androidx.lifecycle.c0.a(r5)
            Qj.w0 r2 = Qj.u0.a.a(r3)
            Qj.l0 r6 = com.apple.android.music.library3.Q0.E(r4, r6, r2, r1)
            r5.familyMemberDetailsFlow = r6
            com.apple.android.music.common.viewmodel.FamilyViewModel$h0 r6 = new com.apple.android.music.common.viewmodel.FamilyViewModel$h0
            r6.<init>(r5, r1)
            Qj.m0 r2 = new Qj.m0
            r2.<init>(r6)
            Qj.g r6 = com.apple.android.music.library3.Q0.o(r2)
            r5.organizerDsidFlow = r6
            com.apple.android.music.common.viewmodel.FamilyViewModel$w0 r2 = new com.apple.android.music.common.viewmodel.FamilyViewModel$w0
            r2.<init>(r5, r1)
            Rj.k r6 = com.apple.android.music.library3.Q0.H(r6, r2)
            Qj.g r6 = com.apple.android.music.library3.Q0.z(r6, r0)
            u3.a r2 = androidx.lifecycle.c0.a(r5)
            Qj.w0 r4 = Qj.u0.a.a(r3)
            Qj.l0 r6 = com.apple.android.music.library3.Q0.E(r6, r2, r4, r1)
            r5.sharedPaymentDetailsFlow = r6
            com.apple.android.music.common.viewmodel.FamilyViewModel$a0 r6 = new com.apple.android.music.common.viewmodel.FamilyViewModel$a0
            r2 = 2
            r6.<init>(r2, r1)
            Qj.m0 r2 = new Qj.m0
            r2.<init>(r6)
            Qj.g r6 = com.apple.android.music.library3.Q0.z(r2, r0)
            com.apple.android.music.common.viewmodel.FamilyViewModel$b0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$b0
            r0.<init>(r3, r1)
            Qj.z r1 = new Qj.z
            r1.<init>(r6, r0)
            r5.isRestrictedAccountFlow = r1
            return
    }

    public static /* synthetic */ kotlin.Unit a(gk.g r0) {
            kotlin.Unit r0 = json$lambda$0(r0)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$awaitICloudReauth(com.apple.android.music.common.viewmodel.FamilyViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.awaitICloudReauth(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$cleanupOnAccountChange(com.apple.android.music.common.viewmodel.FamilyViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.cleanupOnAccountChange(r1)
            return r0
    }

    public static final /* synthetic */ Qj.InterfaceC1832g access$fetchSharedPaymentDetails(com.apple.android.music.common.viewmodel.FamilyViewModel r0, long r1, com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r3) {
            Qj.g r0 = r0.fetchSharedPaymentDetails(r1, r3)
            return r0
    }

    public static final /* synthetic */ Qj.InterfaceC1832g access$getICloudLoginToken(com.apple.android.music.common.viewmodel.FamilyViewModel r0) {
            Qj.g r0 = r0.getICloudLoginToken()
            return r0
    }

    public static final /* synthetic */ Zj.a access$getIcloudLoginMutex$p(com.apple.android.music.common.viewmodel.FamilyViewModel r0) {
            Zj.a r0 = r0.icloudLoginMutex
            return r0
    }

    public static final /* synthetic */ gk.AbstractC5005c access$getJson$p(com.apple.android.music.common.viewmodel.FamilyViewModel r0) {
            gk.c r0 = r0.json
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getOrganizerStoreFront(com.apple.android.music.common.viewmodel.FamilyViewModel r0) {
            java.lang.String r0 = r0.getOrganizerStoreFront()
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.common.viewmodel.FamilyViewModel.TAG
            return r0
    }

    public static final /* synthetic */ Pj.h access$get_icloudUIError$p(com.apple.android.music.common.viewmodel.FamilyViewModel r0) {
            Pj.h<com.apple.android.music.common.viewmodel.a> r0 = r0._icloudUIError
            return r0
    }

    public static final /* synthetic */ Qj.i0 access$get_refreshFamilyMemberDetailsFlow$p(com.apple.android.music.common.viewmodel.FamilyViewModel r0) {
            Qj.i0<kotlin.Unit> r0 = r0._refreshFamilyMemberDetailsFlow
            return r0
    }

    public static final /* synthetic */ boolean access$isRejectedICloudToken(com.apple.android.music.common.viewmodel.FamilyViewModel r0, p400tb.g r1) {
            boolean r0 = r0.isRejectedICloudToken(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$performICloudReauth(com.apple.android.music.common.viewmodel.FamilyViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.performICloudReauth(r1)
            return r0
    }

    private final java.lang.Object awaitICloudReauth(kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
            r7 = this;
            boolean r0 = r8 instanceof com.apple.android.music.common.viewmodel.FamilyViewModel.C3510i
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.common.viewmodel.FamilyViewModel$i r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.C3510i) r0
            int r1 = r0.f41998e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f41998e = r1
            goto L18
        L13:
            com.apple.android.music.common.viewmodel.FamilyViewModel$i r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$i
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f41996c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f41998e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r8)
            return r8
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            Zj.a r7 = r0.f41995b
            com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r0.f41994a
            p020ai.r.b(r8)
            r8 = r7
            r7 = r2
            goto L4e
        L3c:
            p020ai.r.b(r8)
            Zj.a r8 = r7.icloudReAuthMutex
            r0.f41994a = r7
            r0.f41995b = r8
            r0.f41998e = r4
            java.lang.Object r2 = r8.a(r0)
            if (r2 != r1) goto L4e
            goto L7f
        L4e:
            r2 = 0
            Nj.N<java.lang.Boolean> r4 = r7.icloudReAuthDeferred     // Catch: java.lang.Throwable -> L5e
            if (r4 == 0) goto L60
            boolean r5 = r4.isActive()     // Catch: java.lang.Throwable -> L5e
            if (r5 == 0) goto L5a
            goto L5b
        L5a:
            r4 = r2
        L5b:
            if (r4 == 0) goto L60
            goto L70
        L5e:
            r7 = move-exception
            goto L81
        L60:
            u3.a r4 = androidx.lifecycle.c0.a(r7)     // Catch: java.lang.Throwable -> L5e
            com.apple.android.music.common.viewmodel.FamilyViewModel$j r5 = new com.apple.android.music.common.viewmodel.FamilyViewModel$j     // Catch: java.lang.Throwable -> L5e
            r5.<init>(r7, r2)     // Catch: java.lang.Throwable -> L5e
            r6 = 3
            Nj.O r4 = Nj.C1699g.a(r4, r2, r2, r5, r6)     // Catch: java.lang.Throwable -> L5e
            r7.icloudReAuthDeferred = r4     // Catch: java.lang.Throwable -> L5e
        L70:
            r8.b(r2)
            r0.f41994a = r2
            r0.f41995b = r2
            r0.f41998e = r3
            java.lang.Object r7 = r4.l(r0)
            if (r7 != r1) goto L80
        L7f:
            return r1
        L80:
            return r7
        L81:
            r8.b(r2)
            throw r7
    }

    private final java.lang.Object cleanupOnAccountChange(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r6 = this;
            boolean r0 = r7 instanceof com.apple.android.music.common.viewmodel.FamilyViewModel.C3525x
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.common.viewmodel.FamilyViewModel$x r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.C3525x) r0
            int r1 = r0.f42120d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f42120d = r1
            goto L18
        L13:
            com.apple.android.music.common.viewmodel.FamilyViewModel$x r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$x
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f42118b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f42120d
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3b
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            com.apple.android.music.common.viewmodel.FamilyViewModel r6 = r0.f42117a
            p020ai.r.b(r7)
            goto L76
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            com.apple.android.music.common.viewmodel.FamilyViewModel r6 = r0.f42117a
            p020ai.r.b(r7)
            goto L5e
        L3b:
            p020ai.r.b(r7)
            r6.organizerDsid = r5
            r7 = 0
            r6.maximumChildAge = r7
            ja.c r7 = p202ja.C5107c.f60731a
            r0.f42117a = r6
            r0.f42120d = r4
            r7.getClass()
            ja.E0 r7 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r2 = p202ja.C5107c.f60754q
            java.lang.Object r7 = r7.g(r2, r5, r0)
            if (r7 != r1) goto L59
            goto L5b
        L59:
            kotlin.Unit r7 = kotlin.Unit.f62964a
        L5b:
            if (r7 != r1) goto L5e
            goto L75
        L5e:
            ja.L0 r7 = p202ja.L0.f60507a
            r0.f42117a = r6
            r0.f42120d = r3
            ja.E0 r7 = p202ja.L0.a()
            O2.e$a<java.lang.String> r2 = p202ja.L0.f60516j
            java.lang.Object r7 = r7.g(r2, r5, r0)
            if (r7 != r1) goto L71
            goto L73
        L71:
            kotlin.Unit r7 = kotlin.Unit.f62964a
        L73:
            if (r7 != r1) goto L76
        L75:
            return r1
        L76:
            Qj.i0<kotlin.Unit> r6 = r6._refreshFamilyMemberDetailsFlow
            kotlin.Unit r7 = kotlin.Unit.f62964a
            r6.a(r7)
            return r7
    }

    private final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse> fetchSharedPaymentDetails(long r8, com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r10) {
            r7 = this;
            Qj.g<java.lang.Boolean> r0 = r7.isRestrictedAccountFlow
            com.apple.android.music.common.viewmodel.FamilyViewModel$K r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$K
            r6 = 0
            r4 = r7
            r2 = r8
            r5 = r10
            r1.<init>(r2, r4, r5, r6)
            Rj.k r7 = com.apple.android.music.library3.Q0.H(r0, r1)
            Qj.g r7 = r4.retryOnICloudUnauthorized(r7)
            com.apple.android.music.common.viewmodel.FamilyViewModel$N r8 = new com.apple.android.music.common.viewmodel.FamilyViewModel$N
            r9 = 0
            r8.<init>(r4, r9)
            Qj.z r9 = new Qj.z
            r9.<init>(r7, r8)
            return r9
    }

    private final Qj.InterfaceC1832g<java.lang.String> getICloudLoginToken() {
            r2 = this;
            com.apple.android.music.common.viewmodel.FamilyViewModel$V r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$V
            r1 = 0
            r0.<init>(r2, r1)
            Qj.m0 r2 = new Qj.m0
            r2.<init>(r0)
            return r2
    }

    private final java.lang.String getOrganizerStoreFront() {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            java.util.Locale r1 = r1.locale
            kotlin.jvm.internal.l.d(r1)
            java.lang.String r1 = r1.getCountry()
            if (r1 == 0) goto L21
            int r0 = r1.length()
            if (r0 != 0) goto L20
            goto L21
        L20:
            return r1
        L21:
            java.lang.String r1 = "US"
            return r1
    }

    private final boolean isRejectedICloudToken(p400tb.g r4) {
            r3 = this;
            int r0 = r4.f76212a
            r1 = 401(0x191, float:5.62E-43)
            r2 = 0
            if (r0 == r1) goto L8
            return r2
        L8:
            java.lang.String r4 = r4.f76214c
            Y8.a r3 = r3.parseErrorFromBody(r4)
            if (r3 == 0) goto L15
            java.lang.Integer r3 = r3.a()
            goto L16
        L15:
            r3 = 0
        L16:
            if (r3 != 0) goto L19
            goto L21
        L19:
            int r4 = r3.intValue()
            r0 = 402(0x192, float:5.63E-43)
            if (r4 == r0) goto L2c
        L21:
            r4 = 1
            if (r3 != 0) goto L25
            goto L2b
        L25:
            int r3 = r3.intValue()
            if (r3 == r4) goto L2c
        L2b:
            return r4
        L2c:
            return r2
    }

    private static final kotlin.Unit json$lambda$0(gk.g r1) {
            java.lang.String r0 = "$this$Json"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1
            r1.f58912c = r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private final Qj.InterfaceC1832g<java.lang.String> loginToICloud(boolean r2, java.lang.String r3) {
            r1 = this;
            Qj.g r2 = r1.loginToICloudUnreported(r2, r3)
            com.apple.android.music.common.viewmodel.FamilyViewModel$f0 r3 = new com.apple.android.music.common.viewmodel.FamilyViewModel$f0
            r0 = 0
            r3.<init>(r1, r0)
            Qj.z r1 = new Qj.z
            r1.<init>(r2, r3)
            return r1
    }

    public static /* synthetic */ Qj.InterfaceC1832g loginToICloud$default(com.apple.android.music.common.viewmodel.FamilyViewModel r0, boolean r1, java.lang.String r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L5
            r1 = 0
        L5:
            r3 = r3 & 2
            if (r3 == 0) goto La
            r2 = 0
        La:
            Qj.g r0 = r0.loginToICloud(r1, r2)
            return r0
    }

    private final Qj.InterfaceC1832g<java.lang.String> loginToICloudUnreported(boolean r1, java.lang.String r2) {
            r0 = this;
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            r0.getClass()
            com.apple.android.music.common.viewmodel.FamilyViewModel$g0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$g0
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            Qj.m0 r1 = new Qj.m0
            r1.<init>(r0)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Qj.g r0 = com.apple.android.music.library3.Q0.z(r1, r0)
            return r0
    }

    public static /* synthetic */ Qj.InterfaceC1832g loginToICloudUnreported$default(com.apple.android.music.common.viewmodel.FamilyViewModel r0, boolean r1, java.lang.String r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L5
            r1 = 0
        L5:
            r3 = r3 & 2
            if (r3 == 0) goto La
            r2 = 0
        La:
            Qj.g r0 = r0.loginToICloudUnreported(r1, r2)
            return r0
    }

    private final java.lang.Object performICloudReauth(kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
            r8 = this;
            boolean r0 = r9 instanceof com.apple.android.music.common.viewmodel.FamilyViewModel.i0
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.common.viewmodel.FamilyViewModel$i0 r0 = (com.apple.android.music.common.viewmodel.FamilyViewModel.i0) r0
            int r1 = r0.f42002d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f42002d = r1
            goto L18
        L13:
            com.apple.android.music.common.viewmodel.FamilyViewModel$i0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$i0
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f42000b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f42002d
            r3 = 0
            r4 = 2
            r5 = 3
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L43
            if (r2 == r6) goto L3d
            if (r2 == r4) goto L37
            if (r2 != r5) goto L2f
            p020ai.r.b(r9)
            goto L92
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L3b
            goto L72
        L3b:
            r8 = move-exception
            goto L75
        L3d:
            com.apple.android.music.common.viewmodel.FamilyViewModel r8 = r0.f41999a
            p020ai.r.b(r9)
            goto L61
        L43:
            p020ai.r.b(r9)
            ja.c r9 = p202ja.C5107c.f60731a
            r0.f41999a = r8
            r0.f42002d = r6
            r9.getClass()
            ja.E0 r9 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r2 = p202ja.C5107c.f60754q
            java.lang.Object r9 = r9.g(r2, r7, r0)
            if (r9 != r1) goto L5c
            goto L5e
        L5c:
            kotlin.Unit r9 = kotlin.Unit.f62964a
        L5e:
            if (r9 != r1) goto L61
            goto L91
        L61:
            Qj.g r8 = loginToICloudUnreported$default(r8, r3, r7, r5, r7)     // Catch: java.lang.Throwable -> L3b
            com.apple.android.music.common.viewmodel.FamilyViewModel$j0<T> r9 = com.apple.android.music.common.viewmodel.FamilyViewModel.j0.f42005a     // Catch: java.lang.Throwable -> L3b
            r0.f41999a = r7     // Catch: java.lang.Throwable -> L3b
            r0.f42002d = r4     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r8 = r8.collect(r9, r0)     // Catch: java.lang.Throwable -> L3b
            if (r8 != r1) goto L72
            goto L91
        L72:
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3b
            goto L79
        L75:
            ai.q$a r8 = p020ai.r.a(r8)
        L79:
            p020ai.q.a(r8)
            ja.c r8 = p202ja.C5107c.f60731a
            r0.f41999a = r7
            r0.f42002d = r5
            r8.getClass()
            ja.E0 r8 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r9 = p202ja.C5107c.f60754q
            java.lang.Object r9 = r8.f(r9, r0)
            if (r9 != r1) goto L92
        L91:
            return r1
        L92:
            if (r9 == 0) goto L95
            r3 = r6
        L95:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r3)
            return r8
    }

    private final <T> Qj.InterfaceC1832g<T> retryOnICloudUnauthorized(Qj.InterfaceC1832g<? extends T> r3) {
            r2 = this;
            com.apple.android.music.common.viewmodel.FamilyViewModel$o0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$o0
            r1 = 0
            r0.<init>(r2, r1)
            Qj.C r2 = new Qj.C
            r2.<init>(r3, r0)
            return r2
    }

    public static /* synthetic */ Qj.InterfaceC1832g sendInvitation$default(com.apple.android.music.common.viewmodel.FamilyViewModel r1, java.lang.String r2, boolean r3, boolean r4, java.lang.String r5, java.lang.String r6, int r7, java.lang.Object r8) {
            r8 = r7 & 2
            r0 = 0
            if (r8 == 0) goto L6
            r3 = r0
        L6:
            r8 = r7 & 4
            if (r8 == 0) goto Lb
            r4 = r0
        Lb:
            r8 = r7 & 8
            r0 = 0
            if (r8 == 0) goto L11
            r5 = r0
        L11:
            r7 = r7 & 16
            if (r7 == 0) goto L16
            r6 = r0
        L16:
            Qj.g r1 = r1.sendInvitation(r2, r3, r4, r5, r6)
            return r1
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse> acceptInvitation(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "inviteCode"
            kotlin.jvm.internal.l.g(r4, r0)
            Qj.g r0 = r3.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$c r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$c
            r2 = 0
            r1.<init>(r3, r4, r2)
            Rj.k r4 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Qj.g r4 = com.apple.android.music.library3.Q0.z(r4, r0)
            Qj.g r4 = r3.retryOnICloudUnauthorized(r4)
            com.apple.android.music.common.viewmodel.FamilyViewModel$e r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$e
            r0.<init>(r3, r2)
            Qj.z r3 = new Qj.z
            r3.<init>(r4, r0)
            return r3
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> addMemberToFamily(java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.Boolean r17, boolean r18) {
            r11 = this;
            java.lang.String r0 = "appleId"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "password"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "appleIdForPurchases"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "appleIdForPurchasesPassword"
            kotlin.jvm.internal.l.g(r15, r0)
            java.lang.String r0 = "verificationToken"
            r7 = r16
            kotlin.jvm.internal.l.g(r7, r0)
            Qj.g r0 = r11.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$f r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$f
            r2 = 0
            r10 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r9 = r17
            r8 = r18
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            Rj.k r12 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r13 = Nj.Y.f13596a
            Xj.b r13 = Xj.b.f26480b
            Qj.g r12 = com.apple.android.music.library3.Q0.z(r12, r13)
            Qj.g r12 = r11.retryOnICloudUnauthorized(r12)
            com.apple.android.music.common.viewmodel.FamilyViewModel$h r13 = new com.apple.android.music.common.viewmodel.FamilyViewModel$h
            r14 = 0
            r13.<init>(r11, r14)
            Qj.z r11 = new Qj.z
            r11.<init>(r12, r13)
            return r11
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> cancelFamilyInvitation(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "cancelInviteForEmailID"
            kotlin.jvm.internal.l.g(r4, r0)
            Qj.g r0 = r3.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$k r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$k
            r2 = 0
            r1.<init>(r3, r4, r2)
            Rj.k r4 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Qj.g r4 = com.apple.android.music.library3.Q0.z(r4, r0)
            Qj.g r4 = r3.retryOnICloudUnauthorized(r4)
            com.apple.android.music.common.viewmodel.FamilyViewModel$m r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$m
            r0.<init>(r3, r2)
            Qj.z r3 = new Qj.z
            r3.<init>(r4, r0)
            return r3
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse> checkAppleIDAvailability(com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r4) {
            r3 = this;
            java.lang.String r0 = "account"
            kotlin.jvm.internal.l.g(r4, r0)
            Qj.g r0 = r3.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$n r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$n
            r2 = 0
            r1.<init>(r2, r4)
            Rj.k r4 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Qj.g r4 = com.apple.android.music.library3.Q0.z(r4, r0)
            Qj.g r4 = r3.retryOnICloudUnauthorized(r4)
            com.apple.android.music.common.viewmodel.FamilyViewModel$p r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$p
            r0.<init>(r3, r2)
            Qj.z r3 = new Qj.z
            r3.<init>(r4, r0)
            return r3
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse> checkEligibilityToOrganizeFamily() {
            r3 = this;
            Qj.g r0 = r3.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$q r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$q
            r2 = 0
            r1.<init>(r3, r2)
            Rj.k r0 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Qj.g r0 = com.apple.android.music.library3.Q0.z(r0, r1)
            Qj.g r0 = r3.retryOnICloudUnauthorized(r0)
            com.apple.android.music.common.viewmodel.FamilyViewModel$s r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$s
            r1.<init>(r3, r2)
            Qj.z r3 = new Qj.z
            r3.<init>(r0, r1)
            return r3
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse> checkIfICloudMember(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "emailId"
            kotlin.jvm.internal.l.g(r4, r0)
            Qj.g r0 = r3.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$t r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$t
            r2 = 0
            r1.<init>(r3, r4, r2)
            Rj.k r4 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Qj.g r4 = com.apple.android.music.library3.Q0.z(r4, r0)
            Qj.g r4 = r3.retryOnICloudUnauthorized(r4)
            com.apple.android.music.common.viewmodel.FamilyViewModel$v r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$v
            r0.<init>(r3, r2)
            Qj.z r3 = new Qj.z
            r3.<init>(r4, r0)
            return r3
    }

    public final void checkSubscriptionStatus(boolean r3) {
            r2 = this;
            u3.a r2 = androidx.lifecycle.c0.a(r2)
            com.apple.android.music.common.viewmodel.FamilyViewModel$w r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$w
            r1 = 0
            r0.<init>(r3, r1)
            r3 = 3
            Nj.C1699g.c(r2, r1, r1, r0, r3)
            return
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse> createChildAccount(com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r4) {
            r3 = this;
            java.lang.String r0 = "childAccount"
            kotlin.jvm.internal.l.g(r4, r0)
            Qj.g r0 = r3.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$y r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$y
            r2 = 0
            r1.<init>(r2, r3, r4)
            Rj.k r4 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Qj.g r4 = com.apple.android.music.library3.Q0.z(r4, r0)
            Qj.g r4 = r3.retryOnICloudUnauthorized(r4)
            com.apple.android.music.common.viewmodel.FamilyViewModel$A r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$A
            r0.<init>(r3, r2)
            Qj.z r3 = new Qj.z
            r3.<init>(r4, r0)
            return r3
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse> createFamilyIfEligible() {
            r3 = this;
            Qj.g r0 = r3.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$B r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$B
            r2 = 0
            r1.<init>(r3, r2)
            Rj.k r0 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Qj.g r0 = com.apple.android.music.library3.Q0.z(r0, r1)
            Qj.g r0 = r3.retryOnICloudUnauthorized(r0)
            com.apple.android.music.common.viewmodel.FamilyViewModel$D r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$D
            r1.<init>(r3, r2)
            Qj.z r3 = new Qj.z
            r3.<init>(r0, r1)
            return r3
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse> declineInvitation(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "inviteCode"
            kotlin.jvm.internal.l.g(r4, r0)
            Qj.g r0 = r3.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$E r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$E
            r2 = 0
            r1.<init>(r3, r4, r2)
            Rj.k r4 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Qj.g r4 = com.apple.android.music.library3.Q0.z(r4, r0)
            Qj.g r4 = r3.retryOnICloudUnauthorized(r4)
            com.apple.android.music.common.viewmodel.FamilyViewModel$G r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$G
            r0.<init>(r3, r2)
            Qj.z r3 = new Qj.z
            r3.<init>(r4, r0)
            return r3
    }

    public final java.lang.String getBAG_VALUE_CHILDTRANSFER_LEARN_MORE() {
            r0 = this;
            java.lang.String r0 = r0.BAG_VALUE_CHILDTRANSFER_LEARN_MORE
            return r0
    }

    public final java.lang.String getBAG_VALUE_FAMILY_SETUP_LEARN_MORE() {
            r0 = this;
            java.lang.String r0 = r0.BAG_VALUE_FAMILY_SETUP_LEARN_MORE
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.icloud.ChildAccount getChildAccountToCreate() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r0 = r0.childAccountToCreate
            return r0
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse> getChildSecurityQuestions() {
            r3 = this;
            Qj.g r0 = r3.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$P r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$P
            r2 = 0
            r1.<init>(r3, r2)
            Rj.k r0 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Qj.g r0 = com.apple.android.music.library3.Q0.z(r0, r1)
            Qj.g r0 = r3.retryOnICloudUnauthorized(r0)
            com.apple.android.music.common.viewmodel.FamilyViewModel$R r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$R
            r1.<init>(r3, r2)
            Qj.z r3 = new Qj.z
            r3.<init>(r0, r1)
            return r3
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse> getCreateChildTermsAndConditions(com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest r4, java.util.Map<java.lang.String, java.lang.String> r5) {
            r3 = this;
            java.lang.String r0 = "tosData"
            kotlin.jvm.internal.l.g(r4, r0)
            Qj.g r0 = r3.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$S r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$S
            r2 = 0
            r1.<init>(r2, r3, r4, r5)
            Rj.k r4 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r5 = Nj.Y.f13596a
            Xj.b r5 = Xj.b.f26480b
            Qj.g r4 = com.apple.android.music.library3.Q0.z(r4, r5)
            Qj.g r4 = r3.retryOnICloudUnauthorized(r4)
            com.apple.android.music.common.viewmodel.FamilyViewModel$U r5 = new com.apple.android.music.common.viewmodel.FamilyViewModel$U
            r5.<init>(r3, r2)
            Qj.z r3 = new Qj.z
            r3.<init>(r4, r5)
            return r3
    }

    public final Qj.x0<com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> getFamilyMemberDetailsFlow() {
            r0 = this;
            Qj.x0<com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> r0 = r0.familyMemberDetailsFlow
            return r0
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.common.viewmodel.a> getIcloudUIError() {
            r0 = this;
            Qj.g<com.apple.android.music.common.viewmodel.a> r0 = r0.icloudUIError
            return r0
    }

    public final int getMaximumChildAge() {
            r0 = this;
            int r0 = r0.maximumChildAge
            return r0
    }

    public final java.lang.Long getOrganizerDsid() {
            r0 = this;
            java.lang.Long r0 = r0.organizerDsid
            return r0
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse> getParentalDisclosure(com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest r4) {
            r3 = this;
            java.lang.String r0 = "tosData"
            kotlin.jvm.internal.l.g(r4, r0)
            Qj.g r0 = r3.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$W r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$W
            r2 = 0
            r1.<init>(r2, r3, r4)
            Rj.k r4 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Qj.g r4 = com.apple.android.music.library3.Q0.z(r4, r0)
            Qj.g r4 = r3.retryOnICloudUnauthorized(r4)
            com.apple.android.music.common.viewmodel.FamilyViewModel$Y r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$Y
            r0.<init>(r3, r2)
            Qj.z r3 = new Qj.z
            r3.<init>(r4, r0)
            return r3
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse> getSharedPaymentDetailsFlow() {
            r0 = this;
            Qj.g<com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse> r0 = r0.sharedPaymentDetailsFlow
            return r0
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse> getSharedPaymentDetailsWithUserAction(long r1, com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction r3) {
            r0 = this;
            Qj.g r0 = r0.fetchSharedPaymentDetails(r1, r3)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Qj.g r0 = com.apple.android.music.library3.Q0.z(r0, r1)
            return r0
    }

    public final void handleCommonError(java.lang.Throwable r5) {
            r4 = this;
            java.lang.String r0 = "throwable"
            kotlin.jvm.internal.l.g(r5, r0)
            boolean r0 = r5 instanceof p400tb.g
            if (r0 != 0) goto Lb
            goto L110
        Lb:
            r0 = r5
            tb.g r0 = (p400tb.g) r0
            java.lang.String r1 = r0.f76214c
            Y8.a r1 = r4.parseErrorFromBody(r1)
            r5.toString()
            r5 = 0
            r2 = 401(0x191, float:5.62E-43)
            int r0 = r0.f76212a
            if (r0 == r2) goto Ld3
            r2 = 409(0x199, float:5.73E-43)
            if (r0 == r2) goto La5
            r2 = 422(0x1a6, float:5.91E-43)
            if (r0 == r2) goto L5c
            r2 = 500(0x1f4, float:7.0E-43)
            if (r0 == r2) goto L31
            r2 = 503(0x1f7, float:7.05E-43)
            if (r0 == r2) goto L31
        L2e:
            r0 = r5
            goto L101
        L31:
            com.apple.android.music.common.viewmodel.a$g r0 = new com.apple.android.music.common.viewmodel.a$g
            if (r1 == 0) goto L3a
            java.lang.String r2 = r1.c()
            goto L3b
        L3a:
            r2 = r5
        L3b:
            if (r1 == 0) goto L42
            java.lang.String r3 = r1.b()
            goto L43
        L42:
            r3 = r5
        L43:
            r0.<init>(r2, r3, r1)
            if (r1 == 0) goto L4d
            java.lang.String r2 = r1.c()
            goto L4e
        L4d:
            r2 = r5
        L4e:
            if (r2 != 0) goto L101
            if (r1 == 0) goto L57
            java.lang.String r1 = r1.b()
            goto L58
        L57:
            r1 = r5
        L58:
            if (r1 == 0) goto L2e
            goto L101
        L5c:
            if (r1 == 0) goto L63
            java.lang.Integer r0 = r1.a()
            goto L64
        L63:
            r0 = r5
        L64:
            if (r0 != 0) goto L67
            goto L7e
        L67:
            int r0 = r0.intValue()
            r2 = 40
            if (r0 != r2) goto L7e
            com.apple.android.music.common.viewmodel.a$b r0 = new com.apple.android.music.common.viewmodel.a$b
            java.lang.String r2 = r1.c()
            java.lang.String r3 = r1.b()
            r0.<init>(r2, r3, r1)
            goto L101
        L7e:
            com.apple.android.music.common.viewmodel.a$g r0 = new com.apple.android.music.common.viewmodel.a$g
            if (r1 == 0) goto L88
            java.lang.String r2 = r1.c()
            if (r2 != 0) goto L98
        L88:
            android.app.Application r2 = r4.getApplication()
            r3 = 2132019075(0x7f140783, float:1.9676475E38)
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "getString(...)"
            kotlin.jvm.internal.l.f(r2, r3)
        L98:
            if (r1 == 0) goto L9f
            java.lang.String r3 = r1.b()
            goto La0
        L9f:
            r3 = r5
        La0:
            r0.<init>(r2, r3, r1)
            goto L101
        La5:
            if (r1 == 0) goto Lac
            java.lang.Integer r0 = r1.a()
            goto Lad
        Lac:
            r0 = r5
        Lad:
            if (r0 != 0) goto Lb0
            goto Lbd
        Lb0:
            int r0 = r0.intValue()
            r2 = 2
            if (r0 != r2) goto Lbd
            com.apple.android.music.common.viewmodel.a$d r0 = new com.apple.android.music.common.viewmodel.a$d
            r0.<init>(r1)
            goto L101
        Lbd:
            com.apple.android.music.common.viewmodel.a$g r0 = new com.apple.android.music.common.viewmodel.a$g
            if (r1 == 0) goto Lc6
            java.lang.String r2 = r1.c()
            goto Lc7
        Lc6:
            r2 = r5
        Lc7:
            if (r1 == 0) goto Lce
            java.lang.String r3 = r1.b()
            goto Lcf
        Lce:
            r3 = r5
        Lcf:
            r0.<init>(r2, r3, r1)
            goto L101
        Ld3:
            if (r1 == 0) goto Lda
            java.lang.Integer r0 = r1.a()
            goto Ldb
        Lda:
            r0 = r5
        Ldb:
            if (r0 != 0) goto Lde
            goto Lec
        Lde:
            int r2 = r0.intValue()
            r3 = 402(0x192, float:5.63E-43)
            if (r2 != r3) goto Lec
            com.apple.android.music.common.viewmodel.a$a r0 = new com.apple.android.music.common.viewmodel.a$a
            r0.<init>(r1)
            goto L101
        Lec:
            if (r0 != 0) goto Lef
            goto Lfc
        Lef:
            int r0 = r0.intValue()
            r2 = 1
            if (r0 != r2) goto Lfc
            com.apple.android.music.common.viewmodel.a$h r0 = new com.apple.android.music.common.viewmodel.a$h
            r0.<init>(r1)
            goto L101
        Lfc:
            com.apple.android.music.common.viewmodel.a$e r0 = new com.apple.android.music.common.viewmodel.a$e
            r0.<init>(r1)
        L101:
            if (r0 == 0) goto L110
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.common.viewmodel.FamilyViewModel$Z r2 = new com.apple.android.music.common.viewmodel.FamilyViewModel$Z
            r2.<init>(r4, r0, r5)
            r4 = 3
            Nj.C1699g.c(r1, r5, r5, r2, r4)
        L110:
            return
    }

    public final boolean isCVVValidation(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "SMS"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L12
            java.lang.String r0 = "Push"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L12
            r0 = 1
            return r0
        L12:
            r0 = 0
            return r0
    }

    public final Qj.InterfaceC1832g<java.lang.Boolean> isRestrictedAccountFlow() {
            r0 = this;
            Qj.g<java.lang.Boolean> r0 = r0.isRestrictedAccountFlow
            return r0
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse> leaveFamily() {
            r3 = this;
            Qj.g r0 = r3.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$c0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$c0
            r2 = 0
            r1.<init>(r3, r2)
            Rj.k r0 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Qj.g r0 = com.apple.android.music.library3.Q0.z(r0, r1)
            Qj.g r0 = r3.retryOnICloudUnauthorized(r0)
            com.apple.android.music.common.viewmodel.FamilyViewModel$e0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$e0
            r1.<init>(r3, r2)
            Qj.z r3 = new Qj.z
            r3.<init>(r0, r1)
            return r3
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r1 = this;
            super.onCleared()
            r0 = 0
            r1.childAccountToCreate = r0
            return
    }

    public final Y8.a parseErrorFromBody(java.lang.String r3) {
            r2 = this;
            r2 = 0
            if (r3 != 0) goto L4
            return r2
        L4:
            com.google.gson.Gson r0 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L12
            r0.<init>()     // Catch: java.lang.Exception -> L12
            java.lang.Class<Y8.a> r1 = Y8.a.class
            java.lang.Object r3 = r0.fromJson(r3, r1)     // Catch: java.lang.Exception -> L12
            Y8.a r3 = (Y8.a) r3     // Catch: java.lang.Exception -> L12
            return r3
        L12:
            return r2
    }

    public final void refreshFamilyMemberDetails() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.common.viewmodel.FamilyViewModel$k0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$k0
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> removeMemberFromFamily(long r4) {
            r3 = this;
            Qj.g r0 = r3.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$l0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$l0
            r2 = 0
            r1.<init>(r2, r4, r3)
            Rj.k r4 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r5 = Nj.Y.f13596a
            Xj.b r5 = Xj.b.f26480b
            Qj.g r4 = com.apple.android.music.library3.Q0.z(r4, r5)
            Qj.g r4 = r3.retryOnICloudUnauthorized(r4)
            com.apple.android.music.common.viewmodel.FamilyViewModel$n0 r5 = new com.apple.android.music.common.viewmodel.FamilyViewModel$n0
            r5.<init>(r3, r2)
            Qj.z r3 = new Qj.z
            r3.<init>(r4, r5)
            return r3
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> sendInvitation(java.lang.String r10, boolean r11, boolean r12, java.lang.String r13, java.lang.String r14) {
            r9 = this;
            java.lang.String r0 = "emailId"
            kotlin.jvm.internal.l.g(r10, r0)
            Qj.g r0 = r9.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$p0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$p0
            r2 = 0
            r8 = r9
            r3 = r10
            r6 = r11
            r5 = r12
            r7 = r13
            r4 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            Rj.k r9 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r10 = Nj.Y.f13596a
            Xj.b r10 = Xj.b.f26480b
            Qj.g r9 = com.apple.android.music.library3.Q0.z(r9, r10)
            Qj.g r9 = r8.retryOnICloudUnauthorized(r9)
            com.apple.android.music.common.viewmodel.FamilyViewModel$r0 r10 = new com.apple.android.music.common.viewmodel.FamilyViewModel$r0
            r11 = 0
            r10.<init>(r8, r11)
            Qj.z r11 = new Qj.z
            r11.<init>(r9, r10)
            return r11
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse> sendTOS(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            java.lang.String r0 = "emailId"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "tosVersion"
            kotlin.jvm.internal.l.g(r5, r0)
            Qj.g r0 = r3.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$s0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$s0
            r2 = 0
            r1.<init>(r3, r4, r5, r2)
            Rj.k r4 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r5 = Nj.Y.f13596a
            Xj.b r5 = Xj.b.f26480b
            Qj.g r4 = com.apple.android.music.library3.Q0.z(r4, r5)
            Qj.g r4 = r3.retryOnICloudUnauthorized(r4)
            com.apple.android.music.common.viewmodel.FamilyViewModel$u0 r5 = new com.apple.android.music.common.viewmodel.FamilyViewModel$u0
            r5.<init>(r3, r2)
            Qj.z r3 = new Qj.z
            r3.<init>(r4, r5)
            return r3
    }

    public final void setChildAccountToCreate(com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r1) {
            r0 = this;
            r0.childAccountToCreate = r1
            return
    }

    public final void setMaximumChildAge(int r1) {
            r0 = this;
            r0.maximumChildAge = r1
            return
    }

    public final void setOrganizerDsid(java.lang.Long r1) {
            r0 = this;
            r0.organizerDsid = r1
            return
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse> updateFamilyMember(com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r4) {
            r3 = this;
            java.lang.String r0 = "familyMember"
            kotlin.jvm.internal.l.g(r4, r0)
            Qj.g r0 = r3.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$x0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$x0
            r2 = 0
            r1.<init>(r2, r4, r3)
            Rj.k r4 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Qj.g r4 = com.apple.android.music.library3.Q0.z(r4, r0)
            Qj.g r4 = r3.retryOnICloudUnauthorized(r4)
            com.apple.android.music.common.viewmodel.FamilyViewModel$z0 r0 = new com.apple.android.music.common.viewmodel.FamilyViewModel$z0
            r0.<init>(r3, r2)
            Qj.z r3 = new Qj.z
            r3.<init>(r4, r0)
            return r3
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse> validateAppleId(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            java.lang.String r0 = "appleId"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "password"
            kotlin.jvm.internal.l.g(r5, r0)
            Qj.g r0 = r3.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$A0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$A0
            r2 = 0
            r1.<init>(r3, r4, r5, r2)
            Rj.k r4 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r5 = Nj.Y.f13596a
            Xj.b r5 = Xj.b.f26480b
            Qj.g r4 = com.apple.android.music.library3.Q0.z(r4, r5)
            Qj.g r4 = r3.retryOnICloudUnauthorized(r4)
            com.apple.android.music.common.viewmodel.FamilyViewModel$C0 r5 = new com.apple.android.music.common.viewmodel.FamilyViewModel$C0
            r5.<init>(r3, r2)
            Qj.z r3 = new Qj.z
            r3.<init>(r4, r5)
            return r3
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse> verifyCVV(com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r4, java.lang.String r5) {
            r3 = this;
            java.lang.String r0 = "iTunesAccountPaymentInfo"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "cvv"
            kotlin.jvm.internal.l.g(r5, r0)
            Qj.g r0 = r3.getICloudLoginToken()
            com.apple.android.music.common.viewmodel.FamilyViewModel$D0 r1 = new com.apple.android.music.common.viewmodel.FamilyViewModel$D0
            r2 = 0
            r1.<init>(r2, r4, r5, r3)
            Rj.k r4 = com.apple.android.music.library3.Q0.H(r0, r1)
            Xj.c r5 = Nj.Y.f13596a
            Xj.b r5 = Xj.b.f26480b
            Qj.g r4 = com.apple.android.music.library3.Q0.z(r4, r5)
            Qj.g r4 = r3.retryOnICloudUnauthorized(r4)
            com.apple.android.music.common.viewmodel.FamilyViewModel$F0 r5 = new com.apple.android.music.common.viewmodel.FamilyViewModel$F0
            r5.<init>(r3, r2)
            Qj.z r3 = new Qj.z
            r3.<init>(r4, r5)
            return r3
    }
}
