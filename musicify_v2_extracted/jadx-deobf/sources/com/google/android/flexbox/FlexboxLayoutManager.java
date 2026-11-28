package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC9457z;
import androidx.recyclerview.widget.C9451t;
import androidx.recyclerview.widget.C9455x;
import androidx.recyclerview.widget.C9456y;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import p179I8.C2316a;
import p195J3.C2533x;
import p432Ud.C6755c;
import p432Ud.InterfaceC6753a;
import p432Ud.InterfaceC6754b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FlexboxLayoutManager extends RecyclerView.AbstractC9413n implements InterfaceC6753a, RecyclerView.AbstractC9424y.b {

    /* JADX INFO: renamed from: p0 */
    public static final Rect f54064p0 = new Rect();

    /* JADX INFO: renamed from: M */
    public int f54065M;

    /* JADX INFO: renamed from: Q */
    public final int f54066Q;

    /* JADX INFO: renamed from: T */
    public final int f54067T;

    /* JADX INFO: renamed from: V */
    public boolean f54069V;

    /* JADX INFO: renamed from: W */
    public boolean f54070W;

    /* JADX INFO: renamed from: Z */
    public RecyclerView.C9420u f54073Z;

    /* JADX INFO: renamed from: a0 */
    public RecyclerView.C9425z f54074a0;

    /* JADX INFO: renamed from: b0 */
    public C16475c f54075b0;

    /* JADX INFO: renamed from: d0 */
    public AbstractC9457z f54077d0;

    /* JADX INFO: renamed from: e0 */
    public AbstractC9457z f54078e0;

    /* JADX INFO: renamed from: f0 */
    public C16476d f54079f0;

    /* JADX INFO: renamed from: l0 */
    public final Context f54085l0;

    /* JADX INFO: renamed from: m0 */
    public View f54086m0;

    /* JADX INFO: renamed from: U */
    public final int f54068U = -1;

    /* JADX INFO: renamed from: X */
    public List<C6755c> f54071X = new ArrayList();

    /* JADX INFO: renamed from: Y */
    public final C16477a f54072Y = new C16477a(this);

    /* JADX INFO: renamed from: c0 */
    public final C16473a f54076c0 = new C16473a();

    /* JADX INFO: renamed from: g0 */
    public int f54080g0 = -1;

    /* JADX INFO: renamed from: h0 */
    public int f54081h0 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i0 */
    public int f54082i0 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j0 */
    public int f54083j0 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: k0 */
    public final SparseArray<View> f54084k0 = new SparseArray<>();

    /* JADX INFO: renamed from: n0 */
    public int f54087n0 = -1;

    /* JADX INFO: renamed from: o0 */
    public final C16477a.a f54088o0 = new C16477a.a();

    /* JADX INFO: renamed from: com.google.android.flexbox.FlexboxLayoutManager$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C16473a {

        /* JADX INFO: renamed from: a */
        public int f54089a;

        /* JADX INFO: renamed from: b */
        public int f54090b;

        /* JADX INFO: renamed from: c */
        public int f54091c;

        /* JADX INFO: renamed from: d */
        public int f54092d = 0;

        /* JADX INFO: renamed from: e */
        public boolean f54093e;

        /* JADX INFO: renamed from: f */
        public boolean f54094f;

        /* JADX INFO: renamed from: g */
        public boolean f54095g;

        public C16473a() {
        }

        /* JADX INFO: renamed from: a */
        public static void m20303a(C16473a c16473a) {
            FlexboxLayoutManager flexboxLayoutManager = FlexboxLayoutManager.this;
            if (flexboxLayoutManager.mo9067l() || !flexboxLayoutManager.f54069V) {
                c16473a.f54091c = c16473a.f54093e ? flexboxLayoutManager.f54077d0.mo13793g() : flexboxLayoutManager.f54077d0.mo13797k();
            } else {
                c16473a.f54091c = c16473a.f54093e ? flexboxLayoutManager.f54077d0.mo13793g() : flexboxLayoutManager.f33753H - flexboxLayoutManager.f54077d0.mo13797k();
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m20304b(C16473a c16473a) {
            c16473a.f54089a = -1;
            c16473a.f54090b = -1;
            c16473a.f54091c = Integer.MIN_VALUE;
            c16473a.f54094f = false;
            c16473a.f54095g = false;
            FlexboxLayoutManager flexboxLayoutManager = FlexboxLayoutManager.this;
            if (flexboxLayoutManager.mo9067l()) {
                int i10 = flexboxLayoutManager.f54066Q;
                if (i10 == 0) {
                    c16473a.f54093e = flexboxLayoutManager.f54065M == 1;
                    return;
                } else {
                    c16473a.f54093e = i10 == 2;
                    return;
                }
            }
            int i11 = flexboxLayoutManager.f54066Q;
            if (i11 == 0) {
                c16473a.f54093e = flexboxLayoutManager.f54065M == 3;
            } else {
                c16473a.f54093e = i11 == 2;
            }
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("AnchorInfo{mPosition=");
            sb2.append(this.f54089a);
            sb2.append(", mFlexLinePosition=");
            sb2.append(this.f54090b);
            sb2.append(", mCoordinate=");
            sb2.append(this.f54091c);
            sb2.append(", mPerpendicularCoordinate=");
            sb2.append(this.f54092d);
            sb2.append(", mLayoutFromEnd=");
            sb2.append(this.f54093e);
            sb2.append(", mValid=");
            sb2.append(this.f54094f);
            sb2.append(", mAssignedFromSavedState=");
            return C2316a.m3648a(sb2, this.f54095g, '}');
        }
    }

    /* JADX INFO: renamed from: com.google.android.flexbox.FlexboxLayoutManager$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C16474b extends RecyclerView.C9414o implements InterfaceC6754b {
        public static final Parcelable.Creator<C16474b> CREATOR = new a();

        /* JADX INFO: renamed from: e */
        public float f54097e;

        /* JADX INFO: renamed from: f */
        public float f54098f;

        /* JADX INFO: renamed from: g */
        public int f54099g;

        /* JADX INFO: renamed from: h */
        public float f54100h;

        /* JADX INFO: renamed from: j */
        public int f54101j;

        /* JADX INFO: renamed from: k */
        public int f54102k;

        /* JADX INFO: renamed from: l */
        public int f54103l;

        /* JADX INFO: renamed from: x */
        public int f54104x;

        /* JADX INFO: renamed from: y */
        public boolean f54105y;

        /* JADX INFO: renamed from: com.google.android.flexbox.FlexboxLayoutManager$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<C16474b> {
            @Override // android.os.Parcelable.Creator
            public final C16474b createFromParcel(Parcel parcel) {
                C16474b c16474b = new C16474b(-2, -2);
                c16474b.f54097e = 0.0f;
                c16474b.f54098f = 1.0f;
                c16474b.f54099g = -1;
                c16474b.f54100h = -1.0f;
                c16474b.f54103l = 16777215;
                c16474b.f54104x = 16777215;
                c16474b.f54097e = parcel.readFloat();
                c16474b.f54098f = parcel.readFloat();
                c16474b.f54099g = parcel.readInt();
                c16474b.f54100h = parcel.readFloat();
                c16474b.f54101j = parcel.readInt();
                c16474b.f54102k = parcel.readInt();
                c16474b.f54103l = parcel.readInt();
                c16474b.f54104x = parcel.readInt();
                c16474b.f54105y = parcel.readByte() != 0;
                ((ViewGroup.MarginLayoutParams) c16474b).bottomMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) c16474b).leftMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) c16474b).rightMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) c16474b).topMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) c16474b).height = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) c16474b).width = parcel.readInt();
                return c16474b;
            }

            @Override // android.os.Parcelable.Creator
            public final C16474b[] newArray(int i10) {
                return new C16474b[i10];
            }
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: A */
        public final int mo9068A() {
            return this.f54101j;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: B */
        public final int mo9069B() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: D */
        public final void mo9070D(int i10) {
            this.f54102k = i10;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: E */
        public final float mo9071E() {
            return this.f54097e;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: I */
        public final float mo9072I() {
            return this.f54100h;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: K */
        public final boolean mo9073K() {
            return this.f54105y;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: N */
        public final int mo9074N() {
            return this.f54103l;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: Q */
        public final void mo9075Q(int i10) {
            this.f54101j = i10;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: R */
        public final int mo9076R() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: T */
        public final int mo9077T() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: W */
        public final int mo9078W() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: Y */
        public final int mo9079Y() {
            return this.f54102k;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: Z */
        public final int mo9080Z() {
            return this.f54104x;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: e */
        public final int mo9081e() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: g */
        public final int mo9082g() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // p432Ud.InterfaceC6754b
        public final int getOrder() {
            return 1;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: s */
        public final int mo9083s() {
            return this.f54099g;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeFloat(this.f54097e);
            parcel.writeFloat(this.f54098f);
            parcel.writeInt(this.f54099g);
            parcel.writeFloat(this.f54100h);
            parcel.writeInt(this.f54101j);
            parcel.writeInt(this.f54102k);
            parcel.writeInt(this.f54103l);
            parcel.writeInt(this.f54104x);
            parcel.writeByte(this.f54105y ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: y */
        public final float mo9084y() {
            return this.f54098f;
        }
    }

    /* JADX INFO: renamed from: com.google.android.flexbox.FlexboxLayoutManager$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class C16475c {

        /* JADX INFO: renamed from: a */
        public int f54106a;

        /* JADX INFO: renamed from: b */
        public boolean f54107b;

        /* JADX INFO: renamed from: c */
        public int f54108c;

        /* JADX INFO: renamed from: d */
        public int f54109d;

        /* JADX INFO: renamed from: e */
        public int f54110e;

        /* JADX INFO: renamed from: f */
        public int f54111f;

        /* JADX INFO: renamed from: g */
        public int f54112g;

        /* JADX INFO: renamed from: h */
        public int f54113h;

        /* JADX INFO: renamed from: i */
        public boolean f54114i;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("LayoutState{mAvailable=");
            sb2.append(this.f54106a);
            sb2.append(", mFlexLinePosition=");
            sb2.append(this.f54108c);
            sb2.append(", mPosition=");
            sb2.append(this.f54109d);
            sb2.append(", mOffset=");
            sb2.append(this.f54110e);
            sb2.append(", mScrollingOffset=");
            sb2.append(this.f54111f);
            sb2.append(", mLastScrollDelta=");
            sb2.append(this.f54112g);
            sb2.append(", mItemDirection=1, mLayoutDirection=");
            return C2533x.m4043d(sb2, this.f54113h, '}');
        }
    }

    /* JADX INFO: renamed from: com.google.android.flexbox.FlexboxLayoutManager$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class C16476d implements Parcelable {
        public static final Parcelable.Creator<C16476d> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public int f54115a;

        /* JADX INFO: renamed from: b */
        public int f54116b;

        /* JADX INFO: renamed from: com.google.android.flexbox.FlexboxLayoutManager$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<C16476d> {
            @Override // android.os.Parcelable.Creator
            public final C16476d createFromParcel(Parcel parcel) {
                C16476d c16476d = new C16476d();
                c16476d.f54115a = parcel.readInt();
                c16476d.f54116b = parcel.readInt();
                return c16476d;
            }

            @Override // android.os.Parcelable.Creator
            public final C16476d[] newArray(int i10) {
                return new C16476d[i10];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("SavedState{mAnchorPosition=");
            sb2.append(this.f54115a);
            sb2.append(", mAnchorOffset=");
            return C2533x.m4043d(sb2, this.f54116b, '}');
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f54115a);
            parcel.writeInt(this.f54116b);
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.AbstractC9413n.c cVarM13567W = RecyclerView.AbstractC9413n.m13567W(context, attributeSet, i10, i11);
        int i12 = cVarM13567W.f33770a;
        if (i12 != 0) {
            if (i12 == 1) {
                if (cVarM13567W.f33772c) {
                    m20298k1(3);
                } else {
                    m20298k1(2);
                }
            }
        } else if (cVarM13567W.f33772c) {
            m20298k1(1);
        } else {
            m20298k1(0);
        }
        int i13 = this.f54066Q;
        if (i13 != 1) {
            if (i13 == 0) {
                m13604z0();
                this.f54071X.clear();
                C16473a c16473a = this.f54076c0;
                C16473a.m20304b(c16473a);
                c16473a.f54092d = 0;
            }
            this.f54066Q = 1;
            this.f54077d0 = null;
            this.f54078e0 = null;
            m13577F0();
        }
        if (this.f54067T != 4) {
            m13604z0();
            this.f54071X.clear();
            C16473a c16473a2 = this.f54076c0;
            C16473a.m20304b(c16473a2);
            c16473a2.f54092d = 0;
            this.f54067T = 4;
            m13577F0();
        }
        this.f54085l0 = context;
    }

    /* JADX INFO: renamed from: a0 */
    public static boolean m20281a0(int i10, int i11, int i12) {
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

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: A */
    public final int mo13382A(RecyclerView.C9425z c9425z) {
        return m20282U0(c9425z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: B */
    public final int mo13325B(RecyclerView.C9425z c9425z) {
        return m20283V0(c9425z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: C */
    public final int mo13327C(RecyclerView.C9425z c9425z) {
        return m20284W0(c9425z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: F */
    public final RecyclerView.C9414o mo13331F() {
        C16474b c16474b = new C16474b(-2, -2);
        c16474b.f54097e = 0.0f;
        c16474b.f54098f = 1.0f;
        c16474b.f54099g = -1;
        c16474b.f54100h = -1.0f;
        c16474b.f54103l = 16777215;
        c16474b.f54104x = 16777215;
        return c16474b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: G */
    public final RecyclerView.C9414o mo13333G(Context context, AttributeSet attributeSet) {
        C16474b c16474b = new C16474b(context, attributeSet);
        c16474b.f54097e = 0.0f;
        c16474b.f54098f = 1.0f;
        c16474b.f54099g = -1;
        c16474b.f54100h = -1.0f;
        c16474b.f54103l = 16777215;
        c16474b.f54104x = 16777215;
        return c16474b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: G0 */
    public final int mo13334G0(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        if (!mo9067l() || this.f54066Q == 0) {
            int iM20295h1 = m20295h1(i10, c9420u, c9425z);
            this.f54084k0.clear();
            return iM20295h1;
        }
        int iM20296i1 = m20296i1(i10);
        this.f54076c0.f54092d += iM20296i1;
        this.f54078e0.mo13801p(-iM20296i1);
        return iM20296i1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: H0 */
    public final void mo13384H0(int i10) {
        this.f54080g0 = i10;
        this.f54081h0 = Integer.MIN_VALUE;
        C16476d c16476d = this.f54079f0;
        if (c16476d != null) {
            c16476d.f54115a = -1;
        }
        m13577F0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: I0 */
    public final int mo13338I0(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        if (mo9067l() || (this.f54066Q == 0 && !mo9067l())) {
            int iM20295h1 = m20295h1(i10, c9420u, c9425z);
            this.f54084k0.clear();
            return iM20295h1;
        }
        int iM20296i1 = m20296i1(i10);
        this.f54076c0.f54092d += iM20296i1;
        this.f54078e0.mo13801p(-iM20296i1);
        return iM20296i1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: R0 */
    public final void mo13386R0(RecyclerView recyclerView, int i10) {
        C9451t c9451t = new C9451t(recyclerView.getContext());
        c9451t.f33795a = i10;
        m13587S0(c9451t);
    }

    /* JADX INFO: renamed from: U0 */
    public final int m20282U0(RecyclerView.C9425z c9425z) {
        if (m13579J() == 0) {
            return 0;
        }
        int iM13638b = c9425z.m13638b();
        m20285X0();
        View viewM20287Z0 = m20287Z0(iM13638b);
        View viewM20289b1 = m20289b1(iM13638b);
        if (c9425z.m13638b() == 0 || viewM20287Z0 == null || viewM20289b1 == null) {
            return 0;
        }
        return Math.min(this.f54077d0.mo13798l(), this.f54077d0.mo13788b(viewM20289b1) - this.f54077d0.mo13791e(viewM20287Z0));
    }

    /* JADX INFO: renamed from: V0 */
    public final int m20283V0(RecyclerView.C9425z c9425z) {
        if (m13579J() == 0) {
            return 0;
        }
        int iM13638b = c9425z.m13638b();
        View viewM20287Z0 = m20287Z0(iM13638b);
        View viewM20289b1 = m20289b1(iM13638b);
        if (c9425z.m13638b() == 0 || viewM20287Z0 == null || viewM20289b1 == null) {
            return 0;
        }
        int iM13566V = RecyclerView.AbstractC9413n.m13566V(viewM20287Z0);
        int iM13566V2 = RecyclerView.AbstractC9413n.m13566V(viewM20289b1);
        int iAbs = Math.abs(this.f54077d0.mo13788b(viewM20289b1) - this.f54077d0.mo13791e(viewM20287Z0));
        int[] iArr = this.f54072Y.f54119c;
        int i10 = iArr[iM13566V];
        if (i10 == 0 || i10 == -1) {
            return 0;
        }
        return Math.round((i10 * (iAbs / ((iArr[iM13566V2] - i10) + 1))) + (this.f54077d0.mo13797k() - this.f54077d0.mo13791e(viewM20287Z0)));
    }

    /* JADX INFO: renamed from: W0 */
    public final int m20284W0(RecyclerView.C9425z c9425z) {
        if (m13579J() != 0) {
            int iM13638b = c9425z.m13638b();
            View viewM20287Z0 = m20287Z0(iM13638b);
            View viewM20289b1 = m20289b1(iM13638b);
            if (c9425z.m13638b() != 0 && viewM20287Z0 != null && viewM20289b1 != null) {
                View viewM20291d1 = m20291d1(0, m13579J());
                int iM13566V = viewM20291d1 == null ? -1 : RecyclerView.AbstractC9413n.m13566V(viewM20291d1);
                View viewM20291d2 = m20291d1(m13579J() - 1, -1);
                return (int) ((Math.abs(this.f54077d0.mo13788b(viewM20289b1) - this.f54077d0.mo13791e(viewM20287Z0)) / (((viewM20291d2 != null ? RecyclerView.AbstractC9413n.m13566V(viewM20291d2) : -1) - iM13566V) + 1)) * c9425z.m13638b());
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: X0 */
    public final void m20285X0() {
        if (this.f54077d0 != null) {
            return;
        }
        if (mo9067l()) {
            if (this.f54066Q == 0) {
                this.f54077d0 = new C9455x(this);
                this.f54078e0 = new C9456y(this);
                return;
            } else {
                this.f54077d0 = new C9456y(this);
                this.f54078e0 = new C9455x(this);
                return;
            }
        }
        if (this.f54066Q == 0) {
            this.f54077d0 = new C9456y(this);
            this.f54078e0 = new C9455x(this);
        } else {
            this.f54077d0 = new C9455x(this);
            this.f54078e0 = new C9456y(this);
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public final int m20286Y0(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z, C16475c c16475c) {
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
        C16477a c16477a;
        int i19 = c16475c.f54111f;
        if (i19 != Integer.MIN_VALUE) {
            int i20 = c16475c.f54106a;
            if (i20 < 0) {
                c16475c.f54111f = i19 + i20;
            }
            m20297j1(c9420u, c16475c);
        }
        int i21 = c16475c.f54106a;
        boolean zMo9067l = mo9067l();
        int i22 = i21;
        int i23 = 0;
        while (true) {
            if (i22 <= 0 && !this.f54075b0.f54107b) {
                break;
            }
            List<C6755c> list = this.f54071X;
            int i24 = c16475c.f54109d;
            if (i24 < 0 || i24 >= c9425z.m13638b() || (i10 = c16475c.f54108c) < 0 || i10 >= list.size()) {
                break;
            }
            C6755c c6755c = this.f54071X.get(c16475c.f54108c);
            c16475c.f54109d = c6755c.f22931o;
            boolean zMo9067l2 = mo9067l();
            C16473a c16473a = this.f54076c0;
            C16477a c16477a2 = this.f54072Y;
            Rect rect2 = f54064p0;
            if (zMo9067l2) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i25 = this.f33753H;
                int i26 = c16475c.f54110e;
                if (c16475c.f54113h == -1) {
                    i26 -= c6755c.f22923g;
                }
                int i27 = i26;
                int i28 = c16475c.f54109d;
                float f10 = c16473a.f54092d;
                float f11 = paddingLeft - f10;
                float measuredWidth = (i25 - paddingRight) - f10;
                float fMax = Math.max(0.0f, 0.0f);
                int i29 = c6755c.f22924h;
                int i30 = i28;
                int i31 = 0;
                while (i30 < i28 + i29) {
                    int i32 = i28;
                    View viewMo9060d = mo9060d(i30);
                    if (viewMo9060d == null) {
                        i18 = i31;
                        i29 = i29;
                        c16477a = c16477a2;
                        rect2 = rect2;
                        i30 = i30;
                    } else {
                        if (c16475c.f54113h == 1) {
                            m13600q(rect2, viewMo9060d);
                            m13597m(viewMo9060d);
                        } else {
                            m13600q(rect2, viewMo9060d);
                            m13598n(viewMo9060d, i31, false);
                            i31++;
                        }
                        float f12 = measuredWidth;
                        long j10 = c16477a2.f54120d[i30];
                        int i33 = (int) j10;
                        int i34 = (int) (j10 >> 32);
                        C16474b c16474b = (C16474b) viewMo9060d.getLayoutParams();
                        if (m20299l1(viewMo9060d, i33, i34, c16474b)) {
                            viewMo9060d.measure(i33, i34);
                        }
                        float f13 = f11 + ((ViewGroup.MarginLayoutParams) c16474b).leftMargin + ((RecyclerView.C9414o) viewMo9060d.getLayoutParams()).f33775b.left;
                        float f14 = f12 - (((ViewGroup.MarginLayoutParams) c16474b).rightMargin + ((RecyclerView.C9414o) viewMo9060d.getLayoutParams()).f33775b.right);
                        int i35 = i27 + ((RecyclerView.C9414o) viewMo9060d.getLayoutParams()).f33775b.top;
                        i18 = i31;
                        if (this.f54069V) {
                            c16477a = c16477a2;
                            this.f54072Y.m20320o(viewMo9060d, c6755c, Math.round(f14) - viewMo9060d.getMeasuredWidth(), i35, Math.round(f14), viewMo9060d.getMeasuredHeight() + i35);
                        } else {
                            c16477a = c16477a2;
                            this.f54072Y.m20320o(viewMo9060d, c6755c, Math.round(f13), i35, viewMo9060d.getMeasuredWidth() + Math.round(f13), viewMo9060d.getMeasuredHeight() + i35);
                        }
                        float measuredWidth2 = viewMo9060d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c16474b).rightMargin + ((RecyclerView.C9414o) viewMo9060d.getLayoutParams()).f33775b.right + fMax + f13;
                        measuredWidth = f14 - (((viewMo9060d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c16474b).leftMargin) + ((RecyclerView.C9414o) viewMo9060d.getLayoutParams()).f33775b.left) + fMax);
                        f11 = measuredWidth2;
                    }
                    i30++;
                    c16477a2 = c16477a;
                    i31 = i18;
                    zMo9067l = zMo9067l;
                    i28 = i32;
                    i29 = i29;
                    rect2 = rect2;
                }
                z10 = zMo9067l;
                c16475c.f54108c += this.f54075b0.f54113h;
                i13 = c6755c.f22923g;
            } else {
                z10 = zMo9067l;
                C16477a c16477a3 = c16477a2;
                Rect rect3 = rect2;
                boolean z12 = true;
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int i36 = this.f33754L;
                int i37 = c16475c.f54110e;
                if (c16475c.f54113h == -1) {
                    int i38 = c6755c.f22923g;
                    i12 = i37 + i38;
                    i11 = i37 - i38;
                } else {
                    i11 = i37;
                    i12 = i11;
                }
                int i39 = c16475c.f54109d;
                float f15 = c16473a.f54092d;
                float f16 = paddingTop - f15;
                float f17 = (i36 - paddingBottom) - f15;
                float fMax2 = Math.max(0.0f, 0.0f);
                int i40 = c6755c.f22924h;
                float measuredHeight = f17;
                int i41 = i39;
                float measuredHeight2 = f16;
                int i42 = 0;
                while (i41 < i39 + i40) {
                    float f18 = measuredHeight;
                    View viewMo9060d2 = mo9060d(i41);
                    if (viewMo9060d2 == null) {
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
                        long j11 = c16477a3.f54120d[i41];
                        int i43 = (int) j11;
                        int i44 = (int) (j11 >> 32);
                        C16474b c16474b2 = (C16474b) viewMo9060d2.getLayoutParams();
                        if (m20299l1(viewMo9060d2, i43, i44, c16474b2)) {
                            viewMo9060d2.measure(i43, i44);
                        }
                        float f19 = measuredHeight2 + ((ViewGroup.MarginLayoutParams) c16474b2).topMargin + ((RecyclerView.C9414o) viewMo9060d2.getLayoutParams()).f33775b.top;
                        float f20 = f18 - (((ViewGroup.MarginLayoutParams) c16474b2).rightMargin + ((RecyclerView.C9414o) viewMo9060d2.getLayoutParams()).f33775b.bottom);
                        if (c16475c.f54113h == 1) {
                            rect = rect3;
                            m13600q(rect, viewMo9060d2);
                            m13597m(viewMo9060d2);
                        } else {
                            rect = rect3;
                            m13600q(rect, viewMo9060d2);
                            m13598n(viewMo9060d2, i42, false);
                            i42++;
                        }
                        int i45 = i14 + ((RecyclerView.C9414o) viewMo9060d2.getLayoutParams()).f33775b.left;
                        int i46 = i12 - ((RecyclerView.C9414o) viewMo9060d2.getLayoutParams()).f33775b.right;
                        int i47 = i39;
                        boolean z13 = this.f54069V;
                        if (!z13) {
                            i15 = i40;
                            i16 = i41;
                            i17 = i47;
                            z11 = true;
                            if (this.f54070W) {
                                this.f54072Y.m20321p(viewMo9060d2, c6755c, z13, i45, Math.round(f20) - viewMo9060d2.getMeasuredHeight(), viewMo9060d2.getMeasuredWidth() + i45, Math.round(f20));
                            } else {
                                this.f54072Y.m20321p(viewMo9060d2, c6755c, z13, i45, Math.round(f19), viewMo9060d2.getMeasuredWidth() + i45, viewMo9060d2.getMeasuredHeight() + Math.round(f19));
                            }
                        } else if (this.f54070W) {
                            z11 = true;
                            i15 = i40;
                            i17 = i47;
                            i16 = i41;
                            this.f54072Y.m20321p(viewMo9060d2, c6755c, z13, i46 - viewMo9060d2.getMeasuredWidth(), Math.round(f20) - viewMo9060d2.getMeasuredHeight(), i46, Math.round(f20));
                        } else {
                            i15 = i40;
                            i16 = i41;
                            i17 = i47;
                            z11 = true;
                            this.f54072Y.m20321p(viewMo9060d2, c6755c, z13, i46 - viewMo9060d2.getMeasuredWidth(), Math.round(f19), i46, viewMo9060d2.getMeasuredHeight() + Math.round(f19));
                        }
                        measuredHeight2 = viewMo9060d2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c16474b2).topMargin + ((RecyclerView.C9414o) viewMo9060d2.getLayoutParams()).f33775b.bottom + fMax2 + f19;
                        measuredHeight = f20 - (((viewMo9060d2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c16474b2).bottomMargin) + ((RecyclerView.C9414o) viewMo9060d2.getLayoutParams()).f33775b.top) + fMax2);
                    }
                    i41 = i16 + 1;
                    boolean z14 = z11;
                    rect3 = rect;
                    z12 = z14;
                    c16477a3 = c16477a3;
                    i11 = i14;
                    i39 = i17;
                    i40 = i15;
                }
                c16475c.f54108c += this.f54075b0.f54113h;
                i13 = c6755c.f22923g;
            }
            i23 += i13;
            if (z10 || !this.f54069V) {
                c16475c.f54110e += c6755c.f22923g * c16475c.f54113h;
            } else {
                c16475c.f54110e -= c6755c.f22923g * c16475c.f54113h;
            }
            i22 -= c6755c.f22923g;
            i21 = i21;
            zMo9067l = z10;
        }
        int i48 = i21;
        int i49 = c16475c.f54106a - i23;
        c16475c.f54106a = i49;
        int i50 = c16475c.f54111f;
        if (i50 != Integer.MIN_VALUE) {
            int i51 = i50 + i23;
            c16475c.f54111f = i51;
            if (i49 < 0) {
                c16475c.f54111f = i51 + i49;
            }
            m20297j1(c9420u, c16475c);
        }
        return i48 - c16475c.f54106a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: Z */
    public final boolean mo13391Z() {
        return true;
    }

    /* JADX INFO: renamed from: Z0 */
    public final View m20287Z0(int i10) {
        View viewM20292e1 = m20292e1(0, m13579J(), i10);
        if (viewM20292e1 == null) {
            return null;
        }
        int i11 = this.f54072Y.f54119c[RecyclerView.AbstractC9413n.m13566V(viewM20292e1)];
        if (i11 == -1) {
            return null;
        }
        return m20288a1(viewM20292e1, this.f54071X.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9424y.b
    /* JADX INFO: renamed from: a */
    public final PointF mo13393a(int i10) {
        View viewM13578I;
        if (m13579J() == 0 || (viewM13578I = m13578I(0)) == null) {
            return null;
        }
        int i11 = i10 < RecyclerView.AbstractC9413n.m13566V(viewM13578I) ? -1 : 1;
        return mo9067l() ? new PointF(0.0f, i11) : new PointF(i11, 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX INFO: renamed from: a1 */
    public final View m20288a1(View view, C6755c c6755c) {
        boolean zMo9067l = mo9067l();
        int i10 = c6755c.f22924h;
        for (int i11 = 1; i11 < i10; i11++) {
            View viewM13578I = m13578I(i11);
            if (viewM13578I != null && viewM13578I.getVisibility() != 8) {
                if (!this.f54069V || zMo9067l) {
                    if (this.f54077d0.mo13791e(view) > this.f54077d0.mo13791e(viewM13578I)) {
                        view = viewM13578I;
                    }
                } else if (this.f54077d0.mo13788b(view) < this.f54077d0.mo13788b(viewM13578I)) {
                    view = viewM13578I;
                }
            }
        }
        return view;
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: b */
    public final void mo9058b(View view, int i10, int i11, C6755c c6755c) {
        m13600q(f54064p0, view);
        if (mo9067l()) {
            int i12 = ((RecyclerView.C9414o) view.getLayoutParams()).f33775b.left + ((RecyclerView.C9414o) view.getLayoutParams()).f33775b.right;
            c6755c.f22921e += i12;
            c6755c.f22922f += i12;
        } else {
            int i13 = ((RecyclerView.C9414o) view.getLayoutParams()).f33775b.top + ((RecyclerView.C9414o) view.getLayoutParams()).f33775b.bottom;
            c6755c.f22921e += i13;
            c6755c.f22922f += i13;
        }
    }

    /* JADX INFO: renamed from: b1 */
    public final View m20289b1(int i10) {
        View viewM20292e1 = m20292e1(m13579J() - 1, -1, i10);
        if (viewM20292e1 == null) {
            return null;
        }
        return m20290c1(viewM20292e1, this.f54071X.get(this.f54072Y.f54119c[RecyclerView.AbstractC9413n.m13566V(viewM20292e1)]));
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: c */
    public final int mo9059c(int i10, int i11, int i12) {
        return RecyclerView.AbstractC9413n.m13559K(mo13412r(), this.f33753H, this.f33766x, i11, i12);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX INFO: renamed from: c1 */
    public final View m20290c1(View view, C6755c c6755c) {
        boolean zMo9067l = mo9067l();
        int iM13579J = (m13579J() - c6755c.f22924h) - 1;
        for (int iM13579J2 = m13579J() - 2; iM13579J2 > iM13579J; iM13579J2--) {
            View viewM13578I = m13578I(iM13579J2);
            if (viewM13578I != null && viewM13578I.getVisibility() != 8) {
                if (!this.f54069V || zMo9067l) {
                    if (this.f54077d0.mo13788b(view) < this.f54077d0.mo13788b(viewM13578I)) {
                        view = viewM13578I;
                    }
                } else if (this.f54077d0.mo13791e(view) > this.f54077d0.mo13791e(viewM13578I)) {
                    view = viewM13578I;
                }
            }
        }
        return view;
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: d */
    public final View mo9060d(int i10) {
        View view = this.f54084k0.get(i10);
        return view != null ? view : this.f54073Z.m13616e(i10);
    }

    /* JADX INFO: renamed from: d1 */
    public final View m20291d1(int i10, int i11) {
        int i12 = i11 > i10 ? 1 : -1;
        while (i10 != i11) {
            View viewM13578I = m13578I(i10);
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int paddingRight = this.f33753H - getPaddingRight();
            int paddingBottom = this.f33754L - getPaddingBottom();
            int iM13561O = RecyclerView.AbstractC9413n.m13561O(viewM13578I) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C9414o) viewM13578I.getLayoutParams())).leftMargin;
            int iM13565S = RecyclerView.AbstractC9413n.m13565S(viewM13578I) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C9414o) viewM13578I.getLayoutParams())).topMargin;
            int iM13564R = RecyclerView.AbstractC9413n.m13564R(viewM13578I) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C9414o) viewM13578I.getLayoutParams())).rightMargin;
            int iM13560M = RecyclerView.AbstractC9413n.m13560M(viewM13578I) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C9414o) viewM13578I.getLayoutParams())).bottomMargin;
            boolean z10 = iM13561O >= paddingRight || iM13564R >= paddingLeft;
            boolean z11 = iM13565S >= paddingBottom || iM13560M >= paddingTop;
            if (z10 && z11) {
                return viewM13578I;
            }
            i10 += i12;
        }
        return null;
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: e */
    public final int mo9061e(int i10, int i11, int i12) {
        return RecyclerView.AbstractC9413n.m13559K(mo13414s(), this.f33754L, this.f33767y, i11, i12);
    }

    /* JADX INFO: renamed from: e1 */
    public final View m20292e1(int i10, int i11, int i12) {
        int iM13566V;
        m20285X0();
        if (this.f54075b0 == null) {
            C16475c c16475c = new C16475c();
            c16475c.f54113h = 1;
            this.f54075b0 = c16475c;
        }
        int iMo13797k = this.f54077d0.mo13797k();
        int iMo13793g = this.f54077d0.mo13793g();
        int i13 = i11 <= i10 ? -1 : 1;
        View view = null;
        View view2 = null;
        while (i10 != i11) {
            View viewM13578I = m13578I(i10);
            if (viewM13578I != null && (iM13566V = RecyclerView.AbstractC9413n.m13566V(viewM13578I)) >= 0 && iM13566V < i12) {
                if (((RecyclerView.C9414o) viewM13578I.getLayoutParams()).f33774a.m13521j()) {
                    if (view2 == null) {
                        view2 = viewM13578I;
                    }
                } else {
                    if (this.f54077d0.mo13791e(viewM13578I) >= iMo13797k && this.f54077d0.mo13788b(viewM13578I) <= iMo13793g) {
                        return viewM13578I;
                    }
                    if (view == null) {
                        view = viewM13578I;
                    }
                }
            }
            i10 += i13;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: f0 */
    public final void mo13594f0(RecyclerView.AbstractC9405f abstractC9405f) {
        m13604z0();
    }

    /* JADX INFO: renamed from: f1 */
    public final int m20293f1(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z, boolean z10) {
        int iM20295h1;
        int iMo13793g;
        if (mo9067l() || !this.f54069V) {
            int iMo13793g2 = this.f54077d0.mo13793g() - i10;
            if (iMo13793g2 <= 0) {
                return 0;
            }
            iM20295h1 = -m20295h1(-iMo13793g2, c9420u, c9425z);
        } else {
            int iMo13797k = i10 - this.f54077d0.mo13797k();
            if (iMo13797k <= 0) {
                return 0;
            }
            iM20295h1 = m20295h1(iMo13797k, c9420u, c9425z);
        }
        int i11 = i10 + iM20295h1;
        if (!z10 || (iMo13793g = this.f54077d0.mo13793g() - i11) <= 0) {
            return iM20295h1;
        }
        this.f54077d0.mo13801p(iMo13793g);
        return iMo13793g + iM20295h1;
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: g */
    public final void mo9062g(View view, int i10) {
        this.f54084k0.put(i10, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: g0 */
    public final void mo13595g0(RecyclerView recyclerView) {
        this.f54086m0 = (View) recyclerView.getParent();
    }

    /* JADX INFO: renamed from: g1 */
    public final int m20294g1(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z, boolean z10) {
        int iM20295h1;
        int iMo13797k;
        if (mo9067l() || !this.f54069V) {
            int iMo13797k2 = i10 - this.f54077d0.mo13797k();
            if (iMo13797k2 <= 0) {
                return 0;
            }
            iM20295h1 = -m20295h1(iMo13797k2, c9420u, c9425z);
        } else {
            int iMo13793g = this.f54077d0.mo13793g() - i10;
            if (iMo13793g <= 0) {
                return 0;
            }
            iM20295h1 = m20295h1(-iMo13793g, c9420u, c9425z);
        }
        int i11 = i10 + iM20295h1;
        if (!z10 || (iMo13797k = i11 - this.f54077d0.mo13797k()) <= 0) {
            return iM20295h1;
        }
        this.f54077d0.mo13801p(-iMo13797k);
        return iM20295h1 - iMo13797k;
    }

    @Override // p432Ud.InterfaceC6753a
    public final int getAlignContent() {
        return 5;
    }

    @Override // p432Ud.InterfaceC6753a
    public final int getAlignItems() {
        return this.f54067T;
    }

    @Override // p432Ud.InterfaceC6753a
    public final int getFlexDirection() {
        return this.f54065M;
    }

    @Override // p432Ud.InterfaceC6753a
    public final int getFlexItemCount() {
        return this.f54074a0.m13638b();
    }

    @Override // p432Ud.InterfaceC6753a
    public final List<C6755c> getFlexLinesInternal() {
        return this.f54071X;
    }

    @Override // p432Ud.InterfaceC6753a
    public final int getFlexWrap() {
        return this.f54066Q;
    }

    @Override // p432Ud.InterfaceC6753a
    public final int getLargestMainSize() {
        if (this.f54071X.size() == 0) {
            return 0;
        }
        int size = this.f54071X.size();
        int iMax = Integer.MIN_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            iMax = Math.max(iMax, this.f54071X.get(i10).f22921e);
        }
        return iMax;
    }

    @Override // p432Ud.InterfaceC6753a
    public final int getMaxLine() {
        return this.f54068U;
    }

    @Override // p432Ud.InterfaceC6753a
    public final int getSumOfCrossSize() {
        int size = this.f54071X.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += this.f54071X.get(i11).f22923g;
        }
        return i10;
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: h */
    public final int mo9063h(View view) {
        return mo9067l() ? ((RecyclerView.C9414o) view.getLayoutParams()).f33775b.top + ((RecyclerView.C9414o) view.getLayoutParams()).f33775b.bottom : ((RecyclerView.C9414o) view.getLayoutParams()).f33775b.left + ((RecyclerView.C9414o) view.getLayoutParams()).f33775b.right;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x01ed  */
    /* JADX INFO: renamed from: h1 */
    public final int m20295h1(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        int i11;
        if (m13579J() != 0 && i10 != 0) {
            m20285X0();
            this.f54075b0.f54114i = true;
            boolean z10 = !mo9067l() && this.f54069V;
            int i12 = (!z10 ? i10 > 0 : i10 < 0) ? -1 : 1;
            int iAbs = Math.abs(i10);
            this.f54075b0.f54113h = i12;
            boolean zMo9067l = mo9067l();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f33753H, this.f33766x);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.f33754L, this.f33767y);
            boolean z11 = !zMo9067l && this.f54069V;
            C16477a c16477a = this.f54072Y;
            if (i12 == 1) {
                View viewM13578I = m13578I(m13579J() - 1);
                if (viewM13578I != null) {
                    this.f54075b0.f54110e = this.f54077d0.mo13788b(viewM13578I);
                    int iM13566V = RecyclerView.AbstractC9413n.m13566V(viewM13578I);
                    View viewM20290c1 = m20290c1(viewM13578I, this.f54071X.get(c16477a.f54119c[iM13566V]));
                    C16475c c16475c = this.f54075b0;
                    c16475c.getClass();
                    int i13 = iM13566V + 1;
                    c16475c.f54109d = i13;
                    int[] iArr = c16477a.f54119c;
                    if (iArr.length <= i13) {
                        c16475c.f54108c = -1;
                    } else {
                        c16475c.f54108c = iArr[i13];
                    }
                    if (z11) {
                        c16475c.f54110e = this.f54077d0.mo13791e(viewM20290c1);
                        this.f54075b0.f54111f = this.f54077d0.mo13797k() + (-this.f54077d0.mo13791e(viewM20290c1));
                        C16475c c16475c2 = this.f54075b0;
                        c16475c2.f54111f = Math.max(c16475c2.f54111f, 0);
                    } else {
                        c16475c.f54110e = this.f54077d0.mo13788b(viewM20290c1);
                        this.f54075b0.f54111f = this.f54077d0.mo13788b(viewM20290c1) - this.f54077d0.mo13793g();
                    }
                    int i14 = this.f54075b0.f54108c;
                    if ((i14 == -1 || i14 > this.f54071X.size() - 1) && this.f54075b0.f54109d <= this.f54074a0.m13638b()) {
                        C16475c c16475c3 = this.f54075b0;
                        int i15 = iAbs - c16475c3.f54111f;
                        C16477a.a aVar = this.f54088o0;
                        aVar.f54122a = null;
                        aVar.f54123b = 0;
                        if (i15 > 0) {
                            if (zMo9067l) {
                                this.f54072Y.m20308b(aVar, iMakeMeasureSpec, iMakeMeasureSpec2, i15, c16475c3.f54109d, -1, this.f54071X);
                            } else {
                                this.f54072Y.m20308b(aVar, iMakeMeasureSpec2, iMakeMeasureSpec, i15, c16475c3.f54109d, -1, this.f54071X);
                                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                                iMakeMeasureSpec = iMakeMeasureSpec;
                            }
                            c16477a.m20313h(iMakeMeasureSpec, iMakeMeasureSpec2, this.f54075b0.f54109d);
                            c16477a.m20325u(this.f54075b0.f54109d);
                        }
                    }
                    C16475c c16475c4 = this.f54075b0;
                    c16475c4.f54106a = iAbs - c16475c4.f54111f;
                }
            } else {
                View viewM13578I2 = m13578I(0);
                if (viewM13578I2 != null) {
                    this.f54075b0.f54110e = this.f54077d0.mo13791e(viewM13578I2);
                    int iM13566V2 = RecyclerView.AbstractC9413n.m13566V(viewM13578I2);
                    View viewM20288a1 = m20288a1(viewM13578I2, this.f54071X.get(c16477a.f54119c[iM13566V2]));
                    C16475c c16475c5 = this.f54075b0;
                    c16475c5.getClass();
                    int i16 = c16477a.f54119c[iM13566V2];
                    if (i16 == -1) {
                        i16 = 0;
                    }
                    if (i16 > 0) {
                        this.f54075b0.f54109d = iM13566V2 - this.f54071X.get(i16 - 1).f22924h;
                    } else {
                        c16475c5.f54109d = -1;
                    }
                    C16475c c16475c6 = this.f54075b0;
                    c16475c6.f54108c = i16 > 0 ? i16 - 1 : 0;
                    if (z11) {
                        c16475c6.f54110e = this.f54077d0.mo13788b(viewM20288a1);
                        this.f54075b0.f54111f = this.f54077d0.mo13788b(viewM20288a1) - this.f54077d0.mo13793g();
                        C16475c c16475c7 = this.f54075b0;
                        c16475c7.f54111f = Math.max(c16475c7.f54111f, 0);
                    } else {
                        c16475c6.f54110e = this.f54077d0.mo13791e(viewM20288a1);
                        this.f54075b0.f54111f = this.f54077d0.mo13797k() + (-this.f54077d0.mo13791e(viewM20288a1));
                    }
                    C16475c c16475c8 = this.f54075b0;
                    c16475c8.f54106a = iAbs - c16475c8.f54111f;
                }
            }
            C16475c c16475c9 = this.f54075b0;
            int iM20286Y0 = m20286Y0(c9420u, c9425z, c16475c9) + c16475c9.f54111f;
            if (iM20286Y0 >= 0) {
                if (z10) {
                    if (iAbs > iM20286Y0) {
                        i11 = (-i12) * iM20286Y0;
                    } else {
                        i11 = i10;
                    }
                } else if (iAbs > iM20286Y0) {
                    i11 = i12 * iM20286Y0;
                } else {
                    i11 = i10;
                }
                this.f54077d0.mo13801p(-i11);
                this.f54075b0.f54112g = i11;
                return i11;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: i1 */
    public final int m20296i1(int i10) {
        if (m13579J() == 0 || i10 == 0) {
            return 0;
        }
        m20285X0();
        boolean zMo9067l = mo9067l();
        View view = this.f54086m0;
        int width = zMo9067l ? view.getWidth() : view.getHeight();
        int i11 = zMo9067l ? this.f33753H : this.f33754L;
        int iM13589U = m13589U();
        C16473a c16473a = this.f54076c0;
        if (iM13589U == 1) {
            int iAbs = Math.abs(i10);
            if (i10 < 0) {
                return -Math.min((i11 + c16473a.f54092d) - width, iAbs);
            }
            int i12 = c16473a.f54092d;
            if (i12 + i10 > 0) {
                return -i12;
            }
        } else {
            if (i10 > 0) {
                return Math.min((i11 - c16473a.f54092d) - width, i10);
            }
            int i13 = c16473a.f54092d;
            if (i13 + i10 < 0) {
                return -i13;
            }
        }
        return i10;
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: j */
    public final View mo9065j(int i10) {
        return mo9060d(i10);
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
    /* JADX INFO: renamed from: j1 */
    public final void m20297j1(RecyclerView.C9420u c9420u, C16475c c16475c) {
        int iM13579J;
        int i10;
        int iM13579J2;
        int i11;
        View viewM13578I;
        int i12;
        if (c16475c.f54114i) {
            int i13 = c16475c.f54113h;
            int i14 = -1;
            C16477a c16477a = this.f54072Y;
            if (i13 == -1) {
                if (c16475c.f54111f < 0 || (iM13579J2 = m13579J()) == 0 || (viewM13578I = m13578I((i11 = iM13579J2 - 1))) == null || (i12 = c16477a.f54119c[RecyclerView.AbstractC9413n.m13566V(viewM13578I)]) == -1) {
                    return;
                }
                C6755c c6755c = this.f54071X.get(i12);
                for (int i15 = i11; i15 >= 0; i15--) {
                    View viewM13578I2 = m13578I(i15);
                    if (viewM13578I2 != null) {
                        int i16 = c16475c.f54111f;
                        if (!mo9067l() && this.f54069V) {
                            if (this.f54077d0.mo13788b(viewM13578I2) > i16) {
                                break;
                            }
                            if (c6755c.f22931o != RecyclerView.AbstractC9413n.m13566V(viewM13578I2)) {
                                continue;
                            } else if (i12 <= 0) {
                                iM13579J2 = i15;
                                break;
                            } else {
                                i12 += c16475c.f54113h;
                                c6755c = this.f54071X.get(i12);
                                iM13579J2 = i15;
                            }
                        } else {
                            if (this.f54077d0.mo13791e(viewM13578I2) < this.f54077d0.mo13792f() - i16) {
                                break;
                            }
                            if (c6755c.f22931o != RecyclerView.AbstractC9413n.m13566V(viewM13578I2)) {
                                continue;
                            } else if (i12 <= 0) {
                                iM13579J2 = i15;
                                break;
                            } else {
                                i12 += c16475c.f54113h;
                                c6755c = this.f54071X.get(i12);
                                iM13579J2 = i15;
                            }
                        }
                    }
                }
                while (i11 >= iM13579J2) {
                    m13573C0(i11, c9420u);
                    i11--;
                }
                return;
            }
            if (c16475c.f54111f >= 0 && (iM13579J = m13579J()) != 0) {
                View viewM13578I3 = m13578I(0);
                if (viewM13578I3 == null || (i10 = c16477a.f54119c[RecyclerView.AbstractC9413n.m13566V(viewM13578I3)]) == -1) {
                    return;
                }
                C6755c c6755c2 = this.f54071X.get(i10);
                for (int i17 = 0; i17 < iM13579J; i17++) {
                    View viewM13578I4 = m13578I(i17);
                    if (viewM13578I4 != null) {
                        int i18 = c16475c.f54111f;
                        if (!mo9067l() && this.f54069V) {
                            if (this.f54077d0.mo13792f() - this.f54077d0.mo13791e(viewM13578I4) > i18) {
                                break;
                            }
                            if (c6755c2.f22932p != RecyclerView.AbstractC9413n.m13566V(viewM13578I4)) {
                                continue;
                            } else if (i10 >= this.f54071X.size() - 1) {
                                i14 = i17;
                                break;
                            } else {
                                i10 += c16475c.f54113h;
                                c6755c2 = this.f54071X.get(i10);
                                i14 = i17;
                            }
                        } else {
                            if (this.f54077d0.mo13788b(viewM13578I4) > i18) {
                                break;
                            }
                            if (c6755c2.f22932p != RecyclerView.AbstractC9413n.m13566V(viewM13578I4)) {
                                continue;
                            } else if (i10 >= this.f54071X.size() - 1) {
                                i14 = i17;
                                break;
                            } else {
                                i10 += c16475c.f54113h;
                                c6755c2 = this.f54071X.get(i10);
                                i14 = i17;
                            }
                        }
                    }
                }
                while (i14 >= 0) {
                    m13573C0(i14, c9420u);
                    i14--;
                }
            }
        }
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: k */
    public final int mo9066k(View view, int i10, int i11) {
        return mo9067l() ? ((RecyclerView.C9414o) view.getLayoutParams()).f33775b.left + ((RecyclerView.C9414o) view.getLayoutParams()).f33775b.right : ((RecyclerView.C9414o) view.getLayoutParams()).f33775b.top + ((RecyclerView.C9414o) view.getLayoutParams()).f33775b.bottom;
    }

    /* JADX INFO: renamed from: k1 */
    public final void m20298k1(int i10) {
        if (this.f54065M != i10) {
            m13604z0();
            this.f54065M = i10;
            this.f54077d0 = null;
            this.f54078e0 = null;
            this.f54071X.clear();
            C16473a c16473a = this.f54076c0;
            C16473a.m20304b(c16473a);
            c16473a.f54092d = 0;
            m13577F0();
        }
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: l */
    public final boolean mo9067l() {
        int i10 = this.f54065M;
        return i10 == 0 || i10 == 1;
    }

    /* JADX INFO: renamed from: l1 */
    public final boolean m20299l1(View view, int i10, int i11, C16474b c16474b) {
        return (!view.isLayoutRequested() && this.f33762h && m20281a0(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) c16474b).width) && m20281a0(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) c16474b).height)) ? false : true;
    }

    /* JADX INFO: renamed from: m1 */
    public final void m20300m1(int i10) {
        View viewM20291d1 = m20291d1(m13579J() - 1, -1);
        if (i10 >= (viewM20291d1 != null ? RecyclerView.AbstractC9413n.m13566V(viewM20291d1) : -1)) {
            return;
        }
        int iM13579J = m13579J();
        C16477a c16477a = this.f54072Y;
        c16477a.m20315j(iM13579J);
        c16477a.m20316k(iM13579J);
        c16477a.m20314i(iM13579J);
        if (i10 >= c16477a.f54119c.length) {
            return;
        }
        this.f54087n0 = i10;
        View viewM13578I = m13578I(0);
        if (viewM13578I == null) {
            return;
        }
        this.f54080g0 = RecyclerView.AbstractC9413n.m13566V(viewM13578I);
        if (mo9067l() || !this.f54069V) {
            this.f54081h0 = this.f54077d0.mo13791e(viewM13578I) - this.f54077d0.mo13797k();
        } else {
            this.f54081h0 = this.f54077d0.mo13794h() + this.f54077d0.mo13788b(viewM13578I);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: n0 */
    public final void mo13349n0(int i10, int i11) {
        m20300m1(i10);
    }

    /* JADX INFO: renamed from: n1 */
    public final void m20301n1(C16473a c16473a, boolean z10, boolean z11) {
        int i10;
        if (z11) {
            int i11 = mo9067l() ? this.f33767y : this.f33766x;
            this.f54075b0.f54107b = i11 == 0 || i11 == Integer.MIN_VALUE;
        } else {
            this.f54075b0.f54107b = false;
        }
        if (mo9067l() || !this.f54069V) {
            this.f54075b0.f54106a = this.f54077d0.mo13793g() - c16473a.f54091c;
        } else {
            this.f54075b0.f54106a = c16473a.f54091c - getPaddingRight();
        }
        C16475c c16475c = this.f54075b0;
        c16475c.f54109d = c16473a.f54089a;
        c16475c.f54113h = 1;
        c16475c.f54110e = c16473a.f54091c;
        c16475c.f54111f = Integer.MIN_VALUE;
        c16475c.f54108c = c16473a.f54090b;
        if (!z10 || this.f54071X.size() <= 1 || (i10 = c16473a.f54090b) < 0 || i10 >= this.f54071X.size() - 1) {
            return;
        }
        C6755c c6755c = this.f54071X.get(c16473a.f54090b);
        C16475c c16475c2 = this.f54075b0;
        c16475c2.f54108c++;
        c16475c2.f54109d += c6755c.f22924h;
    }

    /* JADX INFO: renamed from: o1 */
    public final void m20302o1(C16473a c16473a, boolean z10, boolean z11) {
        if (z11) {
            int i10 = mo9067l() ? this.f33767y : this.f33766x;
            this.f54075b0.f54107b = i10 == 0 || i10 == Integer.MIN_VALUE;
        } else {
            this.f54075b0.f54107b = false;
        }
        if (mo9067l() || !this.f54069V) {
            this.f54075b0.f54106a = c16473a.f54091c - this.f54077d0.mo13797k();
        } else {
            this.f54075b0.f54106a = (this.f54086m0.getWidth() - c16473a.f54091c) - this.f54077d0.mo13797k();
        }
        C16475c c16475c = this.f54075b0;
        c16475c.f54109d = c16473a.f54089a;
        c16475c.f54113h = -1;
        c16475c.f54110e = c16473a.f54091c;
        c16475c.f54111f = Integer.MIN_VALUE;
        int i11 = c16473a.f54090b;
        c16475c.f54108c = i11;
        if (!z10 || i11 <= 0) {
            return;
        }
        int size = this.f54071X.size();
        int i12 = c16473a.f54090b;
        if (size > i12) {
            C6755c c6755c = this.f54071X.get(i12);
            C16475c c16475c2 = this.f54075b0;
            c16475c2.f54108c--;
            c16475c2.f54109d -= c6755c.f22924h;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: p0 */
    public final void mo13352p0(int i10, int i11) {
        m20300m1(Math.min(i10, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: q0 */
    public final void mo13354q0(int i10, int i11) {
        m20300m1(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: r */
    public final boolean mo13412r() {
        if (this.f54066Q == 0) {
            return mo9067l();
        }
        if (!mo9067l()) {
            return true;
        }
        int i10 = this.f33753H;
        View view = this.f54086m0;
        return i10 > (view != null ? view.getWidth() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: r0 */
    public final void mo13601r0(int i10) {
        m20300m1(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: s */
    public final boolean mo13414s() {
        if (this.f54066Q == 0) {
            return !mo9067l();
        }
        if (!mo9067l()) {
            int i10 = this.f33754L;
            View view = this.f54086m0;
            if (i10 <= (view != null ? view.getHeight() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: s0 */
    public final void mo13355s0(RecyclerView recyclerView, int i10, int i11) {
        m20300m1(i10);
        m20300m1(i10);
    }

    @Override // p432Ud.InterfaceC6753a
    public final void setFlexLines(List<C6755c> list) {
        this.f54071X = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: t */
    public final boolean mo13356t(RecyclerView.C9414o c9414o) {
        return c9414o instanceof C16474b;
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
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: t0 */
    public final void mo13357t0(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        View viewM20287Z0;
        FlexboxLayoutManager flexboxLayoutManager;
        AbstractC9457z abstractC9457z;
        int iM13566V;
        int i10;
        int size;
        int i11;
        int i12;
        View viewMo13383E;
        View viewM13578I;
        boolean z10;
        int iMo13791e;
        boolean z11;
        int i13;
        int i14;
        int i15;
        int i16;
        this.f54073Z = c9420u;
        this.f54074a0 = c9425z;
        int iM13638b = c9425z.m13638b();
        if (iM13638b == 0 && c9425z.f33814g) {
            return;
        }
        int iM13589U = m13589U();
        int i17 = this.f54065M;
        if (i17 == 0) {
            this.f54069V = iM13589U == 1;
            this.f54070W = this.f54066Q == 2;
        } else if (i17 == 1) {
            this.f54069V = iM13589U != 1;
            this.f54070W = this.f54066Q == 2;
        } else if (i17 == 2) {
            boolean z12 = iM13589U == 1;
            this.f54069V = z12;
            if (this.f54066Q == 2) {
                this.f54069V = !z12;
            }
            this.f54070W = false;
        } else if (i17 != 3) {
            this.f54069V = false;
            this.f54070W = false;
        } else {
            boolean z13 = iM13589U == 1;
            this.f54069V = z13;
            if (this.f54066Q == 2) {
                this.f54069V = !z13;
            }
            this.f54070W = true;
        }
        m20285X0();
        if (this.f54075b0 == null) {
            C16475c c16475c = new C16475c();
            c16475c.f54113h = 1;
            this.f54075b0 = c16475c;
        }
        C16477a c16477a = this.f54072Y;
        c16477a.m20315j(iM13638b);
        c16477a.m20316k(iM13638b);
        c16477a.m20314i(iM13638b);
        this.f54075b0.f54114i = false;
        C16476d c16476d = this.f54079f0;
        if (c16476d != null && (i16 = c16476d.f54115a) >= 0 && i16 < iM13638b) {
            this.f54080g0 = i16;
        }
        C16473a c16473a = this.f54076c0;
        if (!c16473a.f54094f || this.f54080g0 != -1 || c16476d != null) {
            C16473a.m20304b(c16473a);
            C16476d c16476d2 = this.f54079f0;
            if (c9425z.f33814g || (i12 = this.f54080g0) == -1) {
                if (m13579J() != 0) {
                    if (c16473a.f54093e) {
                        viewM20287Z0 = m20289b1(c9425z.m13638b());
                    } else {
                        viewM20287Z0 = m20287Z0(c9425z.m13638b());
                    }
                    if (viewM20287Z0 != null) {
                        flexboxLayoutManager = FlexboxLayoutManager.this;
                        if (flexboxLayoutManager.f54066Q == 0) {
                            abstractC9457z = flexboxLayoutManager.f54078e0;
                        } else {
                            abstractC9457z = flexboxLayoutManager.f54077d0;
                        }
                        if (flexboxLayoutManager.mo9067l() && flexboxLayoutManager.f54069V) {
                            if (c16473a.f54093e) {
                                c16473a.f54091c = abstractC9457z.m13803m() + abstractC9457z.mo13791e(viewM20287Z0);
                            } else {
                                c16473a.f54091c = abstractC9457z.mo13788b(viewM20287Z0);
                            }
                        } else if (c16473a.f54093e) {
                            c16473a.f54091c = abstractC9457z.m13803m() + abstractC9457z.mo13788b(viewM20287Z0);
                        } else {
                            c16473a.f54091c = abstractC9457z.mo13791e(viewM20287Z0);
                        }
                        iM13566V = RecyclerView.AbstractC9413n.m13566V(viewM20287Z0);
                        c16473a.f54089a = iM13566V;
                        c16473a.f54095g = false;
                        int[] iArr = flexboxLayoutManager.f54072Y.f54119c;
                        if (iM13566V == -1) {
                            iM13566V = 0;
                        }
                        i10 = iArr[iM13566V];
                        if (i10 == -1) {
                            i10 = 0;
                        }
                        c16473a.f54090b = i10;
                        size = flexboxLayoutManager.f54071X.size();
                        i11 = c16473a.f54090b;
                        if (size > i11) {
                            c16473a.f54089a = flexboxLayoutManager.f54071X.get(i11).f22931o;
                        }
                    } else {
                        C16473a.m20303a(c16473a);
                        c16473a.f54089a = 0;
                        c16473a.f54090b = 0;
                    }
                } else {
                    C16473a.m20303a(c16473a);
                    c16473a.f54089a = 0;
                    c16473a.f54090b = 0;
                }
            } else if (i12 < 0 || i12 >= c9425z.m13638b()) {
                this.f54080g0 = -1;
                this.f54081h0 = Integer.MIN_VALUE;
                if (m13579J() != 0) {
                    if (c16473a.f54093e) {
                        viewM20287Z0 = m20289b1(c9425z.m13638b());
                    } else {
                        viewM20287Z0 = m20287Z0(c9425z.m13638b());
                    }
                    if (viewM20287Z0 != null) {
                        flexboxLayoutManager = FlexboxLayoutManager.this;
                        if (flexboxLayoutManager.f54066Q == 0) {
                            abstractC9457z = flexboxLayoutManager.f54078e0;
                        } else {
                            abstractC9457z = flexboxLayoutManager.f54077d0;
                        }
                        if (flexboxLayoutManager.mo9067l()) {
                            if (c16473a.f54093e) {
                                c16473a.f54091c = abstractC9457z.m13803m() + abstractC9457z.mo13788b(viewM20287Z0);
                            } else {
                                c16473a.f54091c = abstractC9457z.mo13791e(viewM20287Z0);
                            }
                        } else if (c16473a.f54093e) {
                            c16473a.f54091c = abstractC9457z.m13803m() + abstractC9457z.mo13788b(viewM20287Z0);
                        } else {
                            c16473a.f54091c = abstractC9457z.mo13791e(viewM20287Z0);
                        }
                        iM13566V = RecyclerView.AbstractC9413n.m13566V(viewM20287Z0);
                        c16473a.f54089a = iM13566V;
                        c16473a.f54095g = false;
                        int[] iArr2 = flexboxLayoutManager.f54072Y.f54119c;
                        if (iM13566V == -1) {
                            iM13566V = 0;
                        }
                        i10 = iArr2[iM13566V];
                        if (i10 == -1) {
                            i10 = 0;
                        }
                        c16473a.f54090b = i10;
                        size = flexboxLayoutManager.f54071X.size();
                        i11 = c16473a.f54090b;
                        if (size > i11) {
                            c16473a.f54089a = flexboxLayoutManager.f54071X.get(i11).f22931o;
                        }
                    } else {
                        C16473a.m20303a(c16473a);
                        c16473a.f54089a = 0;
                        c16473a.f54090b = 0;
                    }
                } else {
                    C16473a.m20303a(c16473a);
                    c16473a.f54089a = 0;
                    c16473a.f54090b = 0;
                }
            } else {
                int i18 = this.f54080g0;
                c16473a.f54089a = i18;
                c16473a.f54090b = c16477a.f54119c[i18];
                C16476d c16476d3 = this.f54079f0;
                if (c16476d3 != null) {
                    int iM13638b2 = c9425z.m13638b();
                    int i19 = c16476d3.f54115a;
                    if (i19 >= 0 && i19 < iM13638b2) {
                        c16473a.f54091c = this.f54077d0.mo13797k() + c16476d2.f54116b;
                        c16473a.f54095g = true;
                        c16473a.f54090b = -1;
                    } else if (this.f54081h0 == Integer.MIN_VALUE) {
                        viewMo13383E = mo13383E(this.f54080g0);
                        if (viewMo13383E != null) {
                            if (m13579J() > 0 && (viewM13578I = m13578I(0)) != null) {
                                if (this.f54080g0 < RecyclerView.AbstractC9413n.m13566V(viewM13578I)) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                c16473a.f54093e = z10;
                            }
                            C16473a.m20303a(c16473a);
                        } else if (this.f54077d0.mo13789c(viewMo13383E) > this.f54077d0.mo13798l()) {
                            C16473a.m20303a(c16473a);
                        } else if (this.f54077d0.mo13791e(viewMo13383E) - this.f54077d0.mo13797k() < 0) {
                            c16473a.f54091c = this.f54077d0.mo13797k();
                            c16473a.f54093e = false;
                        } else if (this.f54077d0.mo13793g() - this.f54077d0.mo13788b(viewMo13383E) < 0) {
                            c16473a.f54091c = this.f54077d0.mo13793g();
                            c16473a.f54093e = true;
                        } else {
                            if (c16473a.f54093e) {
                                iMo13791e = this.f54077d0.m13803m() + this.f54077d0.mo13788b(viewMo13383E);
                            } else {
                                iMo13791e = this.f54077d0.mo13791e(viewMo13383E);
                            }
                            c16473a.f54091c = iMo13791e;
                        }
                    } else if (mo9067l() && this.f54069V) {
                        c16473a.f54091c = this.f54081h0 - this.f54077d0.mo13794h();
                    } else {
                        c16473a.f54091c = this.f54077d0.mo13797k() + this.f54081h0;
                    }
                } else if (this.f54081h0 == Integer.MIN_VALUE) {
                    viewMo13383E = mo13383E(this.f54080g0);
                    if (viewMo13383E != null) {
                        if (m13579J() > 0) {
                            if (this.f54080g0 < RecyclerView.AbstractC9413n.m13566V(viewM13578I)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            c16473a.f54093e = z10;
                        }
                        C16473a.m20303a(c16473a);
                    } else if (this.f54077d0.mo13789c(viewMo13383E) > this.f54077d0.mo13798l()) {
                        C16473a.m20303a(c16473a);
                    } else if (this.f54077d0.mo13791e(viewMo13383E) - this.f54077d0.mo13797k() < 0) {
                        c16473a.f54091c = this.f54077d0.mo13797k();
                        c16473a.f54093e = false;
                    } else if (this.f54077d0.mo13793g() - this.f54077d0.mo13788b(viewMo13383E) < 0) {
                        c16473a.f54091c = this.f54077d0.mo13793g();
                        c16473a.f54093e = true;
                    } else {
                        if (c16473a.f54093e) {
                            iMo13791e = this.f54077d0.m13803m() + this.f54077d0.mo13788b(viewMo13383E);
                        } else {
                            iMo13791e = this.f54077d0.mo13791e(viewMo13383E);
                        }
                        c16473a.f54091c = iMo13791e;
                    }
                } else if (mo9067l()) {
                    c16473a.f54091c = this.f54077d0.mo13797k() + this.f54081h0;
                } else {
                    c16473a.f54091c = this.f54077d0.mo13797k() + this.f54081h0;
                }
            }
            c16473a.f54094f = true;
        }
        m13574D(c9420u);
        if (c16473a.f54093e) {
            m20302o1(c16473a, false, true);
        } else {
            m20301n1(c16473a, false, true);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f33753H, this.f33766x);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.f33754L, this.f33767y);
        int i20 = this.f33753H;
        int i21 = this.f33754L;
        boolean zMo9067l = mo9067l();
        Context context = this.f54085l0;
        if (zMo9067l) {
            int i22 = this.f54082i0;
            z11 = (i22 == Integer.MIN_VALUE || i22 == i20) ? false : true;
            C16475c c16475c2 = this.f54075b0;
            i13 = c16475c2.f54107b ? context.getResources().getDisplayMetrics().heightPixels : c16475c2.f54106a;
        } else {
            int i23 = this.f54083j0;
            z11 = (i23 == Integer.MIN_VALUE || i23 == i21) ? false : true;
            C16475c c16475c3 = this.f54075b0;
            i13 = c16475c3.f54107b ? context.getResources().getDisplayMetrics().widthPixels : c16475c3.f54106a;
        }
        int i24 = i13;
        this.f54082i0 = i20;
        this.f54083j0 = i21;
        int i25 = this.f54087n0;
        C16477a.a aVar = this.f54088o0;
        if (i25 != -1 || (this.f54080g0 == -1 && !z11)) {
            int iMin = i25 != -1 ? Math.min(i25, c16473a.f54089a) : c16473a.f54089a;
            aVar.f54122a = null;
            aVar.f54123b = 0;
            if (mo9067l()) {
                if (this.f54071X.size() > 0) {
                    c16477a.m20310d(iMin, this.f54071X);
                    this.f54072Y.m20308b(this.f54088o0, iMakeMeasureSpec, iMakeMeasureSpec2, i24, iMin, c16473a.f54089a, this.f54071X);
                } else {
                    c16477a.m20314i(iM13638b);
                    this.f54072Y.m20308b(this.f54088o0, iMakeMeasureSpec, iMakeMeasureSpec2, i24, 0, -1, this.f54071X);
                }
            } else if (this.f54071X.size() > 0) {
                c16477a.m20310d(iMin, this.f54071X);
                int i26 = iMin;
                this.f54072Y.m20308b(this.f54088o0, iMakeMeasureSpec2, iMakeMeasureSpec, i24, i26, c16473a.f54089a, this.f54071X);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
                iMin = i26;
            } else {
                c16477a.m20314i(iM13638b);
                this.f54072Y.m20308b(this.f54088o0, iMakeMeasureSpec2, iMakeMeasureSpec, i24, 0, -1, this.f54071X);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
            }
            this.f54071X = aVar.f54122a;
            c16477a.m20313h(iMakeMeasureSpec, iMakeMeasureSpec2, iMin);
            c16477a.m20325u(iMin);
        } else if (!c16473a.f54093e) {
            this.f54071X.clear();
            aVar.f54122a = null;
            aVar.f54123b = 0;
            if (mo9067l()) {
                this.f54072Y.m20308b(this.f54088o0, iMakeMeasureSpec, iMakeMeasureSpec2, i24, 0, c16473a.f54089a, this.f54071X);
            } else {
                this.f54072Y.m20308b(this.f54088o0, iMakeMeasureSpec2, iMakeMeasureSpec, i24, 0, c16473a.f54089a, this.f54071X);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
            }
            this.f54071X = aVar.f54122a;
            c16477a.m20313h(iMakeMeasureSpec, iMakeMeasureSpec2, 0);
            c16477a.m20325u(0);
            int i27 = c16477a.f54119c[c16473a.f54089a];
            c16473a.f54090b = i27;
            this.f54075b0.f54108c = i27;
        }
        m20286Y0(c9420u, c9425z, this.f54075b0);
        if (c16473a.f54093e) {
            i15 = this.f54075b0.f54110e;
            m20301n1(c16473a, true, false);
            m20286Y0(c9420u, c9425z, this.f54075b0);
            i14 = this.f54075b0.f54110e;
        } else {
            i14 = this.f54075b0.f54110e;
            m20302o1(c16473a, true, false);
            m20286Y0(c9420u, c9425z, this.f54075b0);
            i15 = this.f54075b0.f54110e;
        }
        if (m13579J() > 0) {
            if (c16473a.f54093e) {
                m20294g1(m20293f1(i14, c9420u, c9425z, true) + i15, c9420u, c9425z, false);
            } else {
                m20293f1(m20294g1(i15, c9420u, c9425z, true) + i14, c9420u, c9425z, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: u0 */
    public final void mo13358u0(RecyclerView.C9425z c9425z) {
        this.f54079f0 = null;
        this.f54080g0 = -1;
        this.f54081h0 = Integer.MIN_VALUE;
        this.f54087n0 = -1;
        C16473a.m20304b(this.f54076c0);
        this.f54084k0.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: v0 */
    public final void mo13419v0(Parcelable parcelable) {
        if (parcelable instanceof C16476d) {
            this.f54079f0 = (C16476d) parcelable;
            m13577F0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: w0 */
    public final Parcelable mo13422w0() {
        C16476d c16476d = this.f54079f0;
        if (c16476d != null) {
            C16476d c16476d2 = new C16476d();
            c16476d2.f54115a = c16476d.f54115a;
            c16476d2.f54116b = c16476d.f54116b;
            return c16476d2;
        }
        C16476d c16476d3 = new C16476d();
        if (m13579J() <= 0) {
            c16476d3.f54115a = -1;
            return c16476d3;
        }
        View viewM13578I = m13578I(0);
        c16476d3.f54115a = RecyclerView.AbstractC9413n.m13566V(viewM13578I);
        c16476d3.f54116b = this.f54077d0.mo13791e(viewM13578I) - this.f54077d0.mo13797k();
        return c16476d3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: x */
    public final int mo13423x(RecyclerView.C9425z c9425z) {
        return m20282U0(c9425z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: y */
    public final int mo13360y(RecyclerView.C9425z c9425z) {
        return m20283V0(c9425z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: z */
    public final int mo13361z(RecyclerView.C9425z c9425z) {
        return m20284W0(c9425z);
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: i */
    public final void mo9064i(C6755c c6755c) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: h0 */
    public final void mo13402h0(RecyclerView recyclerView, RecyclerView.C9420u c9420u) {
    }
}
