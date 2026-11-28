package H2;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.K;
import java.util.Arrays;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a f6030x = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6032b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f6034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f6035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f6036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f6037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f6038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f6039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f6040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6041k;
    public VelocityTracker l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f6042m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f6043n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6044o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f6045p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f6046q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final OverScroller f6047r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c f6048s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public View f6049t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f6050u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ViewGroup f6051v;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6033c = -1;
    public final b w = new b();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            d.this.o(0);
        }
    }

    public d(Context context, ViewGroup viewGroup, c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f6051v = viewGroup;
        this.f6048s = cVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i10 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f6045p = i10;
        this.f6044o = i10;
        this.f6032b = viewConfiguration.getScaledTouchSlop();
        this.f6042m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f6043n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f6047r = new OverScroller(context, f6030x);
    }

    public final void a() {
        this.f6033c = -1;
        float[] fArr = this.f6034d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f6035e, 0.0f);
            Arrays.fill(this.f6036f, 0.0f);
            Arrays.fill(this.f6037g, 0.0f);
            Arrays.fill(this.f6038h, 0);
            Arrays.fill(this.f6039i, 0);
            Arrays.fill(this.f6040j, 0);
            this.f6041k = 0;
        }
        VelocityTracker velocityTracker = this.l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.l = null;
        }
    }

    public final void b(View view, int i10) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f6051v;
        if (parent != viewGroup) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
        }
        this.f6049t = view;
        this.f6033c = i10;
        this.f6048s.g(view, i10);
        o(1);
    }

    public final boolean c(float f10, float f11, int i10, int i11) {
        float fAbs = Math.abs(f10);
        float fAbs2 = Math.abs(f11);
        if ((this.f6038h[i10] & i11) != i11 || (this.f6046q & i11) == 0 || (this.f6040j[i10] & i11) == i11 || (this.f6039i[i10] & i11) == i11) {
            return false;
        }
        float f12 = this.f6032b;
        if (fAbs <= f12 && fAbs2 <= f12) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            this.f6048s.getClass();
        }
        return (this.f6039i[i10] & i11) == 0 && fAbs > ((float) this.f6032b);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0044 A[RETURN] */
    public final boolean d(View view, float f10, float f11) {
        if (view != null) {
            c cVar = this.f6048s;
            boolean z10 = cVar.c(view) > 0;
            boolean z11 = cVar.d() > 0;
            if (z10 && z11) {
                float f12 = (f11 * f11) + (f10 * f10);
                int i10 = this.f6032b;
                if (f12 > i10 * i10) {
                    return true;
                }
            } else if (!z10 ? !(!z11 || Math.abs(f11) <= this.f6032b) : Math.abs(f10) > this.f6032b) {
                return true;
            }
        }
        return false;
    }

    public final void e(int i10) {
        float[] fArr = this.f6034d;
        if (fArr != null) {
            int i11 = this.f6041k;
            int i12 = 1 << i10;
            if ((i11 & i12) != 0) {
                fArr[i10] = 0.0f;
                this.f6035e[i10] = 0.0f;
                this.f6036f[i10] = 0.0f;
                this.f6037g[i10] = 0.0f;
                this.f6038h[i10] = 0;
                this.f6039i[i10] = 0;
                this.f6040j[i10] = 0;
                this.f6041k = (~i12) & i11;
            }
        }
    }

    public final int f(int i10, int i11, int i12) {
        if (i10 == 0) {
            return 0;
        }
        int width = this.f6051v.getWidth();
        float f10 = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i10) / width) - 0.5f) * 0.47123894f)) * f10) + f10;
        int iAbs = Math.abs(i11);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f), K.SMALLEST_WIDTH_TABLET);
    }

    public final boolean g() {
        if (this.f6031a == 2) {
            OverScroller overScroller = this.f6047r;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f6049t.getLeft();
            int top = currY - this.f6049t.getTop();
            if (left != 0) {
                View view = this.f6049t;
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f6049t;
                WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f6048s.i(this.f6049t, currX, currY);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                this.f6051v.post(this.w);
            }
        }
        return this.f6031a == 2;
    }

    public final View h(int i10, int i11) {
        ViewGroup viewGroup = this.f6051v;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f6048s.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean i(int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int left = this.f6049t.getLeft();
        int top = this.f6049t.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        OverScroller overScroller = this.f6047r;
        if (i14 == 0 && i15 == 0) {
            overScroller.abortAnimation();
            o(0);
            return false;
        }
        View view = this.f6049t;
        int i16 = (int) this.f6043n;
        int i17 = (int) this.f6042m;
        int iAbs = Math.abs(i12);
        if (iAbs < i16) {
            i12 = 0;
        } else if (iAbs > i17) {
            i12 = i12 > 0 ? i17 : -i17;
        }
        int i18 = (int) this.f6043n;
        int iAbs2 = Math.abs(i13);
        if (iAbs2 < i18) {
            i13 = 0;
        } else if (iAbs2 > i17) {
            i13 = i13 > 0 ? i17 : -i17;
        }
        int iAbs3 = Math.abs(i14);
        int iAbs4 = Math.abs(i15);
        int iAbs5 = Math.abs(i12);
        int iAbs6 = Math.abs(i13);
        int i19 = iAbs5 + iAbs6;
        int i20 = iAbs3 + iAbs4;
        if (i12 != 0) {
            f10 = iAbs5;
            f11 = i19;
        } else {
            f10 = iAbs3;
            f11 = i20;
        }
        float f14 = f10 / f11;
        if (i13 != 0) {
            f12 = iAbs6;
            f13 = i19;
        } else {
            f12 = iAbs4;
            f13 = i20;
        }
        float f15 = f12 / f13;
        c cVar = this.f6048s;
        overScroller.startScroll(left, top, i14, i15, (int) ((f(i15, i13, cVar.d()) * f15) + (f(i14, i12, cVar.c(view)) * f14)));
        o(2);
        return true;
    }

    public final void j(MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.l == null) {
            this.l = VelocityTracker.obtain();
        }
        this.l.addMovement(motionEvent);
        c cVar = this.f6048s;
        int i11 = 0;
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewH = h((int) x10, (int) y10);
            m(x10, y10, pointerId);
            s(viewH, pointerId);
            if ((this.f6046q & this.f6038h[pointerId]) != 0) {
                cVar.f();
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f6031a == 1) {
                k();
            }
            a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f6031a != 1) {
                int pointerCount = motionEvent.getPointerCount();
                for (int i12 = 0; i12 < pointerCount; i12++) {
                    int pointerId2 = motionEvent.getPointerId(i12);
                    if ((this.f6041k & (1 << pointerId2)) != 0) {
                        float x11 = motionEvent.getX(i12);
                        float y11 = motionEvent.getY(i12);
                        float f10 = x11 - this.f6034d[pointerId2];
                        float f11 = y11 - this.f6035e[pointerId2];
                        l(f10, f11, pointerId2);
                        if (this.f6031a == 1) {
                            break;
                        }
                        View viewH2 = h((int) x11, (int) y11);
                        if (d(viewH2, f10, f11) && s(viewH2, pointerId2)) {
                            break;
                        }
                    }
                }
                n(motionEvent);
                return;
            }
            int i13 = this.f6033c;
            if ((this.f6041k & (1 << i13)) != 0) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i13);
                float x12 = motionEvent.getX(iFindPointerIndex);
                float y12 = motionEvent.getY(iFindPointerIndex);
                float[] fArr = this.f6036f;
                int i14 = this.f6033c;
                int i15 = (int) (x12 - fArr[i14]);
                int i16 = (int) (y12 - this.f6037g[i14]);
                int left = this.f6049t.getLeft() + i15;
                int top = this.f6049t.getTop() + i16;
                int left2 = this.f6049t.getLeft();
                int top2 = this.f6049t.getTop();
                if (i15 != 0) {
                    left = cVar.a(this.f6049t, left);
                    WeakHashMap<View, Q> weakHashMap = E.f82782a;
                    this.f6049t.offsetLeftAndRight(left - left2);
                }
                if (i16 != 0) {
                    top = cVar.b(this.f6049t, top);
                    WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
                    this.f6049t.offsetTopAndBottom(top - top2);
                }
                if (i15 != 0 || i16 != 0) {
                    cVar.i(this.f6049t, left, top);
                }
                n(motionEvent);
                return;
            }
            return;
        }
        if (actionMasked == 3) {
            if (this.f6031a == 1) {
                this.f6050u = true;
                cVar.j(this.f6049t, 0.0f, 0.0f);
                this.f6050u = false;
                if (this.f6031a == 1) {
                    o(0);
                }
            }
            a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x13 = motionEvent.getX(actionIndex);
            float y13 = motionEvent.getY(actionIndex);
            m(x13, y13, pointerId3);
            if (this.f6031a == 0) {
                s(h((int) x13, (int) y13), pointerId3);
                if ((this.f6046q & this.f6038h[pointerId3]) != 0) {
                    cVar.f();
                    return;
                }
                return;
            }
            int i17 = (int) x13;
            int i18 = (int) y13;
            View view = this.f6049t;
            if (view != null && i17 >= view.getLeft() && i17 < view.getRight() && i18 >= view.getTop() && i18 < view.getBottom()) {
                s(this.f6049t, pointerId3);
                return;
            }
            return;
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f6031a == 1 && pointerId4 == this.f6033c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i11 >= pointerCount2) {
                    i10 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i11);
                if (pointerId5 != this.f6033c) {
                    View viewH3 = h((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                    View view2 = this.f6049t;
                    if (viewH3 == view2 && s(view2, pointerId5)) {
                        i10 = this.f6033c;
                        break;
                    }
                }
                i11++;
            }
            if (i10 == -1) {
                k();
            }
        }
        e(pointerId4);
    }

    public final void k() {
        VelocityTracker velocityTracker = this.l;
        float f10 = this.f6042m;
        velocityTracker.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, f10);
        float xVelocity = this.l.getXVelocity(this.f6033c);
        float f11 = this.f6043n;
        float fAbs = Math.abs(xVelocity);
        if (fAbs < f11) {
            xVelocity = 0.0f;
        } else if (fAbs > f10) {
            xVelocity = xVelocity > 0.0f ? f10 : -f10;
        }
        float yVelocity = this.l.getYVelocity(this.f6033c);
        float f12 = this.f6043n;
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 < f12) {
            f10 = 0.0f;
        } else if (fAbs2 <= f10) {
            f10 = yVelocity;
        } else if (yVelocity <= 0.0f) {
            f10 = -f10;
        }
        this.f6050u = true;
        this.f6048s.j(this.f6049t, xVelocity, f10);
        this.f6050u = false;
        if (this.f6031a == 1) {
            o(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [H2.d$c] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void l(float f10, float f11, int i10) {
        boolean zC = c(f10, f11, i10, 1);
        ?? r10 = zC;
        if (c(f11, f10, i10, 4)) {
            r10 = (zC ? 1 : 0) | 4;
        }
        ?? r11 = r10;
        if (c(f10, f11, i10, 2)) {
            r11 = (r10 == true ? 1 : 0) | 2;
        }
        ?? r12 = r11;
        if (c(f11, f10, i10, 8)) {
            r12 = (r11 == true ? 1 : 0) | 8;
        }
        if (r12 != 0) {
            int[] iArr = this.f6039i;
            iArr[i10] = (iArr[i10] | r12) == true ? 1 : 0;
            this.f6048s.e(r12, i10);
        }
    }

    public final void m(float f10, float f11, int i10) {
        float[] fArr = this.f6034d;
        if (fArr == null || fArr.length <= i10) {
            int i11 = i10 + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f6035e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f6036f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f6037g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f6038h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f6039i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f6040j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f6034d = fArr2;
            this.f6035e = fArr3;
            this.f6036f = fArr4;
            this.f6037g = fArr5;
            this.f6038h = iArr;
            this.f6039i = iArr2;
            this.f6040j = iArr3;
        }
        float[] fArr9 = this.f6034d;
        this.f6036f[i10] = f10;
        fArr9[i10] = f10;
        float[] fArr10 = this.f6035e;
        this.f6037g[i10] = f11;
        fArr10[i10] = f11;
        int[] iArr7 = this.f6038h;
        int i12 = (int) f10;
        int i13 = (int) f11;
        ViewGroup viewGroup = this.f6051v;
        int i14 = i12 < viewGroup.getLeft() + this.f6044o ? 1 : 0;
        if (i13 < viewGroup.getTop() + this.f6044o) {
            i14 |= 4;
        }
        if (i12 > viewGroup.getRight() - this.f6044o) {
            i14 |= 2;
        }
        if (i13 > viewGroup.getBottom() - this.f6044o) {
            i14 |= 8;
        }
        iArr7[i10] = i14;
        this.f6041k |= 1 << i10;
    }

    public final void n(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if ((this.f6041k & (1 << pointerId)) != 0) {
                float x10 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                this.f6036f[pointerId] = x10;
                this.f6037g[pointerId] = y10;
            }
        }
    }

    public final void o(int i10) {
        this.f6051v.removeCallbacks(this.w);
        if (this.f6031a != i10) {
            this.f6031a = i10;
            this.f6048s.h(i10);
            if (this.f6031a == 0) {
                this.f6049t = null;
            }
        }
    }

    public final boolean p(int i10, int i11) {
        if (this.f6050u) {
            return i(i10, i11, (int) this.l.getXVelocity(this.f6033c), (int) this.l.getYVelocity(this.f6033c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f5  */
    public final boolean q(MotionEvent motionEvent) {
        View viewH;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.l == null) {
            this.l = VelocityTracker.obtain();
        }
        this.l.addMovement(motionEvent);
        c cVar = this.f6048s;
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            m(x10, y10, pointerId);
            View viewH2 = h((int) x10, (int) y10);
            if (viewH2 == this.f6049t && this.f6031a == 2) {
                s(viewH2, pointerId);
            }
            if ((this.f6038h[pointerId] & this.f6046q) != 0) {
                cVar.f();
            }
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x11 = motionEvent.getX(actionIndex);
                float y11 = motionEvent.getY(actionIndex);
                m(x11, y11, pointerId2);
                int i10 = this.f6031a;
                if (i10 == 0) {
                    if ((this.f6038h[pointerId2] & this.f6046q) != 0) {
                        cVar.f();
                    }
                } else if (i10 == 2 && (viewH = h((int) x11, (int) y11)) == this.f6049t) {
                    s(viewH, pointerId2);
                }
            } else if (actionMasked == 6) {
                e(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f6034d != null && this.f6035e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i11 = 0; i11 < pointerCount; i11++) {
                int pointerId3 = motionEvent.getPointerId(i11);
                if ((this.f6041k & (1 << pointerId3)) != 0) {
                    float x12 = motionEvent.getX(i11);
                    float y12 = motionEvent.getY(i11);
                    float f10 = x12 - this.f6034d[pointerId3];
                    float f11 = y12 - this.f6035e[pointerId3];
                    View viewH3 = h((int) x12, (int) y12);
                    boolean z10 = viewH3 != null && d(viewH3, f10, f11);
                    if (!z10) {
                        l(f10, f11, pointerId3);
                        if (this.f6031a != 1) {
                            break;
                        }
                    } else {
                        int left = viewH3.getLeft();
                        int iA = cVar.a(viewH3, ((int) f10) + left);
                        int top = viewH3.getTop();
                        int iB = cVar.b(viewH3, ((int) f11) + top);
                        int iC = cVar.c(viewH3);
                        int iD = cVar.d();
                        if ((iC == 0 || (iC > 0 && iA == left)) && (iD == 0 || (iD > 0 && iB == top))) {
                            break;
                        }
                        l(f10, f11, pointerId3);
                        if (this.f6031a != 1 || (z10 && s(viewH3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            n(motionEvent);
        }
        return this.f6031a == 1;
    }

    public final boolean r(View view, int i10, int i11) {
        this.f6049t = view;
        this.f6033c = -1;
        boolean zI = i(i10, i11, 0, 0);
        if (!zI && this.f6031a == 0 && this.f6049t != null) {
            this.f6049t = null;
        }
        return zI;
    }

    public final boolean s(View view, int i10) {
        if (view == this.f6049t && this.f6033c == i10) {
            return true;
        }
        if (view == null || !this.f6048s.k(view, i10)) {
            return false;
        }
        this.f6033c = i10;
        b(view, i10);
        return true;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
        public abstract int a(View view, int i10);

        public abstract int b(View view, int i10);

        public int c(View view) {
            return 0;
        }

        public int d() {
            return 0;
        }

        public abstract void h(int i10);

        public abstract void i(View view, int i10, int i11);

        public abstract void j(View view, float f10, float f11);

        public abstract boolean k(View view, int i10);

        public void f() {
        }

        public void e(int i10, int i11) {
        }

        public void g(View view, int i10) {
        }
    }
}
