package com.airbnb.epoxy;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.fragment.app.RunnableC9027n;
import androidx.lifecycle.AbstractC9187u;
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
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p803oi.InterfaceC21233l;
import p813p6.C21524b;
import p813p6.InterfaceC21525c;
import p847r6.C22917a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001:\u00046789B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\f2\b\b\u0001\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0011J\u0017\u0010\u001d\u001a\u00020\f2\b\b\u0001\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u0011J\u0019\u0010\u001f\u001a\u00020\f2\b\b\u0001\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0011J!\u0010#\u001a\u00020\f2\u0010\u0010\"\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030!0 H\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\f2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b)\u0010(J\u001d\u0010,\u001a\u00020\f2\f\u0010+\u001a\b\u0012\u0002\b\u0003\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0002H\u0002¢\u0006\u0004\b.\u0010/R\u001a\u00105\u001a\u0002008\u0004X\u0084\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u0006:"}, m26487d2 = {"Lcom/airbnb/epoxy/EpoxyRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "removeAdapterWhenDetachedFromWindow", "", "setRemoveAdapterWhenDetachedFromWindow", "(Z)V", "delayMsWhenRemovingAdapterOnDetach", "setDelayMsWhenRemovingAdapterOnDetach", "(I)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "setLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)V", "Landroidx/recyclerview/widget/RecyclerView$n;", TtmlNode.TAG_LAYOUT, "setLayoutManager", "(Landroidx/recyclerview/widget/RecyclerView$n;)V", "itemSpacingRes", "setItemSpacingRes", "dp", "setItemSpacingDp", "spacingPx", "setItemSpacingPx", "", "Lcom/airbnb/epoxy/w;", "models", "setModels", "(Ljava/util/List;)V", "Lcom/airbnb/epoxy/r;", "controller", "setController", "(Lcom/airbnb/epoxy/r;)V", "setControllerAndBuildModels", "Landroidx/recyclerview/widget/RecyclerView$f;", "adapter", "setAdapter", "(Landroidx/recyclerview/widget/RecyclerView$f;)V", "getContextForSharedViewPool", "()Landroid/content/Context;", "Lcom/airbnb/epoxy/v;", "l1", "Lcom/airbnb/epoxy/v;", "getSpacingDecorator", "()Lcom/airbnb/epoxy/v;", "spacingDecorator", CarrierLinkQueryParameters.ADAM_ID, "ModelBuilderCallbackController", "b", "WithModelsController", "epoxy-adapter_release"}, m26488k = 1, m26489mv = {1, 8, 0}, m26491xi = 48)
public class EpoxyRecyclerView extends RecyclerView {

    /* JADX INFO: renamed from: u1 */
    public static final C10408a f37965u1 = new C10408a();

    /* JADX INFO: renamed from: l1, reason: from kotlin metadata */
    public final C10468v spacingDecorator;

    /* JADX INFO: renamed from: m1 */
    public AbstractC10449r f37967m1;

    /* JADX INFO: renamed from: n1 */
    public RecyclerView.AbstractC9405f<?> f37968n1;

    /* JADX INFO: renamed from: o1 */
    public boolean f37969o1;

    /* JADX INFO: renamed from: p1 */
    public int f37970p1;

    /* JADX INFO: renamed from: q1 */
    public boolean f37971q1;

    /* JADX INFO: renamed from: r1 */
    public final RunnableC9027n f37972r1;

    /* JADX INFO: renamed from: s1 */
    public final ArrayList f37973s1;

    /* JADX INFO: renamed from: t1 */
    public final ArrayList f37974t1;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003R.\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, m26487d2 = {"Lcom/airbnb/epoxy/EpoxyRecyclerView$WithModelsController;", "Lcom/airbnb/epoxy/r;", "<init>", "()V", "", "buildModels", "Lkotlin/Function1;", "callback", "Loi/l;", "getCallback", "()Loi/l;", "setCallback", "(Loi/l;)V", "epoxy-adapter_release"}, m26488k = 1, m26489mv = {1, 8, 0}, m26491xi = 48)
    public static final class WithModelsController extends AbstractC10449r {
        private InterfaceC21233l<? super AbstractC10449r, Unit> callback = C10385a.f37975a;

        /* JADX INFO: renamed from: com.airbnb.epoxy.EpoxyRecyclerView$WithModelsController$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C10385a extends AbstractC19983n implements InterfaceC21233l<AbstractC10449r, Unit> {

            /* JADX INFO: renamed from: a */
            public static final C10385a f37975a = new C10385a(1);

            @Override // p803oi.InterfaceC21233l
            public final Unit invoke(AbstractC10449r abstractC10449r) {
                C19981l.m26525g(abstractC10449r, "$this$null");
                return Unit.f64582a;
            }
        }

        @Override // com.airbnb.epoxy.AbstractC10449r
        public void buildModels() {
            this.callback.invoke(this);
        }

        public final InterfaceC21233l<AbstractC10449r, Unit> getCallback() {
            return this.callback;
        }

        public final void setCallback(InterfaceC21233l<? super AbstractC10449r, Unit> interfaceC21233l) {
            C19981l.m26525g(interfaceC21233l, "<set-?>");
            this.callback = interfaceC21233l;
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.EpoxyRecyclerView$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC10386a {
        /* JADX INFO: renamed from: a */
        void mo14893a(AbstractC10449r abstractC10449r);
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.EpoxyRecyclerView$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10387b<T extends AbstractC10469w<?>, U, P extends InterfaceC21525c> {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EpoxyRecyclerView(Context context) {
        this(context, null, 6, 0);
        C19981l.m26525g(context, "context");
    }

    private final Context getContextForSharedViewPool() {
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return context;
            }
        }
        Context context2 = getContext();
        C19981l.m26524f(context2, "this.context");
        return context2;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m14885A0() {
        this.f37968n1 = null;
        if (this.f37971q1) {
            removeCallbacks(this.f37972r1);
            this.f37971q1 = false;
        }
    }

    /* JADX INFO: renamed from: B0 */
    public LinearLayoutManager mo14886B0() {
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

    /* JADX INFO: renamed from: C0 */
    public final int m14887C0(int i10) {
        return (int) TypedValue.applyDimension(1, i10, getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: D0 */
    public void mo14882D0() {
        setClipToPadding(false);
        if (!mo14700F0()) {
            setRecycledViewPool(new C10433l0());
            return;
        }
        Context context = getContextForSharedViewPool();
        C10383E c10383e = new C10383E(this);
        C10408a c10408a = f37965u1;
        c10408a.getClass();
        C19981l.m26525g(context, "context");
        ArrayList<C10429j0> arrayList = c10408a.f38048a;
        Iterator<C10429j0> it = arrayList.iterator();
        C19981l.m26524f(it, "pools.iterator()");
        C10429j0 c10429j0 = null;
        while (it.hasNext()) {
            C10429j0 next = it.next();
            C19981l.m26524f(next, "iterator.next()");
            C10429j0 c10429j1 = next;
            WeakReference<Context> weakReference = c10429j1.f38086c;
            if (weakReference.get() == context) {
                if (c10429j0 != null) {
                    throw new IllegalStateException("A pool was already found");
                }
                c10429j0 = c10429j1;
            } else if (C10410b.m14939a(weakReference.get())) {
                c10429j1.f38084a.mo13608a();
                it.remove();
            }
        }
        if (c10429j0 == null) {
            c10429j0 = new C10429j0(context, (RecyclerView.C9419t) c10383e.invoke(), c10408a);
            AbstractC9187u abstractC9187uM14938a = C10408a.m14938a(context);
            if (abstractC9187uM14938a != null) {
                abstractC9187uM14938a.mo12769a(c10429j0);
            }
            arrayList.add(c10429j0);
        }
        setRecycledViewPool(c10429j0.f38084a);
    }

    /* JADX INFO: renamed from: E0 */
    public final int m14888E0(int i10) {
        return getResources().getDimensionPixelOffset(i10);
    }

    /* JADX INFO: renamed from: F0 */
    public boolean mo14700F0() {
        return true;
    }

    /* JADX INFO: renamed from: G0 */
    public void mo14889G0(RecyclerView.AbstractC9405f<?> abstractC9405f, boolean z10) {
        setLayoutFrozen(false);
        m13493r0(abstractC9405f, true, z10);
        m13469e0(true);
        requestLayout();
        m14885A0();
        m14891I0();
    }

    /* JADX INFO: renamed from: H0 */
    public final void m14890H0() {
        RecyclerView.AbstractC9413n layoutManager = getLayoutManager();
        AbstractC10449r abstractC10449r = this.f37967m1;
        if (!(layoutManager instanceof GridLayoutManager) || abstractC10449r == null) {
            return;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
        if (abstractC10449r.getSpanCount() == gridLayoutManager.f33559i0 && gridLayoutManager.f33564n0 == abstractC10449r.getSpanSizeLookup()) {
            return;
        }
        abstractC10449r.setSpanCount(gridLayoutManager.f33559i0);
        gridLayoutManager.f33564n0 = abstractC10449r.getSpanSizeLookup();
    }

    /* JADX INFO: renamed from: I0 */
    public final void m14891I0() {
        ArrayList arrayList = this.f37973s1;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m13482l0((C21524b) it.next());
        }
        arrayList.clear();
        RecyclerView.AbstractC9405f adapter = getAdapter();
        if (adapter == null) {
            return;
        }
        for (C10387b c10387b : this.f37974t1) {
            if (adapter instanceof AbstractC10440p) {
                c10387b.getClass();
                List listM568l = C0354c.m568l(null);
                C19981l.m26525g(null, "requestHolderFactory");
                C19981l.m26525g(null, "errorHandler");
                new C21524b((AbstractC10440p) adapter, listM568l);
                throw null;
            }
            AbstractC10449r abstractC10449r = this.f37967m1;
            if (abstractC10449r != null) {
                c10387b.getClass();
                List listM568l2 = C0354c.m568l(null);
                C19981l.m26525g(null, "requestHolderFactory");
                C19981l.m26525g(null, "errorHandler");
                C10451s adapter2 = abstractC10449r.getAdapter();
                C19981l.m26524f(adapter2, "epoxyController.adapter");
                new C21524b(adapter2, listM568l2);
                throw null;
            }
        }
    }

    public final C10468v getSpacingDecorator() {
        return this.spacingDecorator;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        RecyclerView.AbstractC9405f<?> abstractC9405f = this.f37968n1;
        if (abstractC9405f != null) {
            mo14889G0(abstractC9405f, false);
        }
        m14885A0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Iterator it = this.f37973s1.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((ArrayDeque) ((C21524b) it.next()).f69795f.f54304a).iterator();
            while (it2.hasNext()) {
                ((InterfaceC21525c) it2.next()).clear();
            }
        }
        if (this.f37969o1) {
            int i10 = this.f37970p1;
            if (i10 > 0) {
                this.f37971q1 = true;
                postDelayed(this.f37972r1, i10);
            } else {
                RecyclerView.AbstractC9405f<?> adapter = getAdapter();
                if (adapter != null) {
                    mo14889G0(null, true);
                    this.f37968n1 = adapter;
                }
                if (C10410b.m14939a(getContext())) {
                    getRecycledViewPool().mo13608a();
                }
            }
        }
        if (C10410b.m14939a(getContext())) {
            getRecycledViewPool().mo13608a();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        m14890H0();
        super.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.AbstractC9405f<?> adapter) {
        super.setAdapter(adapter);
        m14885A0();
        m14891I0();
    }

    public final void setController(AbstractC10449r controller) {
        C19981l.m26525g(controller, "controller");
        this.f37967m1 = controller;
        setAdapter(controller.getAdapter());
        m14890H0();
    }

    public final void setControllerAndBuildModels(AbstractC10449r controller) {
        C19981l.m26525g(controller, "controller");
        controller.requestModelBuild();
        setController(controller);
    }

    public final void setDelayMsWhenRemovingAdapterOnDetach(int delayMsWhenRemovingAdapterOnDetach) {
        this.f37970p1 = delayMsWhenRemovingAdapterOnDetach;
    }

    public final void setItemSpacingDp(int dp) {
        setItemSpacingPx(m14887C0(dp));
    }

    public void setItemSpacingPx(int spacingPx) {
        C10468v c10468v = this.spacingDecorator;
        m13477i0(c10468v);
        c10468v.f38170a = spacingPx;
        if (spacingPx > 0) {
            m13472g(c10468v);
        }
    }

    public final void setItemSpacingRes(int itemSpacingRes) {
        setItemSpacingPx(m14888E0(itemSpacingRes));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.AbstractC9413n layout) {
        super.setLayoutManager(layout);
        m14890H0();
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams params) {
        C19981l.m26525g(params, "params");
        boolean z10 = getLayoutParams() == null;
        super.setLayoutParams(params);
        if (z10 && getLayoutManager() == null) {
            setLayoutManager(mo14886B0());
        }
    }

    public void setModels(List<? extends AbstractC10469w<?>> models) {
        C19981l.m26525g(models, "models");
        AbstractC10449r abstractC10449r = this.f37967m1;
        SimpleEpoxyController simpleEpoxyController = abstractC10449r instanceof SimpleEpoxyController ? (SimpleEpoxyController) abstractC10449r : null;
        if (simpleEpoxyController == null) {
            simpleEpoxyController = new SimpleEpoxyController();
            setController(simpleEpoxyController);
        }
        simpleEpoxyController.setModels(models);
    }

    public final void setRemoveAdapterWhenDetachedFromWindow(boolean removeAdapterWhenDetachedFromWindow) {
        this.f37969o1 = removeAdapterWhenDetachedFromWindow;
    }

    /* JADX INFO: renamed from: z0 */
    public void m14892z0() {
        AbstractC10449r abstractC10449r = this.f37967m1;
        if (abstractC10449r != null) {
            abstractC10449r.cancelPendingModelBuild();
        }
        this.f37967m1 = null;
        mo14889G0(null, true);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EpoxyRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        C19981l.m26525g(context, "context");
    }

    public /* synthetic */ EpoxyRecyclerView(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpoxyRecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C19981l.m26525g(context, "context");
        C10468v c10468v = new C10468v();
        c10468v.f38170a = 0;
        this.spacingDecorator = c10468v;
        this.f37969o1 = true;
        this.f37970p1 = 2000;
        this.f37972r1 = new RunnableC9027n(this, 1);
        this.f37973s1 = new ArrayList();
        this.f37974t1 = new ArrayList();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C22917a.f76548a, i10, 0);
            C19981l.m26524f(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…tyleAttr, 0\n            )");
            setItemSpacingPx(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
        mo14882D0();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, m26487d2 = {"Lcom/airbnb/epoxy/EpoxyRecyclerView$ModelBuilderCallbackController;", "Lcom/airbnb/epoxy/r;", "<init>", "()V", "", "buildModels", "Lcom/airbnb/epoxy/EpoxyRecyclerView$a;", "callback", "Lcom/airbnb/epoxy/EpoxyRecyclerView$a;", "getCallback", "()Lcom/airbnb/epoxy/EpoxyRecyclerView$a;", "setCallback", "(Lcom/airbnb/epoxy/EpoxyRecyclerView$a;)V", "epoxy-adapter_release"}, m26488k = 1, m26489mv = {1, 8, 0}, m26491xi = 48)
    public static final class ModelBuilderCallbackController extends AbstractC10449r {
        private InterfaceC10386a callback = new C10384a();

        @Override // com.airbnb.epoxy.AbstractC10449r
        public void buildModels() {
            this.callback.mo14893a(this);
        }

        public final InterfaceC10386a getCallback() {
            return this.callback;
        }

        public final void setCallback(InterfaceC10386a interfaceC10386a) {
            C19981l.m26525g(interfaceC10386a, "<set-?>");
            this.callback = interfaceC10386a;
        }

        /* JADX INFO: renamed from: com.airbnb.epoxy.EpoxyRecyclerView$ModelBuilderCallbackController$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C10384a implements InterfaceC10386a {
            @Override // com.airbnb.epoxy.EpoxyRecyclerView.InterfaceC10386a
            /* JADX INFO: renamed from: a */
            public final void mo14893a(AbstractC10449r abstractC10449r) {
            }
        }
    }
}
