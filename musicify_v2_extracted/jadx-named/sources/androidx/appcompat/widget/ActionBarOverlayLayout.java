package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.InterfaceC8610j;
import com.apple.android.music.R;
import com.google.android.exoplayer2.util.Log;
import java.util.WeakHashMap;
import p722k.C19630y;
import p771n2.C20728b;
import p784o.C20929h;
import p821q.InterfaceC21676D;
import p821q.InterfaceC21677E;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;
import p943x2.C24894p;
import p943x2.InterfaceC24892n;
import p943x2.InterfaceC24893o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC21676D, InterfaceC24892n, InterfaceC24893o {

    /* JADX INFO: renamed from: h0 */
    public static final int[] f29967h0 = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: i0 */
    public static final C24877V f29968i0;

    /* JADX INFO: renamed from: j0 */
    public static final Rect f29969j0;

    /* JADX INFO: renamed from: H */
    public final Rect f29970H;

    /* JADX INFO: renamed from: L */
    public final Rect f29971L;

    /* JADX INFO: renamed from: M */
    public final Rect f29972M;

    /* JADX INFO: renamed from: Q */
    public C24877V f29973Q;

    /* JADX INFO: renamed from: T */
    public C24877V f29974T;

    /* JADX INFO: renamed from: U */
    public C24877V f29975U;

    /* JADX INFO: renamed from: V */
    public C24877V f29976V;

    /* JADX INFO: renamed from: W */
    public InterfaceC8618d f29977W;

    /* JADX INFO: renamed from: a */
    public int f29978a;

    /* JADX INFO: renamed from: a0 */
    public OverScroller f29979a0;

    /* JADX INFO: renamed from: b */
    public int f29980b;

    /* JADX INFO: renamed from: b0 */
    public ViewPropertyAnimator f29981b0;

    /* JADX INFO: renamed from: c */
    public ContentFrameLayout f29982c;

    /* JADX INFO: renamed from: c0 */
    public final C8615a f29983c0;

    /* JADX INFO: renamed from: d */
    public ActionBarContainer f29984d;

    /* JADX INFO: renamed from: d0 */
    public final RunnableC8616b f29985d0;

    /* JADX INFO: renamed from: e */
    public InterfaceC21677E f29986e;

    /* JADX INFO: renamed from: e0 */
    public final RunnableC8617c f29987e0;

    /* JADX INFO: renamed from: f */
    public Drawable f29988f;

    /* JADX INFO: renamed from: f0 */
    public final C24894p f29989f0;

    /* JADX INFO: renamed from: g */
    public boolean f29990g;

    /* JADX INFO: renamed from: g0 */
    public final C8620f f29991g0;

    /* JADX INFO: renamed from: h */
    public boolean f29992h;

    /* JADX INFO: renamed from: j */
    public boolean f29993j;

    /* JADX INFO: renamed from: k */
    public boolean f29994k;

    /* JADX INFO: renamed from: l */
    public int f29995l;

    /* JADX INFO: renamed from: x */
    public int f29996x;

    /* JADX INFO: renamed from: y */
    public final Rect f29997y;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C8615a extends AnimatorListenerAdapter {
        public C8615a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f29981b0 = null;
            actionBarOverlayLayout.f29994k = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f29981b0 = null;
            actionBarOverlayLayout.f29994k = false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$b */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC8616b implements Runnable {
        public RunnableC8616b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.m11287q();
            actionBarOverlayLayout.f29981b0 = actionBarOverlayLayout.f29984d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f29983c0);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$c */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC8617c implements Runnable {
        public RunnableC8617c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.m11287q();
            actionBarOverlayLayout.f29981b0 = actionBarOverlayLayout.f29984d.animate().translationY(-actionBarOverlayLayout.f29984d.getHeight()).setListener(actionBarOverlayLayout.f29983c0);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8618d {
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8619e extends ViewGroup.MarginLayoutParams {
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8620f extends View {
        @Override // android.view.View
        public final int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    static {
        C24877V.d cVar = Build.VERSION.SDK_INT >= 34 ? new C24877V.c() : new C24877V.b();
        cVar.mo30989f(C20728b.m27294a(0, 1, 0, 1));
        f29968i0 = cVar.mo30985b();
        f29969j0 = new Rect();
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: p */
    public static boolean m11277p(View view, Rect rect, boolean z10) {
        boolean z11;
        C8619e c8619e = (C8619e) view.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) c8619e).leftMargin;
        int i11 = rect.left;
        if (i10 != i11) {
            ((ViewGroup.MarginLayoutParams) c8619e).leftMargin = i11;
            z11 = true;
        } else {
            z11 = false;
        }
        int i12 = ((ViewGroup.MarginLayoutParams) c8619e).topMargin;
        int i13 = rect.top;
        if (i12 != i13) {
            ((ViewGroup.MarginLayoutParams) c8619e).topMargin = i13;
            z11 = true;
        }
        int i14 = ((ViewGroup.MarginLayoutParams) c8619e).rightMargin;
        int i15 = rect.right;
        if (i14 != i15) {
            ((ViewGroup.MarginLayoutParams) c8619e).rightMargin = i15;
            z11 = true;
        }
        if (z10) {
            int i16 = ((ViewGroup.MarginLayoutParams) c8619e).bottomMargin;
            int i17 = rect.bottom;
            if (i16 != i17) {
                ((ViewGroup.MarginLayoutParams) c8619e).bottomMargin = i17;
                return true;
            }
        }
        return z11;
    }

    @Override // p821q.InterfaceC21676D
    /* JADX INFO: renamed from: a */
    public final boolean mo11278a() {
        m11289s();
        return this.f29986e.mo11358a();
    }

    @Override // p821q.InterfaceC21676D
    /* JADX INFO: renamed from: b */
    public final void mo11279b(C8606f c8606f, InterfaceC8610j.a aVar) {
        m11289s();
        this.f29986e.mo11359b(c8606f, aVar);
    }

    @Override // p821q.InterfaceC21676D
    /* JADX INFO: renamed from: c */
    public final boolean mo11280c() {
        m11289s();
        return this.f29986e.mo11360c();
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C8619e;
    }

    @Override // p821q.InterfaceC21676D
    /* JADX INFO: renamed from: d */
    public final boolean mo11281d() {
        m11289s();
        return this.f29986e.mo11361d();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f29988f != null) {
            if (this.f29984d.getVisibility() == 0) {
                translationY = (int) (this.f29984d.getTranslationY() + this.f29984d.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.f29988f.setBounds(0, translationY, getWidth(), this.f29988f.getIntrinsicHeight() + translationY);
            this.f29988f.draw(canvas);
        }
    }

    @Override // p821q.InterfaceC21676D
    /* JADX INFO: renamed from: e */
    public final boolean mo11282e() {
        m11289s();
        return this.f29986e.mo11362e();
    }

    @Override // p821q.InterfaceC21676D
    /* JADX INFO: renamed from: f */
    public final void mo11283f() {
        m11289s();
        this.f29986e.mo11363f();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // p821q.InterfaceC21676D
    /* JADX INFO: renamed from: g */
    public final boolean mo11284g() {
        m11289s();
        return this.f29986e.mo11364g();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C8619e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C8619e(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f29984d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C24894p c24894p = this.f29989f0;
        return c24894p.f84727b | c24894p.f84726a;
    }

    public CharSequence getTitle() {
        m11289s();
        return this.f29986e.getTitle();
    }

    @Override // p821q.InterfaceC21676D
    /* JADX INFO: renamed from: h */
    public final void mo11285h(int i10) {
        m11289s();
        if (i10 == 2) {
            this.f29986e.getClass();
        } else if (i10 == 5) {
            this.f29986e.getClass();
        } else {
            if (i10 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: i */
    public final void mo7161i(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: j */
    public final void mo7162j(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // p821q.InterfaceC21676D
    /* JADX INFO: renamed from: l */
    public final void mo11286l() {
        m11289s();
        this.f29986e.mo11370m();
    }

    @Override // p943x2.InterfaceC24893o
    /* JADX INFO: renamed from: m */
    public final void mo7164m(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        mo7165n(view, i10, i11, i12, i13, i14);
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: n */
    public final void mo7165n(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: o */
    public final boolean mo7166o(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        m11289s();
        C24877V c24877vM30978h = C24877V.m30978h(this, windowInsets);
        boolean zM11277p = m11277p(this.f29984d, new Rect(c24877vM30978h.m30980b(), c24877vM30978h.m30982d(), c24877vM30978h.m30981c(), c24877vM30978h.m30979a()), false);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        Rect rect = this.f29997y;
        C24861E.d.m30932a(this, c24877vM30978h, rect);
        int i10 = rect.left;
        int i11 = rect.top;
        int i12 = rect.right;
        int i13 = rect.bottom;
        C24877V.k kVar = c24877vM30978h.f84666a;
        C24877V c24877vMo31002n = kVar.mo31002n(i10, i11, i12, i13);
        this.f29973Q = c24877vMo31002n;
        boolean z10 = true;
        if (!this.f29974T.equals(c24877vMo31002n)) {
            this.f29974T = this.f29973Q;
            zM11277p = true;
        }
        Rect rect2 = this.f29970H;
        if (rect2.equals(rect)) {
            z10 = zM11277p;
        } else {
            rect2.set(rect);
        }
        if (z10) {
            requestLayout();
        }
        return kVar.mo31015a().f84666a.mo31012c().f84666a.mo31011b().m30984g();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m11288r(getContext());
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.c.m30931b(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m11287q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                C8619e c8619e = (C8619e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) c8619e).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) c8619e).topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:24:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d5  */
    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int measuredHeight;
        C24877V c24877v;
        C24877V.d bVar;
        m11289s();
        measureChildWithMargins(this.f29984d, i10, 0, i11, 0);
        C8619e c8619e = (C8619e) this.f29984d.getLayoutParams();
        int iMax = Math.max(0, this.f29984d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c8619e).leftMargin + ((ViewGroup.MarginLayoutParams) c8619e).rightMargin);
        int iMax2 = Math.max(0, this.f29984d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c8619e).topMargin + ((ViewGroup.MarginLayoutParams) c8619e).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f29984d.getMeasuredState());
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        boolean z10 = (getWindowSystemUiVisibility() & 256) != 0;
        if (z10) {
            measuredHeight = this.f29978a;
            if (this.f29992h && this.f29984d.getTabContainer() != null) {
                measuredHeight += this.f29978a;
            }
        } else {
            measuredHeight = this.f29984d.getVisibility() != 8 ? this.f29984d.getMeasuredHeight() : 0;
        }
        Rect rect = this.f29997y;
        Rect rect2 = this.f29971L;
        rect2.set(rect);
        this.f29975U = this.f29973Q;
        if (this.f29990g || z10) {
            C20728b c20728bM27294a = C20728b.m27294a(this.f29975U.m30980b(), this.f29975U.m30982d() + measuredHeight, this.f29975U.m30981c(), this.f29975U.m30979a());
            c24877v = this.f29975U;
            if (Build.VERSION.SDK_INT >= 34) {
                bVar = new C24877V.c(c24877v);
            } else {
                bVar = new C24877V.b(c24877v);
            }
            bVar.mo30989f(c20728bM27294a);
            this.f29975U = bVar.mo30985b();
        } else {
            C8620f c8620f = this.f29991g0;
            C24877V c24877v2 = f29968i0;
            Rect rect3 = this.f29972M;
            C24861E.d.m30932a(c8620f, c24877v2, rect3);
            if (rect3.equals(f29969j0)) {
                C20728b c20728bM27294a2 = C20728b.m27294a(this.f29975U.m30980b(), this.f29975U.m30982d() + measuredHeight, this.f29975U.m30981c(), this.f29975U.m30979a());
                c24877v = this.f29975U;
                if (Build.VERSION.SDK_INT >= 34) {
                    bVar = new C24877V.c(c24877v);
                } else {
                    bVar = new C24877V.b(c24877v);
                }
                bVar.mo30989f(c20728bM27294a2);
                this.f29975U = bVar.mo30985b();
            } else {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.f29975U = this.f29975U.f84666a.mo31002n(0, measuredHeight, 0, 0);
            }
        }
        m11277p(this.f29982c, rect2, true);
        if (!this.f29976V.equals(this.f29975U)) {
            C24877V c24877v3 = this.f29975U;
            this.f29976V = c24877v3;
            C24861E.m30918c(this.f29982c, c24877v3);
        }
        measureChildWithMargins(this.f29982c, i10, 0, i11, 0);
        C8619e c8619e2 = (C8619e) this.f29982c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f29982c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c8619e2).leftMargin + ((ViewGroup.MarginLayoutParams) c8619e2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f29982c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c8619e2).topMargin + ((ViewGroup.MarginLayoutParams) c8619e2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f29982c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i10, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f29993j || !z10) {
            return false;
        }
        this.f29979a0.fling(0, 0, 0, (int) f11, 0, 0, Integer.MIN_VALUE, Log.LOG_LEVEL_OFF);
        if (this.f29979a0.getFinalY() > this.f29984d.getHeight()) {
            m11287q();
            this.f29987e0.run();
        } else {
            m11287q();
            this.f29985d0.run();
        }
        this.f29994k = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f29995l + i11;
        this.f29995l = i14;
        setActionBarHideOffset(i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        C19630y c19630y;
        C20929h c20929h;
        this.f29989f0.f84726a = i10;
        this.f29995l = getActionBarHideOffset();
        m11287q();
        InterfaceC8618d interfaceC8618d = this.f29977W;
        if (interfaceC8618d == null || (c20929h = (c19630y = (C19630y) interfaceC8618d).f63317s) == null) {
            return;
        }
        c20929h.m27511a();
        c19630y.f63317s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.f29984d.getVisibility() != 0) {
            return false;
        }
        return this.f29993j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f29993j || this.f29994k) {
            return;
        }
        if (this.f29995l <= this.f29984d.getHeight()) {
            m11287q();
            postDelayed(this.f29985d0, 600L);
        } else {
            m11287q();
            postDelayed(this.f29987e0, 600L);
        }
    }

    @Override // android.view.View
    @Deprecated
    public final void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        m11289s();
        int i11 = this.f29996x ^ i10;
        this.f29996x = i10;
        boolean z10 = (i10 & 4) == 0;
        boolean z11 = (i10 & 256) != 0;
        InterfaceC8618d interfaceC8618d = this.f29977W;
        if (interfaceC8618d != null) {
            C19630y c19630y = (C19630y) interfaceC8618d;
            c19630y.f63313o = !z11;
            if (z10 || !z11) {
                if (c19630y.f63314p) {
                    c19630y.f63314p = false;
                    c19630y.m26177C(true);
                }
            } else if (!c19630y.f63314p) {
                c19630y.f63314p = true;
                c19630y.m26177C(true);
            }
        }
        if ((i11 & 256) == 0 || this.f29977W == null) {
            return;
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.c.m30931b(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f29980b = i10;
        InterfaceC8618d interfaceC8618d = this.f29977W;
        if (interfaceC8618d != null) {
            ((C19630y) interfaceC8618d).f63312n = i10;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m11287q() {
        removeCallbacks(this.f29985d0);
        removeCallbacks(this.f29987e0);
        ViewPropertyAnimator viewPropertyAnimator = this.f29981b0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m11288r(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f29967h0);
        this.f29978a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f29988f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f29979a0 = new OverScroller(context);
    }

    /* JADX INFO: renamed from: s */
    public final void m11289s() {
        InterfaceC21677E wrapper;
        if (this.f29982c == null) {
            this.f29982c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f29984d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof InterfaceC21677E) {
                wrapper = (InterfaceC21677E) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f29986e = wrapper;
        }
    }

    public void setActionBarHideOffset(int i10) {
        m11287q();
        this.f29984d.setTranslationY(-Math.max(0, Math.min(i10, this.f29984d.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC8618d interfaceC8618d) {
        this.f29977W = interfaceC8618d;
        if (getWindowToken() != null) {
            ((C19630y) this.f29977W).f63312n = this.f29980b;
            int i10 = this.f29996x;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                C24861E.c.m30931b(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f29992h = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f29993j) {
            this.f29993j = z10;
            if (z10) {
                return;
            }
            m11287q();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i10) {
        m11289s();
        this.f29986e.setIcon(i10);
    }

    public void setLogo(int i10) {
        m11289s();
        this.f29986e.mo11372o(i10);
    }

    public void setOverlayMode(boolean z10) {
        this.f29990g = z10;
    }

    @Override // p821q.InterfaceC21676D
    public void setWindowCallback(Window.Callback callback) {
        m11289s();
        this.f29986e.setWindowCallback(callback);
    }

    @Override // p821q.InterfaceC21676D
    public void setWindowTitle(CharSequence charSequence) {
        m11289s();
        this.f29986e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29980b = 0;
        this.f29997y = new Rect();
        this.f29970H = new Rect();
        this.f29971L = new Rect();
        this.f29972M = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        C24877V c24877v = C24877V.f84665b;
        this.f29973Q = c24877v;
        this.f29974T = c24877v;
        this.f29975U = c24877v;
        this.f29976V = c24877v;
        this.f29983c0 = new C8615a();
        this.f29985d0 = new RunnableC8616b();
        this.f29987e0 = new RunnableC8617c();
        m11288r(context);
        this.f29989f0 = new C24894p();
        C8620f c8620f = new C8620f(context);
        c8620f.setWillNotDraw(true);
        this.f29991g0 = c8620f;
        addView(c8620f);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C8619e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        m11289s();
        this.f29986e.setIcon(drawable);
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: k */
    public final void mo7163k(View view, int i10, int i11, int[] iArr, int i12) {
    }
}
