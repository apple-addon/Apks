package com.apple.android.music.common.viewmodel;

import K.f1;
import Nj.C1699g;
import P9.f;
import Pj.h;
import Qj.C1850z;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Rj.k;
import Xj.b;
import Zj.d;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.model.FcKind;
import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse;
import com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse;
import com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse;
import com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyUserAction;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse;
import com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse;
import com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse;
import com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest;
import com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse;
import com.apple.android.music.utils.C4153i;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.Gson;
import gk.AbstractC5005c;
import gk.s;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p308oi.q;
import p400tb.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ±\u00012\u00020\u0001:\u0002²\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\n2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\n¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010$\u001a\u00020\u0013¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010'\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)J\u001d\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\n2\u0006\u0010*\u001a\u00020\u0013¢\u0006\u0004\b,\u0010&J\u001b\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\n2\u0006\u0010*\u001a\u00020\u0013¢\u0006\u0004\b.\u0010&JI\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010/\u001a\u00020\u00132\b\b\u0002\u00100\u001a\u00020\u000e2\b\b\u0002\u00101\u001a\u00020\u000e2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060\n¢\u0006\u0004\b7\u0010#J\u0015\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080\n¢\u0006\u0004\b9\u0010#J\u001d\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0\n2\u0006\u0010/\u001a\u00020\u0013¢\u0006\u0004\b;\u0010&J\u001b\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\n2\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b?\u0010@J%\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0\n2\u0006\u0010/\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\u0013¢\u0006\u0004\bB\u0010CJ\u001b\u0010G\u001a\b\u0012\u0004\u0012\u00020F0\n2\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bG\u0010HJ\u0015\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0\n¢\u0006\u0004\bJ\u0010#J3\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010M0\n2\u0006\u0010=\u001a\u00020<2\u0014\u0010L\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010K¢\u0006\u0004\bN\u0010OJ\u001d\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Q0\n2\u0006\u0010P\u001a\u00020D¢\u0006\u0004\bR\u0010HJO\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010S\u001a\u00020\u00132\u0006\u0010T\u001a\u00020\u00132\u0006\u0010U\u001a\u00020\u00132\u0006\u0010V\u001a\u00020\u00132\u0006\u0010W\u001a\u00020\u00132\b\u0010X\u001a\u0004\u0018\u00010\u000e2\u0006\u0010Y\u001a\u00020\u000e¢\u0006\u0004\bZ\u0010[J%\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\\0\n2\u0006\u0010S\u001a\u00020\u00132\u0006\u0010T\u001a\u00020\u0013¢\u0006\u0004\b]\u0010CJ\r\u0010^\u001a\u00020\u0010¢\u0006\u0004\b^\u0010_J\u0015\u0010b\u001a\u00020\u00102\u0006\u0010a\u001a\u00020`¢\u0006\u0004\bb\u0010cJ\u0019\u0010f\u001a\u0004\u0018\u00010e2\b\u0010d\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020\u0010H\u0014¢\u0006\u0004\bh\u0010_J\u0017\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\nH\u0002¢\u0006\u0004\bi\u0010#J-\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\n2\b\b\u0002\u0010j\u001a\u00020\u000e2\n\b\u0002\u0010k\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\bl\u0010mJ-\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\n2\b\b\u0002\u0010j\u001a\u00020\u000e2\n\b\u0002\u0010k\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\bn\u0010mJ)\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010o\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\bp\u0010\rJ\u000f\u0010q\u001a\u00020\u0013H\u0002¢\u0006\u0004\bq\u0010rJ\u0010\u0010s\u001a\u00020\u000eH\u0082@¢\u0006\u0004\bs\u0010tJ\u0010\u0010u\u001a\u00020\u000eH\u0082@¢\u0006\u0004\bu\u0010tJ%\u0010w\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010v*\b\u0012\u0004\u0012\u00028\u00000\nH\u0002¢\u0006\u0004\bw\u0010xJ\u0013\u0010z\u001a\u00020\u000e*\u00020yH\u0002¢\u0006\u0004\bz\u0010{J\u0010\u0010|\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b|\u0010tR\u0014\u0010~\u001a\u00020}8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001e\u0010\u0080\u0001\u001a\u00020\u00138\u0006X\u0086D¢\u0006\u000f\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0005\b\u0082\u0001\u0010rR\u001e\u0010\u0083\u0001\u001a\u00020\u00138\u0006X\u0086D¢\u0006\u000f\n\u0006\b\u0083\u0001\u0010\u0081\u0001\u001a\u0005\b\u0084\u0001\u0010rR)\u0010o\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bo\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R*\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R+\u0010\u0091\u0001\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0099\u0001R\"\u0010\u009c\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001e\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001f\u0010£\u0001\u001a\n\u0012\u0005\u0012\u00030¢\u00010¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\"\u0010¥\u0001\u001a\t\u0012\u0005\u0012\u00030¢\u00010\n8\u0006¢\u0006\u000f\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0005\b§\u0001\u0010#R%\u0010©\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001e0¨\u00018\u0006¢\u0006\u0010\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001R\u001d\u0010\u00ad\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010¦\u0001R#\u0010®\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006¢\u0006\u000f\n\u0006\b®\u0001\u0010¦\u0001\u001a\u0005\b¯\u0001\u0010#R#\u0010°\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n8\u0006¢\u0006\u000f\n\u0006\b°\u0001\u0010¦\u0001\u001a\u0005\b°\u0001\u0010#¨\u0006³\u0001"}, d2 = {"Lcom/apple/android/music/common/viewmodel/FamilyViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", AccountProperties.DSID, "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;", "userAction", "LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;", "getSharedPaymentDetailsWithUserAction", "(JLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;)LQj/g;", "", "forceCheck", "", "checkSubscriptionStatus", "(Z)V", "", "verificationType", "isCVVValidation", "(Ljava/lang/String;)Z", "iTunesAccountPaymentInfo", "cvv", "Lcom/apple/android/music/storeapi/model/responses/icloud/VerifyCVVResponse;", "verifyCVV", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;Ljava/lang/String;)LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "familyMember", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;", "updateFamilyMember", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/LeaveFamilyResponse;", "leaveFamily", "()LQj/g;", "cancelInviteForEmailID", "cancelFamilyInvitation", "(Ljava/lang/String;)LQj/g;", "familyMemberDsid", "removeMemberFromFamily", "(J)LQj/g;", "inviteCode", "Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse;", "acceptInvitation", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;", "declineInvitation", "emailId", "isResend", "isAskToBuy", "membershipStatus", "cvvVerificationToken", "sendInvitation", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse;", "checkEligibilityToOrganizeFamily", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse;", "createFamilyIfEligible", "Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;", "checkIfICloudMember", "Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;", "tosData", "Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse;", "getParentalDisclosure", "(Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;)LQj/g;", "tosVersion", "sendTOS", "(Ljava/lang/String;Ljava/lang/String;)LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;", "account", "Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse;", "checkAppleIDAvailability", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/SecurityQuestionsResponse;", "getChildSecurityQuestions", "", "params", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;", "getCreateChildTermsAndConditions", "(Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;Ljava/util/Map;)LQj/g;", "childAccount", "Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse;", "createChildAccount", "appleId", "password", "appleIdForPurchases", "appleIdForPurchasesPassword", "verificationToken", "hasAskToBuyEnabled", "mandateAskToBuy", "addMemberToFamily", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse;", "validateAppleId", "refreshFamilyMemberDetails", "()V", "", "throwable", "handleCommonError", "(Ljava/lang/Throwable;)V", TtmlNode.TAG_BODY, "LY8/a;", "parseErrorFromBody", "(Ljava/lang/String;)LY8/a;", "onCleared", "getICloudLoginToken", "isSignInComplete", "passwordString", "loginToICloud", "(ZLjava/lang/String;)LQj/g;", "loginToICloudUnreported", "organizerDsid", "fetchSharedPaymentDetails", "getOrganizerStoreFront", "()Ljava/lang/String;", "awaitICloudReauth", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performICloudReauth", "T", "retryOnICloudUnauthorized", "(LQj/g;)LQj/g;", "Ltb/g;", "isRejectedICloudToken", "(Ltb/g;)Z", "cleanupOnAccountChange", "Lgk/c;", "json", "Lgk/c;", "BAG_VALUE_FAMILY_SETUP_LEARN_MORE", "Ljava/lang/String;", "getBAG_VALUE_FAMILY_SETUP_LEARN_MORE", "BAG_VALUE_CHILDTRANSFER_LEARN_MORE", "getBAG_VALUE_CHILDTRANSFER_LEARN_MORE", "Ljava/lang/Long;", "getOrganizerDsid", "()Ljava/lang/Long;", "setOrganizerDsid", "(Ljava/lang/Long;)V", "", "maximumChildAge", "I", "getMaximumChildAge", "()I", "setMaximumChildAge", "(I)V", "childAccountToCreate", "Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;", "getChildAccountToCreate", "()Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;", "setChildAccountToCreate", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)V", "LZj/a;", "icloudLoginMutex", "LZj/a;", "icloudReAuthMutex", "LNj/N;", "icloudReAuthDeferred", "LNj/N;", "LQj/i0;", "_refreshFamilyMemberDetailsFlow", "LQj/i0;", "LPj/h;", "Lcom/apple/android/music/common/viewmodel/a;", "_icloudUIError", "LPj/h;", "icloudUIError", "LQj/g;", "getIcloudUIError", "LQj/x0;", "familyMemberDetailsFlow", "LQj/x0;", "getFamilyMemberDetailsFlow", "()LQj/x0;", "organizerDsidFlow", "sharedPaymentDetailsFlow", "getSharedPaymentDetailsFlow", "isRestrictedAccountFlow", "Companion", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FamilyViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    public static final String ICLOUD_VERIFICATIONTYPE_PUSH = "Push";
    public static final String ICLOUD_VERIFICATIONTYPE_SKIP = "SKIP";
    public static final String ICLOUD_VERIFICATIONTYPE_SMS = "SMS";
    private static final String TAG = "FamilyViewModel";
    private final String BAG_VALUE_CHILDTRANSFER_LEARN_MORE;
    private final String BAG_VALUE_FAMILY_SETUP_LEARN_MORE;
    private final h<a> _icloudUIError;
    private final Qj.i0<Unit> _refreshFamilyMemberDetailsFlow;
    private ChildAccount childAccountToCreate;
    private final Qj.x0<FamilyMemberDetailsResponse> familyMemberDetailsFlow;
    private final Zj.a icloudLoginMutex;
    private Nj.N<Boolean> icloudReAuthDeferred;
    private final Zj.a icloudReAuthMutex;
    private final InterfaceC1832g<a> icloudUIError;
    private final InterfaceC1832g<Boolean> isRestrictedAccountFlow;
    private final AbstractC5005c json;
    private int maximumChildAge;
    private Long organizerDsid;
    private final InterfaceC1832g<Long> organizerDsidFlow;
    private final InterfaceC1832g<ITunesAccountPaymentInfoResponse> sharedPaymentDetailsFlow;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createChildAccount$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class A extends i implements q<InterfaceC1833h<? super CreateChildAccountResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f41792a;

        public A(Continuation<? super A> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super CreateChildAccountResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            A a10 = FamilyViewModel.this.new A(continuation);
            a10.f41792a = th2;
            return a10.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            FamilyViewModel.this.handleCommonError(this.f41792a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$validateAppleId$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class A0 extends i implements q<InterfaceC1833h<? super AppleIdValidityResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41794a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f41795b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41796c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f41797d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f41798e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41799f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A0(FamilyViewModel familyViewModel, String str, String str2, Continuation continuation) {
            super(3, continuation);
            this.f41797d = str;
            this.f41798e = str2;
            this.f41799f = familyViewModel;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super AppleIdValidityResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            A0 a10 = new A0(this.f41799f, this.f41797d, this.f41798e, continuation);
            a10.f41795b = interfaceC1833h;
            a10.f41796c = str;
            return a10.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41794a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f41795b;
                Qj.m0 m0Var = new Qj.m0(new B0((String) this.f41796c, this.f41797d, this.f41798e, this.f41799f, null));
                this.f41794a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createFamilyIfEligible$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class B extends i implements q<InterfaceC1833h<? super FamilyResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f41801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41802c;

        public B(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super FamilyResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            B b10 = FamilyViewModel.this.new B(continuation);
            b10.f41801b = interfaceC1833h;
            b10.f41802c = str;
            return b10.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41800a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f41801b;
                Qj.m0 m0Var = new Qj.m0(new C(FamilyViewModel.this, (String) this.f41802c, null));
                this.f41800a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$validateAppleId$1$1", f = "FamilyViewModel.kt", l = {879, 879, 884}, m = "invokeSuspend")
    public static final class B0 extends i implements p<InterfaceC1833h<? super AppleIdValidityResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f41804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41805b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41806c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f41807d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f41808e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f41809f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41810g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public B0(String str, String str2, String str3, FamilyViewModel familyViewModel, Continuation<? super B0> continuation) {
            super(2, continuation);
            this.f41807d = str;
            this.f41808e = str2;
            this.f41809f = str3;
            this.f41810g = familyViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            B0 b10 = new B0(this.f41807d, this.f41808e, this.f41809f, this.f41810g, continuation);
            b10.f41806c = obj;
            return b10;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super AppleIdValidityResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((B0) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006e, code lost:
        
            if (r8.I(r1, r7) == r0) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Exception {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.B0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createFamilyIfEligible$1$1", f = "FamilyViewModel.kt", l = {632, 631, 636}, m = "invokeSuspend")
    public static final class C extends i implements p<InterfaceC1833h<? super FamilyResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f41811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f41814d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41815e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C(FamilyViewModel familyViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f41814d = str;
            this.f41815e = familyViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C c10 = new C(this.f41815e, this.f41814d, continuation);
            c10.f41813c = obj;
            return c10;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super FamilyResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((C) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
        
            if (r7.I(r1, r6) == r0) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Exception {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.C.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$validateAppleId$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class C0 extends i implements q<InterfaceC1833h<? super AppleIdValidityResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f41816a;

        public C0(Continuation<? super C0> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super AppleIdValidityResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            C0 c10 = FamilyViewModel.this.new C0(continuation);
            c10.f41816a = th2;
            return c10.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            FamilyViewModel.this.handleCommonError(this.f41816a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createFamilyIfEligible$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class D extends i implements q<InterfaceC1833h<? super FamilyResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f41818a;

        public D(Continuation<? super D> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super FamilyResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            D d10 = FamilyViewModel.this.new D(continuation);
            d10.f41818a = th2;
            return d10.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            FamilyViewModel.this.handleCommonError(this.f41818a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$verifyCVV$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class D0 extends i implements q<InterfaceC1833h<? super VerifyCVVResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f41821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41822c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ITunesAccountPaymentInfoResponse f41823d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f41824e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41825f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public D0(Continuation continuation, ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse, String str, FamilyViewModel familyViewModel) {
            super(3, continuation);
            this.f41823d = iTunesAccountPaymentInfoResponse;
            this.f41824e = str;
            this.f41825f = familyViewModel;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super VerifyCVVResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            D0 d10 = new D0(continuation, this.f41823d, this.f41824e, this.f41825f);
            d10.f41821b = interfaceC1833h;
            d10.f41822c = str;
            return d10.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41820a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f41821b;
                Qj.m0 m0Var = new Qj.m0(new E0((String) this.f41822c, this.f41823d, this.f41824e, this.f41825f, null));
                this.f41820a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$declineInvitation$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class E extends i implements q<InterfaceC1833h<? super ICloudBaseResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f41827b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41828c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f41829d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41830e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public E(FamilyViewModel familyViewModel, String str, Continuation continuation) {
            super(3, continuation);
            this.f41829d = str;
            this.f41830e = familyViewModel;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super ICloudBaseResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            String str2 = this.f41829d;
            E e10 = new E(this.f41830e, str2, continuation);
            e10.f41827b = interfaceC1833h;
            e10.f41828c = str;
            return e10.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41826a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f41827b;
                Qj.m0 m0Var = new Qj.m0(new F(this.f41830e, (String) this.f41828c, this.f41829d, null));
                this.f41826a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$verifyCVV$1$1", f = "FamilyViewModel.kt", l = {BR.showDescription, BR.showDescription, BR.showcaseFootnote}, m = "invokeSuspend")
    public static final class E0 extends i implements p<InterfaceC1833h<? super VerifyCVVResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f41831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41833c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f41834d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ITunesAccountPaymentInfoResponse f41835e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f41836f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41837g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public E0(String str, ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse, String str2, FamilyViewModel familyViewModel, Continuation<? super E0> continuation) {
            super(2, continuation);
            this.f41834d = str;
            this.f41835e = iTunesAccountPaymentInfoResponse;
            this.f41836f = str2;
            this.f41837g = familyViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            E0 e10 = new E0(this.f41834d, this.f41835e, this.f41836f, this.f41837g, continuation);
            e10.f41833c = obj;
            return e10;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super VerifyCVVResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((E0) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0077, code lost:
        
            if (r13.emit(r0, r14) == r10) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0090, code lost:
        
            if (r1.I(r2, r14) == r10) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Exception {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.E0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$declineInvitation$1$1", f = "FamilyViewModel.kt", l = {542, 542, 546}, m = "invokeSuspend")
    public static final class F extends i implements p<InterfaceC1833h<? super ICloudBaseResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f41838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41839b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41840c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f41841d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f41842e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41843f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public F(FamilyViewModel familyViewModel, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.f41841d = str;
            this.f41842e = str2;
            this.f41843f = familyViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            F f10 = new F(this.f41843f, this.f41841d, this.f41842e, continuation);
            f10.f41840c = obj;
            return f10;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super ICloudBaseResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((F) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
        
            if (r7.I(r1, r6) == r0) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Exception {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.F.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$verifyCVV$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class F0 extends i implements q<InterfaceC1833h<? super VerifyCVVResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f41844a;

        public F0(Continuation<? super F0> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super VerifyCVVResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            F0 f10 = FamilyViewModel.this.new F0(continuation);
            f10.f41844a = th2;
            return f10.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            Throwable th2 = this.f41844a;
            String unused = FamilyViewModel.TAG;
            Objects.toString(th2);
            FamilyViewModel.this.handleCommonError(th2);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$declineInvitation$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class G extends i implements q<InterfaceC1833h<? super ICloudBaseResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f41846a;

        public G(Continuation<? super G> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super ICloudBaseResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            G g10 = FamilyViewModel.this.new G(continuation);
            g10.f41846a = th2;
            return g10.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            FamilyViewModel.this.handleCommonError(this.f41846a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$familyMemberDetailsFlow$1$1$1", f = "FamilyViewModel.kt", l = {BR.isDarkArtwork, BR.isDescriptionEnabled, BR.isDarkArtwork}, m = "invokeSuspend")
    public static final class H extends i implements p<InterfaceC1833h<? super FamilyMemberDetailsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f41848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41850c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f41851d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41852e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public H(FamilyViewModel familyViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f41851d = str;
            this.f41852e = familyViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            H h3 = new H(this.f41852e, this.f41851d, continuation);
            h3.f41850c = obj;
            return h3;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((H) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0050 A[PHI: r1
          0x0050: PHI (r1v3 Qj.h) = (r1v2 Qj.h), (r1v4 Qj.h) binds: [B:13:0x003b, B:18:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0049, code lost:
        
            if (r8 == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
        
            if (r8.I(r4, r7) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L25;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Exception {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.H.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$familyMemberDetailsFlow$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class I extends i implements q<InterfaceC1833h<? super FamilyMemberDetailsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f41853a;

        public I(Continuation<? super I> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            I i10 = FamilyViewModel.this.new I(continuation);
            i10.f41853a = th2;
            return i10.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            FamilyViewModel.this.handleCommonError(this.f41853a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$familyMemberDetailsFlow$lambda$3$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class J extends i implements q<InterfaceC1833h<? super FamilyMemberDetailsResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f41856b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41857c;

        public J(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            J j10 = FamilyViewModel.this.new J(continuation);
            j10.f41856b = interfaceC1833h;
            j10.f41857c = str;
            return j10.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41855a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f41856b;
                String str = (String) this.f41857c;
                String unused = FamilyViewModel.TAG;
                Qj.m0 m0Var = new Qj.m0(new H(FamilyViewModel.this, str, null));
                this.f41855a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$fetchSharedPaymentDetails$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class K extends i implements q<InterfaceC1833h<? super ITunesAccountPaymentInfoResponse>, Boolean, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f41860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41861c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41862d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f41863e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ ICloudFamilyUserAction f41864f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public K(long j10, FamilyViewModel familyViewModel, ICloudFamilyUserAction iCloudFamilyUserAction, Continuation continuation) {
            super(3, continuation);
            this.f41862d = familyViewModel;
            this.f41863e = j10;
            this.f41864f = iCloudFamilyUserAction;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super ITunesAccountPaymentInfoResponse> interfaceC1833h, Boolean bool, Continuation<? super Unit> continuation) {
            FamilyViewModel familyViewModel = this.f41862d;
            K k10 = new K(this.f41863e, familyViewModel, this.f41864f, continuation);
            k10.f41860b = interfaceC1833h;
            k10.f41861c = bool;
            return k10.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            InterfaceC1832g m0Var;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41859a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f41860b;
                Boolean bool = (Boolean) this.f41861c;
                if (l.c(bool, Boolean.TRUE) || bool == null) {
                    m0Var = new Qj.m0(new L(2, null));
                } else {
                    FamilyViewModel familyViewModel = this.f41862d;
                    m0Var = Q0.H(familyViewModel.getICloudLoginToken(), new O(this.f41863e, familyViewModel, this.f41864f, null));
                }
                this.f41859a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$fetchSharedPaymentDetails$1$1", f = "FamilyViewModel.kt", l = {BR.maskCornerRadiusTop}, m = "invokeSuspend")
    public static final class L extends i implements p<InterfaceC1833h<? super ITunesAccountPaymentInfoResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f41866b;

        public L() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            L l = new L(2, continuation);
            l.f41866b = obj;
            return l;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super ITunesAccountPaymentInfoResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((L) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41865a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = (InterfaceC1833h) this.f41866b;
                this.f41865a = 1;
                if (interfaceC1833h.emit(null, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$fetchSharedPaymentDetails$1$2$1", f = "FamilyViewModel.kt", l = {BR.menuIcon, BR.month, BR.menuAction}, m = "invokeSuspend")
    public static final class M extends i implements p<InterfaceC1833h<? super ITunesAccountPaymentInfoResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f41867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41869c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f41870d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f41871e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ ICloudFamilyUserAction f41872f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41873g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(String str, long j10, ICloudFamilyUserAction iCloudFamilyUserAction, FamilyViewModel familyViewModel, Continuation<? super M> continuation) {
            super(2, continuation);
            this.f41870d = str;
            this.f41871e = j10;
            this.f41872f = iCloudFamilyUserAction;
            this.f41873g = familyViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            M m10 = new M(this.f41870d, this.f41871e, this.f41872f, this.f41873g, continuation);
            m10.f41869c = obj;
            return m10;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super ITunesAccountPaymentInfoResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((M) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
        
            if (r14 == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
        
            if (r13.I(r14, r12) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x008f, code lost:
        
            if (r1.emit(r14, r12) == r0) goto L31;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Exception {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.M.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$fetchSharedPaymentDetails$2", f = "FamilyViewModel.kt", l = {BR.numberSongs}, m = "invokeSuspend")
    public static final class N extends i implements q<InterfaceC1833h<? super ITunesAccountPaymentInfoResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Throwable f41875b;

        public N(Continuation<? super N> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super ITunesAccountPaymentInfoResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            N n10 = FamilyViewModel.this.new N(continuation);
            n10.f41875b = th2;
            return n10.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41874a;
            if (i10 == 0) {
                r.b(obj);
                Throwable th2 = this.f41875b;
                String unused = FamilyViewModel.TAG;
                FamilyViewModel familyViewModel = FamilyViewModel.this;
                h hVar = familyViewModel._icloudUIError;
                g gVar = th2 instanceof g ? (g) th2 : null;
                a.f fVar = new a.f(gVar != null ? familyViewModel.parseErrorFromBody(gVar.f76214c) : null);
                this.f41874a = 1;
                if (hVar.I(fVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$fetchSharedPaymentDetails$lambda$6$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class O extends i implements q<InterfaceC1833h<? super ITunesAccountPaymentInfoResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f41878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41879c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f41880d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ICloudFamilyUserAction f41881e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41882f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O(long j10, FamilyViewModel familyViewModel, ICloudFamilyUserAction iCloudFamilyUserAction, Continuation continuation) {
            super(3, continuation);
            this.f41880d = j10;
            this.f41881e = iCloudFamilyUserAction;
            this.f41882f = familyViewModel;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super ITunesAccountPaymentInfoResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            FamilyViewModel familyViewModel = this.f41882f;
            O o10 = new O(this.f41880d, familyViewModel, this.f41881e, continuation);
            o10.f41878b = interfaceC1833h;
            o10.f41879c = str;
            return o10.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41877a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f41878b;
                String str = (String) this.f41879c;
                String unused = FamilyViewModel.TAG;
                Qj.m0 m0Var = new Qj.m0(new M(str, this.f41880d, this.f41881e, this.f41882f, null));
                this.f41877a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getChildSecurityQuestions$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class P extends i implements q<InterfaceC1833h<? super SecurityQuestionsResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f41884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41885c;

        public P(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super SecurityQuestionsResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            P p8 = FamilyViewModel.this.new P(continuation);
            p8.f41884b = interfaceC1833h;
            p8.f41885c = str;
            return p8.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41883a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f41884b;
                Qj.m0 m0Var = new Qj.m0(new Q(FamilyViewModel.this, (String) this.f41885c, null));
                this.f41883a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getChildSecurityQuestions$1$1", f = "FamilyViewModel.kt", l = {746, 746, 749}, m = "invokeSuspend")
    public static final class Q extends i implements p<InterfaceC1833h<? super SecurityQuestionsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f41887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41889c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f41890d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41891e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Q(FamilyViewModel familyViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f41890d = str;
            this.f41891e = familyViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Q q2 = new Q(this.f41891e, this.f41890d, continuation);
            q2.f41889c = obj;
            return q2;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super SecurityQuestionsResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((Q) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
        
            if (r7.I(r1, r6) == r0) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Exception {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.Q.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getChildSecurityQuestions$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class R extends i implements q<InterfaceC1833h<? super SecurityQuestionsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f41892a;

        public R(Continuation<? super R> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super SecurityQuestionsResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            R r10 = FamilyViewModel.this.new R(continuation);
            r10.f41892a = th2;
            return r10.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            FamilyViewModel.this.handleCommonError(this.f41892a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getCreateChildTermsAndConditions$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class S extends i implements q<InterfaceC1833h<? super ICloudTermsConditionsResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f41895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41896c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41897d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ TosDataRequest f41898e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Map f41899f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public S(Continuation continuation, FamilyViewModel familyViewModel, TosDataRequest tosDataRequest, Map map) {
            super(3, continuation);
            this.f41897d = familyViewModel;
            this.f41898e = tosDataRequest;
            this.f41899f = map;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super ICloudTermsConditionsResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            S s10 = new S(continuation, this.f41897d, this.f41898e, this.f41899f);
            s10.f41895b = interfaceC1833h;
            s10.f41896c = str;
            return s10.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41894a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f41895b;
                Qj.m0 m0Var = new Qj.m0(new T((String) this.f41896c, this.f41897d, this.f41898e, this.f41899f, null));
                this.f41894a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getCreateChildTermsAndConditions$1$1", f = "FamilyViewModel.kt", l = {781, 780, 787}, m = "invokeSuspend")
    public static final class T extends i implements p<InterfaceC1833h<? super ICloudTermsConditionsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f41900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41901b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41902c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f41903d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41904e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ TosDataRequest f41905f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Map<String, String> f41906g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public T(String str, FamilyViewModel familyViewModel, TosDataRequest tosDataRequest, Map<String, String> map, Continuation<? super T> continuation) {
            super(2, continuation);
            this.f41903d = str;
            this.f41904e = familyViewModel;
            this.f41905f = tosDataRequest;
            this.f41906g = map;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            T t9 = new T(this.f41903d, this.f41904e, this.f41905f, this.f41906g, continuation);
            t9.f41902c = obj;
            return t9;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super ICloudTermsConditionsResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((T) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
        
            if (r1.emit(r13, r11) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0086, code lost:
        
            if (r12.I(r13, r12) == r0) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Exception {
            /*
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
                com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest$Companion r8 = com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest.INSTANCE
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.T.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getCreateChildTermsAndConditions$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class U extends i implements q<InterfaceC1833h<? super ICloudTermsConditionsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f41907a;

        public U(Continuation<? super U> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super ICloudTermsConditionsResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            U u9 = FamilyViewModel.this.new U(continuation);
            u9.f41907a = th2;
            return u9.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            FamilyViewModel.this.handleCommonError(this.f41907a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getICloudLoginToken$1", f = "FamilyViewModel.kt", l = {1097, 128, 131, 134}, m = "invokeSuspend")
    public static final class V extends i implements p<InterfaceC1833h<? super String>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Zj.a f41909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public FamilyViewModel f41910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f41911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f41912d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h<String> f41914a;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC1833h<? super String> interfaceC1833h) {
                this.f41914a = interfaceC1833h;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Object objEmit = this.f41914a.emit((String) obj, continuation);
                return objEmit == p129fi.a.COROUTINE_SUSPENDED ? objEmit : Unit.f62964a;
            }
        }

        public V(Continuation<? super V> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            V v9 = FamilyViewModel.this.new V(continuation);
            v9.f41912d = obj;
            return v9;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super String> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((V) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x008b A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:17:0x0034, B:31:0x0084, B:33:0x008b, B:37:0x00a6), top: B:53:0x0034 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a6 A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #1 {all -> 0x0038, blocks: (B:17:0x0034, B:31:0x0084, B:33:0x008b, B:37:0x00a6), top: B:53:0x0034 }] */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00b2, code lost:
        
            if (r4.emit(r10, r9) == r0) goto L39;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 201
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.V.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getParentalDisclosure$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class W extends i implements q<InterfaceC1833h<? super ParentConsentTermsConditionsResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f41916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41917c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41918d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ TosDataRequest f41919e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W(Continuation continuation, FamilyViewModel familyViewModel, TosDataRequest tosDataRequest) {
            super(3, continuation);
            this.f41918d = familyViewModel;
            this.f41919e = tosDataRequest;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super ParentConsentTermsConditionsResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            W w = new W(continuation, this.f41918d, this.f41919e);
            w.f41916b = interfaceC1833h;
            w.f41917c = str;
            return w.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41915a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f41916b;
                Qj.m0 m0Var = new Qj.m0(new X((String) this.f41917c, this.f41918d, this.f41919e, null));
                this.f41915a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getParentalDisclosure$1$1", f = "FamilyViewModel.kt", l = {675, 675}, m = "invokeSuspend")
    public static final class X extends i implements p<InterfaceC1833h<? super ParentConsentTermsConditionsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f41921b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f41922c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41923d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ TosDataRequest f41924e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public X(String str, FamilyViewModel familyViewModel, TosDataRequest tosDataRequest, Continuation<? super X> continuation) {
            super(2, continuation);
            this.f41922c = str;
            this.f41923d = familyViewModel;
            this.f41924e = tosDataRequest;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            X x10 = new X(this.f41922c, this.f41923d, this.f41924e, continuation);
            x10.f41921b = obj;
            return x10;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super ParentConsentTermsConditionsResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((X) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0057, code lost:
        
            if (r1.emit(r9, r8) == r0) goto L17;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Exception {
            /*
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
                com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest$Companion r6 = com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest.INSTANCE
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.X.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getParentalDisclosure$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class Y extends i implements q<InterfaceC1833h<? super ParentConsentTermsConditionsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f41925a;

        public Y(Continuation<? super Y> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super ParentConsentTermsConditionsResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            Y y10 = FamilyViewModel.this.new Y(continuation);
            y10.f41925a = th2;
            return y10.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            FamilyViewModel.this.handleCommonError(this.f41925a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$handleCommonError$1$1", f = "FamilyViewModel.kt", l = {958}, m = "invokeSuspend")
    public static final class Z extends i implements p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41927a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ a f41929c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Z(a aVar, Continuation<? super Z> continuation) {
            super(2, continuation);
            this.f41929c = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FamilyViewModel.this.new Z(this.f41929c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((Z) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41927a;
            if (i10 == 0) {
                r.b(obj);
                h hVar = FamilyViewModel.this._icloudUIError;
                this.f41927a = 1;
                if (hVar.I(this.f41929c, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$1", f = "FamilyViewModel.kt", l = {115}, m = "invokeSuspend")
    public static final class C3496a extends i implements p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41930a;

        /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0507a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FamilyViewModel f41932a;

            public C0507a(FamilyViewModel familyViewModel) {
                this.f41932a = familyViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Object objCleanupOnAccountChange = this.f41932a.cleanupOnAccountChange(continuation);
                return objCleanupOnAccountChange == p129fi.a.COROUTINE_SUSPENDED ? objCleanupOnAccountChange : Unit.f62964a;
            }
        }

        public C3496a(Continuation<? super C3496a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FamilyViewModel.this.new C3496a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((C3496a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41930a;
            if (i10 == 0) {
                r.b(obj);
                f.f15333a.getClass();
                Qj.k0 k0Var = f.f15342j;
                C0507a c0507a = new C0507a(FamilyViewModel.this);
                this.f41930a = 1;
                Object objCollect = k0Var.f16132a.collect(new p180i8.a(c0507a), this);
                if (objCollect != aVar) {
                    objCollect = Unit.f62964a;
                }
                if (objCollect == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$a0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$isRestrictedAccountFlow$1", f = "FamilyViewModel.kt", l = {323, 327, 332, 336}, m = "invokeSuspend")
    public static final class C3497a0 extends i implements p<InterfaceC1833h<? super Boolean>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f41933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41934b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41935c;

        public C3497a0() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C3497a0 c3497a0 = new C3497a0(2, continuation);
            c3497a0.f41935c = obj;
            return c3497a0;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super Boolean> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((C3497a0) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00be  */
        /* JADX WARN: Code duplicated, block: B:39:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:42:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:44:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:50:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:51:0x00fa  */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x0105, code lost:
        
            if (r1.emit(r11, r10) == r0) goto L54;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 267
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.C3497a0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$b0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$isRestrictedAccountFlow$2", f = "FamilyViewModel.kt", l = {BR.progress}, m = "invokeSuspend")
    public static final class C3499b0 extends i implements q<InterfaceC1833h<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f41937b;

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super Boolean> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            C3499b0 c3499b0 = new C3499b0(3, continuation);
            c3499b0.f41937b = interfaceC1833h;
            return c3499b0.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41936a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f41937b;
                String unused = FamilyViewModel.TAG;
                this.f41937b = null;
                this.f41936a = 1;
                if (interfaceC1833h.emit(null, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$acceptInvitation$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class C3500c extends i implements q<InterfaceC1833h<? super AcceptFamilyInvitationResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f41939b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41940c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f41941d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41942e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3500c(FamilyViewModel familyViewModel, String str, Continuation continuation) {
            super(3, continuation);
            this.f41941d = str;
            this.f41942e = familyViewModel;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super AcceptFamilyInvitationResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            String str2 = this.f41941d;
            C3500c c3500c = new C3500c(this.f41942e, str2, continuation);
            c3500c.f41939b = interfaceC1833h;
            c3500c.f41940c = str;
            return c3500c.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41938a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f41939b;
                Qj.m0 m0Var = new Qj.m0(new C3502d(this.f41942e, (String) this.f41940c, this.f41941d, null));
                this.f41938a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$c0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$leaveFamily$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class C3501c0 extends i implements q<InterfaceC1833h<? super LeaveFamilyResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f41944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41945c;

        public C3501c0(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super LeaveFamilyResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            C3501c0 c3501c0 = FamilyViewModel.this.new C3501c0(continuation);
            c3501c0.f41944b = interfaceC1833h;
            c3501c0.f41945c = str;
            return c3501c0.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41943a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f41944b;
                Qj.m0 m0Var = new Qj.m0(new C3503d0(FamilyViewModel.this, (String) this.f41945c, null));
                this.f41943a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$acceptInvitation$1$1", f = "FamilyViewModel.kt", l = {514, 514, 521}, m = "invokeSuspend")
    public static final class C3502d extends i implements p<InterfaceC1833h<? super AcceptFamilyInvitationResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f41947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41948b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41949c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f41950d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f41951e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41952f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3502d(FamilyViewModel familyViewModel, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.f41950d = str;
            this.f41951e = str2;
            this.f41952f = familyViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C3502d c3502d = new C3502d(this.f41952f, this.f41950d, this.f41951e, continuation);
            c3502d.f41949c = obj;
            return c3502d;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super AcceptFamilyInvitationResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((C3502d) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
        
            if (r1.emit(r13, r11) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x007c, code lost:
        
            if (r12.I(r13, r12) == r0) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Exception {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.C3502d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$d0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$leaveFamily$1$1", f = "FamilyViewModel.kt", l = {BR.title, BR.title, BR.topBody}, m = "invokeSuspend")
    public static final class C3503d0 extends i implements p<InterfaceC1833h<? super LeaveFamilyResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f41953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41954b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41955c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f41956d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41957e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3503d0(FamilyViewModel familyViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f41956d = str;
            this.f41957e = familyViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C3503d0 c3503d0 = new C3503d0(this.f41957e, this.f41956d, continuation);
            c3503d0.f41955c = obj;
            return c3503d0;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super LeaveFamilyResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((C3503d0) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
        
            if (r7.I(r1, r6) == r0) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Exception {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.C3503d0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$acceptInvitation$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class C3504e extends i implements q<InterfaceC1833h<? super AcceptFamilyInvitationResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f41958a;

        public C3504e(Continuation<? super C3504e> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super AcceptFamilyInvitationResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            C3504e c3504e = FamilyViewModel.this.new C3504e(continuation);
            c3504e.f41958a = th2;
            return c3504e.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            Throwable th2 = this.f41958a;
            String unused = FamilyViewModel.TAG;
            FamilyViewModel.this.handleCommonError(th2);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$e0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$leaveFamily$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class C3505e0 extends i implements q<InterfaceC1833h<? super LeaveFamilyResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f41960a;

        public C3505e0(Continuation<? super C3505e0> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super LeaveFamilyResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            C3505e0 c3505e0 = FamilyViewModel.this.new C3505e0(continuation);
            c3505e0.f41960a = th2;
            return c3505e0.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            FamilyViewModel.this.handleCommonError(this.f41960a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$addMemberToFamily$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class C3506f extends i implements q<InterfaceC1833h<? super FamilyMemberDetailsResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f41963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41964c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f41965d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f41966e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f41967f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f41968g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f41969h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ boolean f41970j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ Boolean f41971k;
        public final /* synthetic */ FamilyViewModel l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3506f(Continuation continuation, String str, String str2, String str3, String str4, String str5, boolean z10, Boolean bool, FamilyViewModel familyViewModel) {
            super(3, continuation);
            this.f41965d = str;
            this.f41966e = str2;
            this.f41967f = str3;
            this.f41968g = str4;
            this.f41969h = str5;
            this.f41970j = z10;
            this.f41971k = bool;
            this.l = familyViewModel;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            String str2 = this.f41969h;
            C3506f c3506f = new C3506f(continuation, this.f41965d, this.f41966e, this.f41967f, this.f41968g, str2, this.f41970j, this.f41971k, this.l);
            c3506f.f41963b = interfaceC1833h;
            c3506f.f41964c = str;
            return c3506f.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41962a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f41963b;
                Qj.m0 m0Var = new Qj.m0(new C3508g((String) this.f41964c, this.f41965d, this.f41966e, this.f41967f, this.f41968g, this.f41969h, this.f41970j, this.f41971k, this.l, null));
                this.f41962a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$f0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$loginToICloud$1", f = "FamilyViewModel.kt", l = {BR.hasPrevious}, m = "invokeSuspend")
    public static final class C3507f0 extends i implements q<InterfaceC1833h<? super String>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Throwable f41973b;

        public C3507f0(Continuation<? super C3507f0> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super String> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            C3507f0 c3507f0 = FamilyViewModel.this.new C3507f0(continuation);
            c3507f0.f41973b = th2;
            return c3507f0.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41972a;
            if (i10 == 0) {
                r.b(obj);
                Throwable th2 = this.f41973b;
                boolean z10 = th2 instanceof g;
                FamilyViewModel familyViewModel = FamilyViewModel.this;
                if (z10) {
                    familyViewModel.handleCommonError(th2);
                } else {
                    String unused = FamilyViewModel.TAG;
                    h hVar = familyViewModel._icloudUIError;
                    a.c cVar = new a.c();
                    this.f41972a = 1;
                    if (hVar.I(cVar, this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$addMemberToFamily$1$1", f = "FamilyViewModel.kt", l = {853, 853, 863}, m = "invokeSuspend")
    public static final class C3508g extends i implements p<InterfaceC1833h<? super FamilyMemberDetailsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f41975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41976b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41977c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f41978d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f41979e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f41980f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f41981g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f41982h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ String f41983j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ boolean f41984k;
        public final /* synthetic */ Boolean l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f41985x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3508g(String str, String str2, String str3, String str4, String str5, String str6, boolean z10, Boolean bool, FamilyViewModel familyViewModel, Continuation<? super C3508g> continuation) {
            super(2, continuation);
            this.f41978d = str;
            this.f41979e = str2;
            this.f41980f = str3;
            this.f41981g = str4;
            this.f41982h = str5;
            this.f41983j = str6;
            this.f41984k = z10;
            this.l = bool;
            this.f41985x = familyViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C3508g c3508g = new C3508g(this.f41978d, this.f41979e, this.f41980f, this.f41981g, this.f41982h, this.f41983j, this.f41984k, this.l, this.f41985x, continuation);
            c3508g.f41977c = obj;
            return c3508g;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((C3508g) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
        
            if (r12.emit(r0, r13) == r9) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
        
            if (r1.I(r2, r13) == r9) goto L28;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Exception {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.C3508g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$loginToICloudUnreported$1", f = "FamilyViewModel.kt", l = {BR.hideSchedule, BR.hideSeparatorItemAtPosition, BR.highlightScale}, m = "invokeSuspend")
    public static final class g0 extends i implements p<InterfaceC1833h<? super String>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f41986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41987b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41988c;

        public g0() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g0 g0Var = new g0(2, continuation);
            g0Var.f41988c = obj;
            return g0Var;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super String> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((g0) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L28;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.g0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$addMemberToFamily$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class C3509h extends i implements q<InterfaceC1833h<? super FamilyMemberDetailsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f41989a;

        public C3509h(Continuation<? super C3509h> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            C3509h c3509h = FamilyViewModel.this.new C3509h(continuation);
            c3509h.f41989a = th2;
            return c3509h.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            FamilyViewModel.this.handleCommonError(this.f41989a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$organizerDsidFlow$1", f = "FamilyViewModel.kt", l = {BR.isLive, BR.isLyricRtl}, m = "invokeSuspend")
    public static final class h0 extends i implements p<InterfaceC1833h<? super Long>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f41992b;

        public h0(Continuation<? super h0> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h0 h0Var = FamilyViewModel.this.new h0(continuation);
            h0Var.f41992b = obj;
            return h0Var;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super Long> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((h0) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
        
            if (r6.emit(r4, r5) == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
        
            if (r5 == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x006c, code lost:
        
            return r0;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
            /*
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
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = com.apple.android.music.common.viewmodel.FamilyViewModel.this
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.h0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel", f = "FamilyViewModel.kt", l = {1097, 984}, m = "awaitICloudReauth")
    public static final class C3510i extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public FamilyViewModel f41994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Zj.a f41995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f41996c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f41998e;

        public C3510i(Continuation<? super C3510i> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f41996c = obj;
            this.f41998e |= Integer.MIN_VALUE;
            return FamilyViewModel.this.awaitICloudReauth(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel", f = "FamilyViewModel.kt", l = {ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 1003, 1005}, m = "performICloudReauth")
    public static final class i0 extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public FamilyViewModel f41999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f42000b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f42002d;

        public i0(Continuation<? super i0> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f42000b = obj;
            this.f42002d |= Integer.MIN_VALUE;
            return FamilyViewModel.this.performICloudReauth(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$awaitICloudReauth$reauth$1$3", f = "FamilyViewModel.kt", l = {981}, m = "invokeSuspend")
    public static final class C3511j extends i implements p<Nj.G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42003a;

        public C3511j(Continuation<? super C3511j> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FamilyViewModel.this.new C3511j(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Boolean> continuation) {
            return ((C3511j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42003a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            this.f42003a = 1;
            Object objPerformICloudReauth = FamilyViewModel.this.performICloudReauth(this);
            return objPerformICloudReauth == aVar ? aVar : objPerformICloudReauth;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j0<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j0<T> f42005a = new j0<>();

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$cancelFamilyInvitation$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class C3512k extends i implements q<InterfaceC1833h<? super FamilyMemberDetailsResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f42007b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42008c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f42009d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f42010e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3512k(FamilyViewModel familyViewModel, String str, Continuation continuation) {
            super(3, continuation);
            this.f42009d = str;
            this.f42010e = familyViewModel;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            String str2 = this.f42009d;
            C3512k c3512k = new C3512k(this.f42010e, str2, continuation);
            c3512k.f42007b = interfaceC1833h;
            c3512k.f42008c = str;
            return c3512k.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42006a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f42007b;
                Qj.m0 m0Var = new Qj.m0(new C3513l(this.f42010e, (String) this.f42008c, this.f42009d, null));
                this.f42006a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$refreshFamilyMemberDetails$1", f = "FamilyViewModel.kt", l = {897}, m = "invokeSuspend")
    public static final class k0 extends i implements p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42011a;

        public k0(Continuation<? super k0> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FamilyViewModel.this.new k0(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((k0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42011a;
            if (i10 == 0) {
                r.b(obj);
                Qj.i0 i0Var = FamilyViewModel.this._refreshFamilyMemberDetailsFlow;
                Unit unit = Unit.f62964a;
                this.f42011a = 1;
                if (i0Var.emit(unit, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$cancelFamilyInvitation$1$1", f = "FamilyViewModel.kt", l = {465, 465, 468}, m = "invokeSuspend")
    public static final class C3513l extends i implements p<InterfaceC1833h<? super FamilyMemberDetailsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f42013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f42014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42015c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f42016d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f42017e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f42018f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3513l(FamilyViewModel familyViewModel, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.f42016d = str;
            this.f42017e = str2;
            this.f42018f = familyViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C3513l c3513l = new C3513l(this.f42018f, this.f42016d, this.f42017e, continuation);
            c3513l.f42015c = obj;
            return c3513l;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((C3513l) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
        
            if (r7.I(r1, r6) == r0) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Exception {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.C3513l.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$removeMemberFromFamily$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class l0 extends i implements q<InterfaceC1833h<? super FamilyMemberDetailsResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f42020b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42021c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f42022d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f42023e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l0(Continuation continuation, long j10, FamilyViewModel familyViewModel) {
            super(3, continuation);
            this.f42022d = j10;
            this.f42023e = familyViewModel;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            l0 l0Var = new l0(continuation, this.f42022d, this.f42023e);
            l0Var.f42020b = interfaceC1833h;
            l0Var.f42021c = str;
            return l0Var.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42019a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f42020b;
                Qj.m0 m0Var = new Qj.m0(new m0((String) this.f42021c, this.f42022d, this.f42023e, null));
                this.f42019a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$cancelFamilyInvitation$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class C3514m extends i implements q<InterfaceC1833h<? super FamilyMemberDetailsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f42024a;

        public C3514m(Continuation<? super C3514m> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            C3514m c3514m = FamilyViewModel.this.new C3514m(continuation);
            c3514m.f42024a = th2;
            return c3514m.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            FamilyViewModel.this.handleCommonError(this.f42024a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$removeMemberFromFamily$1$1", f = "FamilyViewModel.kt", l = {FcKind.MULTIPLY_RADIO_LIVE_SHOW, FcKind.MULTIPLY_RADIO_LIVE_SHOW, 492}, m = "invokeSuspend")
    public static final class m0 extends i implements p<InterfaceC1833h<? super FamilyMemberDetailsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f42026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f42027b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42028c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f42029d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f42030e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f42031f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m0(String str, long j10, FamilyViewModel familyViewModel, Continuation<? super m0> continuation) {
            super(2, continuation);
            this.f42029d = str;
            this.f42030e = j10;
            this.f42031f = familyViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            m0 m0Var = new m0(this.f42029d, this.f42030e, this.f42031f, continuation);
            m0Var.f42028c = obj;
            return m0Var;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((m0) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
        
            if (r1.emit(r9, r8) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
        
            if (r9.I(r1, r8) == r0) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Exception {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.m0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkAppleIDAvailability$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class C3515n extends i implements q<InterfaceC1833h<? super AppleIdAvailabilityResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f42033b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42034c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ChildAccount f42035d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3515n(Continuation continuation, ChildAccount childAccount) {
            super(3, continuation);
            this.f42035d = childAccount;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super AppleIdAvailabilityResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            C3515n c3515n = new C3515n(continuation, this.f42035d);
            c3515n.f42033b = interfaceC1833h;
            c3515n.f42034c = str;
            return c3515n.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42032a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f42033b;
                Qj.m0 m0Var = new Qj.m0(new C3516o((String) this.f42034c, this.f42035d, null));
                this.f42032a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$removeMemberFromFamily$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class n0 extends i implements q<InterfaceC1833h<? super FamilyMemberDetailsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f42036a;

        public n0(Continuation<? super n0> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            n0 n0Var = FamilyViewModel.this.new n0(continuation);
            n0Var.f42036a = th2;
            return n0Var.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            FamilyViewModel.this.handleCommonError(this.f42036a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkAppleIDAvailability$1$1", f = "FamilyViewModel.kt", l = {722, 722}, m = "invokeSuspend")
    public static final class C3516o extends i implements p<InterfaceC1833h<? super AppleIdAvailabilityResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f42039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f42040c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ChildAccount f42041d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3516o(String str, ChildAccount childAccount, Continuation<? super C3516o> continuation) {
            super(2, continuation);
            this.f42040c = str;
            this.f42041d = childAccount;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C3516o c3516o = new C3516o(this.f42040c, this.f42041d, continuation);
            c3516o.f42039b = obj;
            return c3516o;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super AppleIdAvailabilityResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((C3516o) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
        
            if (r1.emit(r12, r10) == r0) goto L17;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Exception {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.C3516o.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$retryOnICloudUnauthorized$1", f = "FamilyViewModel.kt", l = {1020}, m = "invokeSuspend")
    public static final class o0<T> extends i implements p308oi.r<InterfaceC1833h<? super T>, Throwable, Long, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Throwable f42043b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ long f42044c;

        public o0(Continuation<? super o0> continuation) {
            super(4, continuation);
        }

        @Override // p308oi.r
        public final Object invoke(Object obj, Throwable th2, Long l, Continuation<? super Boolean> continuation) {
            long jLongValue = l.longValue();
            o0 o0Var = FamilyViewModel.this.new o0(continuation);
            o0Var.f42043b = th2;
            o0Var.f42044c = jLongValue;
            return o0Var.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            boolean zBooleanValue;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42042a;
            if (i10 == 0) {
                r.b(obj);
                Throwable th2 = this.f42043b;
                if (this.f42044c == 0) {
                    g gVar = th2 instanceof g ? (g) th2 : null;
                    if (gVar != null) {
                        FamilyViewModel familyViewModel = FamilyViewModel.this;
                        if (familyViewModel.isRejectedICloudToken(gVar)) {
                            String unused = FamilyViewModel.TAG;
                            this.f42042a = 1;
                            obj = familyViewModel.awaitICloudReauth(this);
                            if (obj == aVar) {
                                return aVar;
                            }
                        }
                        return Boolean.valueOf(zBooleanValue);
                    }
                }
                zBooleanValue = false;
                return Boolean.valueOf(zBooleanValue);
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            zBooleanValue = ((Boolean) obj).booleanValue();
            return Boolean.valueOf(zBooleanValue);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkAppleIDAvailability$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class C3517p extends i implements q<InterfaceC1833h<? super AppleIdAvailabilityResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f42046a;

        public C3517p(Continuation<? super C3517p> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super AppleIdAvailabilityResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            C3517p c3517p = FamilyViewModel.this.new C3517p(continuation);
            c3517p.f42046a = th2;
            return c3517p.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            FamilyViewModel.this.handleCommonError(this.f42046a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendInvitation$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class p0 extends i implements q<InterfaceC1833h<? super FamilyMemberDetailsResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f42049b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42050c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f42051d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f42052e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f42053f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f42054g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f42055h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f42056j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p0(Continuation continuation, String str, String str2, boolean z10, boolean z11, String str3, FamilyViewModel familyViewModel) {
            super(3, continuation);
            this.f42051d = str;
            this.f42052e = str2;
            this.f42053f = z10;
            this.f42054g = z11;
            this.f42055h = str3;
            this.f42056j = familyViewModel;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            p0 p0Var = new p0(continuation, this.f42051d, this.f42052e, this.f42053f, this.f42054g, this.f42055h, this.f42056j);
            p0Var.f42049b = interfaceC1833h;
            p0Var.f42050c = str;
            return p0Var.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42048a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f42049b;
                String str = (String) this.f42050c;
                FamilyViewModel familyViewModel = this.f42056j;
                Qj.m0 m0Var = new Qj.m0(new q0(str, this.f42051d, this.f42052e, this.f42053f, this.f42054g, this.f42055h, familyViewModel, null));
                this.f42048a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkEligibilityToOrganizeFamily$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class C3518q extends i implements q<InterfaceC1833h<? super FamilyEligibilityResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f42058b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42059c;

        public C3518q(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super FamilyEligibilityResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            C3518q c3518q = FamilyViewModel.this.new C3518q(continuation);
            c3518q.f42058b = interfaceC1833h;
            c3518q.f42059c = str;
            return c3518q.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42057a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f42058b;
                Qj.m0 m0Var = new Qj.m0(new C3519r(FamilyViewModel.this, (String) this.f42059c, null));
                this.f42057a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendInvitation$1$1", f = "FamilyViewModel.kt", l = {578, 578, 586}, m = "invokeSuspend")
    public static final class q0 extends i implements p<InterfaceC1833h<? super FamilyMemberDetailsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f42061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f42062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42063c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f42064d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f42065e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f42066f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f42067g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ boolean f42068h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ String f42069j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f42070k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q0(String str, String str2, String str3, boolean z10, boolean z11, String str4, FamilyViewModel familyViewModel, Continuation<? super q0> continuation) {
            super(2, continuation);
            this.f42064d = str;
            this.f42065e = str2;
            this.f42066f = str3;
            this.f42067g = z10;
            this.f42068h = z11;
            this.f42069j = str4;
            this.f42070k = familyViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            q0 q0Var = new q0(this.f42064d, this.f42065e, this.f42066f, this.f42067g, this.f42068h, this.f42069j, this.f42070k, continuation);
            q0Var.f42063c = obj;
            return q0Var;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((q0) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
        
            if (r1.emit(r15, r13) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
        
            if (r14.I(r15, r14) == r0) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Exception {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.q0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkEligibilityToOrganizeFamily$1$1", f = "FamilyViewModel.kt", l = {608, 607, 612}, m = "invokeSuspend")
    public static final class C3519r extends i implements p<InterfaceC1833h<? super FamilyEligibilityResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f42071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f42072b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42073c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f42074d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f42075e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3519r(FamilyViewModel familyViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f42074d = str;
            this.f42075e = familyViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C3519r c3519r = new C3519r(this.f42075e, this.f42074d, continuation);
            c3519r.f42073c = obj;
            return c3519r;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super FamilyEligibilityResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((C3519r) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
        
            if (r7.I(r1, r6) == r0) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Exception {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.C3519r.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendInvitation$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class r0 extends i implements q<InterfaceC1833h<? super FamilyMemberDetailsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f42076a;

        public r0(Continuation<? super r0> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            r0 r0Var = FamilyViewModel.this.new r0(continuation);
            r0Var.f42076a = th2;
            return r0Var.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            FamilyViewModel.this.handleCommonError(this.f42076a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkEligibilityToOrganizeFamily$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class C3520s extends i implements q<InterfaceC1833h<? super FamilyEligibilityResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f42078a;

        public C3520s(Continuation<? super C3520s> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super FamilyEligibilityResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            C3520s c3520s = FamilyViewModel.this.new C3520s(continuation);
            c3520s.f42078a = th2;
            return c3520s.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            FamilyViewModel.this.handleCommonError(this.f42078a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendTOS$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class s0 extends i implements q<InterfaceC1833h<? super ICloudBaseResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f42081b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42082c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f42083d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f42084e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f42085f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s0(FamilyViewModel familyViewModel, String str, String str2, Continuation continuation) {
            super(3, continuation);
            this.f42083d = str;
            this.f42084e = str2;
            this.f42085f = familyViewModel;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super ICloudBaseResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            s0 s0Var = new s0(this.f42085f, this.f42083d, this.f42084e, continuation);
            s0Var.f42081b = interfaceC1833h;
            s0Var.f42082c = str;
            return s0Var.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42080a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f42081b;
                Qj.m0 m0Var = new Qj.m0(new t0((String) this.f42082c, this.f42083d, this.f42084e, this.f42085f, null));
                this.f42080a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkIfICloudMember$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class C3521t extends i implements q<InterfaceC1833h<? super CheckICloudMemberResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f42087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42088c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f42089d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f42090e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3521t(FamilyViewModel familyViewModel, String str, Continuation continuation) {
            super(3, continuation);
            this.f42089d = str;
            this.f42090e = familyViewModel;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super CheckICloudMemberResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            String str2 = this.f42089d;
            C3521t c3521t = new C3521t(this.f42090e, str2, continuation);
            c3521t.f42087b = interfaceC1833h;
            c3521t.f42088c = str;
            return c3521t.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42086a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f42087b;
                Qj.m0 m0Var = new Qj.m0(new C3522u(this.f42090e, (String) this.f42088c, this.f42089d, null));
                this.f42086a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendTOS$1$1", f = "FamilyViewModel.kt", l = {692, 692}, m = "invokeSuspend")
    public static final class t0 extends i implements p<InterfaceC1833h<? super ICloudBaseResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f42092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f42093c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f42094d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f42095e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f42096f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t0(String str, String str2, String str3, FamilyViewModel familyViewModel, Continuation<? super t0> continuation) {
            super(2, continuation);
            this.f42093c = str;
            this.f42094d = str2;
            this.f42095e = str3;
            this.f42096f = familyViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            t0 t0Var = new t0(this.f42093c, this.f42094d, this.f42095e, this.f42096f, continuation);
            t0Var.f42092b = obj;
            return t0Var;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super ICloudBaseResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((t0) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
        
            if (r1.emit(r11, r9) == r0) goto L17;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Exception {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.t0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkIfICloudMember$1$1", f = "FamilyViewModel.kt", l = {657, 657, 660}, m = "invokeSuspend")
    public static final class C3522u extends i implements p<InterfaceC1833h<? super CheckICloudMemberResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f42097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f42098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42099c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f42100d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f42101e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f42102f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3522u(FamilyViewModel familyViewModel, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.f42100d = str;
            this.f42101e = str2;
            this.f42102f = familyViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C3522u c3522u = new C3522u(this.f42102f, this.f42100d, this.f42101e, continuation);
            c3522u.f42099c = obj;
            return c3522u;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super CheckICloudMemberResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((C3522u) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
        
            if (r7.I(r1, r6) == r0) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Exception {
            /*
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.C3522u.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendTOS$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class u0 extends i implements q<InterfaceC1833h<? super ICloudBaseResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f42103a;

        public u0(Continuation<? super u0> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super ICloudBaseResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            u0 u0Var = FamilyViewModel.this.new u0(continuation);
            u0Var.f42103a = th2;
            return u0Var.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            FamilyViewModel.this.handleCommonError(this.f42103a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkIfICloudMember$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class C3523v extends i implements q<InterfaceC1833h<? super CheckICloudMemberResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f42105a;

        public C3523v(Continuation<? super C3523v> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super CheckICloudMemberResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            C3523v c3523v = FamilyViewModel.this.new C3523v(continuation);
            c3523v.f42105a = th2;
            return c3523v.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            FamilyViewModel.this.handleCommonError(this.f42105a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$special$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class v0 extends i implements q<InterfaceC1833h<? super FamilyMemberDetailsResponse>, Unit, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f42108b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42109c;

        public v0(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, Unit unit, Continuation<? super Unit> continuation) {
            v0 v0Var = FamilyViewModel.this.new v0(continuation);
            v0Var.f42108b = interfaceC1833h;
            v0Var.f42109c = unit;
            return v0Var.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42107a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f42108b;
                FamilyViewModel familyViewModel = FamilyViewModel.this;
                k kVarH = Q0.H(familyViewModel.getICloudLoginToken(), familyViewModel.new J(null));
                this.f42107a = 1;
                if (Q0.q(interfaceC1833h, kVarH, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$w, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkSubscriptionStatus$1", f = "FamilyViewModel.kt", l = {BR.reaction}, m = "invokeSuspend")
    public static final class C3524w extends i implements p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f42112b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3524w(boolean z10, Continuation<? super C3524w> continuation) {
            super(2, continuation);
            this.f42112b = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C3524w(this.f42112b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((C3524w) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42111a;
            if (i10 == 0) {
                r.b(obj);
                Qb.a aVar2 = Qb.a.f15781a;
                this.f42111a = 1;
                if (Qb.a.d(aVar2, this.f42112b, this, 2) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$special$$inlined$flatMapLatest$2", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class w0 extends i implements q<InterfaceC1833h<? super ITunesAccountPaymentInfoResponse>, Long, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f42114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42115c;

        public w0(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super ITunesAccountPaymentInfoResponse> interfaceC1833h, Long l, Continuation<? super Unit> continuation) {
            w0 w0Var = FamilyViewModel.this.new w0(continuation);
            w0Var.f42114b = interfaceC1833h;
            w0Var.f42115c = l;
            return w0Var.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42113a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f42114b;
                InterfaceC1832g interfaceC1832gFetchSharedPaymentDetails = FamilyViewModel.this.fetchSharedPaymentDetails(((Number) this.f42115c).longValue(), null);
                this.f42113a = 1;
                if (Q0.q(interfaceC1833h, interfaceC1832gFetchSharedPaymentDetails, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$x, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel", f = "FamilyViewModel.kt", l = {1065, 1066}, m = "cleanupOnAccountChange")
    public static final class C3525x extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public FamilyViewModel f42117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f42118b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f42120d;

        public C3525x(Continuation<? super C3525x> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f42118b = obj;
            this.f42120d |= Integer.MIN_VALUE;
            return FamilyViewModel.this.cleanupOnAccountChange(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$updateFamilyMember$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class x0 extends i implements q<InterfaceC1833h<? super FamilyMemberDetailsResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f42122b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42123c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ICloudFamilyMember f42124d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f42125e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x0(Continuation continuation, ICloudFamilyMember iCloudFamilyMember, FamilyViewModel familyViewModel) {
            super(3, continuation);
            this.f42124d = iCloudFamilyMember;
            this.f42125e = familyViewModel;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            x0 x0Var = new x0(continuation, this.f42124d, this.f42125e);
            x0Var.f42122b = interfaceC1833h;
            x0Var.f42123c = str;
            return x0Var.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42121a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f42122b;
                Qj.m0 m0Var = new Qj.m0(new y0((String) this.f42123c, this.f42124d, this.f42125e, null));
                this.f42121a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$y, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createChildAccount$$inlined$flatMapLatest$1", f = "FamilyViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class C3526y extends i implements q<InterfaceC1833h<? super CreateChildAccountResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f42127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42128c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f42129d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ChildAccount f42130e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3526y(Continuation continuation, FamilyViewModel familyViewModel, ChildAccount childAccount) {
            super(3, continuation);
            this.f42129d = familyViewModel;
            this.f42130e = childAccount;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super CreateChildAccountResponse> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            C3526y c3526y = new C3526y(continuation, this.f42129d, this.f42130e);
            c3526y.f42127b = interfaceC1833h;
            c3526y.f42128c = str;
            return c3526y.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42126a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f42127b;
                Qj.m0 m0Var = new Qj.m0(new C3527z((String) this.f42128c, this.f42129d, this.f42130e, null));
                this.f42126a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$updateFamilyMember$1$1", f = "FamilyViewModel.kt", l = {BR.stationTitle, BR.stationTitle, BR.subImageUrl}, m = "invokeSuspend")
    public static final class y0 extends i implements p<InterfaceC1833h<? super FamilyMemberDetailsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f42131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f42132b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42133c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f42134d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ICloudFamilyMember f42135e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f42136f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y0(String str, ICloudFamilyMember iCloudFamilyMember, FamilyViewModel familyViewModel, Continuation<? super y0> continuation) {
            super(2, continuation);
            this.f42134d = str;
            this.f42135e = iCloudFamilyMember;
            this.f42136f = familyViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            y0 y0Var = new y0(this.f42134d, this.f42135e, this.f42136f, continuation);
            y0Var.f42133c = obj;
            return y0Var;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((y0) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
        
            if (r1.emit(r10, r9) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x007b, code lost:
        
            if (r10.I(r1, r9) == r0) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Exception {
            /*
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
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember$Companion r7 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember.INSTANCE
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.y0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$z, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createChildAccount$1$1", f = "FamilyViewModel.kt", l = {816, 815, 820}, m = "invokeSuspend")
    public static final class C3527z extends i implements p<InterfaceC1833h<? super CreateChildAccountResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC1833h f42137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f42138b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42139c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f42140d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f42141e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ ChildAccount f42142f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3527z(String str, FamilyViewModel familyViewModel, ChildAccount childAccount, Continuation<? super C3527z> continuation) {
            super(2, continuation);
            this.f42140d = str;
            this.f42141e = familyViewModel;
            this.f42142f = childAccount;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C3527z c3527z = new C3527z(this.f42140d, this.f42141e, this.f42142f, continuation);
            c3527z.f42139c = obj;
            return c3527z;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super CreateChildAccountResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((C3527z) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
        
            if (r1.emit(r10, r9) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
        
            if (r10.I(r1, r9) == r0) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Exception {
            /*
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
                com.apple.android.music.storeapi.model.responses.icloud.ChildAccount$Companion r7 = com.apple.android.music.storeapi.model.responses.icloud.ChildAccount.INSTANCE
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.C3527z.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$updateFamilyMember$2", f = "FamilyViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class z0 extends i implements q<InterfaceC1833h<? super FamilyMemberDetailsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f42143a;

        public z0(Continuation<? super z0> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super FamilyMemberDetailsResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            z0 z0Var = FamilyViewModel.this.new z0(continuation);
            z0Var.f42143a = th2;
            return z0Var.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            FamilyViewModel.this.handleCommonError(this.f42143a);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamilyViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this.json = s.a(new f1(4));
        this.BAG_VALUE_FAMILY_SETUP_LEARN_MORE = "https://support.apple.com/kb/HT201060";
        this.BAG_VALUE_CHILDTRANSFER_LEARN_MORE = "https://support.apple.com/kb/ht201080";
        this.icloudLoginMutex = d.a();
        this.icloudReAuthMutex = d.a();
        Qj.o0 o0VarB = Qj.q0.b(1, 0, null, 6);
        o0VarB.a(Unit.f62964a);
        this._refreshFamilyMemberDetailsFlow = o0VarB;
        Pj.c cVarA = Pj.k.a(-2, 6, null);
        this._icloudUIError = cVarA;
        this.icloudUIError = Q0.D(cVarA);
        C1699g.c(c0.a(this), null, null, new C3496a(null), 3);
        k kVarH = Q0.H(o0VarB, new v0(null));
        b bVar = b.f26480b;
        this.familyMemberDetailsFlow = Q0.E(new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, bVar)), new I(null)), c0.a(this), Qj.u0.a.a(3), null);
        InterfaceC1832g<Long> interfaceC1832gO = Q0.o(new Qj.m0(new h0(null)));
        this.organizerDsidFlow = interfaceC1832gO;
        this.sharedPaymentDetailsFlow = Q0.E(Q0.z(Q0.H(interfaceC1832gO, new w0(null)), bVar), c0.a(this), Qj.u0.a.a(3), null);
        this.isRestrictedAccountFlow = new C1850z(Q0.z(new Qj.m0(new C3497a0(2, null)), bVar), new C3499b0(3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x0060 A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #0 {all -> 0x005e, blocks: (B:21:0x004f, B:23:0x0053, B:31:0x0060), top: B:38:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object awaitICloudReauth(Continuation<? super Boolean> continuation) {
        C3510i c3510i;
        Zj.a aVar;
        if (continuation instanceof C3510i) {
            c3510i = (C3510i) continuation;
            int i10 = c3510i.f41998e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3510i.f41998e = i10 - Integer.MIN_VALUE;
            } else {
                c3510i = new C3510i(continuation);
            }
        } else {
            c3510i = new C3510i(continuation);
        }
        Object obj = c3510i.f41996c;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c3510i.f41998e;
        try {
            if (i11 == 0) {
                r.b(obj);
                aVar = this.icloudReAuthMutex;
                c3510i.f41994a = this;
                c3510i.f41995b = aVar;
                c3510i.f41998e = 1;
                if (aVar.a(c3510i) != aVar2) {
                }
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            Zj.a aVar3 = c3510i.f41995b;
            FamilyViewModel familyViewModel = c3510i.f41994a;
            r.b(obj);
            aVar = aVar3;
            this = familyViewModel;
            Nj.N<Boolean> nA = this.icloudReAuthDeferred;
            if (nA == null) {
                nA = C1699g.a(c0.a(this), null, null, this.new C3511j(null), 3);
                this.icloudReAuthDeferred = nA;
            } else {
                if (!nA.isActive()) {
                    nA = null;
                }
                if (nA == null) {
                    nA = C1699g.a(c0.a(this), null, null, this.new C3511j(null), 3);
                    this.icloudReAuthDeferred = nA;
                }
            }
            aVar.b(null);
            c3510i.f41994a = null;
            c3510i.f41995b = null;
            c3510i.f41998e = 2;
            Object objL = nA.l(c3510i);
            return objL == aVar2 ? aVar2 : objL;
        } catch (Throwable th2) {
            aVar.b(null);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
    
        if (r7 == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cleanupOnAccountChange(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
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
            r0.<init>(r7)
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
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.cleanupOnAccountChange(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC1832g<ITunesAccountPaymentInfoResponse> fetchSharedPaymentDetails(long organizerDsid, ICloudFamilyUserAction userAction) {
        return new C1850z(retryOnICloudUnauthorized(Q0.H(this.isRestrictedAccountFlow, new K(organizerDsid, this, userAction, null))), new N(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC1832g<String> getICloudLoginToken() {
        return new Qj.m0(new V(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getOrganizerStoreFront() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Locale locale = AppleMusicApplication.a.a().getResources().getConfiguration().locale;
        l.d(locale);
        String country = locale.getCountry();
        return (country == null || country.length() == 0) ? "US" : country;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isRejectedICloudToken(g gVar) {
        if (gVar.f76212a != 401) {
            return false;
        }
        Y8.a errorFromBody = parseErrorFromBody(gVar.f76214c);
        Integer numA = errorFromBody != null ? errorFromBody.a() : null;
        return (numA == null || numA.intValue() != 402) && (numA == null || numA.intValue() != 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(gk.g Json) {
        l.g(Json, "$this$Json");
        Json.f58912c = true;
        return Unit.f62964a;
    }

    private final InterfaceC1832g<String> loginToICloud(boolean isSignInComplete, String passwordString) {
        return new C1850z(loginToICloudUnreported(isSignInComplete, passwordString), new C3507f0(null));
    }

    public static /* synthetic */ InterfaceC1832g loginToICloud$default(FamilyViewModel familyViewModel, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        return familyViewModel.loginToICloud(z10, str);
    }

    private final InterfaceC1832g<String> loginToICloudUnreported(boolean isSignInComplete, String passwordString) {
        C4153i.f51285a.getClass();
        Qj.m0 m0Var = new Qj.m0(new g0(2, null));
        Xj.c cVar = Nj.Y.f13596a;
        return Q0.z(m0Var, b.f26480b);
    }

    public static /* synthetic */ InterfaceC1832g loginToICloudUnreported$default(FamilyViewModel familyViewModel, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        return familyViewModel.loginToICloudUnreported(z10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008f, code lost:
    
        if (r9 == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object performICloudReauth(kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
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
            r0.<init>(r9)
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
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.viewmodel.FamilyViewModel.performICloudReauth(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final <T> InterfaceC1832g<T> retryOnICloudUnauthorized(InterfaceC1832g<? extends T> interfaceC1832g) {
        return new Qj.C(interfaceC1832g, new o0(null));
    }

    public static /* synthetic */ InterfaceC1832g sendInvitation$default(FamilyViewModel familyViewModel, String str, boolean z10, boolean z11, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        if ((i10 & 16) != 0) {
            str3 = null;
        }
        return familyViewModel.sendInvitation(str, z10, z11, str2, str3);
    }

    public final InterfaceC1832g<AcceptFamilyInvitationResponse> acceptInvitation(String inviteCode) {
        l.g(inviteCode, "inviteCode");
        k kVarH = Q0.H(getICloudLoginToken(), new C3500c(this, inviteCode, null));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new C3504e(null));
    }

    public final InterfaceC1832g<FamilyMemberDetailsResponse> addMemberToFamily(String appleId, String password, String appleIdForPurchases, String appleIdForPurchasesPassword, String verificationToken, Boolean hasAskToBuyEnabled, boolean mandateAskToBuy) {
        l.g(appleId, "appleId");
        l.g(password, "password");
        l.g(appleIdForPurchases, "appleIdForPurchases");
        l.g(appleIdForPurchasesPassword, "appleIdForPurchasesPassword");
        l.g(verificationToken, "verificationToken");
        k kVarH = Q0.H(getICloudLoginToken(), new C3506f(null, appleId, password, appleIdForPurchases, appleIdForPurchasesPassword, verificationToken, mandateAskToBuy, hasAskToBuyEnabled, this));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new C3509h(null));
    }

    public final InterfaceC1832g<FamilyMemberDetailsResponse> cancelFamilyInvitation(String cancelInviteForEmailID) {
        l.g(cancelInviteForEmailID, "cancelInviteForEmailID");
        k kVarH = Q0.H(getICloudLoginToken(), new C3512k(this, cancelInviteForEmailID, null));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new C3514m(null));
    }

    public final InterfaceC1832g<AppleIdAvailabilityResponse> checkAppleIDAvailability(ChildAccount account) {
        l.g(account, "account");
        k kVarH = Q0.H(getICloudLoginToken(), new C3515n(null, account));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new C3517p(null));
    }

    public final InterfaceC1832g<FamilyEligibilityResponse> checkEligibilityToOrganizeFamily() {
        k kVarH = Q0.H(getICloudLoginToken(), new C3518q(null));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new C3520s(null));
    }

    public final InterfaceC1832g<CheckICloudMemberResponse> checkIfICloudMember(String emailId) {
        l.g(emailId, "emailId");
        k kVarH = Q0.H(getICloudLoginToken(), new C3521t(this, emailId, null));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new C3523v(null));
    }

    public final void checkSubscriptionStatus(boolean forceCheck) {
        C1699g.c(c0.a(this), null, null, new C3524w(forceCheck, null), 3);
    }

    public final InterfaceC1832g<CreateChildAccountResponse> createChildAccount(ChildAccount childAccount) {
        l.g(childAccount, "childAccount");
        k kVarH = Q0.H(getICloudLoginToken(), new C3526y(null, this, childAccount));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new A(null));
    }

    public final InterfaceC1832g<FamilyResponse> createFamilyIfEligible() {
        k kVarH = Q0.H(getICloudLoginToken(), new B(null));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new D(null));
    }

    public final InterfaceC1832g<ICloudBaseResponse> declineInvitation(String inviteCode) {
        l.g(inviteCode, "inviteCode");
        k kVarH = Q0.H(getICloudLoginToken(), new E(this, inviteCode, null));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new G(null));
    }

    public final String getBAG_VALUE_CHILDTRANSFER_LEARN_MORE() {
        return this.BAG_VALUE_CHILDTRANSFER_LEARN_MORE;
    }

    public final String getBAG_VALUE_FAMILY_SETUP_LEARN_MORE() {
        return this.BAG_VALUE_FAMILY_SETUP_LEARN_MORE;
    }

    public final ChildAccount getChildAccountToCreate() {
        return this.childAccountToCreate;
    }

    public final InterfaceC1832g<SecurityQuestionsResponse> getChildSecurityQuestions() {
        k kVarH = Q0.H(getICloudLoginToken(), new P(null));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new R(null));
    }

    public final InterfaceC1832g<ICloudTermsConditionsResponse> getCreateChildTermsAndConditions(TosDataRequest tosData, Map<String, String> params) {
        l.g(tosData, "tosData");
        k kVarH = Q0.H(getICloudLoginToken(), new S(null, this, tosData, params));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new U(null));
    }

    public final Qj.x0<FamilyMemberDetailsResponse> getFamilyMemberDetailsFlow() {
        return this.familyMemberDetailsFlow;
    }

    public final InterfaceC1832g<a> getIcloudUIError() {
        return this.icloudUIError;
    }

    public final int getMaximumChildAge() {
        return this.maximumChildAge;
    }

    public final Long getOrganizerDsid() {
        return this.organizerDsid;
    }

    public final InterfaceC1832g<ParentConsentTermsConditionsResponse> getParentalDisclosure(TosDataRequest tosData) {
        l.g(tosData, "tosData");
        k kVarH = Q0.H(getICloudLoginToken(), new W(null, this, tosData));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new Y(null));
    }

    public final InterfaceC1832g<ITunesAccountPaymentInfoResponse> getSharedPaymentDetailsFlow() {
        return this.sharedPaymentDetailsFlow;
    }

    public final InterfaceC1832g<ITunesAccountPaymentInfoResponse> getSharedPaymentDetailsWithUserAction(long dsid, ICloudFamilyUserAction userAction) {
        InterfaceC1832g<ITunesAccountPaymentInfoResponse> interfaceC1832gFetchSharedPaymentDetails = fetchSharedPaymentDetails(dsid, userAction);
        Xj.c cVar = Nj.Y.f13596a;
        return Q0.z(interfaceC1832gFetchSharedPaymentDetails, b.f26480b);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    public final void handleCommonError(Throwable throwable) {
        a hVar;
        String string;
        l.g(throwable, "throwable");
        if (throwable instanceof g) {
            g gVar = (g) throwable;
            Y8.a errorFromBody = parseErrorFromBody(gVar.f76214c);
            throwable.toString();
            int i10 = gVar.f76212a;
            if (i10 == 401) {
                Integer numA = errorFromBody != null ? errorFromBody.a() : null;
                if (numA != null && numA.intValue() == 402) {
                    hVar = new a.C0508a(errorFromBody);
                } else {
                    hVar = (numA != null && numA.intValue() == 1) ? new a.h(errorFromBody) : new a.e(errorFromBody);
                }
            } else if (i10 == 409) {
                Integer numA2 = errorFromBody != null ? errorFromBody.a() : null;
                if (numA2 != null && numA2.intValue() == 2) {
                    hVar = new a.d(errorFromBody);
                } else {
                    hVar = new a.g(errorFromBody != null ? errorFromBody.c() : null, errorFromBody != null ? errorFromBody.b() : null, errorFromBody);
                }
            } else if (i10 == 422) {
                Integer numA3 = errorFromBody != null ? errorFromBody.a() : null;
                if (numA3 != null && numA3.intValue() == 40) {
                    hVar = new a.b(errorFromBody.c(), errorFromBody.b(), errorFromBody);
                } else {
                    if (errorFromBody == null || (string = errorFromBody.c()) == null) {
                        string = getApplication().getString(com.apple.android.music.R.string.network_error_title);
                        l.f(string, "getString(...)");
                    }
                    hVar = new a.g(string, errorFromBody != null ? errorFromBody.b() : null, errorFromBody);
                }
            } else if (i10 == 500 || i10 == 503) {
                hVar = new a.g(errorFromBody != null ? errorFromBody.c() : null, errorFromBody != null ? errorFromBody.b() : null, errorFromBody);
                if ((errorFromBody != null ? errorFromBody.c() : null) == null) {
                    if ((errorFromBody != null ? errorFromBody.b() : null) == null) {
                        hVar = null;
                    }
                }
            } else {
                hVar = null;
            }
            if (hVar != null) {
                C1699g.c(c0.a(this), null, null, new Z(hVar, null), 3);
            }
        }
    }

    public final boolean isCVVValidation(String verificationType) {
        return (ICLOUD_VERIFICATIONTYPE_SMS.equalsIgnoreCase(verificationType) || ICLOUD_VERIFICATIONTYPE_PUSH.equalsIgnoreCase(verificationType)) ? false : true;
    }

    public final InterfaceC1832g<Boolean> isRestrictedAccountFlow() {
        return this.isRestrictedAccountFlow;
    }

    public final InterfaceC1832g<LeaveFamilyResponse> leaveFamily() {
        k kVarH = Q0.H(getICloudLoginToken(), new C3501c0(null));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new C3505e0(null));
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        this.childAccountToCreate = null;
    }

    public final Y8.a parseErrorFromBody(String body) {
        if (body == null) {
            return null;
        }
        try {
            return (Y8.a) new Gson().fromJson(body, Y8.a.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void refreshFamilyMemberDetails() {
        C1699g.c(c0.a(this), null, null, new k0(null), 3);
    }

    public final InterfaceC1832g<FamilyMemberDetailsResponse> removeMemberFromFamily(long familyMemberDsid) {
        k kVarH = Q0.H(getICloudLoginToken(), new l0(null, familyMemberDsid, this));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new n0(null));
    }

    public final InterfaceC1832g<FamilyMemberDetailsResponse> sendInvitation(String emailId, boolean isResend, boolean isAskToBuy, String membershipStatus, String cvvVerificationToken) {
        l.g(emailId, "emailId");
        k kVarH = Q0.H(getICloudLoginToken(), new p0(null, emailId, cvvVerificationToken, isAskToBuy, isResend, membershipStatus, this));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new r0(null));
    }

    public final InterfaceC1832g<ICloudBaseResponse> sendTOS(String emailId, String tosVersion) {
        l.g(emailId, "emailId");
        l.g(tosVersion, "tosVersion");
        k kVarH = Q0.H(getICloudLoginToken(), new s0(this, emailId, tosVersion, null));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new u0(null));
    }

    public final void setChildAccountToCreate(ChildAccount childAccount) {
        this.childAccountToCreate = childAccount;
    }

    public final void setMaximumChildAge(int i10) {
        this.maximumChildAge = i10;
    }

    public final void setOrganizerDsid(Long l) {
        this.organizerDsid = l;
    }

    public final InterfaceC1832g<FamilyMemberDetailsResponse> updateFamilyMember(ICloudFamilyMember familyMember) {
        l.g(familyMember, "familyMember");
        k kVarH = Q0.H(getICloudLoginToken(), new x0(null, familyMember, this));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new z0(null));
    }

    public final InterfaceC1832g<AppleIdValidityResponse> validateAppleId(String appleId, String password) {
        l.g(appleId, "appleId");
        l.g(password, "password");
        k kVarH = Q0.H(getICloudLoginToken(), new A0(this, appleId, password, null));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new C0(null));
    }

    public final InterfaceC1832g<VerifyCVVResponse> verifyCVV(ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfo, String cvv) {
        l.g(iTunesAccountPaymentInfo, "iTunesAccountPaymentInfo");
        l.g(cvv, "cvv");
        k kVarH = Q0.H(getICloudLoginToken(), new D0(null, iTunesAccountPaymentInfo, cvv, this));
        Xj.c cVar = Nj.Y.f13596a;
        return new C1850z(retryOnICloudUnauthorized(Q0.z(kVarH, b.f26480b)), new F0(null));
    }
}
