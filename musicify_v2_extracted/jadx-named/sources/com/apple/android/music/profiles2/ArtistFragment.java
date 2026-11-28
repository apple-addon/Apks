package com.apple.android.music.profiles2;

import ai.C8535l;
import ai.C8543t;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10056H;
import bi.C10065d;
import bi.C10075n;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.room2.PathRoomFragment;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import la.C20162I;
import la.C20216a0;
import la.C20220b0;
import la.C20224c0;
import la.C20227d;
import la.C20287t1;
import la.C20293v1;
import p032Ba.C0299W;
import p032Ba.C0300X;
import p035Bd.C0354c;
import p064Ck.C0673V;
import p064Ck.C0687e0;
import p089E1.C0953M;
import p149Gj.C1708A;
import p149Gj.C1721l;
import p170I.C2073Q;
import p201J9.InterfaceC2854a;
import p212K.C2951F;
import p234L0.C3420m;
import p262M9.C3671p;
import p279N5.C3847B;
import p282N8.C3931c;
import p282N8.C3932d;
import p293O.C4227l;
import p388Sa.C5811p;
import p388Sa.C5813r;
import p388Sa.C5814s;
import p424U5.C6637V;
import p508Yb.AbstractC7975i;
import p529Zb.InterfaceC8260g;
import p712ja.C19422c;
import p730k7.C19688f;
import p730k7.InterfaceC19686d;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/profiles2/ArtistFragment;", "LYb/i;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ArtistFragment extends AbstractC7975i {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f49161f = 0;

    /* JADX INFO: renamed from: a */
    public final C8543t f49162a = C8535l.m11031b(new C3420m(4));

    /* JADX INFO: renamed from: b */
    public final C9163d0 f49163b;

    /* JADX INFO: renamed from: c */
    public final C8543t f49164c;

    /* JADX INFO: renamed from: d */
    public final C8543t f49165d;

    /* JADX INFO: renamed from: e */
    public final C20287t1 f49166e;

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14119a extends C19980k implements InterfaceC21222a<Boolean> {
        @Override // p803oi.InterfaceC21222a
        public final Boolean invoke() {
            return Boolean.valueOf(((ArtistFragment) this.receiver).isAddMusicMode());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14120b extends C19980k implements InterfaceC21222a<String> {
        @Override // p803oi.InterfaceC21222a
        public final String invoke() {
            ArtistFragment artistFragment = (ArtistFragment) this.receiver;
            int i10 = ArtistFragment.f49161f;
            return artistFragment.m17635u1();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14121c extends C19980k implements InterfaceC21222a<Boolean> {
        @Override // p803oi.InterfaceC21222a
        public final Boolean invoke() {
            ArtistFragment artistFragment = (ArtistFragment) this.receiver;
            int i10 = ArtistFragment.f49161f;
            artistFragment.getClass();
            return Boolean.valueOf((C19422c.m25777c() || artistFragment.isAddMusicMode()) ? false : true);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14122d extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            ArtistFragment artistFragment = (ArtistFragment) this.receiver;
            int i10 = ArtistFragment.f49161f;
            artistFragment.getClass();
            String str = C19688f.f63488a;
            if (artistFragment.impressionLogger.m6032e(str) == null) {
                C3931c.b bVar = new C3931c.b();
                bVar.f13401a = str;
                bVar.f13408h = str;
                bVar.f13402b = "bubbleTip";
                bVar.f13404d = -1;
                bVar.m6023b(System.currentTimeMillis());
                artistFragment.impressionLogger.m6035h(bVar.m6022a(), "0");
            } else {
                artistFragment.impressionLogger.m6029b(str);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14123e extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            ArtistFragment artistFragment = (ArtistFragment) this.receiver;
            int i10 = ArtistFragment.f49161f;
            Context context = artistFragment.getContext();
            if (context != null) {
                String str = C19688f.f63488a;
                EnumC13331b.m16925x(context, C0354c.m568l(C10056H.m14324s(new Pair("id", str), new Pair("locationType", ClickEvent.ClickTargetType.bubbleTip), new Pair("name", str))));
            }
            C19422c.m25783i();
            C3932d c3932d = artistFragment.impressionLogger;
            String str2 = C19688f.f63488a;
            c3932d.m6037j(str2);
            artistFragment.impressionLogger.m6039l(str2);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14124f extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14124f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ArtistFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14125g extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14124f f49168a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14125g(C14124f c14124f) {
            super(0);
            this.f49168a = c14124f;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f49168a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14126h extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49169a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14126h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49169a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f49169a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14127i extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49170a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14127i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49170a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f49170a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public ArtistFragment() {
        C0673V c0673v = new C0673V(this, 8);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14125g(new C14124f()));
        this.f49163b = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ArtistViewModel.class), new C14126h(interfaceC8534kM11030a), new C14127i(interfaceC8534kM11030a), c0673v);
        this.f49164c = C8535l.m11031b(new C5813r(this, 7));
        this.f49165d = C8535l.m11031b(new C5814s(this, 6));
        this.f49166e = isTablet() ? new C20293v1(false) : new C20287t1(true);
    }

    /* JADX INFO: renamed from: t1 */
    public static C11950t0 m17632t1(ArtistFragment artistFragment) {
        Objects.toString(artistFragment.getPlaylistSession());
        Context contextRequireContext = artistFragment.requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        C11950t0 c11950t0 = new C11950t0(contextRequireContext, null);
        InterfaceC2854a playlistSession = artistFragment.getPlaylistSession();
        if (playlistSession != null) {
            c11950t0.f42888b = playlistSession;
        }
        c11950t0.f42899y = artistFragment.numOfFragmentsToPop;
        return c11950t0;
    }

    /* JADX INFO: renamed from: w1 */
    public static Map m17633w1(String str, int i10) {
        return C10056H.m14324s(new Pair("locationPosition", Integer.valueOf(i10)), new Pair("name", str), new Pair("locationType", "shelf"));
    }

    /* JADX INFO: renamed from: A1 */
    public final void m17634A1(String str, Relationship relationship, String str2, boolean z10) {
        MediaEntity mediaEntity;
        Context context = getContext();
        if (context == null || str == null || C1708A.m2860Q(str)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(PathRoomFragment.INTENT_KEY_PATH, str);
        bundle.putString("url", str);
        bundle.putString("titleOfPage", str2);
        MediaEntity[] entities = relationship.getEntities();
        if (entities != null && (mediaEntity = (MediaEntity) C10075n.m14359S(entities)) != null) {
            bundle.putInt("intent_key_content_type", mediaEntity.getContentType());
        }
        bundle.putBoolean("albumsShowReleaseYear", z10);
        DialogHostFragmentKt.m15263f(this, bundle);
        C3671p.m5699p(C0953M.m1666g(this), R.id.action_compose_path_room, bundle, null, null, 12);
        EnumC13331b.m16904K(context, null, "seeAll", m17637x1().mo2725L(0, null));
    }

    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        ArtistFragment artistFragment = this;
        interfaceC25604n.mo31810P(-551053579);
        interfaceC25604n.mo31810P(-1169536807);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (objMo31795A == InterfaceC25604n.a.f87992a) {
            int i11 = 12;
            artistFragment = this;
            C20227d c20227d = new C20227d(new C3847B(artistFragment, i11), new C2073Q(artistFragment, i11), new C0299W(artistFragment, i11), new C0300X(artistFragment, 10), new C1721l(artistFragment, 9), new C6637V(artistFragment, 7), new C20216a0(artistFragment), new C20220b0(artistFragment), new C20224c0(artistFragment), new C5811p(artistFragment, 9), new C2951F(artistFragment, 8), new C4227l(artistFragment, 6), new C10065d(artistFragment, 7), new C14119a(0, artistFragment, ArtistFragment.class, "isAddMusicMode", "isAddMusicMode()Z", 0), new C14120b(0, this, ArtistFragment.class, "classicalUrl", "classicalUrl()Ljava/lang/String;", 0), new C0687e0(this, 10), new C14121c(0, this, ArtistFragment.class, "shouldShowClassicalTooltip", "shouldShowClassicalTooltip()Z", 0), new C14122d(0, this, ArtistFragment.class, "onClassicalTooltipShown", "onClassicalTooltipShown()V", 0), new C14123e(0, artistFragment, ArtistFragment.class, "onClassicalTooltipDismissed", "onClassicalTooltipDismissed()V", 0));
            interfaceC25604n.mo31830t(c20227d);
            objMo31795A = c20227d;
        }
        interfaceC25604n.mo31804J();
        C20162I.m26682a(artistFragment.m17638y1(), (C10746b) artistFragment.f49165d.getValue(), artistFragment.f49166e, (C20227d) objMo31795A, null, interfaceC25604n, 3072);
        interfaceC25604n.mo31804J();
    }

    @Override // p508Yb.AbstractC7975i
    public final InterfaceC8260g getLockupFactory() {
        return this.f49166e;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return m17638y1().getId();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Artist";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.m15260c(arguments)) {
            return R.menu.activity_artist;
        }
        return 0;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicMode() {
        Bundle arguments;
        return super.isAddMusicMode() && (arguments = getArguments()) != null && DialogHostFragmentKt.m15260c(arguments);
    }

    @Override // p508Yb.AbstractC7972f
    public final boolean isDarkTheme(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(267811136);
        interfaceC25604n.mo31804J();
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetCollapsed() {
        super.onBottomSheetCollapsed();
        m17638y1().setPlayerExpanded(false);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetExpanded() {
        super.onBottomSheetExpanded();
        m17638y1().setPlayerExpanded(true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetSlide(float f10) {
        super.onBottomSheetSlide(f10);
        m17638y1().setPlayerExpanded(f10 > 0.0f);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m17638y1().setArguments(getArguments());
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        pushPlayActivityFeatureName(m17638y1().getPlayActivityFeatureName());
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        m17638y1().setHostHidden(z10);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem item) {
        MediaEntity data;
        CollectionItemView collectionItemView;
        C19981l.m26525g(item, "item");
        item.getItemId();
        if (!isAddMusicMode()) {
            int itemId = item.getItemId();
            if (itemId == R.id.action_overflow) {
                Context context = getContext();
                if (context != null) {
                    ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                    ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.ACTION_SHEET;
                    MediaEntity data2 = m17638y1().getData();
                    EnumC13331b.m16923v(context, clickTargetType, clickActionType, data2 != null ? data2.getId() : null, null);
                }
                C11950t0 c11950t0M17637x1 = m17637x1();
                MediaEntity data3 = m17638y1().getData();
                CollectionItemView collectionItemView$default = data3 != null ? MediaEntity.toCollectionItemView$default(data3, null, 1, null) : null;
                m17636v1();
                c11950t0M17637x1.m16078b0(collectionItemView$default, 0, null);
                return true;
            }
            if (itemId != R.id.share_artist_item) {
                return super.onOptionsItemSelected(item);
            }
            Context context2 = getContext();
            if (context2 != null && (data = m17638y1().getData()) != null && (collectionItemView = data.toCollectionItemView(null, false)) != null) {
                m17637x1().m16085j0(context2, collectionItemView, getString(R.string.share_artist), collectionItemView.getId());
                return true;
            }
        } else if (item.getItemId() == R.id.menu_item_positive_option) {
            popUntilAddMusicFragment();
            return true;
        }
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        m17638y1().getPageResponse(GenericProfileViewModel.EnumC14147a.GENERIC_PROFILE);
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        m17638y1().setAddMusicMode(isAddMusicMode());
        m17638y1().reload();
    }

    /* JADX INFO: renamed from: u1 */
    public final String m17635u1() {
        MediaEntity data;
        Attributes attributes;
        if (getContext() == null || !((InterfaceC19686d) this.f49162a.getValue()).mo26268a() || (data = m17638y1().getData()) == null || (attributes = data.getAttributes()) == null) {
            return null;
        }
        return attributes.getClassicalUrl();
    }

    /* JADX INFO: renamed from: v1 */
    public final View m17636v1() {
        View viewRequireView = requireView();
        C19981l.m26524f(viewRequireView, "requireView(...)");
        return viewRequireView;
    }

    /* JADX INFO: renamed from: x1 */
    public final C11950t0 m17637x1() {
        return (C11950t0) this.f49164c.getValue();
    }

    /* JADX INFO: renamed from: y1 */
    public final ArtistViewModel m17638y1() {
        return (ArtistViewModel) this.f49163b.getValue();
    }

    /* JADX INFO: renamed from: z1 */
    public final void m17639z1(String str) {
        Context context;
        if (isFragmentFinishing() || (context = getContext()) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        MediaEntity data = m17638y1().getData();
        bundle.putString("adamId", data != null ? data.getId() : null);
        DialogHostFragmentKt.m15263f(this, bundle);
        C3671p.m5699p(C0953M.m1666g(this), R.id.artist_concert_path_room, bundle, null, null, 12);
        EnumC13331b.m16904K(context, null, str, m17637x1().mo2725L(0, null));
    }
}
