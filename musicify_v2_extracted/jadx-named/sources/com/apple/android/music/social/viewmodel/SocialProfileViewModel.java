package com.apple.android.music.social.viewmodel;

import ai.C8541r;
import android.accounts.NetworkErrorException;
import android.os.Bundle;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10075n;
import bi.C10083v;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.RecommendedFriendsResponse;
import com.apple.android.music.model.SocialNetwork;
import com.apple.android.music.model.SocialProfileAdditionalSettings;
import com.apple.android.music.model.SocialProfileModuleTypes;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p010Aa.C0100f;
import p017Ah.InterfaceC0136b;
import p025B3.C0236h;
import p032Ba.C0278A;
import p035Bd.C0354c;
import p047C3.C0514b;
import p067D1.C0767v;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25926l;
import p116F7.C1339v;
import p118F9.C1364j;
import p135G5.C1548d;
import p149Gj.C1708A;
import p167Hh.C1976i;
import p195J3.C2454F;
import p212K.C3024k1;
import p230Kh.C3328i;
import p264Mb.C3693p;
import p270Mh.C3747a;
import p270Mh.C3758l;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p296O2.C4315j;
import p298O4.C4345B;
import p298O4.C4346C;
import p311Oh.C4518o;
import p315P0.C4569o;
import p388Sa.C5795d;
import p475Wh.C7482a;
import p487Xa.C7754c;
import p487Xa.C7768q;
import p494Xh.C7846b;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p550ab.AbstractC8472f;
import p550ab.AbstractC8473g;
import p550ab.C8469c;
import p602db.C18079e;
import p602db.C18084j;
import p602db.EnumC18085k;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p734kb.C19907u;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p926w6.C24320c;
import p929w9.InterfaceC24474a;
import p994zb.C25789q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 z2\u00020\u0001:\u0001{B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u000e\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\bJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\bJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\bJ\u0017\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b!\u0010\u0015J\u000f\u0010\"\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\"\u0010\u001bJ\u000f\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b&\u0010\u001bJ\u0013\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00120'¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b+\u0010\u0015J\u0015\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00062\b\u00103\u001a\u0004\u0018\u000100¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u000f¢\u0006\u0004\b6\u00107J\u0015\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b=\u0010>J\u0015\u0010A\u001a\u00020\u00062\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u001f\u0010F\u001a\u00020\u00062\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020\u000fH\u0002¢\u0006\u0004\bF\u0010GJ-\u0010K\u001a\u00020\u00062\u0006\u0010H\u001a\u00020#2\u0014\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020-\u0018\u00010IH\u0002¢\u0006\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001e\u0010Q\u001a\n\u0012\u0004\u0012\u00020P\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001e\u0010S\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010RR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00120T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010 \u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010WR\u0018\u0010X\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010WR\u0018\u0010Z\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010WR\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010^\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010a\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010d\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010g\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010j\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\"\u0010n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010m0l0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010VR%\u0010o\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010m0l0'8\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010)R\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020r0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010VR\u001d\u0010t\u001a\b\u0012\u0004\u0012\u00020r0'8\u0006¢\u0006\f\n\u0004\bt\u0010p\u001a\u0004\bu\u0010)R\u0014\u0010w\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010y\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010x¨\u0006|"}, m26487d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialPageViewModel;", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "metricsPageRenderEvent", "<init>", "(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "", "onStart", "()V", "onStop", "Landroid/os/Bundle;", "bundle", "init", "(Landroid/os/Bundle;)V", "reload", "", "forceReload", "(Z)V", "", "followedProfileId", "updateFollowStatus", "(Ljava/lang/String;)V", "Lcom/apple/android/music/model/SocialProfileAdditionalSettings;", "enableListeningTo", "changePrivacyStatus", "(Lcom/apple/android/music/model/SocialProfileAdditionalSettings;)V", "getProfileId", "()Ljava/lang/String;", "getProfileShareUrl", "toggleFollow", "blockProfile", "unblockProfile", "profileId", "setProfileId", "getUrl", "Lcom/apple/android/music/model/PageModule;", "getPageModule", "()Lcom/apple/android/music/model/PageModule;", "getPageTitle", "Landroidx/lifecycle/H;", "getPageTitleLiveData", "()Landroidx/lifecycle/H;", "pageTitle", "setPageTitle", "", "Lcom/apple/android/music/model/CollectionItemView;", "getLinkedEntities", "()Ljava/util/List;", "Lcom/apple/android/music/model/SocialProfileStatus;", "getProfileFollowState", "()Lcom/apple/android/music/model/SocialProfileStatus;", "profileFollowState", "setProfileFollowState", "(Lcom/apple/android/music/model/SocialProfileStatus;)V", "isSelfProfile", "()Z", "Lw6/c;", "cloudServiceEvent", "onCloudServiceUpdate", "(Lw6/c;)V", "Ldb/e;", "getProfileMetrics", "()Ldb/e;", "Ldb/k;", "userProfileRequestType", "getUserProfileRequest", "(Ldb/k;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "isSelf", "buildSectionsFromEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V", "module", "", "items", "linkItems", "(Lcom/apple/android/music/model/PageModule;Ljava/util/Map;)V", "LXa/c;", "socialHelper", "LXa/c;", "Lcom/apple/android/music/model/SocialNetwork;", "socialNetworks", "Ljava/util/List;", "linkedEntities", "Landroidx/lifecycle/MutableLiveData;", "_pageTitle", "Landroidx/lifecycle/MutableLiveData;", "Ljava/lang/String;", PersonalSocialProfile.Attribute.HANDLE, "url", "profileShareUrl", "Lcom/apple/android/music/model/SocialProfileStatus;", "profileMetrics", "Ldb/e;", "pageModule", "Lcom/apple/android/music/model/PageModule;", "LAh/b;", "cloudEventDisposable", "LAh/b;", "Lzh/l;", "backgroundWorkerThread", "Lzh/l;", "Lcom/apple/android/music/model/RecommendedFriendsResponse;", "recommendedFriendsResponse", "Lcom/apple/android/music/model/RecommendedFriendsResponse;", "LNj/r0;", "reloadJob", "LNj/r0;", "Lcom/apple/android/music/common/T0;", "Ldb/j;", "_userProfile", "userProfileLiveData", "Landroidx/lifecycle/H;", "getUserProfileLiveData", "Lab/g;", "_sectionsState", "sectionsState", "getSectionsState", "LNj/D;", "errorHandler", "LNj/D;", "userProfileErrorHandler", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SocialProfileViewModel extends SocialPageViewModel {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private final MutableLiveData<String> _pageTitle;
    private final MutableLiveData<AbstractC8473g> _sectionsState;
    private final MutableLiveData<C11590T0<C18084j>> _userProfile;
    private final AbstractC25926l backgroundWorkerThread;
    private InterfaceC0136b cloudEventDisposable;
    private final InterfaceC4046D errorHandler;
    private String handle;
    private List<? extends CollectionItemView> linkedEntities;
    private PageModule pageModule;
    private SocialProfileStatus profileFollowState;
    private String profileId;
    private C18079e profileMetrics;
    private String profileShareUrl;
    private RecommendedFriendsResponse recommendedFriendsResponse;
    private InterfaceC4124r0 reloadJob;
    private final AbstractC9138H<AbstractC8473g> sectionsState;
    private final C7754c socialHelper;
    private List<? extends SocialNetwork> socialNetworks;
    private String url;
    private final InterfaceC4046D userProfileErrorHandler;
    private final AbstractC9138H<C11590T0<C18084j>> userProfileLiveData;

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileViewModel$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
        /* JADX INFO: renamed from: a */
        public static final boolean m19171a(Companion companion, Throwable th2) {
            companion.getClass();
            Throwable cause = th2.getCause();
            return (th2 instanceof NetworkErrorException) || (cause instanceof NetworkErrorException) || (th2 instanceof ConnectException) || (cause instanceof ConnectException) || (th2 instanceof SocketTimeoutException) || (cause instanceof SocketTimeoutException) || (th2 instanceof UnknownHostException) || (cause instanceof UnknownHostException);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$blockProfile$1", m24904f = "SocialProfileViewModel.kt", m24905l = {389}, m24906m = "invokeSuspend")
    public static final class C15278b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51822a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51823b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f51824c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ SocialProfileViewModel f51825d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15278b(SocialProfileViewModel socialProfileViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f51824c = str;
            this.f51825d = socialProfileViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15278b c15278b = new C15278b(this.f51825d, this.f51824c, continuation);
            c15278b.f51823b = obj;
            return c15278b;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15278b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51822a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f51823b;
                try {
                    InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                    List listM568l = C0354c.m568l(this.f51824c);
                    this.f51823b = interfaceC4052G2;
                    this.f51822a = 1;
                    if (mediaApi.mo30563C(listM568l, this) == enumC18475a) {
                        return enumC18475a;
                    }
                    interfaceC4052G = interfaceC4052G2;
                } catch (Exception unused) {
                    interfaceC4052G = interfaceC4052G2;
                    C0514b.m950i(interfaceC4052G, new C4345B(this.f51824c, 10));
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G = (InterfaceC4052G) this.f51823b;
                try {
                    C8541r.m11034b(obj);
                } catch (Exception unused2) {
                    C0514b.m950i(interfaceC4052G, new C4345B(this.f51824c, 10));
                }
            }
            C7768q.f26510a.getClass();
            C7768q.f26516g = true;
            this.f51825d.reload(true);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$changePrivacyStatus$1", m24904f = "SocialProfileViewModel.kt", m24905l = {C13449BR.profileUserName}, m24906m = "invokeSuspend")
    public static final class C15279c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51826a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51827b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ SocialProfileAdditionalSettings f51829d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15279c(SocialProfileAdditionalSettings socialProfileAdditionalSettings, Continuation<? super C15279c> continuation) {
            super(2, continuation);
            this.f51829d = socialProfileAdditionalSettings;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15279c c15279c = SocialProfileViewModel.this.new C15279c(this.f51829d, continuation);
            c15279c.f51827b = obj;
            return c15279c;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15279c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object th2;
            InterfaceC4052G interfaceC4052G;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51826a;
            SocialProfileViewModel socialProfileViewModel = SocialProfileViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f51827b;
                try {
                    C7754c c7754c = socialProfileViewModel.socialHelper;
                    SocialProfileAdditionalSettings socialProfileAdditionalSettings = this.f51829d;
                    c7754c.getClass();
                    C3747a c3747aM10239g = C7754c.m10239g(socialProfileAdditionalSettings);
                    this.f51827b = interfaceC4052G2;
                    this.f51826a = 1;
                    Object objM486g = C0236h.m486g(c3747aM10239g, this);
                    if (objM486g == enumC18475a) {
                        return enumC18475a;
                    }
                    obj = objM486g;
                    interfaceC4052G = interfaceC4052G2;
                } catch (Throwable th3) {
                    th2 = th3;
                    interfaceC4052G = interfaceC4052G2;
                    C0514b.m950i(interfaceC4052G, new C4346C(th2, 5));
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G = (InterfaceC4052G) this.f51827b;
                try {
                    C8541r.m11034b(obj);
                } catch (Throwable th4) {
                    th2 = th4;
                    C0514b.m950i(interfaceC4052G, new C4346C(th2, 5));
                }
            }
            C19981l.m26524f(obj, "await(...)");
            if (((BaseResponse) obj).isSuccess()) {
                socialProfileViewModel.reload(true);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15280d implements InterfaceC21222a<String> {
        public C15280d() {
        }

        @Override // p803oi.InterfaceC21222a
        public final String invoke() {
            return C1364j.m2297c("Error trying to fetch Social Profile with profile Id (", SocialProfileViewModel.this.profileId, "): ");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$getUserProfileRequest$1", m24904f = "SocialProfileViewModel.kt", m24905l = {474, 477}, m24906m = "invokeSuspend")
    public static final class C15281e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51831a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EnumC18085k f51832b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ SocialProfileViewModel f51833c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15281e(EnumC18085k enumC18085k, SocialProfileViewModel socialProfileViewModel, Continuation<? super C15281e> continuation) {
            super(2, continuation);
            this.f51832b = enumC18085k;
            this.f51833c = socialProfileViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15281e(this.f51832b, this.f51833c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15281e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
        
            if (r10 == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
        
            if (r10 == r0) goto L22;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            UserProfile userProfile;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51831a;
            SocialProfileViewModel socialProfileViewModel = this.f51833c;
            EnumC18085k enumC18085k = this.f51832b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                if (C0767v.m1394e().m26791a().isLoggedIn()) {
                    long jM3864b = C2454F.m3864b();
                    if (enumC18085k == EnumC18085k.USER_PROFILE_MATCH_CHECK) {
                        userProfile = C0767v.m1394e().m26797i().userProfile(jM3864b);
                        if (userProfile == null) {
                            C0767v.m1394e();
                            this.f51831a = 1;
                            obj = C25789q.m32202a(jM3864b, this);
                        }
                        C7768q.m10244a(userProfile);
                        socialProfileViewModel._userProfile.postValue(new C11590T0(EnumC11592U0.SUCCESS, new C18084j(userProfile, enumC18085k), null));
                    } else {
                        C0767v.m1394e();
                        this.f51831a = 2;
                        obj = C25789q.m32202a(jM3864b, this);
                    }
                    return enumC18475a;
                }
                socialProfileViewModel._userProfile.postValue(new C11590T0(EnumC11592U0.FAIL, new C18084j(null, enumC18085k), null));
            } else if (i10 == 1) {
                C8541r.m11034b(obj);
                userProfile = (UserProfile) obj;
                C7768q.m10244a(userProfile);
                socialProfileViewModel._userProfile.postValue(new C11590T0(EnumC11592U0.SUCCESS, new C18084j(userProfile, enumC18085k), null));
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                userProfile = (UserProfile) obj;
                C7768q.m10244a(userProfile);
                socialProfileViewModel._userProfile.postValue(new C11590T0(EnumC11592U0.SUCCESS, new C18084j(userProfile, enumC18085k), null));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15282f<T, R> implements InterfaceC0875g {
        public C15282f() {
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final Object mo32311apply(Object obj) {
            C7846b c7846b;
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            return (mediaLibraryM15114d0 == null || (c7846b = ((C10503a) mediaLibraryM15114d0).f38382r) == null) ? C3328i.f11205a : c7846b.m32278i(SocialProfileViewModel.this.backgroundWorkerThread);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15283g<T> implements InterfaceC0873e {
        public C15283g() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            C24320c cloudServiceEvent = (C24320c) obj;
            C19981l.m26525g(cloudServiceEvent, "cloudServiceEvent");
            SocialProfileViewModel.this.onCloudServiceUpdate(cloudServiceEvent);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$reload$2", m24904f = "SocialProfileViewModel.kt", m24905l = {C13449BR.hasArtistLink, C13449BR.iconDrawable, C13449BR.imageHeight}, m24906m = "invokeSuspend")
    public static final class C15284h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51836a;

        /* JADX INFO: renamed from: b */
        public int f51837b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f51838c;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f51840e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15284h(boolean z10, Continuation<? super C15284h> continuation) {
            super(2, continuation);
            this.f51840e = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15284h c15284h = SocialProfileViewModel.this.new C15284h(this.f51840e, continuation);
            c15284h.f51838c = obj;
            return c15284h;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15284h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:43:0x00dc A[PHI: r1
          0x00dc: PHI (r1v3 ??) = (r1v14 ??), (r1v15 ??), (r1v16 ??) binds: [B:41:0x00d7, B:20:0x006f, B:22:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:45:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:47:0x0102  */
        /* JADX WARN: Code duplicated, block: B:48:0x0107  */
        /* JADX WARN: Code duplicated, block: B:51:0x010e A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:56:0x011d  */
        /* JADX WARN: Code duplicated, block: B:59:0x0123  */
        /* JADX WARN: Code duplicated, block: B:62:0x0134  */
        /* JADX WARN: Code duplicated, block: B:64:0x0139  */
        /* JADX WARN: Code duplicated, block: B:67:0x0150  */
        /* JADX WARN: Code duplicated, block: B:70:0x0156  */
        /* JADX WARN: Code duplicated, block: B:73:0x0163  */
        /* JADX WARN: Code duplicated, block: B:75:0x0166  */
        /* JADX WARN: Code duplicated, block: B:77:0x018c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:78:0x018e  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v1 */
        /* JADX WARN: Type inference failed for: r13v14 */
        /* JADX WARN: Type inference failed for: r13v2 */
        /* JADX WARN: Type inference failed for: r13v20 */
        /* JADX WARN: Type inference failed for: r13v21 */
        /* JADX WARN: Type inference failed for: r13v22 */
        /* JADX WARN: Type inference failed for: r13v23 */
        /* JADX WARN: Type inference failed for: r13v24 */
        /* JADX WARN: Type inference failed for: r13v7 */
        /* JADX WARN: Type inference failed for: r13v8, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v7 */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            ?? r10;
            String str;
            ?? r11;
            InterfaceC24474a mediaApi;
            String languageTag;
            String socialProfileId;
            int i10;
            ?? r13;
            int i11;
            ?? r14;
            UserProfile userProfile;
            ?? r12;
            MediaEntity mediaEntity;
            ?? r15;
            MediaApiResponse mediaApiResponse;
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            ?? r16 = this.f51837b;
            SocialProfileViewModel socialProfileViewModel = SocialProfileViewModel.this;
            try {
                if (r16 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f51838c;
                    C19981l.m26525g(interfaceC4052G, "<this>");
                    if (!(socialProfileViewModel._sectionsState.getValue() instanceof AbstractC8473g.c)) {
                        socialProfileViewModel._sectionsState.postValue(AbstractC8473g.b.f29373a);
                    }
                    socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.LOADING, null, null));
                    r11 = interfaceC4052G;
                    if (socialProfileViewModel.profileId == null) {
                        r11 = interfaceC4052G;
                        if (socialProfileViewModel.handle != null) {
                            C0767v.m1394e();
                            String str2 = socialProfileViewModel.handle;
                            this.f51838c = interfaceC4052G;
                            this.f51837b = 1;
                            obj = C3693p.m5706c(str2, true, this);
                            r16 = interfaceC4052G;
                            if (obj == enumC18475a) {
                            }
                        } else {
                            mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                            languageTag = Locale.getDefault().toLanguageTag();
                            if (C0001b.m7g()) {
                                userProfile = C0767v.m1394e().m26797i().userProfile(C2454F.m3864b());
                                if (userProfile != null) {
                                    socialProfileId = userProfile.getSocialProfileId();
                                } else {
                                    socialProfileId = null;
                                }
                            } else {
                                socialProfileId = null;
                            }
                            if (socialProfileViewModel.profileId != null || (socialProfileId != null && C19981l.m26521c(socialProfileViewModel.profileId, socialProfileId))) {
                                i10 = 1;
                            } else {
                                i10 = 0;
                            }
                            C19981l.m26525g(r11, "<this>");
                            if (i10 != 0) {
                                C7768q c7768q = C7768q.f26510a;
                                this.f51838c = r11;
                                this.f51836a = i10;
                                this.f51837b = 2;
                                obj = c7768q.m10246b(this.f51840e, this);
                                if (obj != enumC18475a) {
                                    r14 = r11;
                                    i11 = i10;
                                    mediaEntity = (MediaEntity) obj;
                                    r15 = r14;
                                    if (mediaEntity == null) {
                                        socialProfileViewModel.buildSectionsFromEntity(mediaEntity, i11 != 0);
                                        socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, null, null));
                                        return Unit.f64582a;
                                    }
                                    C0514b.m950i(r15, new C5795d(5));
                                    socialProfileViewModel._sectionsState.postValue(new AbstractC8473g.a());
                                    socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, null));
                                    return Unit.f64582a;
                                }
                            } else {
                                String str3 = socialProfileViewModel.profileId;
                                C19981l.m26522d(str3);
                                C19981l.m26522d(languageTag);
                                this.f51838c = r11;
                                this.f51836a = i10;
                                this.f51837b = 3;
                                obj = mediaApi.mo30637u(str3, languageTag, this);
                                if (obj != enumC18475a) {
                                    r13 = r11;
                                    i11 = i10;
                                    mediaApiResponse = (MediaApiResponse) obj;
                                    if (mediaApiResponse != null) {
                                        mediaEntity = null;
                                        r15 = r13;
                                    } else {
                                        mediaEntity = null;
                                        r15 = r13;
                                    }
                                    if (mediaEntity == null) {
                                        socialProfileViewModel.buildSectionsFromEntity(mediaEntity, i11 != 0);
                                        socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, null, null));
                                        return Unit.f64582a;
                                    }
                                    C0514b.m950i(r15, new C5795d(5));
                                    socialProfileViewModel._sectionsState.postValue(new AbstractC8473g.a());
                                    socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, null));
                                    return Unit.f64582a;
                                }
                            }
                        }
                    } else {
                        mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                        languageTag = Locale.getDefault().toLanguageTag();
                        if (C0001b.m7g()) {
                            userProfile = C0767v.m1394e().m26797i().userProfile(C2454F.m3864b());
                            if (userProfile != null) {
                                socialProfileId = userProfile.getSocialProfileId();
                            } else {
                                socialProfileId = null;
                            }
                        } else {
                            socialProfileId = null;
                        }
                        if (socialProfileViewModel.profileId != null) {
                            i10 = 1;
                        } else {
                            i10 = 1;
                        }
                        C19981l.m26525g(r11, "<this>");
                        if (i10 != 0) {
                            C7768q c7768q2 = C7768q.f26510a;
                            this.f51838c = r11;
                            this.f51836a = i10;
                            this.f51837b = 2;
                            obj = c7768q2.m10246b(this.f51840e, this);
                            if (obj != enumC18475a) {
                                r14 = r11;
                                i11 = i10;
                                mediaEntity = (MediaEntity) obj;
                                r15 = r14;
                                if (mediaEntity == null) {
                                    socialProfileViewModel.buildSectionsFromEntity(mediaEntity, i11 != 0);
                                    socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, null, null));
                                    return Unit.f64582a;
                                }
                                C0514b.m950i(r15, new C5795d(5));
                                socialProfileViewModel._sectionsState.postValue(new AbstractC8473g.a());
                                socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, null));
                                return Unit.f64582a;
                            }
                        } else {
                            String str4 = socialProfileViewModel.profileId;
                            C19981l.m26522d(str4);
                            C19981l.m26522d(languageTag);
                            this.f51838c = r11;
                            this.f51836a = i10;
                            this.f51837b = 3;
                            obj = mediaApi.mo30637u(str4, languageTag, this);
                            if (obj != enumC18475a) {
                                r13 = r11;
                                i11 = i10;
                                mediaApiResponse = (MediaApiResponse) obj;
                                if (mediaApiResponse != null) {
                                    mediaEntity = null;
                                    r15 = r13;
                                } else {
                                    mediaEntity = null;
                                    r15 = r13;
                                }
                                if (mediaEntity == null) {
                                    socialProfileViewModel.buildSectionsFromEntity(mediaEntity, i11 != 0);
                                    socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, null, null));
                                    return Unit.f64582a;
                                }
                                C0514b.m950i(r15, new C5795d(5));
                                socialProfileViewModel._sectionsState.postValue(new AbstractC8473g.a());
                                socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, null));
                                return Unit.f64582a;
                            }
                        }
                    }
                    return enumC18475a;
                }
                if (r16 != 1) {
                    if (r16 == 2) {
                        i11 = this.f51836a;
                        InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f51838c;
                        C8541r.m11034b(obj);
                        r14 = interfaceC4052G2;
                        mediaEntity = (MediaEntity) obj;
                        r15 = r14;
                        if (mediaEntity == null) {
                            socialProfileViewModel.buildSectionsFromEntity(mediaEntity, i11 != 0);
                            socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, null, null));
                            return Unit.f64582a;
                        }
                        C0514b.m950i(r15, new C5795d(5));
                        socialProfileViewModel._sectionsState.postValue(new AbstractC8473g.a());
                        socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, null));
                        return Unit.f64582a;
                    }
                    if (r16 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i11 = this.f51836a;
                    InterfaceC4052G interfaceC4052G3 = (InterfaceC4052G) this.f51838c;
                    C8541r.m11034b(obj);
                    r13 = interfaceC4052G3;
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (mediaApiResponse != null || (data = mediaApiResponse.getData()) == null) {
                        mediaEntity = null;
                        r15 = r13;
                    } else {
                        mediaEntity = (MediaEntity) C10075n.m14359S(data);
                        r15 = r13;
                    }
                    if (mediaEntity == null) {
                        socialProfileViewModel.buildSectionsFromEntity(mediaEntity, i11 != 0);
                        socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, null, null));
                        return Unit.f64582a;
                    }
                    C0514b.m950i(r15, new C5795d(5));
                    socialProfileViewModel._sectionsState.postValue(new AbstractC8473g.a());
                    socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, null));
                    return Unit.f64582a;
                }
                InterfaceC4052G interfaceC4052G4 = (InterfaceC4052G) this.f51838c;
                C8541r.m11034b(obj);
                r16 = interfaceC4052G4;
                Map<String, Object> relationship = ((SocialProfileResponse) obj).getRelationship();
                Object obj2 = relationship != null ? relationship.get("socialProfileId") : null;
                r10 = r16;
                if (obj2 instanceof String) {
                    str = (String) obj2;
                    r12 = r16;
                } else {
                    str = null;
                    r12 = r10;
                }
            } catch (Exception e10) {
                if (e10 instanceof CancellationException) {
                    throw e10;
                }
                C0514b.m950i(r16, new C1339v(socialProfileViewModel, 4));
                r10 = r16;
            }
            if (str == null) {
                C0514b.m950i(r12, new C3024k1(socialProfileViewModel, 7));
                socialProfileViewModel._sectionsState.postValue(new AbstractC8473g.a());
                socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, null));
                return Unit.f64582a;
            }
            socialProfileViewModel.profileId = str;
            r11 = r12;
            mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
            languageTag = Locale.getDefault().toLanguageTag();
            if (C0001b.m7g()) {
                userProfile = C0767v.m1394e().m26797i().userProfile(C2454F.m3864b());
                if (userProfile != null) {
                    socialProfileId = userProfile.getSocialProfileId();
                } else {
                    socialProfileId = null;
                }
            } else {
                socialProfileId = null;
            }
            if (socialProfileViewModel.profileId != null) {
                i10 = 1;
            } else {
                i10 = 1;
            }
            C19981l.m26525g(r11, "<this>");
            if (i10 != 0) {
                C7768q c7768q3 = C7768q.f26510a;
                this.f51838c = r11;
                this.f51836a = i10;
                this.f51837b = 2;
                obj = c7768q3.m10246b(this.f51840e, this);
                if (obj != enumC18475a) {
                    r14 = r11;
                    i11 = i10;
                    mediaEntity = (MediaEntity) obj;
                    r15 = r14;
                    if (mediaEntity == null) {
                        socialProfileViewModel.buildSectionsFromEntity(mediaEntity, i11 != 0);
                        socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, null, null));
                        return Unit.f64582a;
                    }
                    C0514b.m950i(r15, new C5795d(5));
                    socialProfileViewModel._sectionsState.postValue(new AbstractC8473g.a());
                    socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, null));
                    return Unit.f64582a;
                }
            } else {
                String str5 = socialProfileViewModel.profileId;
                C19981l.m26522d(str5);
                C19981l.m26522d(languageTag);
                this.f51838c = r11;
                this.f51836a = i10;
                this.f51837b = 3;
                obj = mediaApi.mo30637u(str5, languageTag, this);
                if (obj != enumC18475a) {
                    r13 = r11;
                    i11 = i10;
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (mediaApiResponse != null) {
                        mediaEntity = null;
                        r15 = r13;
                    } else {
                        mediaEntity = null;
                        r15 = r13;
                    }
                    if (mediaEntity == null) {
                        socialProfileViewModel.buildSectionsFromEntity(mediaEntity, i11 != 0);
                        socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, null, null));
                        return Unit.f64582a;
                    }
                    C0514b.m950i(r15, new C5795d(5));
                    socialProfileViewModel._sectionsState.postValue(new AbstractC8473g.a());
                    socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, null));
                    return Unit.f64582a;
                }
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15285i extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SocialProfileViewModel f51841a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15285i(SocialProfileViewModel socialProfileViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51841a = socialProfileViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            SocialProfileViewModel socialProfileViewModel = this.f51841a;
            C0514b.m950i(socialProfileViewModel, socialProfileViewModel.new C15280d());
            socialProfileViewModel.getPageResponse().postValue(new C11590T0<>(Companion.m19171a(SocialProfileViewModel.INSTANCE, th2) ? EnumC11592U0.NETWORK_FAIL : EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15286j extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SocialProfileViewModel f51842a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15286j(SocialProfileViewModel socialProfileViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51842a = socialProfileViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            SocialProfileViewModel socialProfileViewModel = this.f51842a;
            C0514b.m950i(socialProfileViewModel, socialProfileViewModel.new C15290n());
            socialProfileViewModel._userProfile.postValue(new C11590T0(Companion.m19171a(SocialProfileViewModel.INSTANCE, th2) ? EnumC11592U0.NETWORK_FAIL : EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$toggleFollow$1", m24904f = "SocialProfileViewModel.kt", m24905l = {C13449BR.screenshots, C13449BR.searchHint, C13449BR.secondaryLabelColor}, m24906m = "invokeSuspend")
    public static final class C15287k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51843a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51844b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ SocialProfileStatus f51845c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f51846d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SocialProfileViewModel f51847e;

        /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileViewModel$k$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f51848a;

            static {
                int[] iArr = new int[SocialProfileStatus.values().length];
                try {
                    iArr[SocialProfileStatus.PROFILE_NOT_FOLLOWING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SocialProfileStatus.PROFILE_NONE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SocialProfileStatus.PROFILE_FOLLOWING.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f51848a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15287k(SocialProfileStatus socialProfileStatus, String str, SocialProfileViewModel socialProfileViewModel, Continuation<? super C15287k> continuation) {
            super(2, continuation);
            this.f51845c = socialProfileStatus;
            this.f51846d = str;
            this.f51847e = socialProfileViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15287k c15287k = new C15287k(this.f51845c, this.f51846d, this.f51847e, continuation);
            c15287k.f51844b = obj;
            return c15287k;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15287k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            final MediaApiResponse mediaApiResponse;
            Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51843a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f51844b;
                    try {
                        InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                        int i11 = a.f51848a[this.f51845c.ordinal()];
                        if (i11 == 1 || i11 == 2) {
                            List listM568l = C0354c.m568l(this.f51846d);
                            this.f51844b = interfaceC4052G2;
                            this.f51843a = 1;
                            Object objMo30603c0 = mediaApi.mo30603c0(listM568l, this);
                            if (objMo30603c0 != obj2) {
                                interfaceC4052G = interfaceC4052G2;
                                obj = objMo30603c0;
                                mediaApiResponse = (MediaApiResponse) obj;
                            }
                        } else if (i11 == 3) {
                            String str = this.f51846d;
                            this.f51844b = interfaceC4052G2;
                            this.f51843a = 2;
                            Object objMo30629p0 = mediaApi.mo30629p0(str, this);
                            if (objMo30629p0 != obj2) {
                                interfaceC4052G = interfaceC4052G2;
                                obj = objMo30629p0;
                                mediaApiResponse = (MediaApiResponse) obj;
                            }
                        } else {
                            if (i11 != 4) {
                                return Unit.f64582a;
                            }
                            List listM568l2 = C0354c.m568l(this.f51846d);
                            this.f51844b = interfaceC4052G2;
                            this.f51843a = 3;
                            Object objMo30599a0 = mediaApi.mo30599a0(listM568l2, this);
                            if (objMo30599a0 != obj2) {
                                interfaceC4052G = interfaceC4052G2;
                                obj = objMo30599a0;
                                mediaApiResponse = (MediaApiResponse) obj;
                            }
                        }
                        return obj2;
                    } catch (Exception unused) {
                        obj2 = interfaceC4052G2;
                        C0514b.m950i(obj2, new C0100f(this.f51846d, 11));
                    }
                } else if (i10 == 1) {
                    interfaceC4052G = (InterfaceC4052G) this.f51844b;
                    C8541r.m11034b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                } else if (i10 == 2) {
                    interfaceC4052G = (InterfaceC4052G) this.f51844b;
                    C8541r.m11034b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC4052G = (InterfaceC4052G) this.f51844b;
                    C8541r.m11034b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                }
                if (C4315j.m6554i(mediaApiResponse)) {
                    C7768q.f26510a.getClass();
                    C7768q.f26516g = true;
                    this.f51847e.reload(true);
                    return Unit.f64582a;
                }
                final String str2 = this.f51846d;
                final SocialProfileStatus socialProfileStatus = this.f51845c;
                C0514b.m950i(interfaceC4052G, new InterfaceC21222a() { // from class: db.i
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        MediaApiResponse mediaApiResponse2 = mediaApiResponse;
                        return "toggleFollow rejected for profileId=" + str2 + " state=" + socialProfileStatus + " httpStatusCode=" + (mediaApiResponse2 != null ? mediaApiResponse2.getHttpStatusCode() : null);
                    }
                });
                return Unit.f64582a;
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$unblockProfile$1", m24904f = "SocialProfileViewModel.kt", m24905l = {402}, m24906m = "invokeSuspend")
    public static final class C15288l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51849a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51850b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f51851c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ SocialProfileViewModel f51852d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15288l(SocialProfileViewModel socialProfileViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f51851c = str;
            this.f51852d = socialProfileViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15288l c15288l = new C15288l(this.f51852d, this.f51851c, continuation);
            c15288l.f51850b = obj;
            return c15288l;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15288l) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51849a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f51850b;
                try {
                    InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                    List listM568l = C0354c.m568l(this.f51851c);
                    this.f51850b = interfaceC4052G2;
                    this.f51849a = 1;
                    if (mediaApi.mo30586O(listM568l, this) == enumC18475a) {
                        return enumC18475a;
                    }
                    interfaceC4052G = interfaceC4052G2;
                } catch (Exception unused) {
                    interfaceC4052G = interfaceC4052G2;
                    C0514b.m950i(interfaceC4052G, new C0278A(this.f51851c, 8));
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G = (InterfaceC4052G) this.f51850b;
                try {
                    C8541r.m11034b(obj);
                } catch (Exception unused2) {
                    C0514b.m950i(interfaceC4052G, new C0278A(this.f51851c, 8));
                }
            }
            C7768q.f26510a.getClass();
            C7768q.f26516g = true;
            this.f51852d.reload(true);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileViewModel$m */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$updateFollowStatus$1", m24904f = "SocialProfileViewModel.kt", m24905l = {329}, m24906m = "invokeSuspend")
    public static final class C15289m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51853a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51854b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f51856d;

        /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileViewModel$m$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T, R> implements InterfaceC0875g {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ SocialProfileViewModel f51857a;

            public a(SocialProfileViewModel socialProfileViewModel) {
                this.f51857a = socialProfileViewModel;
            }

            @Override // p083Dh.InterfaceC0875g
            /* JADX INFO: renamed from: apply */
            public final Object mo32311apply(Object obj) {
                RecommendedFriendsResponse response = (RecommendedFriendsResponse) obj;
                C19981l.m26525g(response, "response");
                C7754c.m10233a(response.getRootPageModule(), this.f51857a.socialNetworks);
                return response;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15289m(String str, Continuation<? super C15289m> continuation) {
            super(2, continuation);
            this.f51856d = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15289m c15289m = SocialProfileViewModel.this.new C15289m(this.f51856d, continuation);
            c15289m.f51854b = obj;
            return c15289m;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15289m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object th2;
            InterfaceC4052G interfaceC4052G;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51853a;
            SocialProfileViewModel socialProfileViewModel = SocialProfileViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f51854b;
                try {
                    C7754c c7754c = socialProfileViewModel.socialHelper;
                    String str = this.f51856d;
                    c7754c.getClass();
                    C3758l c3758lM32293h = new C3747a(new C19907u(str)).m32293h(new a(socialProfileViewModel));
                    this.f51854b = interfaceC4052G2;
                    this.f51853a = 1;
                    Object objM486g = C0236h.m486g(c3758lM32293h, this);
                    if (objM486g == enumC18475a) {
                        return enumC18475a;
                    }
                    obj = objM486g;
                    interfaceC4052G = interfaceC4052G2;
                } catch (Throwable th3) {
                    th2 = th3;
                    interfaceC4052G = interfaceC4052G2;
                    C0514b.m950i(interfaceC4052G, new C1548d(th2, 6));
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G = (InterfaceC4052G) this.f51854b;
                try {
                    C8541r.m11034b(obj);
                } catch (Throwable th4) {
                    th2 = th4;
                    C0514b.m950i(interfaceC4052G, new C1548d(th2, 6));
                }
            }
            C19981l.m26524f(obj, "await(...)");
            RecommendedFriendsResponse recommendedFriendsResponse = (RecommendedFriendsResponse) obj;
            if (recommendedFriendsResponse.getRootPageModule().getItemCount() != 0) {
                socialProfileViewModel.recommendedFriendsResponse = recommendedFriendsResponse;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileViewModel$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15290n implements InterfaceC21222a<String> {
        public C15290n() {
        }

        @Override // p803oi.InterfaceC21222a
        public final String invoke() {
            return C1364j.m2297c("Error trying to fetch User Profile with profile Id (", SocialProfileViewModel.this.profileId, "): ");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialProfileViewModel(PageRenderEvent metricsPageRenderEvent) {
        super(metricsPageRenderEvent);
        C19981l.m26525g(metricsPageRenderEvent, "metricsPageRenderEvent");
        this.socialHelper = new C7754c();
        this._pageTitle = new MutableLiveData<>();
        C4518o c4518o = C7482a.f25397a;
        C19981l.m26524f(c4518o, "single(...)");
        this.backgroundWorkerThread = c4518o;
        MutableLiveData<C11590T0<C18084j>> mutableLiveData = new MutableLiveData<>();
        this._userProfile = mutableLiveData;
        this.userProfileLiveData = mutableLiveData;
        MutableLiveData<AbstractC8473g> mutableLiveData2 = new MutableLiveData<>();
        this._sectionsState = mutableLiveData2;
        this.sectionsState = mutableLiveData2;
        this.errorHandler = new C15285i(this);
        this.userProfileErrorHandler = new C15286j(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void buildSectionsFromEntity(MediaEntity entity, boolean isSelf) {
        String followState;
        SocialProfileStatus socialProfileStatusFromString;
        boolean z10;
        Relationship relationship;
        MediaEntity[] entities;
        Relationship relationship2;
        MediaEntity[] entities2;
        Relationship relationship3;
        MediaEntity[] entities3;
        Relationship relationship4;
        MediaEntity[] entities4;
        Integer pendingFollowersCount;
        Integer pendingFollowersCount2;
        Attributes attributes = entity.getAttributes();
        this.profileShareUrl = attributes != null ? attributes.getUrl() : null;
        if (isSelf) {
            socialProfileStatusFromString = SocialProfileStatus.PROFILE_SELF;
        } else {
            if (attributes == null || (followState = attributes.getFollowState()) == null) {
                followState = "";
            }
            try {
                socialProfileStatusFromString = SocialProfileStatus.fromString(followState);
            } catch (Exception unused) {
                socialProfileStatusFromString = SocialProfileStatus.PROFILE_NOT_FOLLOWING;
            }
        }
        SocialProfileStatus socialProfileStatus = socialProfileStatusFromString;
        ArrayList arrayList = new ArrayList();
        String id2 = entity.getId();
        if (id2 == null) {
            id2 = "";
        }
        String title = entity.getTitle();
        if (title == null) {
            title = "";
        }
        String handle = attributes != null ? attributes.getHandle() : null;
        String imageUrl = entity.getImageUrl();
        C19981l.m26522d(socialProfileStatus);
        arrayList.add(new AbstractC8472f.c(new C8469c(id2, title, handle, imageUrl, socialProfileStatus, (attributes == null || (pendingFollowersCount2 = attributes.getPendingFollowersCount()) == null) ? 0 : pendingFollowersCount2.intValue(), attributes != null ? C19981l.m26521c(attributes.getIsPrivate(), Boolean.TRUE) : false)));
        int iIntValue = (attributes == null || (pendingFollowersCount = attributes.getPendingFollowersCount()) == null) ? 0 : pendingFollowersCount.intValue();
        if (iIntValue > 0) {
            arrayList.add(new AbstractC8472f.d(iIntValue));
        }
        Map<String, Relationship> relationships = entity.getRelationships();
        if (relationships != null && (relationship4 = relationships.get("listening-to")) != null && (entities4 = relationship4.getEntities()) != null) {
            if (entities4.length == 0) {
                entities4 = null;
            }
            if (entities4 != null) {
                String string = getResources().getString(R.string.social_profile_listening_to);
                C19981l.m26524f(string, "getString(...)");
                arrayList.add(new AbstractC8472f.a(string, SocialProfileModuleTypes.USER_ENGAGEMENT, C10075n.m14379m0(entities4)));
            }
        }
        Map<String, Relationship> relationships2 = entity.getRelationships();
        if (relationships2 != null && (relationship3 = relationships2.get("shared-playlists")) != null && (entities3 = relationship3.getEntities()) != null) {
            if (entities3.length == 0) {
                entities3 = null;
            }
            if (entities3 != null) {
                String string2 = getResources().getString(R.string.social_profile_shared_playlists);
                C19981l.m26524f(string2, "getString(...)");
                arrayList.add(new AbstractC8472f.a(string2, SocialProfileModuleTypes.USER_PLAYLISTS, C10075n.m14379m0(entities3)));
            }
        }
        Map<String, Relationship> relationships3 = entity.getRelationships();
        if (relationships3 != null && (relationship2 = relationships3.get("followers")) != null && (entities2 = relationship2.getEntities()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (MediaEntity mediaEntity : entities2) {
                if (C4569o.m6871l(mediaEntity)) {
                    arrayList2.add(mediaEntity);
                }
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            if (arrayList2 != null) {
                String string3 = getResources().getString(R.string.social_profile_followers_heading);
                C19981l.m26524f(string3, "getString(...)");
                arrayList.add(new AbstractC8472f.e(string3, SocialProfileModuleTypes.USER_FOLLOWERS, C10083v.m14426M0(arrayList2)));
            }
        }
        Map<String, Relationship> relationships4 = entity.getRelationships();
        if (relationships4 != null && (relationship = relationships4.get("followees")) != null && (entities = relationship.getEntities()) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (MediaEntity mediaEntity2 : entities) {
                if (C4569o.m6871l(mediaEntity2)) {
                    arrayList3.add(mediaEntity2);
                }
            }
            ArrayList arrayList4 = arrayList3.isEmpty() ? null : arrayList3;
            if (arrayList4 != null) {
                String string4 = getResources().getString(R.string.social_profile_following_heading);
                C19981l.m26524f(string4, "getString(...)");
                arrayList.add(new AbstractC8472f.e(string4, SocialProfileModuleTypes.USER_FOLLOWEES, C10083v.m14426M0(arrayList4)));
            }
        }
        if (socialProfileStatus == SocialProfileStatus.PROFILE_SELF) {
            arrayList.add(AbstractC8472f.b.f29365a);
        }
        if (arrayList.isEmpty()) {
            z10 = false;
        } else {
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    AbstractC8472f abstractC8472f = (AbstractC8472f) it.next();
                    if ((abstractC8472f instanceof AbstractC8472f.a) || (abstractC8472f instanceof AbstractC8472f.e)) {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
            }
        }
        if ((attributes != null ? C19981l.m26521c(attributes.getIsPrivate(), Boolean.TRUE) : false) && socialProfileStatus != SocialProfileStatus.PROFILE_SELF && !z10) {
            arrayList.add(AbstractC8472f.f.f29372a);
        }
        this.profileFollowState = socialProfileStatus;
        this.profileMetrics = new C18079e(socialProfileStatus, attributes != null ? C19981l.m26521c(attributes.getIsVerified(), Boolean.TRUE) : false, attributes != null ? C19981l.m26521c(attributes.getIsPrivate(), Boolean.TRUE) : false);
        this._sectionsState.postValue(new AbstractC8473g.c(arrayList));
    }

    private final void linkItems(PageModule module, Map<String, ? extends CollectionItemView> items) {
        List<String> contentIds = module.getContentIds();
        ArrayList arrayList = new ArrayList(contentIds.size());
        Iterator<T> it = contentIds.iterator();
        while (it.hasNext()) {
            CollectionItemView collectionItemView = items != null ? items.get((String) it.next()) : null;
            if (collectionItemView != null) {
                arrayList.add(collectionItemView);
            }
        }
        module.setContentItems(arrayList);
        List<PageModule> children = module.getChildren();
        C19981l.m26524f(children, "getChildren(...)");
        for (PageModule pageModule : children) {
            C19981l.m26522d(pageModule);
            linkItems(pageModule, items);
        }
    }

    public static /* synthetic */ void reload$default(SocialProfileViewModel socialProfileViewModel, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        socialProfileViewModel.reload(z10);
    }

    private static final String reload$lambda$4(boolean z10, SocialProfileViewModel socialProfileViewModel) {
        return "reload() called: forceReload=" + z10 + " profileId=" + socialProfileViewModel.profileId + " handle=" + socialProfileViewModel.handle + " profileFollowState=" + socialProfileViewModel.profileFollowState;
    }

    public final void blockProfile() {
        String str = this.profileId;
        if (str == null) {
            return;
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C15278b(this, str, null), 2);
    }

    public final void changePrivacyStatus(SocialProfileAdditionalSettings enableListeningTo) {
        C19981l.m26525g(enableListeningTo, "enableListeningTo");
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C15279c(enableListeningTo, null), 2);
    }

    public final List<CollectionItemView> getLinkedEntities() {
        return this.linkedEntities;
    }

    public final PageModule getPageModule() {
        return this.pageModule;
    }

    public final String getPageTitle() {
        return this._pageTitle.getValue();
    }

    public final AbstractC9138H<String> getPageTitleLiveData() {
        return this._pageTitle;
    }

    public final SocialProfileStatus getProfileFollowState() {
        return this.profileFollowState;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final C18079e getProfileMetrics() {
        return this.profileMetrics;
    }

    public final String getProfileShareUrl() {
        return this.profileShareUrl;
    }

    public final AbstractC9138H<AbstractC8473g> getSectionsState() {
        return this.sectionsState;
    }

    public final String getUrl() {
        return this.url;
    }

    public final AbstractC9138H<C11590T0<C18084j>> getUserProfileLiveData() {
        return this.userProfileLiveData;
    }

    public final void getUserProfileRequest(EnumC18085k userProfileRequestType) {
        C19981l.m26525g(userProfileRequestType, "userProfileRequestType");
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.userProfileErrorHandler), null, new C15281e(userProfileRequestType, this, null), 2);
    }

    public final void init(Bundle bundle) {
        C19981l.m26525g(bundle, "bundle");
        String string = bundle.getString("username");
        if (string == null || C1708A.m2860Q(string)) {
            string = null;
        }
        this.handle = string;
        String string2 = bundle.getString("key_profile_id");
        if (string2 != null) {
            this.profileId = string2;
        } else {
            String string3 = bundle.getString("url");
            if (string3 != null) {
                this.url = string3;
            }
        }
        setPageTitle(bundle.getString("titleOfPage"));
    }

    public final boolean isSelfProfile() {
        return this.profileFollowState == SocialProfileStatus.PROFILE_SELF;
    }

    public final void onCloudServiceUpdate(C24320c cloudServiceEvent) {
        C19981l.m26525g(cloudServiceEvent, "cloudServiceEvent");
        if (cloudServiceEvent.f82168a == C24320c.a.REVISION_NUMBER_UPDATE && isSelfProfile()) {
            reload(true);
        }
    }

    public final void onStart() {
        InterfaceC0136b interfaceC0136b = this.cloudEventDisposable;
        if (interfaceC0136b == null || interfaceC0136b.mo318e()) {
            C1976i c1976iM32279j = C10503a.f38360F.m32277g(new C15282f(), Log.LOG_LEVEL_OFF).m32279j(new C15283g(), new C11497D0().m15767a());
            this.cloudEventDisposable = c1976iM32279j;
            getCompositeDisposable().mo316c(c1976iM32279j);
        }
    }

    public final void onStop() {
        InterfaceC0136b interfaceC0136b = this.cloudEventDisposable;
        if (interfaceC0136b != null) {
            interfaceC0136b.dispose();
        }
        this.cloudEventDisposable = null;
        getCompositeDisposable().m317d();
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel
    public void reload() {
        reload(false);
    }

    public final void setPageTitle(String pageTitle) {
        MutableLiveData<String> mutableLiveData = this._pageTitle;
        if (pageTitle == null) {
            pageTitle = "";
        }
        mutableLiveData.setValue(pageTitle);
    }

    public final void setProfileFollowState(SocialProfileStatus profileFollowState) {
        this.profileFollowState = profileFollowState;
    }

    public final void setProfileId(String profileId) {
        this.profileId = profileId;
    }

    public final void toggleFollow() {
        SocialProfileStatus socialProfileStatus;
        String str = this.profileId;
        if (str == null || (socialProfileStatus = this.profileFollowState) == null) {
            return;
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C15287k(socialProfileStatus, str, this, null), 2);
    }

    public final void unblockProfile() {
        String str = this.profileId;
        if (str == null) {
            return;
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C15288l(this, str, null), 2);
    }

    public final void updateFollowStatus(String followedProfileId) {
        C19981l.m26525g(followedProfileId, "followedProfileId");
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C15289m(followedProfileId, null), 2);
    }

    public final void reload(boolean forceReload) {
        InterfaceC4124r0 interfaceC4124r0;
        InterfaceC4124r0 interfaceC4124r1 = this.reloadJob;
        if (interfaceC4124r1 != null && interfaceC4124r1.isActive() && (interfaceC4124r0 = this.reloadJob) != null) {
            interfaceC4124r0.mo6132a(null);
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        this.reloadJob = C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.errorHandler), null, new C15284h(forceReload, null), 2);
    }
}
