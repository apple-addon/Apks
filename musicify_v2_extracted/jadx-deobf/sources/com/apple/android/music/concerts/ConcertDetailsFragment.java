package com.apple.android.music.concerts;

import ai.C8535l;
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
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10055G;
import com.apple.android.music.R;
import com.apple.android.music.common.C11499E0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.EnumC13331b;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0280C;
import p035Bd.C0354c;
import p089E1.C0953M;
import p116F7.C1329l;
import p116F7.C1330m;
import p116F7.C1331n;
import p151H0.C1853i;
import p282N8.InterfaceC3946r;
import p368Rb.C5068n;
import p438V0.C7017y;
import p508Yb.AbstractC7975i;
import p529Zb.C8259f;
import p529Zb.InterfaceC8260g;
import p731k8.C19760X;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21240s;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23818g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/concerts/ConcertDetailsFragment;", "LYb/i;", "LN8/r;", "<init>", "()V", "Lcom/apple/android/music/concerts/l;", "uiState", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ConcertDetailsFragment extends AbstractC7975i implements InterfaceC3946r {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f43928g = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f43929a;

    /* JADX INFO: renamed from: b */
    public boolean f43930b;

    /* JADX INFO: renamed from: c */
    public String f43931c;

    /* JADX INFO: renamed from: d */
    public String f43932d;

    /* JADX INFO: renamed from: e */
    public String f43933e;

    /* JADX INFO: renamed from: f */
    public final C8259f f43934f;

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertDetailsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12192a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f43936b;

        public C12192a(InterfaceC25623t0 interfaceC25623t0) {
            this.f43936b = interfaceC25623t0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i10 = ConcertDetailsFragment.f43928g;
                InterfaceC12265l interfaceC12265l = (InterfaceC12265l) this.f43936b.getValue();
                ConcertDetailsFragment concertDetailsFragment = ConcertDetailsFragment.this;
                InterfaceC25623t0<Boolean> showTicketSheetState = concertDetailsFragment.m16211t1().getShowTicketSheetState();
                interfaceC25604n2.mo31810P(1042778258);
                boolean zMo31797C = interfaceC25604n2.mo31797C(concertDetailsFragment);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31797C || objMo31795A == c26305a) {
                    C12257d c12257d = new C12257d(1, concertDetailsFragment, ConcertDetailsFragment.class, "onLinkClicked", "onLinkClicked(Ljava/lang/String;)V", 0);
                    interfaceC25604n2.mo31830t(c12257d);
                    objMo31795A = c12257d;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) ((InterfaceC23818g) objMo31795A);
                interfaceC25604n2.mo31810P(1042780251);
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(concertDetailsFragment);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A2 == c26305a) {
                    C12258e c12258e = new C12258e(5, concertDetailsFragment, ConcertDetailsFragment.class, "onAddToCalendarClicked", "onAddToCalendarClicked(Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/ZoneId;Ljava/lang/String;)V", 0);
                    interfaceC25604n2.mo31830t(c12258e);
                    objMo31795A2 = c12258e;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21240s interfaceC21240s = (InterfaceC21240s) ((InterfaceC23818g) objMo31795A2);
                interfaceC25604n2.mo31810P(1042782523);
                boolean zMo31797C3 = interfaceC25604n2.mo31797C(concertDetailsFragment);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31797C3 || objMo31795A3 == c26305a) {
                    C12259f c12259f = new C12259f(1, concertDetailsFragment, ConcertDetailsFragment.class, "onVenueLocationClicked", "onVenueLocationClicked(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", 0);
                    interfaceC25604n2.mo31830t(c12259f);
                    objMo31795A3 = c12259f;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) ((InterfaceC23818g) objMo31795A3);
                interfaceC25604n2.mo31810P(1042784729);
                boolean zMo31797C4 = interfaceC25604n2.mo31797C(concertDetailsFragment);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31797C4 || objMo31795A4 == c26305a) {
                    C12260g c12260g = new C12260g(1, concertDetailsFragment, ConcertDetailsFragment.class, "onSetListCardClicked", "onSetListCardClicked(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", 0);
                    interfaceC25604n2.mo31830t(c12260g);
                    objMo31795A4 = c12260g;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21233l interfaceC21233l3 = (InterfaceC21233l) ((InterfaceC23818g) objMo31795A4);
                interfaceC25604n2.mo31810P(1042786972);
                boolean zMo31797C5 = interfaceC25604n2.mo31797C(concertDetailsFragment);
                Object objMo31795A5 = interfaceC25604n2.mo31795A();
                if (zMo31797C5 || objMo31795A5 == c26305a) {
                    C12261h c12261h = new C12261h(1, concertDetailsFragment, ConcertDetailsFragment.class, "onPlayableContentPlayed", "onPlayableContentPlayed(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", 0);
                    interfaceC25604n2.mo31830t(c12261h);
                    objMo31795A5 = c12261h;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21233l interfaceC21233l4 = (InterfaceC21233l) ((InterfaceC23818g) objMo31795A5);
                interfaceC25604n2.mo31810P(1042789044);
                boolean zMo31797C6 = interfaceC25604n2.mo31797C(concertDetailsFragment);
                Object objMo31795A6 = interfaceC25604n2.mo31795A();
                if (zMo31797C6 || objMo31795A6 == c26305a) {
                    C12262i c12262i = new C12262i(2, concertDetailsFragment, ConcertDetailsFragment.class, "onHeaderClicked", "onHeaderClicked(Ljava/lang/String;Ljava/lang/String;)V", 0);
                    interfaceC25604n2.mo31830t(c12262i);
                    objMo31795A6 = c12262i;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21237p interfaceC21237p = (InterfaceC21237p) ((InterfaceC23818g) objMo31795A6);
                interfaceC25604n2.mo31810P(1042790868);
                boolean zMo31797C7 = interfaceC25604n2.mo31797C(concertDetailsFragment);
                Object objMo31795A7 = interfaceC25604n2.mo31795A();
                if (zMo31797C7 || objMo31795A7 == c26305a) {
                    C12263j c12263j = new C12263j(3, concertDetailsFragment, ConcertDetailsFragment.class, "onLockupClicked", "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC25604n2.mo31830t(c12263j);
                    objMo31795A7 = c12263j;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21238q interfaceC21238q = (InterfaceC21238q) ((InterfaceC23818g) objMo31795A7);
                interfaceC25604n2.mo31810P(1042792824);
                boolean zMo31797C8 = interfaceC25604n2.mo31797C(concertDetailsFragment);
                Object objMo31795A8 = interfaceC25604n2.mo31795A();
                if (zMo31797C8 || objMo31795A8 == c26305a) {
                    C12264k c12264k = new C12264k(3, concertDetailsFragment, ConcertDetailsFragment.class, "onLockupLongClicked", "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC25604n2.mo31830t(c12264k);
                    objMo31795A8 = c12264k;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21238q interfaceC21238q2 = (InterfaceC21238q) ((InterfaceC23818g) objMo31795A8);
                interfaceC25604n2.mo31810P(2018654853);
                Resources resources = (Resources) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30410c);
                interfaceC25604n2.mo31810P(704985757);
                boolean zMo31809O = interfaceC25604n2.mo31809O(resources);
                Object objMo31795A9 = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A9 == c26305a) {
                    String string = resources.getString(R.string.share);
                    C19981l.m26524f(string, "getString(...)");
                    C7017y c7017y = null;
                    InterfaceC21233l interfaceC21233l5 = null;
                    objMo31795A9 = C0354c.m568l(new C0280C.d(string, R.drawable.ic_actionsheet_share, c7017y, interfaceC21233l5, new C1330m(concertDetailsFragment, 11), 12));
                    interfaceC25604n2.mo31830t(objMo31795A9);
                }
                List list = (List) objMo31795A9;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(1042796960);
                boolean zMo31797C9 = interfaceC25604n2.mo31797C(concertDetailsFragment);
                Object objMo31795A10 = interfaceC25604n2.mo31795A();
                if (zMo31797C9 || objMo31795A10 == c26305a) {
                    objMo31795A10 = new C1331n(concertDetailsFragment, 7);
                    interfaceC25604n2.mo31830t(objMo31795A10);
                }
                interfaceC25604n2.mo31804J();
                C19760X.m26297a(interfaceC12265l, showTicketSheetState, interfaceC21233l, interfaceC21240s, interfaceC21233l2, interfaceC21233l3, interfaceC21233l4, interfaceC21237p, interfaceC21238q, interfaceC21238q2, list, (InterfaceC21222a) objMo31795A10, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertDetailsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12193b extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C12193b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ConcertDetailsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertDetailsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12194c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12193b f43938a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12194c(C12193b c12193b) {
            super(0);
            this.f43938a = c12193b;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f43938a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertDetailsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12195d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f43939a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12195d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43939a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f43939a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertDetailsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12196e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f43940a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12196e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43940a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f43940a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public ConcertDetailsFragment() {
        C1329l c1329l = new C1329l(this, 11);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C12194c(new C12193b()));
        this.f43929a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ConcertDetailsViewModel.class), new C12195d(interfaceC8534kM11030a), new C12196e(interfaceC8534kM11030a), c1329l);
        this.f43930b = true;
        this.f43934f = new C8259f();
    }

    @Override // p282N8.InterfaceC3946r
    /* JADX INFO: renamed from: F0, reason: from getter */
    public final String getF43933e() {
        return this.f43933e;
    }

    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-120194222);
        C25520F.m31681a(C5068n.f17229h.mo31680b(this.f43934f), C1853i.m3073c(-1768472942, true, new C12192a(C21844b.m28510c(m16211t1().getConcertDetailsUiState(), interfaceC25604n)), interfaceC25604n), interfaceC25604n, 56);
        interfaceC25604n.mo31804J();
    }

    @Override // p508Yb.AbstractC7975i
    /* JADX INFO: renamed from: getHasDarkHeader, reason: from getter */
    public final boolean getF43930b() {
        return this.f43930b;
    }

    @Override // p508Yb.AbstractC7975i
    public final InterfaceC8260g getLockupFactory() {
        return this.f43934f;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        InterfaceC12265l value = m16211t1().getConcertDetailsUiState().getValue();
        if (m16211t1().getShowTicketSheetState().getValue().booleanValue()) {
            return "GetTickets";
        }
        if (value instanceof InterfaceC12265l.c) {
            return ((InterfaceC12265l.c) value).f44091e.getId();
        }
        if (value instanceof InterfaceC12265l.b) {
            return ((InterfaceC12265l.b) value).f44086a;
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "ConcertDetails";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.concert_details_menu;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final boolean onBackPressed() {
        EnumC13331b.m16921t(requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "Back", null, null, null);
        return super.onBackPressed();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f43931c = arguments != null ? arguments.getString("adamId") : null;
        Bundle arguments2 = getArguments();
        this.f43932d = arguments2 != null ? arguments2.getString("artist") : null;
        Bundle arguments3 = getArguments();
        this.f43933e = arguments3 != null ? arguments3.getString("intent_key_recommendation_id") : null;
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        pushPlayActivityFeatureName("concert_detail");
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem item) {
        InterfaceC12265l.c cVar;
        String str;
        C19981l.m26525g(item, "item");
        int itemId = item.getItemId();
        if (itemId == R.id.action_overflow) {
            MediaEntity concert = m16211t1().getConcert();
            if (concert != null) {
                getViewController().m16106E0(concert, C10055G.m14318o(new Pair(Integer.valueOf(R.id.nav_controller_view_tag), new WeakReference(C0953M.m1666g(this)))), 0, null);
            }
        } else {
            if (itemId != R.id.share) {
                return super.onOptionsItemSelected(item);
            }
            InterfaceC12265l value = m16211t1().getConcertDetailsUiState().getValue();
            if ((value instanceof InterfaceC12265l.c) && (str = (cVar = (InterfaceC12265l.c) value).f44098l) != null) {
                C11499E0 c11499e0 = C11499E0.f41622a;
                Context contextRequireContext = requireContext();
                C19981l.m26524f(contextRequireContext, "requireContext(...)");
                c11499e0.getClass();
                C11499E0.m15771b(contextRequireContext, str, cVar.f44097k);
                return true;
            }
        }
        return true;
    }

    @Override // p508Yb.AbstractC7975i
    public final void setHasDarkHeader(boolean z10) {
        this.f43930b = z10;
    }

    /* JADX INFO: renamed from: t1 */
    public final ConcertDetailsViewModel m16211t1() {
        return (ConcertDetailsViewModel) this.f43929a.getValue();
    }
}
