package com.airbnb.epoxy;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.fragment.app.RunnableC2866n;
import androidx.lifecycle.AbstractC2922u;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001:\u00046789B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\f2\b\b\u0001\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0011J\u0017\u0010\u001d\u001a\u00020\f2\b\b\u0001\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u0011J\u0019\u0010\u001f\u001a\u00020\f2\b\b\u0001\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0011J!\u0010#\u001a\u00020\f2\u0010\u0010\"\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030!0 H\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\f2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b)\u0010(J\u001d\u0010,\u001a\u00020\f2\f\u0010+\u001a\b\u0012\u0002\b\u0003\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0002H\u0002¢\u0006\u0004\b.\u0010/R\u001a\u00105\u001a\u0002008\u0004X\u0084\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u0006:"}, d2 = {"Lcom/airbnb/epoxy/EpoxyRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "removeAdapterWhenDetachedFromWindow", "", "setRemoveAdapterWhenDetachedFromWindow", "(Z)V", "delayMsWhenRemovingAdapterOnDetach", "setDelayMsWhenRemovingAdapterOnDetach", "(I)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "setLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)V", "Landroidx/recyclerview/widget/RecyclerView$n;", TtmlNode.TAG_LAYOUT, "setLayoutManager", "(Landroidx/recyclerview/widget/RecyclerView$n;)V", "itemSpacingRes", "setItemSpacingRes", "dp", "setItemSpacingDp", "spacingPx", "setItemSpacingPx", "", "Lcom/airbnb/epoxy/w;", "models", "setModels", "(Ljava/util/List;)V", "Lcom/airbnb/epoxy/r;", "controller", "setController", "(Lcom/airbnb/epoxy/r;)V", "setControllerAndBuildModels", "Landroidx/recyclerview/widget/RecyclerView$f;", "adapter", "setAdapter", "(Landroidx/recyclerview/widget/RecyclerView$f;)V", "getContextForSharedViewPool", "()Landroid/content/Context;", "Lcom/airbnb/epoxy/v;", "l1", "Lcom/airbnb/epoxy/v;", "getSpacingDecorator", "()Lcom/airbnb/epoxy/v;", "spacingDecorator", CarrierLinkQueryParameters.ADAM_ID, "ModelBuilderCallbackController", "b", "WithModelsController", "epoxy-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class EpoxyRecyclerView extends RecyclerView {

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public static final C3224a f37379u1 = new C3224a();

    /* JADX INFO: renamed from: l1, reason: collision with root package name and from kotlin metadata */
    public final C3244v spacingDecorator;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public r f37381m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public RecyclerView.f<?> f37382n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public boolean f37383o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public int f37384p1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public boolean f37385q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public final RunnableC2866n f37386r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public final ArrayList f37387s1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public final ArrayList f37388t1;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003R.\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/airbnb/epoxy/EpoxyRecyclerView$WithModelsController;", "Lcom/airbnb/epoxy/r;", "<init>", "()V", "", "buildModels", "Lkotlin/Function1;", "callback", "Loi/l;", "getCallback", "()Loi/l;", "setCallback", "(Loi/l;)V", "epoxy-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class WithModelsController extends r {
        private p308oi.l<? super r, Unit> callback = a.f37389a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends kotlin.jvm.internal.n implements p308oi.l<r, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f37389a = new a(1);

            @Override // p308oi.l
            public final Unit invoke(r rVar) {
                kotlin.jvm.internal.l.g(rVar, "$this$null");
                return Unit.f62964a;
            }
        }

        @Override // com.airbnb.epoxy.r
        public void buildModels() {
            this.callback.invoke(this);
        }

        public final p308oi.l<r, Unit> getCallback() {
            return this.callback;
        }

        public final void setCallback(p308oi.l<? super r, Unit> lVar) {
            kotlin.jvm.internal.l.g(lVar, "<set-?>");
            this.callback = lVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(r rVar);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T extends AbstractC3245w<?>, U, P extends p317p6.c> {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EpoxyRecyclerView(Context context) {
        this(context, null, 6, 0);
        kotlin.jvm.internal.l.g(context, "context");
    }

    private final Context getContextForSharedViewPool() {
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return context;
            }
        }
        Context context2 = getContext();
        kotlin.jvm.internal.l.f(context2, "this.context");
        return context2;
    }

    public final void A0() {
        this.f37382n1 = null;
        if (this.f37385q1) {
            removeCallbacks(this.f37386r1);
            this.f37385q1 = false;
        }
    }

    public LinearLayoutManager B0() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int i10 = layoutParams.height;
        if (i10 != -1 && i10 != 0) {
            getContext();
            return new LinearLayoutManager(0);
        }
        int i11 = layoutParams.width;
        if (i11 == -1 || i11 == 0) {
            setHasFixedSize(true);
        }
        getContext();
        return new LinearLayoutManager(1);
    }

    public final int C0(int i10) {
        return (int) TypedValue.applyDimension(1, i10, getResources().getDisplayMetrics());
    }

    public void D0() {
        setClipToPadding(false);
        if (!F0()) {
            setRecycledViewPool(new l0());
            return;
        }
        Context context = getContextForSharedViewPool();
        E e10 = new E(this);
        C3224a c3224a = f37379u1;
        c3224a.getClass();
        kotlin.jvm.internal.l.g(context, "context");
        ArrayList<j0> arrayList = c3224a.f37460a;
        Iterator<j0> it = arrayList.iterator();
        kotlin.jvm.internal.l.f(it, "pools.iterator()");
        j0 j0Var = null;
        while (it.hasNext()) {
            j0 next = it.next();
            kotlin.jvm.internal.l.f(next, "iterator.next()");
            j0 j0Var2 = next;
            WeakReference<Context> weakReference = j0Var2.f37498c;
            if (weakReference.get() == context) {
                if (j0Var != null) {
                    throw new IllegalStateException("A pool was already found");
                }
                j0Var = j0Var2;
            } else if (C3225b.a(weakReference.get())) {
                j0Var2.f37496a.a();
                it.remove();
            }
        }
        if (j0Var == null) {
            j0Var = new j0(context, (RecyclerView.t) e10.invoke(), c3224a);
            AbstractC2922u abstractC2922uA = C3224a.a(context);
            if (abstractC2922uA != null) {
                abstractC2922uA.a(j0Var);
            }
            arrayList.add(j0Var);
        }
        setRecycledViewPool(j0Var.f37496a);
    }

    public final int E0(int i10) {
        return getResources().getDimensionPixelOffset(i10);
    }

    public boolean F0() {
        return true;
    }

    public void G0(RecyclerView.f<?> fVar, boolean z10) {
        setLayoutFrozen(false);
        r0(fVar, true, z10);
        e0(true);
        requestLayout();
        A0();
        I0();
    }

    public final void H0() {
        RecyclerView.n layoutManager = getLayoutManager();
        r rVar = this.f37381m1;
        if (!(layoutManager instanceof GridLayoutManager) || rVar == null) {
            return;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
        if (rVar.getSpanCount() == gridLayoutManager.f33058i0 && gridLayoutManager.f33063n0 == rVar.getSpanSizeLookup()) {
            return;
        }
        rVar.setSpanCount(gridLayoutManager.f33058i0);
        gridLayoutManager.f33063n0 = rVar.getSpanSizeLookup();
    }

    public final void I0() {
        ArrayList arrayList = this.f37387s1;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            l0((p317p6.b) it.next());
        }
        arrayList.clear();
        RecyclerView.f adapter = getAdapter();
        if (adapter == null) {
            return;
        }
        for (b bVar : this.f37388t1) {
            if (adapter instanceof AbstractC3239p) {
                bVar.getClass();
                List listL = Bd.c.l(null);
                kotlin.jvm.internal.l.g(null, "requestHolderFactory");
                kotlin.jvm.internal.l.g(null, "errorHandler");
                new p317p6.b((AbstractC3239p) adapter, listL);
                throw null;
            }
            r rVar = this.f37381m1;
            if (rVar != null) {
                bVar.getClass();
                List listL2 = Bd.c.l(null);
                kotlin.jvm.internal.l.g(null, "requestHolderFactory");
                kotlin.jvm.internal.l.g(null, "errorHandler");
                C3241s adapter2 = rVar.getAdapter();
                kotlin.jvm.internal.l.f(adapter2, "epoxyController.adapter");
                new p317p6.b(adapter2, listL2);
                throw null;
            }
        }
    }

    public final C3244v getSpacingDecorator() {
        return this.spacingDecorator;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        RecyclerView.f<?> fVar = this.f37382n1;
        if (fVar != null) {
            G0(fVar, false);
        }
        A0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Iterator it = this.f37387s1.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((ArrayDeque) ((p317p6.b) it.next()).f68108f.f52868a).iterator();
            while (it2.hasNext()) {
                ((p317p6.c) it2.next()).clear();
            }
        }
        if (this.f37383o1) {
            int i10 = this.f37384p1;
            if (i10 > 0) {
                this.f37385q1 = true;
                postDelayed(this.f37386r1, i10);
            } else {
                RecyclerView.f<?> adapter = getAdapter();
                if (adapter != null) {
                    G0(null, true);
                    this.f37382n1 = adapter;
                }
                if (C3225b.a(getContext())) {
                    getRecycledViewPool().a();
                }
            }
        }
        if (C3225b.a(getContext())) {
            getRecycledViewPool().a();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        H0();
        super.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.f<?> adapter) {
        super.setAdapter(adapter);
        A0();
        I0();
    }

    public final void setController(r controller) {
        kotlin.jvm.internal.l.g(controller, "controller");
        this.f37381m1 = controller;
        setAdapter(controller.getAdapter());
        H0();
    }

    public final void setControllerAndBuildModels(r controller) {
        kotlin.jvm.internal.l.g(controller, "controller");
        controller.requestModelBuild();
        setController(controller);
    }

    public final void setDelayMsWhenRemovingAdapterOnDetach(int delayMsWhenRemovingAdapterOnDetach) {
        this.f37384p1 = delayMsWhenRemovingAdapterOnDetach;
    }

    public final void setItemSpacingDp(int dp) {
        setItemSpacingPx(C0(dp));
    }

    public void setItemSpacingPx(int spacingPx) {
        C3244v c3244v = this.spacingDecorator;
        i0(c3244v);
        c3244v.f37581a = spacingPx;
        if (spacingPx > 0) {
            g(c3244v);
        }
    }

    public final void setItemSpacingRes(int itemSpacingRes) {
        setItemSpacingPx(E0(itemSpacingRes));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.n layout) {
        super.setLayoutManager(layout);
        H0();
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams params) {
        kotlin.jvm.internal.l.g(params, "params");
        boolean z10 = getLayoutParams() == null;
        super.setLayoutParams(params);
        if (z10 && getLayoutManager() == null) {
            setLayoutManager(B0());
        }
    }

    public void setModels(List<? extends AbstractC3245w<?>> models) {
        kotlin.jvm.internal.l.g(models, "models");
        r rVar = this.f37381m1;
        SimpleEpoxyController simpleEpoxyController = rVar instanceof SimpleEpoxyController ? (SimpleEpoxyController) rVar : null;
        if (simpleEpoxyController == null) {
            simpleEpoxyController = new SimpleEpoxyController();
            setController(simpleEpoxyController);
        }
        simpleEpoxyController.setModels(models);
    }

    public final void setRemoveAdapterWhenDetachedFromWindow(boolean removeAdapterWhenDetachedFromWindow) {
        this.f37383o1 = removeAdapterWhenDetachedFromWindow;
    }

    public void z0() {
        r rVar = this.f37381m1;
        if (rVar != null) {
            rVar.cancelPendingModelBuild();
        }
        this.f37381m1 = null;
        G0(null, true);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EpoxyRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        kotlin.jvm.internal.l.g(context, "context");
    }

    public /* synthetic */ EpoxyRecyclerView(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpoxyRecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.l.g(context, "context");
        C3244v c3244v = new C3244v();
        c3244v.f37581a = 0;
        this.spacingDecorator = c3244v;
        this.f37383o1 = true;
        this.f37384p1 = 2000;
        this.f37386r1 = new RunnableC2866n(this, 1);
        this.f37387s1 = new ArrayList();
        this.f37388t1 = new ArrayList();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p356r6.a.f74826a, i10, 0);
            kotlin.jvm.internal.l.f(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…tyleAttr, 0\n            )");
            setItemSpacingPx(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
        D0();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/airbnb/epoxy/EpoxyRecyclerView$ModelBuilderCallbackController;", "Lcom/airbnb/epoxy/r;", "<init>", "()V", "", "buildModels", "Lcom/airbnb/epoxy/EpoxyRecyclerView$a;", "callback", "Lcom/airbnb/epoxy/EpoxyRecyclerView$a;", "getCallback", "()Lcom/airbnb/epoxy/EpoxyRecyclerView$a;", "setCallback", "(Lcom/airbnb/epoxy/EpoxyRecyclerView$a;)V", "epoxy-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ModelBuilderCallbackController extends r {
        private a callback = new a();

        @Override // com.airbnb.epoxy.r
        public void buildModels() {
            this.callback.a(this);
        }

        public final a getCallback() {
            return this.callback;
        }

        public final void setCallback(a aVar) {
            kotlin.jvm.internal.l.g(aVar, "<set-?>");
            this.callback = aVar;
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements a {
            @Override // com.airbnb.epoxy.EpoxyRecyclerView.a
            public final void a(r rVar) {
            }
        }
    }
}
