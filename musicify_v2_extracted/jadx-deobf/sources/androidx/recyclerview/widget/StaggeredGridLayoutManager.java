package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;
import p195J3.C2491c;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.AbstractC9413n implements RecyclerView.AbstractC9424y.b {

    /* JADX INFO: renamed from: M */
    public final int f33822M;

    /* JADX INFO: renamed from: Q */
    public final C9431f[] f33823Q;

    /* JADX INFO: renamed from: T */
    public final AbstractC9457z f33824T;

    /* JADX INFO: renamed from: U */
    public final AbstractC9457z f33825U;

    /* JADX INFO: renamed from: V */
    public final int f33826V;

    /* JADX INFO: renamed from: W */
    public int f33827W;

    /* JADX INFO: renamed from: X */
    public final C9450s f33828X;

    /* JADX INFO: renamed from: Y */
    public boolean f33829Y;

    /* JADX INFO: renamed from: a0 */
    public final BitSet f33831a0;

    /* JADX INFO: renamed from: d0 */
    public final C9429d f33834d0;

    /* JADX INFO: renamed from: e0 */
    public final int f33835e0;

    /* JADX INFO: renamed from: f0 */
    public boolean f33836f0;

    /* JADX INFO: renamed from: g0 */
    public boolean f33837g0;

    /* JADX INFO: renamed from: h0 */
    public C9430e f33838h0;

    /* JADX INFO: renamed from: i0 */
    public int f33839i0;

    /* JADX INFO: renamed from: j0 */
    public final Rect f33840j0;

    /* JADX INFO: renamed from: k0 */
    public final C9427b f33841k0;

    /* JADX INFO: renamed from: l0 */
    public boolean f33842l0;

    /* JADX INFO: renamed from: m0 */
    public final boolean f33843m0;

    /* JADX INFO: renamed from: n0 */
    public int[] f33844n0;

    /* JADX INFO: renamed from: o0 */
    public final RunnableC9426a f33845o0;

    /* JADX INFO: renamed from: Z */
    public boolean f33830Z = false;

    /* JADX INFO: renamed from: b0 */
    public int f33832b0 = -1;

    /* JADX INFO: renamed from: c0 */
    public int f33833c0 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$a */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC9426a implements Runnable {
        public RunnableC9426a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            StaggeredGridLayoutManager.this.m13640U0();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C9427b {

        /* JADX INFO: renamed from: a */
        public int f33847a;

        /* JADX INFO: renamed from: b */
        public int f33848b;

        /* JADX INFO: renamed from: c */
        public boolean f33849c;

        /* JADX INFO: renamed from: d */
        public boolean f33850d;

        /* JADX INFO: renamed from: e */
        public boolean f33851e;

        /* JADX INFO: renamed from: f */
        public int[] f33852f;

        public C9427b() {
            m13669a();
        }

        /* JADX INFO: renamed from: a */
        public final void m13669a() {
            this.f33847a = -1;
            this.f33848b = Integer.MIN_VALUE;
            this.f33849c = false;
            this.f33850d = false;
            this.f33851e = false;
            int[] iArr = this.f33852f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9428c extends RecyclerView.C9414o {

        /* JADX INFO: renamed from: e */
        public C9431f f33854e;

        /* JADX INFO: renamed from: f */
        public boolean f33855f;
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9429d {

        /* JADX INFO: renamed from: a */
        public int[] f33856a;

        /* JADX INFO: renamed from: b */
        public ArrayList f33857b;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a */
        /* JADX INFO: compiled from: MusicApp */
        @SuppressLint({"BanParcelableUsage"})
        public static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C26107a();

            /* JADX INFO: renamed from: a */
            public int f33858a;

            /* JADX INFO: renamed from: b */
            public int f33859b;

            /* JADX INFO: renamed from: c */
            public int[] f33860c;

            /* JADX INFO: renamed from: d */
            public boolean f33861d;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public class C26107a implements Parcelable.Creator<a> {
                @Override // android.os.Parcelable.Creator
                public final a createFromParcel(Parcel parcel) {
                    a aVar = new a();
                    aVar.f33858a = parcel.readInt();
                    aVar.f33859b = parcel.readInt();
                    aVar.f33861d = parcel.readInt() == 1;
                    int i10 = parcel.readInt();
                    if (i10 > 0) {
                        int[] iArr = new int[i10];
                        aVar.f33860c = iArr;
                        parcel.readIntArray(iArr);
                    }
                    return aVar;
                }

                @Override // android.os.Parcelable.Creator
                public final a[] newArray(int i10) {
                    return new a[i10];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final String toString() {
                return "FullSpanItem{mPosition=" + this.f33858a + ", mGapDir=" + this.f33859b + ", mHasUnwantedGapAfter=" + this.f33861d + ", mGapPerSpan=" + Arrays.toString(this.f33860c) + '}';
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f33858a);
                parcel.writeInt(this.f33859b);
                parcel.writeInt(this.f33861d ? 1 : 0);
                int[] iArr = this.f33860c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f33860c);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m13670a(a aVar) {
            if (this.f33857b == null) {
                this.f33857b = new ArrayList();
            }
            int size = this.f33857b.size();
            for (int i10 = 0; i10 < size; i10++) {
                a aVar2 = (a) this.f33857b.get(i10);
                if (aVar2.f33858a == aVar.f33858a) {
                    this.f33857b.remove(i10);
                }
                if (aVar2.f33858a >= aVar.f33858a) {
                    this.f33857b.add(i10, aVar);
                    return;
                }
            }
            this.f33857b.add(aVar);
        }

        /* JADX INFO: renamed from: b */
        public final void m13671b() {
            int[] iArr = this.f33856a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f33857b = null;
        }

        /* JADX INFO: renamed from: c */
        public final void m13672c(int i10) {
            int[] iArr = this.f33856a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.f33856a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int length = iArr.length;
                while (length <= i10) {
                    length *= 2;
                }
                int[] iArr3 = new int[length];
                this.f33856a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f33856a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m13673d(int i10) {
            ArrayList arrayList = this.f33857b;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (((a) this.f33857b.get(size)).f33858a >= i10) {
                        this.f33857b.remove(size);
                    }
                }
            }
            m13676g(i10);
        }

        /* JADX INFO: renamed from: e */
        public final a m13674e(int i10, int i11, int i12) {
            ArrayList arrayList = this.f33857b;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size();
            for (int i13 = 0; i13 < size; i13++) {
                a aVar = (a) this.f33857b.get(i13);
                int i14 = aVar.f33858a;
                if (i14 >= i11) {
                    return null;
                }
                if (i14 >= i10 && (i12 == 0 || aVar.f33859b == i12 || aVar.f33861d)) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: f */
        public final a m13675f(int i10) {
            ArrayList arrayList = this.f33857b;
            if (arrayList == null) {
                return null;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f33857b.get(size);
                if (aVar.f33858a == i10) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x000e  */
        /* JADX INFO: renamed from: g */
        public final int m13676g(int i10) {
            int i11;
            int[] iArr = this.f33856a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            if (this.f33857b != null) {
                a aVarM13675f = m13675f(i10);
                if (aVarM13675f != null) {
                    this.f33857b.remove(aVarM13675f);
                }
                int size = this.f33857b.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size) {
                        i12 = -1;
                        break;
                    }
                    if (((a) this.f33857b.get(i12)).f33858a >= i10) {
                        break;
                    }
                    i12++;
                }
                if (i12 != -1) {
                    a aVar = (a) this.f33857b.get(i12);
                    this.f33857b.remove(i12);
                    i11 = aVar.f33858a;
                } else {
                    i11 = -1;
                }
            } else {
                i11 = -1;
            }
            if (i11 == -1) {
                int[] iArr2 = this.f33856a;
                Arrays.fill(iArr2, i10, iArr2.length, -1);
                return this.f33856a.length;
            }
            int iMin = Math.min(i11 + 1, this.f33856a.length);
            Arrays.fill(this.f33856a, i10, iMin, -1);
            return iMin;
        }

        /* JADX INFO: renamed from: h */
        public final void m13677h(int i10, int i11) {
            int[] iArr = this.f33856a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            m13672c(i12);
            int[] iArr2 = this.f33856a;
            System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
            Arrays.fill(this.f33856a, i10, i12, -1);
            ArrayList arrayList = this.f33857b;
            if (arrayList == null) {
                return;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f33857b.get(size);
                int i13 = aVar.f33858a;
                if (i13 >= i10) {
                    aVar.f33858a = i13 + i11;
                }
            }
        }

        /* JADX INFO: renamed from: i */
        public final void m13678i(int i10, int i11) {
            int[] iArr = this.f33856a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            m13672c(i12);
            int[] iArr2 = this.f33856a;
            System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
            int[] iArr3 = this.f33856a;
            Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
            ArrayList arrayList = this.f33857b;
            if (arrayList == null) {
                return;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f33857b.get(size);
                int i13 = aVar.f33858a;
                if (i13 >= i10) {
                    if (i13 < i12) {
                        this.f33857b.remove(size);
                    } else {
                        aVar.f33858a = i13 - i11;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$e */
    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static class C9430e implements Parcelable {
        public static final Parcelable.Creator<C9430e> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public int f33862a;

        /* JADX INFO: renamed from: b */
        public int f33863b;

        /* JADX INFO: renamed from: c */
        public int f33864c;

        /* JADX INFO: renamed from: d */
        public int[] f33865d;

        /* JADX INFO: renamed from: e */
        public int f33866e;

        /* JADX INFO: renamed from: f */
        public int[] f33867f;

        /* JADX INFO: renamed from: g */
        public ArrayList f33868g;

        /* JADX INFO: renamed from: h */
        public boolean f33869h;

        /* JADX INFO: renamed from: j */
        public boolean f33870j;

        /* JADX INFO: renamed from: k */
        public boolean f33871k;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<C9430e> {
            @Override // android.os.Parcelable.Creator
            public final C9430e createFromParcel(Parcel parcel) {
                C9430e c9430e = new C9430e();
                c9430e.f33862a = parcel.readInt();
                c9430e.f33863b = parcel.readInt();
                int i10 = parcel.readInt();
                c9430e.f33864c = i10;
                if (i10 > 0) {
                    int[] iArr = new int[i10];
                    c9430e.f33865d = iArr;
                    parcel.readIntArray(iArr);
                }
                int i11 = parcel.readInt();
                c9430e.f33866e = i11;
                if (i11 > 0) {
                    int[] iArr2 = new int[i11];
                    c9430e.f33867f = iArr2;
                    parcel.readIntArray(iArr2);
                }
                c9430e.f33869h = parcel.readInt() == 1;
                c9430e.f33870j = parcel.readInt() == 1;
                c9430e.f33871k = parcel.readInt() == 1;
                c9430e.f33868g = parcel.readArrayList(C9429d.a.class.getClassLoader());
                return c9430e;
            }

            @Override // android.os.Parcelable.Creator
            public final C9430e[] newArray(int i10) {
                return new C9430e[i10];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f33862a);
            parcel.writeInt(this.f33863b);
            parcel.writeInt(this.f33864c);
            if (this.f33864c > 0) {
                parcel.writeIntArray(this.f33865d);
            }
            parcel.writeInt(this.f33866e);
            if (this.f33866e > 0) {
                parcel.writeIntArray(this.f33867f);
            }
            parcel.writeInt(this.f33869h ? 1 : 0);
            parcel.writeInt(this.f33870j ? 1 : 0);
            parcel.writeInt(this.f33871k ? 1 : 0);
            parcel.writeList(this.f33868g);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$f */
    /* JADX INFO: compiled from: MusicApp */
    public class C9431f {

        /* JADX INFO: renamed from: a */
        public final ArrayList<View> f33872a = new ArrayList<>();

        /* JADX INFO: renamed from: b */
        public int f33873b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c */
        public int f33874c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d */
        public int f33875d = 0;

        /* JADX INFO: renamed from: e */
        public final int f33876e;

        public C9431f(int i10) {
            this.f33876e = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m13679a(View view) {
            C9428c c9428c = (C9428c) view.getLayoutParams();
            c9428c.f33854e = this;
            ArrayList<View> arrayList = this.f33872a;
            arrayList.add(view);
            this.f33874c = Integer.MIN_VALUE;
            if (arrayList.size() == 1) {
                this.f33873b = Integer.MIN_VALUE;
            }
            if (c9428c.f33774a.m13521j() || c9428c.f33774a.m13524m()) {
                this.f33875d = StaggeredGridLayoutManager.this.f33824T.mo13789c(view) + this.f33875d;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m13680b() {
            C9429d.a aVarM13675f;
            View view = (View) C2491c.m3973b(1, this.f33872a);
            C9428c c9428c = (C9428c) view.getLayoutParams();
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            this.f33874c = staggeredGridLayoutManager.f33824T.mo13788b(view);
            if (c9428c.f33855f && (aVarM13675f = staggeredGridLayoutManager.f33834d0.m13675f(c9428c.f33774a.m13515d())) != null && aVarM13675f.f33859b == 1) {
                int i10 = this.f33874c;
                int[] iArr = aVarM13675f.f33860c;
                this.f33874c = (iArr == null ? 0 : iArr[this.f33876e]) + i10;
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m13681c() {
            C9429d.a aVarM13675f;
            View view = this.f33872a.get(0);
            C9428c c9428c = (C9428c) view.getLayoutParams();
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            this.f33873b = staggeredGridLayoutManager.f33824T.mo13791e(view);
            if (c9428c.f33855f && (aVarM13675f = staggeredGridLayoutManager.f33834d0.m13675f(c9428c.f33774a.m13515d())) != null && aVarM13675f.f33859b == -1) {
                int i10 = this.f33873b;
                int[] iArr = aVarM13675f.f33860c;
                this.f33873b = i10 - (iArr != null ? iArr[this.f33876e] : 0);
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m13682d() {
            this.f33872a.clear();
            this.f33873b = Integer.MIN_VALUE;
            this.f33874c = Integer.MIN_VALUE;
            this.f33875d = 0;
        }

        /* JADX INFO: renamed from: e */
        public final int m13683e() {
            boolean z10 = StaggeredGridLayoutManager.this.f33829Y;
            ArrayList<View> arrayList = this.f33872a;
            return z10 ? m13685g(arrayList.size() - 1, -1) : m13685g(0, arrayList.size());
        }

        /* JADX INFO: renamed from: f */
        public final int m13684f() {
            boolean z10 = StaggeredGridLayoutManager.this.f33829Y;
            ArrayList<View> arrayList = this.f33872a;
            return z10 ? m13685g(0, arrayList.size()) : m13685g(arrayList.size() - 1, -1);
        }

        /* JADX INFO: renamed from: g */
        public final int m13685g(int i10, int i11) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            int iMo13797k = staggeredGridLayoutManager.f33824T.mo13797k();
            int iMo13793g = staggeredGridLayoutManager.f33824T.mo13793g();
            int i12 = i11 > i10 ? 1 : -1;
            while (i10 != i11) {
                View view = this.f33872a.get(i10);
                int iMo13791e = staggeredGridLayoutManager.f33824T.mo13791e(view);
                int iMo13788b = staggeredGridLayoutManager.f33824T.mo13788b(view);
                boolean z10 = iMo13791e <= iMo13793g;
                boolean z11 = iMo13788b >= iMo13797k;
                if (z10 && z11 && (iMo13791e < iMo13797k || iMo13788b > iMo13793g)) {
                    return RecyclerView.AbstractC9413n.m13566V(view);
                }
                i10 += i12;
            }
            return -1;
        }

        /* JADX INFO: renamed from: h */
        public final int m13686h(int i10) {
            int i11 = this.f33874c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f33872a.size() == 0) {
                return i10;
            }
            m13680b();
            return this.f33874c;
        }

        /* JADX INFO: renamed from: i */
        public final View m13687i(int i10, int i11) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            ArrayList<View> arrayList = this.f33872a;
            View view = null;
            if (i11 != -1) {
                int size = arrayList.size() - 1;
                while (size >= 0) {
                    View view2 = arrayList.get(size);
                    if ((staggeredGridLayoutManager.f33829Y && RecyclerView.AbstractC9413n.m13566V(view2) >= i10) || ((!staggeredGridLayoutManager.f33829Y && RecyclerView.AbstractC9413n.m13566V(view2) <= i10) || !view2.hasFocusable())) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = arrayList.size();
            int i12 = 0;
            while (i12 < size2) {
                View view3 = arrayList.get(i12);
                if ((staggeredGridLayoutManager.f33829Y && RecyclerView.AbstractC9413n.m13566V(view3) <= i10) || ((!staggeredGridLayoutManager.f33829Y && RecyclerView.AbstractC9413n.m13566V(view3) >= i10) || !view3.hasFocusable())) {
                    break;
                }
                i12++;
                view = view3;
            }
            return view;
        }

        /* JADX INFO: renamed from: j */
        public final int m13688j(int i10) {
            int i11 = this.f33873b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f33872a.size() == 0) {
                return i10;
            }
            m13681c();
            return this.f33873b;
        }

        /* JADX INFO: renamed from: k */
        public final void m13689k() {
            ArrayList<View> arrayList = this.f33872a;
            int size = arrayList.size();
            View viewRemove = arrayList.remove(size - 1);
            C9428c c9428c = (C9428c) viewRemove.getLayoutParams();
            c9428c.f33854e = null;
            if (c9428c.f33774a.m13521j() || c9428c.f33774a.m13524m()) {
                this.f33875d -= StaggeredGridLayoutManager.this.f33824T.mo13789c(viewRemove);
            }
            if (size == 1) {
                this.f33873b = Integer.MIN_VALUE;
            }
            this.f33874c = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: l */
        public final void m13690l() {
            ArrayList<View> arrayList = this.f33872a;
            View viewRemove = arrayList.remove(0);
            C9428c c9428c = (C9428c) viewRemove.getLayoutParams();
            c9428c.f33854e = null;
            if (arrayList.size() == 0) {
                this.f33874c = Integer.MIN_VALUE;
            }
            if (c9428c.f33774a.m13521j() || c9428c.f33774a.m13524m()) {
                this.f33875d -= StaggeredGridLayoutManager.this.f33824T.mo13789c(viewRemove);
            }
            this.f33873b = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: m */
        public final void m13691m(View view) {
            C9428c c9428c = (C9428c) view.getLayoutParams();
            c9428c.f33854e = this;
            ArrayList<View> arrayList = this.f33872a;
            arrayList.add(0, view);
            this.f33873b = Integer.MIN_VALUE;
            if (arrayList.size() == 1) {
                this.f33874c = Integer.MIN_VALUE;
            }
            if (c9428c.f33774a.m13521j() || c9428c.f33774a.m13524m()) {
                this.f33875d = StaggeredGridLayoutManager.this.f33824T.mo13789c(view) + this.f33875d;
            }
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f33822M = -1;
        this.f33829Y = false;
        C9429d c9429d = new C9429d();
        this.f33834d0 = c9429d;
        this.f33835e0 = 2;
        this.f33840j0 = new Rect();
        this.f33841k0 = new C9427b();
        this.f33842l0 = false;
        this.f33843m0 = true;
        this.f33845o0 = new RunnableC9426a();
        RecyclerView.AbstractC9413n.c cVarM13567W = RecyclerView.AbstractC9413n.m13567W(context, attributeSet, i10, i11);
        int i12 = cVarM13567W.f33770a;
        if (i12 != 0 && i12 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        mo13410o(null);
        if (i12 != this.f33826V) {
            this.f33826V = i12;
            AbstractC9457z abstractC9457z = this.f33824T;
            this.f33824T = this.f33825U;
            this.f33825U = abstractC9457z;
            m13577F0();
        }
        int i13 = cVarM13567W.f33771b;
        mo13410o(null);
        if (i13 != this.f33822M) {
            c9429d.m13671b();
            m13577F0();
            this.f33822M = i13;
            this.f33831a0 = new BitSet(this.f33822M);
            this.f33823Q = new C9431f[this.f33822M];
            for (int i14 = 0; i14 < this.f33822M; i14++) {
                this.f33823Q[i14] = new C9431f(i14);
            }
            m13577F0();
        }
        boolean z10 = cVarM13567W.f33772c;
        mo13410o(null);
        C9430e c9430e = this.f33838h0;
        if (c9430e != null && c9430e.f33869h != z10) {
            c9430e.f33869h = z10;
        }
        this.f33829Y = z10;
        m13577F0();
        C9450s c9450s = new C9450s();
        c9450s.f34094a = true;
        c9450s.f34099f = 0;
        c9450s.f34100g = 0;
        this.f33828X = c9450s;
        this.f33824T = AbstractC9457z.m13802a(this, this.f33826V);
        this.f33825U = AbstractC9457z.m13802a(this, 1 - this.f33826V);
    }

    /* JADX INFO: renamed from: x1 */
    public static int m13639x1(int i10, int i11, int i12) {
        int mode;
        return (!(i11 == 0 && i12 == 0) && ((mode = View.MeasureSpec.getMode(i10)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: A */
    public final int mo13382A(RecyclerView.C9425z c9425z) {
        return m13641V0(c9425z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: B */
    public final int mo13325B(RecyclerView.C9425z c9425z) {
        return m13642W0(c9425z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: C */
    public final int mo13327C(RecyclerView.C9425z c9425z) {
        return m13643X0(c9425z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: F */
    public final RecyclerView.C9414o mo13331F() {
        return this.f33826V == 0 ? new C9428c(-2, -1) : new C9428c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: G */
    public final RecyclerView.C9414o mo13333G(Context context, AttributeSet attributeSet) {
        return new C9428c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: G0 */
    public final int mo13334G0(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        return m13664s1(i10, c9420u, c9425z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: H */
    public final RecyclerView.C9414o mo13336H(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C9428c((ViewGroup.MarginLayoutParams) layoutParams) : new C9428c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: H0 */
    public final void mo13384H0(int i10) {
        C9430e c9430e = this.f33838h0;
        if (c9430e != null && c9430e.f33862a != i10) {
            c9430e.f33865d = null;
            c9430e.f33864c = 0;
            c9430e.f33862a = -1;
            c9430e.f33863b = -1;
        }
        this.f33832b0 = i10;
        this.f33833c0 = Integer.MIN_VALUE;
        m13577F0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: I0 */
    public final int mo13338I0(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        return m13664s1(i10, c9420u, c9425z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: L0 */
    public final void mo13341L0(Rect rect, int i10, int i11) {
        int iM13570u;
        int iM13570u2;
        int i12 = this.f33822M;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.f33826V == 1) {
            int iHeight = rect.height() + paddingBottom;
            RecyclerView recyclerView = this.f33756b;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            iM13570u2 = RecyclerView.AbstractC9413n.m13570u(i11, iHeight, recyclerView.getMinimumHeight());
            iM13570u = RecyclerView.AbstractC9413n.m13570u(i10, (this.f33827W * i12) + paddingRight, this.f33756b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + paddingRight;
            RecyclerView recyclerView2 = this.f33756b;
            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
            iM13570u = RecyclerView.AbstractC9413n.m13570u(i10, iWidth, recyclerView2.getMinimumWidth());
            iM13570u2 = RecyclerView.AbstractC9413n.m13570u(i11, (this.f33827W * i12) + paddingBottom, this.f33756b.getMinimumHeight());
        }
        this.f33756b.setMeasuredDimension(iM13570u, iM13570u2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: R0 */
    public final void mo13386R0(RecyclerView recyclerView, int i10) {
        C9451t c9451t = new C9451t(recyclerView.getContext());
        c9451t.f33795a = i10;
        m13587S0(c9451t);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: T0 */
    public final boolean mo13342T0() {
        return this.f33838h0 == null;
    }

    /* JADX INFO: renamed from: U0 */
    public final boolean m13640U0() {
        int iM13649d1;
        int iM13650e1;
        if (m13579J() != 0 && this.f33835e0 != 0 && this.f33761g) {
            if (this.f33830Z) {
                iM13649d1 = m13650e1();
                iM13650e1 = m13649d1();
            } else {
                iM13649d1 = m13649d1();
                iM13650e1 = m13650e1();
            }
            C9429d c9429d = this.f33834d0;
            if (iM13649d1 == 0 && m13654i1() != null) {
                c9429d.m13671b();
                this.f33760f = true;
                m13577F0();
                return true;
            }
            if (this.f33842l0) {
                int i10 = this.f33830Z ? -1 : 1;
                int i11 = iM13650e1 + 1;
                C9429d.a aVarM13674e = c9429d.m13674e(iM13649d1, i11, i10);
                if (aVarM13674e == null) {
                    this.f33842l0 = false;
                    c9429d.m13673d(i11);
                    return false;
                }
                C9429d.a aVarM13674e2 = c9429d.m13674e(iM13649d1, aVarM13674e.f33858a, i10 * (-1));
                if (aVarM13674e2 == null) {
                    c9429d.m13673d(aVarM13674e.f33858a);
                } else {
                    c9429d.m13673d(aVarM13674e2.f33858a + 1);
                }
                this.f33760f = true;
                m13577F0();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: V0 */
    public final int m13641V0(RecyclerView.C9425z c9425z) {
        if (m13579J() == 0) {
            return 0;
        }
        AbstractC9457z abstractC9457z = this.f33824T;
        boolean z10 = !this.f33843m0;
        return C9383E.m13306a(c9425z, abstractC9457z, m13646a1(z10), m13645Z0(z10), this, this.f33843m0);
    }

    /* JADX INFO: renamed from: W0 */
    public final int m13642W0(RecyclerView.C9425z c9425z) {
        if (m13579J() == 0) {
            return 0;
        }
        AbstractC9457z abstractC9457z = this.f33824T;
        boolean z10 = !this.f33843m0;
        return C9383E.m13307b(c9425z, abstractC9457z, m13646a1(z10), m13645Z0(z10), this, this.f33843m0, this.f33830Z);
    }

    /* JADX INFO: renamed from: X0 */
    public final int m13643X0(RecyclerView.C9425z c9425z) {
        if (m13579J() == 0) {
            return 0;
        }
        AbstractC9457z abstractC9457z = this.f33824T;
        boolean z10 = !this.f33843m0;
        return C9383E.m13308c(c9425z, abstractC9457z, m13646a1(z10), m13645Z0(z10), this, this.f33843m0);
    }

    /* JADX INFO: renamed from: Y0 */
    public final int m13644Y0(RecyclerView.C9420u c9420u, C9450s c9450s, RecyclerView.C9425z c9425z) {
        C9431f c9431f;
        int i10;
        int iM13652g1;
        int iMo13789c;
        int i11;
        int iMo13797k;
        int iMo13789c2;
        boolean z10;
        int i12;
        int i13;
        int i14;
        RecyclerView.C9420u c9420u2 = c9420u;
        int i15 = 0;
        int i16 = 1;
        this.f33831a0.set(0, this.f33822M, true);
        C9450s c9450s2 = this.f33828X;
        int i17 = c9450s2.f34102i ? c9450s.f34098e == 1 ? Log.LOG_LEVEL_OFF : Integer.MIN_VALUE : c9450s.f34098e == 1 ? c9450s.f34100g + c9450s.f34095b : c9450s.f34099f - c9450s.f34095b;
        m13666u1(c9450s.f34098e, i17);
        int iMo13793g = this.f33830Z ? this.f33824T.mo13793g() : this.f33824T.mo13797k();
        boolean z11 = false;
        while (true) {
            int i18 = c9450s.f34096c;
            if (((i18 < 0 || i18 >= c9425z.m13638b()) ? i15 : i16) == 0 || (!c9450s2.f34102i && this.f33831a0.isEmpty())) {
                break;
            }
            View viewM13616e = c9420u2.m13616e(c9450s.f34096c);
            c9450s.f34096c += c9450s.f34097d;
            C9428c c9428c = (C9428c) viewM13616e.getLayoutParams();
            int iM13515d = c9428c.f33774a.m13515d();
            C9429d c9429d = this.f33834d0;
            int[] iArr = c9429d.f33856a;
            int i19 = (iArr == null || iM13515d >= iArr.length) ? -1 : iArr[iM13515d];
            int i20 = i19 == -1 ? i16 : i15;
            if (i20 != 0) {
                if (c9428c.f33855f) {
                    c9431f = this.f33823Q[i15];
                } else {
                    if (m13658m1(c9450s.f34098e)) {
                        i14 = this.f33822M - i16;
                        i13 = -1;
                        i12 = -1;
                    } else {
                        i12 = i16;
                        i13 = this.f33822M;
                        i14 = i15;
                    }
                    C9431f c9431f2 = null;
                    if (c9450s.f34098e == i16) {
                        int iMo13797k2 = this.f33824T.mo13797k();
                        int i21 = Log.LOG_LEVEL_OFF;
                        while (i14 != i13) {
                            C9431f c9431f3 = this.f33823Q[i14];
                            int i22 = i14;
                            int iM13686h = c9431f3.m13686h(iMo13797k2);
                            if (iM13686h < i21) {
                                c9431f2 = c9431f3;
                                i21 = iM13686h;
                            }
                            i14 = i22 + i12;
                        }
                    } else {
                        int iMo13793g2 = this.f33824T.mo13793g();
                        int i23 = Integer.MIN_VALUE;
                        while (i14 != i13) {
                            C9431f c9431f4 = this.f33823Q[i14];
                            int i24 = i14;
                            int iM13688j = c9431f4.m13688j(iMo13793g2);
                            if (iM13688j > i23) {
                                i23 = iM13688j;
                                c9431f2 = c9431f4;
                            }
                            i14 = i24 + i12;
                        }
                    }
                    c9431f = c9431f2;
                }
                c9429d.m13672c(iM13515d);
                c9429d.f33856a[iM13515d] = c9431f.f33876e;
            } else {
                c9431f = this.f33823Q[i19];
            }
            c9428c.f33854e = c9431f;
            if (c9450s.f34098e == 1) {
                m13597m(viewM13616e);
            } else {
                m13598n(viewM13616e, 0, false);
            }
            if (c9428c.f33855f) {
                if (this.f33826V == 1) {
                    m13656k1(viewM13616e, this.f33839i0, RecyclerView.AbstractC9413n.m13559K(true, this.f33754L, this.f33767y, getPaddingBottom() + getPaddingTop(), ((ViewGroup.MarginLayoutParams) c9428c).height));
                } else {
                    m13656k1(viewM13616e, RecyclerView.AbstractC9413n.m13559K(true, this.f33753H, this.f33766x, getPaddingRight() + getPaddingLeft(), ((ViewGroup.MarginLayoutParams) c9428c).width), this.f33839i0);
                }
                i10 = 1;
            } else {
                i20 = i20;
                if (this.f33826V == 1) {
                    i10 = 1;
                    m13656k1(viewM13616e, RecyclerView.AbstractC9413n.m13559K(false, this.f33827W, this.f33766x, 0, ((ViewGroup.MarginLayoutParams) c9428c).width), RecyclerView.AbstractC9413n.m13559K(true, this.f33754L, this.f33767y, getPaddingBottom() + getPaddingTop(), ((ViewGroup.MarginLayoutParams) c9428c).height));
                } else {
                    i10 = 1;
                    m13656k1(viewM13616e, RecyclerView.AbstractC9413n.m13559K(true, this.f33753H, this.f33766x, getPaddingRight() + getPaddingLeft(), ((ViewGroup.MarginLayoutParams) c9428c).width), RecyclerView.AbstractC9413n.m13559K(false, this.f33827W, this.f33767y, 0, ((ViewGroup.MarginLayoutParams) c9428c).height));
                }
            }
            if (c9450s.f34098e == i10) {
                iMo13789c = c9428c.f33855f ? m13651f1(iMo13793g) : c9431f.m13686h(iMo13793g);
                iM13652g1 = this.f33824T.mo13789c(viewM13616e) + iMo13789c;
                if (i20 != 0 && c9428c.f33855f) {
                    C9429d.a aVar = new C9429d.a();
                    aVar.f33860c = new int[this.f33822M];
                    for (int i25 = 0; i25 < this.f33822M; i25++) {
                        aVar.f33860c[i25] = iMo13789c - this.f33823Q[i25].m13686h(iMo13789c);
                    }
                    aVar.f33859b = -1;
                    aVar.f33858a = iM13515d;
                    c9429d.m13670a(aVar);
                }
            } else {
                iM13652g1 = c9428c.f33855f ? m13652g1(iMo13793g) : c9431f.m13688j(iMo13793g);
                iMo13789c = iM13652g1 - this.f33824T.mo13789c(viewM13616e);
                if (i20 != 0 && c9428c.f33855f) {
                    C9429d.a aVar2 = new C9429d.a();
                    aVar2.f33860c = new int[this.f33822M];
                    for (int i26 = 0; i26 < this.f33822M; i26++) {
                        aVar2.f33860c[i26] = this.f33823Q[i26].m13688j(iM13652g1) - iM13652g1;
                    }
                    aVar2.f33859b = 1;
                    aVar2.f33858a = iM13515d;
                    c9429d.m13670a(aVar2);
                }
            }
            if (!c9428c.f33855f || c9450s.f34097d != -1) {
                i11 = 1;
            } else if (i20 != 0) {
                i11 = 1;
                this.f33842l0 = true;
            } else {
                if (c9450s.f34098e != 1) {
                    int iM13688j2 = this.f33823Q[0].m13688j(Integer.MIN_VALUE);
                    int i27 = 1;
                    while (true) {
                        if (i27 >= this.f33822M) {
                            z10 = true;
                            break;
                        }
                        if (this.f33823Q[i27].m13688j(Integer.MIN_VALUE) != iM13688j2) {
                            z10 = false;
                            break;
                        }
                        i27++;
                    }
                } else {
                    int iM13686h2 = this.f33823Q[0].m13686h(Integer.MIN_VALUE);
                    int i28 = 1;
                    while (true) {
                        if (i28 >= this.f33822M) {
                            z10 = true;
                            break;
                        }
                        if (this.f33823Q[i28].m13686h(Integer.MIN_VALUE) != iM13686h2) {
                            z10 = false;
                            break;
                        }
                        i28++;
                    }
                }
                i11 = 1;
                if (!z10) {
                    C9429d.a aVarM13675f = c9429d.m13675f(iM13515d);
                    if (aVarM13675f != null) {
                        aVarM13675f.f33861d = true;
                    }
                    this.f33842l0 = true;
                }
            }
            if (c9450s.f34098e == i11) {
                if (c9428c.f33855f) {
                    for (int i29 = this.f33822M - i11; i29 >= 0; i29--) {
                        this.f33823Q[i29].m13679a(viewM13616e);
                    }
                } else {
                    c9428c.f33854e.m13679a(viewM13616e);
                }
            } else if (c9428c.f33855f) {
                for (int i30 = this.f33822M - 1; i30 >= 0; i30--) {
                    this.f33823Q[i30].m13691m(viewM13616e);
                }
            } else {
                c9428c.f33854e.m13691m(viewM13616e);
            }
            if (m13655j1() && this.f33826V == 1) {
                iMo13789c2 = c9428c.f33855f ? this.f33825U.mo13793g() : this.f33825U.mo13793g() - (((this.f33822M - 1) - c9431f.f33876e) * this.f33827W);
                iMo13797k = iMo13789c2 - this.f33825U.mo13789c(viewM13616e);
            } else {
                iMo13797k = c9428c.f33855f ? this.f33825U.mo13797k() : this.f33825U.mo13797k() + (c9431f.f33876e * this.f33827W);
                iMo13789c2 = this.f33825U.mo13789c(viewM13616e) + iMo13797k;
            }
            if (this.f33826V == 1) {
                RecyclerView.AbstractC9413n.m13569b0(viewM13616e, iMo13797k, iMo13789c, iMo13789c2, iM13652g1);
            } else {
                RecyclerView.AbstractC9413n.m13569b0(viewM13616e, iMo13789c, iMo13797k, iM13652g1, iMo13789c2);
            }
            if (c9428c.f33855f) {
                m13666u1(c9450s2.f34098e, i17);
            } else {
                m13668w1(c9431f, c9450s2.f34098e, i17);
            }
            c9420u2 = c9420u;
            m13660o1(c9420u2, c9450s2);
            if (c9450s2.f34101h && viewM13616e.hasFocusable()) {
                if (c9428c.f33855f) {
                    this.f33831a0.clear();
                } else {
                    this.f33831a0.set(c9431f.f33876e, false);
                }
            }
            i16 = 1;
            z11 = true;
            i15 = 0;
        }
        if (!z11) {
            m13660o1(c9420u2, c9450s2);
        }
        int iMo13797k3 = c9450s2.f34098e == -1 ? this.f33824T.mo13797k() - m13652g1(this.f33824T.mo13797k()) : m13651f1(this.f33824T.mo13793g()) - this.f33824T.mo13793g();
        if (iMo13797k3 > 0) {
            return Math.min(c9450s.f34095b, iMo13797k3);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: Z */
    public final boolean mo13391Z() {
        return this.f33835e0 != 0;
    }

    /* JADX INFO: renamed from: Z0 */
    public final View m13645Z0(boolean z10) {
        int iMo13797k = this.f33824T.mo13797k();
        int iMo13793g = this.f33824T.mo13793g();
        View view = null;
        for (int iM13579J = m13579J() - 1; iM13579J >= 0; iM13579J--) {
            View viewM13578I = m13578I(iM13579J);
            int iMo13791e = this.f33824T.mo13791e(viewM13578I);
            int iMo13788b = this.f33824T.mo13788b(viewM13578I);
            if (iMo13788b > iMo13797k && iMo13791e < iMo13793g) {
                if (iMo13788b <= iMo13793g || !z10) {
                    return viewM13578I;
                }
                if (view == null) {
                    view = viewM13578I;
                }
            }
        }
        return view;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9424y.b
    /* JADX INFO: renamed from: a */
    public final PointF mo13393a(int i10) {
        int i11 = -1;
        if (m13579J() != 0) {
            if ((i10 < m13649d1()) == this.f33830Z) {
                i11 = 1;
            }
        } else if (this.f33830Z) {
            i11 = 1;
        }
        PointF pointF = new PointF();
        if (i11 == 0) {
            return null;
        }
        if (this.f33826V == 0) {
            pointF.x = i11;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = i11;
        return pointF;
    }

    /* JADX INFO: renamed from: a1 */
    public final View m13646a1(boolean z10) {
        int iMo13797k = this.f33824T.mo13797k();
        int iMo13793g = this.f33824T.mo13793g();
        int iM13579J = m13579J();
        View view = null;
        for (int i10 = 0; i10 < iM13579J; i10++) {
            View viewM13578I = m13578I(i10);
            int iMo13791e = this.f33824T.mo13791e(viewM13578I);
            if (this.f33824T.mo13788b(viewM13578I) > iMo13797k && iMo13791e < iMo13793g) {
                if (iMo13791e >= iMo13797k || !z10) {
                    return viewM13578I;
                }
                if (view == null) {
                    view = viewM13578I;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: b1 */
    public final void m13647b1(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z, boolean z10) {
        int iMo13793g;
        int iM13651f1 = m13651f1(Integer.MIN_VALUE);
        if (iM13651f1 != Integer.MIN_VALUE && (iMo13793g = this.f33824T.mo13793g() - iM13651f1) > 0) {
            int i10 = iMo13793g - (-m13664s1(-iMo13793g, c9420u, c9425z));
            if (!z10 || i10 <= 0) {
                return;
            }
            this.f33824T.mo13801p(i10);
        }
    }

    /* JADX INFO: renamed from: c1 */
    public final void m13648c1(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z, boolean z10) {
        int iMo13797k;
        int iM13652g1 = m13652g1(Log.LOG_LEVEL_OFF);
        if (iM13652g1 != Integer.MAX_VALUE && (iMo13797k = iM13652g1 - this.f33824T.mo13797k()) > 0) {
            int iM13664s1 = iMo13797k - m13664s1(iMo13797k, c9420u, c9425z);
            if (!z10 || iM13664s1 <= 0) {
                return;
            }
            this.f33824T.mo13801p(-iM13664s1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: d0 */
    public final void mo13592d0(int i10) {
        super.mo13592d0(i10);
        for (int i11 = 0; i11 < this.f33822M; i11++) {
            C9431f c9431f = this.f33823Q[i11];
            int i12 = c9431f.f33873b;
            if (i12 != Integer.MIN_VALUE) {
                c9431f.f33873b = i12 + i10;
            }
            int i13 = c9431f.f33874c;
            if (i13 != Integer.MIN_VALUE) {
                c9431f.f33874c = i13 + i10;
            }
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final int m13649d1() {
        if (m13579J() == 0) {
            return 0;
        }
        return RecyclerView.AbstractC9413n.m13566V(m13578I(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: e0 */
    public final void mo13593e0(int i10) {
        super.mo13593e0(i10);
        for (int i11 = 0; i11 < this.f33822M; i11++) {
            C9431f c9431f = this.f33823Q[i11];
            int i12 = c9431f.f33873b;
            if (i12 != Integer.MIN_VALUE) {
                c9431f.f33873b = i12 + i10;
            }
            int i13 = c9431f.f33874c;
            if (i13 != Integer.MIN_VALUE) {
                c9431f.f33874c = i13 + i10;
            }
        }
    }

    /* JADX INFO: renamed from: e1 */
    public final int m13650e1() {
        int iM13579J = m13579J();
        if (iM13579J == 0) {
            return 0;
        }
        return RecyclerView.AbstractC9413n.m13566V(m13578I(iM13579J - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: f0 */
    public final void mo13594f0(RecyclerView.AbstractC9405f abstractC9405f) {
        this.f33834d0.m13671b();
        for (int i10 = 0; i10 < this.f33822M; i10++) {
            this.f33823Q[i10].m13682d();
        }
    }

    /* JADX INFO: renamed from: f1 */
    public final int m13651f1(int i10) {
        int iM13686h = this.f33823Q[0].m13686h(i10);
        for (int i11 = 1; i11 < this.f33822M; i11++) {
            int iM13686h2 = this.f33823Q[i11].m13686h(i10);
            if (iM13686h2 > iM13686h) {
                iM13686h = iM13686h2;
            }
        }
        return iM13686h;
    }

    /* JADX INFO: renamed from: g1 */
    public final int m13652g1(int i10) {
        int iM13688j = this.f33823Q[0].m13688j(i10);
        for (int i11 = 1; i11 < this.f33822M; i11++) {
            int iM13688j2 = this.f33823Q[i11].m13688j(i10);
            if (iM13688j2 < iM13688j) {
                iM13688j = iM13688j2;
            }
        }
        return iM13688j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: h0 */
    public final void mo13402h0(RecyclerView recyclerView, RecyclerView.C9420u c9420u) {
        RecyclerView recyclerView2 = this.f33756b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.f33845o0);
        }
        for (int i10 = 0; i10 < this.f33822M; i10++) {
            this.f33823Q[i10].m13682d();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    /* JADX WARN: Code duplicated, block: B:24:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: h1 */
    public final void m13653h1(int i10, int i11, int i12) {
        int i13;
        int i14;
        C9429d c9429d;
        int iM13650e1;
        int iM13650e2 = this.f33830Z ? m13650e1() : m13649d1();
        if (i12 == 8) {
            if (i10 < i11) {
                i13 = i11 + 1;
            } else {
                i13 = i10 + 1;
                i14 = i11;
            }
            c9429d = this.f33834d0;
            c9429d.m13676g(i14);
            if (i12 != 1) {
                c9429d.m13677h(i10, i11);
            } else if (i12 != 2) {
                c9429d.m13678i(i10, i11);
            } else if (i12 == 8) {
                c9429d.m13678i(i10, 1);
                c9429d.m13677h(i11, 1);
            }
            if (i13 <= iM13650e2) {
                return;
            }
            if (this.f33830Z) {
                iM13650e1 = m13649d1();
            } else {
                iM13650e1 = m13650e1();
            }
            if (i14 <= iM13650e1) {
                m13577F0();
            }
        }
        i13 = i10 + i11;
        i14 = i10;
        c9429d = this.f33834d0;
        c9429d.m13676g(i14);
        if (i12 != 1) {
            c9429d.m13677h(i10, i11);
        } else if (i12 != 2) {
            c9429d.m13678i(i10, i11);
        } else if (i12 == 8) {
            c9429d.m13678i(i10, 1);
            c9429d.m13677h(i11, 1);
        }
        if (i13 <= iM13650e2) {
            return;
        }
        if (this.f33830Z) {
            iM13650e1 = m13649d1();
        } else {
            iM13650e1 = m13650e1();
        }
        if (i14 <= iM13650e1) {
            m13577F0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0046  */
    /* JADX WARN: Code duplicated, block: B:37:0x0051  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: i0 */
    public final View mo13345i0(View view, int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        View viewM13447F;
        int i11;
        View viewM13687i;
        if (m13579J() != 0) {
            RecyclerView recyclerView = this.f33756b;
            if (recyclerView == null || (viewM13447F = recyclerView.m13447F(view)) == null || this.f33755a.f33912c.contains(viewM13447F)) {
                viewM13447F = null;
            }
            if (viewM13447F != null) {
                m13663r1();
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 17) {
                            if (i10 != 33) {
                                if (i10 == 66 ? this.f33826V == 0 : !(i10 != 130 || this.f33826V != 1)) {
                                    i11 = 1;
                                }
                            } else if (this.f33826V == 1) {
                                i11 = -1;
                            }
                            i11 = Integer.MIN_VALUE;
                        } else if (this.f33826V == 0) {
                            i11 = -1;
                        } else {
                            i11 = Integer.MIN_VALUE;
                        }
                    } else if (this.f33826V != 1 && m13655j1()) {
                        i11 = -1;
                    } else {
                        i11 = 1;
                    }
                } else if (this.f33826V != 1 && m13655j1()) {
                    i11 = 1;
                } else {
                    i11 = -1;
                }
                if (i11 != Integer.MIN_VALUE) {
                    C9428c c9428c = (C9428c) viewM13447F.getLayoutParams();
                    boolean z10 = c9428c.f33855f;
                    C9431f c9431f = c9428c.f33854e;
                    int iM13650e1 = i11 == 1 ? m13650e1() : m13649d1();
                    m13667v1(iM13650e1, c9425z);
                    m13665t1(i11);
                    C9450s c9450s = this.f33828X;
                    c9450s.f34096c = c9450s.f34097d + iM13650e1;
                    c9450s.f34095b = (int) (this.f33824T.mo13798l() * 0.33333334f);
                    c9450s.f34101h = true;
                    c9450s.f34094a = false;
                    m13644Y0(c9420u, c9450s, c9425z);
                    this.f33836f0 = this.f33830Z;
                    if (!z10 && (viewM13687i = c9431f.m13687i(iM13650e1, i11)) != null && viewM13687i != viewM13447F) {
                        return viewM13687i;
                    }
                    if (m13658m1(i11)) {
                        for (int i12 = this.f33822M - 1; i12 >= 0; i12--) {
                            View viewM13687i2 = this.f33823Q[i12].m13687i(iM13650e1, i11);
                            if (viewM13687i2 != null && viewM13687i2 != viewM13447F) {
                                return viewM13687i2;
                            }
                        }
                    } else {
                        for (int i13 = 0; i13 < this.f33822M; i13++) {
                            View viewM13687i3 = this.f33823Q[i13].m13687i(iM13650e1, i11);
                            if (viewM13687i3 != null && viewM13687i3 != viewM13447F) {
                                return viewM13687i3;
                            }
                        }
                    }
                    boolean z11 = (this.f33829Y ^ true) == (i11 == -1);
                    if (!z10) {
                        View viewMo13383E = mo13383E(z11 ? c9431f.m13683e() : c9431f.m13684f());
                        if (viewMo13383E != null && viewMo13383E != viewM13447F) {
                            return viewMo13383E;
                        }
                    }
                    if (m13658m1(i11)) {
                        for (int i14 = this.f33822M - 1; i14 >= 0; i14--) {
                            if (i14 != c9431f.f33876e) {
                                View viewMo13383E2 = mo13383E(z11 ? this.f33823Q[i14].m13683e() : this.f33823Q[i14].m13684f());
                                if (viewMo13383E2 != null && viewMo13383E2 != viewM13447F) {
                                    return viewMo13383E2;
                                }
                            }
                        }
                    } else {
                        for (int i15 = 0; i15 < this.f33822M; i15++) {
                            View viewMo13383E3 = mo13383E(z11 ? this.f33823Q[i15].m13683e() : this.f33823Q[i15].m13684f());
                            if (viewMo13383E3 != null && viewMo13383E3 != viewM13447F) {
                                return viewMo13383E3;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0091  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00f2 A[SYNTHETIC] */
    /* JADX INFO: renamed from: i1 */
    public final View m13654i1() {
        int i10;
        View viewM13578I;
        int iMo13791e;
        int iMo13791e2;
        boolean z10;
        boolean z11;
        boolean z12;
        int iMo13788b;
        int iMo13788b2;
        boolean z13;
        boolean z14;
        int iM13579J = m13579J();
        int i11 = iM13579J - 1;
        BitSet bitSet = new BitSet(this.f33822M);
        bitSet.set(0, this.f33822M, true);
        byte b10 = (this.f33826V == 1 && m13655j1()) ? (byte) 1 : (byte) -1;
        if (this.f33830Z) {
            iM13579J = -1;
        } else {
            i11 = 0;
        }
        int i12 = i11 < iM13579J ? 1 : -1;
        while (i11 != iM13579J) {
            View viewM13578I2 = m13578I(i11);
            C9428c c9428c = (C9428c) viewM13578I2.getLayoutParams();
            if (bitSet.get(c9428c.f33854e.f33876e)) {
                C9431f c9431f = c9428c.f33854e;
                if (this.f33830Z) {
                    int i13 = c9431f.f33874c;
                    if (i13 == Integer.MIN_VALUE) {
                        c9431f.m13680b();
                        i13 = c9431f.f33874c;
                    }
                    if (i13 < this.f33824T.mo13793g()) {
                        z13 = ((C9428c) ((View) C2491c.m3973b(1, c9431f.f33872a)).getLayoutParams()).f33855f;
                        z14 = !z13;
                    } else {
                        z14 = false;
                    }
                } else {
                    int i14 = c9431f.f33873b;
                    if (i14 == Integer.MIN_VALUE) {
                        c9431f.m13681c();
                        i14 = c9431f.f33873b;
                    }
                    if (i14 > this.f33824T.mo13797k()) {
                        z13 = ((C9428c) c9431f.f33872a.get(0).getLayoutParams()).f33855f;
                        z14 = !z13;
                    } else {
                        z14 = false;
                    }
                }
                if (!z14) {
                    bitSet.clear(c9428c.f33854e.f33876e);
                    if (!c9428c.f33855f && (i10 = i11 + i12) != iM13579J) {
                        viewM13578I = m13578I(i10);
                        if (this.f33830Z) {
                            iMo13788b = this.f33824T.mo13788b(viewM13578I2);
                            iMo13788b2 = this.f33824T.mo13788b(viewM13578I);
                            if (iMo13788b >= iMo13788b2) {
                                if (iMo13788b == iMo13788b2) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z10) {
                                    if (c9428c.f33854e.f33876e - ((C9428c) viewM13578I.getLayoutParams()).f33854e.f33876e < 0) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (b10 < 0) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z11 != z12) {
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else {
                            iMo13791e = this.f33824T.mo13791e(viewM13578I2);
                            iMo13791e2 = this.f33824T.mo13791e(viewM13578I);
                            if (iMo13791e <= iMo13791e2) {
                                if (iMo13791e == iMo13791e2) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z10) {
                                    if (c9428c.f33854e.f33876e - ((C9428c) viewM13578I.getLayoutParams()).f33854e.f33876e < 0) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (b10 < 0) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z11 != z12) {
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                    i11 += i12;
                }
            } else {
                if (!c9428c.f33855f) {
                    viewM13578I = m13578I(i10);
                    if (this.f33830Z) {
                        iMo13788b = this.f33824T.mo13788b(viewM13578I2);
                        iMo13788b2 = this.f33824T.mo13788b(viewM13578I);
                        if (iMo13788b >= iMo13788b2) {
                            if (iMo13788b == iMo13788b2) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                if (c9428c.f33854e.f33876e - ((C9428c) viewM13578I.getLayoutParams()).f33854e.f33876e < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (b10 < 0) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (z11 != z12) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iMo13791e = this.f33824T.mo13791e(viewM13578I2);
                        iMo13791e2 = this.f33824T.mo13791e(viewM13578I);
                        if (iMo13791e <= iMo13791e2) {
                            if (iMo13791e == iMo13791e2) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                if (c9428c.f33854e.f33876e - ((C9428c) viewM13578I.getLayoutParams()).f33854e.f33876e < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (b10 < 0) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (z11 != z12) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i11 += i12;
            }
            return viewM13578I2;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: j0 */
    public final void mo13404j0(AccessibilityEvent accessibilityEvent) {
        super.mo13404j0(accessibilityEvent);
        if (m13579J() > 0) {
            View viewM13646a1 = m13646a1(false);
            View viewM13645Z0 = m13645Z0(false);
            if (viewM13646a1 == null || viewM13645Z0 == null) {
                return;
            }
            int iM13566V = RecyclerView.AbstractC9413n.m13566V(viewM13646a1);
            int iM13566V2 = RecyclerView.AbstractC9413n.m13566V(viewM13645Z0);
            if (iM13566V < iM13566V2) {
                accessibilityEvent.setFromIndex(iM13566V);
                accessibilityEvent.setToIndex(iM13566V2);
            } else {
                accessibilityEvent.setFromIndex(iM13566V2);
                accessibilityEvent.setToIndex(iM13566V);
            }
        }
    }

    /* JADX INFO: renamed from: j1 */
    public final boolean m13655j1() {
        return m13589U() == 1;
    }

    /* JADX INFO: renamed from: k1 */
    public final void m13656k1(View view, int i10, int i11) {
        Rect rect = this.f33840j0;
        m13600q(rect, view);
        C9428c c9428c = (C9428c) view.getLayoutParams();
        int iM13639x1 = m13639x1(i10, ((ViewGroup.MarginLayoutParams) c9428c).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) c9428c).rightMargin + rect.right);
        int iM13639x2 = m13639x1(i11, ((ViewGroup.MarginLayoutParams) c9428c).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) c9428c).bottomMargin + rect.bottom);
        if (m13585O0(view, iM13639x1, iM13639x2, c9428c)) {
            view.measure(iM13639x1, iM13639x2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:109:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:131:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:133:0x0209  */
    /* JADX WARN: Code duplicated, block: B:263:0x042d  */
    /* JADX WARN: Code duplicated, block: B:274:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x01fc A[SYNTHETIC] */
    /* JADX INFO: renamed from: l1 */
    public final void m13657l1(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z, boolean z10) {
        boolean z11;
        C9430e c9430e;
        int iM13579J;
        int i10;
        int iM13566V;
        int iM13566V2;
        int iM13579J2;
        int i11;
        boolean z12;
        C9430e c9430e2 = this.f33838h0;
        C9427b c9427b = this.f33841k0;
        if (!(c9430e2 == null && this.f33832b0 == -1) && c9425z.m13638b() == 0) {
            m13571A0(c9420u);
            c9427b.m13669a();
            return;
        }
        boolean z13 = (c9427b.f33851e && this.f33832b0 == -1 && this.f33838h0 == null) ? false : true;
        C9429d c9429d = this.f33834d0;
        StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
        if (z13) {
            c9427b.m13669a();
            C9430e c9430e3 = this.f33838h0;
            if (c9430e3 != null) {
                int i12 = c9430e3.f33864c;
                if (i12 > 0) {
                    if (i12 == this.f33822M) {
                        for (int i13 = 0; i13 < this.f33822M; i13++) {
                            this.f33823Q[i13].m13682d();
                            C9430e c9430e4 = this.f33838h0;
                            int iMo13793g = c9430e4.f33865d[i13];
                            if (iMo13793g != Integer.MIN_VALUE) {
                                iMo13793g += c9430e4.f33870j ? this.f33824T.mo13793g() : this.f33824T.mo13797k();
                            }
                            C9431f c9431f = this.f33823Q[i13];
                            c9431f.f33873b = iMo13793g;
                            c9431f.f33874c = iMo13793g;
                        }
                    } else {
                        c9430e3.f33865d = null;
                        c9430e3.f33864c = 0;
                        c9430e3.f33866e = 0;
                        c9430e3.f33867f = null;
                        c9430e3.f33868g = null;
                        c9430e3.f33862a = c9430e3.f33863b;
                    }
                }
                C9430e c9430e5 = this.f33838h0;
                this.f33837g0 = c9430e5.f33871k;
                boolean z14 = c9430e5.f33869h;
                mo13410o(null);
                C9430e c9430e6 = this.f33838h0;
                if (c9430e6 != null && c9430e6.f33869h != z14) {
                    c9430e6.f33869h = z14;
                }
                this.f33829Y = z14;
                m13577F0();
                m13663r1();
                C9430e c9430e7 = this.f33838h0;
                int i14 = c9430e7.f33862a;
                if (i14 != -1) {
                    this.f33832b0 = i14;
                    c9427b.f33849c = c9430e7.f33870j;
                } else {
                    c9427b.f33849c = this.f33830Z;
                }
                if (c9430e7.f33866e > 1) {
                    c9429d.f33856a = c9430e7.f33867f;
                    c9429d.f33857b = c9430e7.f33868g;
                }
            } else {
                m13663r1();
                c9427b.f33849c = this.f33830Z;
            }
            if (c9425z.f33814g || (i11 = this.f33832b0) == -1) {
                if (this.f33836f0) {
                    int iM13638b = c9425z.m13638b();
                    iM13579J2 = m13579J() - 1;
                    while (true) {
                        if (iM13579J2 < 0) {
                            iM13566V2 = 0;
                            break;
                        }
                        iM13566V2 = RecyclerView.AbstractC9413n.m13566V(m13578I(iM13579J2));
                        if (iM13566V2 < 0 && iM13566V2 < iM13638b) {
                            break;
                        } else {
                            iM13579J2--;
                        }
                    }
                } else {
                    int iM13638b2 = c9425z.m13638b();
                    iM13579J = m13579J();
                    i10 = 0;
                    while (true) {
                        if (i10 >= iM13579J) {
                            iM13566V2 = 0;
                            break;
                        }
                        iM13566V = RecyclerView.AbstractC9413n.m13566V(m13578I(i10));
                        if (iM13566V < 0 && iM13566V < iM13638b2) {
                            iM13566V2 = iM13566V;
                            break;
                        }
                        i10++;
                    }
                }
                c9427b.f33847a = iM13566V2;
                c9427b.f33848b = Integer.MIN_VALUE;
            } else if (i11 < 0 || i11 >= c9425z.m13638b()) {
                this.f33832b0 = -1;
                this.f33833c0 = Integer.MIN_VALUE;
                if (this.f33836f0) {
                    int iM13638b3 = c9425z.m13638b();
                    iM13579J2 = m13579J() - 1;
                    while (true) {
                        if (iM13579J2 < 0) {
                            iM13566V2 = 0;
                            break;
                        } else {
                            iM13566V2 = RecyclerView.AbstractC9413n.m13566V(m13578I(iM13579J2));
                            if (iM13566V2 < 0) {
                            }
                            iM13579J2--;
                        }
                    }
                } else {
                    int iM13638b4 = c9425z.m13638b();
                    iM13579J = m13579J();
                    i10 = 0;
                    while (true) {
                        if (i10 >= iM13579J) {
                            iM13566V2 = 0;
                            break;
                        } else {
                            iM13566V = RecyclerView.AbstractC9413n.m13566V(m13578I(i10));
                            if (iM13566V < 0) {
                            }
                            i10++;
                        }
                    }
                }
                c9427b.f33847a = iM13566V2;
                c9427b.f33848b = Integer.MIN_VALUE;
            } else {
                C9430e c9430e8 = this.f33838h0;
                if (c9430e8 == null || c9430e8.f33862a == -1 || c9430e8.f33864c < 1) {
                    View viewMo13383E = mo13383E(this.f33832b0);
                    if (viewMo13383E != null) {
                        c9427b.f33847a = this.f33830Z ? m13650e1() : m13649d1();
                        if (this.f33833c0 != Integer.MIN_VALUE) {
                            if (c9427b.f33849c) {
                                c9427b.f33848b = (this.f33824T.mo13793g() - this.f33833c0) - this.f33824T.mo13788b(viewMo13383E);
                            } else {
                                c9427b.f33848b = (this.f33824T.mo13797k() + this.f33833c0) - this.f33824T.mo13791e(viewMo13383E);
                            }
                        } else if (this.f33824T.mo13789c(viewMo13383E) > this.f33824T.mo13798l()) {
                            c9427b.f33848b = c9427b.f33849c ? this.f33824T.mo13793g() : this.f33824T.mo13797k();
                        } else {
                            int iMo13791e = this.f33824T.mo13791e(viewMo13383E) - this.f33824T.mo13797k();
                            if (iMo13791e < 0) {
                                c9427b.f33848b = -iMo13791e;
                            } else {
                                int iMo13793g2 = this.f33824T.mo13793g() - this.f33824T.mo13788b(viewMo13383E);
                                if (iMo13793g2 < 0) {
                                    c9427b.f33848b = iMo13793g2;
                                } else {
                                    c9427b.f33848b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i15 = this.f33832b0;
                        c9427b.f33847a = i15;
                        int i16 = this.f33833c0;
                        if (i16 == Integer.MIN_VALUE) {
                            if (m13579J() != 0) {
                                if ((i15 < m13649d1()) != this.f33830Z) {
                                    z12 = false;
                                } else {
                                    z12 = true;
                                }
                            } else if (this.f33830Z) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            c9427b.f33849c = z12;
                            c9427b.f33848b = z12 ? staggeredGridLayoutManager.f33824T.mo13793g() : staggeredGridLayoutManager.f33824T.mo13797k();
                        } else if (c9427b.f33849c) {
                            c9427b.f33848b = staggeredGridLayoutManager.f33824T.mo13793g() - i16;
                        } else {
                            c9427b.f33848b = staggeredGridLayoutManager.f33824T.mo13797k() + i16;
                        }
                        c9427b.f33850d = true;
                    }
                } else {
                    c9427b.f33848b = Integer.MIN_VALUE;
                    c9427b.f33847a = this.f33832b0;
                }
            }
            c9427b.f33851e = true;
        }
        if (this.f33838h0 == null && this.f33832b0 == -1 && (c9427b.f33849c != this.f33836f0 || m13655j1() != this.f33837g0)) {
            c9429d.m13671b();
            c9427b.f33850d = true;
        }
        if (m13579J() > 0 && ((c9430e = this.f33838h0) == null || c9430e.f33864c < 1)) {
            if (c9427b.f33850d) {
                for (int i17 = 0; i17 < this.f33822M; i17++) {
                    this.f33823Q[i17].m13682d();
                    int i18 = c9427b.f33848b;
                    if (i18 != Integer.MIN_VALUE) {
                        C9431f c9431f2 = this.f33823Q[i17];
                        c9431f2.f33873b = i18;
                        c9431f2.f33874c = i18;
                    }
                }
            } else if (z13 || c9427b.f33852f == null) {
                for (int i19 = 0; i19 < this.f33822M; i19++) {
                    C9431f c9431f3 = this.f33823Q[i19];
                    boolean z15 = this.f33830Z;
                    int i20 = c9427b.f33848b;
                    int iM13686h = z15 ? c9431f3.m13686h(Integer.MIN_VALUE) : c9431f3.m13688j(Integer.MIN_VALUE);
                    c9431f3.m13682d();
                    if (iM13686h != Integer.MIN_VALUE) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                        if ((!z15 || iM13686h >= staggeredGridLayoutManager2.f33824T.mo13793g()) && (z15 || iM13686h <= staggeredGridLayoutManager2.f33824T.mo13797k())) {
                            if (i20 != Integer.MIN_VALUE) {
                                iM13686h += i20;
                            }
                            c9431f3.f33874c = iM13686h;
                            c9431f3.f33873b = iM13686h;
                        }
                    }
                }
                C9431f[] c9431fArr = this.f33823Q;
                int length = c9431fArr.length;
                int[] iArr = c9427b.f33852f;
                if (iArr == null || iArr.length < length) {
                    c9427b.f33852f = new int[staggeredGridLayoutManager.f33823Q.length];
                }
                for (int i21 = 0; i21 < length; i21++) {
                    c9427b.f33852f[i21] = c9431fArr[i21].m13688j(Integer.MIN_VALUE);
                }
            } else {
                for (int i22 = 0; i22 < this.f33822M; i22++) {
                    C9431f c9431f4 = this.f33823Q[i22];
                    c9431f4.m13682d();
                    int i23 = c9427b.f33852f[i22];
                    c9431f4.f33873b = i23;
                    c9431f4.f33874c = i23;
                }
            }
        }
        m13574D(c9420u);
        C9450s c9450s = this.f33828X;
        c9450s.f34094a = false;
        this.f33842l0 = false;
        int iMo13798l = this.f33825U.mo13798l();
        this.f33827W = iMo13798l / this.f33822M;
        this.f33839i0 = View.MeasureSpec.makeMeasureSpec(iMo13798l, this.f33825U.mo13795i());
        m13667v1(c9427b.f33847a, c9425z);
        if (c9427b.f33849c) {
            m13665t1(-1);
            m13644Y0(c9420u, c9450s, c9425z);
            m13665t1(1);
            c9450s.f34096c = c9427b.f33847a + c9450s.f34097d;
            m13644Y0(c9420u, c9450s, c9425z);
        } else {
            m13665t1(1);
            m13644Y0(c9420u, c9450s, c9425z);
            m13665t1(-1);
            c9450s.f34096c = c9427b.f33847a + c9450s.f34097d;
            m13644Y0(c9420u, c9450s, c9425z);
        }
        if (this.f33825U.mo13795i() != 1073741824) {
            int iM13579J3 = m13579J();
            float fMax = 0.0f;
            for (int i24 = 0; i24 < iM13579J3; i24++) {
                View viewM13578I = m13578I(i24);
                float fMo13789c = this.f33825U.mo13789c(viewM13578I);
                if (fMo13789c >= fMax) {
                    if (((C9428c) viewM13578I.getLayoutParams()).f33855f) {
                        fMo13789c = (fMo13789c * 1.0f) / this.f33822M;
                    }
                    fMax = Math.max(fMax, fMo13789c);
                }
            }
            int i25 = this.f33827W;
            int iRound = Math.round(fMax * this.f33822M);
            if (this.f33825U.mo13795i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, this.f33825U.mo13798l());
            }
            this.f33827W = iRound / this.f33822M;
            this.f33839i0 = View.MeasureSpec.makeMeasureSpec(iRound, this.f33825U.mo13795i());
            if (this.f33827W != i25) {
                for (int i26 = 0; i26 < iM13579J3; i26++) {
                    View viewM13578I2 = m13578I(i26);
                    C9428c c9428c = (C9428c) viewM13578I2.getLayoutParams();
                    if (!c9428c.f33855f) {
                        if (m13655j1() && this.f33826V == 1) {
                            int i27 = -((this.f33822M - 1) - c9428c.f33854e.f33876e);
                            viewM13578I2.offsetLeftAndRight((this.f33827W * i27) - (i27 * i25));
                        } else {
                            int i28 = c9428c.f33854e.f33876e;
                            int i29 = this.f33827W * i28;
                            int i30 = i28 * i25;
                            if (this.f33826V == 1) {
                                viewM13578I2.offsetLeftAndRight(i29 - i30);
                            } else {
                                viewM13578I2.offsetTopAndBottom(i29 - i30);
                            }
                        }
                    }
                }
            }
        }
        if (m13579J() > 0) {
            if (this.f33830Z) {
                m13647b1(c9420u, c9425z, true);
                m13648c1(c9420u, c9425z, false);
            } else {
                m13648c1(c9420u, c9425z, true);
                m13647b1(c9420u, c9425z, false);
            }
        }
        if (z10 && !c9425z.f33814g && this.f33835e0 != 0 && m13579J() > 0 && (this.f33842l0 || m13654i1() != null)) {
            RecyclerView recyclerView = this.f33756b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.f33845o0);
            }
            z11 = m13640U0();
        }
        if (c9425z.f33814g) {
            c9427b.m13669a();
        }
        this.f33836f0 = c9427b.f33849c;
        this.f33837g0 = m13655j1();
        if (z11) {
            c9427b.m13669a();
            m13657l1(c9420u, c9425z, false);
        }
    }

    /* JADX INFO: renamed from: m1 */
    public final boolean m13658m1(int i10) {
        if (this.f33826V == 0) {
            return (i10 == -1) != this.f33830Z;
        }
        return ((i10 == -1) == this.f33830Z) == m13655j1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: n0 */
    public final void mo13349n0(int i10, int i11) {
        m13653h1(i10, i11, 1);
    }

    /* JADX INFO: renamed from: n1 */
    public final void m13659n1(int i10, RecyclerView.C9425z c9425z) {
        int iM13649d1;
        int i11;
        if (i10 > 0) {
            iM13649d1 = m13650e1();
            i11 = 1;
        } else {
            iM13649d1 = m13649d1();
            i11 = -1;
        }
        C9450s c9450s = this.f33828X;
        c9450s.f34094a = true;
        m13667v1(iM13649d1, c9425z);
        m13665t1(i11);
        c9450s.f34096c = iM13649d1 + c9450s.f34097d;
        c9450s.f34095b = Math.abs(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: o */
    public final void mo13410o(String str) {
        if (this.f33838h0 == null) {
            super.mo13410o(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: o0 */
    public final void mo13350o0() {
        this.f33834d0.m13671b();
        m13577F0();
    }

    /* JADX INFO: renamed from: o1 */
    public final void m13660o1(RecyclerView.C9420u c9420u, C9450s c9450s) {
        int iMin;
        if (!c9450s.f34094a || c9450s.f34102i) {
            return;
        }
        if (c9450s.f34095b == 0) {
            if (c9450s.f34098e == -1) {
                m13661p1(c9450s.f34100g, c9420u);
                return;
            } else {
                m13662q1(c9450s.f34099f, c9420u);
                return;
            }
        }
        int i10 = 1;
        if (c9450s.f34098e == -1) {
            int i11 = c9450s.f34099f;
            int iM13688j = this.f33823Q[0].m13688j(i11);
            while (i10 < this.f33822M) {
                int iM13688j2 = this.f33823Q[i10].m13688j(i11);
                if (iM13688j2 > iM13688j) {
                    iM13688j = iM13688j2;
                }
                i10++;
            }
            int i12 = i11 - iM13688j;
            m13661p1(i12 < 0 ? c9450s.f34100g : c9450s.f34100g - Math.min(i12, c9450s.f34095b), c9420u);
            return;
        }
        int i13 = c9450s.f34100g;
        int iM13686h = this.f33823Q[0].m13686h(i13);
        while (i10 < this.f33822M) {
            int iM13686h2 = this.f33823Q[i10].m13686h(i13);
            if (iM13686h2 < iM13686h) {
                iM13686h = iM13686h2;
            }
            i10++;
        }
        int i14 = iM13686h - c9450s.f34100g;
        if (i14 < 0) {
            iMin = c9450s.f34099f;
        } else {
            iMin = Math.min(i14, c9450s.f34095b) + c9450s.f34099f;
        }
        m13662q1(iMin, c9420u);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: p0 */
    public final void mo13352p0(int i10, int i11) {
        m13653h1(i10, i11, 8);
    }

    /* JADX INFO: renamed from: p1 */
    public final void m13661p1(int i10, RecyclerView.C9420u c9420u) {
        for (int iM13579J = m13579J() - 1; iM13579J >= 0; iM13579J--) {
            View viewM13578I = m13578I(iM13579J);
            if (this.f33824T.mo13791e(viewM13578I) < i10 || this.f33824T.mo13800o(viewM13578I) < i10) {
                return;
            }
            C9428c c9428c = (C9428c) viewM13578I.getLayoutParams();
            if (c9428c.f33855f) {
                for (int i11 = 0; i11 < this.f33822M; i11++) {
                    if (this.f33823Q[i11].f33872a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f33822M; i12++) {
                    this.f33823Q[i12].m13689k();
                }
            } else if (c9428c.f33854e.f33872a.size() == 1) {
                return;
            } else {
                c9428c.f33854e.m13689k();
            }
            m13575D0(viewM13578I);
            c9420u.m13621j(viewM13578I);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: q0 */
    public final void mo13354q0(int i10, int i11) {
        m13653h1(i10, i11, 2);
    }

    /* JADX INFO: renamed from: q1 */
    public final void m13662q1(int i10, RecyclerView.C9420u c9420u) {
        while (m13579J() > 0) {
            View viewM13578I = m13578I(0);
            if (this.f33824T.mo13788b(viewM13578I) > i10 || this.f33824T.mo13799n(viewM13578I) > i10) {
                return;
            }
            C9428c c9428c = (C9428c) viewM13578I.getLayoutParams();
            if (c9428c.f33855f) {
                for (int i11 = 0; i11 < this.f33822M; i11++) {
                    if (this.f33823Q[i11].f33872a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f33822M; i12++) {
                    this.f33823Q[i12].m13690l();
                }
            } else if (c9428c.f33854e.f33872a.size() == 1) {
                return;
            } else {
                c9428c.f33854e.m13690l();
            }
            m13575D0(viewM13578I);
            c9420u.m13621j(viewM13578I);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: r */
    public final boolean mo13412r() {
        return this.f33826V == 0;
    }

    /* JADX INFO: renamed from: r1 */
    public final void m13663r1() {
        if (this.f33826V == 1 || !m13655j1()) {
            this.f33830Z = this.f33829Y;
        } else {
            this.f33830Z = !this.f33829Y;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: s */
    public final boolean mo13414s() {
        return this.f33826V == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: s0 */
    public final void mo13355s0(RecyclerView recyclerView, int i10, int i11) {
        m13653h1(i10, i11, 4);
    }

    /* JADX INFO: renamed from: s1 */
    public final int m13664s1(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        if (m13579J() == 0 || i10 == 0) {
            return 0;
        }
        m13659n1(i10, c9425z);
        C9450s c9450s = this.f33828X;
        int iM13644Y0 = m13644Y0(c9420u, c9450s, c9425z);
        if (c9450s.f34095b >= iM13644Y0) {
            i10 = i10 < 0 ? -iM13644Y0 : iM13644Y0;
        }
        this.f33824T.mo13801p(-i10);
        this.f33836f0 = this.f33830Z;
        c9450s.f34095b = 0;
        m13660o1(c9420u, c9450s);
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: t */
    public final boolean mo13356t(RecyclerView.C9414o c9414o) {
        return c9414o instanceof C9428c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: t0 */
    public final void mo13357t0(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        m13657l1(c9420u, c9425z, true);
    }

    /* JADX INFO: renamed from: t1 */
    public final void m13665t1(int i10) {
        C9450s c9450s = this.f33828X;
        c9450s.f34098e = i10;
        c9450s.f34097d = this.f33830Z != (i10 == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: u0 */
    public final void mo13358u0(RecyclerView.C9425z c9425z) {
        this.f33832b0 = -1;
        this.f33833c0 = Integer.MIN_VALUE;
        this.f33838h0 = null;
        this.f33841k0.m13669a();
    }

    /* JADX INFO: renamed from: u1 */
    public final void m13666u1(int i10, int i11) {
        for (int i12 = 0; i12 < this.f33822M; i12++) {
            if (!this.f33823Q[i12].f33872a.isEmpty()) {
                m13668w1(this.f33823Q[i12], i10, i11);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: v */
    public final void mo13418v(int i10, int i11, RecyclerView.C9425z c9425z, RunnableC9446o.b bVar) {
        C9450s c9450s;
        int iM13686h;
        int iM13688j;
        if (this.f33826V != 0) {
            i10 = i11;
        }
        if (m13579J() == 0 || i10 == 0) {
            return;
        }
        m13659n1(i10, c9425z);
        int[] iArr = this.f33844n0;
        if (iArr == null || iArr.length < this.f33822M) {
            this.f33844n0 = new int[this.f33822M];
        }
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int i14 = this.f33822M;
            c9450s = this.f33828X;
            if (i12 >= i14) {
                break;
            }
            if (c9450s.f34097d == -1) {
                iM13686h = c9450s.f34099f;
                iM13688j = this.f33823Q[i12].m13688j(iM13686h);
            } else {
                iM13686h = this.f33823Q[i12].m13686h(c9450s.f34100g);
                iM13688j = c9450s.f34100g;
            }
            int i15 = iM13686h - iM13688j;
            if (i15 >= 0) {
                this.f33844n0[i13] = i15;
                i13++;
            }
            i12++;
        }
        Arrays.sort(this.f33844n0, 0, i13);
        for (int i16 = 0; i16 < i13; i16++) {
            int i17 = c9450s.f34096c;
            if (i17 < 0 || i17 >= c9425z.m13638b()) {
                return;
            }
            bVar.m13749a(c9450s.f34096c, this.f33844n0[i16]);
            c9450s.f34096c += c9450s.f34097d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: v0 */
    public final void mo13419v0(Parcelable parcelable) {
        if (parcelable instanceof C9430e) {
            C9430e c9430e = (C9430e) parcelable;
            this.f33838h0 = c9430e;
            if (this.f33832b0 != -1) {
                c9430e.f33865d = null;
                c9430e.f33864c = 0;
                c9430e.f33862a = -1;
                c9430e.f33863b = -1;
                c9430e.f33865d = null;
                c9430e.f33864c = 0;
                c9430e.f33866e = 0;
                c9430e.f33867f = null;
                c9430e.f33868g = null;
            }
            m13577F0();
        }
    }

    /* JADX INFO: renamed from: v1 */
    public final void m13667v1(int i10, RecyclerView.C9425z c9425z) {
        int iMo13798l;
        int iMo13798l2;
        int i11;
        C9450s c9450s = this.f33828X;
        boolean z10 = false;
        c9450s.f34095b = 0;
        c9450s.f34096c = i10;
        RecyclerView.AbstractC9424y abstractC9424y = this.f33759e;
        if (!(abstractC9424y != null && abstractC9424y.f33799e) || (i11 = c9425z.f33808a) == -1) {
            iMo13798l = 0;
            iMo13798l2 = 0;
        } else {
            if (this.f33830Z == (i11 < i10)) {
                iMo13798l = this.f33824T.mo13798l();
                iMo13798l2 = 0;
            } else {
                iMo13798l2 = this.f33824T.mo13798l();
                iMo13798l = 0;
            }
        }
        RecyclerView recyclerView = this.f33756b;
        if (recyclerView == null || !recyclerView.f33685h) {
            c9450s.f34100g = this.f33824T.mo13792f() + iMo13798l;
            c9450s.f34099f = -iMo13798l2;
        } else {
            c9450s.f34099f = this.f33824T.mo13797k() - iMo13798l2;
            c9450s.f34100g = this.f33824T.mo13793g() + iMo13798l;
        }
        c9450s.f34101h = false;
        c9450s.f34094a = true;
        if (this.f33824T.mo13795i() == 0 && this.f33824T.mo13792f() == 0) {
            z10 = true;
        }
        c9450s.f34102i = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: w0 */
    public final Parcelable mo13422w0() {
        int iM13688j;
        int iMo13797k;
        int[] iArr;
        C9430e c9430e = this.f33838h0;
        if (c9430e != null) {
            C9430e c9430e2 = new C9430e();
            c9430e2.f33864c = c9430e.f33864c;
            c9430e2.f33862a = c9430e.f33862a;
            c9430e2.f33863b = c9430e.f33863b;
            c9430e2.f33865d = c9430e.f33865d;
            c9430e2.f33866e = c9430e.f33866e;
            c9430e2.f33867f = c9430e.f33867f;
            c9430e2.f33869h = c9430e.f33869h;
            c9430e2.f33870j = c9430e.f33870j;
            c9430e2.f33871k = c9430e.f33871k;
            c9430e2.f33868g = c9430e.f33868g;
            return c9430e2;
        }
        C9430e c9430e3 = new C9430e();
        c9430e3.f33869h = this.f33829Y;
        c9430e3.f33870j = this.f33836f0;
        c9430e3.f33871k = this.f33837g0;
        C9429d c9429d = this.f33834d0;
        if (c9429d == null || (iArr = c9429d.f33856a) == null) {
            c9430e3.f33866e = 0;
        } else {
            c9430e3.f33867f = iArr;
            c9430e3.f33866e = iArr.length;
            c9430e3.f33868g = c9429d.f33857b;
        }
        if (m13579J() <= 0) {
            c9430e3.f33862a = -1;
            c9430e3.f33863b = -1;
            c9430e3.f33864c = 0;
            return c9430e3;
        }
        c9430e3.f33862a = this.f33836f0 ? m13650e1() : m13649d1();
        View viewM13645Z0 = this.f33830Z ? m13645Z0(true) : m13646a1(true);
        c9430e3.f33863b = viewM13645Z0 != null ? RecyclerView.AbstractC9413n.m13566V(viewM13645Z0) : -1;
        int i10 = this.f33822M;
        c9430e3.f33864c = i10;
        c9430e3.f33865d = new int[i10];
        for (int i11 = 0; i11 < this.f33822M; i11++) {
            if (this.f33836f0) {
                iM13688j = this.f33823Q[i11].m13686h(Integer.MIN_VALUE);
                if (iM13688j != Integer.MIN_VALUE) {
                    iMo13797k = this.f33824T.mo13793g();
                    iM13688j -= iMo13797k;
                }
            } else {
                iM13688j = this.f33823Q[i11].m13688j(Integer.MIN_VALUE);
                if (iM13688j != Integer.MIN_VALUE) {
                    iMo13797k = this.f33824T.mo13797k();
                    iM13688j -= iMo13797k;
                }
            }
            c9430e3.f33865d[i11] = iM13688j;
        }
        return c9430e3;
    }

    /* JADX INFO: renamed from: w1 */
    public final void m13668w1(C9431f c9431f, int i10, int i11) {
        int i12 = c9431f.f33875d;
        int i13 = c9431f.f33876e;
        if (i10 == -1) {
            int i14 = c9431f.f33873b;
            if (i14 == Integer.MIN_VALUE) {
                c9431f.m13681c();
                i14 = c9431f.f33873b;
            }
            if (i14 + i12 <= i11) {
                this.f33831a0.set(i13, false);
                return;
            }
            return;
        }
        int i15 = c9431f.f33874c;
        if (i15 == Integer.MIN_VALUE) {
            c9431f.m13680b();
            i15 = c9431f.f33874c;
        }
        if (i15 - i12 >= i11) {
            this.f33831a0.set(i13, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: x */
    public final int mo13423x(RecyclerView.C9425z c9425z) {
        return m13641V0(c9425z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: x0 */
    public final void mo13602x0(int i10) {
        if (i10 == 0) {
            m13640U0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: y */
    public final int mo13360y(RecyclerView.C9425z c9425z) {
        return m13642W0(c9425z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: z */
    public final int mo13361z(RecyclerView.C9425z c9425z) {
        return m13643X0(c9425z);
    }
}
