package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import ai.C8541r;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewParent;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9170h;
import androidx.lifecycle.MediatorLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.views.C12127d;
import com.apple.android.music.common.views.C12129e;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0304a0;
import p032Ba.C0308c0;
import p064Ck.C0660H;
import p087E.C0911a;
import p292Nj.C4101g;
import p292Nj.C4111l;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p388Sa.C5812q;
import p389Sb.C5890J4;
import p424U5.C6637V;
import p579c8.InterfaceC10153d;
import p579c8.InterfaceC10158i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p837qi.C22829a;
import p920w0.C24132k6;

/* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11934a {

    /* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends RecyclerView.AbstractC9412m {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediatorLiveData f42919a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC9138H<Integer> f42920b;

        public a(MediatorLiveData mediatorLiveData, AbstractC9138H abstractC9138H) {
            this.f42919a = mediatorLiveData;
            this.f42920b = abstractC9138H;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
        /* JADX INFO: renamed from: f */
        public final void mo13264f(Rect outRect, View view, RecyclerView parent, RecyclerView.C9425z state) {
            C19981l.m26525g(outRect, "outRect");
            C19981l.m26525g(view, "view");
            C19981l.m26525g(parent, "parent");
            C19981l.m26525g(state, "state");
            RecyclerView.AbstractC9413n layoutManager = parent.getLayoutManager();
            GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
            int i10 = gridLayoutManager != null ? gridLayoutManager.f33559i0 : 1;
            Integer numValueOf = gridLayoutManager != null ? Integer.valueOf(gridLayoutManager.f33564n0.m13367d(gridLayoutManager.m13588T() - 1, gridLayoutManager.f33559i0)) : null;
            int iM13434M = RecyclerView.m13434M(view);
            RecyclerView.AbstractC9405f adapter = parent.getAdapter();
            if (adapter != null) {
                if (!(i10 == 1 && iM13434M == adapter.mo8627d() - 1) && (numValueOf == null || gridLayoutManager.f33564n0.m13367d(iM13434M, i10) != numValueOf.intValue())) {
                    return;
                }
                Integer num = (Integer) this.f42919a.getValue();
                outRect.bottom = num != null ? num.intValue() : 0;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
        /* JADX INFO: renamed from: g */
        public final void mo9555g(Canvas c10, RecyclerView recyclerView, RecyclerView.C9425z state) {
            Integer value;
            C19981l.m26525g(c10, "c");
            C19981l.m26525g(state, "state");
            AbstractC9138H<Integer> abstractC9138H = this.f42920b;
            if (abstractC9138H == null || (value = abstractC9138H.getValue()) == null) {
                return;
            }
            int iIntValue = value.intValue();
            RecyclerView.AbstractC9405f adapter = recyclerView.getAdapter();
            if (adapter != null) {
                int iMo8627d = adapter.mo8627d() - 1;
                View childAt = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
                if (childAt == null || RecyclerView.m13434M(childAt) != iMo8627d) {
                    return;
                }
                int bottom = childAt.getBottom();
                int width = recyclerView.getWidth();
                Integer num = (Integer) this.f42919a.getValue();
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

    /* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends RecyclerView.AbstractC9412m {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediatorLiveData f42921a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediatorLiveData f42922b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC9138H<Integer> f42923c;

        public b(MediatorLiveData mediatorLiveData, MediatorLiveData mediatorLiveData2, AbstractC9138H abstractC9138H) {
            this.f42921a = mediatorLiveData;
            this.f42922b = mediatorLiveData2;
            this.f42923c = abstractC9138H;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
        /* JADX INFO: renamed from: f */
        public final void mo13264f(Rect outRect, View view, RecyclerView parent, RecyclerView.C9425z state) {
            C19981l.m26525g(outRect, "outRect");
            C19981l.m26525g(view, "view");
            C19981l.m26525g(parent, "parent");
            C19981l.m26525g(state, "state");
            RecyclerView.AbstractC9413n layoutManager = parent.getLayoutManager();
            GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
            int i10 = gridLayoutManager != null ? gridLayoutManager.f33559i0 : 1;
            Integer numValueOf = gridLayoutManager != null ? Integer.valueOf(gridLayoutManager.f33564n0.m13367d(gridLayoutManager.m13588T() - 1, gridLayoutManager.f33559i0)) : null;
            int iM13434M = RecyclerView.m13434M(view);
            if ((i10 == 1 && iM13434M == 0) || (gridLayoutManager != null && gridLayoutManager.f33564n0.m13367d(iM13434M, i10) == 0)) {
                Integer num = (Integer) this.f42921a.getValue();
                outRect.top = num != null ? num.intValue() : 0;
            }
            RecyclerView.AbstractC9405f adapter = parent.getAdapter();
            if (adapter != null) {
                if (!(i10 == 1 && iM13434M == adapter.mo8627d() - 1) && (numValueOf == null || gridLayoutManager.f33564n0.m13367d(iM13434M, i10) != numValueOf.intValue())) {
                    return;
                }
                Integer num2 = (Integer) this.f42922b.getValue();
                outRect.bottom = num2 != null ? num2.intValue() : 0;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
        /* JADX INFO: renamed from: g */
        public final void mo9555g(Canvas c10, RecyclerView recyclerView, RecyclerView.C9425z state) {
            Integer value;
            C19981l.m26525g(c10, "c");
            C19981l.m26525g(state, "state");
            AbstractC9138H<Integer> abstractC9138H = this.f42923c;
            if (abstractC9138H == null || (value = abstractC9138H.getValue()) == null) {
                return;
            }
            int iIntValue = value.intValue();
            RecyclerView.AbstractC9405f adapter = recyclerView.getAdapter();
            if (adapter != null) {
                int iMo8627d = adapter.mo8627d() - 1;
                View childAt = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
                if (childAt == null || RecyclerView.m13434M(childAt) != iMo8627d) {
                    return;
                }
                int bottom = childAt.getBottom();
                int width = recyclerView.getWidth();
                Integer num = (Integer) this.f42922b.getValue();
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

    /* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsets$invalidateItemDecorationsOnAdapterChange$2", m24904f = "EpoxyAppInsets.kt", m24905l = {C13449BR.thumbnailImageUrl}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42924a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RecyclerView f42925b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ d f42926c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC9131C f42927d;

        /* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC10153d {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C5812q f42928a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ RecyclerView f42929b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC9131C f42930c;

            public a(C5812q c5812q, RecyclerView recyclerView, InterfaceC9131C interfaceC9131C) {
                this.f42928a = c5812q;
                this.f42929b = recyclerView;
                this.f42930c = interfaceC9131C;
            }

            @Override // p579c8.InterfaceC10153d
            /* JADX INFO: renamed from: a */
            public final void mo14699a() {
                this.f42928a.invoke();
                RecyclerView recyclerView = this.f42929b;
                Object tag = recyclerView.getTag(R.id.system_bars_avoiding_adapter_data_observer_cleanup_function);
                InterfaceC21222a interfaceC21222a = C19968J.m26507e(0, tag) ? (InterfaceC21222a) tag : null;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                d dVar = new d(recyclerView);
                InterfaceC9131C interfaceC9131C = this.f42930c;
                C4101g.m6221c(C0911a.m1575g(interfaceC9131C), null, null, new c(recyclerView, dVar, interfaceC9131C, null), 3);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$c$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC9170h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecyclerView.AbstractC9405f f42931a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ d f42932b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ RecyclerView f42933c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ RecyclerView f42934d;

            public b(RecyclerView.AbstractC9405f abstractC9405f, d dVar, RecyclerView recyclerView, RecyclerView recyclerView2) {
                this.f42931a = abstractC9405f;
                this.f42932b = dVar;
                this.f42933c = recyclerView;
                this.f42934d = recyclerView2;
            }

            @Override // androidx.lifecycle.InterfaceC9170h
            public final void onDestroy(InterfaceC9131C owner) {
                C19981l.m26525g(owner, "owner");
                owner.getLifecycle().mo12772d(this);
                this.f42931a.m13540v(this.f42932b);
                this.f42933c.setTag(R.id.system_bars_avoiding_adapter_data_observer_cleanup_function, null);
                ViewParent viewParent = this.f42934d;
                if (viewParent instanceof InterfaceC10158i) {
                    ((InterfaceC10158i) viewParent).setAdapterChangedListener(null);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(RecyclerView recyclerView, d dVar, InterfaceC9131C interfaceC9131C, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f42925b = recyclerView;
            this.f42926c = dVar;
            this.f42927d = interfaceC9131C;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f42925b, this.f42926c, this.f42927d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM6244r;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42924a;
            RecyclerView recyclerView = this.f42925b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f42924a = 1;
                if (recyclerView.getAdapter() != null) {
                    objM6244r = Unit.f64582a;
                } else {
                    C4111l c4111l = new C4111l(1, C12957W.m16698c(this));
                    c4111l.m6245s();
                    C12129e c12129e = new C12129e(recyclerView, c4111l);
                    c4111l.m6247u(new C12127d(recyclerView, c12129e));
                    recyclerView.m13474h(c12129e);
                    objM6244r = c4111l.m6244r();
                    if (objM6244r != enumC18475a) {
                        objM6244r = Unit.f64582a;
                    }
                }
                if (objM6244r == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            RecyclerView.AbstractC9405f adapter = recyclerView.getAdapter();
            if (adapter != null) {
                d dVar = this.f42926c;
                adapter.m13538t(dVar);
                b bVar = new b(adapter, dVar, recyclerView, recyclerView);
                InterfaceC9131C interfaceC9131C = this.f42927d;
                interfaceC9131C.getLifecycle().mo12769a(bVar);
                C5812q c5812q = new C5812q(bVar, 2, interfaceC9131C);
                recyclerView.setTag(R.id.system_bars_avoiding_adapter_data_observer_cleanup_function, c5812q);
                if (recyclerView instanceof InterfaceC10158i) {
                    ((InterfaceC10158i) recyclerView).setAdapterChangedListener(new a(c5812q, recyclerView, interfaceC9131C));
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends RecyclerView.AbstractC9407h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RecyclerView f42935a;

        public d(RecyclerView recyclerView) {
            this.f42935a = recyclerView;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: a */
        public final void mo206a() {
            this.f42935a.m13457S();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: b */
        public final void mo207b(int i10, int i11) {
            this.f42935a.m13457S();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: d */
        public final void mo209d(int i10, int i11) {
            this.f42935a.m13457S();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: f */
        public final void mo211f(int i10, int i11) {
            this.f42935a.m13457S();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m16094a(RecyclerView recyclerView, InterfaceC9131C lifecycleOwner, AbstractC9138H<Integer> abstractC9138H) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C19981l.m26525g(lifecycleOwner, "lifecycleOwner");
        m16096c(recyclerView, lifecycleOwner, abstractC9138H, false, 24);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX INFO: renamed from: b */
    public static final void m16095b(RecyclerView recyclerView, InterfaceC9131C lifecycleOwner, AbstractC9138H<Integer> abstractC9138H, boolean z10, boolean z11) {
        Context baseContext;
        C19981l.m26525g(recyclerView, "recyclerView");
        C19981l.m26525g(lifecycleOwner, "lifecycleOwner");
        Context context = recyclerView.getContext();
        if (context instanceof ActivityC9033t) {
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
            RecyclerView.AbstractC9412m abstractC9412m = tag instanceof RecyclerView.AbstractC9412m ? (RecyclerView.AbstractC9412m) tag : null;
            if (abstractC9412m != null) {
                recyclerView.m13477i0(abstractC9412m);
            }
            MediatorLiveData mediatorLiveDataM16093a = EpoxyAppInsetsKt.m16093a((MainActivity) baseContext, lifecycleOwner, z10, z11);
            mediatorLiveDataM16093a.observe(lifecycleOwner, new EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0(new C0308c0(recyclerView, 6)));
            if (abstractC9138H != null) {
                abstractC9138H.observe(lifecycleOwner, new EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0(new C5890J4(recyclerView, 3)));
            }
            m16098e(recyclerView, lifecycleOwner);
            a aVar = new a(mediatorLiveDataM16093a, abstractC9138H);
            recyclerView.m13472g(aVar);
            recyclerView.setTag(R.id.system_bars_avoiding_item_decoration, aVar);
            lifecycleOwner.getLifecycle().mo12769a(new C11935b(recyclerView, aVar));
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m16096c(RecyclerView recyclerView, InterfaceC9131C interfaceC9131C, AbstractC9138H abstractC9138H, boolean z10, int i10) {
        if ((i10 & 4) != 0) {
            abstractC9138H = null;
        }
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        m16095b(recyclerView, interfaceC9131C, abstractC9138H, z10, (i10 & 16) != 0);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX INFO: renamed from: d */
    public static final void m16097d(RecyclerView recyclerView, InterfaceC9131C lifecycleOwner, AbstractC9138H<Integer> abstractC9138H, boolean z10) {
        Context baseContext;
        final int iM29134b;
        C19981l.m26525g(recyclerView, "recyclerView");
        C19981l.m26525g(lifecycleOwner, "lifecycleOwner");
        Context context = recyclerView.getContext();
        if (context instanceof ActivityC9033t) {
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
            RecyclerView.AbstractC9412m abstractC9412m = tag instanceof RecyclerView.AbstractC9412m ? (RecyclerView.AbstractC9412m) tag : null;
            if (abstractC9412m != null) {
                recyclerView.m13477i0(abstractC9412m);
            }
            MainActivity mainActivity = (MainActivity) baseContext;
            C9163d0 c9163d0 = new C9163d0(C19965G.f64588a.mo26494b(MainActivityViewModel.class), new C11944k(mainActivity), new C11943j(mainActivity), new C11945l(mainActivity));
            if (z10) {
                iM29134b = C22829a.m29134b(C4130u0.m6258b(mainActivity).f14577a * C24132k6.f81136a);
            } else {
                iM29134b = 0;
            }
            final MediatorLiveData mediatorLiveData = new MediatorLiveData();
            mediatorLiveData.addSource(((MainActivityViewModel) c9163d0.getValue()).getLiveStatusBarHeight(), new EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0(new InterfaceC21233l() { // from class: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.e
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    ExtensionsKt.m19318x(mediatorLiveData, Integer.valueOf(((Integer) obj).intValue() + iM29134b));
                    return Unit.f64582a;
                }
            }));
            lifecycleOwner.getLifecycle().mo12769a(new C11946m(mediatorLiveData, c9163d0));
            mediatorLiveData.observe(lifecycleOwner, new EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0(new C6637V(recyclerView, 5)));
            m16098e(recyclerView, lifecycleOwner);
            MediatorLiveData mediatorLiveDataM16093a = EpoxyAppInsetsKt.m16093a(mainActivity, lifecycleOwner, true, true);
            mediatorLiveDataM16093a.observe(lifecycleOwner, new EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0(new C0304a0(recyclerView, 7)));
            if (abstractC9138H != null) {
                abstractC9138H.observe(lifecycleOwner, new EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0(new C0660H(recyclerView, 5)));
            }
            b bVar = new b(mediatorLiveData, mediatorLiveDataM16093a, abstractC9138H);
            recyclerView.m13472g(bVar);
            recyclerView.setTag(R.id.system_bars_avoiding_item_decoration, bVar);
            lifecycleOwner.getLifecycle().mo12769a(new C11935b(recyclerView, bVar));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m16098e(RecyclerView recyclerView, InterfaceC9131C interfaceC9131C) {
        Object tag = recyclerView.getTag(R.id.system_bars_avoiding_adapter_data_observer_cleanup_function);
        InterfaceC21222a interfaceC21222a = C19968J.m26507e(0, tag) ? (InterfaceC21222a) tag : null;
        if (interfaceC21222a != null) {
            interfaceC21222a.invoke();
        }
        C4101g.m6221c(C0911a.m1575g(interfaceC9131C), null, null, new c(recyclerView, new d(recyclerView), interfaceC9131C, null), 3);
    }
}
