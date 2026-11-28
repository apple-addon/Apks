.class public final Lcom/apple/android/music/common/viewmodel/FamilyViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/viewmodel/FamilyViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0003\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u0008\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0007\u0018\u0000 \u00b1\u00012\u00020\u0001:\u0002\u00b2\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\'\u0010\u000c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J%\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\n2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010\u001d\u001a\u00020\u001c\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0015\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\n\u00a2\u0006\u0004\u0008\"\u0010#J\u001d\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010$\u001a\u00020\u0013\u00a2\u0006\u0004\u0008%\u0010&J\u001d\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010\'\u001a\u00020\u0006\u00a2\u0006\u0004\u0008(\u0010)J\u001d\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\n2\u0006\u0010*\u001a\u00020\u0013\u00a2\u0006\u0004\u0008,\u0010&J\u001b\u0010.\u001a\u0008\u0012\u0004\u0012\u00020-0\n2\u0006\u0010*\u001a\u00020\u0013\u00a2\u0006\u0004\u0008.\u0010&JI\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010/\u001a\u00020\u00132\u0008\u0008\u0002\u00100\u001a\u00020\u000e2\u0008\u0008\u0002\u00101\u001a\u00020\u000e2\n\u0008\u0002\u00102\u001a\u0004\u0018\u00010\u00132\n\u0008\u0002\u00103\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u00084\u00105J\u0015\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060\n\u00a2\u0006\u0004\u00087\u0010#J\u0015\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080\n\u00a2\u0006\u0004\u00089\u0010#J\u001d\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0\n2\u0006\u0010/\u001a\u00020\u0013\u00a2\u0006\u0004\u0008;\u0010&J\u001b\u0010?\u001a\u0008\u0012\u0004\u0012\u00020>0\n2\u0006\u0010=\u001a\u00020<\u00a2\u0006\u0004\u0008?\u0010@J%\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0\n2\u0006\u0010/\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\u0013\u00a2\u0006\u0004\u0008B\u0010CJ\u001b\u0010G\u001a\u0008\u0012\u0004\u0012\u00020F0\n2\u0006\u0010E\u001a\u00020D\u00a2\u0006\u0004\u0008G\u0010HJ\u0015\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0\n\u00a2\u0006\u0004\u0008J\u0010#J3\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010M0\n2\u0006\u0010=\u001a\u00020<2\u0014\u0010L\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010K\u00a2\u0006\u0004\u0008N\u0010OJ\u001d\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Q0\n2\u0006\u0010P\u001a\u00020D\u00a2\u0006\u0004\u0008R\u0010HJO\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010S\u001a\u00020\u00132\u0006\u0010T\u001a\u00020\u00132\u0006\u0010U\u001a\u00020\u00132\u0006\u0010V\u001a\u00020\u00132\u0006\u0010W\u001a\u00020\u00132\u0008\u0010X\u001a\u0004\u0018\u00010\u000e2\u0006\u0010Y\u001a\u00020\u000e\u00a2\u0006\u0004\u0008Z\u0010[J%\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\\0\n2\u0006\u0010S\u001a\u00020\u00132\u0006\u0010T\u001a\u00020\u0013\u00a2\u0006\u0004\u0008]\u0010CJ\r\u0010^\u001a\u00020\u0010\u00a2\u0006\u0004\u0008^\u0010_J\u0015\u0010b\u001a\u00020\u00102\u0006\u0010a\u001a\u00020`\u00a2\u0006\u0004\u0008b\u0010cJ\u0019\u0010f\u001a\u0004\u0018\u00010e2\u0008\u0010d\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u0008f\u0010gJ\u000f\u0010h\u001a\u00020\u0010H\u0014\u00a2\u0006\u0004\u0008h\u0010_J\u0017\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\nH\u0002\u00a2\u0006\u0004\u0008i\u0010#J-\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\n2\u0008\u0008\u0002\u0010j\u001a\u00020\u000e2\n\u0008\u0002\u0010k\u001a\u0004\u0018\u00010\u0013H\u0002\u00a2\u0006\u0004\u0008l\u0010mJ-\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\n2\u0008\u0008\u0002\u0010j\u001a\u00020\u000e2\n\u0008\u0002\u0010k\u001a\u0004\u0018\u00010\u0013H\u0002\u00a2\u0006\u0004\u0008n\u0010mJ)\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010o\u001a\u00020\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0002\u00a2\u0006\u0004\u0008p\u0010\rJ\u000f\u0010q\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008q\u0010rJ\u0010\u0010s\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0004\u0008s\u0010tJ\u0010\u0010u\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0004\u0008u\u0010tJ%\u0010w\u001a\u0008\u0012\u0004\u0012\u00028\u00000\n\"\u0004\u0008\u0000\u0010v*\u0008\u0012\u0004\u0012\u00028\u00000\nH\u0002\u00a2\u0006\u0004\u0008w\u0010xJ\u0013\u0010z\u001a\u00020\u000e*\u00020yH\u0002\u00a2\u0006\u0004\u0008z\u0010{J\u0010\u0010|\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0004\u0008|\u0010tR\u0014\u0010~\u001a\u00020}8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008~\u0010\u007fR\u001e\u0010\u0080\u0001\u001a\u00020\u00138\u0006X\u0086D\u00a2\u0006\u000f\n\u0006\u0008\u0080\u0001\u0010\u0081\u0001\u001a\u0005\u0008\u0082\u0001\u0010rR\u001e\u0010\u0083\u0001\u001a\u00020\u00138\u0006X\u0086D\u00a2\u0006\u000f\n\u0006\u0008\u0083\u0001\u0010\u0081\u0001\u001a\u0005\u0008\u0084\u0001\u0010rR)\u0010o\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\u0008o\u0010\u0085\u0001\u001a\u0006\u0008\u0086\u0001\u0010\u0087\u0001\"\u0006\u0008\u0088\u0001\u0010\u0089\u0001R*\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u008b\u0001\u0010\u008c\u0001\u001a\u0006\u0008\u008d\u0001\u0010\u008e\u0001\"\u0006\u0008\u008f\u0001\u0010\u0090\u0001R+\u0010\u0091\u0001\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u0091\u0001\u0010\u0092\u0001\u001a\u0006\u0008\u0093\u0001\u0010\u0094\u0001\"\u0006\u0008\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009a\u0001\u0010\u0099\u0001R\"\u0010\u009c\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009c\u0001\u0010\u009d\u0001R\u001e\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100\u009e\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009f\u0001\u0010\u00a0\u0001R\u001f\u0010\u00a3\u0001\u001a\n\u0012\u0005\u0012\u00030\u00a2\u00010\u00a1\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00a3\u0001\u0010\u00a4\u0001R\"\u0010\u00a5\u0001\u001a\t\u0012\u0005\u0012\u00030\u00a2\u00010\n8\u0006\u00a2\u0006\u000f\n\u0006\u0008\u00a5\u0001\u0010\u00a6\u0001\u001a\u0005\u0008\u00a7\u0001\u0010#R%\u0010\u00a9\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u00a8\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00a9\u0001\u0010\u00aa\u0001\u001a\u0006\u0008\u00ab\u0001\u0010\u00ac\u0001R\u001d\u0010\u00ad\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00ad\u0001\u0010\u00a6\u0001R#\u0010\u00ae\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006\u00a2\u0006\u000f\n\u0006\u0008\u00ae\u0001\u0010\u00a6\u0001\u001a\u0005\u0008\u00af\u0001\u0010#R#\u0010\u00b0\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n8\u0006\u00a2\u0006\u000f\n\u0006\u0008\u00b0\u0001\u0010\u00a6\u0001\u001a\u0005\u0008\u00b0\u0001\u0010#\u00a8\u0006\u00b3\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "dsid",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;",
        "userAction",
        "LQj/g;",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;",
        "getSharedPaymentDetailsWithUserAction",
        "(JLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;)LQj/g;",
        "",
        "forceCheck",
        "",
        "checkSubscriptionStatus",
        "(Z)V",
        "",
        "verificationType",
        "isCVVValidation",
        "(Ljava/lang/String;)Z",
        "iTunesAccountPaymentInfo",
        "cvv",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/VerifyCVVResponse;",
        "verifyCVV",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;Ljava/lang/String;)LQj/g;",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
        "familyMember",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;",
        "updateFamilyMember",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)LQj/g;",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/LeaveFamilyResponse;",
        "leaveFamily",
        "()LQj/g;",
        "cancelInviteForEmailID",
        "cancelFamilyInvitation",
        "(Ljava/lang/String;)LQj/g;",
        "familyMemberDsid",
        "removeMemberFromFamily",
        "(J)LQj/g;",
        "inviteCode",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse;",
        "acceptInvitation",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;",
        "declineInvitation",
        "emailId",
        "isResend",
        "isAskToBuy",
        "membershipStatus",
        "cvvVerificationToken",
        "sendInvitation",
        "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)LQj/g;",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse;",
        "checkEligibilityToOrganizeFamily",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse;",
        "createFamilyIfEligible",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;",
        "checkIfICloudMember",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;",
        "tosData",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse;",
        "getParentalDisclosure",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;)LQj/g;",
        "tosVersion",
        "sendTOS",
        "(Ljava/lang/String;Ljava/lang/String;)LQj/g;",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;",
        "account",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse;",
        "checkAppleIDAvailability",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)LQj/g;",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/SecurityQuestionsResponse;",
        "getChildSecurityQuestions",
        "",
        "params",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;",
        "getCreateChildTermsAndConditions",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;Ljava/util/Map;)LQj/g;",
        "childAccount",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse;",
        "createChildAccount",
        "appleId",
        "password",
        "appleIdForPurchases",
        "appleIdForPurchasesPassword",
        "verificationToken",
        "hasAskToBuyEnabled",
        "mandateAskToBuy",
        "addMemberToFamily",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)LQj/g;",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse;",
        "validateAppleId",
        "refreshFamilyMemberDetails",
        "()V",
        "",
        "throwable",
        "handleCommonError",
        "(Ljava/lang/Throwable;)V",
        "body",
        "LY8/a;",
        "parseErrorFromBody",
        "(Ljava/lang/String;)LY8/a;",
        "onCleared",
        "getICloudLoginToken",
        "isSignInComplete",
        "passwordString",
        "loginToICloud",
        "(ZLjava/lang/String;)LQj/g;",
        "loginToICloudUnreported",
        "organizerDsid",
        "fetchSharedPaymentDetails",
        "getOrganizerStoreFront",
        "()Ljava/lang/String;",
        "awaitICloudReauth",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "performICloudReauth",
        "T",
        "retryOnICloudUnauthorized",
        "(LQj/g;)LQj/g;",
        "Ltb/g;",
        "isRejectedICloudToken",
        "(Ltb/g;)Z",
        "cleanupOnAccountChange",
        "Lgk/c;",
        "json",
        "Lgk/c;",
        "BAG_VALUE_FAMILY_SETUP_LEARN_MORE",
        "Ljava/lang/String;",
        "getBAG_VALUE_FAMILY_SETUP_LEARN_MORE",
        "BAG_VALUE_CHILDTRANSFER_LEARN_MORE",
        "getBAG_VALUE_CHILDTRANSFER_LEARN_MORE",
        "Ljava/lang/Long;",
        "getOrganizerDsid",
        "()Ljava/lang/Long;",
        "setOrganizerDsid",
        "(Ljava/lang/Long;)V",
        "",
        "maximumChildAge",
        "I",
        "getMaximumChildAge",
        "()I",
        "setMaximumChildAge",
        "(I)V",
        "childAccountToCreate",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;",
        "getChildAccountToCreate",
        "()Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;",
        "setChildAccountToCreate",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)V",
        "LZj/a;",
        "icloudLoginMutex",
        "LZj/a;",
        "icloudReAuthMutex",
        "LNj/N;",
        "icloudReAuthDeferred",
        "LNj/N;",
        "LQj/i0;",
        "_refreshFamilyMemberDetailsFlow",
        "LQj/i0;",
        "LPj/h;",
        "Lcom/apple/android/music/common/viewmodel/a;",
        "_icloudUIError",
        "LPj/h;",
        "icloudUIError",
        "LQj/g;",
        "getIcloudUIError",
        "LQj/x0;",
        "familyMemberDetailsFlow",
        "LQj/x0;",
        "getFamilyMemberDetailsFlow",
        "()LQj/x0;",
        "organizerDsidFlow",
        "sharedPaymentDetailsFlow",
        "getSharedPaymentDetailsFlow",
        "isRestrictedAccountFlow",
        "Companion",
        "b",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/common/viewmodel/FamilyViewModel$b;

.field public static final ICLOUD_VERIFICATIONTYPE_PUSH:Ljava/lang/String; = "Push"

.field public static final ICLOUD_VERIFICATIONTYPE_SKIP:Ljava/lang/String; = "SKIP"

.field public static final ICLOUD_VERIFICATIONTYPE_SMS:Ljava/lang/String; = "SMS"

.field private static final TAG:Ljava/lang/String; = "FamilyViewModel"


# instance fields
.field private final BAG_VALUE_CHILDTRANSFER_LEARN_MORE:Ljava/lang/String;

.field private final BAG_VALUE_FAMILY_SETUP_LEARN_MORE:Ljava/lang/String;

.field private final _icloudUIError:LPj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/h<",
            "Lcom/apple/android/music/common/viewmodel/a;",
            ">;"
        }
    .end annotation
.end field

.field private final _refreshFamilyMemberDetailsFlow:LQj/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/i0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private childAccountToCreate:Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

.field private final familyMemberDetailsFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;",
            ">;"
        }
    .end annotation
.end field

.field private final icloudLoginMutex:LZj/a;

.field private icloudReAuthDeferred:LNj/N;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LNj/N<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final icloudReAuthMutex:LZj/a;

.field private final icloudUIError:LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/g<",
            "Lcom/apple/android/music/common/viewmodel/a;",
            ">;"
        }
    .end annotation
.end field

.field private final isRestrictedAccountFlow:LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/g<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final json:Lgk/c;

.field private maximumChildAge:I

.field private organizerDsid:Ljava/lang/Long;

.field private final organizerDsidFlow:LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/g<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private final sharedPaymentDetailsFlow:LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->Companion:Lcom/apple/android/music/common/viewmodel/FamilyViewModel$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 5

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, LK/f1;

    .line 10
    .line 11
    const/4 v0, 0x4

    .line 12
    invoke-direct {p1, v0}, LK/f1;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Lgk/s;->a(Loi/l;)Lgk/r;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->json:Lgk/c;

    .line 20
    .line 21
    const-string p1, "https://support.apple.com/kb/HT201060"

    .line 22
    .line 23
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->BAG_VALUE_FAMILY_SETUP_LEARN_MORE:Ljava/lang/String;

    .line 24
    .line 25
    const-string p1, "https://support.apple.com/kb/ht201080"

    .line 26
    .line 27
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->BAG_VALUE_CHILDTRANSFER_LEARN_MORE:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->icloudLoginMutex:LZj/a;

    .line 34
    .line 35
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->icloudReAuthMutex:LZj/a;

    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    const/4 v0, 0x0

    .line 43
    const/4 v1, 0x0

    .line 44
    const/4 v2, 0x6

    .line 45
    invoke-static {p1, v0, v1, v2}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    invoke-virtual {p1, v0}, LQj/o0;->a(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->_refreshFamilyMemberDetailsFlow:LQj/i0;

    .line 55
    .line 56
    const/4 v0, -0x2

    .line 57
    invoke-static {v0, v2, v1}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iput-object v0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->_icloudUIError:LPj/h;

    .line 62
    .line 63
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->D(LPj/v;)LQj/c;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iput-object v0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->icloudUIError:LQj/g;

    .line 68
    .line 69
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    new-instance v2, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a;

    .line 74
    .line 75
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 76
    .line 77
    .line 78
    const/4 v3, 0x3

    .line 79
    invoke-static {v0, v1, v1, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 80
    .line 81
    .line 82
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$v0;

    .line 83
    .line 84
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$v0;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 85
    .line 86
    .line 87
    invoke-static {p1, v0}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    sget-object v0, LXj/b;->b:LXj/b;

    .line 92
    .line 93
    invoke-static {p1, v0}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    new-instance v2, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$I;

    .line 102
    .line 103
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$I;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 104
    .line 105
    .line 106
    new-instance v4, LQj/z;

    .line 107
    .line 108
    invoke-direct {v4, p1, v2}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 109
    .line 110
    .line 111
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-static {v3}, LQj/u0$a;->a(I)LQj/w0;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-static {v4, p1, v2, v1}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->familyMemberDetailsFlow:LQj/x0;

    .line 124
    .line 125
    new-instance p1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h0;

    .line 126
    .line 127
    invoke-direct {p1, p0, v1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h0;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 128
    .line 129
    .line 130
    new-instance v2, LQj/m0;

    .line 131
    .line 132
    invoke-direct {v2, p1}, LQj/m0;-><init>(Loi/p;)V

    .line 133
    .line 134
    .line 135
    invoke-static {v2}, Lcom/apple/android/music/library3/Q0;->o(LQj/g;)LQj/g;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->organizerDsidFlow:LQj/g;

    .line 140
    .line 141
    new-instance v2, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$w0;

    .line 142
    .line 143
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$w0;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 144
    .line 145
    .line 146
    invoke-static {p1, v2}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-static {p1, v0}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    invoke-static {v3}, LQj/u0$a;->a(I)LQj/w0;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    invoke-static {p1, v2, v4, v1}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->sharedPaymentDetailsFlow:LQj/g;

    .line 167
    .line 168
    new-instance p1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$a0;

    .line 169
    .line 170
    const/4 v2, 0x2

    .line 171
    invoke-direct {p1, v2, v1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 172
    .line 173
    .line 174
    new-instance v2, LQj/m0;

    .line 175
    .line 176
    invoke-direct {v2, p1}, LQj/m0;-><init>(Loi/p;)V

    .line 177
    .line 178
    .line 179
    invoke-static {v2, v0}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$b0;

    .line 184
    .line 185
    invoke-direct {v0, v3, v1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 186
    .line 187
    .line 188
    new-instance v1, LQj/z;

    .line 189
    .line 190
    invoke-direct {v1, p1, v0}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 191
    .line 192
    .line 193
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->isRestrictedAccountFlow:LQj/g;

    .line 194
    .line 195
    return-void
.end method

.method public static synthetic a(Lgk/g;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->json$lambda$0(Lgk/g;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$awaitICloudReauth(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->awaitICloudReauth(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$cleanupOnAccountChange(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->cleanupOnAccountChange(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$fetchSharedPaymentDetails(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;JLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;)LQj/g;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->fetchSharedPaymentDetails(JLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;)LQj/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getICloudLoginToken(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)LQj/g;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getIcloudLoginMutex$p(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)LZj/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->icloudLoginMutex:LZj/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getJson$p(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)Lgk/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->json:Lgk/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getOrganizerStoreFront(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getOrganizerStoreFront()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_icloudUIError$p(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)LPj/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->_icloudUIError:LPj/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_refreshFamilyMemberDetailsFlow$p(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)LQj/i0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->_refreshFamilyMemberDetailsFlow:LQj/i0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$isRejectedICloudToken(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Ltb/g;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->isRejectedICloudToken(Ltb/g;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$performICloudReauth(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->performICloudReauth(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final awaitICloudReauth(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-object p1

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i;->b:LZj/a;

    .line 52
    .line 53
    iget-object v2, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i;->a:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 54
    .line 55
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    move-object p1, p0

    .line 59
    move-object p0, v2

    .line 60
    goto :goto_1

    .line 61
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->icloudReAuthMutex:LZj/a;

    .line 65
    .line 66
    iput-object p0, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i;->a:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 67
    .line 68
    iput-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i;->b:LZj/a;

    .line 69
    .line 70
    iput v4, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i;->e:I

    .line 71
    .line 72
    invoke-interface {p1, v0}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    if-ne v2, v1, :cond_4

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_4
    :goto_1
    const/4 v2, 0x0

    .line 80
    :try_start_0
    iget-object v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->icloudReAuthDeferred:LNj/N;

    .line 81
    .line 82
    if-eqz v4, :cond_6

    .line 83
    .line 84
    invoke-interface {v4}, LNj/r0;->isActive()Z

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    if-eqz v5, :cond_5

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_5
    move-object v4, v2

    .line 92
    :goto_2
    if-eqz v4, :cond_6

    .line 93
    .line 94
    goto :goto_3

    .line 95
    :catchall_0
    move-exception p0

    .line 96
    goto :goto_5

    .line 97
    :cond_6
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    new-instance v5, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$j;

    .line 102
    .line 103
    invoke-direct {v5, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$j;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 104
    .line 105
    .line 106
    const/4 v6, 0x3

    .line 107
    invoke-static {v4, v2, v2, v5, v6}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    iput-object v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->icloudReAuthDeferred:LNj/N;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 112
    .line 113
    :goto_3
    invoke-interface {p1, v2}, LZj/a;->b(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    iput-object v2, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i;->a:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 117
    .line 118
    iput-object v2, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i;->b:LZj/a;

    .line 119
    .line 120
    iput v3, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i;->e:I

    .line 121
    .line 122
    invoke-interface {v4, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    if-ne p0, v1, :cond_7

    .line 127
    .line 128
    :goto_4
    return-object v1

    .line 129
    :cond_7
    return-object p0

    .line 130
    :goto_5
    invoke-interface {p1, v2}, LZj/a;->b(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    throw p0
.end method

.method private final cleanupOnAccountChange(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x;->d:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v4, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x;->a:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 41
    .line 42
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_5

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x;->a:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 55
    .line 56
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iput-object v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->organizerDsid:Ljava/lang/Long;

    .line 64
    .line 65
    const/4 p1, 0x0

    .line 66
    iput p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->maximumChildAge:I

    .line 67
    .line 68
    sget-object p1, Lja/c;->a:Lja/c;

    .line 69
    .line 70
    iput-object p0, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x;->a:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 71
    .line 72
    iput v4, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x;->d:I

    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    sget-object v2, Lja/c;->q:LO2/e$a;

    .line 82
    .line 83
    invoke-virtual {p1, v2, v5, v0}, Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-ne p1, v1, :cond_4

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    :goto_1
    if-ne p1, v1, :cond_5

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_5
    :goto_2
    sget-object p1, Lja/L0;->a:Lja/L0;

    .line 96
    .line 97
    iput-object p0, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x;->a:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 98
    .line 99
    iput v3, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x;->d:I

    .line 100
    .line 101
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    sget-object v2, Lja/L0;->j:LO2/e$a;

    .line 106
    .line 107
    invoke-virtual {p1, v2, v5, v0}, Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    if-ne p1, v1, :cond_6

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 115
    .line 116
    :goto_3
    if-ne p1, v1, :cond_7

    .line 117
    .line 118
    :goto_4
    return-object v1

    .line 119
    :cond_7
    :goto_5
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->_refreshFamilyMemberDetailsFlow:LQj/i0;

    .line 120
    .line 121
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 122
    .line 123
    invoke-interface {p0, p1}, LQj/i0;->a(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    return-object p1
.end method

.method private final fetchSharedPaymentDetails(JLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;)LQj/g;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;",
            ")",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->isRestrictedAccountFlow:LQj/g;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    move-object v4, p0

    .line 7
    move-wide v2, p1

    .line 8
    move-object v5, p3

    .line 9
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;-><init>(JLcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v4, p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    new-instance p1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$N;

    .line 21
    .line 22
    const/4 p2, 0x0

    .line 23
    invoke-direct {p1, v4, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$N;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    new-instance p2, LQj/z;

    .line 27
    .line 28
    invoke-direct {p2, p0, p1}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 29
    .line 30
    .line 31
    return-object p2
.end method

.method private final getICloudLoginToken()LQj/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$V;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    new-instance p0, LQj/m0;

    .line 8
    .line 9
    invoke-direct {p0, v0}, LQj/m0;-><init>(Loi/p;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method private final getOrganizerStoreFront()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    iget-object p0, p0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 16
    .line 17
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-object p0

    .line 34
    :cond_1
    :goto_0
    const-string p0, "US"

    .line 35
    .line 36
    return-object p0
.end method

.method private final isRejectedICloudToken(Ltb/g;)Z
    .locals 3

    .line 1
    iget v0, p1, Ltb/g;->a:I

    .line 2
    .line 3
    const/16 v1, 0x191

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    return v2

    .line 9
    :cond_0
    iget-object p1, p1, Ltb/g;->c:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->parseErrorFromBody(Ljava/lang/String;)LY8/a;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, LY8/a;->a()Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p0, 0x0

    .line 23
    :goto_0
    if-nez p0, :cond_2

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    const/16 v0, 0x192

    .line 31
    .line 32
    if-eq p1, v0, :cond_4

    .line 33
    .line 34
    :goto_1
    const/4 p1, 0x1

    .line 35
    if-nez p0, :cond_3

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-eq p0, p1, :cond_4

    .line 43
    .line 44
    :goto_2
    return p1

    .line 45
    :cond_4
    return v2
.end method

.method private static final json$lambda$0(Lgk/g;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$Json"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lgk/g;->c:Z

    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method

.method private final loginToICloud(ZLjava/lang/String;)LQj/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/lang/String;",
            ")",
            "LQj/g<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->loginToICloudUnreported(ZLjava/lang/String;)LQj/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f0;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-direct {p2, p0, v0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f0;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, LQj/z;

    .line 12
    .line 13
    invoke-direct {p0, p1, p2}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public static synthetic loginToICloud$default(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;ZLjava/lang/String;ILjava/lang/Object;)LQj/g;
    .locals 0

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 7
    .line 8
    if-eqz p3, :cond_1

    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->loginToICloud(ZLjava/lang/String;)LQj/g;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private final loginToICloudUnreported(ZLjava/lang/String;)LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/lang/String;",
            ")",
            "LQj/g<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;

    .line 7
    .line 8
    const/4 p1, 0x2

    .line 9
    const/4 p2, 0x0

    .line 10
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    new-instance p1, LQj/m0;

    .line 14
    .line 15
    invoke-direct {p1, p0}, LQj/m0;-><init>(Loi/p;)V

    .line 16
    .line 17
    .line 18
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 19
    .line 20
    sget-object p0, LXj/b;->b:LXj/b;

    .line 21
    .line 22
    invoke-static {p1, p0}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static synthetic loginToICloudUnreported$default(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;ZLjava/lang/String;ILjava/lang/Object;)LQj/g;
    .locals 0

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 7
    .line 8
    if-eqz p3, :cond_1

    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->loginToICloudUnreported(ZLjava/lang/String;)LQj/g;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private final performICloudReauth(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i0;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i0;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i0;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i0;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i0;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i0;->d:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x3

    .line 34
    const/4 v6, 0x1

    .line 35
    const/4 v7, 0x0

    .line 36
    if-eqz v2, :cond_4

    .line 37
    .line 38
    if-eq v2, v6, :cond_3

    .line 39
    .line 40
    if-eq v2, v4, :cond_2

    .line 41
    .line 42
    if-ne v2, v5, :cond_1

    .line 43
    .line 44
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_7

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    goto :goto_3

    .line 60
    :catchall_0
    move-exception p0

    .line 61
    goto :goto_4

    .line 62
    :cond_3
    iget-object p0, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i0;->a:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 63
    .line 64
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    sget-object p1, Lja/c;->a:Lja/c;

    .line 72
    .line 73
    iput-object p0, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i0;->a:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 74
    .line 75
    iput v6, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i0;->d:I

    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    sget-object v2, Lja/c;->q:LO2/e$a;

    .line 85
    .line 86
    invoke-virtual {p1, v2, v7, v0}, Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-ne p1, v1, :cond_5

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    :goto_1
    if-ne p1, v1, :cond_6

    .line 96
    .line 97
    goto :goto_6

    .line 98
    :cond_6
    :goto_2
    :try_start_1
    invoke-static {p0, v3, v7, v5, v7}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->loginToICloudUnreported$default(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;ZLjava/lang/String;ILjava/lang/Object;)LQj/g;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    sget-object p1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$j0;->a:Lcom/apple/android/music/common/viewmodel/FamilyViewModel$j0;

    .line 103
    .line 104
    iput-object v7, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i0;->a:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 105
    .line 106
    iput v4, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i0;->d:I

    .line 107
    .line 108
    invoke-interface {p0, p1, v0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    if-ne p0, v1, :cond_7

    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_7
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 116
    .line 117
    goto :goto_5

    .line 118
    :goto_4
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    :goto_5
    invoke-static {p0}, Lai/q;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 123
    .line 124
    .line 125
    sget-object p0, Lja/c;->a:Lja/c;

    .line 126
    .line 127
    iput-object v7, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i0;->a:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 128
    .line 129
    iput v5, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$i0;->d:I

    .line 130
    .line 131
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    sget-object p1, Lja/c;->q:LO2/e$a;

    .line 139
    .line 140
    invoke-virtual {p0, p1, v0}, Lja/E0;->f(LO2/e$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    if-ne p1, v1, :cond_8

    .line 145
    .line 146
    :goto_6
    return-object v1

    .line 147
    :cond_8
    :goto_7
    if-eqz p1, :cond_9

    .line 148
    .line 149
    move v3, v6

    .line 150
    :cond_9
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    return-object p0
.end method

.method private final retryOnICloudUnauthorized(LQj/g;)LQj/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LQj/g<",
            "+TT;>;)",
            "LQj/g<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o0;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    new-instance p0, LQj/C;

    .line 8
    .line 9
    invoke-direct {p0, p1, v0}, LQj/C;-><init>(LQj/g;Loi/r;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic sendInvitation$default(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;ILjava/lang/Object;)LQj/g;
    .locals 1

    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p7, :cond_0

    .line 5
    .line 6
    move p2, v0

    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x4

    .line 8
    .line 9
    if-eqz p7, :cond_1

    .line 10
    .line 11
    move p3, v0

    .line 12
    :cond_1
    and-int/lit8 p7, p6, 0x8

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    if-eqz p7, :cond_2

    .line 16
    .line 17
    move-object p4, v0

    .line 18
    :cond_2
    and-int/lit8 p6, p6, 0x10

    .line 19
    .line 20
    if-eqz p6, :cond_3

    .line 21
    .line 22
    move-object p5, v0

    .line 23
    :cond_3
    invoke-virtual/range {p0 .. p5}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->sendInvitation(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)LQj/g;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method


# virtual methods
.method public final acceptInvitation(Ljava/lang/String;)LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "inviteCode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$c;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$c;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 21
    .line 22
    sget-object v0, LXj/b;->b:LXj/b;

    .line 23
    .line 24
    invoke-static {p1, v0}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$e;

    .line 33
    .line 34
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$e;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    new-instance p0, LQj/z;

    .line 38
    .line 39
    invoke-direct {p0, p1, v0}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 40
    .line 41
    .line 42
    return-object p0
.end method

.method public final addMemberToFamily(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)LQj/g;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Z)",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "appleId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "password"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "appleIdForPurchases"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "appleIdForPurchasesPassword"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "verificationToken"

    .line 22
    .line 23
    move-object/from16 v7, p5

    .line 24
    .line 25
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    move-object v10, p0

    .line 36
    move-object v3, p1

    .line 37
    move-object v4, p2

    .line 38
    move-object v5, p3

    .line 39
    move-object v6, p4

    .line 40
    move-object/from16 v9, p6

    .line 41
    .line 42
    move/from16 v8, p7

    .line 43
    .line 44
    invoke-direct/range {v1 .. v10}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$f;-><init>(Lkotlin/coroutines/Continuation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 52
    .line 53
    sget-object p2, LXj/b;->b:LXj/b;

    .line 54
    .line 55
    invoke-static {p1, p2}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    new-instance p2, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h;

    .line 64
    .line 65
    const/4 p3, 0x0

    .line 66
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 67
    .line 68
    .line 69
    new-instance p0, LQj/z;

    .line 70
    .line 71
    invoke-direct {p0, p1, p2}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 72
    .line 73
    .line 74
    return-object p0
.end method

.method public final cancelFamilyInvitation(Ljava/lang/String;)LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "cancelInviteForEmailID"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$k;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$k;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 21
    .line 22
    sget-object v0, LXj/b;->b:LXj/b;

    .line 23
    .line 24
    invoke-static {p1, v0}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$m;

    .line 33
    .line 34
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$m;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    new-instance p0, LQj/z;

    .line 38
    .line 39
    invoke-direct {p0, p1, v0}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 40
    .line 41
    .line 42
    return-object p0
.end method

.method public final checkAppleIDAvailability(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;",
            ")",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "account"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$n;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, v2, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$n;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 21
    .line 22
    sget-object v0, LXj/b;->b:LXj/b;

    .line 23
    .line 24
    invoke-static {p1, v0}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$p;

    .line 33
    .line 34
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$p;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    new-instance p0, LQj/z;

    .line 38
    .line 39
    invoke-direct {p0, p1, v0}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 40
    .line 41
    .line 42
    return-object p0
.end method

.method public final checkEligibilityToOrganizeFamily()LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 16
    .line 17
    sget-object v1, LXj/b;->b:LXj/b;

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$s;

    .line 28
    .line 29
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$s;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    new-instance p0, LQj/z;

    .line 33
    .line 34
    invoke-direct {p0, v0, v1}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 35
    .line 36
    .line 37
    return-object p0
.end method

.method public final checkIfICloudMember(Ljava/lang/String;)LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "emailId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$t;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$t;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 21
    .line 22
    sget-object v0, LXj/b;->b:LXj/b;

    .line 23
    .line 24
    invoke-static {p1, v0}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$v;

    .line 33
    .line 34
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$v;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    new-instance p0, LQj/z;

    .line 38
    .line 39
    invoke-direct {p0, p1, v0}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 40
    .line 41
    .line 42
    return-object p0
.end method

.method public final checkSubscriptionStatus(Z)V
    .locals 2

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$w;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$w;-><init>(ZLkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x3

    .line 12
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final createChildAccount(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;",
            ")",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "childAccount"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, v2, p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 21
    .line 22
    sget-object v0, LXj/b;->b:LXj/b;

    .line 23
    .line 24
    invoke-static {p1, v0}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$A;

    .line 33
    .line 34
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$A;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    new-instance p0, LQj/z;

    .line 38
    .line 39
    invoke-direct {p0, p1, v0}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 40
    .line 41
    .line 42
    return-object p0
.end method

.method public final createFamilyIfEligible()LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$B;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$B;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 16
    .line 17
    sget-object v1, LXj/b;->b:LXj/b;

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$D;

    .line 28
    .line 29
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$D;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    new-instance p0, LQj/z;

    .line 33
    .line 34
    invoke-direct {p0, v0, v1}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 35
    .line 36
    .line 37
    return-object p0
.end method

.method public final declineInvitation(Ljava/lang/String;)LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "inviteCode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$E;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$E;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 21
    .line 22
    sget-object v0, LXj/b;->b:LXj/b;

    .line 23
    .line 24
    invoke-static {p1, v0}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$G;

    .line 33
    .line 34
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$G;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    new-instance p0, LQj/z;

    .line 38
    .line 39
    invoke-direct {p0, p1, v0}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 40
    .line 41
    .line 42
    return-object p0
.end method

.method public final getBAG_VALUE_CHILDTRANSFER_LEARN_MORE()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->BAG_VALUE_CHILDTRANSFER_LEARN_MORE:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getBAG_VALUE_FAMILY_SETUP_LEARN_MORE()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->BAG_VALUE_FAMILY_SETUP_LEARN_MORE:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getChildAccountToCreate()Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->childAccountToCreate:Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getChildSecurityQuestions()LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/SecurityQuestionsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$P;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$P;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 16
    .line 17
    sget-object v1, LXj/b;->b:LXj/b;

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$R;

    .line 28
    .line 29
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$R;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    new-instance p0, LQj/z;

    .line 33
    .line 34
    invoke-direct {p0, v0, v1}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 35
    .line 36
    .line 37
    return-object p0
.end method

.method public final getCreateChildTermsAndConditions(Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;Ljava/util/Map;)LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "tosData"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$S;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, v2, p0, p1, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$S;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;Ljava/util/Map;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 21
    .line 22
    sget-object p2, LXj/b;->b:LXj/b;

    .line 23
    .line 24
    invoke-static {p1, p2}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance p2, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$U;

    .line 33
    .line 34
    invoke-direct {p2, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$U;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    new-instance p0, LQj/z;

    .line 38
    .line 39
    invoke-direct {p0, p1, p2}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 40
    .line 41
    .line 42
    return-object p0
.end method

.method public final getFamilyMemberDetailsFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->familyMemberDetailsFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIcloudUIError()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lcom/apple/android/music/common/viewmodel/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->icloudUIError:LQj/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMaximumChildAge()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->maximumChildAge:I

    .line 2
    .line 3
    return p0
.end method

.method public final getOrganizerDsid()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->organizerDsid:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getParentalDisclosure(Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;)LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;",
            ")",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "tosData"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$W;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, v2, p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$W;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 21
    .line 22
    sget-object v0, LXj/b;->b:LXj/b;

    .line 23
    .line 24
    invoke-static {p1, v0}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$Y;

    .line 33
    .line 34
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$Y;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    new-instance p0, LQj/z;

    .line 38
    .line 39
    invoke-direct {p0, p1, v0}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 40
    .line 41
    .line 42
    return-object p0
.end method

.method public final getSharedPaymentDetailsFlow()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->sharedPaymentDetailsFlow:LQj/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSharedPaymentDetailsWithUserAction(JLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;)LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;",
            ")",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->fetchSharedPaymentDetails(JLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;)LQj/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 6
    .line 7
    sget-object p1, LXj/b;->b:LXj/b;

    .line 8
    .line 9
    invoke-static {p0, p1}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final handleCommonError(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    const-string v0, "throwable"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Ltb/g;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto/16 :goto_f

    .line 11
    .line 12
    :cond_0
    move-object v0, p1

    .line 13
    check-cast v0, Ltb/g;

    .line 14
    .line 15
    iget-object v1, v0, Ltb/g;->c:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->parseErrorFromBody(Ljava/lang/String;)LY8/a;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    const/16 v2, 0x191

    .line 26
    .line 27
    iget v0, v0, Ltb/g;->a:I

    .line 28
    .line 29
    if-eq v0, v2, :cond_14

    .line 30
    .line 31
    const/16 v2, 0x199

    .line 32
    .line 33
    if-eq v0, v2, :cond_e

    .line 34
    .line 35
    const/16 v2, 0x1a6

    .line 36
    .line 37
    if-eq v0, v2, :cond_7

    .line 38
    .line 39
    const/16 v2, 0x1f4

    .line 40
    .line 41
    if-eq v0, v2, :cond_2

    .line 42
    .line 43
    const/16 v2, 0x1f7

    .line 44
    .line 45
    if-eq v0, v2, :cond_2

    .line 46
    .line 47
    :cond_1
    move-object v0, p1

    .line 48
    goto/16 :goto_e

    .line 49
    .line 50
    :cond_2
    new-instance v0, Lcom/apple/android/music/common/viewmodel/a$g;

    .line 51
    .line 52
    if-eqz v1, :cond_3

    .line 53
    .line 54
    invoke-virtual {v1}, LY8/a;->c()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    move-object v2, p1

    .line 60
    :goto_0
    if-eqz v1, :cond_4

    .line 61
    .line 62
    invoke-virtual {v1}, LY8/a;->b()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    goto :goto_1

    .line 67
    :cond_4
    move-object v3, p1

    .line 68
    :goto_1
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/common/viewmodel/a$g;-><init>(Ljava/lang/String;Ljava/lang/String;LY8/a;)V

    .line 69
    .line 70
    .line 71
    if-eqz v1, :cond_5

    .line 72
    .line 73
    invoke-virtual {v1}, LY8/a;->c()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    goto :goto_2

    .line 78
    :cond_5
    move-object v2, p1

    .line 79
    :goto_2
    if-nez v2, :cond_1a

    .line 80
    .line 81
    if-eqz v1, :cond_6

    .line 82
    .line 83
    invoke-virtual {v1}, LY8/a;->b()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    goto :goto_3

    .line 88
    :cond_6
    move-object v1, p1

    .line 89
    :goto_3
    if-eqz v1, :cond_1

    .line 90
    .line 91
    goto/16 :goto_e

    .line 92
    .line 93
    :cond_7
    if-eqz v1, :cond_8

    .line 94
    .line 95
    invoke-virtual {v1}, LY8/a;->a()Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    goto :goto_4

    .line 100
    :cond_8
    move-object v0, p1

    .line 101
    :goto_4
    if-nez v0, :cond_9

    .line 102
    .line 103
    goto :goto_5

    .line 104
    :cond_9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    const/16 v2, 0x28

    .line 109
    .line 110
    if-ne v0, v2, :cond_a

    .line 111
    .line 112
    new-instance v0, Lcom/apple/android/music/common/viewmodel/a$b;

    .line 113
    .line 114
    invoke-virtual {v1}, LY8/a;->c()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-virtual {v1}, LY8/a;->b()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/common/viewmodel/a$b;-><init>(Ljava/lang/String;Ljava/lang/String;LY8/a;)V

    .line 123
    .line 124
    .line 125
    goto/16 :goto_e

    .line 126
    .line 127
    :cond_a
    :goto_5
    new-instance v0, Lcom/apple/android/music/common/viewmodel/a$g;

    .line 128
    .line 129
    if-eqz v1, :cond_b

    .line 130
    .line 131
    invoke-virtual {v1}, LY8/a;->c()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    if-nez v2, :cond_c

    .line 136
    .line 137
    :cond_b
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    const v3, 0x7f140783

    .line 142
    .line 143
    .line 144
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    const-string v3, "getString(...)"

    .line 149
    .line 150
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    :cond_c
    if-eqz v1, :cond_d

    .line 154
    .line 155
    invoke-virtual {v1}, LY8/a;->b()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    goto :goto_6

    .line 160
    :cond_d
    move-object v3, p1

    .line 161
    :goto_6
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/common/viewmodel/a$g;-><init>(Ljava/lang/String;Ljava/lang/String;LY8/a;)V

    .line 162
    .line 163
    .line 164
    goto/16 :goto_e

    .line 165
    .line 166
    :cond_e
    if-eqz v1, :cond_f

    .line 167
    .line 168
    invoke-virtual {v1}, LY8/a;->a()Ljava/lang/Integer;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    goto :goto_7

    .line 173
    :cond_f
    move-object v0, p1

    .line 174
    :goto_7
    if-nez v0, :cond_10

    .line 175
    .line 176
    goto :goto_8

    .line 177
    :cond_10
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    const/4 v2, 0x2

    .line 182
    if-ne v0, v2, :cond_11

    .line 183
    .line 184
    new-instance v0, Lcom/apple/android/music/common/viewmodel/a$d;

    .line 185
    .line 186
    invoke-direct {v0, v1}, Lcom/apple/android/music/common/viewmodel/a$d;-><init>(LY8/a;)V

    .line 187
    .line 188
    .line 189
    goto :goto_e

    .line 190
    :cond_11
    :goto_8
    new-instance v0, Lcom/apple/android/music/common/viewmodel/a$g;

    .line 191
    .line 192
    if-eqz v1, :cond_12

    .line 193
    .line 194
    invoke-virtual {v1}, LY8/a;->c()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    goto :goto_9

    .line 199
    :cond_12
    move-object v2, p1

    .line 200
    :goto_9
    if-eqz v1, :cond_13

    .line 201
    .line 202
    invoke-virtual {v1}, LY8/a;->b()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    goto :goto_a

    .line 207
    :cond_13
    move-object v3, p1

    .line 208
    :goto_a
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/common/viewmodel/a$g;-><init>(Ljava/lang/String;Ljava/lang/String;LY8/a;)V

    .line 209
    .line 210
    .line 211
    goto :goto_e

    .line 212
    :cond_14
    if-eqz v1, :cond_15

    .line 213
    .line 214
    invoke-virtual {v1}, LY8/a;->a()Ljava/lang/Integer;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    goto :goto_b

    .line 219
    :cond_15
    move-object v0, p1

    .line 220
    :goto_b
    if-nez v0, :cond_16

    .line 221
    .line 222
    goto :goto_c

    .line 223
    :cond_16
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 224
    .line 225
    .line 226
    move-result v2

    .line 227
    const/16 v3, 0x192

    .line 228
    .line 229
    if-ne v2, v3, :cond_17

    .line 230
    .line 231
    new-instance v0, Lcom/apple/android/music/common/viewmodel/a$a;

    .line 232
    .line 233
    invoke-direct {v0, v1}, Lcom/apple/android/music/common/viewmodel/a$a;-><init>(LY8/a;)V

    .line 234
    .line 235
    .line 236
    goto :goto_e

    .line 237
    :cond_17
    :goto_c
    if-nez v0, :cond_18

    .line 238
    .line 239
    goto :goto_d

    .line 240
    :cond_18
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    const/4 v2, 0x1

    .line 245
    if-ne v0, v2, :cond_19

    .line 246
    .line 247
    new-instance v0, Lcom/apple/android/music/common/viewmodel/a$h;

    .line 248
    .line 249
    invoke-direct {v0, v1}, Lcom/apple/android/music/common/viewmodel/a$h;-><init>(LY8/a;)V

    .line 250
    .line 251
    .line 252
    goto :goto_e

    .line 253
    :cond_19
    :goto_d
    new-instance v0, Lcom/apple/android/music/common/viewmodel/a$e;

    .line 254
    .line 255
    invoke-direct {v0, v1}, Lcom/apple/android/music/common/viewmodel/a$e;-><init>(LY8/a;)V

    .line 256
    .line 257
    .line 258
    :cond_1a
    :goto_e
    if-eqz v0, :cond_1b

    .line 259
    .line 260
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    new-instance v2, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$Z;

    .line 265
    .line 266
    invoke-direct {v2, p0, v0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$Z;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/common/viewmodel/a;Lkotlin/coroutines/Continuation;)V

    .line 267
    .line 268
    .line 269
    const/4 p0, 0x3

    .line 270
    invoke-static {v1, p1, p1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 271
    .line 272
    .line 273
    :cond_1b
    :goto_f
    return-void
.end method

.method public final isCVVValidation(Ljava/lang/String;)Z
    .locals 0

    .line 1
    const-string p0, "SMS"

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const-string p0, "Push"

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final isRestrictedAccountFlow()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->isRestrictedAccountFlow:LQj/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final leaveFamily()LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/LeaveFamilyResponse;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$c0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$c0;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 16
    .line 17
    sget-object v1, LXj/b;->b:LXj/b;

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$e0;

    .line 28
    .line 29
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$e0;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    new-instance p0, LQj/z;

    .line 33
    .line 34
    invoke-direct {p0, v0, v1}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 35
    .line 36
    .line 37
    return-object p0
.end method

.method public onCleared()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->childAccountToCreate:Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 6
    .line 7
    return-void
.end method

.method public final parseErrorFromBody(Ljava/lang/String;)LY8/a;
    .locals 2

    .line 1
    const/4 p0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object p0

    .line 5
    :cond_0
    :try_start_0
    new-instance v0, Lcom/google/gson/Gson;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 8
    .line 9
    .line 10
    const-class v1, LY8/a;

    .line 11
    .line 12
    invoke-virtual {v0, p1, v1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, LY8/a;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    return-object p1

    .line 19
    :catch_0
    return-object p0
.end method

.method public final refreshFamilyMemberDetails()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$k0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$k0;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final removeMemberFromFamily(J)LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$l0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, v2, p1, p2, p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$l0;-><init>(Lkotlin/coroutines/Continuation;JLcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 16
    .line 17
    sget-object p2, LXj/b;->b:LXj/b;

    .line 18
    .line 19
    invoke-static {p1, p2}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance p2, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$n0;

    .line 28
    .line 29
    invoke-direct {p2, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$n0;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    new-instance p0, LQj/z;

    .line 33
    .line 34
    invoke-direct {p0, p1, p2}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 35
    .line 36
    .line 37
    return-object p0
.end method

.method public final sendInvitation(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)LQj/g;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "ZZ",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "emailId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$p0;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    move-object v8, p0

    .line 14
    move-object v3, p1

    .line 15
    move v6, p2

    .line 16
    move v5, p3

    .line 17
    move-object v7, p4

    .line 18
    move-object v4, p5

    .line 19
    invoke-direct/range {v1 .. v8}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$p0;-><init>(Lkotlin/coroutines/Continuation;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 27
    .line 28
    sget-object p1, LXj/b;->b:LXj/b;

    .line 29
    .line 30
    invoke-static {p0, p1}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-direct {v8, p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    new-instance p1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$r0;

    .line 39
    .line 40
    const/4 p2, 0x0

    .line 41
    invoke-direct {p1, v8, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$r0;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 42
    .line 43
    .line 44
    new-instance p2, LQj/z;

    .line 45
    .line 46
    invoke-direct {p2, p0, p1}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 47
    .line 48
    .line 49
    return-object p2
.end method

.method public final sendTOS(Ljava/lang/String;Ljava/lang/String;)LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "emailId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "tosVersion"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$s0;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$s0;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 26
    .line 27
    sget-object p2, LXj/b;->b:LXj/b;

    .line 28
    .line 29
    invoke-static {p1, p2}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-instance p2, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$u0;

    .line 38
    .line 39
    invoke-direct {p2, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$u0;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 40
    .line 41
    .line 42
    new-instance p0, LQj/z;

    .line 43
    .line 44
    invoke-direct {p0, p1, p2}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 45
    .line 46
    .line 47
    return-object p0
.end method

.method public final setChildAccountToCreate(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->childAccountToCreate:Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 2
    .line 3
    return-void
.end method

.method public final setMaximumChildAge(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->maximumChildAge:I

    .line 2
    .line 3
    return-void
.end method

.method public final setOrganizerDsid(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->organizerDsid:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public final updateFamilyMember(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
            ")",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "familyMember"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x0;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, v2, p1, p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x0;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 21
    .line 22
    sget-object v0, LXj/b;->b:LXj/b;

    .line 23
    .line 24
    invoke-static {p1, v0}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z0;

    .line 33
    .line 34
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z0;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    new-instance p0, LQj/z;

    .line 38
    .line 39
    invoke-direct {p0, p1, v0}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 40
    .line 41
    .line 42
    return-object p0
.end method

.method public final validateAppleId(Ljava/lang/String;Ljava/lang/String;)LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "appleId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "password"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$A0;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$A0;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 26
    .line 27
    sget-object p2, LXj/b;->b:LXj/b;

    .line 28
    .line 29
    invoke-static {p1, p2}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-instance p2, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$C0;

    .line 38
    .line 39
    invoke-direct {p2, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$C0;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 40
    .line 41
    .line 42
    new-instance p0, LQj/z;

    .line 43
    .line 44
    invoke-direct {p0, p1, p2}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 45
    .line 46
    .line 47
    return-object p0
.end method

.method public final verifyCVV(Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;Ljava/lang/String;)LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;",
            "Ljava/lang/String;",
            ")",
            "LQj/g<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/VerifyCVVResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "iTunesAccountPaymentInfo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "cvv"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getICloudLoginToken()LQj/g;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$D0;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v1, v2, p1, p2, p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$D0;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;Ljava/lang/String;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 26
    .line 27
    sget-object p2, LXj/b;->b:LXj/b;

    .line 28
    .line 29
    invoke-static {p1, p2}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->retryOnICloudUnauthorized(LQj/g;)LQj/g;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-instance p2, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$F0;

    .line 38
    .line 39
    invoke-direct {p2, p0, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$F0;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 40
    .line 41
    .line 42
    new-instance p0, LQj/z;

    .line 43
    .line 44
    invoke-direct {p0, p1, p2}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 45
    .line 46
    .line 47
    return-object p0
.end method
