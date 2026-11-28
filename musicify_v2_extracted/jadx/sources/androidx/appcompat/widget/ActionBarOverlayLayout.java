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
import androidx.appcompat.view.menu.j;
import com.apple.android.music.R;
import com.google.android.exoplayer2.util.Log;
import java.util.WeakHashMap;
import p212k.y;
import p289o.h;
import p330q.D;
import p330q.E;
import p468x2.C6772p;
import p468x2.InterfaceC6770n;
import p468x2.InterfaceC6771o;
import p468x2.Q;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements D, InterfaceC6770n, InterfaceC6771o {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final int[] f29538h0 = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final V f29539i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final Rect f29540j0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Rect f29541H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final Rect f29542L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final Rect f29543M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public V f29544Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public V f29545T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public V f29546U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public V f29547V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public d f29548W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29549a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public OverScroller f29550a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29551b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public ViewPropertyAnimator f29552b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ContentFrameLayout f29553c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final a f29554c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f29555d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final b f29556d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public E f29557e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final c f29558e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f29559f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final C6772p f29560f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f29561g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final f f29562g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29563h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f29564j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f29565k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f29566x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Rect f29567y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f29552b0 = null;
            actionBarOverlayLayout.f29565k = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f29552b0 = null;
            actionBarOverlayLayout.f29565k = false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.q();
            actionBarOverlayLayout.f29552b0 = actionBarOverlayLayout.f29555d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f29554c0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.q();
            actionBarOverlayLayout.f29552b0 = actionBarOverlayLayout.f29555d.animate().translationY(-actionBarOverlayLayout.f29555d.getHeight()).setListener(actionBarOverlayLayout.f29554c0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends ViewGroup.MarginLayoutParams {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends View {
        @Override // android.view.View
        public final int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    static {
        V.d cVar = Build.VERSION.SDK_INT >= 34 ? new V.c() : new V.b();
        cVar.f(p272n2.b.a(0, 1, 0, 1));
        f29539i0 = cVar.b();
        f29540j0 = new Rect();
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    public static boolean p(View view, Rect rect, boolean z10) {
        boolean z11;
        e eVar = (e) view.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
        int i11 = rect.left;
        if (i10 != i11) {
            ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i11;
            z11 = true;
        } else {
            z11 = false;
        }
        int i12 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        int i13 = rect.top;
        if (i12 != i13) {
            ((ViewGroup.MarginLayoutParams) eVar).topMargin = i13;
            z11 = true;
        }
        int i14 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
        int i15 = rect.right;
        if (i14 != i15) {
            ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i15;
            z11 = true;
        }
        if (z10) {
            int i16 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i17 = rect.bottom;
            if (i16 != i17) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i17;
                return true;
            }
        }
        return z11;
    }

    @Override // p330q.D
    public final boolean a() {
        s();
        return this.f29557e.a();
    }

    @Override // p330q.D
    public final void b(androidx.appcompat.view.menu.f fVar, j.a aVar) {
        s();
        this.f29557e.b(fVar, aVar);
    }

    @Override // p330q.D
    public final boolean c() {
        s();
        return this.f29557e.c();
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // p330q.D
    public final boolean d() {
        s();
        return this.f29557e.d();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f29559f != null) {
            if (this.f29555d.getVisibility() == 0) {
                translationY = (int) (this.f29555d.getTranslationY() + this.f29555d.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.f29559f.setBounds(0, translationY, getWidth(), this.f29559f.getIntrinsicHeight() + translationY);
            this.f29559f.draw(canvas);
        }
    }

    @Override // p330q.D
    public final boolean e() {
        s();
        return this.f29557e.e();
    }

    @Override // p330q.D
    public final void f() {
        s();
        this.f29557e.f();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // p330q.D
    public final boolean g() {
        s();
        return this.f29557e.g();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f29555d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C6772p c6772p = this.f29560f0;
        return c6772p.f82878b | c6772p.f82877a;
    }

    public CharSequence getTitle() {
        s();
        return this.f29557e.getTitle();
    }

    @Override // p330q.D
    public final void h(int i10) {
        s();
        if (i10 == 2) {
            this.f29557e.getClass();
        } else if (i10 == 5) {
            this.f29557e.getClass();
        } else {
            if (i10 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // p468x2.InterfaceC6770n
    public final void i(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // p468x2.InterfaceC6770n
    public final void j(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // p330q.D
    public final void l() {
        s();
        this.f29557e.m();
    }

    @Override // p468x2.InterfaceC6771o
    public final void m(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        n(view, i10, i11, i12, i13, i14);
    }

    @Override // p468x2.InterfaceC6770n
    public final void n(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    @Override // p468x2.InterfaceC6770n
    public final boolean o(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        s();
        V vH = V.h(this, windowInsets);
        boolean zP = p(this.f29555d, new Rect(vH.b(), vH.d(), vH.c(), vH.a()), false);
        WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
        Rect rect = this.f29567y;
        x2.E.d.a(this, vH, rect);
        int i10 = rect.left;
        int i11 = rect.top;
        int i12 = rect.right;
        int i13 = rect.bottom;
        V.k kVar = vH.f82818a;
        V vN = kVar.n(i10, i11, i12, i13);
        this.f29544Q = vN;
        boolean z10 = true;
        if (!this.f29545T.equals(vN)) {
            this.f29545T = this.f29544Q;
            zP = true;
        }
        Rect rect2 = this.f29541H;
        if (rect2.equals(rect)) {
            z10 = zP;
        } else {
            rect2.set(rect);
        }
        if (z10) {
            requestLayout();
        }
        return kVar.a().f82818a.c().f82818a.b().g();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        r(getContext());
        WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
        x2.E.c.b(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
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
        V v9;
        V.d bVar;
        s();
        measureChildWithMargins(this.f29555d, i10, 0, i11, 0);
        e eVar = (e) this.f29555d.getLayoutParams();
        int iMax = Math.max(0, this.f29555d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f29555d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f29555d.getMeasuredState());
        WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
        boolean z10 = (getWindowSystemUiVisibility() & 256) != 0;
        if (z10) {
            measuredHeight = this.f29549a;
            if (this.f29563h && this.f29555d.getTabContainer() != null) {
                measuredHeight += this.f29549a;
            }
        } else {
            measuredHeight = this.f29555d.getVisibility() != 8 ? this.f29555d.getMeasuredHeight() : 0;
        }
        Rect rect = this.f29567y;
        Rect rect2 = this.f29542L;
        rect2.set(rect);
        this.f29546U = this.f29544Q;
        if (this.f29561g || z10) {
            p272n2.b bVarA = p272n2.b.a(this.f29546U.b(), this.f29546U.d() + measuredHeight, this.f29546U.c(), this.f29546U.a());
            v9 = this.f29546U;
            if (Build.VERSION.SDK_INT >= 34) {
                bVar = new V.c(v9);
            } else {
                bVar = new V.b(v9);
            }
            bVar.f(bVarA);
            this.f29546U = bVar.b();
        } else {
            f fVar = this.f29562g0;
            V v10 = f29539i0;
            Rect rect3 = this.f29543M;
            x2.E.d.a(fVar, v10, rect3);
            if (rect3.equals(f29540j0)) {
                p272n2.b bVarA2 = p272n2.b.a(this.f29546U.b(), this.f29546U.d() + measuredHeight, this.f29546U.c(), this.f29546U.a());
                v9 = this.f29546U;
                if (Build.VERSION.SDK_INT >= 34) {
                    bVar = new V.c(v9);
                } else {
                    bVar = new V.b(v9);
                }
                bVar.f(bVarA2);
                this.f29546U = bVar.b();
            } else {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.f29546U = this.f29546U.f82818a.n(0, measuredHeight, 0, 0);
            }
        }
        p(this.f29553c, rect2, true);
        if (!this.f29547V.equals(this.f29546U)) {
            V v11 = this.f29546U;
            this.f29547V = v11;
            p468x2.E.c(this.f29553c, v11);
        }
        measureChildWithMargins(this.f29553c, i10, 0, i11, 0);
        e eVar2 = (e) this.f29553c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f29553c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f29553c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f29553c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i10, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f29564j || !z10) {
            return false;
        }
        this.f29550a0.fling(0, 0, 0, (int) f11, 0, 0, Integer.MIN_VALUE, Log.LOG_LEVEL_OFF);
        if (this.f29550a0.getFinalY() > this.f29555d.getHeight()) {
            q();
            this.f29558e0.run();
        } else {
            q();
            this.f29556d0.run();
        }
        this.f29565k = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.l + i11;
        this.l = i14;
        setActionBarHideOffset(i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        y yVar;
        h hVar;
        this.f29560f0.f82877a = i10;
        this.l = getActionBarHideOffset();
        q();
        d dVar = this.f29548W;
        if (dVar == null || (hVar = (yVar = (y) dVar).f61716s) == null) {
            return;
        }
        hVar.a();
        yVar.f61716s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.f29555d.getVisibility() != 0) {
            return false;
        }
        return this.f29564j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f29564j || this.f29565k) {
            return;
        }
        if (this.l <= this.f29555d.getHeight()) {
            q();
            postDelayed(this.f29556d0, 600L);
        } else {
            q();
            postDelayed(this.f29558e0, 600L);
        }
    }

    @Override // android.view.View
    @Deprecated
    public final void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        s();
        int i11 = this.f29566x ^ i10;
        this.f29566x = i10;
        boolean z10 = (i10 & 4) == 0;
        boolean z11 = (i10 & 256) != 0;
        d dVar = this.f29548W;
        if (dVar != null) {
            y yVar = (y) dVar;
            yVar.f61712o = !z11;
            if (z10 || !z11) {
                if (yVar.f61713p) {
                    yVar.f61713p = false;
                    yVar.C(true);
                }
            } else if (!yVar.f61713p) {
                yVar.f61713p = true;
                yVar.C(true);
            }
        }
        if ((i11 & 256) == 0 || this.f29548W == null) {
            return;
        }
        WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
        x2.E.c.b(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f29551b = i10;
        d dVar = this.f29548W;
        if (dVar != null) {
            ((y) dVar).f61711n = i10;
        }
    }

    public final void q() {
        removeCallbacks(this.f29556d0);
        removeCallbacks(this.f29558e0);
        ViewPropertyAnimator viewPropertyAnimator = this.f29552b0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void r(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f29538h0);
        this.f29549a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f29559f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f29550a0 = new OverScroller(context);
    }

    public final void s() {
        E wrapper;
        if (this.f29553c == null) {
            this.f29553c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f29555d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof E) {
                wrapper = (E) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f29557e = wrapper;
        }
    }

    public void setActionBarHideOffset(int i10) {
        q();
        this.f29555d.setTranslationY(-Math.max(0, Math.min(i10, this.f29555d.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f29548W = dVar;
        if (getWindowToken() != null) {
            ((y) this.f29548W).f61711n = this.f29551b;
            int i10 = this.f29566x;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                x2.E.c.b(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f29563h = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f29564j) {
            this.f29564j = z10;
            if (z10) {
                return;
            }
            q();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i10) {
        s();
        this.f29557e.setIcon(i10);
    }

    public void setLogo(int i10) {
        s();
        this.f29557e.o(i10);
    }

    public void setOverlayMode(boolean z10) {
        this.f29561g = z10;
    }

    @Override // p330q.D
    public void setWindowCallback(Window.Callback callback) {
        s();
        this.f29557e.setWindowCallback(callback);
    }

    @Override // p330q.D
    public void setWindowTitle(CharSequence charSequence) {
        s();
        this.f29557e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29551b = 0;
        this.f29567y = new Rect();
        this.f29541H = new Rect();
        this.f29542L = new Rect();
        this.f29543M = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        V v9 = V.f82817b;
        this.f29544Q = v9;
        this.f29545T = v9;
        this.f29546U = v9;
        this.f29547V = v9;
        this.f29554c0 = new a();
        this.f29556d0 = new b();
        this.f29558e0 = new c();
        r(context);
        this.f29560f0 = new C6772p();
        f fVar = new f(context);
        fVar.setWillNotDraw(true);
        this.f29562g0 = fVar;
        addView(fVar);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        s();
        this.f29557e.setIcon(drawable);
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }

    @Override // p468x2.InterfaceC6770n
    public final void k(View view, int i10, int i11, int[] iArr, int i12) {
    }
}
