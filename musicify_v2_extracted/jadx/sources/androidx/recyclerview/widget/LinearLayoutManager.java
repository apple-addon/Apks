package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.exoplayer2.util.Log;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.n implements p.g, RecyclerView.y.b {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f33085M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public c f33086Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public z f33087T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f33088U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final boolean f33089V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f33090W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f33091X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final boolean f33092Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f33093Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f33094a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f33095b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public d f33096c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final a f33097d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final b f33098e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f33099f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final int[] f33100g0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public z f33101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33103c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f33104d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f33105e;

        public a() {
            d();
        }

        public final void a() {
            this.f33103c = this.f33104d ? this.f33101a.g() : this.f33101a.k();
        }

        public final void b(View view, int i10) {
            if (this.f33104d) {
                this.f33103c = this.f33101a.m() + this.f33101a.b(view);
            } else {
                this.f33103c = this.f33101a.e(view);
            }
            this.f33102b = i10;
        }

        public final void c(View view, int i10) {
            int iM = this.f33101a.m();
            if (iM >= 0) {
                b(view, i10);
                return;
            }
            this.f33102b = i10;
            if (!this.f33104d) {
                int iE = this.f33101a.e(view);
                int iK = iE - this.f33101a.k();
                this.f33103c = iE;
                if (iK > 0) {
                    int iG = (this.f33101a.g() - Math.min(0, (this.f33101a.g() - iM) - this.f33101a.b(view))) - (this.f33101a.c(view) + iE);
                    if (iG < 0) {
                        this.f33103c -= Math.min(iK, -iG);
                        return;
                    }
                    return;
                }
                return;
            }
            int iG2 = (this.f33101a.g() - iM) - this.f33101a.b(view);
            this.f33103c = this.f33101a.g() - iG2;
            if (iG2 > 0) {
                int iC = this.f33103c - this.f33101a.c(view);
                int iK2 = this.f33101a.k();
                int iMin = iC - (Math.min(this.f33101a.e(view) - iK2, 0) + iK2);
                if (iMin < 0) {
                    this.f33103c = Math.min(iG2, -iMin) + this.f33103c;
                }
            }
        }

        public final void d() {
            this.f33102b = -1;
            this.f33103c = Integer.MIN_VALUE;
            this.f33104d = false;
            this.f33105e = false;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("AnchorInfo{mPosition=");
            sb2.append(this.f33102b);
            sb2.append(", mCoordinate=");
            sb2.append(this.f33103c);
            sb2.append(", mLayoutFromEnd=");
            sb2.append(this.f33104d);
            sb2.append(", mValid=");
            return I8.a.a(sb2, this.f33105e, '}');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f33107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f33108c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f33109d;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33111b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33112c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33113d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33114e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f33115f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f33116g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f33117h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f33118i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f33119j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List<RecyclerView.D> f33120k;
        public boolean l;

        public final void a(View view) {
            int iD;
            int size = this.f33120k.size();
            View view2 = null;
            int i10 = Log.LOG_LEVEL_OFF;
            for (int i11 = 0; i11 < size; i11++) {
                View view3 = this.f33120k.get(i11).f33215a;
                RecyclerView.o oVar = (RecyclerView.o) view3.getLayoutParams();
                if (view3 != view && !oVar.f33269a.j() && (iD = (oVar.f33269a.d() - this.f33113d) * this.f33114e) >= 0 && iD < i10) {
                    view2 = view3;
                    if (iD == 0) {
                        break;
                    } else {
                        i10 = iD;
                    }
                }
            }
            if (view2 == null) {
                this.f33113d = -1;
            } else {
                this.f33113d = ((RecyclerView.o) view2.getLayoutParams()).f33269a.d();
            }
        }

        public final View b(RecyclerView.u uVar) {
            List<RecyclerView.D> list = this.f33120k;
            if (list == null) {
                View viewE = uVar.e(this.f33113d);
                this.f33113d += this.f33114e;
                return viewE;
            }
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = this.f33120k.get(i10).f33215a;
                RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
                if (!oVar.f33269a.j() && this.f33113d == oVar.f33269a.d()) {
                    a(view);
                    return view;
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33122b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f33123c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public final d createFromParcel(Parcel parcel) {
                d dVar = new d();
                dVar.f33121a = parcel.readInt();
                dVar.f33122b = parcel.readInt();
                dVar.f33123c = parcel.readInt() == 1;
                return dVar;
            }

            @Override // android.os.Parcelable.Creator
            public final d[] newArray(int i10) {
                return new d[i10];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f33121a);
            parcel.writeInt(this.f33122b);
            parcel.writeInt(this.f33123c ? 1 : 0);
        }
    }

    public LinearLayoutManager() {
        this(1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public int A(RecyclerView.z zVar) {
        return W0(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public int B(RecyclerView.z zVar) {
        return X0(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public int C(RecyclerView.z zVar) {
        return Y0(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public final View E(int i10) {
        int iJ = J();
        if (iJ == 0) {
            return null;
        }
        int iV = i10 - RecyclerView.n.V(I(0));
        if (iV >= 0 && iV < iJ) {
            View viewI = I(iV);
            if (RecyclerView.n.V(viewI) == i10) {
                return viewI;
            }
        }
        return super.E(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public RecyclerView.o F() {
        return new RecyclerView.o(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public int G0(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        if (this.f33085M == 1) {
            return 0;
        }
        return t1(i10, uVar, zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void H0(int i10) {
        this.f33093Z = i10;
        this.f33094a0 = Integer.MIN_VALUE;
        d dVar = this.f33096c0;
        if (dVar != null) {
            dVar.f33121a = -1;
        }
        F0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public int I0(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        if (this.f33085M == 0) {
            return 0;
        }
        return t1(i10, uVar, zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean P0() {
        if (this.f33262y != 1073741824 && this.f33261x != 1073741824) {
            int iJ = J();
            for (int i10 = 0; i10 < iJ; i10++) {
                ViewGroup.LayoutParams layoutParams = I(i10).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public void R0(RecyclerView recyclerView, int i10) {
        t tVar = new t(recyclerView.getContext());
        tVar.f33290a = i10;
        S0(tVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public boolean T0() {
        return this.f33096c0 == null && this.f33088U == this.f33091X;
    }

    public void U0(RecyclerView.z zVar, int[] iArr) {
        int i10;
        int iL = zVar.f33303a != -1 ? this.f33087T.l() : 0;
        if (this.f33086Q.f33115f == -1) {
            i10 = 0;
        } else {
            i10 = iL;
            iL = 0;
        }
        iArr[0] = iL;
        iArr[1] = i10;
    }

    public void V0(RecyclerView.z zVar, c cVar, o.b bVar) {
        int i10 = cVar.f33113d;
        if (i10 < 0 || i10 >= zVar.b()) {
            return;
        }
        bVar.a(i10, Math.max(0, cVar.f33116g));
    }

    public final int W0(RecyclerView.z zVar) {
        if (J() == 0) {
            return 0;
        }
        a1();
        z zVar2 = this.f33087T;
        boolean z10 = !this.f33092Y;
        return E.a(zVar, zVar2, d1(z10), c1(z10), this, this.f33092Y);
    }

    public final int X0(RecyclerView.z zVar) {
        if (J() == 0) {
            return 0;
        }
        a1();
        z zVar2 = this.f33087T;
        boolean z10 = !this.f33092Y;
        return E.b(zVar, zVar2, d1(z10), c1(z10), this, this.f33092Y, this.f33090W);
    }

    public final int Y0(RecyclerView.z zVar) {
        if (J() == 0) {
            return 0;
        }
        a1();
        z zVar2 = this.f33087T;
        boolean z10 = !this.f33092Y;
        return E.c(zVar, zVar2, d1(z10), c1(z10), this, this.f33092Y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean Z() {
        return true;
    }

    public final int Z0(int i10) {
        if (i10 == 1) {
            return (this.f33085M != 1 && n1()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f33085M != 1 && n1()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.f33085M == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.f33085M == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && this.f33085M == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f33085M == 0 ? 1 : Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y.b
    @SuppressLint({"UnknownNullness"})
    public PointF a(int i10) {
        if (J() == 0) {
            return null;
        }
        int i11 = (i10 < RecyclerView.n.V(I(0))) != this.f33090W ? -1 : 1;
        return this.f33085M == 0 ? new PointF(i11, 0.0f) : new PointF(0.0f, i11);
    }

    public final void a1() {
        if (this.f33086Q == null) {
            c cVar = new c();
            cVar.f33110a = true;
            cVar.f33117h = 0;
            cVar.f33118i = 0;
            cVar.f33120k = null;
            this.f33086Q = cVar;
        }
    }

    public final int b1(RecyclerView.u uVar, c cVar, RecyclerView.z zVar, boolean z10) {
        int i10;
        int i11 = cVar.f33112c;
        int i12 = cVar.f33116g;
        if (i12 != Integer.MIN_VALUE) {
            if (i11 < 0) {
                cVar.f33116g = i12 + i11;
            }
            q1(uVar, cVar);
        }
        int i13 = cVar.f33112c + cVar.f33117h;
        while (true) {
            if ((!cVar.l && i13 <= 0) || (i10 = cVar.f33113d) < 0 || i10 >= zVar.b()) {
                break;
            }
            b bVar = this.f33098e0;
            bVar.f33106a = 0;
            bVar.f33107b = false;
            bVar.f33108c = false;
            bVar.f33109d = false;
            o1(uVar, zVar, cVar, bVar);
            if (!bVar.f33107b) {
                int i14 = cVar.f33111b;
                int i15 = bVar.f33106a;
                cVar.f33111b = (cVar.f33115f * i15) + i14;
                if (!bVar.f33108c || cVar.f33120k != null || !zVar.f33309g) {
                    cVar.f33112c -= i15;
                    i13 -= i15;
                }
                int i16 = cVar.f33116g;
                if (i16 != Integer.MIN_VALUE) {
                    int i17 = i16 + i15;
                    cVar.f33116g = i17;
                    int i18 = cVar.f33112c;
                    if (i18 < 0) {
                        cVar.f33116g = i17 + i18;
                    }
                    q1(uVar, cVar);
                }
                if (z10 && bVar.f33109d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i11 - cVar.f33112c;
    }

    public final View c1(boolean z10) {
        return this.f33090W ? h1(0, J(), z10, true) : h1(J() - 1, -1, z10, true);
    }

    public final View d1(boolean z10) {
        return this.f33090W ? h1(J() - 1, -1, z10, true) : h1(0, J(), z10, true);
    }

    public final int e1() {
        View viewH1 = h1(0, J(), false, true);
        if (viewH1 == null) {
            return -1;
        }
        return RecyclerView.n.V(viewH1);
    }

    @Override // androidx.recyclerview.widget.p.g
    public final void f(View view, View view2) {
        o("Cannot drop a view during a scroll or layout calculation");
        a1();
        s1();
        int iV = RecyclerView.n.V(view);
        int iV2 = RecyclerView.n.V(view2);
        byte b10 = iV < iV2 ? (byte) 1 : (byte) -1;
        if (this.f33090W) {
            if (b10 == 1) {
                u1(iV2, this.f33087T.g() - (this.f33087T.c(view) + this.f33087T.e(view2)));
                return;
            } else {
                u1(iV2, this.f33087T.g() - this.f33087T.b(view2));
                return;
            }
        }
        if (b10 == -1) {
            u1(iV2, this.f33087T.e(view2));
        } else {
            u1(iV2, this.f33087T.b(view2) - this.f33087T.c(view));
        }
    }

    public final int f1() {
        View viewH1 = h1(J() - 1, -1, false, true);
        if (viewH1 == null) {
            return -1;
        }
        return RecyclerView.n.V(viewH1);
    }

    public final View g1(int i10, int i11) {
        int i12;
        int i13;
        a1();
        if (i11 <= i10 && i11 >= i10) {
            return I(i10);
        }
        if (this.f33087T.e(I(i10)) < this.f33087T.k()) {
            i12 = 16644;
            i13 = 16388;
        } else {
            i12 = 4161;
            i13 = 4097;
        }
        return this.f33085M == 0 ? this.f33253c.a(i10, i11, i12, i13) : this.f33254d.a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public final void h0(RecyclerView recyclerView, RecyclerView.u uVar) {
        if (this.f33095b0) {
            A0(uVar);
            uVar.b();
        }
    }

    public final View h1(int i10, int i11, boolean z10, boolean z11) {
        a1();
        int i12 = z10 ? 24579 : 320;
        int i13 = z11 ? 320 : 0;
        return this.f33085M == 0 ? this.f33253c.a(i10, i11, i12, i13) : this.f33254d.a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public View i0(View view, int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        int iZ0;
        View viewG1;
        s1();
        if (J() != 0 && (iZ0 = Z0(i10)) != Integer.MIN_VALUE) {
            a1();
            x1(iZ0, (int) (this.f33087T.l() * 0.33333334f), false, zVar);
            c cVar = this.f33086Q;
            cVar.f33116g = Integer.MIN_VALUE;
            cVar.f33110a = false;
            b1(uVar, cVar, zVar, true);
            if (iZ0 == -1) {
                viewG1 = this.f33090W ? g1(J() - 1, -1) : g1(0, J());
            } else {
                viewG1 = this.f33090W ? g1(0, J()) : g1(J() - 1, -1);
            }
            View viewM1 = iZ0 == -1 ? m1() : l1();
            if (!viewM1.hasFocusable()) {
                return viewG1;
            }
            if (viewG1 != null) {
                return viewM1;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    public View i1(RecyclerView.u uVar, RecyclerView.z zVar, boolean z10, boolean z11) {
        int i10;
        int iJ;
        int i11;
        a1();
        int iJ2 = J();
        if (z11) {
            iJ = J() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iJ2;
            iJ = 0;
            i11 = 1;
        }
        int iB = zVar.b();
        int iK = this.f33087T.k();
        int iG = this.f33087T.g();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iJ != i10) {
            View viewI = I(iJ);
            int iV = RecyclerView.n.V(viewI);
            int iE = this.f33087T.e(viewI);
            int iB2 = this.f33087T.b(viewI);
            if (iV >= 0 && iV < iB) {
                if (!((RecyclerView.o) viewI.getLayoutParams()).f33269a.j()) {
                    boolean z12 = iB2 <= iK && iE < iK;
                    boolean z13 = iE >= iG && iB2 > iG;
                    if (!z12 && !z13) {
                        return viewI;
                    }
                    if (z10) {
                        if (z13) {
                            view2 = viewI;
                        } else if (view == null) {
                            view = viewI;
                        }
                    } else if (z12) {
                        view2 = viewI;
                    } else if (view == null) {
                        view = viewI;
                    }
                } else if (view3 == null) {
                    view3 = viewI;
                }
            }
            iJ += i11;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public final void j0(AccessibilityEvent accessibilityEvent) {
        super.j0(accessibilityEvent);
        if (J() > 0) {
            accessibilityEvent.setFromIndex(e1());
            accessibilityEvent.setToIndex(f1());
        }
    }

    public final int j1(int i10, RecyclerView.u uVar, RecyclerView.z zVar, boolean z10) {
        int iG;
        int iG2 = this.f33087T.g() - i10;
        if (iG2 <= 0) {
            return 0;
        }
        int i11 = -t1(-iG2, uVar, zVar);
        int i12 = i10 + i11;
        if (!z10 || (iG = this.f33087T.g() - i12) <= 0) {
            return i11;
        }
        this.f33087T.p(iG);
        return iG + i11;
    }

    public final int k1(int i10, RecyclerView.u uVar, RecyclerView.z zVar, boolean z10) {
        int iK;
        int iK2 = i10 - this.f33087T.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i11 = -t1(iK2, uVar, zVar);
        int i12 = i10 + i11;
        if (!z10 || (iK = i12 - this.f33087T.k()) <= 0) {
            return i11;
        }
        this.f33087T.p(-iK);
        return i11 - iK;
    }

    public final View l1() {
        return I(this.f33090W ? 0 : J() - 1);
    }

    public final View m1() {
        return I(this.f33090W ? J() - 1 : 0);
    }

    public final boolean n1() {
        return U() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public final void o(String str) {
        if (this.f33096c0 == null) {
            super.o(str);
        }
    }

    public void o1(RecyclerView.u uVar, RecyclerView.z zVar, c cVar, b bVar) {
        int iD;
        int iD2;
        int i10;
        int i11;
        int iD3;
        View viewB = cVar.b(uVar);
        if (viewB == null) {
            bVar.f33107b = true;
            return;
        }
        RecyclerView.o oVar = (RecyclerView.o) viewB.getLayoutParams();
        if (cVar.f33120k == null) {
            if (this.f33090W == (cVar.f33115f == -1)) {
                m(viewB);
            } else {
                n(viewB, 0, false);
            }
        } else {
            if (this.f33090W == (cVar.f33115f == -1)) {
                n(viewB, -1, true);
            } else {
                n(viewB, 0, true);
            }
        }
        c0(viewB);
        bVar.f33106a = this.f33087T.c(viewB);
        if (this.f33085M == 1) {
            if (n1()) {
                iD3 = this.f33249H - getPaddingRight();
                iD2 = iD3 - this.f33087T.d(viewB);
            } else {
                int paddingLeft = getPaddingLeft();
                iD3 = this.f33087T.d(viewB) + paddingLeft;
                iD2 = paddingLeft;
            }
            if (cVar.f33115f == -1) {
                iD = cVar.f33111b;
                i11 = iD - bVar.f33106a;
            } else {
                i11 = cVar.f33111b;
                iD = bVar.f33106a + i11;
            }
        } else {
            int paddingTop = getPaddingTop();
            iD = this.f33087T.d(viewB) + paddingTop;
            if (cVar.f33115f == -1) {
                int i12 = cVar.f33111b;
                i10 = i12;
                iD2 = i12 - bVar.f33106a;
            } else {
                int i13 = cVar.f33111b;
                iD2 = i13;
                i10 = bVar.f33106a + i13;
            }
            i11 = paddingTop;
            iD3 = i10;
        }
        RecyclerView.n.b0(viewB, iD2, i11, iD3, iD);
        if (oVar.f33269a.j() || oVar.f33269a.m()) {
            bVar.f33108c = true;
        }
        bVar.f33109d = viewB.hasFocusable();
    }

    public final void q1(RecyclerView.u uVar, c cVar) {
        if (!cVar.f33110a || cVar.l) {
            return;
        }
        int i10 = cVar.f33116g;
        int i11 = cVar.f33118i;
        if (cVar.f33115f == -1) {
            int iJ = J();
            if (i10 < 0) {
                return;
            }
            int iF = (this.f33087T.f() - i10) + i11;
            if (this.f33090W) {
                for (int i12 = 0; i12 < iJ; i12++) {
                    View viewI = I(i12);
                    if (this.f33087T.e(viewI) < iF || this.f33087T.o(viewI) < iF) {
                        r1(uVar, 0, i12);
                        return;
                    }
                }
                return;
            }
            int i13 = iJ - 1;
            for (int i14 = i13; i14 >= 0; i14--) {
                View viewI2 = I(i14);
                if (this.f33087T.e(viewI2) < iF || this.f33087T.o(viewI2) < iF) {
                    r1(uVar, i13, i14);
                    return;
                }
            }
            return;
        }
        if (i10 < 0) {
            return;
        }
        int i15 = i10 - i11;
        int iJ2 = J();
        if (!this.f33090W) {
            for (int i16 = 0; i16 < iJ2; i16++) {
                View viewI3 = I(i16);
                if (this.f33087T.b(viewI3) > i15 || this.f33087T.n(viewI3) > i15) {
                    r1(uVar, 0, i16);
                    return;
                }
            }
            return;
        }
        int i17 = iJ2 - 1;
        for (int i18 = i17; i18 >= 0; i18--) {
            View viewI4 = I(i18);
            if (this.f33087T.b(viewI4) > i15 || this.f33087T.n(viewI4) > i15) {
                r1(uVar, i17, i18);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean r() {
        return this.f33085M == 0;
    }

    public final void r1(RecyclerView.u uVar, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (i11 <= i10) {
            while (i10 > i11) {
                C0(i10, uVar);
                i10--;
            }
        } else {
            for (int i12 = i11 - 1; i12 >= i10; i12--) {
                C0(i12, uVar);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public boolean s() {
        return this.f33085M == 1;
    }

    public final void s1() {
        if (this.f33085M == 1 || !n1()) {
            this.f33090W = this.f33089V;
        } else {
            this.f33090W = !this.f33089V;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:114:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:118:0x0206 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x020a  */
    /* JADX WARN: Code duplicated, block: B:122:0x020d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x0211  */
    /* JADX WARN: Code duplicated, block: B:126:0x0214 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x0216  */
    /* JADX WARN: Code duplicated, block: B:129:0x021a  */
    /* JADX WARN: Code duplicated, block: B:131:0x021e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0225  */
    /* JADX WARN: Code duplicated, block: B:134:0x022b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0189  */
    /* JADX WARN: Code duplicated, block: B:98:0x019e  */
    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public void t0(RecyclerView.u uVar, RecyclerView.z zVar) {
        View focusedChild;
        int iB;
        RecyclerView recyclerView;
        View focusedChild2;
        boolean z10;
        boolean z11;
        View viewI1;
        int iE;
        int iB2;
        int iK;
        int iG;
        boolean z12;
        boolean z13;
        RecyclerView.o oVar;
        int i10;
        int i11;
        int i12;
        List<RecyclerView.D> list;
        int i13;
        int i14;
        int iJ1;
        int i15;
        View viewE;
        int iE2;
        int iG2;
        int i16;
        int i17 = -1;
        if (!(this.f33096c0 == null && this.f33093Z == -1) && zVar.b() == 0) {
            A0(uVar);
            return;
        }
        d dVar = this.f33096c0;
        if (dVar != null && (i16 = dVar.f33121a) >= 0) {
            this.f33093Z = i16;
        }
        a1();
        this.f33086Q.f33110a = false;
        s1();
        RecyclerView recyclerView2 = this.f33252b;
        if (recyclerView2 == null || (focusedChild = recyclerView2.getFocusedChild()) == null || this.f33251a.f33406c.contains(focusedChild)) {
            focusedChild = null;
        }
        a aVar = this.f33097d0;
        if (!aVar.f33105e || this.f33093Z != -1 || this.f33096c0 != null) {
            aVar.d();
            aVar.f33104d = this.f33090W ^ this.f33091X;
            if (zVar.f33309g || (i10 = this.f33093Z) == -1) {
                if (J() != 0) {
                    recyclerView = this.f33252b;
                    if (recyclerView != null || (focusedChild2 = recyclerView.getFocusedChild()) == null || this.f33251a.f33406c.contains(focusedChild2)) {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        oVar = (RecyclerView.o) focusedChild2.getLayoutParams();
                        if (!oVar.f33269a.j() || oVar.f33269a.d() < 0 || oVar.f33269a.d() >= zVar.b()) {
                            z10 = this.f33088U;
                            z11 = this.f33091X;
                            if (z10 == z11 || (viewI1 = i1(uVar, zVar, aVar.f33104d, z11)) == null) {
                                aVar.a();
                                if (this.f33091X) {
                                    iB = zVar.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                aVar.f33102b = iB;
                            } else {
                                aVar.b(viewI1, RecyclerView.n.V(viewI1));
                                if (!zVar.f33309g && T0()) {
                                    iE = this.f33087T.e(viewI1);
                                    iB2 = this.f33087T.b(viewI1);
                                    iK = this.f33087T.k();
                                    iG = this.f33087T.g();
                                    if (iB2 <= iK || iE >= iK) {
                                        z12 = false;
                                    } else {
                                        z12 = true;
                                    }
                                    if (iE >= iG || iB2 <= iG) {
                                        z13 = false;
                                    } else {
                                        z13 = true;
                                    }
                                    if (z12 || z13) {
                                        if (aVar.f33104d) {
                                            iK = iG;
                                        }
                                        aVar.f33103c = iK;
                                    }
                                }
                            }
                        } else {
                            aVar.c(focusedChild2, RecyclerView.n.V(focusedChild2));
                        }
                    } else {
                        z10 = this.f33088U;
                        z11 = this.f33091X;
                        if (z10 == z11) {
                            aVar.a();
                            if (this.f33091X) {
                                iB = zVar.b() - 1;
                            } else {
                                iB = 0;
                            }
                            aVar.f33102b = iB;
                        } else {
                            aVar.b(viewI1, RecyclerView.n.V(viewI1));
                            if (!zVar.f33309g) {
                                iE = this.f33087T.e(viewI1);
                                iB2 = this.f33087T.b(viewI1);
                                iK = this.f33087T.k();
                                iG = this.f33087T.g();
                                if (iB2 <= iK) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                if (iE >= iG) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (z12) {
                                    if (aVar.f33104d) {
                                        iK = iG;
                                    }
                                    aVar.f33103c = iK;
                                } else {
                                    if (aVar.f33104d) {
                                        iK = iG;
                                    }
                                    aVar.f33103c = iK;
                                }
                            }
                        }
                    }
                } else {
                    aVar.a();
                    if (this.f33091X) {
                        iB = zVar.b() - 1;
                    } else {
                        iB = 0;
                    }
                    aVar.f33102b = iB;
                }
            } else if (i10 < 0 || i10 >= zVar.b()) {
                this.f33093Z = -1;
                this.f33094a0 = Integer.MIN_VALUE;
                if (J() != 0) {
                    recyclerView = this.f33252b;
                    if (recyclerView != null) {
                        focusedChild2 = null;
                    } else {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        oVar = (RecyclerView.o) focusedChild2.getLayoutParams();
                        if (oVar.f33269a.j()) {
                            z10 = this.f33088U;
                            z11 = this.f33091X;
                            if (z10 == z11) {
                                aVar.a();
                                if (this.f33091X) {
                                    iB = zVar.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                aVar.f33102b = iB;
                            } else {
                                aVar.b(viewI1, RecyclerView.n.V(viewI1));
                                if (!zVar.f33309g) {
                                    iE = this.f33087T.e(viewI1);
                                    iB2 = this.f33087T.b(viewI1);
                                    iK = this.f33087T.k();
                                    iG = this.f33087T.g();
                                    if (iB2 <= iK) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    if (iE >= iG) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z12) {
                                        if (aVar.f33104d) {
                                            iK = iG;
                                        }
                                        aVar.f33103c = iK;
                                    } else {
                                        if (aVar.f33104d) {
                                            iK = iG;
                                        }
                                        aVar.f33103c = iK;
                                    }
                                }
                            }
                        } else {
                            z10 = this.f33088U;
                            z11 = this.f33091X;
                            if (z10 == z11) {
                                aVar.a();
                                if (this.f33091X) {
                                    iB = zVar.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                aVar.f33102b = iB;
                            } else {
                                aVar.b(viewI1, RecyclerView.n.V(viewI1));
                                if (!zVar.f33309g) {
                                    iE = this.f33087T.e(viewI1);
                                    iB2 = this.f33087T.b(viewI1);
                                    iK = this.f33087T.k();
                                    iG = this.f33087T.g();
                                    if (iB2 <= iK) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    if (iE >= iG) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z12) {
                                        if (aVar.f33104d) {
                                            iK = iG;
                                        }
                                        aVar.f33103c = iK;
                                    } else {
                                        if (aVar.f33104d) {
                                            iK = iG;
                                        }
                                        aVar.f33103c = iK;
                                    }
                                }
                            }
                        }
                    } else {
                        z10 = this.f33088U;
                        z11 = this.f33091X;
                        if (z10 == z11) {
                            aVar.a();
                            if (this.f33091X) {
                                iB = zVar.b() - 1;
                            } else {
                                iB = 0;
                            }
                            aVar.f33102b = iB;
                        } else {
                            aVar.b(viewI1, RecyclerView.n.V(viewI1));
                            if (!zVar.f33309g) {
                                iE = this.f33087T.e(viewI1);
                                iB2 = this.f33087T.b(viewI1);
                                iK = this.f33087T.k();
                                iG = this.f33087T.g();
                                if (iB2 <= iK) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                if (iE >= iG) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (z12) {
                                    if (aVar.f33104d) {
                                        iK = iG;
                                    }
                                    aVar.f33103c = iK;
                                } else {
                                    if (aVar.f33104d) {
                                        iK = iG;
                                    }
                                    aVar.f33103c = iK;
                                }
                            }
                        }
                    }
                } else {
                    aVar.a();
                    if (this.f33091X) {
                        iB = zVar.b() - 1;
                    } else {
                        iB = 0;
                    }
                    aVar.f33102b = iB;
                }
            } else {
                int i18 = this.f33093Z;
                aVar.f33102b = i18;
                d dVar2 = this.f33096c0;
                if (dVar2 != null && dVar2.f33121a >= 0) {
                    boolean z14 = dVar2.f33123c;
                    aVar.f33104d = z14;
                    if (z14) {
                        aVar.f33103c = this.f33087T.g() - this.f33096c0.f33122b;
                    } else {
                        aVar.f33103c = this.f33087T.k() + this.f33096c0.f33122b;
                    }
                } else if (this.f33094a0 == Integer.MIN_VALUE) {
                    View viewE2 = E(i18);
                    if (viewE2 == null) {
                        if (J() > 0) {
                            aVar.f33104d = (this.f33093Z < RecyclerView.n.V(I(0))) == this.f33090W;
                        }
                        aVar.a();
                    } else if (this.f33087T.c(viewE2) > this.f33087T.l()) {
                        aVar.a();
                    } else if (this.f33087T.e(viewE2) - this.f33087T.k() < 0) {
                        aVar.f33103c = this.f33087T.k();
                        aVar.f33104d = false;
                    } else if (this.f33087T.g() - this.f33087T.b(viewE2) < 0) {
                        aVar.f33103c = this.f33087T.g();
                        aVar.f33104d = true;
                    } else {
                        aVar.f33103c = aVar.f33104d ? this.f33087T.m() + this.f33087T.b(viewE2) : this.f33087T.e(viewE2);
                    }
                } else {
                    boolean z15 = this.f33090W;
                    aVar.f33104d = z15;
                    if (z15) {
                        aVar.f33103c = this.f33087T.g() - this.f33094a0;
                    } else {
                        aVar.f33103c = this.f33087T.k() + this.f33094a0;
                    }
                }
            }
            aVar.f33105e = true;
        } else if (focusedChild != null && (this.f33087T.e(focusedChild) >= this.f33087T.g() || this.f33087T.b(focusedChild) <= this.f33087T.k())) {
            aVar.c(focusedChild, RecyclerView.n.V(focusedChild));
        }
        c cVar = this.f33086Q;
        cVar.f33115f = cVar.f33119j >= 0 ? 1 : -1;
        int[] iArr = this.f33100g0;
        iArr[0] = 0;
        iArr[1] = 0;
        U0(zVar, iArr);
        int iK2 = this.f33087T.k() + Math.max(0, iArr[0]);
        int iH = this.f33087T.h() + Math.max(0, iArr[1]);
        if (zVar.f33309g && (i15 = this.f33093Z) != -1 && this.f33094a0 != Integer.MIN_VALUE && (viewE = E(i15)) != null) {
            if (this.f33090W) {
                iG2 = this.f33087T.g() - this.f33087T.b(viewE);
                iE2 = this.f33094a0;
            } else {
                iE2 = this.f33087T.e(viewE) - this.f33087T.k();
                iG2 = this.f33094a0;
            }
            int i19 = iG2 - iE2;
            if (i19 > 0) {
                iK2 += i19;
            } else {
                iH -= i19;
            }
        }
        if (!aVar.f33104d ? !this.f33090W : this.f33090W) {
            i17 = 1;
        }
        p1(uVar, zVar, aVar, i17);
        D(uVar);
        this.f33086Q.l = this.f33087T.i() == 0 && this.f33087T.f() == 0;
        this.f33086Q.getClass();
        this.f33086Q.f33118i = 0;
        if (aVar.f33104d) {
            z1(aVar.f33102b, aVar.f33103c);
            c cVar2 = this.f33086Q;
            cVar2.f33117h = iK2;
            b1(uVar, cVar2, zVar, false);
            c cVar3 = this.f33086Q;
            i12 = cVar3.f33111b;
            int i20 = cVar3.f33113d;
            int i21 = cVar3.f33112c;
            if (i21 > 0) {
                iH += i21;
            }
            y1(aVar.f33102b, aVar.f33103c);
            c cVar4 = this.f33086Q;
            cVar4.f33117h = iH;
            cVar4.f33113d += cVar4.f33114e;
            b1(uVar, cVar4, zVar, false);
            c cVar5 = this.f33086Q;
            i11 = cVar5.f33111b;
            int i22 = cVar5.f33112c;
            if (i22 > 0) {
                z1(i20, i12);
                c cVar6 = this.f33086Q;
                cVar6.f33117h = i22;
                b1(uVar, cVar6, zVar, false);
                i12 = this.f33086Q.f33111b;
            }
        } else {
            y1(aVar.f33102b, aVar.f33103c);
            c cVar7 = this.f33086Q;
            cVar7.f33117h = iH;
            b1(uVar, cVar7, zVar, false);
            c cVar8 = this.f33086Q;
            i11 = cVar8.f33111b;
            int i23 = cVar8.f33113d;
            int i24 = cVar8.f33112c;
            if (i24 > 0) {
                iK2 += i24;
            }
            z1(aVar.f33102b, aVar.f33103c);
            c cVar9 = this.f33086Q;
            cVar9.f33117h = iK2;
            cVar9.f33113d += cVar9.f33114e;
            b1(uVar, cVar9, zVar, false);
            c cVar10 = this.f33086Q;
            int i25 = cVar10.f33111b;
            int i26 = cVar10.f33112c;
            if (i26 > 0) {
                y1(i23, i11);
                c cVar11 = this.f33086Q;
                cVar11.f33117h = i26;
                b1(uVar, cVar11, zVar, false);
                i11 = this.f33086Q.f33111b;
            }
            i12 = i25;
        }
        if (J() > 0) {
            if (this.f33090W ^ this.f33091X) {
                int iJ2 = j1(i11, uVar, zVar, true);
                i13 = i12 + iJ2;
                i14 = i11 + iJ2;
                iJ1 = k1(i13, uVar, zVar, false);
            } else {
                int iK1 = k1(i12, uVar, zVar, true);
                i13 = i12 + iK1;
                i14 = i11 + iK1;
                iJ1 = j1(i14, uVar, zVar, false);
            }
            i12 = i13 + iJ1;
            i11 = i14 + iJ1;
        }
        if (zVar.f33313k && J() != 0 && !zVar.f33309g && T0()) {
            List<RecyclerView.D> list2 = uVar.f33283d;
            int size = list2.size();
            int iV = RecyclerView.n.V(I(0));
            int iC = 0;
            int iC2 = 0;
            for (int i27 = 0; i27 < size; i27++) {
                RecyclerView.D d10 = list2.get(i27);
                if (!d10.j()) {
                    boolean z16 = d10.d() < iV;
                    boolean z17 = this.f33090W;
                    View view = d10.f33215a;
                    if (z16 != z17) {
                        iC += this.f33087T.c(view);
                    } else {
                        iC2 += this.f33087T.c(view);
                    }
                }
            }
            this.f33086Q.f33120k = list2;
            if (iC > 0) {
                z1(RecyclerView.n.V(m1()), i12);
                c cVar12 = this.f33086Q;
                cVar12.f33117h = iC;
                cVar12.f33112c = 0;
                cVar12.a(null);
                b1(uVar, this.f33086Q, zVar, false);
            }
            if (iC2 > 0) {
                y1(RecyclerView.n.V(l1()), i11);
                c cVar13 = this.f33086Q;
                cVar13.f33117h = iC2;
                cVar13.f33112c = 0;
                list = null;
                cVar13.a(null);
                b1(uVar, this.f33086Q, zVar, false);
            } else {
                list = null;
            }
            this.f33086Q.f33120k = list;
        }
        if (zVar.f33309g) {
            aVar.d();
        } else {
            z zVar2 = this.f33087T;
            zVar2.f33604b = zVar2.l();
        }
        this.f33088U = this.f33091X;
    }

    public final int t1(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        if (J() != 0 && i10 != 0) {
            a1();
            this.f33086Q.f33110a = true;
            int i11 = i10 > 0 ? 1 : -1;
            int iAbs = Math.abs(i10);
            x1(i11, iAbs, true, zVar);
            c cVar = this.f33086Q;
            int iB1 = b1(uVar, cVar, zVar, false) + cVar.f33116g;
            if (iB1 >= 0) {
                if (iAbs > iB1) {
                    i10 = i11 * iB1;
                }
                this.f33087T.p(-i10);
                this.f33086Q.f33119j = i10;
                return i10;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public void u0(RecyclerView.z zVar) {
        this.f33096c0 = null;
        this.f33093Z = -1;
        this.f33094a0 = Integer.MIN_VALUE;
        this.f33097d0.d();
    }

    public void u1(int i10, int i11) {
        this.f33093Z = i10;
        this.f33094a0 = i11;
        d dVar = this.f33096c0;
        if (dVar != null) {
            dVar.f33121a = -1;
        }
        F0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public final void v(int i10, int i11, RecyclerView.z zVar, o.b bVar) {
        if (this.f33085M != 0) {
            i10 = i11;
        }
        if (J() == 0 || i10 == 0) {
            return;
        }
        a1();
        x1(i10 > 0 ? 1 : -1, Math.abs(i10), true, zVar);
        V0(zVar, this.f33086Q, bVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public void v0(Parcelable parcelable) {
        if (parcelable instanceof d) {
            d dVar = (d) parcelable;
            this.f33096c0 = dVar;
            if (this.f33093Z != -1) {
                dVar.f33121a = -1;
            }
            F0();
        }
    }

    public final void v1(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException(F9.c.a(i10, "invalid orientation:"));
        }
        o(null);
        if (i10 != this.f33085M || this.f33087T == null) {
            z zVarA = z.a(this, i10);
            this.f33087T = zVarA;
            this.f33097d0.f33101a = zVarA;
            this.f33085M = i10;
            F0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public final void w(int i10, o.b bVar) {
        boolean z10;
        int i11;
        d dVar = this.f33096c0;
        if (dVar == null || (i11 = dVar.f33121a) < 0) {
            s1();
            z10 = this.f33090W;
            i11 = this.f33093Z;
            if (i11 == -1) {
                i11 = z10 ? i10 - 1 : 0;
            }
        } else {
            z10 = dVar.f33123c;
        }
        int i12 = z10 ? -1 : 1;
        for (int i13 = 0; i13 < this.f33099f0 && i11 >= 0 && i11 < i10; i13++) {
            bVar.a(i11, 0);
            i11 += i12;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public Parcelable w0() {
        d dVar = this.f33096c0;
        if (dVar != null) {
            d dVar2 = new d();
            dVar2.f33121a = dVar.f33121a;
            dVar2.f33122b = dVar.f33122b;
            dVar2.f33123c = dVar.f33123c;
            return dVar2;
        }
        d dVar3 = new d();
        if (J() <= 0) {
            dVar3.f33121a = -1;
            return dVar3;
        }
        a1();
        boolean z10 = this.f33088U ^ this.f33090W;
        dVar3.f33123c = z10;
        if (z10) {
            View viewL1 = l1();
            dVar3.f33122b = this.f33087T.g() - this.f33087T.b(viewL1);
            dVar3.f33121a = RecyclerView.n.V(viewL1);
            return dVar3;
        }
        View viewM1 = m1();
        dVar3.f33121a = RecyclerView.n.V(viewM1);
        dVar3.f33122b = this.f33087T.e(viewM1) - this.f33087T.k();
        return dVar3;
    }

    public void w1(boolean z10) {
        o(null);
        if (this.f33091X == z10) {
            return;
        }
        this.f33091X = z10;
        F0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public int x(RecyclerView.z zVar) {
        return W0(zVar);
    }

    public final void x1(int i10, int i11, boolean z10, RecyclerView.z zVar) {
        int iK;
        this.f33086Q.l = this.f33087T.i() == 0 && this.f33087T.f() == 0;
        this.f33086Q.f33115f = i10;
        int[] iArr = this.f33100g0;
        iArr[0] = 0;
        iArr[1] = 0;
        U0(zVar, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z11 = i10 == 1;
        c cVar = this.f33086Q;
        int i12 = z11 ? iMax2 : iMax;
        cVar.f33117h = i12;
        if (!z11) {
            iMax = iMax2;
        }
        cVar.f33118i = iMax;
        if (z11) {
            cVar.f33117h = this.f33087T.h() + i12;
            View viewL1 = l1();
            c cVar2 = this.f33086Q;
            cVar2.f33114e = this.f33090W ? -1 : 1;
            int iV = RecyclerView.n.V(viewL1);
            c cVar3 = this.f33086Q;
            cVar2.f33113d = iV + cVar3.f33114e;
            cVar3.f33111b = this.f33087T.b(viewL1);
            iK = this.f33087T.b(viewL1) - this.f33087T.g();
        } else {
            View viewM1 = m1();
            c cVar4 = this.f33086Q;
            cVar4.f33117h = this.f33087T.k() + cVar4.f33117h;
            c cVar5 = this.f33086Q;
            cVar5.f33114e = this.f33090W ? 1 : -1;
            int iV2 = RecyclerView.n.V(viewM1);
            c cVar6 = this.f33086Q;
            cVar5.f33113d = iV2 + cVar6.f33114e;
            cVar6.f33111b = this.f33087T.e(viewM1);
            iK = (-this.f33087T.e(viewM1)) + this.f33087T.k();
        }
        c cVar7 = this.f33086Q;
        cVar7.f33112c = i11;
        if (z10) {
            cVar7.f33112c = i11 - iK;
        }
        cVar7.f33116g = iK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public int y(RecyclerView.z zVar) {
        return X0(zVar);
    }

    public final void y1(int i10, int i11) {
        this.f33086Q.f33112c = this.f33087T.g() - i11;
        c cVar = this.f33086Q;
        cVar.f33114e = this.f33090W ? -1 : 1;
        cVar.f33113d = i10;
        cVar.f33115f = 1;
        cVar.f33111b = i11;
        cVar.f33116g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public int z(RecyclerView.z zVar) {
        return Y0(zVar);
    }

    public final void z1(int i10, int i11) {
        this.f33086Q.f33112c = i11 - this.f33087T.k();
        c cVar = this.f33086Q;
        cVar.f33113d = i10;
        cVar.f33114e = this.f33090W ? 1 : -1;
        cVar.f33115f = -1;
        cVar.f33111b = i11;
        cVar.f33116g = Integer.MIN_VALUE;
    }

    public LinearLayoutManager(int i10) {
        this.f33085M = 1;
        this.f33089V = false;
        this.f33090W = false;
        this.f33091X = false;
        this.f33092Y = true;
        this.f33093Z = -1;
        this.f33094a0 = Integer.MIN_VALUE;
        this.f33096c0 = null;
        this.f33097d0 = new a();
        this.f33098e0 = new b();
        this.f33099f0 = 2;
        this.f33100g0 = new int[2];
        v1(i10);
        o(null);
        if (this.f33089V) {
            this.f33089V = false;
            F0();
        }
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f33085M = 1;
        this.f33089V = false;
        this.f33090W = false;
        this.f33091X = false;
        this.f33092Y = true;
        this.f33093Z = -1;
        this.f33094a0 = Integer.MIN_VALUE;
        this.f33096c0 = null;
        this.f33097d0 = new a();
        this.f33098e0 = new b();
        this.f33099f0 = 2;
        this.f33100g0 = new int[2];
        RecyclerView.n.c cVarW = RecyclerView.n.W(context, attributeSet, i10, i11);
        v1(cVarW.f33265a);
        boolean z10 = cVarW.f33267c;
        o(null);
        if (z10 != this.f33089V) {
            this.f33089V = z10;
            F0();
        }
        w1(cVarW.f33268d);
    }

    public void p1(RecyclerView.u uVar, RecyclerView.z zVar, a aVar, int i10) {
    }
}
