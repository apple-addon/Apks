package com.apple.android.music.settings2.fragment;

import Ba.J;
import Ba.M;
import Ba.P;
import K.k1;
import K.l1;
import Nj.C1699g;
import O4.L;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import S.M0;
import Sb.C2253o2;
import Vb.A0;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.settings2.model.PinViewModel;
import com.apple.android.music.settings2.model.SettingsViewModel;
import com.apple.android.music.ui.modal.C4116p;
import com.apple.android.music.ui.modal.X0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.H;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0017²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\f\u0010\n\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000b\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\r\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u000e\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u000f\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0010\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0011\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0013\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/settings2/fragment/SettingsFragment;", "LYb/f;", "<init>", "()V", "LO2/e;", "preferencesData", "", "isNetworkAvailable", "", "crossFadeSummary", "downloadLocationSummary", "isSpatialAudioAvailable", "isSpatialAudioEnabled", "isSpatialAudioDownloadEnabled", "isListeningHistoryEnabled", "isPinsDownloadEnabled", "isPinsDownloadRowEnabled", "isAddFavoritesToLibraryEnabled", "isAddPlaylistSongsToLibraryEnabled", "isMediaLibraryReady", "isSpatialAudioConfirmShown", "Lcom/apple/android/music/settings2/model/PinViewModel$a;", "pinState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SettingsFragment extends Yb.f {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ int f49489Y = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Aa.f f49490H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final G5.e f49491L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final L0.g f49492M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final J f49493Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final E f49494T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final M f49495U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final Aa.n f49496V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final R4.n f49497W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final P f49498X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f49499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f49500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f49501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final L f49502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A0 f49503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F7.r f49504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final O4.A f49505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final O4.B f49506h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Aa.a f49507j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final M0 f49508k;
    public final k1 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final l1 f49509x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Aa.e f49510y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            ((SettingsViewModel) this.receiver).dismissSpatialAudioConfirm();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public b() {
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String strS = O1.q.s(interfaceC6988n2, R.string.settings_dolby_atmos_confirm_positive);
                int i10 = SettingsFragment.f49489Y;
                SettingsViewModel settingsViewModelT1 = SettingsFragment.this.t1();
                interfaceC6988n2.P(-960508919);
                boolean zC = interfaceC6988n2.C(settingsViewModelT1);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    F f10 = new F(0, settingsViewModelT1, SettingsViewModel.class, "confirmSpatialAudioEnabled", "confirmSpatialAudioEnabled()V", 0);
                    interfaceC6988n2.t(f10);
                    objA = f10;
                }
                interfaceC6988n2.J();
                p014ac.b.a(strS, (p308oi.a) ((p445vi.g) objA), null, 0L, null, interfaceC6988n2, 0, 28);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public c() {
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String strS = O1.q.s(interfaceC6988n2, R.string.cancel);
                int i10 = SettingsFragment.f49489Y;
                SettingsViewModel settingsViewModelT1 = SettingsFragment.this.t1();
                interfaceC6988n2.P(-960500887);
                boolean zC = interfaceC6988n2.C(settingsViewModelT1);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    G g10 = new G(0, settingsViewModelT1, SettingsViewModel.class, "dismissSpatialAudioConfirm", "dismissSpatialAudioConfirm()V", 0);
                    interfaceC6988n2.t(g10);
                    objA = g10;
                }
                interfaceC6988n2.J();
                p014ac.b.a(strS, (p308oi.a) ((p445vi.g) objA), null, 0L, null, interfaceC6988n2, 0, 28);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            ((PinViewModel) this.receiver).dismiss();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.fragment.SettingsFragment$onCreate$1", f = "SettingsFragment.kt", l = {65}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49513a;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.fragment.SettingsFragment$onCreate$1$1", f = "SettingsFragment.kt", l = {66}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49515a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ SettingsFragment f49516b;

            /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SettingsFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0577a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ SettingsFragment f49517a;

                public C0577a(SettingsFragment settingsFragment) {
                    this.f49517a = settingsFragment;
                }

                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    Boolean bool = (Boolean) obj;
                    bool.getClass();
                    this.f49517a.f49503e.invoke(bool);
                    return Unit.f62964a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SettingsFragment settingsFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f49516b = settingsFragment;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f49516b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f49515a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    int i11 = SettingsFragment.f49489Y;
                    SettingsFragment settingsFragment = this.f49516b;
                    InterfaceC1832g<Boolean> signInFinished = settingsFragment.t1().getSignInFinished();
                    C0577a c0577a = new C0577a(settingsFragment);
                    this.f49515a = 1;
                    if (signInFinished.collect(c0577a, this) == aVar) {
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

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsFragment.this.new e(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49513a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
                SettingsFragment settingsFragment = SettingsFragment.this;
                a aVar2 = new a(settingsFragment, null);
                this.f49513a = 1;
                if (androidx.lifecycle.P.b(settingsFragment, bVar, aVar2, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.settings2.fragment.SettingsFragment$onSignInFinished$1$1", f = "SettingsFragment.kt", l = {BR.isDescriptionEnabled}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49518a;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.fragment.SettingsFragment$onSignInFinished$1$1$1", f = "SettingsFragment.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Boolean, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ boolean f49520a;

            public a() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(2, continuation);
                aVar.f49520a = ((Boolean) obj).booleanValue();
                return aVar;
            }

            @Override // p308oi.p
            public final Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                return ((a) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                boolean z10 = this.f49520a;
                int i10 = SettingsFragment.f49489Y;
                return Boolean.valueOf(!z10);
            }
        }

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsFragment.this.new f(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49518a;
            SettingsFragment settingsFragment = SettingsFragment.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC1832g<Boolean> privacyPageVisible = ((OffersOrStorePageVisibilityViewModel) settingsFragment.f49499a.getValue()).getPrivacyPageVisible();
                a aVar2 = new a(2, null);
                this.f49518a = 1;
                if (Q0.w(privacyPageVisible, aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            if (settingsFragment.isAdded()) {
                E1.M.g(settingsFragment).e(R.id.action_pop_to_music_content, null, null, null);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return SettingsFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return SettingsFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public i() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = SettingsFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f49525b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(p020ai.k kVar) {
            super(0);
            this.f49525b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f49525b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = SettingsFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public k() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return SettingsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ k f49527a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(k kVar) {
            super(0);
            this.f49527a = kVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f49527a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49528a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(p020ai.k kVar) {
            super(0);
            this.f49528a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f49528a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49529a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(p020ai.k kVar) {
            super(0);
            this.f49529a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f49529a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f49531b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(p020ai.k kVar) {
            super(0);
            this.f49531b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f49531b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = SettingsFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public p() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return SettingsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p f49533a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(p pVar) {
            super(0);
            this.f49533a = pVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f49533a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49534a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(p020ai.k kVar) {
            super(0);
            this.f49534a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f49534a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49535a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(p020ai.k kVar) {
            super(0);
            this.f49535a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f49535a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public SettingsFragment() {
        H h3 = kotlin.jvm.internal.G.f62970a;
        this.f49499a = a0.a(this, h3.b(OffersOrStorePageVisibilityViewModel.class), new g(), new h(), new i());
        k kVar = new k();
        p020ai.m mVar = p020ai.m.NONE;
        p020ai.k kVarA = p020ai.l.a(mVar, new l(kVar));
        this.f49500b = a0.a(this, h3.b(SettingsViewModel.class), new m(kVarA), new n(kVarA), new o(kVarA));
        p020ai.k kVarA2 = p020ai.l.a(mVar, new q(new p()));
        this.f49501c = a0.a(this, h3.b(PinViewModel.class), new r(kVarA2), new s(kVarA2), new j(kVarA2));
        this.f49502d = new L(true, false, -1, false, false, -1, -1, -1, -1);
        this.f49503e = new A0(this, 5);
        this.f49504f = new F7.r(this, 11);
        this.f49505g = new O4.A(this, 5);
        this.f49506h = new O4.B(this, 9);
        this.f49507j = new Aa.a(this, 10);
        this.f49508k = new M0(this, 13);
        this.l = new k1(this, 4);
        this.f49509x = new l1(this, 3);
        this.f49510y = new Aa.e(this, 8);
        this.f49490H = new Aa.f(this, 8);
        this.f49491L = new G5.e(this, 6);
        this.f49492M = new L0.g(this, 7);
        this.f49493Q = new J(this, 7);
        this.f49494T = new E(this, 0);
        this.f49495U = new M(this, 6);
        this.f49496V = new Aa.n(this, 1);
        this.f49497W = new R4.n(this, 8);
        this.f49498X = new P(this, 7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        Integer numValueOf;
        interfaceC6988n.P(84428496);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(t1().getPreferencesStateFlow(), interfaceC6988n);
        Oa.e.f14891a.getClass();
        InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(Oa.e.f14894d, interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C3 = p333q3.b.c(t1().getCrossFadeSummary(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C4 = p333q3.b.c(t1().getDownloadLocationSummary(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C5 = p333q3.b.c(t1().isSpatialAudioAvailable(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C6 = p333q3.b.c(t1().isSpatialAudioEnabled(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C7 = p333q3.b.c(t1().isSpatialAudioDownloadEnabled(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C8 = p333q3.b.c(t1().isListeningHistoryEnabled(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C9 = p333q3.b.c(t1().isPinsDownloadEnabled(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C10 = p333q3.b.c(t1().isPinsDownloadRowEnabled(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C11 = p333q3.b.c(t1().isAddFavoritesToLibraryEnabled(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C12 = p333q3.b.c(t1().isAddPlaylistSongsToLibraryEnabled(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C13 = p333q3.b.c(t1().isMediaLibraryReady(), interfaceC6988n);
        C2253o2.a(t1().getPreferenceItems(((Boolean) interfaceC7000t0C2.getValue()).booleanValue(), this.f49506h, this.f49493Q, this.f49495U, this.l, this.f49509x, this.f49510y, this.f49490H, this.f49508k, this.f49496V, this.f49497W, this.f49498X, this.f49504f, this.f49505g, this.f49491L, this.f49492M, this.f49507j, (String) interfaceC7000t0C3.getValue(), ((Boolean) interfaceC7000t0C5.getValue()).booleanValue(), ((Boolean) interfaceC7000t0C6.getValue()).booleanValue(), ((Boolean) interfaceC7000t0C7.getValue()).booleanValue(), (String) interfaceC7000t0C4.getValue(), ((Boolean) interfaceC7000t0C8.getValue()).booleanValue(), ((Boolean) interfaceC7000t0C9.getValue()).booleanValue(), ((Boolean) interfaceC7000t0C10.getValue()).booleanValue(), ((Boolean) interfaceC7000t0C11.getValue()).booleanValue(), ((Boolean) interfaceC7000t0C12.getValue()).booleanValue(), ((Boolean) interfaceC7000t0C13.getValue()).booleanValue()), t1().getSettingsManager(), null, (O2.e) interfaceC7000t0C.getValue(), O1.q.s(interfaceC6988n, R.string.settings), 0.0f, null, null, null, interfaceC6988n, 0, 484);
        InterfaceC7000t0 interfaceC7000t0C14 = p333q3.b.c(t1().isSpatialAudioConfirmShown(), interfaceC6988n);
        interfaceC6988n.P(-678142335);
        boolean zBooleanValue = ((Boolean) interfaceC7000t0C14.getValue()).booleanValue();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (zBooleanValue) {
            SettingsViewModel settingsViewModelT1 = t1();
            interfaceC6988n.P(-678134038);
            boolean zC = interfaceC6988n.C(settingsViewModelT1);
            Object objA = interfaceC6988n.A();
            if (zC || objA == c0912a) {
                a aVar = new a(0, settingsViewModelT1, SettingsViewModel.class, "dismissSpatialAudioConfirm", "dismissSpatialAudioConfirm()V", 0);
                interfaceC6988n.t(aVar);
                objA = aVar;
            }
            interfaceC6988n.J();
            C4116p.a((p308oi.a) ((p445vi.g) objA), H0.i.c(139154749, true, new b(), interfaceC6988n), null, H0.i.c(-784012677, true, new c(), interfaceC6988n), v.f49579a, v.f49580b, interfaceC6988n, 224304, 4);
        }
        interfaceC6988n.J();
        d0 d0Var = this.f49501c;
        InterfaceC7000t0 interfaceC7000t0C15 = p333q3.b.c(((PinViewModel) d0Var.getValue()).getUiState(), interfaceC6988n);
        if (((PinViewModel.a) interfaceC7000t0C15.getValue()).f49813a) {
            PinViewModel.a aVar2 = (PinViewModel.a) interfaceC7000t0C15.getValue();
            aVar2.getClass();
            int i12 = PinViewModel.a.C0593a.f49817a[aVar2.f49814b.ordinal()];
            if (i12 == 1) {
                i11 = R.string.create_explicit_pin_title;
            } else {
                if (i12 != 2 && i12 != 3) {
                    throw new p020ai.n();
                }
                i11 = R.string.enter_previously_created_pin_to_unlock;
            }
            String strS = O1.q.s(interfaceC6988n, i11);
            PinViewModel.a aVar3 = (PinViewModel.a) interfaceC7000t0C15.getValue();
            if (aVar3.f49815c) {
                numValueOf = Integer.valueOf(R.string.create_explicit_pin_error);
            } else {
                numValueOf = aVar3.f49814b == PinViewModel.b.CREATE ? Integer.valueOf(R.string.create_explicit_pin_message) : null;
            }
            interfaceC6988n.P(-678099873);
            String strS2 = numValueOf != null ? O1.q.s(interfaceC6988n, numValueOf.intValue()) : null;
            interfaceC6988n.J();
            boolean z10 = ((PinViewModel.a) interfaceC7000t0C15.getValue()).f49815c;
            int i13 = ((PinViewModel.a) interfaceC7000t0C15.getValue()).f49816d;
            PinViewModel pinViewModel = (PinViewModel) d0Var.getValue();
            interfaceC6988n.P(-678083334);
            boolean zC2 = interfaceC6988n.C(pinViewModel);
            Object objA2 = interfaceC6988n.A();
            if (zC2 || objA2 == c0912a) {
                d dVar = new d(0, pinViewModel, PinViewModel.class, "dismiss", "dismiss()V", 0);
                interfaceC6988n.t(dVar);
                objA2 = dVar;
            }
            p445vi.g gVar = (p445vi.g) objA2;
            interfaceC6988n.J();
            interfaceC6988n.P(-678094552);
            boolean zC3 = interfaceC6988n.C(this);
            Object objA3 = interfaceC6988n.A();
            if (zC3 || objA3 == c0912a) {
                objA3 = new Sa.J(this, 3);
                interfaceC6988n.t(objA3);
            }
            interfaceC6988n.J();
            X0.a(strS, (p308oi.l) objA3, (p308oi.a) gVar, null, strS2, z10, i13, interfaceC6988n, 0);
        }
        interfaceC6988n.J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1699g.c(E.a.g(this), null, null, new e(null), 3);
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        t1().notifyLifecycleStarted(true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        t1().notifyLifecycleStarted(false);
    }

    public final void s1() {
        p419ua.a aVarA = p419ua.c.f76507d.a();
        if (aVarA == null) {
            return;
        }
        int iA = aVarA.a();
        Intent intent = new Intent("android.media.action.DISPLAY_AUDIO_EFFECT_CONTROL_PANEL");
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        intent.putExtra("android.media.extra.PACKAGE_NAME", AppleMusicApplication.a.a().getPackageName());
        intent.putExtra("android.media.extra.AUDIO_SESSION", iA);
        intent.putExtra("android.media.extra.CONTENT_TYPE", 0);
        try {
            startActivityForResult(intent, 112);
        } catch (ActivityNotFoundException unused) {
        }
    }

    public final SettingsViewModel t1() {
        return (SettingsViewModel) this.f49500b.getValue();
    }
}
