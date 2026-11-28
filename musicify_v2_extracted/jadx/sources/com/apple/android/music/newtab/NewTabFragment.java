package com.apple.android.music.newtab;

import H.C1151a;
import N5.B;
import N8.r;
import Yb.i;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.common.v0;
import com.apple.android.music.storeapi.model.BagConfig;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p020ai.k;
import p020ai.m;
import p308oi.p;
import p308oi.q;
import p445vi.g;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/newtab/NewTabFragment;", "LYb/i;", "LN8/r;", "<init>", "()V", "Lcom/apple/android/music/newtab/f;", "newTabUiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewTabFragment extends i implements r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f45643c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f45644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O9.d f45645b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f45647b;

        public a(InterfaceC7000t0 interfaceC7000t0) {
            this.f45647b = interfaceC7000t0;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i10 = NewTabFragment.f45643c;
                com.apple.android.music.newtab.f fVar = (com.apple.android.music.newtab.f) this.f45647b.getValue();
                interfaceC6988n2.P(-1221937531);
                NewTabFragment newTabFragment = NewTabFragment.this;
                boolean zC = interfaceC6988n2.C(newTabFragment);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zC || objA == c0912a) {
                    com.apple.android.music.newtab.a aVar = new com.apple.android.music.newtab.a(2, newTabFragment, NewTabFragment.class, "onHeaderClicked", "onHeaderClicked(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V", 0);
                    interfaceC6988n2.t(aVar);
                    objA = aVar;
                }
                interfaceC6988n2.J();
                p pVar = (p) ((g) objA);
                interfaceC6988n2.P(-1221935707);
                boolean zC2 = interfaceC6988n2.C(newTabFragment);
                Object objA2 = interfaceC6988n2.A();
                if (zC2 || objA2 == c0912a) {
                    com.apple.android.music.newtab.b bVar = new com.apple.android.music.newtab.b(3, newTabFragment, NewTabFragment.class, "onLockupClicked", "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC6988n2.t(bVar);
                    objA2 = bVar;
                }
                interfaceC6988n2.J();
                q qVar = (q) ((g) objA2);
                interfaceC6988n2.P(-1221933751);
                boolean zC3 = interfaceC6988n2.C(newTabFragment);
                Object objA3 = interfaceC6988n2.A();
                if (zC3 || objA3 == c0912a) {
                    com.apple.android.music.newtab.c cVar = new com.apple.android.music.newtab.c(3, newTabFragment, NewTabFragment.class, "onLockupLongClicked", "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC6988n2.t(cVar);
                    objA3 = cVar;
                }
                interfaceC6988n2.J();
                q qVar2 = (q) ((g) objA3);
                interfaceC6988n2.P(-1221931671);
                boolean zC4 = interfaceC6988n2.C(newTabFragment);
                Object objA4 = interfaceC6988n2.A();
                if (zC4 || objA4 == c0912a) {
                    com.apple.android.music.newtab.d dVar = new com.apple.android.music.newtab.d(0, newTabFragment, NewTabFragment.class, "onUpSellButtonClick", "onUpSellButtonClick()V", 0);
                    interfaceC6988n2.t(dVar);
                    objA4 = dVar;
                }
                interfaceC6988n2.J();
                p308oi.a aVar2 = (p308oi.a) ((g) objA4);
                interfaceC6988n2.P(-1221929526);
                boolean zC5 = interfaceC6988n2.C(newTabFragment);
                Object objA5 = interfaceC6988n2.A();
                if (zC5 || objA5 == c0912a) {
                    objA5 = new B(newTabFragment, 1);
                    interfaceC6988n2.t(objA5);
                }
                interfaceC6988n2.J();
                com.apple.android.music.newtab.e.a(fVar, pVar, qVar, qVar2, aVar2, (p308oi.a) objA5, newTabFragment.getMixedContentLockupFactory(), interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements p308oi.a<ComponentCallbacksC2867o> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return NewTabFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f45649a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar) {
            super(0);
            this.f45649a = bVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f45649a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f45650a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(k kVar) {
            super(0);
            this.f45650a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f45650a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f45651a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(k kVar) {
            super(0);
            this.f45651a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f45651a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f45653b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(k kVar) {
            super(0);
            this.f45653b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f45653b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = NewTabFragment.this.getDefaultViewModelProviderFactory();
            l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public NewTabFragment() {
        k kVarA = p020ai.l.a(m.NONE, new c(new b()));
        this.f45644a = a0.a(this, G.f62970a.b(NewTabViewModel.class), new d(kVarA), new e(kVarA), new f(kVarA));
        this.f45645b = new O9.d();
    }

    @Override // N8.r
    public final String F0() {
        NewTabViewModel newTabViewModelT1 = t1();
        if (newTabViewModelT1 != null) {
            newTabViewModelT1.getPageRecoId();
        }
        NewTabViewModel newTabViewModelT2 = t1();
        if (newTabViewModelT2 != null) {
            return newTabViewModelT2.getPageRecoId();
        }
        return null;
    }

    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1679594122);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(t1().getNewTabUiStateFlow(), interfaceC6988n);
        ((com.apple.android.music.newtab.f) interfaceC7000t0C.getValue()).toString();
        F.a(Rb.n.f17013h.b(this.f45645b), H0.i.c(-991681078, true, new a(interfaceC7000t0C), interfaceC6988n), interfaceC6988n, 56);
        interfaceC6988n.J();
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
        return this.f45645b;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPage() {
        return "New_".concat(getMetricPageId());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return "New";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        String pageId = t1().getPageId();
        return pageId == null ? "MusicBrowseNavigation" : pageId;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "New";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageUrl() {
        String path = getPath();
        return path == null ? "" : path;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.app_bar_main;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    /* JADX INFO: renamed from: getPageUrl */
    public final String getPath() {
        String mediaApiDefaultDomain;
        BagConfig bagConfigB = C1151a.b();
        if (bagConfigB == null || (mediaApiDefaultDomain = bagConfigB.getMediaApiDefaultDomain()) == null) {
            mediaApiDefaultDomain = "amp-api.music.apple.com";
        }
        String rootUrl = t1().getRootUrl();
        if (rootUrl != null) {
            return new Uri.Builder().scheme("https").authority(mediaApiDefaultDomain).path(rootUrl).build().toString();
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        l.g(inflater, "inflater");
        setPlayActivityFeatureName("new");
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean z10) {
        super.onFragmentChange(z10);
        if (z10) {
            t1().reload();
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        t1().reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b e10) {
        l.g(e10, "e");
        super.onSubscriptionStatusUpdateEvent(e10);
        t1().reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
        t1().reload();
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        t1().reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(v0 newFavoriteStateItem) {
        l.g(newFavoriteStateItem, "newFavoriteStateItem");
        t1().reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadViews() {
        t1().reload();
    }

    public final NewTabViewModel t1() {
        return (NewTabViewModel) this.f45644a.getValue();
    }
}
