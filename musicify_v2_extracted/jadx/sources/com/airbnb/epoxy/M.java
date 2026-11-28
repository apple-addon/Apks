package com.airbnb.epoxy;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class M {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RecyclerView f37426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RecyclerView.f<?> f37427g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f37429i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f37431k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L f37421a = new RecyclerView.k.a() { // from class: com.airbnb.epoxy.L
        @Override // androidx.recyclerview.widget.RecyclerView.k.a
        public final void a() {
            this.f37420a.d(false);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray<K> f37422b = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f37423c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f37424d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f37425e = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f37428h = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f37430j = true;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends RecyclerView.h {
        public a() {
        }

        public static boolean g(RecyclerView recyclerView) {
            return recyclerView == null || !(recyclerView.getAdapter() instanceof AbstractC3229f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void a() {
            M m10 = M.this;
            if (g(m10.f37426f)) {
                return;
            }
            m10.f37422b.clear();
            m10.f37423c.clear();
            m10.f37429i = true;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void d(int i10, int i11) {
            M m10 = M.this;
            if (g(m10.f37426f)) {
                return;
            }
            for (K k10 : m10.f37423c) {
                int i12 = k10.f37406b;
                if (i12 >= i10) {
                    m10.f37429i = true;
                    k10.f37406b = i12 + i11;
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void e(int i10, int i11) {
            M m10 = M.this;
            if (g(m10.f37426f) || g(m10.f37426f)) {
                return;
            }
            for (K k10 : m10.f37423c) {
                int i12 = k10.f37406b;
                if (i12 == i10) {
                    k10.f37406b = (i11 - i10) + i12;
                    m10.f37429i = true;
                } else if (i10 < i11) {
                    if (i10 + 1 <= i12 && i12 <= i11) {
                        k10.f37406b = i12 - 1;
                        m10.f37429i = true;
                    }
                } else if (i10 > i11 && i11 <= i12 && i12 < i10) {
                    k10.f37406b = i12 + 1;
                    m10.f37429i = true;
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void f(int i10, int i11) {
            M m10 = M.this;
            if (g(m10.f37426f)) {
                return;
            }
            for (K k10 : m10.f37423c) {
                int i12 = k10.f37406b;
                if (i12 >= i10) {
                    m10.f37429i = true;
                    k10.f37406b = i12 + (-i11);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends RecyclerView.s implements View.OnLayoutChangeListener, RecyclerView.p {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public final void b(View child) {
            kotlin.jvm.internal.l.g(child, "child");
            boolean z10 = child instanceof RecyclerView;
            M m10 = M.this;
            if (z10) {
                m10.f37428h.remove((RecyclerView) child);
            }
            if (!m10.f37429i) {
                m10.f(child, true);
            } else {
                m10.e(child);
                m10.f37429i = false;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void c(RecyclerView recyclerView, int i10, int i11) {
            kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
            M.this.d(true);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public final void d(View child) {
            kotlin.jvm.internal.l.g(child, "child");
            boolean z10 = child instanceof RecyclerView;
            M m10 = M.this;
            if (z10) {
                m10.h((RecyclerView) child);
            }
            m10.f(child, false);
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View recyclerView, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
            M.this.d(true);
        }
    }

    public void a(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        this.f37426f = recyclerView;
        b bVar = this.f37424d;
        recyclerView.j(bVar);
        recyclerView.addOnLayoutChangeListener(bVar);
        recyclerView.h(bVar);
        recyclerView.setTag(R.id.epoxy_visibility_tracker, this);
    }

    public final void b() {
        this.f37422b.clear();
        this.f37423c.clear();
    }

    public void c(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        b bVar = this.f37424d;
        recyclerView.l0(bVar);
        recyclerView.removeOnLayoutChangeListener(bVar);
        ArrayList arrayList = recyclerView.f33185i0;
        if (arrayList != null) {
            arrayList.remove(bVar);
        }
        recyclerView.setTag(R.id.epoxy_visibility_tracker, null);
        this.f37426f = null;
    }

    public final void d(boolean z10) {
        RecyclerView recyclerView = this.f37426f;
        if (recyclerView == null) {
            return;
        }
        RecyclerView.k itemAnimator = recyclerView.getItemAnimator();
        if (!z10 || itemAnimator == null) {
            e(null);
        } else if (itemAnimator.h(this.f37421a)) {
            e(null);
        }
    }

    public final void e(View view) {
        RecyclerView recyclerView = this.f37426f;
        if (recyclerView == null) {
            return;
        }
        RecyclerView.f<?> adapter = recyclerView.getAdapter();
        if (adapter != null && !kotlin.jvm.internal.l.c(this.f37427g, adapter)) {
            RecyclerView.f<?> fVar = this.f37427g;
            a aVar = this.f37425e;
            if (fVar != null) {
                fVar.v(aVar);
            }
            adapter.t(aVar);
            this.f37427g = adapter;
        }
        if (view != null) {
            f(view, true);
        }
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            if (childAt != null && childAt != view) {
                f(childAt, false);
            }
        }
    }

    public final void f(View view, boolean z10) {
        RecyclerView recyclerView = this.f37426f;
        if (recyclerView == null) {
            return;
        }
        RecyclerView.D dN = (view.getParent() == null || view.getParent() == recyclerView) ? recyclerView.N(view) : null;
        if (dN instanceof J) {
            J j10 = (J) dN;
            j10.s();
            AbstractC3243u abstractC3243u = j10.w;
            g(recyclerView, view, z10, j10);
            if (abstractC3243u instanceof Y) {
                for (J j11 : ((Y) abstractC3243u).f37441b) {
                    View view2 = j11.f33215a;
                    if (view2 instanceof RecyclerView) {
                        if (z10) {
                            kotlin.jvm.internal.l.e(view2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                            this.f37428h.remove((RecyclerView) view2);
                        } else {
                            kotlin.jvm.internal.l.e(view2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                            h((RecyclerView) view2);
                        }
                    }
                    View view3 = j11.f33215a;
                    kotlin.jvm.internal.l.f(view3, "groupChildHolder.itemView");
                    g(recyclerView, view3, z10, j11);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:73:0x0129  */
    public final void g(RecyclerView parent, View view, boolean z10, J j10) {
        boolean z11;
        M m10;
        boolean z12;
        View view2 = j10.f33215a;
        kotlin.jvm.internal.l.f(view2, "epoxyHolder.itemView");
        int iIdentityHashCode = System.identityHashCode(view2);
        SparseArray<K> sparseArray = this.f37422b;
        K k10 = sparseArray.get(iIdentityHashCode);
        if (k10 == null) {
            k10 = new K(Integer.valueOf(j10.c()));
            sparseArray.put(iIdentityHashCode, k10);
            this.f37423c.add(k10);
        } else if (j10.c() != -1) {
            K k11 = k10;
            if (k11.f37406b != j10.c()) {
                int iC = j10.c();
                k11.f37414j = false;
                k11.f37415k = false;
                k11.l = false;
                k11.f37406b = iC;
                k11.f37417n = null;
                k11.f37418o = null;
                k11.f37419p = null;
            }
        }
        K k12 = k10;
        kotlin.jvm.internal.l.g(parent, "parent");
        Rect rect = k12.f37405a;
        rect.setEmpty();
        boolean z13 = view2.getLocalVisibleRect(rect) && !z10;
        k12.f37407c = view2.getHeight();
        k12.f37408d = view2.getWidth();
        k12.f37411g = parent.getHeight();
        k12.f37412h = parent.getWidth();
        k12.f37409e = z13 ? rect.height() : 0;
        k12.f37410f = z13 ? rect.width() : 0;
        int visibility = view2.getVisibility();
        k12.f37416m = visibility;
        if (k12.f37407c <= 0 || k12.f37408d <= 0) {
            return;
        }
        boolean z14 = k12.f37415k;
        boolean z15 = !z10 && visibility == 0 && k12.f37409e > 0 && k12.f37410f > 0;
        k12.f37415k = z15;
        if (z15 != z14) {
            if (z15) {
                j10.v(0);
            } else {
                j10.v(1);
            }
        }
        Integer num = this.f37431k;
        if (num != null) {
            int iIntValue = num.intValue();
            boolean z16 = k12.f37413i;
            if (z10) {
                z12 = false;
            } else if (iIntValue != 0) {
                float f10 = ((k12.f37409e * k12.f37410f) / (k12.f37407c * k12.f37408d)) * 100;
                if (k12.f37416m != 0 || f10 < iIntValue) {
                    z12 = false;
                } else {
                    z12 = true;
                }
            } else if (k12.f37416m != 0 || k12.f37409e <= 0 || k12.f37410f <= 0) {
                z12 = false;
            } else {
                z12 = true;
            }
            k12.f37413i = z12;
            if (z12 != z16) {
                if (z12) {
                    j10.v(5);
                } else {
                    j10.v(6);
                }
            }
        }
        boolean z17 = k12.l;
        if (z10) {
            z11 = false;
        } else {
            int i10 = (k12.f37411g * k12.f37412h) / 2;
            int i11 = k12.f37407c * k12.f37408d;
            int i12 = k12.f37409e * k12.f37410f;
            if (k12.f37416m != 0 || (i11 < i10 ? i11 != i12 : i12 < i10)) {
                z11 = false;
            } else {
                z11 = true;
            }
        }
        k12.l = z11;
        if (z11 != z17) {
            if (z11) {
                j10.v(2);
            } else {
                j10.v(3);
            }
        }
        boolean z18 = k12.f37414j;
        boolean z19 = !z10 && k12.f37416m == 0 && k12.f37409e == k12.f37407c && k12.f37410f == k12.f37408d;
        k12.f37414j = z19;
        if (z19 != z18 && z19) {
            j10.v(4);
        }
        int i13 = k12.f37409e;
        Integer num2 = k12.f37417n;
        if (num2 != null && i13 == num2.intValue()) {
            int i14 = k12.f37410f;
            Integer num3 = k12.f37418o;
            if (num3 != null && i14 == num3.intValue()) {
                int i15 = k12.f37416m;
                Integer num4 = k12.f37419p;
                if (num4 != null && i15 == num4.intValue()) {
                    return;
                }
            }
        }
        if (this.f37430j) {
            if (k12.f37416m == 8) {
                j10.s();
                j10.f37401u.w(0.0f, 0.0f, 0, 0, j10.u());
            } else {
                float f11 = 100.0f / k12.f37407c;
                int i16 = k12.f37409e;
                float f12 = 100.0f / k12.f37408d;
                int i17 = k12.f37410f;
                j10.s();
                j10.f37401u.w(f11 * i16, f12 * i17, i16, i17, j10.u());
            }
        }
        k12.f37417n = Integer.valueOf(k12.f37409e);
        k12.f37418o = Integer.valueOf(k12.f37410f);
        k12.f37419p = Integer.valueOf(k12.f37416m);
        if (!(view instanceof RecyclerView) || (m10 = (M) this.f37428h.get(view)) == null) {
            return;
        }
        m10.d(true);
    }

    public final void h(RecyclerView recyclerView) {
        M m10 = (M) recyclerView.getTag(R.id.epoxy_visibility_tracker);
        if (m10 == null) {
            m10 = new M();
            m10.f37431k = this.f37431k;
            m10.a(recyclerView);
        }
        this.f37428h.put(recyclerView, m10);
    }
}
