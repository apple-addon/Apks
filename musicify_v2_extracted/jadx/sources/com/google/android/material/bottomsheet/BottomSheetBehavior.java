package com.google.android.material.bottomsheet;

import Bf.g;
import Bf.j;
import J3.B;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.apple.android.music.R;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import p083df.h;
import p089e.C4946b;
import p365rf.A;
import p404tf.f;
import p468x2.C6757a;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> implements p404tf.b {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public f f54368A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public int f54369B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public int f54370C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public boolean f54371D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public HashMap f54372E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public final SparseIntArray f54373F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public final b f54374G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f54375H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final boolean f54376L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final boolean f54377M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final boolean f54378Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final boolean f54379T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final boolean f54380U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final boolean f54381V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final boolean f54382W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f54383X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f54384Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final boolean f54385Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f54386a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final j f54387a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f54388b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f54389b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f54390c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final BottomSheetBehavior<V>.e f54391c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f54392d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ValueAnimator f54393d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f54394e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int f54395e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f54396f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f54397f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f54398g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f54399g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f54400h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final float f54401h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f54402i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f54403j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final float f54404j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ColorStateList f54405k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f54406k0;
    public final int l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f54407l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final boolean f54408m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f54409n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public H2.d f54410o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f54411p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f54412q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f54413r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final float f54414s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f54415t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f54416u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f54417v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public WeakReference<V> f54418w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f54419x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public WeakReference<View> f54420x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f54421y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final ArrayList<c> f54422y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public VelocityTracker f54423z0;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            bottomSheetBehavior.N(5);
            WeakReference<V> weakReference = bottomSheetBehavior.f54418w0;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            bottomSheetBehavior.f54418w0.get().requestLayout();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends H2.d.c {
        public b() {
        }

        @Override // H2.d.c
        public final int a(View view, int i10) {
            return view.getLeft();
        }

        @Override // H2.d.c
        public final int b(View view, int i10) {
            return Bd.c.f(i10, BottomSheetBehavior.this.F(), d());
        }

        @Override // H2.d.c
        public final int d() {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.f54406k0 ? bottomSheetBehavior.f54417v0 : bottomSheetBehavior.f54402i0;
        }

        @Override // H2.d.c
        public final void h(int i10) {
            if (i10 == 1) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f54408m0) {
                    bottomSheetBehavior.N(1);
                }
            }
        }

        @Override // H2.d.c
        public final void i(View view, int i10, int i11) {
            BottomSheetBehavior.this.B(i11);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x004c  */
        /* JADX WARN: Code duplicated, block: B:34:0x0085  */
        /* JADX WARN: Code duplicated, block: B:6:0x000d  */
        @Override // H2.d.c
        public final void j(View view, float f10, float f11) {
            int i10 = 6;
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            if (f11 < 0.0f) {
                if (bottomSheetBehavior.f54388b) {
                    i10 = 3;
                } else {
                    int top = view.getTop();
                    System.currentTimeMillis();
                    bottomSheetBehavior.getClass();
                    if (top <= bottomSheetBehavior.f54399g0) {
                        i10 = 3;
                    }
                }
            } else if (bottomSheetBehavior.f54406k0 && bottomSheetBehavior.O(view, f11)) {
                if (Math.abs(f10) >= Math.abs(f11) || f11 <= bottomSheetBehavior.f54392d) {
                    if (view.getTop() > (bottomSheetBehavior.F() + bottomSheetBehavior.f54417v0) / 2) {
                        i10 = 5;
                    } else if (bottomSheetBehavior.f54388b || Math.abs(view.getTop() - bottomSheetBehavior.F()) < Math.abs(view.getTop() - bottomSheetBehavior.f54399g0)) {
                        i10 = 3;
                    }
                } else {
                    i10 = 5;
                }
            } else if (f11 == 0.0f || Math.abs(f10) > Math.abs(f11)) {
                int top2 = view.getTop();
                if (!bottomSheetBehavior.f54388b) {
                    int i11 = bottomSheetBehavior.f54399g0;
                    if (top2 < i11) {
                        if (top2 < Math.abs(top2 - bottomSheetBehavior.f54402i0)) {
                            i10 = 3;
                        } else {
                            bottomSheetBehavior.getClass();
                        }
                    } else if (Math.abs(top2 - i11) < Math.abs(top2 - bottomSheetBehavior.f54402i0)) {
                        bottomSheetBehavior.getClass();
                    } else {
                        i10 = 4;
                    }
                } else if (Math.abs(top2 - bottomSheetBehavior.f54397f0) < Math.abs(top2 - bottomSheetBehavior.f54402i0)) {
                    i10 = 3;
                } else {
                    i10 = 4;
                }
            } else if (bottomSheetBehavior.f54388b) {
                i10 = 4;
            } else {
                int top3 = view.getTop();
                if (Math.abs(top3 - bottomSheetBehavior.f54399g0) < Math.abs(top3 - bottomSheetBehavior.f54402i0)) {
                    bottomSheetBehavior.getClass();
                } else {
                    i10 = 4;
                }
            }
            bottomSheetBehavior.getClass();
            bottomSheetBehavior.P(view, i10, true);
        }

        @Override // H2.d.c
        public final boolean k(View view, int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.f54409n0;
            if (i11 == 1 || bottomSheetBehavior.f54371D0) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.f54369B0 == i10) {
                WeakReference<View> weakReference = bottomSheetBehavior.f54420x0;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            System.currentTimeMillis();
            WeakReference<V> weakReference2 = bottomSheetBehavior.f54418w0;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f54431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f54432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f54433c = new a();

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                e eVar = e.this;
                eVar.f54432b = false;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                H2.d dVar = bottomSheetBehavior.f54410o0;
                if (dVar != null && dVar.g()) {
                    eVar.a(eVar.f54431a);
                } else if (bottomSheetBehavior.f54409n0 == 2) {
                    bottomSheetBehavior.N(eVar.f54431a);
                }
            }
        }

        public e() {
        }

        public final void a(int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            WeakReference<V> weakReference = bottomSheetBehavior.f54418w0;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f54431a = i10;
            if (this.f54432b) {
                return;
            }
            V v9 = bottomSheetBehavior.f54418w0.get();
            a aVar = this.f54433c;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            v9.postOnAnimation(aVar);
            this.f54432b = true;
        }
    }

    public BottomSheetBehavior() {
        this.f54386a = 0;
        this.f54388b = true;
        this.l = -1;
        this.f54419x = -1;
        this.f54391c0 = new e();
        this.f54401h0 = 0.5f;
        this.f54404j0 = -1.0f;
        this.f54408m0 = true;
        this.f54409n0 = 4;
        this.f54414s0 = 0.1f;
        this.f54422y0 = new ArrayList<>();
        this.f54370C0 = -1;
        this.f54373F0 = new SparseIntArray();
        this.f54374G0 = new b();
    }

    public static View C(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        if (E.d.h(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View viewC = C(viewGroup.getChildAt(i10));
            if (viewC != null) {
                return viewC;
            }
        }
        return null;
    }

    public static <V extends View> BottomSheetBehavior<V> D(V v9) {
        ViewGroup.LayoutParams layoutParams = v9.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.f)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.c cVar = ((CoordinatorLayout.f) layoutParams).f30459a;
        if (cVar instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) cVar;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    public static int E(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), C.BUFFER_FLAG_ENCRYPTED);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
    }

    public final int A() {
        int iMin;
        int i10;
        int i11;
        if (this.f54396f) {
            iMin = Math.min(Math.max(this.f54398g, this.f54417v0 - ((this.f54416u0 * 9) / 16)), this.f54415t0);
            i10 = this.f54383X;
        } else {
            if (!this.f54375H && !this.f54376L && (i11 = this.f54421y) > 0) {
                return Math.max(this.f54394e, i11 + this.f54400h);
            }
            iMin = this.f54394e;
            i10 = this.f54383X;
        }
        return iMin + i10;
    }

    public final void B(int i10) {
        float f10;
        float F10;
        V v9 = this.f54418w0.get();
        if (v9 != null) {
            ArrayList<c> arrayList = this.f54422y0;
            if (arrayList.isEmpty()) {
                return;
            }
            int i11 = this.f54402i0;
            if (i10 > i11 || i11 == F()) {
                int i12 = this.f54402i0;
                f10 = i12 - i10;
                F10 = this.f54417v0 - i12;
            } else {
                int i13 = this.f54402i0;
                f10 = i13 - i10;
                F10 = i13 - F();
            }
            float f11 = f10 / F10;
            for (int i14 = 0; i14 < arrayList.size(); i14++) {
                arrayList.get(i14).b(v9, f11);
            }
        }
    }

    public final int F() {
        if (this.f54388b) {
            return this.f54397f0;
        }
        return Math.max(this.f54395e0, this.f54379T ? 0 : this.f54384Y);
    }

    public final int G(int i10) {
        if (i10 == 3) {
            return F();
        }
        if (i10 == 4) {
            return this.f54402i0;
        }
        if (i10 == 5) {
            return this.f54417v0;
        }
        if (i10 == 6) {
            return this.f54399g0;
        }
        throw new IllegalArgumentException(F9.c.a(i10, "Invalid state to get top offset: "));
    }

    public final boolean H() {
        WeakReference<V> weakReference = this.f54418w0;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            this.f54418w0.get().getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    public final void I(c cVar) {
        this.f54422y0.remove(cVar);
    }

    public final void J(boolean z10) {
        if (this.f54388b == z10) {
            return;
        }
        this.f54388b = z10;
        if (this.f54418w0 != null) {
            y();
        }
        N((this.f54388b && this.f54409n0 == 6) ? 3 : this.f54409n0);
        R(this.f54409n0, true);
        Q();
    }

    public final void K(boolean z10) {
        if (this.f54406k0 != z10) {
            this.f54406k0 = z10;
            if (!z10 && this.f54409n0 == 5) {
                M(4);
            }
            Q();
        }
    }

    public final void L(int i10, boolean z10) {
        if (i10 == -1) {
            if (this.f54396f) {
                return;
            } else {
                this.f54396f = true;
            }
        } else {
            if (!this.f54396f && this.f54394e == i10) {
                return;
            }
            this.f54396f = false;
            this.f54394e = Math.max(0, i10);
        }
        T(z10);
    }

    public final void M(int i10) {
        if (i10 == 1 || i10 == 2) {
            throw new IllegalArgumentException(B.a(new StringBuilder("STATE_"), i10 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (this.f54406k0 || i10 != 5) {
            int i11 = (i10 == 6 && this.f54388b && G(i10) <= this.f54397f0) ? 3 : i10;
            WeakReference<V> weakReference = this.f54418w0;
            if (weakReference == null || weakReference.get() == null) {
                N(i10);
                return;
            }
            V v9 = this.f54418w0.get();
            p083df.a aVar = new p083df.a(this, v9, i11);
            ViewParent parent = v9.getParent();
            if (parent != null && parent.isLayoutRequested()) {
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                if (v9.isAttachedToWindow()) {
                    v9.post(aVar);
                    return;
                }
            }
            aVar.run();
        }
    }

    public final void N(int i10) {
        V v9;
        if (this.f54409n0 == i10) {
            return;
        }
        this.f54409n0 = i10;
        if (i10 != 4 && i10 != 3 && i10 != 6) {
            boolean z10 = this.f54406k0;
        }
        WeakReference<V> weakReference = this.f54418w0;
        if (weakReference == null || (v9 = weakReference.get()) == null) {
            return;
        }
        int i11 = 0;
        if (i10 == 3) {
            S(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            S(false);
        }
        R(i10, true);
        while (true) {
            ArrayList<c> arrayList = this.f54422y0;
            if (i11 >= arrayList.size()) {
                Q();
                return;
            } else {
                arrayList.get(i11).c(v9, i10);
                i11++;
            }
        }
    }

    public final boolean O(View view, float f10) {
        if (this.f54407l0) {
            return true;
        }
        if (view.getTop() < this.f54402i0) {
            return false;
        }
        return Math.abs(((f10 * this.f54414s0) + ((float) view.getTop())) - ((float) this.f54402i0)) / ((float) A()) > 0.5f;
    }

    public final void P(View view, int i10, boolean z10) {
        int iG = G(i10);
        H2.d dVar = this.f54410o0;
        if (dVar == null || (!z10 ? dVar.r(view, view.getLeft(), iG) : dVar.p(view.getLeft(), iG))) {
            N(i10);
            return;
        }
        N(2);
        R(i10, true);
        this.f54391c0.a(i10);
    }

    public final void Q() {
        V v9;
        int iA;
        WeakReference<V> weakReference = this.f54418w0;
        if (weakReference == null || (v9 = weakReference.get()) == null) {
            return;
        }
        E.i(v9, 524288);
        E.f(v9, 0);
        E.i(v9, 262144);
        E.f(v9, 0);
        E.i(v9, 1048576);
        E.f(v9, 0);
        SparseIntArray sparseIntArray = this.f54373F0;
        int i10 = sparseIntArray.get(0, -1);
        if (i10 != -1) {
            E.i(v9, i10);
            E.f(v9, 0);
            sparseIntArray.delete(0);
        }
        if (!this.f54388b && this.f54409n0 != 6) {
            String string = v9.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            p083df.d dVar = new p083df.d(this, 6);
            ArrayList arrayListD = E.d(v9);
            int i11 = 0;
            while (true) {
                if (i11 >= arrayListD.size()) {
                    int i12 = -1;
                    for (int i13 = 0; i13 < 32 && i12 == -1; i13++) {
                        int i14 = E.f82783b[i13];
                        boolean z10 = true;
                        for (int i15 = 0; i15 < arrayListD.size(); i15++) {
                            z10 &= ((y2.j.a) arrayListD.get(i15)).a() != i14;
                        }
                        if (z10) {
                            i12 = i14;
                        }
                    }
                    iA = i12;
                    break;
                }
                if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((y2.j.a) arrayListD.get(i11)).f84814a).getLabel())) {
                    iA = ((y2.j.a) arrayListD.get(i11)).a();
                    break;
                }
                i11++;
            }
            if (iA != -1) {
                y2.j.a aVar = new y2.j.a(null, iA, string, dVar, null);
                View.AccessibilityDelegate accessibilityDelegateA = E.i.a(v9);
                C6757a c6757a = accessibilityDelegateA == null ? null : accessibilityDelegateA instanceof C6757a.C0881a ? ((C6757a.C0881a) accessibilityDelegateA).f82841a : new C6757a(accessibilityDelegateA);
                if (c6757a == null) {
                    c6757a = new C6757a();
                }
                E.k(v9, c6757a);
                E.i(v9, aVar.a());
                E.d(v9).add(aVar);
                E.f(v9, 0);
            }
            sparseIntArray.put(0, iA);
        }
        if (this.f54406k0 && this.f54409n0 != 5) {
            E.j(v9, y2.j.a.f84809n, new p083df.d(this, 5));
        }
        int i16 = this.f54409n0;
        if (i16 == 3) {
            E.j(v9, y2.j.a.f84808m, new p083df.d(this, this.f54388b ? 4 : 6));
            return;
        }
        if (i16 == 4) {
            E.j(v9, y2.j.a.l, new p083df.d(this, this.f54388b ? 3 : 6));
        } else {
            if (i16 != 6) {
                return;
            }
            E.j(v9, y2.j.a.f84808m, new p083df.d(this, 4));
            E.j(v9, y2.j.a.l, new p083df.d(this, 3));
        }
    }

    public final void R(int i10, boolean z10) {
        g gVar = this.f54403j;
        ValueAnimator valueAnimator = this.f54393d0;
        if (i10 == 2) {
            return;
        }
        boolean z11 = this.f54409n0 == 3 && (this.f54385Z || H());
        if (this.f54389b0 == z11 || gVar == null) {
            return;
        }
        this.f54389b0 = z11;
        if (!z10 || valueAnimator == null) {
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            gVar.n(this.f54389b0 ? z() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            valueAnimator.reverse();
        } else {
            valueAnimator.setFloatValues(gVar.f1316a.f1337i, z11 ? z() : 1.0f);
            valueAnimator.start();
        }
    }

    public final void S(boolean z10) {
        WeakReference<V> weakReference = this.f54418w0;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.f54372E0 != null) {
                    return;
                } else {
                    this.f54372E0 = new HashMap(childCount);
                }
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (childAt != this.f54418w0.get() && z10) {
                    this.f54372E0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z10) {
                return;
            }
            this.f54372E0 = null;
        }
    }

    public final void T(boolean z10) {
        V v9;
        if (this.f54418w0 != null) {
            y();
            if (this.f54409n0 != 4 || (v9 = this.f54418w0.get()) == null) {
                return;
            }
            if (z10) {
                M(4);
            } else {
                v9.requestLayout();
            }
        }
    }

    @Override // p404tf.b
    public final void a(C4946b c4946b) {
        f fVar = this.f54368A0;
        if (fVar == null) {
            return;
        }
        C4946b c4946b2 = fVar.f76255f;
        fVar.f76255f = c4946b;
        if (c4946b2 == null) {
            return;
        }
        fVar.b(c4946b.f56990c);
    }

    @Override // p404tf.b
    public final void b() {
        f fVar = this.f54368A0;
        if (fVar == null) {
            return;
        }
        C4946b c4946b = fVar.f76255f;
        fVar.f76255f = null;
        if (c4946b == null) {
            return;
        }
        AnimatorSet animatorSetA = fVar.a();
        animatorSetA.setDuration(fVar.f76254e);
        animatorSetA.start();
    }

    @Override // p404tf.b
    public final void c(C4946b c4946b) {
        f fVar = this.f54368A0;
        if (fVar == null) {
            return;
        }
        fVar.f76255f = c4946b;
    }

    @Override // p404tf.b
    public final void d() {
        f fVar = this.f54368A0;
        if (fVar == null) {
            return;
        }
        C4946b c4946b = fVar.f76255f;
        fVar.f76255f = null;
        if (c4946b == null || Build.VERSION.SDK_INT < 34) {
            M(this.f54406k0 ? 5 : 4);
            return;
        }
        boolean z10 = this.f54406k0;
        int i10 = fVar.f76253d;
        int i11 = fVar.f76252c;
        float f10 = c4946b.f56990c;
        if (!z10) {
            AnimatorSet animatorSetA = fVar.a();
            animatorSetA.setDuration(Xe.b.c(f10, i11, i10));
            animatorSetA.start();
            M(4);
            return;
        }
        a aVar = new a();
        V v9 = fVar.f76251b;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v9, (Property<V, Float>) View.TRANSLATION_Y, v9.getScaleY() * v9.getHeight());
        objectAnimatorOfFloat.setInterpolator(new p293o3.b());
        objectAnimatorOfFloat.setDuration(Xe.b.c(f10, i11, i10));
        objectAnimatorOfFloat.addListener(new p404tf.e(fVar));
        objectAnimatorOfFloat.addListener(aVar);
        objectAnimatorOfFloat.start();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void h(CoordinatorLayout.f fVar) {
        this.f54418w0 = null;
        this.f54410o0 = null;
        this.f54368A0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void k() {
        this.f54418w0 = null;
        this.f54410o0 = null;
        this.f54368A0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        int i10;
        H2.d dVar;
        if (!v9.isShown() || !this.f54408m0) {
            this.f54411p0 = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f54369B0 = -1;
            this.f54370C0 = -1;
            VelocityTracker velocityTracker = this.f54423z0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f54423z0 = null;
            }
        }
        if (this.f54423z0 == null) {
            this.f54423z0 = VelocityTracker.obtain();
        }
        this.f54423z0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x10 = (int) motionEvent.getX();
            this.f54370C0 = (int) motionEvent.getY();
            if (this.f54409n0 != 2) {
                WeakReference<View> weakReference = this.f54420x0;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.l(view, x10, this.f54370C0)) {
                    this.f54369B0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f54371D0 = true;
                }
            }
            this.f54411p0 = this.f54369B0 == -1 && !coordinatorLayout.l(v9, x10, this.f54370C0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f54371D0 = false;
            this.f54369B0 = -1;
            if (this.f54411p0) {
                this.f54411p0 = false;
                return false;
            }
        }
        if (this.f54411p0 || (dVar = this.f54410o0) == null || !dVar.q(motionEvent)) {
            WeakReference<View> weakReference2 = this.f54420x0;
            View view2 = weakReference2 != null ? weakReference2.get() : null;
            if (actionMasked != 2 || view2 == null || this.f54411p0 || this.f54409n0 == 1 || coordinatorLayout.l(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f54410o0 == null || (i10 = this.f54370C0) == -1 || Math.abs(i10 - motionEvent.getY()) <= this.f54410o0.f6032b) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        int i11 = this.f54419x;
        g gVar = this.f54403j;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        if (coordinatorLayout.getFitsSystemWindows() && !v9.getFitsSystemWindows()) {
            v9.setFitsSystemWindows(true);
        }
        int i12 = 0;
        if (this.f54418w0 == null) {
            this.f54398g = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            boolean z10 = (this.f54375H || this.f54396f) ? false : true;
            if (this.f54376L || this.f54377M || this.f54378Q || this.f54380U || this.f54381V || this.f54382W || z10) {
                A.b(v9, new p083df.c(this, z10));
            }
            E.m(v9, new h(v9));
            this.f54418w0 = new WeakReference<>(v9);
            this.f54368A0 = new f(v9);
            if (gVar != null) {
                v9.setBackground(gVar);
                float fD = this.f54404j0;
                if (fD == -1.0f) {
                    fD = E.d.d(v9);
                }
                gVar.l(fD);
            } else {
                ColorStateList colorStateList = this.f54405k;
                if (colorStateList != null) {
                    E.d.i(v9, colorStateList);
                }
            }
            Q();
            if (v9.getImportantForAccessibility() == 0) {
                v9.setImportantForAccessibility(1);
            }
        }
        if (this.f54410o0 == null) {
            this.f54410o0 = new H2.d(coordinatorLayout.getContext(), coordinatorLayout, this.f54374G0);
        }
        int top = v9.getTop();
        coordinatorLayout.q(v9, i10);
        this.f54416u0 = coordinatorLayout.getWidth();
        this.f54417v0 = coordinatorLayout.getHeight();
        int height = v9.getHeight();
        this.f54415t0 = height;
        int iMin = this.f54417v0;
        int i13 = iMin - height;
        int i14 = this.f54384Y;
        if (i13 < i14) {
            if (this.f54379T) {
                if (i11 != -1) {
                    iMin = Math.min(iMin, i11);
                }
                this.f54415t0 = iMin;
            } else {
                int iMin2 = iMin - i14;
                if (i11 != -1) {
                    iMin2 = Math.min(iMin2, i11);
                }
                this.f54415t0 = iMin2;
            }
        }
        this.f54397f0 = Math.max(0, this.f54417v0 - this.f54415t0);
        this.f54399g0 = (int) ((1.0f - this.f54401h0) * this.f54417v0);
        y();
        int i15 = this.f54409n0;
        if (i15 == 3) {
            v9.offsetTopAndBottom(F());
        } else if (i15 == 6) {
            v9.offsetTopAndBottom(this.f54399g0);
        } else if (this.f54406k0 && i15 == 5) {
            v9.offsetTopAndBottom(this.f54417v0);
        } else if (i15 == 4) {
            v9.offsetTopAndBottom(this.f54402i0);
        } else if (i15 == 1 || i15 == 2) {
            v9.offsetTopAndBottom(top - v9.getTop());
        }
        R(this.f54409n0, false);
        this.f54420x0 = new WeakReference<>(C(v9));
        while (true) {
            ArrayList<c> arrayList = this.f54422y0;
            if (i12 >= arrayList.size()) {
                return true;
            }
            arrayList.get(i12).a(v9);
            i12++;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean n(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(E(i10, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.l, marginLayoutParams.width), E(i12, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.f54419x, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean o(View view) {
        WeakReference<View> weakReference = this.f54420x0;
        return (weakReference == null || view != weakReference.get() || this.f54409n0 == 3) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void p(CoordinatorLayout coordinatorLayout, V v9, View view, int i10, int i11, int[] iArr, int i12) {
        boolean z10 = this.f54408m0;
        if (i12 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.f54420x0;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v9.getTop();
        int i13 = top - i11;
        if (i11 > 0) {
            if (i13 < F()) {
                int iF = top - F();
                iArr[1] = iF;
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                v9.offsetTopAndBottom(-iF);
                N(3);
            } else {
                if (!z10) {
                    return;
                }
                iArr[1] = i11;
                WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
                v9.offsetTopAndBottom(-i11);
                N(1);
            }
        } else if (i11 < 0 && !view.canScrollVertically(-1)) {
            int i14 = this.f54402i0;
            if (i13 > i14 && !this.f54406k0) {
                int i15 = top - i14;
                iArr[1] = i15;
                WeakHashMap<View, Q> weakHashMap3 = E.f82782a;
                v9.offsetTopAndBottom(-i15);
                N(4);
            } else {
                if (!z10) {
                    return;
                }
                iArr[1] = i11;
                WeakHashMap<View, Q> weakHashMap4 = E.f82782a;
                v9.offsetTopAndBottom(-i11);
                N(1);
            }
        }
        B(v9.getTop());
        this.f54412q0 = i11;
        this.f54413r0 = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void s(CoordinatorLayout coordinatorLayout, V v9, Parcelable parcelable) {
        d dVar = (d) parcelable;
        Parcelable parcelable2 = dVar.f4542a;
        int i10 = this.f54386a;
        if (i10 != 0) {
            if (i10 == -1 || (i10 & 1) == 1) {
                this.f54394e = dVar.f54427d;
            }
            if (i10 == -1 || (i10 & 2) == 2) {
                this.f54388b = dVar.f54428e;
            }
            if (i10 == -1 || (i10 & 4) == 4) {
                this.f54406k0 = dVar.f54429f;
            }
            if (i10 == -1 || (i10 & 8) == 8) {
                this.f54407l0 = dVar.f54430g;
            }
        }
        int i11 = dVar.f54426c;
        if (i11 == 1 || i11 == 2) {
            this.f54409n0 = 4;
        } else {
            this.f54409n0 = i11;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable t(CoordinatorLayout coordinatorLayout, V v9) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new d(this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean u(CoordinatorLayout coordinatorLayout, V v9, View view, View view2, int i10, int i11) {
        this.f54412q0 = 0;
        this.f54413r0 = false;
        return (i10 & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void v(CoordinatorLayout coordinatorLayout, V v9, View view, int i10) {
        int top;
        int top2;
        int i11;
        float yVelocity;
        int i12 = 3;
        if (v9.getTop() == F()) {
            N(3);
            return;
        }
        WeakReference<View> weakReference = this.f54420x0;
        if (weakReference != null && view == weakReference.get() && this.f54413r0) {
            if (this.f54412q0 > 0) {
                if (!this.f54388b && v9.getTop() > this.f54399g0) {
                    i12 = 6;
                }
            } else if (this.f54406k0) {
                VelocityTracker velocityTracker = this.f54423z0;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, this.f54390c);
                    yVelocity = this.f54423z0.getYVelocity(this.f54369B0);
                }
                if (O(v9, yVelocity)) {
                    i12 = 5;
                } else if (this.f54412q0 == 0) {
                    top2 = v9.getTop();
                    if (this.f54388b) {
                        i11 = this.f54399g0;
                        if (top2 < i11) {
                            if (top2 >= Math.abs(top2 - this.f54402i0)) {
                            }
                        } else if (Math.abs(top2 - i11) < Math.abs(top2 - this.f54402i0)) {
                            i12 = 4;
                        }
                        i12 = 6;
                    } else if (Math.abs(top2 - this.f54397f0) >= Math.abs(top2 - this.f54402i0)) {
                        i12 = 4;
                    }
                } else {
                    if (!this.f54388b) {
                        top = v9.getTop();
                        if (Math.abs(top - this.f54399g0) < Math.abs(top - this.f54402i0)) {
                            i12 = 6;
                        }
                    }
                    i12 = 4;
                }
            } else if (this.f54412q0 == 0) {
                top2 = v9.getTop();
                if (this.f54388b) {
                    i11 = this.f54399g0;
                    if (top2 < i11) {
                        if (top2 >= Math.abs(top2 - this.f54402i0)) {
                        }
                    } else if (Math.abs(top2 - i11) < Math.abs(top2 - this.f54402i0)) {
                        i12 = 4;
                    }
                    i12 = 6;
                } else if (Math.abs(top2 - this.f54397f0) >= Math.abs(top2 - this.f54402i0)) {
                    i12 = 4;
                }
            } else {
                if (!this.f54388b) {
                    top = v9.getTop();
                    if (Math.abs(top - this.f54399g0) < Math.abs(top - this.f54402i0)) {
                        i12 = 6;
                    }
                }
                i12 = 4;
            }
            P(v9, i12, false);
            this.f54413r0 = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean w(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        if (!v9.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i10 = this.f54409n0;
        if (i10 == 1 && actionMasked == 0) {
            return true;
        }
        H2.d dVar = this.f54410o0;
        if (dVar != null && (this.f54408m0 || i10 == 1)) {
            dVar.j(motionEvent);
        }
        if (actionMasked == 0) {
            this.f54369B0 = -1;
            this.f54370C0 = -1;
            VelocityTracker velocityTracker = this.f54423z0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f54423z0 = null;
            }
        }
        if (this.f54423z0 == null) {
            this.f54423z0 = VelocityTracker.obtain();
        }
        this.f54423z0.addMovement(motionEvent);
        if (this.f54410o0 != null && ((this.f54408m0 || this.f54409n0 == 1) && actionMasked == 2 && !this.f54411p0)) {
            float fAbs = Math.abs(this.f54370C0 - motionEvent.getY());
            H2.d dVar2 = this.f54410o0;
            if (fAbs > dVar2.f6032b) {
                dVar2.b(v9, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f54411p0;
    }

    public final void x(c cVar) {
        ArrayList<c> arrayList = this.f54422y0;
        if (arrayList.contains(cVar)) {
            return;
        }
        arrayList.add(cVar);
    }

    public final void y() {
        int iA = A();
        if (this.f54388b) {
            this.f54402i0 = Math.max(this.f54417v0 - iA, this.f54397f0);
        } else {
            this.f54402i0 = this.f54417v0 - iA;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    public final float z() {
        WeakReference<V> weakReference;
        WindowInsets rootWindowInsets;
        float f10;
        float f11 = 0.0f;
        if (this.f54403j != null && (weakReference = this.f54418w0) != null && weakReference.get() != null && Build.VERSION.SDK_INT >= 31) {
            V v9 = this.f54418w0.get();
            if (H() && (rootWindowInsets = v9.getRootWindowInsets()) != null) {
                float fI = this.f54403j.i();
                RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(0);
                if (roundedCorner != null) {
                    float radius = roundedCorner.getRadius();
                    if (radius <= 0.0f || fI <= 0.0f) {
                        f10 = 0.0f;
                    } else {
                        f10 = radius / fI;
                    }
                } else {
                    f10 = 0.0f;
                }
                g gVar = this.f54403j;
                float fA = gVar.f1316a.f1329a.f1353f.a(gVar.g());
                RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                if (roundedCorner2 != null) {
                    float radius2 = roundedCorner2.getRadius();
                    if (radius2 > 0.0f && fA > 0.0f) {
                        f11 = radius2 / fA;
                    }
                }
                return Math.max(f10, f11);
            }
        }
        return 0.0f;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends G2.a {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f54426c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f54427d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f54428e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f54429f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f54430g;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<d> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new d(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new d[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new d(parcel, null);
            }
        }

        public d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f54426c = parcel.readInt();
            this.f54427d = parcel.readInt();
            this.f54428e = parcel.readInt() == 1;
            this.f54429f = parcel.readInt() == 1;
            this.f54430g = parcel.readInt() == 1;
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f54426c);
            parcel.writeInt(this.f54427d);
            parcel.writeInt(this.f54428e ? 1 : 0);
            parcel.writeInt(this.f54429f ? 1 : 0);
            parcel.writeInt(this.f54430g ? 1 : 0);
        }

        public d(BottomSheetBehavior bottomSheetBehavior) {
            super(AbsSavedState.EMPTY_STATE);
            this.f54426c = bottomSheetBehavior.f54409n0;
            this.f54427d = bottomSheetBehavior.f54394e;
            this.f54428e = bottomSheetBehavior.f54388b;
            this.f54429f = bottomSheetBehavior.f54406k0;
            this.f54430g = bottomSheetBehavior.f54407l0;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i10;
        super(context, attributeSet);
        this.f54386a = 0;
        this.f54388b = true;
        this.l = -1;
        this.f54419x = -1;
        this.f54391c0 = new e();
        this.f54401h0 = 0.5f;
        this.f54404j0 = -1.0f;
        this.f54408m0 = true;
        this.f54409n0 = 4;
        this.f54414s0 = 0.1f;
        this.f54422y0 = new ArrayList<>();
        this.f54370C0 = -1;
        this.f54373F0 = new SparseIntArray();
        this.f54374G0 = new b();
        this.f54400h = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, We.a.f25038g);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f54405k = p480xf.c.a(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            this.f54387a0 = j.c(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
        }
        j jVar = this.f54387a0;
        if (jVar != null) {
            g gVar = new g(jVar);
            this.f54403j = gVar;
            gVar.k(context);
            ColorStateList colorStateList = this.f54405k;
            if (colorStateList != null) {
                this.f54403j.m(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f54403j.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z(), 1.0f);
        this.f54393d0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f54393d0.addUpdateListener(new p083df.b(this));
        this.f54404j0 = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.f54419x = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue != null && (i10 = typedValuePeekValue.data) == -1) {
            L(i10, false);
        } else {
            L(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -1), false);
        }
        K(typedArrayObtainStyledAttributes.getBoolean(8, false));
        this.f54375H = typedArrayObtainStyledAttributes.getBoolean(13, false);
        J(typedArrayObtainStyledAttributes.getBoolean(6, true));
        this.f54407l0 = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.f54408m0 = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.f54386a = typedArrayObtainStyledAttributes.getInt(10, 0);
        float f10 = typedArrayObtainStyledAttributes.getFloat(7, 0.5f);
        if (f10 > 0.0f && f10 < 1.0f) {
            this.f54401h0 = f10;
            if (this.f54418w0 != null) {
                this.f54399g0 = (int) ((1.0f - f10) * this.f54417v0);
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(5);
            if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
                int i11 = typedValuePeekValue2.data;
                if (i11 >= 0) {
                    this.f54395e0 = i11;
                    R(this.f54409n0, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
                if (dimensionPixelOffset >= 0) {
                    this.f54395e0 = dimensionPixelOffset;
                    R(this.f54409n0, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.f54392d = typedArrayObtainStyledAttributes.getInt(11, 500);
            this.f54376L = typedArrayObtainStyledAttributes.getBoolean(17, false);
            this.f54377M = typedArrayObtainStyledAttributes.getBoolean(18, false);
            this.f54378Q = typedArrayObtainStyledAttributes.getBoolean(19, false);
            this.f54379T = typedArrayObtainStyledAttributes.getBoolean(20, true);
            this.f54380U = typedArrayObtainStyledAttributes.getBoolean(14, false);
            this.f54381V = typedArrayObtainStyledAttributes.getBoolean(15, false);
            this.f54382W = typedArrayObtainStyledAttributes.getBoolean(16, false);
            this.f54385Z = typedArrayObtainStyledAttributes.getBoolean(23, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f54390c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
        public abstract void b(View view, float f10);

        public abstract void c(View view, int i10);

        public void a(View view) {
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void q(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int[] iArr) {
    }
}
