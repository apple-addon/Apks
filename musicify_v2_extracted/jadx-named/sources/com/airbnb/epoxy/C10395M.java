package com.airbnb.epoxy;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.airbnb.epoxy.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C10395M {

    /* JADX INFO: renamed from: f */
    public RecyclerView f38014f;

    /* JADX INFO: renamed from: g */
    public RecyclerView.AbstractC9405f<?> f38015g;

    /* JADX INFO: renamed from: i */
    public boolean f38017i;

    /* JADX INFO: renamed from: k */
    public Integer f38019k;

    /* JADX INFO: renamed from: a */
    public final C10394L f38009a = new RecyclerView.AbstractC9410k.a() { // from class: com.airbnb.epoxy.L
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k.a
        /* JADX INFO: renamed from: a */
        public final void mo13557a() {
            this.f38008a.m14900d(false);
        }
    };

    /* JADX INFO: renamed from: b */
    public final SparseArray<C10393K> f38010b = new SparseArray<>();

    /* JADX INFO: renamed from: c */
    public final ArrayList f38011c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final b f38012d = new b();

    /* JADX INFO: renamed from: e */
    public final a f38013e = new a();

    /* JADX INFO: renamed from: h */
    public final HashMap f38016h = new HashMap();

    /* JADX INFO: renamed from: j */
    public final boolean f38018j = true;

    /* JADX INFO: renamed from: com.airbnb.epoxy.M$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends RecyclerView.AbstractC9407h {
        public a() {
        }

        /* JADX INFO: renamed from: g */
        public static boolean m14905g(RecyclerView recyclerView) {
            return recyclerView == null || !(recyclerView.getAdapter() instanceof AbstractC10420f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: a */
        public final void mo206a() {
            C10395M c10395m = C10395M.this;
            if (m14905g(c10395m.f38014f)) {
                return;
            }
            c10395m.f38010b.clear();
            c10395m.f38011c.clear();
            c10395m.f38017i = true;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: d */
        public final void mo209d(int i10, int i11) {
            C10395M c10395m = C10395M.this;
            if (m14905g(c10395m.f38014f)) {
                return;
            }
            for (C10393K c10393k : c10395m.f38011c) {
                int i12 = c10393k.f37993b;
                if (i12 >= i10) {
                    c10395m.f38017i = true;
                    c10393k.f37993b = i12 + i11;
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: e */
        public final void mo210e(int i10, int i11) {
            C10395M c10395m = C10395M.this;
            if (m14905g(c10395m.f38014f) || m14905g(c10395m.f38014f)) {
                return;
            }
            for (C10393K c10393k : c10395m.f38011c) {
                int i12 = c10393k.f37993b;
                if (i12 == i10) {
                    c10393k.f37993b = (i11 - i10) + i12;
                    c10395m.f38017i = true;
                } else if (i10 < i11) {
                    if (i10 + 1 <= i12 && i12 <= i11) {
                        c10393k.f37993b = i12 - 1;
                        c10395m.f38017i = true;
                    }
                } else if (i10 > i11 && i11 <= i12 && i12 < i10) {
                    c10393k.f37993b = i12 + 1;
                    c10395m.f38017i = true;
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: f */
        public final void mo211f(int i10, int i11) {
            C10395M c10395m = C10395M.this;
            if (m14905g(c10395m.f38014f)) {
                return;
            }
            for (C10393K c10393k : c10395m.f38011c) {
                int i12 = c10393k.f37993b;
                if (i12 >= i10) {
                    c10395m.f38017i = true;
                    c10393k.f37993b = i12 + (-i11);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.M$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends RecyclerView.AbstractC9418s implements View.OnLayoutChangeListener, RecyclerView.InterfaceC9415p {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9415p
        /* JADX INFO: renamed from: b */
        public final void mo506b(View child) {
            C19981l.m26525g(child, "child");
            boolean z10 = child instanceof RecyclerView;
            C10395M c10395m = C10395M.this;
            if (z10) {
                c10395m.f38016h.remove((RecyclerView) child);
            }
            if (!c10395m.f38017i) {
                c10395m.m14902f(child, true);
            } else {
                c10395m.m14901e(child);
                c10395m.f38017i = false;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
        /* JADX INFO: renamed from: c */
        public final void mo13323c(RecyclerView recyclerView, int i10, int i11) {
            C19981l.m26525g(recyclerView, "recyclerView");
            C10395M.this.m14900d(true);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9415p
        /* JADX INFO: renamed from: d */
        public final void mo507d(View child) {
            C19981l.m26525g(child, "child");
            boolean z10 = child instanceof RecyclerView;
            C10395M c10395m = C10395M.this;
            if (z10) {
                c10395m.m14904h((RecyclerView) child);
            }
            c10395m.m14902f(child, false);
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View recyclerView, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            C19981l.m26525g(recyclerView, "recyclerView");
            C10395M.this.m14900d(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo14696a(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        this.f38014f = recyclerView;
        b bVar = this.f38012d;
        recyclerView.m13478j(bVar);
        recyclerView.addOnLayoutChangeListener(bVar);
        recyclerView.m13474h(bVar);
        recyclerView.setTag(R.id.epoxy_visibility_tracker, this);
    }

    /* JADX INFO: renamed from: b */
    public final void m14899b() {
        this.f38010b.clear();
        this.f38011c.clear();
    }

    /* JADX INFO: renamed from: c */
    public void mo14697c(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        b bVar = this.f38012d;
        recyclerView.m13482l0(bVar);
        recyclerView.removeOnLayoutChangeListener(bVar);
        ArrayList arrayList = recyclerView.f33687i0;
        if (arrayList != null) {
            arrayList.remove(bVar);
        }
        recyclerView.setTag(R.id.epoxy_visibility_tracker, null);
        this.f38014f = null;
    }

    /* JADX INFO: renamed from: d */
    public final void m14900d(boolean z10) {
        RecyclerView recyclerView = this.f38014f;
        if (recyclerView == null) {
            return;
        }
        RecyclerView.AbstractC9410k itemAnimator = recyclerView.getItemAnimator();
        if (!z10 || itemAnimator == null) {
            m14901e(null);
        } else if (itemAnimator.m13554h(this.f38009a)) {
            m14901e(null);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m14901e(View view) {
        RecyclerView recyclerView = this.f38014f;
        if (recyclerView == null) {
            return;
        }
        RecyclerView.AbstractC9405f<?> adapter = recyclerView.getAdapter();
        if (adapter != null && !C19981l.m26521c(this.f38015g, adapter)) {
            RecyclerView.AbstractC9405f<?> abstractC9405f = this.f38015g;
            a aVar = this.f38013e;
            if (abstractC9405f != null) {
                abstractC9405f.m13540v(aVar);
            }
            adapter.m13538t(aVar);
            this.f38015g = adapter;
        }
        if (view != null) {
            m14902f(view, true);
        }
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            if (childAt != null && childAt != view) {
                m14902f(childAt, false);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m14902f(View view, boolean z10) {
        RecyclerView recyclerView = this.f38014f;
        if (recyclerView == null) {
            return;
        }
        RecyclerView.AbstractC9399D abstractC9399DM13453N = (view.getParent() == null || view.getParent() == recyclerView) ? recyclerView.m13453N(view) : null;
        if (abstractC9399DM13453N instanceof C10392J) {
            C10392J c10392j = (C10392J) abstractC9399DM13453N;
            c10392j.m14895s();
            AbstractC10467u abstractC10467u = c10392j.f37989w;
            m14903g(recyclerView, view, z10, c10392j);
            if (abstractC10467u instanceof C10406Y) {
                for (C10392J c10392j2 : ((C10406Y) abstractC10467u).f38029b) {
                    View view2 = c10392j2.f33718a;
                    if (view2 instanceof RecyclerView) {
                        if (z10) {
                            C19981l.m26523e(view2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                            this.f38016h.remove((RecyclerView) view2);
                        } else {
                            C19981l.m26523e(view2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                            m14904h((RecyclerView) view2);
                        }
                    }
                    View view3 = c10392j2.f33718a;
                    C19981l.m26524f(view3, "groupChildHolder.itemView");
                    m14903g(recyclerView, view3, z10, c10392j2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:73:0x0129  */
    /* JADX INFO: renamed from: g */
    public final void m14903g(RecyclerView parent, View view, boolean z10, C10392J c10392j) {
        boolean z11;
        C10395M c10395m;
        boolean z12;
        View view2 = c10392j.f33718a;
        C19981l.m26524f(view2, "epoxyHolder.itemView");
        int iIdentityHashCode = System.identityHashCode(view2);
        SparseArray<C10393K> sparseArray = this.f38010b;
        C10393K c10393k = sparseArray.get(iIdentityHashCode);
        if (c10393k == null) {
            c10393k = new C10393K(Integer.valueOf(c10392j.m13514c()));
            sparseArray.put(iIdentityHashCode, c10393k);
            this.f38011c.add(c10393k);
        } else if (c10392j.m13514c() != -1) {
            C10393K c10393k2 = c10393k;
            if (c10393k2.f37993b != c10392j.m13514c()) {
                int iM13514c = c10392j.m13514c();
                c10393k2.f38001j = false;
                c10393k2.f38002k = false;
                c10393k2.f38003l = false;
                c10393k2.f37993b = iM13514c;
                c10393k2.f38005n = null;
                c10393k2.f38006o = null;
                c10393k2.f38007p = null;
            }
        }
        C10393K c10393k3 = c10393k;
        C19981l.m26525g(parent, "parent");
        Rect rect = c10393k3.f37992a;
        rect.setEmpty();
        boolean z13 = view2.getLocalVisibleRect(rect) && !z10;
        c10393k3.f37994c = view2.getHeight();
        c10393k3.f37995d = view2.getWidth();
        c10393k3.f37998g = parent.getHeight();
        c10393k3.f37999h = parent.getWidth();
        c10393k3.f37996e = z13 ? rect.height() : 0;
        c10393k3.f37997f = z13 ? rect.width() : 0;
        int visibility = view2.getVisibility();
        c10393k3.f38004m = visibility;
        if (c10393k3.f37994c <= 0 || c10393k3.f37995d <= 0) {
            return;
        }
        boolean z14 = c10393k3.f38002k;
        boolean z15 = !z10 && visibility == 0 && c10393k3.f37996e > 0 && c10393k3.f37997f > 0;
        c10393k3.f38002k = z15;
        if (z15 != z14) {
            if (z15) {
                c10392j.m14898v(0);
            } else {
                c10392j.m14898v(1);
            }
        }
        Integer num = this.f38019k;
        if (num != null) {
            int iIntValue = num.intValue();
            boolean z16 = c10393k3.f38000i;
            if (z10) {
                z12 = false;
            } else if (iIntValue != 0) {
                float f10 = ((c10393k3.f37996e * c10393k3.f37997f) / (c10393k3.f37994c * c10393k3.f37995d)) * 100;
                if (c10393k3.f38004m != 0 || f10 < iIntValue) {
                    z12 = false;
                } else {
                    z12 = true;
                }
            } else if (c10393k3.f38004m != 0 || c10393k3.f37996e <= 0 || c10393k3.f37997f <= 0) {
                z12 = false;
            } else {
                z12 = true;
            }
            c10393k3.f38000i = z12;
            if (z12 != z16) {
                if (z12) {
                    c10392j.m14898v(5);
                } else {
                    c10392j.m14898v(6);
                }
            }
        }
        boolean z17 = c10393k3.f38003l;
        if (z10) {
            z11 = false;
        } else {
            int i10 = (c10393k3.f37998g * c10393k3.f37999h) / 2;
            int i11 = c10393k3.f37994c * c10393k3.f37995d;
            int i12 = c10393k3.f37996e * c10393k3.f37997f;
            if (c10393k3.f38004m != 0 || (i11 < i10 ? i11 != i12 : i12 < i10)) {
                z11 = false;
            } else {
                z11 = true;
            }
        }
        c10393k3.f38003l = z11;
        if (z11 != z17) {
            if (z11) {
                c10392j.m14898v(2);
            } else {
                c10392j.m14898v(3);
            }
        }
        boolean z18 = c10393k3.f38001j;
        boolean z19 = !z10 && c10393k3.f38004m == 0 && c10393k3.f37996e == c10393k3.f37994c && c10393k3.f37997f == c10393k3.f37995d;
        c10393k3.f38001j = z19;
        if (z19 != z18 && z19) {
            c10392j.m14898v(4);
        }
        int i13 = c10393k3.f37996e;
        Integer num2 = c10393k3.f38005n;
        if (num2 != null && i13 == num2.intValue()) {
            int i14 = c10393k3.f37997f;
            Integer num3 = c10393k3.f38006o;
            if (num3 != null && i14 == num3.intValue()) {
                int i15 = c10393k3.f38004m;
                Integer num4 = c10393k3.f38007p;
                if (num4 != null && i15 == num4.intValue()) {
                    return;
                }
            }
        }
        if (this.f38018j) {
            if (c10393k3.f38004m == 8) {
                c10392j.m14895s();
                c10392j.f37987u.mo2347w(0.0f, 0.0f, 0, 0, c10392j.m14897u());
            } else {
                float f11 = 100.0f / c10393k3.f37994c;
                int i16 = c10393k3.f37996e;
                float f12 = 100.0f / c10393k3.f37995d;
                int i17 = c10393k3.f37997f;
                c10392j.m14895s();
                c10392j.f37987u.mo2347w(f11 * i16, f12 * i17, i16, i17, c10392j.m14897u());
            }
        }
        c10393k3.f38005n = Integer.valueOf(c10393k3.f37996e);
        c10393k3.f38006o = Integer.valueOf(c10393k3.f37997f);
        c10393k3.f38007p = Integer.valueOf(c10393k3.f38004m);
        if (!(view instanceof RecyclerView) || (c10395m = (C10395M) this.f38016h.get(view)) == null) {
            return;
        }
        c10395m.m14900d(true);
    }

    /* JADX INFO: renamed from: h */
    public final void m14904h(RecyclerView recyclerView) {
        C10395M c10395m = (C10395M) recyclerView.getTag(R.id.epoxy_visibility_tracker);
        if (c10395m == null) {
            c10395m = new C10395M();
            c10395m.f38019k = this.f38019k;
            c10395m.mo14696a(recyclerView);
        }
        this.f38016h.put(recyclerView, c10395m);
    }
}
