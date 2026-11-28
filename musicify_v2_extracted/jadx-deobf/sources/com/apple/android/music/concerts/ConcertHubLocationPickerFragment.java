package com.apple.android.music.concerts;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p298O4.C4345B;
import p389Sb.C5833B3;
import p508Yb.AbstractC7972f;
import p710j8.C19329C;
import p710j8.C19340c;
import p731k8.C19811k1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\r²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u0012\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;", "LYb/f;", "<init>", "()V", "Lj8/C;", "selectedLocationState", "nearbyLocationState", "LSb/B3;", "recentLocationsState", "", "queryState", "Lcom/apple/android/music/concerts/z;", "searchResultUiState", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ConcertHubLocationPickerFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f43969b = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f43970a;

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubLocationPickerFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12209a extends C19980k implements InterfaceC21233l<String, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(String str) {
            String p8 = str;
            C19981l.m26525g(p8, "p0");
            ((ConcertHubLocationViewModel) this.receiver).onQueryChanged(p8);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubLocationPickerFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12210b extends C19980k implements InterfaceC21237p<C19329C, InterfaceC21222a<? extends Unit>, Unit> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(C19329C c19329c, InterfaceC21222a<? extends Unit> interfaceC21222a) {
            InterfaceC21222a<? extends Unit> p8 = interfaceC21222a;
            C19981l.m26525g(p8, "p1");
            ((ConcertHubLocationViewModel) this.receiver).updateSelection(c19329c, p8);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubLocationPickerFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12211c extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            ((ConcertHubLocationViewModel) this.receiver).fetchNearbyLocation();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubLocationPickerFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12212d extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            ((ConcertHubLocationViewModel) this.receiver).clearRecentLocations();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubLocationPickerFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12213e extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C12213e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ConcertHubLocationPickerFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubLocationPickerFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12214f extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12213e f43972a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12214f(C12213e c12213e) {
            super(0);
            this.f43972a = c12213e;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f43972a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubLocationPickerFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12215g extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f43973a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12215g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43973a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f43973a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubLocationPickerFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12216h extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f43974a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12216h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43974a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f43974a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubLocationPickerFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12217i extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f43976b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12217i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43976b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f43976b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = ConcertHubLocationPickerFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public ConcertHubLocationPickerFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C12214f(new C12213e()));
        this.f43970a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ConcertHubLocationViewModel.class), new C12215g(interfaceC8534kM11030a), new C12216h(interfaceC8534kM11030a), new C12217i(interfaceC8534kM11030a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(455672978);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m16213s1().getSelectedLocationStateFlow(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(m16213s1().getNearbyLocationStateFlow(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c3 = C21844b.m28510c(m16213s1().getRecentLocationsStateFlow(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c4 = C21844b.m28510c(m16213s1().getSearchQueryStateFlow(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c5 = C21844b.m28510c(m16213s1().getSearchResultUiStateFlow(), interfaceC25604n);
        C19329C c19329c = (C19329C) interfaceC25623t0M28510c.getValue();
        C19329C c19329c2 = (C19329C) interfaceC25623t0M28510c2.getValue();
        C5833B3 c5833b3 = (C5833B3) interfaceC25623t0M28510c3.getValue();
        String str = (String) interfaceC25623t0M28510c4.getValue();
        InterfaceC12279z interfaceC12279z = (InterfaceC12279z) interfaceC25623t0M28510c5.getValue();
        interfaceC25604n.mo31810P(1208811583);
        boolean zMo31809O = interfaceC25604n.mo31809O(c19329c) | interfaceC25604n.mo31809O(c19329c2) | interfaceC25604n.mo31809O(c5833b3) | interfaceC25604n.mo31809O(str) | interfaceC25604n.mo31809O(interfaceC12279z);
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (zMo31809O || objMo31795A == c26305a) {
            C19340c c19340c = new C19340c((C19329C) interfaceC25623t0M28510c.getValue(), (C19329C) interfaceC25623t0M28510c2.getValue(), (C5833B3) interfaceC25623t0M28510c3.getValue(), (String) interfaceC25623t0M28510c4.getValue(), (InterfaceC12279z) interfaceC25623t0M28510c5.getValue(), new C12209a(1, m16213s1(), ConcertHubLocationViewModel.class, "onQueryChanged", "onQueryChanged(Ljava/lang/String;)V", 0), new C12210b(2, m16213s1(), ConcertHubLocationViewModel.class, "updateSelection", "updateSelection(Lcom/apple/android/music/concerts/LocationOption;Lkotlin/jvm/functions/Function0;)V", 0), new C12211c(0, m16213s1(), ConcertHubLocationViewModel.class, "fetchNearbyLocation", "fetchNearbyLocation()V", 0), new C12212d(0, m16213s1(), ConcertHubLocationViewModel.class, "clearRecentLocations", "clearRecentLocations()V", 0));
            interfaceC25604n.mo31830t(c19340c);
            objMo31795A = c19340c;
        }
        C19340c c19340c2 = (C19340c) objMo31795A;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(1208839491);
        boolean zMo31797C = interfaceC25604n.mo31797C(this);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A2 == c26305a) {
            objMo31795A2 = new C4345B(this, 12);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C19811k1.m26315c(c19340c2, (InterfaceC21222a) objMo31795A2, null, interfaceC25604n, 0);
        interfaceC25604n.mo31804J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        String value = m16213s1().getSearchQueryStateFlow().getValue();
        return (value == null || value.length() == 0) ? "LocationSearch" : "LocationSearchResults";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Concerts";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    /* JADX INFO: renamed from: s1 */
    public final ConcertHubLocationViewModel m16213s1() {
        return (ConcertHubLocationViewModel) this.f43970a.getValue();
    }
}
