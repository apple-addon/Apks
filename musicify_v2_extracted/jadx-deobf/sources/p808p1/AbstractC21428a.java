package p808p1;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p555ui.platform.C8831h;
import androidx.compose.p555ui.platform.C8833j;
import com.apple.android.music.R;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p111F2.C1236a;
import p111F2.InterfaceC1237b;
import p151H0.C1852h;
import p279N5.C3874b0;
import p292Nj.C4101g;
import p292Nj.C4110k0;
import p313Oj.C4537d;
import p313Oj.C4539f;
import p741l1.C20115a;
import p786o1.InterfaceC21021q0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.AbstractC25634x;
import p984z0.C25554U0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: p1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010!\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u000eR$\u0010'\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b#\u0010$\u0012\u0004\b%\u0010&R0\u0010.\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00138\u0006@FX\u0087\u000e¢\u0006\u0018\n\u0004\b(\u0010)\u0012\u0004\b-\u0010&\u001a\u0004\b*\u0010+\"\u0004\b,\u0010\u0016R\u0014\u00100\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b/\u0010+R$\u00106\u001a\u0002012\u0006\u0010\u0018\u001a\u0002018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0011\u00108\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b7\u0010+¨\u00069"}, m26487d2 = {"Lp1/a;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lz0/x;", "parent", "", "setParentCompositionContext", "(Lz0/x;)V", "Lp1/i1;", "strategy", "setViewCompositionStrategy", "(Lp1/i1;)V", "", "isTransitionGroup", "setTransitionGroup", "(Z)V", "Landroid/os/IBinder;", "value", "b", "Landroid/os/IBinder;", "setPreviousAttachedWindowToken", "(Landroid/os/IBinder;)V", "previousAttachedWindowToken", "d", "Lz0/x;", "setParentContext", "parentContext", "Lkotlin/Function0;", "e", "Loi/a;", "getDisposeViewCompositionStrategy$annotations", "()V", "disposeViewCompositionStrategy", "f", "Z", "getShowLayoutBounds", "()Z", "setShowLayoutBounds", "getShowLayoutBounds$annotations", "showLayoutBounds", "getShouldCreateCompositionOnAttachedToWindow", "shouldCreateCompositionOnAttachedToWindow", "Lp1/b0;", "getAutoClearFocusBehavior-4UtRPd4", "()I", "setAutoClearFocusBehavior-17tfJxM", "(I)V", "autoClearFocusBehavior", "getHasComposition", "hasComposition", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public abstract class AbstractC21428a extends ViewGroup {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f69558j = 0;

    /* JADX INFO: renamed from: a */
    public WeakReference<AbstractC25634x> f69559a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public IBinder previousAttachedWindowToken;

    /* JADX INFO: renamed from: c */
    public C8831h f69561c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public AbstractC25634x parentContext;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public InterfaceC21222a<Unit> disposeViewCompositionStrategy;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean showLayoutBounds;

    /* JADX INFO: renamed from: g */
    public boolean f69565g;

    /* JADX INFO: renamed from: h */
    public boolean f69566h;

    /* JADX INFO: renamed from: p1.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public a() {
            super(2);
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                AbstractC21428a.this.mo8275a(interfaceC25604n2, 0);
            } else {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }

    public AbstractC21428a(Context context) {
        this(context, null, 6, 0);
    }

    private final void setParentContext(AbstractC25634x abstractC25634x) {
        if (this.parentContext != abstractC25634x) {
            this.parentContext = abstractC25634x;
            if (abstractC25634x != null) {
                this.f69559a = null;
            }
            C8831h c8831h = this.f69561c;
            if (c8831h != null) {
                c8831h.dispose();
                this.f69561c = null;
                if (isAttachedToWindow()) {
                    m28174e();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.previousAttachedWindowToken != iBinder) {
            this.previousAttachedWindowToken = iBinder;
            this.f69559a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo8275a(InterfaceC25604n interfaceC25604n, int i10);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        m28171b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        m28171b();
        return super.addViewInLayout(view, i10, layoutParams);
    }

    /* JADX INFO: renamed from: b */
    public final void m28171b() {
        if (this.f69565g) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    /* JADX INFO: renamed from: c */
    public final void m28172c() {
        if (this.parentContext == null && !isAttachedToWindow()) {
            throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
        }
        m28174e();
    }

    /* JADX INFO: renamed from: d */
    public final void m28173d() {
        C8831h c8831h = this.f69561c;
        if (c8831h != null) {
            c8831h.dispose();
        }
        this.f69561c = null;
        requestLayout();
    }

    /* JADX INFO: renamed from: e */
    public final void m28174e() {
        if (this.f69561c == null) {
            try {
                this.f69565g = true;
                this.f69561c = C8833j.m11529a(this, m28175i(), new C1852h(-656146368, new a(), true));
            } finally {
                this.f69565g = false;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void mo8276g(boolean z10, int i10, int i11, int i12, int i13) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i12 - i10) - getPaddingRight(), (i13 - i11) - getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: getAutoClearFocusBehavior-4UtRPd4, reason: not valid java name */
    public final int m32873getAutoClearFocusBehavior4UtRPd4() {
        Object tag = getTag(R.id.auto_clear_focus_behavior_tag);
        C21432b0 c21432b0 = tag instanceof C21432b0 ? (C21432b0) tag : null;
        if (c21432b0 != null) {
            return c21432b0.f69570a;
        }
        return 1;
    }

    public final boolean getHasComposition() {
        return this.f69561c != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.showLayoutBounds;
    }

    /* JADX INFO: renamed from: h */
    public void mo8277h(int i10, int i11) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i10, i11);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i10)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i11) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i11)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC25634x m28175i() {
        C25554U0 c25554u0Mo28196a;
        AbstractC25634x abstractC25634xM28145b = this.parentContext;
        if (abstractC25634xM28145b == null) {
            abstractC25634xM28145b = C21382C1.m28145b(this);
            if (abstractC25634xM28145b == null) {
                Object parent = getParent();
                while (abstractC25634xM28145b == null && (parent instanceof View)) {
                    View view = (View) parent;
                    abstractC25634xM28145b = C21382C1.m28145b(view);
                    parent = C3874b0.m5961f(view);
                }
            }
            if (abstractC25634xM28145b != null) {
                AbstractC25634x abstractC25634x = (!(abstractC25634xM28145b instanceof C25554U0) || ((C25554U0.d) ((C25554U0) abstractC25634xM28145b).f87856v.getValue()).compareTo(C25554U0.d.ShuttingDown) > 0) ? abstractC25634xM28145b : null;
                if (abstractC25634x != null) {
                    this.f69559a = new WeakReference<>(abstractC25634x);
                }
            } else {
                abstractC25634xM28145b = null;
            }
            if (abstractC25634xM28145b == null) {
                WeakReference<AbstractC25634x> weakReference = this.f69559a;
                if (weakReference == null || (abstractC25634xM28145b = weakReference.get()) == null || ((abstractC25634xM28145b instanceof C25554U0) && ((C25554U0.d) ((C25554U0) abstractC25634xM28145b).f87856v.getValue()).compareTo(C25554U0.d.ShuttingDown) <= 0)) {
                    abstractC25634xM28145b = null;
                }
                if (abstractC25634xM28145b == null) {
                    if (!isAttachedToWindow()) {
                        C20115a.m26657b("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                    }
                    Object parent2 = getParent();
                    View view2 = this;
                    while (parent2 instanceof View) {
                        View view3 = (View) parent2;
                        if (view3.getId() == 16908290) {
                            break;
                        }
                        view2 = view3;
                        parent2 = view3.getParent();
                    }
                    AbstractC25634x abstractC25634xM28145b2 = C21382C1.m28145b(view2);
                    if (abstractC25634xM28145b2 == null) {
                        c25554u0Mo28196a = C21499x1.f69743a.get().mo28196a(view2);
                        view2.setTag(R.id.androidx_compose_ui_view_composition_context, c25554u0Mo28196a);
                        C4110k0 c4110k0 = C4110k0.f13810a;
                        Handler handler = view2.getHandler();
                        int i10 = C4539f.f15384a;
                        view2.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC21493v1(C4101g.m6221c(c4110k0, new C4537d(handler, "windowRecomposer cleanup", false).f15383e, null, new C21496w1(c25554u0Mo28196a, view2, null), 2)));
                    } else {
                        if (!(abstractC25634xM28145b2 instanceof C25554U0)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                        }
                        c25554u0Mo28196a = (C25554U0) abstractC25634xM28145b2;
                    }
                    C25554U0 c25554u0 = ((C25554U0.d) c25554u0Mo28196a.f87856v.getValue()).compareTo(C25554U0.d.ShuttingDown) > 0 ? c25554u0Mo28196a : null;
                    if (c25554u0 != null) {
                        this.f69559a = new WeakReference<>(c25554u0);
                    }
                    return c25554u0Mo28196a;
                }
            }
        }
        return abstractC25634xM28145b;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.f69566h || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            m28174e();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        mo8276g(z10, i10, i11, i12, i13);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        m28174e();
        mo8277h(i10, i11);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i10);
        }
    }

    /* JADX INFO: renamed from: setAutoClearFocusBehavior-17tfJxM, reason: not valid java name */
    public final void m32874setAutoClearFocusBehavior17tfJxM(int i10) {
        setTag(R.id.auto_clear_focus_behavior_tag, new C21432b0(i10));
    }

    public final void setParentCompositionContext(AbstractC25634x parent) {
        setParentContext(parent);
    }

    public final void setShowLayoutBounds(boolean z10) {
        this.showLayoutBounds = z10;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((InterfaceC21021q0) childAt).setShowLayoutBounds(z10);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean isTransitionGroup) {
        super.setTransitionGroup(isTransitionGroup);
        this.f69566h = true;
    }

    public final void setViewCompositionStrategy(InterfaceC21454i1 strategy) {
        InterfaceC21222a<Unit> interfaceC21222a = this.disposeViewCompositionStrategy;
        if (interfaceC21222a != null) {
            interfaceC21222a.invoke();
        }
        this.disposeViewCompositionStrategy = strategy.mo28191a(this);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public AbstractC21428a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, p1.j1] */
    public AbstractC21428a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        ViewOnAttachStateChangeListenerC21463l1 viewOnAttachStateChangeListenerC21463l1 = new ViewOnAttachStateChangeListenerC21463l1(this);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC21463l1);
        ?? r10 = new InterfaceC1237b() { // from class: p1.j1
            @Override // p111F2.InterfaceC1237b
            /* JADX INFO: renamed from: a */
            public final void mo2164a() {
                this.f69628a.m28173d();
            }
        };
        C1236a.m2156h(this).f3713a.add((InterfaceC1237b) r10);
        this.disposeViewCompositionStrategy = new C21460k1(this, viewOnAttachStateChangeListenerC21463l1, r10);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10) {
        m28171b();
        super.addView(view, i10);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        m28171b();
        return super.addViewInLayout(view, i10, layoutParams, z10);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, int i11) {
        m28171b();
        super.addView(view, i10, i11);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m28171b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        m28171b();
        super.addView(view, i10, layoutParams);
    }

    public /* synthetic */ AbstractC21428a(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
