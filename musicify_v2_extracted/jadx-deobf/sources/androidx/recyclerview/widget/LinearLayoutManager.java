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
import p118F9.C1357c;
import p179I8.C2316a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.AbstractC9413n implements C9447p.g, RecyclerView.AbstractC9424y.b {

    /* JADX INFO: renamed from: M */
    public int f33586M;

    /* JADX INFO: renamed from: Q */
    public C9394c f33587Q;

    /* JADX INFO: renamed from: T */
    public AbstractC9457z f33588T;

    /* JADX INFO: renamed from: U */
    public boolean f33589U;

    /* JADX INFO: renamed from: V */
    public final boolean f33590V;

    /* JADX INFO: renamed from: W */
    public boolean f33591W;

    /* JADX INFO: renamed from: X */
    public boolean f33592X;

    /* JADX INFO: renamed from: Y */
    public final boolean f33593Y;

    /* JADX INFO: renamed from: Z */
    public int f33594Z;

    /* JADX INFO: renamed from: a0 */
    public int f33595a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f33596b0;

    /* JADX INFO: renamed from: c0 */
    public C9395d f33597c0;

    /* JADX INFO: renamed from: d0 */
    public final C9392a f33598d0;

    /* JADX INFO: renamed from: e0 */
    public final C9393b f33599e0;

    /* JADX INFO: renamed from: f0 */
    public int f33600f0;

    /* JADX INFO: renamed from: g0 */
    public final int[] f33601g0;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9392a {

        /* JADX INFO: renamed from: a */
        public AbstractC9457z f33602a;

        /* JADX INFO: renamed from: b */
        public int f33603b;

        /* JADX INFO: renamed from: c */
        public int f33604c;

        /* JADX INFO: renamed from: d */
        public boolean f33605d;

        /* JADX INFO: renamed from: e */
        public boolean f33606e;

        public C9392a() {
            m13430d();
        }

        /* JADX INFO: renamed from: a */
        public final void m13427a() {
            this.f33604c = this.f33605d ? this.f33602a.mo13793g() : this.f33602a.mo13797k();
        }

        /* JADX INFO: renamed from: b */
        public final void m13428b(View view, int i10) {
            if (this.f33605d) {
                this.f33604c = this.f33602a.m13803m() + this.f33602a.mo13788b(view);
            } else {
                this.f33604c = this.f33602a.mo13791e(view);
            }
            this.f33603b = i10;
        }

        /* JADX INFO: renamed from: c */
        public final void m13429c(View view, int i10) {
            int iM13803m = this.f33602a.m13803m();
            if (iM13803m >= 0) {
                m13428b(view, i10);
                return;
            }
            this.f33603b = i10;
            if (!this.f33605d) {
                int iMo13791e = this.f33602a.mo13791e(view);
                int iMo13797k = iMo13791e - this.f33602a.mo13797k();
                this.f33604c = iMo13791e;
                if (iMo13797k > 0) {
                    int iMo13793g = (this.f33602a.mo13793g() - Math.min(0, (this.f33602a.mo13793g() - iM13803m) - this.f33602a.mo13788b(view))) - (this.f33602a.mo13789c(view) + iMo13791e);
                    if (iMo13793g < 0) {
                        this.f33604c -= Math.min(iMo13797k, -iMo13793g);
                        return;
                    }
                    return;
                }
                return;
            }
            int iMo13793g2 = (this.f33602a.mo13793g() - iM13803m) - this.f33602a.mo13788b(view);
            this.f33604c = this.f33602a.mo13793g() - iMo13793g2;
            if (iMo13793g2 > 0) {
                int iMo13789c = this.f33604c - this.f33602a.mo13789c(view);
                int iMo13797k2 = this.f33602a.mo13797k();
                int iMin = iMo13789c - (Math.min(this.f33602a.mo13791e(view) - iMo13797k2, 0) + iMo13797k2);
                if (iMin < 0) {
                    this.f33604c = Math.min(iMo13793g2, -iMin) + this.f33604c;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m13430d() {
            this.f33603b = -1;
            this.f33604c = Integer.MIN_VALUE;
            this.f33605d = false;
            this.f33606e = false;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("AnchorInfo{mPosition=");
            sb2.append(this.f33603b);
            sb2.append(", mCoordinate=");
            sb2.append(this.f33604c);
            sb2.append(", mLayoutFromEnd=");
            sb2.append(this.f33605d);
            sb2.append(", mValid=");
            return C2316a.m3648a(sb2, this.f33606e, '}');
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9393b {

        /* JADX INFO: renamed from: a */
        public int f33607a;

        /* JADX INFO: renamed from: b */
        public boolean f33608b;

        /* JADX INFO: renamed from: c */
        public boolean f33609c;

        /* JADX INFO: renamed from: d */
        public boolean f33610d;
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9394c {

        /* JADX INFO: renamed from: a */
        public boolean f33611a;

        /* JADX INFO: renamed from: b */
        public int f33612b;

        /* JADX INFO: renamed from: c */
        public int f33613c;

        /* JADX INFO: renamed from: d */
        public int f33614d;

        /* JADX INFO: renamed from: e */
        public int f33615e;

        /* JADX INFO: renamed from: f */
        public int f33616f;

        /* JADX INFO: renamed from: g */
        public int f33617g;

        /* JADX INFO: renamed from: h */
        public int f33618h;

        /* JADX INFO: renamed from: i */
        public int f33619i;

        /* JADX INFO: renamed from: j */
        public int f33620j;

        /* JADX INFO: renamed from: k */
        public List<RecyclerView.AbstractC9399D> f33621k;

        /* JADX INFO: renamed from: l */
        public boolean f33622l;

        /* JADX INFO: renamed from: a */
        public final void m13431a(View view) {
            int iM13515d;
            int size = this.f33621k.size();
            View view2 = null;
            int i10 = Log.LOG_LEVEL_OFF;
            for (int i11 = 0; i11 < size; i11++) {
                View view3 = this.f33621k.get(i11).f33718a;
                RecyclerView.C9414o c9414o = (RecyclerView.C9414o) view3.getLayoutParams();
                if (view3 != view && !c9414o.f33774a.m13521j() && (iM13515d = (c9414o.f33774a.m13515d() - this.f33614d) * this.f33615e) >= 0 && iM13515d < i10) {
                    view2 = view3;
                    if (iM13515d == 0) {
                        break;
                    } else {
                        i10 = iM13515d;
                    }
                }
            }
            if (view2 == null) {
                this.f33614d = -1;
            } else {
                this.f33614d = ((RecyclerView.C9414o) view2.getLayoutParams()).f33774a.m13515d();
            }
        }

        /* JADX INFO: renamed from: b */
        public final View m13432b(RecyclerView.C9420u c9420u) {
            List<RecyclerView.AbstractC9399D> list = this.f33621k;
            if (list == null) {
                View viewM13616e = c9420u.m13616e(this.f33614d);
                this.f33614d += this.f33615e;
                return viewM13616e;
            }
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = this.f33621k.get(i10).f33718a;
                RecyclerView.C9414o c9414o = (RecyclerView.C9414o) view.getLayoutParams();
                if (!c9414o.f33774a.m13521j() && this.f33614d == c9414o.f33774a.m13515d()) {
                    m13431a(view);
                    return view;
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$d */
    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static class C9395d implements Parcelable {
        public static final Parcelable.Creator<C9395d> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public int f33623a;

        /* JADX INFO: renamed from: b */
        public int f33624b;

        /* JADX INFO: renamed from: c */
        public boolean f33625c;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<C9395d> {
            @Override // android.os.Parcelable.Creator
            public final C9395d createFromParcel(Parcel parcel) {
                C9395d c9395d = new C9395d();
                c9395d.f33623a = parcel.readInt();
                c9395d.f33624b = parcel.readInt();
                c9395d.f33625c = parcel.readInt() == 1;
                return c9395d;
            }

            @Override // android.os.Parcelable.Creator
            public final C9395d[] newArray(int i10) {
                return new C9395d[i10];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f33623a);
            parcel.writeInt(this.f33624b);
            parcel.writeInt(this.f33625c ? 1 : 0);
        }
    }

    public LinearLayoutManager() {
        this(1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: A */
    public int mo13382A(RecyclerView.C9425z c9425z) {
        return m13388W0(c9425z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: B */
    public int mo13325B(RecyclerView.C9425z c9425z) {
        return m13389X0(c9425z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: C */
    public int mo13327C(RecyclerView.C9425z c9425z) {
        return m13390Y0(c9425z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: E */
    public final View mo13383E(int i10) {
        int iM13579J = m13579J();
        if (iM13579J == 0) {
            return null;
        }
        int iM13566V = i10 - RecyclerView.AbstractC9413n.m13566V(m13578I(0));
        if (iM13566V >= 0 && iM13566V < iM13579J) {
            View viewM13578I = m13578I(iM13566V);
            if (RecyclerView.AbstractC9413n.m13566V(viewM13578I) == i10) {
                return viewM13578I;
            }
        }
        return super.mo13383E(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: F */
    public RecyclerView.C9414o mo13331F() {
        return new RecyclerView.C9414o(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: G0 */
    public int mo13334G0(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        if (this.f33586M == 1) {
            return 0;
        }
        return m13416t1(i10, c9420u, c9425z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: H0 */
    public void mo13384H0(int i10) {
        this.f33594Z = i10;
        this.f33595a0 = Integer.MIN_VALUE;
        C9395d c9395d = this.f33597c0;
        if (c9395d != null) {
            c9395d.f33623a = -1;
        }
        m13577F0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: I0 */
    public int mo13338I0(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        if (this.f33586M == 0) {
            return 0;
        }
        return m13416t1(i10, c9420u, c9425z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: P0 */
    public final boolean mo13385P0() {
        if (this.f33767y != 1073741824 && this.f33766x != 1073741824) {
            int iM13579J = m13579J();
            for (int i10 = 0; i10 < iM13579J; i10++) {
                ViewGroup.LayoutParams layoutParams = m13578I(i10).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: R0 */
    public void mo13386R0(RecyclerView recyclerView, int i10) {
        C9451t c9451t = new C9451t(recyclerView.getContext());
        c9451t.f33795a = i10;
        m13587S0(c9451t);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: T0 */
    public boolean mo13342T0() {
        return this.f33597c0 == null && this.f33589U == this.f33592X;
    }

    /* JADX INFO: renamed from: U0 */
    public void mo13387U0(RecyclerView.C9425z c9425z, int[] iArr) {
        int i10;
        int iMo13798l = c9425z.f33808a != -1 ? this.f33588T.mo13798l() : 0;
        if (this.f33587Q.f33616f == -1) {
            i10 = 0;
        } else {
            i10 = iMo13798l;
            iMo13798l = 0;
        }
        iArr[0] = iMo13798l;
        iArr[1] = i10;
    }

    /* JADX INFO: renamed from: V0 */
    public void mo13343V0(RecyclerView.C9425z c9425z, C9394c c9394c, RunnableC9446o.b bVar) {
        int i10 = c9394c.f33614d;
        if (i10 < 0 || i10 >= c9425z.m13638b()) {
            return;
        }
        bVar.m13749a(i10, Math.max(0, c9394c.f33617g));
    }

    /* JADX INFO: renamed from: W0 */
    public final int m13388W0(RecyclerView.C9425z c9425z) {
        if (m13579J() == 0) {
            return 0;
        }
        m13394a1();
        AbstractC9457z abstractC9457z = this.f33588T;
        boolean z10 = !this.f33593Y;
        return C9383E.m13306a(c9425z, abstractC9457z, m13397d1(z10), m13396c1(z10), this, this.f33593Y);
    }

    /* JADX INFO: renamed from: X0 */
    public final int m13389X0(RecyclerView.C9425z c9425z) {
        if (m13579J() == 0) {
            return 0;
        }
        m13394a1();
        AbstractC9457z abstractC9457z = this.f33588T;
        boolean z10 = !this.f33593Y;
        return C9383E.m13307b(c9425z, abstractC9457z, m13397d1(z10), m13396c1(z10), this, this.f33593Y, this.f33591W);
    }

    /* JADX INFO: renamed from: Y0 */
    public final int m13390Y0(RecyclerView.C9425z c9425z) {
        if (m13579J() == 0) {
            return 0;
        }
        m13394a1();
        AbstractC9457z abstractC9457z = this.f33588T;
        boolean z10 = !this.f33593Y;
        return C9383E.m13308c(c9425z, abstractC9457z, m13397d1(z10), m13396c1(z10), this, this.f33593Y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: Z */
    public final boolean mo13391Z() {
        return true;
    }

    /* JADX INFO: renamed from: Z0 */
    public final int m13392Z0(int i10) {
        if (i10 == 1) {
            return (this.f33586M != 1 && m13409n1()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f33586M != 1 && m13409n1()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.f33586M == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.f33586M == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && this.f33586M == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f33586M == 0 ? 1 : Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9424y.b
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: a */
    public PointF mo13393a(int i10) {
        if (m13579J() == 0) {
            return null;
        }
        int i11 = (i10 < RecyclerView.AbstractC9413n.m13566V(m13578I(0))) != this.f33591W ? -1 : 1;
        return this.f33586M == 0 ? new PointF(i11, 0.0f) : new PointF(0.0f, i11);
    }

    /* JADX INFO: renamed from: a1 */
    public final void m13394a1() {
        if (this.f33587Q == null) {
            C9394c c9394c = new C9394c();
            c9394c.f33611a = true;
            c9394c.f33618h = 0;
            c9394c.f33619i = 0;
            c9394c.f33621k = null;
            this.f33587Q = c9394c;
        }
    }

    /* JADX INFO: renamed from: b1 */
    public final int m13395b1(RecyclerView.C9420u c9420u, C9394c c9394c, RecyclerView.C9425z c9425z, boolean z10) {
        int i10;
        int i11 = c9394c.f33613c;
        int i12 = c9394c.f33617g;
        if (i12 != Integer.MIN_VALUE) {
            if (i11 < 0) {
                c9394c.f33617g = i12 + i11;
            }
            m13411q1(c9420u, c9394c);
        }
        int i13 = c9394c.f33613c + c9394c.f33618h;
        while (true) {
            if ((!c9394c.f33622l && i13 <= 0) || (i10 = c9394c.f33614d) < 0 || i10 >= c9425z.m13638b()) {
                break;
            }
            C9393b c9393b = this.f33599e0;
            c9393b.f33607a = 0;
            c9393b.f33608b = false;
            c9393b.f33609c = false;
            c9393b.f33610d = false;
            mo13351o1(c9420u, c9425z, c9394c, c9393b);
            if (!c9393b.f33608b) {
                int i14 = c9394c.f33612b;
                int i15 = c9393b.f33607a;
                c9394c.f33612b = (c9394c.f33616f * i15) + i14;
                if (!c9393b.f33609c || c9394c.f33621k != null || !c9425z.f33814g) {
                    c9394c.f33613c -= i15;
                    i13 -= i15;
                }
                int i16 = c9394c.f33617g;
                if (i16 != Integer.MIN_VALUE) {
                    int i17 = i16 + i15;
                    c9394c.f33617g = i17;
                    int i18 = c9394c.f33613c;
                    if (i18 < 0) {
                        c9394c.f33617g = i17 + i18;
                    }
                    m13411q1(c9420u, c9394c);
                }
                if (z10 && c9393b.f33610d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i11 - c9394c.f33613c;
    }

    /* JADX INFO: renamed from: c1 */
    public final View m13396c1(boolean z10) {
        return this.f33591W ? m13403h1(0, m13579J(), z10, true) : m13403h1(m13579J() - 1, -1, z10, true);
    }

    /* JADX INFO: renamed from: d1 */
    public final View m13397d1(boolean z10) {
        return this.f33591W ? m13403h1(m13579J() - 1, -1, z10, true) : m13403h1(0, m13579J(), z10, true);
    }

    /* JADX INFO: renamed from: e1 */
    public final int m13398e1() {
        View viewM13403h1 = m13403h1(0, m13579J(), false, true);
        if (viewM13403h1 == null) {
            return -1;
        }
        return RecyclerView.AbstractC9413n.m13566V(viewM13403h1);
    }

    @Override // androidx.recyclerview.widget.C9447p.g
    /* JADX INFO: renamed from: f */
    public final void mo13399f(View view, View view2) {
        mo13410o("Cannot drop a view during a scroll or layout calculation");
        m13394a1();
        m13415s1();
        int iM13566V = RecyclerView.AbstractC9413n.m13566V(view);
        int iM13566V2 = RecyclerView.AbstractC9413n.m13566V(view2);
        byte b10 = iM13566V < iM13566V2 ? (byte) 1 : (byte) -1;
        if (this.f33591W) {
            if (b10 == 1) {
                mo13417u1(iM13566V2, this.f33588T.mo13793g() - (this.f33588T.mo13789c(view) + this.f33588T.mo13791e(view2)));
                return;
            } else {
                mo13417u1(iM13566V2, this.f33588T.mo13793g() - this.f33588T.mo13788b(view2));
                return;
            }
        }
        if (b10 == -1) {
            mo13417u1(iM13566V2, this.f33588T.mo13791e(view2));
        } else {
            mo13417u1(iM13566V2, this.f33588T.mo13788b(view2) - this.f33588T.mo13789c(view));
        }
    }

    /* JADX INFO: renamed from: f1 */
    public final int m13400f1() {
        View viewM13403h1 = m13403h1(m13579J() - 1, -1, false, true);
        if (viewM13403h1 == null) {
            return -1;
        }
        return RecyclerView.AbstractC9413n.m13566V(viewM13403h1);
    }

    /* JADX INFO: renamed from: g1 */
    public final View m13401g1(int i10, int i11) {
        int i12;
        int i13;
        m13394a1();
        if (i11 <= i10 && i11 >= i10) {
            return m13578I(i10);
        }
        if (this.f33588T.mo13791e(m13578I(i10)) < this.f33588T.mo13797k()) {
            i12 = 16644;
            i13 = 16388;
        } else {
            i12 = 4161;
            i13 = 4097;
        }
        return this.f33586M == 0 ? this.f33757c.m13369a(i10, i11, i12, i13) : this.f33758d.m13369a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: h0 */
    public final void mo13402h0(RecyclerView recyclerView, RecyclerView.C9420u c9420u) {
        if (this.f33596b0) {
            m13571A0(c9420u);
            c9420u.m13613b();
        }
    }

    /* JADX INFO: renamed from: h1 */
    public final View m13403h1(int i10, int i11, boolean z10, boolean z11) {
        m13394a1();
        int i12 = z10 ? 24579 : 320;
        int i13 = z11 ? 320 : 0;
        return this.f33586M == 0 ? this.f33757c.m13369a(i10, i11, i12, i13) : this.f33758d.m13369a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: i0 */
    public View mo13345i0(View view, int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        int iM13392Z0;
        View viewM13401g1;
        m13415s1();
        if (m13579J() != 0 && (iM13392Z0 = m13392Z0(i10)) != Integer.MIN_VALUE) {
            m13394a1();
            m13424x1(iM13392Z0, (int) (this.f33588T.mo13798l() * 0.33333334f), false, c9425z);
            C9394c c9394c = this.f33587Q;
            c9394c.f33617g = Integer.MIN_VALUE;
            c9394c.f33611a = false;
            m13395b1(c9420u, c9394c, c9425z, true);
            if (iM13392Z0 == -1) {
                viewM13401g1 = this.f33591W ? m13401g1(m13579J() - 1, -1) : m13401g1(0, m13579J());
            } else {
                viewM13401g1 = this.f33591W ? m13401g1(0, m13579J()) : m13401g1(m13579J() - 1, -1);
            }
            View viewM13408m1 = iM13392Z0 == -1 ? m13408m1() : m13407l1();
            if (!viewM13408m1.hasFocusable()) {
                return viewM13401g1;
            }
            if (viewM13401g1 != null) {
                return viewM13408m1;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    /* JADX INFO: renamed from: i1 */
    public View mo13346i1(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z, boolean z10, boolean z11) {
        int i10;
        int iM13579J;
        int i11;
        m13394a1();
        int iM13579J2 = m13579J();
        if (z11) {
            iM13579J = m13579J() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iM13579J2;
            iM13579J = 0;
            i11 = 1;
        }
        int iM13638b = c9425z.m13638b();
        int iMo13797k = this.f33588T.mo13797k();
        int iMo13793g = this.f33588T.mo13793g();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iM13579J != i10) {
            View viewM13578I = m13578I(iM13579J);
            int iM13566V = RecyclerView.AbstractC9413n.m13566V(viewM13578I);
            int iMo13791e = this.f33588T.mo13791e(viewM13578I);
            int iMo13788b = this.f33588T.mo13788b(viewM13578I);
            if (iM13566V >= 0 && iM13566V < iM13638b) {
                if (!((RecyclerView.C9414o) viewM13578I.getLayoutParams()).f33774a.m13521j()) {
                    boolean z12 = iMo13788b <= iMo13797k && iMo13791e < iMo13797k;
                    boolean z13 = iMo13791e >= iMo13793g && iMo13788b > iMo13793g;
                    if (!z12 && !z13) {
                        return viewM13578I;
                    }
                    if (z10) {
                        if (z13) {
                            view2 = viewM13578I;
                        } else if (view == null) {
                            view = viewM13578I;
                        }
                    } else if (z12) {
                        view2 = viewM13578I;
                    } else if (view == null) {
                        view = viewM13578I;
                    }
                } else if (view3 == null) {
                    view3 = viewM13578I;
                }
            }
            iM13579J += i11;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: j0 */
    public final void mo13404j0(AccessibilityEvent accessibilityEvent) {
        super.mo13404j0(accessibilityEvent);
        if (m13579J() > 0) {
            accessibilityEvent.setFromIndex(m13398e1());
            accessibilityEvent.setToIndex(m13400f1());
        }
    }

    /* JADX INFO: renamed from: j1 */
    public final int m13405j1(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z, boolean z10) {
        int iMo13793g;
        int iMo13793g2 = this.f33588T.mo13793g() - i10;
        if (iMo13793g2 <= 0) {
            return 0;
        }
        int i11 = -m13416t1(-iMo13793g2, c9420u, c9425z);
        int i12 = i10 + i11;
        if (!z10 || (iMo13793g = this.f33588T.mo13793g() - i12) <= 0) {
            return i11;
        }
        this.f33588T.mo13801p(iMo13793g);
        return iMo13793g + i11;
    }

    /* JADX INFO: renamed from: k1 */
    public final int m13406k1(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z, boolean z10) {
        int iMo13797k;
        int iMo13797k2 = i10 - this.f33588T.mo13797k();
        if (iMo13797k2 <= 0) {
            return 0;
        }
        int i11 = -m13416t1(iMo13797k2, c9420u, c9425z);
        int i12 = i10 + i11;
        if (!z10 || (iMo13797k = i12 - this.f33588T.mo13797k()) <= 0) {
            return i11;
        }
        this.f33588T.mo13801p(-iMo13797k);
        return i11 - iMo13797k;
    }

    /* JADX INFO: renamed from: l1 */
    public final View m13407l1() {
        return m13578I(this.f33591W ? 0 : m13579J() - 1);
    }

    /* JADX INFO: renamed from: m1 */
    public final View m13408m1() {
        return m13578I(this.f33591W ? m13579J() - 1 : 0);
    }

    /* JADX INFO: renamed from: n1 */
    public final boolean m13409n1() {
        return m13589U() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: o */
    public final void mo13410o(String str) {
        if (this.f33597c0 == null) {
            super.mo13410o(str);
        }
    }

    /* JADX INFO: renamed from: o1 */
    public void mo13351o1(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z, C9394c c9394c, C9393b c9393b) {
        int iMo13790d;
        int iMo13790d2;
        int i10;
        int i11;
        int iMo13790d3;
        View viewM13432b = c9394c.m13432b(c9420u);
        if (viewM13432b == null) {
            c9393b.f33608b = true;
            return;
        }
        RecyclerView.C9414o c9414o = (RecyclerView.C9414o) viewM13432b.getLayoutParams();
        if (c9394c.f33621k == null) {
            if (this.f33591W == (c9394c.f33616f == -1)) {
                m13597m(viewM13432b);
            } else {
                m13598n(viewM13432b, 0, false);
            }
        } else {
            if (this.f33591W == (c9394c.f33616f == -1)) {
                m13598n(viewM13432b, -1, true);
            } else {
                m13598n(viewM13432b, 0, true);
            }
        }
        mo13591c0(viewM13432b);
        c9393b.f33607a = this.f33588T.mo13789c(viewM13432b);
        if (this.f33586M == 1) {
            if (m13409n1()) {
                iMo13790d3 = this.f33753H - getPaddingRight();
                iMo13790d2 = iMo13790d3 - this.f33588T.mo13790d(viewM13432b);
            } else {
                int paddingLeft = getPaddingLeft();
                iMo13790d3 = this.f33588T.mo13790d(viewM13432b) + paddingLeft;
                iMo13790d2 = paddingLeft;
            }
            if (c9394c.f33616f == -1) {
                iMo13790d = c9394c.f33612b;
                i11 = iMo13790d - c9393b.f33607a;
            } else {
                i11 = c9394c.f33612b;
                iMo13790d = c9393b.f33607a + i11;
            }
        } else {
            int paddingTop = getPaddingTop();
            iMo13790d = this.f33588T.mo13790d(viewM13432b) + paddingTop;
            if (c9394c.f33616f == -1) {
                int i12 = c9394c.f33612b;
                i10 = i12;
                iMo13790d2 = i12 - c9393b.f33607a;
            } else {
                int i13 = c9394c.f33612b;
                iMo13790d2 = i13;
                i10 = c9393b.f33607a + i13;
            }
            i11 = paddingTop;
            iMo13790d3 = i10;
        }
        RecyclerView.AbstractC9413n.m13569b0(viewM13432b, iMo13790d2, i11, iMo13790d3, iMo13790d);
        if (c9414o.f33774a.m13521j() || c9414o.f33774a.m13524m()) {
            c9393b.f33609c = true;
        }
        c9393b.f33610d = viewM13432b.hasFocusable();
    }

    /* JADX INFO: renamed from: q1 */
    public final void m13411q1(RecyclerView.C9420u c9420u, C9394c c9394c) {
        if (!c9394c.f33611a || c9394c.f33622l) {
            return;
        }
        int i10 = c9394c.f33617g;
        int i11 = c9394c.f33619i;
        if (c9394c.f33616f == -1) {
            int iM13579J = m13579J();
            if (i10 < 0) {
                return;
            }
            int iMo13792f = (this.f33588T.mo13792f() - i10) + i11;
            if (this.f33591W) {
                for (int i12 = 0; i12 < iM13579J; i12++) {
                    View viewM13578I = m13578I(i12);
                    if (this.f33588T.mo13791e(viewM13578I) < iMo13792f || this.f33588T.mo13800o(viewM13578I) < iMo13792f) {
                        m13413r1(c9420u, 0, i12);
                        return;
                    }
                }
                return;
            }
            int i13 = iM13579J - 1;
            for (int i14 = i13; i14 >= 0; i14--) {
                View viewM13578I2 = m13578I(i14);
                if (this.f33588T.mo13791e(viewM13578I2) < iMo13792f || this.f33588T.mo13800o(viewM13578I2) < iMo13792f) {
                    m13413r1(c9420u, i13, i14);
                    return;
                }
            }
            return;
        }
        if (i10 < 0) {
            return;
        }
        int i15 = i10 - i11;
        int iM13579J2 = m13579J();
        if (!this.f33591W) {
            for (int i16 = 0; i16 < iM13579J2; i16++) {
                View viewM13578I3 = m13578I(i16);
                if (this.f33588T.mo13788b(viewM13578I3) > i15 || this.f33588T.mo13799n(viewM13578I3) > i15) {
                    m13413r1(c9420u, 0, i16);
                    return;
                }
            }
            return;
        }
        int i17 = iM13579J2 - 1;
        for (int i18 = i17; i18 >= 0; i18--) {
            View viewM13578I4 = m13578I(i18);
            if (this.f33588T.mo13788b(viewM13578I4) > i15 || this.f33588T.mo13799n(viewM13578I4) > i15) {
                m13413r1(c9420u, i17, i18);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: r */
    public final boolean mo13412r() {
        return this.f33586M == 0;
    }

    /* JADX INFO: renamed from: r1 */
    public final void m13413r1(RecyclerView.C9420u c9420u, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (i11 <= i10) {
            while (i10 > i11) {
                m13573C0(i10, c9420u);
                i10--;
            }
        } else {
            for (int i12 = i11 - 1; i12 >= i10; i12--) {
                m13573C0(i12, c9420u);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: s */
    public boolean mo13414s() {
        return this.f33586M == 1;
    }

    /* JADX INFO: renamed from: s1 */
    public final void m13415s1() {
        if (this.f33586M == 1 || !m13409n1()) {
            this.f33591W = this.f33590V;
        } else {
            this.f33591W = !this.f33590V;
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
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: t0 */
    public void mo13357t0(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        View focusedChild;
        int iM13638b;
        RecyclerView recyclerView;
        View focusedChild2;
        boolean z10;
        boolean z11;
        View viewMo13346i1;
        int iMo13791e;
        int iMo13788b;
        int iMo13797k;
        int iMo13793g;
        boolean z12;
        boolean z13;
        RecyclerView.C9414o c9414o;
        int i10;
        int i11;
        int i12;
        List<RecyclerView.AbstractC9399D> list;
        int i13;
        int i14;
        int iM13405j1;
        int i15;
        View viewMo13383E;
        int iMo13791e2;
        int iMo13793g2;
        int i16;
        int i17 = -1;
        if (!(this.f33597c0 == null && this.f33594Z == -1) && c9425z.m13638b() == 0) {
            m13571A0(c9420u);
            return;
        }
        C9395d c9395d = this.f33597c0;
        if (c9395d != null && (i16 = c9395d.f33623a) >= 0) {
            this.f33594Z = i16;
        }
        m13394a1();
        this.f33587Q.f33611a = false;
        m13415s1();
        RecyclerView recyclerView2 = this.f33756b;
        if (recyclerView2 == null || (focusedChild = recyclerView2.getFocusedChild()) == null || this.f33755a.f33912c.contains(focusedChild)) {
            focusedChild = null;
        }
        C9392a c9392a = this.f33598d0;
        if (!c9392a.f33606e || this.f33594Z != -1 || this.f33597c0 != null) {
            c9392a.m13430d();
            c9392a.f33605d = this.f33591W ^ this.f33592X;
            if (c9425z.f33814g || (i10 = this.f33594Z) == -1) {
                if (m13579J() != 0) {
                    recyclerView = this.f33756b;
                    if (recyclerView != null || (focusedChild2 = recyclerView.getFocusedChild()) == null || this.f33755a.f33912c.contains(focusedChild2)) {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        c9414o = (RecyclerView.C9414o) focusedChild2.getLayoutParams();
                        if (!c9414o.f33774a.m13521j() || c9414o.f33774a.m13515d() < 0 || c9414o.f33774a.m13515d() >= c9425z.m13638b()) {
                            z10 = this.f33589U;
                            z11 = this.f33592X;
                            if (z10 == z11 || (viewMo13346i1 = mo13346i1(c9420u, c9425z, c9392a.f33605d, z11)) == null) {
                                c9392a.m13427a();
                                if (this.f33592X) {
                                    iM13638b = c9425z.m13638b() - 1;
                                } else {
                                    iM13638b = 0;
                                }
                                c9392a.f33603b = iM13638b;
                            } else {
                                c9392a.m13428b(viewMo13346i1, RecyclerView.AbstractC9413n.m13566V(viewMo13346i1));
                                if (!c9425z.f33814g && mo13342T0()) {
                                    iMo13791e = this.f33588T.mo13791e(viewMo13346i1);
                                    iMo13788b = this.f33588T.mo13788b(viewMo13346i1);
                                    iMo13797k = this.f33588T.mo13797k();
                                    iMo13793g = this.f33588T.mo13793g();
                                    if (iMo13788b <= iMo13797k || iMo13791e >= iMo13797k) {
                                        z12 = false;
                                    } else {
                                        z12 = true;
                                    }
                                    if (iMo13791e >= iMo13793g || iMo13788b <= iMo13793g) {
                                        z13 = false;
                                    } else {
                                        z13 = true;
                                    }
                                    if (z12 || z13) {
                                        if (c9392a.f33605d) {
                                            iMo13797k = iMo13793g;
                                        }
                                        c9392a.f33604c = iMo13797k;
                                    }
                                }
                            }
                        } else {
                            c9392a.m13429c(focusedChild2, RecyclerView.AbstractC9413n.m13566V(focusedChild2));
                        }
                    } else {
                        z10 = this.f33589U;
                        z11 = this.f33592X;
                        if (z10 == z11) {
                            c9392a.m13427a();
                            if (this.f33592X) {
                                iM13638b = c9425z.m13638b() - 1;
                            } else {
                                iM13638b = 0;
                            }
                            c9392a.f33603b = iM13638b;
                        } else {
                            c9392a.m13428b(viewMo13346i1, RecyclerView.AbstractC9413n.m13566V(viewMo13346i1));
                            if (!c9425z.f33814g) {
                                iMo13791e = this.f33588T.mo13791e(viewMo13346i1);
                                iMo13788b = this.f33588T.mo13788b(viewMo13346i1);
                                iMo13797k = this.f33588T.mo13797k();
                                iMo13793g = this.f33588T.mo13793g();
                                if (iMo13788b <= iMo13797k) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                if (iMo13791e >= iMo13793g) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (z12) {
                                    if (c9392a.f33605d) {
                                        iMo13797k = iMo13793g;
                                    }
                                    c9392a.f33604c = iMo13797k;
                                } else {
                                    if (c9392a.f33605d) {
                                        iMo13797k = iMo13793g;
                                    }
                                    c9392a.f33604c = iMo13797k;
                                }
                            }
                        }
                    }
                } else {
                    c9392a.m13427a();
                    if (this.f33592X) {
                        iM13638b = c9425z.m13638b() - 1;
                    } else {
                        iM13638b = 0;
                    }
                    c9392a.f33603b = iM13638b;
                }
            } else if (i10 < 0 || i10 >= c9425z.m13638b()) {
                this.f33594Z = -1;
                this.f33595a0 = Integer.MIN_VALUE;
                if (m13579J() != 0) {
                    recyclerView = this.f33756b;
                    if (recyclerView != null) {
                        focusedChild2 = null;
                    } else {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        c9414o = (RecyclerView.C9414o) focusedChild2.getLayoutParams();
                        if (c9414o.f33774a.m13521j()) {
                            z10 = this.f33589U;
                            z11 = this.f33592X;
                            if (z10 == z11) {
                                c9392a.m13427a();
                                if (this.f33592X) {
                                    iM13638b = c9425z.m13638b() - 1;
                                } else {
                                    iM13638b = 0;
                                }
                                c9392a.f33603b = iM13638b;
                            } else {
                                c9392a.m13428b(viewMo13346i1, RecyclerView.AbstractC9413n.m13566V(viewMo13346i1));
                                if (!c9425z.f33814g) {
                                    iMo13791e = this.f33588T.mo13791e(viewMo13346i1);
                                    iMo13788b = this.f33588T.mo13788b(viewMo13346i1);
                                    iMo13797k = this.f33588T.mo13797k();
                                    iMo13793g = this.f33588T.mo13793g();
                                    if (iMo13788b <= iMo13797k) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    if (iMo13791e >= iMo13793g) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z12) {
                                        if (c9392a.f33605d) {
                                            iMo13797k = iMo13793g;
                                        }
                                        c9392a.f33604c = iMo13797k;
                                    } else {
                                        if (c9392a.f33605d) {
                                            iMo13797k = iMo13793g;
                                        }
                                        c9392a.f33604c = iMo13797k;
                                    }
                                }
                            }
                        } else {
                            z10 = this.f33589U;
                            z11 = this.f33592X;
                            if (z10 == z11) {
                                c9392a.m13427a();
                                if (this.f33592X) {
                                    iM13638b = c9425z.m13638b() - 1;
                                } else {
                                    iM13638b = 0;
                                }
                                c9392a.f33603b = iM13638b;
                            } else {
                                c9392a.m13428b(viewMo13346i1, RecyclerView.AbstractC9413n.m13566V(viewMo13346i1));
                                if (!c9425z.f33814g) {
                                    iMo13791e = this.f33588T.mo13791e(viewMo13346i1);
                                    iMo13788b = this.f33588T.mo13788b(viewMo13346i1);
                                    iMo13797k = this.f33588T.mo13797k();
                                    iMo13793g = this.f33588T.mo13793g();
                                    if (iMo13788b <= iMo13797k) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    if (iMo13791e >= iMo13793g) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z12) {
                                        if (c9392a.f33605d) {
                                            iMo13797k = iMo13793g;
                                        }
                                        c9392a.f33604c = iMo13797k;
                                    } else {
                                        if (c9392a.f33605d) {
                                            iMo13797k = iMo13793g;
                                        }
                                        c9392a.f33604c = iMo13797k;
                                    }
                                }
                            }
                        }
                    } else {
                        z10 = this.f33589U;
                        z11 = this.f33592X;
                        if (z10 == z11) {
                            c9392a.m13427a();
                            if (this.f33592X) {
                                iM13638b = c9425z.m13638b() - 1;
                            } else {
                                iM13638b = 0;
                            }
                            c9392a.f33603b = iM13638b;
                        } else {
                            c9392a.m13428b(viewMo13346i1, RecyclerView.AbstractC9413n.m13566V(viewMo13346i1));
                            if (!c9425z.f33814g) {
                                iMo13791e = this.f33588T.mo13791e(viewMo13346i1);
                                iMo13788b = this.f33588T.mo13788b(viewMo13346i1);
                                iMo13797k = this.f33588T.mo13797k();
                                iMo13793g = this.f33588T.mo13793g();
                                if (iMo13788b <= iMo13797k) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                if (iMo13791e >= iMo13793g) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (z12) {
                                    if (c9392a.f33605d) {
                                        iMo13797k = iMo13793g;
                                    }
                                    c9392a.f33604c = iMo13797k;
                                } else {
                                    if (c9392a.f33605d) {
                                        iMo13797k = iMo13793g;
                                    }
                                    c9392a.f33604c = iMo13797k;
                                }
                            }
                        }
                    }
                } else {
                    c9392a.m13427a();
                    if (this.f33592X) {
                        iM13638b = c9425z.m13638b() - 1;
                    } else {
                        iM13638b = 0;
                    }
                    c9392a.f33603b = iM13638b;
                }
            } else {
                int i18 = this.f33594Z;
                c9392a.f33603b = i18;
                C9395d c9395d2 = this.f33597c0;
                if (c9395d2 != null && c9395d2.f33623a >= 0) {
                    boolean z14 = c9395d2.f33625c;
                    c9392a.f33605d = z14;
                    if (z14) {
                        c9392a.f33604c = this.f33588T.mo13793g() - this.f33597c0.f33624b;
                    } else {
                        c9392a.f33604c = this.f33588T.mo13797k() + this.f33597c0.f33624b;
                    }
                } else if (this.f33595a0 == Integer.MIN_VALUE) {
                    View viewMo13383E2 = mo13383E(i18);
                    if (viewMo13383E2 == null) {
                        if (m13579J() > 0) {
                            c9392a.f33605d = (this.f33594Z < RecyclerView.AbstractC9413n.m13566V(m13578I(0))) == this.f33591W;
                        }
                        c9392a.m13427a();
                    } else if (this.f33588T.mo13789c(viewMo13383E2) > this.f33588T.mo13798l()) {
                        c9392a.m13427a();
                    } else if (this.f33588T.mo13791e(viewMo13383E2) - this.f33588T.mo13797k() < 0) {
                        c9392a.f33604c = this.f33588T.mo13797k();
                        c9392a.f33605d = false;
                    } else if (this.f33588T.mo13793g() - this.f33588T.mo13788b(viewMo13383E2) < 0) {
                        c9392a.f33604c = this.f33588T.mo13793g();
                        c9392a.f33605d = true;
                    } else {
                        c9392a.f33604c = c9392a.f33605d ? this.f33588T.m13803m() + this.f33588T.mo13788b(viewMo13383E2) : this.f33588T.mo13791e(viewMo13383E2);
                    }
                } else {
                    boolean z15 = this.f33591W;
                    c9392a.f33605d = z15;
                    if (z15) {
                        c9392a.f33604c = this.f33588T.mo13793g() - this.f33595a0;
                    } else {
                        c9392a.f33604c = this.f33588T.mo13797k() + this.f33595a0;
                    }
                }
            }
            c9392a.f33606e = true;
        } else if (focusedChild != null && (this.f33588T.mo13791e(focusedChild) >= this.f33588T.mo13793g() || this.f33588T.mo13788b(focusedChild) <= this.f33588T.mo13797k())) {
            c9392a.m13429c(focusedChild, RecyclerView.AbstractC9413n.m13566V(focusedChild));
        }
        C9394c c9394c = this.f33587Q;
        c9394c.f33616f = c9394c.f33620j >= 0 ? 1 : -1;
        int[] iArr = this.f33601g0;
        iArr[0] = 0;
        iArr[1] = 0;
        mo13387U0(c9425z, iArr);
        int iMo13797k2 = this.f33588T.mo13797k() + Math.max(0, iArr[0]);
        int iMo13794h = this.f33588T.mo13794h() + Math.max(0, iArr[1]);
        if (c9425z.f33814g && (i15 = this.f33594Z) != -1 && this.f33595a0 != Integer.MIN_VALUE && (viewMo13383E = mo13383E(i15)) != null) {
            if (this.f33591W) {
                iMo13793g2 = this.f33588T.mo13793g() - this.f33588T.mo13788b(viewMo13383E);
                iMo13791e2 = this.f33595a0;
            } else {
                iMo13791e2 = this.f33588T.mo13791e(viewMo13383E) - this.f33588T.mo13797k();
                iMo13793g2 = this.f33595a0;
            }
            int i19 = iMo13793g2 - iMo13791e2;
            if (i19 > 0) {
                iMo13797k2 += i19;
            } else {
                iMo13794h -= i19;
            }
        }
        if (!c9392a.f33605d ? !this.f33591W : this.f33591W) {
            i17 = 1;
        }
        mo13353p1(c9420u, c9425z, c9392a, i17);
        m13574D(c9420u);
        this.f33587Q.f33622l = this.f33588T.mo13795i() == 0 && this.f33588T.mo13792f() == 0;
        this.f33587Q.getClass();
        this.f33587Q.f33619i = 0;
        if (c9392a.f33605d) {
            m13426z1(c9392a.f33603b, c9392a.f33604c);
            C9394c c9394c2 = this.f33587Q;
            c9394c2.f33618h = iMo13797k2;
            m13395b1(c9420u, c9394c2, c9425z, false);
            C9394c c9394c3 = this.f33587Q;
            i12 = c9394c3.f33612b;
            int i20 = c9394c3.f33614d;
            int i21 = c9394c3.f33613c;
            if (i21 > 0) {
                iMo13794h += i21;
            }
            m13425y1(c9392a.f33603b, c9392a.f33604c);
            C9394c c9394c4 = this.f33587Q;
            c9394c4.f33618h = iMo13794h;
            c9394c4.f33614d += c9394c4.f33615e;
            m13395b1(c9420u, c9394c4, c9425z, false);
            C9394c c9394c5 = this.f33587Q;
            i11 = c9394c5.f33612b;
            int i22 = c9394c5.f33613c;
            if (i22 > 0) {
                m13426z1(i20, i12);
                C9394c c9394c6 = this.f33587Q;
                c9394c6.f33618h = i22;
                m13395b1(c9420u, c9394c6, c9425z, false);
                i12 = this.f33587Q.f33612b;
            }
        } else {
            m13425y1(c9392a.f33603b, c9392a.f33604c);
            C9394c c9394c7 = this.f33587Q;
            c9394c7.f33618h = iMo13794h;
            m13395b1(c9420u, c9394c7, c9425z, false);
            C9394c c9394c8 = this.f33587Q;
            i11 = c9394c8.f33612b;
            int i23 = c9394c8.f33614d;
            int i24 = c9394c8.f33613c;
            if (i24 > 0) {
                iMo13797k2 += i24;
            }
            m13426z1(c9392a.f33603b, c9392a.f33604c);
            C9394c c9394c9 = this.f33587Q;
            c9394c9.f33618h = iMo13797k2;
            c9394c9.f33614d += c9394c9.f33615e;
            m13395b1(c9420u, c9394c9, c9425z, false);
            C9394c c9394c10 = this.f33587Q;
            int i25 = c9394c10.f33612b;
            int i26 = c9394c10.f33613c;
            if (i26 > 0) {
                m13425y1(i23, i11);
                C9394c c9394c11 = this.f33587Q;
                c9394c11.f33618h = i26;
                m13395b1(c9420u, c9394c11, c9425z, false);
                i11 = this.f33587Q.f33612b;
            }
            i12 = i25;
        }
        if (m13579J() > 0) {
            if (this.f33591W ^ this.f33592X) {
                int iM13405j2 = m13405j1(i11, c9420u, c9425z, true);
                i13 = i12 + iM13405j2;
                i14 = i11 + iM13405j2;
                iM13405j1 = m13406k1(i13, c9420u, c9425z, false);
            } else {
                int iM13406k1 = m13406k1(i12, c9420u, c9425z, true);
                i13 = i12 + iM13406k1;
                i14 = i11 + iM13406k1;
                iM13405j1 = m13405j1(i14, c9420u, c9425z, false);
            }
            i12 = i13 + iM13405j1;
            i11 = i14 + iM13405j1;
        }
        if (c9425z.f33818k && m13579J() != 0 && !c9425z.f33814g && mo13342T0()) {
            List<RecyclerView.AbstractC9399D> list2 = c9420u.f33788d;
            int size = list2.size();
            int iM13566V = RecyclerView.AbstractC9413n.m13566V(m13578I(0));
            int iMo13789c = 0;
            int iMo13789c2 = 0;
            for (int i27 = 0; i27 < size; i27++) {
                RecyclerView.AbstractC9399D abstractC9399D = list2.get(i27);
                if (!abstractC9399D.m13521j()) {
                    boolean z16 = abstractC9399D.m13515d() < iM13566V;
                    boolean z17 = this.f33591W;
                    View view = abstractC9399D.f33718a;
                    if (z16 != z17) {
                        iMo13789c += this.f33588T.mo13789c(view);
                    } else {
                        iMo13789c2 += this.f33588T.mo13789c(view);
                    }
                }
            }
            this.f33587Q.f33621k = list2;
            if (iMo13789c > 0) {
                m13426z1(RecyclerView.AbstractC9413n.m13566V(m13408m1()), i12);
                C9394c c9394c12 = this.f33587Q;
                c9394c12.f33618h = iMo13789c;
                c9394c12.f33613c = 0;
                c9394c12.m13431a(null);
                m13395b1(c9420u, this.f33587Q, c9425z, false);
            }
            if (iMo13789c2 > 0) {
                m13425y1(RecyclerView.AbstractC9413n.m13566V(m13407l1()), i11);
                C9394c c9394c13 = this.f33587Q;
                c9394c13.f33618h = iMo13789c2;
                c9394c13.f33613c = 0;
                list = null;
                c9394c13.m13431a(null);
                m13395b1(c9420u, this.f33587Q, c9425z, false);
            } else {
                list = null;
            }
            this.f33587Q.f33621k = list;
        }
        if (c9425z.f33814g) {
            c9392a.m13430d();
        } else {
            AbstractC9457z abstractC9457z = this.f33588T;
            abstractC9457z.f34117b = abstractC9457z.mo13798l();
        }
        this.f33589U = this.f33592X;
    }

    /* JADX INFO: renamed from: t1 */
    public final int m13416t1(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        if (m13579J() != 0 && i10 != 0) {
            m13394a1();
            this.f33587Q.f33611a = true;
            int i11 = i10 > 0 ? 1 : -1;
            int iAbs = Math.abs(i10);
            m13424x1(i11, iAbs, true, c9425z);
            C9394c c9394c = this.f33587Q;
            int iM13395b1 = m13395b1(c9420u, c9394c, c9425z, false) + c9394c.f33617g;
            if (iM13395b1 >= 0) {
                if (iAbs > iM13395b1) {
                    i10 = i11 * iM13395b1;
                }
                this.f33588T.mo13801p(-i10);
                this.f33587Q.f33620j = i10;
                return i10;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: u0 */
    public void mo13358u0(RecyclerView.C9425z c9425z) {
        this.f33597c0 = null;
        this.f33594Z = -1;
        this.f33595a0 = Integer.MIN_VALUE;
        this.f33598d0.m13430d();
    }

    /* JADX INFO: renamed from: u1 */
    public void mo13417u1(int i10, int i11) {
        this.f33594Z = i10;
        this.f33595a0 = i11;
        C9395d c9395d = this.f33597c0;
        if (c9395d != null) {
            c9395d.f33623a = -1;
        }
        m13577F0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: v */
    public final void mo13418v(int i10, int i11, RecyclerView.C9425z c9425z, RunnableC9446o.b bVar) {
        if (this.f33586M != 0) {
            i10 = i11;
        }
        if (m13579J() == 0 || i10 == 0) {
            return;
        }
        m13394a1();
        m13424x1(i10 > 0 ? 1 : -1, Math.abs(i10), true, c9425z);
        mo13343V0(c9425z, this.f33587Q, bVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: v0 */
    public void mo13419v0(Parcelable parcelable) {
        if (parcelable instanceof C9395d) {
            C9395d c9395d = (C9395d) parcelable;
            this.f33597c0 = c9395d;
            if (this.f33594Z != -1) {
                c9395d.f33623a = -1;
            }
            m13577F0();
        }
    }

    /* JADX INFO: renamed from: v1 */
    public final void m13420v1(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "invalid orientation:"));
        }
        mo13410o(null);
        if (i10 != this.f33586M || this.f33588T == null) {
            AbstractC9457z abstractC9457zM13802a = AbstractC9457z.m13802a(this, i10);
            this.f33588T = abstractC9457zM13802a;
            this.f33598d0.f33602a = abstractC9457zM13802a;
            this.f33586M = i10;
            m13577F0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: w */
    public final void mo13421w(int i10, RunnableC9446o.b bVar) {
        boolean z10;
        int i11;
        C9395d c9395d = this.f33597c0;
        if (c9395d == null || (i11 = c9395d.f33623a) < 0) {
            m13415s1();
            z10 = this.f33591W;
            i11 = this.f33594Z;
            if (i11 == -1) {
                i11 = z10 ? i10 - 1 : 0;
            }
        } else {
            z10 = c9395d.f33625c;
        }
        int i12 = z10 ? -1 : 1;
        for (int i13 = 0; i13 < this.f33600f0 && i11 >= 0 && i11 < i10; i13++) {
            bVar.m13749a(i11, 0);
            i11 += i12;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: w0 */
    public Parcelable mo13422w0() {
        C9395d c9395d = this.f33597c0;
        if (c9395d != null) {
            C9395d c9395d2 = new C9395d();
            c9395d2.f33623a = c9395d.f33623a;
            c9395d2.f33624b = c9395d.f33624b;
            c9395d2.f33625c = c9395d.f33625c;
            return c9395d2;
        }
        C9395d c9395d3 = new C9395d();
        if (m13579J() <= 0) {
            c9395d3.f33623a = -1;
            return c9395d3;
        }
        m13394a1();
        boolean z10 = this.f33589U ^ this.f33591W;
        c9395d3.f33625c = z10;
        if (z10) {
            View viewM13407l1 = m13407l1();
            c9395d3.f33624b = this.f33588T.mo13793g() - this.f33588T.mo13788b(viewM13407l1);
            c9395d3.f33623a = RecyclerView.AbstractC9413n.m13566V(viewM13407l1);
            return c9395d3;
        }
        View viewM13408m1 = m13408m1();
        c9395d3.f33623a = RecyclerView.AbstractC9413n.m13566V(viewM13408m1);
        c9395d3.f33624b = this.f33588T.mo13791e(viewM13408m1) - this.f33588T.mo13797k();
        return c9395d3;
    }

    /* JADX INFO: renamed from: w1 */
    public void mo13359w1(boolean z10) {
        mo13410o(null);
        if (this.f33592X == z10) {
            return;
        }
        this.f33592X = z10;
        m13577F0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: x */
    public int mo13423x(RecyclerView.C9425z c9425z) {
        return m13388W0(c9425z);
    }

    /* JADX INFO: renamed from: x1 */
    public final void m13424x1(int i10, int i11, boolean z10, RecyclerView.C9425z c9425z) {
        int iMo13797k;
        this.f33587Q.f33622l = this.f33588T.mo13795i() == 0 && this.f33588T.mo13792f() == 0;
        this.f33587Q.f33616f = i10;
        int[] iArr = this.f33601g0;
        iArr[0] = 0;
        iArr[1] = 0;
        mo13387U0(c9425z, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z11 = i10 == 1;
        C9394c c9394c = this.f33587Q;
        int i12 = z11 ? iMax2 : iMax;
        c9394c.f33618h = i12;
        if (!z11) {
            iMax = iMax2;
        }
        c9394c.f33619i = iMax;
        if (z11) {
            c9394c.f33618h = this.f33588T.mo13794h() + i12;
            View viewM13407l1 = m13407l1();
            C9394c c9394c2 = this.f33587Q;
            c9394c2.f33615e = this.f33591W ? -1 : 1;
            int iM13566V = RecyclerView.AbstractC9413n.m13566V(viewM13407l1);
            C9394c c9394c3 = this.f33587Q;
            c9394c2.f33614d = iM13566V + c9394c3.f33615e;
            c9394c3.f33612b = this.f33588T.mo13788b(viewM13407l1);
            iMo13797k = this.f33588T.mo13788b(viewM13407l1) - this.f33588T.mo13793g();
        } else {
            View viewM13408m1 = m13408m1();
            C9394c c9394c4 = this.f33587Q;
            c9394c4.f33618h = this.f33588T.mo13797k() + c9394c4.f33618h;
            C9394c c9394c5 = this.f33587Q;
            c9394c5.f33615e = this.f33591W ? 1 : -1;
            int iM13566V2 = RecyclerView.AbstractC9413n.m13566V(viewM13408m1);
            C9394c c9394c6 = this.f33587Q;
            c9394c5.f33614d = iM13566V2 + c9394c6.f33615e;
            c9394c6.f33612b = this.f33588T.mo13791e(viewM13408m1);
            iMo13797k = (-this.f33588T.mo13791e(viewM13408m1)) + this.f33588T.mo13797k();
        }
        C9394c c9394c7 = this.f33587Q;
        c9394c7.f33613c = i11;
        if (z10) {
            c9394c7.f33613c = i11 - iMo13797k;
        }
        c9394c7.f33617g = iMo13797k;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: y */
    public int mo13360y(RecyclerView.C9425z c9425z) {
        return m13389X0(c9425z);
    }

    /* JADX INFO: renamed from: y1 */
    public final void m13425y1(int i10, int i11) {
        this.f33587Q.f33613c = this.f33588T.mo13793g() - i11;
        C9394c c9394c = this.f33587Q;
        c9394c.f33615e = this.f33591W ? -1 : 1;
        c9394c.f33614d = i10;
        c9394c.f33616f = 1;
        c9394c.f33612b = i11;
        c9394c.f33617g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: z */
    public int mo13361z(RecyclerView.C9425z c9425z) {
        return m13390Y0(c9425z);
    }

    /* JADX INFO: renamed from: z1 */
    public final void m13426z1(int i10, int i11) {
        this.f33587Q.f33613c = i11 - this.f33588T.mo13797k();
        C9394c c9394c = this.f33587Q;
        c9394c.f33614d = i10;
        c9394c.f33615e = this.f33591W ? 1 : -1;
        c9394c.f33616f = -1;
        c9394c.f33612b = i11;
        c9394c.f33617g = Integer.MIN_VALUE;
    }

    public LinearLayoutManager(int i10) {
        this.f33586M = 1;
        this.f33590V = false;
        this.f33591W = false;
        this.f33592X = false;
        this.f33593Y = true;
        this.f33594Z = -1;
        this.f33595a0 = Integer.MIN_VALUE;
        this.f33597c0 = null;
        this.f33598d0 = new C9392a();
        this.f33599e0 = new C9393b();
        this.f33600f0 = 2;
        this.f33601g0 = new int[2];
        m13420v1(i10);
        mo13410o(null);
        if (this.f33590V) {
            this.f33590V = false;
            m13577F0();
        }
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f33586M = 1;
        this.f33590V = false;
        this.f33591W = false;
        this.f33592X = false;
        this.f33593Y = true;
        this.f33594Z = -1;
        this.f33595a0 = Integer.MIN_VALUE;
        this.f33597c0 = null;
        this.f33598d0 = new C9392a();
        this.f33599e0 = new C9393b();
        this.f33600f0 = 2;
        this.f33601g0 = new int[2];
        RecyclerView.AbstractC9413n.c cVarM13567W = RecyclerView.AbstractC9413n.m13567W(context, attributeSet, i10, i11);
        m13420v1(cVarM13567W.f33770a);
        boolean z10 = cVarM13567W.f33772c;
        mo13410o(null);
        if (z10 != this.f33590V) {
            this.f33590V = z10;
            m13577F0();
        }
        mo13359w1(cVarM13567W.f33773d);
    }

    /* JADX INFO: renamed from: p1 */
    public void mo13353p1(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z, C9392a c9392a, int i10) {
    }
}
