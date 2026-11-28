package p312p1;

import F2.b;
import N5.b0;
import Nj.C1699g;
import Nj.C1708k0;
import Oj.d;
import Oj.f;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.h;
import androidx.compose.ui.platform.j;
import com.apple.android.music.R;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p291o1.q0;
import p308oi.a;
import p308oi.p;
import p506z0.AbstractC7007x;
import p506z0.InterfaceC6988n;
import p506z0.U0;

/* JADX INFO: renamed from: p1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010!\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u000eR$\u0010'\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b#\u0010$\u0012\u0004\b%\u0010&R0\u0010.\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00138\u0006@FX\u0087\u000e¢\u0006\u0018\n\u0004\b(\u0010)\u0012\u0004\b-\u0010&\u001a\u0004\b*\u0010+\"\u0004\b,\u0010\u0016R\u0014\u00100\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b/\u0010+R$\u00106\u001a\u0002012\u0006\u0010\u0018\u001a\u0002018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0011\u00108\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b7\u0010+¨\u00069"}, d2 = {"Lp1/a;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lz0/x;", "parent", "", "setParentCompositionContext", "(Lz0/x;)V", "Lp1/i1;", "strategy", "setViewCompositionStrategy", "(Lp1/i1;)V", "", "isTransitionGroup", "setTransitionGroup", "(Z)V", "Landroid/os/IBinder;", "value", "b", "Landroid/os/IBinder;", "setPreviousAttachedWindowToken", "(Landroid/os/IBinder;)V", "previousAttachedWindowToken", "d", "Lz0/x;", "setParentContext", "parentContext", "Lkotlin/Function0;", "e", "Loi/a;", "getDisposeViewCompositionStrategy$annotations", "()V", "disposeViewCompositionStrategy", "f", "Z", "getShowLayoutBounds", "()Z", "setShowLayoutBounds", "getShowLayoutBounds$annotations", "showLayoutBounds", "getShouldCreateCompositionOnAttachedToWindow", "shouldCreateCompositionOnAttachedToWindow", "Lp1/b0;", "getAutoClearFocusBehavior-4UtRPd4", "()I", "setAutoClearFocusBehavior-17tfJxM", "(I)V", "autoClearFocusBehavior", "getHasComposition", "hasComposition", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AbstractC5643a extends ViewGroup {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f67873j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<AbstractC7007x> f67874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public IBinder previousAttachedWindowToken;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f67876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public AbstractC7007x parentContext;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public a<Unit> disposeViewCompositionStrategy;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean showLayoutBounds;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f67880g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f67881h;

    /* JADX INFO: renamed from: p1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0794a extends n implements p<InterfaceC6988n, Integer, Unit> {
        public C0794a() {
            super(2);
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                AbstractC5643a.this.a(interfaceC6988n2, 0);
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    public AbstractC5643a(Context context) {
        this(context, null, 6, 0);
    }

    private final void setParentContext(AbstractC7007x abstractC7007x) {
        if (this.parentContext != abstractC7007x) {
            this.parentContext = abstractC7007x;
            if (abstractC7007x != null) {
                this.f67874a = null;
            }
            h hVar = this.f67876c;
            if (hVar != null) {
                hVar.dispose();
                this.f67876c = null;
                if (isAttachedToWindow()) {
                    e();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.previousAttachedWindowToken != iBinder) {
            this.previousAttachedWindowToken = iBinder;
            this.f67874a = null;
        }
    }

    public abstract void a(InterfaceC6988n interfaceC6988n, int i10);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        b();
        return super.addViewInLayout(view, i10, layoutParams);
    }

    public final void b() {
        if (this.f67880g) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void c() {
        if (this.parentContext == null && !isAttachedToWindow()) {
            throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
        }
        e();
    }

    public final void d() {
        h hVar = this.f67876c;
        if (hVar != null) {
            hVar.dispose();
        }
        this.f67876c = null;
        requestLayout();
    }

    public final void e() {
        if (this.f67876c == null) {
            try {
                this.f67880g = true;
                this.f67876c = j.a(this, i(), new H0.h(-656146368, new C0794a(), true));
            } finally {
                this.f67880g = false;
            }
        }
    }

    public void g(boolean z10, int i10, int i11, int i12, int i13) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i12 - i10) - getPaddingRight(), (i13 - i11) - getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: getAutoClearFocusBehavior-4UtRPd4, reason: not valid java name */
    public final int m571getAutoClearFocusBehavior4UtRPd4() {
        Object tag = getTag(R.id.auto_clear_focus_behavior_tag);
        C5647b0 c5647b0 = tag instanceof C5647b0 ? (C5647b0) tag : null;
        if (c5647b0 != null) {
            return c5647b0.f67885a;
        }
        return 1;
    }

    public final boolean getHasComposition() {
        return this.f67876c != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.showLayoutBounds;
    }

    public void h(int i10, int i11) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i10, i11);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i10)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i11) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i11)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    public final AbstractC7007x i() {
        U0 u0A;
        AbstractC7007x abstractC7007xB = this.parentContext;
        if (abstractC7007xB == null) {
            abstractC7007xB = C1.b(this);
            if (abstractC7007xB == null) {
                Object parent = getParent();
                while (abstractC7007xB == null && (parent instanceof View)) {
                    View view = (View) parent;
                    abstractC7007xB = C1.b(view);
                    parent = b0.f(view);
                }
            }
            if (abstractC7007xB != null) {
                AbstractC7007x abstractC7007x = (!(abstractC7007xB instanceof U0) || ((U0.d) ((U0) abstractC7007xB).f85949v.getValue()).compareTo(U0.d.ShuttingDown) > 0) ? abstractC7007xB : null;
                if (abstractC7007x != null) {
                    this.f67874a = new WeakReference<>(abstractC7007x);
                }
            } else {
                abstractC7007xB = null;
            }
            if (abstractC7007xB == null) {
                WeakReference<AbstractC7007x> weakReference = this.f67874a;
                if (weakReference == null || (abstractC7007xB = weakReference.get()) == null || ((abstractC7007xB instanceof U0) && ((U0.d) ((U0) abstractC7007xB).f85949v.getValue()).compareTo(U0.d.ShuttingDown) <= 0)) {
                    abstractC7007xB = null;
                }
                if (abstractC7007xB == null) {
                    if (!isAttachedToWindow()) {
                        p234l1.a.b("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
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
                    AbstractC7007x abstractC7007xB2 = C1.b(view2);
                    if (abstractC7007xB2 == null) {
                        u0A = x1.f68056a.get().a(view2);
                        view2.setTag(R.id.androidx_compose_ui_view_composition_context, u0A);
                        C1708k0 c1708k0 = C1708k0.f13636a;
                        Handler handler = view2.getHandler();
                        int i10 = f.f15195a;
                        view2.addOnAttachStateChangeListener(new v1(C1699g.c(c1708k0, new d(handler, "windowRecomposer cleanup", false).f15194e, null, new w1(u0A, view2, null), 2)));
                    } else {
                        if (!(abstractC7007xB2 instanceof U0)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                        }
                        u0A = (U0) abstractC7007xB2;
                    }
                    U0 u9 = ((U0.d) u0A.f85949v.getValue()).compareTo(U0.d.ShuttingDown) > 0 ? u0A : null;
                    if (u9 != null) {
                        this.f67874a = new WeakReference<>(u9);
                    }
                    return u0A;
                }
            }
        }
        return abstractC7007xB;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.f67881h || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            e();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        g(z10, i10, i11, i12, i13);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        e();
        h(i10, i11);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i10);
        }
    }

    /* JADX INFO: renamed from: setAutoClearFocusBehavior-17tfJxM, reason: not valid java name */
    public final void m572setAutoClearFocusBehavior17tfJxM(int i10) {
        setTag(R.id.auto_clear_focus_behavior_tag, new C5647b0(i10));
    }

    public final void setParentCompositionContext(AbstractC7007x parent) {
        setParentContext(parent);
    }

    public final void setShowLayoutBounds(boolean z10) {
        this.showLayoutBounds = z10;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((q0) childAt).setShowLayoutBounds(z10);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean isTransitionGroup) {
        super.setTransitionGroup(isTransitionGroup);
        this.f67881h = true;
    }

    public final void setViewCompositionStrategy(i1 strategy) {
        a<Unit> aVar = this.disposeViewCompositionStrategy;
        if (aVar != null) {
            aVar.invoke();
        }
        this.disposeViewCompositionStrategy = strategy.a(this);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public AbstractC5643a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, p1.j1] */
    public AbstractC5643a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        l1 l1Var = new l1(this);
        addOnAttachStateChangeListener(l1Var);
        ?? r10 = new b() { // from class: p1.j1
            @Override // F2.b
            public final void a() {
                this.f67943a.d();
            }
        };
        F2.a.h(this).f3703a.add((b) r10);
        this.disposeViewCompositionStrategy = new k1(this, l1Var, r10);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10) {
        b();
        super.addView(view, i10);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        b();
        return super.addViewInLayout(view, i10, layoutParams, z10);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, int i11) {
        b();
        super.addView(view, i10, i11);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, i10, layoutParams);
    }

    public /* synthetic */ AbstractC5643a(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
