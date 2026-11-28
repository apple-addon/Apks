package com.apple.android.music.profiles;

import C3.C0984b;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.v0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import p020ai.InterfaceC2824d;
import p031b7.C3063a;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/profiles/CuratorLabelFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/profiles/W;", "uiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CuratorLabelFragment extends Yb.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f47557c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f47558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n0 f47559b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f47561b;

        public a(InterfaceC7000t0 interfaceC7000t0) {
            this.f47561b = interfaceC7000t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            int i10 = 5;
            int i11 = 6;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                U.L lA = U.O.a(0, interfaceC6988n2, 3);
                int i12 = CuratorLabelFragment.f47557c;
                InterfaceC7000t0 interfaceC7000t0 = this.f47561b;
                W w = (W) interfaceC7000t0.getValue();
                W.d dVar = w instanceof W.d ? (W.d) w : null;
                interfaceC6988n2.P(632059541);
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                final CuratorLabelFragment curatorLabelFragment = CuratorLabelFragment.this;
                if (dVar != null) {
                    d0 d0Var = dVar.f47682c;
                    Boolean boolValueOf = Boolean.valueOf(d0Var.f47717f);
                    interfaceC6988n2.P(440502824);
                    boolean zC = interfaceC6988n2.C(curatorLabelFragment) | interfaceC6988n2.C(dVar);
                    Object objA = interfaceC6988n2.A();
                    if (zC || objA == c0912a) {
                        objA = new C(curatorLabelFragment, dVar, null);
                        interfaceC6988n2.t(objA);
                    }
                    interfaceC6988n2.J();
                    p506z0.V.g(boolValueOf, (p308oi.p) objA, interfaceC6988n2);
                    interfaceC6988n2.P(632079956);
                    if (d0Var.f47717f) {
                        Ba.j0 j0Var = Ba.j0.f1143a;
                        interfaceC6988n2.P(440529589);
                        boolean zC2 = interfaceC6988n2.C(curatorLabelFragment) | interfaceC6988n2.C(dVar);
                        Object objA2 = interfaceC6988n2.A();
                        if (zC2 || objA2 == c0912a) {
                            objA2 = new I.T(curatorLabelFragment, 2, dVar);
                            interfaceC6988n2.t(objA2);
                        }
                        interfaceC6988n2.J();
                        j0Var.e(lA, 0, true, (p308oi.l) objA2, interfaceC6988n2, 25008);
                    }
                    interfaceC6988n2.J();
                    Unit unit = Unit.f62964a;
                }
                interfaceC6988n2.J();
                interfaceC6988n2.P(632112190);
                boolean zC3 = interfaceC6988n2.C(curatorLabelFragment);
                Object objA3 = interfaceC6988n2.A();
                if (zC3 || objA3 == c0912a) {
                    objA3 = new A(curatorLabelFragment);
                    interfaceC6988n2.t(objA3);
                }
                p308oi.p pVar = (p308oi.p) objA3;
                interfaceC6988n2.J();
                interfaceC6988n2.P(632116410);
                boolean zC4 = interfaceC6988n2.C(curatorLabelFragment);
                Object objA4 = interfaceC6988n2.A();
                if (zC4 || objA4 == c0912a) {
                    objA4 = new p308oi.q() { // from class: com.apple.android.music.profiles.B
                        @Override // p308oi.q
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            int iIntValue = ((Integer) obj).intValue();
                            List<? extends MediaEntity> entities = (List) obj2;
                            ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                            kotlin.jvm.internal.l.g(entities, "entities");
                            kotlin.jvm.internal.l.g(targetType, "targetType");
                            Bundle bundle = new Bundle();
                            bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                            int i13 = CuratorLabelFragment.f47557c;
                            curatorLabelFragment.onLockupClicked(iIntValue, entities, bundle);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(objA4);
                }
                p308oi.q qVar = (p308oi.q) objA4;
                interfaceC6988n2.J();
                interfaceC6988n2.P(632126423);
                boolean zC5 = interfaceC6988n2.C(curatorLabelFragment);
                Object objA5 = interfaceC6988n2.A();
                if (zC5 || objA5 == c0912a) {
                    objA5 = new p009a7.b(curatorLabelFragment, 1);
                    interfaceC6988n2.t(objA5);
                }
                p308oi.p pVar2 = (p308oi.p) objA5;
                interfaceC6988n2.J();
                interfaceC6988n2.P(632131450);
                boolean zC6 = interfaceC6988n2.C(curatorLabelFragment);
                Object objA6 = interfaceC6988n2.A();
                if (zC6 || objA6 == c0912a) {
                    objA6 = new Ck.l0(curatorLabelFragment, i11);
                    interfaceC6988n2.t(objA6);
                }
                p308oi.l lVar = (p308oi.l) objA6;
                interfaceC6988n2.J();
                interfaceC6988n2.P(632136052);
                boolean zC7 = interfaceC6988n2.C(curatorLabelFragment);
                Object objA7 = interfaceC6988n2.A();
                if (zC7 || objA7 == c0912a) {
                    objA7 = new N5.Q(curatorLabelFragment, i10);
                    interfaceC6988n2.t(objA7);
                }
                p308oi.a aVar = (p308oi.a) objA7;
                interfaceC6988n2.J();
                interfaceC6988n2.P(632139045);
                boolean zC8 = interfaceC6988n2.C(curatorLabelFragment);
                Object objA8 = interfaceC6988n2.A();
                if (zC8 || objA8 == c0912a) {
                    objA8 = new N5.S(curatorLabelFragment, i10);
                    interfaceC6988n2.t(objA8);
                }
                interfaceC6988n2.J();
                D d10 = new D(pVar, qVar, pVar2, lVar, aVar, (p308oi.a) objA8);
                W w10 = (W) interfaceC7000t0.getValue();
                String id2 = curatorLabelFragment.t1().getId();
                Zb.g mixedContentLockupFactory = curatorLabelFragment.getMixedContentLockupFactory();
                interfaceC6988n2.P(632154107);
                boolean zC9 = interfaceC6988n2.C(curatorLabelFragment);
                Object objA9 = interfaceC6988n2.A();
                if (zC9 || objA9 == c0912a) {
                    objA9 = new N5.T(curatorLabelFragment, i11);
                    interfaceC6988n2.t(objA9);
                }
                interfaceC6988n2.J();
                S.b(w10, id2, d10, mixedContentLockupFactory, lA, null, (p308oi.a) objA9, interfaceC6988n2, 0);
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
            return CuratorLabelFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f47563a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar) {
            super(0);
            this.f47563a = bVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f47563a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f47564a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f47564a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f47564a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f47565a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f47565a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f47565a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public CuratorLabelFragment() {
        C3063a c3063a = new C3063a(this, 3);
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new c(new b()));
        this.f47558a = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(GenericProfileViewModel.class), new d(kVarA), new e(kVarA), c3063a);
        this.f47559b = new n0();
    }

    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1416379861);
        p506z0.F.a(Rb.n.f17013h.b(this.f47559b), H0.i.c(-1043259115, true, new a(p333q3.b.c(t1().getUiStateFlow(), interfaceC6988n)), interfaceC6988n), interfaceC6988n, 56);
        interfaceC6988n.J();
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
        return this.f47559b;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        MediaEntity data = t1().getData();
        if (data != null) {
            return data.getId();
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        Integer type = t1().getType();
        if (type != null && type.intValue() == 45) {
            return "RecordLabel";
        }
        if (type != null && type.intValue() == 11) {
            return "Brand";
        }
        if (type != null && type.intValue() == 12) {
            return "Brand";
        }
        C0984b.i(this, new I.Q(this, 5));
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageUrl() {
        String url = t1().getUrl();
        return url == null ? "" : url;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.c(arguments)) {
            return R.menu.social_profile;
        }
        return 0;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        t1().setArguments(getArguments());
        t1().reload();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @InterfaceC2824d
    public final boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        if (item.getItemId() != R.id.action_overflow) {
            return super.onOptionsItemSelected(item);
        }
        MediaEntity data = t1().getData();
        if (data == null) {
            return true;
        }
        C3492t0 viewController = getViewController();
        View viewRequireView = requireView();
        kotlin.jvm.internal.l.f(viewRequireView, "requireView(...)");
        return viewController.q(data, viewRequireView, 0, null);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        pushPlayActivityFeatureName(t1().getPlayActivityFeatureName());
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        t1().reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(v0 newFavoriteStateItem) {
        kotlin.jvm.internal.l.g(newFavoriteStateItem, "newFavoriteStateItem");
        t1().updatePageResponse();
    }

    public final GenericProfileViewModel t1() {
        return (GenericProfileViewModel) this.f47558a.getValue();
    }
}
