package com.apple.android.music.room;

import Ck.I;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.I0;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.utils.F;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p042bi.v;
import p042bi.x;
import p308oi.p;
import p312p1.i1;
import p338q8.AbstractC6226z4;
import p338q8.Vf;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/room/MultiRoomFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/common/I0$b;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MultiRoomFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f48582f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ScrollInterceptingEpoxyRecyclerView f48583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC6226z4 f48584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<? extends p160h8.a> f48585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f48586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f48587e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractC6226z4 f48588a;

        public a(AbstractC6226z4 abstractC6226z4) {
            this.f48588a = abstractC6226z4;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p036bc.e.b(false, H0.i.c(1746226962, true, new i(this.f48588a), interfaceC6988n2), interfaceC6988n2, 48, 1);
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
            return MultiRoomFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f48590a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar) {
            super(0);
            this.f48590a = bVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48590a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48591a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f48591a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48591a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48592a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f48592a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48592a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f48594b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f48594b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f48594b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = MultiRoomFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public MultiRoomFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new c(new b()));
        this.f48587e = a0.a(this, G.f62970a.b(MultiRoomVM.class), new d(kVarA), new e(kVarA), new f(kVarA));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    /* JADX INFO: renamed from: getLoader */
    public final Loader getF38316e() {
        Vf vf2;
        AbstractC6226z4 abstractC6226z4 = this.f48584b;
        if (abstractC6226z4 == null || (vf2 = abstractC6226z4.f74028b0) == null) {
            return null;
        }
        return vf2.f71396X;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final RecyclerView getRecyclerView() {
        AbstractC6226z4 abstractC6226z4 = this.f48584b;
        if (abstractC6226z4 != null) {
            return abstractC6226z4.f74027a0;
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final List<p160h8.a> getTitleScrollListenerViewBundles() {
        List<? extends p160h8.a> list = this.f48585c;
        return list != null ? v.M0(list) : x.f36258a;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            r1().setRoomUrl(arguments.getString("url"));
            r1().getRoomUrl();
            this.f48586d = arguments.getString(MediaEntity.KEY_RECOMMENDATION_ID);
        }
        this.f48585c = Bd.c.l(new p160h8.a(R.id.header_image_and_title, R.id.header_description, R.id.app_bar_layout));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        pushPlayActivityFeatureName("multi_room");
        AbstractC6226z4 abstractC6226z4 = (AbstractC6226z4) androidx.databinding.g.d(inflater, R.layout.fragment_grouping, viewGroup, false, androidx.databinding.g.f30585b);
        ComposeView composeView = abstractC6226z4.f74025Y;
        composeView.setViewCompositionStrategy(i1.c.f67935a);
        composeView.setContent(new H0.h(1735195236, new a(abstractC6226z4), true));
        this.f48584b = abstractC6226z4;
        this.f48583a = abstractC6226z4.f74027a0;
        showLoader(true);
        MultiRoomVM.loadData$default(r1(), null, 1, null);
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        MultiRoomEpoxyController multiRoomEpoxyController = new MultiRoomEpoxyController(activityC2871tRequireActivity, this.f48586d, new Ck.G(this, 4), new E5.a(this, 6));
        ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView = this.f48583a;
        if (scrollInterceptingEpoxyRecyclerView != null) {
            scrollInterceptingEpoxyRecyclerView.setController(multiRoomEpoxyController);
        }
        r1().getGroupingsLiveData().observe(getViewLifecycleOwner(), new MultiRoomFragment$sam$androidx_lifecycle_Observer$0(new I(this, 4, multiRoomEpoxyController)));
        AbstractC6226z4 abstractC6226z5 = this.f48584b;
        if (abstractC6226z5 != null) {
            return abstractC6226z5.f30564d;
        }
        return null;
    }

    public final MultiRoomVM r1() {
        return (MultiRoomVM) this.f48587e.getValue();
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        removeErrorPage();
        showLoader(true);
        MultiRoomVM.loadData$default(r1(), null, 1, null);
    }

    public final void s1(MediaEntity mediaEntity) {
        String artworkBGColor;
        com.apple.android.music.viewmodel.h hVar;
        if (mediaEntity != null) {
            boolean zHasUber = mediaEntity.hasUber();
            Artwork uberArtwork$default = MediaEntity.getUberArtwork$default(mediaEntity, false, 1, null);
            if (uberArtwork$default == null || (artworkBGColor = uberArtwork$default.getBgColor()) == null) {
                artworkBGColor = mediaEntity.getArtworkBGColor();
            }
            boolean zI = F.i(F.o(artworkBGColor));
            FloatingElementsViewModel floatingElementsViewModel = getFloatingElementsViewModel();
            if (zHasUber) {
                hVar = zI ? com.apple.android.music.viewmodel.h.DARK : com.apple.android.music.viewmodel.h.LIGHT;
            } else {
                hVar = com.apple.android.music.viewmodel.h.AUTO;
            }
            floatingElementsViewModel.setSystemBarAppearance(hVar);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final I0.b getCallback() {
        return this;
    }
}
