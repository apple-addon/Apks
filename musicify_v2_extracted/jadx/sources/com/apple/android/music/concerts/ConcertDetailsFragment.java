package com.apple.android.music.concerts;

import Ba.C;
import E1.M;
import V0.C2558y;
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
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.common.E0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p221k8.X;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/concerts/ConcertDetailsFragment;", "LYb/i;", "LN8/r;", "<init>", "()V", "Lcom/apple/android/music/concerts/l;", "uiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConcertDetailsFragment extends Yb.i implements N8.r {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f42721g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f42722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f42723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f42724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f42725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f42726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Zb.f f42727f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f42729b;

        public a(InterfaceC7000t0 interfaceC7000t0) {
            this.f42729b = interfaceC7000t0;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i10 = ConcertDetailsFragment.f42721g;
                l lVar = (l) this.f42729b.getValue();
                ConcertDetailsFragment concertDetailsFragment = ConcertDetailsFragment.this;
                InterfaceC7000t0<Boolean> showTicketSheetState = concertDetailsFragment.t1().getShowTicketSheetState();
                interfaceC6988n2.P(1042778258);
                boolean zC = interfaceC6988n2.C(concertDetailsFragment);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zC || objA == c0912a) {
                    com.apple.android.music.concerts.d dVar = new com.apple.android.music.concerts.d(1, concertDetailsFragment, ConcertDetailsFragment.class, "onLinkClicked", "onLinkClicked(Ljava/lang/String;)V", 0);
                    interfaceC6988n2.t(dVar);
                    objA = dVar;
                }
                interfaceC6988n2.J();
                p308oi.l lVar2 = (p308oi.l) ((p445vi.g) objA);
                interfaceC6988n2.P(1042780251);
                boolean zC2 = interfaceC6988n2.C(concertDetailsFragment);
                Object objA2 = interfaceC6988n2.A();
                if (zC2 || objA2 == c0912a) {
                    com.apple.android.music.concerts.e eVar = new com.apple.android.music.concerts.e(5, concertDetailsFragment, ConcertDetailsFragment.class, "onAddToCalendarClicked", "onAddToCalendarClicked(Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/ZoneId;Ljava/lang/String;)V", 0);
                    interfaceC6988n2.t(eVar);
                    objA2 = eVar;
                }
                interfaceC6988n2.J();
                p308oi.s sVar = (p308oi.s) ((p445vi.g) objA2);
                interfaceC6988n2.P(1042782523);
                boolean zC3 = interfaceC6988n2.C(concertDetailsFragment);
                Object objA3 = interfaceC6988n2.A();
                if (zC3 || objA3 == c0912a) {
                    f fVar = new f(1, concertDetailsFragment, ConcertDetailsFragment.class, "onVenueLocationClicked", "onVenueLocationClicked(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", 0);
                    interfaceC6988n2.t(fVar);
                    objA3 = fVar;
                }
                interfaceC6988n2.J();
                p308oi.l lVar3 = (p308oi.l) ((p445vi.g) objA3);
                interfaceC6988n2.P(1042784729);
                boolean zC4 = interfaceC6988n2.C(concertDetailsFragment);
                Object objA4 = interfaceC6988n2.A();
                if (zC4 || objA4 == c0912a) {
                    g gVar = new g(1, concertDetailsFragment, ConcertDetailsFragment.class, "onSetListCardClicked", "onSetListCardClicked(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", 0);
                    interfaceC6988n2.t(gVar);
                    objA4 = gVar;
                }
                interfaceC6988n2.J();
                p308oi.l lVar4 = (p308oi.l) ((p445vi.g) objA4);
                interfaceC6988n2.P(1042786972);
                boolean zC5 = interfaceC6988n2.C(concertDetailsFragment);
                Object objA5 = interfaceC6988n2.A();
                if (zC5 || objA5 == c0912a) {
                    h hVar = new h(1, concertDetailsFragment, ConcertDetailsFragment.class, "onPlayableContentPlayed", "onPlayableContentPlayed(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", 0);
                    interfaceC6988n2.t(hVar);
                    objA5 = hVar;
                }
                interfaceC6988n2.J();
                p308oi.l lVar5 = (p308oi.l) ((p445vi.g) objA5);
                interfaceC6988n2.P(1042789044);
                boolean zC6 = interfaceC6988n2.C(concertDetailsFragment);
                Object objA6 = interfaceC6988n2.A();
                if (zC6 || objA6 == c0912a) {
                    i iVar = new i(2, concertDetailsFragment, ConcertDetailsFragment.class, "onHeaderClicked", "onHeaderClicked(Ljava/lang/String;Ljava/lang/String;)V", 0);
                    interfaceC6988n2.t(iVar);
                    objA6 = iVar;
                }
                interfaceC6988n2.J();
                p308oi.p pVar = (p308oi.p) ((p445vi.g) objA6);
                interfaceC6988n2.P(1042790868);
                boolean zC7 = interfaceC6988n2.C(concertDetailsFragment);
                Object objA7 = interfaceC6988n2.A();
                if (zC7 || objA7 == c0912a) {
                    j jVar = new j(3, concertDetailsFragment, ConcertDetailsFragment.class, "onLockupClicked", "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC6988n2.t(jVar);
                    objA7 = jVar;
                }
                interfaceC6988n2.J();
                p308oi.q qVar = (p308oi.q) ((p445vi.g) objA7);
                interfaceC6988n2.P(1042792824);
                boolean zC8 = interfaceC6988n2.C(concertDetailsFragment);
                Object objA8 = interfaceC6988n2.A();
                if (zC8 || objA8 == c0912a) {
                    k kVar = new k(3, concertDetailsFragment, ConcertDetailsFragment.class, "onLockupLongClicked", "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC6988n2.t(kVar);
                    objA8 = kVar;
                }
                interfaceC6988n2.J();
                p308oi.q qVar2 = (p308oi.q) ((p445vi.g) objA8);
                interfaceC6988n2.P(2018654853);
                Resources resources = (Resources) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29973c);
                interfaceC6988n2.P(704985757);
                boolean zO = interfaceC6988n2.O(resources);
                Object objA9 = interfaceC6988n2.A();
                if (zO || objA9 == c0912a) {
                    String string = resources.getString(R.string.share);
                    kotlin.jvm.internal.l.f(string, "getString(...)");
                    C2558y c2558y = null;
                    p308oi.l lVar6 = null;
                    objA9 = Bd.c.l(new C.d(string, R.drawable.ic_actionsheet_share, c2558y, lVar6, new F7.m(concertDetailsFragment, 11), 12));
                    interfaceC6988n2.t(objA9);
                }
                List list = (List) objA9;
                interfaceC6988n2.J();
                interfaceC6988n2.J();
                interfaceC6988n2.P(1042796960);
                boolean zC9 = interfaceC6988n2.C(concertDetailsFragment);
                Object objA10 = interfaceC6988n2.A();
                if (zC9 || objA10 == c0912a) {
                    objA10 = new F7.n(concertDetailsFragment, 7);
                    interfaceC6988n2.t(objA10);
                }
                interfaceC6988n2.J();
                X.a(lVar, showTicketSheetState, lVar2, sVar, lVar3, lVar4, lVar5, pVar, qVar, qVar2, list, (p308oi.a) objA10, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ConcertDetailsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f42731a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar) {
            super(0);
            this.f42731a = bVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f42731a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f42732a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f42732a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f42732a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f42733a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f42733a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f42733a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public ConcertDetailsFragment() {
        F7.l lVar = new F7.l(this, 11);
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new c(new b()));
        this.f42722a = a0.a(this, G.f62970a.b(ConcertDetailsViewModel.class), new d(kVarA), new e(kVarA), lVar);
        this.f42723b = true;
        this.f42727f = new Zb.f();
    }

    @Override // N8.r
    /* JADX INFO: renamed from: F0, reason: from getter */
    public final String getF42726e() {
        return this.f42726e;
    }

    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-120194222);
        F.a(Rb.n.f17013h.b(this.f42727f), H0.i.c(-1768472942, true, new a(p333q3.b.c(t1().getConcertDetailsUiState(), interfaceC6988n)), interfaceC6988n), interfaceC6988n, 56);
        interfaceC6988n.J();
    }

    @Override // Yb.i
    /* JADX INFO: renamed from: getHasDarkHeader, reason: from getter */
    public final boolean getF42723b() {
        return this.f42723b;
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
        return this.f42727f;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        l value = t1().getConcertDetailsUiState().getValue();
        if (t1().getShowTicketSheetState().getValue().booleanValue()) {
            return "GetTickets";
        }
        if (value instanceof l.c) {
            return ((l.c) value).f42884e.getId();
        }
        if (value instanceof l.b) {
            return ((l.b) value).f42879a;
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "ConcertDetails";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.concert_details_menu;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
        com.apple.android.music.metrics.b.t(requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "Back", null, null, null);
        return super.onBackPressed();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f42724c = arguments != null ? arguments.getString("adamId") : null;
        Bundle arguments2 = getArguments();
        this.f42725d = arguments2 != null ? arguments2.getString("artist") : null;
        Bundle arguments3 = getArguments();
        this.f42726e = arguments3 != null ? arguments3.getString("intent_key_recommendation_id") : null;
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        pushPlayActivityFeatureName("concert_detail");
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem item) {
        l.c cVar;
        String str;
        kotlin.jvm.internal.l.g(item, "item");
        int itemId = item.getItemId();
        if (itemId == R.id.action_overflow) {
            MediaEntity concert = t1().getConcert();
            if (concert != null) {
                getViewController().E0(concert, p042bi.G.o(new Pair(Integer.valueOf(R.id.nav_controller_view_tag), new WeakReference(M.g(this)))), 0, null);
            }
        } else {
            if (itemId != R.id.share) {
                return super.onOptionsItemSelected(item);
            }
            l value = t1().getConcertDetailsUiState().getValue();
            if ((value instanceof l.c) && (str = (cVar = (l.c) value).l) != null) {
                E0 e10 = E0.f40437a;
                Context contextRequireContext = requireContext();
                kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                e10.getClass();
                E0.b(contextRequireContext, str, cVar.f42890k);
                return true;
            }
        }
        return true;
    }

    @Override // Yb.i
    public final void setHasDarkHeader(boolean z10) {
        this.f42723b = z10;
    }

    public final ConcertDetailsViewModel t1() {
        return (ConcertDetailsViewModel) this.f42722a.getValue();
    }
}
