package com.apple.android.music.social.viewmodel;

import Ba.A;
import C3.C0984b;
import D1.v;
import J3.F;
import K.k1;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.Y;
import O4.B;
import O4.C;
import Oh.o;
import Sa.C2130d;
import Xa.q;
import android.accounts.NetworkErrorException;
import android.os.Bundle;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.common.D0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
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
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.Log;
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
import p020ai.r;
import p224kb.u;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 z2\u00020\u0001:\u0001{B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u000e\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\bJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\bJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\bJ\u0017\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b!\u0010\u0015J\u000f\u0010\"\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\"\u0010\u001bJ\u000f\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b&\u0010\u001bJ\u0013\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00120'¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b+\u0010\u0015J\u0015\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00062\b\u00103\u001a\u0004\u0018\u000100¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u000f¢\u0006\u0004\b6\u00107J\u0015\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b=\u0010>J\u0015\u0010A\u001a\u00020\u00062\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u001f\u0010F\u001a\u00020\u00062\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020\u000fH\u0002¢\u0006\u0004\bF\u0010GJ-\u0010K\u001a\u00020\u00062\u0006\u0010H\u001a\u00020#2\u0014\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020-\u0018\u00010IH\u0002¢\u0006\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001e\u0010Q\u001a\n\u0012\u0004\u0012\u00020P\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001e\u0010S\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010RR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00120T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010 \u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010WR\u0018\u0010X\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010WR\u0018\u0010Z\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010WR\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010^\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010a\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010d\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010g\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010j\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\"\u0010n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010m0l0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010VR%\u0010o\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010m0l0'8\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010)R\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020r0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010VR\u001d\u0010t\u001a\b\u0012\u0004\u0012\u00020r0'8\u0006¢\u0006\f\n\u0004\bt\u0010p\u001a\u0004\bu\u0010)R\u0014\u0010w\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010y\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010x¨\u0006|"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialPageViewModel;", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "metricsPageRenderEvent", "<init>", "(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "", "onStart", "()V", "onStop", "Landroid/os/Bundle;", "bundle", "init", "(Landroid/os/Bundle;)V", "reload", "", "forceReload", "(Z)V", "", "followedProfileId", "updateFollowStatus", "(Ljava/lang/String;)V", "Lcom/apple/android/music/model/SocialProfileAdditionalSettings;", "enableListeningTo", "changePrivacyStatus", "(Lcom/apple/android/music/model/SocialProfileAdditionalSettings;)V", "getProfileId", "()Ljava/lang/String;", "getProfileShareUrl", "toggleFollow", "blockProfile", "unblockProfile", "profileId", "setProfileId", "getUrl", "Lcom/apple/android/music/model/PageModule;", "getPageModule", "()Lcom/apple/android/music/model/PageModule;", "getPageTitle", "Landroidx/lifecycle/H;", "getPageTitleLiveData", "()Landroidx/lifecycle/H;", "pageTitle", "setPageTitle", "", "Lcom/apple/android/music/model/CollectionItemView;", "getLinkedEntities", "()Ljava/util/List;", "Lcom/apple/android/music/model/SocialProfileStatus;", "getProfileFollowState", "()Lcom/apple/android/music/model/SocialProfileStatus;", "profileFollowState", "setProfileFollowState", "(Lcom/apple/android/music/model/SocialProfileStatus;)V", "isSelfProfile", "()Z", "Lw6/c;", "cloudServiceEvent", "onCloudServiceUpdate", "(Lw6/c;)V", "Ldb/e;", "getProfileMetrics", "()Ldb/e;", "Ldb/k;", "userProfileRequestType", "getUserProfileRequest", "(Ldb/k;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "isSelf", "buildSectionsFromEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V", "module", "", "items", "linkItems", "(Lcom/apple/android/music/model/PageModule;Ljava/util/Map;)V", "LXa/c;", "socialHelper", "LXa/c;", "Lcom/apple/android/music/model/SocialNetwork;", "socialNetworks", "Ljava/util/List;", "linkedEntities", "Landroidx/lifecycle/MutableLiveData;", "_pageTitle", "Landroidx/lifecycle/MutableLiveData;", "Ljava/lang/String;", PersonalSocialProfile.Attribute.HANDLE, "url", "profileShareUrl", "Lcom/apple/android/music/model/SocialProfileStatus;", "profileMetrics", "Ldb/e;", "pageModule", "Lcom/apple/android/music/model/PageModule;", "LAh/b;", "cloudEventDisposable", "LAh/b;", "Lzh/l;", "backgroundWorkerThread", "Lzh/l;", "Lcom/apple/android/music/model/RecommendedFriendsResponse;", "recommendedFriendsResponse", "Lcom/apple/android/music/model/RecommendedFriendsResponse;", "LNj/r0;", "reloadJob", "LNj/r0;", "Lcom/apple/android/music/common/T0;", "Ldb/j;", "_userProfile", "userProfileLiveData", "Landroidx/lifecycle/H;", "getUserProfileLiveData", "Lab/g;", "_sectionsState", "sectionsState", "getSectionsState", "LNj/D;", "errorHandler", "LNj/D;", "userProfileErrorHandler", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileViewModel extends SocialPageViewModel {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private final MutableLiveData<String> _pageTitle;
    private final MutableLiveData<p013ab.g> _sectionsState;
    private final MutableLiveData<T0<p079db.j>> _userProfile;
    private final p522zh.l backgroundWorkerThread;
    private Ah.b cloudEventDisposable;
    private final D errorHandler;
    private String handle;
    private List<? extends CollectionItemView> linkedEntities;
    private PageModule pageModule;
    private SocialProfileStatus profileFollowState;
    private String profileId;
    private p079db.e profileMetrics;
    private String profileShareUrl;
    private RecommendedFriendsResponse recommendedFriendsResponse;
    private InterfaceC1721r0 reloadJob;
    private final H<p013ab.g> sectionsState;
    private final Xa.c socialHelper;
    private List<? extends SocialNetwork> socialNetworks;
    private String url;
    private final D userProfileErrorHandler;
    private final H<T0<p079db.j>> userProfileLiveData;

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileViewModel$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
        public static final boolean a(Companion companion, Throwable th2) {
            companion.getClass();
            Throwable cause = th2.getCause();
            return (th2 instanceof NetworkErrorException) || (cause instanceof NetworkErrorException) || (th2 instanceof ConnectException) || (cause instanceof ConnectException) || (th2 instanceof SocketTimeoutException) || (cause instanceof SocketTimeoutException) || (th2 instanceof UnknownHostException) || (cause instanceof UnknownHostException);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$blockProfile$1", f = "SocialProfileViewModel.kt", l = {389}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f50453c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ SocialProfileViewModel f50454d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SocialProfileViewModel socialProfileViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f50453c = str;
            this.f50454d = socialProfileViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f50454d, this.f50453c, continuation);
            bVar.f50452b = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50451a;
            if (i10 == 0) {
                r.b(obj);
                G g11 = (G) this.f50452b;
                try {
                    InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                    List listL = Bd.c.l(this.f50453c);
                    this.f50452b = g11;
                    this.f50451a = 1;
                    if (mediaApi.C(listL, this) == aVar) {
                        return aVar;
                    }
                    g10 = g11;
                } catch (Exception unused) {
                    g10 = g11;
                    C0984b.i(g10, new B(this.f50453c, 10));
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (G) this.f50452b;
                try {
                    r.b(obj);
                } catch (Exception unused2) {
                    C0984b.i(g10, new B(this.f50453c, 10));
                }
            }
            q.f26161a.getClass();
            q.f26167g = true;
            this.f50454d.reload(true);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$changePrivacyStatus$1", f = "SocialProfileViewModel.kt", l = {BR.profileUserName}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50456b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ SocialProfileAdditionalSettings f50458d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(SocialProfileAdditionalSettings socialProfileAdditionalSettings, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f50458d = socialProfileAdditionalSettings;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = SocialProfileViewModel.this.new c(this.f50458d, continuation);
            cVar.f50456b = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object th2;
            G g10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50455a;
            SocialProfileViewModel socialProfileViewModel = SocialProfileViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                G g11 = (G) this.f50456b;
                try {
                    Xa.c cVar = socialProfileViewModel.socialHelper;
                    SocialProfileAdditionalSettings socialProfileAdditionalSettings = this.f50458d;
                    cVar.getClass();
                    Mh.a aVarG = Xa.c.g(socialProfileAdditionalSettings);
                    this.f50456b = g11;
                    this.f50455a = 1;
                    Object objG = B3.h.g(aVarG, this);
                    if (objG == aVar) {
                        return aVar;
                    }
                    obj = objG;
                    g10 = g11;
                } catch (Throwable th3) {
                    th2 = th3;
                    g10 = g11;
                    C0984b.i(g10, new C(th2, 5));
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (G) this.f50456b;
                try {
                    r.b(obj);
                } catch (Throwable th4) {
                    th2 = th4;
                    C0984b.i(g10, new C(th2, 5));
                }
            }
            kotlin.jvm.internal.l.f(obj, "await(...)");
            if (((BaseResponse) obj).isSuccess()) {
                socialProfileViewModel.reload(true);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.a<String> {
        public d() {
        }

        @Override // p308oi.a
        public final String invoke() {
            return F9.j.c("Error trying to fetch Social Profile with profile Id (", SocialProfileViewModel.this.profileId, "): ");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$getUserProfileRequest$1", f = "SocialProfileViewModel.kt", l = {474, 477}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p079db.k f50461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ SocialProfileViewModel f50462c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p079db.k kVar, SocialProfileViewModel socialProfileViewModel, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f50461b = kVar;
            this.f50462c = socialProfileViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f50461b, this.f50462c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
        
            if (r10 == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
        
            if (r10 == r0) goto L22;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f50460a
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r2 = r9.f50462c
                db.k r3 = r9.f50461b
                r4 = 2
                r5 = 1
                r6 = 0
                if (r1 == 0) goto L21
                if (r1 == r5) goto L1d
                if (r1 != r4) goto L15
                p020ai.r.b(r10)
                goto L63
            L15:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1d:
                p020ai.r.b(r10)
                goto L54
            L21:
                p020ai.r.b(r10)
                lb.b r10 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r10 = r10.a()
                boolean r10 = r10.isLoggedIn()
                if (r10 == 0) goto L7c
                long r7 = J3.F.b()
                db.k r10 = p079db.k.USER_PROFILE_MATCH_CHECK
                if (r3 != r10) goto L57
                lb.b r10 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r10 = r10.i()
                com.apple.android.music.storeapi.model.UserProfile r10 = r10.userProfile(r7)
                if (r10 != 0) goto L65
                D1.v.e()
                r9.f50460a = r5
                java.lang.Object r10 = p516zb.q.a(r7, r9)
                if (r10 != r0) goto L54
                goto L62
            L54:
                com.apple.android.music.storeapi.model.UserProfile r10 = (com.apple.android.music.storeapi.model.UserProfile) r10
                goto L65
            L57:
                D1.v.e()
                r9.f50460a = r4
                java.lang.Object r10 = p516zb.q.a(r7, r9)
                if (r10 != r0) goto L63
            L62:
                return r0
            L63:
                com.apple.android.music.storeapi.model.UserProfile r10 = (com.apple.android.music.storeapi.model.UserProfile) r10
            L65:
                Xa.q.a(r10)
                androidx.lifecycle.MutableLiveData r9 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$get_userProfile$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
                db.j r2 = new db.j
                r2.<init>(r10, r3)
                r0.<init>(r1, r2, r6)
                r9.postValue(r0)
                goto L8f
            L7c:
                androidx.lifecycle.MutableLiveData r9 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$get_userProfile$p(r2)
                com.apple.android.music.common.T0 r10 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                db.j r1 = new db.j
                r1.<init>(r6, r3)
                r10.<init>(r0, r1, r6)
                r9.postValue(r10)
            L8f:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.social.viewmodel.SocialProfileViewModel.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f<T, R> implements Dh.g {
        public f() {
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final Object mo3apply(Object obj) {
            Xh.b bVar;
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            return (mediaLibraryD0 == null || (bVar = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37788r) == null) ? Kh.i.f11080a : bVar.i(SocialProfileViewModel.this.backgroundWorkerThread);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g<T> implements Dh.e {
        public g() {
        }

        @Override // Dh.e
        public final void accept(Object obj) {
            p452w6.c cloudServiceEvent = (p452w6.c) obj;
            kotlin.jvm.internal.l.g(cloudServiceEvent, "cloudServiceEvent");
            SocialProfileViewModel.this.onCloudServiceUpdate(cloudServiceEvent);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$reload$2", f = "SocialProfileViewModel.kt", l = {BR.hasArtistLink, BR.iconDrawable, BR.imageHeight}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f50467c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f50469e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z10, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f50469e = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = SocialProfileViewModel.this.new h(this.f50469e, continuation);
            hVar.f50467c = obj;
            return hVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            ?? r10;
            String str;
            ?? r11;
            InterfaceC6589a mediaApi;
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
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            ?? r16 = this.f50466b;
            SocialProfileViewModel socialProfileViewModel = SocialProfileViewModel.this;
            try {
                if (r16 == 0) {
                    r.b(obj);
                    G g10 = (G) this.f50467c;
                    kotlin.jvm.internal.l.g(g10, "<this>");
                    if (!(socialProfileViewModel._sectionsState.getValue() instanceof ab.g.c)) {
                        socialProfileViewModel._sectionsState.postValue(ab.g.b.f28962a);
                    }
                    socialProfileViewModel.getPageResponse().postValue(new T0<>(U0.LOADING, null, null));
                    r11 = g10;
                    if (socialProfileViewModel.profileId == null) {
                        r11 = g10;
                        if (socialProfileViewModel.handle != null) {
                            v.e();
                            String str2 = socialProfileViewModel.handle;
                            this.f50467c = g10;
                            this.f50466b = 1;
                            obj = Mb.p.c(str2, true, this);
                            r16 = g10;
                            if (obj == aVar) {
                            }
                        } else {
                            mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                            languageTag = Locale.getDefault().toLanguageTag();
                            if (A.b.g()) {
                                userProfile = v.e().i().userProfile(F.b());
                                if (userProfile != null) {
                                    socialProfileId = userProfile.getSocialProfileId();
                                } else {
                                    socialProfileId = null;
                                }
                            } else {
                                socialProfileId = null;
                            }
                            if (socialProfileViewModel.profileId != null || (socialProfileId != null && kotlin.jvm.internal.l.c(socialProfileViewModel.profileId, socialProfileId))) {
                                i10 = 1;
                            } else {
                                i10 = 0;
                            }
                            kotlin.jvm.internal.l.g(r11, "<this>");
                            if (i10 != 0) {
                                q qVar = q.f26161a;
                                this.f50467c = r11;
                                this.f50465a = i10;
                                this.f50466b = 2;
                                obj = qVar.b(this.f50469e, this);
                                if (obj != aVar) {
                                    r14 = r11;
                                    i11 = i10;
                                    mediaEntity = (MediaEntity) obj;
                                    r15 = r14;
                                    if (mediaEntity == null) {
                                        socialProfileViewModel.buildSectionsFromEntity(mediaEntity, i11 != 0);
                                        socialProfileViewModel.getPageResponse().postValue(new T0<>(U0.SUCCESS, null, null));
                                        return Unit.f62964a;
                                    }
                                    C0984b.i(r15, new C2130d(5));
                                    socialProfileViewModel._sectionsState.postValue(new ab.g.a());
                                    socialProfileViewModel.getPageResponse().postValue(new T0<>(U0.FAIL, null, null));
                                    return Unit.f62964a;
                                }
                            } else {
                                String str3 = socialProfileViewModel.profileId;
                                kotlin.jvm.internal.l.d(str3);
                                kotlin.jvm.internal.l.d(languageTag);
                                this.f50467c = r11;
                                this.f50465a = i10;
                                this.f50466b = 3;
                                obj = mediaApi.u(str3, languageTag, this);
                                if (obj != aVar) {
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
                                        socialProfileViewModel.getPageResponse().postValue(new T0<>(U0.SUCCESS, null, null));
                                        return Unit.f62964a;
                                    }
                                    C0984b.i(r15, new C2130d(5));
                                    socialProfileViewModel._sectionsState.postValue(new ab.g.a());
                                    socialProfileViewModel.getPageResponse().postValue(new T0<>(U0.FAIL, null, null));
                                    return Unit.f62964a;
                                }
                            }
                        }
                    } else {
                        mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                        languageTag = Locale.getDefault().toLanguageTag();
                        if (A.b.g()) {
                            userProfile = v.e().i().userProfile(F.b());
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
                        kotlin.jvm.internal.l.g(r11, "<this>");
                        if (i10 != 0) {
                            q qVar2 = q.f26161a;
                            this.f50467c = r11;
                            this.f50465a = i10;
                            this.f50466b = 2;
                            obj = qVar2.b(this.f50469e, this);
                            if (obj != aVar) {
                                r14 = r11;
                                i11 = i10;
                                mediaEntity = (MediaEntity) obj;
                                r15 = r14;
                                if (mediaEntity == null) {
                                    socialProfileViewModel.buildSectionsFromEntity(mediaEntity, i11 != 0);
                                    socialProfileViewModel.getPageResponse().postValue(new T0<>(U0.SUCCESS, null, null));
                                    return Unit.f62964a;
                                }
                                C0984b.i(r15, new C2130d(5));
                                socialProfileViewModel._sectionsState.postValue(new ab.g.a());
                                socialProfileViewModel.getPageResponse().postValue(new T0<>(U0.FAIL, null, null));
                                return Unit.f62964a;
                            }
                        } else {
                            String str4 = socialProfileViewModel.profileId;
                            kotlin.jvm.internal.l.d(str4);
                            kotlin.jvm.internal.l.d(languageTag);
                            this.f50467c = r11;
                            this.f50465a = i10;
                            this.f50466b = 3;
                            obj = mediaApi.u(str4, languageTag, this);
                            if (obj != aVar) {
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
                                    socialProfileViewModel.getPageResponse().postValue(new T0<>(U0.SUCCESS, null, null));
                                    return Unit.f62964a;
                                }
                                C0984b.i(r15, new C2130d(5));
                                socialProfileViewModel._sectionsState.postValue(new ab.g.a());
                                socialProfileViewModel.getPageResponse().postValue(new T0<>(U0.FAIL, null, null));
                                return Unit.f62964a;
                            }
                        }
                    }
                    return aVar;
                }
                if (r16 != 1) {
                    if (r16 == 2) {
                        i11 = this.f50465a;
                        G g11 = (G) this.f50467c;
                        r.b(obj);
                        r14 = g11;
                        mediaEntity = (MediaEntity) obj;
                        r15 = r14;
                        if (mediaEntity == null) {
                            socialProfileViewModel.buildSectionsFromEntity(mediaEntity, i11 != 0);
                            socialProfileViewModel.getPageResponse().postValue(new T0<>(U0.SUCCESS, null, null));
                            return Unit.f62964a;
                        }
                        C0984b.i(r15, new C2130d(5));
                        socialProfileViewModel._sectionsState.postValue(new ab.g.a());
                        socialProfileViewModel.getPageResponse().postValue(new T0<>(U0.FAIL, null, null));
                        return Unit.f62964a;
                    }
                    if (r16 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i11 = this.f50465a;
                    G g12 = (G) this.f50467c;
                    r.b(obj);
                    r13 = g12;
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (mediaApiResponse != null || (data = mediaApiResponse.getData()) == null) {
                        mediaEntity = null;
                        r15 = r13;
                    } else {
                        mediaEntity = (MediaEntity) p042bi.n.S(data);
                        r15 = r13;
                    }
                    if (mediaEntity == null) {
                        socialProfileViewModel.buildSectionsFromEntity(mediaEntity, i11 != 0);
                        socialProfileViewModel.getPageResponse().postValue(new T0<>(U0.SUCCESS, null, null));
                        return Unit.f62964a;
                    }
                    C0984b.i(r15, new C2130d(5));
                    socialProfileViewModel._sectionsState.postValue(new ab.g.a());
                    socialProfileViewModel.getPageResponse().postValue(new T0<>(U0.FAIL, null, null));
                    return Unit.f62964a;
                }
                G g13 = (G) this.f50467c;
                r.b(obj);
                r16 = g13;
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
                C0984b.i(r16, new F7.v(socialProfileViewModel, 4));
                r10 = r16;
            }
            if (str == null) {
                C0984b.i(r12, new k1(socialProfileViewModel, 7));
                socialProfileViewModel._sectionsState.postValue(new ab.g.a());
                socialProfileViewModel.getPageResponse().postValue(new T0<>(U0.FAIL, null, null));
                return Unit.f62964a;
            }
            socialProfileViewModel.profileId = str;
            r11 = r12;
            mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
            languageTag = Locale.getDefault().toLanguageTag();
            if (A.b.g()) {
                userProfile = v.e().i().userProfile(F.b());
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
            kotlin.jvm.internal.l.g(r11, "<this>");
            if (i10 != 0) {
                q qVar3 = q.f26161a;
                this.f50467c = r11;
                this.f50465a = i10;
                this.f50466b = 2;
                obj = qVar3.b(this.f50469e, this);
                if (obj != aVar) {
                    r14 = r11;
                    i11 = i10;
                    mediaEntity = (MediaEntity) obj;
                    r15 = r14;
                    if (mediaEntity == null) {
                        socialProfileViewModel.buildSectionsFromEntity(mediaEntity, i11 != 0);
                        socialProfileViewModel.getPageResponse().postValue(new T0<>(U0.SUCCESS, null, null));
                        return Unit.f62964a;
                    }
                    C0984b.i(r15, new C2130d(5));
                    socialProfileViewModel._sectionsState.postValue(new ab.g.a());
                    socialProfileViewModel.getPageResponse().postValue(new T0<>(U0.FAIL, null, null));
                    return Unit.f62964a;
                }
            } else {
                String str5 = socialProfileViewModel.profileId;
                kotlin.jvm.internal.l.d(str5);
                kotlin.jvm.internal.l.d(languageTag);
                this.f50467c = r11;
                this.f50465a = i10;
                this.f50466b = 3;
                obj = mediaApi.u(str5, languageTag, this);
                if (obj != aVar) {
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
                        socialProfileViewModel.getPageResponse().postValue(new T0<>(U0.SUCCESS, null, null));
                        return Unit.f62964a;
                    }
                    C0984b.i(r15, new C2130d(5));
                    socialProfileViewModel._sectionsState.postValue(new ab.g.a());
                    socialProfileViewModel.getPageResponse().postValue(new T0<>(U0.FAIL, null, null));
                    return Unit.f62964a;
                }
            }
            return aVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SocialProfileViewModel f50470a;

        /* JADX WARN: Illegal instructions before constructor call */
        public i(SocialProfileViewModel socialProfileViewModel) {
            D.a aVar = D.a.f13561a;
            this.f50470a = socialProfileViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            SocialProfileViewModel socialProfileViewModel = this.f50470a;
            C0984b.i(socialProfileViewModel, socialProfileViewModel.new d());
            socialProfileViewModel.getPageResponse().postValue(new T0<>(Companion.a(SocialProfileViewModel.INSTANCE, th2) ? U0.NETWORK_FAIL : U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SocialProfileViewModel f50471a;

        /* JADX WARN: Illegal instructions before constructor call */
        public j(SocialProfileViewModel socialProfileViewModel) {
            D.a aVar = D.a.f13561a;
            this.f50471a = socialProfileViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            SocialProfileViewModel socialProfileViewModel = this.f50471a;
            C0984b.i(socialProfileViewModel, socialProfileViewModel.new n());
            socialProfileViewModel._userProfile.postValue(new T0(Companion.a(SocialProfileViewModel.INSTANCE, th2) ? U0.NETWORK_FAIL : U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$toggleFollow$1", f = "SocialProfileViewModel.kt", l = {BR.screenshots, BR.searchHint, BR.secondaryLabelColor}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ SocialProfileStatus f50474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f50475d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ SocialProfileViewModel f50476e;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f50477a;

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
                f50477a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(SocialProfileStatus socialProfileStatus, String str, SocialProfileViewModel socialProfileViewModel, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f50474c = socialProfileStatus;
            this.f50475d = str;
            this.f50476e = socialProfileViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            k kVar = new k(this.f50474c, this.f50475d, this.f50476e, continuation);
            kVar.f50473b = obj;
            return kVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            final MediaApiResponse mediaApiResponse;
            Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50472a;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    G g11 = (G) this.f50473b;
                    try {
                        InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                        int i11 = a.f50477a[this.f50474c.ordinal()];
                        if (i11 == 1 || i11 == 2) {
                            List listL = Bd.c.l(this.f50475d);
                            this.f50473b = g11;
                            this.f50472a = 1;
                            Object objC0 = mediaApi.c0(listL, this);
                            if (objC0 != obj2) {
                                g10 = g11;
                                obj = objC0;
                                mediaApiResponse = (MediaApiResponse) obj;
                            }
                        } else if (i11 == 3) {
                            String str = this.f50475d;
                            this.f50473b = g11;
                            this.f50472a = 2;
                            Object objP0 = mediaApi.p0(str, this);
                            if (objP0 != obj2) {
                                g10 = g11;
                                obj = objP0;
                                mediaApiResponse = (MediaApiResponse) obj;
                            }
                        } else {
                            if (i11 != 4) {
                                return Unit.f62964a;
                            }
                            List listL2 = Bd.c.l(this.f50475d);
                            this.f50473b = g11;
                            this.f50472a = 3;
                            Object objA0 = mediaApi.a0(listL2, this);
                            if (objA0 != obj2) {
                                g10 = g11;
                                obj = objA0;
                                mediaApiResponse = (MediaApiResponse) obj;
                            }
                        }
                        return obj2;
                    } catch (Exception unused) {
                        obj2 = g11;
                        C0984b.i(obj2, new Aa.f(this.f50475d, 11));
                    }
                } else if (i10 == 1) {
                    g10 = (G) this.f50473b;
                    r.b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                } else if (i10 == 2) {
                    g10 = (G) this.f50473b;
                    r.b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g10 = (G) this.f50473b;
                    r.b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                }
                if (O2.j.i(mediaApiResponse)) {
                    q.f26161a.getClass();
                    q.f26167g = true;
                    this.f50476e.reload(true);
                    return Unit.f62964a;
                }
                final String str2 = this.f50475d;
                final SocialProfileStatus socialProfileStatus = this.f50474c;
                C0984b.i(g10, new p308oi.a() { // from class: db.i
                    @Override // p308oi.a
                    public final Object invoke() {
                        MediaApiResponse mediaApiResponse2 = mediaApiResponse;
                        return "toggleFollow rejected for profileId=" + str2 + " state=" + socialProfileStatus + " httpStatusCode=" + (mediaApiResponse2 != null ? mediaApiResponse2.getHttpStatusCode() : null);
                    }
                });
                return Unit.f62964a;
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$unblockProfile$1", f = "SocialProfileViewModel.kt", l = {402}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f50480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ SocialProfileViewModel f50481d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(SocialProfileViewModel socialProfileViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f50480c = str;
            this.f50481d = socialProfileViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            l lVar = new l(this.f50481d, this.f50480c, continuation);
            lVar.f50479b = obj;
            return lVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((l) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50478a;
            if (i10 == 0) {
                r.b(obj);
                G g11 = (G) this.f50479b;
                try {
                    InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                    List listL = Bd.c.l(this.f50480c);
                    this.f50479b = g11;
                    this.f50478a = 1;
                    if (mediaApi.O(listL, this) == aVar) {
                        return aVar;
                    }
                    g10 = g11;
                } catch (Exception unused) {
                    g10 = g11;
                    C0984b.i(g10, new A(this.f50480c, 8));
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (G) this.f50479b;
                try {
                    r.b(obj);
                } catch (Exception unused2) {
                    C0984b.i(g10, new A(this.f50480c, 8));
                }
            }
            q.f26161a.getClass();
            q.f26167g = true;
            this.f50481d.reload(true);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$updateFollowStatus$1", f = "SocialProfileViewModel.kt", l = {329}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50483b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f50485d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T, R> implements Dh.g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ SocialProfileViewModel f50486a;

            public a(SocialProfileViewModel socialProfileViewModel) {
                this.f50486a = socialProfileViewModel;
            }

            @Override // Dh.g
            /* JADX INFO: renamed from: apply */
            public final Object mo3apply(Object obj) {
                RecommendedFriendsResponse response = (RecommendedFriendsResponse) obj;
                kotlin.jvm.internal.l.g(response, "response");
                Xa.c.a(response.getRootPageModule(), this.f50486a.socialNetworks);
                return response;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f50485d = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            m mVar = SocialProfileViewModel.this.new m(this.f50485d, continuation);
            mVar.f50483b = obj;
            return mVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object th2;
            G g10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50482a;
            SocialProfileViewModel socialProfileViewModel = SocialProfileViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                G g11 = (G) this.f50483b;
                try {
                    Xa.c cVar = socialProfileViewModel.socialHelper;
                    String str = this.f50485d;
                    cVar.getClass();
                    Mh.l lVarH = new Mh.a(new u(str)).h(new a(socialProfileViewModel));
                    this.f50483b = g11;
                    this.f50482a = 1;
                    Object objG = B3.h.g(lVarH, this);
                    if (objG == aVar) {
                        return aVar;
                    }
                    obj = objG;
                    g10 = g11;
                } catch (Throwable th3) {
                    th2 = th3;
                    g10 = g11;
                    C0984b.i(g10, new G5.d(th2, 6));
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (G) this.f50483b;
                try {
                    r.b(obj);
                } catch (Throwable th4) {
                    th2 = th4;
                    C0984b.i(g10, new G5.d(th2, 6));
                }
            }
            kotlin.jvm.internal.l.f(obj, "await(...)");
            RecommendedFriendsResponse recommendedFriendsResponse = (RecommendedFriendsResponse) obj;
            if (recommendedFriendsResponse.getRootPageModule().getItemCount() != 0) {
                socialProfileViewModel.recommendedFriendsResponse = recommendedFriendsResponse;
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n implements p308oi.a<String> {
        public n() {
        }

        @Override // p308oi.a
        public final String invoke() {
            return F9.j.c("Error trying to fetch User Profile with profile Id (", SocialProfileViewModel.this.profileId, "): ");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialProfileViewModel(PageRenderEvent metricsPageRenderEvent) {
        super(metricsPageRenderEvent);
        kotlin.jvm.internal.l.g(metricsPageRenderEvent, "metricsPageRenderEvent");
        this.socialHelper = new Xa.c();
        this._pageTitle = new MutableLiveData<>();
        o oVar = Wh.a.f25060a;
        kotlin.jvm.internal.l.f(oVar, "single(...)");
        this.backgroundWorkerThread = oVar;
        MutableLiveData<T0<p079db.j>> mutableLiveData = new MutableLiveData<>();
        this._userProfile = mutableLiveData;
        this.userProfileLiveData = mutableLiveData;
        MutableLiveData<p013ab.g> mutableLiveData2 = new MutableLiveData<>();
        this._sectionsState = mutableLiveData2;
        this.sectionsState = mutableLiveData2;
        this.errorHandler = new i(this);
        this.userProfileErrorHandler = new j(this);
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
        kotlin.jvm.internal.l.d(socialProfileStatus);
        arrayList.add(new ab.f.c(new p013ab.c(id2, title, handle, imageUrl, socialProfileStatus, (attributes == null || (pendingFollowersCount2 = attributes.getPendingFollowersCount()) == null) ? 0 : pendingFollowersCount2.intValue(), attributes != null ? kotlin.jvm.internal.l.c(attributes.getIsPrivate(), Boolean.TRUE) : false)));
        int iIntValue = (attributes == null || (pendingFollowersCount = attributes.getPendingFollowersCount()) == null) ? 0 : pendingFollowersCount.intValue();
        if (iIntValue > 0) {
            arrayList.add(new ab.f.d(iIntValue));
        }
        Map<String, Relationship> relationships = entity.getRelationships();
        if (relationships != null && (relationship4 = relationships.get("listening-to")) != null && (entities4 = relationship4.getEntities()) != null) {
            if (entities4.length == 0) {
                entities4 = null;
            }
            if (entities4 != null) {
                String string = getResources().getString(R.string.social_profile_listening_to);
                kotlin.jvm.internal.l.f(string, "getString(...)");
                arrayList.add(new ab.f.a(string, SocialProfileModuleTypes.USER_ENGAGEMENT, p042bi.n.m0(entities4)));
            }
        }
        Map<String, Relationship> relationships2 = entity.getRelationships();
        if (relationships2 != null && (relationship3 = relationships2.get("shared-playlists")) != null && (entities3 = relationship3.getEntities()) != null) {
            if (entities3.length == 0) {
                entities3 = null;
            }
            if (entities3 != null) {
                String string2 = getResources().getString(R.string.social_profile_shared_playlists);
                kotlin.jvm.internal.l.f(string2, "getString(...)");
                arrayList.add(new ab.f.a(string2, SocialProfileModuleTypes.USER_PLAYLISTS, p042bi.n.m0(entities3)));
            }
        }
        Map<String, Relationship> relationships3 = entity.getRelationships();
        if (relationships3 != null && (relationship2 = relationships3.get("followers")) != null && (entities2 = relationship2.getEntities()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (MediaEntity mediaEntity : entities2) {
                if (P0.o.l(mediaEntity)) {
                    arrayList2.add(mediaEntity);
                }
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            if (arrayList2 != null) {
                String string3 = getResources().getString(R.string.social_profile_followers_heading);
                kotlin.jvm.internal.l.f(string3, "getString(...)");
                arrayList.add(new ab.f.e(string3, SocialProfileModuleTypes.USER_FOLLOWERS, p042bi.v.M0(arrayList2)));
            }
        }
        Map<String, Relationship> relationships4 = entity.getRelationships();
        if (relationships4 != null && (relationship = relationships4.get("followees")) != null && (entities = relationship.getEntities()) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (MediaEntity mediaEntity2 : entities) {
                if (P0.o.l(mediaEntity2)) {
                    arrayList3.add(mediaEntity2);
                }
            }
            ArrayList arrayList4 = arrayList3.isEmpty() ? null : arrayList3;
            if (arrayList4 != null) {
                String string4 = getResources().getString(R.string.social_profile_following_heading);
                kotlin.jvm.internal.l.f(string4, "getString(...)");
                arrayList.add(new ab.f.e(string4, SocialProfileModuleTypes.USER_FOLLOWEES, p042bi.v.M0(arrayList4)));
            }
        }
        if (socialProfileStatus == SocialProfileStatus.PROFILE_SELF) {
            arrayList.add(ab.f.b.f28954a);
        }
        if (arrayList.isEmpty()) {
            z10 = false;
        } else {
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    p013ab.f fVar = (p013ab.f) it.next();
                    if ((fVar instanceof ab.f.a) || (fVar instanceof ab.f.e)) {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
            }
        }
        if ((attributes != null ? kotlin.jvm.internal.l.c(attributes.getIsPrivate(), Boolean.TRUE) : false) && socialProfileStatus != SocialProfileStatus.PROFILE_SELF && !z10) {
            arrayList.add(p013ab.f.C0334f.f28961a);
        }
        this.profileFollowState = socialProfileStatus;
        this.profileMetrics = new p079db.e(socialProfileStatus, attributes != null ? kotlin.jvm.internal.l.c(attributes.getIsVerified(), Boolean.TRUE) : false, attributes != null ? kotlin.jvm.internal.l.c(attributes.getIsPrivate(), Boolean.TRUE) : false);
        this._sectionsState.postValue(new ab.g.c(arrayList));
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
        kotlin.jvm.internal.l.f(children, "getChildren(...)");
        for (PageModule pageModule : children) {
            kotlin.jvm.internal.l.d(pageModule);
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
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new b(this, str, null), 2);
    }

    public final void changePrivacyStatus(SocialProfileAdditionalSettings enableListeningTo) {
        kotlin.jvm.internal.l.g(enableListeningTo, "enableListeningTo");
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new c(enableListeningTo, null), 2);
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

    public final H<String> getPageTitleLiveData() {
        return this._pageTitle;
    }

    public final SocialProfileStatus getProfileFollowState() {
        return this.profileFollowState;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final p079db.e getProfileMetrics() {
        return this.profileMetrics;
    }

    public final String getProfileShareUrl() {
        return this.profileShareUrl;
    }

    public final H<p013ab.g> getSectionsState() {
        return this.sectionsState;
    }

    public final String getUrl() {
        return this.url;
    }

    public final H<T0<p079db.j>> getUserProfileLiveData() {
        return this.userProfileLiveData;
    }

    public final void getUserProfileRequest(p079db.k userProfileRequestType) {
        kotlin.jvm.internal.l.g(userProfileRequestType, "userProfileRequestType");
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(this.userProfileErrorHandler), null, new e(userProfileRequestType, this, null), 2);
    }

    public final void init(Bundle bundle) {
        kotlin.jvm.internal.l.g(bundle, "bundle");
        String string = bundle.getString("username");
        if (string == null || Gj.A.Q(string)) {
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

    public final void onCloudServiceUpdate(p452w6.c cloudServiceEvent) {
        kotlin.jvm.internal.l.g(cloudServiceEvent, "cloudServiceEvent");
        if (cloudServiceEvent.f80338a == w6.c.a.REVISION_NUMBER_UPDATE && isSelfProfile()) {
            reload(true);
        }
    }

    public final void onStart() {
        Ah.b bVar = this.cloudEventDisposable;
        if (bVar == null || bVar.e()) {
            Hh.i iVarJ = com.apple.android.medialibrary.library.a.f37767F.g(new f(), Log.LOG_LEVEL_OFF).j(new g(), new D0().a());
            this.cloudEventDisposable = iVarJ;
            getCompositeDisposable().c(iVarJ);
        }
    }

    public final void onStop() {
        Ah.b bVar = this.cloudEventDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        this.cloudEventDisposable = null;
        getCompositeDisposable().d();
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
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new k(socialProfileStatus, str, this, null), 2);
    }

    public final void unblockProfile() {
        String str = this.profileId;
        if (str == null) {
            return;
        }
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new l(this, str, null), 2);
    }

    public final void updateFollowStatus(String followedProfileId) {
        kotlin.jvm.internal.l.g(followedProfileId, "followedProfileId");
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new m(followedProfileId, null), 2);
    }

    public final void reload(boolean forceReload) {
        InterfaceC1721r0 interfaceC1721r0;
        InterfaceC1721r0 interfaceC1721r1 = this.reloadJob;
        if (interfaceC1721r1 != null && interfaceC1721r1.isActive() && (interfaceC1721r0 = this.reloadJob) != null) {
            interfaceC1721r0.a(null);
        }
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        this.reloadJob = C1699g.c(aVarA, Xj.b.f26480b.plus(this.errorHandler), null, new h(forceReload, null), 2);
    }
}
