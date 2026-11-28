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
import com.google.android.exoplayer2.C16311C;
import java.util.WeakHashMap;
import p878t5.C23282a;
import p878t5.C23285d;
import p878t5.C23286e;
import p878t5.C23287f;
import p878t5.C23288g;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24891m;
import p943x2.C24894p;
import p943x2.InterfaceC24890l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements InterfaceC24890l {

    /* JADX INFO: renamed from: n0 */
    public static final int[] f34365n0 = {R.attr.enabled};

    /* JADX INFO: renamed from: H */
    public float f34366H;

    /* JADX INFO: renamed from: L */
    public float f34367L;

    /* JADX INFO: renamed from: M */
    public boolean f34368M;

    /* JADX INFO: renamed from: Q */
    public int f34369Q;

    /* JADX INFO: renamed from: T */
    public final DecelerateInterpolator f34370T;

    /* JADX INFO: renamed from: U */
    public final C23282a f34371U;

    /* JADX INFO: renamed from: V */
    public int f34372V;

    /* JADX INFO: renamed from: W */
    public int f34373W;

    /* JADX INFO: renamed from: a */
    public View f34374a;

    /* JADX INFO: renamed from: a0 */
    public final int f34375a0;

    /* JADX INFO: renamed from: b */
    public InterfaceC9513f f34376b;

    /* JADX INFO: renamed from: b0 */
    public final int f34377b0;

    /* JADX INFO: renamed from: c */
    public boolean f34378c;

    /* JADX INFO: renamed from: c0 */
    public int f34379c0;

    /* JADX INFO: renamed from: d */
    public final int f34380d;

    /* JADX INFO: renamed from: d0 */
    public final C23285d f34381d0;

    /* JADX INFO: renamed from: e */
    public float f34382e;

    /* JADX INFO: renamed from: e0 */
    public C23286e f34383e0;

    /* JADX INFO: renamed from: f */
    public float f34384f;

    /* JADX INFO: renamed from: f0 */
    public C23287f f34385f0;

    /* JADX INFO: renamed from: g */
    public final C24894p f34386g;

    /* JADX INFO: renamed from: g0 */
    public C23288g f34387g0;

    /* JADX INFO: renamed from: h */
    public final C24891m f34388h;

    /* JADX INFO: renamed from: h0 */
    public C23288g f34389h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f34390i0;

    /* JADX INFO: renamed from: j */
    public final int[] f34391j;

    /* JADX INFO: renamed from: j0 */
    public int f34392j0;

    /* JADX INFO: renamed from: k */
    public final int[] f34393k;

    /* JADX INFO: renamed from: k0 */
    public final AnimationAnimationListenerC9508a f34394k0;

    /* JADX INFO: renamed from: l */
    public boolean f34395l;

    /* JADX INFO: renamed from: l0 */
    public final C9510c f34396l0;

    /* JADX INFO: renamed from: m0 */
    public final C9511d f34397m0;

    /* JADX INFO: renamed from: x */
    public final int f34398x;

    /* JADX INFO: renamed from: y */
    public int f34399y;

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C9510c extends Animation {
        public C9510c() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int iAbs = swipeRefreshLayout.f34377b0 - Math.abs(swipeRefreshLayout.f34375a0);
            int i10 = swipeRefreshLayout.f34373W;
            swipeRefreshLayout.setTargetOffsetTopAndBottom((i10 + ((int) ((iAbs - i10) * f10))) - swipeRefreshLayout.f34371U.getTop());
            C23285d c23285d = swipeRefreshLayout.f34381d0;
            float f11 = 1.0f - f10;
            C23285d.a aVar = c23285d.f77816a;
            if (f11 != aVar.f77837p) {
                aVar.f77837p = f11;
            }
            c23285d.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$d */
    /* JADX INFO: compiled from: MusicApp */
    public class C9511d extends Animation {
        public C9511d() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.m13871e(f10);
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC9512e {
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC9513f {
        /* JADX INFO: renamed from: a */
        void mo2680a();
    }

    public SwipeRefreshLayout(Context context) {
        this(context, null);
    }

    private void setColorViewAlpha(int i10) {
        this.f34371U.getBackground().setAlpha(i10);
        this.f34381d0.setAlpha(i10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m13867a() {
        View view = this.f34374a;
        return view instanceof ListView ? ((ListView) view).canScrollList(-1) : view.canScrollVertically(-1);
    }

    /* JADX INFO: renamed from: b */
    public final void m13868b() {
        if (this.f34374a == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (!childAt.equals(this.f34371U)) {
                    this.f34374a = childAt;
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m13869c(float f10) {
        if (f10 > this.f34382e) {
            m13873g(true, true);
            return;
        }
        this.f34378c = false;
        C23285d c23285d = this.f34381d0;
        C23285d.a aVar = c23285d.f77816a;
        aVar.f77826e = 0.0f;
        aVar.f77827f = 0.0f;
        c23285d.invalidateSelf();
        AnimationAnimationListenerC9509b animationAnimationListenerC9509b = new AnimationAnimationListenerC9509b();
        this.f34373W = this.f34399y;
        C9511d c9511d = this.f34397m0;
        c9511d.reset();
        c9511d.setDuration(200L);
        c9511d.setInterpolator(this.f34370T);
        C23282a c23282a = this.f34371U;
        c23282a.f77808a = animationAnimationListenerC9509b;
        c23282a.clearAnimation();
        this.f34371U.startAnimation(c9511d);
        C23285d c23285d2 = this.f34381d0;
        C23285d.a aVar2 = c23285d2.f77816a;
        if (aVar2.f77835n) {
            aVar2.f77835n = false;
        }
        c23285d2.invalidateSelf();
    }

    /* JADX INFO: renamed from: d */
    public final void m13870d(float f10) {
        C23288g c23288g;
        C23288g c23288g2;
        C23285d c23285d = this.f34381d0;
        C23285d.a aVar = c23285d.f77816a;
        if (!aVar.f77835n) {
            aVar.f77835n = true;
        }
        c23285d.invalidateSelf();
        float fMin = Math.min(1.0f, Math.abs(f10 / this.f34382e));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f10) - this.f34382e;
        int i10 = this.f34379c0;
        if (i10 <= 0) {
            i10 = this.f34377b0;
        }
        float f11 = i10;
        double dMax = Math.max(0.0f, Math.min(fAbs, f11 * 2.0f) / f11) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i11 = this.f34375a0 + ((int) ((f11 * fMin) + (f11 * fPow * 2.0f)));
        if (this.f34371U.getVisibility() != 0) {
            this.f34371U.setVisibility(0);
        }
        this.f34371U.setScaleX(1.0f);
        this.f34371U.setScaleY(1.0f);
        if (f10 < this.f34382e) {
            if (this.f34381d0.f77816a.f77841t > 76 && ((c23288g2 = this.f34387g0) == null || !c23288g2.hasStarted() || c23288g2.hasEnded())) {
                C23288g c23288g3 = new C23288g(this, this.f34381d0.f77816a.f77841t, 76);
                c23288g3.setDuration(300L);
                C23282a c23282a = this.f34371U;
                c23282a.f77808a = null;
                c23282a.clearAnimation();
                this.f34371U.startAnimation(c23288g3);
                this.f34387g0 = c23288g3;
            }
        } else if (this.f34381d0.f77816a.f77841t < 255 && ((c23288g = this.f34389h0) == null || !c23288g.hasStarted() || c23288g.hasEnded())) {
            C23288g c23288g4 = new C23288g(this, this.f34381d0.f77816a.f77841t, 255);
            c23288g4.setDuration(300L);
            C23282a c23282a2 = this.f34371U;
            c23282a2.f77808a = null;
            c23282a2.clearAnimation();
            this.f34371U.startAnimation(c23288g4);
            this.f34389h0 = c23288g4;
        }
        C23285d c23285d2 = this.f34381d0;
        float fMin2 = Math.min(0.8f, fMax * 0.8f);
        C23285d.a aVar2 = c23285d2.f77816a;
        aVar2.f77826e = 0.0f;
        aVar2.f77827f = fMin2;
        c23285d2.invalidateSelf();
        C23285d c23285d3 = this.f34381d0;
        float fMin3 = Math.min(1.0f, fMax);
        C23285d.a aVar3 = c23285d3.f77816a;
        if (fMin3 != aVar3.f77837p) {
            aVar3.f77837p = fMin3;
        }
        c23285d3.invalidateSelf();
        C23285d c23285d4 = this.f34381d0;
        c23285d4.f77816a.f77828g = ((fPow * 2.0f) + ((fMax * 0.4f) - 0.25f)) * 0.5f;
        c23285d4.invalidateSelf();
        setTargetOffsetTopAndBottom(i11 - this.f34399y);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f34388h.m31038a(f10, f11, z10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f34388h.m31039b(f10, f11);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f34388h.m31040c(i10, i11, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f34388h.m31041d(i10, i11, i12, i13, iArr, 0, null);
    }

    /* JADX INFO: renamed from: e */
    public final void m13871e(float f10) {
        int i10 = this.f34373W;
        setTargetOffsetTopAndBottom((i10 + ((int) ((this.f34375a0 - i10) * f10))) - this.f34371U.getTop());
    }

    /* JADX INFO: renamed from: f */
    public final void m13872f() {
        this.f34371U.clearAnimation();
        this.f34381d0.stop();
        this.f34371U.setVisibility(8);
        setColorViewAlpha(255);
        setTargetOffsetTopAndBottom(this.f34375a0 - this.f34399y);
        this.f34399y = this.f34371U.getTop();
    }

    /* JADX INFO: renamed from: g */
    public final void m13873g(boolean z10, boolean z11) {
        if (this.f34378c != z10) {
            this.f34390i0 = z11;
            m13868b();
            this.f34378c = z10;
            AnimationAnimationListenerC9508a animationAnimationListenerC9508a = this.f34394k0;
            if (!z10) {
                C23287f c23287f = new C23287f(this);
                this.f34385f0 = c23287f;
                c23287f.setDuration(150L);
                C23282a c23282a = this.f34371U;
                c23282a.f77808a = animationAnimationListenerC9508a;
                c23282a.clearAnimation();
                this.f34371U.startAnimation(this.f34385f0);
                return;
            }
            this.f34373W = this.f34399y;
            C9510c c9510c = this.f34396l0;
            c9510c.reset();
            c9510c.setDuration(200L);
            c9510c.setInterpolator(this.f34370T);
            if (animationAnimationListenerC9508a != null) {
                this.f34371U.f77808a = animationAnimationListenerC9508a;
            }
            this.f34371U.clearAnimation();
            this.f34371U.startAnimation(c9510c);
        }
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i10, int i11) {
        int i12 = this.f34372V;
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
        C24894p c24894p = this.f34386g;
        return c24894p.f84727b | c24894p.f84726a;
    }

    public int getProgressCircleDiameter() {
        return this.f34392j0;
    }

    public int getProgressViewEndOffset() {
        return this.f34377b0;
    }

    public int getProgressViewStartOffset() {
        return this.f34375a0;
    }

    /* JADX INFO: renamed from: h */
    public final void m13874h(float f10) {
        float f11 = this.f34367L;
        float f12 = f10 - f11;
        float f13 = this.f34380d;
        if (f12 <= f13 || this.f34368M) {
            return;
        }
        this.f34366H = f11 + f13;
        this.f34368M = true;
        this.f34381d0.setAlpha(76);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f34388h.m31043f(0);
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f34388h.f84724d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m13872f();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        m13868b();
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !m13867a() && !this.f34378c && !this.f34395l) {
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    this.f34368M = false;
                    this.f34369Q = -1;
                } else if (actionMasked == 2) {
                    int i10 = this.f34369Q;
                    if (i10 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i10)) >= 0) {
                        m13874h(motionEvent.getY(iFindPointerIndex));
                    }
                } else if (actionMasked == 3) {
                    this.f34368M = false;
                    this.f34369Q = -1;
                } else if (actionMasked == 6) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex) == this.f34369Q) {
                        this.f34369Q = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                    }
                }
                return this.f34368M;
            }
            setTargetOffsetTopAndBottom(this.f34375a0 - this.f34371U.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f34369Q = pointerId;
            this.f34368M = false;
            int iFindPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex2 >= 0) {
                this.f34367L = motionEvent.getY(iFindPointerIndex2);
                return this.f34368M;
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
        if (this.f34374a == null) {
            m13868b();
        }
        View view = this.f34374a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f34371U.getMeasuredWidth();
        int measuredHeight2 = this.f34371U.getMeasuredHeight();
        int i14 = measuredWidth / 2;
        int i15 = measuredWidth2 / 2;
        int i16 = this.f34399y;
        this.f34371U.layout(i14 - i15, i16, i14 + i15, measuredHeight2 + i16);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f34374a == null) {
            m13868b();
        }
        View view = this.f34374a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), C16311C.BUFFER_FLAG_ENCRYPTED));
        this.f34371U.measure(View.MeasureSpec.makeMeasureSpec(this.f34392j0, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(this.f34392j0, C16311C.BUFFER_FLAG_ENCRYPTED));
        this.f34372V = -1;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12) == this.f34371U) {
                this.f34372V = i12;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return this.f34388h.m31038a(f10, f11, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return this.f34388h.m31039b(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (i11 > 0) {
            float f10 = this.f34384f;
            if (f10 > 0.0f) {
                float f11 = i11;
                if (f11 > f10) {
                    iArr[1] = i11 - ((int) f10);
                    this.f34384f = 0.0f;
                } else {
                    this.f34384f = f10 - f11;
                    iArr[1] = i11;
                }
                m13870d(this.f34384f);
            }
        }
        int i12 = i10 - iArr[0];
        int i13 = i11 - iArr[1];
        int[] iArr2 = this.f34391j;
        if (dispatchNestedPreScroll(i12, i13, iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        dispatchNestedScroll(i10, i11, i12, i13, this.f34393k);
        int i14 = i13 + this.f34393k[1];
        if (i14 >= 0 || m13867a()) {
            return;
        }
        float fAbs = this.f34384f + Math.abs(i14);
        this.f34384f = fAbs;
        m13870d(fAbs);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f34386g.f84726a = i10;
        startNestedScroll(i10 & 2);
        this.f34384f = 0.0f;
        this.f34395l = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i10) {
        return (!isEnabled() || this.f34378c || (i10 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.f34386g.f84726a = 0;
        this.f34395l = false;
        float f10 = this.f34384f;
        if (f10 > 0.0f) {
            m13869c(f10);
            this.f34384f = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !m13867a() && !this.f34378c && !this.f34395l) {
            if (actionMasked == 0) {
                this.f34369Q = motionEvent.getPointerId(0);
                this.f34368M = false;
                return true;
            }
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f34369Q);
                if (iFindPointerIndex >= 0) {
                    if (this.f34368M) {
                        float y10 = (motionEvent.getY(iFindPointerIndex) - this.f34366H) * 0.5f;
                        this.f34368M = false;
                        m13869c(y10);
                    }
                    this.f34369Q = -1;
                    return false;
                }
            } else if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f34369Q);
                if (iFindPointerIndex2 >= 0) {
                    float y11 = motionEvent.getY(iFindPointerIndex2);
                    m13874h(y11);
                    if (this.f34368M) {
                        float f10 = (y11 - this.f34366H) * 0.5f;
                        if (f10 > 0.0f) {
                            m13870d(f10);
                        }
                    }
                    return true;
                }
            } else if (actionMasked != 3) {
                if (actionMasked != 5) {
                    if (actionMasked == 6) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (motionEvent.getPointerId(actionIndex) == this.f34369Q) {
                            this.f34369Q = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                            return true;
                        }
                    }
                    return true;
                }
                int actionIndex2 = motionEvent.getActionIndex();
                if (actionIndex2 >= 0) {
                    this.f34369Q = motionEvent.getPointerId(actionIndex2);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        View view = this.f34374a;
        if (view != null) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (!C24861E.d.m30939h(view)) {
                return;
            }
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    public void setAnimationProgress(float f10) {
        this.f34371U.setScaleX(f10);
        this.f34371U.setScaleY(f10);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        m13868b();
        C23285d c23285d = this.f34381d0;
        C23285d.a aVar = c23285d.f77816a;
        aVar.f77830i = iArr;
        aVar.m29600a(0);
        aVar.m29600a(0);
        c23285d.invalidateSelf();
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
        this.f34382e = i10;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (z10) {
            return;
        }
        m13872f();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        this.f34388h.m31044g(z10);
    }

    public void setOnRefreshListener(InterfaceC9513f interfaceC9513f) {
        this.f34376b = interfaceC9513f;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i10) {
        setProgressBackgroundColorSchemeResource(i10);
    }

    public void setProgressBackgroundColorSchemeColor(int i10) {
        this.f34371U.setBackgroundColor(i10);
    }

    public void setProgressBackgroundColorSchemeResource(int i10) {
        setProgressBackgroundColorSchemeColor(getContext().getColor(i10));
    }

    public void setRefreshing(boolean z10) {
        if (!z10 || this.f34378c == z10) {
            m13873g(z10, false);
            return;
        }
        this.f34378c = z10;
        setTargetOffsetTopAndBottom((this.f34377b0 + this.f34375a0) - this.f34399y);
        this.f34390i0 = false;
        AnimationAnimationListenerC9508a animationAnimationListenerC9508a = this.f34394k0;
        this.f34371U.setVisibility(0);
        this.f34381d0.setAlpha(255);
        C23286e c23286e = new C23286e(this);
        this.f34383e0 = c23286e;
        c23286e.setDuration(this.f34398x);
        if (animationAnimationListenerC9508a != null) {
            this.f34371U.f77808a = animationAnimationListenerC9508a;
        }
        this.f34371U.clearAnimation();
        this.f34371U.startAnimation(this.f34383e0);
    }

    public void setSize(int i10) {
        if (i10 == 0 || i10 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i10 == 0) {
                this.f34392j0 = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f34392j0 = (int) (displayMetrics.density * 40.0f);
            }
            this.f34371U.setImageDrawable(null);
            this.f34381d0.m29599c(i10);
            this.f34371U.setImageDrawable(this.f34381d0);
        }
    }

    public void setSlingshotDistance(int i10) {
        this.f34379c0 = i10;
    }

    public void setTargetOffsetTopAndBottom(int i10) {
        C23282a c23282a = this.f34371U;
        c23282a.bringToFront();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        c23282a.offsetTopAndBottom(i10);
        this.f34399y = c23282a.getTop();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i10) {
        return this.f34388h.m31045h(i10, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        this.f34388h.m31046i(0);
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34378c = false;
        this.f34382e = -1.0f;
        this.f34391j = new int[2];
        this.f34393k = new int[2];
        this.f34369Q = -1;
        this.f34372V = -1;
        this.f34394k0 = new AnimationAnimationListenerC9508a();
        this.f34396l0 = new C9510c();
        this.f34397m0 = new C9511d();
        this.f34380d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f34398x = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f34370T = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f34392j0 = (int) (displayMetrics.density * 40.0f);
        C23282a c23282a = new C23282a(getContext());
        float f10 = c23282a.getContext().getResources().getDisplayMetrics().density;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.d.m30942k(c23282a, f10 * 4.0f);
        shapeDrawable.getPaint().setColor(-328966);
        c23282a.setBackground(shapeDrawable);
        this.f34371U = c23282a;
        C23285d c23285d = new C23285d(getContext());
        this.f34381d0 = c23285d;
        c23285d.m29599c(1);
        this.f34371U.setImageDrawable(this.f34381d0);
        this.f34371U.setVisibility(8);
        addView(this.f34371U);
        setChildrenDrawingOrderEnabled(true);
        int i10 = (int) (displayMetrics.density * 64.0f);
        this.f34377b0 = i10;
        this.f34382e = i10;
        this.f34386g = new C24894p();
        this.f34388h = new C24891m(this);
        setNestedScrollingEnabled(true);
        int i11 = -this.f34392j0;
        this.f34399y = i11;
        this.f34375a0 = i11;
        m13871e(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f34365n0);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$a */
    /* JADX INFO: compiled from: MusicApp */
    public class AnimationAnimationListenerC9508a implements Animation.AnimationListener {
        public AnimationAnimationListenerC9508a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            InterfaceC9513f interfaceC9513f;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f34378c) {
                swipeRefreshLayout.m13872f();
                return;
            }
            swipeRefreshLayout.f34381d0.setAlpha(255);
            swipeRefreshLayout.f34381d0.start();
            if (swipeRefreshLayout.f34390i0 && (interfaceC9513f = swipeRefreshLayout.f34376b) != null) {
                interfaceC9513f.mo2680a();
            }
            swipeRefreshLayout.f34399y = swipeRefreshLayout.f34371U.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$b */
    /* JADX INFO: compiled from: MusicApp */
    public class AnimationAnimationListenerC9509b implements Animation.AnimationListener {
        public AnimationAnimationListenerC9509b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            swipeRefreshLayout.getClass();
            C23287f c23287f = new C23287f(swipeRefreshLayout);
            swipeRefreshLayout.f34385f0 = c23287f;
            c23287f.setDuration(150L);
            C23282a c23282a = swipeRefreshLayout.f34371U;
            c23282a.f77808a = null;
            c23282a.clearAnimation();
            swipeRefreshLayout.f34371U.startAnimation(swipeRefreshLayout.f34385f0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public void setOnChildScrollUpCallback(InterfaceC9512e interfaceC9512e) {
    }
}
