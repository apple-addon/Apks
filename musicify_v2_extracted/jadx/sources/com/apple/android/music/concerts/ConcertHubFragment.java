package com.apple.android.music.concerts;

import O4.A;
import U5.J;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.common.E0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p033b9.C3101o;
import p200j8.C;
import p200j8.C5099h;
import p221k8.S1;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.Q;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0014²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0007\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\t\u001a\u0004\u0018\u00010\b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/concerts/ConcertHubFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/concerts/y;", "shelvesUiState", "Lj8/C;", "locationFilterState", "Lj8/x;", "dateFilterState", "", "Lj8/A;", "genreFilterState", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "allGenres", "showTooltip", "", "LBa/C$d;", "accumulator", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConcertHubFragment extends Yb.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f42745d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f42746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5099h f42747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f42748c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f42750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f42751c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f42752d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f42753e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f42754f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f42755g;

        public a(InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, InterfaceC7000t0 interfaceC7000t2, InterfaceC7000t0 interfaceC7000t3, InterfaceC7000t0 interfaceC7000t4, InterfaceC7000t0 interfaceC7000t5) {
            this.f42750b = interfaceC7000t0;
            this.f42751c = interfaceC7000t1;
            this.f42752d = interfaceC7000t2;
            this.f42753e = interfaceC7000t3;
            this.f42754f = interfaceC7000t4;
            this.f42755g = interfaceC7000t5;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i10 = ConcertHubFragment.f42745d;
                y yVar = (y) this.f42750b.getValue();
                interfaceC6988n2.P(96354553);
                ConcertHubFragment concertHubFragment = ConcertHubFragment.this;
                boolean zC = interfaceC6988n2.C(concertHubFragment);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zC || objA == c0912a) {
                    objA = new m(1, concertHubFragment, ConcertHubFragment.class, "onDatesUpdated", "onDatesUpdated(Lcom/apple/android/music/concerts/DateOption;)V", 0);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                p308oi.l lVar = (p308oi.l) ((p445vi.g) objA);
                interfaceC6988n2.P(96356954);
                boolean zC2 = interfaceC6988n2.C(concertHubFragment);
                Object objA2 = interfaceC6988n2.A();
                if (zC2 || objA2 == c0912a) {
                    p pVar = new p(1, concertHubFragment, ConcertHubFragment.class, "onGenresUpdated", "onGenresUpdated(Ljava/util/Set;)V", 0);
                    interfaceC6988n2.t(pVar);
                    objA2 = pVar;
                }
                interfaceC6988n2.J();
                p308oi.l lVar2 = (p308oi.l) ((p445vi.g) objA2);
                C c10 = (C) this.f42751c.getValue();
                p200j8.x xVar = (p200j8.x) this.f42752d.getValue();
                Set set = (Set) this.f42753e.getValue();
                interfaceC6988n2.P(96364602);
                boolean zC3 = interfaceC6988n2.C(concertHubFragment);
                Object objA3 = interfaceC6988n2.A();
                if (zC3 || objA3 == c0912a) {
                    q qVar = new q(2, concertHubFragment, ConcertHubFragment.class, "onHeaderClicked", "onHeaderClicked(Ljava/lang/String;Ljava/lang/String;)V", 0);
                    interfaceC6988n2.t(qVar);
                    objA3 = qVar;
                }
                interfaceC6988n2.J();
                p308oi.p pVar2 = (p308oi.p) ((p445vi.g) objA3);
                interfaceC6988n2.P(96367034);
                boolean zC4 = interfaceC6988n2.C(concertHubFragment);
                Object objA4 = interfaceC6988n2.A();
                if (zC4 || objA4 == c0912a) {
                    r rVar = new r(3, concertHubFragment, ConcertHubFragment.class, "onLockupClicked", "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC6988n2.t(rVar);
                    objA4 = rVar;
                }
                interfaceC6988n2.J();
                p308oi.q qVar2 = (p308oi.q) ((p445vi.g) objA4);
                interfaceC6988n2.P(96369598);
                boolean zC5 = interfaceC6988n2.C(concertHubFragment);
                Object objA5 = interfaceC6988n2.A();
                if (zC5 || objA5 == c0912a) {
                    s sVar = new s(3, concertHubFragment, ConcertHubFragment.class, "onLockupLongClicked", "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC6988n2.t(sVar);
                    objA5 = sVar;
                }
                interfaceC6988n2.J();
                p308oi.q qVar3 = (p308oi.q) ((p445vi.g) objA5);
                MediaEntity[] mediaEntityArr = (MediaEntity[]) this.f42754f.getValue();
                InterfaceC7000t0<Boolean> showDateBottomSheetState = concertHubFragment.t1().getShowDateBottomSheetState();
                ConcertHubViewModel concertHubViewModelT1 = concertHubFragment.t1();
                interfaceC6988n2.P(96376114);
                boolean zC6 = interfaceC6988n2.C(concertHubViewModelT1);
                Object objA6 = interfaceC6988n2.A();
                if (zC6 || objA6 == c0912a) {
                    objA6 = new t(0, concertHubViewModelT1, ConcertHubViewModel.class, "showGenresBottomSheet", "showGenresBottomSheet()V", 0);
                    interfaceC6988n2.t(objA6);
                }
                interfaceC6988n2.J();
                p308oi.a aVar = (p308oi.a) ((p445vi.g) objA6);
                ConcertHubViewModel concertHubViewModelT2 = concertHubFragment.t1();
                interfaceC6988n2.P(96378581);
                boolean zC7 = interfaceC6988n2.C(concertHubViewModelT2);
                Object objA7 = interfaceC6988n2.A();
                if (zC7 || objA7 == c0912a) {
                    objA7 = new u(0, concertHubViewModelT2, ConcertHubViewModel.class, "dismissGenresBottomSheet", "dismissGenresBottomSheet()V", 0);
                    interfaceC6988n2.t(objA7);
                }
                interfaceC6988n2.J();
                p308oi.a aVar2 = (p308oi.a) ((p445vi.g) objA7);
                interfaceC6988n2.P(96381021);
                boolean zC8 = interfaceC6988n2.C(concertHubFragment);
                Object objA8 = interfaceC6988n2.A();
                if (zC8 || objA8 == c0912a) {
                    v vVar = new v(0, concertHubFragment, ConcertHubFragment.class, "showLocationPicker", "showLocationPicker()V", 0);
                    interfaceC6988n2.t(vVar);
                    objA8 = vVar;
                }
                interfaceC6988n2.J();
                p308oi.a aVar3 = (p308oi.a) ((p445vi.g) objA8);
                interfaceC6988n2.P(96383777);
                boolean zC9 = interfaceC6988n2.C(concertHubFragment);
                Object objA9 = interfaceC6988n2.A();
                if (zC9 || objA9 == c0912a) {
                    w wVar = new w(0, concertHubFragment, ConcertHubFragment.class, "onRemoveFiltersClicked", "onRemoveFiltersClicked()V", 0);
                    interfaceC6988n2.t(wVar);
                    objA9 = wVar;
                }
                interfaceC6988n2.J();
                p308oi.a aVar4 = (p308oi.a) ((p445vi.g) objA9);
                interfaceC6988n2.P(96386500);
                boolean zC10 = interfaceC6988n2.C(concertHubFragment);
                Object objA10 = interfaceC6988n2.A();
                if (zC10 || objA10 == c0912a) {
                    n nVar = new n(1, concertHubFragment, ConcertHubFragment.class, "onSelectedLocationUpdated", "onSelectedLocationUpdated(Lcom/apple/android/music/concerts/LocationOption;)V", 0);
                    interfaceC6988n2.t(nVar);
                    objA10 = nVar;
                }
                interfaceC6988n2.J();
                p308oi.l lVar3 = (p308oi.l) ((p445vi.g) objA10);
                C c11 = (C) this.f42755g.getValue();
                interfaceC6988n2.P(96390849);
                boolean zC11 = interfaceC6988n2.C(concertHubFragment);
                Object objA11 = interfaceC6988n2.A();
                if (zC11 || objA11 == c0912a) {
                    o oVar = new o(1, concertHubFragment, ConcertHubFragment.class, "dismissLocationTooltip", "dismissLocationTooltip(Lcom/apple/android/music/concerts/LocationOption;)V", 0);
                    interfaceC6988n2.t(oVar);
                    objA11 = oVar;
                }
                interfaceC6988n2.J();
                p308oi.l lVar4 = (p308oi.l) ((p445vi.g) objA11);
                interfaceC6988n2.P(2069940645);
                Resources resources = (Resources) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29973c);
                String str = concertHubFragment.f42748c;
                interfaceC6988n2.P(-599336180);
                boolean zO = interfaceC6988n2.O(str) | interfaceC6988n2.O(resources);
                Object objA12 = interfaceC6988n2.A();
                if (zO || objA12 == c0912a) {
                    p020ai.t tVarB = p020ai.l.b(new C3101o(2));
                    if (concertHubFragment.f42748c != null) {
                        List list = (List) tVarB.getValue();
                        String string = resources.getString(R.string.share);
                        kotlin.jvm.internal.l.f(string, "getString(...)");
                        list.add(new Ba.C.d(string, R.drawable.ic_actionsheet_share, null, null, new A(concertHubFragment, 6), 12));
                    }
                    objA12 = tVarB.isInitialized() ? (List) tVarB.getValue() : null;
                    interfaceC6988n2.t(objA12);
                }
                interfaceC6988n2.J();
                interfaceC6988n2.J();
                S1.a(yVar, lVar, lVar2, c10, xVar, set, pVar2, qVar2, qVar3, mediaEntityArr, showDateBottomSheetState, aVar, aVar2, aVar3, aVar4, lVar3, c11, lVar4, (List) objA12, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ConcertHubFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f42757a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(c cVar) {
            super(0);
            this.f42757a = cVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f42757a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f42758a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f42758a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f42758a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f42759a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f42759a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f42759a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f42761b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f42761b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f42761b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = ConcertHubFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public ConcertHubFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new d(new c()));
        this.f42746a = a0.a(this, G.f62970a.b(ConcertHubViewModel.class), new e(kVarA), new f(kVarA), new g(kVarA));
        this.f42747b = new C5099h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-1069242510);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(t1().getShelvesUiStateFlow(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(t1().getSelectedLocationStateFlow(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C3 = p333q3.b.c(t1().getSelectedDateRangeStateFlow(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C4 = p333q3.b.c(t1().getSelectedGenresStateFlow(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C5 = p333q3.b.c(t1().getAllGenres(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C6 = p333q3.b.c(t1().getShowTooltipStateFlow(), interfaceC6988n);
        Boolean value = t1().getShowDateBottomSheetState().getValue();
        MediaEntity[] mediaEntityArr = (MediaEntity[]) interfaceC7000t0C5.getValue();
        interfaceC6988n.P(-1008702066);
        boolean zC = interfaceC6988n.C(this) | interfaceC6988n.O(interfaceC7000t0C5);
        Object objA = interfaceC6988n.A();
        if (zC || objA == InterfaceC6988n.a.f86081a) {
            objA = new J(this, 4, interfaceC7000t0C5);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        V.a(value, mediaEntityArr, (p308oi.l) objA, interfaceC6988n);
        F.a(Rb.n.f17013h.b(this.f42747b), H0.i.c(-1608701262, true, new a(interfaceC7000t0C, interfaceC7000t0C2, interfaceC7000t0C3, interfaceC7000t0C4, interfaceC7000t0C5, interfaceC7000t0C6), interfaceC6988n), interfaceC6988n, 56);
        interfaceC6988n.J();
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
        return this.f42747b;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        if (t1().getShowDateBottomSheetState().getValue().booleanValue()) {
            return "DatePicker";
        }
        if (t1().getAllGenres().getValue() != null) {
            return "GenrePicker";
        }
        return (!t1().getIsLocationHydrated() || t1().getSelectedLocationStateFlow().getValue() == null) ? "ConcertsLandingNoLocation" : "ConcertsLanding";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Concerts";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.concert_hub_menu;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("playActivityFeatureName") : null;
        if (string != null) {
            setPlayActivityFeatureName(string);
        }
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        Bundle arguments = getArguments();
        this.f42748c = arguments != null ? arguments.getString("url") : null;
        invalidateOptionsMenu();
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentHidden(boolean z10) {
        super.onFragmentHidden(z10);
        Context context = getContext();
        if (context != null) {
            t1().initUIStates(context);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        if (item.getItemId() != R.id.share) {
            return super.onOptionsItemSelected(item);
        }
        String str = this.f42748c;
        if (str == null) {
            return true;
        }
        E0 e10 = E0.f40437a;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        e10.getClass();
        E0.b(contextRequireContext, str, null);
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        Context context = getContext();
        if (context != null) {
            t1().initUIStates(context);
        }
    }

    public final ConcertHubViewModel t1() {
        return (ConcertHubViewModel) this.f42746a.getValue();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Q {
        @Override // p506z0.Q
        public final void dispose() {
        }
    }
}
