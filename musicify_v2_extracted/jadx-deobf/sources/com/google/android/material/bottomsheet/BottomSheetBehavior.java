package com.google.android.material.bottomsheet;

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
import com.google.android.exoplayer2.C16311C;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import p035Bd.C0354c;
import p037Bf.C0385g;
import p037Bf.C0388j;
import p118F9.C1357c;
import p132G2.AbstractC1485a;
import p153H2.C1884d;
import p195J3.C2446B;
import p472We.C7477a;
import p491Xe.C7829b;
import p605df.C18147b;
import p605df.C18148c;
import p605df.C18149d;
import p605df.C18153h;
import p605df.RunnableC18146a;
import p609e.C18191b;
import p788o3.C21044b;
import p855rf.C22957A;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24879a;
import p956xf.C25116c;
import p965y2.C25281j;
import tf.C23332e;
import tf.C23333f;
import tf.InterfaceC23329b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC8844c<V> implements InterfaceC23329b {

    /* JADX INFO: renamed from: A0 */
    public C23333f f55817A0;

    /* JADX INFO: renamed from: B0 */
    public int f55818B0;

    /* JADX INFO: renamed from: C0 */
    public int f55819C0;

    /* JADX INFO: renamed from: D0 */
    public boolean f55820D0;

    /* JADX INFO: renamed from: E0 */
    public HashMap f55821E0;

    /* JADX INFO: renamed from: F0 */
    public final SparseIntArray f55822F0;

    /* JADX INFO: renamed from: G0 */
    public final C17557b f55823G0;

    /* JADX INFO: renamed from: H */
    public boolean f55824H;

    /* JADX INFO: renamed from: L */
    public final boolean f55825L;

    /* JADX INFO: renamed from: M */
    public final boolean f55826M;

    /* JADX INFO: renamed from: Q */
    public final boolean f55827Q;

    /* JADX INFO: renamed from: T */
    public final boolean f55828T;

    /* JADX INFO: renamed from: U */
    public final boolean f55829U;

    /* JADX INFO: renamed from: V */
    public final boolean f55830V;

    /* JADX INFO: renamed from: W */
    public final boolean f55831W;

    /* JADX INFO: renamed from: X */
    public int f55832X;

    /* JADX INFO: renamed from: Y */
    public int f55833Y;

    /* JADX INFO: renamed from: Z */
    public final boolean f55834Z;

    /* JADX INFO: renamed from: a */
    public final int f55835a;

    /* JADX INFO: renamed from: a0 */
    public final C0388j f55836a0;

    /* JADX INFO: renamed from: b */
    public boolean f55837b;

    /* JADX INFO: renamed from: b0 */
    public boolean f55838b0;

    /* JADX INFO: renamed from: c */
    public final float f55839c;

    /* JADX INFO: renamed from: c0 */
    public final BottomSheetBehavior<V>.C17560e f55840c0;

    /* JADX INFO: renamed from: d */
    public final int f55841d;

    /* JADX INFO: renamed from: d0 */
    public final ValueAnimator f55842d0;

    /* JADX INFO: renamed from: e */
    public int f55843e;

    /* JADX INFO: renamed from: e0 */
    public final int f55844e0;

    /* JADX INFO: renamed from: f */
    public boolean f55845f;

    /* JADX INFO: renamed from: f0 */
    public int f55846f0;

    /* JADX INFO: renamed from: g */
    public int f55847g;

    /* JADX INFO: renamed from: g0 */
    public int f55848g0;

    /* JADX INFO: renamed from: h */
    public final int f55849h;

    /* JADX INFO: renamed from: h0 */
    public final float f55850h0;

    /* JADX INFO: renamed from: i0 */
    public int f55851i0;

    /* JADX INFO: renamed from: j */
    public final C0385g f55852j;

    /* JADX INFO: renamed from: j0 */
    public final float f55853j0;

    /* JADX INFO: renamed from: k */
    public final ColorStateList f55854k;

    /* JADX INFO: renamed from: k0 */
    public boolean f55855k0;

    /* JADX INFO: renamed from: l */
    public final int f55856l;

    /* JADX INFO: renamed from: l0 */
    public boolean f55857l0;

    /* JADX INFO: renamed from: m0 */
    public final boolean f55858m0;

    /* JADX INFO: renamed from: n0 */
    public int f55859n0;

    /* JADX INFO: renamed from: o0 */
    public C1884d f55860o0;

    /* JADX INFO: renamed from: p0 */
    public boolean f55861p0;

    /* JADX INFO: renamed from: q0 */
    public int f55862q0;

    /* JADX INFO: renamed from: r0 */
    public boolean f55863r0;

    /* JADX INFO: renamed from: s0 */
    public final float f55864s0;

    /* JADX INFO: renamed from: t0 */
    public int f55865t0;

    /* JADX INFO: renamed from: u0 */
    public int f55866u0;

    /* JADX INFO: renamed from: v0 */
    public int f55867v0;

    /* JADX INFO: renamed from: w0 */
    public WeakReference<V> f55868w0;

    /* JADX INFO: renamed from: x */
    public final int f55869x;

    /* JADX INFO: renamed from: x0 */
    public WeakReference<View> f55870x0;

    /* JADX INFO: renamed from: y */
    public int f55871y;

    /* JADX INFO: renamed from: y0 */
    public final ArrayList<AbstractC17558c> f55872y0;

    /* JADX INFO: renamed from: z0 */
    public VelocityTracker f55873z0;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C17556a extends AnimatorListenerAdapter {
        public C17556a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            bottomSheetBehavior.m22240N(5);
            WeakReference<V> weakReference = bottomSheetBehavior.f55868w0;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            bottomSheetBehavior.f55868w0.get().requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C17557b extends C1884d.c {
        public C17557b() {
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: a */
        public final int mo3165a(View view, int i10) {
            return view.getLeft();
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: b */
        public final int mo3166b(View view, int i10) {
            return C0354c.m562f(i10, BottomSheetBehavior.this.m22232F(), mo3168d());
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: d */
        public final int mo3168d() {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.f55855k0 ? bottomSheetBehavior.f55867v0 : bottomSheetBehavior.f55851i0;
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: h */
        public final void mo3172h(int i10) {
            if (i10 == 1) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f55858m0) {
                    bottomSheetBehavior.m22240N(1);
                }
            }
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: i */
        public final void mo3173i(View view, int i10, int i11) {
            BottomSheetBehavior.this.m22231B(i11);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x004c  */
        /* JADX WARN: Code duplicated, block: B:34:0x0085  */
        /* JADX WARN: Code duplicated, block: B:6:0x000d  */
        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: j */
        public final void mo3174j(View view, float f10, float f11) {
            int i10 = 6;
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            if (f11 < 0.0f) {
                if (bottomSheetBehavior.f55837b) {
                    i10 = 3;
                } else {
                    int top = view.getTop();
                    System.currentTimeMillis();
                    bottomSheetBehavior.getClass();
                    if (top <= bottomSheetBehavior.f55848g0) {
                        i10 = 3;
                    }
                }
            } else if (bottomSheetBehavior.f55855k0 && bottomSheetBehavior.m22241O(view, f11)) {
                if (Math.abs(f10) >= Math.abs(f11) || f11 <= bottomSheetBehavior.f55841d) {
                    if (view.getTop() > (bottomSheetBehavior.m22232F() + bottomSheetBehavior.f55867v0) / 2) {
                        i10 = 5;
                    } else if (bottomSheetBehavior.f55837b || Math.abs(view.getTop() - bottomSheetBehavior.m22232F()) < Math.abs(view.getTop() - bottomSheetBehavior.f55848g0)) {
                        i10 = 3;
                    }
                } else {
                    i10 = 5;
                }
            } else if (f11 == 0.0f || Math.abs(f10) > Math.abs(f11)) {
                int top2 = view.getTop();
                if (!bottomSheetBehavior.f55837b) {
                    int i11 = bottomSheetBehavior.f55848g0;
                    if (top2 < i11) {
                        if (top2 < Math.abs(top2 - bottomSheetBehavior.f55851i0)) {
                            i10 = 3;
                        } else {
                            bottomSheetBehavior.getClass();
                        }
                    } else if (Math.abs(top2 - i11) < Math.abs(top2 - bottomSheetBehavior.f55851i0)) {
                        bottomSheetBehavior.getClass();
                    } else {
                        i10 = 4;
                    }
                } else if (Math.abs(top2 - bottomSheetBehavior.f55846f0) < Math.abs(top2 - bottomSheetBehavior.f55851i0)) {
                    i10 = 3;
                } else {
                    i10 = 4;
                }
            } else if (bottomSheetBehavior.f55837b) {
                i10 = 4;
            } else {
                int top3 = view.getTop();
                if (Math.abs(top3 - bottomSheetBehavior.f55848g0) < Math.abs(top3 - bottomSheetBehavior.f55851i0)) {
                    bottomSheetBehavior.getClass();
                } else {
                    i10 = 4;
                }
            }
            bottomSheetBehavior.getClass();
            bottomSheetBehavior.m22242P(view, i10, true);
        }

        @Override // p153H2.C1884d.c
        /* JADX INFO: renamed from: k */
        public final boolean mo3175k(View view, int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.f55859n0;
            if (i11 == 1 || bottomSheetBehavior.f55820D0) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.f55818B0 == i10) {
                WeakReference<View> weakReference = bottomSheetBehavior.f55870x0;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            System.currentTimeMillis();
            WeakReference<V> weakReference2 = bottomSheetBehavior.f55868w0;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$e */
    /* JADX INFO: compiled from: MusicApp */
    public class C17560e {

        /* JADX INFO: renamed from: a */
        public int f55881a;

        /* JADX INFO: renamed from: b */
        public boolean f55882b;

        /* JADX INFO: renamed from: c */
        public final a f55883c = new a();

        /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C17560e c17560e = C17560e.this;
                c17560e.f55882b = false;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                C1884d c1884d = bottomSheetBehavior.f55860o0;
                if (c1884d != null && c1884d.m3152g()) {
                    c17560e.m22255a(c17560e.f55881a);
                } else if (bottomSheetBehavior.f55859n0 == 2) {
                    bottomSheetBehavior.m22240N(c17560e.f55881a);
                }
            }
        }

        public C17560e() {
        }

        /* JADX INFO: renamed from: a */
        public final void m22255a(int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            WeakReference<V> weakReference = bottomSheetBehavior.f55868w0;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f55881a = i10;
            if (this.f55882b) {
                return;
            }
            V v9 = bottomSheetBehavior.f55868w0.get();
            a aVar = this.f55883c;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            v9.postOnAnimation(aVar);
            this.f55882b = true;
        }
    }

    public BottomSheetBehavior() {
        this.f55835a = 0;
        this.f55837b = true;
        this.f55856l = -1;
        this.f55869x = -1;
        this.f55840c0 = new C17560e();
        this.f55850h0 = 0.5f;
        this.f55853j0 = -1.0f;
        this.f55858m0 = true;
        this.f55859n0 = 4;
        this.f55864s0 = 0.1f;
        this.f55872y0 = new ArrayList<>();
        this.f55819C0 = -1;
        this.f55822F0 = new SparseIntArray();
        this.f55823G0 = new C17557b();
    }

    /* JADX INFO: renamed from: C */
    public static View m22227C(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        if (C24861E.d.m30939h(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View viewM22227C = m22227C(viewGroup.getChildAt(i10));
            if (viewM22227C != null) {
                return viewM22227C;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    public static <V extends View> BottomSheetBehavior<V> m22228D(V v9) {
        ViewGroup.LayoutParams layoutParams = v9.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.C8847f)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.AbstractC8844c abstractC8844c = ((CoordinatorLayout.C8847f) layoutParams).f30910a;
        if (abstractC8844c instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) abstractC8844c;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    /* JADX INFO: renamed from: E */
    public static int m22229E(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), C16311C.BUFFER_FLAG_ENCRYPTED);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: A */
    public final int m22230A() {
        int iMin;
        int i10;
        int i11;
        if (this.f55845f) {
            iMin = Math.min(Math.max(this.f55847g, this.f55867v0 - ((this.f55866u0 * 9) / 16)), this.f55865t0);
            i10 = this.f55832X;
        } else {
            if (!this.f55824H && !this.f55825L && (i11 = this.f55871y) > 0) {
                return Math.max(this.f55843e, i11 + this.f55849h);
            }
            iMin = this.f55843e;
            i10 = this.f55832X;
        }
        return iMin + i10;
    }

    /* JADX INFO: renamed from: B */
    public final void m22231B(int i10) {
        float f10;
        float fM22232F;
        V v9 = this.f55868w0.get();
        if (v9 != null) {
            ArrayList<AbstractC17558c> arrayList = this.f55872y0;
            if (arrayList.isEmpty()) {
                return;
            }
            int i11 = this.f55851i0;
            if (i10 > i11 || i11 == m22232F()) {
                int i12 = this.f55851i0;
                f10 = i12 - i10;
                fM22232F = this.f55867v0 - i12;
            } else {
                int i13 = this.f55851i0;
                f10 = i13 - i10;
                fM22232F = i13 - m22232F();
            }
            float f11 = f10 / fM22232F;
            for (int i14 = 0; i14 < arrayList.size(); i14++) {
                arrayList.get(i14).mo15934b(v9, f11);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final int m22232F() {
        if (this.f55837b) {
            return this.f55846f0;
        }
        return Math.max(this.f55844e0, this.f55828T ? 0 : this.f55833Y);
    }

    /* JADX INFO: renamed from: G */
    public final int m22233G(int i10) {
        if (i10 == 3) {
            return m22232F();
        }
        if (i10 == 4) {
            return this.f55851i0;
        }
        if (i10 == 5) {
            return this.f55867v0;
        }
        if (i10 == 6) {
            return this.f55848g0;
        }
        throw new IllegalArgumentException(C1357c.m2282a(i10, "Invalid state to get top offset: "));
    }

    /* JADX INFO: renamed from: H */
    public final boolean m22234H() {
        WeakReference<V> weakReference = this.f55868w0;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            this.f55868w0.get().getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: I */
    public final void m22235I(AbstractC17558c abstractC17558c) {
        this.f55872y0.remove(abstractC17558c);
    }

    /* JADX INFO: renamed from: J */
    public final void m22236J(boolean z10) {
        if (this.f55837b == z10) {
            return;
        }
        this.f55837b = z10;
        if (this.f55868w0 != null) {
            m22252y();
        }
        m22240N((this.f55837b && this.f55859n0 == 6) ? 3 : this.f55859n0);
        m22244R(this.f55859n0, true);
        m22243Q();
    }

    /* JADX INFO: renamed from: K */
    public final void m22237K(boolean z10) {
        if (this.f55855k0 != z10) {
            this.f55855k0 = z10;
            if (!z10 && this.f55859n0 == 5) {
                m22239M(4);
            }
            m22243Q();
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m22238L(int i10, boolean z10) {
        if (i10 == -1) {
            if (this.f55845f) {
                return;
            } else {
                this.f55845f = true;
            }
        } else {
            if (!this.f55845f && this.f55843e == i10) {
                return;
            }
            this.f55845f = false;
            this.f55843e = Math.max(0, i10);
        }
        m22246T(z10);
    }

    /* JADX INFO: renamed from: M */
    public final void m22239M(int i10) {
        if (i10 == 1 || i10 == 2) {
            throw new IllegalArgumentException(C2446B.m3847a(new StringBuilder("STATE_"), i10 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (this.f55855k0 || i10 != 5) {
            int i11 = (i10 == 6 && this.f55837b && m22233G(i10) <= this.f55846f0) ? 3 : i10;
            WeakReference<V> weakReference = this.f55868w0;
            if (weakReference == null || weakReference.get() == null) {
                m22240N(i10);
                return;
            }
            V v9 = this.f55868w0.get();
            RunnableC18146a runnableC18146a = new RunnableC18146a(this, v9, i11);
            ViewParent parent = v9.getParent();
            if (parent != null && parent.isLayoutRequested()) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                if (v9.isAttachedToWindow()) {
                    v9.post(runnableC18146a);
                    return;
                }
            }
            runnableC18146a.run();
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m22240N(int i10) {
        V v9;
        if (this.f55859n0 == i10) {
            return;
        }
        this.f55859n0 = i10;
        if (i10 != 4 && i10 != 3 && i10 != 6) {
            boolean z10 = this.f55855k0;
        }
        WeakReference<V> weakReference = this.f55868w0;
        if (weakReference == null || (v9 = weakReference.get()) == null) {
            return;
        }
        int i11 = 0;
        if (i10 == 3) {
            m22245S(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            m22245S(false);
        }
        m22244R(i10, true);
        while (true) {
            ArrayList<AbstractC17558c> arrayList = this.f55872y0;
            if (i11 >= arrayList.size()) {
                m22243Q();
                return;
            } else {
                arrayList.get(i11).mo15935c(v9, i10);
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public final boolean m22241O(View view, float f10) {
        if (this.f55857l0) {
            return true;
        }
        if (view.getTop() < this.f55851i0) {
            return false;
        }
        return Math.abs(((f10 * this.f55864s0) + ((float) view.getTop())) - ((float) this.f55851i0)) / ((float) m22230A()) > 0.5f;
    }

    /* JADX INFO: renamed from: P */
    public final void m22242P(View view, int i10, boolean z10) {
        int iM22233G = m22233G(i10);
        C1884d c1884d = this.f55860o0;
        if (c1884d == null || (!z10 ? c1884d.m3163r(view, view.getLeft(), iM22233G) : c1884d.m3161p(view.getLeft(), iM22233G))) {
            m22240N(i10);
            return;
        }
        m22240N(2);
        m22244R(i10, true);
        this.f55840c0.m22255a(i10);
    }

    /* JADX INFO: renamed from: Q */
    public final void m22243Q() {
        V v9;
        int iM31347a;
        WeakReference<V> weakReference = this.f55868w0;
        if (weakReference == null || (v9 = weakReference.get()) == null) {
            return;
        }
        C24861E.m30924i(v9, 524288);
        C24861E.m30921f(v9, 0);
        C24861E.m30924i(v9, 262144);
        C24861E.m30921f(v9, 0);
        C24861E.m30924i(v9, 1048576);
        C24861E.m30921f(v9, 0);
        SparseIntArray sparseIntArray = this.f55822F0;
        int i10 = sparseIntArray.get(0, -1);
        if (i10 != -1) {
            C24861E.m30924i(v9, i10);
            C24861E.m30921f(v9, 0);
            sparseIntArray.delete(0);
        }
        if (!this.f55837b && this.f55859n0 != 6) {
            String string = v9.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            C18149d c18149d = new C18149d(this, 6);
            ArrayList arrayListM30919d = C24861E.m30919d(v9);
            int i11 = 0;
            while (true) {
                if (i11 >= arrayListM30919d.size()) {
                    int i12 = -1;
                    for (int i13 = 0; i13 < 32 && i12 == -1; i13++) {
                        int i14 = C24861E.f84631b[i13];
                        boolean z10 = true;
                        for (int i15 = 0; i15 < arrayListM30919d.size(); i15++) {
                            z10 &= ((C25281j.a) arrayListM30919d.get(i15)).m31347a() != i14;
                        }
                        if (z10) {
                            i12 = i14;
                        }
                    }
                    iM31347a = i12;
                    break;
                }
                if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((C25281j.a) arrayListM30919d.get(i11)).f86700a).getLabel())) {
                    iM31347a = ((C25281j.a) arrayListM30919d.get(i11)).m31347a();
                    break;
                }
                i11++;
            }
            if (iM31347a != -1) {
                C25281j.a aVar = new C25281j.a(null, iM31347a, string, c18149d, null);
                View.AccessibilityDelegate accessibilityDelegateM30958a = C24861E.i.m30958a(v9);
                C24879a c24879a = accessibilityDelegateM30958a == null ? null : accessibilityDelegateM30958a instanceof C24879a.a ? ((C24879a.a) accessibilityDelegateM30958a).f84690a : new C24879a(accessibilityDelegateM30958a);
                if (c24879a == null) {
                    c24879a = new C24879a();
                }
                C24861E.m30926k(v9, c24879a);
                C24861E.m30924i(v9, aVar.m31347a());
                C24861E.m30919d(v9).add(aVar);
                C24861E.m30921f(v9, 0);
            }
            sparseIntArray.put(0, iM31347a);
        }
        if (this.f55855k0 && this.f55859n0 != 5) {
            C24861E.m30925j(v9, C25281j.a.f86695n, new C18149d(this, 5));
        }
        int i16 = this.f55859n0;
        if (i16 == 3) {
            C24861E.m30925j(v9, C25281j.a.f86694m, new C18149d(this, this.f55837b ? 4 : 6));
            return;
        }
        if (i16 == 4) {
            C24861E.m30925j(v9, C25281j.a.f86693l, new C18149d(this, this.f55837b ? 3 : 6));
        } else {
            if (i16 != 6) {
                return;
            }
            C24861E.m30925j(v9, C25281j.a.f86694m, new C18149d(this, 4));
            C24861E.m30925j(v9, C25281j.a.f86693l, new C18149d(this, 3));
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m22244R(int i10, boolean z10) {
        C0385g c0385g = this.f55852j;
        ValueAnimator valueAnimator = this.f55842d0;
        if (i10 == 2) {
            return;
        }
        boolean z11 = this.f55859n0 == 3 && (this.f55834Z || m22234H());
        if (this.f55838b0 == z11 || c0385g == null) {
            return;
        }
        this.f55838b0 = z11;
        if (!z10 || valueAnimator == null) {
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            c0385g.m668n(this.f55838b0 ? m22253z() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            valueAnimator.reverse();
        } else {
            valueAnimator.setFloatValues(c0385g.f1299a.f1321i, z11 ? m22253z() : 1.0f);
            valueAnimator.start();
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m22245S(boolean z10) {
        WeakReference<V> weakReference = this.f55868w0;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.f55821E0 != null) {
                    return;
                } else {
                    this.f55821E0 = new HashMap(childCount);
                }
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (childAt != this.f55868w0.get() && z10) {
                    this.f55821E0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z10) {
                return;
            }
            this.f55821E0 = null;
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m22246T(boolean z10) {
        V v9;
        if (this.f55868w0 != null) {
            m22252y();
            if (this.f55859n0 != 4 || (v9 = this.f55868w0.get()) == null) {
                return;
            }
            if (z10) {
                m22239M(4);
            } else {
                v9.requestLayout();
            }
        }
    }

    @Override // tf.InterfaceC23329b
    /* JADX INFO: renamed from: a */
    public final void mo22247a(C18191b c18191b) {
        C23333f c23333f = this.f55817A0;
        if (c23333f == null) {
            return;
        }
        C18191b c18191b2 = c23333f.f78000f;
        c23333f.f78000f = c18191b;
        if (c18191b2 == null) {
            return;
        }
        c23333f.m29638b(c18191b.f58502c);
    }

    @Override // tf.InterfaceC23329b
    /* JADX INFO: renamed from: b */
    public final void mo22248b() {
        C23333f c23333f = this.f55817A0;
        if (c23333f == null) {
            return;
        }
        C18191b c18191b = c23333f.f78000f;
        c23333f.f78000f = null;
        if (c18191b == null) {
            return;
        }
        AnimatorSet animatorSetM29637a = c23333f.m29637a();
        animatorSetM29637a.setDuration(c23333f.f77999e);
        animatorSetM29637a.start();
    }

    @Override // tf.InterfaceC23329b
    /* JADX INFO: renamed from: c */
    public final void mo22249c(C18191b c18191b) {
        C23333f c23333f = this.f55817A0;
        if (c23333f == null) {
            return;
        }
        c23333f.f78000f = c18191b;
    }

    @Override // tf.InterfaceC23329b
    /* JADX INFO: renamed from: d */
    public final void mo22250d() {
        C23333f c23333f = this.f55817A0;
        if (c23333f == null) {
            return;
        }
        C18191b c18191b = c23333f.f78000f;
        c23333f.f78000f = null;
        if (c18191b == null || Build.VERSION.SDK_INT < 34) {
            m22239M(this.f55855k0 ? 5 : 4);
            return;
        }
        boolean z10 = this.f55855k0;
        int i10 = c23333f.f77998d;
        int i11 = c23333f.f77997c;
        float f10 = c18191b.f58502c;
        if (!z10) {
            AnimatorSet animatorSetM29637a = c23333f.m29637a();
            animatorSetM29637a.setDuration(C7829b.m10267c(f10, i11, i10));
            animatorSetM29637a.start();
            m22239M(4);
            return;
        }
        C17556a c17556a = new C17556a();
        V v9 = c23333f.f77996b;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v9, (Property<V, Float>) View.TRANSLATION_Y, v9.getScaleY() * v9.getHeight());
        objectAnimatorOfFloat.setInterpolator(new C21044b());
        objectAnimatorOfFloat.setDuration(C7829b.m10267c(f10, i11, i10));
        objectAnimatorOfFloat.addListener(new C23332e(c23333f));
        objectAnimatorOfFloat.addListener(c17556a);
        objectAnimatorOfFloat.start();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: h */
    public final void mo11615h(CoordinatorLayout.C8847f c8847f) {
        this.f55868w0 = null;
        this.f55860o0 = null;
        this.f55817A0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: k */
    public final void mo11618k() {
        this.f55868w0 = null;
        this.f55860o0 = null;
        this.f55817A0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: l */
    public boolean mo10434l(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        int i10;
        C1884d c1884d;
        if (!v9.isShown() || !this.f55858m0) {
            this.f55861p0 = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f55818B0 = -1;
            this.f55819C0 = -1;
            VelocityTracker velocityTracker = this.f55873z0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f55873z0 = null;
            }
        }
        if (this.f55873z0 == null) {
            this.f55873z0 = VelocityTracker.obtain();
        }
        this.f55873z0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x10 = (int) motionEvent.getX();
            this.f55819C0 = (int) motionEvent.getY();
            if (this.f55859n0 != 2) {
                WeakReference<View> weakReference = this.f55870x0;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.m11603l(view, x10, this.f55819C0)) {
                    this.f55818B0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f55820D0 = true;
                }
            }
            this.f55861p0 = this.f55818B0 == -1 && !coordinatorLayout.m11603l(v9, x10, this.f55819C0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f55820D0 = false;
            this.f55818B0 = -1;
            if (this.f55861p0) {
                this.f55861p0 = false;
                return false;
            }
        }
        if (this.f55861p0 || (c1884d = this.f55860o0) == null || !c1884d.m3162q(motionEvent)) {
            WeakReference<View> weakReference2 = this.f55870x0;
            View view2 = weakReference2 != null ? weakReference2.get() : null;
            if (actionMasked != 2 || view2 == null || this.f55861p0 || this.f55859n0 == 1 || coordinatorLayout.m11603l(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f55860o0 == null || (i10 = this.f55819C0) == -1 || Math.abs(i10 - motionEvent.getY()) <= this.f55860o0.f6080b) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: m */
    public boolean mo10441m(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        int i11 = this.f55869x;
        C0385g c0385g = this.f55852j;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        if (coordinatorLayout.getFitsSystemWindows() && !v9.getFitsSystemWindows()) {
            v9.setFitsSystemWindows(true);
        }
        int i12 = 0;
        if (this.f55868w0 == null) {
            this.f55847g = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            boolean z10 = (this.f55824H || this.f55845f) ? false : true;
            if (this.f55825L || this.f55826M || this.f55827Q || this.f55829U || this.f55830V || this.f55831W || z10) {
                C22957A.m29276b(v9, new C18148c(this, z10));
            }
            C24861E.m30928m(v9, new C18153h(v9));
            this.f55868w0 = new WeakReference<>(v9);
            this.f55817A0 = new C23333f(v9);
            if (c0385g != null) {
                v9.setBackground(c0385g);
                float fM30935d = this.f55853j0;
                if (fM30935d == -1.0f) {
                    fM30935d = C24861E.d.m30935d(v9);
                }
                c0385g.m666l(fM30935d);
            } else {
                ColorStateList colorStateList = this.f55854k;
                if (colorStateList != null) {
                    C24861E.d.m30940i(v9, colorStateList);
                }
            }
            m22243Q();
            if (v9.getImportantForAccessibility() == 0) {
                v9.setImportantForAccessibility(1);
            }
        }
        if (this.f55860o0 == null) {
            this.f55860o0 = new C1884d(coordinatorLayout.getContext(), coordinatorLayout, this.f55823G0);
        }
        int top = v9.getTop();
        coordinatorLayout.m11605q(v9, i10);
        this.f55866u0 = coordinatorLayout.getWidth();
        this.f55867v0 = coordinatorLayout.getHeight();
        int height = v9.getHeight();
        this.f55865t0 = height;
        int iMin = this.f55867v0;
        int i13 = iMin - height;
        int i14 = this.f55833Y;
        if (i13 < i14) {
            if (this.f55828T) {
                if (i11 != -1) {
                    iMin = Math.min(iMin, i11);
                }
                this.f55865t0 = iMin;
            } else {
                int iMin2 = iMin - i14;
                if (i11 != -1) {
                    iMin2 = Math.min(iMin2, i11);
                }
                this.f55865t0 = iMin2;
            }
        }
        this.f55846f0 = Math.max(0, this.f55867v0 - this.f55865t0);
        this.f55848g0 = (int) ((1.0f - this.f55850h0) * this.f55867v0);
        m22252y();
        int i15 = this.f55859n0;
        if (i15 == 3) {
            v9.offsetTopAndBottom(m22232F());
        } else if (i15 == 6) {
            v9.offsetTopAndBottom(this.f55848g0);
        } else if (this.f55855k0 && i15 == 5) {
            v9.offsetTopAndBottom(this.f55867v0);
        } else if (i15 == 4) {
            v9.offsetTopAndBottom(this.f55851i0);
        } else if (i15 == 1 || i15 == 2) {
            v9.offsetTopAndBottom(top - v9.getTop());
        }
        m22244R(this.f55859n0, false);
        this.f55870x0 = new WeakReference<>(m22227C(v9));
        while (true) {
            ArrayList<AbstractC17558c> arrayList = this.f55872y0;
            if (i12 >= arrayList.size()) {
                return true;
            }
            arrayList.get(i12).mo22254a(v9);
            i12++;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: n */
    public final boolean mo10439n(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(m22229E(i10, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.f55856l, marginLayoutParams.width), m22229E(i12, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.f55869x, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: o */
    public boolean mo11619o(View view) {
        WeakReference<View> weakReference = this.f55870x0;
        return (weakReference == null || view != weakReference.get() || this.f55859n0 == 3) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: p */
    public void mo11620p(CoordinatorLayout coordinatorLayout, V v9, View view, int i10, int i11, int[] iArr, int i12) {
        boolean z10 = this.f55858m0;
        if (i12 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.f55870x0;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v9.getTop();
        int i13 = top - i11;
        if (i11 > 0) {
            if (i13 < m22232F()) {
                int iM22232F = top - m22232F();
                iArr[1] = iM22232F;
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                v9.offsetTopAndBottom(-iM22232F);
                m22240N(3);
            } else {
                if (!z10) {
                    return;
                }
                iArr[1] = i11;
                WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                v9.offsetTopAndBottom(-i11);
                m22240N(1);
            }
        } else if (i11 < 0 && !view.canScrollVertically(-1)) {
            int i14 = this.f55851i0;
            if (i13 > i14 && !this.f55855k0) {
                int i15 = top - i14;
                iArr[1] = i15;
                WeakHashMap<View, C24873Q> weakHashMap3 = C24861E.f84630a;
                v9.offsetTopAndBottom(-i15);
                m22240N(4);
            } else {
                if (!z10) {
                    return;
                }
                iArr[1] = i11;
                WeakHashMap<View, C24873Q> weakHashMap4 = C24861E.f84630a;
                v9.offsetTopAndBottom(-i11);
                m22240N(1);
            }
        }
        m22231B(v9.getTop());
        this.f55862q0 = i11;
        this.f55863r0 = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: s */
    public void mo11623s(CoordinatorLayout coordinatorLayout, V v9, Parcelable parcelable) {
        C17559d c17559d = (C17559d) parcelable;
        Parcelable parcelable2 = c17559d.f4562a;
        int i10 = this.f55835a;
        if (i10 != 0) {
            if (i10 == -1 || (i10 & 1) == 1) {
                this.f55843e = c17559d.f55877d;
            }
            if (i10 == -1 || (i10 & 2) == 2) {
                this.f55837b = c17559d.f55878e;
            }
            if (i10 == -1 || (i10 & 4) == 4) {
                this.f55855k0 = c17559d.f55879f;
            }
            if (i10 == -1 || (i10 & 8) == 8) {
                this.f55857l0 = c17559d.f55880g;
            }
        }
        int i11 = c17559d.f55876c;
        if (i11 == 1 || i11 == 2) {
            this.f55859n0 = 4;
        } else {
            this.f55859n0 = i11;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: t */
    public Parcelable mo11624t(CoordinatorLayout coordinatorLayout, V v9) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new C17559d(this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: u */
    public final boolean mo11625u(CoordinatorLayout coordinatorLayout, V v9, View view, View view2, int i10, int i11) {
        this.f55862q0 = 0;
        this.f55863r0 = false;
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
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: v */
    public void mo11626v(CoordinatorLayout coordinatorLayout, V v9, View view, int i10) {
        int top;
        int top2;
        int i11;
        float yVelocity;
        int i12 = 3;
        if (v9.getTop() == m22232F()) {
            m22240N(3);
            return;
        }
        WeakReference<View> weakReference = this.f55870x0;
        if (weakReference != null && view == weakReference.get() && this.f55863r0) {
            if (this.f55862q0 > 0) {
                if (!this.f55837b && v9.getTop() > this.f55848g0) {
                    i12 = 6;
                }
            } else if (this.f55855k0) {
                VelocityTracker velocityTracker = this.f55873z0;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, this.f55839c);
                    yVelocity = this.f55873z0.getYVelocity(this.f55818B0);
                }
                if (m22241O(v9, yVelocity)) {
                    i12 = 5;
                } else if (this.f55862q0 == 0) {
                    top2 = v9.getTop();
                    if (this.f55837b) {
                        i11 = this.f55848g0;
                        if (top2 < i11) {
                            if (top2 >= Math.abs(top2 - this.f55851i0)) {
                            }
                        } else if (Math.abs(top2 - i11) < Math.abs(top2 - this.f55851i0)) {
                            i12 = 4;
                        }
                        i12 = 6;
                    } else if (Math.abs(top2 - this.f55846f0) >= Math.abs(top2 - this.f55851i0)) {
                        i12 = 4;
                    }
                } else {
                    if (!this.f55837b) {
                        top = v9.getTop();
                        if (Math.abs(top - this.f55848g0) < Math.abs(top - this.f55851i0)) {
                            i12 = 6;
                        }
                    }
                    i12 = 4;
                }
            } else if (this.f55862q0 == 0) {
                top2 = v9.getTop();
                if (this.f55837b) {
                    i11 = this.f55848g0;
                    if (top2 < i11) {
                        if (top2 >= Math.abs(top2 - this.f55851i0)) {
                        }
                    } else if (Math.abs(top2 - i11) < Math.abs(top2 - this.f55851i0)) {
                        i12 = 4;
                    }
                    i12 = 6;
                } else if (Math.abs(top2 - this.f55846f0) >= Math.abs(top2 - this.f55851i0)) {
                    i12 = 4;
                }
            } else {
                if (!this.f55837b) {
                    top = v9.getTop();
                    if (Math.abs(top - this.f55848g0) < Math.abs(top - this.f55851i0)) {
                        i12 = 6;
                    }
                }
                i12 = 4;
            }
            m22242P(v9, i12, false);
            this.f55863r0 = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: w */
    public boolean mo10435w(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        if (!v9.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i10 = this.f55859n0;
        if (i10 == 1 && actionMasked == 0) {
            return true;
        }
        C1884d c1884d = this.f55860o0;
        if (c1884d != null && (this.f55858m0 || i10 == 1)) {
            c1884d.m3155j(motionEvent);
        }
        if (actionMasked == 0) {
            this.f55818B0 = -1;
            this.f55819C0 = -1;
            VelocityTracker velocityTracker = this.f55873z0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f55873z0 = null;
            }
        }
        if (this.f55873z0 == null) {
            this.f55873z0 = VelocityTracker.obtain();
        }
        this.f55873z0.addMovement(motionEvent);
        if (this.f55860o0 != null && ((this.f55858m0 || this.f55859n0 == 1) && actionMasked == 2 && !this.f55861p0)) {
            float fAbs = Math.abs(this.f55819C0 - motionEvent.getY());
            C1884d c1884d2 = this.f55860o0;
            if (fAbs > c1884d2.f6080b) {
                c1884d2.m3147b(v9, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f55861p0;
    }

    /* JADX INFO: renamed from: x */
    public final void m22251x(AbstractC17558c abstractC17558c) {
        ArrayList<AbstractC17558c> arrayList = this.f55872y0;
        if (arrayList.contains(abstractC17558c)) {
            return;
        }
        arrayList.add(abstractC17558c);
    }

    /* JADX INFO: renamed from: y */
    public final void m22252y() {
        int iM22230A = m22230A();
        if (this.f55837b) {
            this.f55851i0 = Math.max(this.f55867v0 - iM22230A, this.f55846f0);
        } else {
            this.f55851i0 = this.f55867v0 - iM22230A;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX INFO: renamed from: z */
    public final float m22253z() {
        WeakReference<V> weakReference;
        WindowInsets rootWindowInsets;
        float f10;
        float f11 = 0.0f;
        if (this.f55852j != null && (weakReference = this.f55868w0) != null && weakReference.get() != null && Build.VERSION.SDK_INT >= 31) {
            V v9 = this.f55868w0.get();
            if (m22234H() && (rootWindowInsets = v9.getRootWindowInsets()) != null) {
                float fM663i = this.f55852j.m663i();
                RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(0);
                if (roundedCorner != null) {
                    float radius = roundedCorner.getRadius();
                    if (radius <= 0.0f || fM663i <= 0.0f) {
                        f10 = 0.0f;
                    } else {
                        f10 = radius / fM663i;
                    }
                } else {
                    f10 = 0.0f;
                }
                C0385g c0385g = this.f55852j;
                float fMo650a = c0385g.f1299a.f1313a.f1338f.mo650a(c0385g.m661g());
                RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                if (roundedCorner2 != null) {
                    float radius2 = roundedCorner2.getRadius();
                    if (radius2 > 0.0f && fMo650a > 0.0f) {
                        f11 = radius2 / fMo650a;
                    }
                }
                return Math.max(f10, f11);
            }
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17559d extends AbstractC1485a {
        public static final Parcelable.Creator<C17559d> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public final int f55876c;

        /* JADX INFO: renamed from: d */
        public final int f55877d;

        /* JADX INFO: renamed from: e */
        public final boolean f55878e;

        /* JADX INFO: renamed from: f */
        public final boolean f55879f;

        /* JADX INFO: renamed from: g */
        public final boolean f55880g;

        /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<C17559d> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final C17559d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C17559d(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new C17559d[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new C17559d(parcel, null);
            }
        }

        public C17559d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f55876c = parcel.readInt();
            this.f55877d = parcel.readInt();
            this.f55878e = parcel.readInt() == 1;
            this.f55879f = parcel.readInt() == 1;
            this.f55880g = parcel.readInt() == 1;
        }

        @Override // p132G2.AbstractC1485a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f55876c);
            parcel.writeInt(this.f55877d);
            parcel.writeInt(this.f55878e ? 1 : 0);
            parcel.writeInt(this.f55879f ? 1 : 0);
            parcel.writeInt(this.f55880g ? 1 : 0);
        }

        public C17559d(BottomSheetBehavior bottomSheetBehavior) {
            super(AbsSavedState.EMPTY_STATE);
            this.f55876c = bottomSheetBehavior.f55859n0;
            this.f55877d = bottomSheetBehavior.f55843e;
            this.f55878e = bottomSheetBehavior.f55837b;
            this.f55879f = bottomSheetBehavior.f55855k0;
            this.f55880g = bottomSheetBehavior.f55857l0;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i10;
        super(context, attributeSet);
        this.f55835a = 0;
        this.f55837b = true;
        this.f55856l = -1;
        this.f55869x = -1;
        this.f55840c0 = new C17560e();
        this.f55850h0 = 0.5f;
        this.f55853j0 = -1.0f;
        this.f55858m0 = true;
        this.f55859n0 = 4;
        this.f55864s0 = 0.1f;
        this.f55872y0 = new ArrayList<>();
        this.f55819C0 = -1;
        this.f55822F0 = new SparseIntArray();
        this.f55823G0 = new C17557b();
        this.f55849h = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7477a.f25373g);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f55854k = C25116c.m31232a(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            this.f55836a0 = C0388j.m678c(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).m684a();
        }
        C0388j c0388j = this.f55836a0;
        if (c0388j != null) {
            C0385g c0385g = new C0385g(c0388j);
            this.f55852j = c0385g;
            c0385g.m665k(context);
            ColorStateList colorStateList = this.f55854k;
            if (colorStateList != null) {
                this.f55852j.m667m(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f55852j.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m22253z(), 1.0f);
        this.f55842d0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f55842d0.addUpdateListener(new C18147b(this));
        this.f55853j0 = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.f55856l = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.f55869x = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue != null && (i10 = typedValuePeekValue.data) == -1) {
            m22238L(i10, false);
        } else {
            m22238L(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -1), false);
        }
        m22237K(typedArrayObtainStyledAttributes.getBoolean(8, false));
        this.f55824H = typedArrayObtainStyledAttributes.getBoolean(13, false);
        m22236J(typedArrayObtainStyledAttributes.getBoolean(6, true));
        this.f55857l0 = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.f55858m0 = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.f55835a = typedArrayObtainStyledAttributes.getInt(10, 0);
        float f10 = typedArrayObtainStyledAttributes.getFloat(7, 0.5f);
        if (f10 > 0.0f && f10 < 1.0f) {
            this.f55850h0 = f10;
            if (this.f55868w0 != null) {
                this.f55848g0 = (int) ((1.0f - f10) * this.f55867v0);
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(5);
            if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
                int i11 = typedValuePeekValue2.data;
                if (i11 >= 0) {
                    this.f55844e0 = i11;
                    m22244R(this.f55859n0, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
                if (dimensionPixelOffset >= 0) {
                    this.f55844e0 = dimensionPixelOffset;
                    m22244R(this.f55859n0, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.f55841d = typedArrayObtainStyledAttributes.getInt(11, 500);
            this.f55825L = typedArrayObtainStyledAttributes.getBoolean(17, false);
            this.f55826M = typedArrayObtainStyledAttributes.getBoolean(18, false);
            this.f55827Q = typedArrayObtainStyledAttributes.getBoolean(19, false);
            this.f55828T = typedArrayObtainStyledAttributes.getBoolean(20, true);
            this.f55829U = typedArrayObtainStyledAttributes.getBoolean(14, false);
            this.f55830V = typedArrayObtainStyledAttributes.getBoolean(15, false);
            this.f55831W = typedArrayObtainStyledAttributes.getBoolean(16, false);
            this.f55834Z = typedArrayObtainStyledAttributes.getBoolean(23, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f55839c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC17558c {
        /* JADX INFO: renamed from: b */
        public abstract void mo15934b(View view, float f10);

        /* JADX INFO: renamed from: c */
        public abstract void mo15935c(View view, int i10);

        /* JADX INFO: renamed from: a */
        public void mo22254a(View view) {
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: q */
    public void mo11621q(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int[] iArr) {
    }
}
