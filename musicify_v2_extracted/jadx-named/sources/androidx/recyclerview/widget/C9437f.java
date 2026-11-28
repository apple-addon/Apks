package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p150H.C1787a;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: androidx.recyclerview.widget.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9437f {

    /* JADX INFO: renamed from: a */
    public final C9380B f33910a;

    /* JADX INFO: renamed from: b */
    public final a f33911b = new a();

    /* JADX INFO: renamed from: c */
    public final ArrayList f33912c = new ArrayList();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public long f33913a = 0;

        /* JADX INFO: renamed from: b */
        public a f33914b;

        /* JADX INFO: renamed from: a */
        public final void m13718a(int i10) {
            if (i10 < 64) {
                this.f33913a &= ~(1 << i10);
                return;
            }
            a aVar = this.f33914b;
            if (aVar != null) {
                aVar.m13718a(i10 - 64);
            }
        }

        /* JADX INFO: renamed from: b */
        public final int m13719b(int i10) {
            a aVar = this.f33914b;
            if (aVar == null) {
                if (i10 >= 64) {
                    return Long.bitCount(this.f33913a);
                }
                return Long.bitCount(((1 << i10) - 1) & this.f33913a);
            }
            if (i10 < 64) {
                return Long.bitCount(((1 << i10) - 1) & this.f33913a);
            }
            return Long.bitCount(this.f33913a) + aVar.m13719b(i10 - 64);
        }

        /* JADX INFO: renamed from: c */
        public final void m13720c() {
            if (this.f33914b == null) {
                this.f33914b = new a();
            }
        }

        /* JADX INFO: renamed from: d */
        public final boolean m13721d(int i10) {
            if (i10 < 64) {
                return ((1 << i10) & this.f33913a) != 0;
            }
            m13720c();
            return this.f33914b.m13721d(i10 - 64);
        }

        /* JADX INFO: renamed from: e */
        public final void m13722e(int i10, boolean z10) {
            if (i10 >= 64) {
                m13720c();
                this.f33914b.m13722e(i10 - 64, z10);
                return;
            }
            long j10 = this.f33913a;
            boolean z11 = (Long.MIN_VALUE & j10) != 0;
            long j11 = (1 << i10) - 1;
            this.f33913a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                m13725h(i10);
            } else {
                m13718a(i10);
            }
            if (z11 || this.f33914b != null) {
                m13720c();
                this.f33914b.m13722e(0, z11);
            }
        }

        /* JADX INFO: renamed from: f */
        public final boolean m13723f(int i10) {
            if (i10 >= 64) {
                m13720c();
                return this.f33914b.m13723f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f33913a;
            boolean z10 = (j11 & j10) != 0;
            long j12 = j11 & (~j10);
            this.f33913a = j12;
            long j13 = j10 - 1;
            this.f33913a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f33914b;
            if (aVar != null) {
                if (aVar.m13721d(0)) {
                    m13725h(63);
                }
                this.f33914b.m13723f(0);
            }
            return z10;
        }

        /* JADX INFO: renamed from: g */
        public final void m13724g() {
            this.f33913a = 0L;
            a aVar = this.f33914b;
            if (aVar != null) {
                aVar.m13724g();
            }
        }

        /* JADX INFO: renamed from: h */
        public final void m13725h(int i10) {
            if (i10 < 64) {
                this.f33913a |= 1 << i10;
            } else {
                m13720c();
                this.f33914b.m13725h(i10 - 64);
            }
        }

        public final String toString() {
            if (this.f33914b == null) {
                return Long.toBinaryString(this.f33913a);
            }
            return this.f33914b.toString() + "xx" + Long.toBinaryString(this.f33913a);
        }
    }

    public C9437f(C9380B c9380b) {
        this.f33910a = c9380b;
    }

    /* JADX INFO: renamed from: a */
    public final void m13706a(View view, int i10, boolean z10) {
        RecyclerView recyclerView = this.f33910a.f33546a;
        int childCount = i10 < 0 ? recyclerView.getChildCount() : m13711f(i10);
        this.f33911b.m13722e(childCount, z10);
        if (z10) {
            m13714i(view);
        }
        recyclerView.addView(view, childCount);
        RecyclerView.AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(view);
        recyclerView.mo13462X(view);
        RecyclerView.AbstractC9405f abstractC9405f = recyclerView.f33707y;
        if (abstractC9405f != null && abstractC9399DM13435O != null) {
            abstractC9405f.mo200q(abstractC9399DM13435O);
        }
        ArrayList arrayList = recyclerView.f33687i0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((RecyclerView.InterfaceC9415p) recyclerView.f33687i0.get(size)).mo507d(view);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13707b(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        RecyclerView recyclerView = this.f33910a.f33546a;
        int childCount = i10 < 0 ? recyclerView.getChildCount() : m13711f(i10);
        this.f33911b.m13722e(childCount, z10);
        if (z10) {
            m13714i(view);
        }
        RecyclerView.AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(view);
        if (abstractC9399DM13435O != null) {
            if (!abstractC9399DM13435O.m13523l() && !abstractC9399DM13435O.m13528q()) {
                StringBuilder sb2 = new StringBuilder("Called attach on a child which is not detached: ");
                sb2.append(abstractC9399DM13435O);
                throw new IllegalArgumentException(C1787a.m3017c(recyclerView, sb2));
            }
            abstractC9399DM13435O.f33727j &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    /* JADX INFO: renamed from: c */
    public final void m13708c(int i10) {
        RecyclerView.AbstractC9399D abstractC9399DM13435O;
        int iM13711f = m13711f(i10);
        this.f33911b.m13723f(iM13711f);
        RecyclerView recyclerView = this.f33910a.f33546a;
        View childAt = recyclerView.getChildAt(iM13711f);
        if (childAt != null && (abstractC9399DM13435O = RecyclerView.m13435O(childAt)) != null) {
            if (abstractC9399DM13435O.m13523l() && !abstractC9399DM13435O.m13528q()) {
                StringBuilder sb2 = new StringBuilder("called detach on an already detached child ");
                sb2.append(abstractC9399DM13435O);
                throw new IllegalArgumentException(C1787a.m3017c(recyclerView, sb2));
            }
            abstractC9399DM13435O.m13512a(256);
        }
        recyclerView.detachViewFromParent(iM13711f);
    }

    /* JADX INFO: renamed from: d */
    public final View m13709d(int i10) {
        return this.f33910a.f33546a.getChildAt(m13711f(i10));
    }

    /* JADX INFO: renamed from: e */
    public final int m13710e() {
        return this.f33910a.f33546a.getChildCount() - this.f33912c.size();
    }

    /* JADX INFO: renamed from: f */
    public final int m13711f(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int childCount = this.f33910a.f33546a.getChildCount();
        int i11 = i10;
        while (i11 < childCount) {
            a aVar = this.f33911b;
            int iM13719b = i10 - (i11 - aVar.m13719b(i11));
            if (iM13719b == 0) {
                while (aVar.m13721d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += iM13719b;
        }
        return -1;
    }

    /* JADX INFO: renamed from: g */
    public final View m13712g(int i10) {
        return this.f33910a.f33546a.getChildAt(i10);
    }

    /* JADX INFO: renamed from: h */
    public final int m13713h() {
        return this.f33910a.f33546a.getChildCount();
    }

    /* JADX INFO: renamed from: i */
    public final void m13714i(View view) {
        this.f33912c.add(view);
        C9380B c9380b = this.f33910a;
        RecyclerView.AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(view);
        if (abstractC9399DM13435O != null) {
            int i10 = abstractC9399DM13435O.f33734q;
            View view2 = abstractC9399DM13435O.f33718a;
            if (i10 != -1) {
                abstractC9399DM13435O.f33733p = i10;
            } else {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                abstractC9399DM13435O.f33733p = view2.getImportantForAccessibility();
            }
            RecyclerView recyclerView = c9380b.f33546a;
            if (recyclerView.m13458T()) {
                abstractC9399DM13435O.f33734q = 4;
                recyclerView.f33665X0.add(abstractC9399DM13435O);
            } else {
                WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final int m13715j(View view) {
        int iIndexOfChild = this.f33910a.f33546a.indexOfChild(view);
        if (iIndexOfChild != -1) {
            a aVar = this.f33911b;
            if (!aVar.m13721d(iIndexOfChild)) {
                return iIndexOfChild - aVar.m13719b(iIndexOfChild);
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: k */
    public final void m13716k(int i10) {
        int iM13711f = m13711f(i10);
        C9380B c9380b = this.f33910a;
        View childAt = c9380b.f33546a.getChildAt(iM13711f);
        if (childAt == null) {
            return;
        }
        if (this.f33911b.m13723f(iM13711f)) {
            m13717l(childAt);
        }
        c9380b.m13297a(iM13711f);
    }

    /* JADX INFO: renamed from: l */
    public final void m13717l(View view) {
        if (this.f33912c.remove(view)) {
            C9380B c9380b = this.f33910a;
            RecyclerView.AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(view);
            if (abstractC9399DM13435O != null) {
                int i10 = abstractC9399DM13435O.f33733p;
                RecyclerView recyclerView = c9380b.f33546a;
                if (recyclerView.m13458T()) {
                    abstractC9399DM13435O.f33734q = i10;
                    recyclerView.f33665X0.add(abstractC9399DM13435O);
                } else {
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    abstractC9399DM13435O.f33718a.setImportantForAccessibility(i10);
                }
                abstractC9399DM13435O.f33733p = 0;
            }
        }
    }

    public final String toString() {
        return this.f33911b.toString() + ", hidden list:" + this.f33912c.size();
    }
}
