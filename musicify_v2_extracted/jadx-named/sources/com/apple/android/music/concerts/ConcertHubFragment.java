package com.apple.android.music.concerts;

import ai.C8535l;
import ai.C8543t;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.common.C11499E0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0280C;
import p151H0.C1853i;
import p298O4.C4344A;
import p368Rb.C5068n;
import p424U5.C6626J;
import p508Yb.AbstractC7975i;
import p529Zb.InterfaceC8260g;
import p567b9.C9894o;
import p710j8.C19329C;
import p710j8.C19345h;
import p710j8.C19361x;
import p731k8.C19747S1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.C25520F;
import p984z0.C25555V;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23818g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0014²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0007\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\t\u001a\u0004\u0018\u00010\b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/concerts/ConcertHubFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/concerts/y;", "shelvesUiState", "Lj8/C;", "locationFilterState", "Lj8/x;", "dateFilterState", "", "Lj8/A;", "genreFilterState", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "allGenres", "showTooltip", "", "LBa/C$d;", "accumulator", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ConcertHubFragment extends AbstractC7975i {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f43952d = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f43953a;

    /* JADX INFO: renamed from: b */
    public final C19345h f43954b;

    /* JADX INFO: renamed from: c */
    public String f43955c;

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12202a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f43957b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0 f43958c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25623t0 f43959d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC25623t0 f43960e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC25623t0 f43961f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC25623t0 f43962g;

        public C12202a(InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25623t0 interfaceC25623t2, InterfaceC25623t0 interfaceC25623t3, InterfaceC25623t0 interfaceC25623t4, InterfaceC25623t0 interfaceC25623t5) {
            this.f43957b = interfaceC25623t0;
            this.f43958c = interfaceC25623t1;
            this.f43959d = interfaceC25623t2;
            this.f43960e = interfaceC25623t3;
            this.f43961f = interfaceC25623t4;
            this.f43962g = interfaceC25623t5;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i10 = ConcertHubFragment.f43952d;
                InterfaceC12278y interfaceC12278y = (InterfaceC12278y) this.f43957b.getValue();
                interfaceC25604n2.mo31810P(96354553);
                ConcertHubFragment concertHubFragment = ConcertHubFragment.this;
                boolean zMo31797C = interfaceC25604n2.mo31797C(concertHubFragment);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new C12266m(1, concertHubFragment, ConcertHubFragment.class, "onDatesUpdated", "onDatesUpdated(Lcom/apple/android/music/concerts/DateOption;)V", 0);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) ((InterfaceC23818g) objMo31795A);
                interfaceC25604n2.mo31810P(96356954);
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(concertHubFragment);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A2 == c26305a) {
                    C12269p c12269p = new C12269p(1, concertHubFragment, ConcertHubFragment.class, "onGenresUpdated", "onGenresUpdated(Ljava/util/Set;)V", 0);
                    interfaceC25604n2.mo31830t(c12269p);
                    objMo31795A2 = c12269p;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) ((InterfaceC23818g) objMo31795A2);
                C19329C c19329c = (C19329C) this.f43958c.getValue();
                C19361x c19361x = (C19361x) this.f43959d.getValue();
                Set set = (Set) this.f43960e.getValue();
                interfaceC25604n2.mo31810P(96364602);
                boolean zMo31797C3 = interfaceC25604n2.mo31797C(concertHubFragment);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31797C3 || objMo31795A3 == c26305a) {
                    C12270q c12270q = new C12270q(2, concertHubFragment, ConcertHubFragment.class, "onHeaderClicked", "onHeaderClicked(Ljava/lang/String;Ljava/lang/String;)V", 0);
                    interfaceC25604n2.mo31830t(c12270q);
                    objMo31795A3 = c12270q;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21237p interfaceC21237p = (InterfaceC21237p) ((InterfaceC23818g) objMo31795A3);
                interfaceC25604n2.mo31810P(96367034);
                boolean zMo31797C4 = interfaceC25604n2.mo31797C(concertHubFragment);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31797C4 || objMo31795A4 == c26305a) {
                    C12271r c12271r = new C12271r(3, concertHubFragment, ConcertHubFragment.class, "onLockupClicked", "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC25604n2.mo31830t(c12271r);
                    objMo31795A4 = c12271r;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21238q interfaceC21238q = (InterfaceC21238q) ((InterfaceC23818g) objMo31795A4);
                interfaceC25604n2.mo31810P(96369598);
                boolean zMo31797C5 = interfaceC25604n2.mo31797C(concertHubFragment);
                Object objMo31795A5 = interfaceC25604n2.mo31795A();
                if (zMo31797C5 || objMo31795A5 == c26305a) {
                    C12272s c12272s = new C12272s(3, concertHubFragment, ConcertHubFragment.class, "onLockupLongClicked", "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC25604n2.mo31830t(c12272s);
                    objMo31795A5 = c12272s;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21238q interfaceC21238q2 = (InterfaceC21238q) ((InterfaceC23818g) objMo31795A5);
                MediaEntity[] mediaEntityArr = (MediaEntity[]) this.f43961f.getValue();
                InterfaceC25623t0<Boolean> showDateBottomSheetState = concertHubFragment.m16212t1().getShowDateBottomSheetState();
                ConcertHubViewModel concertHubViewModelM16212t1 = concertHubFragment.m16212t1();
                interfaceC25604n2.mo31810P(96376114);
                boolean zMo31797C6 = interfaceC25604n2.mo31797C(concertHubViewModelM16212t1);
                Object objMo31795A6 = interfaceC25604n2.mo31795A();
                if (zMo31797C6 || objMo31795A6 == c26305a) {
                    objMo31795A6 = new C12273t(0, concertHubViewModelM16212t1, ConcertHubViewModel.class, "showGenresBottomSheet", "showGenresBottomSheet()V", 0);
                    interfaceC25604n2.mo31830t(objMo31795A6);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) ((InterfaceC23818g) objMo31795A6);
                ConcertHubViewModel concertHubViewModelM16212t2 = concertHubFragment.m16212t1();
                interfaceC25604n2.mo31810P(96378581);
                boolean zMo31797C7 = interfaceC25604n2.mo31797C(concertHubViewModelM16212t2);
                Object objMo31795A7 = interfaceC25604n2.mo31795A();
                if (zMo31797C7 || objMo31795A7 == c26305a) {
                    objMo31795A7 = new C12274u(0, concertHubViewModelM16212t2, ConcertHubViewModel.class, "dismissGenresBottomSheet", "dismissGenresBottomSheet()V", 0);
                    interfaceC25604n2.mo31830t(objMo31795A7);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) ((InterfaceC23818g) objMo31795A7);
                interfaceC25604n2.mo31810P(96381021);
                boolean zMo31797C8 = interfaceC25604n2.mo31797C(concertHubFragment);
                Object objMo31795A8 = interfaceC25604n2.mo31795A();
                if (zMo31797C8 || objMo31795A8 == c26305a) {
                    C12275v c12275v = new C12275v(0, concertHubFragment, ConcertHubFragment.class, "showLocationPicker", "showLocationPicker()V", 0);
                    interfaceC25604n2.mo31830t(c12275v);
                    objMo31795A8 = c12275v;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) ((InterfaceC23818g) objMo31795A8);
                interfaceC25604n2.mo31810P(96383777);
                boolean zMo31797C9 = interfaceC25604n2.mo31797C(concertHubFragment);
                Object objMo31795A9 = interfaceC25604n2.mo31795A();
                if (zMo31797C9 || objMo31795A9 == c26305a) {
                    C12276w c12276w = new C12276w(0, concertHubFragment, ConcertHubFragment.class, "onRemoveFiltersClicked", "onRemoveFiltersClicked()V", 0);
                    interfaceC25604n2.mo31830t(c12276w);
                    objMo31795A9 = c12276w;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21222a interfaceC21222a4 = (InterfaceC21222a) ((InterfaceC23818g) objMo31795A9);
                interfaceC25604n2.mo31810P(96386500);
                boolean zMo31797C10 = interfaceC25604n2.mo31797C(concertHubFragment);
                Object objMo31795A10 = interfaceC25604n2.mo31795A();
                if (zMo31797C10 || objMo31795A10 == c26305a) {
                    C12267n c12267n = new C12267n(1, concertHubFragment, ConcertHubFragment.class, "onSelectedLocationUpdated", "onSelectedLocationUpdated(Lcom/apple/android/music/concerts/LocationOption;)V", 0);
                    interfaceC25604n2.mo31830t(c12267n);
                    objMo31795A10 = c12267n;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21233l interfaceC21233l3 = (InterfaceC21233l) ((InterfaceC23818g) objMo31795A10);
                C19329C c19329c2 = (C19329C) this.f43962g.getValue();
                interfaceC25604n2.mo31810P(96390849);
                boolean zMo31797C11 = interfaceC25604n2.mo31797C(concertHubFragment);
                Object objMo31795A11 = interfaceC25604n2.mo31795A();
                if (zMo31797C11 || objMo31795A11 == c26305a) {
                    C12268o c12268o = new C12268o(1, concertHubFragment, ConcertHubFragment.class, "dismissLocationTooltip", "dismissLocationTooltip(Lcom/apple/android/music/concerts/LocationOption;)V", 0);
                    interfaceC25604n2.mo31830t(c12268o);
                    objMo31795A11 = c12268o;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21233l interfaceC21233l4 = (InterfaceC21233l) ((InterfaceC23818g) objMo31795A11);
                interfaceC25604n2.mo31810P(2069940645);
                Resources resources = (Resources) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30410c);
                String str = concertHubFragment.f43955c;
                interfaceC25604n2.mo31810P(-599336180);
                boolean zMo31809O = interfaceC25604n2.mo31809O(str) | interfaceC25604n2.mo31809O(resources);
                Object objMo31795A12 = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A12 == c26305a) {
                    C8543t c8543tM11031b = C8535l.m11031b(new C9894o(2));
                    if (concertHubFragment.f43955c != null) {
                        List list = (List) c8543tM11031b.getValue();
                        String string = resources.getString(R.string.share);
                        C19981l.m26524f(string, "getString(...)");
                        list.add(new C0280C.d(string, R.drawable.ic_actionsheet_share, null, null, new C4344A(concertHubFragment, 6), 12));
                    }
                    objMo31795A12 = c8543tM11031b.isInitialized() ? (List) c8543tM11031b.getValue() : null;
                    interfaceC25604n2.mo31830t(objMo31795A12);
                }
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31804J();
                C19747S1.m26287a(interfaceC12278y, interfaceC21233l, interfaceC21233l2, c19329c, c19361x, set, interfaceC21237p, interfaceC21238q, interfaceC21238q2, mediaEntityArr, showDateBottomSheetState, interfaceC21222a, interfaceC21222a2, interfaceC21222a3, interfaceC21222a4, interfaceC21233l3, c19329c2, interfaceC21233l4, (List) objMo31795A12, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12204c extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C12204c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ConcertHubFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12205d extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12204c f43964a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12205d(C12204c c12204c) {
            super(0);
            this.f43964a = c12204c;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f43964a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12206e extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f43965a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12206e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43965a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f43965a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12207f extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f43966a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12207f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43966a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f43966a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12208g extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f43968b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12208g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43968b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f43968b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = ConcertHubFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public ConcertHubFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C12205d(new C12204c()));
        this.f43953a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ConcertHubViewModel.class), new C12206e(interfaceC8534kM11030a), new C12207f(interfaceC8534kM11030a), new C12208g(interfaceC8534kM11030a));
        this.f43954b = new C19345h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-1069242510);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m16212t1().getShelvesUiStateFlow(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(m16212t1().getSelectedLocationStateFlow(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c3 = C21844b.m28510c(m16212t1().getSelectedDateRangeStateFlow(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c4 = C21844b.m28510c(m16212t1().getSelectedGenresStateFlow(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c5 = C21844b.m28510c(m16212t1().getAllGenres(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c6 = C21844b.m28510c(m16212t1().getShowTooltipStateFlow(), interfaceC25604n);
        Boolean value = m16212t1().getShowDateBottomSheetState().getValue();
        MediaEntity[] mediaEntityArr = (MediaEntity[]) interfaceC25623t0M28510c5.getValue();
        interfaceC25604n.mo31810P(-1008702066);
        boolean zMo31797C = interfaceC25604n.mo31797C(this) | interfaceC25604n.mo31809O(interfaceC25623t0M28510c5);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C6626J(this, 4, interfaceC25623t0M28510c5);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31748a(value, mediaEntityArr, (InterfaceC21233l) objMo31795A, interfaceC25604n);
        C25520F.m31681a(C5068n.f17229h.mo31680b(this.f43954b), C1853i.m3073c(-1608701262, true, new C12202a(interfaceC25623t0M28510c, interfaceC25623t0M28510c2, interfaceC25623t0M28510c3, interfaceC25623t0M28510c4, interfaceC25623t0M28510c5, interfaceC25623t0M28510c6), interfaceC25604n), interfaceC25604n, 56);
        interfaceC25604n.mo31804J();
    }

    @Override // p508Yb.AbstractC7975i
    public final InterfaceC8260g getLockupFactory() {
        return this.f43954b;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        if (m16212t1().getShowDateBottomSheetState().getValue().booleanValue()) {
            return "DatePicker";
        }
        if (m16212t1().getAllGenres().getValue() != null) {
            return "GenrePicker";
        }
        return (!m16212t1().getIsLocationHydrated() || m16212t1().getSelectedLocationStateFlow().getValue() == null) ? "ConcertsLandingNoLocation" : "ConcertsLanding";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Concerts";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.concert_hub_menu;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("playActivityFeatureName") : null;
        if (string != null) {
            setPlayActivityFeatureName(string);
        }
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        Bundle arguments = getArguments();
        this.f43955c = arguments != null ? arguments.getString("url") : null;
        invalidateOptionsMenu();
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentHidden(boolean z10) {
        super.onFragmentHidden(z10);
        Context context = getContext();
        if (context != null) {
            m16212t1().initUIStates(context);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
        if (item.getItemId() != R.id.share) {
            return super.onOptionsItemSelected(item);
        }
        String str = this.f43955c;
        if (str == null) {
            return true;
        }
        C11499E0 c11499e0 = C11499E0.f41622a;
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        c11499e0.getClass();
        C11499E0.m15771b(contextRequireContext, str, null);
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        Context context = getContext();
        if (context != null) {
            m16212t1().initUIStates(context);
        }
    }

    /* JADX INFO: renamed from: t1 */
    public final ConcertHubViewModel m16212t1() {
        return (ConcertHubViewModel) this.f43953a.getValue();
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12203b implements InterfaceC25546Q {
        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
        }
    }
}
