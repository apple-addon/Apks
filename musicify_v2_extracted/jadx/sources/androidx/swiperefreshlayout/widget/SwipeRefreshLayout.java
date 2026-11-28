package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import com.google.android.exoplayer2.C;
import java.util.WeakHashMap;
import p395t5.g;
import p468x2.C6769m;
import p468x2.C6772p;
import p468x2.E;
import p468x2.InterfaceC6768l;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements InterfaceC6768l {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final int[] f33849n0 = {R.attr.enabled};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public float f33850H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f33851L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f33852M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f33853Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final DecelerateInterpolator f33854T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final p395t5.a f33855U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f33856V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f33857W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f33858a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f33859a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f33860b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final int f33861b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33862c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f33863c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33864d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final p395t5.d f33865d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f33866e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public p395t5.e f33867e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f33868f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public p395t5.f f33869f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C6772p f33870g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public g f33871g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C6769m f33872h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public g f33873h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f33874i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f33875j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f33876j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f33877k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final a f33878k0;
    public boolean l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final c f33879l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final d f33880m0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f33881x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f33882y;

    /* JADX INFO: compiled from: MusicApp */
    public class c extends Animation {
        public c() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int iAbs = swipeRefreshLayout.f33861b0 - Math.abs(swipeRefreshLayout.f33859a0);
            int i10 = swipeRefreshLayout.f33857W;
            swipeRefreshLayout.setTargetOffsetTopAndBottom((i10 + ((int) ((iAbs - i10) * f10))) - swipeRefreshLayout.f33855U.getTop());
            p395t5.d dVar = swipeRefreshLayout.f33865d0;
            float f11 = 1.0f - f10;
            t5.d.a aVar = dVar.f76072a;
            if (f11 != aVar.f76092p) {
                aVar.f76092p = f11;
            }
            dVar.invalidateSelf();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends Animation {
        public d() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.e(f10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f {
        void a();
    }

    public SwipeRefreshLayout(Context context) {
        this(context, null);
    }

    private void setColorViewAlpha(int i10) {
        this.f33855U.getBackground().setAlpha(i10);
        this.f33865d0.setAlpha(i10);
    }

    public final boolean a() {
        View view = this.f33858a;
        return view instanceof ListView ? ((ListView) view).canScrollList(-1) : view.canScrollVertically(-1);
    }

    public final void b() {
        if (this.f33858a == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (!childAt.equals(this.f33855U)) {
                    this.f33858a = childAt;
                    return;
                }
            }
        }
    }

    public final void c(float f10) {
        if (f10 > this.f33866e) {
            g(true, true);
            return;
        }
        this.f33862c = false;
        p395t5.d dVar = this.f33865d0;
        t5.d.a aVar = dVar.f76072a;
        aVar.f76082e = 0.0f;
        aVar.f76083f = 0.0f;
        dVar.invalidateSelf();
        b bVar = new b();
        this.f33857W = this.f33882y;
        d dVar2 = this.f33880m0;
        dVar2.reset();
        dVar2.setDuration(200L);
        dVar2.setInterpolator(this.f33854T);
        p395t5.a aVar2 = this.f33855U;
        aVar2.f76064a = bVar;
        aVar2.clearAnimation();
        this.f33855U.startAnimation(dVar2);
        p395t5.d dVar3 = this.f33865d0;
        t5.d.a aVar3 = dVar3.f76072a;
        if (aVar3.f76090n) {
            aVar3.f76090n = false;
        }
        dVar3.invalidateSelf();
    }

    public final void d(float f10) {
        g gVar;
        g gVar2;
        p395t5.d dVar = this.f33865d0;
        t5.d.a aVar = dVar.f76072a;
        if (!aVar.f76090n) {
            aVar.f76090n = true;
        }
        dVar.invalidateSelf();
        float fMin = Math.min(1.0f, Math.abs(f10 / this.f33866e));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f10) - this.f33866e;
        int i10 = this.f33863c0;
        if (i10 <= 0) {
            i10 = this.f33861b0;
        }
        float f11 = i10;
        double dMax = Math.max(0.0f, Math.min(fAbs, f11 * 2.0f) / f11) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i11 = this.f33859a0 + ((int) ((f11 * fMin) + (f11 * fPow * 2.0f)));
        if (this.f33855U.getVisibility() != 0) {
            this.f33855U.setVisibility(0);
        }
        this.f33855U.setScaleX(1.0f);
        this.f33855U.setScaleY(1.0f);
        if (f10 < this.f33866e) {
            if (this.f33865d0.f76072a.f76096t > 76 && ((gVar2 = this.f33871g0) == null || !gVar2.hasStarted() || gVar2.hasEnded())) {
                g gVar3 = new g(this, this.f33865d0.f76072a.f76096t, 76);
                gVar3.setDuration(300L);
                p395t5.a aVar2 = this.f33855U;
                aVar2.f76064a = null;
                aVar2.clearAnimation();
                this.f33855U.startAnimation(gVar3);
                this.f33871g0 = gVar3;
            }
        } else if (this.f33865d0.f76072a.f76096t < 255 && ((gVar = this.f33873h0) == null || !gVar.hasStarted() || gVar.hasEnded())) {
            g gVar4 = new g(this, this.f33865d0.f76072a.f76096t, 255);
            gVar4.setDuration(300L);
            p395t5.a aVar3 = this.f33855U;
            aVar3.f76064a = null;
            aVar3.clearAnimation();
            this.f33855U.startAnimation(gVar4);
            this.f33873h0 = gVar4;
        }
        p395t5.d dVar2 = this.f33865d0;
        float fMin2 = Math.min(0.8f, fMax * 0.8f);
        t5.d.a aVar4 = dVar2.f76072a;
        aVar4.f76082e = 0.0f;
        aVar4.f76083f = fMin2;
        dVar2.invalidateSelf();
        p395t5.d dVar3 = this.f33865d0;
        float fMin3 = Math.min(1.0f, fMax);
        t5.d.a aVar5 = dVar3.f76072a;
        if (fMin3 != aVar5.f76092p) {
            aVar5.f76092p = fMin3;
        }
        dVar3.invalidateSelf();
        p395t5.d dVar4 = this.f33865d0;
        dVar4.f76072a.f76084g = ((fPow * 2.0f) + ((fMax * 0.4f) - 0.25f)) * 0.5f;
        dVar4.invalidateSelf();
        setTargetOffsetTopAndBottom(i11 - this.f33882y);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f33872h.a(f10, f11, z10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f33872h.b(f10, f11);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f33872h.c(i10, i11, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f33872h.d(i10, i11, i12, i13, iArr, 0, null);
    }

    public final void e(float f10) {
        int i10 = this.f33857W;
        setTargetOffsetTopAndBottom((i10 + ((int) ((this.f33859a0 - i10) * f10))) - this.f33855U.getTop());
    }

    public final void f() {
        this.f33855U.clearAnimation();
        this.f33865d0.stop();
        this.f33855U.setVisibility(8);
        setColorViewAlpha(255);
        setTargetOffsetTopAndBottom(this.f33859a0 - this.f33882y);
        this.f33882y = this.f33855U.getTop();
    }

    public final void g(boolean z10, boolean z11) {
        if (this.f33862c != z10) {
            this.f33874i0 = z11;
            b();
            this.f33862c = z10;
            a aVar = this.f33878k0;
            if (!z10) {
                p395t5.f fVar = new p395t5.f(this);
                this.f33869f0 = fVar;
                fVar.setDuration(150L);
                p395t5.a aVar2 = this.f33855U;
                aVar2.f76064a = aVar;
                aVar2.clearAnimation();
                this.f33855U.startAnimation(this.f33869f0);
                return;
            }
            this.f33857W = this.f33882y;
            c cVar = this.f33879l0;
            cVar.reset();
            cVar.setDuration(200L);
            cVar.setInterpolator(this.f33854T);
            if (aVar != null) {
                this.f33855U.f76064a = aVar;
            }
            this.f33855U.clearAnimation();
            this.f33855U.startAnimation(cVar);
        }
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i10, int i11) {
        int i12 = this.f33856V;
        if (i12 < 0) {
            return i11;
        }
        if (i11 == i10 - 1) {
            return i12;
        }
        return i11 >= i12 ? i11 + 1 : i11;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C6772p c6772p = this.f33870g;
        return c6772p.f82878b | c6772p.f82877a;
    }

    public int getProgressCircleDiameter() {
        return this.f33876j0;
    }

    public int getProgressViewEndOffset() {
        return this.f33861b0;
    }

    public int getProgressViewStartOffset() {
        return this.f33859a0;
    }

    public final void h(float f10) {
        float f11 = this.f33851L;
        float f12 = f10 - f11;
        float f13 = this.f33864d;
        if (f12 <= f13 || this.f33852M) {
            return;
        }
        this.f33850H = f11 + f13;
        this.f33852M = true;
        this.f33865d0.setAlpha(76);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f33872h.f(0);
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f33872h.f82875d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        b();
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !a() && !this.f33862c && !this.l) {
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    this.f33852M = false;
                    this.f33853Q = -1;
                } else if (actionMasked == 2) {
                    int i10 = this.f33853Q;
                    if (i10 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i10)) >= 0) {
                        h(motionEvent.getY(iFindPointerIndex));
                    }
                } else if (actionMasked == 3) {
                    this.f33852M = false;
                    this.f33853Q = -1;
                } else if (actionMasked == 6) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex) == this.f33853Q) {
                        this.f33853Q = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                    }
                }
                return this.f33852M;
            }
            setTargetOffsetTopAndBottom(this.f33859a0 - this.f33855U.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f33853Q = pointerId;
            this.f33852M = false;
            int iFindPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex2 >= 0) {
                this.f33851L = motionEvent.getY(iFindPointerIndex2);
                return this.f33852M;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f33858a == null) {
            b();
        }
        View view = this.f33858a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f33855U.getMeasuredWidth();
        int measuredHeight2 = this.f33855U.getMeasuredHeight();
        int i14 = measuredWidth / 2;
        int i15 = measuredWidth2 / 2;
        int i16 = this.f33882y;
        this.f33855U.layout(i14 - i15, i16, i14 + i15, measuredHeight2 + i16);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f33858a == null) {
            b();
        }
        View view = this.f33858a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), C.BUFFER_FLAG_ENCRYPTED));
        this.f33855U.measure(View.MeasureSpec.makeMeasureSpec(this.f33876j0, C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(this.f33876j0, C.BUFFER_FLAG_ENCRYPTED));
        this.f33856V = -1;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12) == this.f33855U) {
                this.f33856V = i12;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return this.f33872h.a(f10, f11, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return this.f33872h.b(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (i11 > 0) {
            float f10 = this.f33868f;
            if (f10 > 0.0f) {
                float f11 = i11;
                if (f11 > f10) {
                    iArr[1] = i11 - ((int) f10);
                    this.f33868f = 0.0f;
                } else {
                    this.f33868f = f10 - f11;
                    iArr[1] = i11;
                }
                d(this.f33868f);
            }
        }
        int i12 = i10 - iArr[0];
        int i13 = i11 - iArr[1];
        int[] iArr2 = this.f33875j;
        if (dispatchNestedPreScroll(i12, i13, iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        dispatchNestedScroll(i10, i11, i12, i13, this.f33877k);
        int i14 = i13 + this.f33877k[1];
        if (i14 >= 0 || a()) {
            return;
        }
        float fAbs = this.f33868f + Math.abs(i14);
        this.f33868f = fAbs;
        d(fAbs);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f33870g.f82877a = i10;
        startNestedScroll(i10 & 2);
        this.f33868f = 0.0f;
        this.l = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i10) {
        return (!isEnabled() || this.f33862c || (i10 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.f33870g.f82877a = 0;
        this.l = false;
        float f10 = this.f33868f;
        if (f10 > 0.0f) {
            c(f10);
            this.f33868f = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !a() && !this.f33862c && !this.l) {
            if (actionMasked == 0) {
                this.f33853Q = motionEvent.getPointerId(0);
                this.f33852M = false;
                return true;
            }
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f33853Q);
                if (iFindPointerIndex >= 0) {
                    if (this.f33852M) {
                        float y10 = (motionEvent.getY(iFindPointerIndex) - this.f33850H) * 0.5f;
                        this.f33852M = false;
                        c(y10);
                    }
                    this.f33853Q = -1;
                    return false;
                }
            } else if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f33853Q);
                if (iFindPointerIndex2 >= 0) {
                    float y11 = motionEvent.getY(iFindPointerIndex2);
                    h(y11);
                    if (this.f33852M) {
                        float f10 = (y11 - this.f33850H) * 0.5f;
                        if (f10 > 0.0f) {
                            d(f10);
                        }
                    }
                    return true;
                }
            } else if (actionMasked != 3) {
                if (actionMasked != 5) {
                    if (actionMasked == 6) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (motionEvent.getPointerId(actionIndex) == this.f33853Q) {
                            this.f33853Q = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                            return true;
                        }
                    }
                    return true;
                }
                int actionIndex2 = motionEvent.getActionIndex();
                if (actionIndex2 >= 0) {
                    this.f33853Q = motionEvent.getPointerId(actionIndex2);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        View view = this.f33858a;
        if (view != null) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (!E.d.h(view)) {
                return;
            }
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    public void setAnimationProgress(float f10) {
        this.f33855U.setScaleX(f10);
        this.f33855U.setScaleY(f10);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        b();
        p395t5.d dVar = this.f33865d0;
        t5.d.a aVar = dVar.f76072a;
        aVar.f76086i = iArr;
        aVar.a(0);
        aVar.a(0);
        dVar.invalidateSelf();
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr2[i10] = context.getColor(iArr[i10]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i10) {
        this.f33866e = i10;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (z10) {
            return;
        }
        f();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        this.f33872h.g(z10);
    }

    public void setOnRefreshListener(f fVar) {
        this.f33860b = fVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i10) {
        setProgressBackgroundColorSchemeResource(i10);
    }

    public void setProgressBackgroundColorSchemeColor(int i10) {
        this.f33855U.setBackgroundColor(i10);
    }

    public void setProgressBackgroundColorSchemeResource(int i10) {
        setProgressBackgroundColorSchemeColor(getContext().getColor(i10));
    }

    public void setRefreshing(boolean z10) {
        if (!z10 || this.f33862c == z10) {
            g(z10, false);
            return;
        }
        this.f33862c = z10;
        setTargetOffsetTopAndBottom((this.f33861b0 + this.f33859a0) - this.f33882y);
        this.f33874i0 = false;
        a aVar = this.f33878k0;
        this.f33855U.setVisibility(0);
        this.f33865d0.setAlpha(255);
        p395t5.e eVar = new p395t5.e(this);
        this.f33867e0 = eVar;
        eVar.setDuration(this.f33881x);
        if (aVar != null) {
            this.f33855U.f76064a = aVar;
        }
        this.f33855U.clearAnimation();
        this.f33855U.startAnimation(this.f33867e0);
    }

    public void setSize(int i10) {
        if (i10 == 0 || i10 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i10 == 0) {
                this.f33876j0 = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f33876j0 = (int) (displayMetrics.density * 40.0f);
            }
            this.f33855U.setImageDrawable(null);
            this.f33865d0.c(i10);
            this.f33855U.setImageDrawable(this.f33865d0);
        }
    }

    public void setSlingshotDistance(int i10) {
        this.f33863c0 = i10;
    }

    public void setTargetOffsetTopAndBottom(int i10) {
        p395t5.a aVar = this.f33855U;
        aVar.bringToFront();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        aVar.offsetTopAndBottom(i10);
        this.f33882y = aVar.getTop();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i10) {
        return this.f33872h.h(i10, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        this.f33872h.i(0);
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f33862c = false;
        this.f33866e = -1.0f;
        this.f33875j = new int[2];
        this.f33877k = new int[2];
        this.f33853Q = -1;
        this.f33856V = -1;
        this.f33878k0 = new a();
        this.f33879l0 = new c();
        this.f33880m0 = new d();
        this.f33864d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f33881x = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f33854T = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f33876j0 = (int) (displayMetrics.density * 40.0f);
        p395t5.a aVar = new p395t5.a(getContext());
        float f10 = aVar.getContext().getResources().getDisplayMetrics().density;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.d.k(aVar, f10 * 4.0f);
        shapeDrawable.getPaint().setColor(-328966);
        aVar.setBackground(shapeDrawable);
        this.f33855U = aVar;
        p395t5.d dVar = new p395t5.d(getContext());
        this.f33865d0 = dVar;
        dVar.c(1);
        this.f33855U.setImageDrawable(this.f33865d0);
        this.f33855U.setVisibility(8);
        addView(this.f33855U);
        setChildrenDrawingOrderEnabled(true);
        int i10 = (int) (displayMetrics.density * 64.0f);
        this.f33861b0 = i10;
        this.f33866e = i10;
        this.f33870g = new C6772p();
        this.f33872h = new C6769m(this);
        setNestedScrollingEnabled(true);
        int i11 = -this.f33876j0;
        this.f33882y = i11;
        this.f33859a0 = i11;
        e(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f33849n0);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            f fVar;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f33862c) {
                swipeRefreshLayout.f();
                return;
            }
            swipeRefreshLayout.f33865d0.setAlpha(255);
            swipeRefreshLayout.f33865d0.start();
            if (swipeRefreshLayout.f33874i0 && (fVar = swipeRefreshLayout.f33860b) != null) {
                fVar.a();
            }
            swipeRefreshLayout.f33882y = swipeRefreshLayout.f33855U.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            swipeRefreshLayout.getClass();
            p395t5.f fVar = new p395t5.f(swipeRefreshLayout);
            swipeRefreshLayout.f33869f0 = fVar;
            fVar.setDuration(150L);
            p395t5.a aVar = swipeRefreshLayout.f33855U;
            aVar.f76064a = null;
            aVar.clearAnimation();
            swipeRefreshLayout.f33855U.startAnimation(swipeRefreshLayout.f33869f0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public void setOnChildScrollUpCallback(e eVar) {
    }
}
