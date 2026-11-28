package com.apple.android.music.concerts;

import O4.B;
import Sb.B3;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.G;
import p200j8.C;
import p200j8.C5094c;
import p221k8.C5202k1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\r²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u0012\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;", "LYb/f;", "<init>", "()V", "Lj8/C;", "selectedLocationState", "nearbyLocationState", "LSb/B3;", "recentLocationsState", "", "queryState", "Lcom/apple/android/music/concerts/z;", "searchResultUiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConcertHubLocationPickerFragment extends Yb.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f42762b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f42763a;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p308oi.l<String, Unit> {
        @Override // p308oi.l
        public final Unit invoke(String str) {
            String p8 = str;
            kotlin.jvm.internal.l.g(p8, "p0");
            ((ConcertHubLocationViewModel) this.receiver).onQueryChanged(p8);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends C5267k implements p308oi.p<C, p308oi.a<? extends Unit>, Unit> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.p
        public final Unit invoke(C c10, p308oi.a<? extends Unit> aVar) {
            p308oi.a<? extends Unit> p8 = aVar;
            kotlin.jvm.internal.l.g(p8, "p1");
            ((ConcertHubLocationViewModel) this.receiver).updateSelection(c10, p8);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            ((ConcertHubLocationViewModel) this.receiver).fetchNearbyLocation();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            ((ConcertHubLocationViewModel) this.receiver).clearRecentLocations();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ConcertHubLocationPickerFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f42765a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(e eVar) {
            super(0);
            this.f42765a = eVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f42765a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f42766a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f42766a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f42766a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f42767a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p020ai.k kVar) {
            super(0);
            this.f42767a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f42767a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f42769b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p020ai.k kVar) {
            super(0);
            this.f42769b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f42769b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = ConcertHubLocationPickerFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public ConcertHubLocationPickerFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new f(new e()));
        this.f42763a = a0.a(this, G.f62970a.b(ConcertHubLocationViewModel.class), new g(kVarA), new h(kVarA), new i(kVarA));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(455672978);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(s1().getSelectedLocationStateFlow(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(s1().getNearbyLocationStateFlow(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C3 = p333q3.b.c(s1().getRecentLocationsStateFlow(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C4 = p333q3.b.c(s1().getSearchQueryStateFlow(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C5 = p333q3.b.c(s1().getSearchResultUiStateFlow(), interfaceC6988n);
        C c10 = (C) interfaceC7000t0C.getValue();
        C c11 = (C) interfaceC7000t0C2.getValue();
        B3 b10 = (B3) interfaceC7000t0C3.getValue();
        String str = (String) interfaceC7000t0C4.getValue();
        z zVar = (z) interfaceC7000t0C5.getValue();
        interfaceC6988n.P(1208811583);
        boolean zO = interfaceC6988n.O(c10) | interfaceC6988n.O(c11) | interfaceC6988n.O(b10) | interfaceC6988n.O(str) | interfaceC6988n.O(zVar);
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (zO || objA == c0912a) {
            C5094c c5094c = new C5094c((C) interfaceC7000t0C.getValue(), (C) interfaceC7000t0C2.getValue(), (B3) interfaceC7000t0C3.getValue(), (String) interfaceC7000t0C4.getValue(), (z) interfaceC7000t0C5.getValue(), new a(1, s1(), ConcertHubLocationViewModel.class, "onQueryChanged", "onQueryChanged(Ljava/lang/String;)V", 0), new b(2, s1(), ConcertHubLocationViewModel.class, "updateSelection", "updateSelection(Lcom/apple/android/music/concerts/LocationOption;Lkotlin/jvm/functions/Function0;)V", 0), new c(0, s1(), ConcertHubLocationViewModel.class, "fetchNearbyLocation", "fetchNearbyLocation()V", 0), new d(0, s1(), ConcertHubLocationViewModel.class, "clearRecentLocations", "clearRecentLocations()V", 0));
            interfaceC6988n.t(c5094c);
            objA = c5094c;
        }
        C5094c c5094c2 = (C5094c) objA;
        interfaceC6988n.J();
        interfaceC6988n.P(1208839491);
        boolean zC = interfaceC6988n.C(this);
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == c0912a) {
            objA2 = new B(this, 12);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        C5202k1.c(c5094c2, (p308oi.a) objA2, null, interfaceC6988n, 0);
        interfaceC6988n.J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        String value = s1().getSearchQueryStateFlow().getValue();
        return (value == null || value.length() == 0) ? "LocationSearch" : "LocationSearchResults";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Concerts";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    public final ConcertHubLocationViewModel s1() {
        return (ConcertHubLocationViewModel) this.f42763a.getValue();
    }
}
