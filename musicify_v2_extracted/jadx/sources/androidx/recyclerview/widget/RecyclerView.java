package androidx.recyclerview.widget;

import F.C1112u;
import F.b0;
import H.C1151a;
import J3.C1334e;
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
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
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
import p468x2.C6757a;
import p468x2.C6769m;
import p468x2.InterfaceC6768l;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements InterfaceC6768l {

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final int[] f33124d1 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public static final float f33125e1 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public static final boolean f33126f1 = true;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public static final boolean f33127g1 = true;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public static final boolean f33128h1 = true;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final Class<?>[] f33129i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public static final InterpolatorC2955c f33130j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public static final A f33131k1;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f33132A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public q f33133B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final int f33134C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public final int f33135D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public final float f33136E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public final float f33137F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public boolean f33138G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public n f33139H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public final C f33140H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public androidx.recyclerview.widget.o f33141I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public final androidx.recyclerview.widget.o.b f33142J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public final z f33143K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public v f33144L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public s f33145L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final ArrayList f33146M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public ArrayList f33147M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public boolean f33148N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public boolean f33149O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public final l f33150P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final ArrayList<m> f33151Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public boolean f33152Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public androidx.recyclerview.widget.D f33153R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public final int[] f33154S0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final ArrayList<r> f33155T;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public C6769m f33156T0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public r f33157U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public final int[] f33158U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f33159V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public final int[] f33160V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f33161W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public final int[] f33162W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public final ArrayList f33163X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public final RunnableC2954b f33164Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public boolean f33165Z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f33166a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f33167a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public int f33168a1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f33169b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f33170b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public int f33171b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f33172c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f33173c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public final C2956d f33174c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x f33175d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f33176d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2957a f33177e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f33178e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2962f f33179f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f33180f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final J f33181g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f33182g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f33183h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final AccessibilityManager f33184h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public ArrayList f33185i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RunnableC2953a f33186j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f33187j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Rect f33188k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f33189k0;
    public final Rect l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f33190l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f33191m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public j f33192n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public EdgeEffect f33193o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public EdgeEffect f33194p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public EdgeEffect f33195q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public EdgeEffect f33196r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public k f33197s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f33198t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f33199u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public VelocityTracker f33200v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f33201w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final RectF f33202x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f33203x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public f f33204y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f33205y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f33206z0;

    /* JADX INFO: compiled from: MusicApp */
    public static class A extends j {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class B {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class C implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public OverScroller f33209c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Interpolator f33210d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f33211e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f33212f;

        public C() {
            InterpolatorC2955c interpolatorC2955c = RecyclerView.f33130j1;
            this.f33210d = interpolatorC2955c;
            this.f33211e = false;
            this.f33212f = false;
            this.f33209c = new OverScroller(RecyclerView.this.getContext(), interpolatorC2955c);
        }

        public final void a(int i10, int i11) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.setScrollState(2);
            this.f33208b = 0;
            this.f33207a = 0;
            Interpolator interpolator = this.f33210d;
            InterpolatorC2955c interpolatorC2955c = RecyclerView.f33130j1;
            if (interpolator != interpolatorC2955c) {
                this.f33210d = interpolatorC2955c;
                this.f33209c = new OverScroller(recyclerView.getContext(), interpolatorC2955c);
            }
            this.f33209c.fling(0, 0, i10, i11, Integer.MIN_VALUE, Log.LOG_LEVEL_OFF, Integer.MIN_VALUE, Log.LOG_LEVEL_OFF);
            b();
        }

        public final void b() {
            if (this.f33211e) {
                this.f33212f = true;
                return;
            }
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.removeCallbacks(this);
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
            recyclerView.postOnAnimation(this);
        }

        public final void c(int i10, int i11, int i12, BaseInterpolator baseInterpolator) {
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
                interpolator = RecyclerView.f33130j1;
            }
            if (this.f33210d != interpolator) {
                this.f33210d = interpolator;
                this.f33209c = new OverScroller(recyclerView.getContext(), interpolator);
            }
            this.f33208b = 0;
            this.f33207a = 0;
            recyclerView.setScrollState(2);
            this.f33209c.startScroll(0, 0, i10, i11, i13);
            b();
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10;
            int i11;
            int i12;
            int i13;
            int i14;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f33139H == null) {
                recyclerView.removeCallbacks(this);
                this.f33209c.abortAnimation();
                return;
            }
            this.f33212f = false;
            this.f33211e = true;
            recyclerView.p();
            OverScroller overScroller = this.f33209c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i15 = currX - this.f33207a;
                int i16 = currY - this.f33208b;
                this.f33207a = currX;
                this.f33208b = currY;
                int iO = RecyclerView.o(i15, recyclerView.f33193o0, recyclerView.f33195q0, recyclerView.getWidth());
                int iO2 = RecyclerView.o(i16, recyclerView.f33194p0, recyclerView.f33196r0, recyclerView.getHeight());
                int[] iArr = recyclerView.f33162W0;
                iArr[0] = 0;
                iArr[1] = 0;
                boolean zV = recyclerView.v(iO, iO2, 1, iArr, null);
                int[] iArr2 = recyclerView.f33162W0;
                if (zV) {
                    iO -= iArr2[0];
                    iO2 -= iArr2[1];
                }
                if (recyclerView.getOverScrollMode() != 2) {
                    recyclerView.n(iO, iO2);
                }
                if (recyclerView.f33204y != null) {
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    recyclerView.p0(iO, iO2, iArr2);
                    int i17 = iArr2[0];
                    int i18 = iArr2[1];
                    int i19 = iO - i17;
                    int i20 = iO2 - i18;
                    y yVar = recyclerView.f33139H.f33255e;
                    if (yVar != null && !yVar.f33293d && yVar.f33294e) {
                        int iB = recyclerView.f33143K0.b();
                        if (iB == 0) {
                            yVar.f();
                        } else if (yVar.f33290a >= iB) {
                            yVar.f33290a = iB - 1;
                            yVar.b(i17, i18);
                        } else {
                            yVar.b(i17, i18);
                        }
                    }
                    i10 = i19;
                    i12 = i17;
                    i11 = i20;
                    i13 = i18;
                } else {
                    i10 = iO;
                    i11 = iO2;
                    i12 = 0;
                    i13 = 0;
                }
                if (!recyclerView.f33151Q.isEmpty()) {
                    recyclerView.invalidate();
                }
                int[] iArr3 = recyclerView.f33162W0;
                iArr3[0] = 0;
                iArr3[1] = 0;
                recyclerView.w(i12, i13, i10, i11, null, 1, iArr3);
                int i21 = i10 - iArr2[0];
                int i22 = i11 - iArr2[1];
                if (i12 != 0 || i13 != 0) {
                    recyclerView.x(i12, i13);
                }
                if (!recyclerView.awakenScrollBars()) {
                    recyclerView.invalidate();
                }
                boolean z10 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i21 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i22 != 0));
                y yVar2 = recyclerView.f33139H.f33255e;
                if ((yVar2 == null || !yVar2.f33293d) && z10) {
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
                            recyclerView.z();
                            if (recyclerView.f33193o0.isFinished()) {
                                recyclerView.f33193o0.onAbsorb(-i14);
                            }
                        } else if (i14 > 0) {
                            recyclerView.A();
                            if (recyclerView.f33195q0.isFinished()) {
                                recyclerView.f33195q0.onAbsorb(i14);
                            }
                        }
                        if (currVelocity < 0) {
                            recyclerView.B();
                            if (recyclerView.f33194p0.isFinished()) {
                                recyclerView.f33194p0.onAbsorb(-currVelocity);
                            }
                        } else if (currVelocity > 0) {
                            recyclerView.y();
                            if (recyclerView.f33196r0.isFinished()) {
                                recyclerView.f33196r0.onAbsorb(currVelocity);
                            }
                        }
                        if (i14 != 0 || currVelocity != 0) {
                            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                            recyclerView.postInvalidateOnAnimation();
                        }
                    }
                    if (RecyclerView.f33128h1) {
                        androidx.recyclerview.widget.o.b bVar = recyclerView.f33142J0;
                        int[] iArr4 = bVar.f33523c;
                        if (iArr4 != null) {
                            Arrays.fill(iArr4, -1);
                        }
                        bVar.f33524d = 0;
                    }
                } else {
                    b();
                    androidx.recyclerview.widget.o oVar = recyclerView.f33141I0;
                    if (oVar != null) {
                        oVar.a(recyclerView, i12, i13);
                    }
                }
            }
            y yVar3 = recyclerView.f33139H.f33255e;
            if (yVar3 != null && yVar3.f33293d) {
                yVar3.b(0, 0);
            }
            this.f33211e = false;
            if (!this.f33212f) {
                recyclerView.setScrollState(0);
                recyclerView.x0(1);
            } else {
                recyclerView.removeCallbacks(this);
                WeakHashMap<View, Q> weakHashMap2 = p468x2.E.f82782a;
                recyclerView.postOnAnimation(this);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class D {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final List<Object> f33214t = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f33215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WeakReference<RecyclerView> f33216b;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f33224j;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public RecyclerView f33231r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public f<? extends D> f33232s;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33217c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33218d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f33219e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f33220f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f33221g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public D f33222h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public D f33223i = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public ArrayList f33225k = null;
        public List<Object> l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f33226m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public u f33227n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f33228o = false;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f33229p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f33230q = -1;

        public D(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f33215a = view;
        }

        public final void a(int i10) {
            this.f33224j = i10 | this.f33224j;
        }

        public final int b() {
            RecyclerView recyclerView = this.f33231r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.K(this);
        }

        public final int c() {
            RecyclerView recyclerView;
            f<? extends D> adapter;
            int iK;
            if (this.f33232s == null || (recyclerView = this.f33231r) == null || (adapter = recyclerView.getAdapter()) == null || (iK = this.f33231r.K(this)) == -1 || this.f33232s != adapter) {
                return -1;
            }
            return iK;
        }

        public final int d() {
            int i10 = this.f33221g;
            return i10 == -1 ? this.f33217c : i10;
        }

        public final List<Object> e() {
            ArrayList arrayList;
            return ((this.f33224j & 1024) != 0 || (arrayList = this.f33225k) == null || arrayList.size() == 0) ? f33214t : this.l;
        }

        public final boolean f() {
            View view = this.f33215a;
            return (view.getParent() == null || view.getParent() == this.f33231r) ? false : true;
        }

        public final boolean g() {
            return (this.f33224j & 1) != 0;
        }

        public final boolean h() {
            return (this.f33224j & 4) != 0;
        }

        public final boolean i() {
            if ((this.f33224j & 16) != 0) {
                return false;
            }
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
            return !this.f33215a.hasTransientState();
        }

        public final boolean j() {
            return (this.f33224j & 8) != 0;
        }

        public final boolean k() {
            return this.f33227n != null;
        }

        public final boolean l() {
            return (this.f33224j & 256) != 0;
        }

        public final boolean m() {
            return (this.f33224j & 2) != 0;
        }

        public final void n(int i10, boolean z10) {
            if (this.f33218d == -1) {
                this.f33218d = this.f33217c;
            }
            if (this.f33221g == -1) {
                this.f33221g = this.f33217c;
            }
            if (z10) {
                this.f33221g += i10;
            }
            this.f33217c += i10;
            View view = this.f33215a;
            if (view.getLayoutParams() != null) {
                ((o) view.getLayoutParams()).f33271c = true;
            }
        }

        public final void o() {
            this.f33224j = 0;
            this.f33217c = -1;
            this.f33218d = -1;
            this.f33219e = -1L;
            this.f33221g = -1;
            this.f33226m = 0;
            this.f33222h = null;
            this.f33223i = null;
            ArrayList arrayList = this.f33225k;
            if (arrayList != null) {
                arrayList.clear();
            }
            this.f33224j &= -1025;
            this.f33229p = 0;
            this.f33230q = -1;
            RecyclerView.l(this);
        }

        public final void p(boolean z10) {
            int i10 = this.f33226m;
            int i11 = z10 ? i10 - 1 : i10 + 1;
            this.f33226m = i11;
            if (i11 < 0) {
                this.f33226m = 0;
                toString();
            } else if (!z10 && i11 == 1) {
                this.f33224j |= 16;
            } else if (z10 && i11 == 0) {
                this.f33224j &= -17;
            }
        }

        public final boolean q() {
            return (this.f33224j & 128) != 0;
        }

        public final boolean r() {
            return (this.f33224j & 32) != 0;
        }

        public String toString() {
            StringBuilder sbE = A.e.e(getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName(), "{");
            sbE.append(Integer.toHexString(hashCode()));
            sbE.append(" position=");
            sbE.append(this.f33217c);
            sbE.append(" id=");
            sbE.append(this.f33219e);
            sbE.append(", oldPos=");
            sbE.append(this.f33218d);
            sbE.append(", pLpos:");
            sbE.append(this.f33221g);
            StringBuilder sb2 = new StringBuilder(sbE.toString());
            if (k()) {
                sb2.append(" scrap ");
                sb2.append(this.f33228o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (h()) {
                sb2.append(" invalid");
            }
            if (!g()) {
                sb2.append(" unbound");
            }
            if ((this.f33224j & 2) != 0) {
                sb2.append(" update");
            }
            if (j()) {
                sb2.append(" removed");
            }
            if (q()) {
                sb2.append(" ignored");
            }
            if (l()) {
                sb2.append(" tmpDetached");
            }
            if (!i()) {
                sb2.append(" not recyclable(" + this.f33226m + ")");
            }
            if ((this.f33224j & 512) != 0 || h()) {
                sb2.append(" undefined adapter position");
            }
            if (this.f33215a.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append("}");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC2953a implements Runnable {
        public RunnableC2953a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f33167a0 || recyclerView.isLayoutRequested()) {
                return;
            }
            if (!recyclerView.f33159V) {
                recyclerView.requestLayout();
            } else if (recyclerView.f33176d0) {
                recyclerView.f33173c0 = true;
            } else {
                recyclerView.p();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC2954b implements Runnable {
        public RunnableC2954b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView recyclerView = RecyclerView.this;
            k kVar = recyclerView.f33197s0;
            if (kVar != null) {
                kVar.j();
            }
            recyclerView.f33152Q0 = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public class InterpolatorC2955c implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public class C2956d {
        public C2956d() {
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001d  */
        public final void a(D d10, k.b bVar, k.b bVar2) {
            boolean zM;
            RecyclerView recyclerView = RecyclerView.this;
            d10.p(false);
            F f10 = (F) recyclerView.f33197s0;
            if (bVar != null) {
                f10.getClass();
                int i10 = bVar.f33246a;
                int i11 = bVar2.f33246a;
                if (i10 == i11 && bVar.f33247b == bVar2.f33247b) {
                    f10.k(d10);
                    zM = true;
                } else {
                    zM = f10.m(d10, i10, bVar.f33247b, i11, bVar2.f33247b);
                }
            } else {
                f10.k(d10);
                zM = true;
            }
            if (zM) {
                recyclerView.c0();
            }
        }

        public final void b(D d10, k.b bVar, k.b bVar2) {
            boolean zM;
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f33172c.o(d10);
            recyclerView.f(d10);
            d10.p(false);
            F f10 = (F) recyclerView.f33197s0;
            f10.getClass();
            int i10 = bVar.f33246a;
            int i11 = bVar.f33247b;
            View view = d10.f33215a;
            int left = bVar2 == null ? view.getLeft() : bVar2.f33246a;
            int top = bVar2 == null ? view.getTop() : bVar2.f33247b;
            if (d10.j() || (i10 == left && i11 == top)) {
                f10.n(d10);
                zM = true;
            } else {
                view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                zM = f10.m(d10, i10, i11, left, top);
            }
            if (zM) {
                recyclerView.c0();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33236a;

        static {
            int[] iArr = new int[f.a.values().length];
            f33236a = iArr;
            try {
                iArr[f.a.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33236a[f.a.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends Observable<h> {
        public final boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public final void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((h) ((Observable) this).mObservers.get(size)).a();
            }
        }

        public final void c(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((h) ((Observable) this).mObservers.get(size)).e(i10, i11);
            }
        }

        public final void d(int i10, int i11, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((h) ((Observable) this).mObservers.get(size)).c(i10, i11, obj);
            }
        }

        public final void e(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((h) ((Observable) this).mObservers.get(size)).d(i10, i11);
            }
        }

        public final void f(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((h) ((Observable) this).mObservers.get(size)).f(i10, i11);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface i {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class l {
        public l() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface p {
        void b(View view);

        void d(View view);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class q {
        public abstract boolean a(int i10, int i11);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface r {
        void a(RecyclerView recyclerView, MotionEvent motionEvent);

        boolean c(RecyclerView recyclerView, MotionEvent motionEvent);

        void e(boolean z10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseArray<a> f33273a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33274b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Set<f<?>> f33275c = Collections.newSetFromMap(new IdentityHashMap());

        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ArrayList<D> f33276a = new ArrayList<>();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f33277b = 5;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public long f33278c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public long f33279d = 0;
        }

        public void a() {
            int i10 = 0;
            while (true) {
                SparseArray<a> sparseArray = this.f33273a;
                if (i10 >= sparseArray.size()) {
                    return;
                }
                a aVarValueAt = sparseArray.valueAt(i10);
                Iterator<D> it = aVarValueAt.f33276a.iterator();
                while (it.hasNext()) {
                    F2.a.c(it.next().f33215a);
                }
                aVarValueAt.f33276a.clear();
                i10++;
            }
        }

        public D b(int i10) {
            a aVar = this.f33273a.get(i10);
            if (aVar == null) {
                return null;
            }
            ArrayList<D> arrayList = aVar.f33276a;
            if (arrayList.isEmpty()) {
                return null;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).f()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        public final a c(int i10) {
            SparseArray<a> sparseArray = this.f33273a;
            a aVar = sparseArray.get(i10);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            sparseArray.put(i10, aVar2);
            return aVar2;
        }

        public void d(D d10) {
            int i10 = d10.f33220f;
            ArrayList<D> arrayList = c(i10).f33276a;
            if (this.f33273a.get(i10).f33277b <= arrayList.size()) {
                F2.a.c(d10.f33215a);
            } else {
                d10.o();
                arrayList.add(d10);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList<D> f33280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<D> f33281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList<D> f33282c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<D> f33283d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33284e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f33285f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public t f33286g;

        public u() {
            ArrayList<D> arrayList = new ArrayList<>();
            this.f33280a = arrayList;
            this.f33281b = null;
            this.f33282c = new ArrayList<>();
            this.f33283d = Collections.unmodifiableList(arrayList);
            this.f33284e = 2;
            this.f33285f = 2;
        }

        public final void a(D d10, boolean z10) {
            RecyclerView.l(d10);
            RecyclerView recyclerView = RecyclerView.this;
            androidx.recyclerview.widget.D d11 = recyclerView.f33153R0;
            if (d11 != null) {
                C6757a c6757aJ = d11.j();
                boolean z11 = c6757aJ instanceof androidx.recyclerview.widget.D.a;
                View view = d10.f33215a;
                p468x2.E.k(view, z11 ? (C6757a) ((androidx.recyclerview.widget.D.a) c6757aJ).f33050e.remove(view) : null);
            }
            if (z10) {
                v vVar = recyclerView.f33144L;
                if (vVar != null) {
                    vVar.a();
                }
                ArrayList arrayList = recyclerView.f33146M;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((v) arrayList.get(i10)).a();
                }
                f fVar = recyclerView.f33204y;
                if (fVar != null) {
                    fVar.s(d10);
                }
                if (recyclerView.f33143K0 != null) {
                    recyclerView.f33181g.d(d10);
                }
            }
            d10.f33232s = null;
            d10.f33231r = null;
            d().d(d10);
        }

        public final void b() {
            this.f33280a.clear();
            h();
        }

        public final int c(int i10) {
            RecyclerView recyclerView = RecyclerView.this;
            if (i10 >= 0 && i10 < recyclerView.f33143K0.b()) {
                return !recyclerView.f33143K0.f33309g ? i10 : recyclerView.f33177e.f(i10, 0);
            }
            StringBuilder sbC = C1334e.c(i10, "invalid position ", ". State item count is ");
            sbC.append(recyclerView.f33143K0.b());
            sbC.append(recyclerView.C());
            throw new IndexOutOfBoundsException(sbC.toString());
        }

        public final t d() {
            if (this.f33286g == null) {
                this.f33286g = new t();
                f();
            }
            return this.f33286g;
        }

        public final View e(int i10) {
            return n(i10, Long.MAX_VALUE).f33215a;
        }

        public final void f() {
            RecyclerView recyclerView;
            f<?> fVar;
            t tVar = this.f33286g;
            if (tVar == null || (fVar = (recyclerView = RecyclerView.this).f33204y) == null || !recyclerView.f33159V) {
                return;
            }
            tVar.f33275c.add(fVar);
        }

        public final void g(f<?> fVar, boolean z10) {
            t tVar = this.f33286g;
            if (tVar == null) {
                return;
            }
            Set<f<?>> set = tVar.f33275c;
            set.remove(fVar);
            if (set.size() != 0 || z10) {
                return;
            }
            int i10 = 0;
            while (true) {
                SparseArray<t.a> sparseArray = tVar.f33273a;
                if (i10 >= sparseArray.size()) {
                    return;
                }
                ArrayList<D> arrayList = sparseArray.get(sparseArray.keyAt(i10)).f33276a;
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    F2.a.c(arrayList.get(i11).f33215a);
                }
                i10++;
            }
        }

        public final void h() {
            ArrayList<D> arrayList = this.f33282c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                i(size);
            }
            arrayList.clear();
            if (RecyclerView.f33128h1) {
                androidx.recyclerview.widget.o.b bVar = RecyclerView.this.f33142J0;
                int[] iArr = bVar.f33523c;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                bVar.f33524d = 0;
            }
        }

        public final void i(int i10) {
            ArrayList<D> arrayList = this.f33282c;
            a(arrayList.get(i10), true);
            arrayList.remove(i10);
        }

        public final void j(View view) {
            D dO = RecyclerView.O(view);
            boolean zL = dO.l();
            RecyclerView recyclerView = RecyclerView.this;
            if (zL) {
                recyclerView.removeDetachedView(view, false);
            }
            if (dO.k()) {
                dO.f33227n.o(dO);
            } else if (dO.r()) {
                dO.f33224j &= -33;
            }
            k(dO);
            if (recyclerView.f33197s0 == null || dO.i()) {
                return;
            }
            recyclerView.f33197s0.e(dO);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0030  */
        /* JADX WARN: Code duplicated, block: B:47:0x0082  */
        /* JADX WARN: Code duplicated, block: B:49:0x0090  */
        /* JADX WARN: Code duplicated, block: B:51:0x0097  */
        /* JADX WARN: Code duplicated, block: B:54:0x00a0 A[LOOP:2: B:50:0x0095->B:54:0x00a0, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:80:0x00a3 A[EDGE_INSN: B:80:0x00a3->B:55:0x00a3 BREAK  A[LOOP:1: B:46:0x0080->B:53:0x009d], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:81:0x00a3 A[EDGE_INSN: B:81:0x00a3->B:55:0x00a3 BREAK  A[LOOP:1: B:46:0x0080->B:53:0x009d, LOOP_LABEL: LOOP:1: B:46:0x0080->B:53:0x009d], SYNTHETIC] */
        public final void k(D d10) {
            boolean z10;
            boolean z11;
            int i10;
            int i11;
            androidx.recyclerview.widget.o.b bVar;
            int i12;
            int i13;
            boolean zK = d10.k();
            RecyclerView recyclerView = RecyclerView.this;
            boolean z12 = false;
            boolean z13 = true;
            View view = d10.f33215a;
            if (zK || view.getParent() != null) {
                StringBuilder sb2 = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
                sb2.append(d10.k());
                sb2.append(" isAttached:");
                sb2.append(view.getParent() != null);
                sb2.append(recyclerView.C());
                throw new IllegalArgumentException(sb2.toString());
            }
            if (d10.l()) {
                StringBuilder sb3 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
                sb3.append(d10);
                throw new IllegalArgumentException(C1151a.c(recyclerView, sb3));
            }
            if (d10.q()) {
                throw new IllegalArgumentException(C1151a.c(recyclerView, new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
            }
            if ((d10.f33224j & 16) == 0) {
                WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                if (view.hasTransientState()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            f fVar = recyclerView.f33204y;
            if ((fVar != null && z10 && fVar.p(d10)) || d10.i()) {
                if (this.f33285f <= 0 || (d10.f33224j & 526) != 0) {
                    z11 = false;
                } else {
                    ArrayList<D> arrayList = this.f33282c;
                    int size = arrayList.size();
                    if (size >= this.f33285f && size > 0) {
                        i(0);
                        size--;
                    }
                    if (RecyclerView.f33128h1 && size > 0) {
                        androidx.recyclerview.widget.o.b bVar2 = recyclerView.f33142J0;
                        int i14 = d10.f33217c;
                        if (bVar2.f33523c != null) {
                            int i15 = bVar2.f33524d * 2;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= i15) {
                                    i10 = size - 1;
                                    loop1: while (i10 >= 0) {
                                        i11 = arrayList.get(i10).f33217c;
                                        bVar = recyclerView.f33142J0;
                                        if (bVar.f33523c != null) {
                                            break;
                                        }
                                        i12 = bVar.f33524d * 2;
                                        i13 = 0;
                                        while (true) {
                                            if (i13 < i12) {
                                                break loop1;
                                            } else if (bVar.f33523c[i13] == i11) {
                                                break;
                                            } else {
                                                i13 += 2;
                                            }
                                        }
                                        i10--;
                                    }
                                    size = i10 + 1;
                                } else if (bVar2.f33523c[i16] != i14) {
                                    i16 += 2;
                                }
                            }
                        } else {
                            i10 = size - 1;
                            loop1: while (i10 >= 0) {
                                i11 = arrayList.get(i10).f33217c;
                                bVar = recyclerView.f33142J0;
                                if (bVar.f33523c != null) {
                                    break;
                                    break;
                                }
                                i12 = bVar.f33524d * 2;
                                i13 = 0;
                                while (true) {
                                    if (i13 < i12) {
                                        break loop1;
                                        break loop1;
                                    } else if (bVar.f33523c[i13] == i11) {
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
                    arrayList.add(size, d10);
                    z11 = true;
                }
                if (z11) {
                    z13 = false;
                } else {
                    a(d10, true);
                }
                z12 = z11;
            } else {
                z13 = false;
            }
            recyclerView.f33181g.d(d10);
            if (z12 || z13 || !z10) {
                return;
            }
            F2.a.c(view);
            d10.f33232s = null;
            d10.f33231r = null;
        }

        public final void l(View view) {
            k kVar;
            D dO = RecyclerView.O(view);
            boolean z10 = (dO.f33224j & 12) != 0;
            RecyclerView recyclerView = RecyclerView.this;
            if (!z10 && dO.m() && (kVar = recyclerView.f33197s0) != null && !kVar.b(dO, dO.e())) {
                if (this.f33281b == null) {
                    this.f33281b = new ArrayList<>();
                }
                dO.f33227n = this;
                dO.f33228o = true;
                this.f33281b.add(dO);
                return;
            }
            if (dO.h() && !dO.j() && !recyclerView.f33204y.f33238b) {
                throw new IllegalArgumentException(C1151a.c(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
            }
            dO.f33227n = this;
            dO.f33228o = false;
            this.f33280a.add(dO);
        }

        public final boolean m(D d10, int i10, int i11, long j10) {
            C6757a c6757a = null;
            d10.f33232s = null;
            RecyclerView recyclerView = RecyclerView.this;
            d10.f33231r = recyclerView;
            int i12 = d10.f33220f;
            long nanoTime = recyclerView.getNanoTime();
            if (j10 != Long.MAX_VALUE) {
                long j11 = this.f33286g.c(i12).f33279d;
                if (j11 != 0 && j11 + nanoTime >= j10) {
                    return false;
                }
            }
            f<? extends D> fVar = recyclerView.f33204y;
            fVar.getClass();
            boolean z10 = d10.f33232s == null;
            if (z10) {
                d10.f33217c = i10;
                if (fVar.f33238b) {
                    d10.f33219e = fVar.e(i10);
                }
                d10.f33224j = (d10.f33224j & (-520)) | 1;
                Trace.beginSection("RV OnBindView");
            }
            d10.f33232s = fVar;
            fVar.m(d10, i10, d10.e());
            View view = d10.f33215a;
            if (z10) {
                ArrayList arrayList = d10.f33225k;
                if (arrayList != null) {
                    arrayList.clear();
                }
                d10.f33224j &= -1025;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof o) {
                    ((o) layoutParams).f33271c = true;
                }
                Trace.endSection();
            }
            long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
            t.a aVarC = this.f33286g.c(d10.f33220f);
            long j12 = aVarC.f33279d;
            if (j12 != 0) {
                nanoTime2 = (nanoTime2 / 4) + ((j12 / 4) * 3);
            }
            aVarC.f33279d = nanoTime2;
            AccessibilityManager accessibilityManager = recyclerView.f33184h0;
            if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                if (view.getImportantForAccessibility() == 0) {
                    view.setImportantForAccessibility(1);
                }
                androidx.recyclerview.widget.D d11 = recyclerView.f33153R0;
                if (d11 != null) {
                    C6757a c6757aJ = d11.j();
                    if (c6757aJ instanceof androidx.recyclerview.widget.D.a) {
                        androidx.recyclerview.widget.D.a aVar = (androidx.recyclerview.widget.D.a) c6757aJ;
                        aVar.getClass();
                        View.AccessibilityDelegate accessibilityDelegateA = x2.E.i.a(view);
                        if (accessibilityDelegateA != null) {
                            c6757a = accessibilityDelegateA instanceof C6757a.C0881a ? ((C6757a.C0881a) accessibilityDelegateA).f82841a : new C6757a(accessibilityDelegateA);
                        }
                        if (c6757a != null && c6757a != aVar) {
                            aVar.f33050e.put(view, c6757a);
                        }
                    }
                    p468x2.E.k(view, c6757aJ);
                }
            }
            if (recyclerView.f33143K0.f33309g) {
                d10.f33221g = i11;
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
        public final D n(int i10, long j10) {
            boolean z10;
            D dC;
            boolean z11;
            boolean zM;
            View view;
            ViewGroup.LayoutParams layoutParams;
            o oVar;
            boolean z12;
            RecyclerView recyclerViewI;
            int i11;
            View view2;
            boolean z13;
            int size;
            int iF;
            byte b10 = -1;
            boolean z14 = true;
            RecyclerView recyclerView = RecyclerView.this;
            z zVar = recyclerView.f33143K0;
            if (i10 < 0 || i10 >= zVar.b()) {
                StringBuilder sbD = A.e.d("Invalid item position ", i10, "(", i10, "). Item count:");
                sbD.append(zVar.b());
                sbD.append(recyclerView.C());
                throw new IndexOutOfBoundsException(sbD.toString());
            }
            if (zVar.f33309g) {
                ArrayList<D> arrayList = this.f33281b;
                if (arrayList != null && (size = arrayList.size()) != 0) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size) {
                            if (recyclerView.f33204y.f33238b && (iF = recyclerView.f33177e.f(i10, 0)) > 0 && iF < recyclerView.f33204y.d()) {
                                long jE = recyclerView.f33204y.e(iF);
                                int i13 = 0;
                                while (true) {
                                    if (i13 >= size) {
                                        dC = null;
                                        break;
                                    }
                                    D d10 = this.f33281b.get(i13);
                                    if (!d10.r() && d10.f33219e == jE) {
                                        d10.a(32);
                                        dC = d10;
                                        break;
                                    }
                                    i13++;
                                }
                            } else {
                                dC = null;
                                break;
                            }
                        } else {
                            dC = this.f33281b.get(i12);
                            if (!dC.r() && dC.d() == i10) {
                                dC.a(32);
                                break;
                            }
                            i12++;
                        }
                    }
                } else {
                    dC = null;
                    break;
                }
                z10 = dC != null;
            } else {
                z10 = false;
                dC = null;
            }
            ArrayList<D> arrayList2 = this.f33282c;
            ArrayList<D> arrayList3 = this.f33280a;
            if (dC == null) {
                int size2 = arrayList3.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size2) {
                        ArrayList arrayList4 = recyclerView.f33179f.f33406c;
                        int size3 = arrayList4.size();
                        int i15 = 0;
                        while (true) {
                            if (i15 >= size3) {
                                z11 = z14;
                                view2 = null;
                                break;
                            }
                            view2 = (View) arrayList4.get(i15);
                            D dO = RecyclerView.O(view2);
                            z11 = z14;
                            if (dO.d() == i10 && !dO.h() && !dO.j()) {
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
                                    dC = null;
                                    break;
                                }
                                D d11 = arrayList2.get(i16);
                                if (!d11.h() && d11.d() == i10 && !d11.f()) {
                                    arrayList2.remove(i16);
                                    dC = d11;
                                    break;
                                }
                                i16++;
                            }
                        } else {
                            D dO2 = RecyclerView.O(view2);
                            C2962f c2962f = recyclerView.f33179f;
                            int iIndexOfChild = c2962f.f33404a.f33045a.indexOfChild(view2);
                            if (iIndexOfChild < 0) {
                                throw new IllegalArgumentException("view is not a child, cannot hide " + view2);
                            }
                            C2962f.a aVar = c2962f.f33405b;
                            if (!aVar.d(iIndexOfChild)) {
                                throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                            }
                            aVar.a(iIndexOfChild);
                            c2962f.l(view2);
                            int iJ = recyclerView.f33179f.j(view2);
                            if (iJ == -1) {
                                StringBuilder sb2 = new StringBuilder("layout index should not be -1 after unhiding a view:");
                                sb2.append(dO2);
                                throw new IllegalStateException(C1151a.c(recyclerView, sb2));
                            }
                            recyclerView.f33179f.c(iJ);
                            l(view2);
                            dO2.a(8224);
                            dC = dO2;
                            break;
                        }
                    } else {
                        D d12 = arrayList3.get(i14);
                        if (!d12.r() && d12.d() == i10 && !d12.h() && (zVar.f33309g || !d12.j())) {
                            d12.a(32);
                            z11 = true;
                            dC = d12;
                            break;
                        }
                        i14++;
                    }
                }
                if (dC != null) {
                    if (dC.j()) {
                        z13 = zVar.f33309g;
                    } else {
                        int i17 = dC.f33217c;
                        if (i17 < 0 || i17 >= recyclerView.f33204y.d()) {
                            StringBuilder sb3 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                            sb3.append(dC);
                            throw new IndexOutOfBoundsException(C1151a.c(recyclerView, sb3));
                        }
                        if (zVar.f33309g || recyclerView.f33204y.f(dC.f33217c) == dC.f33220f) {
                            f fVar = recyclerView.f33204y;
                            if (!fVar.f33238b || dC.f33219e == fVar.e(dC.f33217c)) {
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
                        dC.a(4);
                        if (dC.k()) {
                            recyclerView.removeDetachedView(dC.f33215a, false);
                            dC.f33227n.o(dC);
                        } else if (dC.r()) {
                            dC.f33224j &= -33;
                        }
                        k(dC);
                        dC = null;
                    }
                }
            } else {
                z11 = true;
            }
            if (dC == null) {
                int iF2 = recyclerView.f33177e.f(i10, 0);
                if (iF2 < 0 || iF2 >= recyclerView.f33204y.d()) {
                    StringBuilder sbD2 = A.e.d("Inconsistency detected. Invalid item position ", i10, "(offset:", iF2, ").state:");
                    sbD2.append(zVar.b());
                    sbD2.append(recyclerView.C());
                    throw new IndexOutOfBoundsException(sbD2.toString());
                }
                int iF3 = recyclerView.f33204y.f(iF2);
                f fVar2 = recyclerView.f33204y;
                if (fVar2.f33238b) {
                    long jE2 = fVar2.e(iF2);
                    int size5 = arrayList3.size() - 1;
                    while (true) {
                        if (size5 < 0) {
                            i11 = iF2;
                            int size6 = arrayList2.size() - 1;
                            while (true) {
                                if (size6 >= 0) {
                                    D d13 = arrayList2.get(size6);
                                    if (d13.f33219e != jE2 || d13.f()) {
                                        size6--;
                                    } else {
                                        if (iF3 == d13.f33220f) {
                                            arrayList2.remove(size6);
                                            dC = d13;
                                            break;
                                        }
                                        i(size6);
                                    }
                                }
                                dC = null;
                                break;
                            }
                        }
                        byte b11 = b10;
                        D d14 = arrayList3.get(size5);
                        i11 = iF2;
                        if (d14.f33219e == jE2 && !d14.r()) {
                            if (iF3 == d14.f33220f) {
                                d14.a(32);
                                if (d14.j() && !zVar.f33309g) {
                                    d14.f33224j = (d14.f33224j & (-15)) | 2;
                                }
                                dC = d14;
                                break;
                            }
                            arrayList3.remove(size5);
                            View view3 = d14.f33215a;
                            recyclerView.removeDetachedView(view3, false);
                            D dO3 = RecyclerView.O(view3);
                            dO3.f33227n = null;
                            dO3.f33228o = false;
                            dO3.f33224j &= -33;
                            k(dO3);
                        }
                        size5--;
                        b10 = b11;
                        iF2 = i11;
                    }
                    if (dC != null) {
                        dC.f33217c = i11;
                        z10 = z11;
                    }
                }
                if (dC == null) {
                    D dB = d().b(iF3);
                    if (dB != null) {
                        dB.o();
                        int[] iArr = RecyclerView.f33124d1;
                    }
                    dC = dB;
                }
                if (dC == null) {
                    long nanoTime = recyclerView.getNanoTime();
                    if (j10 != Long.MAX_VALUE) {
                        long j11 = this.f33286g.c(iF3).f33278c;
                        if (!((j11 == 0 || j11 + nanoTime < j10) ? z11 : false)) {
                            return null;
                        }
                    }
                    dC = recyclerView.f33204y.c(recyclerView, iF3);
                    if (RecyclerView.f33128h1 && (recyclerViewI = RecyclerView.I(dC.f33215a)) != null) {
                        dC.f33216b = new WeakReference<>(recyclerViewI);
                    }
                    long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                    t.a aVarC = this.f33286g.c(iF3);
                    long j12 = aVarC.f33278c;
                    if (j12 != 0) {
                        nanoTime2 = (nanoTime2 / 4) + ((j12 / 4) * 3);
                    }
                    aVarC.f33278c = nanoTime2;
                }
            }
            boolean z15 = z10;
            D d15 = dC;
            if (z15 && !zVar.f33309g) {
                int i18 = d15.f33224j;
                if ((i18 & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0 ? z11 : false) {
                    d15.f33224j = i18 & (-8193);
                    if (zVar.f33312j) {
                        k.a(d15);
                        k kVar = recyclerView.f33197s0;
                        d15.e();
                        kVar.getClass();
                        k.b bVar = new k.b();
                        bVar.a(d15);
                        recyclerView.f0(d15, bVar);
                    }
                }
            }
            if (!zVar.f33309g || !d15.g()) {
                if (d15.g()) {
                    if (((d15.f33224j & 2) != 0 ? z11 : false) || d15.h()) {
                    }
                    view = d15.f33215a;
                    layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        oVar = (o) recyclerView.generateDefaultLayoutParams();
                        view.setLayoutParams(oVar);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        oVar = (o) layoutParams;
                    } else {
                        oVar = (o) recyclerView.generateLayoutParams(layoutParams);
                        view.setLayoutParams(oVar);
                    }
                    oVar.f33269a = d15;
                    if (z15 || !zM) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    oVar.f33272d = z12;
                    return d15;
                }
                zM = m(d15, recyclerView.f33177e.f(i10, 0), i10, j10);
                view = d15.f33215a;
                layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    oVar = (o) recyclerView.generateDefaultLayoutParams();
                    view.setLayoutParams(oVar);
                } else if (recyclerView.checkLayoutParams(layoutParams)) {
                    oVar = (o) recyclerView.generateLayoutParams(layoutParams);
                    view.setLayoutParams(oVar);
                } else {
                    oVar = (o) layoutParams;
                }
                oVar.f33269a = d15;
                if (z15) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                oVar.f33272d = z12;
                return d15;
            }
            d15.f33221g = i10;
            zM = false;
            view = d15.f33215a;
            layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                oVar = (o) recyclerView.generateDefaultLayoutParams();
                view.setLayoutParams(oVar);
            } else if (recyclerView.checkLayoutParams(layoutParams)) {
                oVar = (o) recyclerView.generateLayoutParams(layoutParams);
                view.setLayoutParams(oVar);
            } else {
                oVar = (o) layoutParams;
            }
            oVar.f33269a = d15;
            if (z15) {
                z12 = false;
            } else {
                z12 = false;
            }
            oVar.f33272d = z12;
            return d15;
        }

        public final void o(D d10) {
            if (d10.f33228o) {
                this.f33281b.remove(d10);
            } else {
                this.f33280a.remove(d10);
            }
            d10.f33227n = null;
            d10.f33228o = false;
            d10.f33224j &= -33;
        }

        public final void p() {
            n nVar = RecyclerView.this.f33139H;
            this.f33285f = this.f33284e + (nVar != null ? nVar.f33260k : 0);
            ArrayList<D> arrayList = this.f33282c;
            for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f33285f; size--) {
                i(size);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface v {
        void a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public class w extends h {
        public w() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void a() {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.k(null);
            recyclerView.f33143K0.f33308f = true;
            recyclerView.e0(true);
            if (recyclerView.f33177e.g()) {
                return;
            }
            recyclerView.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void c(int i10, int i11, Object obj) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.k(null);
            C2957a c2957a = recyclerView.f33177e;
            if (i11 < 1) {
                c2957a.getClass();
                return;
            }
            ArrayList<C2957a.C0398a> arrayList = c2957a.f33373b;
            arrayList.add(c2957a.h(4, i10, i11, obj));
            c2957a.f33377f |= 4;
            if (arrayList.size() == 1) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void d(int i10, int i11) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.k(null);
            C2957a c2957a = recyclerView.f33177e;
            if (i11 < 1) {
                c2957a.getClass();
                return;
            }
            ArrayList<C2957a.C0398a> arrayList = c2957a.f33373b;
            arrayList.add(c2957a.h(1, i10, i11, null));
            c2957a.f33377f |= 1;
            if (arrayList.size() == 1) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void e(int i10, int i11) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.k(null);
            C2957a c2957a = recyclerView.f33177e;
            c2957a.getClass();
            if (i10 == i11) {
                return;
            }
            ArrayList<C2957a.C0398a> arrayList = c2957a.f33373b;
            arrayList.add(c2957a.h(8, i10, i11, null));
            c2957a.f33377f |= 8;
            if (arrayList.size() == 1) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void f(int i10, int i11) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.k(null);
            C2957a c2957a = recyclerView.f33177e;
            if (i11 < 1) {
                c2957a.getClass();
                return;
            }
            ArrayList<C2957a.C0398a> arrayList = c2957a.f33373b;
            arrayList.add(c2957a.h(2, i10, i11, null));
            c2957a.f33377f |= 2;
            if (arrayList.size() == 1) {
                g();
            }
        }

        public final void g() {
            boolean z10 = RecyclerView.f33127g1;
            RecyclerView recyclerView = RecyclerView.this;
            if (z10 && recyclerView.f33161W && recyclerView.f33159V) {
                WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                recyclerView.postOnAnimation(recyclerView.f33186j);
            } else {
                recyclerView.f33182g0 = true;
                recyclerView.requestLayout();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class x extends G2.a {
        public static final Parcelable.Creator<x> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Parcelable f33289c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<x> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final x createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new x(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new x[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new x(parcel, null);
            }
        }

        public x(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f33289c = parcel.readParcelable(classLoader == null ? n.class.getClassLoader() : classLoader);
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeParcelable(this.f33289c, 0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33290a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView f33291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public n f33292c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f33293d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f33294e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View f33295f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final a f33296g;

        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f33297a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f33298b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f33299c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f33300d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public BaseInterpolator f33301e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public boolean f33302f;

            public final void a(RecyclerView recyclerView) {
                int i10 = this.f33300d;
                if (i10 >= 0) {
                    this.f33300d = -1;
                    recyclerView.U(i10);
                    this.f33302f = false;
                } else if (this.f33302f) {
                    BaseInterpolator baseInterpolator = this.f33301e;
                    if (baseInterpolator != null && this.f33299c < 1) {
                        throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                    }
                    int i11 = this.f33299c;
                    if (i11 < 1) {
                        throw new IllegalStateException("Scroll duration must be a positive number");
                    }
                    recyclerView.f33140H0.c(this.f33297a, this.f33298b, i11, baseInterpolator);
                    this.f33302f = false;
                }
            }

            public final void b(int i10, int i11, int i12, BaseInterpolator baseInterpolator) {
                this.f33297a = i10;
                this.f33298b = i11;
                this.f33299c = i12;
                this.f33301e = baseInterpolator;
                this.f33302f = true;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public interface b {
            PointF a(int i10);
        }

        public y() {
            a aVar = new a();
            aVar.f33300d = -1;
            aVar.f33302f = false;
            aVar.f33297a = 0;
            aVar.f33298b = 0;
            aVar.f33299c = Integer.MIN_VALUE;
            aVar.f33301e = null;
            this.f33296g = aVar;
        }

        public PointF a(int i10) {
            Object obj = this.f33292c;
            if (obj instanceof b) {
                return ((b) obj).a(i10);
            }
            return null;
        }

        public final void b(int i10, int i11) {
            PointF pointFA;
            RecyclerView recyclerView = this.f33291b;
            if (this.f33290a == -1 || recyclerView == null) {
                f();
            }
            if (this.f33293d && this.f33295f == null && this.f33292c != null && (pointFA = a(this.f33290a)) != null) {
                float f10 = pointFA.x;
                if (f10 != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.p0((int) Math.signum(f10), (int) Math.signum(pointFA.y), null);
                }
            }
            this.f33293d = false;
            View view = this.f33295f;
            a aVar = this.f33296g;
            if (view != null) {
                this.f33291b.getClass();
                D dO = RecyclerView.O(view);
                if ((dO != null ? dO.d() : -1) == this.f33290a) {
                    e(this.f33295f, recyclerView.f33143K0, aVar);
                    aVar.a(recyclerView);
                    f();
                } else {
                    this.f33295f = null;
                }
            }
            if (this.f33294e) {
                z zVar = recyclerView.f33143K0;
                c(i10, i11, aVar);
                boolean z10 = aVar.f33300d >= 0;
                aVar.a(recyclerView);
                if (z10 && this.f33294e) {
                    this.f33293d = true;
                    recyclerView.f33140H0.b();
                }
            }
        }

        public abstract void c(int i10, int i11, a aVar);

        public abstract void d();

        public abstract void e(View view, z zVar, a aVar);

        public final void f() {
            if (this.f33294e) {
                this.f33294e = false;
                d();
                this.f33291b.f33143K0.f33303a = -1;
                this.f33295f = null;
                this.f33290a = -1;
                this.f33293d = false;
                n nVar = this.f33292c;
                if (nVar.f33255e == this) {
                    nVar.f33255e = null;
                }
                this.f33292c = null;
                this.f33291b = null;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33305c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33306d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33307e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f33308f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f33309g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f33310h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f33311i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f33312j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f33313k;
        public int l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f33314m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f33315n;

        public final void a(int i10) {
            if ((this.f33306d & i10) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i10) + " but it is " + Integer.toBinaryString(this.f33306d));
        }

        public final int b() {
            return this.f33309g ? this.f33304b - this.f33305c : this.f33307e;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("State{mTargetPosition=");
            sb2.append(this.f33303a);
            sb2.append(", mData=null, mItemCount=");
            sb2.append(this.f33307e);
            sb2.append(", mIsMeasuring=");
            sb2.append(this.f33311i);
            sb2.append(", mPreviousLayoutItemCount=");
            sb2.append(this.f33304b);
            sb2.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
            sb2.append(this.f33305c);
            sb2.append(", mStructureChanged=");
            sb2.append(this.f33308f);
            sb2.append(", mInPreLayout=");
            sb2.append(this.f33309g);
            sb2.append(", mRunSimpleAnimations=");
            sb2.append(this.f33312j);
            sb2.append(", mRunPredictiveAnimations=");
            return I8.a.a(sb2, this.f33313k, '}');
        }
    }

    static {
        Class cls = Integer.TYPE;
        f33129i1 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f33130j1 = new InterpolatorC2955c();
        f33131k1 = new A();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    public static RecyclerView I(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            RecyclerView recyclerViewI = I(viewGroup.getChildAt(i10));
            if (recyclerViewI != null) {
                return recyclerViewI;
            }
        }
        return null;
    }

    public static int M(View view) {
        D dO = O(view);
        if (dO != null) {
            return dO.b();
        }
        return -1;
    }

    public static D O(View view) {
        if (view == null) {
            return null;
        }
        return ((o) view.getLayoutParams()).f33269a;
    }

    private C6769m getScrollingChildHelper() {
        if (this.f33156T0 == null) {
            this.f33156T0 = new C6769m(this);
        }
        return this.f33156T0;
    }

    public static void l(D d10) {
        WeakReference<RecyclerView> weakReference = d10.f33216b;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == d10.f33215a) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            d10.f33216b = null;
        }
    }

    public static int o(int i10, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i11) {
        if (i10 > 0 && edgeEffect != null && B2.b.a(edgeEffect) != 0.0f) {
            int iRound = Math.round(B2.b.b(edgeEffect, ((-i10) * 4.0f) / i11, 0.5f) * ((-i11) / 4.0f));
            if (iRound != i10) {
                edgeEffect.finish();
            }
            return i10 - iRound;
        }
        if (i10 >= 0 || edgeEffect2 == null || B2.b.a(edgeEffect2) == 0.0f) {
            return i10;
        }
        float f10 = i11;
        int iRound2 = Math.round(B2.b.b(edgeEffect2, (i10 * 4.0f) / f10, 0.5f) * (f10 / 4.0f));
        if (iRound2 != i10) {
            edgeEffect2.finish();
        }
        return i10 - iRound2;
    }

    public final void A() {
        if (this.f33195q0 != null) {
            return;
        }
        ((A) this.f33192n0).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f33195q0 = edgeEffect;
        if (this.f33183h) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void B() {
        if (this.f33194p0 != null) {
            return;
        }
        ((A) this.f33192n0).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f33194p0 = edgeEffect;
        if (this.f33183h) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String C() {
        return " " + super.toString() + ", adapter:" + this.f33204y + ", layout:" + this.f33139H + ", context:" + getContext();
    }

    public final void D(z zVar) {
        if (getScrollState() != 2) {
            zVar.getClass();
            return;
        }
        OverScroller overScroller = this.f33140H0.f33209c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        zVar.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final View E(float f10, float f11) {
        for (int iE = this.f33179f.e() - 1; iE >= 0; iE--) {
            View viewD = this.f33179f.d(iE);
            float translationX = viewD.getTranslationX();
            float translationY = viewD.getTranslationY();
            if (f10 >= viewD.getLeft() + translationX && f10 <= viewD.getRight() + translationX && f11 >= viewD.getTop() + translationY && f11 <= viewD.getBottom() + translationY) {
                return viewD;
            }
        }
        return null;
    }

    public final View F(View view) {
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

    public final boolean G(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList<r> arrayList = this.f33155T;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            r rVar = arrayList.get(i10);
            if (rVar.c(this, motionEvent) && action != 3) {
                this.f33157U = rVar;
                return true;
            }
        }
        return false;
    }

    public final void H(int[] iArr) {
        int iE = this.f33179f.e();
        if (iE == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i10 = Log.LOG_LEVEL_OFF;
        int i11 = Integer.MIN_VALUE;
        for (int i12 = 0; i12 < iE; i12++) {
            D dO = O(this.f33179f.d(i12));
            if (!dO.q()) {
                int iD = dO.d();
                if (iD < i10) {
                    i10 = iD;
                }
                if (iD > i11) {
                    i11 = iD;
                }
            }
        }
        iArr[0] = i10;
        iArr[1] = i11;
    }

    public final D J(int i10) {
        D d10 = null;
        if (this.f33187j0) {
            return null;
        }
        int iH = this.f33179f.h();
        for (int i11 = 0; i11 < iH; i11++) {
            D dO = O(this.f33179f.g(i11));
            if (dO != null && !dO.j() && K(dO) == i10) {
                if (!this.f33179f.f33406c.contains(dO.f33215a)) {
                    return dO;
                }
                d10 = dO;
            }
        }
        return d10;
    }

    public final int K(D d10) {
        if (((d10.f33224j & 524) != 0) || !d10.g()) {
            return -1;
        }
        C2957a c2957a = this.f33177e;
        int i10 = d10.f33217c;
        ArrayList<C2957a.C0398a> arrayList = c2957a.f33373b;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C2957a.C0398a c0398a = arrayList.get(i11);
            int i12 = c0398a.f33378a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = c0398a.f33379b;
                    if (i13 <= i10) {
                        int i14 = c0398a.f33381d;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = c0398a.f33379b;
                    if (i15 == i10) {
                        i10 = c0398a.f33381d;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (c0398a.f33381d <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (c0398a.f33379b <= i10) {
                i10 += c0398a.f33381d;
            }
        }
        return i10;
    }

    public final long L(D d10) {
        return this.f33204y.f33238b ? d10.f33219e : d10.f33217c;
    }

    public final D N(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return O(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public final Rect P(View view) {
        o oVar = (o) view.getLayoutParams();
        boolean z10 = oVar.f33271c;
        Rect rect = oVar.f33270b;
        if (z10) {
            z zVar = this.f33143K0;
            if (!zVar.f33309g || (!oVar.f33269a.m() && !oVar.f33269a.h())) {
                rect.set(0, 0, 0, 0);
                ArrayList<m> arrayList = this.f33151Q;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Rect rect2 = this.f33188k;
                    rect2.set(0, 0, 0, 0);
                    arrayList.get(i10).f(rect2, view, this, zVar);
                    rect.left += rect2.left;
                    rect.top += rect2.top;
                    rect.right += rect2.right;
                    rect.bottom += rect2.bottom;
                }
                oVar.f33271c = false;
                return rect;
            }
        }
        return rect;
    }

    public final m Q(int i10) {
        int itemDecorationCount = getItemDecorationCount();
        if (i10 >= 0 && i10 < itemDecorationCount) {
            return this.f33151Q.get(i10);
        }
        throw new IndexOutOfBoundsException(i10 + " is an invalid index for size " + itemDecorationCount);
    }

    public final boolean R() {
        return !this.f33167a0 || this.f33187j0 || this.f33177e.g();
    }

    public final void S() {
        if (this.f33151Q.size() == 0) {
            return;
        }
        n nVar = this.f33139H;
        if (nVar != null) {
            nVar.o("Cannot invalidate item decorations during a scroll or layout");
        }
        V();
        requestLayout();
    }

    public final boolean T() {
        return this.f33190l0 > 0;
    }

    public final void U(int i10) {
        if (this.f33139H == null) {
            return;
        }
        setScrollState(2);
        this.f33139H.H0(i10);
        awakenScrollBars();
    }

    public final void V() {
        int iH = this.f33179f.h();
        for (int i10 = 0; i10 < iH; i10++) {
            ((o) this.f33179f.g(i10).getLayoutParams()).f33271c = true;
        }
        ArrayList<D> arrayList = this.f33172c.f33282c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            o oVar = (o) arrayList.get(i11).f33215a.getLayoutParams();
            if (oVar != null) {
                oVar.f33271c = true;
            }
        }
    }

    public final void W(int i10, int i11, boolean z10) {
        int i12 = i10 + i11;
        int iH = this.f33179f.h();
        for (int i13 = 0; i13 < iH; i13++) {
            D dO = O(this.f33179f.g(i13));
            if (dO != null && !dO.q()) {
                int i14 = dO.f33217c;
                z zVar = this.f33143K0;
                if (i14 >= i12) {
                    dO.n(-i11, z10);
                    zVar.f33308f = true;
                } else if (i14 >= i10) {
                    dO.a(8);
                    dO.n(-i11, z10);
                    dO.f33217c = i10 - 1;
                    zVar.f33308f = true;
                }
            }
        }
        u uVar = this.f33172c;
        ArrayList<D> arrayList = uVar.f33282c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            D d10 = arrayList.get(size);
            if (d10 != null) {
                int i15 = d10.f33217c;
                if (i15 >= i12) {
                    d10.n(-i11, z10);
                } else if (i15 >= i10) {
                    d10.a(8);
                    uVar.i(size);
                }
            }
        }
        requestLayout();
    }

    public final void Z() {
        this.f33190l0++;
    }

    public final void a0(boolean z10) {
        int i10;
        AccessibilityManager accessibilityManager;
        int i11 = this.f33190l0 - 1;
        this.f33190l0 = i11;
        if (i11 < 1) {
            this.f33190l0 = 0;
            if (z10) {
                int i12 = this.f33180f0;
                this.f33180f0 = 0;
                if (i12 != 0 && (accessibilityManager = this.f33184h0) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);
                    accessibilityEventObtain.setContentChangeTypes(i12);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.f33163X0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    D d10 = (D) arrayList.get(size);
                    if (d10.f33215a.getParent() == this && !d10.q() && (i10 = d10.f33230q) != -1) {
                        WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                        d10.f33215a.setImportantForAccessibility(i10);
                        d10.f33230q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        n nVar = this.f33139H;
        if (nVar != null) {
            nVar.getClass();
        }
        super.addFocusables(arrayList, i10, i11);
    }

    public final void b0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f33199u0) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f33199u0 = motionEvent.getPointerId(i10);
            int x10 = (int) (motionEvent.getX(i10) + 0.5f);
            this.f33205y0 = x10;
            this.f33201w0 = x10;
            int y10 = (int) (motionEvent.getY(i10) + 0.5f);
            this.f33206z0 = y10;
            this.f33203x0 = y10;
        }
    }

    public final void c0() {
        if (this.f33152Q0 || !this.f33159V) {
            return;
        }
        WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
        postOnAnimation(this.f33164Y0);
        this.f33152Q0 = true;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof o) && this.f33139H.t((o) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        n nVar = this.f33139H;
        if (nVar != null && nVar.r()) {
            return this.f33139H.x(this.f33143K0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        n nVar = this.f33139H;
        if (nVar != null && nVar.r()) {
            return this.f33139H.y(this.f33143K0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        n nVar = this.f33139H;
        if (nVar != null && nVar.r()) {
            return this.f33139H.z(this.f33143K0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        n nVar = this.f33139H;
        if (nVar != null && nVar.s()) {
            return this.f33139H.A(this.f33143K0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        n nVar = this.f33139H;
        if (nVar != null && nVar.s()) {
            return this.f33139H.B(this.f33143K0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        n nVar = this.f33139H;
        if (nVar != null && nVar.s()) {
            return this.f33139H.C(this.f33143K0);
        }
        return 0;
    }

    public final void d0() {
        boolean z10;
        boolean z11 = false;
        if (this.f33187j0) {
            C2957a c2957a = this.f33177e;
            c2957a.k(c2957a.f33373b);
            c2957a.k(c2957a.f33374c);
            c2957a.f33377f = 0;
            if (this.f33189k0) {
                this.f33139H.o0();
            }
        }
        if (this.f33197s0 == null || !this.f33139H.T0()) {
            this.f33177e.c();
        } else {
            this.f33177e.j();
        }
        boolean z12 = this.f33148N0 || this.f33149O0;
        boolean z13 = this.f33167a0 && this.f33197s0 != null && ((z10 = this.f33187j0) || z12 || this.f33139H.f33256f) && (!z10 || this.f33204y.f33238b);
        z zVar = this.f33143K0;
        zVar.f33312j = z13;
        if (z13 && z12 && !this.f33187j0 && this.f33197s0 != null && this.f33139H.T0()) {
            z11 = true;
        }
        zVar.f33313k = z11;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return getScrollingChildHelper().a(f10, f11, z10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return getScrollingChildHelper().b(f10, f11);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i10, i11, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return getScrollingChildHelper().d(i10, i11, i12, i13, iArr, 0, null);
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
        ArrayList<m> arrayList = this.f33151Q;
        int size = arrayList.size();
        boolean z11 = false;
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).h(canvas, this);
        }
        EdgeEffect edgeEffect = this.f33193o0;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z10 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f33183h ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f33193o0;
            z10 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f33194p0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f33183h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f33194p0;
            z10 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f33195q0;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f33183h ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f33195q0;
            z10 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f33196r0;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f33183h) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f33196r0;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z11 = true;
            }
            z10 |= z11;
            canvas.restoreToCount(iSave4);
        }
        if ((z10 || this.f33197s0 == null || arrayList.size() <= 0 || !this.f33197s0.g()) ? z10 : true) {
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        return super.drawChild(canvas, view, j10);
    }

    public final void e0(boolean z10) {
        this.f33189k0 = z10 | this.f33189k0;
        this.f33187j0 = true;
        int iH = this.f33179f.h();
        for (int i10 = 0; i10 < iH; i10++) {
            D dO = O(this.f33179f.g(i10));
            if (dO != null && !dO.q()) {
                dO.a(6);
            }
        }
        V();
        u uVar = this.f33172c;
        ArrayList<D> arrayList = uVar.f33282c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            D d10 = arrayList.get(i11);
            if (d10 != null) {
                d10.a(6);
                d10.a(1024);
            }
        }
        f fVar = RecyclerView.this.f33204y;
        if (fVar == null || !fVar.f33238b) {
            uVar.h();
        }
    }

    public final void f(D d10) {
        View view = d10.f33215a;
        boolean z10 = view.getParent() == this;
        this.f33172c.o(N(view));
        if (d10.l()) {
            this.f33179f.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z10) {
            this.f33179f.a(view, -1, true);
            return;
        }
        C2962f c2962f = this.f33179f;
        int iIndexOfChild = c2962f.f33404a.f33045a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            c2962f.f33405b.h(iIndexOfChild);
            c2962f.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public final void f0(D d10, k.b bVar) {
        d10.f33224j &= -8193;
        boolean z10 = this.f33143K0.f33310h;
        J j10 = this.f33181g;
        if (z10 && d10.m() && !d10.j() && !d10.q()) {
            j10.f33080b.i(L(d10), d10);
        }
        b0<D, J.a> b0Var = j10.f33079a;
        J.a aVarA = b0Var.get(d10);
        if (aVarA == null) {
            aVarA = J.a.a();
            b0Var.put(d10, aVarA);
        }
        aVarA.f33083b = bVar;
        aVarA.f33082a |= 4;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0163  */
    /* JADX WARN: Code duplicated, block: B:137:0x0193 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:138:0x0194  */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i10) {
        View viewI0;
        int i11;
        byte b10;
        boolean z10;
        this.f33139H.getClass();
        boolean z11 = true;
        boolean z12 = (this.f33204y == null || this.f33139H == null || T() || this.f33176d0) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        z zVar = this.f33143K0;
        u uVar = this.f33172c;
        if (z12 && (i10 == 2 || i10 == 1)) {
            if (this.f33139H.s()) {
                if (focusFinder.findNextFocus(this, view, i10 == 2 ? 130 : 33) == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (!z10 && this.f33139H.r()) {
                z10 = focusFinder.findNextFocus(this, view, (this.f33139H.U() == 1) ^ (i10 == 2) ? 66 : 17) == null;
            }
            if (z10) {
                p();
                if (F(view) != null) {
                    v0();
                    this.f33139H.i0(view, i10, uVar, zVar);
                    w0(false);
                }
                return null;
            }
            viewI0 = focusFinder.findNextFocus(this, view, i10);
            if (viewI0 == null) {
            }
            if (viewI0 != null) {
                z11 = false;
            } else {
                z11 = false;
            }
            if (z11) {
                return viewI0;
            }
            return super.focusSearch(view, i10);
        }
        View viewFindNextFocus = focusFinder.findNextFocus(this, view, i10);
        if (viewFindNextFocus == null && z12) {
            p();
            if (F(view) != null) {
                v0();
                viewI0 = this.f33139H.i0(view, i10, uVar, zVar);
                w0(false);
            }
            return null;
        }
        viewI0 = viewFindNextFocus;
        if (viewI0 == null && !viewI0.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i10);
            }
            m0(viewI0, null);
            return view;
        }
        if (viewI0 != null || viewI0 == this || viewI0 == view) {
            z11 = false;
        } else if (F(viewI0) == null) {
            z11 = false;
        } else if (view != null && F(view) != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            Rect rect = this.f33188k;
            rect.set(0, 0, width, height);
            int width2 = viewI0.getWidth();
            int height2 = viewI0.getHeight();
            Rect rect2 = this.l;
            rect2.set(0, 0, width2, height2);
            offsetDescendantRectToMyCoords(view, rect);
            offsetDescendantRectToMyCoords(viewI0, rect2);
            int i12 = this.f33139H.U() == 1 ? -1 : 1;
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
                                    throw new IllegalArgumentException(C1151a.c(this, sb2));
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
            return viewI0;
        }
        return super.focusSearch(view, i10);
    }

    public final void g(m mVar) {
        n nVar = this.f33139H;
        if (nVar != null) {
            nVar.o("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList<m> arrayList = this.f33151Q;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(mVar);
        V();
        requestLayout();
    }

    public final int g0(float f10, int i10) {
        float height = f10 / getHeight();
        float width = i10 / getWidth();
        EdgeEffect edgeEffect = this.f33193o0;
        float f11 = 0.0f;
        if (edgeEffect == null || B2.b.a(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f33195q0;
            if (edgeEffect2 != null && B2.b.a(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.f33195q0.onRelease();
                } else {
                    float fB = B2.b.b(this.f33195q0, width, height);
                    if (B2.b.a(this.f33195q0) == 0.0f) {
                        this.f33195q0.onRelease();
                    }
                    f11 = fB;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.f33193o0.onRelease();
            } else {
                float f12 = -B2.b.b(this.f33193o0, -width, 1.0f - height);
                if (B2.b.a(this.f33193o0) == 0.0f) {
                    this.f33193o0.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getWidth());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        n nVar = this.f33139H;
        if (nVar != null) {
            return nVar.F();
        }
        throw new IllegalStateException(C1151a.c(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        n nVar = this.f33139H;
        if (nVar != null) {
            return nVar.G(getContext(), attributeSet);
        }
        throw new IllegalStateException(C1151a.c(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public f getAdapter() {
        return this.f33204y;
    }

    @Override // android.view.View
    public int getBaseline() {
        n nVar = this.f33139H;
        if (nVar == null) {
            return super.getBaseline();
        }
        nVar.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i10, int i11) {
        return super.getChildDrawingOrder(i10, i11);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f33183h;
    }

    public androidx.recyclerview.widget.D getCompatAccessibilityDelegate() {
        return this.f33153R0;
    }

    public j getEdgeEffectFactory() {
        return this.f33192n0;
    }

    public k getItemAnimator() {
        return this.f33197s0;
    }

    public int getItemDecorationCount() {
        return this.f33151Q.size();
    }

    public n getLayoutManager() {
        return this.f33139H;
    }

    public int getMaxFlingVelocity() {
        return this.f33135D0;
    }

    public int getMinFlingVelocity() {
        return this.f33134C0;
    }

    public long getNanoTime() {
        if (f33128h1) {
            return System.nanoTime();
        }
        return 0L;
    }

    public q getOnFlingListener() {
        return this.f33133B0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f33138G0;
    }

    public t getRecycledViewPool() {
        return this.f33172c.d();
    }

    public int getScrollState() {
        return this.f33198t0;
    }

    public final void h(p pVar) {
        if (this.f33185i0 == null) {
            this.f33185i0 = new ArrayList();
        }
        this.f33185i0.add(pVar);
    }

    public final int h0(float f10, int i10) {
        float width = f10 / getWidth();
        float height = i10 / getHeight();
        EdgeEffect edgeEffect = this.f33194p0;
        float f11 = 0.0f;
        if (edgeEffect == null || B2.b.a(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f33196r0;
            if (edgeEffect2 != null && B2.b.a(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.f33196r0.onRelease();
                } else {
                    float fB = B2.b.b(this.f33196r0, height, 1.0f - width);
                    if (B2.b.a(this.f33196r0) == 0.0f) {
                        this.f33196r0.onRelease();
                    }
                    f11 = fB;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.f33194p0.onRelease();
            } else {
                float f12 = -B2.b.b(this.f33194p0, -height, width);
                if (B2.b.a(this.f33194p0) == 0.0f) {
                    this.f33194p0.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getHeight());
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(r rVar) {
        this.f33155T.add(rVar);
    }

    public final void i0(m mVar) {
        n nVar = this.f33139H;
        if (nVar != null) {
            nVar.o("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList<m> arrayList = this.f33151Q;
        arrayList.remove(mVar);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        V();
        requestLayout();
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f33159V;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f33176d0;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f82875d;
    }

    public final void j(s sVar) {
        if (this.f33147M0 == null) {
            this.f33147M0 = new ArrayList();
        }
        this.f33147M0.add(sVar);
    }

    public final void j0() {
        int itemDecorationCount = getItemDecorationCount();
        if (itemDecorationCount <= 0) {
            throw new IndexOutOfBoundsException(F9.c.a(itemDecorationCount, "0 is an invalid index for size "));
        }
        i0(Q(0));
    }

    public final void k(String str) {
        if (T()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException(C1151a.c(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        }
        if (this.f33191m0 > 0) {
            new IllegalStateException(C1151a.c(this, new StringBuilder("")));
        }
    }

    public final void k0(r rVar) {
        this.f33155T.remove(rVar);
        if (this.f33157U == rVar) {
            this.f33157U = null;
        }
    }

    public final void l0(s sVar) {
        ArrayList arrayList = this.f33147M0;
        if (arrayList != null) {
            arrayList.remove(sVar);
        }
    }

    public final void m() {
        int iH = this.f33179f.h();
        for (int i10 = 0; i10 < iH; i10++) {
            D dO = O(this.f33179f.g(i10));
            if (!dO.q()) {
                dO.f33218d = -1;
                dO.f33221g = -1;
            }
        }
        u uVar = this.f33172c;
        ArrayList<D> arrayList = uVar.f33282c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            D d10 = arrayList.get(i11);
            d10.f33218d = -1;
            d10.f33221g = -1;
        }
        ArrayList<D> arrayList2 = uVar.f33280a;
        int size2 = arrayList2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            D d11 = arrayList2.get(i12);
            d11.f33218d = -1;
            d11.f33221g = -1;
        }
        ArrayList<D> arrayList3 = uVar.f33281b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i13 = 0; i13 < size3; i13++) {
                D d12 = uVar.f33281b.get(i13);
                d12.f33218d = -1;
                d12.f33221g = -1;
            }
        }
    }

    public final void m0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f33188k;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof o) {
            o oVar = (o) layoutParams;
            if (!oVar.f33271c) {
                int i10 = rect.left;
                Rect rect2 = oVar.f33270b;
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
        this.f33139H.E0(this, view, this.f33188k, !this.f33167a0, view2 == null);
    }

    public final void n(int i10, int i11) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f33193o0;
        if (edgeEffect == null || edgeEffect.isFinished() || i10 <= 0) {
            zIsFinished = false;
        } else {
            this.f33193o0.onRelease();
            zIsFinished = this.f33193o0.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f33195q0;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i10 < 0) {
            this.f33195q0.onRelease();
            zIsFinished |= this.f33195q0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f33194p0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i11 > 0) {
            this.f33194p0.onRelease();
            zIsFinished |= this.f33194p0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f33196r0;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i11 < 0) {
            this.f33196r0.onRelease();
            zIsFinished |= this.f33196r0.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
            postInvalidateOnAnimation();
        }
    }

    public final void n0() {
        VelocityTracker velocityTracker = this.f33200v0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        x0(0);
        EdgeEffect edgeEffect = this.f33193o0;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f33193o0.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f33194p0;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f33194p0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f33195q0;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f33195q0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f33196r0;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f33196r0.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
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
    public final boolean o0(int i10, int i11, MotionEvent motionEvent, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z10;
        boolean z11;
        p();
        f fVar = this.f33204y;
        int[] iArr = this.f33162W0;
        if (fVar != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            p0(i10, i11, iArr);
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
        if (!this.f33151Q.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        w(i13, i14, i15, i16, this.f33158U0, i12, iArr);
        int i17 = iArr[0];
        int i18 = i15 - i17;
        int i19 = iArr[1];
        int i20 = i16 - i19;
        boolean z12 = (i17 == 0 && i19 == 0) ? false : true;
        int i21 = this.f33205y0;
        int[] iArr2 = this.f33158U0;
        int i22 = iArr2[0];
        this.f33205y0 = i21 - i22;
        int i23 = this.f33206z0;
        int i24 = iArr2[1];
        this.f33206z0 = i23 - i24;
        int[] iArr3 = this.f33160V0;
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
                    z();
                    z10 = true;
                    B2.b.b(this.f33193o0, (-f10) / getWidth(), 1.0f - (y10 / getHeight()));
                } else {
                    z10 = true;
                    if (f10 > 0.0f) {
                        A();
                        B2.b.b(this.f33195q0, f10 / getWidth(), y10 / getHeight());
                    } else {
                        z11 = false;
                    }
                    if (f11 < 0.0f) {
                        B();
                        B2.b.b(this.f33194p0, (-f11) / getHeight(), x10 / getWidth());
                    } else if (f11 > 0.0f) {
                        y();
                        B2.b.b(this.f33196r0, f11 / getHeight(), 1.0f - (x10 / getWidth()));
                    } else if (z11 || f10 != 0.0f || f11 != 0.0f) {
                        WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                        postInvalidateOnAnimation();
                    }
                    z11 = z10;
                    if (z11) {
                        WeakHashMap<View, Q> weakHashMap2 = p468x2.E.f82782a;
                        postInvalidateOnAnimation();
                    } else {
                        WeakHashMap<View, Q> weakHashMap3 = p468x2.E.f82782a;
                        postInvalidateOnAnimation();
                    }
                }
                z11 = z10;
                if (f11 < 0.0f) {
                    B();
                    B2.b.b(this.f33194p0, (-f11) / getHeight(), x10 / getWidth());
                } else if (f11 > 0.0f) {
                    y();
                    B2.b.b(this.f33196r0, f11 / getHeight(), 1.0f - (x10 / getWidth()));
                } else if (z11) {
                    WeakHashMap<View, Q> weakHashMap4 = p468x2.E.f82782a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap<View, Q> weakHashMap5 = p468x2.E.f82782a;
                    postInvalidateOnAnimation();
                }
                z11 = z10;
                if (z11) {
                    WeakHashMap<View, Q> weakHashMap6 = p468x2.E.f82782a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap<View, Q> weakHashMap7 = p468x2.E.f82782a;
                    postInvalidateOnAnimation();
                }
            }
            n(i10, i11);
        } else {
            z10 = true;
        }
        if (i13 != 0 || i14 != 0) {
            x(i13, i14);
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
        this.f33190l0 = 0;
        this.f33159V = true;
        this.f33167a0 = this.f33167a0 && !isLayoutRequested();
        this.f33172c.f();
        n nVar = this.f33139H;
        if (nVar != null) {
            nVar.f33257g = true;
            nVar.g0(this);
        }
        this.f33152Q0 = false;
        if (f33128h1) {
            ThreadLocal<androidx.recyclerview.widget.o> threadLocal = androidx.recyclerview.widget.o.f33515e;
            androidx.recyclerview.widget.o oVar = threadLocal.get();
            this.f33141I0 = oVar;
            if (oVar == null) {
                this.f33141I0 = new androidx.recyclerview.widget.o();
                WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                Display display = getDisplay();
                if (isInEditMode() || display == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = display.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                androidx.recyclerview.widget.o oVar2 = this.f33141I0;
                oVar2.f33519c = (long) (1.0E9f / refreshRate);
                threadLocal.set(oVar2);
            }
            this.f33141I0.f33517a.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        androidx.recyclerview.widget.o oVar;
        super.onDetachedFromWindow();
        k kVar = this.f33197s0;
        if (kVar != null) {
            kVar.f();
        }
        y0();
        int i10 = 0;
        this.f33159V = false;
        n nVar = this.f33139H;
        u uVar = this.f33172c;
        if (nVar != null) {
            nVar.f33257g = false;
            nVar.h0(this, uVar);
        }
        this.f33163X0.clear();
        removeCallbacks(this.f33164Y0);
        this.f33181g.getClass();
        while (J.a.f33081d.a() != null) {
        }
        int i11 = 0;
        while (true) {
            ArrayList<D> arrayList = uVar.f33282c;
            if (i11 >= arrayList.size()) {
                break;
            }
            F2.a.c(arrayList.get(i11).f33215a);
            i11++;
        }
        uVar.g(RecyclerView.this.f33204y, false);
        while (i10 < getChildCount()) {
            int i12 = i10 + 1;
            View childAt = getChildAt(i10);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            ArrayList<F2.b> arrayList2 = F2.a.h(childAt).f3703a;
            for (int iS = p042bi.o.s(arrayList2); -1 < iS; iS--) {
                arrayList2.get(iS).a();
            }
            i10 = i12;
        }
        if (!f33128h1 || (oVar = this.f33141I0) == null) {
            return;
        }
        oVar.f33517a.remove(this);
        this.f33141I0 = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList<m> arrayList = this.f33151Q;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).g(canvas, this, this.f33143K0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f10;
        float axisValue;
        if (this.f33139H != null && !this.f33176d0 && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f10 = this.f33139H.s() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f33139H.r() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f33139H.s()) {
                    f10 = -axisValue2;
                } else if (this.f33139H.r()) {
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
                int i10 = (int) (axisValue * this.f33136E0);
                int i11 = (int) (f10 * this.f33137F0);
                n nVar = this.f33139H;
                if (nVar != null && !this.f33176d0) {
                    int[] iArr = this.f33162W0;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    boolean zR = nVar.r();
                    boolean zS = this.f33139H.s();
                    int i12 = zS ? (zR ? 1 : 0) | 2 : zR ? 1 : 0;
                    float y10 = motionEvent.getY();
                    float x10 = motionEvent.getX();
                    int iG0 = i10 - g0(y10, i10);
                    int iH0 = i11 - h0(x10, i11);
                    getScrollingChildHelper().h(i12, 1);
                    if (v(zR ? iG0 : 0, zS ? iH0 : 0, 1, this.f33162W0, this.f33158U0)) {
                        iG0 -= iArr[0];
                        iH0 -= iArr[1];
                    }
                    o0(zR ? iG0 : 0, zS ? iH0 : 0, motionEvent, 1);
                    androidx.recyclerview.widget.o oVar = this.f33141I0;
                    if (oVar != null && (iG0 != 0 || iH0 != 0)) {
                        oVar.a(this, iG0, iH0);
                    }
                    x0(1);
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
        if (!this.f33176d0) {
            this.f33157U = null;
            if (G(motionEvent)) {
                n0();
                setScrollState(0);
                return true;
            }
            n nVar = this.f33139H;
            if (nVar != null) {
                boolean zR = nVar.r();
                boolean zS = this.f33139H.s();
                if (this.f33200v0 == null) {
                    this.f33200v0 = VelocityTracker.obtain();
                }
                this.f33200v0.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.f33178e0) {
                        this.f33178e0 = false;
                    }
                    this.f33199u0 = motionEvent.getPointerId(0);
                    int x10 = (int) (motionEvent.getX() + 0.5f);
                    this.f33205y0 = x10;
                    this.f33201w0 = x10;
                    int y10 = (int) (motionEvent.getY() + 0.5f);
                    this.f33206z0 = y10;
                    this.f33203x0 = y10;
                    EdgeEffect edgeEffect = this.f33193o0;
                    if (edgeEffect == null || B2.b.a(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
                        z10 = false;
                    } else {
                        B2.b.b(this.f33193o0, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                        z10 = true;
                    }
                    EdgeEffect edgeEffect2 = this.f33195q0;
                    boolean z12 = z10;
                    if (edgeEffect2 != null) {
                        z12 = z10;
                        if (B2.b.a(edgeEffect2) != 0.0f) {
                            z12 = z10;
                            if (!canScrollHorizontally(1)) {
                                B2.b.b(this.f33195q0, 0.0f, motionEvent.getY() / getHeight());
                                z12 = true;
                            }
                        }
                    }
                    EdgeEffect edgeEffect3 = this.f33194p0;
                    boolean z13 = z12;
                    if (edgeEffect3 != null) {
                        z13 = z12;
                        if (B2.b.a(edgeEffect3) != 0.0f) {
                            z13 = z12;
                            if (!canScrollVertically(-1)) {
                                B2.b.b(this.f33194p0, 0.0f, motionEvent.getX() / getWidth());
                                z13 = true;
                            }
                        }
                    }
                    EdgeEffect edgeEffect4 = this.f33196r0;
                    boolean z14 = z13;
                    if (edgeEffect4 != null) {
                        z14 = z13;
                        if (B2.b.a(edgeEffect4) != 0.0f) {
                            z14 = z13;
                            if (!canScrollVertically(1)) {
                                B2.b.b(this.f33196r0, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
                                z14 = true;
                            }
                        }
                    }
                    if (z14 || this.f33198t0 == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        x0(1);
                    }
                    int[] iArr = this.f33160V0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i10 = zR;
                    if (zS) {
                        i10 = (zR ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().h(i10, 0);
                } else if (actionMasked == 1) {
                    this.f33200v0.clear();
                    x0(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f33199u0);
                    if (iFindPointerIndex >= 0) {
                        int x11 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                        int y11 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                        if (this.f33198t0 != 1) {
                            int i11 = x11 - this.f33201w0;
                            int i12 = y11 - this.f33203x0;
                            if (!zR || Math.abs(i11) <= this.f33132A0) {
                                z11 = false;
                            } else {
                                this.f33205y0 = x11;
                                z11 = true;
                            }
                            if (zS && Math.abs(i12) > this.f33132A0) {
                                this.f33206z0 = y11;
                                z11 = true;
                            }
                            if (z11) {
                                setScrollState(1);
                            }
                        }
                    }
                } else if (actionMasked == 3) {
                    n0();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.f33199u0 = motionEvent.getPointerId(actionIndex);
                    int x12 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.f33205y0 = x12;
                    this.f33201w0 = x12;
                    int y12 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.f33206z0 = y12;
                    this.f33203x0 = y12;
                } else if (actionMasked == 6) {
                    b0(motionEvent);
                }
                if (this.f33198t0 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Trace.beginSection("RV OnLayout");
        s();
        Trace.endSection();
        this.f33167a0 = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        n nVar = this.f33139H;
        if (nVar == null) {
            q(i10, i11);
            return;
        }
        boolean Z10 = nVar.Z();
        boolean z10 = false;
        z zVar = this.f33143K0;
        if (Z10) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f33139H.f33252b.q(i10, i11);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z10 = true;
            }
            this.f33165Z0 = z10;
            if (z10 || this.f33204y == null) {
                return;
            }
            if (zVar.f33306d == 1) {
                t();
            }
            this.f33139H.K0(i10, i11);
            zVar.f33311i = true;
            u();
            this.f33139H.M0(i10, i11);
            if (this.f33139H.P0()) {
                this.f33139H.K0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED));
                zVar.f33311i = true;
                u();
                this.f33139H.M0(i10, i11);
            }
            this.f33168a1 = getMeasuredWidth();
            this.f33171b1 = getMeasuredHeight();
            return;
        }
        if (this.f33161W) {
            this.f33139H.f33252b.q(i10, i11);
            return;
        }
        if (this.f33182g0) {
            v0();
            Z();
            d0();
            a0(true);
            if (zVar.f33313k) {
                zVar.f33309g = true;
            } else {
                this.f33177e.c();
                zVar.f33309g = false;
            }
            this.f33182g0 = false;
            w0(false);
        } else if (zVar.f33313k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        f fVar = this.f33204y;
        if (fVar != null) {
            zVar.f33307e = fVar.d();
        } else {
            zVar.f33307e = 0;
        }
        v0();
        this.f33139H.f33252b.q(i10, i11);
        w0(false);
        zVar.f33309g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (T()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i10, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof x)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        x xVar = (x) parcelable;
        this.f33175d = xVar;
        super.onRestoreInstanceState(xVar.f4542a);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        x xVar = new x(super.onSaveInstanceState());
        x xVar2 = this.f33175d;
        if (xVar2 != null) {
            xVar.f33289c = xVar2.f33289c;
            return xVar;
        }
        n nVar = this.f33139H;
        if (nVar != null) {
            xVar.f33289c = nVar.w0();
            return xVar;
        }
        xVar.f33289c = null;
        return xVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 == i12 && i11 == i13) {
            return;
        }
        this.f33196r0 = null;
        this.f33194p0 = null;
        this.f33195q0 = null;
        this.f33193o0 = null;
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
        boolean zG;
        int iMax;
        int i10;
        boolean z10;
        if (!this.f33176d0 && !this.f33178e0) {
            r rVar = this.f33157U;
            if (rVar == null) {
                zG = motionEvent.getAction() == 0 ? false : G(motionEvent);
            } else {
                rVar.a(this, motionEvent);
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.f33157U = null;
                }
                zG = true;
            }
            if (zG) {
                n0();
                setScrollState(0);
                return true;
            }
            n nVar = this.f33139H;
            if (nVar != null) {
                boolean zR = nVar.r();
                boolean zS = this.f33139H.s();
                if (this.f33200v0 == null) {
                    this.f33200v0 = VelocityTracker.obtain();
                }
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr = this.f33160V0;
                if (actionMasked == 0) {
                    iArr[1] = 0;
                    iArr[0] = 0;
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.offsetLocation(iArr[0], iArr[1]);
                if (actionMasked != 0) {
                    if (actionMasked == 1) {
                        this.f33200v0.addMovement(motionEventObtain);
                        VelocityTracker velocityTracker = this.f33200v0;
                        int i11 = this.f33135D0;
                        velocityTracker.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, i11);
                        float f10 = zR ? -this.f33200v0.getXVelocity(this.f33199u0) : 0.0f;
                        float f11 = zS ? -this.f33200v0.getYVelocity(this.f33199u0) : 0.0f;
                        if (f10 == 0.0f && f11 == 0.0f) {
                            setScrollState(0);
                        } else {
                            int i12 = (int) f10;
                            int iMax2 = (int) f11;
                            n nVar2 = this.f33139H;
                            if (nVar2 == null || this.f33176d0) {
                                setScrollState(0);
                            } else {
                                int iR = nVar2.r();
                                boolean zS2 = this.f33139H.s();
                                int i13 = this.f33134C0;
                                if (iR == 0 || Math.abs(i12) < i13) {
                                    i12 = 0;
                                }
                                if (!zS2 || Math.abs(iMax2) < i13) {
                                    iMax2 = 0;
                                }
                                if (i12 == 0 && iMax2 == 0) {
                                    setScrollState(0);
                                } else {
                                    if (i12 == 0) {
                                        iMax = 0;
                                    } else {
                                        EdgeEffect edgeEffect = this.f33193o0;
                                        if (edgeEffect == null || B2.b.a(edgeEffect) == 0.0f) {
                                            EdgeEffect edgeEffect2 = this.f33195q0;
                                            if (edgeEffect2 == null || B2.b.a(edgeEffect2) == 0.0f) {
                                                iMax = 0;
                                            } else if (s0(this.f33195q0, i12, getWidth())) {
                                                this.f33195q0.onAbsorb(i12);
                                                i12 = 0;
                                            }
                                        } else {
                                            int i14 = -i12;
                                            if (s0(this.f33193o0, i14, getWidth())) {
                                                this.f33193o0.onAbsorb(i14);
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
                                        EdgeEffect edgeEffect3 = this.f33194p0;
                                        if (edgeEffect3 == null || B2.b.a(edgeEffect3) == 0.0f) {
                                            EdgeEffect edgeEffect4 = this.f33196r0;
                                            if (edgeEffect4 == null || B2.b.a(edgeEffect4) == 0.0f) {
                                                i10 = iMax2;
                                                iMax2 = 0;
                                            } else if (s0(this.f33196r0, iMax2, getHeight())) {
                                                this.f33196r0.onAbsorb(iMax2);
                                                iMax2 = 0;
                                            }
                                        } else {
                                            int i15 = -iMax2;
                                            if (s0(this.f33194p0, i15, getHeight())) {
                                                this.f33194p0.onAbsorb(i15);
                                                iMax2 = 0;
                                            }
                                        }
                                        i10 = 0;
                                    }
                                    C c10 = this.f33140H0;
                                    if (iMax != 0 || iMax2 != 0) {
                                        int i16 = -i11;
                                        iMax = Math.max(i16, Math.min(iMax, i11));
                                        iMax2 = Math.max(i16, Math.min(iMax2, i11));
                                        c10.a(iMax, iMax2);
                                    }
                                    if (i12 != 0 || i10 != 0) {
                                        float f12 = i12;
                                        float f13 = i10;
                                        if (dispatchNestedPreFling(f12, f13)) {
                                            setScrollState(0);
                                        } else {
                                            boolean z11 = iR != 0 || zS2;
                                            dispatchNestedFling(f12, f13, z11);
                                            q qVar = this.f33133B0;
                                            if (qVar == null || !qVar.a(i12, i10)) {
                                                if (z11) {
                                                    if (zS2) {
                                                        iR = (iR == true ? 1 : 0) | 2;
                                                    }
                                                    getScrollingChildHelper().h(iR, 1);
                                                    int i17 = -i11;
                                                    c10.a(Math.max(i17, Math.min(i12, i11)), Math.max(i17, Math.min(i10, i11)));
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
                        n0();
                    } else if (actionMasked == 2) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.f33199u0);
                        if (iFindPointerIndex >= 0) {
                            int x10 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                            int y10 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                            int iMax3 = this.f33205y0 - x10;
                            int iMax4 = this.f33206z0 - y10;
                            if (this.f33198t0 != 1) {
                                if (zR) {
                                    iMax3 = iMax3 > 0 ? Math.max(0, iMax3 - this.f33132A0) : Math.min(0, iMax3 + this.f33132A0);
                                    if (iMax3 != 0) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                } else {
                                    z10 = false;
                                }
                                if (zS) {
                                    iMax4 = iMax4 > 0 ? Math.max(0, iMax4 - this.f33132A0) : Math.min(0, iMax4 + this.f33132A0);
                                    if (iMax4 != 0) {
                                        z10 = true;
                                    }
                                }
                                if (z10) {
                                    setScrollState(1);
                                }
                            }
                            if (this.f33198t0 == 1) {
                                int[] iArr2 = this.f33162W0;
                                iArr2[0] = 0;
                                iArr2[1] = 0;
                                int iG0 = iMax3 - g0(motionEvent.getY(), iMax3);
                                int iH0 = iMax4 - h0(motionEvent.getX(), iMax4);
                                boolean zV = v(zR ? iG0 : 0, zS ? iH0 : 0, 0, this.f33162W0, this.f33158U0);
                                int[] iArr3 = this.f33158U0;
                                if (zV) {
                                    iG0 -= iArr2[0];
                                    iH0 -= iArr2[1];
                                    iArr[0] = iArr[0] + iArr3[0];
                                    iArr[1] = iArr[1] + iArr3[1];
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                }
                                int i18 = iG0;
                                int i19 = iH0;
                                this.f33205y0 = x10 - iArr3[0];
                                this.f33206z0 = y10 - iArr3[1];
                                if (o0(zR ? i18 : 0, zS ? i19 : 0, motionEvent, 0)) {
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                }
                                androidx.recyclerview.widget.o oVar = this.f33141I0;
                                if (oVar != null && (i18 != 0 || i19 != 0)) {
                                    oVar.a(this, i18, i19);
                                }
                            }
                        }
                    } else if (actionMasked == 3) {
                        n0();
                        setScrollState(0);
                    } else if (actionMasked == 5) {
                        this.f33199u0 = motionEvent.getPointerId(actionIndex);
                        int x11 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                        this.f33205y0 = x11;
                        this.f33201w0 = x11;
                        int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                        this.f33206z0 = y11;
                        this.f33203x0 = y11;
                    } else if (actionMasked == 6) {
                        b0(motionEvent);
                    }
                    motionEventObtain.recycle();
                    return true;
                }
                this.f33199u0 = motionEvent.getPointerId(0);
                int x12 = (int) (motionEvent.getX() + 0.5f);
                this.f33205y0 = x12;
                this.f33201w0 = x12;
                int y12 = (int) (motionEvent.getY() + 0.5f);
                this.f33206z0 = y12;
                this.f33203x0 = y12;
                int i20 = zR;
                if (zS) {
                    i20 = (zR ? 1 : 0) | 2;
                }
                getScrollingChildHelper().h(i20, 0);
                this.f33200v0.addMovement(motionEventObtain);
                motionEventObtain.recycle();
                return true;
            }
        }
        return false;
    }

    public final void p() {
        if (!this.f33167a0 || this.f33187j0) {
            Trace.beginSection("RV FullInvalidate");
            s();
            Trace.endSection();
            return;
        }
        if (this.f33177e.g()) {
            C2957a c2957a = this.f33177e;
            int i10 = c2957a.f33377f;
            if ((i10 & 4) == 0 || (i10 & 11) != 0) {
                if (c2957a.g()) {
                    Trace.beginSection("RV FullInvalidate");
                    s();
                    Trace.endSection();
                    return;
                }
                return;
            }
            Trace.beginSection("RV PartialInvalidate");
            v0();
            Z();
            this.f33177e.j();
            if (!this.f33173c0) {
                int iE = this.f33179f.e();
                for (int i11 = 0; i11 < iE; i11++) {
                    D dO = O(this.f33179f.d(i11));
                    if (dO != null && !dO.q() && dO.m()) {
                        s();
                    }
                }
                this.f33177e.b();
            }
            w0(true);
            a0(true);
            Trace.endSection();
        }
    }

    public final void p0(int i10, int i11, int[] iArr) {
        D d10;
        v0();
        Z();
        Trace.beginSection("RV Scroll");
        z zVar = this.f33143K0;
        D(zVar);
        u uVar = this.f33172c;
        int iG0 = i10 != 0 ? this.f33139H.G0(i10, uVar, zVar) : 0;
        int iI0 = i11 != 0 ? this.f33139H.I0(i11, uVar, zVar) : 0;
        Trace.endSection();
        int iE = this.f33179f.e();
        for (int i12 = 0; i12 < iE; i12++) {
            View viewD = this.f33179f.d(i12);
            D dN = N(viewD);
            if (dN != null && (d10 = dN.f33223i) != null) {
                int left = viewD.getLeft();
                int top = viewD.getTop();
                View view = d10.f33215a;
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        a0(true);
        w0(false);
        if (iArr != null) {
            iArr[0] = iG0;
            iArr[1] = iI0;
        }
    }

    public final void q(int i10, int i11) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
        setMeasuredDimension(n.u(i10, paddingRight, getMinimumWidth()), n.u(i11, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void q0(int i10) {
        if (this.f33176d0) {
            return;
        }
        y0();
        n nVar = this.f33139H;
        if (nVar == null) {
            return;
        }
        nVar.H0(i10);
        awakenScrollBars();
    }

    public final void r(View view) {
        D dO = O(view);
        Y(view);
        f fVar = this.f33204y;
        if (fVar != null && dO != null) {
            fVar.r(dO);
        }
        ArrayList arrayList = this.f33185i0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((p) this.f33185i0.get(size)).b(view);
            }
        }
    }

    public final void r0(f<?> fVar, boolean z10, boolean z11) {
        f fVar2 = this.f33204y;
        w wVar = this.f33169b;
        if (fVar2 != null) {
            fVar2.v(wVar);
            this.f33204y.o(this);
        }
        u uVar = this.f33172c;
        if (!z10 || z11) {
            k kVar = this.f33197s0;
            if (kVar != null) {
                kVar.f();
            }
            n nVar = this.f33139H;
            if (nVar != null) {
                nVar.A0(uVar);
                this.f33139H.B0(uVar);
            }
            uVar.b();
        }
        C2957a c2957a = this.f33177e;
        c2957a.k(c2957a.f33373b);
        c2957a.k(c2957a.f33374c);
        c2957a.f33377f = 0;
        f<?> fVar3 = this.f33204y;
        this.f33204y = fVar;
        if (fVar != null) {
            fVar.t(wVar);
            fVar.k(this);
        }
        n nVar2 = this.f33139H;
        if (nVar2 != null) {
            nVar2.f0(this.f33204y);
        }
        f fVar4 = this.f33204y;
        uVar.b();
        uVar.g(fVar3, true);
        t tVarD = uVar.d();
        if (fVar3 != null) {
            tVarD.f33274b--;
        }
        if (!z10 && tVarD.f33274b == 0) {
            tVarD.a();
        }
        if (fVar4 != null) {
            tVarD.f33274b++;
        } else {
            tVarD.getClass();
        }
        uVar.f();
        this.f33143K0.f33308f = true;
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z10) {
        D dO = O(view);
        if (dO != null) {
            if (dO.l()) {
                dO.f33224j &= -257;
            } else if (!dO.q()) {
                StringBuilder sb2 = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb2.append(dO);
                throw new IllegalArgumentException(C1151a.c(this, sb2));
            }
        }
        view.clearAnimation();
        r(view);
        super.removeDetachedView(view, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        y yVar = this.f33139H.f33255e;
        if ((yVar == null || !yVar.f33294e) && !T() && view2 != null) {
            m0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        return this.f33139H.E0(this, view, rect, z10, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        ArrayList<r> arrayList = this.f33155T;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).e(z10);
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f33170b0 != 0 || this.f33176d0) {
            this.f33173c0 = true;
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
    public final void s() {
        int i10;
        long j10;
        D d10;
        int i11;
        int iB;
        int i12;
        int iMin;
        D dJ;
        View view;
        D dJ2;
        View view2;
        int i13;
        View viewFindViewById;
        ArrayList arrayList;
        View view3;
        boolean z10;
        k.b bVar;
        ?? r10;
        boolean zM;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        if (this.f33204y == null || this.f33139H == null) {
            return;
        }
        z zVar = this.f33143K0;
        boolean z11 = false;
        zVar.f33311i = false;
        int i19 = 1;
        boolean z12 = this.f33165Z0 && !(this.f33168a1 == getWidth() && this.f33171b1 == getHeight());
        this.f33168a1 = 0;
        this.f33171b1 = 0;
        this.f33165Z0 = false;
        if (zVar.f33306d == 1) {
            t();
            this.f33139H.J0(this);
            u();
        } else {
            C2957a c2957a = this.f33177e;
            if ((c2957a.f33374c.isEmpty() || c2957a.f33373b.isEmpty()) && !z12 && this.f33139H.f33249H == getWidth() && this.f33139H.f33250L == getHeight()) {
                this.f33139H.J0(this);
            } else {
                this.f33139H.J0(this);
                u();
            }
        }
        zVar.a(4);
        v0();
        Z();
        zVar.f33306d = 1;
        boolean z13 = zVar.f33312j;
        u uVar = this.f33172c;
        J j11 = this.f33181g;
        if (z13) {
            int iE = this.f33179f.e() - 1;
            while (iE >= 0) {
                D dO = O(this.f33179f.d(iE));
                if (dO.q()) {
                    i16 = i19;
                } else {
                    long jL = L(dO);
                    this.f33197s0.getClass();
                    k.b bVar2 = new k.b();
                    bVar2.a(dO);
                    D dB = j11.f33080b.b(jL);
                    if (dB == null || dB.q()) {
                        i16 = i19;
                        j11.a(dO, bVar2);
                    } else {
                        b0<D, J.a> b0Var = j11.f33079a;
                        J.a aVar = b0Var.get(dB);
                        int i20 = (aVar == null || (aVar.f33082a & i19) == 0) ? 0 : i19;
                        J.a aVar2 = b0Var.get(dO);
                        int i21 = (aVar2 == null || (aVar2.f33082a & i19) == 0) ? 0 : i19;
                        if (i20 == 0 || dB != dO) {
                            i16 = i19;
                            k.b bVarB = j11.b(dB, 4);
                            j11.a(dO, bVar2);
                            k.b bVarB2 = j11.b(dO, 8);
                            if (bVarB == null) {
                                int iE2 = this.f33179f.e();
                                for (int i22 = 0; i22 < iE2; i22++) {
                                    D dO2 = O(this.f33179f.d(i22));
                                    if (dO2 != dO && L(dO2) == jL) {
                                        f fVar = this.f33204y;
                                        if (fVar == null || !fVar.f33238b) {
                                            StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                            sb2.append(dO2);
                                            sb2.append(" \n View Holder 2:");
                                            sb2.append(dO);
                                            throw new IllegalStateException(C1151a.c(this, sb2));
                                        }
                                        StringBuilder sb3 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                        sb3.append(dO2);
                                        sb3.append(" \n View Holder 2:");
                                        sb3.append(dO);
                                        throw new IllegalStateException(C1151a.c(this, sb3));
                                    }
                                }
                                Objects.toString(dB);
                                Objects.toString(dO);
                                C();
                            } else {
                                dB.p(false);
                                if (i20 != 0) {
                                    f(dB);
                                }
                                if (dB != dO) {
                                    if (i21 != 0) {
                                        f(dO);
                                    }
                                    dB.f33222h = dO;
                                    f(dB);
                                    uVar.o(dB);
                                    dO.p(false);
                                    dO.f33223i = dB;
                                }
                                F f10 = (F) this.f33197s0;
                                f10.getClass();
                                int i23 = bVarB.f33246a;
                                int i24 = bVarB.f33247b;
                                if (dO.q()) {
                                    int i25 = bVarB.f33246a;
                                    i18 = bVarB.f33247b;
                                    i17 = i25;
                                } else {
                                    i17 = bVarB2.f33246a;
                                    i18 = bVarB2.f33247b;
                                }
                                if (f10.l(dB, dO, i23, i24, i17, i18)) {
                                    c0();
                                }
                            }
                        } else {
                            j11.a(dO, bVar2);
                            i16 = i19;
                        }
                    }
                }
                iE--;
                i19 = i16;
            }
            i10 = i19;
            b0<D, J.a> b0Var2 = j11.f33079a;
            int i26 = b0Var2.f3590c - 1;
            while (i26 >= 0) {
                D dH = b0Var2.h(i26);
                J.a aVarJ = b0Var2.j(i26);
                int i27 = aVarJ.f33082a;
                int i28 = i27 & 3;
                C2956d c2956d = this.f33174c1;
                if (i28 == 3) {
                    RecyclerView recyclerView = RecyclerView.this;
                    n nVar = recyclerView.f33139H;
                    View view4 = dH.f33215a;
                    nVar.D0(view4);
                    recyclerView.f33172c.j(view4);
                    r10 = z11;
                } else if ((i27 & 1) != 0) {
                    k.b bVar3 = aVarJ.f33083b;
                    if (bVar3 == null) {
                        RecyclerView recyclerView2 = RecyclerView.this;
                        n nVar2 = recyclerView2.f33139H;
                        View view5 = dH.f33215a;
                        nVar2.D0(view5);
                        recyclerView2.f33172c.j(view5);
                        r10 = z11;
                    } else {
                        c2956d.b(dH, bVar3, aVarJ.f33084c);
                        r10 = z11;
                    }
                } else if ((i27 & 14) == 14) {
                    c2956d.a(dH, aVarJ.f33083b, aVarJ.f33084c);
                    r10 = z11;
                } else {
                    if ((i27 & 12) == 12) {
                        k.b bVar4 = aVarJ.f33083b;
                        k.b bVar5 = aVarJ.f33084c;
                        c2956d.getClass();
                        dH.p(z11);
                        RecyclerView recyclerView3 = RecyclerView.this;
                        if (recyclerView3.f33187j0) {
                            F f11 = (F) recyclerView3.f33197s0;
                            f11.getClass();
                            int i29 = bVar4.f33246a;
                            int i30 = bVar4.f33247b;
                            if (dH.q()) {
                                i14 = bVar4.f33246a;
                                i15 = bVar4.f33247b;
                            } else {
                                int i31 = bVar5.f33246a;
                                int i32 = bVar5.f33247b;
                                i14 = i31;
                                i15 = i32;
                            }
                            if (f11.l(dH, dH, i29, i30, i14, i15)) {
                                recyclerView3.c0();
                            }
                        } else {
                            F f12 = (F) recyclerView3.f33197s0;
                            f12.getClass();
                            int i33 = bVar4.f33246a;
                            int i34 = bVar5.f33246a;
                            if (i33 == i34 && bVar4.f33247b == bVar5.f33247b) {
                                f12.c(dH);
                                zM = false;
                            } else {
                                zM = f12.m(dH, i33, bVar4.f33247b, i34, bVar5.f33247b);
                            }
                            if (zM) {
                                recyclerView3.c0();
                            }
                        }
                        r10 = 0;
                    } else {
                        if ((i27 & 4) != 0) {
                            bVar = null;
                            c2956d.b(dH, aVarJ.f33083b, null);
                        } else {
                            bVar = null;
                            if ((i27 & 8) != 0) {
                                c2956d.a(dH, aVarJ.f33083b, aVarJ.f33084c);
                            }
                        }
                        r10 = 0;
                    }
                    aVarJ.f33082a = r10;
                    aVarJ.f33083b = bVar;
                    aVarJ.f33084c = bVar;
                    J.a.f33081d.b(aVarJ);
                    i26--;
                    z11 = false;
                }
                bVar = null;
                aVarJ.f33082a = r10;
                aVarJ.f33083b = bVar;
                aVarJ.f33084c = bVar;
                J.a.f33081d.b(aVarJ);
                i26--;
                z11 = false;
            }
        } else {
            i10 = 1;
        }
        View view6 = null;
        this.f33139H.B0(uVar);
        zVar.f33304b = zVar.f33307e;
        this.f33187j0 = false;
        this.f33189k0 = false;
        zVar.f33312j = false;
        zVar.f33313k = false;
        this.f33139H.f33256f = false;
        ArrayList<D> arrayList2 = uVar.f33281b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        n nVar3 = this.f33139H;
        if (nVar3.l) {
            nVar3.f33260k = 0;
            nVar3.l = false;
            uVar.p();
        }
        this.f33139H.u0(zVar);
        ?? r11 = i10;
        a0(r11);
        w0(false);
        j11.f33079a.clear();
        j11.f33080b.a();
        int[] iArr = this.f33154S0;
        int i35 = iArr[0];
        int i36 = iArr[r11 == true ? 1 : 0];
        H(iArr);
        if ((iArr[0] == i35 && iArr[r11 == true ? 1 : 0] == i36) ? false : true) {
            x(0, 0);
        }
        if (this.f33138G0 && this.f33204y != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                j10 = zVar.f33314m;
                if (j10 == -1) {
                    d10 = null;
                } else {
                    d10 = null;
                }
                if (d10 != null) {
                    arrayList = this.f33179f.f33406c;
                    view3 = d10.f33215a;
                    if (!arrayList.contains(view3)) {
                        if (this.f33179f.e() > 0) {
                            int i37 = zVar.l;
                            if (i37 != -1) {
                            }
                            iB = zVar.b();
                            i12 = i11;
                            while (true) {
                                if (i12 < iB) {
                                    dJ2 = J(i12);
                                    if (dJ2 != null) {
                                        view2 = dJ2.f33215a;
                                        if (view2.hasFocusable()) {
                                            view6 = view2;
                                        } else {
                                            i12++;
                                        }
                                    }
                                }
                                for (iMin = Math.min(iB, i11) - 1; iMin >= 0; iMin--) {
                                    dJ = J(iMin);
                                    if (dJ == null) {
                                        break;
                                        break;
                                    }
                                    view = dJ.f33215a;
                                    if (view.hasFocusable()) {
                                        view6 = view;
                                        break;
                                    }
                                }
                            }
                        }
                    } else if (this.f33179f.e() > 0) {
                        int i38 = zVar.l;
                        if (i38 != -1) {
                        }
                        iB = zVar.b();
                        i12 = i11;
                        while (true) {
                            if (i12 < iB) {
                                dJ2 = J(i12);
                                if (dJ2 != null) {
                                    view2 = dJ2.f33215a;
                                    if (view2.hasFocusable()) {
                                        view6 = view2;
                                    } else {
                                        i12++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                dJ = J(iMin);
                                if (dJ == null) {
                                    break;
                                    break;
                                }
                                view = dJ.f33215a;
                                if (view.hasFocusable()) {
                                    view6 = view;
                                    break;
                                }
                            }
                        }
                    }
                } else if (this.f33179f.e() > 0) {
                    int i39 = zVar.l;
                    if (i39 != -1) {
                    }
                    iB = zVar.b();
                    i12 = i11;
                    while (true) {
                        if (i12 < iB) {
                            dJ2 = J(i12);
                            if (dJ2 != null) {
                                view2 = dJ2.f33215a;
                                if (view2.hasFocusable()) {
                                    view6 = view2;
                                } else {
                                    i12++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            dJ = J(iMin);
                            if (dJ == null) {
                                break;
                                break;
                            }
                            view = dJ.f33215a;
                            if (view.hasFocusable()) {
                                view6 = view;
                                break;
                            }
                        }
                    }
                }
                if (view6 != null) {
                    i13 = zVar.f33315n;
                    if (i13 != -1) {
                        view6 = viewFindViewById;
                    }
                    view6.requestFocus();
                }
            } else if (this.f33179f.f33406c.contains(getFocusedChild())) {
                j10 = zVar.f33314m;
                if (j10 == -1 && (z10 = this.f33204y.f33238b) && z10) {
                    int iH = this.f33179f.h();
                    d10 = null;
                    for (int i40 = 0; i40 < iH; i40++) {
                        D dO3 = O(this.f33179f.g(i40));
                        if (dO3 != null && !dO3.j() && dO3.f33219e == j10) {
                            if (!this.f33179f.f33406c.contains(dO3.f33215a)) {
                                d10 = dO3;
                                break;
                            }
                            d10 = dO3;
                        }
                    }
                } else {
                    d10 = null;
                }
                if (d10 != null) {
                    arrayList = this.f33179f.f33406c;
                    view3 = d10.f33215a;
                    if (!arrayList.contains(view3) && view3.hasFocusable()) {
                        view6 = view3;
                    } else if (this.f33179f.e() > 0) {
                        int i310 = zVar.l;
                        i11 = i310 != -1 ? i310 : 0;
                        iB = zVar.b();
                        i12 = i11;
                        while (true) {
                            if (i12 < iB) {
                                dJ2 = J(i12);
                                if (dJ2 != null) {
                                    view2 = dJ2.f33215a;
                                    if (view2.hasFocusable()) {
                                        view6 = view2;
                                    } else {
                                        i12++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                dJ = J(iMin);
                                if (dJ == null) {
                                    break;
                                }
                                view = dJ.f33215a;
                                if (view.hasFocusable()) {
                                    view6 = view;
                                    break;
                                }
                            }
                        }
                    }
                } else if (this.f33179f.e() > 0) {
                    int i311 = zVar.l;
                    if (i311 != -1) {
                    }
                    iB = zVar.b();
                    i12 = i11;
                    while (true) {
                        if (i12 < iB) {
                            dJ2 = J(i12);
                            if (dJ2 != null) {
                                view2 = dJ2.f33215a;
                                if (view2.hasFocusable()) {
                                    view6 = view2;
                                } else {
                                    i12++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            dJ = J(iMin);
                            if (dJ == null) {
                                break;
                                break;
                            }
                            view = dJ.f33215a;
                            if (view.hasFocusable()) {
                                view6 = view;
                                break;
                            }
                        }
                    }
                }
                if (view6 != null) {
                    i13 = zVar.f33315n;
                    if (i13 != -1 && (viewFindViewById = view6.findViewById(i13)) != null && viewFindViewById.isFocusable()) {
                        view6 = viewFindViewById;
                    }
                    view6.requestFocus();
                }
            }
        }
        zVar.f33314m = -1L;
        zVar.l = -1;
        zVar.f33315n = -1;
    }

    public final boolean s0(EdgeEffect edgeEffect, int i10, int i11) {
        if (i10 > 0) {
            return true;
        }
        float fA = B2.b.a(edgeEffect) * i11;
        float fAbs = Math.abs(-i10) * 0.35f;
        float f10 = this.f33166a * 0.015f;
        double dLog = Math.log(fAbs / f10);
        double d10 = f33125e1;
        return ((float) (Math.exp((d10 / (d10 - 1.0d)) * dLog) * ((double) f10))) < fA;
    }

    @Override // android.view.View
    public final void scrollBy(int i10, int i11) {
        n nVar = this.f33139H;
        if (nVar == null || this.f33176d0) {
            return;
        }
        boolean zR = nVar.r();
        boolean zS = this.f33139H.s();
        if (zR || zS) {
            if (!zR) {
                i10 = 0;
            }
            if (!zS) {
                i11 = 0;
            }
            o0(i10, i11, null, 0);
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!T()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.f33180f0 |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.D d10) {
        this.f33153R0 = d10;
        p468x2.E.k(this, d10);
    }

    public void setAdapter(f fVar) {
        setLayoutFrozen(false);
        r0(fVar, false, true);
        e0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(i iVar) {
        if (iVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(iVar != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z10) {
        if (z10 != this.f33183h) {
            this.f33196r0 = null;
            this.f33194p0 = null;
            this.f33195q0 = null;
            this.f33193o0 = null;
        }
        this.f33183h = z10;
        super.setClipToPadding(z10);
        if (this.f33167a0) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(j jVar) {
        jVar.getClass();
        this.f33192n0 = jVar;
        this.f33196r0 = null;
        this.f33194p0 = null;
        this.f33195q0 = null;
        this.f33193o0 = null;
    }

    public void setHasFixedSize(boolean z10) {
        this.f33161W = z10;
    }

    public void setItemAnimator(k kVar) {
        k kVar2 = this.f33197s0;
        if (kVar2 != null) {
            kVar2.f();
            this.f33197s0.f33240a = null;
        }
        this.f33197s0 = kVar;
        if (kVar != null) {
            kVar.f33240a = this.f33150P0;
        }
    }

    public void setItemViewCacheSize(int i10) {
        u uVar = this.f33172c;
        uVar.f33284e = i10;
        uVar.p();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z10) {
        suppressLayout(z10);
    }

    public void setLayoutManager(n nVar) {
        RecyclerView recyclerView;
        if (nVar == this.f33139H) {
            return;
        }
        y0();
        n nVar2 = this.f33139H;
        u uVar = this.f33172c;
        if (nVar2 != null) {
            k kVar = this.f33197s0;
            if (kVar != null) {
                kVar.f();
            }
            this.f33139H.A0(uVar);
            this.f33139H.B0(uVar);
            uVar.b();
            if (this.f33159V) {
                n nVar3 = this.f33139H;
                nVar3.f33257g = false;
                nVar3.h0(this, uVar);
            }
            this.f33139H.N0(null);
            this.f33139H = null;
        } else {
            uVar.b();
        }
        C2962f c2962f = this.f33179f;
        c2962f.f33405b.g();
        ArrayList arrayList = c2962f.f33406c;
        int size = arrayList.size() - 1;
        while (true) {
            recyclerView = c2962f.f33404a.f33045a;
            if (size < 0) {
                break;
            }
            D dO = O((View) arrayList.get(size));
            if (dO != null) {
                int i10 = dO.f33229p;
                if (recyclerView.T()) {
                    dO.f33230q = i10;
                    recyclerView.f33163X0.add(dO);
                } else {
                    WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                    dO.f33215a.setImportantForAccessibility(i10);
                }
                dO.f33229p = 0;
            }
            arrayList.remove(size);
            size--;
        }
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = recyclerView.getChildAt(i11);
            recyclerView.r(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.f33139H = nVar;
        if (nVar != null) {
            if (nVar.f33252b != null) {
                StringBuilder sb2 = new StringBuilder("LayoutManager ");
                sb2.append(nVar);
                sb2.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(C1151a.c(nVar.f33252b, sb2));
            }
            nVar.N0(this);
            if (this.f33159V) {
                n nVar4 = this.f33139H;
                nVar4.f33257g = true;
                nVar4.g0(this);
            }
        }
        uVar.p();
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
        getScrollingChildHelper().g(z10);
    }

    public void setOnFlingListener(q qVar) {
        this.f33133B0 = qVar;
    }

    @Deprecated
    public void setOnScrollListener(s sVar) {
        this.f33145L0 = sVar;
    }

    public void setPreserveFocusAfterLayout(boolean z10) {
        this.f33138G0 = z10;
    }

    public void setRecycledViewPool(t tVar) {
        u uVar = this.f33172c;
        RecyclerView recyclerView = RecyclerView.this;
        uVar.g(recyclerView.f33204y, false);
        t tVar2 = uVar.f33286g;
        if (tVar2 != null) {
            tVar2.f33274b--;
        }
        uVar.f33286g = tVar;
        if (tVar != null && recyclerView.getAdapter() != null) {
            uVar.f33286g.f33274b++;
        }
        uVar.f();
    }

    @Deprecated
    public void setRecyclerListener(v vVar) {
        this.f33144L = vVar;
    }

    public void setScrollState(int i10) {
        y yVar;
        if (i10 == this.f33198t0) {
            return;
        }
        this.f33198t0 = i10;
        if (i10 != 2) {
            C c10 = this.f33140H0;
            RecyclerView.this.removeCallbacks(c10);
            c10.f33209c.abortAnimation();
            n nVar = this.f33139H;
            if (nVar != null && (yVar = nVar.f33255e) != null) {
                yVar.f();
            }
        }
        n nVar2 = this.f33139H;
        if (nVar2 != null) {
            nVar2.x0(i10);
        }
        s sVar = this.f33145L0;
        if (sVar != null) {
            sVar.a(this, i10);
        }
        ArrayList arrayList = this.f33147M0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((s) this.f33147M0.get(size)).a(this, i10);
            }
        }
    }

    public void setScrollingTouchSlop(int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i10 != 1) {
            this.f33132A0 = viewConfiguration.getScaledTouchSlop();
        } else {
            this.f33132A0 = viewConfiguration.getScaledPagingTouchSlop();
        }
    }

    public void setViewCacheExtension(B b10) {
        this.f33172c.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i10) {
        return getScrollingChildHelper().h(i10, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().i(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z10) {
        if (z10 != this.f33176d0) {
            k("Do not suppressLayout in layout or scroll");
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f33176d0 = true;
                this.f33178e0 = true;
                y0();
                return;
            }
            this.f33176d0 = false;
            if (this.f33173c0 && this.f33139H != null && this.f33204y != null) {
                requestLayout();
            }
            this.f33173c0 = false;
        }
    }

    public final void t() {
        J.a aVar;
        View viewF;
        z zVar = this.f33143K0;
        zVar.a(1);
        D(zVar);
        zVar.f33311i = false;
        v0();
        J j10 = this.f33181g;
        j10.f33079a.clear();
        C1112u<D> c1112u = j10.f33080b;
        c1112u.a();
        Z();
        d0();
        D dN = null;
        View focusedChild = (this.f33138G0 && hasFocus() && this.f33204y != null) ? getFocusedChild() : null;
        if (focusedChild != null && (viewF = F(focusedChild)) != null) {
            dN = N(viewF);
        }
        if (dN == null) {
            zVar.f33314m = -1L;
            zVar.l = -1;
            zVar.f33315n = -1;
        } else {
            zVar.f33314m = this.f33204y.f33238b ? dN.f33219e : -1L;
            zVar.l = this.f33187j0 ? -1 : dN.j() ? dN.f33218d : dN.b();
            View focusedChild2 = dN.f33215a;
            int id2 = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id2 = focusedChild2.getId();
                }
            }
            zVar.f33315n = id2;
        }
        zVar.f33310h = zVar.f33312j && this.f33149O0;
        this.f33149O0 = false;
        this.f33148N0 = false;
        zVar.f33309g = zVar.f33313k;
        zVar.f33307e = this.f33204y.d();
        H(this.f33154S0);
        boolean z10 = zVar.f33312j;
        b0<D, J.a> b0Var = j10.f33079a;
        if (z10) {
            int iE = this.f33179f.e();
            for (int i10 = 0; i10 < iE; i10++) {
                D dO = O(this.f33179f.d(i10));
                if (!dO.q() && (!dO.h() || this.f33204y.f33238b)) {
                    k kVar = this.f33197s0;
                    k.a(dO);
                    dO.e();
                    kVar.getClass();
                    k.b bVar = new k.b();
                    bVar.a(dO);
                    J.a aVarA = b0Var.get(dO);
                    if (aVarA == null) {
                        aVarA = J.a.a();
                        b0Var.put(dO, aVarA);
                    }
                    aVarA.f33083b = bVar;
                    aVarA.f33082a |= 4;
                    if (zVar.f33310h && dO.m() && !dO.j() && !dO.q() && !dO.h()) {
                        c1112u.i(L(dO), dO);
                    }
                }
            }
        }
        if (zVar.f33313k) {
            int iH = this.f33179f.h();
            for (int i11 = 0; i11 < iH; i11++) {
                D dO2 = O(this.f33179f.g(i11));
                if (!dO2.q() && dO2.f33218d == -1) {
                    dO2.f33218d = dO2.f33217c;
                }
            }
            boolean z11 = zVar.f33308f;
            zVar.f33308f = false;
            this.f33139H.t0(this.f33172c, zVar);
            zVar.f33308f = z11;
            for (int i12 = 0; i12 < this.f33179f.e(); i12++) {
                D dO3 = O(this.f33179f.d(i12));
                if (!dO3.q() && ((aVar = b0Var.get(dO3)) == null || (aVar.f33082a & 4) == 0)) {
                    k.a(dO3);
                    boolean z12 = (dO3.f33224j & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0;
                    k kVar2 = this.f33197s0;
                    dO3.e();
                    kVar2.getClass();
                    k.b bVar2 = new k.b();
                    bVar2.a(dO3);
                    if (z12) {
                        f0(dO3, bVar2);
                    } else {
                        J.a aVarA2 = b0Var.get(dO3);
                        if (aVarA2 == null) {
                            aVarA2 = J.a.a();
                            b0Var.put(dO3, aVarA2);
                        }
                        aVarA2.f33082a |= 2;
                        aVarA2.f33083b = bVar2;
                    }
                }
            }
            m();
        } else {
            m();
        }
        a0(true);
        w0(false);
        zVar.f33306d = 2;
    }

    public final void t0(int i10, int i11, boolean z10) {
        n nVar = this.f33139H;
        if (nVar == null || this.f33176d0) {
            return;
        }
        if (!nVar.r()) {
            i10 = 0;
        }
        if (!this.f33139H.s()) {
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
            getScrollingChildHelper().h(i12, 1);
        }
        this.f33140H0.c(i10, i11, Integer.MIN_VALUE, null);
    }

    public final void u() {
        v0();
        Z();
        z zVar = this.f33143K0;
        zVar.a(6);
        this.f33177e.c();
        zVar.f33307e = this.f33204y.d();
        zVar.f33305c = 0;
        if (this.f33175d != null) {
            f fVar = this.f33204y;
            fVar.getClass();
            int i10 = e.f33236a[fVar.f33239c.ordinal()];
            if (i10 != 1 && (i10 != 2 || fVar.d() > 0)) {
                Parcelable parcelable = this.f33175d.f33289c;
                if (parcelable != null) {
                    this.f33139H.v0(parcelable);
                }
                this.f33175d = null;
            }
        }
        zVar.f33309g = false;
        this.f33139H.t0(this.f33172c, zVar);
        zVar.f33308f = false;
        zVar.f33312j = zVar.f33312j && this.f33197s0 != null;
        zVar.f33306d = 4;
        a0(true);
        w0(false);
    }

    public final void u0(int i10) {
        n nVar;
        if (this.f33176d0 || (nVar = this.f33139H) == null) {
            return;
        }
        nVar.R0(this, i10);
    }

    public final boolean v(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i10, i11, i12, iArr, iArr2);
    }

    public final void v0() {
        int i10 = this.f33170b0 + 1;
        this.f33170b0 = i10;
        if (i10 != 1 || this.f33176d0) {
            return;
        }
        this.f33173c0 = false;
    }

    public final void w(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        getScrollingChildHelper().d(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    public final void w0(boolean z10) {
        if (this.f33170b0 < 1) {
            this.f33170b0 = 1;
        }
        if (!z10 && !this.f33176d0) {
            this.f33173c0 = false;
        }
        if (this.f33170b0 == 1) {
            if (z10 && this.f33173c0 && !this.f33176d0 && this.f33139H != null && this.f33204y != null) {
                s();
            }
            if (!this.f33176d0) {
                this.f33173c0 = false;
            }
        }
        this.f33170b0--;
    }

    public final void x(int i10, int i11) {
        this.f33191m0++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i10, scrollY - i11);
        s sVar = this.f33145L0;
        if (sVar != null) {
            sVar.c(this, i10, i11);
        }
        ArrayList arrayList = this.f33147M0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((s) this.f33147M0.get(size)).c(this, i10, i11);
            }
        }
        this.f33191m0--;
    }

    public final void x0(int i10) {
        getScrollingChildHelper().i(i10);
    }

    public final void y() {
        if (this.f33196r0 != null) {
            return;
        }
        ((A) this.f33192n0).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f33196r0 = edgeEffect;
        if (this.f33183h) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void y0() {
        y yVar;
        setScrollState(0);
        C c10 = this.f33140H0;
        RecyclerView.this.removeCallbacks(c10);
        c10.f33209c.abortAnimation();
        n nVar = this.f33139H;
        if (nVar == null || (yVar = nVar.f33255e) == null) {
            return;
        }
        yVar.f();
    }

    public final void z() {
        if (this.f33193o0 != null) {
            return;
        }
        ((A) this.f33192n0).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f33193o0 = edgeEffect;
        if (this.f33183h) {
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
        this.f33169b = new w();
        this.f33172c = new u();
        this.f33181g = new J();
        this.f33186j = new RunnableC2953a();
        this.f33188k = new Rect();
        this.l = new Rect();
        this.f33202x = new RectF();
        this.f33146M = new ArrayList();
        this.f33151Q = new ArrayList<>();
        this.f33155T = new ArrayList<>();
        this.f33170b0 = 0;
        this.f33187j0 = false;
        this.f33189k0 = false;
        this.f33190l0 = 0;
        this.f33191m0 = 0;
        this.f33192n0 = f33131k1;
        C2963g c2963g = new C2963g();
        c2963g.f33410h = new ArrayList<>();
        c2963g.f33411i = new ArrayList<>();
        c2963g.f33412j = new ArrayList<>();
        c2963g.f33413k = new ArrayList<>();
        c2963g.l = new ArrayList<>();
        c2963g.f33414m = new ArrayList<>();
        c2963g.f33415n = new ArrayList<>();
        c2963g.f33416o = new ArrayList<>();
        c2963g.f33417p = new ArrayList<>();
        c2963g.f33418q = new ArrayList<>();
        c2963g.f33419r = new ArrayList<>();
        this.f33197s0 = c2963g;
        this.f33198t0 = 0;
        this.f33199u0 = -1;
        this.f33136E0 = Float.MIN_VALUE;
        this.f33137F0 = Float.MIN_VALUE;
        this.f33138G0 = true;
        this.f33140H0 = new C();
        this.f33142J0 = f33128h1 ? new androidx.recyclerview.widget.o.b() : null;
        z zVar = new z();
        zVar.f33303a = -1;
        zVar.f33304b = 0;
        zVar.f33305c = 0;
        zVar.f33306d = 1;
        zVar.f33307e = 0;
        zVar.f33308f = false;
        zVar.f33309g = false;
        zVar.f33310h = false;
        zVar.f33311i = false;
        zVar.f33312j = false;
        zVar.f33313k = false;
        this.f33143K0 = zVar;
        this.f33148N0 = false;
        this.f33149O0 = false;
        l lVar = new l();
        this.f33150P0 = lVar;
        this.f33152Q0 = false;
        this.f33154S0 = new int[2];
        this.f33158U0 = new int[2];
        this.f33160V0 = new int[2];
        this.f33162W0 = new int[2];
        this.f33163X0 = new ArrayList();
        this.f33164Y0 = new RunnableC2954b();
        this.f33168a1 = 0;
        this.f33171b1 = 0;
        this.f33174c1 = new C2956d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f33132A0 = viewConfiguration.getScaledTouchSlop();
        this.f33136E0 = viewConfiguration.getScaledHorizontalScrollFactor();
        this.f33137F0 = viewConfiguration.getScaledVerticalScrollFactor();
        this.f33134C0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f33135D0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f33166a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.f33197s0.f33240a = lVar;
        this.f33177e = new C2957a(new androidx.recyclerview.widget.C(this));
        this.f33179f = new C2962f(new androidx.recyclerview.widget.B(this));
        WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
        if (x2.E.g.a(this) == 0) {
            x2.E.g.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f33184h0 = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.D(this));
        int[] iArr = p051c5.a.f36563a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        x2.E.i.b(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f33183h = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
                Resources resources = getContext().getResources();
                i11 = 4;
                new androidx.recyclerview.widget.n(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.apple.android.music.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.apple.android.music.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.apple.android.music.R.dimen.fastscroll_margin));
            } else {
                throw new IllegalArgumentException(C1151a.c(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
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
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, classLoader).asSubclass(n.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(f33129i1);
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
                    setLayoutManager((n) constructor.newInstance(objArr));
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
        int[] iArr2 = f33124d1;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i10, 0);
        x2.E.i.b(this, context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i10, 0);
        boolean z10 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z10);
        setTag(com.apple.android.music.R.id.is_pooling_container_tag, Boolean.TRUE);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class o extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public D f33269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f33270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f33271c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f33272d;

        public o(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f33270b = new Rect();
            this.f33271c = true;
            this.f33272d = false;
        }

        public o(int i10, int i11) {
            super(i10, i11);
            this.f33270b = new Rect();
            this.f33271c = true;
            this.f33272d = false;
        }

        public o(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f33270b = new Rect();
            this.f33271c = true;
            this.f33272d = false;
        }

        public o(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f33270b = new Rect();
            this.f33271c = true;
            this.f33272d = false;
        }

        public o(o oVar) {
            super((ViewGroup.LayoutParams) oVar);
            this.f33270b = new Rect();
            this.f33271c = true;
            this.f33272d = false;
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        n nVar = this.f33139H;
        if (nVar != null) {
            return nVar.H(layoutParams);
        }
        throw new IllegalStateException(C1151a.c(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class h {
        public void c(int i10, int i11, Object obj) {
            b(i10, i11);
        }

        public void a() {
        }

        public void b(int i10, int i11) {
        }

        public void d(int i10, int i11) {
        }

        public void e(int i10, int i11) {
        }

        public void f(int i10, int i11) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class n {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f33249H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f33250L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public C2962f f33251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView f33252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final I f33253c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final I f33254d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public y f33255e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f33256f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f33257g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f33258h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f33259j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f33260k;
        public boolean l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f33261x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f33262y;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements I.b {
            public a() {
            }

            @Override // androidx.recyclerview.widget.I.b
            public final int a(View view) {
                return n.O(view) - ((ViewGroup.MarginLayoutParams) ((o) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.I.b
            public final int b() {
                return n.this.getPaddingLeft();
            }

            @Override // androidx.recyclerview.widget.I.b
            public final int c() {
                n nVar = n.this;
                return nVar.f33249H - nVar.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.I.b
            public final View d(int i10) {
                return n.this.I(i10);
            }

            @Override // androidx.recyclerview.widget.I.b
            public final int e(View view) {
                return n.R(view) + ((ViewGroup.MarginLayoutParams) ((o) view.getLayoutParams())).rightMargin;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class b implements I.b {
            public b() {
            }

            @Override // androidx.recyclerview.widget.I.b
            public final int a(View view) {
                return n.S(view) - ((ViewGroup.MarginLayoutParams) ((o) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.I.b
            public final int b() {
                return n.this.getPaddingTop();
            }

            @Override // androidx.recyclerview.widget.I.b
            public final int c() {
                n nVar = n.this;
                return nVar.f33250L - nVar.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.I.b
            public final View d(int i10) {
                return n.this.I(i10);
            }

            @Override // androidx.recyclerview.widget.I.b
            public final int e(View view) {
                return n.M(view) + ((ViewGroup.MarginLayoutParams) ((o) view.getLayoutParams())).bottomMargin;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f33265a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f33266b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f33267c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f33268d;
        }

        public n() {
            a aVar = new a();
            b bVar = new b();
            this.f33253c = new I(aVar);
            this.f33254d = new I(bVar);
            this.f33256f = false;
            this.f33257g = false;
            this.f33258h = true;
            this.f33259j = true;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001a  */
        /* JADX WARN: Code duplicated, block: B:14:0x0022  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        public static int K(boolean z10, int i10, int i11, int i12, int i13) {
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

        public static int M(View view) {
            return view.getBottom() + ((o) view.getLayoutParams()).f33270b.bottom;
        }

        public static int O(View view) {
            return view.getLeft() - ((o) view.getLayoutParams()).f33270b.left;
        }

        public static int P(View view) {
            Rect rect = ((o) view.getLayoutParams()).f33270b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public static int Q(View view) {
            Rect rect = ((o) view.getLayoutParams()).f33270b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public static int R(View view) {
            return view.getRight() + ((o) view.getLayoutParams()).f33270b.right;
        }

        public static int S(View view) {
            return view.getTop() - ((o) view.getLayoutParams()).f33270b.top;
        }

        public static int V(View view) {
            return ((o) view.getLayoutParams()).f33269a.d();
        }

        public static c W(Context context, AttributeSet attributeSet, int i10, int i11) {
            c cVar = new c();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p051c5.a.f36563a, i10, i11);
            cVar.f33265a = typedArrayObtainStyledAttributes.getInt(0, 1);
            cVar.f33266b = typedArrayObtainStyledAttributes.getInt(10, 1);
            cVar.f33267c = typedArrayObtainStyledAttributes.getBoolean(9, false);
            cVar.f33268d = typedArrayObtainStyledAttributes.getBoolean(11, false);
            typedArrayObtainStyledAttributes.recycle();
            return cVar;
        }

        public static boolean a0(int i10, int i11, int i12) {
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

        public static void b0(View view, int i10, int i11, int i12, int i13) {
            o oVar = (o) view.getLayoutParams();
            Rect rect = oVar.f33270b;
            view.layout(i10 + rect.left + ((ViewGroup.MarginLayoutParams) oVar).leftMargin, i11 + rect.top + ((ViewGroup.MarginLayoutParams) oVar).topMargin, (i12 - rect.right) - ((ViewGroup.MarginLayoutParams) oVar).rightMargin, (i13 - rect.bottom) - ((ViewGroup.MarginLayoutParams) oVar).bottomMargin);
        }

        public static int u(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i11, i12) : size;
            }
            return Math.min(size, Math.max(i11, i12));
        }

        public int A(z zVar) {
            return 0;
        }

        public final void A0(u uVar) {
            for (int iJ = J() - 1; iJ >= 0; iJ--) {
                if (!RecyclerView.O(I(iJ)).q()) {
                    C0(iJ, uVar);
                }
            }
        }

        public int B(z zVar) {
            return 0;
        }

        public final void B0(u uVar) {
            ArrayList<D> arrayList;
            int size = uVar.f33280a.size();
            int i10 = size - 1;
            while (true) {
                arrayList = uVar.f33280a;
                if (i10 < 0) {
                    break;
                }
                View view = arrayList.get(i10).f33215a;
                D dO = RecyclerView.O(view);
                if (!dO.q()) {
                    dO.p(false);
                    if (dO.l()) {
                        this.f33252b.removeDetachedView(view, false);
                    }
                    k kVar = this.f33252b.f33197s0;
                    if (kVar != null) {
                        kVar.e(dO);
                    }
                    dO.p(true);
                    D dO2 = RecyclerView.O(view);
                    dO2.f33227n = null;
                    dO2.f33228o = false;
                    dO2.f33224j &= -33;
                    uVar.k(dO2);
                }
                i10--;
            }
            arrayList.clear();
            ArrayList<D> arrayList2 = uVar.f33281b;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            if (size > 0) {
                this.f33252b.invalidate();
            }
        }

        public int C(z zVar) {
            return 0;
        }

        public final void C0(int i10, u uVar) {
            View viewI = I(i10);
            if (I(i10) != null) {
                this.f33251a.k(i10);
            }
            uVar.j(viewI);
        }

        public final void D(u uVar) {
            for (int iJ = J() - 1; iJ >= 0; iJ--) {
                View viewI = I(iJ);
                D dO = RecyclerView.O(viewI);
                if (!dO.q()) {
                    if (!dO.h() || dO.j() || this.f33252b.f33204y.f33238b) {
                        I(iJ);
                        this.f33251a.c(iJ);
                        uVar.l(viewI);
                        this.f33252b.f33181g.c(dO);
                    } else {
                        if (I(iJ) != null) {
                            this.f33251a.k(iJ);
                        }
                        uVar.k(dO);
                    }
                }
            }
        }

        @SuppressLint({"UnknownNullness"})
        public final void D0(View view) {
            C2962f c2962f = this.f33251a;
            androidx.recyclerview.widget.B b10 = c2962f.f33404a;
            int iIndexOfChild = b10.f33045a.indexOfChild(view);
            if (iIndexOfChild < 0) {
                return;
            }
            if (c2962f.f33405b.f(iIndexOfChild)) {
                c2962f.l(view);
            }
            b10.a(iIndexOfChild);
        }

        public View E(int i10) {
            int iJ = J();
            for (int i11 = 0; i11 < iJ; i11++) {
                View viewI = I(i11);
                D dO = RecyclerView.O(viewI);
                if (dO != null && dO.d() == i10 && !dO.q() && (this.f33252b.f33143K0.f33309g || !dO.j())) {
                    return viewI;
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
        public boolean E0(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int paddingRight = this.f33249H - getPaddingRight();
            int paddingBottom = this.f33250L - getPaddingBottom();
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
            if (U() != 1) {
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
                    int paddingRight2 = this.f33249H - getPaddingRight();
                    int paddingBottom2 = this.f33250L - getPaddingBottom();
                    Rect rect2 = this.f33252b.f33188k;
                    N(rect2, focusedChild);
                    if (rect2.left - i13 < paddingRight2 && rect2.right - i13 > paddingLeft2 && rect2.top - i14 < paddingBottom2 && rect2.bottom - i14 > paddingTop2) {
                        if (i13 == 0) {
                        }
                        if (z10) {
                            recyclerView.scrollBy(i13, i14);
                            return true;
                        }
                        recyclerView.t0(i13, i14, false);
                        return true;
                    }
                }
            } else if (i13 == 0 || i14 != 0) {
                if (z10) {
                    recyclerView.scrollBy(i13, i14);
                    return true;
                }
                recyclerView.t0(i13, i14, false);
                return true;
            }
            return false;
        }

        @SuppressLint({"UnknownNullness"})
        public abstract o F();

        public final void F0() {
            RecyclerView recyclerView = this.f33252b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        @SuppressLint({"UnknownNullness"})
        public o G(Context context, AttributeSet attributeSet) {
            return new o(context, attributeSet);
        }

        @SuppressLint({"UnknownNullness"})
        public int G0(int i10, u uVar, z zVar) {
            return 0;
        }

        @SuppressLint({"UnknownNullness"})
        public o H(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof o) {
                return new o((o) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new o((ViewGroup.MarginLayoutParams) layoutParams) : new o(layoutParams);
        }

        public final View I(int i10) {
            C2962f c2962f = this.f33251a;
            if (c2962f != null) {
                return c2962f.d(i10);
            }
            return null;
        }

        @SuppressLint({"UnknownNullness"})
        public int I0(int i10, u uVar, z zVar) {
            return 0;
        }

        public final int J() {
            C2962f c2962f = this.f33251a;
            if (c2962f != null) {
                return c2962f.e();
            }
            return 0;
        }

        public final void J0(RecyclerView recyclerView) {
            K0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED));
        }

        public final void K0(int i10, int i11) {
            this.f33249H = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            this.f33261x = mode;
            if (mode == 0 && !RecyclerView.f33126f1) {
                this.f33249H = 0;
            }
            this.f33250L = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f33262y = mode2;
            if (mode2 != 0 || RecyclerView.f33126f1) {
                return;
            }
            this.f33250L = 0;
        }

        public int L(u uVar, z zVar) {
            return -1;
        }

        public void L0(Rect rect, int i10, int i11) {
            int paddingRight = getPaddingRight() + getPaddingLeft() + rect.width();
            int paddingBottom = getPaddingBottom() + getPaddingTop() + rect.height();
            RecyclerView recyclerView = this.f33252b;
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
            this.f33252b.setMeasuredDimension(u(i10, paddingRight, recyclerView.getMinimumWidth()), u(i11, paddingBottom, this.f33252b.getMinimumHeight()));
        }

        public final void M0(int i10, int i11) {
            int iJ = J();
            if (iJ == 0) {
                this.f33252b.q(i10, i11);
                return;
            }
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MAX_VALUE;
            int i14 = Integer.MIN_VALUE;
            int i15 = Integer.MAX_VALUE;
            for (int i16 = 0; i16 < iJ; i16++) {
                View viewI = I(i16);
                Rect rect = this.f33252b.f33188k;
                N(rect, viewI);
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
            this.f33252b.f33188k.set(i15, i13, i12, i14);
            L0(this.f33252b.f33188k, i10, i11);
        }

        public void N(Rect rect, View view) {
            int[] iArr = RecyclerView.f33124d1;
            o oVar = (o) view.getLayoutParams();
            Rect rect2 = oVar.f33270b;
            rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) oVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) oVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) oVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) oVar).bottomMargin);
        }

        public final void N0(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f33252b = null;
                this.f33251a = null;
                this.f33249H = 0;
                this.f33250L = 0;
            } else {
                this.f33252b = recyclerView;
                this.f33251a = recyclerView.f33179f;
                this.f33249H = recyclerView.getWidth();
                this.f33250L = recyclerView.getHeight();
            }
            this.f33261x = com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED;
            this.f33262y = com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED;
        }

        final boolean O0(View view, int i10, int i11, o oVar) {
            return (!view.isLayoutRequested() && this.f33258h && a0(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) oVar).width) && a0(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) oVar).height)) ? false : true;
        }

        public boolean P0() {
            return false;
        }

        public final boolean Q0(View view, int i10, int i11, o oVar) {
            return (this.f33258h && a0(view.getMeasuredWidth(), i10, ((ViewGroup.MarginLayoutParams) oVar).width) && a0(view.getMeasuredHeight(), i11, ((ViewGroup.MarginLayoutParams) oVar).height)) ? false : true;
        }

        @SuppressLint({"UnknownNullness"})
        public final void S0(y yVar) {
            y yVar2 = this.f33255e;
            if (yVar2 != null && yVar != yVar2 && yVar2.f33294e) {
                yVar2.f();
            }
            this.f33255e = yVar;
            RecyclerView recyclerView = this.f33252b;
            C c10 = recyclerView.f33140H0;
            RecyclerView.this.removeCallbacks(c10);
            c10.f33209c.abortAnimation();
            yVar.f33291b = recyclerView;
            yVar.f33292c = this;
            int i10 = yVar.f33290a;
            if (i10 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f33143K0.f33303a = i10;
            yVar.f33294e = true;
            yVar.f33293d = true;
            yVar.f33295f = recyclerView.f33139H.E(i10);
            yVar.f33291b.f33140H0.b();
        }

        public final int T() {
            RecyclerView recyclerView = this.f33252b;
            f adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.d();
            }
            return 0;
        }

        public boolean T0() {
            return false;
        }

        public final int U() {
            RecyclerView recyclerView = this.f33252b;
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
            return recyclerView.getLayoutDirection();
        }

        public int X(u uVar, z zVar) {
            return -1;
        }

        public final void Y(Rect rect, View view) {
            Matrix matrix;
            Rect rect2 = ((o) view.getLayoutParams()).f33270b;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            if (this.f33252b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f33252b.f33202x;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public boolean Z() {
            return false;
        }

        public void c0(View view) {
            o oVar = (o) view.getLayoutParams();
            Rect rectP = this.f33252b.P(view);
            int i10 = rectP.left + rectP.right;
            int i11 = rectP.top + rectP.bottom;
            int iK = K(r(), this.f33249H, this.f33261x, getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) oVar).leftMargin + ((ViewGroup.MarginLayoutParams) oVar).rightMargin + i10, ((ViewGroup.MarginLayoutParams) oVar).width);
            int iK2 = K(s(), this.f33250L, this.f33262y, getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) oVar).topMargin + ((ViewGroup.MarginLayoutParams) oVar).bottomMargin + i11, ((ViewGroup.MarginLayoutParams) oVar).height);
            if (O0(view, iK, iK2, oVar)) {
                view.measure(iK, iK2);
            }
        }

        public void d0(int i10) {
            RecyclerView recyclerView = this.f33252b;
            if (recyclerView != null) {
                int iE = recyclerView.f33179f.e();
                for (int i11 = 0; i11 < iE; i11++) {
                    recyclerView.f33179f.d(i11).offsetLeftAndRight(i10);
                }
            }
        }

        public void e0(int i10) {
            RecyclerView recyclerView = this.f33252b;
            if (recyclerView != null) {
                int iE = recyclerView.f33179f.e();
                for (int i11 = 0; i11 < iE; i11++) {
                    recyclerView.f33179f.d(i11).offsetTopAndBottom(i10);
                }
            }
        }

        public final int getPaddingBottom() {
            RecyclerView recyclerView = this.f33252b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public final int getPaddingEnd() {
            RecyclerView recyclerView = this.f33252b;
            if (recyclerView == null) {
                return 0;
            }
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
            return recyclerView.getPaddingEnd();
        }

        public final int getPaddingLeft() {
            RecyclerView recyclerView = this.f33252b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public final int getPaddingRight() {
            RecyclerView recyclerView = this.f33252b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public final int getPaddingStart() {
            RecyclerView recyclerView = this.f33252b;
            if (recyclerView == null) {
                return 0;
            }
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
            return recyclerView.getPaddingStart();
        }

        public final int getPaddingTop() {
            RecyclerView recyclerView = this.f33252b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public View i0(View view, int i10, u uVar, z zVar) {
            return null;
        }

        public void j0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f33252b;
            u uVar = recyclerView.f33172c;
            if (accessibilityEvent == null) {
                return;
            }
            boolean z10 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f33252b.canScrollVertically(-1) && !this.f33252b.canScrollHorizontally(-1) && !this.f33252b.canScrollHorizontally(1)) {
                z10 = false;
            }
            accessibilityEvent.setScrollable(z10);
            f fVar = this.f33252b.f33204y;
            if (fVar != null) {
                accessibilityEvent.setItemCount(fVar.d());
            }
        }

        public void k0(u uVar, z zVar, p488y2.j jVar) {
            if (this.f33252b.canScrollVertically(-1) || this.f33252b.canScrollHorizontally(-1)) {
                jVar.a(com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
                jVar.k(true);
            }
            if (this.f33252b.canScrollVertically(1) || this.f33252b.canScrollHorizontally(1)) {
                jVar.a(4096);
                jVar.k(true);
            }
            jVar.i(y2.j.d.a(X(uVar, zVar), L(uVar, zVar), 0));
        }

        public final void l0(View view, p488y2.j jVar) {
            D dO = RecyclerView.O(view);
            if (dO == null || dO.j() || this.f33251a.f33406c.contains(dO.f33215a)) {
                return;
            }
            RecyclerView recyclerView = this.f33252b;
            m0(recyclerView.f33172c, recyclerView.f33143K0, view, jVar);
        }

        @SuppressLint({"UnknownNullness"})
        public final void m(View view) {
            n(view, -1, false);
        }

        public final void n(View view, int i10, boolean z10) {
            D dO = RecyclerView.O(view);
            if (z10 || dO.j()) {
                b0<D, J.a> b0Var = this.f33252b.f33181g.f33079a;
                J.a aVarA = b0Var.get(dO);
                if (aVarA == null) {
                    aVarA = J.a.a();
                    b0Var.put(dO, aVarA);
                }
                aVarA.f33082a |= 1;
            } else {
                this.f33252b.f33181g.c(dO);
            }
            o oVar = (o) view.getLayoutParams();
            if (dO.r() || dO.k()) {
                if (dO.k()) {
                    dO.f33227n.o(dO);
                } else {
                    dO.f33224j &= -33;
                }
                this.f33251a.b(view, i10, view.getLayoutParams(), false);
            } else {
                if (view.getParent() == this.f33252b) {
                    int iJ = this.f33251a.j(view);
                    if (i10 == -1) {
                        i10 = this.f33251a.e();
                    }
                    if (iJ == -1) {
                        StringBuilder sb2 = new StringBuilder("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                        sb2.append(this.f33252b.indexOfChild(view));
                        throw new IllegalStateException(C1151a.c(this.f33252b, sb2));
                    }
                    if (iJ != i10) {
                        n nVar = this.f33252b.f33139H;
                        View viewI = nVar.I(iJ);
                        if (viewI == null) {
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iJ + nVar.f33252b.toString());
                        }
                        nVar.I(iJ);
                        nVar.f33251a.c(iJ);
                        nVar.p(viewI, i10);
                    }
                } else {
                    this.f33251a.a(view, i10, false);
                    oVar.f33271c = true;
                    y yVar = this.f33255e;
                    if (yVar != null && yVar.f33294e) {
                        yVar.f33291b.getClass();
                        D dO2 = RecyclerView.O(view);
                        if ((dO2 != null ? dO2.d() : -1) == yVar.f33290a) {
                            yVar.f33295f = view;
                        }
                    }
                }
            }
            if (oVar.f33272d) {
                dO.f33215a.invalidate();
                oVar.f33272d = false;
            }
        }

        @SuppressLint({"UnknownNullness"})
        public void o(String str) {
            RecyclerView recyclerView = this.f33252b;
            if (recyclerView != null) {
                recyclerView.k(str);
            }
        }

        public final void p(View view, int i10) {
            o oVar = (o) view.getLayoutParams();
            D dO = RecyclerView.O(view);
            if (dO.j()) {
                b0<D, J.a> b0Var = this.f33252b.f33181g.f33079a;
                J.a aVarA = b0Var.get(dO);
                if (aVarA == null) {
                    aVarA = J.a.a();
                    b0Var.put(dO, aVarA);
                }
                aVarA.f33082a |= 1;
            } else {
                this.f33252b.f33181g.c(dO);
            }
            this.f33251a.b(view, i10, oVar, dO.j());
        }

        public final void q(Rect rect, View view) {
            RecyclerView recyclerView = this.f33252b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.P(view));
            }
        }

        public boolean r() {
            return false;
        }

        public boolean s() {
            return false;
        }

        public void s0(RecyclerView recyclerView, int i10, int i11) {
            r0(i10);
        }

        public boolean t(o oVar) {
            return oVar != null;
        }

        public Parcelable w0() {
            return null;
        }

        public int x(z zVar) {
            return 0;
        }

        public int y(z zVar) {
            return 0;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0062 A[PHI: r3
          0x0062: PHI (r3v8 int) = (r3v5 int), (r3v11 int) binds: [B:28:0x007e, B:20:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
        public boolean y0(u uVar, z zVar, int i10, Bundle bundle) {
            int paddingTop;
            int paddingLeft;
            if (this.f33252b != null) {
                int iHeight = this.f33250L;
                int iWidth = this.f33249H;
                Rect rect = new Rect();
                if (this.f33252b.getMatrix().isIdentity() && this.f33252b.getGlobalVisibleRect(rect)) {
                    iHeight = rect.height();
                    iWidth = rect.width();
                }
                if (i10 == 4096) {
                    paddingTop = this.f33252b.canScrollVertically(1) ? (iHeight - getPaddingTop()) - getPaddingBottom() : 0;
                    if (this.f33252b.canScrollHorizontally(1)) {
                        paddingLeft = (iWidth - getPaddingLeft()) - getPaddingRight();
                    } else {
                        paddingLeft = 0;
                    }
                } else if (i10 != 8192) {
                    paddingTop = 0;
                    paddingLeft = 0;
                } else {
                    paddingTop = this.f33252b.canScrollVertically(-1) ? -((iHeight - getPaddingTop()) - getPaddingBottom()) : 0;
                    if (this.f33252b.canScrollHorizontally(-1)) {
                        paddingLeft = -((iWidth - getPaddingLeft()) - getPaddingRight());
                    } else {
                        paddingLeft = 0;
                    }
                }
                if (paddingTop != 0 || paddingLeft != 0) {
                    this.f33252b.t0(paddingLeft, paddingTop, true);
                    return true;
                }
            }
            return false;
        }

        public int z(z zVar) {
            return 0;
        }

        public final void z0() {
            for (int iJ = J() - 1; iJ >= 0; iJ--) {
                this.f33251a.k(iJ);
            }
        }

        public void o0() {
        }

        public void H0(int i10) {
        }

        public void f0(f fVar) {
        }

        public void g0(RecyclerView recyclerView) {
        }

        public void r0(int i10) {
        }

        @SuppressLint({"UnknownNullness"})
        public void u0(z zVar) {
        }

        @SuppressLint({"UnknownNullness"})
        public void v0(Parcelable parcelable) {
        }

        public void x0(int i10) {
        }

        @SuppressLint({"UnknownNullness"})
        public void R0(RecyclerView recyclerView, int i10) {
        }

        @SuppressLint({"UnknownNullness"})
        public void h0(RecyclerView recyclerView, u uVar) {
        }

        public void n0(int i10, int i11) {
        }

        public void p0(int i10, int i11) {
        }

        public void q0(int i10, int i11) {
        }

        @SuppressLint({"UnknownNullness"})
        public void t0(u uVar, z zVar) {
        }

        @SuppressLint({"UnknownNullness"})
        public void w(int i10, androidx.recyclerview.widget.o.b bVar) {
        }

        public void m0(u uVar, z zVar, View view, p488y2.j jVar) {
        }

        @SuppressLint({"UnknownNullness"})
        public void v(int i10, int i11, z zVar, androidx.recyclerview.widget.o.b bVar) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class f<VH extends D> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g f33237a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f33238b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f33239c = a.ALLOW;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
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

        public final VH c(ViewGroup viewGroup, int i10) {
            try {
                Trace.beginSection("RV CreateView");
                VH vh2 = (VH) n(viewGroup, i10);
                if (vh2.f33215a.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh2.f33220f = i10;
                Trace.endSection();
                return vh2;
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }

        public abstract int d();

        public long e(int i10) {
            return -1L;
        }

        public int f(int i10) {
            return 0;
        }

        public final void g() {
            this.f33237a.b();
        }

        public final void h(int i10) {
            this.f33237a.d(i10, 1, null);
        }

        public final void i(int i10, int i11) {
            this.f33237a.f(i10, i11);
        }

        public final void j(int i10) {
            this.f33237a.f(i10, 1);
        }

        public abstract void l(VH vh2, int i10);

        public void m(VH vh2, int i10, List<Object> list) {
            l(vh2, i10);
        }

        public abstract VH n(ViewGroup viewGroup, int i10);

        public boolean p(VH vh2) {
            return false;
        }

        public final void t(h hVar) {
            this.f33237a.registerObserver(hVar);
        }

        public final void u(boolean z10) {
            if (this.f33237a.a()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f33238b = z10;
        }

        public final void v(h hVar) {
            this.f33237a.unregisterObserver(hVar);
        }

        public void k(RecyclerView recyclerView) {
        }

        public void o(RecyclerView recyclerView) {
        }

        public void q(VH vh2) {
        }

        public void r(VH vh2) {
        }

        public void s(VH vh2) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public l f33240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<a> f33241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f33242c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f33243d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f33244e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f33245f;

        /* JADX INFO: compiled from: MusicApp */
        public interface a {
            void a();
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f33246a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f33247b;

            public final void a(D d10) {
                View view = d10.f33215a;
                this.f33246a = view.getLeft();
                this.f33247b = view.getTop();
                view.getRight();
                view.getBottom();
            }
        }

        public static void a(D d10) {
            int i10 = d10.f33224j;
            if (!d10.h() && (i10 & 4) == 0) {
                d10.b();
            }
        }

        public abstract boolean b(D d10, List<Object> list);

        public final void c(D d10) {
            i(d10);
            l lVar = this.f33240a;
            if (lVar != null) {
                boolean z10 = true;
                d10.p(true);
                if (d10.f33222h != null && d10.f33223i == null) {
                    d10.f33222h = null;
                }
                d10.f33223i = null;
                if ((d10.f33224j & 16) != 0) {
                    return;
                }
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.v0();
                C2962f c2962f = recyclerView.f33179f;
                androidx.recyclerview.widget.B b10 = c2962f.f33404a;
                RecyclerView recyclerView2 = b10.f33045a;
                View view = d10.f33215a;
                int iIndexOfChild = recyclerView2.indexOfChild(view);
                if (iIndexOfChild == -1) {
                    c2962f.l(view);
                } else {
                    C2962f.a aVar = c2962f.f33405b;
                    if (aVar.d(iIndexOfChild)) {
                        aVar.f(iIndexOfChild);
                        c2962f.l(view);
                        b10.a(iIndexOfChild);
                    } else {
                        z10 = false;
                    }
                }
                if (z10) {
                    D dO = RecyclerView.O(view);
                    u uVar = recyclerView.f33172c;
                    uVar.o(dO);
                    uVar.k(dO);
                }
                recyclerView.w0(!z10);
                if (z10 || !d10.l()) {
                    return;
                }
                recyclerView.removeDetachedView(view, false);
            }
        }

        public final void d() {
            ArrayList<a> arrayList = this.f33241b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.get(i10).a();
            }
            arrayList.clear();
        }

        public abstract void e(D d10);

        public abstract void f();

        public abstract boolean g();

        public final boolean h(a aVar) {
            boolean zG = g();
            if (zG) {
                this.f33241b.add(aVar);
                return zG;
            }
            aVar.a();
            return zG;
        }

        public abstract void j();

        public void i(D d10) {
        }
    }

    public void X(View view) {
    }

    public void Y(View view) {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class m {
        public void f(Rect rect, View view, RecyclerView recyclerView, z zVar) {
            ((o) view.getLayoutParams()).f33269a.d();
            rect.set(0, 0, 0, 0);
        }

        public void h(Canvas canvas, RecyclerView recyclerView) {
        }

        public void g(Canvas canvas, RecyclerView recyclerView, z zVar) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class s {
        public void a(RecyclerView recyclerView, int i10) {
        }

        public void c(RecyclerView recyclerView, int i10, int i11) {
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i10, int i11) {
    }
}
