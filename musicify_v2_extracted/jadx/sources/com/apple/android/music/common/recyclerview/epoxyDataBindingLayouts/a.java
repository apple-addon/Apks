package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import Ba.a0;
import Ba.c0;
import Nj.C1699g;
import Nj.C1709l;
import Nj.C1727u0;
import Nj.G;
import Sa.C2143q;
import Sb.J4;
import U5.V;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewParent;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import androidx.lifecycle.InterfaceC2910h;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.d0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.views.C3534d;
import com.apple.android.music.common.views.C3536e;
import com.apple.android.music.library3.W;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.J;
import p020ai.r;
import p308oi.p;
import p446w0.k6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0505a extends RecyclerView.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediatorLiveData f41725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ H<Integer> f41726b;

        public C0505a(MediatorLiveData mediatorLiveData, H h3) {
            this.f41725a = mediatorLiveData;
            this.f41726b = h3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void f(Rect outRect, View view, RecyclerView parent, RecyclerView.z state) {
            kotlin.jvm.internal.l.g(outRect, "outRect");
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(parent, "parent");
            kotlin.jvm.internal.l.g(state, "state");
            RecyclerView.n layoutManager = parent.getLayoutManager();
            GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
            int i10 = gridLayoutManager != null ? gridLayoutManager.f33058i0 : 1;
            Integer numValueOf = gridLayoutManager != null ? Integer.valueOf(gridLayoutManager.f33063n0.d(gridLayoutManager.T() - 1, gridLayoutManager.f33058i0)) : null;
            int iM = RecyclerView.M(view);
            RecyclerView.f adapter = parent.getAdapter();
            if (adapter != null) {
                if (!(i10 == 1 && iM == adapter.d() - 1) && (numValueOf == null || gridLayoutManager.f33063n0.d(iM, i10) != numValueOf.intValue())) {
                    return;
                }
                Integer num = (Integer) this.f41725a.getValue();
                outRect.bottom = num != null ? num.intValue() : 0;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void g(Canvas c10, RecyclerView recyclerView, RecyclerView.z state) {
            Integer value;
            kotlin.jvm.internal.l.g(c10, "c");
            kotlin.jvm.internal.l.g(state, "state");
            H<Integer> h3 = this.f41726b;
            if (h3 == null || (value = h3.getValue()) == null) {
                return;
            }
            int iIntValue = value.intValue();
            RecyclerView.f adapter = recyclerView.getAdapter();
            if (adapter != null) {
                int iD = adapter.d() - 1;
                View childAt = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
                if (childAt == null || RecyclerView.M(childAt) != iD) {
                    return;
                }
                int bottom = childAt.getBottom();
                int width = recyclerView.getWidth();
                Integer num = (Integer) this.f41725a.getValue();
                int iIntValue2 = num != null ? num.intValue() : 0;
                int iSave = c10.save();
                c10.clipRect(0, bottom, width, iIntValue2 + bottom);
                try {
                    c10.drawColor(iIntValue);
                } finally {
                    c10.restoreToCount(iSave);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends RecyclerView.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediatorLiveData f41727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediatorLiveData f41728b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ H<Integer> f41729c;

        public b(MediatorLiveData mediatorLiveData, MediatorLiveData mediatorLiveData2, H h3) {
            this.f41727a = mediatorLiveData;
            this.f41728b = mediatorLiveData2;
            this.f41729c = h3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void f(Rect outRect, View view, RecyclerView parent, RecyclerView.z state) {
            kotlin.jvm.internal.l.g(outRect, "outRect");
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(parent, "parent");
            kotlin.jvm.internal.l.g(state, "state");
            RecyclerView.n layoutManager = parent.getLayoutManager();
            GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
            int i10 = gridLayoutManager != null ? gridLayoutManager.f33058i0 : 1;
            Integer numValueOf = gridLayoutManager != null ? Integer.valueOf(gridLayoutManager.f33063n0.d(gridLayoutManager.T() - 1, gridLayoutManager.f33058i0)) : null;
            int iM = RecyclerView.M(view);
            if ((i10 == 1 && iM == 0) || (gridLayoutManager != null && gridLayoutManager.f33063n0.d(iM, i10) == 0)) {
                Integer num = (Integer) this.f41727a.getValue();
                outRect.top = num != null ? num.intValue() : 0;
            }
            RecyclerView.f adapter = parent.getAdapter();
            if (adapter != null) {
                if (!(i10 == 1 && iM == adapter.d() - 1) && (numValueOf == null || gridLayoutManager.f33063n0.d(iM, i10) != numValueOf.intValue())) {
                    return;
                }
                Integer num2 = (Integer) this.f41728b.getValue();
                outRect.bottom = num2 != null ? num2.intValue() : 0;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void g(Canvas c10, RecyclerView recyclerView, RecyclerView.z state) {
            Integer value;
            kotlin.jvm.internal.l.g(c10, "c");
            kotlin.jvm.internal.l.g(state, "state");
            H<Integer> h3 = this.f41729c;
            if (h3 == null || (value = h3.getValue()) == null) {
                return;
            }
            int iIntValue = value.intValue();
            RecyclerView.f adapter = recyclerView.getAdapter();
            if (adapter != null) {
                int iD = adapter.d() - 1;
                View childAt = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
                if (childAt == null || RecyclerView.M(childAt) != iD) {
                    return;
                }
                int bottom = childAt.getBottom();
                int width = recyclerView.getWidth();
                Integer num = (Integer) this.f41728b.getValue();
                int iIntValue2 = num != null ? num.intValue() : 0;
                int iSave = c10.save();
                c10.clipRect(0, bottom, width, iIntValue2 + bottom);
                try {
                    c10.drawColor(iIntValue);
                } finally {
                    c10.restoreToCount(iSave);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsets$invalidateItemDecorationsOnAdapterChange$2", f = "EpoxyAppInsets.kt", l = {BR.thumbnailImageUrl}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RecyclerView f41731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ d f41732c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C f41733d;

        /* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0506a implements p054c8.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C2143q f41734a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ RecyclerView f41735b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ C f41736c;

            public C0506a(C2143q c2143q, RecyclerView recyclerView, C c10) {
                this.f41734a = c2143q;
                this.f41735b = recyclerView;
                this.f41736c = c10;
            }

            @Override // p054c8.d
            public final void a() {
                this.f41734a.invoke();
                RecyclerView recyclerView = this.f41735b;
                Object tag = recyclerView.getTag(R.id.system_bars_avoiding_adapter_data_observer_cleanup_function);
                p308oi.a aVar = J.e(0, tag) ? (p308oi.a) tag : null;
                if (aVar != null) {
                    aVar.invoke();
                }
                d dVar = new d(recyclerView);
                C c10 = this.f41736c;
                C1699g.c(E.a.g(c10), null, null, new c(recyclerView, dVar, c10, null), 3);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC2910h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ RecyclerView.f f41737a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f41738b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ RecyclerView f41739c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ RecyclerView f41740d;

            public b(RecyclerView.f fVar, d dVar, RecyclerView recyclerView, RecyclerView recyclerView2) {
                this.f41737a = fVar;
                this.f41738b = dVar;
                this.f41739c = recyclerView;
                this.f41740d = recyclerView2;
            }

            @Override // androidx.lifecycle.InterfaceC2910h
            public final void onDestroy(C owner) {
                kotlin.jvm.internal.l.g(owner, "owner");
                owner.getLifecycle().d(this);
                this.f41737a.v(this.f41738b);
                this.f41739c.setTag(R.id.system_bars_avoiding_adapter_data_observer_cleanup_function, null);
                ViewParent viewParent = this.f41740d;
                if (viewParent instanceof p054c8.i) {
                    ((p054c8.i) viewParent).setAdapterChangedListener(null);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(RecyclerView recyclerView, d dVar, C c10, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f41731b = recyclerView;
            this.f41732c = dVar;
            this.f41733d = c10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f41731b, this.f41732c, this.f41733d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objR;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41730a;
            RecyclerView recyclerView = this.f41731b;
            if (i10 == 0) {
                r.b(obj);
                this.f41730a = 1;
                if (recyclerView.getAdapter() != null) {
                    objR = Unit.f62964a;
                } else {
                    C1709l c1709l = new C1709l(1, W.c(this));
                    c1709l.s();
                    C3536e c3536e = new C3536e(recyclerView, c1709l);
                    c1709l.u(new C3534d(recyclerView, c3536e));
                    recyclerView.h(c3536e);
                    objR = c1709l.r();
                    if (objR != aVar) {
                        objR = Unit.f62964a;
                    }
                }
                if (objR == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            RecyclerView.f adapter = recyclerView.getAdapter();
            if (adapter != null) {
                d dVar = this.f41732c;
                adapter.t(dVar);
                b bVar = new b(adapter, dVar, recyclerView, recyclerView);
                C c10 = this.f41733d;
                c10.getLifecycle().a(bVar);
                C2143q c2143q = new C2143q(bVar, 2, c10);
                recyclerView.setTag(R.id.system_bars_avoiding_adapter_data_observer_cleanup_function, c2143q);
                if (recyclerView instanceof p054c8.i) {
                    ((p054c8.i) recyclerView).setAdapterChangedListener(new C0506a(c2143q, recyclerView, c10));
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends RecyclerView.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView f41741a;

        public d(RecyclerView recyclerView) {
            this.f41741a = recyclerView;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void a() {
            this.f41741a.S();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void b(int i10, int i11) {
            this.f41741a.S();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void d(int i10, int i11) {
            this.f41741a.S();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void f(int i10, int i11) {
            this.f41741a.S();
        }
    }

    public static final void a(RecyclerView recyclerView, C lifecycleOwner, H<Integer> h3) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.l.g(lifecycleOwner, "lifecycleOwner");
        c(recyclerView, lifecycleOwner, h3, false, 24);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    public static final void b(RecyclerView recyclerView, C lifecycleOwner, H<Integer> h3, boolean z10, boolean z11) {
        Context baseContext;
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.l.g(lifecycleOwner, "lifecycleOwner");
        Context context = recyclerView.getContext();
        if (context instanceof ActivityC2871t) {
            baseContext = recyclerView.getContext();
        } else if (context instanceof ContextThemeWrapper) {
            Context context2 = recyclerView.getContext();
            ContextThemeWrapper contextThemeWrapper = context2 instanceof ContextThemeWrapper ? (ContextThemeWrapper) context2 : null;
            if (contextThemeWrapper != null) {
                baseContext = contextThemeWrapper.getBaseContext();
            } else {
                baseContext = null;
            }
        } else {
            baseContext = null;
        }
        if (baseContext instanceof MainActivity) {
            Object tag = recyclerView.getTag(R.id.system_bars_avoiding_item_decoration);
            RecyclerView.m mVar = tag instanceof RecyclerView.m ? (RecyclerView.m) tag : null;
            if (mVar != null) {
                recyclerView.i0(mVar);
            }
            MediatorLiveData mediatorLiveDataA = EpoxyAppInsetsKt.a((MainActivity) baseContext, lifecycleOwner, z10, z11);
            mediatorLiveDataA.observe(lifecycleOwner, new EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0(new c0(recyclerView, 6)));
            if (h3 != null) {
                h3.observe(lifecycleOwner, new EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0(new J4(recyclerView, 3)));
            }
            e(recyclerView, lifecycleOwner);
            C0505a c0505a = new C0505a(mediatorLiveDataA, h3);
            recyclerView.g(c0505a);
            recyclerView.setTag(R.id.system_bars_avoiding_item_decoration, c0505a);
            lifecycleOwner.getLifecycle().a(new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.b(recyclerView, c0505a));
        }
    }

    public static /* synthetic */ void c(RecyclerView recyclerView, C c10, H h3, boolean z10, int i10) {
        if ((i10 & 4) != 0) {
            h3 = null;
        }
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        b(recyclerView, c10, h3, z10, (i10 & 16) != 0);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    public static final void d(RecyclerView recyclerView, C lifecycleOwner, H<Integer> h3, boolean z10) {
        Context baseContext;
        final int iB;
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.l.g(lifecycleOwner, "lifecycleOwner");
        Context context = recyclerView.getContext();
        if (context instanceof ActivityC2871t) {
            baseContext = recyclerView.getContext();
        } else if (context instanceof ContextThemeWrapper) {
            Context context2 = recyclerView.getContext();
            ContextThemeWrapper contextThemeWrapper = context2 instanceof ContextThemeWrapper ? (ContextThemeWrapper) context2 : null;
            if (contextThemeWrapper != null) {
                baseContext = contextThemeWrapper.getBaseContext();
            } else {
                baseContext = null;
            }
        } else {
            baseContext = null;
        }
        if (baseContext instanceof MainActivity) {
            Object tag = recyclerView.getTag(R.id.system_bars_avoiding_item_decoration);
            RecyclerView.m mVar = tag instanceof RecyclerView.m ? (RecyclerView.m) tag : null;
            if (mVar != null) {
                recyclerView.i0(mVar);
            }
            MainActivity mainActivity = (MainActivity) baseContext;
            d0 d0Var = new d0(kotlin.jvm.internal.G.f62970a.b(MainActivityViewModel.class), new k(mainActivity), new j(mainActivity), new l(mainActivity));
            if (z10) {
                iB = p347qi.a.b(C1727u0.b(mainActivity).f14394a * k6.f79333a);
            } else {
                iB = 0;
            }
            final MediatorLiveData mediatorLiveData = new MediatorLiveData();
            mediatorLiveData.addSource(((MainActivityViewModel) d0Var.getValue()).getLiveStatusBarHeight(), new EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0(new p308oi.l() { // from class: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.e
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    ExtensionsKt.x(mediatorLiveData, Integer.valueOf(((Integer) obj).intValue() + iB));
                    return Unit.f62964a;
                }
            }));
            lifecycleOwner.getLifecycle().a(new m(mediatorLiveData, d0Var));
            mediatorLiveData.observe(lifecycleOwner, new EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0(new V(recyclerView, 5)));
            e(recyclerView, lifecycleOwner);
            MediatorLiveData mediatorLiveDataA = EpoxyAppInsetsKt.a(mainActivity, lifecycleOwner, true, true);
            mediatorLiveDataA.observe(lifecycleOwner, new EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0(new a0(recyclerView, 7)));
            if (h3 != null) {
                h3.observe(lifecycleOwner, new EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0(new Ck.H(recyclerView, 5)));
            }
            b bVar = new b(mediatorLiveData, mediatorLiveDataA, h3);
            recyclerView.g(bVar);
            recyclerView.setTag(R.id.system_bars_avoiding_item_decoration, bVar);
            lifecycleOwner.getLifecycle().a(new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.b(recyclerView, bVar));
        }
    }

    public static void e(RecyclerView recyclerView, C c10) {
        Object tag = recyclerView.getTag(R.id.system_bars_avoiding_adapter_data_observer_cleanup_function);
        p308oi.a aVar = J.e(0, tag) ? (p308oi.a) tag : null;
        if (aVar != null) {
            aVar.invoke();
        }
        C1699g.c(E.a.g(c10), null, null, new c(recyclerView, new d(recyclerView), c10, null), 3);
    }
}
