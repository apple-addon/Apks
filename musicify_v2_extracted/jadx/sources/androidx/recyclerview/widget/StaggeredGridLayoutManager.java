package androidx.recyclerview.widget;

import J3.C1330c;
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
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.n implements RecyclerView.y.b {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final int f33316M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final f[] f33317Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final z f33318T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final z f33319U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f33320V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f33321W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final s f33322X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f33323Y;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final BitSet f33325a0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final d f33328d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int f33329e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f33330f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f33331g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public e f33332h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f33333i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final Rect f33334j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final b f33335k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f33336l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final boolean f33337m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int[] f33338n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final a f33339o0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f33324Z = false;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f33326b0 = -1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f33327c0 = Integer.MIN_VALUE;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            StaggeredGridLayoutManager.this.U0();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33342b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f33343c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f33344d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f33345e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int[] f33346f;

        public b() {
            a();
        }

        public final void a() {
            this.f33341a = -1;
            this.f33342b = Integer.MIN_VALUE;
            this.f33343c = false;
            this.f33344d = false;
            this.f33345e = false;
            int[] iArr = this.f33346f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends RecyclerView.o {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public f f33348e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f33349f;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f33350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f33351b;

        /* JADX INFO: compiled from: MusicApp */
        @SuppressLint({"BanParcelableUsage"})
        public static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0397a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f33352a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f33353b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int[] f33354c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f33355d;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public class C0397a implements Parcelable.Creator<a> {
                @Override // android.os.Parcelable.Creator
                public final a createFromParcel(Parcel parcel) {
                    a aVar = new a();
                    aVar.f33352a = parcel.readInt();
                    aVar.f33353b = parcel.readInt();
                    aVar.f33355d = parcel.readInt() == 1;
                    int i10 = parcel.readInt();
                    if (i10 > 0) {
                        int[] iArr = new int[i10];
                        aVar.f33354c = iArr;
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
                return "FullSpanItem{mPosition=" + this.f33352a + ", mGapDir=" + this.f33353b + ", mHasUnwantedGapAfter=" + this.f33355d + ", mGapPerSpan=" + Arrays.toString(this.f33354c) + '}';
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f33352a);
                parcel.writeInt(this.f33353b);
                parcel.writeInt(this.f33355d ? 1 : 0);
                int[] iArr = this.f33354c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f33354c);
                }
            }
        }

        public final void a(a aVar) {
            if (this.f33351b == null) {
                this.f33351b = new ArrayList();
            }
            int size = this.f33351b.size();
            for (int i10 = 0; i10 < size; i10++) {
                a aVar2 = (a) this.f33351b.get(i10);
                if (aVar2.f33352a == aVar.f33352a) {
                    this.f33351b.remove(i10);
                }
                if (aVar2.f33352a >= aVar.f33352a) {
                    this.f33351b.add(i10, aVar);
                    return;
                }
            }
            this.f33351b.add(aVar);
        }

        public final void b() {
            int[] iArr = this.f33350a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f33351b = null;
        }

        public final void c(int i10) {
            int[] iArr = this.f33350a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.f33350a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int length = iArr.length;
                while (length <= i10) {
                    length *= 2;
                }
                int[] iArr3 = new int[length];
                this.f33350a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f33350a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        public final void d(int i10) {
            ArrayList arrayList = this.f33351b;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (((a) this.f33351b.get(size)).f33352a >= i10) {
                        this.f33351b.remove(size);
                    }
                }
            }
            g(i10);
        }

        public final a e(int i10, int i11, int i12) {
            ArrayList arrayList = this.f33351b;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size();
            for (int i13 = 0; i13 < size; i13++) {
                a aVar = (a) this.f33351b.get(i13);
                int i14 = aVar.f33352a;
                if (i14 >= i11) {
                    return null;
                }
                if (i14 >= i10 && (i12 == 0 || aVar.f33353b == i12 || aVar.f33355d)) {
                    return aVar;
                }
            }
            return null;
        }

        public final a f(int i10) {
            ArrayList arrayList = this.f33351b;
            if (arrayList == null) {
                return null;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f33351b.get(size);
                if (aVar.f33352a == i10) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x000e  */
        public final int g(int i10) {
            int i11;
            int[] iArr = this.f33350a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            if (this.f33351b != null) {
                a aVarF = f(i10);
                if (aVarF != null) {
                    this.f33351b.remove(aVarF);
                }
                int size = this.f33351b.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size) {
                        i12 = -1;
                        break;
                    }
                    if (((a) this.f33351b.get(i12)).f33352a >= i10) {
                        break;
                    }
                    i12++;
                }
                if (i12 != -1) {
                    a aVar = (a) this.f33351b.get(i12);
                    this.f33351b.remove(i12);
                    i11 = aVar.f33352a;
                } else {
                    i11 = -1;
                }
            } else {
                i11 = -1;
            }
            if (i11 == -1) {
                int[] iArr2 = this.f33350a;
                Arrays.fill(iArr2, i10, iArr2.length, -1);
                return this.f33350a.length;
            }
            int iMin = Math.min(i11 + 1, this.f33350a.length);
            Arrays.fill(this.f33350a, i10, iMin, -1);
            return iMin;
        }

        public final void h(int i10, int i11) {
            int[] iArr = this.f33350a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            c(i12);
            int[] iArr2 = this.f33350a;
            System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
            Arrays.fill(this.f33350a, i10, i12, -1);
            ArrayList arrayList = this.f33351b;
            if (arrayList == null) {
                return;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f33351b.get(size);
                int i13 = aVar.f33352a;
                if (i13 >= i10) {
                    aVar.f33352a = i13 + i11;
                }
            }
        }

        public final void i(int i10, int i11) {
            int[] iArr = this.f33350a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            c(i12);
            int[] iArr2 = this.f33350a;
            System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
            int[] iArr3 = this.f33350a;
            Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
            ArrayList arrayList = this.f33351b;
            if (arrayList == null) {
                return;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f33351b.get(size);
                int i13 = aVar.f33352a;
                if (i13 >= i10) {
                    if (i13 < i12) {
                        this.f33351b.remove(size);
                    } else {
                        aVar.f33352a = i13 - i11;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33358c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int[] f33359d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33360e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int[] f33361f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ArrayList f33362g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f33363h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f33364j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f33365k;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public final e createFromParcel(Parcel parcel) {
                e eVar = new e();
                eVar.f33356a = parcel.readInt();
                eVar.f33357b = parcel.readInt();
                int i10 = parcel.readInt();
                eVar.f33358c = i10;
                if (i10 > 0) {
                    int[] iArr = new int[i10];
                    eVar.f33359d = iArr;
                    parcel.readIntArray(iArr);
                }
                int i11 = parcel.readInt();
                eVar.f33360e = i11;
                if (i11 > 0) {
                    int[] iArr2 = new int[i11];
                    eVar.f33361f = iArr2;
                    parcel.readIntArray(iArr2);
                }
                eVar.f33363h = parcel.readInt() == 1;
                eVar.f33364j = parcel.readInt() == 1;
                eVar.f33365k = parcel.readInt() == 1;
                eVar.f33362g = parcel.readArrayList(d.a.class.getClassLoader());
                return eVar;
            }

            @Override // android.os.Parcelable.Creator
            public final e[] newArray(int i10) {
                return new e[i10];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f33356a);
            parcel.writeInt(this.f33357b);
            parcel.writeInt(this.f33358c);
            if (this.f33358c > 0) {
                parcel.writeIntArray(this.f33359d);
            }
            parcel.writeInt(this.f33360e);
            if (this.f33360e > 0) {
                parcel.writeIntArray(this.f33361f);
            }
            parcel.writeInt(this.f33363h ? 1 : 0);
            parcel.writeInt(this.f33364j ? 1 : 0);
            parcel.writeInt(this.f33365k ? 1 : 0);
            parcel.writeList(this.f33362g);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList<View> f33366a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33367b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33368c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33369d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f33370e;

        public f(int i10) {
            this.f33370e = i10;
        }

        public final void a(View view) {
            c cVar = (c) view.getLayoutParams();
            cVar.f33348e = this;
            ArrayList<View> arrayList = this.f33366a;
            arrayList.add(view);
            this.f33368c = Integer.MIN_VALUE;
            if (arrayList.size() == 1) {
                this.f33367b = Integer.MIN_VALUE;
            }
            if (cVar.f33269a.j() || cVar.f33269a.m()) {
                this.f33369d = StaggeredGridLayoutManager.this.f33318T.c(view) + this.f33369d;
            }
        }

        public final void b() {
            d.a aVarF;
            View view = (View) C1330c.b(1, this.f33366a);
            c cVar = (c) view.getLayoutParams();
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            this.f33368c = staggeredGridLayoutManager.f33318T.b(view);
            if (cVar.f33349f && (aVarF = staggeredGridLayoutManager.f33328d0.f(cVar.f33269a.d())) != null && aVarF.f33353b == 1) {
                int i10 = this.f33368c;
                int[] iArr = aVarF.f33354c;
                this.f33368c = (iArr == null ? 0 : iArr[this.f33370e]) + i10;
            }
        }

        public final void c() {
            d.a aVarF;
            View view = this.f33366a.get(0);
            c cVar = (c) view.getLayoutParams();
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            this.f33367b = staggeredGridLayoutManager.f33318T.e(view);
            if (cVar.f33349f && (aVarF = staggeredGridLayoutManager.f33328d0.f(cVar.f33269a.d())) != null && aVarF.f33353b == -1) {
                int i10 = this.f33367b;
                int[] iArr = aVarF.f33354c;
                this.f33367b = i10 - (iArr != null ? iArr[this.f33370e] : 0);
            }
        }

        public final void d() {
            this.f33366a.clear();
            this.f33367b = Integer.MIN_VALUE;
            this.f33368c = Integer.MIN_VALUE;
            this.f33369d = 0;
        }

        public final int e() {
            boolean z10 = StaggeredGridLayoutManager.this.f33323Y;
            ArrayList<View> arrayList = this.f33366a;
            return z10 ? g(arrayList.size() - 1, -1) : g(0, arrayList.size());
        }

        public final int f() {
            boolean z10 = StaggeredGridLayoutManager.this.f33323Y;
            ArrayList<View> arrayList = this.f33366a;
            return z10 ? g(0, arrayList.size()) : g(arrayList.size() - 1, -1);
        }

        public final int g(int i10, int i11) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            int iK = staggeredGridLayoutManager.f33318T.k();
            int iG = staggeredGridLayoutManager.f33318T.g();
            int i12 = i11 > i10 ? 1 : -1;
            while (i10 != i11) {
                View view = this.f33366a.get(i10);
                int iE = staggeredGridLayoutManager.f33318T.e(view);
                int iB = staggeredGridLayoutManager.f33318T.b(view);
                boolean z10 = iE <= iG;
                boolean z11 = iB >= iK;
                if (z10 && z11 && (iE < iK || iB > iG)) {
                    return RecyclerView.n.V(view);
                }
                i10 += i12;
            }
            return -1;
        }

        public final int h(int i10) {
            int i11 = this.f33368c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f33366a.size() == 0) {
                return i10;
            }
            b();
            return this.f33368c;
        }

        public final View i(int i10, int i11) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            ArrayList<View> arrayList = this.f33366a;
            View view = null;
            if (i11 != -1) {
                int size = arrayList.size() - 1;
                while (size >= 0) {
                    View view2 = arrayList.get(size);
                    if ((staggeredGridLayoutManager.f33323Y && RecyclerView.n.V(view2) >= i10) || ((!staggeredGridLayoutManager.f33323Y && RecyclerView.n.V(view2) <= i10) || !view2.hasFocusable())) {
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
                if ((staggeredGridLayoutManager.f33323Y && RecyclerView.n.V(view3) <= i10) || ((!staggeredGridLayoutManager.f33323Y && RecyclerView.n.V(view3) >= i10) || !view3.hasFocusable())) {
                    break;
                }
                i12++;
                view = view3;
            }
            return view;
        }

        public final int j(int i10) {
            int i11 = this.f33367b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f33366a.size() == 0) {
                return i10;
            }
            c();
            return this.f33367b;
        }

        public final void k() {
            ArrayList<View> arrayList = this.f33366a;
            int size = arrayList.size();
            View viewRemove = arrayList.remove(size - 1);
            c cVar = (c) viewRemove.getLayoutParams();
            cVar.f33348e = null;
            if (cVar.f33269a.j() || cVar.f33269a.m()) {
                this.f33369d -= StaggeredGridLayoutManager.this.f33318T.c(viewRemove);
            }
            if (size == 1) {
                this.f33367b = Integer.MIN_VALUE;
            }
            this.f33368c = Integer.MIN_VALUE;
        }

        public final void l() {
            ArrayList<View> arrayList = this.f33366a;
            View viewRemove = arrayList.remove(0);
            c cVar = (c) viewRemove.getLayoutParams();
            cVar.f33348e = null;
            if (arrayList.size() == 0) {
                this.f33368c = Integer.MIN_VALUE;
            }
            if (cVar.f33269a.j() || cVar.f33269a.m()) {
                this.f33369d -= StaggeredGridLayoutManager.this.f33318T.c(viewRemove);
            }
            this.f33367b = Integer.MIN_VALUE;
        }

        public final void m(View view) {
            c cVar = (c) view.getLayoutParams();
            cVar.f33348e = this;
            ArrayList<View> arrayList = this.f33366a;
            arrayList.add(0, view);
            this.f33367b = Integer.MIN_VALUE;
            if (arrayList.size() == 1) {
                this.f33368c = Integer.MIN_VALUE;
            }
            if (cVar.f33269a.j() || cVar.f33269a.m()) {
                this.f33369d = StaggeredGridLayoutManager.this.f33318T.c(view) + this.f33369d;
            }
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f33316M = -1;
        this.f33323Y = false;
        d dVar = new d();
        this.f33328d0 = dVar;
        this.f33329e0 = 2;
        this.f33334j0 = new Rect();
        this.f33335k0 = new b();
        this.f33336l0 = false;
        this.f33337m0 = true;
        this.f33339o0 = new a();
        RecyclerView.n.c cVarW = RecyclerView.n.W(context, attributeSet, i10, i11);
        int i12 = cVarW.f33265a;
        if (i12 != 0 && i12 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        o(null);
        if (i12 != this.f33320V) {
            this.f33320V = i12;
            z zVar = this.f33318T;
            this.f33318T = this.f33319U;
            this.f33319U = zVar;
            F0();
        }
        int i13 = cVarW.f33266b;
        o(null);
        if (i13 != this.f33316M) {
            dVar.b();
            F0();
            this.f33316M = i13;
            this.f33325a0 = new BitSet(this.f33316M);
            this.f33317Q = new f[this.f33316M];
            for (int i14 = 0; i14 < this.f33316M; i14++) {
                this.f33317Q[i14] = new f(i14);
            }
            F0();
        }
        boolean z10 = cVarW.f33267c;
        o(null);
        e eVar = this.f33332h0;
        if (eVar != null && eVar.f33363h != z10) {
            eVar.f33363h = z10;
        }
        this.f33323Y = z10;
        F0();
        s sVar = new s();
        sVar.f33582a = true;
        sVar.f33587f = 0;
        sVar.f33588g = 0;
        this.f33322X = sVar;
        this.f33318T = z.a(this, this.f33320V);
        this.f33319U = z.a(this, 1 - this.f33320V);
    }

    public static int x1(int i10, int i11, int i12) {
        int mode;
        return (!(i11 == 0 && i12 == 0) && ((mode = View.MeasureSpec.getMode(i10)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int A(RecyclerView.z zVar) {
        return V0(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int B(RecyclerView.z zVar) {
        return W0(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int C(RecyclerView.z zVar) {
        return X0(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o F() {
        return this.f33320V == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o G(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int G0(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        return s1(i10, uVar, zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o H(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void H0(int i10) {
        e eVar = this.f33332h0;
        if (eVar != null && eVar.f33356a != i10) {
            eVar.f33359d = null;
            eVar.f33358c = 0;
            eVar.f33356a = -1;
            eVar.f33357b = -1;
        }
        this.f33326b0 = i10;
        this.f33327c0 = Integer.MIN_VALUE;
        F0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int I0(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        return s1(i10, uVar, zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void L0(Rect rect, int i10, int i11) {
        int iU;
        int iU2;
        int i12 = this.f33316M;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.f33320V == 1) {
            int iHeight = rect.height() + paddingBottom;
            RecyclerView recyclerView = this.f33252b;
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
            iU2 = RecyclerView.n.u(i11, iHeight, recyclerView.getMinimumHeight());
            iU = RecyclerView.n.u(i10, (this.f33321W * i12) + paddingRight, this.f33252b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + paddingRight;
            RecyclerView recyclerView2 = this.f33252b;
            WeakHashMap<View, Q> weakHashMap2 = p468x2.E.f82782a;
            iU = RecyclerView.n.u(i10, iWidth, recyclerView2.getMinimumWidth());
            iU2 = RecyclerView.n.u(i11, (this.f33321W * i12) + paddingBottom, this.f33252b.getMinimumHeight());
        }
        this.f33252b.setMeasuredDimension(iU, iU2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void R0(RecyclerView recyclerView, int i10) {
        t tVar = new t(recyclerView.getContext());
        tVar.f33290a = i10;
        S0(tVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean T0() {
        return this.f33332h0 == null;
    }

    public final boolean U0() {
        int iD1;
        int iE1;
        if (J() != 0 && this.f33329e0 != 0 && this.f33257g) {
            if (this.f33324Z) {
                iD1 = e1();
                iE1 = d1();
            } else {
                iD1 = d1();
                iE1 = e1();
            }
            d dVar = this.f33328d0;
            if (iD1 == 0 && i1() != null) {
                dVar.b();
                this.f33256f = true;
                F0();
                return true;
            }
            if (this.f33336l0) {
                int i10 = this.f33324Z ? -1 : 1;
                int i11 = iE1 + 1;
                d.a aVarE = dVar.e(iD1, i11, i10);
                if (aVarE == null) {
                    this.f33336l0 = false;
                    dVar.d(i11);
                    return false;
                }
                d.a aVarE2 = dVar.e(iD1, aVarE.f33352a, i10 * (-1));
                if (aVarE2 == null) {
                    dVar.d(aVarE.f33352a);
                } else {
                    dVar.d(aVarE2.f33352a + 1);
                }
                this.f33256f = true;
                F0();
                return true;
            }
        }
        return false;
    }

    public final int V0(RecyclerView.z zVar) {
        if (J() == 0) {
            return 0;
        }
        z zVar2 = this.f33318T;
        boolean z10 = !this.f33337m0;
        return E.a(zVar, zVar2, a1(z10), Z0(z10), this, this.f33337m0);
    }

    public final int W0(RecyclerView.z zVar) {
        if (J() == 0) {
            return 0;
        }
        z zVar2 = this.f33318T;
        boolean z10 = !this.f33337m0;
        return E.b(zVar, zVar2, a1(z10), Z0(z10), this, this.f33337m0, this.f33324Z);
    }

    public final int X0(RecyclerView.z zVar) {
        if (J() == 0) {
            return 0;
        }
        z zVar2 = this.f33318T;
        boolean z10 = !this.f33337m0;
        return E.c(zVar, zVar2, a1(z10), Z0(z10), this, this.f33337m0);
    }

    public final int Y0(RecyclerView.u uVar, s sVar, RecyclerView.z zVar) {
        f fVar;
        int i10;
        int iG1;
        int iC;
        int i11;
        int iK;
        int iC2;
        boolean z10;
        int i12;
        int i13;
        int i14;
        RecyclerView.u uVar2 = uVar;
        int i15 = 0;
        int i16 = 1;
        this.f33325a0.set(0, this.f33316M, true);
        s sVar2 = this.f33322X;
        int i17 = sVar2.f33590i ? sVar.f33586e == 1 ? Log.LOG_LEVEL_OFF : Integer.MIN_VALUE : sVar.f33586e == 1 ? sVar.f33588g + sVar.f33583b : sVar.f33587f - sVar.f33583b;
        u1(sVar.f33586e, i17);
        int iG = this.f33324Z ? this.f33318T.g() : this.f33318T.k();
        boolean z11 = false;
        while (true) {
            int i18 = sVar.f33584c;
            if (((i18 < 0 || i18 >= zVar.b()) ? i15 : i16) == 0 || (!sVar2.f33590i && this.f33325a0.isEmpty())) {
                break;
            }
            View viewE = uVar2.e(sVar.f33584c);
            sVar.f33584c += sVar.f33585d;
            c cVar = (c) viewE.getLayoutParams();
            int iD = cVar.f33269a.d();
            d dVar = this.f33328d0;
            int[] iArr = dVar.f33350a;
            int i19 = (iArr == null || iD >= iArr.length) ? -1 : iArr[iD];
            int i20 = i19 == -1 ? i16 : i15;
            if (i20 != 0) {
                if (cVar.f33349f) {
                    fVar = this.f33317Q[i15];
                } else {
                    if (m1(sVar.f33586e)) {
                        i14 = this.f33316M - i16;
                        i13 = -1;
                        i12 = -1;
                    } else {
                        i12 = i16;
                        i13 = this.f33316M;
                        i14 = i15;
                    }
                    f fVar2 = null;
                    if (sVar.f33586e == i16) {
                        int iK2 = this.f33318T.k();
                        int i21 = Log.LOG_LEVEL_OFF;
                        while (i14 != i13) {
                            f fVar3 = this.f33317Q[i14];
                            int i22 = i14;
                            int iH = fVar3.h(iK2);
                            if (iH < i21) {
                                fVar2 = fVar3;
                                i21 = iH;
                            }
                            i14 = i22 + i12;
                        }
                    } else {
                        int iG2 = this.f33318T.g();
                        int i23 = Integer.MIN_VALUE;
                        while (i14 != i13) {
                            f fVar4 = this.f33317Q[i14];
                            int i24 = i14;
                            int iJ = fVar4.j(iG2);
                            if (iJ > i23) {
                                i23 = iJ;
                                fVar2 = fVar4;
                            }
                            i14 = i24 + i12;
                        }
                    }
                    fVar = fVar2;
                }
                dVar.c(iD);
                dVar.f33350a[iD] = fVar.f33370e;
            } else {
                fVar = this.f33317Q[i19];
            }
            cVar.f33348e = fVar;
            if (sVar.f33586e == 1) {
                m(viewE);
            } else {
                n(viewE, 0, false);
            }
            if (cVar.f33349f) {
                if (this.f33320V == 1) {
                    k1(viewE, this.f33333i0, RecyclerView.n.K(true, this.f33250L, this.f33262y, getPaddingBottom() + getPaddingTop(), ((ViewGroup.MarginLayoutParams) cVar).height));
                } else {
                    k1(viewE, RecyclerView.n.K(true, this.f33249H, this.f33261x, getPaddingRight() + getPaddingLeft(), ((ViewGroup.MarginLayoutParams) cVar).width), this.f33333i0);
                }
                i10 = 1;
            } else {
                i20 = i20;
                if (this.f33320V == 1) {
                    i10 = 1;
                    k1(viewE, RecyclerView.n.K(false, this.f33321W, this.f33261x, 0, ((ViewGroup.MarginLayoutParams) cVar).width), RecyclerView.n.K(true, this.f33250L, this.f33262y, getPaddingBottom() + getPaddingTop(), ((ViewGroup.MarginLayoutParams) cVar).height));
                } else {
                    i10 = 1;
                    k1(viewE, RecyclerView.n.K(true, this.f33249H, this.f33261x, getPaddingRight() + getPaddingLeft(), ((ViewGroup.MarginLayoutParams) cVar).width), RecyclerView.n.K(false, this.f33321W, this.f33262y, 0, ((ViewGroup.MarginLayoutParams) cVar).height));
                }
            }
            if (sVar.f33586e == i10) {
                iC = cVar.f33349f ? f1(iG) : fVar.h(iG);
                iG1 = this.f33318T.c(viewE) + iC;
                if (i20 != 0 && cVar.f33349f) {
                    d.a aVar = new d.a();
                    aVar.f33354c = new int[this.f33316M];
                    for (int i25 = 0; i25 < this.f33316M; i25++) {
                        aVar.f33354c[i25] = iC - this.f33317Q[i25].h(iC);
                    }
                    aVar.f33353b = -1;
                    aVar.f33352a = iD;
                    dVar.a(aVar);
                }
            } else {
                iG1 = cVar.f33349f ? g1(iG) : fVar.j(iG);
                iC = iG1 - this.f33318T.c(viewE);
                if (i20 != 0 && cVar.f33349f) {
                    d.a aVar2 = new d.a();
                    aVar2.f33354c = new int[this.f33316M];
                    for (int i26 = 0; i26 < this.f33316M; i26++) {
                        aVar2.f33354c[i26] = this.f33317Q[i26].j(iG1) - iG1;
                    }
                    aVar2.f33353b = 1;
                    aVar2.f33352a = iD;
                    dVar.a(aVar2);
                }
            }
            if (!cVar.f33349f || sVar.f33585d != -1) {
                i11 = 1;
            } else if (i20 != 0) {
                i11 = 1;
                this.f33336l0 = true;
            } else {
                if (sVar.f33586e != 1) {
                    int iJ2 = this.f33317Q[0].j(Integer.MIN_VALUE);
                    int i27 = 1;
                    while (true) {
                        if (i27 >= this.f33316M) {
                            z10 = true;
                            break;
                        }
                        if (this.f33317Q[i27].j(Integer.MIN_VALUE) != iJ2) {
                            z10 = false;
                            break;
                        }
                        i27++;
                    }
                } else {
                    int iH2 = this.f33317Q[0].h(Integer.MIN_VALUE);
                    int i28 = 1;
                    while (true) {
                        if (i28 >= this.f33316M) {
                            z10 = true;
                            break;
                        }
                        if (this.f33317Q[i28].h(Integer.MIN_VALUE) != iH2) {
                            z10 = false;
                            break;
                        }
                        i28++;
                    }
                }
                i11 = 1;
                if (!z10) {
                    d.a aVarF = dVar.f(iD);
                    if (aVarF != null) {
                        aVarF.f33355d = true;
                    }
                    this.f33336l0 = true;
                }
            }
            if (sVar.f33586e == i11) {
                if (cVar.f33349f) {
                    for (int i29 = this.f33316M - i11; i29 >= 0; i29--) {
                        this.f33317Q[i29].a(viewE);
                    }
                } else {
                    cVar.f33348e.a(viewE);
                }
            } else if (cVar.f33349f) {
                for (int i30 = this.f33316M - 1; i30 >= 0; i30--) {
                    this.f33317Q[i30].m(viewE);
                }
            } else {
                cVar.f33348e.m(viewE);
            }
            if (j1() && this.f33320V == 1) {
                iC2 = cVar.f33349f ? this.f33319U.g() : this.f33319U.g() - (((this.f33316M - 1) - fVar.f33370e) * this.f33321W);
                iK = iC2 - this.f33319U.c(viewE);
            } else {
                iK = cVar.f33349f ? this.f33319U.k() : this.f33319U.k() + (fVar.f33370e * this.f33321W);
                iC2 = this.f33319U.c(viewE) + iK;
            }
            if (this.f33320V == 1) {
                RecyclerView.n.b0(viewE, iK, iC, iC2, iG1);
            } else {
                RecyclerView.n.b0(viewE, iC, iK, iG1, iC2);
            }
            if (cVar.f33349f) {
                u1(sVar2.f33586e, i17);
            } else {
                w1(fVar, sVar2.f33586e, i17);
            }
            uVar2 = uVar;
            o1(uVar2, sVar2);
            if (sVar2.f33589h && viewE.hasFocusable()) {
                if (cVar.f33349f) {
                    this.f33325a0.clear();
                } else {
                    this.f33325a0.set(fVar.f33370e, false);
                }
            }
            i16 = 1;
            z11 = true;
            i15 = 0;
        }
        if (!z11) {
            o1(uVar2, sVar2);
        }
        int iK3 = sVar2.f33586e == -1 ? this.f33318T.k() - g1(this.f33318T.k()) : f1(this.f33318T.g()) - this.f33318T.g();
        if (iK3 > 0) {
            return Math.min(sVar.f33583b, iK3);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean Z() {
        return this.f33329e0 != 0;
    }

    public final View Z0(boolean z10) {
        int iK = this.f33318T.k();
        int iG = this.f33318T.g();
        View view = null;
        for (int iJ = J() - 1; iJ >= 0; iJ--) {
            View viewI = I(iJ);
            int iE = this.f33318T.e(viewI);
            int iB = this.f33318T.b(viewI);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z10) {
                    return viewI;
                }
                if (view == null) {
                    view = viewI;
                }
            }
        }
        return view;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    @Override // androidx.recyclerview.widget.RecyclerView.y.b
    public final PointF a(int i10) {
        int i11 = -1;
        if (J() != 0) {
            if ((i10 < d1()) == this.f33324Z) {
                i11 = 1;
            }
        } else if (this.f33324Z) {
            i11 = 1;
        }
        PointF pointF = new PointF();
        if (i11 == 0) {
            return null;
        }
        if (this.f33320V == 0) {
            pointF.x = i11;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = i11;
        return pointF;
    }

    public final View a1(boolean z10) {
        int iK = this.f33318T.k();
        int iG = this.f33318T.g();
        int iJ = J();
        View view = null;
        for (int i10 = 0; i10 < iJ; i10++) {
            View viewI = I(i10);
            int iE = this.f33318T.e(viewI);
            if (this.f33318T.b(viewI) > iK && iE < iG) {
                if (iE >= iK || !z10) {
                    return viewI;
                }
                if (view == null) {
                    view = viewI;
                }
            }
        }
        return view;
    }

    public final void b1(RecyclerView.u uVar, RecyclerView.z zVar, boolean z10) {
        int iG;
        int iF1 = f1(Integer.MIN_VALUE);
        if (iF1 != Integer.MIN_VALUE && (iG = this.f33318T.g() - iF1) > 0) {
            int i10 = iG - (-s1(-iG, uVar, zVar));
            if (!z10 || i10 <= 0) {
                return;
            }
            this.f33318T.p(i10);
        }
    }

    public final void c1(RecyclerView.u uVar, RecyclerView.z zVar, boolean z10) {
        int iK;
        int iG1 = g1(Log.LOG_LEVEL_OFF);
        if (iG1 != Integer.MAX_VALUE && (iK = iG1 - this.f33318T.k()) > 0) {
            int iS1 = iK - s1(iK, uVar, zVar);
            if (!z10 || iS1 <= 0) {
                return;
            }
            this.f33318T.p(-iS1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void d0(int i10) {
        super.d0(i10);
        for (int i11 = 0; i11 < this.f33316M; i11++) {
            f fVar = this.f33317Q[i11];
            int i12 = fVar.f33367b;
            if (i12 != Integer.MIN_VALUE) {
                fVar.f33367b = i12 + i10;
            }
            int i13 = fVar.f33368c;
            if (i13 != Integer.MIN_VALUE) {
                fVar.f33368c = i13 + i10;
            }
        }
    }

    public final int d1() {
        if (J() == 0) {
            return 0;
        }
        return RecyclerView.n.V(I(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void e0(int i10) {
        super.e0(i10);
        for (int i11 = 0; i11 < this.f33316M; i11++) {
            f fVar = this.f33317Q[i11];
            int i12 = fVar.f33367b;
            if (i12 != Integer.MIN_VALUE) {
                fVar.f33367b = i12 + i10;
            }
            int i13 = fVar.f33368c;
            if (i13 != Integer.MIN_VALUE) {
                fVar.f33368c = i13 + i10;
            }
        }
    }

    public final int e1() {
        int iJ = J();
        if (iJ == 0) {
            return 0;
        }
        return RecyclerView.n.V(I(iJ - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void f0(RecyclerView.f fVar) {
        this.f33328d0.b();
        for (int i10 = 0; i10 < this.f33316M; i10++) {
            this.f33317Q[i10].d();
        }
    }

    public final int f1(int i10) {
        int iH = this.f33317Q[0].h(i10);
        for (int i11 = 1; i11 < this.f33316M; i11++) {
            int iH2 = this.f33317Q[i11].h(i10);
            if (iH2 > iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    public final int g1(int i10) {
        int iJ = this.f33317Q[0].j(i10);
        for (int i11 = 1; i11 < this.f33316M; i11++) {
            int iJ2 = this.f33317Q[i11].j(i10);
            if (iJ2 < iJ) {
                iJ = iJ2;
            }
        }
        return iJ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void h0(RecyclerView recyclerView, RecyclerView.u uVar) {
        RecyclerView recyclerView2 = this.f33252b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.f33339o0);
        }
        for (int i10 = 0; i10 < this.f33316M; i10++) {
            this.f33317Q[i10].d();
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
    public final void h1(int i10, int i11, int i12) {
        int i13;
        int i14;
        d dVar;
        int iE1;
        int iE2 = this.f33324Z ? e1() : d1();
        if (i12 == 8) {
            if (i10 < i11) {
                i13 = i11 + 1;
            } else {
                i13 = i10 + 1;
                i14 = i11;
            }
            dVar = this.f33328d0;
            dVar.g(i14);
            if (i12 != 1) {
                dVar.h(i10, i11);
            } else if (i12 != 2) {
                dVar.i(i10, i11);
            } else if (i12 == 8) {
                dVar.i(i10, 1);
                dVar.h(i11, 1);
            }
            if (i13 <= iE2) {
                return;
            }
            if (this.f33324Z) {
                iE1 = d1();
            } else {
                iE1 = e1();
            }
            if (i14 <= iE1) {
                F0();
            }
        }
        i13 = i10 + i11;
        i14 = i10;
        dVar = this.f33328d0;
        dVar.g(i14);
        if (i12 != 1) {
            dVar.h(i10, i11);
        } else if (i12 != 2) {
            dVar.i(i10, i11);
        } else if (i12 == 8) {
            dVar.i(i10, 1);
            dVar.h(i11, 1);
        }
        if (i13 <= iE2) {
            return;
        }
        if (this.f33324Z) {
            iE1 = d1();
        } else {
            iE1 = e1();
        }
        if (i14 <= iE1) {
            F0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0046  */
    /* JADX WARN: Code duplicated, block: B:37:0x0051  */
    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final View i0(View view, int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        View viewF;
        int i11;
        View viewI;
        if (J() != 0) {
            RecyclerView recyclerView = this.f33252b;
            if (recyclerView == null || (viewF = recyclerView.F(view)) == null || this.f33251a.f33406c.contains(viewF)) {
                viewF = null;
            }
            if (viewF != null) {
                r1();
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 17) {
                            if (i10 != 33) {
                                if (i10 == 66 ? this.f33320V == 0 : !(i10 != 130 || this.f33320V != 1)) {
                                    i11 = 1;
                                }
                            } else if (this.f33320V == 1) {
                                i11 = -1;
                            }
                            i11 = Integer.MIN_VALUE;
                        } else if (this.f33320V == 0) {
                            i11 = -1;
                        } else {
                            i11 = Integer.MIN_VALUE;
                        }
                    } else if (this.f33320V != 1 && j1()) {
                        i11 = -1;
                    } else {
                        i11 = 1;
                    }
                } else if (this.f33320V != 1 && j1()) {
                    i11 = 1;
                } else {
                    i11 = -1;
                }
                if (i11 != Integer.MIN_VALUE) {
                    c cVar = (c) viewF.getLayoutParams();
                    boolean z10 = cVar.f33349f;
                    f fVar = cVar.f33348e;
                    int iE1 = i11 == 1 ? e1() : d1();
                    v1(iE1, zVar);
                    t1(i11);
                    s sVar = this.f33322X;
                    sVar.f33584c = sVar.f33585d + iE1;
                    sVar.f33583b = (int) (this.f33318T.l() * 0.33333334f);
                    sVar.f33589h = true;
                    sVar.f33582a = false;
                    Y0(uVar, sVar, zVar);
                    this.f33330f0 = this.f33324Z;
                    if (!z10 && (viewI = fVar.i(iE1, i11)) != null && viewI != viewF) {
                        return viewI;
                    }
                    if (m1(i11)) {
                        for (int i12 = this.f33316M - 1; i12 >= 0; i12--) {
                            View viewI2 = this.f33317Q[i12].i(iE1, i11);
                            if (viewI2 != null && viewI2 != viewF) {
                                return viewI2;
                            }
                        }
                    } else {
                        for (int i13 = 0; i13 < this.f33316M; i13++) {
                            View viewI3 = this.f33317Q[i13].i(iE1, i11);
                            if (viewI3 != null && viewI3 != viewF) {
                                return viewI3;
                            }
                        }
                    }
                    boolean z11 = (this.f33323Y ^ true) == (i11 == -1);
                    if (!z10) {
                        View viewE = E(z11 ? fVar.e() : fVar.f());
                        if (viewE != null && viewE != viewF) {
                            return viewE;
                        }
                    }
                    if (m1(i11)) {
                        for (int i14 = this.f33316M - 1; i14 >= 0; i14--) {
                            if (i14 != fVar.f33370e) {
                                View viewE2 = E(z11 ? this.f33317Q[i14].e() : this.f33317Q[i14].f());
                                if (viewE2 != null && viewE2 != viewF) {
                                    return viewE2;
                                }
                            }
                        }
                    } else {
                        for (int i15 = 0; i15 < this.f33316M; i15++) {
                            View viewE3 = E(z11 ? this.f33317Q[i15].e() : this.f33317Q[i15].f());
                            if (viewE3 != null && viewE3 != viewF) {
                                return viewE3;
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
    public final View i1() {
        int i10;
        View viewI;
        int iE;
        int iE2;
        boolean z10;
        boolean z11;
        boolean z12;
        int iB;
        int iB2;
        boolean z13;
        boolean z14;
        int iJ = J();
        int i11 = iJ - 1;
        BitSet bitSet = new BitSet(this.f33316M);
        bitSet.set(0, this.f33316M, true);
        byte b10 = (this.f33320V == 1 && j1()) ? (byte) 1 : (byte) -1;
        if (this.f33324Z) {
            iJ = -1;
        } else {
            i11 = 0;
        }
        int i12 = i11 < iJ ? 1 : -1;
        while (i11 != iJ) {
            View viewI2 = I(i11);
            c cVar = (c) viewI2.getLayoutParams();
            if (bitSet.get(cVar.f33348e.f33370e)) {
                f fVar = cVar.f33348e;
                if (this.f33324Z) {
                    int i13 = fVar.f33368c;
                    if (i13 == Integer.MIN_VALUE) {
                        fVar.b();
                        i13 = fVar.f33368c;
                    }
                    if (i13 < this.f33318T.g()) {
                        z13 = ((c) ((View) C1330c.b(1, fVar.f33366a)).getLayoutParams()).f33349f;
                        z14 = !z13;
                    } else {
                        z14 = false;
                    }
                } else {
                    int i14 = fVar.f33367b;
                    if (i14 == Integer.MIN_VALUE) {
                        fVar.c();
                        i14 = fVar.f33367b;
                    }
                    if (i14 > this.f33318T.k()) {
                        z13 = ((c) fVar.f33366a.get(0).getLayoutParams()).f33349f;
                        z14 = !z13;
                    } else {
                        z14 = false;
                    }
                }
                if (!z14) {
                    bitSet.clear(cVar.f33348e.f33370e);
                    if (!cVar.f33349f && (i10 = i11 + i12) != iJ) {
                        viewI = I(i10);
                        if (this.f33324Z) {
                            iB = this.f33318T.b(viewI2);
                            iB2 = this.f33318T.b(viewI);
                            if (iB >= iB2) {
                                if (iB == iB2) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z10) {
                                    if (cVar.f33348e.f33370e - ((c) viewI.getLayoutParams()).f33348e.f33370e < 0) {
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
                            iE = this.f33318T.e(viewI2);
                            iE2 = this.f33318T.e(viewI);
                            if (iE <= iE2) {
                                if (iE == iE2) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z10) {
                                    if (cVar.f33348e.f33370e - ((c) viewI.getLayoutParams()).f33348e.f33370e < 0) {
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
                if (!cVar.f33349f) {
                    viewI = I(i10);
                    if (this.f33324Z) {
                        iB = this.f33318T.b(viewI2);
                        iB2 = this.f33318T.b(viewI);
                        if (iB >= iB2) {
                            if (iB == iB2) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                if (cVar.f33348e.f33370e - ((c) viewI.getLayoutParams()).f33348e.f33370e < 0) {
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
                        iE = this.f33318T.e(viewI2);
                        iE2 = this.f33318T.e(viewI);
                        if (iE <= iE2) {
                            if (iE == iE2) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                if (cVar.f33348e.f33370e - ((c) viewI.getLayoutParams()).f33348e.f33370e < 0) {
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
            return viewI2;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void j0(AccessibilityEvent accessibilityEvent) {
        super.j0(accessibilityEvent);
        if (J() > 0) {
            View viewA1 = a1(false);
            View viewZ0 = Z0(false);
            if (viewA1 == null || viewZ0 == null) {
                return;
            }
            int iV = RecyclerView.n.V(viewA1);
            int iV2 = RecyclerView.n.V(viewZ0);
            if (iV < iV2) {
                accessibilityEvent.setFromIndex(iV);
                accessibilityEvent.setToIndex(iV2);
            } else {
                accessibilityEvent.setFromIndex(iV2);
                accessibilityEvent.setToIndex(iV);
            }
        }
    }

    public final boolean j1() {
        return U() == 1;
    }

    public final void k1(View view, int i10, int i11) {
        Rect rect = this.f33334j0;
        q(rect, view);
        c cVar = (c) view.getLayoutParams();
        int iX1 = x1(i10, ((ViewGroup.MarginLayoutParams) cVar).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int iX2 = x1(i11, ((ViewGroup.MarginLayoutParams) cVar).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect.bottom);
        if (O0(view, iX1, iX2, cVar)) {
            view.measure(iX1, iX2);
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
    public final void l1(RecyclerView.u uVar, RecyclerView.z zVar, boolean z10) {
        boolean z11;
        e eVar;
        int iJ;
        int i10;
        int iV;
        int iV2;
        int iJ2;
        int i11;
        boolean z12;
        e eVar2 = this.f33332h0;
        b bVar = this.f33335k0;
        if (!(eVar2 == null && this.f33326b0 == -1) && zVar.b() == 0) {
            A0(uVar);
            bVar.a();
            return;
        }
        boolean z13 = (bVar.f33345e && this.f33326b0 == -1 && this.f33332h0 == null) ? false : true;
        d dVar = this.f33328d0;
        StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
        if (z13) {
            bVar.a();
            e eVar3 = this.f33332h0;
            if (eVar3 != null) {
                int i12 = eVar3.f33358c;
                if (i12 > 0) {
                    if (i12 == this.f33316M) {
                        for (int i13 = 0; i13 < this.f33316M; i13++) {
                            this.f33317Q[i13].d();
                            e eVar4 = this.f33332h0;
                            int iG = eVar4.f33359d[i13];
                            if (iG != Integer.MIN_VALUE) {
                                iG += eVar4.f33364j ? this.f33318T.g() : this.f33318T.k();
                            }
                            f fVar = this.f33317Q[i13];
                            fVar.f33367b = iG;
                            fVar.f33368c = iG;
                        }
                    } else {
                        eVar3.f33359d = null;
                        eVar3.f33358c = 0;
                        eVar3.f33360e = 0;
                        eVar3.f33361f = null;
                        eVar3.f33362g = null;
                        eVar3.f33356a = eVar3.f33357b;
                    }
                }
                e eVar5 = this.f33332h0;
                this.f33331g0 = eVar5.f33365k;
                boolean z14 = eVar5.f33363h;
                o(null);
                e eVar6 = this.f33332h0;
                if (eVar6 != null && eVar6.f33363h != z14) {
                    eVar6.f33363h = z14;
                }
                this.f33323Y = z14;
                F0();
                r1();
                e eVar7 = this.f33332h0;
                int i14 = eVar7.f33356a;
                if (i14 != -1) {
                    this.f33326b0 = i14;
                    bVar.f33343c = eVar7.f33364j;
                } else {
                    bVar.f33343c = this.f33324Z;
                }
                if (eVar7.f33360e > 1) {
                    dVar.f33350a = eVar7.f33361f;
                    dVar.f33351b = eVar7.f33362g;
                }
            } else {
                r1();
                bVar.f33343c = this.f33324Z;
            }
            if (zVar.f33309g || (i11 = this.f33326b0) == -1) {
                if (this.f33330f0) {
                    int iB = zVar.b();
                    iJ2 = J() - 1;
                    while (true) {
                        if (iJ2 < 0) {
                            iV2 = 0;
                            break;
                        }
                        iV2 = RecyclerView.n.V(I(iJ2));
                        if (iV2 < 0 && iV2 < iB) {
                            break;
                        } else {
                            iJ2--;
                        }
                    }
                } else {
                    int iB2 = zVar.b();
                    iJ = J();
                    i10 = 0;
                    while (true) {
                        if (i10 >= iJ) {
                            iV2 = 0;
                            break;
                        }
                        iV = RecyclerView.n.V(I(i10));
                        if (iV < 0 && iV < iB2) {
                            iV2 = iV;
                            break;
                        }
                        i10++;
                    }
                }
                bVar.f33341a = iV2;
                bVar.f33342b = Integer.MIN_VALUE;
            } else if (i11 < 0 || i11 >= zVar.b()) {
                this.f33326b0 = -1;
                this.f33327c0 = Integer.MIN_VALUE;
                if (this.f33330f0) {
                    int iB3 = zVar.b();
                    iJ2 = J() - 1;
                    while (true) {
                        if (iJ2 < 0) {
                            iV2 = 0;
                            break;
                        } else {
                            iV2 = RecyclerView.n.V(I(iJ2));
                            if (iV2 < 0) {
                            }
                            iJ2--;
                        }
                    }
                } else {
                    int iB4 = zVar.b();
                    iJ = J();
                    i10 = 0;
                    while (true) {
                        if (i10 >= iJ) {
                            iV2 = 0;
                            break;
                        } else {
                            iV = RecyclerView.n.V(I(i10));
                            if (iV < 0) {
                            }
                            i10++;
                        }
                    }
                }
                bVar.f33341a = iV2;
                bVar.f33342b = Integer.MIN_VALUE;
            } else {
                e eVar8 = this.f33332h0;
                if (eVar8 == null || eVar8.f33356a == -1 || eVar8.f33358c < 1) {
                    View viewE = E(this.f33326b0);
                    if (viewE != null) {
                        bVar.f33341a = this.f33324Z ? e1() : d1();
                        if (this.f33327c0 != Integer.MIN_VALUE) {
                            if (bVar.f33343c) {
                                bVar.f33342b = (this.f33318T.g() - this.f33327c0) - this.f33318T.b(viewE);
                            } else {
                                bVar.f33342b = (this.f33318T.k() + this.f33327c0) - this.f33318T.e(viewE);
                            }
                        } else if (this.f33318T.c(viewE) > this.f33318T.l()) {
                            bVar.f33342b = bVar.f33343c ? this.f33318T.g() : this.f33318T.k();
                        } else {
                            int iE = this.f33318T.e(viewE) - this.f33318T.k();
                            if (iE < 0) {
                                bVar.f33342b = -iE;
                            } else {
                                int iG2 = this.f33318T.g() - this.f33318T.b(viewE);
                                if (iG2 < 0) {
                                    bVar.f33342b = iG2;
                                } else {
                                    bVar.f33342b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i15 = this.f33326b0;
                        bVar.f33341a = i15;
                        int i16 = this.f33327c0;
                        if (i16 == Integer.MIN_VALUE) {
                            if (J() != 0) {
                                if ((i15 < d1()) != this.f33324Z) {
                                    z12 = false;
                                } else {
                                    z12 = true;
                                }
                            } else if (this.f33324Z) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            bVar.f33343c = z12;
                            bVar.f33342b = z12 ? staggeredGridLayoutManager.f33318T.g() : staggeredGridLayoutManager.f33318T.k();
                        } else if (bVar.f33343c) {
                            bVar.f33342b = staggeredGridLayoutManager.f33318T.g() - i16;
                        } else {
                            bVar.f33342b = staggeredGridLayoutManager.f33318T.k() + i16;
                        }
                        bVar.f33344d = true;
                    }
                } else {
                    bVar.f33342b = Integer.MIN_VALUE;
                    bVar.f33341a = this.f33326b0;
                }
            }
            bVar.f33345e = true;
        }
        if (this.f33332h0 == null && this.f33326b0 == -1 && (bVar.f33343c != this.f33330f0 || j1() != this.f33331g0)) {
            dVar.b();
            bVar.f33344d = true;
        }
        if (J() > 0 && ((eVar = this.f33332h0) == null || eVar.f33358c < 1)) {
            if (bVar.f33344d) {
                for (int i17 = 0; i17 < this.f33316M; i17++) {
                    this.f33317Q[i17].d();
                    int i18 = bVar.f33342b;
                    if (i18 != Integer.MIN_VALUE) {
                        f fVar2 = this.f33317Q[i17];
                        fVar2.f33367b = i18;
                        fVar2.f33368c = i18;
                    }
                }
            } else if (z13 || bVar.f33346f == null) {
                for (int i19 = 0; i19 < this.f33316M; i19++) {
                    f fVar3 = this.f33317Q[i19];
                    boolean z15 = this.f33324Z;
                    int i20 = bVar.f33342b;
                    int iH = z15 ? fVar3.h(Integer.MIN_VALUE) : fVar3.j(Integer.MIN_VALUE);
                    fVar3.d();
                    if (iH != Integer.MIN_VALUE) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                        if ((!z15 || iH >= staggeredGridLayoutManager2.f33318T.g()) && (z15 || iH <= staggeredGridLayoutManager2.f33318T.k())) {
                            if (i20 != Integer.MIN_VALUE) {
                                iH += i20;
                            }
                            fVar3.f33368c = iH;
                            fVar3.f33367b = iH;
                        }
                    }
                }
                f[] fVarArr = this.f33317Q;
                int length = fVarArr.length;
                int[] iArr = bVar.f33346f;
                if (iArr == null || iArr.length < length) {
                    bVar.f33346f = new int[staggeredGridLayoutManager.f33317Q.length];
                }
                for (int i21 = 0; i21 < length; i21++) {
                    bVar.f33346f[i21] = fVarArr[i21].j(Integer.MIN_VALUE);
                }
            } else {
                for (int i22 = 0; i22 < this.f33316M; i22++) {
                    f fVar4 = this.f33317Q[i22];
                    fVar4.d();
                    int i23 = bVar.f33346f[i22];
                    fVar4.f33367b = i23;
                    fVar4.f33368c = i23;
                }
            }
        }
        D(uVar);
        s sVar = this.f33322X;
        sVar.f33582a = false;
        this.f33336l0 = false;
        int iL = this.f33319U.l();
        this.f33321W = iL / this.f33316M;
        this.f33333i0 = View.MeasureSpec.makeMeasureSpec(iL, this.f33319U.i());
        v1(bVar.f33341a, zVar);
        if (bVar.f33343c) {
            t1(-1);
            Y0(uVar, sVar, zVar);
            t1(1);
            sVar.f33584c = bVar.f33341a + sVar.f33585d;
            Y0(uVar, sVar, zVar);
        } else {
            t1(1);
            Y0(uVar, sVar, zVar);
            t1(-1);
            sVar.f33584c = bVar.f33341a + sVar.f33585d;
            Y0(uVar, sVar, zVar);
        }
        if (this.f33319U.i() != 1073741824) {
            int iJ3 = J();
            float fMax = 0.0f;
            for (int i24 = 0; i24 < iJ3; i24++) {
                View viewI = I(i24);
                float fC = this.f33319U.c(viewI);
                if (fC >= fMax) {
                    if (((c) viewI.getLayoutParams()).f33349f) {
                        fC = (fC * 1.0f) / this.f33316M;
                    }
                    fMax = Math.max(fMax, fC);
                }
            }
            int i25 = this.f33321W;
            int iRound = Math.round(fMax * this.f33316M);
            if (this.f33319U.i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, this.f33319U.l());
            }
            this.f33321W = iRound / this.f33316M;
            this.f33333i0 = View.MeasureSpec.makeMeasureSpec(iRound, this.f33319U.i());
            if (this.f33321W != i25) {
                for (int i26 = 0; i26 < iJ3; i26++) {
                    View viewI2 = I(i26);
                    c cVar = (c) viewI2.getLayoutParams();
                    if (!cVar.f33349f) {
                        if (j1() && this.f33320V == 1) {
                            int i27 = -((this.f33316M - 1) - cVar.f33348e.f33370e);
                            viewI2.offsetLeftAndRight((this.f33321W * i27) - (i27 * i25));
                        } else {
                            int i28 = cVar.f33348e.f33370e;
                            int i29 = this.f33321W * i28;
                            int i30 = i28 * i25;
                            if (this.f33320V == 1) {
                                viewI2.offsetLeftAndRight(i29 - i30);
                            } else {
                                viewI2.offsetTopAndBottom(i29 - i30);
                            }
                        }
                    }
                }
            }
        }
        if (J() > 0) {
            if (this.f33324Z) {
                b1(uVar, zVar, true);
                c1(uVar, zVar, false);
            } else {
                c1(uVar, zVar, true);
                b1(uVar, zVar, false);
            }
        }
        if (z10 && !zVar.f33309g && this.f33329e0 != 0 && J() > 0 && (this.f33336l0 || i1() != null)) {
            RecyclerView recyclerView = this.f33252b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.f33339o0);
            }
            z11 = U0();
        }
        if (zVar.f33309g) {
            bVar.a();
        }
        this.f33330f0 = bVar.f33343c;
        this.f33331g0 = j1();
        if (z11) {
            bVar.a();
            l1(uVar, zVar, false);
        }
    }

    public final boolean m1(int i10) {
        if (this.f33320V == 0) {
            return (i10 == -1) != this.f33324Z;
        }
        return ((i10 == -1) == this.f33324Z) == j1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void n0(int i10, int i11) {
        h1(i10, i11, 1);
    }

    public final void n1(int i10, RecyclerView.z zVar) {
        int iD1;
        int i11;
        if (i10 > 0) {
            iD1 = e1();
            i11 = 1;
        } else {
            iD1 = d1();
            i11 = -1;
        }
        s sVar = this.f33322X;
        sVar.f33582a = true;
        v1(iD1, zVar);
        t1(i11);
        sVar.f33584c = iD1 + sVar.f33585d;
        sVar.f33583b = Math.abs(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void o(String str) {
        if (this.f33332h0 == null) {
            super.o(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void o0() {
        this.f33328d0.b();
        F0();
    }

    public final void o1(RecyclerView.u uVar, s sVar) {
        int iMin;
        if (!sVar.f33582a || sVar.f33590i) {
            return;
        }
        if (sVar.f33583b == 0) {
            if (sVar.f33586e == -1) {
                p1(sVar.f33588g, uVar);
                return;
            } else {
                q1(sVar.f33587f, uVar);
                return;
            }
        }
        int i10 = 1;
        if (sVar.f33586e == -1) {
            int i11 = sVar.f33587f;
            int iJ = this.f33317Q[0].j(i11);
            while (i10 < this.f33316M) {
                int iJ2 = this.f33317Q[i10].j(i11);
                if (iJ2 > iJ) {
                    iJ = iJ2;
                }
                i10++;
            }
            int i12 = i11 - iJ;
            p1(i12 < 0 ? sVar.f33588g : sVar.f33588g - Math.min(i12, sVar.f33583b), uVar);
            return;
        }
        int i13 = sVar.f33588g;
        int iH = this.f33317Q[0].h(i13);
        while (i10 < this.f33316M) {
            int iH2 = this.f33317Q[i10].h(i13);
            if (iH2 < iH) {
                iH = iH2;
            }
            i10++;
        }
        int i14 = iH - sVar.f33588g;
        if (i14 < 0) {
            iMin = sVar.f33587f;
        } else {
            iMin = Math.min(i14, sVar.f33583b) + sVar.f33587f;
        }
        q1(iMin, uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void p0(int i10, int i11) {
        h1(i10, i11, 8);
    }

    public final void p1(int i10, RecyclerView.u uVar) {
        for (int iJ = J() - 1; iJ >= 0; iJ--) {
            View viewI = I(iJ);
            if (this.f33318T.e(viewI) < i10 || this.f33318T.o(viewI) < i10) {
                return;
            }
            c cVar = (c) viewI.getLayoutParams();
            if (cVar.f33349f) {
                for (int i11 = 0; i11 < this.f33316M; i11++) {
                    if (this.f33317Q[i11].f33366a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f33316M; i12++) {
                    this.f33317Q[i12].k();
                }
            } else if (cVar.f33348e.f33366a.size() == 1) {
                return;
            } else {
                cVar.f33348e.k();
            }
            D0(viewI);
            uVar.j(viewI);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void q0(int i10, int i11) {
        h1(i10, i11, 2);
    }

    public final void q1(int i10, RecyclerView.u uVar) {
        while (J() > 0) {
            View viewI = I(0);
            if (this.f33318T.b(viewI) > i10 || this.f33318T.n(viewI) > i10) {
                return;
            }
            c cVar = (c) viewI.getLayoutParams();
            if (cVar.f33349f) {
                for (int i11 = 0; i11 < this.f33316M; i11++) {
                    if (this.f33317Q[i11].f33366a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f33316M; i12++) {
                    this.f33317Q[i12].l();
                }
            } else if (cVar.f33348e.f33366a.size() == 1) {
                return;
            } else {
                cVar.f33348e.l();
            }
            D0(viewI);
            uVar.j(viewI);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean r() {
        return this.f33320V == 0;
    }

    public final void r1() {
        if (this.f33320V == 1 || !j1()) {
            this.f33324Z = this.f33323Y;
        } else {
            this.f33324Z = !this.f33323Y;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean s() {
        return this.f33320V == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void s0(RecyclerView recyclerView, int i10, int i11) {
        h1(i10, i11, 4);
    }

    public final int s1(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        if (J() == 0 || i10 == 0) {
            return 0;
        }
        n1(i10, zVar);
        s sVar = this.f33322X;
        int iY0 = Y0(uVar, sVar, zVar);
        if (sVar.f33583b >= iY0) {
            i10 = i10 < 0 ? -iY0 : iY0;
        }
        this.f33318T.p(-i10);
        this.f33330f0 = this.f33324Z;
        sVar.f33583b = 0;
        o1(uVar, sVar);
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean t(RecyclerView.o oVar) {
        return oVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void t0(RecyclerView.u uVar, RecyclerView.z zVar) {
        l1(uVar, zVar, true);
    }

    public final void t1(int i10) {
        s sVar = this.f33322X;
        sVar.f33586e = i10;
        sVar.f33585d = this.f33324Z != (i10 == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void u0(RecyclerView.z zVar) {
        this.f33326b0 = -1;
        this.f33327c0 = Integer.MIN_VALUE;
        this.f33332h0 = null;
        this.f33335k0.a();
    }

    public final void u1(int i10, int i11) {
        for (int i12 = 0; i12 < this.f33316M; i12++) {
            if (!this.f33317Q[i12].f33366a.isEmpty()) {
                w1(this.f33317Q[i12], i10, i11);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void v(int i10, int i11, RecyclerView.z zVar, o.b bVar) {
        s sVar;
        int iH;
        int iJ;
        if (this.f33320V != 0) {
            i10 = i11;
        }
        if (J() == 0 || i10 == 0) {
            return;
        }
        n1(i10, zVar);
        int[] iArr = this.f33338n0;
        if (iArr == null || iArr.length < this.f33316M) {
            this.f33338n0 = new int[this.f33316M];
        }
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int i14 = this.f33316M;
            sVar = this.f33322X;
            if (i12 >= i14) {
                break;
            }
            if (sVar.f33585d == -1) {
                iH = sVar.f33587f;
                iJ = this.f33317Q[i12].j(iH);
            } else {
                iH = this.f33317Q[i12].h(sVar.f33588g);
                iJ = sVar.f33588g;
            }
            int i15 = iH - iJ;
            if (i15 >= 0) {
                this.f33338n0[i13] = i15;
                i13++;
            }
            i12++;
        }
        Arrays.sort(this.f33338n0, 0, i13);
        for (int i16 = 0; i16 < i13; i16++) {
            int i17 = sVar.f33584c;
            if (i17 < 0 || i17 >= zVar.b()) {
                return;
            }
            bVar.a(sVar.f33584c, this.f33338n0[i16]);
            sVar.f33584c += sVar.f33585d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void v0(Parcelable parcelable) {
        if (parcelable instanceof e) {
            e eVar = (e) parcelable;
            this.f33332h0 = eVar;
            if (this.f33326b0 != -1) {
                eVar.f33359d = null;
                eVar.f33358c = 0;
                eVar.f33356a = -1;
                eVar.f33357b = -1;
                eVar.f33359d = null;
                eVar.f33358c = 0;
                eVar.f33360e = 0;
                eVar.f33361f = null;
                eVar.f33362g = null;
            }
            F0();
        }
    }

    public final void v1(int i10, RecyclerView.z zVar) {
        int iL;
        int iL2;
        int i11;
        s sVar = this.f33322X;
        boolean z10 = false;
        sVar.f33583b = 0;
        sVar.f33584c = i10;
        RecyclerView.y yVar = this.f33255e;
        if (!(yVar != null && yVar.f33294e) || (i11 = zVar.f33303a) == -1) {
            iL = 0;
            iL2 = 0;
        } else {
            if (this.f33324Z == (i11 < i10)) {
                iL = this.f33318T.l();
                iL2 = 0;
            } else {
                iL2 = this.f33318T.l();
                iL = 0;
            }
        }
        RecyclerView recyclerView = this.f33252b;
        if (recyclerView == null || !recyclerView.f33183h) {
            sVar.f33588g = this.f33318T.f() + iL;
            sVar.f33587f = -iL2;
        } else {
            sVar.f33587f = this.f33318T.k() - iL2;
            sVar.f33588g = this.f33318T.g() + iL;
        }
        sVar.f33589h = false;
        sVar.f33582a = true;
        if (this.f33318T.i() == 0 && this.f33318T.f() == 0) {
            z10 = true;
        }
        sVar.f33590i = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final Parcelable w0() {
        int iJ;
        int iK;
        int[] iArr;
        e eVar = this.f33332h0;
        if (eVar != null) {
            e eVar2 = new e();
            eVar2.f33358c = eVar.f33358c;
            eVar2.f33356a = eVar.f33356a;
            eVar2.f33357b = eVar.f33357b;
            eVar2.f33359d = eVar.f33359d;
            eVar2.f33360e = eVar.f33360e;
            eVar2.f33361f = eVar.f33361f;
            eVar2.f33363h = eVar.f33363h;
            eVar2.f33364j = eVar.f33364j;
            eVar2.f33365k = eVar.f33365k;
            eVar2.f33362g = eVar.f33362g;
            return eVar2;
        }
        e eVar3 = new e();
        eVar3.f33363h = this.f33323Y;
        eVar3.f33364j = this.f33330f0;
        eVar3.f33365k = this.f33331g0;
        d dVar = this.f33328d0;
        if (dVar == null || (iArr = dVar.f33350a) == null) {
            eVar3.f33360e = 0;
        } else {
            eVar3.f33361f = iArr;
            eVar3.f33360e = iArr.length;
            eVar3.f33362g = dVar.f33351b;
        }
        if (J() <= 0) {
            eVar3.f33356a = -1;
            eVar3.f33357b = -1;
            eVar3.f33358c = 0;
            return eVar3;
        }
        eVar3.f33356a = this.f33330f0 ? e1() : d1();
        View viewZ0 = this.f33324Z ? Z0(true) : a1(true);
        eVar3.f33357b = viewZ0 != null ? RecyclerView.n.V(viewZ0) : -1;
        int i10 = this.f33316M;
        eVar3.f33358c = i10;
        eVar3.f33359d = new int[i10];
        for (int i11 = 0; i11 < this.f33316M; i11++) {
            if (this.f33330f0) {
                iJ = this.f33317Q[i11].h(Integer.MIN_VALUE);
                if (iJ != Integer.MIN_VALUE) {
                    iK = this.f33318T.g();
                    iJ -= iK;
                }
            } else {
                iJ = this.f33317Q[i11].j(Integer.MIN_VALUE);
                if (iJ != Integer.MIN_VALUE) {
                    iK = this.f33318T.k();
                    iJ -= iK;
                }
            }
            eVar3.f33359d[i11] = iJ;
        }
        return eVar3;
    }

    public final void w1(f fVar, int i10, int i11) {
        int i12 = fVar.f33369d;
        int i13 = fVar.f33370e;
        if (i10 == -1) {
            int i14 = fVar.f33367b;
            if (i14 == Integer.MIN_VALUE) {
                fVar.c();
                i14 = fVar.f33367b;
            }
            if (i14 + i12 <= i11) {
                this.f33325a0.set(i13, false);
                return;
            }
            return;
        }
        int i15 = fVar.f33368c;
        if (i15 == Integer.MIN_VALUE) {
            fVar.b();
            i15 = fVar.f33368c;
        }
        if (i15 - i12 >= i11) {
            this.f33325a0.set(i13, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int x(RecyclerView.z zVar) {
        return V0(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void x0(int i10) {
        if (i10 == 0) {
            U0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int y(RecyclerView.z zVar) {
        return W0(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int z(RecyclerView.z zVar) {
        return X0(zVar);
    }
}
