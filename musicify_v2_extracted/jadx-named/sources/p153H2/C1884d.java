package p153H2;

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
import com.apple.android.music.utils.EnumC15503K;
import java.util.Arrays;
import java.util.WeakHashMap;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: H2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1884d {

    /* JADX INFO: renamed from: x */
    public static final a f6078x = new a();

    /* JADX INFO: renamed from: a */
    public int f6079a;

    /* JADX INFO: renamed from: b */
    public int f6080b;

    /* JADX INFO: renamed from: d */
    public float[] f6082d;

    /* JADX INFO: renamed from: e */
    public float[] f6083e;

    /* JADX INFO: renamed from: f */
    public float[] f6084f;

    /* JADX INFO: renamed from: g */
    public float[] f6085g;

    /* JADX INFO: renamed from: h */
    public int[] f6086h;

    /* JADX INFO: renamed from: i */
    public int[] f6087i;

    /* JADX INFO: renamed from: j */
    public int[] f6088j;

    /* JADX INFO: renamed from: k */
    public int f6089k;

    /* JADX INFO: renamed from: l */
    public VelocityTracker f6090l;

    /* JADX INFO: renamed from: m */
    public final float f6091m;

    /* JADX INFO: renamed from: n */
    public float f6092n;

    /* JADX INFO: renamed from: o */
    public int f6093o;

    /* JADX INFO: renamed from: p */
    public final int f6094p;

    /* JADX INFO: renamed from: q */
    public int f6095q;

    /* JADX INFO: renamed from: r */
    public final OverScroller f6096r;

    /* JADX INFO: renamed from: s */
    public final c f6097s;

    /* JADX INFO: renamed from: t */
    public View f6098t;

    /* JADX INFO: renamed from: u */
    public boolean f6099u;

    /* JADX INFO: renamed from: v */
    public final ViewGroup f6100v;

    /* JADX INFO: renamed from: c */
    public int f6081c = -1;

    /* JADX INFO: renamed from: w */
    public final b f6101w = new b();

    /* JADX INFO: renamed from: H2.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: H2.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C1884d.this.m3160o(0);
        }
    }

    public C1884d(Context context, ViewGroup viewGroup, c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f6100v = viewGroup;
        this.f6097s = cVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i10 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f6094p = i10;
        this.f6093o = i10;
        this.f6080b = viewConfiguration.getScaledTouchSlop();
        this.f6091m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f6092n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f6096r = new OverScroller(context, f6078x);
    }

    /* JADX INFO: renamed from: a */
    public final void m3146a() {
        this.f6081c = -1;
        float[] fArr = this.f6082d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f6083e, 0.0f);
            Arrays.fill(this.f6084f, 0.0f);
            Arrays.fill(this.f6085g, 0.0f);
            Arrays.fill(this.f6086h, 0);
            Arrays.fill(this.f6087i, 0);
            Arrays.fill(this.f6088j, 0);
            this.f6089k = 0;
        }
        VelocityTracker velocityTracker = this.f6090l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f6090l = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3147b(View view, int i10) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f6100v;
        if (parent != viewGroup) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
        }
        this.f6098t = view;
        this.f6081c = i10;
        this.f6097s.mo3171g(view, i10);
        m3160o(1);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3148c(float f10, float f11, int i10, int i11) {
        float fAbs = Math.abs(f10);
        float fAbs2 = Math.abs(f11);
        if ((this.f6086h[i10] & i11) != i11 || (this.f6095q & i11) == 0 || (this.f6088j[i10] & i11) == i11 || (this.f6087i[i10] & i11) == i11) {
            return false;
        }
        float f12 = this.f6080b;
        if (fAbs <= f12 && fAbs2 <= f12) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            this.f6097s.getClass();
        }
        return (this.f6087i[i10] & i11) == 0 && fAbs > ((float) this.f6080b);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0044 A[RETURN] */
    /* JADX INFO: renamed from: d */
    public final boolean m3149d(View view, float f10, float f11) {
        if (view != null) {
            c cVar = this.f6097s;
            boolean z10 = cVar.mo3167c(view) > 0;
            boolean z11 = cVar.mo3168d() > 0;
            if (z10 && z11) {
                float f12 = (f11 * f11) + (f10 * f10);
                int i10 = this.f6080b;
                if (f12 > i10 * i10) {
                    return true;
                }
            } else if (!z10 ? !(!z11 || Math.abs(f11) <= this.f6080b) : Math.abs(f10) > this.f6080b) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final void m3150e(int i10) {
        float[] fArr = this.f6082d;
        if (fArr != null) {
            int i11 = this.f6089k;
            int i12 = 1 << i10;
            if ((i11 & i12) != 0) {
                fArr[i10] = 0.0f;
                this.f6083e[i10] = 0.0f;
                this.f6084f[i10] = 0.0f;
                this.f6085g[i10] = 0.0f;
                this.f6086h[i10] = 0;
                this.f6087i[i10] = 0;
                this.f6088j[i10] = 0;
                this.f6089k = (~i12) & i11;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m3151f(int i10, int i11, int i12) {
        if (i10 == 0) {
            return 0;
        }
        int width = this.f6100v.getWidth();
        float f10 = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i10) / width) - 0.5f) * 0.47123894f)) * f10) + f10;
        int iAbs = Math.abs(i11);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f), EnumC15503K.SMALLEST_WIDTH_TABLET);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3152g() {
        if (this.f6079a == 2) {
            OverScroller overScroller = this.f6096r;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f6098t.getLeft();
            int top = currY - this.f6098t.getTop();
            if (left != 0) {
                View view = this.f6098t;
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f6098t;
                WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f6097s.mo3173i(this.f6098t, currX, currY);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                this.f6100v.post(this.f6101w);
            }
        }
        return this.f6079a == 2;
    }

    /* JADX INFO: renamed from: h */
    public final View m3153h(int i10, int i11) {
        ViewGroup viewGroup = this.f6100v;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f6097s.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m3154i(int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int left = this.f6098t.getLeft();
        int top = this.f6098t.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        OverScroller overScroller = this.f6096r;
        if (i14 == 0 && i15 == 0) {
            overScroller.abortAnimation();
            m3160o(0);
            return false;
        }
        View view = this.f6098t;
        int i16 = (int) this.f6092n;
        int i17 = (int) this.f6091m;
        int iAbs = Math.abs(i12);
        if (iAbs < i16) {
            i12 = 0;
        } else if (iAbs > i17) {
            i12 = i12 > 0 ? i17 : -i17;
        }
        int i18 = (int) this.f6092n;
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
        c cVar = this.f6097s;
        overScroller.startScroll(left, top, i14, i15, (int) ((m3151f(i15, i13, cVar.mo3168d()) * f15) + (m3151f(i14, i12, cVar.mo3167c(view)) * f14)));
        m3160o(2);
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final void m3155j(MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m3146a();
        }
        if (this.f6090l == null) {
            this.f6090l = VelocityTracker.obtain();
        }
        this.f6090l.addMovement(motionEvent);
        c cVar = this.f6097s;
        int i11 = 0;
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewM3153h = m3153h((int) x10, (int) y10);
            m3158m(x10, y10, pointerId);
            m3164s(viewM3153h, pointerId);
            if ((this.f6095q & this.f6086h[pointerId]) != 0) {
                cVar.mo3170f();
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f6079a == 1) {
                m3156k();
            }
            m3146a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f6079a != 1) {
                int pointerCount = motionEvent.getPointerCount();
                for (int i12 = 0; i12 < pointerCount; i12++) {
                    int pointerId2 = motionEvent.getPointerId(i12);
                    if ((this.f6089k & (1 << pointerId2)) != 0) {
                        float x11 = motionEvent.getX(i12);
                        float y11 = motionEvent.getY(i12);
                        float f10 = x11 - this.f6082d[pointerId2];
                        float f11 = y11 - this.f6083e[pointerId2];
                        m3157l(f10, f11, pointerId2);
                        if (this.f6079a == 1) {
                            break;
                        }
                        View viewM3153h2 = m3153h((int) x11, (int) y11);
                        if (m3149d(viewM3153h2, f10, f11) && m3164s(viewM3153h2, pointerId2)) {
                            break;
                        }
                    }
                }
                m3159n(motionEvent);
                return;
            }
            int i13 = this.f6081c;
            if ((this.f6089k & (1 << i13)) != 0) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i13);
                float x12 = motionEvent.getX(iFindPointerIndex);
                float y12 = motionEvent.getY(iFindPointerIndex);
                float[] fArr = this.f6084f;
                int i14 = this.f6081c;
                int i15 = (int) (x12 - fArr[i14]);
                int i16 = (int) (y12 - this.f6085g[i14]);
                int left = this.f6098t.getLeft() + i15;
                int top = this.f6098t.getTop() + i16;
                int left2 = this.f6098t.getLeft();
                int top2 = this.f6098t.getTop();
                if (i15 != 0) {
                    left = cVar.mo3165a(this.f6098t, left);
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    this.f6098t.offsetLeftAndRight(left - left2);
                }
                if (i16 != 0) {
                    top = cVar.mo3166b(this.f6098t, top);
                    WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                    this.f6098t.offsetTopAndBottom(top - top2);
                }
                if (i15 != 0 || i16 != 0) {
                    cVar.mo3173i(this.f6098t, left, top);
                }
                m3159n(motionEvent);
                return;
            }
            return;
        }
        if (actionMasked == 3) {
            if (this.f6079a == 1) {
                this.f6099u = true;
                cVar.mo3174j(this.f6098t, 0.0f, 0.0f);
                this.f6099u = false;
                if (this.f6079a == 1) {
                    m3160o(0);
                }
            }
            m3146a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x13 = motionEvent.getX(actionIndex);
            float y13 = motionEvent.getY(actionIndex);
            m3158m(x13, y13, pointerId3);
            if (this.f6079a == 0) {
                m3164s(m3153h((int) x13, (int) y13), pointerId3);
                if ((this.f6095q & this.f6086h[pointerId3]) != 0) {
                    cVar.mo3170f();
                    return;
                }
                return;
            }
            int i17 = (int) x13;
            int i18 = (int) y13;
            View view = this.f6098t;
            if (view != null && i17 >= view.getLeft() && i17 < view.getRight() && i18 >= view.getTop() && i18 < view.getBottom()) {
                m3164s(this.f6098t, pointerId3);
                return;
            }
            return;
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f6079a == 1 && pointerId4 == this.f6081c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i11 >= pointerCount2) {
                    i10 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i11);
                if (pointerId5 != this.f6081c) {
                    View viewM3153h3 = m3153h((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                    View view2 = this.f6098t;
                    if (viewM3153h3 == view2 && m3164s(view2, pointerId5)) {
                        i10 = this.f6081c;
                        break;
                    }
                }
                i11++;
            }
            if (i10 == -1) {
                m3156k();
            }
        }
        m3150e(pointerId4);
    }

    /* JADX INFO: renamed from: k */
    public final void m3156k() {
        VelocityTracker velocityTracker = this.f6090l;
        float f10 = this.f6091m;
        velocityTracker.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, f10);
        float xVelocity = this.f6090l.getXVelocity(this.f6081c);
        float f11 = this.f6092n;
        float fAbs = Math.abs(xVelocity);
        if (fAbs < f11) {
            xVelocity = 0.0f;
        } else if (fAbs > f10) {
            xVelocity = xVelocity > 0.0f ? f10 : -f10;
        }
        float yVelocity = this.f6090l.getYVelocity(this.f6081c);
        float f12 = this.f6092n;
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 < f12) {
            f10 = 0.0f;
        } else if (fAbs2 <= f10) {
            f10 = yVelocity;
        } else if (yVelocity <= 0.0f) {
            f10 = -f10;
        }
        this.f6099u = true;
        this.f6097s.mo3174j(this.f6098t, xVelocity, f10);
        this.f6099u = false;
        if (this.f6079a == 1) {
            m3160o(0);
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
    /* JADX INFO: renamed from: l */
    public final void m3157l(float f10, float f11, int i10) {
        boolean zM3148c = m3148c(f10, f11, i10, 1);
        ?? r10 = zM3148c;
        if (m3148c(f11, f10, i10, 4)) {
            r10 = (zM3148c ? 1 : 0) | 4;
        }
        ?? r11 = r10;
        if (m3148c(f10, f11, i10, 2)) {
            r11 = (r10 == true ? 1 : 0) | 2;
        }
        ?? r12 = r11;
        if (m3148c(f11, f10, i10, 8)) {
            r12 = (r11 == true ? 1 : 0) | 8;
        }
        if (r12 != 0) {
            int[] iArr = this.f6087i;
            iArr[i10] = (iArr[i10] | r12) == true ? 1 : 0;
            this.f6097s.mo3169e(r12, i10);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m3158m(float f10, float f11, int i10) {
        float[] fArr = this.f6082d;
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
                float[] fArr6 = this.f6083e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f6084f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f6085g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f6086h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f6087i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f6088j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f6082d = fArr2;
            this.f6083e = fArr3;
            this.f6084f = fArr4;
            this.f6085g = fArr5;
            this.f6086h = iArr;
            this.f6087i = iArr2;
            this.f6088j = iArr3;
        }
        float[] fArr9 = this.f6082d;
        this.f6084f[i10] = f10;
        fArr9[i10] = f10;
        float[] fArr10 = this.f6083e;
        this.f6085g[i10] = f11;
        fArr10[i10] = f11;
        int[] iArr7 = this.f6086h;
        int i12 = (int) f10;
        int i13 = (int) f11;
        ViewGroup viewGroup = this.f6100v;
        int i14 = i12 < viewGroup.getLeft() + this.f6093o ? 1 : 0;
        if (i13 < viewGroup.getTop() + this.f6093o) {
            i14 |= 4;
        }
        if (i12 > viewGroup.getRight() - this.f6093o) {
            i14 |= 2;
        }
        if (i13 > viewGroup.getBottom() - this.f6093o) {
            i14 |= 8;
        }
        iArr7[i10] = i14;
        this.f6089k |= 1 << i10;
    }

    /* JADX INFO: renamed from: n */
    public final void m3159n(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if ((this.f6089k & (1 << pointerId)) != 0) {
                float x10 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                this.f6084f[pointerId] = x10;
                this.f6085g[pointerId] = y10;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m3160o(int i10) {
        this.f6100v.removeCallbacks(this.f6101w);
        if (this.f6079a != i10) {
            this.f6079a = i10;
            this.f6097s.mo3172h(i10);
            if (this.f6079a == 0) {
                this.f6098t = null;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m3161p(int i10, int i11) {
        if (this.f6099u) {
            return m3154i(i10, i11, (int) this.f6090l.getXVelocity(this.f6081c), (int) this.f6090l.getYVelocity(this.f6081c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f5  */
    /* JADX INFO: renamed from: q */
    public final boolean m3162q(MotionEvent motionEvent) {
        View viewM3153h;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m3146a();
        }
        if (this.f6090l == null) {
            this.f6090l = VelocityTracker.obtain();
        }
        this.f6090l.addMovement(motionEvent);
        c cVar = this.f6097s;
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            m3158m(x10, y10, pointerId);
            View viewM3153h2 = m3153h((int) x10, (int) y10);
            if (viewM3153h2 == this.f6098t && this.f6079a == 2) {
                m3164s(viewM3153h2, pointerId);
            }
            if ((this.f6086h[pointerId] & this.f6095q) != 0) {
                cVar.mo3170f();
            }
        } else if (actionMasked == 1) {
            m3146a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                m3146a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x11 = motionEvent.getX(actionIndex);
                float y11 = motionEvent.getY(actionIndex);
                m3158m(x11, y11, pointerId2);
                int i10 = this.f6079a;
                if (i10 == 0) {
                    if ((this.f6086h[pointerId2] & this.f6095q) != 0) {
                        cVar.mo3170f();
                    }
                } else if (i10 == 2 && (viewM3153h = m3153h((int) x11, (int) y11)) == this.f6098t) {
                    m3164s(viewM3153h, pointerId2);
                }
            } else if (actionMasked == 6) {
                m3150e(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f6082d != null && this.f6083e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i11 = 0; i11 < pointerCount; i11++) {
                int pointerId3 = motionEvent.getPointerId(i11);
                if ((this.f6089k & (1 << pointerId3)) != 0) {
                    float x12 = motionEvent.getX(i11);
                    float y12 = motionEvent.getY(i11);
                    float f10 = x12 - this.f6082d[pointerId3];
                    float f11 = y12 - this.f6083e[pointerId3];
                    View viewM3153h3 = m3153h((int) x12, (int) y12);
                    boolean z10 = viewM3153h3 != null && m3149d(viewM3153h3, f10, f11);
                    if (!z10) {
                        m3157l(f10, f11, pointerId3);
                        if (this.f6079a != 1) {
                            break;
                        }
                    } else {
                        int left = viewM3153h3.getLeft();
                        int iMo3165a = cVar.mo3165a(viewM3153h3, ((int) f10) + left);
                        int top = viewM3153h3.getTop();
                        int iMo3166b = cVar.mo3166b(viewM3153h3, ((int) f11) + top);
                        int iMo3167c = cVar.mo3167c(viewM3153h3);
                        int iMo3168d = cVar.mo3168d();
                        if ((iMo3167c == 0 || (iMo3167c > 0 && iMo3165a == left)) && (iMo3168d == 0 || (iMo3168d > 0 && iMo3166b == top))) {
                            break;
                        }
                        m3157l(f10, f11, pointerId3);
                        if (this.f6079a != 1 || (z10 && m3164s(viewM3153h3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            m3159n(motionEvent);
        }
        return this.f6079a == 1;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m3163r(View view, int i10, int i11) {
        this.f6098t = view;
        this.f6081c = -1;
        boolean zM3154i = m3154i(i10, i11, 0, 0);
        if (!zM3154i && this.f6079a == 0 && this.f6098t != null) {
            this.f6098t = null;
        }
        return zM3154i;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m3164s(View view, int i10) {
        if (view == this.f6098t && this.f6081c == i10) {
            return true;
        }
        if (view == null || !this.f6097s.mo3175k(view, i10)) {
            return false;
        }
        this.f6081c = i10;
        m3147b(view, i10);
        return true;
    }

    /* JADX INFO: renamed from: H2.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
        /* JADX INFO: renamed from: a */
        public abstract int mo3165a(View view, int i10);

        /* JADX INFO: renamed from: b */
        public abstract int mo3166b(View view, int i10);

        /* JADX INFO: renamed from: c */
        public int mo3167c(View view) {
            return 0;
        }

        /* JADX INFO: renamed from: d */
        public int mo3168d() {
            return 0;
        }

        /* JADX INFO: renamed from: h */
        public abstract void mo3172h(int i10);

        /* JADX INFO: renamed from: i */
        public abstract void mo3173i(View view, int i10, int i11);

        /* JADX INFO: renamed from: j */
        public abstract void mo3174j(View view, float f10, float f11);

        /* JADX INFO: renamed from: k */
        public abstract boolean mo3175k(View view, int i10);

        /* JADX INFO: renamed from: f */
        public void mo3170f() {
        }

        /* JADX INFO: renamed from: e */
        public void mo3169e(int i10, int i11) {
        }

        /* JADX INFO: renamed from: g */
        public void mo3171g(View view, int i10) {
        }
    }
}
