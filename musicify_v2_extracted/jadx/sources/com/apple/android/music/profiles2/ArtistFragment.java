package com.apple.android.music.profiles2;

import Ba.W;
import Ba.X;
import Ck.V;
import Ck.e0;
import E1.M;
import Gj.A;
import I.Q;
import K.F;
import L0.m;
import M9.p;
import N5.B;
import O.C1760l;
import Sa.C2142p;
import Sa.C2144s;
import Sa.r;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.room2.PathRoomFragment;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.n;
import p020ai.k;
import p020ai.l;
import p020ai.t;
import p042bi.C3140d;
import p042bi.H;
import p202ja.C5107c;
import p242la.C5320a0;
import p242la.C5323b0;
import p242la.C5326c0;
import p242la.C5328d;
import p242la.C5377t1;
import p242la.C5383v1;
import p242la.I;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/profiles2/ArtistFragment;", "LYb/i;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtistFragment extends Yb.i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f47871f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f47872a = l.b(new m(4));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f47873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f47874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f47875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C5377t1 f47876e;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p308oi.a<Boolean> {
        @Override // p308oi.a
        public final Boolean invoke() {
            return Boolean.valueOf(((ArtistFragment) this.receiver).isAddMusicMode());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends C5267k implements p308oi.a<String> {
        @Override // p308oi.a
        public final String invoke() {
            ArtistFragment artistFragment = (ArtistFragment) this.receiver;
            int i10 = ArtistFragment.f47871f;
            return artistFragment.u1();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c extends C5267k implements p308oi.a<Boolean> {
        @Override // p308oi.a
        public final Boolean invoke() {
            ArtistFragment artistFragment = (ArtistFragment) this.receiver;
            int i10 = ArtistFragment.f47871f;
            artistFragment.getClass();
            return Boolean.valueOf((C5107c.c() || artistFragment.isAddMusicMode()) ? false : true);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            ArtistFragment artistFragment = (ArtistFragment) this.receiver;
            int i10 = ArtistFragment.f47871f;
            artistFragment.getClass();
            String str = p220k7.f.f61884a;
            if (artistFragment.impressionLogger.e(str) == null) {
                N8.c.b bVar = new N8.c.b();
                bVar.f13233a = str;
                bVar.f13240h = str;
                bVar.f13234b = "bubbleTip";
                bVar.f13236d = -1;
                bVar.b(System.currentTimeMillis());
                artistFragment.impressionLogger.h(bVar.a(), "0");
            } else {
                artistFragment.impressionLogger.b(str);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            ArtistFragment artistFragment = (ArtistFragment) this.receiver;
            int i10 = ArtistFragment.f47871f;
            Context context = artistFragment.getContext();
            if (context != null) {
                String str = p220k7.f.f61884a;
                com.apple.android.music.metrics.b.x(context, Bd.c.l(H.s(new Pair("id", str), new Pair("locationType", ClickEvent.ClickTargetType.bubbleTip), new Pair("name", str))));
            }
            C5107c.i();
            N8.d dVar = artistFragment.impressionLogger;
            String str2 = p220k7.f.f61884a;
            dVar.j(str2);
            artistFragment.impressionLogger.l(str2);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends n implements p308oi.a<ComponentCallbacksC2867o> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ArtistFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f47878a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(f fVar) {
            super(0);
            this.f47878a = fVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f47878a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f47879a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(k kVar) {
            super(0);
            this.f47879a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f47879a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f47880a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(k kVar) {
            super(0);
            this.f47880a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f47880a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public ArtistFragment() {
        V v9 = new V(this, 8);
        k kVarA = l.a(p020ai.m.NONE, new g(new f()));
        this.f47873b = a0.a(this, G.f62970a.b(ArtistViewModel.class), new h(kVarA), new i(kVarA), v9);
        this.f47874c = l.b(new r(this, 7));
        this.f47875d = l.b(new C2144s(this, 6));
        this.f47876e = isTablet() ? new C5383v1(false) : new C5377t1(true);
    }

    public static C3492t0 t1(ArtistFragment artistFragment) {
        Objects.toString(artistFragment.getPlaylistSession());
        Context contextRequireContext = artistFragment.requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        C3492t0 c3492t0 = new C3492t0(contextRequireContext, null);
        J9.a playlistSession = artistFragment.getPlaylistSession();
        if (playlistSession != null) {
            c3492t0.f41695b = playlistSession;
        }
        c3492t0.f41705y = artistFragment.numOfFragmentsToPop;
        return c3492t0;
    }

    public static Map w1(String str, int i10) {
        return H.s(new Pair("locationPosition", Integer.valueOf(i10)), new Pair("name", str), new Pair("locationType", "shelf"));
    }

    public final void A1(String str, Relationship relationship, String str2, boolean z10) {
        MediaEntity mediaEntity;
        Context context = getContext();
        if (context == null || str == null || A.Q(str)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(PathRoomFragment.INTENT_KEY_PATH, str);
        bundle.putString("url", str);
        bundle.putString("titleOfPage", str2);
        MediaEntity[] entities = relationship.getEntities();
        if (entities != null && (mediaEntity = (MediaEntity) p042bi.n.S(entities)) != null) {
            bundle.putInt("intent_key_content_type", mediaEntity.getContentType());
        }
        bundle.putBoolean("albumsShowReleaseYear", z10);
        DialogHostFragmentKt.f(this, bundle);
        p.p(M.g(this), R.id.action_compose_path_room, bundle, null, null, 12);
        com.apple.android.music.metrics.b.K(context, null, "seeAll", x1().L(0, null));
    }

    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        ArtistFragment artistFragment = this;
        interfaceC6988n.P(-551053579);
        interfaceC6988n.P(-1169536807);
        Object objA = interfaceC6988n.A();
        if (objA == InterfaceC6988n.a.f86081a) {
            int i11 = 12;
            artistFragment = this;
            C5328d c5328d = new C5328d(new B(artistFragment, i11), new Q(artistFragment, i11), new W(artistFragment, i11), new X(artistFragment, 10), new Gj.l(artistFragment, 9), new U5.V(artistFragment, 7), new C5320a0(artistFragment), new C5323b0(artistFragment), new C5326c0(artistFragment), new C2142p(artistFragment, 9), new F(artistFragment, 8), new C1760l(artistFragment, 6), new C3140d(artistFragment, 7), new a(0, artistFragment, ArtistFragment.class, "isAddMusicMode", "isAddMusicMode()Z", 0), new b(0, this, ArtistFragment.class, "classicalUrl", "classicalUrl()Ljava/lang/String;", 0), new e0(this, 10), new c(0, this, ArtistFragment.class, "shouldShowClassicalTooltip", "shouldShowClassicalTooltip()Z", 0), new d(0, this, ArtistFragment.class, "onClassicalTooltipShown", "onClassicalTooltipShown()V", 0), new e(0, artistFragment, ArtistFragment.class, "onClassicalTooltipDismissed", "onClassicalTooltipDismissed()V", 0));
            interfaceC6988n.t(c5328d);
            objA = c5328d;
        }
        interfaceC6988n.J();
        I.a(artistFragment.y1(), (com.apple.android.music.collection.mediaapi.controller.b) artistFragment.f47875d.getValue(), artistFragment.f47876e, (C5328d) objA, null, interfaceC6988n, 3072);
        interfaceC6988n.J();
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
        return this.f47876e;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        return y1().getId();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Artist";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.c(arguments)) {
            return R.menu.activity_artist;
        }
        return 0;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicMode() {
        Bundle arguments;
        return super.isAddMusicMode() && (arguments = getArguments()) != null && DialogHostFragmentKt.c(arguments);
    }

    @Override // Yb.f
    public final boolean isDarkTheme(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(267811136);
        interfaceC6988n.J();
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetCollapsed() {
        super.onBottomSheetCollapsed();
        y1().setPlayerExpanded(false);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetExpanded() {
        super.onBottomSheetExpanded();
        y1().setPlayerExpanded(true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetSlide(float f10) {
        super.onBottomSheetSlide(f10);
        y1().setPlayerExpanded(f10 > 0.0f);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        y1().setArguments(getArguments());
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        pushPlayActivityFeatureName(y1().getPlayActivityFeatureName());
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        y1().setHostHidden(z10);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem item) {
        MediaEntity data;
        CollectionItemView collectionItemView;
        kotlin.jvm.internal.l.g(item, "item");
        item.getItemId();
        if (!isAddMusicMode()) {
            int itemId = item.getItemId();
            if (itemId == R.id.action_overflow) {
                Context context = getContext();
                if (context != null) {
                    ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                    ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.ACTION_SHEET;
                    MediaEntity data2 = y1().getData();
                    com.apple.android.music.metrics.b.v(context, clickTargetType, clickActionType, data2 != null ? data2.getId() : null, null);
                }
                C3492t0 c3492t0X1 = x1();
                MediaEntity data3 = y1().getData();
                CollectionItemView collectionItemView$default = data3 != null ? MediaEntity.toCollectionItemView$default(data3, null, 1, null) : null;
                v1();
                c3492t0X1.b0(collectionItemView$default, 0, null);
                return true;
            }
            if (itemId != R.id.share_artist_item) {
                return super.onOptionsItemSelected(item);
            }
            Context context2 = getContext();
            if (context2 != null && (data = y1().getData()) != null && (collectionItemView = data.toCollectionItemView(null, false)) != null) {
                x1().j0(context2, collectionItemView, getString(R.string.share_artist), collectionItemView.getId());
                return true;
            }
        } else if (item.getItemId() == R.id.menu_item_positive_option) {
            popUntilAddMusicFragment();
            return true;
        }
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        y1().getPageResponse(GenericProfileViewModel.a.GENERIC_PROFILE);
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        y1().setAddMusicMode(isAddMusicMode());
        y1().reload();
    }

    public final String u1() {
        MediaEntity data;
        Attributes attributes;
        if (getContext() == null || !((p220k7.d) this.f47872a.getValue()).a() || (data = y1().getData()) == null || (attributes = data.getAttributes()) == null) {
            return null;
        }
        return attributes.getClassicalUrl();
    }

    public final View v1() {
        View viewRequireView = requireView();
        kotlin.jvm.internal.l.f(viewRequireView, "requireView(...)");
        return viewRequireView;
    }

    public final C3492t0 x1() {
        return (C3492t0) this.f47874c.getValue();
    }

    public final ArtistViewModel y1() {
        return (ArtistViewModel) this.f47873b.getValue();
    }

    public final void z1(String str) {
        Context context;
        if (isFragmentFinishing() || (context = getContext()) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        MediaEntity data = y1().getData();
        bundle.putString("adamId", data != null ? data.getId() : null);
        DialogHostFragmentKt.f(this, bundle);
        p.p(M.g(this), R.id.artist_concert_path_room, bundle, null, null, 12);
        com.apple.android.music.metrics.b.K(context, null, str, x1().L(0, null));
    }
}
