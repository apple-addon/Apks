package com.apple.android.music.room;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.databinding.C8878g;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11507I0;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.viewmodel.EnumC15621h;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p064Ck.C0659G;
import p064Ck.C0661I;
import p093E5.C0999a;
import p151H0.C1852h;
import p151H0.C1853i;
import p568bc.C9920e;
import p669h8.C18884a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21454i1;
import p829q8.AbstractC22241Vf;
import p829q8.AbstractC22751z4;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/room/MultiRoomFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/common/I0$b;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MultiRoomFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f49942f = 0;

    /* JADX INFO: renamed from: a */
    public ScrollInterceptingEpoxyRecyclerView f49943a;

    /* JADX INFO: renamed from: b */
    public AbstractC22751z4 f49944b;

    /* JADX INFO: renamed from: c */
    public List<? extends C18884a> f49945c;

    /* JADX INFO: renamed from: d */
    public String f49946d;

    /* JADX INFO: renamed from: e */
    public final C9163d0 f49947e;

    /* JADX INFO: renamed from: com.apple.android.music.room.MultiRoomFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14545a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC22751z4 f49948a;

        public C14545a(AbstractC22751z4 abstractC22751z4) {
            this.f49948a = abstractC22751z4;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C9920e.m14195b(false, C1853i.m3073c(1746226962, true, new C14579i(this.f49948a), interfaceC25604n2), interfaceC25604n2, 48, 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.MultiRoomFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14546b extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14546b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return MultiRoomFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.MultiRoomFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14547c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14546b f49950a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14547c(C14546b c14546b) {
            super(0);
            this.f49950a = c14546b;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f49950a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.MultiRoomFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14548d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49951a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14548d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49951a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f49951a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.MultiRoomFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14549e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49952a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14549e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49952a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f49952a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.MultiRoomFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14550f extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f49954b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14550f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49954b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f49954b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = MultiRoomFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public MultiRoomFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14547c(new C14546b()));
        this.f49947e = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(MultiRoomVM.class), new C14548d(interfaceC8534kM11030a), new C14549e(interfaceC8534kM11030a), new C14550f(interfaceC8534kM11030a));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    /* JADX INFO: renamed from: getLoader */
    public final Loader getF39480e() {
        AbstractC22241Vf abstractC22241Vf;
        AbstractC22751z4 abstractC22751z4 = this.f49944b;
        if (abstractC22751z4 == null || (abstractC22241Vf = abstractC22751z4.f75736b0) == null) {
            return null;
        }
        return abstractC22241Vf.f73104X;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final RecyclerView getRecyclerView() {
        AbstractC22751z4 abstractC22751z4 = this.f49944b;
        if (abstractC22751z4 != null) {
            return abstractC22751z4.f75735a0;
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final List<C18884a> getTitleScrollListenerViewBundles() {
        List<? extends C18884a> list = this.f49945c;
        return list != null ? C10083v.m14426M0(list) : C10085x.f36819a;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            m18844r1().setRoomUrl(arguments.getString("url"));
            m18844r1().getRoomUrl();
            this.f49946d = arguments.getString(MediaEntity.KEY_RECOMMENDATION_ID);
        }
        this.f49945c = C0354c.m568l(new C18884a(R.id.header_image_and_title, R.id.header_description, R.id.app_bar_layout));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        pushPlayActivityFeatureName("multi_room");
        AbstractC22751z4 abstractC22751z4 = (AbstractC22751z4) C8878g.m11715d(inflater, R.layout.fragment_grouping, viewGroup, false, C8878g.f31039b);
        ComposeView composeView = abstractC22751z4.f75733Y;
        composeView.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
        composeView.setContent(new C1852h(1735195236, new C14545a(abstractC22751z4), true));
        this.f49944b = abstractC22751z4;
        this.f49943a = abstractC22751z4.f75735a0;
        showLoader(true);
        MultiRoomVM.loadData$default(m18844r1(), null, 1, null);
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        MultiRoomEpoxyController multiRoomEpoxyController = new MultiRoomEpoxyController(activityC9033tRequireActivity, this.f49946d, new C0659G(this, 4), new C0999a(this, 6));
        ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView = this.f49943a;
        if (scrollInterceptingEpoxyRecyclerView != null) {
            scrollInterceptingEpoxyRecyclerView.setController(multiRoomEpoxyController);
        }
        m18844r1().getGroupingsLiveData().observe(getViewLifecycleOwner(), new MultiRoomFragment$sam$androidx_lifecycle_Observer$0(new C0661I(this, 4, multiRoomEpoxyController)));
        AbstractC22751z4 abstractC22751z5 = this.f49944b;
        if (abstractC22751z5 != null) {
            return abstractC22751z5.f31017d;
        }
        return null;
    }

    /* JADX INFO: renamed from: r1 */
    public final MultiRoomVM m18844r1() {
        return (MultiRoomVM) this.f49947e.getValue();
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        removeErrorPage();
        showLoader(true);
        MultiRoomVM.loadData$default(m18844r1(), null, 1, null);
    }

    /* JADX INFO: renamed from: s1 */
    public final void m18845s1(MediaEntity mediaEntity) {
        String artworkBGColor;
        EnumC15621h enumC15621h;
        if (mediaEntity != null) {
            boolean zHasUber = mediaEntity.hasUber();
            Artwork uberArtwork$default = MediaEntity.getUberArtwork$default(mediaEntity, false, 1, null);
            if (uberArtwork$default == null || (artworkBGColor = uberArtwork$default.getBgColor()) == null) {
                artworkBGColor = mediaEntity.getArtworkBGColor();
            }
            boolean zM19329i = C15493F.m19329i(C15493F.m19335o(artworkBGColor));
            FloatingElementsViewModel floatingElementsViewModel = getFloatingElementsViewModel();
            if (zHasUber) {
                enumC15621h = zM19329i ? EnumC15621h.DARK : EnumC15621h.LIGHT;
            } else {
                enumC15621h = EnumC15621h.AUTO;
            }
            floatingElementsViewModel.setSystemBarAppearance(enumC15621h);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final C11507I0.b getCallback() {
        return this;
    }
}
