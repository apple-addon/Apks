package com.apple.android.music.profiles;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8527d;
import ai.InterfaceC8534k;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0322j0;
import p047C3.C0514b;
import p064Ck.C0701l0;
import p151H0.C1853i;
import p170I.C2073Q;
import p170I.C2078T;
import p279N5.C3862Q;
import p279N5.C3863S;
import p279N5.C3864T;
import p368Rb.C5068n;
import p418U.C6509L;
import p418U.C6512O;
import p508Yb.AbstractC7975i;
import p529Zb.InterfaceC8260g;
import p546a7.C8429b;
import p565b7.C9820a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.C25520F;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/profiles/CuratorLabelFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/profiles/W;", "uiState", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CuratorLabelFragment extends AbstractC7975i {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f48844c = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f48845a;

    /* JADX INFO: renamed from: b */
    public final C14105n0 f48846b;

    /* JADX INFO: renamed from: com.apple.android.music.profiles.CuratorLabelFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14032a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f48848b;

        public C14032a(InterfaceC25623t0 interfaceC25623t0) {
            this.f48848b = interfaceC25623t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            int i10 = 5;
            int i11 = 6;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C6509L c6509lM8762a = C6512O.m8762a(0, interfaceC25604n2, 3);
                int i12 = CuratorLabelFragment.f48844c;
                InterfaceC25623t0 interfaceC25623t0 = this.f48848b;
                AbstractC14074W abstractC14074W = (AbstractC14074W) interfaceC25623t0.getValue();
                AbstractC14074W.d dVar = abstractC14074W instanceof AbstractC14074W.d ? (AbstractC14074W.d) abstractC14074W : null;
                interfaceC25604n2.mo31810P(632059541);
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                final CuratorLabelFragment curatorLabelFragment = CuratorLabelFragment.this;
                if (dVar != null) {
                    C14085d0 c14085d0 = dVar.f48970c;
                    Boolean boolValueOf = Boolean.valueOf(c14085d0.f49005f);
                    interfaceC25604n2.mo31810P(440502824);
                    boolean zMo31797C = interfaceC25604n2.mo31797C(curatorLabelFragment) | interfaceC25604n2.mo31797C(dVar);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    if (zMo31797C || objMo31795A == c26305a) {
                        objMo31795A = new C14031C(curatorLabelFragment, dVar, null);
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    interfaceC25604n2.mo31804J();
                    C25555V.m31754g(boolValueOf, (InterfaceC21237p) objMo31795A, interfaceC25604n2);
                    interfaceC25604n2.mo31810P(632079956);
                    if (c14085d0.f49005f) {
                        C0322j0 c0322j0 = C0322j0.f1125a;
                        interfaceC25604n2.mo31810P(440529589);
                        boolean zMo31797C2 = interfaceC25604n2.mo31797C(curatorLabelFragment) | interfaceC25604n2.mo31797C(dVar);
                        Object objMo31795A2 = interfaceC25604n2.mo31795A();
                        if (zMo31797C2 || objMo31795A2 == c26305a) {
                            objMo31795A2 = new C2078T(curatorLabelFragment, 2, dVar);
                            interfaceC25604n2.mo31830t(objMo31795A2);
                        }
                        interfaceC25604n2.mo31804J();
                        c0322j0.m548e(c6509lM8762a, 0, true, (InterfaceC21233l) objMo31795A2, interfaceC25604n2, 25008);
                    }
                    interfaceC25604n2.mo31804J();
                    Unit unit = Unit.f64582a;
                }
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(632112190);
                boolean zMo31797C3 = interfaceC25604n2.mo31797C(curatorLabelFragment);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31797C3 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C14005A(curatorLabelFragment);
                    interfaceC25604n2.mo31830t(objMo31795A3);
                }
                InterfaceC21237p interfaceC21237p = (InterfaceC21237p) objMo31795A3;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(632116410);
                boolean zMo31797C4 = interfaceC25604n2.mo31797C(curatorLabelFragment);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31797C4 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new InterfaceC21238q() { // from class: com.apple.android.music.profiles.B
                        @Override // p803oi.InterfaceC21238q
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            int iIntValue = ((Integer) obj).intValue();
                            List<? extends MediaEntity> entities = (List) obj2;
                            ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                            C19981l.m26525g(entities, "entities");
                            C19981l.m26525g(targetType, "targetType");
                            Bundle bundle = new Bundle();
                            bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                            int i13 = CuratorLabelFragment.f48844c;
                            curatorLabelFragment.onLockupClicked(iIntValue, entities, bundle);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                InterfaceC21238q interfaceC21238q = (InterfaceC21238q) objMo31795A4;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(632126423);
                boolean zMo31797C5 = interfaceC25604n2.mo31797C(curatorLabelFragment);
                Object objMo31795A5 = interfaceC25604n2.mo31795A();
                if (zMo31797C5 || objMo31795A5 == c26305a) {
                    objMo31795A5 = new C8429b(curatorLabelFragment, 1);
                    interfaceC25604n2.mo31830t(objMo31795A5);
                }
                InterfaceC21237p interfaceC21237p2 = (InterfaceC21237p) objMo31795A5;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(632131450);
                boolean zMo31797C6 = interfaceC25604n2.mo31797C(curatorLabelFragment);
                Object objMo31795A6 = interfaceC25604n2.mo31795A();
                if (zMo31797C6 || objMo31795A6 == c26305a) {
                    objMo31795A6 = new C0701l0(curatorLabelFragment, i11);
                    interfaceC25604n2.mo31830t(objMo31795A6);
                }
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A6;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(632136052);
                boolean zMo31797C7 = interfaceC25604n2.mo31797C(curatorLabelFragment);
                Object objMo31795A7 = interfaceC25604n2.mo31795A();
                if (zMo31797C7 || objMo31795A7 == c26305a) {
                    objMo31795A7 = new C3862Q(curatorLabelFragment, i10);
                    interfaceC25604n2.mo31830t(objMo31795A7);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A7;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(632139045);
                boolean zMo31797C8 = interfaceC25604n2.mo31797C(curatorLabelFragment);
                Object objMo31795A8 = interfaceC25604n2.mo31795A();
                if (zMo31797C8 || objMo31795A8 == c26305a) {
                    objMo31795A8 = new C3863S(curatorLabelFragment, i10);
                    interfaceC25604n2.mo31830t(objMo31795A8);
                }
                interfaceC25604n2.mo31804J();
                C14042D c14042d = new C14042D(interfaceC21237p, interfaceC21238q, interfaceC21237p2, interfaceC21233l, interfaceC21222a, (InterfaceC21222a) objMo31795A8);
                AbstractC14074W abstractC14074W2 = (AbstractC14074W) interfaceC25623t0.getValue();
                String id2 = curatorLabelFragment.m17603t1().getId();
                InterfaceC8260g mixedContentLockupFactory = curatorLabelFragment.getMixedContentLockupFactory();
                interfaceC25604n2.mo31810P(632154107);
                boolean zMo31797C9 = interfaceC25604n2.mo31797C(curatorLabelFragment);
                Object objMo31795A9 = interfaceC25604n2.mo31795A();
                if (zMo31797C9 || objMo31795A9 == c26305a) {
                    objMo31795A9 = new C3864T(curatorLabelFragment, i11);
                    interfaceC25604n2.mo31830t(objMo31795A9);
                }
                interfaceC25604n2.mo31804J();
                C14070S.m17621b(abstractC14074W2, id2, c14042d, mixedContentLockupFactory, c6509lM8762a, null, (InterfaceC21222a) objMo31795A9, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.CuratorLabelFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14033b extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14033b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return CuratorLabelFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.CuratorLabelFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14034c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14033b f48850a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14034c(C14033b c14033b) {
            super(0);
            this.f48850a = c14033b;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f48850a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.CuratorLabelFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14035d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f48851a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14035d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f48851a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f48851a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.CuratorLabelFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14036e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f48852a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14036e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f48852a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f48852a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public CuratorLabelFragment() {
        C9820a c9820a = new C9820a(this, 3);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14034c(new C14033b()));
        this.f48845a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(GenericProfileViewModel.class), new C14035d(interfaceC8534kM11030a), new C14036e(interfaceC8534kM11030a), c9820a);
        this.f48846b = new C14105n0();
    }

    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(1416379861);
        C25520F.m31681a(C5068n.f17229h.mo31680b(this.f48846b), C1853i.m3073c(-1043259115, true, new C14032a(C21844b.m28510c(m17603t1().getUiStateFlow(), interfaceC25604n)), interfaceC25604n), interfaceC25604n, 56);
        interfaceC25604n.mo31804J();
    }

    @Override // p508Yb.AbstractC7975i
    public final InterfaceC8260g getLockupFactory() {
        return this.f48846b;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        MediaEntity data = m17603t1().getData();
        if (data != null) {
            return data.getId();
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        Integer type = m17603t1().getType();
        if (type != null && type.intValue() == 45) {
            return "RecordLabel";
        }
        if (type != null && type.intValue() == 11) {
            return "Brand";
        }
        if (type != null && type.intValue() == 12) {
            return "Brand";
        }
        C0514b.m950i(this, new C2073Q(this, 5));
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        String url = m17603t1().getUrl();
        return url == null ? "" : url;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.m15260c(arguments)) {
            return R.menu.social_profile;
        }
        return 0;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m17603t1().setArguments(getArguments());
        m17603t1().reload();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    @InterfaceC8527d
    public final boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
        if (item.getItemId() != R.id.action_overflow) {
            return super.onOptionsItemSelected(item);
        }
        MediaEntity data = m17603t1().getData();
        if (data == null) {
            return true;
        }
        C11950t0 viewController = getViewController();
        View viewRequireView = requireView();
        C19981l.m26524f(viewRequireView, "requireView(...)");
        return viewController.mo2721q(data, viewRequireView, 0, null);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        pushPlayActivityFeatureName(m17603t1().getPlayActivityFeatureName());
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        m17603t1().reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
        m17603t1().updatePageResponse();
    }

    /* JADX INFO: renamed from: t1 */
    public final GenericProfileViewModel m17603t1() {
        return (GenericProfileViewModel) this.f48845a.getValue();
    }
}
