package com.apple.android.music.listennow;

import ai.C8535l;
import ai.C8541r;
import ai.C8543t;
import ai.InterfaceC8534k;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import bi.C10075n;
import bi.C10086y;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C15357u;
import com.apple.android.music.collection.mediaapi.viewmodel.C11170x;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.library3.C12947Q0;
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
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.viewmodel.EnumC15618e;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19981l;
import p017Ah.C0135a;
import p017Ah.C0139e;
import p017Ah.InterfaceC0136b;
import p116F7.C1327j;
import p116F7.C1328k;
import p116F7.C1329l;
import p129G.C1477b;
import p212K.C2983V0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p324P9.C4589a;
import p324P9.C4594f;
import p343Q7.C4755n;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4879n0;
import p355Qj.InterfaceC4899x0;
import p364R7.C5034a;
import p429Ua.C6692Q;
import p429Ua.C6693S;
import p487Xa.C7768q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p658gc.C18715d;
import p712ja.C19403T0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0010\u0011\n\u0002\b\f\b\u0007\u0018\u0000 i2\u00020\u0001:\u0001jB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0\t¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\t¢\u0006\u0004\b\u0010\u0010\u000eJ!\u0010\u0013\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00110\n0\t¢\u0006\u0004\b\u0013\u0010\u000eJ%\u0010\u0017\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00140\n0\t¢\u0006\u0004\b\u0017\u0010\u000eJ\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001f\u0010\u001eJ'\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0\t2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020\u00062\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00150$¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0006¢\u0006\u0004\b.\u0010\bJ\u001a\u00100\u001a\u00020\u00062\b\b\u0002\u0010/\u001a\u00020 H\u0082@¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020 H\u0002¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R-\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010;\u001a\u0004\bA\u0010BR\"\u0010F\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010E0\t0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR'\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010;\u001a\u0004\bI\u0010\u000eR3\u0010O\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00140\n0K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010;\u001a\u0004\bM\u0010NR/\u0010R\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00110\n0K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010;\u001a\u0004\bQ\u0010NR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020T0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010;R\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010;\u001a\u0004\bX\u0010YR7\u0010`\u001a\"\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020]\u0012\u0006\u0012\u0004\u0018\u00010^0\\\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150_0[8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001b\u0010h\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\bd\u0010e*\u0004\bf\u0010g¨\u0006k"}, m26487d2 = {"Lcom/apple/android/music/listennow/ListenNowViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "getRecommendationsLiveResult", "()Landroidx/lifecycle/H;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "getUserSocialProfileLiveResult", "LR7/a;", "Lcom/apple/android/music/common/w0;", "getUpsellBannerLiveResult", "", "", "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;", "getLiveEventInflectionPointsLiveResult", "id", "invalidateLiveEventInflectionPoints", "(Ljava/lang/String;)V", "Lcom/apple/android/music/listennow/ListenNowEpoxyController;", "epoxyCtrl", "onSaveInstanceState", "(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V", "onRestoreInstanceState", "", "forceEvictCache", "loadRecommendations", "(Z)Landroidx/lifecycle/H;", "", "ids", "lookupInflectionPoints", "(Ljava/util/Collection;)V", "Landroidx/lifecycle/C;", "owner", "refreshForUpsellBanner", "(Landroidx/lifecycle/C;)V", "reload", "(Z)V", "notifyRecommendationsUpdated", "forceRefresh", "loadUserSocialProfile", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "canLoadContent", "()Z", "onSocialOnboardingStatusChanged", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LNj/r0;", "socialJob", "LNj/r0;", "Lw9/a;", "mMediaApi$delegate", "Lai/k;", "getMMediaApi", "()Lw9/a;", "mMediaApi", "Landroidx/lifecycle/MediatorLiveData;", "mRecommendationsResult$delegate", "getMRecommendationsResult", "()Landroidx/lifecycle/MediatorLiveData;", "mRecommendationsResult", "", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "mRecommendationsSources", "Ljava/util/Set;", "mUserProfileResult$delegate", "getMUserProfileResult", "mUserProfileResult", "Landroidx/lifecycle/MutableLiveData;", "mInflectionPtsResult$delegate", "getMInflectionPtsResult", "()Landroidx/lifecycle/MutableLiveData;", "mInflectionPtsResult", "mUpsellBannerResult$delegate", "getMUpsellBannerResult", "mUpsellBannerResult", "Lai/k;", "LAh/a;", "mCompDisposableDelegate", "Landroid/os/Bundle;", "mEpoxyBundle$delegate", "getMEpoxyBundle", "()Landroid/os/Bundle;", "mEpoxyBundle", "", "Lkotlin/Pair;", "", "", "", "localMLArtworkURLCache", "Ljava/util/Map;", "getLocalMLArtworkURLCache", "()Ljava/util/Map;", "getMCompDisposable", "()LAh/a;", "getMCompDisposable$delegate", "(Lcom/apple/android/music/listennow/ListenNowViewModel;)Ljava/lang/Object;", "mCompDisposable", "Companion", "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ListenNowViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "ListenNowViewModel";
    private final Map<Pair<Integer, Long>, String[]> localMLArtworkURLCache;
    private final InterfaceC8534k<C0135a> mCompDisposableDelegate;

    /* JADX INFO: renamed from: mEpoxyBundle$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mEpoxyBundle;

    /* JADX INFO: renamed from: mInflectionPtsResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mInflectionPtsResult;

    /* JADX INFO: renamed from: mMediaApi$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mMediaApi;

    /* JADX INFO: renamed from: mRecommendationsResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mRecommendationsResult;
    private final Set<AbstractC9138H<MediaApiResponse>> mRecommendationsSources;

    /* JADX INFO: renamed from: mUpsellBannerResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mUpsellBannerResult;

    /* JADX INFO: renamed from: mUserProfileResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mUserProfileResult;
    private InterfaceC4124r0 socialJob;

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.listennow.ListenNowViewModel$1", m24904f = "ListenNowViewModel.kt", m24905l = {113}, m24906m = "invokeSuspend")
    public static final class C13154a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f46374a;

        /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.listennow.ListenNowViewModel$1$2", m24904f = "ListenNowViewModel.kt", m24905l = {114}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<C4589a, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f46376a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ListenNowViewModel f46377b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ListenNowViewModel listenNowViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f46377b = listenNowViewModel;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f46377b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(C4589a c4589a, Continuation<? super Unit> continuation) {
                return ((a) create(c4589a, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f46376a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f46376a = 1;
                    if (this.f46377b.onSocialOnboardingStatusChanged(this) == enumC18475a) {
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

        /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC4864g<C4589a> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4879n0 f46378a;

            /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$a$b$a */
            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4866h f46379a;

                /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$a$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @InterfaceC18777e(m24903c = "com.apple.android.music.listennow.ListenNowViewModel$1$invokeSuspend$$inlined$filter$1$2", m24904f = "ListenNowViewModel.kt", m24905l = {50}, m24906m = "emit")
                public static final class C26172a extends AbstractC18775c {

                    /* JADX INFO: renamed from: a */
                    public /* synthetic */ Object f46380a;

                    /* JADX INFO: renamed from: b */
                    public int f46381b;

                    public C26172a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // gi.AbstractC18773a
                    public final Object invokeSuspend(Object obj) {
                        this.f46380a = obj;
                        this.f46381b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC4866h interfaceC4866h) {
                    this.f46379a = interfaceC4866h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    C26172a c26172a;
                    if (continuation instanceof C26172a) {
                        c26172a = (C26172a) continuation;
                        int i10 = c26172a.f46381b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c26172a.f46381b = i10 - Integer.MIN_VALUE;
                        } else {
                            c26172a = new C26172a(continuation);
                        }
                    } else {
                        c26172a = new C26172a(continuation);
                    }
                    Object obj2 = c26172a.f46380a;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i11 = c26172a.f46381b;
                    if (i11 == 0) {
                        C8541r.m11034b(obj2);
                        if (((C4589a) obj).f15516a == EnumC15618e.SOCIAL_ONBOARDED_CHANGED) {
                            c26172a.f46381b = 1;
                            if (this.f46379a.emit(obj, c26172a) == enumC18475a) {
                                return enumC18475a;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj2);
                    }
                    return Unit.f64582a;
                }
            }

            public b(InterfaceC4879n0 interfaceC4879n0) {
                this.f46378a = interfaceC4879n0;
            }

            @Override // p355Qj.InterfaceC4864g
            public final Object collect(InterfaceC4866h<? super C4589a> interfaceC4866h, Continuation continuation) {
                Object objCollect = this.f46378a.collect(new a(interfaceC4866h), continuation);
                return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
            }
        }

        public C13154a(Continuation<? super C13154a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ListenNowViewModel.this.new C13154a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13154a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f46374a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4594f.f15522a.getClass();
                b bVar = new b(C4594f.f15531j);
                a aVar = new a(ListenNowViewModel.this, null);
                this.f46374a = 1;
                if (C12947Q0.m16681k(bVar, aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13156c extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ListenNowViewModel f46383a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C13156c(ListenNowViewModel listenNowViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f46383a = listenNowViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = ListenNowViewModel.TAG;
            ListenNowViewModel listenNowViewModel = this.f46383a;
            listenNowViewModel.getMRecommendationsResult().postValue(new C11590T0(listenNowViewModel.canLoadContent() ? EnumC11592U0.FAIL : EnumC11592U0.NETWORK_FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.listennow.ListenNowViewModel$loadRecommendations$1", m24904f = "ListenNowViewModel.kt", m24905l = {C13449BR.isFirst}, m24906m = "invokeSuspend")
    public static final class C13157d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public MediaApiQueryCmd.Builder f46384a;

        /* JADX INFO: renamed from: b */
        public int f46385b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f46386c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f46387d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ListenNowViewModel f46388e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13157d(ListenNowViewModel listenNowViewModel, boolean z10, Continuation continuation) {
            super(2, continuation);
            this.f46387d = z10;
            this.f46388e = listenNowViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13157d c13157d = new C13157d(this.f46388e, this.f46387d, continuation);
            c13157d.f46386c = obj;
            return c13157d;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13157d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            final InterfaceC4052G interfaceC4052G;
            MediaApiQueryCmd.Builder builder;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f46385b;
            int i11 = 1;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                interfaceC4052G = (InterfaceC4052G) this.f46386c;
                MediaApiQueryCmd.Builder builderWithMergeStrategy = new MediaApiQueryCmd.Builder().forEntity(new Recommendation(null, "listen-now", i11, 0 == true ? 1 : 0)).withSources(C1477b.m2539m(new Integer(1))).withMergeStrategy(C1477b.m2539m(new Integer(8)));
                C8543t c8543t = RecommendationHelper.f46428c;
                RecommendationHelper recommendationHelperM16859a = RecommendationHelper.C13173b.m16859a();
                this.f46386c = interfaceC4052G;
                this.f46384a = builderWithMergeStrategy;
                this.f46385b = 1;
                Serializable serializableM16857b = recommendationHelperM16859a.m16857b(this);
                if (serializableM16857b == enumC18475a) {
                    return enumC18475a;
                }
                builder = builderWithMergeStrategy;
                obj = serializableM16857b;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                builder = this.f46384a;
                interfaceC4052G = (InterfaceC4052G) this.f46386c;
                C8541r.m11034b(obj);
            }
            MediaApiQueryCmd.Builder builderShouldEmitExpiredResponse = builder.withUrlQueryParams((Map) obj).shouldEmitExpiredResponse(true);
            boolean z10 = this.f46387d;
            MediaApiQueryCmd mediaApiQueryCmdBuild = builderShouldEmitExpiredResponse.ignoreCache(z10).forceRefresh(z10).build();
            String unused = ListenNowViewModel.TAG;
            final AbstractC9138H<MediaApiResponse> abstractC9138HQueryEntity = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(mediaApiQueryCmdBuild);
            final ListenNowViewModel listenNowViewModel = this.f46388e;
            listenNowViewModel.mRecommendationsSources.add(abstractC9138HQueryEntity);
            listenNowViewModel.getMRecommendationsResult().addSource(abstractC9138HQueryEntity, new ListenNowViewModel$sam$androidx_lifecycle_Observer$0(new InterfaceC21233l() { // from class: com.apple.android.music.listennow.V
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj2) {
                    Error[] errors;
                    Error error;
                    Error[] errors2;
                    MediaEntity[] data;
                    MediaApiResponse mediaApiResponse = (MediaApiResponse) obj2;
                    ListenNowViewModel listenNowViewModel2 = listenNowViewModel;
                    if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
                        Exception exc = new Exception("Unable to find Recommendations in the response: " + (mediaApiResponse != null ? mediaApiResponse.getData() : null) + "   Error: " + ((mediaApiResponse == null || (errors2 = mediaApiResponse.getErrors()) == null) ? null : (Error) C10075n.m14359S(errors2)));
                        String unused2 = ListenNowViewModel.TAG;
                        exc.getMessage();
                        if (mediaApiResponse == null || (errors = mediaApiResponse.getErrors()) == null || (error = (Error) C10075n.m14359S(errors)) == null) {
                            listenNowViewModel2.getMRecommendationsResult().postValue(new C11590T0(listenNowViewModel2.canLoadContent() ? EnumC11592U0.FAIL : EnumC11592U0.NETWORK_FAIL, null, exc));
                        } else {
                            Integer status = error.getStatus();
                            listenNowViewModel2.getMRecommendationsResult().postValue(new C11590T0(((status != null && status.intValue() == 500) || (status != null && status.intValue() == 408) || (status != null && status.intValue() == 504)) ? EnumC11592U0.FAIL_RETRY_SUGGESTED : EnumC11592U0.FAIL, null, exc));
                        }
                    } else {
                        String unused3 = ListenNowViewModel.TAG;
                        ArrayList arrayList = new ArrayList(data.length);
                        for (MediaEntity mediaEntity : data) {
                            C19981l.m26523e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Recommendation");
                            Recommendation recommendation = (Recommendation) mediaEntity;
                            if (Recommendation.AttributeKind.RECENTLY_PLAYED.equals(recommendation.getRecommendationKind())) {
                                String unused4 = ListenNowViewModel.TAG;
                                recommendation.getId();
                                C8543t c8543t2 = RecommendationHelper.f46428c;
                                RecommendationHelper.C13173b.m16859a().f46429a = recommendation.getId();
                            }
                            arrayList.add(recommendation);
                        }
                        if (arrayList.isEmpty()) {
                            Meta meta = mediaApiResponse.getMeta();
                            if (Meta.Account.ONBOARDING_REQUIRED.equals(meta != null ? meta.getAccount() : null)) {
                                listenNowViewModel2.getMRecommendationsResult().postValue(new C11590T0(EnumC11592U0.NONE, null, new C13178W(Meta.Account.ONBOARDING_REQUIRED)));
                            } else {
                                Throwable th2 = new Throwable("Recommendations response is empty!");
                                String unused5 = ListenNowViewModel.TAG;
                                listenNowViewModel2.getMRecommendationsResult().postValue(new C11590T0(EnumC11592U0.FAIL_RETRY_SUGGESTED, null, th2));
                            }
                        } else {
                            listenNowViewModel2.getMRecommendationsResult().postValue(new C11590T0(EnumC11592U0.SUCCESS, arrayList, null));
                        }
                    }
                    if (mediaApiResponse != null && mediaApiResponse.isCommandCompleted()) {
                        MediatorLiveData mRecommendationsResult = listenNowViewModel2.getMRecommendationsResult();
                        AbstractC9138H abstractC9138H = abstractC9138HQueryEntity;
                        mRecommendationsResult.removeSource(abstractC9138H);
                        listenNowViewModel2.mRecommendationsSources.remove(abstractC9138H);
                    }
                    return Unit.f64582a;
                }
            }));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13158e extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = ListenNowViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.listennow.ListenNowViewModel", m24904f = "ListenNowViewModel.kt", m24905l = {316}, m24906m = "loadUserSocialProfile")
    public static final class C13159f extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public ListenNowViewModel f46389a;

        /* JADX INFO: renamed from: b */
        public boolean f46390b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f46391c;

        /* JADX INFO: renamed from: e */
        public int f46393e;

        public C13159f(Continuation<? super C13159f> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f46391c = obj;
            this.f46393e |= Integer.MIN_VALUE;
            return ListenNowViewModel.this.loadUserSocialProfile(false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.listennow.ListenNowViewModel$loadUserSocialProfile$2", m24904f = "ListenNowViewModel.kt", m24905l = {330}, m24906m = "invokeSuspend")
    public static final class C13160g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f46394a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f46395b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f46396c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13160g(boolean z10, Continuation<? super C13160g> continuation) {
            super(2, continuation);
            this.f46396c = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13160g c13160g = new C13160g(this.f46396c, continuation);
            c13160g.f46395b = obj;
            return c13160g;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13160g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f46394a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19981l.m26525g((InterfaceC4052G) this.f46395b, "<this>");
                C7768q c7768q = C7768q.f26510a;
                this.f46394a = 1;
                if (c7768q.m10246b(this.f46396c, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13161h extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ListenNowViewModel f46397a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C13161h(ListenNowViewModel listenNowViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f46397a = listenNowViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = ListenNowViewModel.TAG;
            this.f46397a.getMInflectionPtsResult().postValue(new C11590T0(EnumC11592U0.FAIL, C10086y.f36820a, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.listennow.ListenNowViewModel$lookupInflectionPoints$1", m24904f = "ListenNowViewModel.kt", m24905l = {C13449BR.querySummarizationText}, m24906m = "invokeSuspend")
    public static final class C13162i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f46398a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Collection<String> f46400c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13162i(Collection<String> collection, Continuation<? super C13162i> continuation) {
            super(2, continuation);
            this.f46400c = collection;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ListenNowViewModel.this.new C13162i(this.f46400c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13162i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            Meta meta;
            InflectionPoints inflectionPoints;
            Map map;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f46398a;
            ListenNowViewModel listenNowViewModel = ListenNowViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a mMediaApi = listenNowViewModel.getMMediaApi();
                this.f46398a = 1;
                obj = mMediaApi.mo30611g0(this.f46400c, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C11590T0 c11590t0 = (C11590T0) listenNowViewModel.getMInflectionPtsResult().getValue();
            if (c11590t0 != null && (map = (Map) c11590t0.f41892c) != null) {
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
            listenNowViewModel.getMInflectionPtsResult().postValue(new C11590T0(EnumC11592U0.SUCCESS, linkedHashMap, null));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.listennow.ListenNowViewModel$mUserProfileResult$2$1", m24904f = "ListenNowViewModel.kt", m24905l = {77}, m24906m = "invokeSuspend")
    public static final class C13163j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f46401a;

        public C13163j(Continuation<? super C13163j> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ListenNowViewModel.this.new C13163j(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13163j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f46401a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f46401a = 1;
                if (ListenNowViewModel.loadUserSocialProfile$default(ListenNowViewModel.this, false, this, 1, null) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13164k implements InterfaceC4864g<C11590T0<SocialProfile>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4899x0 f46403a;

        /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$k$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4866h f46404a;

            /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.listennow.ListenNowViewModel$mUserProfileResult_delegate$lambda$3$$inlined$map$1$2", m24904f = "ListenNowViewModel.kt", m24905l = {50}, m24906m = "emit")
            public static final class C26173a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f46405a;

                /* JADX INFO: renamed from: b */
                public int f46406b;

                public C26173a(Continuation continuation) {
                    super(continuation);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f46405a = obj;
                    this.f46406b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC4866h interfaceC4866h) {
                this.f46404a = interfaceC4866h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C26173a c26173a;
                if (continuation instanceof C26173a) {
                    c26173a = (C26173a) continuation;
                    int i10 = c26173a.f46406b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c26173a.f46406b = i10 - Integer.MIN_VALUE;
                    } else {
                        c26173a = new C26173a(continuation);
                    }
                } else {
                    c26173a = new C26173a(continuation);
                }
                Object obj2 = c26173a.f46405a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = c26173a.f46406b;
                if (i11 == 0) {
                    C8541r.m11034b(obj2);
                    C11590T0 c11590t0 = new C11590T0(EnumC11592U0.SUCCESS, (PersonalSocialProfile) obj, null);
                    c26173a.f46406b = 1;
                    if (this.f46404a.emit(c11590t0, c26173a) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj2);
                }
                return Unit.f64582a;
            }
        }

        public C13164k(InterfaceC4899x0 interfaceC4899x0) {
            this.f46403a = interfaceC4899x0;
        }

        @Override // p355Qj.InterfaceC4864g
        public final Object collect(InterfaceC4866h<? super C11590T0<SocialProfile>> interfaceC4866h, Continuation continuation) {
            Object objCollect = this.f46403a.collect(new a(interfaceC4866h), continuation);
            return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.listennow.ListenNowViewModel", m24904f = "ListenNowViewModel.kt", m24905l = {C13449BR.thumbnailImageUrl, C13449BR.topBody}, m24906m = "onSocialOnboardingStatusChanged")
    public static final class C13165l extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public ListenNowViewModel f46408a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f46409b;

        /* JADX INFO: renamed from: d */
        public int f46411d;

        public C13165l(Continuation<? super C13165l> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f46409b = obj;
            this.f46411d |= Integer.MIN_VALUE;
            return ListenNowViewModel.this.onSocialOnboardingStatusChanged(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$m */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.listennow.ListenNowViewModel$reload$1", m24904f = "ListenNowViewModel.kt", m24905l = {C13449BR.softKeyboardHeight}, m24906m = "invokeSuspend")
    public static final class C13166m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f46412a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f46414c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13166m(boolean z10, Continuation<? super C13166m> continuation) {
            super(2, continuation);
            this.f46414c = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ListenNowViewModel.this.new C13166m(this.f46414c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13166m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f46412a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f46412a = 1;
                if (ListenNowViewModel.this.loadUserSocialProfile(this.f46414c, this) == enumC18475a) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenNowViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.mMediaApi = C8535l.m11031b(new C15357u(1));
        this.mRecommendationsResult = C8535l.m11031b(new C1328k(4));
        this.mRecommendationsSources = new LinkedHashSet();
        this.mUserProfileResult = C8535l.m11031b(new C1329l(this, 7));
        this.mInflectionPtsResult = C8535l.m11031b(new C11170x(1));
        this.mUpsellBannerResult = C8535l.m11031b(new C2983V0(2));
        this.mCompDisposableDelegate = C8535l.m11031b(new C6692Q(2));
        this.mEpoxyBundle = C8535l.m11031b(new C6693S(4));
        this.localMLArtworkURLCache = new LinkedHashMap();
        this.socialJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C13154a(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean canLoadContent() {
        C18715d c18715dM24829d = C18715d.m24829d();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        c18715dM24829d.getClass();
        boolean zM24831f = C18715d.m24831f(contextM15193a);
        boolean useCellularData = MediaPlaybackPreferences.getInstance().getUseCellularData(AppleMusicApplication.C10541a.m15193a());
        if (!zM24831f) {
            return false;
        }
        if (useCellularData) {
            return true;
        }
        C18715d.m24829d().getClass();
        return C18715d.m24832g();
    }

    private final C0135a getMCompDisposable() {
        return this.mCompDisposableDelegate.getValue();
    }

    private final Bundle getMEpoxyBundle() {
        return (Bundle) this.mEpoxyBundle.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<C11590T0<Map<String, InflectionPoints>>> getMInflectionPtsResult() {
        return (MutableLiveData) this.mInflectionPtsResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC24474a getMMediaApi() {
        return (InterfaceC24474a) this.mMediaApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediatorLiveData<C11590T0<List<Recommendation>>> getMRecommendationsResult() {
        return (MediatorLiveData) this.mRecommendationsResult.getValue();
    }

    private final MutableLiveData<C11590T0<C5034a<C12174w0>>> getMUpsellBannerResult() {
        return (MutableLiveData) this.mUpsellBannerResult.getValue();
    }

    private final AbstractC9138H<C11590T0<SocialProfile>> getMUserProfileResult() {
        return (AbstractC9138H) this.mUserProfileResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object loadUserSocialProfile(boolean z10, Continuation<? super Unit> continuation) {
        C13159f c13159f;
        if (continuation instanceof C13159f) {
            c13159f = (C13159f) continuation;
            int i10 = c13159f.f46393e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c13159f.f46393e = i10 - Integer.MIN_VALUE;
            } else {
                c13159f = new C13159f(continuation);
            }
        } else {
            c13159f = new C13159f(continuation);
        }
        Object objM25719g = c13159f.f46391c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c13159f.f46393e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM25719g);
                c13159f.f46389a = this;
                c13159f.f46390b = z10;
                c13159f.f46393e = 1;
                objM25719g = C19403T0.m25719g(c13159f);
                if (objM25719g == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = c13159f.f46390b;
                this = c13159f.f46389a;
                C8541r.m11034b(objM25719g);
            }
            if (!((Boolean) objM25719g).booleanValue()) {
                return Unit.f64582a;
            }
            C13158e c13158e = new C13158e(InterfaceC4046D.a.f13735a);
            C23408a c23408aM12808a = C9161c0.m12808a(this);
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c13158e), null, new C13160g(z10, null), 2);
            return Unit.f64582a;
        } catch (IOException unused) {
            return Unit.f64582a;
        }
    }

    public static /* synthetic */ Object loadUserSocialProfile$default(ListenNowViewModel listenNowViewModel, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return listenNowViewModel.loadUserSocialProfile(z10, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0135a mCompDisposableDelegate$lambda$6() {
        return new C0135a();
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
    public static final InterfaceC24474a mMediaApi_delegate$lambda$0() {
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
    public static final AbstractC9138H mUserProfileResult_delegate$lambda$3(ListenNowViewModel listenNowViewModel) {
        C4101g.m6221c(C9161c0.m12808a(listenNowViewModel), null, null, listenNowViewModel.new C13163j(null), 3);
        C7768q.f26510a.getClass();
        return C9180n.m12819b(new C13164k(C7768q.f26514e), C9161c0.m12808a(listenNowViewModel).f78153a, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0057, code lost:
    
        if (r5.loadUserSocialProfile(true, r0) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onSocialOnboardingStatusChanged(Continuation<? super Unit> continuation) {
        C13165l c13165l;
        if (continuation instanceof C13165l) {
            c13165l = (C13165l) continuation;
            int i10 = c13165l.f46411d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c13165l.f46411d = i10 - Integer.MIN_VALUE;
            } else {
                c13165l = new C13165l(continuation);
            }
        } else {
            c13165l = new C13165l(continuation);
        }
        Object objM25719g = c13165l.f46409b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c13165l.f46411d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM25719g);
                c13165l.f46408a = this;
                c13165l.f46411d = 1;
                objM25719g = C19403T0.m25719g(c13165l);
                if (objM25719g == enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                this = c13165l.f46408a;
                C8541r.m11034b(objM25719g);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM25719g);
            }
            return Unit.f64582a;
            if (!((Boolean) objM25719g).booleanValue()) {
                C11590T0<SocialProfile> value = this.getMUserProfileResult().getValue();
                if ((value != null ? value.f41892c : null) != null) {
                    C7768q.f26510a.getClass();
                    C7768q.f26516g = true;
                }
                return Unit.f64582a;
            }
            c13165l.f46408a = null;
            c13165l.f46411d = 2;
        } catch (IOException unused) {
            return Unit.f64582a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC0136b refreshForUpsellBanner$lambda$14(ListenNowViewModel listenNowViewModel) {
        C4755n.a aVar = C4755n.f15926a;
        C11590T0<C5034a<C12174w0>> value = listenNowViewModel.getMUpsellBannerResult().getValue();
        C5034a<C12174w0> c5034a = value != null ? value.f41892c : null;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        aVar.getClass();
        C4755n.a.m7035a(c5034a, contextM15193a);
        C0139e c0139eM7037d = C4755n.a.m7037d(ListenNowFragment.f46303d0, listenNowViewModel.getMUpsellBannerResult());
        listenNowViewModel.getMCompDisposable().mo316c(c0139eM7037d);
        return c0139eM7037d;
    }

    public final AbstractC9138H<C11590T0<Map<String, InflectionPoints>>> getLiveEventInflectionPointsLiveResult() {
        return getMInflectionPtsResult();
    }

    public final Map<Pair<Integer, Long>, String[]> getLocalMLArtworkURLCache() {
        return this.localMLArtworkURLCache;
    }

    public final AbstractC9138H<C11590T0<List<Recommendation>>> getRecommendationsLiveResult() {
        return getMRecommendationsResult();
    }

    public final AbstractC9138H<C11590T0<C5034a<C12174w0>>> getUpsellBannerLiveResult() {
        return getMUpsellBannerResult();
    }

    public final AbstractC9138H<C11590T0<SocialProfile>> getUserSocialProfileLiveResult() {
        return getMUserProfileResult();
    }

    public final void invalidateLiveEventInflectionPoints(String id2) {
        Map<String, InflectionPoints> map;
        C19981l.m26525g(id2, "id");
        C11590T0<Map<String, InflectionPoints>> value = getMInflectionPtsResult().getValue();
        if (value == null || (map = value.f41892c) == null) {
            return;
        }
        InflectionPoints inflectionPoints = map.get(id2);
        if (inflectionPoints != null) {
            inflectionPoints.invalidate();
        }
        Objects.toString(map.get(id2));
    }

    public final AbstractC9138H<C11590T0<List<Recommendation>>> loadRecommendations(boolean forceEvictCache) {
        C4101g.m6221c(C9161c0.m12808a(this), new C13156c(this), null, new C13157d(this, forceEvictCache, null), 2);
        return getMRecommendationsResult();
    }

    public final void lookupInflectionPoints(Collection<String> ids) {
        C19981l.m26525g(ids, "ids");
        C13161h c13161h = new C13161h(this);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c13161h), null, new C13162i(ids, null), 2);
    }

    public final void notifyRecommendationsUpdated() {
        getMRecommendationsResult().postValue(getMRecommendationsResult().getValue());
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        Iterator<AbstractC9138H<MediaApiResponse>> it = this.mRecommendationsSources.iterator();
        while (it.hasNext()) {
            getMRecommendationsResult().removeSource((AbstractC9138H) it.next());
            it.remove();
        }
        if (this.mCompDisposableDelegate.isInitialized()) {
            getMCompDisposable().m317d();
        }
        this.localMLArtworkURLCache.clear();
        InterfaceC4124r0 interfaceC4124r0 = this.socialJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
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

    public final void refreshForUpsellBanner(InterfaceC9131C owner) {
        C19981l.m26525g(owner, "owner");
        C1327j c1327j = new C1327j(this, 6);
        C4755n.a aVar = C4755n.f15926a;
        BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
        C11590T0<C5034a<C12174w0>> value = getMUpsellBannerResult().getValue();
        C5034a<C12174w0> c5034a = value != null ? value.f41892c : null;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        aVar.getClass();
        C4755n.a.m7036c(bannerTargetLocation, c5034a, c1327j, owner, contextM15193a);
    }

    public final void reload(boolean forceEvictCache) {
        loadRecommendations(forceEvictCache);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C13166m(forceEvictCache, null), 3);
    }
}
