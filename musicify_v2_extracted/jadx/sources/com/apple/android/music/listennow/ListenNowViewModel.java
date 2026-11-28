package com.apple.android.music.listennow;

import F7.C1131j;
import F7.C1132k;
import K.V0;
import Nj.C1699g;
import Nj.InterfaceC1721r0;
import Nj.Y;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.n0;
import Qj.x0;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C4084u;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.w0;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.InflectionPoints;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0010\u0011\n\u0002\b\f\b\u0007\u0018\u0000 i2\u00020\u0001:\u0001jB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0\t¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\t¢\u0006\u0004\b\u0010\u0010\u000eJ!\u0010\u0013\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00110\n0\t¢\u0006\u0004\b\u0013\u0010\u000eJ%\u0010\u0017\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00140\n0\t¢\u0006\u0004\b\u0017\u0010\u000eJ\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001f\u0010\u001eJ'\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0\t2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020\u00062\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00150$¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0006¢\u0006\u0004\b.\u0010\bJ\u001a\u00100\u001a\u00020\u00062\b\b\u0002\u0010/\u001a\u00020 H\u0082@¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020 H\u0002¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R-\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010;\u001a\u0004\bA\u0010BR\"\u0010F\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010E0\t0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR'\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010;\u001a\u0004\bI\u0010\u000eR3\u0010O\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00140\n0K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010;\u001a\u0004\bM\u0010NR/\u0010R\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00110\n0K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010;\u001a\u0004\bQ\u0010NR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020T0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010;R\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010;\u001a\u0004\bX\u0010YR7\u0010`\u001a\"\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020]\u0012\u0006\u0012\u0004\u0018\u00010^0\\\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150_0[8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001b\u0010h\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\bd\u0010e*\u0004\bf\u0010g¨\u0006k"}, d2 = {"Lcom/apple/android/music/listennow/ListenNowViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "getRecommendationsLiveResult", "()Landroidx/lifecycle/H;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "getUserSocialProfileLiveResult", "LR7/a;", "Lcom/apple/android/music/common/w0;", "getUpsellBannerLiveResult", "", "", "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;", "getLiveEventInflectionPointsLiveResult", "id", "invalidateLiveEventInflectionPoints", "(Ljava/lang/String;)V", "Lcom/apple/android/music/listennow/ListenNowEpoxyController;", "epoxyCtrl", "onSaveInstanceState", "(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V", "onRestoreInstanceState", "", "forceEvictCache", "loadRecommendations", "(Z)Landroidx/lifecycle/H;", "", "ids", "lookupInflectionPoints", "(Ljava/util/Collection;)V", "Landroidx/lifecycle/C;", "owner", "refreshForUpsellBanner", "(Landroidx/lifecycle/C;)V", "reload", "(Z)V", "notifyRecommendationsUpdated", "forceRefresh", "loadUserSocialProfile", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "canLoadContent", "()Z", "onSocialOnboardingStatusChanged", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LNj/r0;", "socialJob", "LNj/r0;", "Lw9/a;", "mMediaApi$delegate", "Lai/k;", "getMMediaApi", "()Lw9/a;", "mMediaApi", "Landroidx/lifecycle/MediatorLiveData;", "mRecommendationsResult$delegate", "getMRecommendationsResult", "()Landroidx/lifecycle/MediatorLiveData;", "mRecommendationsResult", "", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "mRecommendationsSources", "Ljava/util/Set;", "mUserProfileResult$delegate", "getMUserProfileResult", "mUserProfileResult", "Landroidx/lifecycle/MutableLiveData;", "mInflectionPtsResult$delegate", "getMInflectionPtsResult", "()Landroidx/lifecycle/MutableLiveData;", "mInflectionPtsResult", "mUpsellBannerResult$delegate", "getMUpsellBannerResult", "mUpsellBannerResult", "Lai/k;", "LAh/a;", "mCompDisposableDelegate", "Landroid/os/Bundle;", "mEpoxyBundle$delegate", "getMEpoxyBundle", "()Landroid/os/Bundle;", "mEpoxyBundle", "", "Lkotlin/Pair;", "", "", "", "localMLArtworkURLCache", "Ljava/util/Map;", "getLocalMLArtworkURLCache", "()Ljava/util/Map;", "getMCompDisposable", "()LAh/a;", "getMCompDisposable$delegate", "(Lcom/apple/android/music/listennow/ListenNowViewModel;)Ljava/lang/Object;", "mCompDisposable", "Companion", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListenNowViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "ListenNowViewModel";
    private final Map<Pair<Integer, Long>, String[]> localMLArtworkURLCache;
    private final p020ai.k<Ah.a> mCompDisposableDelegate;

    /* JADX INFO: renamed from: mEpoxyBundle$delegate, reason: from kotlin metadata */
    private final p020ai.k mEpoxyBundle;

    /* JADX INFO: renamed from: mInflectionPtsResult$delegate, reason: from kotlin metadata */
    private final p020ai.k mInflectionPtsResult;

    /* JADX INFO: renamed from: mMediaApi$delegate, reason: from kotlin metadata */
    private final p020ai.k mMediaApi;

    /* JADX INFO: renamed from: mRecommendationsResult$delegate, reason: from kotlin metadata */
    private final p020ai.k mRecommendationsResult;
    private final Set<androidx.lifecycle.H<MediaApiResponse>> mRecommendationsSources;

    /* JADX INFO: renamed from: mUpsellBannerResult$delegate, reason: from kotlin metadata */
    private final p020ai.k mUpsellBannerResult;

    /* JADX INFO: renamed from: mUserProfileResult$delegate, reason: from kotlin metadata */
    private final p020ai.k mUserProfileResult;
    private InterfaceC1721r0 socialJob;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel$1", f = "ListenNowViewModel.kt", l = {113}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45140a;

        /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel$1$2", f = "ListenNowViewModel.kt", l = {114}, m = "invokeSuspend")
        public static final class C0535a extends p150gi.i implements p308oi.p<P9.a, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f45142a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ListenNowViewModel f45143b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0535a(ListenNowViewModel listenNowViewModel, Continuation<? super C0535a> continuation) {
                super(2, continuation);
                this.f45143b = listenNowViewModel;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0535a(this.f45143b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(P9.a aVar, Continuation<? super Unit> continuation) {
                return ((C0535a) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f45142a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    this.f45142a = 1;
                    if (this.f45143b.onSocialOnboardingStatusChanged(this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC1832g<P9.a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ n0 f45144a;

            /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0536a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ InterfaceC1833h f45145a;

                /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$a$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel$1$invokeSuspend$$inlined$filter$1$2", f = "ListenNowViewModel.kt", l = {50}, m = "emit")
                public static final class C0537a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ Object f45146a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f45147b;

                    public C0537a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) {
                        this.f45146a = obj;
                        this.f45147b |= Integer.MIN_VALUE;
                        return C0536a.this.emit(null, this);
                    }
                }

                public C0536a(InterfaceC1833h interfaceC1833h) {
                    this.f45145a = interfaceC1833h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    C0537a c0537a;
                    if (continuation instanceof C0537a) {
                        c0537a = (C0537a) continuation;
                        int i10 = c0537a.f45147b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0537a.f45147b = i10 - Integer.MIN_VALUE;
                        } else {
                            c0537a = new C0537a(continuation);
                        }
                    } else {
                        c0537a = new C0537a(continuation);
                    }
                    Object obj2 = c0537a.f45146a;
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i11 = c0537a.f45147b;
                    if (i11 == 0) {
                        p020ai.r.b(obj2);
                        if (((P9.a) obj).f15327a == com.apple.android.music.viewmodel.e.SOCIAL_ONBOARDED_CHANGED) {
                            c0537a.f45147b = 1;
                            if (this.f45145a.emit(obj, c0537a) == aVar) {
                                return aVar;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p020ai.r.b(obj2);
                    }
                    return Unit.f62964a;
                }
            }

            public b(n0 n0Var) {
                this.f45144a = n0Var;
            }

            @Override // Qj.InterfaceC1832g
            public final Object collect(InterfaceC1833h<? super P9.a> interfaceC1833h, Continuation continuation) {
                Object objCollect = this.f45144a.collect(new C0536a(interfaceC1833h), continuation);
                return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ListenNowViewModel.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f45140a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                P9.f.f15333a.getClass();
                b bVar = new b(P9.f.f15342j);
                C0535a c0535a = new C0535a(ListenNowViewModel.this, null);
                this.f45140a = 1;
                if (Q0.k(bVar, c0535a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ListenNowViewModel f45149a;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(ListenNowViewModel listenNowViewModel) {
            Nj.D.a aVar = Nj.D.a.f13561a;
            this.f45149a = listenNowViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = ListenNowViewModel.TAG;
            ListenNowViewModel listenNowViewModel = this.f45149a;
            listenNowViewModel.getMRecommendationsResult().postValue(new T0(listenNowViewModel.canLoadContent() ? U0.FAIL : U0.NETWORK_FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel$loadRecommendations$1", f = "ListenNowViewModel.kt", l = {BR.isFirst}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MediaApiQueryCmd.Builder f45150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f45151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f45152c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f45153d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ListenNowViewModel f45154e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ListenNowViewModel listenNowViewModel, boolean z10, Continuation continuation) {
            super(2, continuation);
            this.f45153d = z10;
            this.f45154e = listenNowViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f45154e, this.f45153d, continuation);
            dVar.f45152c = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            final Nj.G g10;
            MediaApiQueryCmd.Builder builder;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f45151b;
            int i11 = 1;
            if (i10 == 0) {
                p020ai.r.b(obj);
                g10 = (Nj.G) this.f45152c;
                MediaApiQueryCmd.Builder builderWithMergeStrategy = new MediaApiQueryCmd.Builder().forEntity(new Recommendation(null, "listen-now", i11, 0 == true ? 1 : 0)).withSources(G.b.m(new Integer(1))).withMergeStrategy(G.b.m(new Integer(8)));
                p020ai.t tVar = RecommendationHelper.f45194c;
                RecommendationHelper recommendationHelperA = RecommendationHelper.b.a();
                this.f45152c = g10;
                this.f45150a = builderWithMergeStrategy;
                this.f45151b = 1;
                Serializable serializableB = recommendationHelperA.b(this);
                if (serializableB == aVar) {
                    return aVar;
                }
                builder = builderWithMergeStrategy;
                obj = serializableB;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                builder = this.f45150a;
                g10 = (Nj.G) this.f45152c;
                p020ai.r.b(obj);
            }
            MediaApiQueryCmd.Builder builderShouldEmitExpiredResponse = builder.withUrlQueryParams((Map) obj).shouldEmitExpiredResponse(true);
            boolean z10 = this.f45153d;
            MediaApiQueryCmd mediaApiQueryCmdBuild = builderShouldEmitExpiredResponse.ignoreCache(z10).forceRefresh(z10).build();
            String unused = ListenNowViewModel.TAG;
            final androidx.lifecycle.H<MediaApiResponse> hQueryEntity = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(mediaApiQueryCmdBuild);
            final ListenNowViewModel listenNowViewModel = this.f45154e;
            listenNowViewModel.mRecommendationsSources.add(hQueryEntity);
            listenNowViewModel.getMRecommendationsResult().addSource(hQueryEntity, new ListenNowViewModel$sam$androidx_lifecycle_Observer$0(new p308oi.l() { // from class: com.apple.android.music.listennow.V
                @Override // p308oi.l
                public final Object invoke(Object obj2) {
                    Error[] errors;
                    Error error;
                    Error[] errors2;
                    MediaEntity[] data;
                    MediaApiResponse mediaApiResponse = (MediaApiResponse) obj2;
                    ListenNowViewModel listenNowViewModel2 = listenNowViewModel;
                    if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
                        Exception exc = new Exception("Unable to find Recommendations in the response: " + (mediaApiResponse != null ? mediaApiResponse.getData() : null) + "   Error: " + ((mediaApiResponse == null || (errors2 = mediaApiResponse.getErrors()) == null) ? null : (Error) p042bi.n.S(errors2)));
                        String unused2 = ListenNowViewModel.TAG;
                        exc.getMessage();
                        if (mediaApiResponse == null || (errors = mediaApiResponse.getErrors()) == null || (error = (Error) p042bi.n.S(errors)) == null) {
                            listenNowViewModel2.getMRecommendationsResult().postValue(new T0(listenNowViewModel2.canLoadContent() ? U0.FAIL : U0.NETWORK_FAIL, null, exc));
                        } else {
                            Integer status = error.getStatus();
                            listenNowViewModel2.getMRecommendationsResult().postValue(new T0(((status != null && status.intValue() == 500) || (status != null && status.intValue() == 408) || (status != null && status.intValue() == 504)) ? U0.FAIL_RETRY_SUGGESTED : U0.FAIL, null, exc));
                        }
                    } else {
                        String unused3 = ListenNowViewModel.TAG;
                        ArrayList arrayList = new ArrayList(data.length);
                        for (MediaEntity mediaEntity : data) {
                            kotlin.jvm.internal.l.e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Recommendation");
                            Recommendation recommendation = (Recommendation) mediaEntity;
                            if (Recommendation.AttributeKind.RECENTLY_PLAYED.equals(recommendation.getRecommendationKind())) {
                                String unused4 = ListenNowViewModel.TAG;
                                recommendation.getId();
                                p020ai.t tVar2 = RecommendationHelper.f45194c;
                                RecommendationHelper.b.a().f45195a = recommendation.getId();
                            }
                            arrayList.add(recommendation);
                        }
                        if (arrayList.isEmpty()) {
                            Meta meta = mediaApiResponse.getMeta();
                            if (Meta.Account.ONBOARDING_REQUIRED.equals(meta != null ? meta.getAccount() : null)) {
                                listenNowViewModel2.getMRecommendationsResult().postValue(new T0(U0.NONE, null, new W(Meta.Account.ONBOARDING_REQUIRED)));
                            } else {
                                Throwable th2 = new Throwable("Recommendations response is empty!");
                                String unused5 = ListenNowViewModel.TAG;
                                listenNowViewModel2.getMRecommendationsResult().postValue(new T0(U0.FAIL_RETRY_SUGGESTED, null, th2));
                            }
                        } else {
                            listenNowViewModel2.getMRecommendationsResult().postValue(new T0(U0.SUCCESS, arrayList, null));
                        }
                    }
                    if (mediaApiResponse != null && mediaApiResponse.isCommandCompleted()) {
                        MediatorLiveData mRecommendationsResult = listenNowViewModel2.getMRecommendationsResult();
                        androidx.lifecycle.H h3 = hQueryEntity;
                        mRecommendationsResult.removeSource(h3);
                        listenNowViewModel2.mRecommendationsSources.remove(h3);
                    }
                    return Unit.f62964a;
                }
            }));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = ListenNowViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel", f = "ListenNowViewModel.kt", l = {316}, m = "loadUserSocialProfile")
    public static final class f extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ListenNowViewModel f45155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f45156b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f45157c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f45159e;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f45157c = obj;
            this.f45159e |= Integer.MIN_VALUE;
            return ListenNowViewModel.this.loadUserSocialProfile(false, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel$loadUserSocialProfile$2", f = "ListenNowViewModel.kt", l = {330}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f45161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f45162c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z10, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f45162c = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f45162c, continuation);
            gVar.f45161b = obj;
            return gVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f45160a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                kotlin.jvm.internal.l.g((Nj.G) this.f45161b, "<this>");
                Xa.q qVar = Xa.q.f26161a;
                this.f45160a = 1;
                if (qVar.b(this.f45162c, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ListenNowViewModel f45163a;

        /* JADX WARN: Illegal instructions before constructor call */
        public h(ListenNowViewModel listenNowViewModel) {
            Nj.D.a aVar = Nj.D.a.f13561a;
            this.f45163a = listenNowViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = ListenNowViewModel.TAG;
            this.f45163a.getMInflectionPtsResult().postValue(new T0(U0.FAIL, p042bi.y.f36259a, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel$lookupInflectionPoints$1", f = "ListenNowViewModel.kt", l = {BR.querySummarizationText}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45164a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Collection<String> f45166c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Collection<String> collection, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f45166c = collection;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ListenNowViewModel.this.new i(this.f45166c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            Meta meta;
            InflectionPoints inflectionPoints;
            Map map;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f45164a;
            ListenNowViewModel listenNowViewModel = ListenNowViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC6589a mMediaApi = listenNowViewModel.getMMediaApi();
                this.f45164a = 1;
                obj = mMediaApi.g0(this.f45166c, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            T0 t9 = (T0) listenNowViewModel.getMInflectionPtsResult().getValue();
            if (t9 != null && (map = (Map) t9.f40704c) != null) {
                for (Map.Entry entry : map.entrySet()) {
                    if (!((InflectionPoints) entry.getValue()).isExpired()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                for (MediaEntity mediaEntity : data) {
                    String id2 = mediaEntity.getId();
                    if (id2 != null && (meta = mediaEntity.getMeta()) != null && (inflectionPoints = meta.getInflectionPoints()) != null && !inflectionPoints.equals(linkedHashMap.get(id2))) {
                        linkedHashMap.put(id2, inflectionPoints);
                    }
                }
            }
            listenNowViewModel.getMInflectionPtsResult().postValue(new T0(U0.SUCCESS, linkedHashMap, null));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel$mUserProfileResult$2$1", f = "ListenNowViewModel.kt", l = {77}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45167a;

        public j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ListenNowViewModel.this.new j(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f45167a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f45167a = 1;
                if (ListenNowViewModel.loadUserSocialProfile$default(ListenNowViewModel.this, false, this, 1, null) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements InterfaceC1832g<T0<SocialProfile>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ x0 f45169a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h f45170a;

            /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel$mUserProfileResult_delegate$lambda$3$$inlined$map$1$2", f = "ListenNowViewModel.kt", l = {50}, m = "emit")
            public static final class C0538a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f45171a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f45172b;

                public C0538a(Continuation continuation) {
                    super(continuation);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f45171a = obj;
                    this.f45172b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC1833h interfaceC1833h) {
                this.f45170a = interfaceC1833h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                C0538a c0538a;
                if (continuation instanceof C0538a) {
                    c0538a = (C0538a) continuation;
                    int i10 = c0538a.f45172b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0538a.f45172b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0538a = new C0538a(continuation);
                    }
                } else {
                    c0538a = new C0538a(continuation);
                }
                Object obj2 = c0538a.f45171a;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = c0538a.f45172b;
                if (i11 == 0) {
                    p020ai.r.b(obj2);
                    T0 t9 = new T0(U0.SUCCESS, (PersonalSocialProfile) obj, null);
                    c0538a.f45172b = 1;
                    if (this.f45170a.emit(t9, c0538a) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj2);
                }
                return Unit.f62964a;
            }
        }

        public k(x0 x0Var) {
            this.f45169a = x0Var;
        }

        @Override // Qj.InterfaceC1832g
        public final Object collect(InterfaceC1833h<? super T0<SocialProfile>> interfaceC1833h, Continuation continuation) {
            Object objCollect = this.f45169a.collect(new a(interfaceC1833h), continuation);
            return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel", f = "ListenNowViewModel.kt", l = {BR.thumbnailImageUrl, BR.topBody}, m = "onSocialOnboardingStatusChanged")
    public static final class l extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ListenNowViewModel f45174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f45175b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f45177d;

        public l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f45175b = obj;
            this.f45177d |= Integer.MIN_VALUE;
            return ListenNowViewModel.this.onSocialOnboardingStatusChanged(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel$reload$1", f = "ListenNowViewModel.kt", l = {BR.softKeyboardHeight}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45178a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f45180c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(boolean z10, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f45180c = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ListenNowViewModel.this.new m(this.f45180c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f45178a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f45178a = 1;
                if (ListenNowViewModel.this.loadUserSocialProfile(this.f45180c, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenNowViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.mMediaApi = p020ai.l.b(new C4084u(1));
        this.mRecommendationsResult = p020ai.l.b(new C1132k(4));
        this.mRecommendationsSources = new LinkedHashSet();
        this.mUserProfileResult = p020ai.l.b(new F7.l(this, 7));
        this.mInflectionPtsResult = p020ai.l.b(new com.apple.android.music.collection.mediaapi.viewmodel.x(1));
        this.mUpsellBannerResult = p020ai.l.b(new V0(2));
        this.mCompDisposableDelegate = p020ai.l.b(new Ua.Q(2));
        this.mEpoxyBundle = p020ai.l.b(new Ua.S(4));
        this.localMLArtworkURLCache = new LinkedHashMap();
        this.socialJob = C1699g.c(c0.a(this), null, null, new a(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean canLoadContent() {
        p144gc.d dVarD = p144gc.d.d();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        dVarD.getClass();
        boolean zF = p144gc.d.f(contextA);
        boolean useCellularData = MediaPlaybackPreferences.getInstance().getUseCellularData(AppleMusicApplication.a.a());
        if (!zF) {
            return false;
        }
        if (useCellularData) {
            return true;
        }
        p144gc.d.d().getClass();
        return p144gc.d.g();
    }

    private final Ah.a getMCompDisposable() {
        return this.mCompDisposableDelegate.getValue();
    }

    private final Bundle getMEpoxyBundle() {
        return (Bundle) this.mEpoxyBundle.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<T0<Map<String, InflectionPoints>>> getMInflectionPtsResult() {
        return (MutableLiveData) this.mInflectionPtsResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC6589a getMMediaApi() {
        return (InterfaceC6589a) this.mMediaApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediatorLiveData<T0<List<Recommendation>>> getMRecommendationsResult() {
        return (MediatorLiveData) this.mRecommendationsResult.getValue();
    }

    private final MutableLiveData<T0<R7.a<w0>>> getMUpsellBannerResult() {
        return (MutableLiveData) this.mUpsellBannerResult.getValue();
    }

    private final androidx.lifecycle.H<T0<SocialProfile>> getMUserProfileResult() {
        return (androidx.lifecycle.H) this.mUserProfileResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object loadUserSocialProfile(boolean z10, Continuation<? super Unit> continuation) {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i10 = fVar.f45159e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f45159e = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objG = fVar.f45157c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = fVar.f45159e;
        try {
            if (i11 == 0) {
                p020ai.r.b(objG);
                fVar.f45155a = this;
                fVar.f45156b = z10;
                fVar.f45159e = 1;
                objG = p202ja.T0.g(fVar);
                if (objG == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = fVar.f45156b;
                this = fVar.f45155a;
                p020ai.r.b(objG);
            }
            if (!((Boolean) objG).booleanValue()) {
                return Unit.f62964a;
            }
            e eVar = new e(Nj.D.a.f13561a);
            p413u3.a aVarA = c0.a(this);
            Xj.c cVar = Y.f13596a;
            C1699g.c(aVarA, Xj.b.f26480b.plus(eVar), null, new g(z10, null), 2);
            return Unit.f62964a;
        } catch (IOException unused) {
            return Unit.f62964a;
        }
    }

    public static /* synthetic */ Object loadUserSocialProfile$default(ListenNowViewModel listenNowViewModel, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return listenNowViewModel.loadUserSocialProfile(z10, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ah.a mCompDisposableDelegate$lambda$6() {
        return new Ah.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle mEpoxyBundle_delegate$lambda$7() {
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mInflectionPtsResult_delegate$lambda$4() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC6589a mMediaApi_delegate$lambda$0() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediatorLiveData mRecommendationsResult_delegate$lambda$1() {
        return new MediatorLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mUpsellBannerResult_delegate$lambda$5() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.H mUserProfileResult_delegate$lambda$3(ListenNowViewModel listenNowViewModel) {
        C1699g.c(c0.a(listenNowViewModel), null, null, listenNowViewModel.new j(null), 3);
        Xa.q.f26161a.getClass();
        return C2916n.b(new k(Xa.q.f26165e), c0.a(listenNowViewModel).f76407a, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0057, code lost:
    
        if (r5.loadUserSocialProfile(true, r0) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onSocialOnboardingStatusChanged(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.listennow.ListenNowViewModel.l
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.listennow.ListenNowViewModel$l r0 = (com.apple.android.music.listennow.ListenNowViewModel.l) r0
            int r1 = r0.f45177d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f45177d = r1
            goto L18
        L13:
            com.apple.android.music.listennow.ListenNowViewModel$l r0 = new com.apple.android.music.listennow.ListenNowViewModel$l
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f45175b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f45177d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r6)
            goto L5a
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            com.apple.android.music.listennow.ListenNowViewModel r5 = r0.f45174a
            p020ai.r.b(r6)     // Catch: java.io.IOException -> L7a
            goto L46
        L38:
            p020ai.r.b(r6)
            r0.f45174a = r5     // Catch: java.io.IOException -> L7a
            r0.f45177d = r4     // Catch: java.io.IOException -> L7a
            java.lang.Object r6 = p202ja.T0.g(r0)     // Catch: java.io.IOException -> L7a
            if (r6 != r1) goto L46
            goto L59
        L46:
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.io.IOException -> L7a
            boolean r6 = r6.booleanValue()     // Catch: java.io.IOException -> L7a
            r2 = 0
            if (r6 == 0) goto L5d
            r0.f45174a = r2
            r0.f45177d = r3
            java.lang.Object r5 = r5.loadUserSocialProfile(r4, r0)
            if (r5 != r1) goto L5a
        L59:
            return r1
        L5a:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L5d:
            androidx.lifecycle.H r5 = r5.getMUserProfileResult()
            java.lang.Object r5 = r5.getValue()
            com.apple.android.music.common.T0 r5 = (com.apple.android.music.common.T0) r5
            if (r5 == 0) goto L6e
            T r5 = r5.f40704c
            r2 = r5
            com.apple.android.music.mediaapi.models.SocialProfile r2 = (com.apple.android.music.mediaapi.models.SocialProfile) r2
        L6e:
            if (r2 == 0) goto L77
            Xa.q r5 = Xa.q.f26161a
            r5.getClass()
            Xa.q.f26167g = r4
        L77:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L7a:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.listennow.ListenNowViewModel.onSocialOnboardingStatusChanged(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ah.b refreshForUpsellBanner$lambda$14(ListenNowViewModel listenNowViewModel) {
        Q7.n.a aVar = Q7.n.f15730a;
        T0<R7.a<w0>> value = listenNowViewModel.getMUpsellBannerResult().getValue();
        R7.a<w0> aVar2 = value != null ? value.f40704c : null;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        aVar.getClass();
        Q7.n.a.a(aVar2, contextA);
        Ah.e eVarD = Q7.n.a.d(ListenNowFragment.f45070d0, listenNowViewModel.getMUpsellBannerResult());
        listenNowViewModel.getMCompDisposable().c(eVarD);
        return eVarD;
    }

    public final androidx.lifecycle.H<T0<Map<String, InflectionPoints>>> getLiveEventInflectionPointsLiveResult() {
        return getMInflectionPtsResult();
    }

    public final Map<Pair<Integer, Long>, String[]> getLocalMLArtworkURLCache() {
        return this.localMLArtworkURLCache;
    }

    public final androidx.lifecycle.H<T0<List<Recommendation>>> getRecommendationsLiveResult() {
        return getMRecommendationsResult();
    }

    public final androidx.lifecycle.H<T0<R7.a<w0>>> getUpsellBannerLiveResult() {
        return getMUpsellBannerResult();
    }

    public final androidx.lifecycle.H<T0<SocialProfile>> getUserSocialProfileLiveResult() {
        return getMUserProfileResult();
    }

    public final void invalidateLiveEventInflectionPoints(String id2) {
        Map<String, InflectionPoints> map;
        kotlin.jvm.internal.l.g(id2, "id");
        T0<Map<String, InflectionPoints>> value = getMInflectionPtsResult().getValue();
        if (value == null || (map = value.f40704c) == null) {
            return;
        }
        InflectionPoints inflectionPoints = map.get(id2);
        if (inflectionPoints != null) {
            inflectionPoints.invalidate();
        }
        Objects.toString(map.get(id2));
    }

    public final androidx.lifecycle.H<T0<List<Recommendation>>> loadRecommendations(boolean forceEvictCache) {
        C1699g.c(c0.a(this), new c(this), null, new d(this, forceEvictCache, null), 2);
        return getMRecommendationsResult();
    }

    public final void lookupInflectionPoints(Collection<String> ids) {
        kotlin.jvm.internal.l.g(ids, "ids");
        h hVar = new h(this);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(hVar), null, new i(ids, null), 2);
    }

    public final void notifyRecommendationsUpdated() {
        getMRecommendationsResult().postValue(getMRecommendationsResult().getValue());
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        Iterator<androidx.lifecycle.H<MediaApiResponse>> it = this.mRecommendationsSources.iterator();
        while (it.hasNext()) {
            getMRecommendationsResult().removeSource((androidx.lifecycle.H) it.next());
            it.remove();
        }
        if (this.mCompDisposableDelegate.isInitialized()) {
            getMCompDisposable().d();
        }
        this.localMLArtworkURLCache.clear();
        InterfaceC1721r0 interfaceC1721r0 = this.socialJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.socialJob = null;
    }

    public final void onRestoreInstanceState(ListenNowEpoxyController epoxyCtrl) {
        if (!getMEpoxyBundle().containsKey("saved_state_view_holders") || epoxyCtrl == null) {
            return;
        }
        epoxyCtrl.onRestoreInstanceState(getMEpoxyBundle());
    }

    public final void onSaveInstanceState(ListenNowEpoxyController epoxyCtrl) {
        if (epoxyCtrl != null) {
            epoxyCtrl.onSaveInstanceState(getMEpoxyBundle());
        }
    }

    public final void refreshForUpsellBanner(androidx.lifecycle.C owner) {
        kotlin.jvm.internal.l.g(owner, "owner");
        C1131j c1131j = new C1131j(this, 6);
        Q7.n.a aVar = Q7.n.f15730a;
        BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
        T0<R7.a<w0>> value = getMUpsellBannerResult().getValue();
        R7.a<w0> aVar2 = value != null ? value.f40704c : null;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        aVar.getClass();
        Q7.n.a.c(bannerTargetLocation, aVar2, c1131j, owner, contextA);
    }

    public final void reload(boolean forceEvictCache) {
        loadRecommendations(forceEvictCache);
        C1699g.c(c0.a(this), null, null, new m(forceEvictCache, null), 3);
    }
}
