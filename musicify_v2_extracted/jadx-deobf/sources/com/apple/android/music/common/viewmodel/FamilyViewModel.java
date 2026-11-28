package com.apple.android.music.common.viewmodel;

import ai.C8540q;
import ai.C8541r;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.model.CommerceBaseResponse;
import com.apple.android.music.commerce.model.SecurityTypeResponse;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.model.FcKind;
import com.apple.android.music.playback.C13449BR;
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
import com.apple.android.music.utils.C15564i;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.AmsApiKt;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p120Fb.C1410v;
import p199J7.C2850b;
import p212K.C3009f1;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4066N;
import p324P9.C4594f;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.InterfaceC4682h;
import p347Qb.C4777a;
import p355Qj.C4826C;
import p355Qj.C4831E0;
import p355Qj.C4853a0;
import p355Qj.C4873k0;
import p355Qj.C4877m0;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p355Qj.C4902z;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4869i0;
import p355Qj.InterfaceC4893u0;
import p355Qj.InterfaceC4899x0;
import p376Rj.C5496k;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p506Y8.C7948a;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p660gk.AbstractC18808c;
import p660gk.C18812g;
import p660gk.C18824s;
import p690i8.C19127a;
import p690i8.C19128b;
import p712ja.C19388L0;
import p712ja.C19422c;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p883tb.C23314g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ±\u00012\u00020\u0001:\u0002²\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\n2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\n¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010$\u001a\u00020\u0013¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010'\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)J\u001d\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\n2\u0006\u0010*\u001a\u00020\u0013¢\u0006\u0004\b,\u0010&J\u001b\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\n2\u0006\u0010*\u001a\u00020\u0013¢\u0006\u0004\b.\u0010&JI\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010/\u001a\u00020\u00132\b\b\u0002\u00100\u001a\u00020\u000e2\b\b\u0002\u00101\u001a\u00020\u000e2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060\n¢\u0006\u0004\b7\u0010#J\u0015\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080\n¢\u0006\u0004\b9\u0010#J\u001d\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0\n2\u0006\u0010/\u001a\u00020\u0013¢\u0006\u0004\b;\u0010&J\u001b\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\n2\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b?\u0010@J%\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0\n2\u0006\u0010/\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\u0013¢\u0006\u0004\bB\u0010CJ\u001b\u0010G\u001a\b\u0012\u0004\u0012\u00020F0\n2\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bG\u0010HJ\u0015\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0\n¢\u0006\u0004\bJ\u0010#J3\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010M0\n2\u0006\u0010=\u001a\u00020<2\u0014\u0010L\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010K¢\u0006\u0004\bN\u0010OJ\u001d\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Q0\n2\u0006\u0010P\u001a\u00020D¢\u0006\u0004\bR\u0010HJO\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n2\u0006\u0010S\u001a\u00020\u00132\u0006\u0010T\u001a\u00020\u00132\u0006\u0010U\u001a\u00020\u00132\u0006\u0010V\u001a\u00020\u00132\u0006\u0010W\u001a\u00020\u00132\b\u0010X\u001a\u0004\u0018\u00010\u000e2\u0006\u0010Y\u001a\u00020\u000e¢\u0006\u0004\bZ\u0010[J%\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\\0\n2\u0006\u0010S\u001a\u00020\u00132\u0006\u0010T\u001a\u00020\u0013¢\u0006\u0004\b]\u0010CJ\r\u0010^\u001a\u00020\u0010¢\u0006\u0004\b^\u0010_J\u0015\u0010b\u001a\u00020\u00102\u0006\u0010a\u001a\u00020`¢\u0006\u0004\bb\u0010cJ\u0019\u0010f\u001a\u0004\u0018\u00010e2\b\u0010d\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020\u0010H\u0014¢\u0006\u0004\bh\u0010_J\u0017\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\nH\u0002¢\u0006\u0004\bi\u0010#J-\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\n2\b\b\u0002\u0010j\u001a\u00020\u000e2\n\b\u0002\u0010k\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\bl\u0010mJ-\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\n2\b\b\u0002\u0010j\u001a\u00020\u000e2\n\b\u0002\u0010k\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\bn\u0010mJ)\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010o\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\bp\u0010\rJ\u000f\u0010q\u001a\u00020\u0013H\u0002¢\u0006\u0004\bq\u0010rJ\u0010\u0010s\u001a\u00020\u000eH\u0082@¢\u0006\u0004\bs\u0010tJ\u0010\u0010u\u001a\u00020\u000eH\u0082@¢\u0006\u0004\bu\u0010tJ%\u0010w\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010v*\b\u0012\u0004\u0012\u00028\u00000\nH\u0002¢\u0006\u0004\bw\u0010xJ\u0013\u0010z\u001a\u00020\u000e*\u00020yH\u0002¢\u0006\u0004\bz\u0010{J\u0010\u0010|\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b|\u0010tR\u0014\u0010~\u001a\u00020}8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001e\u0010\u0080\u0001\u001a\u00020\u00138\u0006X\u0086D¢\u0006\u000f\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0005\b\u0082\u0001\u0010rR\u001e\u0010\u0083\u0001\u001a\u00020\u00138\u0006X\u0086D¢\u0006\u000f\n\u0006\b\u0083\u0001\u0010\u0081\u0001\u001a\u0005\b\u0084\u0001\u0010rR)\u0010o\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bo\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R*\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R+\u0010\u0091\u0001\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0099\u0001R\"\u0010\u009c\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001e\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001f\u0010£\u0001\u001a\n\u0012\u0005\u0012\u00030¢\u00010¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\"\u0010¥\u0001\u001a\t\u0012\u0005\u0012\u00030¢\u00010\n8\u0006¢\u0006\u000f\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0005\b§\u0001\u0010#R%\u0010©\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001e0¨\u00018\u0006¢\u0006\u0010\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001R\u001d\u0010\u00ad\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010¦\u0001R#\u0010®\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006¢\u0006\u000f\n\u0006\b®\u0001\u0010¦\u0001\u001a\u0005\b¯\u0001\u0010#R#\u0010°\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n8\u0006¢\u0006\u000f\n\u0006\b°\u0001\u0010¦\u0001\u001a\u0005\b°\u0001\u0010#¨\u0006³\u0001"}, m26487d2 = {"Lcom/apple/android/music/common/viewmodel/FamilyViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", AccountProperties.DSID, "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;", "userAction", "LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;", "getSharedPaymentDetailsWithUserAction", "(JLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;)LQj/g;", "", "forceCheck", "", "checkSubscriptionStatus", "(Z)V", "", "verificationType", "isCVVValidation", "(Ljava/lang/String;)Z", "iTunesAccountPaymentInfo", "cvv", "Lcom/apple/android/music/storeapi/model/responses/icloud/VerifyCVVResponse;", "verifyCVV", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;Ljava/lang/String;)LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "familyMember", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;", "updateFamilyMember", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/LeaveFamilyResponse;", "leaveFamily", "()LQj/g;", "cancelInviteForEmailID", "cancelFamilyInvitation", "(Ljava/lang/String;)LQj/g;", "familyMemberDsid", "removeMemberFromFamily", "(J)LQj/g;", "inviteCode", "Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse;", "acceptInvitation", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;", "declineInvitation", "emailId", "isResend", "isAskToBuy", "membershipStatus", "cvvVerificationToken", "sendInvitation", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse;", "checkEligibilityToOrganizeFamily", "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse;", "createFamilyIfEligible", "Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;", "checkIfICloudMember", "Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;", "tosData", "Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse;", "getParentalDisclosure", "(Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;)LQj/g;", "tosVersion", "sendTOS", "(Ljava/lang/String;Ljava/lang/String;)LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;", "account", "Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse;", "checkAppleIDAvailability", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/SecurityQuestionsResponse;", "getChildSecurityQuestions", "", "params", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;", "getCreateChildTermsAndConditions", "(Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;Ljava/util/Map;)LQj/g;", "childAccount", "Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse;", "createChildAccount", "appleId", "password", "appleIdForPurchases", "appleIdForPurchasesPassword", "verificationToken", "hasAskToBuyEnabled", "mandateAskToBuy", "addMemberToFamily", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)LQj/g;", "Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse;", "validateAppleId", "refreshFamilyMemberDetails", "()V", "", "throwable", "handleCommonError", "(Ljava/lang/Throwable;)V", TtmlNode.TAG_BODY, "LY8/a;", "parseErrorFromBody", "(Ljava/lang/String;)LY8/a;", "onCleared", "getICloudLoginToken", "isSignInComplete", "passwordString", "loginToICloud", "(ZLjava/lang/String;)LQj/g;", "loginToICloudUnreported", "organizerDsid", "fetchSharedPaymentDetails", "getOrganizerStoreFront", "()Ljava/lang/String;", "awaitICloudReauth", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performICloudReauth", "T", "retryOnICloudUnauthorized", "(LQj/g;)LQj/g;", "Ltb/g;", "isRejectedICloudToken", "(Ltb/g;)Z", "cleanupOnAccountChange", "Lgk/c;", "json", "Lgk/c;", "BAG_VALUE_FAMILY_SETUP_LEARN_MORE", "Ljava/lang/String;", "getBAG_VALUE_FAMILY_SETUP_LEARN_MORE", "BAG_VALUE_CHILDTRANSFER_LEARN_MORE", "getBAG_VALUE_CHILDTRANSFER_LEARN_MORE", "Ljava/lang/Long;", "getOrganizerDsid", "()Ljava/lang/Long;", "setOrganizerDsid", "(Ljava/lang/Long;)V", "", "maximumChildAge", "I", "getMaximumChildAge", "()I", "setMaximumChildAge", "(I)V", "childAccountToCreate", "Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;", "getChildAccountToCreate", "()Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;", "setChildAccountToCreate", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)V", "LZj/a;", "icloudLoginMutex", "LZj/a;", "icloudReAuthMutex", "LNj/N;", "icloudReAuthDeferred", "LNj/N;", "LQj/i0;", "_refreshFamilyMemberDetailsFlow", "LQj/i0;", "LPj/h;", "Lcom/apple/android/music/common/viewmodel/a;", "_icloudUIError", "LPj/h;", "icloudUIError", "LQj/g;", "getIcloudUIError", "LQj/x0;", "familyMemberDetailsFlow", "LQj/x0;", "getFamilyMemberDetailsFlow", "()LQj/x0;", "organizerDsidFlow", "sharedPaymentDetailsFlow", "getSharedPaymentDetailsFlow", "isRestrictedAccountFlow", "Companion", "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FamilyViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    public static final String ICLOUD_VERIFICATIONTYPE_PUSH = "Push";
    public static final String ICLOUD_VERIFICATIONTYPE_SKIP = "SKIP";
    public static final String ICLOUD_VERIFICATIONTYPE_SMS = "SMS";
    private static final String TAG = "FamilyViewModel";
    private final String BAG_VALUE_CHILDTRANSFER_LEARN_MORE;
    private final String BAG_VALUE_FAMILY_SETUP_LEARN_MORE;
    private final InterfaceC4682h<AbstractC12039a> _icloudUIError;
    private final InterfaceC4869i0<Unit> _refreshFamilyMemberDetailsFlow;
    private ChildAccount childAccountToCreate;
    private final InterfaceC4899x0<FamilyMemberDetailsResponse> familyMemberDetailsFlow;
    private final InterfaceC8346a icloudLoginMutex;
    private InterfaceC4066N<Boolean> icloudReAuthDeferred;
    private final InterfaceC8346a icloudReAuthMutex;
    private final InterfaceC4864g<AbstractC12039a> icloudUIError;
    private final InterfaceC4864g<Boolean> isRestrictedAccountFlow;
    private final AbstractC18808c json;
    private int maximumChildAge;
    private Long organizerDsid;
    private final InterfaceC4864g<Long> organizerDsidFlow;
    private final InterfaceC4864g<ITunesAccountPaymentInfoResponse> sharedPaymentDetailsFlow;

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$A */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createChildAccount$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11955A extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super CreateChildAccountResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f42986a;

        public C11955A(Continuation<? super C11955A> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super CreateChildAccountResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C11955A c11955a = FamilyViewModel.this.new C11955A(continuation);
            c11955a.f42986a = th2;
            return c11955a.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            FamilyViewModel.this.handleCommonError(this.f42986a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$A0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$validateAppleId$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C11956A0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super AppleIdValidityResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42988a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f42989b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f42990c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f42991d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f42992e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ FamilyViewModel f42993f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11956A0(FamilyViewModel familyViewModel, String str, String str2, Continuation continuation) {
            super(3, continuation);
            this.f42991d = str;
            this.f42992e = str2;
            this.f42993f = familyViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super AppleIdValidityResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            C11956A0 c11956a0 = new C11956A0(this.f42993f, this.f42991d, this.f42992e, continuation);
            c11956a0.f42989b = interfaceC4866h;
            c11956a0.f42990c = str;
            return c11956a0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42988a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f42989b;
                C4877m0 c4877m0 = new C4877m0(new C11958B0((String) this.f42990c, this.f42991d, this.f42992e, this.f42993f, null));
                this.f42988a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$B */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createFamilyIfEligible$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C11957B extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42994a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f42995b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f42996c;

        public C11957B(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super FamilyResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            C11957B c11957b = FamilyViewModel.this.new C11957B(continuation);
            c11957b.f42995b = interfaceC4866h;
            c11957b.f42996c = str;
            return c11957b.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42994a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f42995b;
                C4877m0 c4877m0 = new C4877m0(new C11959C(FamilyViewModel.this, (String) this.f42996c, null));
                this.f42994a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$B0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$validateAppleId$1$1", m24904f = "FamilyViewModel.kt", m24905l = {879, 879, 884}, m24906m = "invokeSuspend")
    public static final class C11958B0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super AppleIdValidityResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f42998a;

        /* JADX INFO: renamed from: b */
        public int f42999b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43000c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43001d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f43002e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f43003f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ FamilyViewModel f43004g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11958B0(String str, String str2, String str3, FamilyViewModel familyViewModel, Continuation<? super C11958B0> continuation) {
            super(2, continuation);
            this.f43001d = str;
            this.f43002e = str2;
            this.f43003f = str3;
            this.f43004g = familyViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11958B0 c11958b0 = new C11958B0(this.f43001d, this.f43002e, this.f43003f, this.f43004g, continuation);
            c11958b0.f43000c = obj;
            return c11958b0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super AppleIdValidityResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C11958B0) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006e, code lost:
        
            if (r8.mo6942I(r1, r7) == r0) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            InterfaceC4866h interfaceC4866h2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42999b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                } else {
                    interfaceC4866h = this.f42998a;
                    interfaceC4866h2 = (InterfaceC4866h) this.f43000c;
                    C8541r.m11034b(obj);
                    this.f43000c = interfaceC4866h2;
                    this.f42998a = null;
                    this.f42999b = 2;
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43000c;
            String str = this.f43001d;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                this.f43000c = interfaceC4866h;
                this.f42998a = interfaceC4866h;
                this.f42999b = 1;
                obj = c1410v.m2409u(str, this.f43002e, this.f43003f, this);
                if (obj != enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    this.f43000c = interfaceC4866h2;
                    this.f42998a = null;
                    this.f42999b = 2;
                }
            } else {
                String unused = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h = this.f43004g._icloudUIError;
                AbstractC12039a.c cVar = new AbstractC12039a.c();
                this.f43000c = null;
                this.f42999b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$C */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createFamilyIfEligible$1$1", m24904f = "FamilyViewModel.kt", m24905l = {632, 631, 636}, m24906m = "invokeSuspend")
    public static final class C11959C extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super FamilyResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f43005a;

        /* JADX INFO: renamed from: b */
        public int f43006b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43007c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43008d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FamilyViewModel f43009e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11959C(FamilyViewModel familyViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f43008d = str;
            this.f43009e = familyViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11959C c11959c = new C11959C(this.f43009e, this.f43008d, continuation);
            c11959c.f43007c = obj;
            return c11959c;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super FamilyResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C11959C) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
        
            if (r7.mo6942I(r1, r6) == r0) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            InterfaceC4866h interfaceC4866h2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43006b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                } else {
                    interfaceC4866h = this.f43005a;
                    interfaceC4866h2 = (InterfaceC4866h) this.f43007c;
                    C8541r.m11034b(obj);
                    this.f43007c = interfaceC4866h2;
                    this.f43005a = null;
                    this.f43006b = 2;
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43007c;
            String str = this.f43008d;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                this.f43007c = interfaceC4866h;
                this.f43005a = interfaceC4866h;
                this.f43006b = 1;
                obj = c1410v.m2397h(str, this);
                if (obj != enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    this.f43007c = interfaceC4866h2;
                    this.f43005a = null;
                    this.f43006b = 2;
                }
            } else {
                String unused = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h = this.f43009e._icloudUIError;
                AbstractC12039a.c cVar = new AbstractC12039a.c();
                this.f43007c = null;
                this.f43006b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$C0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$validateAppleId$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11960C0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super AppleIdValidityResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43010a;

        public C11960C0(Continuation<? super C11960C0> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super AppleIdValidityResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C11960C0 c11960c0 = FamilyViewModel.this.new C11960C0(continuation);
            c11960c0.f43010a = th2;
            return c11960c0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            FamilyViewModel.this.handleCommonError(this.f43010a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$D */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createFamilyIfEligible$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11961D extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43012a;

        public C11961D(Continuation<? super C11961D> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super FamilyResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C11961D c11961d = FamilyViewModel.this.new C11961D(continuation);
            c11961d.f43012a = th2;
            return c11961d.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            FamilyViewModel.this.handleCommonError(this.f43012a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$D0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$verifyCVV$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C11962D0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super VerifyCVVResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43014a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43015b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43016c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ITunesAccountPaymentInfoResponse f43017d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f43018e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ FamilyViewModel f43019f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11962D0(Continuation continuation, ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse, String str, FamilyViewModel familyViewModel) {
            super(3, continuation);
            this.f43017d = iTunesAccountPaymentInfoResponse;
            this.f43018e = str;
            this.f43019f = familyViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super VerifyCVVResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            C11962D0 c11962d0 = new C11962D0(continuation, this.f43017d, this.f43018e, this.f43019f);
            c11962d0.f43015b = interfaceC4866h;
            c11962d0.f43016c = str;
            return c11962d0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43014a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43015b;
                C4877m0 c4877m0 = new C4877m0(new C11964E0((String) this.f43016c, this.f43017d, this.f43018e, this.f43019f, null));
                this.f43014a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$E */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$declineInvitation$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C11963E extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super ICloudBaseResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43020a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43021b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43022c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43023d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FamilyViewModel f43024e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11963E(FamilyViewModel familyViewModel, String str, Continuation continuation) {
            super(3, continuation);
            this.f43023d = str;
            this.f43024e = familyViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super ICloudBaseResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            String str2 = this.f43023d;
            C11963E c11963e = new C11963E(this.f43024e, str2, continuation);
            c11963e.f43021b = interfaceC4866h;
            c11963e.f43022c = str;
            return c11963e.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43020a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43021b;
                C4877m0 c4877m0 = new C4877m0(new C11965F(this.f43024e, (String) this.f43022c, this.f43023d, null));
                this.f43020a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$E0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$verifyCVV$1$1", m24904f = "FamilyViewModel.kt", m24905l = {C13449BR.showDescription, C13449BR.showDescription, C13449BR.showcaseFootnote}, m24906m = "invokeSuspend")
    public static final class C11964E0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super VerifyCVVResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f43025a;

        /* JADX INFO: renamed from: b */
        public int f43026b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43027c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43028d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ITunesAccountPaymentInfoResponse f43029e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f43030f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ FamilyViewModel f43031g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11964E0(String str, ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse, String str2, FamilyViewModel familyViewModel, Continuation<? super C11964E0> continuation) {
            super(2, continuation);
            this.f43028d = str;
            this.f43029e = iTunesAccountPaymentInfoResponse;
            this.f43030f = str2;
            this.f43031g = familyViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11964E0 c11964e0 = new C11964E0(this.f43028d, this.f43029e, this.f43030f, this.f43031g, continuation);
            c11964e0.f43027c = obj;
            return c11964e0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super VerifyCVVResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C11964E0) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0077, code lost:
        
            if (r13.emit(r0, r14) == r10) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0090, code lost:
        
            if (r1.mo6942I(r2, r14) == r10) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            Object objM2410v;
            InterfaceC4866h interfaceC4866h2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43026b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                } else {
                    InterfaceC4866h interfaceC4866h3 = this.f43025a;
                    interfaceC4866h2 = (InterfaceC4866h) this.f43027c;
                    C8541r.m11034b(obj);
                    interfaceC4866h = interfaceC4866h3;
                    objM2410v = obj;
                    this.f43027c = interfaceC4866h2;
                    this.f43025a = null;
                    this.f43026b = 2;
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43027c;
            String str = this.f43028d;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse = this.f43029e;
                String creditCardId = iTunesAccountPaymentInfoResponse.getCreditCardId();
                String creditCardLastFourDigits = iTunesAccountPaymentInfoResponse.getCreditCardLastFourDigits();
                String billingType = iTunesAccountPaymentInfoResponse.getBillingType();
                String verificationType = iTunesAccountPaymentInfoResponse.getVerificationType();
                String smsSessionID = iTunesAccountPaymentInfoResponse.getSmsSessionID();
                String liteSMSSessionID = iTunesAccountPaymentInfoResponse.getLiteSMSSessionID();
                this.f43027c = interfaceC4866h;
                this.f43025a = interfaceC4866h;
                this.f43026b = 1;
                objM2410v = c1410v.m2410v(str, creditCardId, creditCardLastFourDigits, this.f43030f, billingType, verificationType, smsSessionID, liteSMSSessionID, this);
                if (objM2410v != enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    this.f43027c = interfaceC4866h2;
                    this.f43025a = null;
                    this.f43026b = 2;
                }
            } else {
                String unused = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h = this.f43031g._icloudUIError;
                AbstractC12039a.c cVar = new AbstractC12039a.c();
                this.f43027c = null;
                this.f43026b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$F */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$declineInvitation$1$1", m24904f = "FamilyViewModel.kt", m24905l = {542, 542, 546}, m24906m = "invokeSuspend")
    public static final class C11965F extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super ICloudBaseResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f43032a;

        /* JADX INFO: renamed from: b */
        public int f43033b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43034c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43035d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f43036e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ FamilyViewModel f43037f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11965F(FamilyViewModel familyViewModel, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.f43035d = str;
            this.f43036e = str2;
            this.f43037f = familyViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11965F c11965f = new C11965F(this.f43037f, this.f43035d, this.f43036e, continuation);
            c11965f.f43034c = obj;
            return c11965f;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super ICloudBaseResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C11965F) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
        
            if (r7.mo6942I(r1, r6) == r0) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            InterfaceC4866h interfaceC4866h2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43033b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                } else {
                    interfaceC4866h = this.f43032a;
                    interfaceC4866h2 = (InterfaceC4866h) this.f43034c;
                    C8541r.m11034b(obj);
                    this.f43034c = interfaceC4866h2;
                    this.f43032a = null;
                    this.f43033b = 2;
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43034c;
            String str = this.f43035d;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                this.f43034c = interfaceC4866h;
                this.f43032a = interfaceC4866h;
                this.f43033b = 1;
                obj = c1410v.m2398i(str, this.f43036e, this);
                if (obj != enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    this.f43034c = interfaceC4866h2;
                    this.f43032a = null;
                    this.f43033b = 2;
                }
            } else {
                String unused = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h = this.f43037f._icloudUIError;
                AbstractC12039a.c cVar = new AbstractC12039a.c();
                this.f43034c = null;
                this.f43033b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$F0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$verifyCVV$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11966F0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super VerifyCVVResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43038a;

        public C11966F0(Continuation<? super C11966F0> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super VerifyCVVResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C11966F0 c11966f0 = FamilyViewModel.this.new C11966F0(continuation);
            c11966f0.f43038a = th2;
            return c11966f0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            Throwable th2 = this.f43038a;
            String unused = FamilyViewModel.TAG;
            Objects.toString(th2);
            FamilyViewModel.this.handleCommonError(th2);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$G */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$declineInvitation$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11967G extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super ICloudBaseResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43040a;

        public C11967G(Continuation<? super C11967G> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super ICloudBaseResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C11967G c11967g = FamilyViewModel.this.new C11967G(continuation);
            c11967g.f43040a = th2;
            return c11967g.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            FamilyViewModel.this.handleCommonError(this.f43040a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$H */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$familyMemberDetailsFlow$1$1$1", m24904f = "FamilyViewModel.kt", m24905l = {C13449BR.isDarkArtwork, C13449BR.isDescriptionEnabled, C13449BR.isDarkArtwork}, m24906m = "invokeSuspend")
    public static final class C11968H extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super FamilyMemberDetailsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f43042a;

        /* JADX INFO: renamed from: b */
        public int f43043b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43044c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43045d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FamilyViewModel f43046e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11968H(FamilyViewModel familyViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f43045d = str;
            this.f43046e = familyViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11968H c11968h = new C11968H(this.f43046e, this.f43045d, continuation);
            c11968h.f43044c = obj;
            return c11968h;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C11968H) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0050 A[PHI: r1
          0x0050: PHI (r1v3 Qj.h) = (r1v2 Qj.h), (r1v4 Qj.h) binds: [B:13:0x003b, B:18:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0049, code lost:
        
            if (r8 == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
        
            if (r8.mo6942I(r4, r7) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L25;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            FamilyMemberDetailsResponse familyMemberDetailsResponse;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43043b;
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC4866h = this.f43042a;
                    C8541r.m11034b(obj);
                } else if (i10 == 2) {
                    interfaceC4866h = (InterfaceC4866h) this.f43044c;
                    C8541r.m11034b(obj);
                    familyMemberDetailsResponse = null;
                    this.f43044c = null;
                    this.f43042a = null;
                    this.f43043b = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43044c;
            String unused = FamilyViewModel.TAG;
            String str = this.f43045d;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                this.f43044c = interfaceC4866h;
                this.f43042a = interfaceC4866h;
                this.f43043b = 1;
                obj = c1410v.m2401l(str, this);
            } else {
                String unused2 = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h = this.f43046e._icloudUIError;
                AbstractC12039a.c cVar = new AbstractC12039a.c();
                this.f43044c = interfaceC4866h;
                this.f43042a = null;
                this.f43043b = 2;
            }
            return enumC18475a;
            familyMemberDetailsResponse = (FamilyMemberDetailsResponse) obj;
            if (familyMemberDetailsResponse == null) {
                String unused3 = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h2 = this.f43046e._icloudUIError;
                AbstractC12039a.c cVar2 = new AbstractC12039a.c();
                this.f43044c = interfaceC4866h;
                this.f43042a = null;
                this.f43043b = 2;
            } else {
                this.f43044c = null;
                this.f43042a = null;
                this.f43043b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$I */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$familyMemberDetailsFlow$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11969I extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyMemberDetailsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43047a;

        public C11969I(Continuation<? super C11969I> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C11969I c11969i = FamilyViewModel.this.new C11969I(continuation);
            c11969i.f43047a = th2;
            return c11969i.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            FamilyViewModel.this.handleCommonError(this.f43047a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$J */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$familyMemberDetailsFlow$lambda$3$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C11970J extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyMemberDetailsResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43049a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43050b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43051c;

        public C11970J(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            C11970J c11970j = FamilyViewModel.this.new C11970J(continuation);
            c11970j.f43050b = interfaceC4866h;
            c11970j.f43051c = str;
            return c11970j.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43049a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43050b;
                String str = (String) this.f43051c;
                String unused = FamilyViewModel.TAG;
                C4877m0 c4877m0 = new C4877m0(new C11968H(FamilyViewModel.this, str, null));
                this.f43049a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$K */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$fetchSharedPaymentDetails$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C11971K extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super ITunesAccountPaymentInfoResponse>, Boolean, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43053a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43054b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43055c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ FamilyViewModel f43056d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f43057e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ICloudFamilyUserAction f43058f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11971K(long j10, FamilyViewModel familyViewModel, ICloudFamilyUserAction iCloudFamilyUserAction, Continuation continuation) {
            super(3, continuation);
            this.f43056d = familyViewModel;
            this.f43057e = j10;
            this.f43058f = iCloudFamilyUserAction;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super ITunesAccountPaymentInfoResponse> interfaceC4866h, Boolean bool, Continuation<? super Unit> continuation) {
            FamilyViewModel familyViewModel = this.f43056d;
            C11971K c11971k = new C11971K(this.f43057e, familyViewModel, this.f43058f, continuation);
            c11971k.f43054b = interfaceC4866h;
            c11971k.f43055c = bool;
            return c11971k.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4864g c4877m0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43053a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43054b;
                Boolean bool = (Boolean) this.f43055c;
                if (C19981l.m26521c(bool, Boolean.TRUE) || bool == null) {
                    c4877m0 = new C4877m0(new C11972L(2, null));
                } else {
                    FamilyViewModel familyViewModel = this.f43056d;
                    c4877m0 = C12947Q0.m16670H(familyViewModel.getICloudLoginToken(), new C11975O(this.f43057e, familyViewModel, this.f43058f, null));
                }
                this.f43053a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$L */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$fetchSharedPaymentDetails$1$1", m24904f = "FamilyViewModel.kt", m24905l = {C13449BR.maskCornerRadiusTop}, m24906m = "invokeSuspend")
    public static final class C11972L extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super ITunesAccountPaymentInfoResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43059a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f43060b;

        public C11972L() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11972L c11972l = new C11972L(2, continuation);
            c11972l.f43060b = obj;
            return c11972l;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super ITunesAccountPaymentInfoResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C11972L) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43059a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = (InterfaceC4866h) this.f43060b;
                this.f43059a = 1;
                if (interfaceC4866h.emit(null, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$M */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$fetchSharedPaymentDetails$1$2$1", m24904f = "FamilyViewModel.kt", m24905l = {C13449BR.menuIcon, C13449BR.month, C13449BR.menuAction}, m24906m = "invokeSuspend")
    public static final class C11973M extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super ITunesAccountPaymentInfoResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f43061a;

        /* JADX INFO: renamed from: b */
        public int f43062b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43063c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43064d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f43065e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ICloudFamilyUserAction f43066f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ FamilyViewModel f43067g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11973M(String str, long j10, ICloudFamilyUserAction iCloudFamilyUserAction, FamilyViewModel familyViewModel, Continuation<? super C11973M> continuation) {
            super(2, continuation);
            this.f43064d = str;
            this.f43065e = j10;
            this.f43066f = iCloudFamilyUserAction;
            this.f43067g = familyViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11973M c11973m = new C11973M(this.f43064d, this.f43065e, this.f43066f, this.f43067g, continuation);
            c11973m.f43063c = obj;
            return c11973m;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super ITunesAccountPaymentInfoResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C11973M) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
        
            if (r14 == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
        
            if (r13.mo6942I(r14, r12) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x008f, code lost:
        
            if (r1.emit(r14, r12) == r0) goto L31;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            C11973M c11973m;
            ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfoResponse;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43062b;
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC4866h = this.f43061a;
                    C8541r.m11034b(obj);
                    c11973m = this;
                } else if (i10 == 2) {
                    interfaceC4866h = (InterfaceC4866h) this.f43063c;
                    C8541r.m11034b(obj);
                    c11973m = this;
                    iTunesAccountPaymentInfoResponse = null;
                    c11973m.f43063c = null;
                    c11973m.f43061a = null;
                    c11973m.f43062b = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43063c;
            String str = this.f43064d;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                C4777a.f15977a.getClass();
                boolean zM7056j = C4777a.m7056j();
                ICloudFamilyUserAction iCloudFamilyUserAction = this.f43066f;
                String strName = iCloudFamilyUserAction != null ? iCloudFamilyUserAction.name() : null;
                this.f43063c = interfaceC4866h;
                this.f43061a = interfaceC4866h;
                this.f43062b = 1;
                c11973m = this;
                obj = c1410v.m2403n(str, this.f43065e, zM7056j, strName, c11973m);
            } else {
                c11973m = this;
                String unused = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h = c11973m.f43067g._icloudUIError;
                AbstractC12039a.c cVar = new AbstractC12039a.c();
                c11973m.f43063c = interfaceC4866h;
                c11973m.f43061a = null;
                c11973m.f43062b = 2;
            }
            return enumC18475a;
            iTunesAccountPaymentInfoResponse = (ITunesAccountPaymentInfoResponse) obj;
            if (iTunesAccountPaymentInfoResponse == null) {
                String unused2 = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h2 = c11973m.f43067g._icloudUIError;
                AbstractC12039a.c cVar2 = new AbstractC12039a.c();
                c11973m.f43063c = interfaceC4866h;
                c11973m.f43061a = null;
                c11973m.f43062b = 2;
            } else {
                c11973m.f43063c = null;
                c11973m.f43061a = null;
                c11973m.f43062b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$N */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$fetchSharedPaymentDetails$2", m24904f = "FamilyViewModel.kt", m24905l = {C13449BR.numberSongs}, m24906m = "invokeSuspend")
    public static final class C11974N extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super ITunesAccountPaymentInfoResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43068a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Throwable f43069b;

        public C11974N(Continuation<? super C11974N> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super ITunesAccountPaymentInfoResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C11974N c11974n = FamilyViewModel.this.new C11974N(continuation);
            c11974n.f43069b = th2;
            return c11974n.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43068a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Throwable th2 = this.f43069b;
                String unused = FamilyViewModel.TAG;
                FamilyViewModel familyViewModel = FamilyViewModel.this;
                InterfaceC4682h interfaceC4682h = familyViewModel._icloudUIError;
                C23314g c23314g = th2 instanceof C23314g ? (C23314g) th2 : null;
                AbstractC12039a.f fVar = new AbstractC12039a.f(c23314g != null ? familyViewModel.parseErrorFromBody(c23314g.f77959c) : null);
                this.f43068a = 1;
                if (interfaceC4682h.mo6942I(fVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$O */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$fetchSharedPaymentDetails$lambda$6$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C11975O extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super ITunesAccountPaymentInfoResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43071a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43072b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43073c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f43074d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ICloudFamilyUserAction f43075e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ FamilyViewModel f43076f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11975O(long j10, FamilyViewModel familyViewModel, ICloudFamilyUserAction iCloudFamilyUserAction, Continuation continuation) {
            super(3, continuation);
            this.f43074d = j10;
            this.f43075e = iCloudFamilyUserAction;
            this.f43076f = familyViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super ITunesAccountPaymentInfoResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            FamilyViewModel familyViewModel = this.f43076f;
            C11975O c11975o = new C11975O(this.f43074d, familyViewModel, this.f43075e, continuation);
            c11975o.f43072b = interfaceC4866h;
            c11975o.f43073c = str;
            return c11975o.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43071a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43072b;
                String str = (String) this.f43073c;
                String unused = FamilyViewModel.TAG;
                C4877m0 c4877m0 = new C4877m0(new C11973M(str, this.f43074d, this.f43075e, this.f43076f, null));
                this.f43071a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$P */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getChildSecurityQuestions$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C11976P extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super SecurityQuestionsResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43077a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43078b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43079c;

        public C11976P(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super SecurityQuestionsResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            C11976P c11976p = FamilyViewModel.this.new C11976P(continuation);
            c11976p.f43078b = interfaceC4866h;
            c11976p.f43079c = str;
            return c11976p.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43077a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43078b;
                C4877m0 c4877m0 = new C4877m0(new C11977Q(FamilyViewModel.this, (String) this.f43079c, null));
                this.f43077a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$Q */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getChildSecurityQuestions$1$1", m24904f = "FamilyViewModel.kt", m24905l = {746, 746, 749}, m24906m = "invokeSuspend")
    public static final class C11977Q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super SecurityQuestionsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f43081a;

        /* JADX INFO: renamed from: b */
        public int f43082b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43083c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43084d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FamilyViewModel f43085e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11977Q(FamilyViewModel familyViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f43084d = str;
            this.f43085e = familyViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11977Q c11977q = new C11977Q(this.f43085e, this.f43084d, continuation);
            c11977q.f43083c = obj;
            return c11977q;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super SecurityQuestionsResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C11977Q) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
        
            if (r7.mo6942I(r1, r6) == r0) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            InterfaceC4866h interfaceC4866h2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43082b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                } else {
                    interfaceC4866h = this.f43081a;
                    interfaceC4866h2 = (InterfaceC4866h) this.f43083c;
                    C8541r.m11034b(obj);
                    this.f43083c = interfaceC4866h2;
                    this.f43081a = null;
                    this.f43082b = 2;
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43083c;
            String str = this.f43084d;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                this.f43083c = interfaceC4866h;
                this.f43081a = interfaceC4866h;
                this.f43082b = 1;
                obj = c1410v.m2399j(str, this);
                if (obj != enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    this.f43083c = interfaceC4866h2;
                    this.f43081a = null;
                    this.f43082b = 2;
                }
            } else {
                String unused = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h = this.f43085e._icloudUIError;
                AbstractC12039a.c cVar = new AbstractC12039a.c();
                this.f43083c = null;
                this.f43082b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$R */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getChildSecurityQuestions$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11978R extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super SecurityQuestionsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43086a;

        public C11978R(Continuation<? super C11978R> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super SecurityQuestionsResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C11978R c11978r = FamilyViewModel.this.new C11978R(continuation);
            c11978r.f43086a = th2;
            return c11978r.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            FamilyViewModel.this.handleCommonError(this.f43086a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$S */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getCreateChildTermsAndConditions$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C11979S extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super ICloudTermsConditionsResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43088a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43089b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43090c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ FamilyViewModel f43091d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TosDataRequest f43092e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Map f43093f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11979S(Continuation continuation, FamilyViewModel familyViewModel, TosDataRequest tosDataRequest, Map map) {
            super(3, continuation);
            this.f43091d = familyViewModel;
            this.f43092e = tosDataRequest;
            this.f43093f = map;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super ICloudTermsConditionsResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            C11979S c11979s = new C11979S(continuation, this.f43091d, this.f43092e, this.f43093f);
            c11979s.f43089b = interfaceC4866h;
            c11979s.f43090c = str;
            return c11979s.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43088a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43089b;
                C4877m0 c4877m0 = new C4877m0(new C11980T((String) this.f43090c, this.f43091d, this.f43092e, this.f43093f, null));
                this.f43088a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$T */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getCreateChildTermsAndConditions$1$1", m24904f = "FamilyViewModel.kt", m24905l = {781, 780, 787}, m24906m = "invokeSuspend")
    public static final class C11980T extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super ICloudTermsConditionsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f43094a;

        /* JADX INFO: renamed from: b */
        public int f43095b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43096c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43097d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FamilyViewModel f43098e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ TosDataRequest f43099f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Map<String, String> f43100g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11980T(String str, FamilyViewModel familyViewModel, TosDataRequest tosDataRequest, Map<String, String> map, Continuation<? super C11980T> continuation) {
            super(2, continuation);
            this.f43097d = str;
            this.f43098e = familyViewModel;
            this.f43099f = tosDataRequest;
            this.f43100g = map;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11980T c11980t = new C11980T(this.f43097d, this.f43098e, this.f43099f, this.f43100g, continuation);
            c11980t.f43096c = obj;
            return c11980t;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super ICloudTermsConditionsResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C11980T) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
        
            if (r1.emit(r13, r11) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0086, code lost:
        
            if (r12.mo6942I(r13, r12) == r0) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            C11980T c11980t;
            InterfaceC4866h interfaceC4866h2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43095b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                } else {
                    interfaceC4866h = this.f43094a;
                    interfaceC4866h2 = (InterfaceC4866h) this.f43096c;
                    C8541r.m11034b(obj);
                    c11980t = this;
                    c11980t.f43096c = interfaceC4866h2;
                    c11980t.f43094a = null;
                    c11980t.f43095b = 2;
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43096c;
            FamilyViewModel familyViewModel = this.f43098e;
            String str = this.f43097d;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                AbstractC18808c abstractC18808c = familyViewModel.json;
                abstractC18808c.getClass();
                String strM25053d = abstractC18808c.m25053d(TosDataRequest.INSTANCE.serializer(), this.f43099f);
                String organizerStoreFront = familyViewModel.getOrganizerStoreFront();
                this.f43096c = interfaceC4866h;
                this.f43094a = interfaceC4866h;
                this.f43095b = 1;
                c11980t = this;
                obj = c1410v.m2400k(str, organizerStoreFront, strM25053d, this.f43100g, c11980t);
                if (obj != enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    c11980t.f43096c = interfaceC4866h2;
                    c11980t.f43094a = null;
                    c11980t.f43095b = 2;
                }
            } else {
                String unused = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h = familyViewModel._icloudUIError;
                AbstractC12039a.c cVar = new AbstractC12039a.c();
                this.f43096c = null;
                this.f43095b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$U */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getCreateChildTermsAndConditions$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11981U extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super ICloudTermsConditionsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43101a;

        public C11981U(Continuation<? super C11981U> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super ICloudTermsConditionsResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C11981U c11981u = FamilyViewModel.this.new C11981U(continuation);
            c11981u.f43101a = th2;
            return c11981u.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            FamilyViewModel.this.handleCommonError(this.f43101a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$V */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getICloudLoginToken$1", m24904f = "FamilyViewModel.kt", m24905l = {1097, 128, 131, 134}, m24906m = "invokeSuspend")
    public static final class C11982V extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super String>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC8346a f43103a;

        /* JADX INFO: renamed from: b */
        public FamilyViewModel f43104b;

        /* JADX INFO: renamed from: c */
        public int f43105c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f43106d;

        /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$V$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4866h<String> f43108a;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC4866h<? super String> interfaceC4866h) {
                this.f43108a = interfaceC4866h;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Object objEmit = this.f43108a.emit((String) obj, continuation);
                return objEmit == EnumC18475a.COROUTINE_SUSPENDED ? objEmit : Unit.f64582a;
            }
        }

        public C11982V(Continuation<? super C11982V> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11982V c11982v = FamilyViewModel.this.new C11982V(continuation);
            c11982v.f43106d = obj;
            return c11982v;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super String> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C11982V) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x008b A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:17:0x0034, B:31:0x0084, B:33:0x008b, B:37:0x00a6), top: B:53:0x0034 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a6 A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #1 {all -> 0x0038, blocks: (B:17:0x0034, B:31:0x0084, B:33:0x008b, B:37:0x00a6), top: B:53:0x0034 }] */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00b2, code lost:
        
            if (r4.emit(r10, r9) == r0) goto L39;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC4866h interfaceC4866h;
            FamilyViewModel familyViewModel;
            InterfaceC8346a interfaceC8346a;
            InterfaceC8346a interfaceC8346a2;
            C19422c c19422c;
            InterfaceC4866h interfaceC4866h2;
            InterfaceC8346a interfaceC8346a3;
            String str;
            InterfaceC4864g interfaceC4864gLoginToICloud$default;
            a aVar;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43105c;
            try {
                try {
                    if (i10 == 0) {
                        C8541r.m11034b(obj);
                        interfaceC4866h = (InterfaceC4866h) this.f43106d;
                        familyViewModel = FamilyViewModel.this;
                        InterfaceC8346a interfaceC8346a4 = familyViewModel.icloudLoginMutex;
                        this.f43106d = interfaceC4866h;
                        this.f43103a = interfaceC8346a4;
                        this.f43104b = familyViewModel;
                        this.f43105c = 1;
                        if (interfaceC8346a4.mo10873a(this) != enumC18475a) {
                            interfaceC8346a = interfaceC8346a4;
                        }
                        return enumC18475a;
                    }
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3 && i10 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC8346a2 = (InterfaceC8346a) this.f43106d;
                            try {
                                C8541r.m11034b(obj);
                                Unit unit = Unit.f64582a;
                                interfaceC8346a2.mo10874b(null);
                                return Unit.f64582a;
                            } catch (Throwable th2) {
                                th = th2;
                                interfaceC8346a2.mo10874b(null);
                                throw th;
                            }
                        }
                        familyViewModel = this.f43104b;
                        interfaceC8346a3 = this.f43103a;
                        interfaceC4866h2 = (InterfaceC4866h) this.f43106d;
                        try {
                            C8541r.m11034b(obj);
                            str = (String) obj;
                            String unused = FamilyViewModel.TAG;
                            if (str == null) {
                                interfaceC4864gLoginToICloud$default = FamilyViewModel.loginToICloud$default(familyViewModel, false, null, 3, null);
                                aVar = new a(interfaceC4866h2);
                                this.f43106d = interfaceC8346a3;
                                this.f43103a = null;
                                this.f43104b = null;
                                this.f43105c = 3;
                                if (interfaceC4864gLoginToICloud$default.collect(aVar, this) == enumC18475a) {
                                    return enumC18475a;
                                }
                                interfaceC8346a2 = interfaceC8346a3;
                            } else {
                                this.f43106d = interfaceC8346a3;
                                this.f43103a = null;
                                this.f43104b = null;
                                this.f43105c = 4;
                            }
                            Unit unit2 = Unit.f64582a;
                            interfaceC8346a2.mo10874b(null);
                            return Unit.f64582a;
                        } catch (Throwable th3) {
                            th = th3;
                            interfaceC8346a2 = interfaceC8346a3;
                            interfaceC8346a2.mo10874b(null);
                            throw th;
                        }
                    }
                    familyViewModel = this.f43104b;
                    interfaceC8346a = this.f43103a;
                    InterfaceC4866h interfaceC4866h3 = (InterfaceC4866h) this.f43106d;
                    C8541r.m11034b(obj);
                    interfaceC4866h = interfaceC4866h3;
                    c19422c.getClass();
                    Object objM25681f = C19422c.m25780f().m25681f(C19422c.f62335q, this);
                    if (objM25681f != enumC18475a) {
                        InterfaceC8346a interfaceC8346a5 = interfaceC8346a;
                        interfaceC4866h2 = interfaceC4866h;
                        obj = objM25681f;
                        interfaceC8346a3 = interfaceC8346a5;
                        str = (String) obj;
                        String unused2 = FamilyViewModel.TAG;
                        if (str == null) {
                            interfaceC4864gLoginToICloud$default = FamilyViewModel.loginToICloud$default(familyViewModel, false, null, 3, null);
                            aVar = new a(interfaceC4866h2);
                            this.f43106d = interfaceC8346a3;
                            this.f43103a = null;
                            this.f43104b = null;
                            this.f43105c = 3;
                            if (interfaceC4864gLoginToICloud$default.collect(aVar, this) == enumC18475a) {
                            }
                            interfaceC8346a2 = interfaceC8346a3;
                        } else {
                            this.f43106d = interfaceC8346a3;
                            this.f43103a = null;
                            this.f43104b = null;
                            this.f43105c = 4;
                        }
                        Unit unit3 = Unit.f64582a;
                        interfaceC8346a2.mo10874b(null);
                        return Unit.f64582a;
                    }
                    return enumC18475a;
                } catch (Throwable th4) {
                    th = th4;
                    interfaceC8346a2 = interfaceC8346a;
                    interfaceC8346a2.mo10874b(null);
                    throw th;
                }
                c19422c = C19422c.f62311a;
                this.f43106d = interfaceC4866h;
                this.f43103a = interfaceC8346a;
                this.f43104b = familyViewModel;
                this.f43105c = 2;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$W */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getParentalDisclosure$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C11983W extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super ParentConsentTermsConditionsResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43109a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43110b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43111c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ FamilyViewModel f43112d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TosDataRequest f43113e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11983W(Continuation continuation, FamilyViewModel familyViewModel, TosDataRequest tosDataRequest) {
            super(3, continuation);
            this.f43112d = familyViewModel;
            this.f43113e = tosDataRequest;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super ParentConsentTermsConditionsResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            C11983W c11983w = new C11983W(continuation, this.f43112d, this.f43113e);
            c11983w.f43110b = interfaceC4866h;
            c11983w.f43111c = str;
            return c11983w.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43109a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43110b;
                C4877m0 c4877m0 = new C4877m0(new C11984X((String) this.f43111c, this.f43112d, this.f43113e, null));
                this.f43109a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$X */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getParentalDisclosure$1$1", m24904f = "FamilyViewModel.kt", m24905l = {675, 675}, m24906m = "invokeSuspend")
    public static final class C11984X extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super ParentConsentTermsConditionsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43114a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f43115b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f43116c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ FamilyViewModel f43117d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TosDataRequest f43118e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11984X(String str, FamilyViewModel familyViewModel, TosDataRequest tosDataRequest, Continuation<? super C11984X> continuation) {
            super(2, continuation);
            this.f43116c = str;
            this.f43117d = familyViewModel;
            this.f43118e = tosDataRequest;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11984X c11984x = new C11984X(this.f43116c, this.f43117d, this.f43118e, continuation);
            c11984x.f43115b = obj;
            return c11984x;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super ParentConsentTermsConditionsResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C11984X) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0057, code lost:
        
            if (r1.emit(r9, r8) == r0) goto L17;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43114a;
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC4866h = (InterfaceC4866h) this.f43115b;
                    C8541r.m11034b(obj);
                    this.f43115b = null;
                    this.f43114a = 2;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43115b;
            String str = this.f43116c;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                AbstractC18808c abstractC18808c = this.f43117d.json;
                abstractC18808c.getClass();
                String strM25053d = abstractC18808c.m25053d(TosDataRequest.INSTANCE.serializer(), this.f43118e);
                this.f43115b = interfaceC4866h;
                this.f43114a = 1;
                obj = c1410v.m2402m(str, strM25053d, this);
                if (obj != enumC18475a) {
                    this.f43115b = null;
                    this.f43114a = 2;
                }
                return enumC18475a;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$Y */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getParentalDisclosure$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11985Y extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super ParentConsentTermsConditionsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43119a;

        public C11985Y(Continuation<? super C11985Y> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super ParentConsentTermsConditionsResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C11985Y c11985y = FamilyViewModel.this.new C11985Y(continuation);
            c11985y.f43119a = th2;
            return c11985y.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            FamilyViewModel.this.handleCommonError(this.f43119a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$Z */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$handleCommonError$1$1", m24904f = "FamilyViewModel.kt", m24905l = {958}, m24906m = "invokeSuspend")
    public static final class C11986Z extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43121a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC12039a f43123c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11986Z(AbstractC12039a abstractC12039a, Continuation<? super C11986Z> continuation) {
            super(2, continuation);
            this.f43123c = abstractC12039a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FamilyViewModel.this.new C11986Z(this.f43123c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11986Z) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43121a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = FamilyViewModel.this._icloudUIError;
                this.f43121a = 1;
                if (interfaceC4682h.mo6942I(this.f43123c, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$1", m24904f = "FamilyViewModel.kt", m24905l = {115}, m24906m = "invokeSuspend")
    public static final class C11987a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43124a;

        /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ FamilyViewModel f43126a;

            public a(FamilyViewModel familyViewModel) {
                this.f43126a = familyViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Object objCleanupOnAccountChange = this.f43126a.cleanupOnAccountChange(continuation);
                return objCleanupOnAccountChange == EnumC18475a.COROUTINE_SUSPENDED ? objCleanupOnAccountChange : Unit.f64582a;
            }
        }

        public C11987a(Continuation<? super C11987a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FamilyViewModel.this.new C11987a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11987a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43124a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4594f.f15522a.getClass();
                C4873k0 c4873k0 = C4594f.f15531j;
                a aVar = new a(FamilyViewModel.this);
                this.f43124a = 1;
                Object objCollect = c4873k0.f16331a.collect(new C19127a(aVar), this);
                if (objCollect != enumC18475a) {
                    objCollect = Unit.f64582a;
                }
                if (objCollect == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$a0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$isRestrictedAccountFlow$1", m24904f = "FamilyViewModel.kt", m24905l = {323, 327, 332, 336}, m24906m = "invokeSuspend")
    public static final class C11988a0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Boolean>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public Object f43127a;

        /* JADX INFO: renamed from: b */
        public int f43128b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43129c;

        public C11988a0() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11988a0 c11988a0 = new C11988a0(2, continuation);
            c11988a0.f43129c = obj;
            return c11988a0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super Boolean> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C11988a0) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC4866h interfaceC4866h;
            String string;
            String str;
            InterfaceC4866h interfaceC4866h2;
            Boolean boolIsRestrictedAccount;
            Object objM25682g;
            Boolean bool;
            InterfaceC4866h interfaceC4866h3;
            Boolean boolValueOf;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43128b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                interfaceC4866h = (InterfaceC4866h) this.f43129c;
                C19388L0 c19388l0 = C19388L0.f62081a;
                this.f43129c = interfaceC4866h;
                this.f43128b = 1;
                obj = C19388L0.m25696a().m25681f(C19388L0.f62090j, this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                interfaceC4866h = (InterfaceC4866h) this.f43129c;
                C8541r.m11034b(obj);
            } else {
                if (i10 == 2) {
                    str = (String) this.f43127a;
                    interfaceC4866h2 = (InterfaceC4866h) this.f43129c;
                    C8541r.m11034b(obj);
                    CommerceBaseResponse commerceBaseResponse = (CommerceBaseResponse) obj;
                    String unused = FamilyViewModel.TAG;
                    Objects.toString(commerceBaseResponse);
                    C19981l.m26523e(commerceBaseResponse, "null cannot be cast to non-null type com.apple.android.music.commerce.model.SecurityTypeResponse");
                    boolIsRestrictedAccount = ((SecurityTypeResponse) commerceBaseResponse).getIsRestrictedAccount();
                    String unused2 = FamilyViewModel.TAG;
                    if (boolIsRestrictedAccount != null) {
                        C19388L0 c19388l1 = C19388L0.f62081a;
                        String string2 = boolIsRestrictedAccount.toString();
                        this.f43129c = interfaceC4866h2;
                        this.f43127a = boolIsRestrictedAccount;
                        this.f43128b = 3;
                        objM25682g = C19388L0.m25696a().m25682g(C19388L0.f62090j, string2, this);
                        if (objM25682g != enumC18475a) {
                            objM25682g = Unit.f64582a;
                        }
                        if (objM25682g != enumC18475a) {
                            bool = boolIsRestrictedAccount;
                            interfaceC4866h3 = interfaceC4866h2;
                            string = bool.toString();
                            interfaceC4866h = interfaceC4866h3;
                            if (string != null) {
                                boolValueOf = Boolean.valueOf(Boolean.parseBoolean(string));
                            } else {
                                boolValueOf = null;
                            }
                            this.f43129c = null;
                            this.f43127a = null;
                            this.f43128b = 4;
                        }
                    } else {
                        string = str;
                        interfaceC4866h = interfaceC4866h2;
                        if (string != null) {
                            boolValueOf = Boolean.valueOf(Boolean.parseBoolean(string));
                        } else {
                            boolValueOf = null;
                        }
                        this.f43129c = null;
                        this.f43127a = null;
                        this.f43128b = 4;
                    }
                    return enumC18475a;
                }
                if (i10 == 3) {
                    bool = (Boolean) this.f43127a;
                    interfaceC4866h3 = (InterfaceC4866h) this.f43129c;
                    C8541r.m11034b(obj);
                    string = bool.toString();
                    interfaceC4866h = interfaceC4866h3;
                    if (string != null) {
                        boolValueOf = Boolean.valueOf(Boolean.parseBoolean(string));
                    } else {
                        boolValueOf = null;
                    }
                    this.f43129c = null;
                    this.f43127a = null;
                    this.f43128b = 4;
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
            }
            return Unit.f64582a;
            string = (String) obj;
            if (string == null) {
                String unused3 = FamilyViewModel.TAG;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                C2850b.f9349c = C15564i.m19439v(AppleMusicApplication.C10541a.m15193a());
                synchronized (C19965G.f64588a.mo26494b(C2850b.class)) {
                    try {
                        if (C2850b.f9350d == null) {
                            C2850b.f9350d = new C2850b(contextM15193a);
                        }
                        Unit unit = Unit.f64582a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                C2850b c2850b = C2850b.f9350d;
                if (c2850b == null) {
                    C19981l.m26531m("INSTANCE");
                    throw null;
                }
                this.f43129c = interfaceC4866h;
                this.f43127a = string;
                this.f43128b = 2;
                Object objIsUserRestrictedAccount = c2850b.isUserRestrictedAccount(this);
                if (objIsUserRestrictedAccount != enumC18475a) {
                    InterfaceC4866h interfaceC4866h4 = interfaceC4866h;
                    str = string;
                    obj = objIsUserRestrictedAccount;
                    interfaceC4866h2 = interfaceC4866h4;
                    CommerceBaseResponse commerceBaseResponse2 = (CommerceBaseResponse) obj;
                    String unused4 = FamilyViewModel.TAG;
                    Objects.toString(commerceBaseResponse2);
                    C19981l.m26523e(commerceBaseResponse2, "null cannot be cast to non-null type com.apple.android.music.commerce.model.SecurityTypeResponse");
                    boolIsRestrictedAccount = ((SecurityTypeResponse) commerceBaseResponse2).getIsRestrictedAccount();
                    String unused5 = FamilyViewModel.TAG;
                    if (boolIsRestrictedAccount != null) {
                        C19388L0 c19388l2 = C19388L0.f62081a;
                        String string3 = boolIsRestrictedAccount.toString();
                        this.f43129c = interfaceC4866h2;
                        this.f43127a = boolIsRestrictedAccount;
                        this.f43128b = 3;
                        objM25682g = C19388L0.m25696a().m25682g(C19388L0.f62090j, string3, this);
                        if (objM25682g != enumC18475a) {
                            objM25682g = Unit.f64582a;
                        }
                        if (objM25682g != enumC18475a) {
                            bool = boolIsRestrictedAccount;
                            interfaceC4866h3 = interfaceC4866h2;
                            string = bool.toString();
                            interfaceC4866h = interfaceC4866h3;
                            if (string != null) {
                                boolValueOf = Boolean.valueOf(Boolean.parseBoolean(string));
                            } else {
                                boolValueOf = null;
                            }
                            this.f43129c = null;
                            this.f43127a = null;
                            this.f43128b = 4;
                        }
                    } else {
                        string = str;
                        interfaceC4866h = interfaceC4866h2;
                        if (string != null) {
                            boolValueOf = Boolean.valueOf(Boolean.parseBoolean(string));
                        } else {
                            boolValueOf = null;
                        }
                        this.f43129c = null;
                        this.f43127a = null;
                        this.f43128b = 4;
                    }
                }
            } else {
                if (string != null) {
                    boolValueOf = Boolean.valueOf(Boolean.parseBoolean(string));
                } else {
                    boolValueOf = null;
                }
                this.f43129c = null;
                this.f43127a = null;
                this.f43128b = 4;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$b0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$isRestrictedAccountFlow$2", m24904f = "FamilyViewModel.kt", m24905l = {C13449BR.progress}, m24906m = "invokeSuspend")
    public static final class C11990b0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43130a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43131b;

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super Boolean> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C11990b0 c11990b0 = new C11990b0(3, continuation);
            c11990b0.f43131b = interfaceC4866h;
            return c11990b0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43130a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43131b;
                String unused = FamilyViewModel.TAG;
                this.f43131b = null;
                this.f43130a = 1;
                if (interfaceC4866h.emit(null, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$acceptInvitation$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C11991c extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super AcceptFamilyInvitationResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43132a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43133b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43134c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43135d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FamilyViewModel f43136e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11991c(FamilyViewModel familyViewModel, String str, Continuation continuation) {
            super(3, continuation);
            this.f43135d = str;
            this.f43136e = familyViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super AcceptFamilyInvitationResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            String str2 = this.f43135d;
            C11991c c11991c = new C11991c(this.f43136e, str2, continuation);
            c11991c.f43133b = interfaceC4866h;
            c11991c.f43134c = str;
            return c11991c.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43132a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43133b;
                C4877m0 c4877m0 = new C4877m0(new C11993d(this.f43136e, (String) this.f43134c, this.f43135d, null));
                this.f43132a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$c0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$leaveFamily$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C11992c0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super LeaveFamilyResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43137a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43138b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43139c;

        public C11992c0(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super LeaveFamilyResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            C11992c0 c11992c0 = FamilyViewModel.this.new C11992c0(continuation);
            c11992c0.f43138b = interfaceC4866h;
            c11992c0.f43139c = str;
            return c11992c0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43137a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43138b;
                C4877m0 c4877m0 = new C4877m0(new C11994d0(FamilyViewModel.this, (String) this.f43139c, null));
                this.f43137a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$acceptInvitation$1$1", m24904f = "FamilyViewModel.kt", m24905l = {514, 514, 521}, m24906m = "invokeSuspend")
    public static final class C11993d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super AcceptFamilyInvitationResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f43141a;

        /* JADX INFO: renamed from: b */
        public int f43142b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43143c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43144d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f43145e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ FamilyViewModel f43146f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11993d(FamilyViewModel familyViewModel, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.f43144d = str;
            this.f43145e = str2;
            this.f43146f = familyViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11993d c11993d = new C11993d(this.f43146f, this.f43144d, this.f43145e, continuation);
            c11993d.f43143c = obj;
            return c11993d;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super AcceptFamilyInvitationResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C11993d) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
        
            if (r1.emit(r13, r11) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x007c, code lost:
        
            if (r12.mo6942I(r13, r12) == r0) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            C11993d c11993d;
            InterfaceC4866h interfaceC4866h2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43142b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                } else {
                    interfaceC4866h = this.f43141a;
                    interfaceC4866h2 = (InterfaceC4866h) this.f43143c;
                    C8541r.m11034b(obj);
                    c11993d = this;
                    c11993d.f43143c = interfaceC4866h2;
                    c11993d.f43141a = null;
                    c11993d.f43142b = 2;
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43143c;
            String str = this.f43144d;
            if (str != null) {
                String strUserEmail = C0767v.m1394e().m26791a().userEmail();
                C1410v c1410v = C1410v.f4358a;
                this.f43143c = interfaceC4866h;
                this.f43141a = interfaceC4866h;
                this.f43142b = 1;
                c11993d = this;
                obj = c1410v.m2390a(str, this.f43145e, strUserEmail, str, c11993d);
                if (obj != enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    c11993d.f43143c = interfaceC4866h2;
                    c11993d.f43141a = null;
                    c11993d.f43142b = 2;
                }
            } else {
                String unused = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h = this.f43146f._icloudUIError;
                AbstractC12039a.c cVar = new AbstractC12039a.c();
                this.f43143c = null;
                this.f43142b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$d0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$leaveFamily$1$1", m24904f = "FamilyViewModel.kt", m24905l = {C13449BR.title, C13449BR.title, C13449BR.topBody}, m24906m = "invokeSuspend")
    public static final class C11994d0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super LeaveFamilyResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f43147a;

        /* JADX INFO: renamed from: b */
        public int f43148b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43149c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43150d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FamilyViewModel f43151e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11994d0(FamilyViewModel familyViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f43150d = str;
            this.f43151e = familyViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11994d0 c11994d0 = new C11994d0(this.f43151e, this.f43150d, continuation);
            c11994d0.f43149c = obj;
            return c11994d0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super LeaveFamilyResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C11994d0) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
        
            if (r7.mo6942I(r1, r6) == r0) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            InterfaceC4866h interfaceC4866h2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43148b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                } else {
                    interfaceC4866h = this.f43147a;
                    interfaceC4866h2 = (InterfaceC4866h) this.f43149c;
                    C8541r.m11034b(obj);
                    this.f43149c = interfaceC4866h2;
                    this.f43147a = null;
                    this.f43148b = 2;
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43149c;
            String str = this.f43150d;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                this.f43149c = interfaceC4866h;
                this.f43147a = interfaceC4866h;
                this.f43148b = 1;
                obj = c1410v.m2404o(str, this);
                if (obj != enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    this.f43149c = interfaceC4866h2;
                    this.f43147a = null;
                    this.f43148b = 2;
                }
            } else {
                String unused = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h = this.f43151e._icloudUIError;
                AbstractC12039a.c cVar = new AbstractC12039a.c();
                this.f43149c = null;
                this.f43148b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$acceptInvitation$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11995e extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super AcceptFamilyInvitationResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43152a;

        public C11995e(Continuation<? super C11995e> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super AcceptFamilyInvitationResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C11995e c11995e = FamilyViewModel.this.new C11995e(continuation);
            c11995e.f43152a = th2;
            return c11995e.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            Throwable th2 = this.f43152a;
            String unused = FamilyViewModel.TAG;
            FamilyViewModel.this.handleCommonError(th2);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$e0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$leaveFamily$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11996e0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super LeaveFamilyResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43154a;

        public C11996e0(Continuation<? super C11996e0> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super LeaveFamilyResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C11996e0 c11996e0 = FamilyViewModel.this.new C11996e0(continuation);
            c11996e0.f43154a = th2;
            return c11996e0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            FamilyViewModel.this.handleCommonError(this.f43154a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$addMemberToFamily$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C11997f extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyMemberDetailsResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43156a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43157b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43158c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43159d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f43160e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f43161f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ String f43162g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ String f43163h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f43164j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Boolean f43165k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ FamilyViewModel f43166l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11997f(Continuation continuation, String str, String str2, String str3, String str4, String str5, boolean z10, Boolean bool, FamilyViewModel familyViewModel) {
            super(3, continuation);
            this.f43159d = str;
            this.f43160e = str2;
            this.f43161f = str3;
            this.f43162g = str4;
            this.f43163h = str5;
            this.f43164j = z10;
            this.f43165k = bool;
            this.f43166l = familyViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            String str2 = this.f43163h;
            C11997f c11997f = new C11997f(continuation, this.f43159d, this.f43160e, this.f43161f, this.f43162g, str2, this.f43164j, this.f43165k, this.f43166l);
            c11997f.f43157b = interfaceC4866h;
            c11997f.f43158c = str;
            return c11997f.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43156a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43157b;
                C4877m0 c4877m0 = new C4877m0(new C11999g((String) this.f43158c, this.f43159d, this.f43160e, this.f43161f, this.f43162g, this.f43163h, this.f43164j, this.f43165k, this.f43166l, null));
                this.f43156a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$f0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$loginToICloud$1", m24904f = "FamilyViewModel.kt", m24905l = {C13449BR.hasPrevious}, m24906m = "invokeSuspend")
    public static final class C11998f0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super String>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43167a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Throwable f43168b;

        public C11998f0(Continuation<? super C11998f0> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super String> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C11998f0 c11998f0 = FamilyViewModel.this.new C11998f0(continuation);
            c11998f0.f43168b = th2;
            return c11998f0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43167a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Throwable th2 = this.f43168b;
                boolean z10 = th2 instanceof C23314g;
                FamilyViewModel familyViewModel = FamilyViewModel.this;
                if (z10) {
                    familyViewModel.handleCommonError(th2);
                } else {
                    String unused = FamilyViewModel.TAG;
                    InterfaceC4682h interfaceC4682h = familyViewModel._icloudUIError;
                    AbstractC12039a.c cVar = new AbstractC12039a.c();
                    this.f43167a = 1;
                    if (interfaceC4682h.mo6942I(cVar, this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$addMemberToFamily$1$1", m24904f = "FamilyViewModel.kt", m24905l = {853, 853, 863}, m24906m = "invokeSuspend")
    public static final class C11999g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super FamilyMemberDetailsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f43170a;

        /* JADX INFO: renamed from: b */
        public int f43171b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43172c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43173d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f43174e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f43175f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ String f43176g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ String f43177h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f43178j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f43179k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Boolean f43180l;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ FamilyViewModel f43181x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11999g(String str, String str2, String str3, String str4, String str5, String str6, boolean z10, Boolean bool, FamilyViewModel familyViewModel, Continuation<? super C11999g> continuation) {
            super(2, continuation);
            this.f43173d = str;
            this.f43174e = str2;
            this.f43175f = str3;
            this.f43176g = str4;
            this.f43177h = str5;
            this.f43178j = str6;
            this.f43179k = z10;
            this.f43180l = bool;
            this.f43181x = familyViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11999g c11999g = new C11999g(this.f43173d, this.f43174e, this.f43175f, this.f43176g, this.f43177h, this.f43178j, this.f43179k, this.f43180l, this.f43181x, continuation);
            c11999g.f43172c = obj;
            return c11999g;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C11999g) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
        
            if (r12.emit(r0, r13) == r9) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
        
            if (r1.mo6942I(r2, r13) == r9) goto L28;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            Object objM2391b;
            InterfaceC4866h interfaceC4866h2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43171b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                } else {
                    InterfaceC4866h interfaceC4866h3 = this.f43170a;
                    interfaceC4866h2 = (InterfaceC4866h) this.f43172c;
                    C8541r.m11034b(obj);
                    interfaceC4866h = interfaceC4866h3;
                    objM2391b = obj;
                    this.f43172c = interfaceC4866h2;
                    this.f43170a = null;
                    this.f43171b = 2;
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43172c;
            String str = this.f43173d;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                Boolean bool = this.f43179k ? this.f43180l : null;
                this.f43172c = interfaceC4866h;
                this.f43170a = interfaceC4866h;
                this.f43171b = 1;
                objM2391b = c1410v.m2391b(str, this.f43174e, this.f43175f, this.f43176g, this.f43177h, this.f43178j, bool, this);
                if (objM2391b != enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    this.f43172c = interfaceC4866h2;
                    this.f43170a = null;
                    this.f43171b = 2;
                }
            } else {
                String unused = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h = this.f43181x._icloudUIError;
                AbstractC12039a.c cVar = new AbstractC12039a.c();
                this.f43172c = null;
                this.f43171b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$g0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$loginToICloudUnreported$1", m24904f = "FamilyViewModel.kt", m24905l = {C13449BR.hideSchedule, C13449BR.hideSeparatorItemAtPosition, C13449BR.highlightScale}, m24906m = "invokeSuspend")
    public static final class C12000g0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super String>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public String f43182a;

        /* JADX INFO: renamed from: b */
        public int f43183b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43184c;

        public C12000g0() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12000g0 c12000g0 = new C12000g0(2, continuation);
            c12000g0.f43184c = obj;
            return c12000g0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super String> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C12000g0) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L28;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC4866h interfaceC4866h;
            String str;
            InterfaceC4866h interfaceC4866h2;
            String str2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43183b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h3 = (InterfaceC4866h) this.f43184c;
                AmsApi amsApi = AmsApiKt.getAmsApi();
                this.f43184c = interfaceC4866h3;
                this.f43183b = 1;
                Object objLoginToICloud = amsApi.loginToICloud(this);
                if (objLoginToICloud != enumC18475a) {
                    interfaceC4866h = interfaceC4866h3;
                    obj = objLoginToICloud;
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                interfaceC4866h = (InterfaceC4866h) this.f43184c;
                C8541r.m11034b(obj);
            } else if (i10 == 2) {
                str2 = this.f43182a;
                interfaceC4866h2 = (InterfaceC4866h) this.f43184c;
                C8541r.m11034b(obj);
                str = str2;
                interfaceC4866h = interfaceC4866h2;
                this.f43184c = null;
                this.f43182a = null;
                this.f43183b = 3;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
            str = (String) obj;
            if (str != null) {
                C19422c c19422c = C19422c.f62311a;
                this.f43184c = interfaceC4866h;
                this.f43182a = str;
                this.f43183b = 2;
                c19422c.getClass();
                Object objM25682g = C19422c.m25780f().m25682g(C19422c.f62335q, str, this);
                if (objM25682g != enumC18475a) {
                    objM25682g = Unit.f64582a;
                }
                if (objM25682g != enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    str2 = str;
                    str = str2;
                    interfaceC4866h = interfaceC4866h2;
                    this.f43184c = null;
                    this.f43182a = null;
                    this.f43183b = 3;
                }
            } else {
                this.f43184c = null;
                this.f43182a = null;
                this.f43183b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$addMemberToFamily$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12001h extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyMemberDetailsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43185a;

        public C12001h(Continuation<? super C12001h> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C12001h c12001h = FamilyViewModel.this.new C12001h(continuation);
            c12001h.f43185a = th2;
            return c12001h.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            FamilyViewModel.this.handleCommonError(this.f43185a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$h0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$organizerDsidFlow$1", m24904f = "FamilyViewModel.kt", m24905l = {C13449BR.isLive, C13449BR.isLyricRtl}, m24906m = "invokeSuspend")
    public static final class C12002h0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Long>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43187a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f43188b;

        public C12002h0(Continuation<? super C12002h0> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12002h0 c12002h0 = FamilyViewModel.this.new C12002h0(continuation);
            c12002h0.f43188b = obj;
            return c12002h0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super Long> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C12002h0) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43187a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = (InterfaceC4866h) this.f43188b;
                FamilyViewModel familyViewModel = FamilyViewModel.this;
                if (familyViewModel.getOrganizerDsid() != null) {
                    Long organizerDsid = familyViewModel.getOrganizerDsid();
                    Long l = new Long(organizerDsid != null ? organizerDsid.longValue() : 0L);
                    this.f43187a = 1;
                } else {
                    InterfaceC4899x0<FamilyMemberDetailsResponse> familyMemberDetailsFlow = familyViewModel.getFamilyMemberDetailsFlow();
                    this.f43187a = 2;
                    if (interfaceC4866h instanceof C4831E0) {
                        throw ((C4831E0) interfaceC4866h).f16155a;
                    }
                    Object objCollect = familyMemberDetailsFlow.collect(new C4853a0.a(new C19128b(interfaceC4866h, familyViewModel)), this);
                    if (objCollect != obj2) {
                        objCollect = Unit.f64582a;
                    }
                    if (objCollect != obj2) {
                        objCollect = Unit.f64582a;
                    }
                    if (objCollect != obj2) {
                        objCollect = Unit.f64582a;
                    }
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel", m24904f = "FamilyViewModel.kt", m24905l = {1097, 984}, m24906m = "awaitICloudReauth")
    public static final class C12003i extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public FamilyViewModel f43190a;

        /* JADX INFO: renamed from: b */
        public InterfaceC8346a f43191b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43192c;

        /* JADX INFO: renamed from: e */
        public int f43194e;

        public C12003i(Continuation<? super C12003i> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f43192c = obj;
            this.f43194e |= Integer.MIN_VALUE;
            return FamilyViewModel.this.awaitICloudReauth(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$i0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel", m24904f = "FamilyViewModel.kt", m24905l = {ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 1003, 1005}, m24906m = "performICloudReauth")
    public static final class C12004i0 extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public FamilyViewModel f43195a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f43196b;

        /* JADX INFO: renamed from: d */
        public int f43198d;

        public C12004i0(Continuation<? super C12004i0> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f43196b = obj;
            this.f43198d |= Integer.MIN_VALUE;
            return FamilyViewModel.this.performICloudReauth(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$awaitICloudReauth$reauth$1$3", m24904f = "FamilyViewModel.kt", m24905l = {981}, m24906m = "invokeSuspend")
    public static final class C12005j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43199a;

        public C12005j(Continuation<? super C12005j> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FamilyViewModel.this.new C12005j(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
            return ((C12005j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43199a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            this.f43199a = 1;
            Object objPerformICloudReauth = FamilyViewModel.this.performICloudReauth(this);
            return objPerformICloudReauth == enumC18475a ? enumC18475a : objPerformICloudReauth;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$j0 */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12006j0<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public static final C12006j0<T> f43201a = new C12006j0<>();

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$cancelFamilyInvitation$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C12007k extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyMemberDetailsResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43202a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43203b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43204c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43205d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FamilyViewModel f43206e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12007k(FamilyViewModel familyViewModel, String str, Continuation continuation) {
            super(3, continuation);
            this.f43205d = str;
            this.f43206e = familyViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            String str2 = this.f43205d;
            C12007k c12007k = new C12007k(this.f43206e, str2, continuation);
            c12007k.f43203b = interfaceC4866h;
            c12007k.f43204c = str;
            return c12007k.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43202a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43203b;
                C4877m0 c4877m0 = new C4877m0(new C12009l(this.f43206e, (String) this.f43204c, this.f43205d, null));
                this.f43202a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$k0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$refreshFamilyMemberDetails$1", m24904f = "FamilyViewModel.kt", m24905l = {897}, m24906m = "invokeSuspend")
    public static final class C12008k0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43207a;

        public C12008k0(Continuation<? super C12008k0> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FamilyViewModel.this.new C12008k0(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12008k0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43207a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4869i0 interfaceC4869i0 = FamilyViewModel.this._refreshFamilyMemberDetailsFlow;
                Unit unit = Unit.f64582a;
                this.f43207a = 1;
                if (interfaceC4869i0.emit(unit, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$cancelFamilyInvitation$1$1", m24904f = "FamilyViewModel.kt", m24905l = {465, 465, 468}, m24906m = "invokeSuspend")
    public static final class C12009l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super FamilyMemberDetailsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f43209a;

        /* JADX INFO: renamed from: b */
        public int f43210b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43211c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43212d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f43213e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ FamilyViewModel f43214f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12009l(FamilyViewModel familyViewModel, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.f43212d = str;
            this.f43213e = str2;
            this.f43214f = familyViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12009l c12009l = new C12009l(this.f43214f, this.f43212d, this.f43213e, continuation);
            c12009l.f43211c = obj;
            return c12009l;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C12009l) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
        
            if (r7.mo6942I(r1, r6) == r0) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            InterfaceC4866h interfaceC4866h2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43210b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                } else {
                    interfaceC4866h = this.f43209a;
                    interfaceC4866h2 = (InterfaceC4866h) this.f43211c;
                    C8541r.m11034b(obj);
                    this.f43211c = interfaceC4866h2;
                    this.f43209a = null;
                    this.f43210b = 2;
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43211c;
            String str = this.f43212d;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                this.f43211c = interfaceC4866h;
                this.f43209a = interfaceC4866h;
                this.f43210b = 1;
                obj = c1410v.m2392c(str, this.f43213e, this);
                if (obj != enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    this.f43211c = interfaceC4866h2;
                    this.f43209a = null;
                    this.f43210b = 2;
                }
            } else {
                String unused = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h = this.f43214f._icloudUIError;
                AbstractC12039a.c cVar = new AbstractC12039a.c();
                this.f43211c = null;
                this.f43210b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$l0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$removeMemberFromFamily$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C12010l0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyMemberDetailsResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43215a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43216b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43217c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f43218d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FamilyViewModel f43219e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12010l0(Continuation continuation, long j10, FamilyViewModel familyViewModel) {
            super(3, continuation);
            this.f43218d = j10;
            this.f43219e = familyViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            C12010l0 c12010l0 = new C12010l0(continuation, this.f43218d, this.f43219e);
            c12010l0.f43216b = interfaceC4866h;
            c12010l0.f43217c = str;
            return c12010l0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43215a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43216b;
                C4877m0 c4877m0 = new C4877m0(new C12012m0((String) this.f43217c, this.f43218d, this.f43219e, null));
                this.f43215a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$m */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$cancelFamilyInvitation$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12011m extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyMemberDetailsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43220a;

        public C12011m(Continuation<? super C12011m> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C12011m c12011m = FamilyViewModel.this.new C12011m(continuation);
            c12011m.f43220a = th2;
            return c12011m.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            FamilyViewModel.this.handleCommonError(this.f43220a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$m0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$removeMemberFromFamily$1$1", m24904f = "FamilyViewModel.kt", m24905l = {FcKind.MULTIPLY_RADIO_LIVE_SHOW, FcKind.MULTIPLY_RADIO_LIVE_SHOW, 492}, m24906m = "invokeSuspend")
    public static final class C12012m0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super FamilyMemberDetailsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f43222a;

        /* JADX INFO: renamed from: b */
        public int f43223b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43224c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43225d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f43226e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ FamilyViewModel f43227f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12012m0(String str, long j10, FamilyViewModel familyViewModel, Continuation<? super C12012m0> continuation) {
            super(2, continuation);
            this.f43225d = str;
            this.f43226e = j10;
            this.f43227f = familyViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12012m0 c12012m0 = new C12012m0(this.f43225d, this.f43226e, this.f43227f, continuation);
            c12012m0.f43224c = obj;
            return c12012m0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C12012m0) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
        
            if (r1.emit(r9, r8) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
        
            if (r9.mo6942I(r1, r8) == r0) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            InterfaceC4866h interfaceC4866h2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43223b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                } else {
                    interfaceC4866h = this.f43222a;
                    interfaceC4866h2 = (InterfaceC4866h) this.f43224c;
                    C8541r.m11034b(obj);
                    this.f43224c = interfaceC4866h2;
                    this.f43222a = null;
                    this.f43223b = 2;
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43224c;
            String str = this.f43225d;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                this.f43224c = interfaceC4866h;
                this.f43222a = interfaceC4866h;
                this.f43223b = 1;
                obj = c1410v.m2405q(this.f43226e, this, str);
                if (obj != enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    this.f43224c = interfaceC4866h2;
                    this.f43222a = null;
                    this.f43223b = 2;
                }
            } else {
                String unused = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h = this.f43227f._icloudUIError;
                AbstractC12039a.c cVar = new AbstractC12039a.c();
                this.f43224c = null;
                this.f43223b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$n */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkAppleIDAvailability$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C12013n extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super AppleIdAvailabilityResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43228a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43229b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43230c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ChildAccount f43231d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12013n(Continuation continuation, ChildAccount childAccount) {
            super(3, continuation);
            this.f43231d = childAccount;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super AppleIdAvailabilityResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            C12013n c12013n = new C12013n(continuation, this.f43231d);
            c12013n.f43229b = interfaceC4866h;
            c12013n.f43230c = str;
            return c12013n.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43228a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43229b;
                C4877m0 c4877m0 = new C4877m0(new C12015o((String) this.f43230c, this.f43231d, null));
                this.f43228a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$n0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$removeMemberFromFamily$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12014n0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyMemberDetailsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43232a;

        public C12014n0(Continuation<? super C12014n0> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C12014n0 c12014n0 = FamilyViewModel.this.new C12014n0(continuation);
            c12014n0.f43232a = th2;
            return c12014n0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            FamilyViewModel.this.handleCommonError(this.f43232a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$o */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkAppleIDAvailability$1$1", m24904f = "FamilyViewModel.kt", m24905l = {722, 722}, m24906m = "invokeSuspend")
    public static final class C12015o extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super AppleIdAvailabilityResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43234a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f43235b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f43236c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ChildAccount f43237d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12015o(String str, ChildAccount childAccount, Continuation<? super C12015o> continuation) {
            super(2, continuation);
            this.f43236c = str;
            this.f43237d = childAccount;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12015o c12015o = new C12015o(this.f43236c, this.f43237d, continuation);
            c12015o.f43235b = obj;
            return c12015o;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super AppleIdAvailabilityResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C12015o) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
        
            if (r1.emit(r12, r10) == r0) goto L17;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            C12015o c12015o;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43234a;
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC4866h = (InterfaceC4866h) this.f43235b;
                    C8541r.m11034b(obj);
                    c12015o = this;
                    c12015o.f43235b = null;
                    c12015o.f43234a = 2;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43235b;
            String str = this.f43236c;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                ChildAccount childAccount = this.f43237d;
                String str2 = childAccount.appleId;
                String str3 = childAccount.firstName;
                String str4 = childAccount.lastName;
                String str5 = childAccount.password;
                this.f43235b = interfaceC4866h;
                this.f43234a = 1;
                c12015o = this;
                obj = c1410v.m2393d(str, str2, str3, str4, str5, c12015o);
                if (obj != enumC18475a) {
                    c12015o.f43235b = null;
                    c12015o.f43234a = 2;
                }
                return enumC18475a;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$o0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$retryOnICloudUnauthorized$1", m24904f = "FamilyViewModel.kt", m24905l = {1020}, m24906m = "invokeSuspend")
    public static final class C12016o0<T> extends AbstractC18781i implements InterfaceC21239r<InterfaceC4866h<? super T>, Throwable, Long, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43238a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Throwable f43239b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ long f43240c;

        public C12016o0(Continuation<? super C12016o0> continuation) {
            super(4, continuation);
        }

        @Override // p803oi.InterfaceC21239r
        public final Object invoke(Object obj, Throwable th2, Long l, Continuation<? super Boolean> continuation) {
            long jLongValue = l.longValue();
            C12016o0 c12016o0 = FamilyViewModel.this.new C12016o0(continuation);
            c12016o0.f43239b = th2;
            c12016o0.f43240c = jLongValue;
            return c12016o0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            boolean zBooleanValue;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43238a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Throwable th2 = this.f43239b;
                if (this.f43240c == 0) {
                    C23314g c23314g = th2 instanceof C23314g ? (C23314g) th2 : null;
                    if (c23314g != null) {
                        FamilyViewModel familyViewModel = FamilyViewModel.this;
                        if (familyViewModel.isRejectedICloudToken(c23314g)) {
                            String unused = FamilyViewModel.TAG;
                            this.f43238a = 1;
                            obj = familyViewModel.awaitICloudReauth(this);
                            if (obj == enumC18475a) {
                                return enumC18475a;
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
            C8541r.m11034b(obj);
            zBooleanValue = ((Boolean) obj).booleanValue();
            return Boolean.valueOf(zBooleanValue);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$p */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkAppleIDAvailability$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12017p extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super AppleIdAvailabilityResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43242a;

        public C12017p(Continuation<? super C12017p> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super AppleIdAvailabilityResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C12017p c12017p = FamilyViewModel.this.new C12017p(continuation);
            c12017p.f43242a = th2;
            return c12017p.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            FamilyViewModel.this.handleCommonError(this.f43242a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$p0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendInvitation$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C12018p0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyMemberDetailsResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43244a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43245b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43246c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43247d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f43248e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ boolean f43249f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ boolean f43250g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ String f43251h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FamilyViewModel f43252j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12018p0(Continuation continuation, String str, String str2, boolean z10, boolean z11, String str3, FamilyViewModel familyViewModel) {
            super(3, continuation);
            this.f43247d = str;
            this.f43248e = str2;
            this.f43249f = z10;
            this.f43250g = z11;
            this.f43251h = str3;
            this.f43252j = familyViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            C12018p0 c12018p0 = new C12018p0(continuation, this.f43247d, this.f43248e, this.f43249f, this.f43250g, this.f43251h, this.f43252j);
            c12018p0.f43245b = interfaceC4866h;
            c12018p0.f43246c = str;
            return c12018p0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43244a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43245b;
                String str = (String) this.f43246c;
                FamilyViewModel familyViewModel = this.f43252j;
                C4877m0 c4877m0 = new C4877m0(new C12020q0(str, this.f43247d, this.f43248e, this.f43249f, this.f43250g, this.f43251h, familyViewModel, null));
                this.f43244a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$q */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkEligibilityToOrganizeFamily$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C12019q extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyEligibilityResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43253a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43254b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43255c;

        public C12019q(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super FamilyEligibilityResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            C12019q c12019q = FamilyViewModel.this.new C12019q(continuation);
            c12019q.f43254b = interfaceC4866h;
            c12019q.f43255c = str;
            return c12019q.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43253a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43254b;
                C4877m0 c4877m0 = new C4877m0(new C12021r(FamilyViewModel.this, (String) this.f43255c, null));
                this.f43253a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$q0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendInvitation$1$1", m24904f = "FamilyViewModel.kt", m24905l = {578, 578, 586}, m24906m = "invokeSuspend")
    public static final class C12020q0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super FamilyMemberDetailsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f43257a;

        /* JADX INFO: renamed from: b */
        public int f43258b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43259c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43260d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f43261e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f43262f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ boolean f43263g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ boolean f43264h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f43265j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ FamilyViewModel f43266k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12020q0(String str, String str2, String str3, boolean z10, boolean z11, String str4, FamilyViewModel familyViewModel, Continuation<? super C12020q0> continuation) {
            super(2, continuation);
            this.f43260d = str;
            this.f43261e = str2;
            this.f43262f = str3;
            this.f43263g = z10;
            this.f43264h = z11;
            this.f43265j = str4;
            this.f43266k = familyViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12020q0 c12020q0 = new C12020q0(this.f43260d, this.f43261e, this.f43262f, this.f43263g, this.f43264h, this.f43265j, this.f43266k, continuation);
            c12020q0.f43259c = obj;
            return c12020q0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C12020q0) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
        
            if (r1.emit(r15, r13) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
        
            if (r14.mo6942I(r15, r14) == r0) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            C12020q0 c12020q0;
            InterfaceC4866h interfaceC4866h2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43258b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                } else {
                    interfaceC4866h = this.f43257a;
                    interfaceC4866h2 = (InterfaceC4866h) this.f43259c;
                    C8541r.m11034b(obj);
                    c12020q0 = this;
                    c12020q0.f43259c = interfaceC4866h2;
                    c12020q0.f43257a = null;
                    c12020q0.f43258b = 2;
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43259c;
            String str = this.f43260d;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                this.f43259c = interfaceC4866h;
                this.f43257a = interfaceC4866h;
                this.f43258b = 1;
                c12020q0 = this;
                obj = c1410v.m2406r(str, this.f43261e, this.f43262f, this.f43263g, this.f43264h, this.f43265j, c12020q0);
                if (obj != enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    c12020q0.f43259c = interfaceC4866h2;
                    c12020q0.f43257a = null;
                    c12020q0.f43258b = 2;
                }
            } else {
                String unused = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h = this.f43266k._icloudUIError;
                AbstractC12039a.c cVar = new AbstractC12039a.c();
                this.f43259c = null;
                this.f43258b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$r */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkEligibilityToOrganizeFamily$1$1", m24904f = "FamilyViewModel.kt", m24905l = {608, 607, 612}, m24906m = "invokeSuspend")
    public static final class C12021r extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super FamilyEligibilityResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f43267a;

        /* JADX INFO: renamed from: b */
        public int f43268b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43269c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43270d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FamilyViewModel f43271e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12021r(FamilyViewModel familyViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f43270d = str;
            this.f43271e = familyViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12021r c12021r = new C12021r(this.f43271e, this.f43270d, continuation);
            c12021r.f43269c = obj;
            return c12021r;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super FamilyEligibilityResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C12021r) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
        
            if (r7.mo6942I(r1, r6) == r0) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            InterfaceC4866h interfaceC4866h2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43268b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                } else {
                    interfaceC4866h = this.f43267a;
                    interfaceC4866h2 = (InterfaceC4866h) this.f43269c;
                    C8541r.m11034b(obj);
                    this.f43269c = interfaceC4866h2;
                    this.f43267a = null;
                    this.f43268b = 2;
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43269c;
            String str = this.f43270d;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                this.f43269c = interfaceC4866h;
                this.f43267a = interfaceC4866h;
                this.f43268b = 1;
                obj = c1410v.m2394e(str, this);
                if (obj != enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    this.f43269c = interfaceC4866h2;
                    this.f43267a = null;
                    this.f43268b = 2;
                }
            } else {
                String unused = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h = this.f43271e._icloudUIError;
                AbstractC12039a.c cVar = new AbstractC12039a.c();
                this.f43269c = null;
                this.f43268b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$r0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendInvitation$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12022r0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyMemberDetailsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43272a;

        public C12022r0(Continuation<? super C12022r0> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C12022r0 c12022r0 = FamilyViewModel.this.new C12022r0(continuation);
            c12022r0.f43272a = th2;
            return c12022r0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            FamilyViewModel.this.handleCommonError(this.f43272a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$s */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkEligibilityToOrganizeFamily$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12023s extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyEligibilityResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43274a;

        public C12023s(Continuation<? super C12023s> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super FamilyEligibilityResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C12023s c12023s = FamilyViewModel.this.new C12023s(continuation);
            c12023s.f43274a = th2;
            return c12023s.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            FamilyViewModel.this.handleCommonError(this.f43274a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$s0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendTOS$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C12024s0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super ICloudBaseResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43276a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43277b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43278c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43279d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f43280e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ FamilyViewModel f43281f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12024s0(FamilyViewModel familyViewModel, String str, String str2, Continuation continuation) {
            super(3, continuation);
            this.f43279d = str;
            this.f43280e = str2;
            this.f43281f = familyViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super ICloudBaseResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            C12024s0 c12024s0 = new C12024s0(this.f43281f, this.f43279d, this.f43280e, continuation);
            c12024s0.f43277b = interfaceC4866h;
            c12024s0.f43278c = str;
            return c12024s0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43276a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43277b;
                C4877m0 c4877m0 = new C4877m0(new C12026t0((String) this.f43278c, this.f43279d, this.f43280e, this.f43281f, null));
                this.f43276a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$t */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkIfICloudMember$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C12025t extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super CheckICloudMemberResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43282a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43283b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43284c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43285d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FamilyViewModel f43286e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12025t(FamilyViewModel familyViewModel, String str, Continuation continuation) {
            super(3, continuation);
            this.f43285d = str;
            this.f43286e = familyViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super CheckICloudMemberResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            String str2 = this.f43285d;
            C12025t c12025t = new C12025t(this.f43286e, str2, continuation);
            c12025t.f43283b = interfaceC4866h;
            c12025t.f43284c = str;
            return c12025t.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43282a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43283b;
                C4877m0 c4877m0 = new C4877m0(new C12027u(this.f43286e, (String) this.f43284c, this.f43285d, null));
                this.f43282a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$t0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendTOS$1$1", m24904f = "FamilyViewModel.kt", m24905l = {692, 692}, m24906m = "invokeSuspend")
    public static final class C12026t0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super ICloudBaseResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43287a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f43288b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f43289c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43290d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f43291e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ FamilyViewModel f43292f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12026t0(String str, String str2, String str3, FamilyViewModel familyViewModel, Continuation<? super C12026t0> continuation) {
            super(2, continuation);
            this.f43289c = str;
            this.f43290d = str2;
            this.f43291e = str3;
            this.f43292f = familyViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12026t0 c12026t0 = new C12026t0(this.f43289c, this.f43290d, this.f43291e, this.f43292f, continuation);
            c12026t0.f43288b = obj;
            return c12026t0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super ICloudBaseResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C12026t0) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
        
            if (r1.emit(r11, r9) == r0) goto L17;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            C12026t0 c12026t0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43287a;
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC4866h = (InterfaceC4866h) this.f43288b;
                    C8541r.m11034b(obj);
                    c12026t0 = this;
                    c12026t0.f43288b = null;
                    c12026t0.f43287a = 2;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43288b;
            String str = this.f43289c;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                String organizerStoreFront = this.f43292f.getOrganizerStoreFront();
                this.f43288b = interfaceC4866h;
                this.f43287a = 1;
                c12026t0 = this;
                obj = c1410v.m2407s(str, this.f43290d, this.f43291e, organizerStoreFront, c12026t0);
                if (obj != enumC18475a) {
                    c12026t0.f43288b = null;
                    c12026t0.f43287a = 2;
                }
                return enumC18475a;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$u */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkIfICloudMember$1$1", m24904f = "FamilyViewModel.kt", m24905l = {657, 657, 660}, m24906m = "invokeSuspend")
    public static final class C12027u extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super CheckICloudMemberResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f43293a;

        /* JADX INFO: renamed from: b */
        public int f43294b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43295c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43296d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f43297e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ FamilyViewModel f43298f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12027u(FamilyViewModel familyViewModel, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.f43296d = str;
            this.f43297e = str2;
            this.f43298f = familyViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12027u c12027u = new C12027u(this.f43298f, this.f43296d, this.f43297e, continuation);
            c12027u.f43295c = obj;
            return c12027u;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super CheckICloudMemberResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C12027u) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
        
            if (r1.emit(r7, r6) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
        
            if (r7.mo6942I(r1, r6) == r0) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            InterfaceC4866h interfaceC4866h2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43294b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                } else {
                    interfaceC4866h = this.f43293a;
                    interfaceC4866h2 = (InterfaceC4866h) this.f43295c;
                    C8541r.m11034b(obj);
                    this.f43295c = interfaceC4866h2;
                    this.f43293a = null;
                    this.f43294b = 2;
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43295c;
            String str = this.f43296d;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                this.f43295c = interfaceC4866h;
                this.f43293a = interfaceC4866h;
                this.f43294b = 1;
                obj = c1410v.m2395f(str, this.f43297e, this);
                if (obj != enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    this.f43295c = interfaceC4866h2;
                    this.f43293a = null;
                    this.f43294b = 2;
                }
            } else {
                String unused = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h = this.f43298f._icloudUIError;
                AbstractC12039a.c cVar = new AbstractC12039a.c();
                this.f43295c = null;
                this.f43294b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$u0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendTOS$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12028u0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super ICloudBaseResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43299a;

        public C12028u0(Continuation<? super C12028u0> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super ICloudBaseResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C12028u0 c12028u0 = FamilyViewModel.this.new C12028u0(continuation);
            c12028u0.f43299a = th2;
            return c12028u0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            FamilyViewModel.this.handleCommonError(this.f43299a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$v */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkIfICloudMember$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12029v extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super CheckICloudMemberResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43301a;

        public C12029v(Continuation<? super C12029v> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super CheckICloudMemberResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C12029v c12029v = FamilyViewModel.this.new C12029v(continuation);
            c12029v.f43301a = th2;
            return c12029v.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            FamilyViewModel.this.handleCommonError(this.f43301a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$v0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$special$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C12030v0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyMemberDetailsResponse>, Unit, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43303a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43304b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43305c;

        public C12030v0(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, Unit unit, Continuation<? super Unit> continuation) {
            C12030v0 c12030v0 = FamilyViewModel.this.new C12030v0(continuation);
            c12030v0.f43304b = interfaceC4866h;
            c12030v0.f43305c = unit;
            return c12030v0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43303a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43304b;
                FamilyViewModel familyViewModel = FamilyViewModel.this;
                C5496k c5496kM16670H = C12947Q0.m16670H(familyViewModel.getICloudLoginToken(), familyViewModel.new C11970J(null));
                this.f43303a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c5496kM16670H, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$w */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkSubscriptionStatus$1", m24904f = "FamilyViewModel.kt", m24905l = {C13449BR.reaction}, m24906m = "invokeSuspend")
    public static final class C12031w extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43307a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f43308b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12031w(boolean z10, Continuation<? super C12031w> continuation) {
            super(2, continuation);
            this.f43308b = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12031w(this.f43308b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12031w) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43307a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4777a c4777a = C4777a.f15977a;
                this.f43307a = 1;
                if (C4777a.m7050d(c4777a, this.f43308b, this, 2) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$w0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$special$$inlined$flatMapLatest$2", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C12032w0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super ITunesAccountPaymentInfoResponse>, Long, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43309a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43310b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43311c;

        public C12032w0(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super ITunesAccountPaymentInfoResponse> interfaceC4866h, Long l, Continuation<? super Unit> continuation) {
            C12032w0 c12032w0 = FamilyViewModel.this.new C12032w0(continuation);
            c12032w0.f43310b = interfaceC4866h;
            c12032w0.f43311c = l;
            return c12032w0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43309a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43310b;
                InterfaceC4864g interfaceC4864gFetchSharedPaymentDetails = FamilyViewModel.this.fetchSharedPaymentDetails(((Number) this.f43311c).longValue(), null);
                this.f43309a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, interfaceC4864gFetchSharedPaymentDetails, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$x */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel", m24904f = "FamilyViewModel.kt", m24905l = {1065, 1066}, m24906m = "cleanupOnAccountChange")
    public static final class C12033x extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public FamilyViewModel f43313a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f43314b;

        /* JADX INFO: renamed from: d */
        public int f43316d;

        public C12033x(Continuation<? super C12033x> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f43314b = obj;
            this.f43316d |= Integer.MIN_VALUE;
            return FamilyViewModel.this.cleanupOnAccountChange(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$x0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$updateFamilyMember$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C12034x0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyMemberDetailsResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43317a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43318b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43319c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ICloudFamilyMember f43320d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FamilyViewModel f43321e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12034x0(Continuation continuation, ICloudFamilyMember iCloudFamilyMember, FamilyViewModel familyViewModel) {
            super(3, continuation);
            this.f43320d = iCloudFamilyMember;
            this.f43321e = familyViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            C12034x0 c12034x0 = new C12034x0(continuation, this.f43320d, this.f43321e);
            c12034x0.f43318b = interfaceC4866h;
            c12034x0.f43319c = str;
            return c12034x0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43317a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43318b;
                C4877m0 c4877m0 = new C4877m0(new C12036y0((String) this.f43319c, this.f43320d, this.f43321e, null));
                this.f43317a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$y */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createChildAccount$$inlined$flatMapLatest$1", m24904f = "FamilyViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C12035y extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super CreateChildAccountResponse>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43322a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43323b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43324c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ FamilyViewModel f43325d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChildAccount f43326e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12035y(Continuation continuation, FamilyViewModel familyViewModel, ChildAccount childAccount) {
            super(3, continuation);
            this.f43325d = familyViewModel;
            this.f43326e = childAccount;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super CreateChildAccountResponse> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            C12035y c12035y = new C12035y(continuation, this.f43325d, this.f43326e);
            c12035y.f43323b = interfaceC4866h;
            c12035y.f43324c = str;
            return c12035y.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43322a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43323b;
                C4877m0 c4877m0 = new C4877m0(new C12037z((String) this.f43324c, this.f43325d, this.f43326e, null));
                this.f43322a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$y0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$updateFamilyMember$1$1", m24904f = "FamilyViewModel.kt", m24905l = {C13449BR.stationTitle, C13449BR.stationTitle, C13449BR.subImageUrl}, m24906m = "invokeSuspend")
    public static final class C12036y0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super FamilyMemberDetailsResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f43327a;

        /* JADX INFO: renamed from: b */
        public int f43328b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43329c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43330d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ICloudFamilyMember f43331e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ FamilyViewModel f43332f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12036y0(String str, ICloudFamilyMember iCloudFamilyMember, FamilyViewModel familyViewModel, Continuation<? super C12036y0> continuation) {
            super(2, continuation);
            this.f43330d = str;
            this.f43331e = iCloudFamilyMember;
            this.f43332f = familyViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12036y0 c12036y0 = new C12036y0(this.f43330d, this.f43331e, this.f43332f, continuation);
            c12036y0.f43329c = obj;
            return c12036y0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C12036y0) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
        
            if (r1.emit(r10, r9) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x007b, code lost:
        
            if (r10.mo6942I(r1, r9) == r0) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            InterfaceC4866h interfaceC4866h2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43328b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                } else {
                    interfaceC4866h = this.f43327a;
                    interfaceC4866h2 = (InterfaceC4866h) this.f43329c;
                    C8541r.m11034b(obj);
                    this.f43329c = interfaceC4866h2;
                    this.f43327a = null;
                    this.f43328b = 2;
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43329c;
            String str = this.f43330d;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                AbstractC18808c.a aVar = AbstractC18808c.f60459d;
                aVar.getClass();
                String strM25053d = aVar.m25053d(ICloudFamilyMember.INSTANCE.serializer(), this.f43331e);
                this.f43329c = interfaceC4866h;
                this.f43327a = interfaceC4866h;
                this.f43328b = 1;
                obj = c1410v.m2408t(str, strM25053d, this);
                if (obj != enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    this.f43329c = interfaceC4866h2;
                    this.f43327a = null;
                    this.f43328b = 2;
                }
            } else {
                String unused = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h = this.f43332f._icloudUIError;
                AbstractC12039a.c cVar = new AbstractC12039a.c();
                this.f43329c = null;
                this.f43328b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$z */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createChildAccount$1$1", m24904f = "FamilyViewModel.kt", m24905l = {816, 815, 820}, m24906m = "invokeSuspend")
    public static final class C12037z extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super CreateChildAccountResponse>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4866h f43333a;

        /* JADX INFO: renamed from: b */
        public int f43334b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43335c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f43336d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FamilyViewModel f43337e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ChildAccount f43338f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12037z(String str, FamilyViewModel familyViewModel, ChildAccount childAccount, Continuation<? super C12037z> continuation) {
            super(2, continuation);
            this.f43336d = str;
            this.f43337e = familyViewModel;
            this.f43338f = childAccount;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12037z c12037z = new C12037z(this.f43336d, this.f43337e, this.f43338f, continuation);
            c12037z.f43335c = obj;
            return c12037z;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super CreateChildAccountResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C12037z) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
        
            if (r1.emit(r10, r9) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
        
            if (r10.mo6942I(r1, r9) == r0) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC4866h interfaceC4866h;
            InterfaceC4866h interfaceC4866h2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43334b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                } else {
                    interfaceC4866h = this.f43333a;
                    interfaceC4866h2 = (InterfaceC4866h) this.f43335c;
                    C8541r.m11034b(obj);
                    this.f43335c = interfaceC4866h2;
                    this.f43333a = null;
                    this.f43334b = 2;
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f43335c;
            FamilyViewModel familyViewModel = this.f43337e;
            String str = this.f43336d;
            if (str != null) {
                C1410v c1410v = C1410v.f4358a;
                AbstractC18808c abstractC18808c = familyViewModel.json;
                abstractC18808c.getClass();
                String strM25053d = abstractC18808c.m25053d(ChildAccount.INSTANCE.serializer(), this.f43338f);
                this.f43335c = interfaceC4866h;
                this.f43333a = interfaceC4866h;
                this.f43334b = 1;
                obj = c1410v.m2396g(str, strM25053d, this);
                if (obj != enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    this.f43335c = interfaceC4866h2;
                    this.f43333a = null;
                    this.f43334b = 2;
                }
            } else {
                String unused = FamilyViewModel.TAG;
                InterfaceC4682h interfaceC4682h = familyViewModel._icloudUIError;
                AbstractC12039a.c cVar = new AbstractC12039a.c();
                this.f43335c = null;
                this.f43334b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.FamilyViewModel$z0 */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$updateFamilyMember$2", m24904f = "FamilyViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12038z0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super FamilyMemberDetailsResponse>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Throwable f43339a;

        public C12038z0(Continuation<? super C12038z0> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super FamilyMemberDetailsResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C12038z0 c12038z0 = FamilyViewModel.this.new C12038z0(continuation);
            c12038z0.f43339a = th2;
            return c12038z0.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            FamilyViewModel.this.handleCommonError(this.f43339a);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamilyViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.json = C18824s.m25077a(new C3009f1(4));
        this.BAG_VALUE_FAMILY_SETUP_LEARN_MORE = "https://support.apple.com/kb/HT201060";
        this.BAG_VALUE_CHILDTRANSFER_LEARN_MORE = "https://support.apple.com/kb/ht201080";
        this.icloudLoginMutex = C8349d.m10877a();
        this.icloudReAuthMutex = C8349d.m10877a();
        C4881o0 c4881o0M7125b = C4885q0.m7125b(1, 0, null, 6);
        c4881o0M7125b.mo7104a(Unit.f64582a);
        this._refreshFamilyMemberDetailsFlow = c4881o0M7125b;
        C4677c c4677cM6971a = C4685k.m6971a(-2, 6, null);
        this._icloudUIError = c4677cM6971a;
        this.icloudUIError = C12947Q0.m16666D(c4677cM6971a);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11987a(null), 3);
        C5496k c5496kM16670H = C12947Q0.m16670H(c4881o0M7125b, new C12030v0(null));
        ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
        this.familyMemberDetailsFlow = C12947Q0.m16667E(new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, executorC7857b)), new C11969I(null)), C9161c0.m12808a(this), InterfaceC4893u0.a.m7129a(3), null);
        InterfaceC4864g<Long> interfaceC4864gM16685o = C12947Q0.m16685o(new C4877m0(new C12002h0(null)));
        this.organizerDsidFlow = interfaceC4864gM16685o;
        this.sharedPaymentDetailsFlow = C12947Q0.m16667E(C12947Q0.m16696z(C12947Q0.m16670H(interfaceC4864gM16685o, new C12032w0(null)), executorC7857b), C9161c0.m12808a(this), InterfaceC4893u0.a.m7129a(3), null);
        this.isRestrictedAccountFlow = new C4902z(C12947Q0.m16696z(new C4877m0(new C11988a0(2, null)), executorC7857b), new C11990b0(3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x0060 A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #0 {all -> 0x005e, blocks: (B:21:0x004f, B:23:0x0053, B:31:0x0060), top: B:38:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object awaitICloudReauth(Continuation<? super Boolean> continuation) {
        C12003i c12003i;
        InterfaceC8346a interfaceC8346a;
        if (continuation instanceof C12003i) {
            c12003i = (C12003i) continuation;
            int i10 = c12003i.f43194e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12003i.f43194e = i10 - Integer.MIN_VALUE;
            } else {
                c12003i = new C12003i(continuation);
            }
        } else {
            c12003i = new C12003i(continuation);
        }
        Object obj = c12003i.f43192c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c12003i.f43194e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                interfaceC8346a = this.icloudReAuthMutex;
                c12003i.f43190a = this;
                c12003i.f43191b = interfaceC8346a;
                c12003i.f43194e = 1;
                if (interfaceC8346a.mo10873a(c12003i) != enumC18475a) {
                }
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            InterfaceC8346a interfaceC8346a2 = c12003i.f43191b;
            FamilyViewModel familyViewModel = c12003i.f43190a;
            C8541r.m11034b(obj);
            interfaceC8346a = interfaceC8346a2;
            this = familyViewModel;
            InterfaceC4066N<Boolean> interfaceC4066NM6219a = this.icloudReAuthDeferred;
            if (interfaceC4066NM6219a == null) {
                interfaceC4066NM6219a = C4101g.m6219a(C9161c0.m12808a(this), null, null, this.new C12005j(null), 3);
                this.icloudReAuthDeferred = interfaceC4066NM6219a;
            } else {
                if (!interfaceC4066NM6219a.isActive()) {
                    interfaceC4066NM6219a = null;
                }
                if (interfaceC4066NM6219a == null) {
                    interfaceC4066NM6219a = C4101g.m6219a(C9161c0.m12808a(this), null, null, this.new C12005j(null), 3);
                    this.icloudReAuthDeferred = interfaceC4066NM6219a;
                }
            }
            interfaceC8346a.mo10874b(null);
            c12003i.f43190a = null;
            c12003i.f43191b = null;
            c12003i.f43194e = 2;
            Object objMo6171l = interfaceC4066NM6219a.mo6171l(c12003i);
            return objMo6171l == enumC18475a ? enumC18475a : objMo6171l;
        } catch (Throwable th2) {
            interfaceC8346a.mo10874b(null);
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
    */
    public final Object cleanupOnAccountChange(Continuation<? super Unit> continuation) {
        C12033x c12033x;
        if (continuation instanceof C12033x) {
            c12033x = (C12033x) continuation;
            int i10 = c12033x.f43316d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12033x.f43316d = i10 - Integer.MIN_VALUE;
            } else {
                c12033x = new C12033x(continuation);
            }
        } else {
            c12033x = new C12033x(continuation);
        }
        Object obj = c12033x.f43314b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c12033x.f43316d;
        if (i11 != 0) {
            if (i11 == 1) {
                this = c12033x.f43313a;
                C8541r.m11034b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c12033x.f43313a;
                C8541r.m11034b(obj);
            }
            InterfaceC4869i0<Unit> interfaceC4869i0 = this._refreshFamilyMemberDetailsFlow;
            Unit unit = Unit.f64582a;
            interfaceC4869i0.mo7104a(unit);
            return unit;
        }
        C8541r.m11034b(obj);
        this.organizerDsid = null;
        this.maximumChildAge = 0;
        C19422c c19422c = C19422c.f62311a;
        c12033x.f43313a = this;
        c12033x.f43316d = 1;
        c19422c.getClass();
        Object objM25682g = C19422c.m25780f().m25682g(C19422c.f62335q, null, c12033x);
        if (objM25682g != enumC18475a) {
            objM25682g = Unit.f64582a;
        }
        if (objM25682g != enumC18475a) {
        }
        return enumC18475a;
        C19388L0 c19388l0 = C19388L0.f62081a;
        c12033x.f43313a = this;
        c12033x.f43316d = 2;
        Object objM25682g2 = C19388L0.m25696a().m25682g(C19388L0.f62090j, null, c12033x);
        if (objM25682g2 != enumC18475a) {
            objM25682g2 = Unit.f64582a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC4864g<ITunesAccountPaymentInfoResponse> fetchSharedPaymentDetails(long organizerDsid, ICloudFamilyUserAction userAction) {
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16670H(this.isRestrictedAccountFlow, new C11971K(organizerDsid, this, userAction, null))), new C11974N(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC4864g<String> getICloudLoginToken() {
        return new C4877m0(new C11982V(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getOrganizerStoreFront() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Locale locale = AppleMusicApplication.C10541a.m15193a().getResources().getConfiguration().locale;
        C19981l.m26522d(locale);
        String country = locale.getCountry();
        return (country == null || country.length() == 0) ? "US" : country;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isRejectedICloudToken(C23314g c23314g) {
        if (c23314g.f77957a != 401) {
            return false;
        }
        C7948a errorFromBody = parseErrorFromBody(c23314g.f77959c);
        Integer numM10408a = errorFromBody != null ? errorFromBody.m10408a() : null;
        return (numM10408a == null || numM10408a.intValue() != 402) && (numM10408a == null || numM10408a.intValue() != 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(C18812g Json) {
        C19981l.m26525g(Json, "$this$Json");
        Json.f60472c = true;
        return Unit.f64582a;
    }

    private final InterfaceC4864g<String> loginToICloud(boolean isSignInComplete, String passwordString) {
        return new C4902z(loginToICloudUnreported(isSignInComplete, passwordString), new C11998f0(null));
    }

    public static /* synthetic */ InterfaceC4864g loginToICloud$default(FamilyViewModel familyViewModel, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        return familyViewModel.loginToICloud(z10, str);
    }

    private final InterfaceC4864g<String> loginToICloudUnreported(boolean isSignInComplete, String passwordString) {
        C15564i.f52666a.getClass();
        C4877m0 c4877m0 = new C4877m0(new C12000g0(2, null));
        C7858c c7858c = C4087Y.f13770a;
        return C12947Q0.m16696z(c4877m0, ExecutorC7857b.f26834b);
    }

    public static /* synthetic */ InterfaceC4864g loginToICloudUnreported$default(FamilyViewModel familyViewModel, boolean z10, String str, int i10, Object obj) {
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
    */
    public final Object performICloudReauth(Continuation<? super Boolean> continuation) {
        C12004i0 c12004i0;
        Object objM11033a;
        if (continuation instanceof C12004i0) {
            c12004i0 = (C12004i0) continuation;
            int i10 = c12004i0.f43198d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12004i0.f43198d = i10 - Integer.MIN_VALUE;
            } else {
                c12004i0 = new C12004i0(continuation);
            }
        } else {
            c12004i0 = new C12004i0(continuation);
        }
        Object objM25681f = c12004i0.f43196b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c12004i0.f43198d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM25681f);
                C19422c c19422c = C19422c.f62311a;
                c12004i0.f43195a = this;
                c12004i0.f43198d = 1;
                c19422c.getClass();
                Object objM25682g = C19422c.m25780f().m25682g(C19422c.f62335q, null, c12004i0);
                if (objM25682g != enumC18475a) {
                    objM25682g = Unit.f64582a;
                }
                if (objM25682g != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                this = c12004i0.f43195a;
                C8541r.m11034b(objM25681f);
            } else if (i11 == 2) {
                C8541r.m11034b(objM25681f);
                objM11033a = Unit.f64582a;
                C8540q.m11032a(objM11033a);
                C19422c c19422c2 = C19422c.f62311a;
                c12004i0.f43195a = null;
                c12004i0.f43198d = 3;
                c19422c2.getClass();
                objM25681f = C19422c.m25780f().m25681f(C19422c.f62335q, c12004i0);
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM25681f);
            }
            return Boolean.valueOf(objM25681f != null);
            InterfaceC4864g interfaceC4864gLoginToICloudUnreported$default = loginToICloudUnreported$default(this, false, null, 3, null);
            InterfaceC4866h interfaceC4866h = C12006j0.f43201a;
            c12004i0.f43195a = null;
            c12004i0.f43198d = 2;
            if (interfaceC4864gLoginToICloudUnreported$default.collect(interfaceC4866h, c12004i0) != enumC18475a) {
                objM11033a = Unit.f64582a;
                C8540q.m11032a(objM11033a);
                C19422c c19422c3 = C19422c.f62311a;
                c12004i0.f43195a = null;
                c12004i0.f43198d = 3;
                c19422c3.getClass();
                objM25681f = C19422c.m25780f().m25681f(C19422c.f62335q, c12004i0);
            }
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        return enumC18475a;
    }

    private final <T> InterfaceC4864g<T> retryOnICloudUnauthorized(InterfaceC4864g<? extends T> interfaceC4864g) {
        return new C4826C(interfaceC4864g, new C12016o0(null));
    }

    public static /* synthetic */ InterfaceC4864g sendInvitation$default(FamilyViewModel familyViewModel, String str, boolean z10, boolean z11, String str2, String str3, int i10, Object obj) {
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

    public final InterfaceC4864g<AcceptFamilyInvitationResponse> acceptInvitation(String inviteCode) {
        C19981l.m26525g(inviteCode, "inviteCode");
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C11991c(this, inviteCode, null));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C11995e(null));
    }

    public final InterfaceC4864g<FamilyMemberDetailsResponse> addMemberToFamily(String appleId, String password, String appleIdForPurchases, String appleIdForPurchasesPassword, String verificationToken, Boolean hasAskToBuyEnabled, boolean mandateAskToBuy) {
        C19981l.m26525g(appleId, "appleId");
        C19981l.m26525g(password, "password");
        C19981l.m26525g(appleIdForPurchases, "appleIdForPurchases");
        C19981l.m26525g(appleIdForPurchasesPassword, "appleIdForPurchasesPassword");
        C19981l.m26525g(verificationToken, "verificationToken");
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C11997f(null, appleId, password, appleIdForPurchases, appleIdForPurchasesPassword, verificationToken, mandateAskToBuy, hasAskToBuyEnabled, this));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C12001h(null));
    }

    public final InterfaceC4864g<FamilyMemberDetailsResponse> cancelFamilyInvitation(String cancelInviteForEmailID) {
        C19981l.m26525g(cancelInviteForEmailID, "cancelInviteForEmailID");
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C12007k(this, cancelInviteForEmailID, null));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C12011m(null));
    }

    public final InterfaceC4864g<AppleIdAvailabilityResponse> checkAppleIDAvailability(ChildAccount account) {
        C19981l.m26525g(account, "account");
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C12013n(null, account));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C12017p(null));
    }

    public final InterfaceC4864g<FamilyEligibilityResponse> checkEligibilityToOrganizeFamily() {
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C12019q(null));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C12023s(null));
    }

    public final InterfaceC4864g<CheckICloudMemberResponse> checkIfICloudMember(String emailId) {
        C19981l.m26525g(emailId, "emailId");
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C12025t(this, emailId, null));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C12029v(null));
    }

    public final void checkSubscriptionStatus(boolean forceCheck) {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12031w(forceCheck, null), 3);
    }

    public final InterfaceC4864g<CreateChildAccountResponse> createChildAccount(ChildAccount childAccount) {
        C19981l.m26525g(childAccount, "childAccount");
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C12035y(null, this, childAccount));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C11955A(null));
    }

    public final InterfaceC4864g<FamilyResponse> createFamilyIfEligible() {
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C11957B(null));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C11961D(null));
    }

    public final InterfaceC4864g<ICloudBaseResponse> declineInvitation(String inviteCode) {
        C19981l.m26525g(inviteCode, "inviteCode");
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C11963E(this, inviteCode, null));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C11967G(null));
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

    public final InterfaceC4864g<SecurityQuestionsResponse> getChildSecurityQuestions() {
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C11976P(null));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C11978R(null));
    }

    public final InterfaceC4864g<ICloudTermsConditionsResponse> getCreateChildTermsAndConditions(TosDataRequest tosData, Map<String, String> params) {
        C19981l.m26525g(tosData, "tosData");
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C11979S(null, this, tosData, params));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C11981U(null));
    }

    public final InterfaceC4899x0<FamilyMemberDetailsResponse> getFamilyMemberDetailsFlow() {
        return this.familyMemberDetailsFlow;
    }

    public final InterfaceC4864g<AbstractC12039a> getIcloudUIError() {
        return this.icloudUIError;
    }

    public final int getMaximumChildAge() {
        return this.maximumChildAge;
    }

    public final Long getOrganizerDsid() {
        return this.organizerDsid;
    }

    public final InterfaceC4864g<ParentConsentTermsConditionsResponse> getParentalDisclosure(TosDataRequest tosData) {
        C19981l.m26525g(tosData, "tosData");
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C11983W(null, this, tosData));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C11985Y(null));
    }

    public final InterfaceC4864g<ITunesAccountPaymentInfoResponse> getSharedPaymentDetailsFlow() {
        return this.sharedPaymentDetailsFlow;
    }

    public final InterfaceC4864g<ITunesAccountPaymentInfoResponse> getSharedPaymentDetailsWithUserAction(long dsid, ICloudFamilyUserAction userAction) {
        InterfaceC4864g<ITunesAccountPaymentInfoResponse> interfaceC4864gFetchSharedPaymentDetails = fetchSharedPaymentDetails(dsid, userAction);
        C7858c c7858c = C4087Y.f13770a;
        return C12947Q0.m16696z(interfaceC4864gFetchSharedPaymentDetails, ExecutorC7857b.f26834b);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    public final void handleCommonError(Throwable throwable) {
        AbstractC12039a hVar;
        String string;
        C19981l.m26525g(throwable, "throwable");
        if (throwable instanceof C23314g) {
            C23314g c23314g = (C23314g) throwable;
            C7948a errorFromBody = parseErrorFromBody(c23314g.f77959c);
            throwable.toString();
            int i10 = c23314g.f77957a;
            if (i10 == 401) {
                Integer numM10408a = errorFromBody != null ? errorFromBody.m10408a() : null;
                if (numM10408a != null && numM10408a.intValue() == 402) {
                    hVar = new AbstractC12039a.a(errorFromBody);
                } else {
                    hVar = (numM10408a != null && numM10408a.intValue() == 1) ? new AbstractC12039a.h(errorFromBody) : new AbstractC12039a.e(errorFromBody);
                }
            } else if (i10 == 409) {
                Integer numM10408a2 = errorFromBody != null ? errorFromBody.m10408a() : null;
                if (numM10408a2 != null && numM10408a2.intValue() == 2) {
                    hVar = new AbstractC12039a.d(errorFromBody);
                } else {
                    hVar = new AbstractC12039a.g(errorFromBody != null ? errorFromBody.m10410c() : null, errorFromBody != null ? errorFromBody.m10409b() : null, errorFromBody);
                }
            } else if (i10 == 422) {
                Integer numM10408a3 = errorFromBody != null ? errorFromBody.m10408a() : null;
                if (numM10408a3 != null && numM10408a3.intValue() == 40) {
                    hVar = new AbstractC12039a.b(errorFromBody.m10410c(), errorFromBody.m10409b(), errorFromBody);
                } else {
                    if (errorFromBody == null || (string = errorFromBody.m10410c()) == null) {
                        string = getApplication().getString(R.string.network_error_title);
                        C19981l.m26524f(string, "getString(...)");
                    }
                    hVar = new AbstractC12039a.g(string, errorFromBody != null ? errorFromBody.m10409b() : null, errorFromBody);
                }
            } else if (i10 == 500 || i10 == 503) {
                hVar = new AbstractC12039a.g(errorFromBody != null ? errorFromBody.m10410c() : null, errorFromBody != null ? errorFromBody.m10409b() : null, errorFromBody);
                if ((errorFromBody != null ? errorFromBody.m10410c() : null) == null) {
                    if ((errorFromBody != null ? errorFromBody.m10409b() : null) == null) {
                        hVar = null;
                    }
                }
            } else {
                hVar = null;
            }
            if (hVar != null) {
                C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11986Z(hVar, null), 3);
            }
        }
    }

    public final boolean isCVVValidation(String verificationType) {
        return (ICLOUD_VERIFICATIONTYPE_SMS.equalsIgnoreCase(verificationType) || ICLOUD_VERIFICATIONTYPE_PUSH.equalsIgnoreCase(verificationType)) ? false : true;
    }

    public final InterfaceC4864g<Boolean> isRestrictedAccountFlow() {
        return this.isRestrictedAccountFlow;
    }

    public final InterfaceC4864g<LeaveFamilyResponse> leaveFamily() {
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C11992c0(null));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C11996e0(null));
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        this.childAccountToCreate = null;
    }

    public final C7948a parseErrorFromBody(String body) {
        if (body == null) {
            return null;
        }
        try {
            return (C7948a) new Gson().fromJson(body, C7948a.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void refreshFamilyMemberDetails() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12008k0(null), 3);
    }

    public final InterfaceC4864g<FamilyMemberDetailsResponse> removeMemberFromFamily(long familyMemberDsid) {
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C12010l0(null, familyMemberDsid, this));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C12014n0(null));
    }

    public final InterfaceC4864g<FamilyMemberDetailsResponse> sendInvitation(String emailId, boolean isResend, boolean isAskToBuy, String membershipStatus, String cvvVerificationToken) {
        C19981l.m26525g(emailId, "emailId");
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C12018p0(null, emailId, cvvVerificationToken, isAskToBuy, isResend, membershipStatus, this));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C12022r0(null));
    }

    public final InterfaceC4864g<ICloudBaseResponse> sendTOS(String emailId, String tosVersion) {
        C19981l.m26525g(emailId, "emailId");
        C19981l.m26525g(tosVersion, "tosVersion");
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C12024s0(this, emailId, tosVersion, null));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C12028u0(null));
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

    public final InterfaceC4864g<FamilyMemberDetailsResponse> updateFamilyMember(ICloudFamilyMember familyMember) {
        C19981l.m26525g(familyMember, "familyMember");
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C12034x0(null, familyMember, this));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C12038z0(null));
    }

    public final InterfaceC4864g<AppleIdValidityResponse> validateAppleId(String appleId, String password) {
        C19981l.m26525g(appleId, "appleId");
        C19981l.m26525g(password, "password");
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C11956A0(this, appleId, password, null));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C11960C0(null));
    }

    public final InterfaceC4864g<VerifyCVVResponse> verifyCVV(ITunesAccountPaymentInfoResponse iTunesAccountPaymentInfo, String cvv) {
        C19981l.m26525g(iTunesAccountPaymentInfo, "iTunesAccountPaymentInfo");
        C19981l.m26525g(cvv, "cvv");
        C5496k c5496kM16670H = C12947Q0.m16670H(getICloudLoginToken(), new C11962D0(null, iTunesAccountPaymentInfo, cvv, this));
        C7858c c7858c = C4087Y.f13770a;
        return new C4902z(retryOnICloudUnauthorized(C12947Q0.m16696z(c5496kM16670H, ExecutorC7857b.f26834b)), new C11966F0(null));
    }
}
