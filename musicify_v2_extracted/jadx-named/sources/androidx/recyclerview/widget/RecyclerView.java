package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.BaseInterpolator;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import bi.C10076o;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import p000A.C0004e;
import p024B2.C0222b;
import p108F.C1202b0;
import p108F.C1226u;
import p111F2.C1236a;
import p111F2.InterfaceC1237b;
import p118F9.C1357c;
import p132G2.AbstractC1485a;
import p150H.C1787a;
import p179I8.C2316a;
import p195J3.C2495e;
import p576c5.C10134a;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24879a;
import p943x2.C24891m;
import p943x2.InterfaceC24890l;
import p965y2.C25281j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements InterfaceC24890l {

    /* JADX INFO: renamed from: d1 */
    public static final int[] f33626d1 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: e1 */
    public static final float f33627e1 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: f1 */
    public static final boolean f33628f1 = true;

    /* JADX INFO: renamed from: g1 */
    public static final boolean f33629g1 = true;

    /* JADX INFO: renamed from: h1 */
    public static final boolean f33630h1 = true;

    /* JADX INFO: renamed from: i1 */
    public static final Class<?>[] f33631i1;

    /* JADX INFO: renamed from: j1 */
    public static final InterpolatorC9402c f33632j1;

    /* JADX INFO: renamed from: k1 */
    public static final C9396A f33633k1;

    /* JADX INFO: renamed from: A0 */
    public int f33634A0;

    /* JADX INFO: renamed from: B0 */
    public AbstractC9416q f33635B0;

    /* JADX INFO: renamed from: C0 */
    public final int f33636C0;

    /* JADX INFO: renamed from: D0 */
    public final int f33637D0;

    /* JADX INFO: renamed from: E0 */
    public final float f33638E0;

    /* JADX INFO: renamed from: F0 */
    public final float f33639F0;

    /* JADX INFO: renamed from: G0 */
    public boolean f33640G0;

    /* JADX INFO: renamed from: H */
    public AbstractC9413n f33641H;

    /* JADX INFO: renamed from: H0 */
    public final RunnableC9398C f33642H0;

    /* JADX INFO: renamed from: I0 */
    public RunnableC9446o f33643I0;

    /* JADX INFO: renamed from: J0 */
    public final RunnableC9446o.b f33644J0;

    /* JADX INFO: renamed from: K0 */
    public final C9425z f33645K0;

    /* JADX INFO: renamed from: L */
    public InterfaceC9421v f33646L;

    /* JADX INFO: renamed from: L0 */
    public AbstractC9418s f33647L0;

    /* JADX INFO: renamed from: M */
    public final ArrayList f33648M;

    /* JADX INFO: renamed from: M0 */
    public ArrayList f33649M0;

    /* JADX INFO: renamed from: N0 */
    public boolean f33650N0;

    /* JADX INFO: renamed from: O0 */
    public boolean f33651O0;

    /* JADX INFO: renamed from: P0 */
    public final C9411l f33652P0;

    /* JADX INFO: renamed from: Q */
    public final ArrayList<AbstractC9412m> f33653Q;

    /* JADX INFO: renamed from: Q0 */
    public boolean f33654Q0;

    /* JADX INFO: renamed from: R0 */
    public C9382D f33655R0;

    /* JADX INFO: renamed from: S0 */
    public final int[] f33656S0;

    /* JADX INFO: renamed from: T */
    public final ArrayList<InterfaceC9417r> f33657T;

    /* JADX INFO: renamed from: T0 */
    public C24891m f33658T0;

    /* JADX INFO: renamed from: U */
    public InterfaceC9417r f33659U;

    /* JADX INFO: renamed from: U0 */
    public final int[] f33660U0;

    /* JADX INFO: renamed from: V */
    public boolean f33661V;

    /* JADX INFO: renamed from: V0 */
    public final int[] f33662V0;

    /* JADX INFO: renamed from: W */
    public boolean f33663W;

    /* JADX INFO: renamed from: W0 */
    public final int[] f33664W0;

    /* JADX INFO: renamed from: X0 */
    public final ArrayList f33665X0;

    /* JADX INFO: renamed from: Y0 */
    public final RunnableC9401b f33666Y0;

    /* JADX INFO: renamed from: Z0 */
    public boolean f33667Z0;

    /* JADX INFO: renamed from: a */
    public final float f33668a;

    /* JADX INFO: renamed from: a0 */
    public boolean f33669a0;

    /* JADX INFO: renamed from: a1 */
    public int f33670a1;

    /* JADX INFO: renamed from: b */
    public final C9422w f33671b;

    /* JADX INFO: renamed from: b0 */
    public int f33672b0;

    /* JADX INFO: renamed from: b1 */
    public int f33673b1;

    /* JADX INFO: renamed from: c */
    public final C9420u f33674c;

    /* JADX INFO: renamed from: c0 */
    public boolean f33675c0;

    /* JADX INFO: renamed from: c1 */
    public final C9403d f33676c1;

    /* JADX INFO: renamed from: d */
    public C9423x f33677d;

    /* JADX INFO: renamed from: d0 */
    public boolean f33678d0;

    /* JADX INFO: renamed from: e */
    public final C9432a f33679e;

    /* JADX INFO: renamed from: e0 */
    public boolean f33680e0;

    /* JADX INFO: renamed from: f */
    public final C9437f f33681f;

    /* JADX INFO: renamed from: f0 */
    public int f33682f0;

    /* JADX INFO: renamed from: g */
    public final C9391J f33683g;

    /* JADX INFO: renamed from: g0 */
    public boolean f33684g0;

    /* JADX INFO: renamed from: h */
    public boolean f33685h;

    /* JADX INFO: renamed from: h0 */
    public final AccessibilityManager f33686h0;

    /* JADX INFO: renamed from: i0 */
    public ArrayList f33687i0;

    /* JADX INFO: renamed from: j */
    public final RunnableC9400a f33688j;

    /* JADX INFO: renamed from: j0 */
    public boolean f33689j0;

    /* JADX INFO: renamed from: k */
    public final Rect f33690k;

    /* JADX INFO: renamed from: k0 */
    public boolean f33691k0;

    /* JADX INFO: renamed from: l */
    public final Rect f33692l;

    /* JADX INFO: renamed from: l0 */
    public int f33693l0;

    /* JADX INFO: renamed from: m0 */
    public int f33694m0;

    /* JADX INFO: renamed from: n0 */
    public C9409j f33695n0;

    /* JADX INFO: renamed from: o0 */
    public EdgeEffect f33696o0;

    /* JADX INFO: renamed from: p0 */
    public EdgeEffect f33697p0;

    /* JADX INFO: renamed from: q0 */
    public EdgeEffect f33698q0;

    /* JADX INFO: renamed from: r0 */
    public EdgeEffect f33699r0;

    /* JADX INFO: renamed from: s0 */
    public AbstractC9410k f33700s0;

    /* JADX INFO: renamed from: t0 */
    public int f33701t0;

    /* JADX INFO: renamed from: u0 */
    public int f33702u0;

    /* JADX INFO: renamed from: v0 */
    public VelocityTracker f33703v0;

    /* JADX INFO: renamed from: w0 */
    public int f33704w0;

    /* JADX INFO: renamed from: x */
    public final RectF f33705x;

    /* JADX INFO: renamed from: x0 */
    public int f33706x0;

    /* JADX INFO: renamed from: y */
    public AbstractC9405f f33707y;

    /* JADX INFO: renamed from: y0 */
    public int f33708y0;

    /* JADX INFO: renamed from: z0 */
    public int f33709z0;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$A */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9396A extends C9409j {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$B */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC9397B {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$C */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC9398C implements Runnable {

        /* JADX INFO: renamed from: a */
        public int f33710a;

        /* JADX INFO: renamed from: b */
        public int f33711b;

        /* JADX INFO: renamed from: c */
        public OverScroller f33712c;

        /* JADX INFO: renamed from: d */
        public Interpolator f33713d;

        /* JADX INFO: renamed from: e */
        public boolean f33714e;

        /* JADX INFO: renamed from: f */
        public boolean f33715f;

        public RunnableC9398C() {
            InterpolatorC9402c interpolatorC9402c = RecyclerView.f33632j1;
            this.f33713d = interpolatorC9402c;
            this.f33714e = false;
            this.f33715f = false;
            this.f33712c = new OverScroller(RecyclerView.this.getContext(), interpolatorC9402c);
        }

        /* JADX INFO: renamed from: a */
        public final void m13509a(int i10, int i11) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.setScrollState(2);
            this.f33711b = 0;
            this.f33710a = 0;
            Interpolator interpolator = this.f33713d;
            InterpolatorC9402c interpolatorC9402c = RecyclerView.f33632j1;
            if (interpolator != interpolatorC9402c) {
                this.f33713d = interpolatorC9402c;
                this.f33712c = new OverScroller(recyclerView.getContext(), interpolatorC9402c);
            }
            this.f33712c.fling(0, 0, i10, i11, Integer.MIN_VALUE, Log.LOG_LEVEL_OFF, Integer.MIN_VALUE, Log.LOG_LEVEL_OFF);
            m13510b();
        }

        /* JADX INFO: renamed from: b */
        public final void m13510b() {
            if (this.f33714e) {
                this.f33715f = true;
                return;
            }
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.removeCallbacks(this);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            recyclerView.postOnAnimation(this);
        }

        /* JADX INFO: renamed from: c */
        public final void m13511c(int i10, int i11, int i12, BaseInterpolator baseInterpolator) {
            RecyclerView recyclerView = RecyclerView.this;
            if (i12 == Integer.MIN_VALUE) {
                int iAbs = Math.abs(i10);
                int iAbs2 = Math.abs(i11);
                boolean z10 = iAbs > iAbs2;
                int width = z10 ? recyclerView.getWidth() : recyclerView.getHeight();
                if (!z10) {
                    iAbs = iAbs2;
                }
                i12 = Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
            }
            int i13 = i12;
            Interpolator interpolator = baseInterpolator;
            if (baseInterpolator == null) {
                interpolator = RecyclerView.f33632j1;
            }
            if (this.f33713d != interpolator) {
                this.f33713d = interpolator;
                this.f33712c = new OverScroller(recyclerView.getContext(), interpolator);
            }
            this.f33711b = 0;
            this.f33710a = 0;
            recyclerView.setScrollState(2);
            this.f33712c.startScroll(0, 0, i10, i11, i13);
            m13510b();
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10;
            int i11;
            int i12;
            int i13;
            int i14;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f33641H == null) {
                recyclerView.removeCallbacks(this);
                this.f33712c.abortAnimation();
                return;
            }
            this.f33715f = false;
            this.f33714e = true;
            recyclerView.m13488p();
            OverScroller overScroller = this.f33712c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i15 = currX - this.f33710a;
                int i16 = currY - this.f33711b;
                this.f33710a = currX;
                this.f33711b = currY;
                int iM13441o = RecyclerView.m13441o(i15, recyclerView.f33696o0, recyclerView.f33698q0, recyclerView.getWidth());
                int iM13441o2 = RecyclerView.m13441o(i16, recyclerView.f33697p0, recyclerView.f33699r0, recyclerView.getHeight());
                int[] iArr = recyclerView.f33664W0;
                iArr[0] = 0;
                iArr[1] = 0;
                boolean zM13500v = recyclerView.m13500v(iM13441o, iM13441o2, 1, iArr, null);
                int[] iArr2 = recyclerView.f33664W0;
                if (zM13500v) {
                    iM13441o -= iArr2[0];
                    iM13441o2 -= iArr2[1];
                }
                if (recyclerView.getOverScrollMode() != 2) {
                    recyclerView.m13485n(iM13441o, iM13441o2);
                }
                if (recyclerView.f33707y != null) {
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    recyclerView.m13489p0(iM13441o, iM13441o2, iArr2);
                    int i17 = iArr2[0];
                    int i18 = iArr2[1];
                    int i19 = iM13441o - i17;
                    int i20 = iM13441o2 - i18;
                    AbstractC9424y abstractC9424y = recyclerView.f33641H.f33759e;
                    if (abstractC9424y != null && !abstractC9424y.f33798d && abstractC9424y.f33799e) {
                        int iM13638b = recyclerView.f33645K0.m13638b();
                        if (iM13638b == 0) {
                            abstractC9424y.m13634f();
                        } else if (abstractC9424y.f33795a >= iM13638b) {
                            abstractC9424y.f33795a = iM13638b - 1;
                            abstractC9424y.m13631b(i17, i18);
                        } else {
                            abstractC9424y.m13631b(i17, i18);
                        }
                    }
                    i10 = i19;
                    i12 = i17;
                    i11 = i20;
                    i13 = i18;
                } else {
                    i10 = iM13441o;
                    i11 = iM13441o2;
                    i12 = 0;
                    i13 = 0;
                }
                if (!recyclerView.f33653Q.isEmpty()) {
                    recyclerView.invalidate();
                }
                int[] iArr3 = recyclerView.f33664W0;
                iArr3[0] = 0;
                iArr3[1] = 0;
                recyclerView.m13502w(i12, i13, i10, i11, null, 1, iArr3);
                int i21 = i10 - iArr2[0];
                int i22 = i11 - iArr2[1];
                if (i12 != 0 || i13 != 0) {
                    recyclerView.m13504x(i12, i13);
                }
                if (!recyclerView.awakenScrollBars()) {
                    recyclerView.invalidate();
                }
                boolean z10 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i21 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i22 != 0));
                AbstractC9424y abstractC9424y2 = recyclerView.f33641H.f33759e;
                if ((abstractC9424y2 == null || !abstractC9424y2.f33798d) && z10) {
                    if (recyclerView.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i21 < 0) {
                            i14 = -currVelocity;
                        } else {
                            i14 = i21 > 0 ? currVelocity : 0;
                        }
                        if (i22 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i22 <= 0) {
                            currVelocity = 0;
                        }
                        if (i14 < 0) {
                            recyclerView.m13508z();
                            if (recyclerView.f33696o0.isFinished()) {
                                recyclerView.f33696o0.onAbsorb(-i14);
                            }
                        } else if (i14 > 0) {
                            recyclerView.m13442A();
                            if (recyclerView.f33698q0.isFinished()) {
                                recyclerView.f33698q0.onAbsorb(i14);
                            }
                        }
                        if (currVelocity < 0) {
                            recyclerView.m13443B();
                            if (recyclerView.f33697p0.isFinished()) {
                                recyclerView.f33697p0.onAbsorb(-currVelocity);
                            }
                        } else if (currVelocity > 0) {
                            recyclerView.m13506y();
                            if (recyclerView.f33699r0.isFinished()) {
                                recyclerView.f33699r0.onAbsorb(currVelocity);
                            }
                        }
                        if (i14 != 0 || currVelocity != 0) {
                            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                            recyclerView.postInvalidateOnAnimation();
                        }
                    }
                    if (RecyclerView.f33630h1) {
                        RunnableC9446o.b bVar = recyclerView.f33644J0;
                        int[] iArr4 = bVar.f34032c;
                        if (iArr4 != null) {
                            Arrays.fill(iArr4, -1);
                        }
                        bVar.f34033d = 0;
                    }
                } else {
                    m13510b();
                    RunnableC9446o runnableC9446o = recyclerView.f33643I0;
                    if (runnableC9446o != null) {
                        runnableC9446o.m13747a(recyclerView, i12, i13);
                    }
                }
            }
            AbstractC9424y abstractC9424y3 = recyclerView.f33641H.f33759e;
            if (abstractC9424y3 != null && abstractC9424y3.f33798d) {
                abstractC9424y3.m13631b(0, 0);
            }
            this.f33714e = false;
            if (!this.f33715f) {
                recyclerView.setScrollState(0);
                recyclerView.m13505x0(1);
            } else {
                recyclerView.removeCallbacks(this);
                WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                recyclerView.postOnAnimation(this);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$D */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC9399D {

        /* JADX INFO: renamed from: t */
        public static final List<Object> f33717t = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: a */
        public final View f33718a;

        /* JADX INFO: renamed from: b */
        public WeakReference<RecyclerView> f33719b;

        /* JADX INFO: renamed from: j */
        public int f33727j;

        /* JADX INFO: renamed from: r */
        public RecyclerView f33735r;

        /* JADX INFO: renamed from: s */
        public AbstractC9405f<? extends AbstractC9399D> f33736s;

        /* JADX INFO: renamed from: c */
        public int f33720c = -1;

        /* JADX INFO: renamed from: d */
        public int f33721d = -1;

        /* JADX INFO: renamed from: e */
        public long f33722e = -1;

        /* JADX INFO: renamed from: f */
        public int f33723f = -1;

        /* JADX INFO: renamed from: g */
        public int f33724g = -1;

        /* JADX INFO: renamed from: h */
        public AbstractC9399D f33725h = null;

        /* JADX INFO: renamed from: i */
        public AbstractC9399D f33726i = null;

        /* JADX INFO: renamed from: k */
        public ArrayList f33728k = null;

        /* JADX INFO: renamed from: l */
        public List<Object> f33729l = null;

        /* JADX INFO: renamed from: m */
        public int f33730m = 0;

        /* JADX INFO: renamed from: n */
        public C9420u f33731n = null;

        /* JADX INFO: renamed from: o */
        public boolean f33732o = false;

        /* JADX INFO: renamed from: p */
        public int f33733p = 0;

        /* JADX INFO: renamed from: q */
        public int f33734q = -1;

        public AbstractC9399D(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f33718a = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m13512a(int i10) {
            this.f33727j = i10 | this.f33727j;
        }

        /* JADX INFO: renamed from: b */
        public final int m13513b() {
            RecyclerView recyclerView = this.f33735r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.m13451K(this);
        }

        /* JADX INFO: renamed from: c */
        public final int m13514c() {
            RecyclerView recyclerView;
            AbstractC9405f<? extends AbstractC9399D> adapter;
            int iM13451K;
            if (this.f33736s == null || (recyclerView = this.f33735r) == null || (adapter = recyclerView.getAdapter()) == null || (iM13451K = this.f33735r.m13451K(this)) == -1 || this.f33736s != adapter) {
                return -1;
            }
            return iM13451K;
        }

        /* JADX INFO: renamed from: d */
        public final int m13515d() {
            int i10 = this.f33724g;
            return i10 == -1 ? this.f33720c : i10;
        }

        /* JADX INFO: renamed from: e */
        public final List<Object> m13516e() {
            ArrayList arrayList;
            return ((this.f33727j & 1024) != 0 || (arrayList = this.f33728k) == null || arrayList.size() == 0) ? f33717t : this.f33729l;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m13517f() {
            View view = this.f33718a;
            return (view.getParent() == null || view.getParent() == this.f33735r) ? false : true;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m13518g() {
            return (this.f33727j & 1) != 0;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m13519h() {
            return (this.f33727j & 4) != 0;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m13520i() {
            if ((this.f33727j & 16) != 0) {
                return false;
            }
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            return !this.f33718a.hasTransientState();
        }

        /* JADX INFO: renamed from: j */
        public final boolean m13521j() {
            return (this.f33727j & 8) != 0;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m13522k() {
            return this.f33731n != null;
        }

        /* JADX INFO: renamed from: l */
        public final boolean m13523l() {
            return (this.f33727j & 256) != 0;
        }

        /* JADX INFO: renamed from: m */
        public final boolean m13524m() {
            return (this.f33727j & 2) != 0;
        }

        /* JADX INFO: renamed from: n */
        public final void m13525n(int i10, boolean z10) {
            if (this.f33721d == -1) {
                this.f33721d = this.f33720c;
            }
            if (this.f33724g == -1) {
                this.f33724g = this.f33720c;
            }
            if (z10) {
                this.f33724g += i10;
            }
            this.f33720c += i10;
            View view = this.f33718a;
            if (view.getLayoutParams() != null) {
                ((C9414o) view.getLayoutParams()).f33776c = true;
            }
        }

        /* JADX INFO: renamed from: o */
        public final void m13526o() {
            this.f33727j = 0;
            this.f33720c = -1;
            this.f33721d = -1;
            this.f33722e = -1L;
            this.f33724g = -1;
            this.f33730m = 0;
            this.f33725h = null;
            this.f33726i = null;
            ArrayList arrayList = this.f33728k;
            if (arrayList != null) {
                arrayList.clear();
            }
            this.f33727j &= -1025;
            this.f33733p = 0;
            this.f33734q = -1;
            RecyclerView.m13440l(this);
        }

        /* JADX INFO: renamed from: p */
        public final void m13527p(boolean z10) {
            int i10 = this.f33730m;
            int i11 = z10 ? i10 - 1 : i10 + 1;
            this.f33730m = i11;
            if (i11 < 0) {
                this.f33730m = 0;
                toString();
            } else if (!z10 && i11 == 1) {
                this.f33727j |= 16;
            } else if (z10 && i11 == 0) {
                this.f33727j &= -17;
            }
        }

        /* JADX INFO: renamed from: q */
        public final boolean m13528q() {
            return (this.f33727j & 128) != 0;
        }

        /* JADX INFO: renamed from: r */
        public final boolean m13529r() {
            return (this.f33727j & 32) != 0;
        }

        public String toString() {
            StringBuilder sbM32e = C0004e.m32e(getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName(), "{");
            sbM32e.append(Integer.toHexString(hashCode()));
            sbM32e.append(" position=");
            sbM32e.append(this.f33720c);
            sbM32e.append(" id=");
            sbM32e.append(this.f33722e);
            sbM32e.append(", oldPos=");
            sbM32e.append(this.f33721d);
            sbM32e.append(", pLpos:");
            sbM32e.append(this.f33724g);
            StringBuilder sb2 = new StringBuilder(sbM32e.toString());
            if (m13522k()) {
                sb2.append(" scrap ");
                sb2.append(this.f33732o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (m13519h()) {
                sb2.append(" invalid");
            }
            if (!m13518g()) {
                sb2.append(" unbound");
            }
            if ((this.f33727j & 2) != 0) {
                sb2.append(" update");
            }
            if (m13521j()) {
                sb2.append(" removed");
            }
            if (m13528q()) {
                sb2.append(" ignored");
            }
            if (m13523l()) {
                sb2.append(" tmpDetached");
            }
            if (!m13520i()) {
                sb2.append(" not recyclable(" + this.f33730m + ")");
            }
            if ((this.f33727j & 512) != 0 || m13519h()) {
                sb2.append(" undefined adapter position");
            }
            if (this.f33718a.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append("}");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$a */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC9400a implements Runnable {
        public RunnableC9400a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f33669a0 || recyclerView.isLayoutRequested()) {
                return;
            }
            if (!recyclerView.f33661V) {
                recyclerView.requestLayout();
            } else if (recyclerView.f33678d0) {
                recyclerView.f33675c0 = true;
            } else {
                recyclerView.m13488p();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$b */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC9401b implements Runnable {
        public RunnableC9401b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView recyclerView = RecyclerView.this;
            AbstractC9410k abstractC9410k = recyclerView.f33700s0;
            if (abstractC9410k != null) {
                abstractC9410k.mo13556j();
            }
            recyclerView.f33654Q0 = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$c */
    /* JADX INFO: compiled from: MusicApp */
    public class InterpolatorC9402c implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$d */
    /* JADX INFO: compiled from: MusicApp */
    public class C9403d {
        public C9403d() {
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001d  */
        /* JADX INFO: renamed from: a */
        public final void m13530a(AbstractC9399D abstractC9399D, AbstractC9410k.b bVar, AbstractC9410k.b bVar2) {
            boolean zMo13311m;
            RecyclerView recyclerView = RecyclerView.this;
            abstractC9399D.m13527p(false);
            AbstractC9384F abstractC9384F = (AbstractC9384F) recyclerView.f33700s0;
            if (bVar != null) {
                abstractC9384F.getClass();
                int i10 = bVar.f33750a;
                int i11 = bVar2.f33750a;
                if (i10 == i11 && bVar.f33751b == bVar2.f33751b) {
                    abstractC9384F.mo13309k(abstractC9399D);
                    zMo13311m = true;
                } else {
                    zMo13311m = abstractC9384F.mo13311m(abstractC9399D, i10, bVar.f33751b, i11, bVar2.f33751b);
                }
            } else {
                abstractC9384F.mo13309k(abstractC9399D);
                zMo13311m = true;
            }
            if (zMo13311m) {
                recyclerView.m13467c0();
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m13531b(AbstractC9399D abstractC9399D, AbstractC9410k.b bVar, AbstractC9410k.b bVar2) {
            boolean zMo13311m;
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f33674c.m13626o(abstractC9399D);
            recyclerView.m13470f(abstractC9399D);
            abstractC9399D.m13527p(false);
            AbstractC9384F abstractC9384F = (AbstractC9384F) recyclerView.f33700s0;
            abstractC9384F.getClass();
            int i10 = bVar.f33750a;
            int i11 = bVar.f33751b;
            View view = abstractC9399D.f33718a;
            int left = bVar2 == null ? view.getLeft() : bVar2.f33750a;
            int top = bVar2 == null ? view.getTop() : bVar2.f33751b;
            if (abstractC9399D.m13521j() || (i10 == left && i11 == top)) {
                abstractC9384F.mo13312n(abstractC9399D);
                zMo13311m = true;
            } else {
                view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                zMo13311m = abstractC9384F.mo13311m(abstractC9399D, i10, i11, left, top);
            }
            if (zMo13311m) {
                recyclerView.m13467c0();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$e */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C9404e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33740a;

        static {
            int[] iArr = new int[AbstractC9405f.a.values().length];
            f33740a = iArr;
            try {
                iArr[AbstractC9405f.a.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33740a[AbstractC9405f.a.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9406g extends Observable<AbstractC9407h> {
        /* JADX INFO: renamed from: a */
        public final boolean m13541a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        /* JADX INFO: renamed from: b */
        public final void m13542b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC9407h) ((Observable) this).mObservers.get(size)).mo206a();
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m13543c(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC9407h) ((Observable) this).mObservers.get(size)).mo210e(i10, i11);
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m13544d(int i10, int i11, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC9407h) ((Observable) this).mObservers.get(size)).mo208c(i10, i11, obj);
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m13545e(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC9407h) ((Observable) this).mObservers.get(size)).mo209d(i10, i11);
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m13546f(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC9407h) ((Observable) this).mObservers.get(size)).mo211f(i10, i11);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$i */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC9408i {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$j */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9409j {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$l */
    /* JADX INFO: compiled from: MusicApp */
    public class C9411l {
        public C9411l() {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$p */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC9415p {
        /* JADX INFO: renamed from: b */
        void mo506b(View view);

        /* JADX INFO: renamed from: d */
        void mo507d(View view);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$q */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC9416q {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo13318a(int i10, int i11);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$r */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC9417r {
        /* JADX INFO: renamed from: a */
        void mo13605a(RecyclerView recyclerView, MotionEvent motionEvent);

        /* JADX INFO: renamed from: c */
        boolean mo13606c(RecyclerView recyclerView, MotionEvent motionEvent);

        /* JADX INFO: renamed from: e */
        void mo13607e(boolean z10);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$t */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9419t {

        /* JADX INFO: renamed from: a */
        public final SparseArray<a> f33778a = new SparseArray<>();

        /* JADX INFO: renamed from: b */
        public int f33779b = 0;

        /* JADX INFO: renamed from: c */
        public final Set<AbstractC9405f<?>> f33780c = Collections.newSetFromMap(new IdentityHashMap());

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$t$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a */
            public final ArrayList<AbstractC9399D> f33781a = new ArrayList<>();

            /* JADX INFO: renamed from: b */
            public final int f33782b = 5;

            /* JADX INFO: renamed from: c */
            public long f33783c = 0;

            /* JADX INFO: renamed from: d */
            public long f33784d = 0;
        }

        /* JADX INFO: renamed from: a */
        public void mo13608a() {
            int i10 = 0;
            while (true) {
                SparseArray<a> sparseArray = this.f33778a;
                if (i10 >= sparseArray.size()) {
                    return;
                }
                a aVarValueAt = sparseArray.valueAt(i10);
                Iterator<AbstractC9399D> it = aVarValueAt.f33781a.iterator();
                while (it.hasNext()) {
                    C1236a.m2151c(it.next().f33718a);
                }
                aVarValueAt.f33781a.clear();
                i10++;
            }
        }

        /* JADX INFO: renamed from: b */
        public AbstractC9399D mo13609b(int i10) {
            a aVar = this.f33778a.get(i10);
            if (aVar == null) {
                return null;
            }
            ArrayList<AbstractC9399D> arrayList = aVar.f33781a;
            if (arrayList.isEmpty()) {
                return null;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).m13517f()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final a m13610c(int i10) {
            SparseArray<a> sparseArray = this.f33778a;
            a aVar = sparseArray.get(i10);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            sparseArray.put(i10, aVar2);
            return aVar2;
        }

        /* JADX INFO: renamed from: d */
        public void mo13611d(AbstractC9399D abstractC9399D) {
            int i10 = abstractC9399D.f33723f;
            ArrayList<AbstractC9399D> arrayList = m13610c(i10).f33781a;
            if (this.f33778a.get(i10).f33782b <= arrayList.size()) {
                C1236a.m2151c(abstractC9399D.f33718a);
            } else {
                abstractC9399D.m13526o();
                arrayList.add(abstractC9399D);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$u */
    /* JADX INFO: compiled from: MusicApp */
    public final class C9420u {

        /* JADX INFO: renamed from: a */
        public final ArrayList<AbstractC9399D> f33785a;

        /* JADX INFO: renamed from: b */
        public ArrayList<AbstractC9399D> f33786b;

        /* JADX INFO: renamed from: c */
        public final ArrayList<AbstractC9399D> f33787c;

        /* JADX INFO: renamed from: d */
        public final List<AbstractC9399D> f33788d;

        /* JADX INFO: renamed from: e */
        public int f33789e;

        /* JADX INFO: renamed from: f */
        public int f33790f;

        /* JADX INFO: renamed from: g */
        public C9419t f33791g;

        public C9420u() {
            ArrayList<AbstractC9399D> arrayList = new ArrayList<>();
            this.f33785a = arrayList;
            this.f33786b = null;
            this.f33787c = new ArrayList<>();
            this.f33788d = Collections.unmodifiableList(arrayList);
            this.f33789e = 2;
            this.f33790f = 2;
        }

        /* JADX INFO: renamed from: a */
        public final void m13612a(AbstractC9399D abstractC9399D, boolean z10) {
            RecyclerView.m13440l(abstractC9399D);
            RecyclerView recyclerView = RecyclerView.this;
            C9382D c9382d = recyclerView.f33655R0;
            if (c9382d != null) {
                C24879a c24879aMo9856j = c9382d.mo9856j();
                boolean z11 = c24879aMo9856j instanceof C9382D.a;
                View view = abstractC9399D.f33718a;
                C24861E.m30926k(view, z11 ? (C24879a) ((C9382D.a) c24879aMo9856j).f33551e.remove(view) : null);
            }
            if (z10) {
                InterfaceC9421v interfaceC9421v = recyclerView.f33646L;
                if (interfaceC9421v != null) {
                    interfaceC9421v.m13628a();
                }
                ArrayList arrayList = recyclerView.f33648M;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((InterfaceC9421v) arrayList.get(i10)).m13628a();
                }
                AbstractC9405f abstractC9405f = recyclerView.f33707y;
                if (abstractC9405f != null) {
                    abstractC9405f.mo201s(abstractC9399D);
                }
                if (recyclerView.f33645K0 != null) {
                    recyclerView.f33683g.m13380d(abstractC9399D);
                }
            }
            abstractC9399D.f33736s = null;
            abstractC9399D.f33735r = null;
            m13615d().mo13611d(abstractC9399D);
        }

        /* JADX INFO: renamed from: b */
        public final void m13613b() {
            this.f33785a.clear();
            m13619h();
        }

        /* JADX INFO: renamed from: c */
        public final int m13614c(int i10) {
            RecyclerView recyclerView = RecyclerView.this;
            if (i10 >= 0 && i10 < recyclerView.f33645K0.m13638b()) {
                return !recyclerView.f33645K0.f33814g ? i10 : recyclerView.f33679e.m13697f(i10, 0);
            }
            StringBuilder sbM3981c = C2495e.m3981c(i10, "invalid position ", ". State item count is ");
            sbM3981c.append(recyclerView.f33645K0.m13638b());
            sbM3981c.append(recyclerView.m13444C());
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }

        /* JADX INFO: renamed from: d */
        public final C9419t m13615d() {
            if (this.f33791g == null) {
                this.f33791g = new C9419t();
                m13617f();
            }
            return this.f33791g;
        }

        /* JADX INFO: renamed from: e */
        public final View m13616e(int i10) {
            return m13625n(i10, Long.MAX_VALUE).f33718a;
        }

        /* JADX INFO: renamed from: f */
        public final void m13617f() {
            RecyclerView recyclerView;
            AbstractC9405f<?> abstractC9405f;
            C9419t c9419t = this.f33791g;
            if (c9419t == null || (abstractC9405f = (recyclerView = RecyclerView.this).f33707y) == null || !recyclerView.f33661V) {
                return;
            }
            c9419t.f33780c.add(abstractC9405f);
        }

        /* JADX INFO: renamed from: g */
        public final void m13618g(AbstractC9405f<?> abstractC9405f, boolean z10) {
            C9419t c9419t = this.f33791g;
            if (c9419t == null) {
                return;
            }
            Set<AbstractC9405f<?>> set = c9419t.f33780c;
            set.remove(abstractC9405f);
            if (set.size() != 0 || z10) {
                return;
            }
            int i10 = 0;
            while (true) {
                SparseArray<C9419t.a> sparseArray = c9419t.f33778a;
                if (i10 >= sparseArray.size()) {
                    return;
                }
                ArrayList<AbstractC9399D> arrayList = sparseArray.get(sparseArray.keyAt(i10)).f33781a;
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    C1236a.m2151c(arrayList.get(i11).f33718a);
                }
                i10++;
            }
        }

        /* JADX INFO: renamed from: h */
        public final void m13619h() {
            ArrayList<AbstractC9399D> arrayList = this.f33787c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                m13620i(size);
            }
            arrayList.clear();
            if (RecyclerView.f33630h1) {
                RunnableC9446o.b bVar = RecyclerView.this.f33644J0;
                int[] iArr = bVar.f34032c;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                bVar.f34033d = 0;
            }
        }

        /* JADX INFO: renamed from: i */
        public final void m13620i(int i10) {
            ArrayList<AbstractC9399D> arrayList = this.f33787c;
            m13612a(arrayList.get(i10), true);
            arrayList.remove(i10);
        }

        /* JADX INFO: renamed from: j */
        public final void m13621j(View view) {
            AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(view);
            boolean zM13523l = abstractC9399DM13435O.m13523l();
            RecyclerView recyclerView = RecyclerView.this;
            if (zM13523l) {
                recyclerView.removeDetachedView(view, false);
            }
            if (abstractC9399DM13435O.m13522k()) {
                abstractC9399DM13435O.f33731n.m13626o(abstractC9399DM13435O);
            } else if (abstractC9399DM13435O.m13529r()) {
                abstractC9399DM13435O.f33727j &= -33;
            }
            m13622k(abstractC9399DM13435O);
            if (recyclerView.f33700s0 == null || abstractC9399DM13435O.m13520i()) {
                return;
            }
            recyclerView.f33700s0.mo13551e(abstractC9399DM13435O);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0030  */
        /* JADX WARN: Code duplicated, block: B:47:0x0082  */
        /* JADX WARN: Code duplicated, block: B:49:0x0090  */
        /* JADX WARN: Code duplicated, block: B:51:0x0097  */
        /* JADX WARN: Code duplicated, block: B:54:0x00a0 A[LOOP:2: B:50:0x0095->B:54:0x00a0, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:80:0x00a3 A[EDGE_INSN: B:80:0x00a3->B:55:0x00a3 BREAK  A[LOOP:1: B:46:0x0080->B:53:0x009d], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:81:0x00a3 A[EDGE_INSN: B:81:0x00a3->B:55:0x00a3 BREAK  A[LOOP:1: B:46:0x0080->B:53:0x009d, LOOP_LABEL: LOOP:1: B:46:0x0080->B:53:0x009d], SYNTHETIC] */
        /* JADX INFO: renamed from: k */
        public final void m13622k(AbstractC9399D abstractC9399D) {
            boolean z10;
            boolean z11;
            int i10;
            int i11;
            RunnableC9446o.b bVar;
            int i12;
            int i13;
            boolean zM13522k = abstractC9399D.m13522k();
            RecyclerView recyclerView = RecyclerView.this;
            boolean z12 = false;
            boolean z13 = true;
            View view = abstractC9399D.f33718a;
            if (zM13522k || view.getParent() != null) {
                StringBuilder sb2 = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
                sb2.append(abstractC9399D.m13522k());
                sb2.append(" isAttached:");
                sb2.append(view.getParent() != null);
                sb2.append(recyclerView.m13444C());
                throw new IllegalArgumentException(sb2.toString());
            }
            if (abstractC9399D.m13523l()) {
                StringBuilder sb3 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
                sb3.append(abstractC9399D);
                throw new IllegalArgumentException(C1787a.m3017c(recyclerView, sb3));
            }
            if (abstractC9399D.m13528q()) {
                throw new IllegalArgumentException(C1787a.m3017c(recyclerView, new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
            }
            if ((abstractC9399D.f33727j & 16) == 0) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                if (view.hasTransientState()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            AbstractC9405f abstractC9405f = recyclerView.f33707y;
            if ((abstractC9405f != null && z10 && abstractC9405f.mo199p(abstractC9399D)) || abstractC9399D.m13520i()) {
                if (this.f33790f <= 0 || (abstractC9399D.f33727j & 526) != 0) {
                    z11 = false;
                } else {
                    ArrayList<AbstractC9399D> arrayList = this.f33787c;
                    int size = arrayList.size();
                    if (size >= this.f33790f && size > 0) {
                        m13620i(0);
                        size--;
                    }
                    if (RecyclerView.f33630h1 && size > 0) {
                        RunnableC9446o.b bVar2 = recyclerView.f33644J0;
                        int i14 = abstractC9399D.f33720c;
                        if (bVar2.f34032c != null) {
                            int i15 = bVar2.f34033d * 2;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= i15) {
                                    i10 = size - 1;
                                    loop1: while (i10 >= 0) {
                                        i11 = arrayList.get(i10).f33720c;
                                        bVar = recyclerView.f33644J0;
                                        if (bVar.f34032c != null) {
                                            break;
                                        }
                                        i12 = bVar.f34033d * 2;
                                        i13 = 0;
                                        while (true) {
                                            if (i13 < i12) {
                                                break loop1;
                                            } else if (bVar.f34032c[i13] == i11) {
                                                break;
                                            } else {
                                                i13 += 2;
                                            }
                                        }
                                        i10--;
                                    }
                                    size = i10 + 1;
                                } else if (bVar2.f34032c[i16] != i14) {
                                    i16 += 2;
                                }
                            }
                        } else {
                            i10 = size - 1;
                            loop1: while (i10 >= 0) {
                                i11 = arrayList.get(i10).f33720c;
                                bVar = recyclerView.f33644J0;
                                if (bVar.f34032c != null) {
                                    break;
                                    break;
                                }
                                i12 = bVar.f34033d * 2;
                                i13 = 0;
                                while (true) {
                                    if (i13 < i12) {
                                        break loop1;
                                        break loop1;
                                    } else if (bVar.f34032c[i13] == i11) {
                                        break;
                                    } else {
                                        i13 += 2;
                                    }
                                }
                                i10--;
                            }
                            size = i10 + 1;
                        }
                    }
                    arrayList.add(size, abstractC9399D);
                    z11 = true;
                }
                if (z11) {
                    z13 = false;
                } else {
                    m13612a(abstractC9399D, true);
                }
                z12 = z11;
            } else {
                z13 = false;
            }
            recyclerView.f33683g.m13380d(abstractC9399D);
            if (z12 || z13 || !z10) {
                return;
            }
            C1236a.m2151c(view);
            abstractC9399D.f33736s = null;
            abstractC9399D.f33735r = null;
        }

        /* JADX INFO: renamed from: l */
        public final void m13623l(View view) {
            AbstractC9410k abstractC9410k;
            AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(view);
            boolean z10 = (abstractC9399DM13435O.f33727j & 12) != 0;
            RecyclerView recyclerView = RecyclerView.this;
            if (!z10 && abstractC9399DM13435O.m13524m() && (abstractC9410k = recyclerView.f33700s0) != null && !abstractC9410k.mo13548b(abstractC9399DM13435O, abstractC9399DM13435O.m13516e())) {
                if (this.f33786b == null) {
                    this.f33786b = new ArrayList<>();
                }
                abstractC9399DM13435O.f33731n = this;
                abstractC9399DM13435O.f33732o = true;
                this.f33786b.add(abstractC9399DM13435O);
                return;
            }
            if (abstractC9399DM13435O.m13519h() && !abstractC9399DM13435O.m13521j() && !recyclerView.f33707y.f33742b) {
                throw new IllegalArgumentException(C1787a.m3017c(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
            }
            abstractC9399DM13435O.f33731n = this;
            abstractC9399DM13435O.f33732o = false;
            this.f33785a.add(abstractC9399DM13435O);
        }

        /* JADX INFO: renamed from: m */
        public final boolean m13624m(AbstractC9399D abstractC9399D, int i10, int i11, long j10) {
            C24879a c24879a = null;
            abstractC9399D.f33736s = null;
            RecyclerView recyclerView = RecyclerView.this;
            abstractC9399D.f33735r = recyclerView;
            int i12 = abstractC9399D.f33723f;
            long nanoTime = recyclerView.getNanoTime();
            if (j10 != Long.MAX_VALUE) {
                long j11 = this.f33791g.m13610c(i12).f33784d;
                if (j11 != 0 && j11 + nanoTime >= j10) {
                    return false;
                }
            }
            AbstractC9405f<? extends AbstractC9399D> abstractC9405f = recyclerView.f33707y;
            abstractC9405f.getClass();
            boolean z10 = abstractC9399D.f33736s == null;
            if (z10) {
                abstractC9399D.f33720c = i10;
                if (abstractC9405f.f33742b) {
                    abstractC9399D.f33722e = abstractC9405f.mo194e(i10);
                }
                abstractC9399D.f33727j = (abstractC9399D.f33727j & (-520)) | 1;
                Trace.beginSection("RV OnBindView");
            }
            abstractC9399D.f33736s = abstractC9405f;
            abstractC9405f.mo10765m(abstractC9399D, i10, abstractC9399D.m13516e());
            View view = abstractC9399D.f33718a;
            if (z10) {
                ArrayList arrayList = abstractC9399D.f33728k;
                if (arrayList != null) {
                    arrayList.clear();
                }
                abstractC9399D.f33727j &= -1025;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof C9414o) {
                    ((C9414o) layoutParams).f33776c = true;
                }
                Trace.endSection();
            }
            long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
            C9419t.a aVarM13610c = this.f33791g.m13610c(abstractC9399D.f33723f);
            long j12 = aVarM13610c.f33784d;
            if (j12 != 0) {
                nanoTime2 = (nanoTime2 / 4) + ((j12 / 4) * 3);
            }
            aVarM13610c.f33784d = nanoTime2;
            AccessibilityManager accessibilityManager = recyclerView.f33686h0;
            if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                if (view.getImportantForAccessibility() == 0) {
                    view.setImportantForAccessibility(1);
                }
                C9382D c9382d = recyclerView.f33655R0;
                if (c9382d != null) {
                    C24879a c24879aMo9856j = c9382d.mo9856j();
                    if (c24879aMo9856j instanceof C9382D.a) {
                        C9382D.a aVar = (C9382D.a) c24879aMo9856j;
                        aVar.getClass();
                        View.AccessibilityDelegate accessibilityDelegateM30958a = C24861E.i.m30958a(view);
                        if (accessibilityDelegateM30958a != null) {
                            c24879a = accessibilityDelegateM30958a instanceof C24879a.a ? ((C24879a.a) accessibilityDelegateM30958a).f84690a : new C24879a(accessibilityDelegateM30958a);
                        }
                        if (c24879a != null && c24879a != aVar) {
                            aVar.f33551e.put(view, c24879a);
                        }
                    }
                    C24861E.m30926k(view, c24879aMo9856j);
                }
            }
            if (recyclerView.f33645K0.f33814g) {
                abstractC9399D.f33724g = i11;
            }
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:104:0x01b1  */
        /* JADX WARN: Code duplicated, block: B:220:0x03c2  */
        /* JADX WARN: Code duplicated, block: B:221:0x03cc  */
        /* JADX WARN: Code duplicated, block: B:223:0x03d2  */
        /* JADX WARN: Code duplicated, block: B:224:0x03dc  */
        /* JADX WARN: Code duplicated, block: B:227:0x03e2 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:229:0x03e7  */
        /* JADX WARN: Code duplicated, block: B:35:0x007b A[EDGE_INSN: B:35:0x007b->B:36:0x007c BREAK  A[LOOP:0: B:14:0x0025->B:20:0x003f]] */
        /* JADX INFO: renamed from: n */
        public final AbstractC9399D m13625n(int i10, long j10) {
            boolean z10;
            AbstractC9399D abstractC9399DM13532c;
            boolean z11;
            boolean zM13624m;
            View view;
            ViewGroup.LayoutParams layoutParams;
            C9414o c9414o;
            boolean z12;
            RecyclerView recyclerViewM13433I;
            int i11;
            View view2;
            boolean z13;
            int size;
            int iM13697f;
            byte b10 = -1;
            boolean z14 = true;
            RecyclerView recyclerView = RecyclerView.this;
            C9425z c9425z = recyclerView.f33645K0;
            if (i10 < 0 || i10 >= c9425z.m13638b()) {
                StringBuilder sbM31d = C0004e.m31d("Invalid item position ", i10, "(", i10, "). Item count:");
                sbM31d.append(c9425z.m13638b());
                sbM31d.append(recyclerView.m13444C());
                throw new IndexOutOfBoundsException(sbM31d.toString());
            }
            if (c9425z.f33814g) {
                ArrayList<AbstractC9399D> arrayList = this.f33786b;
                if (arrayList != null && (size = arrayList.size()) != 0) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size) {
                            if (recyclerView.f33707y.f33742b && (iM13697f = recyclerView.f33679e.m13697f(i10, 0)) > 0 && iM13697f < recyclerView.f33707y.mo8627d()) {
                                long jMo194e = recyclerView.f33707y.mo194e(iM13697f);
                                int i13 = 0;
                                while (true) {
                                    if (i13 >= size) {
                                        abstractC9399DM13532c = null;
                                        break;
                                    }
                                    AbstractC9399D abstractC9399D = this.f33786b.get(i13);
                                    if (!abstractC9399D.m13529r() && abstractC9399D.f33722e == jMo194e) {
                                        abstractC9399D.m13512a(32);
                                        abstractC9399DM13532c = abstractC9399D;
                                        break;
                                    }
                                    i13++;
                                }
                            } else {
                                abstractC9399DM13532c = null;
                                break;
                            }
                        } else {
                            abstractC9399DM13532c = this.f33786b.get(i12);
                            if (!abstractC9399DM13532c.m13529r() && abstractC9399DM13532c.m13515d() == i10) {
                                abstractC9399DM13532c.m13512a(32);
                                break;
                            }
                            i12++;
                        }
                    }
                } else {
                    abstractC9399DM13532c = null;
                    break;
                }
                z10 = abstractC9399DM13532c != null;
            } else {
                z10 = false;
                abstractC9399DM13532c = null;
            }
            ArrayList<AbstractC9399D> arrayList2 = this.f33787c;
            ArrayList<AbstractC9399D> arrayList3 = this.f33785a;
            if (abstractC9399DM13532c == null) {
                int size2 = arrayList3.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size2) {
                        ArrayList arrayList4 = recyclerView.f33681f.f33912c;
                        int size3 = arrayList4.size();
                        int i15 = 0;
                        while (true) {
                            if (i15 >= size3) {
                                z11 = z14;
                                view2 = null;
                                break;
                            }
                            view2 = (View) arrayList4.get(i15);
                            AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(view2);
                            z11 = z14;
                            if (abstractC9399DM13435O.m13515d() == i10 && !abstractC9399DM13435O.m13519h() && !abstractC9399DM13435O.m13521j()) {
                                break;
                            }
                            i15++;
                            z14 = z11;
                        }
                        if (view2 == null) {
                            int size4 = arrayList2.size();
                            int i16 = 0;
                            while (true) {
                                if (i16 >= size4) {
                                    abstractC9399DM13532c = null;
                                    break;
                                }
                                AbstractC9399D abstractC9399D2 = arrayList2.get(i16);
                                if (!abstractC9399D2.m13519h() && abstractC9399D2.m13515d() == i10 && !abstractC9399D2.m13517f()) {
                                    arrayList2.remove(i16);
                                    abstractC9399DM13532c = abstractC9399D2;
                                    break;
                                }
                                i16++;
                            }
                        } else {
                            AbstractC9399D abstractC9399DM13435O2 = RecyclerView.m13435O(view2);
                            C9437f c9437f = recyclerView.f33681f;
                            int iIndexOfChild = c9437f.f33910a.f33546a.indexOfChild(view2);
                            if (iIndexOfChild < 0) {
                                throw new IllegalArgumentException("view is not a child, cannot hide " + view2);
                            }
                            C9437f.a aVar = c9437f.f33911b;
                            if (!aVar.m13721d(iIndexOfChild)) {
                                throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                            }
                            aVar.m13718a(iIndexOfChild);
                            c9437f.m13717l(view2);
                            int iM13715j = recyclerView.f33681f.m13715j(view2);
                            if (iM13715j == -1) {
                                StringBuilder sb2 = new StringBuilder("layout index should not be -1 after unhiding a view:");
                                sb2.append(abstractC9399DM13435O2);
                                throw new IllegalStateException(C1787a.m3017c(recyclerView, sb2));
                            }
                            recyclerView.f33681f.m13708c(iM13715j);
                            m13623l(view2);
                            abstractC9399DM13435O2.m13512a(8224);
                            abstractC9399DM13532c = abstractC9399DM13435O2;
                            break;
                        }
                    } else {
                        AbstractC9399D abstractC9399D3 = arrayList3.get(i14);
                        if (!abstractC9399D3.m13529r() && abstractC9399D3.m13515d() == i10 && !abstractC9399D3.m13519h() && (c9425z.f33814g || !abstractC9399D3.m13521j())) {
                            abstractC9399D3.m13512a(32);
                            z11 = true;
                            abstractC9399DM13532c = abstractC9399D3;
                            break;
                        }
                        i14++;
                    }
                }
                if (abstractC9399DM13532c != null) {
                    if (abstractC9399DM13532c.m13521j()) {
                        z13 = c9425z.f33814g;
                    } else {
                        int i17 = abstractC9399DM13532c.f33720c;
                        if (i17 < 0 || i17 >= recyclerView.f33707y.mo8627d()) {
                            StringBuilder sb3 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                            sb3.append(abstractC9399DM13532c);
                            throw new IndexOutOfBoundsException(C1787a.m3017c(recyclerView, sb3));
                        }
                        if (c9425z.f33814g || recyclerView.f33707y.mo10768f(abstractC9399DM13532c.f33720c) == abstractC9399DM13532c.f33723f) {
                            AbstractC9405f abstractC9405f = recyclerView.f33707y;
                            if (!abstractC9405f.f33742b || abstractC9399DM13532c.f33722e == abstractC9405f.mo194e(abstractC9399DM13532c.f33720c)) {
                                z13 = z11;
                            } else {
                                z13 = false;
                            }
                        } else {
                            z13 = false;
                        }
                    }
                    if (z13) {
                        z10 = z11;
                    } else {
                        abstractC9399DM13532c.m13512a(4);
                        if (abstractC9399DM13532c.m13522k()) {
                            recyclerView.removeDetachedView(abstractC9399DM13532c.f33718a, false);
                            abstractC9399DM13532c.f33731n.m13626o(abstractC9399DM13532c);
                        } else if (abstractC9399DM13532c.m13529r()) {
                            abstractC9399DM13532c.f33727j &= -33;
                        }
                        m13622k(abstractC9399DM13532c);
                        abstractC9399DM13532c = null;
                    }
                }
            } else {
                z11 = true;
            }
            if (abstractC9399DM13532c == null) {
                int iM13697f2 = recyclerView.f33679e.m13697f(i10, 0);
                if (iM13697f2 < 0 || iM13697f2 >= recyclerView.f33707y.mo8627d()) {
                    StringBuilder sbM31d2 = C0004e.m31d("Inconsistency detected. Invalid item position ", i10, "(offset:", iM13697f2, ").state:");
                    sbM31d2.append(c9425z.m13638b());
                    sbM31d2.append(recyclerView.m13444C());
                    throw new IndexOutOfBoundsException(sbM31d2.toString());
                }
                int iMo10768f = recyclerView.f33707y.mo10768f(iM13697f2);
                AbstractC9405f abstractC9405f2 = recyclerView.f33707y;
                if (abstractC9405f2.f33742b) {
                    long jMo194e2 = abstractC9405f2.mo194e(iM13697f2);
                    int size5 = arrayList3.size() - 1;
                    while (true) {
                        if (size5 < 0) {
                            i11 = iM13697f2;
                            int size6 = arrayList2.size() - 1;
                            while (true) {
                                if (size6 >= 0) {
                                    AbstractC9399D abstractC9399D4 = arrayList2.get(size6);
                                    if (abstractC9399D4.f33722e != jMo194e2 || abstractC9399D4.m13517f()) {
                                        size6--;
                                    } else {
                                        if (iMo10768f == abstractC9399D4.f33723f) {
                                            arrayList2.remove(size6);
                                            abstractC9399DM13532c = abstractC9399D4;
                                            break;
                                        }
                                        m13620i(size6);
                                    }
                                }
                                abstractC9399DM13532c = null;
                                break;
                            }
                        }
                        byte b11 = b10;
                        AbstractC9399D abstractC9399D5 = arrayList3.get(size5);
                        i11 = iM13697f2;
                        if (abstractC9399D5.f33722e == jMo194e2 && !abstractC9399D5.m13529r()) {
                            if (iMo10768f == abstractC9399D5.f33723f) {
                                abstractC9399D5.m13512a(32);
                                if (abstractC9399D5.m13521j() && !c9425z.f33814g) {
                                    abstractC9399D5.f33727j = (abstractC9399D5.f33727j & (-15)) | 2;
                                }
                                abstractC9399DM13532c = abstractC9399D5;
                                break;
                            }
                            arrayList3.remove(size5);
                            View view3 = abstractC9399D5.f33718a;
                            recyclerView.removeDetachedView(view3, false);
                            AbstractC9399D abstractC9399DM13435O3 = RecyclerView.m13435O(view3);
                            abstractC9399DM13435O3.f33731n = null;
                            abstractC9399DM13435O3.f33732o = false;
                            abstractC9399DM13435O3.f33727j &= -33;
                            m13622k(abstractC9399DM13435O3);
                        }
                        size5--;
                        b10 = b11;
                        iM13697f2 = i11;
                    }
                    if (abstractC9399DM13532c != null) {
                        abstractC9399DM13532c.f33720c = i11;
                        z10 = z11;
                    }
                }
                if (abstractC9399DM13532c == null) {
                    AbstractC9399D abstractC9399DMo13609b = m13615d().mo13609b(iMo10768f);
                    if (abstractC9399DMo13609b != null) {
                        abstractC9399DMo13609b.m13526o();
                        int[] iArr = RecyclerView.f33626d1;
                    }
                    abstractC9399DM13532c = abstractC9399DMo13609b;
                }
                if (abstractC9399DM13532c == null) {
                    long nanoTime = recyclerView.getNanoTime();
                    if (j10 != Long.MAX_VALUE) {
                        long j11 = this.f33791g.m13610c(iMo10768f).f33783c;
                        if (!((j11 == 0 || j11 + nanoTime < j10) ? z11 : false)) {
                            return null;
                        }
                    }
                    abstractC9399DM13532c = recyclerView.f33707y.m13532c(recyclerView, iMo10768f);
                    if (RecyclerView.f33630h1 && (recyclerViewM13433I = RecyclerView.m13433I(abstractC9399DM13532c.f33718a)) != null) {
                        abstractC9399DM13532c.f33719b = new WeakReference<>(recyclerViewM13433I);
                    }
                    long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                    C9419t.a aVarM13610c = this.f33791g.m13610c(iMo10768f);
                    long j12 = aVarM13610c.f33783c;
                    if (j12 != 0) {
                        nanoTime2 = (nanoTime2 / 4) + ((j12 / 4) * 3);
                    }
                    aVarM13610c.f33783c = nanoTime2;
                }
            }
            boolean z15 = z10;
            AbstractC9399D abstractC9399D6 = abstractC9399DM13532c;
            if (z15 && !c9425z.f33814g) {
                int i18 = abstractC9399D6.f33727j;
                if ((i18 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? z11 : false) {
                    abstractC9399D6.f33727j = i18 & (-8193);
                    if (c9425z.f33817j) {
                        AbstractC9410k.m13547a(abstractC9399D6);
                        AbstractC9410k abstractC9410k = recyclerView.f33700s0;
                        abstractC9399D6.m13516e();
                        abstractC9410k.getClass();
                        AbstractC9410k.b bVar = new AbstractC9410k.b();
                        bVar.m13558a(abstractC9399D6);
                        recyclerView.m13471f0(abstractC9399D6, bVar);
                    }
                }
            }
            if (!c9425z.f33814g || !abstractC9399D6.m13518g()) {
                if (abstractC9399D6.m13518g()) {
                    if (((abstractC9399D6.f33727j & 2) != 0 ? z11 : false) || abstractC9399D6.m13519h()) {
                    }
                    view = abstractC9399D6.f33718a;
                    layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        c9414o = (C9414o) recyclerView.generateDefaultLayoutParams();
                        view.setLayoutParams(c9414o);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        c9414o = (C9414o) layoutParams;
                    } else {
                        c9414o = (C9414o) recyclerView.generateLayoutParams(layoutParams);
                        view.setLayoutParams(c9414o);
                    }
                    c9414o.f33774a = abstractC9399D6;
                    if (z15 || !zM13624m) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    c9414o.f33777d = z12;
                    return abstractC9399D6;
                }
                zM13624m = m13624m(abstractC9399D6, recyclerView.f33679e.m13697f(i10, 0), i10, j10);
                view = abstractC9399D6.f33718a;
                layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    c9414o = (C9414o) recyclerView.generateDefaultLayoutParams();
                    view.setLayoutParams(c9414o);
                } else if (recyclerView.checkLayoutParams(layoutParams)) {
                    c9414o = (C9414o) recyclerView.generateLayoutParams(layoutParams);
                    view.setLayoutParams(c9414o);
                } else {
                    c9414o = (C9414o) layoutParams;
                }
                c9414o.f33774a = abstractC9399D6;
                if (z15) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                c9414o.f33777d = z12;
                return abstractC9399D6;
            }
            abstractC9399D6.f33724g = i10;
            zM13624m = false;
            view = abstractC9399D6.f33718a;
            layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                c9414o = (C9414o) recyclerView.generateDefaultLayoutParams();
                view.setLayoutParams(c9414o);
            } else if (recyclerView.checkLayoutParams(layoutParams)) {
                c9414o = (C9414o) recyclerView.generateLayoutParams(layoutParams);
                view.setLayoutParams(c9414o);
            } else {
                c9414o = (C9414o) layoutParams;
            }
            c9414o.f33774a = abstractC9399D6;
            if (z15) {
                z12 = false;
            } else {
                z12 = false;
            }
            c9414o.f33777d = z12;
            return abstractC9399D6;
        }

        /* JADX INFO: renamed from: o */
        public final void m13626o(AbstractC9399D abstractC9399D) {
            if (abstractC9399D.f33732o) {
                this.f33786b.remove(abstractC9399D);
            } else {
                this.f33785a.remove(abstractC9399D);
            }
            abstractC9399D.f33731n = null;
            abstractC9399D.f33732o = false;
            abstractC9399D.f33727j &= -33;
        }

        /* JADX INFO: renamed from: p */
        public final void m13627p() {
            AbstractC9413n abstractC9413n = RecyclerView.this.f33641H;
            this.f33790f = this.f33789e + (abstractC9413n != null ? abstractC9413n.f33764k : 0);
            ArrayList<AbstractC9399D> arrayList = this.f33787c;
            for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f33790f; size--) {
                m13620i(size);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$v */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC9421v {
        /* JADX INFO: renamed from: a */
        void m13628a();
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$w */
    /* JADX INFO: compiled from: MusicApp */
    public class C9422w extends AbstractC9407h {
        public C9422w() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: a */
        public final void mo206a() {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.m13480k(null);
            recyclerView.f33645K0.f33813f = true;
            recyclerView.m13469e0(true);
            if (recyclerView.f33679e.m13698g()) {
                return;
            }
            recyclerView.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: c */
        public final void mo208c(int i10, int i11, Object obj) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.m13480k(null);
            C9432a c9432a = recyclerView.f33679e;
            if (i11 < 1) {
                c9432a.getClass();
                return;
            }
            ArrayList<C9432a.a> arrayList = c9432a.f33879b;
            arrayList.add(c9432a.m13699h(4, i10, i11, obj));
            c9432a.f33883f |= 4;
            if (arrayList.size() == 1) {
                m13629g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: d */
        public final void mo209d(int i10, int i11) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.m13480k(null);
            C9432a c9432a = recyclerView.f33679e;
            if (i11 < 1) {
                c9432a.getClass();
                return;
            }
            ArrayList<C9432a.a> arrayList = c9432a.f33879b;
            arrayList.add(c9432a.m13699h(1, i10, i11, null));
            c9432a.f33883f |= 1;
            if (arrayList.size() == 1) {
                m13629g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: e */
        public final void mo210e(int i10, int i11) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.m13480k(null);
            C9432a c9432a = recyclerView.f33679e;
            c9432a.getClass();
            if (i10 == i11) {
                return;
            }
            ArrayList<C9432a.a> arrayList = c9432a.f33879b;
            arrayList.add(c9432a.m13699h(8, i10, i11, null));
            c9432a.f33883f |= 8;
            if (arrayList.size() == 1) {
                m13629g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: f */
        public final void mo211f(int i10, int i11) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.m13480k(null);
            C9432a c9432a = recyclerView.f33679e;
            if (i11 < 1) {
                c9432a.getClass();
                return;
            }
            ArrayList<C9432a.a> arrayList = c9432a.f33879b;
            arrayList.add(c9432a.m13699h(2, i10, i11, null));
            c9432a.f33883f |= 2;
            if (arrayList.size() == 1) {
                m13629g();
            }
        }

        /* JADX INFO: renamed from: g */
        public final void m13629g() {
            boolean z10 = RecyclerView.f33629g1;
            RecyclerView recyclerView = RecyclerView.this;
            if (z10 && recyclerView.f33663W && recyclerView.f33661V) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                recyclerView.postOnAnimation(recyclerView.f33688j);
            } else {
                recyclerView.f33684g0 = true;
                recyclerView.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$x */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9423x extends AbstractC1485a {
        public static final Parcelable.Creator<C9423x> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public Parcelable f33794c;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$x$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<C9423x> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final C9423x createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C9423x(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new C9423x[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new C9423x(parcel, null);
            }
        }

        public C9423x(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f33794c = parcel.readParcelable(classLoader == null ? AbstractC9413n.class.getClassLoader() : classLoader);
        }

        @Override // p132G2.AbstractC1485a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeParcelable(this.f33794c, 0);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$y */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC9424y {

        /* JADX INFO: renamed from: a */
        public int f33795a = -1;

        /* JADX INFO: renamed from: b */
        public RecyclerView f33796b;

        /* JADX INFO: renamed from: c */
        public AbstractC9413n f33797c;

        /* JADX INFO: renamed from: d */
        public boolean f33798d;

        /* JADX INFO: renamed from: e */
        public boolean f33799e;

        /* JADX INFO: renamed from: f */
        public View f33800f;

        /* JADX INFO: renamed from: g */
        public final a f33801g;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$y$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a */
            public int f33802a;

            /* JADX INFO: renamed from: b */
            public int f33803b;

            /* JADX INFO: renamed from: c */
            public int f33804c;

            /* JADX INFO: renamed from: d */
            public int f33805d;

            /* JADX INFO: renamed from: e */
            public BaseInterpolator f33806e;

            /* JADX INFO: renamed from: f */
            public boolean f33807f;

            /* JADX INFO: renamed from: a */
            public final void m13635a(RecyclerView recyclerView) {
                int i10 = this.f33805d;
                if (i10 >= 0) {
                    this.f33805d = -1;
                    recyclerView.m13459U(i10);
                    this.f33807f = false;
                } else if (this.f33807f) {
                    BaseInterpolator baseInterpolator = this.f33806e;
                    if (baseInterpolator != null && this.f33804c < 1) {
                        throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                    }
                    int i11 = this.f33804c;
                    if (i11 < 1) {
                        throw new IllegalStateException("Scroll duration must be a positive number");
                    }
                    recyclerView.f33642H0.m13511c(this.f33802a, this.f33803b, i11, baseInterpolator);
                    this.f33807f = false;
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m13636b(int i10, int i11, int i12, BaseInterpolator baseInterpolator) {
                this.f33802a = i10;
                this.f33803b = i11;
                this.f33804c = i12;
                this.f33806e = baseInterpolator;
                this.f33807f = true;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$y$b */
        /* JADX INFO: compiled from: MusicApp */
        public interface b {
            /* JADX INFO: renamed from: a */
            PointF mo13393a(int i10);
        }

        public AbstractC9424y() {
            a aVar = new a();
            aVar.f33805d = -1;
            aVar.f33807f = false;
            aVar.f33802a = 0;
            aVar.f33803b = 0;
            aVar.f33804c = Integer.MIN_VALUE;
            aVar.f33806e = null;
            this.f33801g = aVar;
        }

        /* JADX INFO: renamed from: a */
        public PointF mo13630a(int i10) {
            Object obj = this.f33797c;
            if (obj instanceof b) {
                return ((b) obj).mo13393a(i10);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final void m13631b(int i10, int i11) {
            PointF pointFMo13630a;
            RecyclerView recyclerView = this.f33796b;
            if (this.f33795a == -1 || recyclerView == null) {
                m13634f();
            }
            if (this.f33798d && this.f33800f == null && this.f33797c != null && (pointFMo13630a = mo13630a(this.f33795a)) != null) {
                float f10 = pointFMo13630a.x;
                if (f10 != 0.0f || pointFMo13630a.y != 0.0f) {
                    recyclerView.m13489p0((int) Math.signum(f10), (int) Math.signum(pointFMo13630a.y), null);
                }
            }
            this.f33798d = false;
            View view = this.f33800f;
            a aVar = this.f33801g;
            if (view != null) {
                this.f33796b.getClass();
                AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(view);
                if ((abstractC9399DM13435O != null ? abstractC9399DM13435O.m13515d() : -1) == this.f33795a) {
                    mo13294e(this.f33800f, recyclerView.f33645K0, aVar);
                    aVar.m13635a(recyclerView);
                    m13634f();
                } else {
                    this.f33800f = null;
                }
            }
            if (this.f33799e) {
                C9425z c9425z = recyclerView.f33645K0;
                mo13632c(i10, i11, aVar);
                boolean z10 = aVar.f33805d >= 0;
                aVar.m13635a(recyclerView);
                if (z10 && this.f33799e) {
                    this.f33798d = true;
                    recyclerView.f33642H0.m13510b();
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public abstract void mo13632c(int i10, int i11, a aVar);

        /* JADX INFO: renamed from: d */
        public abstract void mo13633d();

        /* JADX INFO: renamed from: e */
        public abstract void mo13294e(View view, C9425z c9425z, a aVar);

        /* JADX INFO: renamed from: f */
        public final void m13634f() {
            if (this.f33799e) {
                this.f33799e = false;
                mo13633d();
                this.f33796b.f33645K0.f33808a = -1;
                this.f33800f = null;
                this.f33795a = -1;
                this.f33798d = false;
                AbstractC9413n abstractC9413n = this.f33797c;
                if (abstractC9413n.f33759e == this) {
                    abstractC9413n.f33759e = null;
                }
                this.f33797c = null;
                this.f33796b = null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$z */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9425z {

        /* JADX INFO: renamed from: a */
        public int f33808a;

        /* JADX INFO: renamed from: b */
        public int f33809b;

        /* JADX INFO: renamed from: c */
        public int f33810c;

        /* JADX INFO: renamed from: d */
        public int f33811d;

        /* JADX INFO: renamed from: e */
        public int f33812e;

        /* JADX INFO: renamed from: f */
        public boolean f33813f;

        /* JADX INFO: renamed from: g */
        public boolean f33814g;

        /* JADX INFO: renamed from: h */
        public boolean f33815h;

        /* JADX INFO: renamed from: i */
        public boolean f33816i;

        /* JADX INFO: renamed from: j */
        public boolean f33817j;

        /* JADX INFO: renamed from: k */
        public boolean f33818k;

        /* JADX INFO: renamed from: l */
        public int f33819l;

        /* JADX INFO: renamed from: m */
        public long f33820m;

        /* JADX INFO: renamed from: n */
        public int f33821n;

        /* JADX INFO: renamed from: a */
        public final void m13637a(int i10) {
            if ((this.f33811d & i10) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i10) + " but it is " + Integer.toBinaryString(this.f33811d));
        }

        /* JADX INFO: renamed from: b */
        public final int m13638b() {
            return this.f33814g ? this.f33809b - this.f33810c : this.f33812e;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("State{mTargetPosition=");
            sb2.append(this.f33808a);
            sb2.append(", mData=null, mItemCount=");
            sb2.append(this.f33812e);
            sb2.append(", mIsMeasuring=");
            sb2.append(this.f33816i);
            sb2.append(", mPreviousLayoutItemCount=");
            sb2.append(this.f33809b);
            sb2.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
            sb2.append(this.f33810c);
            sb2.append(", mStructureChanged=");
            sb2.append(this.f33813f);
            sb2.append(", mInPreLayout=");
            sb2.append(this.f33814g);
            sb2.append(", mRunSimpleAnimations=");
            sb2.append(this.f33817j);
            sb2.append(", mRunPredictiveAnimations=");
            return C2316a.m3648a(sb2, this.f33818k, '}');
        }
    }

    static {
        Class cls = Integer.TYPE;
        f33631i1 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f33632j1 = new InterpolatorC9402c();
        f33633k1 = new C9396A();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: I */
    public static RecyclerView m13433I(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            RecyclerView recyclerViewM13433I = m13433I(viewGroup.getChildAt(i10));
            if (recyclerViewM13433I != null) {
                return recyclerViewM13433I;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: M */
    public static int m13434M(View view) {
        AbstractC9399D abstractC9399DM13435O = m13435O(view);
        if (abstractC9399DM13435O != null) {
            return abstractC9399DM13435O.m13513b();
        }
        return -1;
    }

    /* JADX INFO: renamed from: O */
    public static AbstractC9399D m13435O(View view) {
        if (view == null) {
            return null;
        }
        return ((C9414o) view.getLayoutParams()).f33774a;
    }

    private C24891m getScrollingChildHelper() {
        if (this.f33658T0 == null) {
            this.f33658T0 = new C24891m(this);
        }
        return this.f33658T0;
    }

    /* JADX INFO: renamed from: l */
    public static void m13440l(AbstractC9399D abstractC9399D) {
        WeakReference<RecyclerView> weakReference = abstractC9399D.f33719b;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == abstractC9399D.f33718a) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            abstractC9399D.f33719b = null;
        }
    }

    /* JADX INFO: renamed from: o */
    public static int m13441o(int i10, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i11) {
        if (i10 > 0 && edgeEffect != null && C0222b.m446a(edgeEffect) != 0.0f) {
            int iRound = Math.round(C0222b.m447b(edgeEffect, ((-i10) * 4.0f) / i11, 0.5f) * ((-i11) / 4.0f));
            if (iRound != i10) {
                edgeEffect.finish();
            }
            return i10 - iRound;
        }
        if (i10 >= 0 || edgeEffect2 == null || C0222b.m446a(edgeEffect2) == 0.0f) {
            return i10;
        }
        float f10 = i11;
        int iRound2 = Math.round(C0222b.m447b(edgeEffect2, (i10 * 4.0f) / f10, 0.5f) * (f10 / 4.0f));
        if (iRound2 != i10) {
            edgeEffect2.finish();
        }
        return i10 - iRound2;
    }

    /* JADX INFO: renamed from: A */
    public final void m13442A() {
        if (this.f33698q0 != null) {
            return;
        }
        ((C9396A) this.f33695n0).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f33698q0 = edgeEffect;
        if (this.f33685h) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m13443B() {
        if (this.f33697p0 != null) {
            return;
        }
        ((C9396A) this.f33695n0).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f33697p0 = edgeEffect;
        if (this.f33685h) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX INFO: renamed from: C */
    public final String m13444C() {
        return " " + super.toString() + ", adapter:" + this.f33707y + ", layout:" + this.f33641H + ", context:" + getContext();
    }

    /* JADX INFO: renamed from: D */
    public final void m13445D(C9425z c9425z) {
        if (getScrollState() != 2) {
            c9425z.getClass();
            return;
        }
        OverScroller overScroller = this.f33642H0.f33712c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        c9425z.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    /* JADX INFO: renamed from: E */
    public final View m13446E(float f10, float f11) {
        for (int iM13710e = this.f33681f.m13710e() - 1; iM13710e >= 0; iM13710e--) {
            View viewM13709d = this.f33681f.m13709d(iM13710e);
            float translationX = viewM13709d.getTranslationX();
            float translationY = viewM13709d.getTranslationY();
            if (f10 >= viewM13709d.getLeft() + translationX && f10 <= viewM13709d.getRight() + translationX && f11 >= viewM13709d.getTop() + translationY && f11 <= viewM13709d.getBottom() + translationY) {
                return viewM13709d;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: F */
    public final View m13447F(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m13448G(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList<InterfaceC9417r> arrayList = this.f33657T;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC9417r interfaceC9417r = arrayList.get(i10);
            if (interfaceC9417r.mo13606c(this, motionEvent) && action != 3) {
                this.f33659U = interfaceC9417r;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: H */
    public final void m13449H(int[] iArr) {
        int iM13710e = this.f33681f.m13710e();
        if (iM13710e == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i10 = Log.LOG_LEVEL_OFF;
        int i11 = Integer.MIN_VALUE;
        for (int i12 = 0; i12 < iM13710e; i12++) {
            AbstractC9399D abstractC9399DM13435O = m13435O(this.f33681f.m13709d(i12));
            if (!abstractC9399DM13435O.m13528q()) {
                int iM13515d = abstractC9399DM13435O.m13515d();
                if (iM13515d < i10) {
                    i10 = iM13515d;
                }
                if (iM13515d > i11) {
                    i11 = iM13515d;
                }
            }
        }
        iArr[0] = i10;
        iArr[1] = i11;
    }

    /* JADX INFO: renamed from: J */
    public final AbstractC9399D m13450J(int i10) {
        AbstractC9399D abstractC9399D = null;
        if (this.f33689j0) {
            return null;
        }
        int iM13713h = this.f33681f.m13713h();
        for (int i11 = 0; i11 < iM13713h; i11++) {
            AbstractC9399D abstractC9399DM13435O = m13435O(this.f33681f.m13712g(i11));
            if (abstractC9399DM13435O != null && !abstractC9399DM13435O.m13521j() && m13451K(abstractC9399DM13435O) == i10) {
                if (!this.f33681f.f33912c.contains(abstractC9399DM13435O.f33718a)) {
                    return abstractC9399DM13435O;
                }
                abstractC9399D = abstractC9399DM13435O;
            }
        }
        return abstractC9399D;
    }

    /* JADX INFO: renamed from: K */
    public final int m13451K(AbstractC9399D abstractC9399D) {
        if (((abstractC9399D.f33727j & 524) != 0) || !abstractC9399D.m13518g()) {
            return -1;
        }
        C9432a c9432a = this.f33679e;
        int i10 = abstractC9399D.f33720c;
        ArrayList<C9432a.a> arrayList = c9432a.f33879b;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C9432a.a aVar = arrayList.get(i11);
            int i12 = aVar.f33884a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = aVar.f33885b;
                    if (i13 <= i10) {
                        int i14 = aVar.f33887d;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = aVar.f33885b;
                    if (i15 == i10) {
                        i10 = aVar.f33887d;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (aVar.f33887d <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (aVar.f33885b <= i10) {
                i10 += aVar.f33887d;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: L */
    public final long m13452L(AbstractC9399D abstractC9399D) {
        return this.f33707y.f33742b ? abstractC9399D.f33722e : abstractC9399D.f33720c;
    }

    /* JADX INFO: renamed from: N */
    public final AbstractC9399D m13453N(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return m13435O(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    /* JADX INFO: renamed from: P */
    public final Rect m13454P(View view) {
        C9414o c9414o = (C9414o) view.getLayoutParams();
        boolean z10 = c9414o.f33776c;
        Rect rect = c9414o.f33775b;
        if (z10) {
            C9425z c9425z = this.f33645K0;
            if (!c9425z.f33814g || (!c9414o.f33774a.m13524m() && !c9414o.f33774a.m13519h())) {
                rect.set(0, 0, 0, 0);
                ArrayList<AbstractC9412m> arrayList = this.f33653Q;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Rect rect2 = this.f33690k;
                    rect2.set(0, 0, 0, 0);
                    arrayList.get(i10).mo13264f(rect2, view, this, c9425z);
                    rect.left += rect2.left;
                    rect.top += rect2.top;
                    rect.right += rect2.right;
                    rect.bottom += rect2.bottom;
                }
                c9414o.f33776c = false;
                return rect;
            }
        }
        return rect;
    }

    /* JADX INFO: renamed from: Q */
    public final AbstractC9412m m13455Q(int i10) {
        int itemDecorationCount = getItemDecorationCount();
        if (i10 >= 0 && i10 < itemDecorationCount) {
            return this.f33653Q.get(i10);
        }
        throw new IndexOutOfBoundsException(i10 + " is an invalid index for size " + itemDecorationCount);
    }

    /* JADX INFO: renamed from: R */
    public final boolean m13456R() {
        return !this.f33669a0 || this.f33689j0 || this.f33679e.m13698g();
    }

    /* JADX INFO: renamed from: S */
    public final void m13457S() {
        if (this.f33653Q.size() == 0) {
            return;
        }
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n != null) {
            abstractC9413n.mo13410o("Cannot invalidate item decorations during a scroll or layout");
        }
        m13460V();
        requestLayout();
    }

    /* JADX INFO: renamed from: T */
    public final boolean m13458T() {
        return this.f33693l0 > 0;
    }

    /* JADX INFO: renamed from: U */
    public final void m13459U(int i10) {
        if (this.f33641H == null) {
            return;
        }
        setScrollState(2);
        this.f33641H.mo13384H0(i10);
        awakenScrollBars();
    }

    /* JADX INFO: renamed from: V */
    public final void m13460V() {
        int iM13713h = this.f33681f.m13713h();
        for (int i10 = 0; i10 < iM13713h; i10++) {
            ((C9414o) this.f33681f.m13712g(i10).getLayoutParams()).f33776c = true;
        }
        ArrayList<AbstractC9399D> arrayList = this.f33674c.f33787c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C9414o c9414o = (C9414o) arrayList.get(i11).f33718a.getLayoutParams();
            if (c9414o != null) {
                c9414o.f33776c = true;
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m13461W(int i10, int i11, boolean z10) {
        int i12 = i10 + i11;
        int iM13713h = this.f33681f.m13713h();
        for (int i13 = 0; i13 < iM13713h; i13++) {
            AbstractC9399D abstractC9399DM13435O = m13435O(this.f33681f.m13712g(i13));
            if (abstractC9399DM13435O != null && !abstractC9399DM13435O.m13528q()) {
                int i14 = abstractC9399DM13435O.f33720c;
                C9425z c9425z = this.f33645K0;
                if (i14 >= i12) {
                    abstractC9399DM13435O.m13525n(-i11, z10);
                    c9425z.f33813f = true;
                } else if (i14 >= i10) {
                    abstractC9399DM13435O.m13512a(8);
                    abstractC9399DM13435O.m13525n(-i11, z10);
                    abstractC9399DM13435O.f33720c = i10 - 1;
                    c9425z.f33813f = true;
                }
            }
        }
        C9420u c9420u = this.f33674c;
        ArrayList<AbstractC9399D> arrayList = c9420u.f33787c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractC9399D abstractC9399D = arrayList.get(size);
            if (abstractC9399D != null) {
                int i15 = abstractC9399D.f33720c;
                if (i15 >= i12) {
                    abstractC9399D.m13525n(-i11, z10);
                } else if (i15 >= i10) {
                    abstractC9399D.m13512a(8);
                    c9420u.m13620i(size);
                }
            }
        }
        requestLayout();
    }

    /* JADX INFO: renamed from: Z */
    public final void m13464Z() {
        this.f33693l0++;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m13465a0(boolean z10) {
        int i10;
        AccessibilityManager accessibilityManager;
        int i11 = this.f33693l0 - 1;
        this.f33693l0 = i11;
        if (i11 < 1) {
            this.f33693l0 = 0;
            if (z10) {
                int i12 = this.f33682f0;
                this.f33682f0 = 0;
                if (i12 != 0 && (accessibilityManager = this.f33686h0) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);
                    accessibilityEventObtain.setContentChangeTypes(i12);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.f33665X0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    AbstractC9399D abstractC9399D = (AbstractC9399D) arrayList.get(size);
                    if (abstractC9399D.f33718a.getParent() == this && !abstractC9399D.m13528q() && (i10 = abstractC9399D.f33734q) != -1) {
                        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                        abstractC9399D.f33718a.setImportantForAccessibility(i10);
                        abstractC9399D.f33734q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n != null) {
            abstractC9413n.getClass();
        }
        super.addFocusables(arrayList, i10, i11);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m13466b0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f33702u0) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f33702u0 = motionEvent.getPointerId(i10);
            int x10 = (int) (motionEvent.getX(i10) + 0.5f);
            this.f33708y0 = x10;
            this.f33704w0 = x10;
            int y10 = (int) (motionEvent.getY(i10) + 0.5f);
            this.f33709z0 = y10;
            this.f33706x0 = y10;
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m13467c0() {
        if (this.f33654Q0 || !this.f33661V) {
            return;
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        postOnAnimation(this.f33666Y0);
        this.f33654Q0 = true;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C9414o) && this.f33641H.mo13356t((C9414o) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n != null && abstractC9413n.mo13412r()) {
            return this.f33641H.mo13423x(this.f33645K0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n != null && abstractC9413n.mo13412r()) {
            return this.f33641H.mo13360y(this.f33645K0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n != null && abstractC9413n.mo13412r()) {
            return this.f33641H.mo13361z(this.f33645K0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n != null && abstractC9413n.mo13414s()) {
            return this.f33641H.mo13382A(this.f33645K0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n != null && abstractC9413n.mo13414s()) {
            return this.f33641H.mo13325B(this.f33645K0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n != null && abstractC9413n.mo13414s()) {
            return this.f33641H.mo13327C(this.f33645K0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m13468d0() {
        boolean z10;
        boolean z11 = false;
        if (this.f33689j0) {
            C9432a c9432a = this.f33679e;
            c9432a.m13702k(c9432a.f33879b);
            c9432a.m13702k(c9432a.f33880c);
            c9432a.f33883f = 0;
            if (this.f33691k0) {
                this.f33641H.mo13350o0();
            }
        }
        if (this.f33700s0 == null || !this.f33641H.mo13342T0()) {
            this.f33679e.m13694c();
        } else {
            this.f33679e.m13701j();
        }
        boolean z12 = this.f33650N0 || this.f33651O0;
        boolean z13 = this.f33669a0 && this.f33700s0 != null && ((z10 = this.f33689j0) || z12 || this.f33641H.f33760f) && (!z10 || this.f33707y.f33742b);
        C9425z c9425z = this.f33645K0;
        c9425z.f33817j = z13;
        if (z13 && z12 && !this.f33689j0 && this.f33700s0 != null && this.f33641H.mo13342T0()) {
            z11 = true;
        }
        c9425z.f33818k = z11;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return getScrollingChildHelper().m31038a(f10, f11, z10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return getScrollingChildHelper().m31039b(f10, f11);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m31040c(i10, i11, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return getScrollingChildHelper().m31041d(i10, i11, i12, i13, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z10;
        super.draw(canvas);
        ArrayList<AbstractC9412m> arrayList = this.f33653Q;
        int size = arrayList.size();
        boolean z11 = false;
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).mo13265h(canvas, this);
        }
        EdgeEffect edgeEffect = this.f33696o0;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z10 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f33685h ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f33696o0;
            z10 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f33697p0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f33685h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f33697p0;
            z10 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f33698q0;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f33685h ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f33698q0;
            z10 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f33699r0;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f33685h) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f33699r0;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z11 = true;
            }
            z10 |= z11;
            canvas.restoreToCount(iSave4);
        }
        if ((z10 || this.f33700s0 == null || arrayList.size() <= 0 || !this.f33700s0.mo13553g()) ? z10 : true) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        return super.drawChild(canvas, view, j10);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m13469e0(boolean z10) {
        this.f33691k0 = z10 | this.f33691k0;
        this.f33689j0 = true;
        int iM13713h = this.f33681f.m13713h();
        for (int i10 = 0; i10 < iM13713h; i10++) {
            AbstractC9399D abstractC9399DM13435O = m13435O(this.f33681f.m13712g(i10));
            if (abstractC9399DM13435O != null && !abstractC9399DM13435O.m13528q()) {
                abstractC9399DM13435O.m13512a(6);
            }
        }
        m13460V();
        C9420u c9420u = this.f33674c;
        ArrayList<AbstractC9399D> arrayList = c9420u.f33787c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC9399D abstractC9399D = arrayList.get(i11);
            if (abstractC9399D != null) {
                abstractC9399D.m13512a(6);
                abstractC9399D.m13512a(1024);
            }
        }
        AbstractC9405f abstractC9405f = RecyclerView.this.f33707y;
        if (abstractC9405f == null || !abstractC9405f.f33742b) {
            c9420u.m13619h();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m13470f(AbstractC9399D abstractC9399D) {
        View view = abstractC9399D.f33718a;
        boolean z10 = view.getParent() == this;
        this.f33674c.m13626o(m13453N(view));
        if (abstractC9399D.m13523l()) {
            this.f33681f.m13707b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z10) {
            this.f33681f.m13706a(view, -1, true);
            return;
        }
        C9437f c9437f = this.f33681f;
        int iIndexOfChild = c9437f.f33910a.f33546a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            c9437f.f33911b.m13725h(iIndexOfChild);
            c9437f.m13714i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m13471f0(AbstractC9399D abstractC9399D, AbstractC9410k.b bVar) {
        abstractC9399D.f33727j &= -8193;
        boolean z10 = this.f33645K0.f33815h;
        C9391J c9391j = this.f33683g;
        if (z10 && abstractC9399D.m13524m() && !abstractC9399D.m13521j() && !abstractC9399D.m13528q()) {
            c9391j.f33581b.m2129i(m13452L(abstractC9399D), abstractC9399D);
        }
        C1202b0<AbstractC9399D, C9391J.a> c1202b0 = c9391j.f33580a;
        C9391J.a aVarM13381a = c1202b0.get(abstractC9399D);
        if (aVarM13381a == null) {
            aVarM13381a = C9391J.a.m13381a();
            c1202b0.put(abstractC9399D, aVarM13381a);
        }
        aVarM13381a.f33584b = bVar;
        aVarM13381a.f33583a |= 4;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0163  */
    /* JADX WARN: Code duplicated, block: B:137:0x0193 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:138:0x0194  */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i10) {
        View viewMo13345i0;
        int i11;
        byte b10;
        boolean z10;
        this.f33641H.getClass();
        boolean z11 = true;
        boolean z12 = (this.f33707y == null || this.f33641H == null || m13458T() || this.f33678d0) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        C9425z c9425z = this.f33645K0;
        C9420u c9420u = this.f33674c;
        if (z12 && (i10 == 2 || i10 == 1)) {
            if (this.f33641H.mo13414s()) {
                if (focusFinder.findNextFocus(this, view, i10 == 2 ? 130 : 33) == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (!z10 && this.f33641H.mo13412r()) {
                z10 = focusFinder.findNextFocus(this, view, (this.f33641H.m13589U() == 1) ^ (i10 == 2) ? 66 : 17) == null;
            }
            if (z10) {
                m13488p();
                if (m13447F(view) != null) {
                    m13501v0();
                    this.f33641H.mo13345i0(view, i10, c9420u, c9425z);
                    m13503w0(false);
                }
                return null;
            }
            viewMo13345i0 = focusFinder.findNextFocus(this, view, i10);
            if (viewMo13345i0 == null) {
            }
            if (viewMo13345i0 != null) {
                z11 = false;
            } else {
                z11 = false;
            }
            if (z11) {
                return viewMo13345i0;
            }
            return super.focusSearch(view, i10);
        }
        View viewFindNextFocus = focusFinder.findNextFocus(this, view, i10);
        if (viewFindNextFocus == null && z12) {
            m13488p();
            if (m13447F(view) != null) {
                m13501v0();
                viewMo13345i0 = this.f33641H.mo13345i0(view, i10, c9420u, c9425z);
                m13503w0(false);
            }
            return null;
        }
        viewMo13345i0 = viewFindNextFocus;
        if (viewMo13345i0 == null && !viewMo13345i0.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i10);
            }
            m13484m0(viewMo13345i0, null);
            return view;
        }
        if (viewMo13345i0 != null || viewMo13345i0 == this || viewMo13345i0 == view) {
            z11 = false;
        } else if (m13447F(viewMo13345i0) == null) {
            z11 = false;
        } else if (view != null && m13447F(view) != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            Rect rect = this.f33690k;
            rect.set(0, 0, width, height);
            int width2 = viewMo13345i0.getWidth();
            int height2 = viewMo13345i0.getHeight();
            Rect rect2 = this.f33692l;
            rect2.set(0, 0, width2, height2);
            offsetDescendantRectToMyCoords(view, rect);
            offsetDescendantRectToMyCoords(viewMo13345i0, rect2);
            int i12 = this.f33641H.m13589U() == 1 ? -1 : 1;
            int i13 = rect.left;
            int i14 = rect2.left;
            if ((i13 < i14 || rect.right <= i14) && rect.right < rect2.right) {
                i11 = 1;
            } else {
                int i15 = rect.right;
                int i16 = rect2.right;
                i11 = ((i15 > i16 || i13 >= i16) && i13 > i14) ? -1 : 0;
            }
            int i17 = rect.top;
            int i18 = rect2.top;
            if ((i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom) {
                b10 = 1;
            } else {
                int i19 = rect.bottom;
                int i20 = rect2.bottom;
                b10 = ((i19 > i20 || i17 >= i20) && i17 > i18) ? (byte) -1 : (byte) 0;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 17) {
                        if (i10 != 33) {
                            if (i10 != 66) {
                                if (i10 != 130) {
                                    StringBuilder sb2 = new StringBuilder("Invalid direction: ");
                                    sb2.append(i10);
                                    throw new IllegalArgumentException(C1787a.m3017c(this, sb2));
                                }
                                if (b10 <= 0) {
                                    z11 = false;
                                }
                            } else if (i11 <= 0) {
                                z11 = false;
                            }
                        } else if (b10 >= 0) {
                            z11 = false;
                        }
                    } else if (i11 >= 0) {
                        z11 = false;
                    }
                } else if (b10 <= 0 && (b10 != 0 || i11 * i12 <= 0)) {
                    z11 = false;
                }
            } else if (b10 >= 0 && (b10 != 0 || i11 * i12 >= 0)) {
                z11 = false;
            }
        }
        if (z11) {
            return viewMo13345i0;
        }
        return super.focusSearch(view, i10);
    }

    /* JADX INFO: renamed from: g */
    public final void m13472g(AbstractC9412m abstractC9412m) {
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n != null) {
            abstractC9413n.mo13410o("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList<AbstractC9412m> arrayList = this.f33653Q;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(abstractC9412m);
        m13460V();
        requestLayout();
    }

    /* JADX INFO: renamed from: g0 */
    public final int m13473g0(float f10, int i10) {
        float height = f10 / getHeight();
        float width = i10 / getWidth();
        EdgeEffect edgeEffect = this.f33696o0;
        float f11 = 0.0f;
        if (edgeEffect == null || C0222b.m446a(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f33698q0;
            if (edgeEffect2 != null && C0222b.m446a(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.f33698q0.onRelease();
                } else {
                    float fM447b = C0222b.m447b(this.f33698q0, width, height);
                    if (C0222b.m446a(this.f33698q0) == 0.0f) {
                        this.f33698q0.onRelease();
                    }
                    f11 = fM447b;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.f33696o0.onRelease();
            } else {
                float f12 = -C0222b.m447b(this.f33696o0, -width, 1.0f - height);
                if (C0222b.m446a(this.f33696o0) == 0.0f) {
                    this.f33696o0.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getWidth());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n != null) {
            return abstractC9413n.mo13331F();
        }
        throw new IllegalStateException(C1787a.m3017c(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n != null) {
            return abstractC9413n.mo13333G(getContext(), attributeSet);
        }
        throw new IllegalStateException(C1787a.m3017c(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public AbstractC9405f getAdapter() {
        return this.f33707y;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n == null) {
            return super.getBaseline();
        }
        abstractC9413n.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i10, int i11) {
        return super.getChildDrawingOrder(i10, i11);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f33685h;
    }

    public C9382D getCompatAccessibilityDelegate() {
        return this.f33655R0;
    }

    public C9409j getEdgeEffectFactory() {
        return this.f33695n0;
    }

    public AbstractC9410k getItemAnimator() {
        return this.f33700s0;
    }

    public int getItemDecorationCount() {
        return this.f33653Q.size();
    }

    public AbstractC9413n getLayoutManager() {
        return this.f33641H;
    }

    public int getMaxFlingVelocity() {
        return this.f33637D0;
    }

    public int getMinFlingVelocity() {
        return this.f33636C0;
    }

    public long getNanoTime() {
        if (f33630h1) {
            return System.nanoTime();
        }
        return 0L;
    }

    public AbstractC9416q getOnFlingListener() {
        return this.f33635B0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f33640G0;
    }

    public C9419t getRecycledViewPool() {
        return this.f33674c.m13615d();
    }

    public int getScrollState() {
        return this.f33701t0;
    }

    /* JADX INFO: renamed from: h */
    public final void m13474h(InterfaceC9415p interfaceC9415p) {
        if (this.f33687i0 == null) {
            this.f33687i0 = new ArrayList();
        }
        this.f33687i0.add(interfaceC9415p);
    }

    /* JADX INFO: renamed from: h0 */
    public final int m13475h0(float f10, int i10) {
        float width = f10 / getWidth();
        float height = i10 / getHeight();
        EdgeEffect edgeEffect = this.f33697p0;
        float f11 = 0.0f;
        if (edgeEffect == null || C0222b.m446a(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f33699r0;
            if (edgeEffect2 != null && C0222b.m446a(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.f33699r0.onRelease();
                } else {
                    float fM447b = C0222b.m447b(this.f33699r0, height, 1.0f - width);
                    if (C0222b.m446a(this.f33699r0) == 0.0f) {
                        this.f33699r0.onRelease();
                    }
                    f11 = fM447b;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.f33697p0.onRelease();
            } else {
                float f12 = -C0222b.m447b(this.f33697p0, -height, width);
                if (C0222b.m446a(this.f33697p0) == 0.0f) {
                    this.f33697p0.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getHeight());
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m31043f(0);
    }

    /* JADX INFO: renamed from: i */
    public final void m13476i(InterfaceC9417r interfaceC9417r) {
        this.f33657T.add(interfaceC9417r);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m13477i0(AbstractC9412m abstractC9412m) {
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n != null) {
            abstractC9413n.mo13410o("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList<AbstractC9412m> arrayList = this.f33653Q;
        arrayList.remove(abstractC9412m);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        m13460V();
        requestLayout();
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f33661V;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f33678d0;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f84724d;
    }

    /* JADX INFO: renamed from: j */
    public final void m13478j(AbstractC9418s abstractC9418s) {
        if (this.f33649M0 == null) {
            this.f33649M0 = new ArrayList();
        }
        this.f33649M0.add(abstractC9418s);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m13479j0() {
        int itemDecorationCount = getItemDecorationCount();
        if (itemDecorationCount <= 0) {
            throw new IndexOutOfBoundsException(C1357c.m2282a(itemDecorationCount, "0 is an invalid index for size "));
        }
        m13477i0(m13455Q(0));
    }

    /* JADX INFO: renamed from: k */
    public final void m13480k(String str) {
        if (m13458T()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException(C1787a.m3017c(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        }
        if (this.f33694m0 > 0) {
            new IllegalStateException(C1787a.m3017c(this, new StringBuilder("")));
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final void m13481k0(InterfaceC9417r interfaceC9417r) {
        this.f33657T.remove(interfaceC9417r);
        if (this.f33659U == interfaceC9417r) {
            this.f33659U = null;
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m13482l0(AbstractC9418s abstractC9418s) {
        ArrayList arrayList = this.f33649M0;
        if (arrayList != null) {
            arrayList.remove(abstractC9418s);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m13483m() {
        int iM13713h = this.f33681f.m13713h();
        for (int i10 = 0; i10 < iM13713h; i10++) {
            AbstractC9399D abstractC9399DM13435O = m13435O(this.f33681f.m13712g(i10));
            if (!abstractC9399DM13435O.m13528q()) {
                abstractC9399DM13435O.f33721d = -1;
                abstractC9399DM13435O.f33724g = -1;
            }
        }
        C9420u c9420u = this.f33674c;
        ArrayList<AbstractC9399D> arrayList = c9420u.f33787c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC9399D abstractC9399D = arrayList.get(i11);
            abstractC9399D.f33721d = -1;
            abstractC9399D.f33724g = -1;
        }
        ArrayList<AbstractC9399D> arrayList2 = c9420u.f33785a;
        int size2 = arrayList2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            AbstractC9399D abstractC9399D2 = arrayList2.get(i12);
            abstractC9399D2.f33721d = -1;
            abstractC9399D2.f33724g = -1;
        }
        ArrayList<AbstractC9399D> arrayList3 = c9420u.f33786b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i13 = 0; i13 < size3; i13++) {
                AbstractC9399D abstractC9399D3 = c9420u.f33786b.get(i13);
                abstractC9399D3.f33721d = -1;
                abstractC9399D3.f33724g = -1;
            }
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final void m13484m0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f33690k;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C9414o) {
            C9414o c9414o = (C9414o) layoutParams;
            if (!c9414o.f33776c) {
                int i10 = rect.left;
                Rect rect2 = c9414o.f33775b;
                rect.left = i10 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.f33641H.mo13576E0(this, view, this.f33690k, !this.f33669a0, view2 == null);
    }

    /* JADX INFO: renamed from: n */
    public final void m13485n(int i10, int i11) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f33696o0;
        if (edgeEffect == null || edgeEffect.isFinished() || i10 <= 0) {
            zIsFinished = false;
        } else {
            this.f33696o0.onRelease();
            zIsFinished = this.f33696o0.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f33698q0;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i10 < 0) {
            this.f33698q0.onRelease();
            zIsFinished |= this.f33698q0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f33697p0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i11 > 0) {
            this.f33697p0.onRelease();
            zIsFinished |= this.f33697p0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f33699r0;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i11 < 0) {
            this.f33699r0.onRelease();
            zIsFinished |= this.f33699r0.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m13486n0() {
        VelocityTracker velocityTracker = this.f33703v0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        m13505x0(0);
        EdgeEffect edgeEffect = this.f33696o0;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f33696o0.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f33697p0;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f33697p0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f33698q0;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f33698q0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f33699r0;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f33699r0.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fc A[DONT_INVERT, PHI: r7
      0x00fc: PHI (r7v10 boolean) = (r7v8 boolean), (r7v11 boolean) binds: [B:34:0x00e3, B:32:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:41:0x0106  */
    /* JADX INFO: renamed from: o0 */
    public final boolean m13487o0(int i10, int i11, MotionEvent motionEvent, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z10;
        boolean z11;
        m13488p();
        AbstractC9405f abstractC9405f = this.f33707y;
        int[] iArr = this.f33664W0;
        if (abstractC9405f != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            m13489p0(i10, i11, iArr);
            i13 = iArr[0];
            i14 = iArr[1];
            i15 = i10 - i13;
            i16 = i11 - i14;
        } else {
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
        }
        if (!this.f33653Q.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        m13502w(i13, i14, i15, i16, this.f33660U0, i12, iArr);
        int i17 = iArr[0];
        int i18 = i15 - i17;
        int i19 = iArr[1];
        int i20 = i16 - i19;
        boolean z12 = (i17 == 0 && i19 == 0) ? false : true;
        int i21 = this.f33708y0;
        int[] iArr2 = this.f33660U0;
        int i22 = iArr2[0];
        this.f33708y0 = i21 - i22;
        int i23 = this.f33709z0;
        int i24 = iArr2[1];
        this.f33709z0 = i23 - i24;
        int[] iArr3 = this.f33662V0;
        iArr3[0] = iArr3[0] + i22;
        iArr3[1] = iArr3[1] + i24;
        if (getOverScrollMode() != 2) {
            if (motionEvent == null || (motionEvent.getSource() & 8194) == 8194) {
                z10 = true;
            } else {
                float x10 = motionEvent.getX();
                float f10 = i18;
                float y10 = motionEvent.getY();
                float f11 = i20;
                if (f10 < 0.0f) {
                    m13508z();
                    z10 = true;
                    C0222b.m447b(this.f33696o0, (-f10) / getWidth(), 1.0f - (y10 / getHeight()));
                } else {
                    z10 = true;
                    if (f10 > 0.0f) {
                        m13442A();
                        C0222b.m447b(this.f33698q0, f10 / getWidth(), y10 / getHeight());
                    } else {
                        z11 = false;
                    }
                    if (f11 < 0.0f) {
                        m13443B();
                        C0222b.m447b(this.f33697p0, (-f11) / getHeight(), x10 / getWidth());
                    } else if (f11 > 0.0f) {
                        m13506y();
                        C0222b.m447b(this.f33699r0, f11 / getHeight(), 1.0f - (x10 / getWidth()));
                    } else if (z11 || f10 != 0.0f || f11 != 0.0f) {
                        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                        postInvalidateOnAnimation();
                    }
                    z11 = z10;
                    if (z11) {
                        WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                        postInvalidateOnAnimation();
                    } else {
                        WeakHashMap<View, C24873Q> weakHashMap3 = C24861E.f84630a;
                        postInvalidateOnAnimation();
                    }
                }
                z11 = z10;
                if (f11 < 0.0f) {
                    m13443B();
                    C0222b.m447b(this.f33697p0, (-f11) / getHeight(), x10 / getWidth());
                } else if (f11 > 0.0f) {
                    m13506y();
                    C0222b.m447b(this.f33699r0, f11 / getHeight(), 1.0f - (x10 / getWidth()));
                } else if (z11) {
                    WeakHashMap<View, C24873Q> weakHashMap4 = C24861E.f84630a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap<View, C24873Q> weakHashMap5 = C24861E.f84630a;
                    postInvalidateOnAnimation();
                }
                z11 = z10;
                if (z11) {
                    WeakHashMap<View, C24873Q> weakHashMap6 = C24861E.f84630a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap<View, C24873Q> weakHashMap7 = C24861E.f84630a;
                    postInvalidateOnAnimation();
                }
            }
            m13485n(i10, i11);
        } else {
            z10 = true;
        }
        if (i13 != 0 || i14 != 0) {
            m13504x(i13, i14);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        if (!z12 && i13 == 0 && i14 == 0) {
            return false;
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.f33693l0 = 0;
        this.f33661V = true;
        this.f33669a0 = this.f33669a0 && !isLayoutRequested();
        this.f33674c.m13617f();
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n != null) {
            abstractC9413n.f33761g = true;
            abstractC9413n.mo13595g0(this);
        }
        this.f33654Q0 = false;
        if (f33630h1) {
            ThreadLocal<RunnableC9446o> threadLocal = RunnableC9446o.f34024e;
            RunnableC9446o runnableC9446o = threadLocal.get();
            this.f33643I0 = runnableC9446o;
            if (runnableC9446o == null) {
                this.f33643I0 = new RunnableC9446o();
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                Display display = getDisplay();
                if (isInEditMode() || display == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = display.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                RunnableC9446o runnableC9446o2 = this.f33643I0;
                runnableC9446o2.f34028c = (long) (1.0E9f / refreshRate);
                threadLocal.set(runnableC9446o2);
            }
            this.f33643I0.f34026a.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        RunnableC9446o runnableC9446o;
        super.onDetachedFromWindow();
        AbstractC9410k abstractC9410k = this.f33700s0;
        if (abstractC9410k != null) {
            abstractC9410k.mo13552f();
        }
        m13507y0();
        int i10 = 0;
        this.f33661V = false;
        AbstractC9413n abstractC9413n = this.f33641H;
        C9420u c9420u = this.f33674c;
        if (abstractC9413n != null) {
            abstractC9413n.f33761g = false;
            abstractC9413n.mo13402h0(this, c9420u);
        }
        this.f33665X0.clear();
        removeCallbacks(this.f33666Y0);
        this.f33683g.getClass();
        while (C9391J.a.f33582d.mo30512a() != null) {
        }
        int i11 = 0;
        while (true) {
            ArrayList<AbstractC9399D> arrayList = c9420u.f33787c;
            if (i11 >= arrayList.size()) {
                break;
            }
            C1236a.m2151c(arrayList.get(i11).f33718a);
            i11++;
        }
        c9420u.m13618g(RecyclerView.this.f33707y, false);
        while (i10 < getChildCount()) {
            int i12 = i10 + 1;
            View childAt = getChildAt(i10);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            ArrayList<InterfaceC1237b> arrayList2 = C1236a.m2156h(childAt).f3713a;
            for (int iM14389s = C10076o.m14389s(arrayList2); -1 < iM14389s; iM14389s--) {
                arrayList2.get(iM14389s).mo2164a();
            }
            i10 = i12;
        }
        if (!f33630h1 || (runnableC9446o = this.f33643I0) == null) {
            return;
        }
        runnableC9446o.f34026a.remove(this);
        this.f33643I0 = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList<AbstractC9412m> arrayList = this.f33653Q;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).mo9555g(canvas, this, this.f33645K0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f10;
        float axisValue;
        if (this.f33641H != null && !this.f33678d0 && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f10 = this.f33641H.mo13414s() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f33641H.mo13412r() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f33641H.mo13414s()) {
                    f10 = -axisValue2;
                } else if (this.f33641H.mo13412r()) {
                    axisValue = axisValue2;
                    f10 = 0.0f;
                } else {
                    f10 = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f10 = 0.0f;
                axisValue = 0.0f;
            }
            if (f10 != 0.0f || axisValue != 0.0f) {
                int i10 = (int) (axisValue * this.f33638E0);
                int i11 = (int) (f10 * this.f33639F0);
                AbstractC9413n abstractC9413n = this.f33641H;
                if (abstractC9413n != null && !this.f33678d0) {
                    int[] iArr = this.f33664W0;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    boolean zMo13412r = abstractC9413n.mo13412r();
                    boolean zMo13414s = this.f33641H.mo13414s();
                    int i12 = zMo13414s ? (zMo13412r ? 1 : 0) | 2 : zMo13412r ? 1 : 0;
                    float y10 = motionEvent.getY();
                    float x10 = motionEvent.getX();
                    int iM13473g0 = i10 - m13473g0(y10, i10);
                    int iM13475h0 = i11 - m13475h0(x10, i11);
                    getScrollingChildHelper().m31045h(i12, 1);
                    if (m13500v(zMo13412r ? iM13473g0 : 0, zMo13414s ? iM13475h0 : 0, 1, this.f33664W0, this.f33660U0)) {
                        iM13473g0 -= iArr[0];
                        iM13475h0 -= iArr[1];
                    }
                    m13487o0(zMo13412r ? iM13473g0 : 0, zMo13414s ? iM13475h0 : 0, motionEvent, 1);
                    RunnableC9446o runnableC9446o = this.f33643I0;
                    if (runnableC9446o != null && (iM13473g0 != 0 || iM13475h0 != 0)) {
                        runnableC9446o.m13747a(this, iM13473g0, iM13475h0);
                    }
                    m13505x0(1);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        if (!this.f33678d0) {
            this.f33659U = null;
            if (m13448G(motionEvent)) {
                m13486n0();
                setScrollState(0);
                return true;
            }
            AbstractC9413n abstractC9413n = this.f33641H;
            if (abstractC9413n != null) {
                boolean zMo13412r = abstractC9413n.mo13412r();
                boolean zMo13414s = this.f33641H.mo13414s();
                if (this.f33703v0 == null) {
                    this.f33703v0 = VelocityTracker.obtain();
                }
                this.f33703v0.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.f33680e0) {
                        this.f33680e0 = false;
                    }
                    this.f33702u0 = motionEvent.getPointerId(0);
                    int x10 = (int) (motionEvent.getX() + 0.5f);
                    this.f33708y0 = x10;
                    this.f33704w0 = x10;
                    int y10 = (int) (motionEvent.getY() + 0.5f);
                    this.f33709z0 = y10;
                    this.f33706x0 = y10;
                    EdgeEffect edgeEffect = this.f33696o0;
                    if (edgeEffect == null || C0222b.m446a(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
                        z10 = false;
                    } else {
                        C0222b.m447b(this.f33696o0, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                        z10 = true;
                    }
                    EdgeEffect edgeEffect2 = this.f33698q0;
                    boolean z12 = z10;
                    if (edgeEffect2 != null) {
                        z12 = z10;
                        if (C0222b.m446a(edgeEffect2) != 0.0f) {
                            z12 = z10;
                            if (!canScrollHorizontally(1)) {
                                C0222b.m447b(this.f33698q0, 0.0f, motionEvent.getY() / getHeight());
                                z12 = true;
                            }
                        }
                    }
                    EdgeEffect edgeEffect3 = this.f33697p0;
                    boolean z13 = z12;
                    if (edgeEffect3 != null) {
                        z13 = z12;
                        if (C0222b.m446a(edgeEffect3) != 0.0f) {
                            z13 = z12;
                            if (!canScrollVertically(-1)) {
                                C0222b.m447b(this.f33697p0, 0.0f, motionEvent.getX() / getWidth());
                                z13 = true;
                            }
                        }
                    }
                    EdgeEffect edgeEffect4 = this.f33699r0;
                    boolean z14 = z13;
                    if (edgeEffect4 != null) {
                        z14 = z13;
                        if (C0222b.m446a(edgeEffect4) != 0.0f) {
                            z14 = z13;
                            if (!canScrollVertically(1)) {
                                C0222b.m447b(this.f33699r0, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
                                z14 = true;
                            }
                        }
                    }
                    if (z14 || this.f33701t0 == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        m13505x0(1);
                    }
                    int[] iArr = this.f33662V0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i10 = zMo13412r;
                    if (zMo13414s) {
                        i10 = (zMo13412r ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().m31045h(i10, 0);
                } else if (actionMasked == 1) {
                    this.f33703v0.clear();
                    m13505x0(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f33702u0);
                    if (iFindPointerIndex >= 0) {
                        int x11 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                        int y11 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                        if (this.f33701t0 != 1) {
                            int i11 = x11 - this.f33704w0;
                            int i12 = y11 - this.f33706x0;
                            if (!zMo13412r || Math.abs(i11) <= this.f33634A0) {
                                z11 = false;
                            } else {
                                this.f33708y0 = x11;
                                z11 = true;
                            }
                            if (zMo13414s && Math.abs(i12) > this.f33634A0) {
                                this.f33709z0 = y11;
                                z11 = true;
                            }
                            if (z11) {
                                setScrollState(1);
                            }
                        }
                    }
                } else if (actionMasked == 3) {
                    m13486n0();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.f33702u0 = motionEvent.getPointerId(actionIndex);
                    int x12 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.f33708y0 = x12;
                    this.f33704w0 = x12;
                    int y12 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.f33709z0 = y12;
                    this.f33706x0 = y12;
                } else if (actionMasked == 6) {
                    m13466b0(motionEvent);
                }
                if (this.f33701t0 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Trace.beginSection("RV OnLayout");
        m13494s();
        Trace.endSection();
        this.f33669a0 = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n == null) {
            m13490q(i10, i11);
            return;
        }
        boolean zMo13391Z = abstractC9413n.mo13391Z();
        boolean z10 = false;
        C9425z c9425z = this.f33645K0;
        if (zMo13391Z) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f33641H.f33756b.m13490q(i10, i11);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z10 = true;
            }
            this.f33667Z0 = z10;
            if (z10 || this.f33707y == null) {
                return;
            }
            if (c9425z.f33811d == 1) {
                m13496t();
            }
            this.f33641H.m13581K0(i10, i11);
            c9425z.f33816i = true;
            m13498u();
            this.f33641H.m13582M0(i10, i11);
            if (this.f33641H.mo13385P0()) {
                this.f33641H.m13581K0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), C16311C.BUFFER_FLAG_ENCRYPTED));
                c9425z.f33816i = true;
                m13498u();
                this.f33641H.m13582M0(i10, i11);
            }
            this.f33670a1 = getMeasuredWidth();
            this.f33673b1 = getMeasuredHeight();
            return;
        }
        if (this.f33663W) {
            this.f33641H.f33756b.m13490q(i10, i11);
            return;
        }
        if (this.f33684g0) {
            m13501v0();
            m13464Z();
            m13468d0();
            m13465a0(true);
            if (c9425z.f33818k) {
                c9425z.f33814g = true;
            } else {
                this.f33679e.m13694c();
                c9425z.f33814g = false;
            }
            this.f33684g0 = false;
            m13503w0(false);
        } else if (c9425z.f33818k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        AbstractC9405f abstractC9405f = this.f33707y;
        if (abstractC9405f != null) {
            c9425z.f33812e = abstractC9405f.mo8627d();
        } else {
            c9425z.f33812e = 0;
        }
        m13501v0();
        this.f33641H.f33756b.m13490q(i10, i11);
        m13503w0(false);
        c9425z.f33814g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (m13458T()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i10, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C9423x)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C9423x c9423x = (C9423x) parcelable;
        this.f33677d = c9423x;
        super.onRestoreInstanceState(c9423x.f4562a);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C9423x c9423x = new C9423x(super.onSaveInstanceState());
        C9423x c9423x2 = this.f33677d;
        if (c9423x2 != null) {
            c9423x.f33794c = c9423x2.f33794c;
            return c9423x;
        }
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n != null) {
            c9423x.f33794c = abstractC9413n.mo13422w0();
            return c9423x;
        }
        c9423x.f33794c = null;
        return c9423x;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 == i12 && i11 == i13) {
            return;
        }
        this.f33699r0 = null;
        this.f33697p0 = null;
        this.f33698q0 = null;
        this.f33696o0 = null;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x022c  */
    /* JADX WARN: Code duplicated, block: B:155:0x026e  */
    /* JADX WARN: Code duplicated, block: B:181:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4 A[PHI: r1
      0x00e4: PHI (r1v55 int) = (r1v39 int), (r1v59 int) binds: [B:49:0x00cd, B:53:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zM13448G;
        int iMax;
        int i10;
        boolean z10;
        if (!this.f33678d0 && !this.f33680e0) {
            InterfaceC9417r interfaceC9417r = this.f33659U;
            if (interfaceC9417r == null) {
                zM13448G = motionEvent.getAction() == 0 ? false : m13448G(motionEvent);
            } else {
                interfaceC9417r.mo13605a(this, motionEvent);
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.f33659U = null;
                }
                zM13448G = true;
            }
            if (zM13448G) {
                m13486n0();
                setScrollState(0);
                return true;
            }
            AbstractC9413n abstractC9413n = this.f33641H;
            if (abstractC9413n != null) {
                boolean zMo13412r = abstractC9413n.mo13412r();
                boolean zMo13414s = this.f33641H.mo13414s();
                if (this.f33703v0 == null) {
                    this.f33703v0 = VelocityTracker.obtain();
                }
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr = this.f33662V0;
                if (actionMasked == 0) {
                    iArr[1] = 0;
                    iArr[0] = 0;
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.offsetLocation(iArr[0], iArr[1]);
                if (actionMasked != 0) {
                    if (actionMasked == 1) {
                        this.f33703v0.addMovement(motionEventObtain);
                        VelocityTracker velocityTracker = this.f33703v0;
                        int i11 = this.f33637D0;
                        velocityTracker.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, i11);
                        float f10 = zMo13412r ? -this.f33703v0.getXVelocity(this.f33702u0) : 0.0f;
                        float f11 = zMo13414s ? -this.f33703v0.getYVelocity(this.f33702u0) : 0.0f;
                        if (f10 == 0.0f && f11 == 0.0f) {
                            setScrollState(0);
                        } else {
                            int i12 = (int) f10;
                            int iMax2 = (int) f11;
                            AbstractC9413n abstractC9413n2 = this.f33641H;
                            if (abstractC9413n2 == null || this.f33678d0) {
                                setScrollState(0);
                            } else {
                                int iMo13412r = abstractC9413n2.mo13412r();
                                boolean zMo13414s2 = this.f33641H.mo13414s();
                                int i13 = this.f33636C0;
                                if (iMo13412r == 0 || Math.abs(i12) < i13) {
                                    i12 = 0;
                                }
                                if (!zMo13414s2 || Math.abs(iMax2) < i13) {
                                    iMax2 = 0;
                                }
                                if (i12 == 0 && iMax2 == 0) {
                                    setScrollState(0);
                                } else {
                                    if (i12 == 0) {
                                        iMax = 0;
                                    } else {
                                        EdgeEffect edgeEffect = this.f33696o0;
                                        if (edgeEffect == null || C0222b.m446a(edgeEffect) == 0.0f) {
                                            EdgeEffect edgeEffect2 = this.f33698q0;
                                            if (edgeEffect2 == null || C0222b.m446a(edgeEffect2) == 0.0f) {
                                                iMax = 0;
                                            } else if (m13495s0(this.f33698q0, i12, getWidth())) {
                                                this.f33698q0.onAbsorb(i12);
                                                i12 = 0;
                                            }
                                        } else {
                                            int i14 = -i12;
                                            if (m13495s0(this.f33696o0, i14, getWidth())) {
                                                this.f33696o0.onAbsorb(i14);
                                                i12 = 0;
                                            }
                                        }
                                        iMax = i12;
                                        i12 = 0;
                                    }
                                    if (iMax2 == 0) {
                                        i10 = iMax2;
                                        iMax2 = 0;
                                    } else {
                                        EdgeEffect edgeEffect3 = this.f33697p0;
                                        if (edgeEffect3 == null || C0222b.m446a(edgeEffect3) == 0.0f) {
                                            EdgeEffect edgeEffect4 = this.f33699r0;
                                            if (edgeEffect4 == null || C0222b.m446a(edgeEffect4) == 0.0f) {
                                                i10 = iMax2;
                                                iMax2 = 0;
                                            } else if (m13495s0(this.f33699r0, iMax2, getHeight())) {
                                                this.f33699r0.onAbsorb(iMax2);
                                                iMax2 = 0;
                                            }
                                        } else {
                                            int i15 = -iMax2;
                                            if (m13495s0(this.f33697p0, i15, getHeight())) {
                                                this.f33697p0.onAbsorb(i15);
                                                iMax2 = 0;
                                            }
                                        }
                                        i10 = 0;
                                    }
                                    RunnableC9398C runnableC9398C = this.f33642H0;
                                    if (iMax != 0 || iMax2 != 0) {
                                        int i16 = -i11;
                                        iMax = Math.max(i16, Math.min(iMax, i11));
                                        iMax2 = Math.max(i16, Math.min(iMax2, i11));
                                        runnableC9398C.m13509a(iMax, iMax2);
                                    }
                                    if (i12 != 0 || i10 != 0) {
                                        float f12 = i12;
                                        float f13 = i10;
                                        if (dispatchNestedPreFling(f12, f13)) {
                                            setScrollState(0);
                                        } else {
                                            boolean z11 = iMo13412r != 0 || zMo13414s2;
                                            dispatchNestedFling(f12, f13, z11);
                                            AbstractC9416q abstractC9416q = this.f33635B0;
                                            if (abstractC9416q == null || !abstractC9416q.mo13318a(i12, i10)) {
                                                if (z11) {
                                                    if (zMo13414s2) {
                                                        iMo13412r = (iMo13412r == true ? 1 : 0) | 2;
                                                    }
                                                    getScrollingChildHelper().m31045h(iMo13412r, 1);
                                                    int i17 = -i11;
                                                    runnableC9398C.m13509a(Math.max(i17, Math.min(i12, i11)), Math.max(i17, Math.min(i10, i11)));
                                                } else {
                                                    setScrollState(0);
                                                }
                                            }
                                        }
                                    } else if (iMax == 0 && iMax2 == 0) {
                                        setScrollState(0);
                                    }
                                }
                            }
                        }
                        m13486n0();
                    } else if (actionMasked == 2) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.f33702u0);
                        if (iFindPointerIndex >= 0) {
                            int x10 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                            int y10 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                            int iMax3 = this.f33708y0 - x10;
                            int iMax4 = this.f33709z0 - y10;
                            if (this.f33701t0 != 1) {
                                if (zMo13412r) {
                                    iMax3 = iMax3 > 0 ? Math.max(0, iMax3 - this.f33634A0) : Math.min(0, iMax3 + this.f33634A0);
                                    if (iMax3 != 0) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                } else {
                                    z10 = false;
                                }
                                if (zMo13414s) {
                                    iMax4 = iMax4 > 0 ? Math.max(0, iMax4 - this.f33634A0) : Math.min(0, iMax4 + this.f33634A0);
                                    if (iMax4 != 0) {
                                        z10 = true;
                                    }
                                }
                                if (z10) {
                                    setScrollState(1);
                                }
                            }
                            if (this.f33701t0 == 1) {
                                int[] iArr2 = this.f33664W0;
                                iArr2[0] = 0;
                                iArr2[1] = 0;
                                int iM13473g0 = iMax3 - m13473g0(motionEvent.getY(), iMax3);
                                int iM13475h0 = iMax4 - m13475h0(motionEvent.getX(), iMax4);
                                boolean zM13500v = m13500v(zMo13412r ? iM13473g0 : 0, zMo13414s ? iM13475h0 : 0, 0, this.f33664W0, this.f33660U0);
                                int[] iArr3 = this.f33660U0;
                                if (zM13500v) {
                                    iM13473g0 -= iArr2[0];
                                    iM13475h0 -= iArr2[1];
                                    iArr[0] = iArr[0] + iArr3[0];
                                    iArr[1] = iArr[1] + iArr3[1];
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                }
                                int i18 = iM13473g0;
                                int i19 = iM13475h0;
                                this.f33708y0 = x10 - iArr3[0];
                                this.f33709z0 = y10 - iArr3[1];
                                if (m13487o0(zMo13412r ? i18 : 0, zMo13414s ? i19 : 0, motionEvent, 0)) {
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                }
                                RunnableC9446o runnableC9446o = this.f33643I0;
                                if (runnableC9446o != null && (i18 != 0 || i19 != 0)) {
                                    runnableC9446o.m13747a(this, i18, i19);
                                }
                            }
                        }
                    } else if (actionMasked == 3) {
                        m13486n0();
                        setScrollState(0);
                    } else if (actionMasked == 5) {
                        this.f33702u0 = motionEvent.getPointerId(actionIndex);
                        int x11 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                        this.f33708y0 = x11;
                        this.f33704w0 = x11;
                        int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                        this.f33709z0 = y11;
                        this.f33706x0 = y11;
                    } else if (actionMasked == 6) {
                        m13466b0(motionEvent);
                    }
                    motionEventObtain.recycle();
                    return true;
                }
                this.f33702u0 = motionEvent.getPointerId(0);
                int x12 = (int) (motionEvent.getX() + 0.5f);
                this.f33708y0 = x12;
                this.f33704w0 = x12;
                int y12 = (int) (motionEvent.getY() + 0.5f);
                this.f33709z0 = y12;
                this.f33706x0 = y12;
                int i20 = zMo13412r;
                if (zMo13414s) {
                    i20 = (zMo13412r ? 1 : 0) | 2;
                }
                getScrollingChildHelper().m31045h(i20, 0);
                this.f33703v0.addMovement(motionEventObtain);
                motionEventObtain.recycle();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m13488p() {
        if (!this.f33669a0 || this.f33689j0) {
            Trace.beginSection("RV FullInvalidate");
            m13494s();
            Trace.endSection();
            return;
        }
        if (this.f33679e.m13698g()) {
            C9432a c9432a = this.f33679e;
            int i10 = c9432a.f33883f;
            if ((i10 & 4) == 0 || (i10 & 11) != 0) {
                if (c9432a.m13698g()) {
                    Trace.beginSection("RV FullInvalidate");
                    m13494s();
                    Trace.endSection();
                    return;
                }
                return;
            }
            Trace.beginSection("RV PartialInvalidate");
            m13501v0();
            m13464Z();
            this.f33679e.m13701j();
            if (!this.f33675c0) {
                int iM13710e = this.f33681f.m13710e();
                for (int i11 = 0; i11 < iM13710e; i11++) {
                    AbstractC9399D abstractC9399DM13435O = m13435O(this.f33681f.m13709d(i11));
                    if (abstractC9399DM13435O != null && !abstractC9399DM13435O.m13528q() && abstractC9399DM13435O.m13524m()) {
                        m13494s();
                    }
                }
                this.f33679e.m13693b();
            }
            m13503w0(true);
            m13465a0(true);
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m13489p0(int i10, int i11, int[] iArr) {
        AbstractC9399D abstractC9399D;
        m13501v0();
        m13464Z();
        Trace.beginSection("RV Scroll");
        C9425z c9425z = this.f33645K0;
        m13445D(c9425z);
        C9420u c9420u = this.f33674c;
        int iMo13334G0 = i10 != 0 ? this.f33641H.mo13334G0(i10, c9420u, c9425z) : 0;
        int iMo13338I0 = i11 != 0 ? this.f33641H.mo13338I0(i11, c9420u, c9425z) : 0;
        Trace.endSection();
        int iM13710e = this.f33681f.m13710e();
        for (int i12 = 0; i12 < iM13710e; i12++) {
            View viewM13709d = this.f33681f.m13709d(i12);
            AbstractC9399D abstractC9399DM13453N = m13453N(viewM13709d);
            if (abstractC9399DM13453N != null && (abstractC9399D = abstractC9399DM13453N.f33726i) != null) {
                int left = viewM13709d.getLeft();
                int top = viewM13709d.getTop();
                View view = abstractC9399D.f33718a;
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        m13465a0(true);
        m13503w0(false);
        if (iArr != null) {
            iArr[0] = iMo13334G0;
            iArr[1] = iMo13338I0;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m13490q(int i10, int i11) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        setMeasuredDimension(AbstractC9413n.m13570u(i10, paddingRight, getMinimumWidth()), AbstractC9413n.m13570u(i11, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    /* JADX INFO: renamed from: q0 */
    public final void m13491q0(int i10) {
        if (this.f33678d0) {
            return;
        }
        m13507y0();
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n == null) {
            return;
        }
        abstractC9413n.mo13384H0(i10);
        awakenScrollBars();
    }

    /* JADX INFO: renamed from: r */
    public final void m13492r(View view) {
        AbstractC9399D abstractC9399DM13435O = m13435O(view);
        mo13463Y(view);
        AbstractC9405f abstractC9405f = this.f33707y;
        if (abstractC9405f != null && abstractC9399DM13435O != null) {
            abstractC9405f.mo13537r(abstractC9399DM13435O);
        }
        ArrayList arrayList = this.f33687i0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((InterfaceC9415p) this.f33687i0.get(size)).mo506b(view);
            }
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final void m13493r0(AbstractC9405f<?> abstractC9405f, boolean z10, boolean z11) {
        AbstractC9405f abstractC9405f2 = this.f33707y;
        C9422w c9422w = this.f33671b;
        if (abstractC9405f2 != null) {
            abstractC9405f2.m13540v(c9422w);
            this.f33707y.mo198o(this);
        }
        C9420u c9420u = this.f33674c;
        if (!z10 || z11) {
            AbstractC9410k abstractC9410k = this.f33700s0;
            if (abstractC9410k != null) {
                abstractC9410k.mo13552f();
            }
            AbstractC9413n abstractC9413n = this.f33641H;
            if (abstractC9413n != null) {
                abstractC9413n.m13571A0(c9420u);
                this.f33641H.m13572B0(c9420u);
            }
            c9420u.m13613b();
        }
        C9432a c9432a = this.f33679e;
        c9432a.m13702k(c9432a.f33879b);
        c9432a.m13702k(c9432a.f33880c);
        c9432a.f33883f = 0;
        AbstractC9405f<?> abstractC9405f3 = this.f33707y;
        this.f33707y = abstractC9405f;
        if (abstractC9405f != null) {
            abstractC9405f.m13538t(c9422w);
            abstractC9405f.mo195k(this);
        }
        AbstractC9413n abstractC9413n2 = this.f33641H;
        if (abstractC9413n2 != null) {
            abstractC9413n2.mo13594f0(this.f33707y);
        }
        AbstractC9405f abstractC9405f4 = this.f33707y;
        c9420u.m13613b();
        c9420u.m13618g(abstractC9405f3, true);
        C9419t c9419tM13615d = c9420u.m13615d();
        if (abstractC9405f3 != null) {
            c9419tM13615d.f33779b--;
        }
        if (!z10 && c9419tM13615d.f33779b == 0) {
            c9419tM13615d.mo13608a();
        }
        if (abstractC9405f4 != null) {
            c9419tM13615d.f33779b++;
        } else {
            c9419tM13615d.getClass();
        }
        c9420u.m13617f();
        this.f33645K0.f33813f = true;
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z10) {
        AbstractC9399D abstractC9399DM13435O = m13435O(view);
        if (abstractC9399DM13435O != null) {
            if (abstractC9399DM13435O.m13523l()) {
                abstractC9399DM13435O.f33727j &= -257;
            } else if (!abstractC9399DM13435O.m13528q()) {
                StringBuilder sb2 = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb2.append(abstractC9399DM13435O);
                throw new IllegalArgumentException(C1787a.m3017c(this, sb2));
            }
        }
        view.clearAnimation();
        m13492r(view);
        super.removeDetachedView(view, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        AbstractC9424y abstractC9424y = this.f33641H.f33759e;
        if ((abstractC9424y == null || !abstractC9424y.f33799e) && !m13458T() && view2 != null) {
            m13484m0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        return this.f33641H.mo13576E0(this, view, rect, z10, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        ArrayList<InterfaceC9417r> arrayList = this.f33657T;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).mo13607e(z10);
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f33672b0 != 0 || this.f33678d0) {
            this.f33675c0 = true;
        } else {
            super.requestLayout();
        }
    }

    /* JADX WARN: Code duplicated, block: B:173:0x0362  */
    /* JADX WARN: Code duplicated, block: B:192:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:194:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:200:0x03be  */
    /* JADX WARN: Code duplicated, block: B:202:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:204:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:207:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:210:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:213:0x03e3 A[LOOP:4: B:206:0x03d0->B:213:0x03e3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:216:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:219:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:222:0x0401 A[LOOP:5: B:215:0x03ee->B:222:0x0401, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:224:0x0406  */
    /* JADX WARN: Code duplicated, block: B:253:0x03e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x03e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x03e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x0404 A[EDGE_INSN: B:257:0x0404->B:223:0x0404 BREAK  A[LOOP:5: B:215:0x03ee->B:222:0x0401], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x03ff A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0, types: [android.view.View, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [int] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r3v14, types: [boolean] */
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
    /* JADX INFO: renamed from: s */
    public final void m13494s() {
        int i10;
        long j10;
        AbstractC9399D abstractC9399D;
        int i11;
        int iM13638b;
        int i12;
        int iMin;
        AbstractC9399D abstractC9399DM13450J;
        View view;
        AbstractC9399D abstractC9399DM13450J2;
        View view2;
        int i13;
        View viewFindViewById;
        ArrayList arrayList;
        View view3;
        boolean z10;
        AbstractC9410k.b bVar;
        ?? r10;
        boolean zMo13311m;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        if (this.f33707y == null || this.f33641H == null) {
            return;
        }
        C9425z c9425z = this.f33645K0;
        boolean z11 = false;
        c9425z.f33816i = false;
        int i19 = 1;
        boolean z12 = this.f33667Z0 && !(this.f33670a1 == getWidth() && this.f33673b1 == getHeight());
        this.f33670a1 = 0;
        this.f33673b1 = 0;
        this.f33667Z0 = false;
        if (c9425z.f33811d == 1) {
            m13496t();
            this.f33641H.m13580J0(this);
            m13498u();
        } else {
            C9432a c9432a = this.f33679e;
            if ((c9432a.f33880c.isEmpty() || c9432a.f33879b.isEmpty()) && !z12 && this.f33641H.f33753H == getWidth() && this.f33641H.f33754L == getHeight()) {
                this.f33641H.m13580J0(this);
            } else {
                this.f33641H.m13580J0(this);
                m13498u();
            }
        }
        c9425z.m13637a(4);
        m13501v0();
        m13464Z();
        c9425z.f33811d = 1;
        boolean z13 = c9425z.f33817j;
        C9420u c9420u = this.f33674c;
        C9391J c9391j = this.f33683g;
        if (z13) {
            int iM13710e = this.f33681f.m13710e() - 1;
            while (iM13710e >= 0) {
                AbstractC9399D abstractC9399DM13435O = m13435O(this.f33681f.m13709d(iM13710e));
                if (abstractC9399DM13435O.m13528q()) {
                    i16 = i19;
                } else {
                    long jM13452L = m13452L(abstractC9399DM13435O);
                    this.f33700s0.getClass();
                    AbstractC9410k.b bVar2 = new AbstractC9410k.b();
                    bVar2.m13558a(abstractC9399DM13435O);
                    AbstractC9399D abstractC9399DM2125b = c9391j.f33581b.m2125b(jM13452L);
                    if (abstractC9399DM2125b == null || abstractC9399DM2125b.m13528q()) {
                        i16 = i19;
                        c9391j.m13377a(abstractC9399DM13435O, bVar2);
                    } else {
                        C1202b0<AbstractC9399D, C9391J.a> c1202b0 = c9391j.f33580a;
                        C9391J.a aVar = c1202b0.get(abstractC9399DM2125b);
                        int i20 = (aVar == null || (aVar.f33583a & i19) == 0) ? 0 : i19;
                        C9391J.a aVar2 = c1202b0.get(abstractC9399DM13435O);
                        int i21 = (aVar2 == null || (aVar2.f33583a & i19) == 0) ? 0 : i19;
                        if (i20 == 0 || abstractC9399DM2125b != abstractC9399DM13435O) {
                            i16 = i19;
                            AbstractC9410k.b bVarM13378b = c9391j.m13378b(abstractC9399DM2125b, 4);
                            c9391j.m13377a(abstractC9399DM13435O, bVar2);
                            AbstractC9410k.b bVarM13378b2 = c9391j.m13378b(abstractC9399DM13435O, 8);
                            if (bVarM13378b == null) {
                                int iM13710e2 = this.f33681f.m13710e();
                                for (int i22 = 0; i22 < iM13710e2; i22++) {
                                    AbstractC9399D abstractC9399DM13435O2 = m13435O(this.f33681f.m13709d(i22));
                                    if (abstractC9399DM13435O2 != abstractC9399DM13435O && m13452L(abstractC9399DM13435O2) == jM13452L) {
                                        AbstractC9405f abstractC9405f = this.f33707y;
                                        if (abstractC9405f == null || !abstractC9405f.f33742b) {
                                            StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                            sb2.append(abstractC9399DM13435O2);
                                            sb2.append(" \n View Holder 2:");
                                            sb2.append(abstractC9399DM13435O);
                                            throw new IllegalStateException(C1787a.m3017c(this, sb2));
                                        }
                                        StringBuilder sb3 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                        sb3.append(abstractC9399DM13435O2);
                                        sb3.append(" \n View Holder 2:");
                                        sb3.append(abstractC9399DM13435O);
                                        throw new IllegalStateException(C1787a.m3017c(this, sb3));
                                    }
                                }
                                Objects.toString(abstractC9399DM2125b);
                                Objects.toString(abstractC9399DM13435O);
                                m13444C();
                            } else {
                                abstractC9399DM2125b.m13527p(false);
                                if (i20 != 0) {
                                    m13470f(abstractC9399DM2125b);
                                }
                                if (abstractC9399DM2125b != abstractC9399DM13435O) {
                                    if (i21 != 0) {
                                        m13470f(abstractC9399DM13435O);
                                    }
                                    abstractC9399DM2125b.f33725h = abstractC9399DM13435O;
                                    m13470f(abstractC9399DM2125b);
                                    c9420u.m13626o(abstractC9399DM2125b);
                                    abstractC9399DM13435O.m13527p(false);
                                    abstractC9399DM13435O.f33726i = abstractC9399DM2125b;
                                }
                                AbstractC9384F abstractC9384F = (AbstractC9384F) this.f33700s0;
                                abstractC9384F.getClass();
                                int i23 = bVarM13378b.f33750a;
                                int i24 = bVarM13378b.f33751b;
                                if (abstractC9399DM13435O.m13528q()) {
                                    int i25 = bVarM13378b.f33750a;
                                    i18 = bVarM13378b.f33751b;
                                    i17 = i25;
                                } else {
                                    i17 = bVarM13378b2.f33750a;
                                    i18 = bVarM13378b2.f33751b;
                                }
                                if (abstractC9384F.mo13310l(abstractC9399DM2125b, abstractC9399DM13435O, i23, i24, i17, i18)) {
                                    m13467c0();
                                }
                            }
                        } else {
                            c9391j.m13377a(abstractC9399DM13435O, bVar2);
                            i16 = i19;
                        }
                    }
                }
                iM13710e--;
                i19 = i16;
            }
            i10 = i19;
            C1202b0<AbstractC9399D, C9391J.a> c1202b1 = c9391j.f33580a;
            int i26 = c1202b1.f3600c - 1;
            while (i26 >= 0) {
                AbstractC9399D abstractC9399DM2095h = c1202b1.m2095h(i26);
                C9391J.a aVarMo2097j = c1202b1.mo2097j(i26);
                int i27 = aVarMo2097j.f33583a;
                int i28 = i27 & 3;
                C9403d c9403d = this.f33676c1;
                if (i28 == 3) {
                    RecyclerView recyclerView = RecyclerView.this;
                    AbstractC9413n abstractC9413n = recyclerView.f33641H;
                    View view4 = abstractC9399DM2095h.f33718a;
                    abstractC9413n.m13575D0(view4);
                    recyclerView.f33674c.m13621j(view4);
                    r10 = z11;
                } else if ((i27 & 1) != 0) {
                    AbstractC9410k.b bVar3 = aVarMo2097j.f33584b;
                    if (bVar3 == null) {
                        RecyclerView recyclerView2 = RecyclerView.this;
                        AbstractC9413n abstractC9413n2 = recyclerView2.f33641H;
                        View view5 = abstractC9399DM2095h.f33718a;
                        abstractC9413n2.m13575D0(view5);
                        recyclerView2.f33674c.m13621j(view5);
                        r10 = z11;
                    } else {
                        c9403d.m13531b(abstractC9399DM2095h, bVar3, aVarMo2097j.f33585c);
                        r10 = z11;
                    }
                } else if ((i27 & 14) == 14) {
                    c9403d.m13530a(abstractC9399DM2095h, aVarMo2097j.f33584b, aVarMo2097j.f33585c);
                    r10 = z11;
                } else {
                    if ((i27 & 12) == 12) {
                        AbstractC9410k.b bVar4 = aVarMo2097j.f33584b;
                        AbstractC9410k.b bVar5 = aVarMo2097j.f33585c;
                        c9403d.getClass();
                        abstractC9399DM2095h.m13527p(z11);
                        RecyclerView recyclerView3 = RecyclerView.this;
                        if (recyclerView3.f33689j0) {
                            AbstractC9384F abstractC9384F2 = (AbstractC9384F) recyclerView3.f33700s0;
                            abstractC9384F2.getClass();
                            int i29 = bVar4.f33750a;
                            int i30 = bVar4.f33751b;
                            if (abstractC9399DM2095h.m13528q()) {
                                i14 = bVar4.f33750a;
                                i15 = bVar4.f33751b;
                            } else {
                                int i31 = bVar5.f33750a;
                                int i32 = bVar5.f33751b;
                                i14 = i31;
                                i15 = i32;
                            }
                            if (abstractC9384F2.mo13310l(abstractC9399DM2095h, abstractC9399DM2095h, i29, i30, i14, i15)) {
                                recyclerView3.m13467c0();
                            }
                        } else {
                            AbstractC9384F abstractC9384F3 = (AbstractC9384F) recyclerView3.f33700s0;
                            abstractC9384F3.getClass();
                            int i33 = bVar4.f33750a;
                            int i34 = bVar5.f33750a;
                            if (i33 == i34 && bVar4.f33751b == bVar5.f33751b) {
                                abstractC9384F3.m13549c(abstractC9399DM2095h);
                                zMo13311m = false;
                            } else {
                                zMo13311m = abstractC9384F3.mo13311m(abstractC9399DM2095h, i33, bVar4.f33751b, i34, bVar5.f33751b);
                            }
                            if (zMo13311m) {
                                recyclerView3.m13467c0();
                            }
                        }
                        r10 = 0;
                    } else {
                        if ((i27 & 4) != 0) {
                            bVar = null;
                            c9403d.m13531b(abstractC9399DM2095h, aVarMo2097j.f33584b, null);
                        } else {
                            bVar = null;
                            if ((i27 & 8) != 0) {
                                c9403d.m13530a(abstractC9399DM2095h, aVarMo2097j.f33584b, aVarMo2097j.f33585c);
                            }
                        }
                        r10 = 0;
                    }
                    aVarMo2097j.f33583a = r10;
                    aVarMo2097j.f33584b = bVar;
                    aVarMo2097j.f33585c = bVar;
                    C9391J.a.f33582d.mo30513b(aVarMo2097j);
                    i26--;
                    z11 = false;
                }
                bVar = null;
                aVarMo2097j.f33583a = r10;
                aVarMo2097j.f33584b = bVar;
                aVarMo2097j.f33585c = bVar;
                C9391J.a.f33582d.mo30513b(aVarMo2097j);
                i26--;
                z11 = false;
            }
        } else {
            i10 = 1;
        }
        View view6 = null;
        this.f33641H.m13572B0(c9420u);
        c9425z.f33809b = c9425z.f33812e;
        this.f33689j0 = false;
        this.f33691k0 = false;
        c9425z.f33817j = false;
        c9425z.f33818k = false;
        this.f33641H.f33760f = false;
        ArrayList<AbstractC9399D> arrayList2 = c9420u.f33786b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        AbstractC9413n abstractC9413n3 = this.f33641H;
        if (abstractC9413n3.f33765l) {
            abstractC9413n3.f33764k = 0;
            abstractC9413n3.f33765l = false;
            c9420u.m13627p();
        }
        this.f33641H.mo13358u0(c9425z);
        ?? r11 = i10;
        m13465a0(r11);
        m13503w0(false);
        c9391j.f33580a.clear();
        c9391j.f33581b.m2124a();
        int[] iArr = this.f33656S0;
        int i35 = iArr[0];
        int i36 = iArr[r11 == true ? 1 : 0];
        m13449H(iArr);
        if ((iArr[0] == i35 && iArr[r11 == true ? 1 : 0] == i36) ? false : true) {
            m13504x(0, 0);
        }
        if (this.f33640G0 && this.f33707y != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                j10 = c9425z.f33820m;
                if (j10 == -1) {
                    abstractC9399D = null;
                } else {
                    abstractC9399D = null;
                }
                if (abstractC9399D != null) {
                    arrayList = this.f33681f.f33912c;
                    view3 = abstractC9399D.f33718a;
                    if (!arrayList.contains(view3)) {
                        if (this.f33681f.m13710e() > 0) {
                            int i37 = c9425z.f33819l;
                            if (i37 != -1) {
                            }
                            iM13638b = c9425z.m13638b();
                            i12 = i11;
                            while (true) {
                                if (i12 < iM13638b) {
                                    abstractC9399DM13450J2 = m13450J(i12);
                                    if (abstractC9399DM13450J2 != null) {
                                        view2 = abstractC9399DM13450J2.f33718a;
                                        if (view2.hasFocusable()) {
                                            view6 = view2;
                                        } else {
                                            i12++;
                                        }
                                    }
                                }
                                for (iMin = Math.min(iM13638b, i11) - 1; iMin >= 0; iMin--) {
                                    abstractC9399DM13450J = m13450J(iMin);
                                    if (abstractC9399DM13450J == null) {
                                        break;
                                        break;
                                    }
                                    view = abstractC9399DM13450J.f33718a;
                                    if (view.hasFocusable()) {
                                        view6 = view;
                                        break;
                                    }
                                }
                            }
                        }
                    } else if (this.f33681f.m13710e() > 0) {
                        int i38 = c9425z.f33819l;
                        if (i38 != -1) {
                        }
                        iM13638b = c9425z.m13638b();
                        i12 = i11;
                        while (true) {
                            if (i12 < iM13638b) {
                                abstractC9399DM13450J2 = m13450J(i12);
                                if (abstractC9399DM13450J2 != null) {
                                    view2 = abstractC9399DM13450J2.f33718a;
                                    if (view2.hasFocusable()) {
                                        view6 = view2;
                                    } else {
                                        i12++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                abstractC9399DM13450J = m13450J(iMin);
                                if (abstractC9399DM13450J == null) {
                                    break;
                                    break;
                                }
                                view = abstractC9399DM13450J.f33718a;
                                if (view.hasFocusable()) {
                                    view6 = view;
                                    break;
                                }
                            }
                        }
                    }
                } else if (this.f33681f.m13710e() > 0) {
                    int i39 = c9425z.f33819l;
                    if (i39 != -1) {
                    }
                    iM13638b = c9425z.m13638b();
                    i12 = i11;
                    while (true) {
                        if (i12 < iM13638b) {
                            abstractC9399DM13450J2 = m13450J(i12);
                            if (abstractC9399DM13450J2 != null) {
                                view2 = abstractC9399DM13450J2.f33718a;
                                if (view2.hasFocusable()) {
                                    view6 = view2;
                                } else {
                                    i12++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            abstractC9399DM13450J = m13450J(iMin);
                            if (abstractC9399DM13450J == null) {
                                break;
                                break;
                            }
                            view = abstractC9399DM13450J.f33718a;
                            if (view.hasFocusable()) {
                                view6 = view;
                                break;
                            }
                        }
                    }
                }
                if (view6 != null) {
                    i13 = c9425z.f33821n;
                    if (i13 != -1) {
                        view6 = viewFindViewById;
                    }
                    view6.requestFocus();
                }
            } else if (this.f33681f.f33912c.contains(getFocusedChild())) {
                j10 = c9425z.f33820m;
                if (j10 == -1 && (z10 = this.f33707y.f33742b) && z10) {
                    int iM13713h = this.f33681f.m13713h();
                    abstractC9399D = null;
                    for (int i40 = 0; i40 < iM13713h; i40++) {
                        AbstractC9399D abstractC9399DM13435O3 = m13435O(this.f33681f.m13712g(i40));
                        if (abstractC9399DM13435O3 != null && !abstractC9399DM13435O3.m13521j() && abstractC9399DM13435O3.f33722e == j10) {
                            if (!this.f33681f.f33912c.contains(abstractC9399DM13435O3.f33718a)) {
                                abstractC9399D = abstractC9399DM13435O3;
                                break;
                            }
                            abstractC9399D = abstractC9399DM13435O3;
                        }
                    }
                } else {
                    abstractC9399D = null;
                }
                if (abstractC9399D != null) {
                    arrayList = this.f33681f.f33912c;
                    view3 = abstractC9399D.f33718a;
                    if (!arrayList.contains(view3) && view3.hasFocusable()) {
                        view6 = view3;
                    } else if (this.f33681f.m13710e() > 0) {
                        int i310 = c9425z.f33819l;
                        i11 = i310 != -1 ? i310 : 0;
                        iM13638b = c9425z.m13638b();
                        i12 = i11;
                        while (true) {
                            if (i12 < iM13638b) {
                                abstractC9399DM13450J2 = m13450J(i12);
                                if (abstractC9399DM13450J2 != null) {
                                    view2 = abstractC9399DM13450J2.f33718a;
                                    if (view2.hasFocusable()) {
                                        view6 = view2;
                                    } else {
                                        i12++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                abstractC9399DM13450J = m13450J(iMin);
                                if (abstractC9399DM13450J == null) {
                                    break;
                                }
                                view = abstractC9399DM13450J.f33718a;
                                if (view.hasFocusable()) {
                                    view6 = view;
                                    break;
                                }
                            }
                        }
                    }
                } else if (this.f33681f.m13710e() > 0) {
                    int i311 = c9425z.f33819l;
                    if (i311 != -1) {
                    }
                    iM13638b = c9425z.m13638b();
                    i12 = i11;
                    while (true) {
                        if (i12 < iM13638b) {
                            abstractC9399DM13450J2 = m13450J(i12);
                            if (abstractC9399DM13450J2 != null) {
                                view2 = abstractC9399DM13450J2.f33718a;
                                if (view2.hasFocusable()) {
                                    view6 = view2;
                                } else {
                                    i12++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            abstractC9399DM13450J = m13450J(iMin);
                            if (abstractC9399DM13450J == null) {
                                break;
                                break;
                            }
                            view = abstractC9399DM13450J.f33718a;
                            if (view.hasFocusable()) {
                                view6 = view;
                                break;
                            }
                        }
                    }
                }
                if (view6 != null) {
                    i13 = c9425z.f33821n;
                    if (i13 != -1 && (viewFindViewById = view6.findViewById(i13)) != null && viewFindViewById.isFocusable()) {
                        view6 = viewFindViewById;
                    }
                    view6.requestFocus();
                }
            }
        }
        c9425z.f33820m = -1L;
        c9425z.f33819l = -1;
        c9425z.f33821n = -1;
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m13495s0(EdgeEffect edgeEffect, int i10, int i11) {
        if (i10 > 0) {
            return true;
        }
        float fM446a = C0222b.m446a(edgeEffect) * i11;
        float fAbs = Math.abs(-i10) * 0.35f;
        float f10 = this.f33668a * 0.015f;
        double dLog = Math.log(fAbs / f10);
        double d10 = f33627e1;
        return ((float) (Math.exp((d10 / (d10 - 1.0d)) * dLog) * ((double) f10))) < fM446a;
    }

    @Override // android.view.View
    public final void scrollBy(int i10, int i11) {
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n == null || this.f33678d0) {
            return;
        }
        boolean zMo13412r = abstractC9413n.mo13412r();
        boolean zMo13414s = this.f33641H.mo13414s();
        if (zMo13412r || zMo13414s) {
            if (!zMo13412r) {
                i10 = 0;
            }
            if (!zMo13414s) {
                i11 = 0;
            }
            m13487o0(i10, i11, null, 0);
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!m13458T()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.f33682f0 |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(C9382D c9382d) {
        this.f33655R0 = c9382d;
        C24861E.m30926k(this, c9382d);
    }

    public void setAdapter(AbstractC9405f abstractC9405f) {
        setLayoutFrozen(false);
        m13493r0(abstractC9405f, false, true);
        m13469e0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC9408i interfaceC9408i) {
        if (interfaceC9408i == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(interfaceC9408i != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z10) {
        if (z10 != this.f33685h) {
            this.f33699r0 = null;
            this.f33697p0 = null;
            this.f33698q0 = null;
            this.f33696o0 = null;
        }
        this.f33685h = z10;
        super.setClipToPadding(z10);
        if (this.f33669a0) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(C9409j c9409j) {
        c9409j.getClass();
        this.f33695n0 = c9409j;
        this.f33699r0 = null;
        this.f33697p0 = null;
        this.f33698q0 = null;
        this.f33696o0 = null;
    }

    public void setHasFixedSize(boolean z10) {
        this.f33663W = z10;
    }

    public void setItemAnimator(AbstractC9410k abstractC9410k) {
        AbstractC9410k abstractC9410k2 = this.f33700s0;
        if (abstractC9410k2 != null) {
            abstractC9410k2.mo13552f();
            this.f33700s0.f33744a = null;
        }
        this.f33700s0 = abstractC9410k;
        if (abstractC9410k != null) {
            abstractC9410k.f33744a = this.f33652P0;
        }
    }

    public void setItemViewCacheSize(int i10) {
        C9420u c9420u = this.f33674c;
        c9420u.f33789e = i10;
        c9420u.m13627p();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z10) {
        suppressLayout(z10);
    }

    public void setLayoutManager(AbstractC9413n abstractC9413n) {
        RecyclerView recyclerView;
        if (abstractC9413n == this.f33641H) {
            return;
        }
        m13507y0();
        AbstractC9413n abstractC9413n2 = this.f33641H;
        C9420u c9420u = this.f33674c;
        if (abstractC9413n2 != null) {
            AbstractC9410k abstractC9410k = this.f33700s0;
            if (abstractC9410k != null) {
                abstractC9410k.mo13552f();
            }
            this.f33641H.m13571A0(c9420u);
            this.f33641H.m13572B0(c9420u);
            c9420u.m13613b();
            if (this.f33661V) {
                AbstractC9413n abstractC9413n3 = this.f33641H;
                abstractC9413n3.f33761g = false;
                abstractC9413n3.mo13402h0(this, c9420u);
            }
            this.f33641H.m13584N0(null);
            this.f33641H = null;
        } else {
            c9420u.m13613b();
        }
        C9437f c9437f = this.f33681f;
        c9437f.f33911b.m13724g();
        ArrayList arrayList = c9437f.f33912c;
        int size = arrayList.size() - 1;
        while (true) {
            recyclerView = c9437f.f33910a.f33546a;
            if (size < 0) {
                break;
            }
            AbstractC9399D abstractC9399DM13435O = m13435O((View) arrayList.get(size));
            if (abstractC9399DM13435O != null) {
                int i10 = abstractC9399DM13435O.f33733p;
                if (recyclerView.m13458T()) {
                    abstractC9399DM13435O.f33734q = i10;
                    recyclerView.f33665X0.add(abstractC9399DM13435O);
                } else {
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    abstractC9399DM13435O.f33718a.setImportantForAccessibility(i10);
                }
                abstractC9399DM13435O.f33733p = 0;
            }
            arrayList.remove(size);
            size--;
        }
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = recyclerView.getChildAt(i11);
            recyclerView.m13492r(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.f33641H = abstractC9413n;
        if (abstractC9413n != null) {
            if (abstractC9413n.f33756b != null) {
                StringBuilder sb2 = new StringBuilder("LayoutManager ");
                sb2.append(abstractC9413n);
                sb2.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(C1787a.m3017c(abstractC9413n.f33756b, sb2));
            }
            abstractC9413n.m13584N0(this);
            if (this.f33661V) {
                AbstractC9413n abstractC9413n4 = this.f33641H;
                abstractC9413n4.f33761g = true;
                abstractC9413n4.mo13595g0(this);
            }
        }
        c9420u.m13627p();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        getScrollingChildHelper().m31044g(z10);
    }

    public void setOnFlingListener(AbstractC9416q abstractC9416q) {
        this.f33635B0 = abstractC9416q;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC9418s abstractC9418s) {
        this.f33647L0 = abstractC9418s;
    }

    public void setPreserveFocusAfterLayout(boolean z10) {
        this.f33640G0 = z10;
    }

    public void setRecycledViewPool(C9419t c9419t) {
        C9420u c9420u = this.f33674c;
        RecyclerView recyclerView = RecyclerView.this;
        c9420u.m13618g(recyclerView.f33707y, false);
        C9419t c9419t2 = c9420u.f33791g;
        if (c9419t2 != null) {
            c9419t2.f33779b--;
        }
        c9420u.f33791g = c9419t;
        if (c9419t != null && recyclerView.getAdapter() != null) {
            c9420u.f33791g.f33779b++;
        }
        c9420u.m13617f();
    }

    @Deprecated
    public void setRecyclerListener(InterfaceC9421v interfaceC9421v) {
        this.f33646L = interfaceC9421v;
    }

    public void setScrollState(int i10) {
        AbstractC9424y abstractC9424y;
        if (i10 == this.f33701t0) {
            return;
        }
        this.f33701t0 = i10;
        if (i10 != 2) {
            RunnableC9398C runnableC9398C = this.f33642H0;
            RecyclerView.this.removeCallbacks(runnableC9398C);
            runnableC9398C.f33712c.abortAnimation();
            AbstractC9413n abstractC9413n = this.f33641H;
            if (abstractC9413n != null && (abstractC9424y = abstractC9413n.f33759e) != null) {
                abstractC9424y.m13634f();
            }
        }
        AbstractC9413n abstractC9413n2 = this.f33641H;
        if (abstractC9413n2 != null) {
            abstractC9413n2.mo13602x0(i10);
        }
        AbstractC9418s abstractC9418s = this.f33647L0;
        if (abstractC9418s != null) {
            abstractC9418s.mo13322a(this, i10);
        }
        ArrayList arrayList = this.f33649M0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((AbstractC9418s) this.f33649M0.get(size)).mo13322a(this, i10);
            }
        }
    }

    public void setScrollingTouchSlop(int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i10 != 1) {
            this.f33634A0 = viewConfiguration.getScaledTouchSlop();
        } else {
            this.f33634A0 = viewConfiguration.getScaledPagingTouchSlop();
        }
    }

    public void setViewCacheExtension(AbstractC9397B abstractC9397B) {
        this.f33674c.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i10) {
        return getScrollingChildHelper().m31045h(i10, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().m31046i(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z10) {
        if (z10 != this.f33678d0) {
            m13480k("Do not suppressLayout in layout or scroll");
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f33678d0 = true;
                this.f33680e0 = true;
                m13507y0();
                return;
            }
            this.f33678d0 = false;
            if (this.f33675c0 && this.f33641H != null && this.f33707y != null) {
                requestLayout();
            }
            this.f33675c0 = false;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m13496t() {
        C9391J.a aVar;
        View viewM13447F;
        C9425z c9425z = this.f33645K0;
        c9425z.m13637a(1);
        m13445D(c9425z);
        c9425z.f33816i = false;
        m13501v0();
        C9391J c9391j = this.f33683g;
        c9391j.f33580a.clear();
        C1226u<AbstractC9399D> c1226u = c9391j.f33581b;
        c1226u.m2124a();
        m13464Z();
        m13468d0();
        AbstractC9399D abstractC9399DM13453N = null;
        View focusedChild = (this.f33640G0 && hasFocus() && this.f33707y != null) ? getFocusedChild() : null;
        if (focusedChild != null && (viewM13447F = m13447F(focusedChild)) != null) {
            abstractC9399DM13453N = m13453N(viewM13447F);
        }
        if (abstractC9399DM13453N == null) {
            c9425z.f33820m = -1L;
            c9425z.f33819l = -1;
            c9425z.f33821n = -1;
        } else {
            c9425z.f33820m = this.f33707y.f33742b ? abstractC9399DM13453N.f33722e : -1L;
            c9425z.f33819l = this.f33689j0 ? -1 : abstractC9399DM13453N.m13521j() ? abstractC9399DM13453N.f33721d : abstractC9399DM13453N.m13513b();
            View focusedChild2 = abstractC9399DM13453N.f33718a;
            int id2 = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id2 = focusedChild2.getId();
                }
            }
            c9425z.f33821n = id2;
        }
        c9425z.f33815h = c9425z.f33817j && this.f33651O0;
        this.f33651O0 = false;
        this.f33650N0 = false;
        c9425z.f33814g = c9425z.f33818k;
        c9425z.f33812e = this.f33707y.mo8627d();
        m13449H(this.f33656S0);
        boolean z10 = c9425z.f33817j;
        C1202b0<AbstractC9399D, C9391J.a> c1202b0 = c9391j.f33580a;
        if (z10) {
            int iM13710e = this.f33681f.m13710e();
            for (int i10 = 0; i10 < iM13710e; i10++) {
                AbstractC9399D abstractC9399DM13435O = m13435O(this.f33681f.m13709d(i10));
                if (!abstractC9399DM13435O.m13528q() && (!abstractC9399DM13435O.m13519h() || this.f33707y.f33742b)) {
                    AbstractC9410k abstractC9410k = this.f33700s0;
                    AbstractC9410k.m13547a(abstractC9399DM13435O);
                    abstractC9399DM13435O.m13516e();
                    abstractC9410k.getClass();
                    AbstractC9410k.b bVar = new AbstractC9410k.b();
                    bVar.m13558a(abstractC9399DM13435O);
                    C9391J.a aVarM13381a = c1202b0.get(abstractC9399DM13435O);
                    if (aVarM13381a == null) {
                        aVarM13381a = C9391J.a.m13381a();
                        c1202b0.put(abstractC9399DM13435O, aVarM13381a);
                    }
                    aVarM13381a.f33584b = bVar;
                    aVarM13381a.f33583a |= 4;
                    if (c9425z.f33815h && abstractC9399DM13435O.m13524m() && !abstractC9399DM13435O.m13521j() && !abstractC9399DM13435O.m13528q() && !abstractC9399DM13435O.m13519h()) {
                        c1226u.m2129i(m13452L(abstractC9399DM13435O), abstractC9399DM13435O);
                    }
                }
            }
        }
        if (c9425z.f33818k) {
            int iM13713h = this.f33681f.m13713h();
            for (int i11 = 0; i11 < iM13713h; i11++) {
                AbstractC9399D abstractC9399DM13435O2 = m13435O(this.f33681f.m13712g(i11));
                if (!abstractC9399DM13435O2.m13528q() && abstractC9399DM13435O2.f33721d == -1) {
                    abstractC9399DM13435O2.f33721d = abstractC9399DM13435O2.f33720c;
                }
            }
            boolean z11 = c9425z.f33813f;
            c9425z.f33813f = false;
            this.f33641H.mo13357t0(this.f33674c, c9425z);
            c9425z.f33813f = z11;
            for (int i12 = 0; i12 < this.f33681f.m13710e(); i12++) {
                AbstractC9399D abstractC9399DM13435O3 = m13435O(this.f33681f.m13709d(i12));
                if (!abstractC9399DM13435O3.m13528q() && ((aVar = c1202b0.get(abstractC9399DM13435O3)) == null || (aVar.f33583a & 4) == 0)) {
                    AbstractC9410k.m13547a(abstractC9399DM13435O3);
                    boolean z12 = (abstractC9399DM13435O3.f33727j & C16311C.ROLE_FLAG_EASY_TO_READ) != 0;
                    AbstractC9410k abstractC9410k2 = this.f33700s0;
                    abstractC9399DM13435O3.m13516e();
                    abstractC9410k2.getClass();
                    AbstractC9410k.b bVar2 = new AbstractC9410k.b();
                    bVar2.m13558a(abstractC9399DM13435O3);
                    if (z12) {
                        m13471f0(abstractC9399DM13435O3, bVar2);
                    } else {
                        C9391J.a aVarM13381a2 = c1202b0.get(abstractC9399DM13435O3);
                        if (aVarM13381a2 == null) {
                            aVarM13381a2 = C9391J.a.m13381a();
                            c1202b0.put(abstractC9399DM13435O3, aVarM13381a2);
                        }
                        aVarM13381a2.f33583a |= 2;
                        aVarM13381a2.f33584b = bVar2;
                    }
                }
            }
            m13483m();
        } else {
            m13483m();
        }
        m13465a0(true);
        m13503w0(false);
        c9425z.f33811d = 2;
    }

    /* JADX INFO: renamed from: t0 */
    public final void m13497t0(int i10, int i11, boolean z10) {
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n == null || this.f33678d0) {
            return;
        }
        if (!abstractC9413n.mo13412r()) {
            i10 = 0;
        }
        if (!this.f33641H.mo13414s()) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        if (z10) {
            int i12 = i10 != 0 ? 1 : 0;
            if (i11 != 0) {
                i12 |= 2;
            }
            getScrollingChildHelper().m31045h(i12, 1);
        }
        this.f33642H0.m13511c(i10, i11, Integer.MIN_VALUE, null);
    }

    /* JADX INFO: renamed from: u */
    public final void m13498u() {
        m13501v0();
        m13464Z();
        C9425z c9425z = this.f33645K0;
        c9425z.m13637a(6);
        this.f33679e.m13694c();
        c9425z.f33812e = this.f33707y.mo8627d();
        c9425z.f33810c = 0;
        if (this.f33677d != null) {
            AbstractC9405f abstractC9405f = this.f33707y;
            abstractC9405f.getClass();
            int i10 = C9404e.f33740a[abstractC9405f.f33743c.ordinal()];
            if (i10 != 1 && (i10 != 2 || abstractC9405f.mo8627d() > 0)) {
                Parcelable parcelable = this.f33677d.f33794c;
                if (parcelable != null) {
                    this.f33641H.mo13419v0(parcelable);
                }
                this.f33677d = null;
            }
        }
        c9425z.f33814g = false;
        this.f33641H.mo13357t0(this.f33674c, c9425z);
        c9425z.f33813f = false;
        c9425z.f33817j = c9425z.f33817j && this.f33700s0 != null;
        c9425z.f33811d = 4;
        m13465a0(true);
        m13503w0(false);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m13499u0(int i10) {
        AbstractC9413n abstractC9413n;
        if (this.f33678d0 || (abstractC9413n = this.f33641H) == null) {
            return;
        }
        abstractC9413n.mo13386R0(this, i10);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m13500v(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m31040c(i10, i11, i12, iArr, iArr2);
    }

    /* JADX INFO: renamed from: v0 */
    public final void m13501v0() {
        int i10 = this.f33672b0 + 1;
        this.f33672b0 = i10;
        if (i10 != 1 || this.f33678d0) {
            return;
        }
        this.f33675c0 = false;
    }

    /* JADX INFO: renamed from: w */
    public final void m13502w(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        getScrollingChildHelper().m31041d(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    /* JADX INFO: renamed from: w0 */
    public final void m13503w0(boolean z10) {
        if (this.f33672b0 < 1) {
            this.f33672b0 = 1;
        }
        if (!z10 && !this.f33678d0) {
            this.f33675c0 = false;
        }
        if (this.f33672b0 == 1) {
            if (z10 && this.f33675c0 && !this.f33678d0 && this.f33641H != null && this.f33707y != null) {
                m13494s();
            }
            if (!this.f33678d0) {
                this.f33675c0 = false;
            }
        }
        this.f33672b0--;
    }

    /* JADX INFO: renamed from: x */
    public final void m13504x(int i10, int i11) {
        this.f33694m0++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i10, scrollY - i11);
        AbstractC9418s abstractC9418s = this.f33647L0;
        if (abstractC9418s != null) {
            abstractC9418s.mo13323c(this, i10, i11);
        }
        ArrayList arrayList = this.f33649M0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((AbstractC9418s) this.f33649M0.get(size)).mo13323c(this, i10, i11);
            }
        }
        this.f33694m0--;
    }

    /* JADX INFO: renamed from: x0 */
    public final void m13505x0(int i10) {
        getScrollingChildHelper().m31046i(i10);
    }

    /* JADX INFO: renamed from: y */
    public final void m13506y() {
        if (this.f33699r0 != null) {
            return;
        }
        ((C9396A) this.f33695n0).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f33699r0 = edgeEffect;
        if (this.f33685h) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final void m13507y0() {
        AbstractC9424y abstractC9424y;
        setScrollState(0);
        RunnableC9398C runnableC9398C = this.f33642H0;
        RecyclerView.this.removeCallbacks(runnableC9398C);
        runnableC9398C.f33712c.abortAnimation();
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n == null || (abstractC9424y = abstractC9413n.f33759e) == null) {
            return;
        }
        abstractC9424y.m13634f();
    }

    /* JADX INFO: renamed from: z */
    public final void m13508z() {
        if (this.f33696o0 != null) {
            return;
        }
        ((C9396A) this.f33695n0).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f33696o0 = edgeEffect;
        if (this.f33685h) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.recyclerViewStyle);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i10) {
        int i11;
        ClassLoader classLoader;
        Constructor constructor;
        Object[] objArr;
        super(context, attributeSet, i10);
        this.f33671b = new C9422w();
        this.f33674c = new C9420u();
        this.f33683g = new C9391J();
        this.f33688j = new RunnableC9400a();
        this.f33690k = new Rect();
        this.f33692l = new Rect();
        this.f33705x = new RectF();
        this.f33648M = new ArrayList();
        this.f33653Q = new ArrayList<>();
        this.f33657T = new ArrayList<>();
        this.f33672b0 = 0;
        this.f33689j0 = false;
        this.f33691k0 = false;
        this.f33693l0 = 0;
        this.f33694m0 = 0;
        this.f33695n0 = f33633k1;
        C9438g c9438g = new C9438g();
        c9438g.f33916h = new ArrayList<>();
        c9438g.f33917i = new ArrayList<>();
        c9438g.f33918j = new ArrayList<>();
        c9438g.f33919k = new ArrayList<>();
        c9438g.f33920l = new ArrayList<>();
        c9438g.f33921m = new ArrayList<>();
        c9438g.f33922n = new ArrayList<>();
        c9438g.f33923o = new ArrayList<>();
        c9438g.f33924p = new ArrayList<>();
        c9438g.f33925q = new ArrayList<>();
        c9438g.f33926r = new ArrayList<>();
        this.f33700s0 = c9438g;
        this.f33701t0 = 0;
        this.f33702u0 = -1;
        this.f33638E0 = Float.MIN_VALUE;
        this.f33639F0 = Float.MIN_VALUE;
        this.f33640G0 = true;
        this.f33642H0 = new RunnableC9398C();
        this.f33644J0 = f33630h1 ? new RunnableC9446o.b() : null;
        C9425z c9425z = new C9425z();
        c9425z.f33808a = -1;
        c9425z.f33809b = 0;
        c9425z.f33810c = 0;
        c9425z.f33811d = 1;
        c9425z.f33812e = 0;
        c9425z.f33813f = false;
        c9425z.f33814g = false;
        c9425z.f33815h = false;
        c9425z.f33816i = false;
        c9425z.f33817j = false;
        c9425z.f33818k = false;
        this.f33645K0 = c9425z;
        this.f33650N0 = false;
        this.f33651O0 = false;
        C9411l c9411l = new C9411l();
        this.f33652P0 = c9411l;
        this.f33654Q0 = false;
        this.f33656S0 = new int[2];
        this.f33660U0 = new int[2];
        this.f33662V0 = new int[2];
        this.f33664W0 = new int[2];
        this.f33665X0 = new ArrayList();
        this.f33666Y0 = new RunnableC9401b();
        this.f33670a1 = 0;
        this.f33673b1 = 0;
        this.f33676c1 = new C9403d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f33634A0 = viewConfiguration.getScaledTouchSlop();
        this.f33638E0 = viewConfiguration.getScaledHorizontalScrollFactor();
        this.f33639F0 = viewConfiguration.getScaledVerticalScrollFactor();
        this.f33636C0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f33637D0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f33668a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.f33700s0.f33744a = c9411l;
        this.f33679e = new C9432a(new C9381C(this));
        this.f33681f = new C9437f(new C9380B(this));
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        if (C24861E.g.m30951a(this) == 0) {
            C24861E.g.m30952b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f33686h0 = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new C9382D(this));
        int[] iArr = C10134a.f37131a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        C24861E.i.m30959b(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f33685h = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
                Resources resources = getContext().getResources();
                i11 = 4;
                new C9445n(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.apple.android.music.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.apple.android.music.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.apple.android.music.R.dimen.fastscroll_margin));
            } else {
                throw new IllegalArgumentException(C1787a.m3017c(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
            }
        } else {
            i11 = 4;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                }
                String str = strTrim;
                try {
                    if (isInEditMode()) {
                        classLoader = getClass().getClassLoader();
                    } else {
                        classLoader = context.getClassLoader();
                    }
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, classLoader).asSubclass(AbstractC9413n.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(f33631i1);
                        Object[] objArr2 = new Object[i11];
                        objArr2[0] = context;
                        objArr2[1] = attributeSet;
                        objArr2[2] = Integer.valueOf(i10);
                        objArr2[3] = 0;
                        objArr = objArr2;
                    } catch (NoSuchMethodException e10) {
                        try {
                            constructor = clsAsSubclass.getConstructor(new Class[0]);
                            objArr = null;
                        } catch (NoSuchMethodException e11) {
                            e11.initCause(e10);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e11);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((AbstractC9413n) constructor.newInstance(objArr));
                } catch (ClassCastException e12) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e12);
                } catch (ClassNotFoundException e13) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e13);
                } catch (IllegalAccessException e14) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e14);
                } catch (InstantiationException e15) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e15);
                } catch (InvocationTargetException e16) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e16);
                }
            }
        }
        int[] iArr2 = f33626d1;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i10, 0);
        C24861E.i.m30959b(this, context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i10, 0);
        boolean z10 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z10);
        setTag(com.apple.android.music.R.id.is_pooling_container_tag, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$o */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9414o extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        public AbstractC9399D f33774a;

        /* JADX INFO: renamed from: b */
        public final Rect f33775b;

        /* JADX INFO: renamed from: c */
        public boolean f33776c;

        /* JADX INFO: renamed from: d */
        public boolean f33777d;

        public C9414o(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f33775b = new Rect();
            this.f33776c = true;
            this.f33777d = false;
        }

        public C9414o(int i10, int i11) {
            super(i10, i11);
            this.f33775b = new Rect();
            this.f33776c = true;
            this.f33777d = false;
        }

        public C9414o(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f33775b = new Rect();
            this.f33776c = true;
            this.f33777d = false;
        }

        public C9414o(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f33775b = new Rect();
            this.f33776c = true;
            this.f33777d = false;
        }

        public C9414o(C9414o c9414o) {
            super((ViewGroup.LayoutParams) c9414o);
            this.f33775b = new Rect();
            this.f33776c = true;
            this.f33777d = false;
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC9413n abstractC9413n = this.f33641H;
        if (abstractC9413n != null) {
            return abstractC9413n.mo13336H(layoutParams);
        }
        throw new IllegalStateException(C1787a.m3017c(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$h */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC9407h {
        /* JADX INFO: renamed from: c */
        public void mo208c(int i10, int i11, Object obj) {
            mo207b(i10, i11);
        }

        /* JADX INFO: renamed from: a */
        public void mo206a() {
        }

        /* JADX INFO: renamed from: b */
        public void mo207b(int i10, int i11) {
        }

        /* JADX INFO: renamed from: d */
        public void mo209d(int i10, int i11) {
        }

        /* JADX INFO: renamed from: e */
        public void mo210e(int i10, int i11) {
        }

        /* JADX INFO: renamed from: f */
        public void mo211f(int i10, int i11) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$n */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC9413n {

        /* JADX INFO: renamed from: H */
        public int f33753H;

        /* JADX INFO: renamed from: L */
        public int f33754L;

        /* JADX INFO: renamed from: a */
        public C9437f f33755a;

        /* JADX INFO: renamed from: b */
        public RecyclerView f33756b;

        /* JADX INFO: renamed from: c */
        public final C9390I f33757c;

        /* JADX INFO: renamed from: d */
        public final C9390I f33758d;

        /* JADX INFO: renamed from: e */
        public AbstractC9424y f33759e;

        /* JADX INFO: renamed from: f */
        public boolean f33760f;

        /* JADX INFO: renamed from: g */
        public boolean f33761g;

        /* JADX INFO: renamed from: h */
        public final boolean f33762h;

        /* JADX INFO: renamed from: j */
        public final boolean f33763j;

        /* JADX INFO: renamed from: k */
        public int f33764k;

        /* JADX INFO: renamed from: l */
        public boolean f33765l;

        /* JADX INFO: renamed from: x */
        public int f33766x;

        /* JADX INFO: renamed from: y */
        public int f33767y;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$n$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements C9390I.b {
            public a() {
            }

            @Override // androidx.recyclerview.widget.C9390I.b
            /* JADX INFO: renamed from: a */
            public final int mo13372a(View view) {
                return AbstractC9413n.m13561O(view) - ((ViewGroup.MarginLayoutParams) ((C9414o) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.C9390I.b
            /* JADX INFO: renamed from: b */
            public final int mo13373b() {
                return AbstractC9413n.this.getPaddingLeft();
            }

            @Override // androidx.recyclerview.widget.C9390I.b
            /* JADX INFO: renamed from: c */
            public final int mo13374c() {
                AbstractC9413n abstractC9413n = AbstractC9413n.this;
                return abstractC9413n.f33753H - abstractC9413n.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.C9390I.b
            /* JADX INFO: renamed from: d */
            public final View mo13375d(int i10) {
                return AbstractC9413n.this.m13578I(i10);
            }

            @Override // androidx.recyclerview.widget.C9390I.b
            /* JADX INFO: renamed from: e */
            public final int mo13376e(View view) {
                return AbstractC9413n.m13564R(view) + ((ViewGroup.MarginLayoutParams) ((C9414o) view.getLayoutParams())).rightMargin;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$n$b */
        /* JADX INFO: compiled from: MusicApp */
        public class b implements C9390I.b {
            public b() {
            }

            @Override // androidx.recyclerview.widget.C9390I.b
            /* JADX INFO: renamed from: a */
            public final int mo13372a(View view) {
                return AbstractC9413n.m13565S(view) - ((ViewGroup.MarginLayoutParams) ((C9414o) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.C9390I.b
            /* JADX INFO: renamed from: b */
            public final int mo13373b() {
                return AbstractC9413n.this.getPaddingTop();
            }

            @Override // androidx.recyclerview.widget.C9390I.b
            /* JADX INFO: renamed from: c */
            public final int mo13374c() {
                AbstractC9413n abstractC9413n = AbstractC9413n.this;
                return abstractC9413n.f33754L - abstractC9413n.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.C9390I.b
            /* JADX INFO: renamed from: d */
            public final View mo13375d(int i10) {
                return AbstractC9413n.this.m13578I(i10);
            }

            @Override // androidx.recyclerview.widget.C9390I.b
            /* JADX INFO: renamed from: e */
            public final int mo13376e(View view) {
                return AbstractC9413n.m13560M(view) + ((ViewGroup.MarginLayoutParams) ((C9414o) view.getLayoutParams())).bottomMargin;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$n$c */
        /* JADX INFO: compiled from: MusicApp */
        public static class c {

            /* JADX INFO: renamed from: a */
            public int f33770a;

            /* JADX INFO: renamed from: b */
            public int f33771b;

            /* JADX INFO: renamed from: c */
            public boolean f33772c;

            /* JADX INFO: renamed from: d */
            public boolean f33773d;
        }

        public AbstractC9413n() {
            a aVar = new a();
            b bVar = new b();
            this.f33757c = new C9390I(aVar);
            this.f33758d = new C9390I(bVar);
            this.f33760f = false;
            this.f33761g = false;
            this.f33762h = true;
            this.f33763j = true;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001a  */
        /* JADX WARN: Code duplicated, block: B:14:0x0022  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        /* JADX INFO: renamed from: K */
        public static int m13559K(boolean z10, int i10, int i11, int i12, int i13) {
            int iMax = Math.max(0, i10 - i12);
            if (z10) {
                if (i13 >= 0) {
                    i11 = 1073741824;
                } else if (i13 != -1 || (i11 != Integer.MIN_VALUE && (i11 == 0 || i11 != 1073741824))) {
                    i11 = 0;
                    i13 = 0;
                } else {
                    i13 = iMax;
                }
            } else if (i13 >= 0) {
                i11 = 1073741824;
            } else if (i13 == -1) {
                i13 = iMax;
            } else if (i13 != -2) {
                i11 = 0;
                i13 = 0;
            } else if (i11 == Integer.MIN_VALUE || i11 == 1073741824) {
                i13 = iMax;
                i11 = Integer.MIN_VALUE;
            } else {
                i13 = iMax;
                i11 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i13, i11);
        }

        /* JADX INFO: renamed from: M */
        public static int m13560M(View view) {
            return view.getBottom() + ((C9414o) view.getLayoutParams()).f33775b.bottom;
        }

        /* JADX INFO: renamed from: O */
        public static int m13561O(View view) {
            return view.getLeft() - ((C9414o) view.getLayoutParams()).f33775b.left;
        }

        /* JADX INFO: renamed from: P */
        public static int m13562P(View view) {
            Rect rect = ((C9414o) view.getLayoutParams()).f33775b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        /* JADX INFO: renamed from: Q */
        public static int m13563Q(View view) {
            Rect rect = ((C9414o) view.getLayoutParams()).f33775b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        /* JADX INFO: renamed from: R */
        public static int m13564R(View view) {
            return view.getRight() + ((C9414o) view.getLayoutParams()).f33775b.right;
        }

        /* JADX INFO: renamed from: S */
        public static int m13565S(View view) {
            return view.getTop() - ((C9414o) view.getLayoutParams()).f33775b.top;
        }

        /* JADX INFO: renamed from: V */
        public static int m13566V(View view) {
            return ((C9414o) view.getLayoutParams()).f33774a.m13515d();
        }

        /* JADX INFO: renamed from: W */
        public static c m13567W(Context context, AttributeSet attributeSet, int i10, int i11) {
            c cVar = new c();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10134a.f37131a, i10, i11);
            cVar.f33770a = typedArrayObtainStyledAttributes.getInt(0, 1);
            cVar.f33771b = typedArrayObtainStyledAttributes.getInt(10, 1);
            cVar.f33772c = typedArrayObtainStyledAttributes.getBoolean(9, false);
            cVar.f33773d = typedArrayObtainStyledAttributes.getBoolean(11, false);
            typedArrayObtainStyledAttributes.recycle();
            return cVar;
        }

        /* JADX INFO: renamed from: a0 */
        public static boolean m13568a0(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (i12 > 0 && i10 != i12) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i10;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i10;
            }
            return true;
        }

        /* JADX INFO: renamed from: b0 */
        public static void m13569b0(View view, int i10, int i11, int i12, int i13) {
            C9414o c9414o = (C9414o) view.getLayoutParams();
            Rect rect = c9414o.f33775b;
            view.layout(i10 + rect.left + ((ViewGroup.MarginLayoutParams) c9414o).leftMargin, i11 + rect.top + ((ViewGroup.MarginLayoutParams) c9414o).topMargin, (i12 - rect.right) - ((ViewGroup.MarginLayoutParams) c9414o).rightMargin, (i13 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c9414o).bottomMargin);
        }

        /* JADX INFO: renamed from: u */
        public static int m13570u(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i11, i12) : size;
            }
            return Math.min(size, Math.max(i11, i12));
        }

        /* JADX INFO: renamed from: A */
        public int mo13382A(C9425z c9425z) {
            return 0;
        }

        /* JADX INFO: renamed from: A0 */
        public final void m13571A0(C9420u c9420u) {
            for (int iM13579J = m13579J() - 1; iM13579J >= 0; iM13579J--) {
                if (!RecyclerView.m13435O(m13578I(iM13579J)).m13528q()) {
                    m13573C0(iM13579J, c9420u);
                }
            }
        }

        /* JADX INFO: renamed from: B */
        public int mo13325B(C9425z c9425z) {
            return 0;
        }

        /* JADX INFO: renamed from: B0 */
        public final void m13572B0(C9420u c9420u) {
            ArrayList<AbstractC9399D> arrayList;
            int size = c9420u.f33785a.size();
            int i10 = size - 1;
            while (true) {
                arrayList = c9420u.f33785a;
                if (i10 < 0) {
                    break;
                }
                View view = arrayList.get(i10).f33718a;
                AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(view);
                if (!abstractC9399DM13435O.m13528q()) {
                    abstractC9399DM13435O.m13527p(false);
                    if (abstractC9399DM13435O.m13523l()) {
                        this.f33756b.removeDetachedView(view, false);
                    }
                    AbstractC9410k abstractC9410k = this.f33756b.f33700s0;
                    if (abstractC9410k != null) {
                        abstractC9410k.mo13551e(abstractC9399DM13435O);
                    }
                    abstractC9399DM13435O.m13527p(true);
                    AbstractC9399D abstractC9399DM13435O2 = RecyclerView.m13435O(view);
                    abstractC9399DM13435O2.f33731n = null;
                    abstractC9399DM13435O2.f33732o = false;
                    abstractC9399DM13435O2.f33727j &= -33;
                    c9420u.m13622k(abstractC9399DM13435O2);
                }
                i10--;
            }
            arrayList.clear();
            ArrayList<AbstractC9399D> arrayList2 = c9420u.f33786b;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            if (size > 0) {
                this.f33756b.invalidate();
            }
        }

        /* JADX INFO: renamed from: C */
        public int mo13327C(C9425z c9425z) {
            return 0;
        }

        /* JADX INFO: renamed from: C0 */
        public final void m13573C0(int i10, C9420u c9420u) {
            View viewM13578I = m13578I(i10);
            if (m13578I(i10) != null) {
                this.f33755a.m13716k(i10);
            }
            c9420u.m13621j(viewM13578I);
        }

        /* JADX INFO: renamed from: D */
        public final void m13574D(C9420u c9420u) {
            for (int iM13579J = m13579J() - 1; iM13579J >= 0; iM13579J--) {
                View viewM13578I = m13578I(iM13579J);
                AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(viewM13578I);
                if (!abstractC9399DM13435O.m13528q()) {
                    if (!abstractC9399DM13435O.m13519h() || abstractC9399DM13435O.m13521j() || this.f33756b.f33707y.f33742b) {
                        m13578I(iM13579J);
                        this.f33755a.m13708c(iM13579J);
                        c9420u.m13623l(viewM13578I);
                        this.f33756b.f33683g.m13379c(abstractC9399DM13435O);
                    } else {
                        if (m13578I(iM13579J) != null) {
                            this.f33755a.m13716k(iM13579J);
                        }
                        c9420u.m13622k(abstractC9399DM13435O);
                    }
                }
            }
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: D0 */
        public final void m13575D0(View view) {
            C9437f c9437f = this.f33755a;
            C9380B c9380b = c9437f.f33910a;
            int iIndexOfChild = c9380b.f33546a.indexOfChild(view);
            if (iIndexOfChild < 0) {
                return;
            }
            if (c9437f.f33911b.m13723f(iIndexOfChild)) {
                c9437f.m13717l(view);
            }
            c9380b.m13297a(iIndexOfChild);
        }

        /* JADX INFO: renamed from: E */
        public View mo13383E(int i10) {
            int iM13579J = m13579J();
            for (int i11 = 0; i11 < iM13579J; i11++) {
                View viewM13578I = m13578I(i11);
                AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(viewM13578I);
                if (abstractC9399DM13435O != null && abstractC9399DM13435O.m13515d() == i10 && !abstractC9399DM13435O.m13528q() && (this.f33756b.f33645K0.f33814g || !abstractC9399DM13435O.m13521j())) {
                    return viewM13578I;
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
        /* JADX INFO: renamed from: E0 */
        public boolean mo13576E0(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int paddingRight = this.f33753H - getPaddingRight();
            int paddingBottom = this.f33754L - getPaddingBottom();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i10 = left - paddingLeft;
            int iMin = Math.min(0, i10);
            int i11 = top - paddingTop;
            int iMin2 = Math.min(0, i11);
            int i12 = iWidth - paddingRight;
            int iMax = Math.max(0, i12);
            int iMax2 = Math.max(0, iHeight - paddingBottom);
            if (m13589U() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i10, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i12);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i11, iMax2);
            }
            int[] iArr = {iMax, iMin2};
            int i13 = iArr[0];
            int i14 = iArr[1];
            if (z11) {
                View focusedChild = recyclerView.getFocusedChild();
                if (focusedChild != null) {
                    int paddingLeft2 = getPaddingLeft();
                    int paddingTop2 = getPaddingTop();
                    int paddingRight2 = this.f33753H - getPaddingRight();
                    int paddingBottom2 = this.f33754L - getPaddingBottom();
                    Rect rect2 = this.f33756b.f33690k;
                    mo13583N(rect2, focusedChild);
                    if (rect2.left - i13 < paddingRight2 && rect2.right - i13 > paddingLeft2 && rect2.top - i14 < paddingBottom2 && rect2.bottom - i14 > paddingTop2) {
                        if (i13 == 0) {
                        }
                        if (z10) {
                            recyclerView.scrollBy(i13, i14);
                            return true;
                        }
                        recyclerView.m13497t0(i13, i14, false);
                        return true;
                    }
                }
            } else if (i13 == 0 || i14 != 0) {
                if (z10) {
                    recyclerView.scrollBy(i13, i14);
                    return true;
                }
                recyclerView.m13497t0(i13, i14, false);
                return true;
            }
            return false;
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: F */
        public abstract C9414o mo13331F();

        /* JADX INFO: renamed from: F0 */
        public final void m13577F0() {
            RecyclerView recyclerView = this.f33756b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: G */
        public C9414o mo13333G(Context context, AttributeSet attributeSet) {
            return new C9414o(context, attributeSet);
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: G0 */
        public int mo13334G0(int i10, C9420u c9420u, C9425z c9425z) {
            return 0;
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: H */
        public C9414o mo13336H(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof C9414o) {
                return new C9414o((C9414o) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C9414o((ViewGroup.MarginLayoutParams) layoutParams) : new C9414o(layoutParams);
        }

        /* JADX INFO: renamed from: I */
        public final View m13578I(int i10) {
            C9437f c9437f = this.f33755a;
            if (c9437f != null) {
                return c9437f.m13709d(i10);
            }
            return null;
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: I0 */
        public int mo13338I0(int i10, C9420u c9420u, C9425z c9425z) {
            return 0;
        }

        /* JADX INFO: renamed from: J */
        public final int m13579J() {
            C9437f c9437f = this.f33755a;
            if (c9437f != null) {
                return c9437f.m13710e();
            }
            return 0;
        }

        /* JADX INFO: renamed from: J0 */
        public final void m13580J0(RecyclerView recyclerView) {
            m13581K0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), C16311C.BUFFER_FLAG_ENCRYPTED));
        }

        /* JADX INFO: renamed from: K0 */
        public final void m13581K0(int i10, int i11) {
            this.f33753H = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            this.f33766x = mode;
            if (mode == 0 && !RecyclerView.f33628f1) {
                this.f33753H = 0;
            }
            this.f33754L = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f33767y = mode2;
            if (mode2 != 0 || RecyclerView.f33628f1) {
                return;
            }
            this.f33754L = 0;
        }

        /* JADX INFO: renamed from: L */
        public int mo13340L(C9420u c9420u, C9425z c9425z) {
            return -1;
        }

        /* JADX INFO: renamed from: L0 */
        public void mo13341L0(Rect rect, int i10, int i11) {
            int paddingRight = getPaddingRight() + getPaddingLeft() + rect.width();
            int paddingBottom = getPaddingBottom() + getPaddingTop() + rect.height();
            RecyclerView recyclerView = this.f33756b;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            this.f33756b.setMeasuredDimension(m13570u(i10, paddingRight, recyclerView.getMinimumWidth()), m13570u(i11, paddingBottom, this.f33756b.getMinimumHeight()));
        }

        /* JADX INFO: renamed from: M0 */
        public final void m13582M0(int i10, int i11) {
            int iM13579J = m13579J();
            if (iM13579J == 0) {
                this.f33756b.m13490q(i10, i11);
                return;
            }
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MAX_VALUE;
            int i14 = Integer.MIN_VALUE;
            int i15 = Integer.MAX_VALUE;
            for (int i16 = 0; i16 < iM13579J; i16++) {
                View viewM13578I = m13578I(i16);
                Rect rect = this.f33756b.f33690k;
                mo13583N(rect, viewM13578I);
                int i17 = rect.left;
                if (i17 < i15) {
                    i15 = i17;
                }
                int i18 = rect.right;
                if (i18 > i12) {
                    i12 = i18;
                }
                int i19 = rect.top;
                if (i19 < i13) {
                    i13 = i19;
                }
                int i20 = rect.bottom;
                if (i20 > i14) {
                    i14 = i20;
                }
            }
            this.f33756b.f33690k.set(i15, i13, i12, i14);
            mo13341L0(this.f33756b.f33690k, i10, i11);
        }

        /* JADX INFO: renamed from: N */
        public void mo13583N(Rect rect, View view) {
            int[] iArr = RecyclerView.f33626d1;
            C9414o c9414o = (C9414o) view.getLayoutParams();
            Rect rect2 = c9414o.f33775b;
            rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c9414o).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c9414o).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c9414o).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c9414o).bottomMargin);
        }

        /* JADX INFO: renamed from: N0 */
        public final void m13584N0(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f33756b = null;
                this.f33755a = null;
                this.f33753H = 0;
                this.f33754L = 0;
            } else {
                this.f33756b = recyclerView;
                this.f33755a = recyclerView.f33681f;
                this.f33753H = recyclerView.getWidth();
                this.f33754L = recyclerView.getHeight();
            }
            this.f33766x = C16311C.BUFFER_FLAG_ENCRYPTED;
            this.f33767y = C16311C.BUFFER_FLAG_ENCRYPTED;
        }

        /* JADX INFO: renamed from: O0 */
        final boolean m13585O0(View view, int i10, int i11, C9414o c9414o) {
            return (!view.isLayoutRequested() && this.f33762h && m13568a0(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) c9414o).width) && m13568a0(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) c9414o).height)) ? false : true;
        }

        /* JADX INFO: renamed from: P0 */
        public boolean mo13385P0() {
            return false;
        }

        /* JADX INFO: renamed from: Q0 */
        public final boolean m13586Q0(View view, int i10, int i11, C9414o c9414o) {
            return (this.f33762h && m13568a0(view.getMeasuredWidth(), i10, ((ViewGroup.MarginLayoutParams) c9414o).width) && m13568a0(view.getMeasuredHeight(), i11, ((ViewGroup.MarginLayoutParams) c9414o).height)) ? false : true;
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: S0 */
        public final void m13587S0(AbstractC9424y abstractC9424y) {
            AbstractC9424y abstractC9424y2 = this.f33759e;
            if (abstractC9424y2 != null && abstractC9424y != abstractC9424y2 && abstractC9424y2.f33799e) {
                abstractC9424y2.m13634f();
            }
            this.f33759e = abstractC9424y;
            RecyclerView recyclerView = this.f33756b;
            RunnableC9398C runnableC9398C = recyclerView.f33642H0;
            RecyclerView.this.removeCallbacks(runnableC9398C);
            runnableC9398C.f33712c.abortAnimation();
            abstractC9424y.f33796b = recyclerView;
            abstractC9424y.f33797c = this;
            int i10 = abstractC9424y.f33795a;
            if (i10 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f33645K0.f33808a = i10;
            abstractC9424y.f33799e = true;
            abstractC9424y.f33798d = true;
            abstractC9424y.f33800f = recyclerView.f33641H.mo13383E(i10);
            abstractC9424y.f33796b.f33642H0.m13510b();
        }

        /* JADX INFO: renamed from: T */
        public final int m13588T() {
            RecyclerView recyclerView = this.f33756b;
            AbstractC9405f adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.mo8627d();
            }
            return 0;
        }

        /* JADX INFO: renamed from: T0 */
        public boolean mo13342T0() {
            return false;
        }

        /* JADX INFO: renamed from: U */
        public final int m13589U() {
            RecyclerView recyclerView = this.f33756b;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            return recyclerView.getLayoutDirection();
        }

        /* JADX INFO: renamed from: X */
        public int mo13344X(C9420u c9420u, C9425z c9425z) {
            return -1;
        }

        /* JADX INFO: renamed from: Y */
        public final void m13590Y(Rect rect, View view) {
            Matrix matrix;
            Rect rect2 = ((C9414o) view.getLayoutParams()).f33775b;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            if (this.f33756b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f33756b.f33705x;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        /* JADX INFO: renamed from: Z */
        public boolean mo13391Z() {
            return false;
        }

        /* JADX INFO: renamed from: c0 */
        public void mo13591c0(View view) {
            C9414o c9414o = (C9414o) view.getLayoutParams();
            Rect rectM13454P = this.f33756b.m13454P(view);
            int i10 = rectM13454P.left + rectM13454P.right;
            int i11 = rectM13454P.top + rectM13454P.bottom;
            int iM13559K = m13559K(mo13412r(), this.f33753H, this.f33766x, getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c9414o).leftMargin + ((ViewGroup.MarginLayoutParams) c9414o).rightMargin + i10, ((ViewGroup.MarginLayoutParams) c9414o).width);
            int iM13559K2 = m13559K(mo13414s(), this.f33754L, this.f33767y, getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) c9414o).topMargin + ((ViewGroup.MarginLayoutParams) c9414o).bottomMargin + i11, ((ViewGroup.MarginLayoutParams) c9414o).height);
            if (m13585O0(view, iM13559K, iM13559K2, c9414o)) {
                view.measure(iM13559K, iM13559K2);
            }
        }

        /* JADX INFO: renamed from: d0 */
        public void mo13592d0(int i10) {
            RecyclerView recyclerView = this.f33756b;
            if (recyclerView != null) {
                int iM13710e = recyclerView.f33681f.m13710e();
                for (int i11 = 0; i11 < iM13710e; i11++) {
                    recyclerView.f33681f.m13709d(i11).offsetLeftAndRight(i10);
                }
            }
        }

        /* JADX INFO: renamed from: e0 */
        public void mo13593e0(int i10) {
            RecyclerView recyclerView = this.f33756b;
            if (recyclerView != null) {
                int iM13710e = recyclerView.f33681f.m13710e();
                for (int i11 = 0; i11 < iM13710e; i11++) {
                    recyclerView.f33681f.m13709d(i11).offsetTopAndBottom(i10);
                }
            }
        }

        public final int getPaddingBottom() {
            RecyclerView recyclerView = this.f33756b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public final int getPaddingEnd() {
            RecyclerView recyclerView = this.f33756b;
            if (recyclerView == null) {
                return 0;
            }
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            return recyclerView.getPaddingEnd();
        }

        public final int getPaddingLeft() {
            RecyclerView recyclerView = this.f33756b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public final int getPaddingRight() {
            RecyclerView recyclerView = this.f33756b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public final int getPaddingStart() {
            RecyclerView recyclerView = this.f33756b;
            if (recyclerView == null) {
                return 0;
            }
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            return recyclerView.getPaddingStart();
        }

        public final int getPaddingTop() {
            RecyclerView recyclerView = this.f33756b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        /* JADX INFO: renamed from: i0 */
        public View mo13345i0(View view, int i10, C9420u c9420u, C9425z c9425z) {
            return null;
        }

        /* JADX INFO: renamed from: j0 */
        public void mo13404j0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f33756b;
            C9420u c9420u = recyclerView.f33674c;
            if (accessibilityEvent == null) {
                return;
            }
            boolean z10 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f33756b.canScrollVertically(-1) && !this.f33756b.canScrollHorizontally(-1) && !this.f33756b.canScrollHorizontally(1)) {
                z10 = false;
            }
            accessibilityEvent.setScrollable(z10);
            AbstractC9405f abstractC9405f = this.f33756b.f33707y;
            if (abstractC9405f != null) {
                accessibilityEvent.setItemCount(abstractC9405f.mo8627d());
            }
        }

        /* JADX INFO: renamed from: k0 */
        public void mo13347k0(C9420u c9420u, C9425z c9425z, C25281j c25281j) {
            if (this.f33756b.canScrollVertically(-1) || this.f33756b.canScrollHorizontally(-1)) {
                c25281j.m31336a(C16311C.ROLE_FLAG_EASY_TO_READ);
                c25281j.m31345k(true);
            }
            if (this.f33756b.canScrollVertically(1) || this.f33756b.canScrollHorizontally(1)) {
                c25281j.m31336a(4096);
                c25281j.m31345k(true);
            }
            c25281j.m31343i(C25281j.d.m31355a(mo13344X(c9420u, c9425z), mo13340L(c9420u, c9425z), 0));
        }

        /* JADX INFO: renamed from: l0 */
        public final void m13596l0(View view, C25281j c25281j) {
            AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(view);
            if (abstractC9399DM13435O == null || abstractC9399DM13435O.m13521j() || this.f33755a.f33912c.contains(abstractC9399DM13435O.f33718a)) {
                return;
            }
            RecyclerView recyclerView = this.f33756b;
            mo13348m0(recyclerView.f33674c, recyclerView.f33645K0, view, c25281j);
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: m */
        public final void m13597m(View view) {
            m13598n(view, -1, false);
        }

        /* JADX INFO: renamed from: n */
        public final void m13598n(View view, int i10, boolean z10) {
            AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(view);
            if (z10 || abstractC9399DM13435O.m13521j()) {
                C1202b0<AbstractC9399D, C9391J.a> c1202b0 = this.f33756b.f33683g.f33580a;
                C9391J.a aVarM13381a = c1202b0.get(abstractC9399DM13435O);
                if (aVarM13381a == null) {
                    aVarM13381a = C9391J.a.m13381a();
                    c1202b0.put(abstractC9399DM13435O, aVarM13381a);
                }
                aVarM13381a.f33583a |= 1;
            } else {
                this.f33756b.f33683g.m13379c(abstractC9399DM13435O);
            }
            C9414o c9414o = (C9414o) view.getLayoutParams();
            if (abstractC9399DM13435O.m13529r() || abstractC9399DM13435O.m13522k()) {
                if (abstractC9399DM13435O.m13522k()) {
                    abstractC9399DM13435O.f33731n.m13626o(abstractC9399DM13435O);
                } else {
                    abstractC9399DM13435O.f33727j &= -33;
                }
                this.f33755a.m13707b(view, i10, view.getLayoutParams(), false);
            } else {
                if (view.getParent() == this.f33756b) {
                    int iM13715j = this.f33755a.m13715j(view);
                    if (i10 == -1) {
                        i10 = this.f33755a.m13710e();
                    }
                    if (iM13715j == -1) {
                        StringBuilder sb2 = new StringBuilder("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                        sb2.append(this.f33756b.indexOfChild(view));
                        throw new IllegalStateException(C1787a.m3017c(this.f33756b, sb2));
                    }
                    if (iM13715j != i10) {
                        AbstractC9413n abstractC9413n = this.f33756b.f33641H;
                        View viewM13578I = abstractC9413n.m13578I(iM13715j);
                        if (viewM13578I == null) {
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iM13715j + abstractC9413n.f33756b.toString());
                        }
                        abstractC9413n.m13578I(iM13715j);
                        abstractC9413n.f33755a.m13708c(iM13715j);
                        abstractC9413n.m13599p(viewM13578I, i10);
                    }
                } else {
                    this.f33755a.m13706a(view, i10, false);
                    c9414o.f33776c = true;
                    AbstractC9424y abstractC9424y = this.f33759e;
                    if (abstractC9424y != null && abstractC9424y.f33799e) {
                        abstractC9424y.f33796b.getClass();
                        AbstractC9399D abstractC9399DM13435O2 = RecyclerView.m13435O(view);
                        if ((abstractC9399DM13435O2 != null ? abstractC9399DM13435O2.m13515d() : -1) == abstractC9424y.f33795a) {
                            abstractC9424y.f33800f = view;
                        }
                    }
                }
            }
            if (c9414o.f33777d) {
                abstractC9399DM13435O.f33718a.invalidate();
                c9414o.f33777d = false;
            }
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: o */
        public void mo13410o(String str) {
            RecyclerView recyclerView = this.f33756b;
            if (recyclerView != null) {
                recyclerView.m13480k(str);
            }
        }

        /* JADX INFO: renamed from: p */
        public final void m13599p(View view, int i10) {
            C9414o c9414o = (C9414o) view.getLayoutParams();
            AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(view);
            if (abstractC9399DM13435O.m13521j()) {
                C1202b0<AbstractC9399D, C9391J.a> c1202b0 = this.f33756b.f33683g.f33580a;
                C9391J.a aVarM13381a = c1202b0.get(abstractC9399DM13435O);
                if (aVarM13381a == null) {
                    aVarM13381a = C9391J.a.m13381a();
                    c1202b0.put(abstractC9399DM13435O, aVarM13381a);
                }
                aVarM13381a.f33583a |= 1;
            } else {
                this.f33756b.f33683g.m13379c(abstractC9399DM13435O);
            }
            this.f33755a.m13707b(view, i10, c9414o, abstractC9399DM13435O.m13521j());
        }

        /* JADX INFO: renamed from: q */
        public final void m13600q(Rect rect, View view) {
            RecyclerView recyclerView = this.f33756b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.m13454P(view));
            }
        }

        /* JADX INFO: renamed from: r */
        public boolean mo13412r() {
            return false;
        }

        /* JADX INFO: renamed from: s */
        public boolean mo13414s() {
            return false;
        }

        /* JADX INFO: renamed from: s0 */
        public void mo13355s0(RecyclerView recyclerView, int i10, int i11) {
            mo13601r0(i10);
        }

        /* JADX INFO: renamed from: t */
        public boolean mo13356t(C9414o c9414o) {
            return c9414o != null;
        }

        /* JADX INFO: renamed from: w0 */
        public Parcelable mo13422w0() {
            return null;
        }

        /* JADX INFO: renamed from: x */
        public int mo13423x(C9425z c9425z) {
            return 0;
        }

        /* JADX INFO: renamed from: y */
        public int mo13360y(C9425z c9425z) {
            return 0;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0062 A[PHI: r3
          0x0062: PHI (r3v8 int) = (r3v5 int), (r3v11 int) binds: [B:28:0x007e, B:20:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX INFO: renamed from: y0 */
        public boolean mo13603y0(C9420u c9420u, C9425z c9425z, int i10, Bundle bundle) {
            int paddingTop;
            int paddingLeft;
            if (this.f33756b != null) {
                int iHeight = this.f33754L;
                int iWidth = this.f33753H;
                Rect rect = new Rect();
                if (this.f33756b.getMatrix().isIdentity() && this.f33756b.getGlobalVisibleRect(rect)) {
                    iHeight = rect.height();
                    iWidth = rect.width();
                }
                if (i10 == 4096) {
                    paddingTop = this.f33756b.canScrollVertically(1) ? (iHeight - getPaddingTop()) - getPaddingBottom() : 0;
                    if (this.f33756b.canScrollHorizontally(1)) {
                        paddingLeft = (iWidth - getPaddingLeft()) - getPaddingRight();
                    } else {
                        paddingLeft = 0;
                    }
                } else if (i10 != 8192) {
                    paddingTop = 0;
                    paddingLeft = 0;
                } else {
                    paddingTop = this.f33756b.canScrollVertically(-1) ? -((iHeight - getPaddingTop()) - getPaddingBottom()) : 0;
                    if (this.f33756b.canScrollHorizontally(-1)) {
                        paddingLeft = -((iWidth - getPaddingLeft()) - getPaddingRight());
                    } else {
                        paddingLeft = 0;
                    }
                }
                if (paddingTop != 0 || paddingLeft != 0) {
                    this.f33756b.m13497t0(paddingLeft, paddingTop, true);
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: z */
        public int mo13361z(C9425z c9425z) {
            return 0;
        }

        /* JADX INFO: renamed from: z0 */
        public final void m13604z0() {
            for (int iM13579J = m13579J() - 1; iM13579J >= 0; iM13579J--) {
                this.f33755a.m13716k(iM13579J);
            }
        }

        /* JADX INFO: renamed from: o0 */
        public void mo13350o0() {
        }

        /* JADX INFO: renamed from: H0 */
        public void mo13384H0(int i10) {
        }

        /* JADX INFO: renamed from: f0 */
        public void mo13594f0(AbstractC9405f abstractC9405f) {
        }

        /* JADX INFO: renamed from: g0 */
        public void mo13595g0(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: r0 */
        public void mo13601r0(int i10) {
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: u0 */
        public void mo13358u0(C9425z c9425z) {
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: v0 */
        public void mo13419v0(Parcelable parcelable) {
        }

        /* JADX INFO: renamed from: x0 */
        public void mo13602x0(int i10) {
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: R0 */
        public void mo13386R0(RecyclerView recyclerView, int i10) {
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: h0 */
        public void mo13402h0(RecyclerView recyclerView, C9420u c9420u) {
        }

        /* JADX INFO: renamed from: n0 */
        public void mo13349n0(int i10, int i11) {
        }

        /* JADX INFO: renamed from: p0 */
        public void mo13352p0(int i10, int i11) {
        }

        /* JADX INFO: renamed from: q0 */
        public void mo13354q0(int i10, int i11) {
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: t0 */
        public void mo13357t0(C9420u c9420u, C9425z c9425z) {
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: w */
        public void mo13421w(int i10, RunnableC9446o.b bVar) {
        }

        /* JADX INFO: renamed from: m0 */
        public void mo13348m0(C9420u c9420u, C9425z c9425z, View view, C25281j c25281j) {
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: v */
        public void mo13418v(int i10, int i11, C9425z c9425z, RunnableC9446o.b bVar) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$f */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC9405f<VH extends AbstractC9399D> {

        /* JADX INFO: renamed from: a */
        public final C9406g f33741a = new C9406g();

        /* JADX INFO: renamed from: b */
        public boolean f33742b = false;

        /* JADX INFO: renamed from: c */
        public final a f33743c = a.ALLOW;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
            private static final /* synthetic */ a[] $VALUES;
            public static final a ALLOW;
            public static final a PREVENT;
            public static final a PREVENT_WHEN_EMPTY;

            static {
                a aVar = new a("ALLOW", 0);
                ALLOW = aVar;
                a aVar2 = new a("PREVENT_WHEN_EMPTY", 1);
                PREVENT_WHEN_EMPTY = aVar2;
                a aVar3 = new a("PREVENT", 2);
                PREVENT = aVar3;
                $VALUES = new a[]{aVar, aVar2, aVar3};
            }

            public a() {
                throw null;
            }

            public static a valueOf(String str) {
                return (a) Enum.valueOf(a.class, str);
            }

            public static a[] values() {
                return (a[]) $VALUES.clone();
            }
        }

        /* JADX INFO: renamed from: c */
        public final VH m13532c(ViewGroup viewGroup, int i10) {
            try {
                Trace.beginSection("RV CreateView");
                VH vh2 = (VH) mo197n(viewGroup, i10);
                if (vh2.f33718a.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh2.f33723f = i10;
                Trace.endSection();
                return vh2;
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }

        /* JADX INFO: renamed from: d */
        public abstract int mo8627d();

        /* JADX INFO: renamed from: e */
        public long mo194e(int i10) {
            return -1L;
        }

        /* JADX INFO: renamed from: f */
        public int mo10768f(int i10) {
            return 0;
        }

        /* JADX INFO: renamed from: g */
        public final void m13533g() {
            this.f33741a.m13542b();
        }

        /* JADX INFO: renamed from: h */
        public final void m13534h(int i10) {
            this.f33741a.m13544d(i10, 1, null);
        }

        /* JADX INFO: renamed from: i */
        public final void m13535i(int i10, int i11) {
            this.f33741a.m13546f(i10, i11);
        }

        /* JADX INFO: renamed from: j */
        public final void m13536j(int i10) {
            this.f33741a.m13546f(i10, 1);
        }

        /* JADX INFO: renamed from: l */
        public abstract void mo196l(VH vh2, int i10);

        /* JADX INFO: renamed from: m */
        public void mo10765m(VH vh2, int i10, List<Object> list) {
            mo196l(vh2, i10);
        }

        /* JADX INFO: renamed from: n */
        public abstract VH mo197n(ViewGroup viewGroup, int i10);

        /* JADX INFO: renamed from: p */
        public boolean mo199p(VH vh2) {
            return false;
        }

        /* JADX INFO: renamed from: t */
        public final void m13538t(AbstractC9407h abstractC9407h) {
            this.f33741a.registerObserver(abstractC9407h);
        }

        /* JADX INFO: renamed from: u */
        public final void m13539u(boolean z10) {
            if (this.f33741a.m13541a()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f33742b = z10;
        }

        /* JADX INFO: renamed from: v */
        public final void m13540v(AbstractC9407h abstractC9407h) {
            this.f33741a.unregisterObserver(abstractC9407h);
        }

        /* JADX INFO: renamed from: k */
        public void mo195k(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: o */
        public void mo198o(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: q */
        public void mo200q(VH vh2) {
        }

        /* JADX INFO: renamed from: r */
        public void mo13537r(VH vh2) {
        }

        /* JADX INFO: renamed from: s */
        public void mo201s(VH vh2) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$k */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC9410k {

        /* JADX INFO: renamed from: a */
        public C9411l f33744a;

        /* JADX INFO: renamed from: b */
        public ArrayList<a> f33745b;

        /* JADX INFO: renamed from: c */
        public long f33746c;

        /* JADX INFO: renamed from: d */
        public long f33747d;

        /* JADX INFO: renamed from: e */
        public long f33748e;

        /* JADX INFO: renamed from: f */
        public long f33749f;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$k$a */
        /* JADX INFO: compiled from: MusicApp */
        public interface a {
            /* JADX INFO: renamed from: a */
            void mo13557a();
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$k$b */
        /* JADX INFO: compiled from: MusicApp */
        public static class b {

            /* JADX INFO: renamed from: a */
            public int f33750a;

            /* JADX INFO: renamed from: b */
            public int f33751b;

            /* JADX INFO: renamed from: a */
            public final void m13558a(AbstractC9399D abstractC9399D) {
                View view = abstractC9399D.f33718a;
                this.f33750a = view.getLeft();
                this.f33751b = view.getTop();
                view.getRight();
                view.getBottom();
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m13547a(AbstractC9399D abstractC9399D) {
            int i10 = abstractC9399D.f33727j;
            if (!abstractC9399D.m13519h() && (i10 & 4) == 0) {
                abstractC9399D.m13513b();
            }
        }

        /* JADX INFO: renamed from: b */
        public abstract boolean mo13548b(AbstractC9399D abstractC9399D, List<Object> list);

        /* JADX INFO: renamed from: c */
        public final void m13549c(AbstractC9399D abstractC9399D) {
            mo13555i(abstractC9399D);
            C9411l c9411l = this.f33744a;
            if (c9411l != null) {
                boolean z10 = true;
                abstractC9399D.m13527p(true);
                if (abstractC9399D.f33725h != null && abstractC9399D.f33726i == null) {
                    abstractC9399D.f33725h = null;
                }
                abstractC9399D.f33726i = null;
                if ((abstractC9399D.f33727j & 16) != 0) {
                    return;
                }
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.m13501v0();
                C9437f c9437f = recyclerView.f33681f;
                C9380B c9380b = c9437f.f33910a;
                RecyclerView recyclerView2 = c9380b.f33546a;
                View view = abstractC9399D.f33718a;
                int iIndexOfChild = recyclerView2.indexOfChild(view);
                if (iIndexOfChild == -1) {
                    c9437f.m13717l(view);
                } else {
                    C9437f.a aVar = c9437f.f33911b;
                    if (aVar.m13721d(iIndexOfChild)) {
                        aVar.m13723f(iIndexOfChild);
                        c9437f.m13717l(view);
                        c9380b.m13297a(iIndexOfChild);
                    } else {
                        z10 = false;
                    }
                }
                if (z10) {
                    AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(view);
                    C9420u c9420u = recyclerView.f33674c;
                    c9420u.m13626o(abstractC9399DM13435O);
                    c9420u.m13622k(abstractC9399DM13435O);
                }
                recyclerView.m13503w0(!z10);
                if (z10 || !abstractC9399D.m13523l()) {
                    return;
                }
                recyclerView.removeDetachedView(view, false);
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m13550d() {
            ArrayList<a> arrayList = this.f33745b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.get(i10).mo13557a();
            }
            arrayList.clear();
        }

        /* JADX INFO: renamed from: e */
        public abstract void mo13551e(AbstractC9399D abstractC9399D);

        /* JADX INFO: renamed from: f */
        public abstract void mo13552f();

        /* JADX INFO: renamed from: g */
        public abstract boolean mo13553g();

        /* JADX INFO: renamed from: h */
        public final boolean m13554h(a aVar) {
            boolean zMo13553g = mo13553g();
            if (zMo13553g) {
                this.f33745b.add(aVar);
                return zMo13553g;
            }
            aVar.mo13557a();
            return zMo13553g;
        }

        /* JADX INFO: renamed from: j */
        public abstract void mo13556j();

        /* JADX INFO: renamed from: i */
        public void mo13555i(AbstractC9399D abstractC9399D) {
        }
    }

    /* JADX INFO: renamed from: X */
    public void mo13462X(View view) {
    }

    /* JADX INFO: renamed from: Y */
    public void mo13463Y(View view) {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$m */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC9412m {
        /* JADX INFO: renamed from: f */
        public void mo13264f(Rect rect, View view, RecyclerView recyclerView, C9425z c9425z) {
            ((C9414o) view.getLayoutParams()).f33774a.m13515d();
            rect.set(0, 0, 0, 0);
        }

        /* JADX INFO: renamed from: h */
        public void mo13265h(Canvas canvas, RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: g */
        public void mo9555g(Canvas canvas, RecyclerView recyclerView, C9425z c9425z) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$s */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC9418s {
        /* JADX INFO: renamed from: a */
        public void mo13322a(RecyclerView recyclerView, int i10) {
        }

        /* JADX INFO: renamed from: c */
        public void mo13323c(RecyclerView recyclerView, int i10, int i11) {
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i10, int i11) {
    }
}
