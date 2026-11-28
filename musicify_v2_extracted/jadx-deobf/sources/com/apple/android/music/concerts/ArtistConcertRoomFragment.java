package com.apple.android.music.concerts;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.common.C11499E0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p298O4.C4388u;
import p368Rb.C5068n;
import p508Yb.AbstractC7975i;
import p529Zb.C8259f;
import p529Zb.InterfaceC8260g;
import p731k8.C19801i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23818g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/concerts/c;", "uiState", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ArtistConcertRoomFragment extends AbstractC7975i {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f43906d = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f43907a;

    /* JADX INFO: renamed from: b */
    public final C8259f f43908b;

    /* JADX INFO: renamed from: c */
    public String f43909c;

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ArtistConcertRoomFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12181a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f43911b;

        public C12181a(InterfaceC25623t0 interfaceC25623t0) {
            this.f43911b = interfaceC25623t0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i10 = ArtistConcertRoomFragment.f43906d;
                InterfaceC12256c interfaceC12256c = (InterfaceC12256c) this.f43911b.getValue();
                interfaceC25604n2.mo31810P(1075184450);
                ArtistConcertRoomFragment artistConcertRoomFragment = ArtistConcertRoomFragment.this;
                boolean zMo31797C = interfaceC25604n2.mo31797C(artistConcertRoomFragment);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31797C || objMo31795A == c26305a) {
                    C12254a c12254a = new C12254a(3, artistConcertRoomFragment, ArtistConcertRoomFragment.class, "onLockupClicked", "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC25604n2.mo31830t(c12254a);
                    objMo31795A = c12254a;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21238q interfaceC21238q = (InterfaceC21238q) ((InterfaceC23818g) objMo31795A);
                interfaceC25604n2.mo31810P(1075186406);
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(artistConcertRoomFragment);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A2 == c26305a) {
                    C12255b c12255b = new C12255b(3, artistConcertRoomFragment, ArtistConcertRoomFragment.class, "onLockupLongClicked", "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC25604n2.mo31830t(c12255b);
                    objMo31795A2 = c12255b;
                }
                interfaceC25604n2.mo31804J();
                C19801i.m26308a(interfaceC12256c, interfaceC21238q, (InterfaceC21238q) ((InterfaceC23818g) objMo31795A2), artistConcertRoomFragment, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ArtistConcertRoomFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12182b extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C12182b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ArtistConcertRoomFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ArtistConcertRoomFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12183c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12182b f43913a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12183c(C12182b c12182b) {
            super(0);
            this.f43913a = c12182b;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f43913a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ArtistConcertRoomFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12184d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f43914a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12184d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43914a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f43914a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ArtistConcertRoomFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12185e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f43915a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12185e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f43915a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f43915a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public ArtistConcertRoomFragment() {
        C4388u c4388u = new C4388u(this, 7);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C12183c(new C12182b()));
        this.f43907a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ArtistConcertRoomViewModel.class), new C12184d(interfaceC8534kM11030a), new C12185e(interfaceC8534kM11030a), c4388u);
        this.f43908b = new C8259f();
    }

    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-1003328882);
        C25520F.m31681a(C5068n.f17229h.mo31680b(this.f43908b), C1853i.m3073c(-935051826, true, new C12181a(C21844b.m28510c(((ArtistConcertRoomViewModel) this.f43907a.getValue()).getUiState(), interfaceC25604n)), interfaceC25604n), interfaceC25604n, 56);
        interfaceC25604n.mo31804J();
    }

    @Override // p508Yb.AbstractC7975i
    public final InterfaceC8260g getLockupFactory() {
        return this.f43908b;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        String str;
        InterfaceC12256c value = ((ArtistConcertRoomViewModel) this.f43907a.getValue()).getUiState().getValue();
        if (value instanceof InterfaceC12256c.c) {
            String id2 = ((InterfaceC12256c.c) value).f44084a.getId();
            if (id2 != null) {
                return "UpcomingShows_".concat(id2);
            }
            return null;
        }
        if (!(value instanceof InterfaceC12256c.b) || (str = ((InterfaceC12256c.b) value).f44083a) == null) {
            return null;
        }
        return "UpcomingShows_".concat(str);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "SeeAll";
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
        this.f43909c = arguments != null ? arguments.getString("adamId") : null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
        if (item.getItemId() != R.id.share) {
            return super.onOptionsItemSelected(item);
        }
        String shareUrl = ((ArtistConcertRoomViewModel) this.f43907a.getValue()).getShareUrl();
        if (shareUrl == null) {
            return true;
        }
        C11499E0 c11499e0 = C11499E0.f41622a;
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        c11499e0.getClass();
        C11499E0.m15771b(contextRequireContext, shareUrl, null);
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPrepareOptionsMenu(Menu menu) {
        C19981l.m26525g(menu, "menu");
        MenuItem menuItemFindItem = menu.findItem(R.id.share);
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(((ArtistConcertRoomViewModel) this.f43907a.getValue()).getShareUrl() != null);
        }
    }
}
