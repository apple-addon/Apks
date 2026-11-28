package com.apple.android.music.concerts;

import O4.C1810u;
import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.common.E0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p221k8.C5194i;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/concerts/c;", "uiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtistConcertRoomFragment extends Yb.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f42699d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f42700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zb.f f42701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f42702c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f42704b;

        public a(InterfaceC7000t0 interfaceC7000t0) {
            this.f42704b = interfaceC7000t0;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i10 = ArtistConcertRoomFragment.f42699d;
                com.apple.android.music.concerts.c cVar = (com.apple.android.music.concerts.c) this.f42704b.getValue();
                interfaceC6988n2.P(1075184450);
                ArtistConcertRoomFragment artistConcertRoomFragment = ArtistConcertRoomFragment.this;
                boolean zC = interfaceC6988n2.C(artistConcertRoomFragment);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zC || objA == c0912a) {
                    com.apple.android.music.concerts.a aVar = new com.apple.android.music.concerts.a(3, artistConcertRoomFragment, ArtistConcertRoomFragment.class, "onLockupClicked", "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC6988n2.t(aVar);
                    objA = aVar;
                }
                interfaceC6988n2.J();
                p308oi.q qVar = (p308oi.q) ((p445vi.g) objA);
                interfaceC6988n2.P(1075186406);
                boolean zC2 = interfaceC6988n2.C(artistConcertRoomFragment);
                Object objA2 = interfaceC6988n2.A();
                if (zC2 || objA2 == c0912a) {
                    com.apple.android.music.concerts.b bVar = new com.apple.android.music.concerts.b(3, artistConcertRoomFragment, ArtistConcertRoomFragment.class, "onLockupLongClicked", "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC6988n2.t(bVar);
                    objA2 = bVar;
                }
                interfaceC6988n2.J();
                C5194i.a(cVar, qVar, (p308oi.q) ((p445vi.g) objA2), artistConcertRoomFragment, interfaceC6988n2, 0);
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
            return ArtistConcertRoomFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f42706a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar) {
            super(0);
            this.f42706a = bVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f42706a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f42707a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f42707a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f42707a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f42708a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f42708a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f42708a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public ArtistConcertRoomFragment() {
        C1810u c1810u = new C1810u(this, 7);
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new c(new b()));
        this.f42700a = a0.a(this, G.f62970a.b(ArtistConcertRoomViewModel.class), new d(kVarA), new e(kVarA), c1810u);
        this.f42701b = new Zb.f();
    }

    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-1003328882);
        F.a(Rb.n.f17013h.b(this.f42701b), H0.i.c(-935051826, true, new a(p333q3.b.c(((ArtistConcertRoomViewModel) this.f42700a.getValue()).getUiState(), interfaceC6988n)), interfaceC6988n), interfaceC6988n, 56);
        interfaceC6988n.J();
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
        return this.f42701b;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        String str;
        com.apple.android.music.concerts.c value = ((ArtistConcertRoomViewModel) this.f42700a.getValue()).getUiState().getValue();
        if (value instanceof com.apple.android.music.concerts.c.C0512c) {
            String id2 = ((com.apple.android.music.concerts.c.C0512c) value).f42877a.getId();
            if (id2 != null) {
                return "UpcomingShows_".concat(id2);
            }
            return null;
        }
        if (!(value instanceof com.apple.android.music.concerts.c.b) || (str = ((com.apple.android.music.concerts.c.b) value).f42876a) == null) {
            return null;
        }
        return "UpcomingShows_".concat(str);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "SeeAll";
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
        this.f42702c = arguments != null ? arguments.getString("adamId") : null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        if (item.getItemId() != R.id.share) {
            return super.onOptionsItemSelected(item);
        }
        String shareUrl = ((ArtistConcertRoomViewModel) this.f42700a.getValue()).getShareUrl();
        if (shareUrl == null) {
            return true;
        }
        E0 e10 = E0.f40437a;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        e10.getClass();
        E0.b(contextRequireContext, shareUrl, null);
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(Menu menu) {
        kotlin.jvm.internal.l.g(menu, "menu");
        MenuItem menuItemFindItem = menu.findItem(R.id.share);
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(((ArtistConcertRoomViewModel) this.f42700a.getValue()).getShareUrl() != null);
        }
    }
}
