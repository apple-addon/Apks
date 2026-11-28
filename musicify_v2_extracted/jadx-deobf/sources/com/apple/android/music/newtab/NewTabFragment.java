package com.apple.android.music.newtab;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.storeapi.model.BagConfig;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p151H0.C1853i;
import p178I7.C2315b;
import p279N5.C3847B;
import p282N8.InterfaceC3946r;
import p303O9.C4412d;
import p368Rb.C5068n;
import p508Yb.AbstractC7975i;
import p529Zb.InterfaceC8260g;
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
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/newtab/NewTabFragment;", "LYb/i;", "LN8/r;", "<init>", "()V", "Lcom/apple/android/music/newtab/f;", "newTabUiState", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NewTabFragment extends AbstractC7975i implements InterfaceC3946r {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f46892c = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f46893a;

    /* JADX INFO: renamed from: b */
    public final C4412d f46894b;

    /* JADX INFO: renamed from: com.apple.android.music.newtab.NewTabFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13419a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f46896b;

        public C13419a(InterfaceC25623t0 interfaceC25623t0) {
            this.f46896b = interfaceC25623t0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i10 = NewTabFragment.f46892c;
                InterfaceC13436f interfaceC13436f = (InterfaceC13436f) this.f46896b.getValue();
                interfaceC25604n2.mo31810P(-1221937531);
                NewTabFragment newTabFragment = NewTabFragment.this;
                boolean zMo31797C = interfaceC25604n2.mo31797C(newTabFragment);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31797C || objMo31795A == c26305a) {
                    C13431a c13431a = new C13431a(2, newTabFragment, NewTabFragment.class, "onHeaderClicked", "onHeaderClicked(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V", 0);
                    interfaceC25604n2.mo31830t(c13431a);
                    objMo31795A = c13431a;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21237p interfaceC21237p = (InterfaceC21237p) ((InterfaceC23818g) objMo31795A);
                interfaceC25604n2.mo31810P(-1221935707);
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(newTabFragment);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A2 == c26305a) {
                    C13432b c13432b = new C13432b(3, newTabFragment, NewTabFragment.class, "onLockupClicked", "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC25604n2.mo31830t(c13432b);
                    objMo31795A2 = c13432b;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21238q interfaceC21238q = (InterfaceC21238q) ((InterfaceC23818g) objMo31795A2);
                interfaceC25604n2.mo31810P(-1221933751);
                boolean zMo31797C3 = interfaceC25604n2.mo31797C(newTabFragment);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31797C3 || objMo31795A3 == c26305a) {
                    C13433c c13433c = new C13433c(3, newTabFragment, NewTabFragment.class, "onLockupLongClicked", "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC25604n2.mo31830t(c13433c);
                    objMo31795A3 = c13433c;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21238q interfaceC21238q2 = (InterfaceC21238q) ((InterfaceC23818g) objMo31795A3);
                interfaceC25604n2.mo31810P(-1221931671);
                boolean zMo31797C4 = interfaceC25604n2.mo31797C(newTabFragment);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31797C4 || objMo31795A4 == c26305a) {
                    C13434d c13434d = new C13434d(0, newTabFragment, NewTabFragment.class, "onUpSellButtonClick", "onUpSellButtonClick()V", 0);
                    interfaceC25604n2.mo31830t(c13434d);
                    objMo31795A4 = c13434d;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) ((InterfaceC23818g) objMo31795A4);
                interfaceC25604n2.mo31810P(-1221929526);
                boolean zMo31797C5 = interfaceC25604n2.mo31797C(newTabFragment);
                Object objMo31795A5 = interfaceC25604n2.mo31795A();
                if (zMo31797C5 || objMo31795A5 == c26305a) {
                    objMo31795A5 = new C3847B(newTabFragment, 1);
                    interfaceC25604n2.mo31830t(objMo31795A5);
                }
                interfaceC25604n2.mo31804J();
                C13435e.m16998a(interfaceC13436f, interfaceC21237p, interfaceC21238q, interfaceC21238q2, interfaceC21222a, (InterfaceC21222a) objMo31795A5, newTabFragment.getMixedContentLockupFactory(), interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.newtab.NewTabFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13420b extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C13420b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return NewTabFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.newtab.NewTabFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13421c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C13420b f46898a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13421c(C13420b c13420b) {
            super(0);
            this.f46898a = c13420b;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f46898a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.newtab.NewTabFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13422d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f46899a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13422d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f46899a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f46899a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.newtab.NewTabFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13423e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f46900a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13423e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f46900a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f46900a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.newtab.NewTabFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13424f extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f46902b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13424f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f46902b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f46902b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = NewTabFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public NewTabFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C13421c(new C13420b()));
        this.f46893a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(NewTabViewModel.class), new C13422d(interfaceC8534kM11030a), new C13423e(interfaceC8534kM11030a), new C13424f(interfaceC8534kM11030a));
        this.f46894b = new C4412d();
    }

    @Override // p282N8.InterfaceC3946r
    /* JADX INFO: renamed from: F0 */
    public final String mo6051F0() {
        NewTabViewModel newTabViewModelM16997t1 = m16997t1();
        if (newTabViewModelM16997t1 != null) {
            newTabViewModelM16997t1.getPageRecoId();
        }
        NewTabViewModel newTabViewModelM16997t2 = m16997t1();
        if (newTabViewModelM16997t2 != null) {
            return newTabViewModelM16997t2.getPageRecoId();
        }
        return null;
    }

    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(1679594122);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m16997t1().getNewTabUiStateFlow(), interfaceC25604n);
        ((InterfaceC13436f) interfaceC25623t0M28510c.getValue()).toString();
        C25520F.m31681a(C5068n.f17229h.mo31680b(this.f46894b), C1853i.m3073c(-991681078, true, new C13419a(interfaceC25623t0M28510c), interfaceC25604n), interfaceC25604n, 56);
        interfaceC25604n.mo31804J();
    }

    @Override // p508Yb.AbstractC7975i
    public final InterfaceC8260g getLockupFactory() {
        return this.f46894b;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPage() {
        return "New_".concat(getMetricPageId());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "New";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        String pageId = m16997t1().getPageId();
        return pageId == null ? "MusicBrowseNavigation" : pageId;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "New";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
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
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b == null || (mediaApiDefaultDomain = bagConfigM3016b.getMediaApiDefaultDomain()) == null) {
            mediaApiDefaultDomain = "amp-api.music.apple.com";
        }
        String rootUrl = m16997t1().getRootUrl();
        if (rootUrl != null) {
            return new Uri.Builder().scheme("https").authority(mediaApiDefaultDomain).path(rootUrl).build().toString();
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        setPlayActivityFeatureName("new");
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean z10) {
        super.onFragmentChange(z10);
        if (z10) {
            m16997t1().reload();
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        m16997t1().reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(C2315b e10) {
        C19981l.m26525g(e10, "e");
        super.onSubscriptionStatusUpdateEvent(e10);
        m16997t1().reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
        m16997t1().reload();
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        m16997t1().reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
        m16997t1().reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadViews() {
        m16997t1().reload();
    }

    /* JADX INFO: renamed from: t1 */
    public final NewTabViewModel m16997t1() {
        return (NewTabViewModel) this.f46893a.getValue();
    }
}
