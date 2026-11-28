package com.apple.android.music.replayinapp;

import E1.M;
import F7.C1127f;
import I.C1260q0;
import I.C1263s0;
import I.C1265t0;
import J3.B;
import Sb.C2263p5;
import Sb.C2307w1;
import Sb.Y2;
import U5.C2431e;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.Z;
import com.apple.android.music.common.v0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummariesMilestones;
import com.apple.android.music.ui.modal.C4086a;
import com.apple.android.music.utils.C4153i;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import p020ai.t;
import p033b9.C3087a;
import p233l0.Z0;
import p456wa.B0;
import p456wa.C6666a;
import p456wa.C6690m;
import p456wa.E0;
import p456wa.EnumC6668b;
import p456wa.Q0;
import p456wa.s0;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.Q;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000e²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\r\u001a\u0004\u0018\u00010\f8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/replayinapp/ReplayInAppFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/replayinapp/s;", "yearSelectorUiState", "Lcom/apple/android/music/replayinapp/r;", "tabBarUiState", "Lcom/apple/android/music/replayinapp/b;", "mainContentUiState", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "selectedYear", "Lwa/B0;", "selectedTab", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplayInAppFragment extends Yb.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f48404e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f48405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f48406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s0 f48407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f48408d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f48410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f48411c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f48412d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f48413e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f48414f;

        /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0563a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f48415a;

            static {
                int[] iArr = new int[com.apple.android.music.replayinapp.a.values().length];
                try {
                    iArr[com.apple.android.music.replayinapp.a.YearlyTopGenres.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[com.apple.android.music.replayinapp.a.YearSummaryArtistComparison.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[com.apple.android.music.replayinapp.a.YearSummaryAlbumComparison.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[com.apple.android.music.replayinapp.a.YearSummarySongComparison.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f48415a = iArr;
            }
        }

        public a(InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, InterfaceC7000t0 interfaceC7000t2, InterfaceC7000t0 interfaceC7000t3, InterfaceC7000t0 interfaceC7000t4) {
            this.f48410b = interfaceC7000t0;
            this.f48411c = interfaceC7000t1;
            this.f48412d = interfaceC7000t2;
            this.f48413e = interfaceC7000t3;
            this.f48414f = interfaceC7000t4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i10 = ReplayInAppFragment.f48404e;
                s sVar = (s) this.f48410b.getValue();
                r rVar = (r) this.f48411c.getValue();
                com.apple.android.music.replayinapp.b bVar = (com.apple.android.music.replayinapp.b) this.f48412d.getValue();
                MediaEntity mediaEntity = (MediaEntity) this.f48413e.getValue();
                B0 b10 = (B0) this.f48414f.getValue();
                ReplayInAppFragment replayInAppFragment = ReplayInAppFragment.this;
                E0 e10 = (E0) replayInAppFragment.f48408d.getValue();
                interfaceC6988n2.P(1661956333);
                boolean zC = interfaceC6988n2.C(replayInAppFragment);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zC || objA == c0912a) {
                    objA = new C2263p5(replayInAppFragment, 9);
                    interfaceC6988n2.t(objA);
                }
                p308oi.l lVar = (p308oi.l) objA;
                interfaceC6988n2.J();
                interfaceC6988n2.P(1661970169);
                boolean zC2 = interfaceC6988n2.C(replayInAppFragment);
                Object objA2 = interfaceC6988n2.A();
                if (zC2 || objA2 == c0912a) {
                    objA2 = new p035bb.a(replayInAppFragment, 8);
                    interfaceC6988n2.t(objA2);
                }
                p308oi.l lVar2 = (p308oi.l) objA2;
                interfaceC6988n2.J();
                interfaceC6988n2.P(1661983091);
                boolean zC3 = interfaceC6988n2.C(replayInAppFragment);
                Object objA3 = interfaceC6988n2.A();
                if (zC3 || objA3 == c0912a) {
                    com.apple.android.music.replayinapp.f fVar = new com.apple.android.music.replayinapp.f(1, replayInAppFragment, ReplayInAppFragment.class, "onHeaderClicked", "onHeaderClicked(Lcom/apple/android/music/replayinapp/data/ReplayRoomData;)V", 0);
                    interfaceC6988n2.t(fVar);
                    objA3 = fVar;
                }
                interfaceC6988n2.J();
                p308oi.l lVar3 = (p308oi.l) ((p445vi.g) objA3);
                interfaceC6988n2.P(1661985689);
                boolean zC4 = interfaceC6988n2.C(replayInAppFragment);
                Object objA4 = interfaceC6988n2.A();
                if (zC4 || objA4 == c0912a) {
                    objA4 = new Z0(replayInAppFragment, 1);
                    interfaceC6988n2.t(objA4);
                }
                p308oi.q qVar = (p308oi.q) objA4;
                interfaceC6988n2.J();
                interfaceC6988n2.P(1662011639);
                boolean zC5 = interfaceC6988n2.C(replayInAppFragment);
                Object objA5 = interfaceC6988n2.A();
                if (zC5 || objA5 == c0912a) {
                    com.apple.android.music.replayinapp.g gVar = new com.apple.android.music.replayinapp.g(3, replayInAppFragment, ReplayInAppFragment.class, "onLockupLongClicked", "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC6988n2.t(gVar);
                    objA5 = gVar;
                }
                interfaceC6988n2.J();
                p308oi.q qVar2 = (p308oi.q) ((p445vi.g) objA5);
                interfaceC6988n2.P(1662013818);
                boolean zC6 = interfaceC6988n2.C(replayInAppFragment);
                Object objA6 = interfaceC6988n2.A();
                if (zC6 || objA6 == c0912a) {
                    com.apple.android.music.replayinapp.h hVar = new com.apple.android.music.replayinapp.h(2, replayInAppFragment, ReplayInAppFragment.class, "onHighlightReelClicked", "onHighlightReelClicked(Ljava/lang/String;Ljava/lang/String;)V", 0);
                    interfaceC6988n2.t(hVar);
                    objA6 = hVar;
                }
                interfaceC6988n2.J();
                p308oi.p pVar = (p308oi.p) ((p445vi.g) objA6);
                interfaceC6988n2.P(1662017984);
                boolean zC7 = interfaceC6988n2.C(replayInAppFragment);
                Object objA7 = interfaceC6988n2.A();
                if (zC7 || objA7 == c0912a) {
                    objA7 = new Z(replayInAppFragment, 5);
                    interfaceC6988n2.t(objA7);
                }
                p308oi.p pVar2 = (p308oi.p) objA7;
                interfaceC6988n2.J();
                interfaceC6988n2.P(1662080920);
                boolean zC8 = interfaceC6988n2.C(replayInAppFragment);
                Object objA8 = interfaceC6988n2.A();
                if (zC8 || objA8 == c0912a) {
                    objA8 = new C1127f(replayInAppFragment, 14);
                    interfaceC6988n2.t(objA8);
                }
                p308oi.a aVar = (p308oi.a) objA8;
                interfaceC6988n2.J();
                interfaceC6988n2.P(1662084283);
                boolean zC9 = interfaceC6988n2.C(replayInAppFragment);
                Object objA9 = interfaceC6988n2.A();
                if (zC9 || objA9 == c0912a) {
                    objA9 = new I.E0(replayInAppFragment, 12);
                    interfaceC6988n2.t(objA9);
                }
                interfaceC6988n2.J();
                o.a(sVar, rVar, bVar, mediaEntity, b10, e10, lVar, lVar2, lVar3, qVar, qVar2, pVar, pVar2, aVar, (p308oi.l) objA9, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f48417b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f48417b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f48417b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = ReplayInAppFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ReplayInAppFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f48419a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(f fVar) {
            super(0);
            this.f48419a = fVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48419a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48420a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p020ai.k kVar) {
            super(0);
            this.f48420a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48420a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48421a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p020ai.k kVar) {
            super(0);
            this.f48421a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48421a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public j() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ReplayInAppFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f48423a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(j jVar) {
            super(0);
            this.f48423a = jVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48423a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48424a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(p020ai.k kVar) {
            super(0);
            this.f48424a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48424a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48425a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(p020ai.k kVar) {
            super(0);
            this.f48425a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48425a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public ReplayInAppFragment() {
        C1260q0 c1260q0 = new C1260q0(this, 14);
        f fVar = new f();
        p020ai.m mVar = p020ai.m.NONE;
        p020ai.k kVarA = p020ai.l.a(mVar, new g(fVar));
        H h3 = G.f62970a;
        this.f48405a = a0.a(this, h3.b(ReplayInAppViewModel.class), new h(kVarA), new i(kVarA), c1260q0);
        p020ai.k kVarA2 = p020ai.l.a(mVar, new k(new j()));
        this.f48406b = a0.a(this, h3.b(ReplayShareViewModel.class), new l(kVarA2), new m(kVarA2), new e(kVarA2));
        this.f48407c = new s0();
        this.f48408d = p020ai.l.b(new F5.j(this, 11));
    }

    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1875224018);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(t1().getYearSelectorUiStateFlow(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(t1().getTabBarUiStateFlow(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C3 = p333q3.b.c(t1().getMainContentUiState(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C4 = p333q3.b.c(t1().getSelectedYearStateFlow(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C5 = p333q3.b.c(t1().getSelectedTabStateFlow(), interfaceC6988n);
        B0 b10 = (B0) interfaceC7000t0C5.getValue();
        interfaceC6988n.P(856638553);
        boolean zO = interfaceC6988n.O(interfaceC7000t0C5) | interfaceC6988n.C(this);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (zO || objA == obj) {
            objA = new Y2(this, 2, interfaceC7000t0C5);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        V.c(b10, (p308oi.l) objA, interfaceC6988n);
        com.apple.android.music.replayinapp.b bVar = (com.apple.android.music.replayinapp.b) interfaceC7000t0C3.getValue();
        interfaceC6988n.P(856646825);
        boolean zC = interfaceC6988n.C(this);
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == obj) {
            objA2 = new C3087a(this, 8);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        V.c(bVar, (p308oi.l) objA2, interfaceC6988n);
        interfaceC6988n.P(856649634);
        if (kotlin.jvm.internal.l.c((s) interfaceC7000t0C.getValue(), s.c.f48550a)) {
            s sVar = (s) interfaceC7000t0C.getValue();
            interfaceC6988n.P(856653065);
            boolean zC2 = interfaceC6988n.C(this);
            Object objA3 = interfaceC6988n.A();
            if (zC2 || objA3 == obj) {
                objA3 = new C2431e(this, 10);
                interfaceC6988n.t(objA3);
            }
            interfaceC6988n.J();
            V.c(sVar, (p308oi.l) objA3, interfaceC6988n);
        }
        interfaceC6988n.J();
        F.a(Rb.n.f17013h.b(this.f48407c), H0.i.c(-1359140206, true, new a(interfaceC7000t0C, interfaceC7000t0C2, interfaceC7000t0C3, interfaceC7000t0C4, interfaceC7000t0C5), interfaceC6988n), interfaceC6988n, 56);
        interfaceC6988n.J();
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
        return this.f48407c;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        Object objValueOf;
        B0 value = t1().getSelectedTabStateFlow().getValue();
        if (value == null) {
            return null;
        }
        if (value instanceof C6690m) {
            C6690m c6690m = (C6690m) value;
            objValueOf = G8.m.b(c6690m.f82105b, String.format(Locale.getDefault(), "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(c6690m.f82109f)}, 1)), new StringBuilder());
        } else if (value instanceof Q0) {
            objValueOf = Integer.valueOf(((Q0) value).f81976b);
        } else {
            if (!(value instanceof C6666a)) {
                throw new p020ai.n();
            }
            objValueOf = "all-time";
        }
        Context context = getContext();
        if (context != null) {
            return context.getString(R.string.replay_summary_page_id, objValueOf);
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Replay";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.replay_menu;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        pushPlayActivityFeatureName("Replay");
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // Yb.i
    public final void onLockupClicked(int i10, List<? extends MediaEntity> entities, Bundle bundle) {
        kotlin.jvm.internal.l.g(entities, "entities");
        MediaEntity mediaEntity = entities.get(i10);
        if (!(mediaEntity instanceof MusicSummariesMilestones)) {
            super.onLockupClicked(i10, entities, bundle);
            return;
        }
        String string = bundle != null ? bundle.getString("intent_key_tab_id") : null;
        Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt("intent_key_selected_year")) : null;
        Integer numValueOf2 = bundle != null ? Integer.valueOf(bundle.getInt("intent_key_selected_month")) : null;
        Integer num = (numValueOf2 != null && numValueOf2.intValue() == 0) ? null : numValueOf2;
        getViewController().f41698e = com.apple.android.music.metrics.c.e(bundle != null ? bundle.getInt("KEY_SHELF_INDEX") : 0, bundle != null ? bundle.getString("KEY_RELATIONSHIP_TITLE") : null);
        List listY0 = getViewController().y0(mediaEntity.getId(), i10, "ShelfItem", mediaEntity.getTitle(), mediaEntity.getType());
        Context contextRequireContext = requireContext();
        String id2 = mediaEntity.getId();
        String title = mediaEntity.getTitle();
        String url = mediaEntity.getUrl();
        Context context = getContext();
        String string2 = context != null ? context.getString(R.string.milestones) : null;
        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.posterItem;
        HashMap mapB = B.b("navigateTo", title);
        if (string2 != null) {
            mapB.put("kind", string2);
        }
        if (clickTargetType == null) {
            clickTargetType = ClickEvent.ClickTargetType.shelfItem;
        }
        com.apple.android.music.metrics.b.t(contextRequireContext, clickTargetType, ClickEvent.ClickActionType.NAVIGATE, id2, url, listY0, mapB);
        q.d(M.g(this), (MusicSummariesMilestones) mediaEntity, string, numValueOf, num);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        if (item.getItemId() != R.id.share) {
            return super.onOptionsItemSelected(item);
        }
        B0 value = t1().getSelectedTabStateFlow().getValue();
        if (value == null) {
            Context context = getContext();
            showAlertDialog(new C4086a(context != null ? context.getString(R.string.replay_asset_sharing_error_message) : null, null, new Fj.m(this, 15)));
        } else {
            u1(value, null);
        }
        com.apple.android.music.metrics.b.L(requireContext(), getMetricPageId());
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(Menu menu) {
        kotlin.jvm.internal.l.g(menu, "menu");
        MenuItem menuItemFindItem = menu.findItem(R.id.share);
        if (!(t1().getTabBarUiStateFlow().getValue() instanceof r.c) || (t1().getMainContentUiState().getValue() instanceof com.apple.android.music.replayinapp.b.a)) {
            menuItemFindItem.setVisible(false);
        } else {
            menuItemFindItem.setVisible(true);
        }
        super.onPrepareOptionsMenu(menu);
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        t1().reloadMainContent();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        super.onSubscriptionStatusUpdateEvent(e10);
        t1().reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(v0 newFavoriteStateItem) {
        kotlin.jvm.internal.l.g(newFavoriteStateItem, "newFavoriteStateItem");
        t1().reloadMainContent();
    }

    public final ReplayInAppViewModel t1() {
        return (ReplayInAppViewModel) this.f48405a.getValue();
    }

    public final void u1(B0 b10, com.apple.android.music.replayinapp.a aVar) {
        String string = requireContext().getString(R.string.replay_share_loading_title);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        showAlertDialog(new com.apple.android.music.ui.modal.B0(string, null, new C2307w1(this, 14)));
        if (aVar == null) {
            if (b10 instanceof C6666a) {
                com.apple.android.music.replayinapp.a.Companion.getClass();
                aVar = com.apple.android.music.replayinapp.a.C0564a.a(null);
            } else if (b10 instanceof C6690m) {
                com.apple.android.music.replayinapp.a.Companion.getClass();
                aVar = com.apple.android.music.replayinapp.a.C0564a.b(null);
            } else {
                com.apple.android.music.replayinapp.a.Companion.getClass();
                aVar = com.apple.android.music.replayinapp.a.C0564a.c(null, false);
            }
        }
        com.apple.android.music.replayinapp.a aVar2 = aVar;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        EnumC6668b enumC6668b = C4153i.x(contextRequireContext) ? EnumC6668b.DARK : EnumC6668b.LIGHT;
        ReplayShareViewModel replayShareViewModel = (ReplayShareViewModel) this.f48406b.getValue();
        String id2 = b10.getId();
        if (aVar2 == null) {
            return;
        }
        ReplayShareViewModel.downloadShareAsset$default(replayShareViewModel, id2, aVar2, b10.getYear(), enumC6668b, null, new C1263s0(this, 8), new C1265t0(this, 10), 16, null);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Q {
        @Override // p506z0.Q
        public final void dispose() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Q {
        @Override // p506z0.Q
        public final void dispose() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements Q {
        @Override // p506z0.Q
        public final void dispose() {
        }
    }
}
