package com.google.android.flexbox;

import J3.C1366x;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t;
import androidx.recyclerview.widget.x;
import androidx.recyclerview.widget.y;
import androidx.recyclerview.widget.z;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FlexboxLayoutManager extends RecyclerView.n implements Ud.a, RecyclerView.y.b {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final Rect f52635p0 = new Rect();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f52636M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int f52637Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final int f52638T;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f52640V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f52641W;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public RecyclerView.u f52644Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public RecyclerView.z f52645a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public c f52646b0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public z f52648d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public z f52649e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public d f52650f0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final Context f52656l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public View f52657m0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final int f52639U = -1;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public List<Ud.c> f52642X = new ArrayList();

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final com.google.android.flexbox.a f52643Y = new com.google.android.flexbox.a(this);

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final a f52647c0 = new a();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f52651g0 = -1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f52652h0 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f52653i0 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f52654j0 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final SparseArray<View> f52655k0 = new SparseArray<>();

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f52658n0 = -1;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final com.google.android.flexbox.a.C0628a f52659o0 = new com.google.android.flexbox.a.C0628a();

    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f52661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f52662c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f52663d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f52664e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f52665f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f52666g;

        public a() {
        }

        public static void a(a aVar) {
            FlexboxLayoutManager flexboxLayoutManager = FlexboxLayoutManager.this;
            if (flexboxLayoutManager.l() || !flexboxLayoutManager.f52640V) {
                aVar.f52662c = aVar.f52664e ? flexboxLayoutManager.f52648d0.g() : flexboxLayoutManager.f52648d0.k();
            } else {
                aVar.f52662c = aVar.f52664e ? flexboxLayoutManager.f52648d0.g() : flexboxLayoutManager.f33249H - flexboxLayoutManager.f52648d0.k();
            }
        }

        public static void b(a aVar) {
            aVar.f52660a = -1;
            aVar.f52661b = -1;
            aVar.f52662c = Integer.MIN_VALUE;
            aVar.f52665f = false;
            aVar.f52666g = false;
            FlexboxLayoutManager flexboxLayoutManager = FlexboxLayoutManager.this;
            if (flexboxLayoutManager.l()) {
                int i10 = flexboxLayoutManager.f52637Q;
                if (i10 == 0) {
                    aVar.f52664e = flexboxLayoutManager.f52636M == 1;
                    return;
                } else {
                    aVar.f52664e = i10 == 2;
                    return;
                }
            }
            int i11 = flexboxLayoutManager.f52637Q;
            if (i11 == 0) {
                aVar.f52664e = flexboxLayoutManager.f52636M == 3;
            } else {
                aVar.f52664e = i11 == 2;
            }
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("AnchorInfo{mPosition=");
            sb2.append(this.f52660a);
            sb2.append(", mFlexLinePosition=");
            sb2.append(this.f52661b);
            sb2.append(", mCoordinate=");
            sb2.append(this.f52662c);
            sb2.append(", mPerpendicularCoordinate=");
            sb2.append(this.f52663d);
            sb2.append(", mLayoutFromEnd=");
            sb2.append(this.f52664e);
            sb2.append(", mValid=");
            sb2.append(this.f52665f);
            sb2.append(", mAssignedFromSavedState=");
            return I8.a.a(sb2, this.f52666g, '}');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends RecyclerView.o implements Ud.b {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f52668e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f52669f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f52670g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f52671h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f52672j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f52673k;
        public int l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f52674x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public boolean f52675y;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            public final b createFromParcel(Parcel parcel) {
                b bVar = new b(-2, -2);
                bVar.f52668e = 0.0f;
                bVar.f52669f = 1.0f;
                bVar.f52670g = -1;
                bVar.f52671h = -1.0f;
                bVar.l = 16777215;
                bVar.f52674x = 16777215;
                bVar.f52668e = parcel.readFloat();
                bVar.f52669f = parcel.readFloat();
                bVar.f52670g = parcel.readInt();
                bVar.f52671h = parcel.readFloat();
                bVar.f52672j = parcel.readInt();
                bVar.f52673k = parcel.readInt();
                bVar.l = parcel.readInt();
                bVar.f52674x = parcel.readInt();
                bVar.f52675y = parcel.readByte() != 0;
                ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) bVar).leftMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) bVar).rightMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) bVar).topMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) bVar).height = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) bVar).width = parcel.readInt();
                return bVar;
            }

            @Override // android.os.Parcelable.Creator
            public final b[] newArray(int i10) {
                return new b[i10];
            }
        }

        @Override // Ud.b
        public final int A() {
            return this.f52672j;
        }

        @Override // Ud.b
        public final int B() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // Ud.b
        public final void D(int i10) {
            this.f52673k = i10;
        }

        @Override // Ud.b
        public final float E() {
            return this.f52668e;
        }

        @Override // Ud.b
        public final float I() {
            return this.f52671h;
        }

        @Override // Ud.b
        public final boolean K() {
            return this.f52675y;
        }

        @Override // Ud.b
        public final int N() {
            return this.l;
        }

        @Override // Ud.b
        public final void Q(int i10) {
            this.f52672j = i10;
        }

        @Override // Ud.b
        public final int R() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // Ud.b
        public final int T() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // Ud.b
        public final int W() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // Ud.b
        public final int Y() {
            return this.f52673k;
        }

        @Override // Ud.b
        public final int Z() {
            return this.f52674x;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // Ud.b
        public final int e() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // Ud.b
        public final int g() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // Ud.b
        public final int getOrder() {
            return 1;
        }

        @Override // Ud.b
        public final int s() {
            return this.f52670g;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeFloat(this.f52668e);
            parcel.writeFloat(this.f52669f);
            parcel.writeInt(this.f52670g);
            parcel.writeFloat(this.f52671h);
            parcel.writeInt(this.f52672j);
            parcel.writeInt(this.f52673k);
            parcel.writeInt(this.l);
            parcel.writeInt(this.f52674x);
            parcel.writeByte(this.f52675y ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // Ud.b
        public final float y() {
            return this.f52669f;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f52677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f52678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f52679d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f52680e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f52681f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f52682g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f52683h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f52684i;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("LayoutState{mAvailable=");
            sb2.append(this.f52676a);
            sb2.append(", mFlexLinePosition=");
            sb2.append(this.f52678c);
            sb2.append(", mPosition=");
            sb2.append(this.f52679d);
            sb2.append(", mOffset=");
            sb2.append(this.f52680e);
            sb2.append(", mScrollingOffset=");
            sb2.append(this.f52681f);
            sb2.append(", mLastScrollDelta=");
            sb2.append(this.f52682g);
            sb2.append(", mItemDirection=1, mLayoutDirection=");
            return C1366x.d(sb2, this.f52683h, '}');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f52686b;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public final d createFromParcel(Parcel parcel) {
                d dVar = new d();
                dVar.f52685a = parcel.readInt();
                dVar.f52686b = parcel.readInt();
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

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("SavedState{mAnchorPosition=");
            sb2.append(this.f52685a);
            sb2.append(", mAnchorOffset=");
            return C1366x.d(sb2, this.f52686b, '}');
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f52685a);
            parcel.writeInt(this.f52686b);
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.n.c cVarW = RecyclerView.n.W(context, attributeSet, i10, i11);
        int i12 = cVarW.f33265a;
        if (i12 != 0) {
            if (i12 == 1) {
                if (cVarW.f33267c) {
                    k1(3);
                } else {
                    k1(2);
                }
            }
        } else if (cVarW.f33267c) {
            k1(1);
        } else {
            k1(0);
        }
        int i13 = this.f52637Q;
        if (i13 != 1) {
            if (i13 == 0) {
                z0();
                this.f52642X.clear();
                a aVar = this.f52647c0;
                a.b(aVar);
                aVar.f52663d = 0;
            }
            this.f52637Q = 1;
            this.f52648d0 = null;
            this.f52649e0 = null;
            F0();
        }
        if (this.f52638T != 4) {
            z0();
            this.f52642X.clear();
            a aVar2 = this.f52647c0;
            a.b(aVar2);
            aVar2.f52663d = 0;
            this.f52638T = 4;
            F0();
        }
        this.f52656l0 = context;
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

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int A(RecyclerView.z zVar) {
        return U0(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int B(RecyclerView.z zVar) {
        return V0(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int C(RecyclerView.z zVar) {
        return W0(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o F() {
        b bVar = new b(-2, -2);
        bVar.f52668e = 0.0f;
        bVar.f52669f = 1.0f;
        bVar.f52670g = -1;
        bVar.f52671h = -1.0f;
        bVar.l = 16777215;
        bVar.f52674x = 16777215;
        return bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o G(Context context, AttributeSet attributeSet) {
        b bVar = new b(context, attributeSet);
        bVar.f52668e = 0.0f;
        bVar.f52669f = 1.0f;
        bVar.f52670g = -1;
        bVar.f52671h = -1.0f;
        bVar.l = 16777215;
        bVar.f52674x = 16777215;
        return bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int G0(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        if (!l() || this.f52637Q == 0) {
            int iH1 = h1(i10, uVar, zVar);
            this.f52655k0.clear();
            return iH1;
        }
        int iI1 = i1(i10);
        this.f52647c0.f52663d += iI1;
        this.f52649e0.p(-iI1);
        return iI1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void H0(int i10) {
        this.f52651g0 = i10;
        this.f52652h0 = Integer.MIN_VALUE;
        d dVar = this.f52650f0;
        if (dVar != null) {
            dVar.f52685a = -1;
        }
        F0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int I0(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        if (l() || (this.f52637Q == 0 && !l())) {
            int iH1 = h1(i10, uVar, zVar);
            this.f52655k0.clear();
            return iH1;
        }
        int iI1 = i1(i10);
        this.f52647c0.f52663d += iI1;
        this.f52649e0.p(-iI1);
        return iI1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void R0(RecyclerView recyclerView, int i10) {
        t tVar = new t(recyclerView.getContext());
        tVar.f33290a = i10;
        S0(tVar);
    }

    public final int U0(RecyclerView.z zVar) {
        if (J() == 0) {
            return 0;
        }
        int iB = zVar.b();
        X0();
        View viewZ0 = Z0(iB);
        View viewB1 = b1(iB);
        if (zVar.b() == 0 || viewZ0 == null || viewB1 == null) {
            return 0;
        }
        return Math.min(this.f52648d0.l(), this.f52648d0.b(viewB1) - this.f52648d0.e(viewZ0));
    }

    public final int V0(RecyclerView.z zVar) {
        if (J() == 0) {
            return 0;
        }
        int iB = zVar.b();
        View viewZ0 = Z0(iB);
        View viewB1 = b1(iB);
        if (zVar.b() == 0 || viewZ0 == null || viewB1 == null) {
            return 0;
        }
        int iV = RecyclerView.n.V(viewZ0);
        int iV2 = RecyclerView.n.V(viewB1);
        int iAbs = Math.abs(this.f52648d0.b(viewB1) - this.f52648d0.e(viewZ0));
        int[] iArr = this.f52643Y.f52689c;
        int i10 = iArr[iV];
        if (i10 == 0 || i10 == -1) {
            return 0;
        }
        return Math.round((i10 * (iAbs / ((iArr[iV2] - i10) + 1))) + (this.f52648d0.k() - this.f52648d0.e(viewZ0)));
    }

    public final int W0(RecyclerView.z zVar) {
        if (J() != 0) {
            int iB = zVar.b();
            View viewZ0 = Z0(iB);
            View viewB1 = b1(iB);
            if (zVar.b() != 0 && viewZ0 != null && viewB1 != null) {
                View viewD1 = d1(0, J());
                int iV = viewD1 == null ? -1 : RecyclerView.n.V(viewD1);
                View viewD2 = d1(J() - 1, -1);
                return (int) ((Math.abs(this.f52648d0.b(viewB1) - this.f52648d0.e(viewZ0)) / (((viewD2 != null ? RecyclerView.n.V(viewD2) : -1) - iV) + 1)) * zVar.b());
            }
        }
        return 0;
    }

    public final void X0() {
        if (this.f52648d0 != null) {
            return;
        }
        if (l()) {
            if (this.f52637Q == 0) {
                this.f52648d0 = new x(this);
                this.f52649e0 = new y(this);
                return;
            } else {
                this.f52648d0 = new y(this);
                this.f52649e0 = new x(this);
                return;
            }
        }
        if (this.f52637Q == 0) {
            this.f52648d0 = new y(this);
            this.f52649e0 = new x(this);
        } else {
            this.f52648d0 = new x(this);
            this.f52649e0 = new y(this);
        }
    }

    public final int Y0(RecyclerView.u uVar, RecyclerView.z zVar, c cVar) {
        int i10;
        boolean z10;
        int i11;
        int i12;
        int i13;
        int i14;
        Rect rect;
        int i15;
        int i16;
        int i17;
        boolean z11;
        int i18;
        com.google.android.flexbox.a aVar;
        int i19 = cVar.f52681f;
        if (i19 != Integer.MIN_VALUE) {
            int i20 = cVar.f52676a;
            if (i20 < 0) {
                cVar.f52681f = i19 + i20;
            }
            j1(uVar, cVar);
        }
        int i21 = cVar.f52676a;
        boolean zL = l();
        int i22 = i21;
        int i23 = 0;
        while (true) {
            if (i22 <= 0 && !this.f52646b0.f52677b) {
                break;
            }
            List<Ud.c> list = this.f52642X;
            int i24 = cVar.f52679d;
            if (i24 < 0 || i24 >= zVar.b() || (i10 = cVar.f52678c) < 0 || i10 >= list.size()) {
                break;
            }
            Ud.c cVar2 = this.f52642X.get(cVar.f52678c);
            cVar.f52679d = cVar2.f22640o;
            boolean zL2 = l();
            a aVar2 = this.f52647c0;
            com.google.android.flexbox.a aVar3 = this.f52643Y;
            Rect rect2 = f52635p0;
            if (zL2) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i25 = this.f33249H;
                int i26 = cVar.f52680e;
                if (cVar.f52683h == -1) {
                    i26 -= cVar2.f22633g;
                }
                int i27 = i26;
                int i28 = cVar.f52679d;
                float f10 = aVar2.f52663d;
                float f11 = paddingLeft - f10;
                float measuredWidth = (i25 - paddingRight) - f10;
                float fMax = Math.max(0.0f, 0.0f);
                int i29 = cVar2.f22634h;
                int i30 = i28;
                int i31 = 0;
                while (i30 < i28 + i29) {
                    int i32 = i28;
                    View viewD = d(i30);
                    if (viewD == null) {
                        i18 = i31;
                        i29 = i29;
                        aVar = aVar3;
                        rect2 = rect2;
                        i30 = i30;
                    } else {
                        if (cVar.f52683h == 1) {
                            q(rect2, viewD);
                            m(viewD);
                        } else {
                            q(rect2, viewD);
                            n(viewD, i31, false);
                            i31++;
                        }
                        float f12 = measuredWidth;
                        long j10 = aVar3.f52690d[i30];
                        int i33 = (int) j10;
                        int i34 = (int) (j10 >> 32);
                        b bVar = (b) viewD.getLayoutParams();
                        if (l1(viewD, i33, i34, bVar)) {
                            viewD.measure(i33, i34);
                        }
                        float f13 = f11 + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((RecyclerView.o) viewD.getLayoutParams()).f33270b.left;
                        float f14 = f12 - (((ViewGroup.MarginLayoutParams) bVar).rightMargin + ((RecyclerView.o) viewD.getLayoutParams()).f33270b.right);
                        int i35 = i27 + ((RecyclerView.o) viewD.getLayoutParams()).f33270b.top;
                        i18 = i31;
                        if (this.f52640V) {
                            aVar = aVar3;
                            this.f52643Y.o(viewD, cVar2, Math.round(f14) - viewD.getMeasuredWidth(), i35, Math.round(f14), viewD.getMeasuredHeight() + i35);
                        } else {
                            aVar = aVar3;
                            this.f52643Y.o(viewD, cVar2, Math.round(f13), i35, viewD.getMeasuredWidth() + Math.round(f13), viewD.getMeasuredHeight() + i35);
                        }
                        float measuredWidth2 = viewD.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) bVar).rightMargin + ((RecyclerView.o) viewD.getLayoutParams()).f33270b.right + fMax + f13;
                        measuredWidth = f14 - (((viewD.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) bVar).leftMargin) + ((RecyclerView.o) viewD.getLayoutParams()).f33270b.left) + fMax);
                        f11 = measuredWidth2;
                    }
                    i30++;
                    aVar3 = aVar;
                    i31 = i18;
                    zL = zL;
                    i28 = i32;
                    i29 = i29;
                    rect2 = rect2;
                }
                z10 = zL;
                cVar.f52678c += this.f52646b0.f52683h;
                i13 = cVar2.f22633g;
            } else {
                z10 = zL;
                com.google.android.flexbox.a aVar4 = aVar3;
                Rect rect3 = rect2;
                boolean z12 = true;
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int i36 = this.f33250L;
                int i37 = cVar.f52680e;
                if (cVar.f52683h == -1) {
                    int i38 = cVar2.f22633g;
                    i12 = i37 + i38;
                    i11 = i37 - i38;
                } else {
                    i11 = i37;
                    i12 = i11;
                }
                int i39 = cVar.f52679d;
                float f15 = aVar2.f52663d;
                float f16 = paddingTop - f15;
                float f17 = (i36 - paddingBottom) - f15;
                float fMax2 = Math.max(0.0f, 0.0f);
                int i40 = cVar2.f22634h;
                float measuredHeight = f17;
                int i41 = i39;
                float measuredHeight2 = f16;
                int i42 = 0;
                while (i41 < i39 + i40) {
                    float f18 = measuredHeight;
                    View viewD2 = d(i41);
                    if (viewD2 == null) {
                        Rect rect4 = rect3;
                        z11 = z12;
                        rect = rect4;
                        i14 = i11;
                        i15 = i40;
                        i17 = i39;
                        i16 = i41;
                        measuredHeight = f18;
                    } else {
                        i14 = i11;
                        long j11 = aVar4.f52690d[i41];
                        int i43 = (int) j11;
                        int i44 = (int) (j11 >> 32);
                        b bVar2 = (b) viewD2.getLayoutParams();
                        if (l1(viewD2, i43, i44, bVar2)) {
                            viewD2.measure(i43, i44);
                        }
                        float f19 = measuredHeight2 + ((ViewGroup.MarginLayoutParams) bVar2).topMargin + ((RecyclerView.o) viewD2.getLayoutParams()).f33270b.top;
                        float f20 = f18 - (((ViewGroup.MarginLayoutParams) bVar2).rightMargin + ((RecyclerView.o) viewD2.getLayoutParams()).f33270b.bottom);
                        if (cVar.f52683h == 1) {
                            rect = rect3;
                            q(rect, viewD2);
                            m(viewD2);
                        } else {
                            rect = rect3;
                            q(rect, viewD2);
                            n(viewD2, i42, false);
                            i42++;
                        }
                        int i45 = i14 + ((RecyclerView.o) viewD2.getLayoutParams()).f33270b.left;
                        int i46 = i12 - ((RecyclerView.o) viewD2.getLayoutParams()).f33270b.right;
                        int i47 = i39;
                        boolean z13 = this.f52640V;
                        if (!z13) {
                            i15 = i40;
                            i16 = i41;
                            i17 = i47;
                            z11 = true;
                            if (this.f52641W) {
                                this.f52643Y.p(viewD2, cVar2, z13, i45, Math.round(f20) - viewD2.getMeasuredHeight(), viewD2.getMeasuredWidth() + i45, Math.round(f20));
                            } else {
                                this.f52643Y.p(viewD2, cVar2, z13, i45, Math.round(f19), viewD2.getMeasuredWidth() + i45, viewD2.getMeasuredHeight() + Math.round(f19));
                            }
                        } else if (this.f52641W) {
                            z11 = true;
                            i15 = i40;
                            i17 = i47;
                            i16 = i41;
                            this.f52643Y.p(viewD2, cVar2, z13, i46 - viewD2.getMeasuredWidth(), Math.round(f20) - viewD2.getMeasuredHeight(), i46, Math.round(f20));
                        } else {
                            i15 = i40;
                            i16 = i41;
                            i17 = i47;
                            z11 = true;
                            this.f52643Y.p(viewD2, cVar2, z13, i46 - viewD2.getMeasuredWidth(), Math.round(f19), i46, viewD2.getMeasuredHeight() + Math.round(f19));
                        }
                        measuredHeight2 = viewD2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) bVar2).topMargin + ((RecyclerView.o) viewD2.getLayoutParams()).f33270b.bottom + fMax2 + f19;
                        measuredHeight = f20 - (((viewD2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin) + ((RecyclerView.o) viewD2.getLayoutParams()).f33270b.top) + fMax2);
                    }
                    i41 = i16 + 1;
                    boolean z14 = z11;
                    rect3 = rect;
                    z12 = z14;
                    aVar4 = aVar4;
                    i11 = i14;
                    i39 = i17;
                    i40 = i15;
                }
                cVar.f52678c += this.f52646b0.f52683h;
                i13 = cVar2.f22633g;
            }
            i23 += i13;
            if (z10 || !this.f52640V) {
                cVar.f52680e += cVar2.f22633g * cVar.f52683h;
            } else {
                cVar.f52680e -= cVar2.f22633g * cVar.f52683h;
            }
            i22 -= cVar2.f22633g;
            i21 = i21;
            zL = z10;
        }
        int i48 = i21;
        int i49 = cVar.f52676a - i23;
        cVar.f52676a = i49;
        int i50 = cVar.f52681f;
        if (i50 != Integer.MIN_VALUE) {
            int i51 = i50 + i23;
            cVar.f52681f = i51;
            if (i49 < 0) {
                cVar.f52681f = i51 + i49;
            }
            j1(uVar, cVar);
        }
        return i48 - cVar.f52676a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean Z() {
        return true;
    }

    public final View Z0(int i10) {
        View viewE1 = e1(0, J(), i10);
        if (viewE1 == null) {
            return null;
        }
        int i11 = this.f52643Y.f52689c[RecyclerView.n.V(viewE1)];
        if (i11 == -1) {
            return null;
        }
        return a1(viewE1, this.f52642X.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y.b
    public final PointF a(int i10) {
        View viewI;
        if (J() == 0 || (viewI = I(0)) == null) {
            return null;
        }
        int i11 = i10 < RecyclerView.n.V(viewI) ? -1 : 1;
        return l() ? new PointF(0.0f, i11) : new PointF(i11, 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    public final View a1(View view, Ud.c cVar) {
        boolean zL = l();
        int i10 = cVar.f22634h;
        for (int i11 = 1; i11 < i10; i11++) {
            View viewI = I(i11);
            if (viewI != null && viewI.getVisibility() != 8) {
                if (!this.f52640V || zL) {
                    if (this.f52648d0.e(view) > this.f52648d0.e(viewI)) {
                        view = viewI;
                    }
                } else if (this.f52648d0.b(view) < this.f52648d0.b(viewI)) {
                    view = viewI;
                }
            }
        }
        return view;
    }

    @Override // Ud.a
    public final void b(View view, int i10, int i11, Ud.c cVar) {
        q(f52635p0, view);
        if (l()) {
            int i12 = ((RecyclerView.o) view.getLayoutParams()).f33270b.left + ((RecyclerView.o) view.getLayoutParams()).f33270b.right;
            cVar.f22631e += i12;
            cVar.f22632f += i12;
        } else {
            int i13 = ((RecyclerView.o) view.getLayoutParams()).f33270b.top + ((RecyclerView.o) view.getLayoutParams()).f33270b.bottom;
            cVar.f22631e += i13;
            cVar.f22632f += i13;
        }
    }

    public final View b1(int i10) {
        View viewE1 = e1(J() - 1, -1, i10);
        if (viewE1 == null) {
            return null;
        }
        return c1(viewE1, this.f52642X.get(this.f52643Y.f52689c[RecyclerView.n.V(viewE1)]));
    }

    @Override // Ud.a
    public final int c(int i10, int i11, int i12) {
        return RecyclerView.n.K(r(), this.f33249H, this.f33261x, i11, i12);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    public final View c1(View view, Ud.c cVar) {
        boolean zL = l();
        int iJ = (J() - cVar.f22634h) - 1;
        for (int iJ2 = J() - 2; iJ2 > iJ; iJ2--) {
            View viewI = I(iJ2);
            if (viewI != null && viewI.getVisibility() != 8) {
                if (!this.f52640V || zL) {
                    if (this.f52648d0.b(view) < this.f52648d0.b(viewI)) {
                        view = viewI;
                    }
                } else if (this.f52648d0.e(view) > this.f52648d0.e(viewI)) {
                    view = viewI;
                }
            }
        }
        return view;
    }

    @Override // Ud.a
    public final View d(int i10) {
        View view = this.f52655k0.get(i10);
        return view != null ? view : this.f52644Z.e(i10);
    }

    public final View d1(int i10, int i11) {
        int i12 = i11 > i10 ? 1 : -1;
        while (i10 != i11) {
            View viewI = I(i10);
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int paddingRight = this.f33249H - getPaddingRight();
            int paddingBottom = this.f33250L - getPaddingBottom();
            int iO = RecyclerView.n.O(viewI) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.o) viewI.getLayoutParams())).leftMargin;
            int iS = RecyclerView.n.S(viewI) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.o) viewI.getLayoutParams())).topMargin;
            int iR = RecyclerView.n.R(viewI) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.o) viewI.getLayoutParams())).rightMargin;
            int iM = RecyclerView.n.M(viewI) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.o) viewI.getLayoutParams())).bottomMargin;
            boolean z10 = iO >= paddingRight || iR >= paddingLeft;
            boolean z11 = iS >= paddingBottom || iM >= paddingTop;
            if (z10 && z11) {
                return viewI;
            }
            i10 += i12;
        }
        return null;
    }

    @Override // Ud.a
    public final int e(int i10, int i11, int i12) {
        return RecyclerView.n.K(s(), this.f33250L, this.f33262y, i11, i12);
    }

    public final View e1(int i10, int i11, int i12) {
        int iV;
        X0();
        if (this.f52646b0 == null) {
            c cVar = new c();
            cVar.f52683h = 1;
            this.f52646b0 = cVar;
        }
        int iK = this.f52648d0.k();
        int iG = this.f52648d0.g();
        int i13 = i11 <= i10 ? -1 : 1;
        View view = null;
        View view2 = null;
        while (i10 != i11) {
            View viewI = I(i10);
            if (viewI != null && (iV = RecyclerView.n.V(viewI)) >= 0 && iV < i12) {
                if (((RecyclerView.o) viewI.getLayoutParams()).f33269a.j()) {
                    if (view2 == null) {
                        view2 = viewI;
                    }
                } else {
                    if (this.f52648d0.e(viewI) >= iK && this.f52648d0.b(viewI) <= iG) {
                        return viewI;
                    }
                    if (view == null) {
                        view = viewI;
                    }
                }
            }
            i10 += i13;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void f0(RecyclerView.f fVar) {
        z0();
    }

    public final int f1(int i10, RecyclerView.u uVar, RecyclerView.z zVar, boolean z10) {
        int iH1;
        int iG;
        if (l() || !this.f52640V) {
            int iG2 = this.f52648d0.g() - i10;
            if (iG2 <= 0) {
                return 0;
            }
            iH1 = -h1(-iG2, uVar, zVar);
        } else {
            int iK = i10 - this.f52648d0.k();
            if (iK <= 0) {
                return 0;
            }
            iH1 = h1(iK, uVar, zVar);
        }
        int i11 = i10 + iH1;
        if (!z10 || (iG = this.f52648d0.g() - i11) <= 0) {
            return iH1;
        }
        this.f52648d0.p(iG);
        return iG + iH1;
    }

    @Override // Ud.a
    public final void g(View view, int i10) {
        this.f52655k0.put(i10, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void g0(RecyclerView recyclerView) {
        this.f52657m0 = (View) recyclerView.getParent();
    }

    public final int g1(int i10, RecyclerView.u uVar, RecyclerView.z zVar, boolean z10) {
        int iH1;
        int iK;
        if (l() || !this.f52640V) {
            int iK2 = i10 - this.f52648d0.k();
            if (iK2 <= 0) {
                return 0;
            }
            iH1 = -h1(iK2, uVar, zVar);
        } else {
            int iG = this.f52648d0.g() - i10;
            if (iG <= 0) {
                return 0;
            }
            iH1 = h1(-iG, uVar, zVar);
        }
        int i11 = i10 + iH1;
        if (!z10 || (iK = i11 - this.f52648d0.k()) <= 0) {
            return iH1;
        }
        this.f52648d0.p(-iK);
        return iH1 - iK;
    }

    @Override // Ud.a
    public final int getAlignContent() {
        return 5;
    }

    @Override // Ud.a
    public final int getAlignItems() {
        return this.f52638T;
    }

    @Override // Ud.a
    public final int getFlexDirection() {
        return this.f52636M;
    }

    @Override // Ud.a
    public final int getFlexItemCount() {
        return this.f52645a0.b();
    }

    @Override // Ud.a
    public final List<Ud.c> getFlexLinesInternal() {
        return this.f52642X;
    }

    @Override // Ud.a
    public final int getFlexWrap() {
        return this.f52637Q;
    }

    @Override // Ud.a
    public final int getLargestMainSize() {
        if (this.f52642X.size() == 0) {
            return 0;
        }
        int size = this.f52642X.size();
        int iMax = Integer.MIN_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            iMax = Math.max(iMax, this.f52642X.get(i10).f22631e);
        }
        return iMax;
    }

    @Override // Ud.a
    public final int getMaxLine() {
        return this.f52639U;
    }

    @Override // Ud.a
    public final int getSumOfCrossSize() {
        int size = this.f52642X.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += this.f52642X.get(i11).f22633g;
        }
        return i10;
    }

    @Override // Ud.a
    public final int h(View view) {
        return l() ? ((RecyclerView.o) view.getLayoutParams()).f33270b.top + ((RecyclerView.o) view.getLayoutParams()).f33270b.bottom : ((RecyclerView.o) view.getLayoutParams()).f33270b.left + ((RecyclerView.o) view.getLayoutParams()).f33270b.right;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x01ed  */
    public final int h1(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        int i11;
        if (J() != 0 && i10 != 0) {
            X0();
            this.f52646b0.f52684i = true;
            boolean z10 = !l() && this.f52640V;
            int i12 = (!z10 ? i10 > 0 : i10 < 0) ? -1 : 1;
            int iAbs = Math.abs(i10);
            this.f52646b0.f52683h = i12;
            boolean zL = l();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f33249H, this.f33261x);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.f33250L, this.f33262y);
            boolean z11 = !zL && this.f52640V;
            com.google.android.flexbox.a aVar = this.f52643Y;
            if (i12 == 1) {
                View viewI = I(J() - 1);
                if (viewI != null) {
                    this.f52646b0.f52680e = this.f52648d0.b(viewI);
                    int iV = RecyclerView.n.V(viewI);
                    View viewC1 = c1(viewI, this.f52642X.get(aVar.f52689c[iV]));
                    c cVar = this.f52646b0;
                    cVar.getClass();
                    int i13 = iV + 1;
                    cVar.f52679d = i13;
                    int[] iArr = aVar.f52689c;
                    if (iArr.length <= i13) {
                        cVar.f52678c = -1;
                    } else {
                        cVar.f52678c = iArr[i13];
                    }
                    if (z11) {
                        cVar.f52680e = this.f52648d0.e(viewC1);
                        this.f52646b0.f52681f = this.f52648d0.k() + (-this.f52648d0.e(viewC1));
                        c cVar2 = this.f52646b0;
                        cVar2.f52681f = Math.max(cVar2.f52681f, 0);
                    } else {
                        cVar.f52680e = this.f52648d0.b(viewC1);
                        this.f52646b0.f52681f = this.f52648d0.b(viewC1) - this.f52648d0.g();
                    }
                    int i14 = this.f52646b0.f52678c;
                    if ((i14 == -1 || i14 > this.f52642X.size() - 1) && this.f52646b0.f52679d <= this.f52645a0.b()) {
                        c cVar3 = this.f52646b0;
                        int i15 = iAbs - cVar3.f52681f;
                        com.google.android.flexbox.a.C0628a c0628a = this.f52659o0;
                        c0628a.f52692a = null;
                        c0628a.f52693b = 0;
                        if (i15 > 0) {
                            if (zL) {
                                this.f52643Y.b(c0628a, iMakeMeasureSpec, iMakeMeasureSpec2, i15, cVar3.f52679d, -1, this.f52642X);
                            } else {
                                this.f52643Y.b(c0628a, iMakeMeasureSpec2, iMakeMeasureSpec, i15, cVar3.f52679d, -1, this.f52642X);
                                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                                iMakeMeasureSpec = iMakeMeasureSpec;
                            }
                            aVar.h(iMakeMeasureSpec, iMakeMeasureSpec2, this.f52646b0.f52679d);
                            aVar.u(this.f52646b0.f52679d);
                        }
                    }
                    c cVar4 = this.f52646b0;
                    cVar4.f52676a = iAbs - cVar4.f52681f;
                }
            } else {
                View viewI2 = I(0);
                if (viewI2 != null) {
                    this.f52646b0.f52680e = this.f52648d0.e(viewI2);
                    int iV2 = RecyclerView.n.V(viewI2);
                    View viewA1 = a1(viewI2, this.f52642X.get(aVar.f52689c[iV2]));
                    c cVar5 = this.f52646b0;
                    cVar5.getClass();
                    int i16 = aVar.f52689c[iV2];
                    if (i16 == -1) {
                        i16 = 0;
                    }
                    if (i16 > 0) {
                        this.f52646b0.f52679d = iV2 - this.f52642X.get(i16 - 1).f22634h;
                    } else {
                        cVar5.f52679d = -1;
                    }
                    c cVar6 = this.f52646b0;
                    cVar6.f52678c = i16 > 0 ? i16 - 1 : 0;
                    if (z11) {
                        cVar6.f52680e = this.f52648d0.b(viewA1);
                        this.f52646b0.f52681f = this.f52648d0.b(viewA1) - this.f52648d0.g();
                        c cVar7 = this.f52646b0;
                        cVar7.f52681f = Math.max(cVar7.f52681f, 0);
                    } else {
                        cVar6.f52680e = this.f52648d0.e(viewA1);
                        this.f52646b0.f52681f = this.f52648d0.k() + (-this.f52648d0.e(viewA1));
                    }
                    c cVar8 = this.f52646b0;
                    cVar8.f52676a = iAbs - cVar8.f52681f;
                }
            }
            c cVar9 = this.f52646b0;
            int iY0 = Y0(uVar, zVar, cVar9) + cVar9.f52681f;
            if (iY0 >= 0) {
                if (z10) {
                    if (iAbs > iY0) {
                        i11 = (-i12) * iY0;
                    } else {
                        i11 = i10;
                    }
                } else if (iAbs > iY0) {
                    i11 = i12 * iY0;
                } else {
                    i11 = i10;
                }
                this.f52648d0.p(-i11);
                this.f52646b0.f52682g = i11;
                return i11;
            }
        }
        return 0;
    }

    public final int i1(int i10) {
        if (J() == 0 || i10 == 0) {
            return 0;
        }
        X0();
        boolean zL = l();
        View view = this.f52657m0;
        int width = zL ? view.getWidth() : view.getHeight();
        int i11 = zL ? this.f33249H : this.f33250L;
        int iU = U();
        a aVar = this.f52647c0;
        if (iU == 1) {
            int iAbs = Math.abs(i10);
            if (i10 < 0) {
                return -Math.min((i11 + aVar.f52663d) - width, iAbs);
            }
            int i12 = aVar.f52663d;
            if (i12 + i10 > 0) {
                return -i12;
            }
        } else {
            if (i10 > 0) {
                return Math.min((i11 - aVar.f52663d) - width, i10);
            }
            int i13 = aVar.f52663d;
            if (i13 + i10 < 0) {
                return -i13;
            }
        }
        return i10;
    }

    @Override // Ud.a
    public final View j(int i10) {
        return d(i10);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:78:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0103 A[SYNTHETIC] */
    public final void j1(RecyclerView.u uVar, c cVar) {
        int iJ;
        int i10;
        int iJ2;
        int i11;
        View viewI;
        int i12;
        if (cVar.f52684i) {
            int i13 = cVar.f52683h;
            int i14 = -1;
            com.google.android.flexbox.a aVar = this.f52643Y;
            if (i13 == -1) {
                if (cVar.f52681f < 0 || (iJ2 = J()) == 0 || (viewI = I((i11 = iJ2 - 1))) == null || (i12 = aVar.f52689c[RecyclerView.n.V(viewI)]) == -1) {
                    return;
                }
                Ud.c cVar2 = this.f52642X.get(i12);
                for (int i15 = i11; i15 >= 0; i15--) {
                    View viewI2 = I(i15);
                    if (viewI2 != null) {
                        int i16 = cVar.f52681f;
                        if (!l() && this.f52640V) {
                            if (this.f52648d0.b(viewI2) > i16) {
                                break;
                            }
                            if (cVar2.f22640o != RecyclerView.n.V(viewI2)) {
                                continue;
                            } else if (i12 <= 0) {
                                iJ2 = i15;
                                break;
                            } else {
                                i12 += cVar.f52683h;
                                cVar2 = this.f52642X.get(i12);
                                iJ2 = i15;
                            }
                        } else {
                            if (this.f52648d0.e(viewI2) < this.f52648d0.f() - i16) {
                                break;
                            }
                            if (cVar2.f22640o != RecyclerView.n.V(viewI2)) {
                                continue;
                            } else if (i12 <= 0) {
                                iJ2 = i15;
                                break;
                            } else {
                                i12 += cVar.f52683h;
                                cVar2 = this.f52642X.get(i12);
                                iJ2 = i15;
                            }
                        }
                    }
                }
                while (i11 >= iJ2) {
                    C0(i11, uVar);
                    i11--;
                }
                return;
            }
            if (cVar.f52681f >= 0 && (iJ = J()) != 0) {
                View viewI3 = I(0);
                if (viewI3 == null || (i10 = aVar.f52689c[RecyclerView.n.V(viewI3)]) == -1) {
                    return;
                }
                Ud.c cVar3 = this.f52642X.get(i10);
                for (int i17 = 0; i17 < iJ; i17++) {
                    View viewI4 = I(i17);
                    if (viewI4 != null) {
                        int i18 = cVar.f52681f;
                        if (!l() && this.f52640V) {
                            if (this.f52648d0.f() - this.f52648d0.e(viewI4) > i18) {
                                break;
                            }
                            if (cVar3.f22641p != RecyclerView.n.V(viewI4)) {
                                continue;
                            } else if (i10 >= this.f52642X.size() - 1) {
                                i14 = i17;
                                break;
                            } else {
                                i10 += cVar.f52683h;
                                cVar3 = this.f52642X.get(i10);
                                i14 = i17;
                            }
                        } else {
                            if (this.f52648d0.b(viewI4) > i18) {
                                break;
                            }
                            if (cVar3.f22641p != RecyclerView.n.V(viewI4)) {
                                continue;
                            } else if (i10 >= this.f52642X.size() - 1) {
                                i14 = i17;
                                break;
                            } else {
                                i10 += cVar.f52683h;
                                cVar3 = this.f52642X.get(i10);
                                i14 = i17;
                            }
                        }
                    }
                }
                while (i14 >= 0) {
                    C0(i14, uVar);
                    i14--;
                }
            }
        }
    }

    @Override // Ud.a
    public final int k(View view, int i10, int i11) {
        return l() ? ((RecyclerView.o) view.getLayoutParams()).f33270b.left + ((RecyclerView.o) view.getLayoutParams()).f33270b.right : ((RecyclerView.o) view.getLayoutParams()).f33270b.top + ((RecyclerView.o) view.getLayoutParams()).f33270b.bottom;
    }

    public final void k1(int i10) {
        if (this.f52636M != i10) {
            z0();
            this.f52636M = i10;
            this.f52648d0 = null;
            this.f52649e0 = null;
            this.f52642X.clear();
            a aVar = this.f52647c0;
            a.b(aVar);
            aVar.f52663d = 0;
            F0();
        }
    }

    @Override // Ud.a
    public final boolean l() {
        int i10 = this.f52636M;
        return i10 == 0 || i10 == 1;
    }

    public final boolean l1(View view, int i10, int i11, b bVar) {
        return (!view.isLayoutRequested() && this.f33258h && a0(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) bVar).width) && a0(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) bVar).height)) ? false : true;
    }

    public final void m1(int i10) {
        View viewD1 = d1(J() - 1, -1);
        if (i10 >= (viewD1 != null ? RecyclerView.n.V(viewD1) : -1)) {
            return;
        }
        int iJ = J();
        com.google.android.flexbox.a aVar = this.f52643Y;
        aVar.j(iJ);
        aVar.k(iJ);
        aVar.i(iJ);
        if (i10 >= aVar.f52689c.length) {
            return;
        }
        this.f52658n0 = i10;
        View viewI = I(0);
        if (viewI == null) {
            return;
        }
        this.f52651g0 = RecyclerView.n.V(viewI);
        if (l() || !this.f52640V) {
            this.f52652h0 = this.f52648d0.e(viewI) - this.f52648d0.k();
        } else {
            this.f52652h0 = this.f52648d0.h() + this.f52648d0.b(viewI);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void n0(int i10, int i11) {
        m1(i10);
    }

    public final void n1(a aVar, boolean z10, boolean z11) {
        int i10;
        if (z11) {
            int i11 = l() ? this.f33262y : this.f33261x;
            this.f52646b0.f52677b = i11 == 0 || i11 == Integer.MIN_VALUE;
        } else {
            this.f52646b0.f52677b = false;
        }
        if (l() || !this.f52640V) {
            this.f52646b0.f52676a = this.f52648d0.g() - aVar.f52662c;
        } else {
            this.f52646b0.f52676a = aVar.f52662c - getPaddingRight();
        }
        c cVar = this.f52646b0;
        cVar.f52679d = aVar.f52660a;
        cVar.f52683h = 1;
        cVar.f52680e = aVar.f52662c;
        cVar.f52681f = Integer.MIN_VALUE;
        cVar.f52678c = aVar.f52661b;
        if (!z10 || this.f52642X.size() <= 1 || (i10 = aVar.f52661b) < 0 || i10 >= this.f52642X.size() - 1) {
            return;
        }
        Ud.c cVar2 = this.f52642X.get(aVar.f52661b);
        c cVar3 = this.f52646b0;
        cVar3.f52678c++;
        cVar3.f52679d += cVar2.f22634h;
    }

    public final void o1(a aVar, boolean z10, boolean z11) {
        if (z11) {
            int i10 = l() ? this.f33262y : this.f33261x;
            this.f52646b0.f52677b = i10 == 0 || i10 == Integer.MIN_VALUE;
        } else {
            this.f52646b0.f52677b = false;
        }
        if (l() || !this.f52640V) {
            this.f52646b0.f52676a = aVar.f52662c - this.f52648d0.k();
        } else {
            this.f52646b0.f52676a = (this.f52657m0.getWidth() - aVar.f52662c) - this.f52648d0.k();
        }
        c cVar = this.f52646b0;
        cVar.f52679d = aVar.f52660a;
        cVar.f52683h = -1;
        cVar.f52680e = aVar.f52662c;
        cVar.f52681f = Integer.MIN_VALUE;
        int i11 = aVar.f52661b;
        cVar.f52678c = i11;
        if (!z10 || i11 <= 0) {
            return;
        }
        int size = this.f52642X.size();
        int i12 = aVar.f52661b;
        if (size > i12) {
            Ud.c cVar2 = this.f52642X.get(i12);
            c cVar3 = this.f52646b0;
            cVar3.f52678c--;
            cVar3.f52679d -= cVar2.f22634h;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void p0(int i10, int i11) {
        m1(Math.min(i10, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void q0(int i10, int i11) {
        m1(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean r() {
        if (this.f52637Q == 0) {
            return l();
        }
        if (!l()) {
            return true;
        }
        int i10 = this.f33249H;
        View view = this.f52657m0;
        return i10 > (view != null ? view.getWidth() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void r0(int i10) {
        m1(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean s() {
        if (this.f52637Q == 0) {
            return !l();
        }
        if (!l()) {
            int i10 = this.f33250L;
            View view = this.f52657m0;
            if (i10 <= (view != null ? view.getHeight() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void s0(RecyclerView recyclerView, int i10, int i11) {
        m1(i10);
        m1(i10);
    }

    @Override // Ud.a
    public final void setFlexLines(List<Ud.c> list) {
        this.f52642X = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean t(RecyclerView.o oVar) {
        return oVar instanceof b;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0192  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:113:0x01af  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:118:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:119:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:130:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:131:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:135:0x0213  */
    /* JADX WARN: Code duplicated, block: B:139:0x0219  */
    /* JADX WARN: Code duplicated, block: B:142:0x0226  */
    /* JADX WARN: Code duplicated, block: B:143:0x0233  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:79:0x0106  */
    /* JADX WARN: Code duplicated, block: B:80:0x010b  */
    /* JADX WARN: Code duplicated, block: B:82:0x011a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0126  */
    /* JADX WARN: Code duplicated, block: B:85:0x0135  */
    /* JADX WARN: Code duplicated, block: B:86:0x0141  */
    /* JADX WARN: Code duplicated, block: B:88:0x0145  */
    /* JADX WARN: Code duplicated, block: B:89:0x0153  */
    /* JADX WARN: Code duplicated, block: B:91:0x015d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0171  */
    /* JADX WARN: Code duplicated, block: B:98:0x0173  */
    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void t0(RecyclerView.u uVar, RecyclerView.z zVar) {
        View viewZ0;
        FlexboxLayoutManager flexboxLayoutManager;
        z zVar2;
        int iV;
        int i10;
        int size;
        int i11;
        int i12;
        View viewE;
        View viewI;
        boolean z10;
        int iE;
        boolean z11;
        int i13;
        int i14;
        int i15;
        int i16;
        this.f52644Z = uVar;
        this.f52645a0 = zVar;
        int iB = zVar.b();
        if (iB == 0 && zVar.f33309g) {
            return;
        }
        int iU = U();
        int i17 = this.f52636M;
        if (i17 == 0) {
            this.f52640V = iU == 1;
            this.f52641W = this.f52637Q == 2;
        } else if (i17 == 1) {
            this.f52640V = iU != 1;
            this.f52641W = this.f52637Q == 2;
        } else if (i17 == 2) {
            boolean z12 = iU == 1;
            this.f52640V = z12;
            if (this.f52637Q == 2) {
                this.f52640V = !z12;
            }
            this.f52641W = false;
        } else if (i17 != 3) {
            this.f52640V = false;
            this.f52641W = false;
        } else {
            boolean z13 = iU == 1;
            this.f52640V = z13;
            if (this.f52637Q == 2) {
                this.f52640V = !z13;
            }
            this.f52641W = true;
        }
        X0();
        if (this.f52646b0 == null) {
            c cVar = new c();
            cVar.f52683h = 1;
            this.f52646b0 = cVar;
        }
        com.google.android.flexbox.a aVar = this.f52643Y;
        aVar.j(iB);
        aVar.k(iB);
        aVar.i(iB);
        this.f52646b0.f52684i = false;
        d dVar = this.f52650f0;
        if (dVar != null && (i16 = dVar.f52685a) >= 0 && i16 < iB) {
            this.f52651g0 = i16;
        }
        a aVar2 = this.f52647c0;
        if (!aVar2.f52665f || this.f52651g0 != -1 || dVar != null) {
            a.b(aVar2);
            d dVar2 = this.f52650f0;
            if (zVar.f33309g || (i12 = this.f52651g0) == -1) {
                if (J() != 0) {
                    if (aVar2.f52664e) {
                        viewZ0 = b1(zVar.b());
                    } else {
                        viewZ0 = Z0(zVar.b());
                    }
                    if (viewZ0 != null) {
                        flexboxLayoutManager = FlexboxLayoutManager.this;
                        if (flexboxLayoutManager.f52637Q == 0) {
                            zVar2 = flexboxLayoutManager.f52649e0;
                        } else {
                            zVar2 = flexboxLayoutManager.f52648d0;
                        }
                        if (flexboxLayoutManager.l() && flexboxLayoutManager.f52640V) {
                            if (aVar2.f52664e) {
                                aVar2.f52662c = zVar2.m() + zVar2.e(viewZ0);
                            } else {
                                aVar2.f52662c = zVar2.b(viewZ0);
                            }
                        } else if (aVar2.f52664e) {
                            aVar2.f52662c = zVar2.m() + zVar2.b(viewZ0);
                        } else {
                            aVar2.f52662c = zVar2.e(viewZ0);
                        }
                        iV = RecyclerView.n.V(viewZ0);
                        aVar2.f52660a = iV;
                        aVar2.f52666g = false;
                        int[] iArr = flexboxLayoutManager.f52643Y.f52689c;
                        if (iV == -1) {
                            iV = 0;
                        }
                        i10 = iArr[iV];
                        if (i10 == -1) {
                            i10 = 0;
                        }
                        aVar2.f52661b = i10;
                        size = flexboxLayoutManager.f52642X.size();
                        i11 = aVar2.f52661b;
                        if (size > i11) {
                            aVar2.f52660a = flexboxLayoutManager.f52642X.get(i11).f22640o;
                        }
                    } else {
                        a.a(aVar2);
                        aVar2.f52660a = 0;
                        aVar2.f52661b = 0;
                    }
                } else {
                    a.a(aVar2);
                    aVar2.f52660a = 0;
                    aVar2.f52661b = 0;
                }
            } else if (i12 < 0 || i12 >= zVar.b()) {
                this.f52651g0 = -1;
                this.f52652h0 = Integer.MIN_VALUE;
                if (J() != 0) {
                    if (aVar2.f52664e) {
                        viewZ0 = b1(zVar.b());
                    } else {
                        viewZ0 = Z0(zVar.b());
                    }
                    if (viewZ0 != null) {
                        flexboxLayoutManager = FlexboxLayoutManager.this;
                        if (flexboxLayoutManager.f52637Q == 0) {
                            zVar2 = flexboxLayoutManager.f52649e0;
                        } else {
                            zVar2 = flexboxLayoutManager.f52648d0;
                        }
                        if (flexboxLayoutManager.l()) {
                            if (aVar2.f52664e) {
                                aVar2.f52662c = zVar2.m() + zVar2.b(viewZ0);
                            } else {
                                aVar2.f52662c = zVar2.e(viewZ0);
                            }
                        } else if (aVar2.f52664e) {
                            aVar2.f52662c = zVar2.m() + zVar2.b(viewZ0);
                        } else {
                            aVar2.f52662c = zVar2.e(viewZ0);
                        }
                        iV = RecyclerView.n.V(viewZ0);
                        aVar2.f52660a = iV;
                        aVar2.f52666g = false;
                        int[] iArr2 = flexboxLayoutManager.f52643Y.f52689c;
                        if (iV == -1) {
                            iV = 0;
                        }
                        i10 = iArr2[iV];
                        if (i10 == -1) {
                            i10 = 0;
                        }
                        aVar2.f52661b = i10;
                        size = flexboxLayoutManager.f52642X.size();
                        i11 = aVar2.f52661b;
                        if (size > i11) {
                            aVar2.f52660a = flexboxLayoutManager.f52642X.get(i11).f22640o;
                        }
                    } else {
                        a.a(aVar2);
                        aVar2.f52660a = 0;
                        aVar2.f52661b = 0;
                    }
                } else {
                    a.a(aVar2);
                    aVar2.f52660a = 0;
                    aVar2.f52661b = 0;
                }
            } else {
                int i18 = this.f52651g0;
                aVar2.f52660a = i18;
                aVar2.f52661b = aVar.f52689c[i18];
                d dVar3 = this.f52650f0;
                if (dVar3 != null) {
                    int iB2 = zVar.b();
                    int i19 = dVar3.f52685a;
                    if (i19 >= 0 && i19 < iB2) {
                        aVar2.f52662c = this.f52648d0.k() + dVar2.f52686b;
                        aVar2.f52666g = true;
                        aVar2.f52661b = -1;
                    } else if (this.f52652h0 == Integer.MIN_VALUE) {
                        viewE = E(this.f52651g0);
                        if (viewE != null) {
                            if (J() > 0 && (viewI = I(0)) != null) {
                                if (this.f52651g0 < RecyclerView.n.V(viewI)) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                aVar2.f52664e = z10;
                            }
                            a.a(aVar2);
                        } else if (this.f52648d0.c(viewE) > this.f52648d0.l()) {
                            a.a(aVar2);
                        } else if (this.f52648d0.e(viewE) - this.f52648d0.k() < 0) {
                            aVar2.f52662c = this.f52648d0.k();
                            aVar2.f52664e = false;
                        } else if (this.f52648d0.g() - this.f52648d0.b(viewE) < 0) {
                            aVar2.f52662c = this.f52648d0.g();
                            aVar2.f52664e = true;
                        } else {
                            if (aVar2.f52664e) {
                                iE = this.f52648d0.m() + this.f52648d0.b(viewE);
                            } else {
                                iE = this.f52648d0.e(viewE);
                            }
                            aVar2.f52662c = iE;
                        }
                    } else if (l() && this.f52640V) {
                        aVar2.f52662c = this.f52652h0 - this.f52648d0.h();
                    } else {
                        aVar2.f52662c = this.f52648d0.k() + this.f52652h0;
                    }
                } else if (this.f52652h0 == Integer.MIN_VALUE) {
                    viewE = E(this.f52651g0);
                    if (viewE != null) {
                        if (J() > 0) {
                            if (this.f52651g0 < RecyclerView.n.V(viewI)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            aVar2.f52664e = z10;
                        }
                        a.a(aVar2);
                    } else if (this.f52648d0.c(viewE) > this.f52648d0.l()) {
                        a.a(aVar2);
                    } else if (this.f52648d0.e(viewE) - this.f52648d0.k() < 0) {
                        aVar2.f52662c = this.f52648d0.k();
                        aVar2.f52664e = false;
                    } else if (this.f52648d0.g() - this.f52648d0.b(viewE) < 0) {
                        aVar2.f52662c = this.f52648d0.g();
                        aVar2.f52664e = true;
                    } else {
                        if (aVar2.f52664e) {
                            iE = this.f52648d0.m() + this.f52648d0.b(viewE);
                        } else {
                            iE = this.f52648d0.e(viewE);
                        }
                        aVar2.f52662c = iE;
                    }
                } else if (l()) {
                    aVar2.f52662c = this.f52648d0.k() + this.f52652h0;
                } else {
                    aVar2.f52662c = this.f52648d0.k() + this.f52652h0;
                }
            }
            aVar2.f52665f = true;
        }
        D(uVar);
        if (aVar2.f52664e) {
            o1(aVar2, false, true);
        } else {
            n1(aVar2, false, true);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f33249H, this.f33261x);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.f33250L, this.f33262y);
        int i20 = this.f33249H;
        int i21 = this.f33250L;
        boolean zL = l();
        Context context = this.f52656l0;
        if (zL) {
            int i22 = this.f52653i0;
            z11 = (i22 == Integer.MIN_VALUE || i22 == i20) ? false : true;
            c cVar2 = this.f52646b0;
            i13 = cVar2.f52677b ? context.getResources().getDisplayMetrics().heightPixels : cVar2.f52676a;
        } else {
            int i23 = this.f52654j0;
            z11 = (i23 == Integer.MIN_VALUE || i23 == i21) ? false : true;
            c cVar3 = this.f52646b0;
            i13 = cVar3.f52677b ? context.getResources().getDisplayMetrics().widthPixels : cVar3.f52676a;
        }
        int i24 = i13;
        this.f52653i0 = i20;
        this.f52654j0 = i21;
        int i25 = this.f52658n0;
        com.google.android.flexbox.a.C0628a c0628a = this.f52659o0;
        if (i25 != -1 || (this.f52651g0 == -1 && !z11)) {
            int iMin = i25 != -1 ? Math.min(i25, aVar2.f52660a) : aVar2.f52660a;
            c0628a.f52692a = null;
            c0628a.f52693b = 0;
            if (l()) {
                if (this.f52642X.size() > 0) {
                    aVar.d(iMin, this.f52642X);
                    this.f52643Y.b(this.f52659o0, iMakeMeasureSpec, iMakeMeasureSpec2, i24, iMin, aVar2.f52660a, this.f52642X);
                } else {
                    aVar.i(iB);
                    this.f52643Y.b(this.f52659o0, iMakeMeasureSpec, iMakeMeasureSpec2, i24, 0, -1, this.f52642X);
                }
            } else if (this.f52642X.size() > 0) {
                aVar.d(iMin, this.f52642X);
                int i26 = iMin;
                this.f52643Y.b(this.f52659o0, iMakeMeasureSpec2, iMakeMeasureSpec, i24, i26, aVar2.f52660a, this.f52642X);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
                iMin = i26;
            } else {
                aVar.i(iB);
                this.f52643Y.b(this.f52659o0, iMakeMeasureSpec2, iMakeMeasureSpec, i24, 0, -1, this.f52642X);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
            }
            this.f52642X = c0628a.f52692a;
            aVar.h(iMakeMeasureSpec, iMakeMeasureSpec2, iMin);
            aVar.u(iMin);
        } else if (!aVar2.f52664e) {
            this.f52642X.clear();
            c0628a.f52692a = null;
            c0628a.f52693b = 0;
            if (l()) {
                this.f52643Y.b(this.f52659o0, iMakeMeasureSpec, iMakeMeasureSpec2, i24, 0, aVar2.f52660a, this.f52642X);
            } else {
                this.f52643Y.b(this.f52659o0, iMakeMeasureSpec2, iMakeMeasureSpec, i24, 0, aVar2.f52660a, this.f52642X);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
            }
            this.f52642X = c0628a.f52692a;
            aVar.h(iMakeMeasureSpec, iMakeMeasureSpec2, 0);
            aVar.u(0);
            int i27 = aVar.f52689c[aVar2.f52660a];
            aVar2.f52661b = i27;
            this.f52646b0.f52678c = i27;
        }
        Y0(uVar, zVar, this.f52646b0);
        if (aVar2.f52664e) {
            i15 = this.f52646b0.f52680e;
            n1(aVar2, true, false);
            Y0(uVar, zVar, this.f52646b0);
            i14 = this.f52646b0.f52680e;
        } else {
            i14 = this.f52646b0.f52680e;
            o1(aVar2, true, false);
            Y0(uVar, zVar, this.f52646b0);
            i15 = this.f52646b0.f52680e;
        }
        if (J() > 0) {
            if (aVar2.f52664e) {
                g1(f1(i14, uVar, zVar, true) + i15, uVar, zVar, false);
            } else {
                f1(g1(i15, uVar, zVar, true) + i14, uVar, zVar, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void u0(RecyclerView.z zVar) {
        this.f52650f0 = null;
        this.f52651g0 = -1;
        this.f52652h0 = Integer.MIN_VALUE;
        this.f52658n0 = -1;
        a.b(this.f52647c0);
        this.f52655k0.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void v0(Parcelable parcelable) {
        if (parcelable instanceof d) {
            this.f52650f0 = (d) parcelable;
            F0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final Parcelable w0() {
        d dVar = this.f52650f0;
        if (dVar != null) {
            d dVar2 = new d();
            dVar2.f52685a = dVar.f52685a;
            dVar2.f52686b = dVar.f52686b;
            return dVar2;
        }
        d dVar3 = new d();
        if (J() <= 0) {
            dVar3.f52685a = -1;
            return dVar3;
        }
        View viewI = I(0);
        dVar3.f52685a = RecyclerView.n.V(viewI);
        dVar3.f52686b = this.f52648d0.e(viewI) - this.f52648d0.k();
        return dVar3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int x(RecyclerView.z zVar) {
        return U0(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int y(RecyclerView.z zVar) {
        return V0(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int z(RecyclerView.z zVar) {
        return W0(zVar);
    }

    @Override // Ud.a
    public final void i(Ud.c cVar) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void h0(RecyclerView recyclerView, RecyclerView.u uVar) {
    }
}
