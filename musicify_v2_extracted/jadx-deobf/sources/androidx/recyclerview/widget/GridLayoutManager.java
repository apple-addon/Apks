package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import com.google.android.exoplayer2.C16311C;
import java.util.Arrays;
import java.util.WeakHashMap;
import p000A.C0004e;
import p118F9.C1357c;
import p138G8.C1592m;
import p943x2.C24861E;
import p943x2.C24873Q;
import p965y2.C25281j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: h0 */
    public boolean f33558h0;

    /* JADX INFO: renamed from: i0 */
    public int f33559i0;

    /* JADX INFO: renamed from: j0 */
    public int[] f33560j0;

    /* JADX INFO: renamed from: k0 */
    public View[] f33561k0;

    /* JADX INFO: renamed from: l0 */
    public final SparseIntArray f33562l0;

    /* JADX INFO: renamed from: m0 */
    public final SparseIntArray f33563m0;

    /* JADX INFO: renamed from: n0 */
    public AbstractC9388c f33564n0;

    /* JADX INFO: renamed from: o0 */
    public final Rect f33565o0;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C9386a extends AbstractC9388c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC9388c
        /* JADX INFO: renamed from: e */
        public final int mo13362e(int i10, int i11) {
            return i10 % i11;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC9388c
        /* JADX INFO: renamed from: f */
        public final int mo13363f(int i10) {
            return 1;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9387b extends RecyclerView.C9414o {

        /* JADX INFO: renamed from: e */
        public int f33566e;

        /* JADX INFO: renamed from: f */
        public int f33567f;

        public C9387b(int i10, int i11) {
            super(i10, i11);
            this.f33566e = -1;
            this.f33567f = 0;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC9388c {

        /* JADX INFO: renamed from: a */
        public final SparseIntArray f33568a = new SparseIntArray();

        /* JADX INFO: renamed from: b */
        public final SparseIntArray f33569b = new SparseIntArray();

        /* JADX INFO: renamed from: c */
        public boolean f33570c = false;

        /* JADX INFO: renamed from: d */
        public boolean f33571d = false;

        /* JADX INFO: renamed from: a */
        public static int m13364a(SparseIntArray sparseIntArray, int i10) {
            int size = sparseIntArray.size() - 1;
            int i11 = 0;
            while (i11 <= size) {
                int i12 = (i11 + size) >>> 1;
                if (sparseIntArray.keyAt(i12) < i10) {
                    i11 = i12 + 1;
                } else {
                    size = i12 - 1;
                }
            }
            int i13 = i11 - 1;
            if (i13 < 0 || i13 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i13);
        }

        /* JADX INFO: renamed from: b */
        public final int m13365b(int i10, int i11) {
            if (!this.f33571d) {
                return m13367d(i10, i11);
            }
            SparseIntArray sparseIntArray = this.f33569b;
            int i12 = sparseIntArray.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int iM13367d = m13367d(i10, i11);
            sparseIntArray.put(i10, iM13367d);
            return iM13367d;
        }

        /* JADX INFO: renamed from: c */
        public final int m13366c(int i10, int i11) {
            if (!this.f33570c) {
                return mo13362e(i10, i11);
            }
            SparseIntArray sparseIntArray = this.f33568a;
            int i12 = sparseIntArray.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int iMo13362e = mo13362e(i10, i11);
            sparseIntArray.put(i10, iMo13362e);
            return iMo13362e;
        }

        /* JADX INFO: renamed from: d */
        public final int m13367d(int i10, int i11) {
            int i12;
            int iMo13363f;
            int i13;
            SparseIntArray sparseIntArray;
            int iM13364a;
            if (!this.f33571d || (iM13364a = m13364a((sparseIntArray = this.f33569b), i10)) == -1) {
                i12 = 0;
                iMo13363f = 0;
                i13 = 0;
            } else {
                i12 = sparseIntArray.get(iM13364a);
                i13 = iM13364a + 1;
                iMo13363f = mo13363f(iM13364a) + m13366c(iM13364a, i11);
                if (iMo13363f == i11) {
                    i12++;
                    iMo13363f = 0;
                }
            }
            int iMo13363f2 = mo13363f(i10);
            while (i13 < i10) {
                int iMo13363f3 = mo13363f(i13);
                iMo13363f += iMo13363f3;
                if (iMo13363f == i11) {
                    i12++;
                    iMo13363f = 0;
                } else if (iMo13363f > i11) {
                    i12++;
                    iMo13363f = iMo13363f3;
                }
                i13++;
            }
            return iMo13363f + iMo13363f2 > i11 ? i12 + 1 : i12;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0022  */
        /* JADX WARN: Code duplicated, block: B:14:0x0029  */
        /* JADX WARN: Code duplicated, block: B:15:0x002b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x002d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0029 -> B:17:0x002e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002b -> B:17:0x002e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002d -> B:17:0x002e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX INFO: renamed from: e */
        public int mo13362e(int r6, int r7) {
            /*
                r5 = this;
                int r0 = r5.mo13363f(r6)
                r1 = 0
                if (r0 != r7) goto L8
                goto L35
            L8:
                boolean r2 = r5.f33570c
                if (r2 == 0) goto L1e
                android.util.SparseIntArray r2 = r5.f33568a
                int r3 = m13364a(r2, r6)
                if (r3 < 0) goto L1e
                int r2 = r2.get(r3)
                int r4 = r5.mo13363f(r3)
                int r4 = r4 + r2
                goto L2e
            L1e:
                r3 = r1
                r4 = r3
            L20:
                if (r3 >= r6) goto L31
                int r2 = r5.mo13363f(r3)
                int r4 = r4 + r2
                if (r4 != r7) goto L2b
                r4 = r1
                goto L2e
            L2b:
                if (r4 <= r7) goto L2e
                r4 = r2
            L2e:
                int r3 = r3 + 1
                goto L20
            L31:
                int r0 = r0 + r4
                if (r0 > r7) goto L35
                return r4
            L35:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.AbstractC9388c.mo13362e(int, int):int");
        }

        /* JADX INFO: renamed from: f */
        public abstract int mo13363f(int i10);

        /* JADX INFO: renamed from: g */
        public final void m13368g() {
            this.f33568a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f33558h0 = false;
        this.f33559i0 = -1;
        this.f33562l0 = new SparseIntArray();
        this.f33563m0 = new SparseIntArray();
        this.f33564n0 = new C9386a();
        this.f33565o0 = new Rect();
        m13337H1(RecyclerView.AbstractC9413n.m13567W(context, attributeSet, i10, i11).f33771b);
    }

    /* JADX INFO: renamed from: A1 */
    public final void m13324A1(int i10) {
        int i11;
        int[] iArr = this.f33560j0;
        int i12 = this.f33559i0;
        if (iArr == null || iArr.length != i12 + 1 || iArr[iArr.length - 1] != i10) {
            iArr = new int[i12 + 1];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i10 / i12;
        int i15 = i10 % i12;
        int i16 = 0;
        for (int i17 = 1; i17 <= i12; i17++) {
            i13 += i15;
            if (i13 <= 0 || i12 - i13 >= i15) {
                i11 = i14;
            } else {
                i11 = i14 + 1;
                i13 -= i12;
            }
            i16 += i11;
            iArr[i17] = i16;
        }
        this.f33560j0 = iArr;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: B */
    public final int mo13325B(RecyclerView.C9425z c9425z) {
        return m13389X0(c9425z);
    }

    /* JADX INFO: renamed from: B1 */
    public final void m13326B1() {
        View[] viewArr = this.f33561k0;
        if (viewArr == null || viewArr.length != this.f33559i0) {
            this.f33561k0 = new View[this.f33559i0];
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: C */
    public final int mo13327C(RecyclerView.C9425z c9425z) {
        return m13390Y0(c9425z);
    }

    /* JADX INFO: renamed from: C1 */
    public final int m13328C1(int i10, int i11) {
        if (this.f33586M != 1 || !m13409n1()) {
            int[] iArr = this.f33560j0;
            return iArr[i11 + i10] - iArr[i10];
        }
        int[] iArr2 = this.f33560j0;
        int i12 = this.f33559i0;
        return iArr2[i12 - i10] - iArr2[(i12 - i10) - i11];
    }

    /* JADX INFO: renamed from: D1 */
    public final int m13329D1(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        if (!c9425z.f33814g) {
            return this.f33564n0.m13365b(i10, this.f33559i0);
        }
        int iM13614c = c9420u.m13614c(i10);
        if (iM13614c == -1) {
            return 0;
        }
        return this.f33564n0.m13365b(iM13614c, this.f33559i0);
    }

    /* JADX INFO: renamed from: E1 */
    public final int m13330E1(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        if (!c9425z.f33814g) {
            return this.f33564n0.m13366c(i10, this.f33559i0);
        }
        int i11 = this.f33563m0.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iM13614c = c9420u.m13614c(i10);
        if (iM13614c == -1) {
            return 0;
        }
        return this.f33564n0.m13366c(iM13614c, this.f33559i0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: F */
    public final RecyclerView.C9414o mo13331F() {
        return this.f33586M == 0 ? new C9387b(-2, -1) : new C9387b(-1, -2);
    }

    /* JADX INFO: renamed from: F1 */
    public final int m13332F1(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        if (!c9425z.f33814g) {
            return this.f33564n0.mo13363f(i10);
        }
        int i11 = this.f33562l0.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iM13614c = c9420u.m13614c(i10);
        if (iM13614c == -1) {
            return 1;
        }
        return this.f33564n0.mo13363f(iM13614c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: G */
    public final RecyclerView.C9414o mo13333G(Context context, AttributeSet attributeSet) {
        C9387b c9387b = new C9387b(context, attributeSet);
        c9387b.f33566e = -1;
        c9387b.f33567f = 0;
        return c9387b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: G0 */
    public final int mo13334G0(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        m13339I1();
        m13326B1();
        return super.mo13334G0(i10, c9420u, c9425z);
    }

    /* JADX INFO: renamed from: G1 */
    public final void m13335G1(View view, int i10, boolean z10) {
        int iM13559K;
        int iM13559K2;
        C9387b c9387b = (C9387b) view.getLayoutParams();
        Rect rect = c9387b.f33775b;
        int i11 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c9387b).topMargin + ((ViewGroup.MarginLayoutParams) c9387b).bottomMargin;
        int i12 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c9387b).leftMargin + ((ViewGroup.MarginLayoutParams) c9387b).rightMargin;
        int iM13328C1 = m13328C1(c9387b.f33566e, c9387b.f33567f);
        if (this.f33586M == 1) {
            iM13559K2 = RecyclerView.AbstractC9413n.m13559K(false, iM13328C1, i10, i12, ((ViewGroup.MarginLayoutParams) c9387b).width);
            iM13559K = RecyclerView.AbstractC9413n.m13559K(true, this.f33588T.mo13798l(), this.f33767y, i11, ((ViewGroup.MarginLayoutParams) c9387b).height);
        } else {
            int iM13559K3 = RecyclerView.AbstractC9413n.m13559K(false, iM13328C1, i10, i11, ((ViewGroup.MarginLayoutParams) c9387b).height);
            int iM13559K4 = RecyclerView.AbstractC9413n.m13559K(true, this.f33588T.mo13798l(), this.f33766x, i12, ((ViewGroup.MarginLayoutParams) c9387b).width);
            iM13559K = iM13559K3;
            iM13559K2 = iM13559K4;
        }
        RecyclerView.C9414o c9414o = (RecyclerView.C9414o) view.getLayoutParams();
        if (z10 ? m13586Q0(view, iM13559K2, iM13559K, c9414o) : m13585O0(view, iM13559K2, iM13559K, c9414o)) {
            view.measure(iM13559K2, iM13559K);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: H */
    public final RecyclerView.C9414o mo13336H(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            C9387b c9387b = new C9387b((ViewGroup.MarginLayoutParams) layoutParams);
            c9387b.f33566e = -1;
            c9387b.f33567f = 0;
            return c9387b;
        }
        C9387b c9387b2 = new C9387b(layoutParams);
        c9387b2.f33566e = -1;
        c9387b2.f33567f = 0;
        return c9387b2;
    }

    /* JADX INFO: renamed from: H1 */
    public final void m13337H1(int i10) {
        if (i10 == this.f33559i0) {
            return;
        }
        this.f33558h0 = true;
        if (i10 < 1) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "Span count should be at least 1. Provided "));
        }
        this.f33559i0 = i10;
        this.f33564n0.m13368g();
        m13577F0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: I0 */
    public int mo13338I0(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        m13339I1();
        m13326B1();
        return super.mo13338I0(i10, c9420u, c9425z);
    }

    /* JADX INFO: renamed from: I1 */
    public final void m13339I1() {
        int paddingBottom;
        int paddingTop;
        if (this.f33586M == 1) {
            paddingBottom = this.f33753H - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            paddingBottom = this.f33754L - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        m13324A1(paddingBottom - paddingTop);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: L */
    public final int mo13340L(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        if (this.f33586M == 1) {
            return this.f33559i0;
        }
        if (c9425z.m13638b() < 1) {
            return 0;
        }
        return m13329D1(c9425z.m13638b() - 1, c9420u, c9425z) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: L0 */
    public final void mo13341L0(Rect rect, int i10, int i11) {
        int iM13570u;
        int iM13570u2;
        if (this.f33560j0 == null) {
            super.mo13341L0(rect, i10, i11);
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.f33586M == 1) {
            int iHeight = rect.height() + paddingBottom;
            RecyclerView recyclerView = this.f33756b;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            iM13570u2 = RecyclerView.AbstractC9413n.m13570u(i11, iHeight, recyclerView.getMinimumHeight());
            int[] iArr = this.f33560j0;
            iM13570u = RecyclerView.AbstractC9413n.m13570u(i10, iArr[iArr.length - 1] + paddingRight, this.f33756b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + paddingRight;
            RecyclerView recyclerView2 = this.f33756b;
            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
            iM13570u = RecyclerView.AbstractC9413n.m13570u(i10, iWidth, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.f33560j0;
            iM13570u2 = RecyclerView.AbstractC9413n.m13570u(i11, iArr2[iArr2.length - 1] + paddingBottom, this.f33756b.getMinimumHeight());
        }
        this.f33756b.setMeasuredDimension(iM13570u, iM13570u2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: T0 */
    public boolean mo13342T0() {
        return this.f33597c0 == null && !this.f33558h0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: V0 */
    public final void mo13343V0(RecyclerView.C9425z c9425z, LinearLayoutManager.C9394c c9394c, RunnableC9446o.b bVar) {
        int i10;
        int iMo13363f = this.f33559i0;
        for (int i11 = 0; i11 < this.f33559i0 && (i10 = c9394c.f33614d) >= 0 && i10 < c9425z.m13638b() && iMo13363f > 0; i11++) {
            int i12 = c9394c.f33614d;
            bVar.m13749a(i12, Math.max(0, c9394c.f33617g));
            iMo13363f -= this.f33564n0.mo13363f(i12);
            c9394c.f33614d += c9394c.f33615e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: X */
    public final int mo13344X(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        if (this.f33586M == 0) {
            return this.f33559i0;
        }
        if (c9425z.m13638b() < 1) {
            return 0;
        }
        return m13329D1(c9425z.m13638b() - 1, c9420u, c9425z) + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e0, code lost:
    
        if (r13 == (r2 > r15)) goto L57;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View mo13345i0(View view, int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        View viewM13447F;
        int iM13579J;
        int i11;
        int iM13579J2;
        View view2;
        View view3;
        int i12;
        int i13;
        RecyclerView.C9420u c9420u2 = c9420u;
        RecyclerView.C9425z c9425z2 = c9425z;
        RecyclerView recyclerView = this.f33756b;
        if (recyclerView == null || (viewM13447F = recyclerView.m13447F(view)) == null || this.f33755a.f33912c.contains(viewM13447F)) {
            viewM13447F = null;
        }
        if (viewM13447F != null) {
            C9387b c9387b = (C9387b) viewM13447F.getLayoutParams();
            int i14 = c9387b.f33566e;
            int i15 = c9387b.f33567f + i14;
            if (super.mo13345i0(view, i10, c9420u, c9425z) != null) {
                if ((m13392Z0(i10) == 1) != this.f33591W) {
                    iM13579J2 = m13579J() - 1;
                    iM13579J = -1;
                    i11 = -1;
                } else {
                    iM13579J = m13579J();
                    i11 = 1;
                    iM13579J2 = 0;
                }
                boolean z10 = this.f33586M == 1 && m13409n1();
                int iM13329D1 = m13329D1(iM13579J2, c9420u2, c9425z2);
                View view4 = null;
                int i16 = -1;
                int i17 = -1;
                int iMin = 0;
                int i18 = iM13579J2;
                int iMin2 = 0;
                View view5 = null;
                while (true) {
                    view2 = view5;
                    if (i18 == iM13579J) {
                        break;
                    }
                    int iM13329D2 = m13329D1(i18, c9420u2, c9425z2);
                    View viewM13578I = m13578I(i18);
                    if (viewM13578I == viewM13447F) {
                        break;
                    }
                    if (!viewM13578I.hasFocusable() || iM13329D2 == iM13329D1) {
                        C9387b c9387b2 = (C9387b) viewM13578I.getLayoutParams();
                        int i19 = c9387b2.f33566e;
                        view3 = viewM13447F;
                        int i20 = c9387b2.f33567f + i19;
                        if (viewM13578I.hasFocusable() && i19 == i14 && i20 == i15) {
                            return viewM13578I;
                        }
                        if (!(viewM13578I.hasFocusable() && view4 == null) && (viewM13578I.hasFocusable() || view2 != null)) {
                            i12 = iM13579J;
                            int iMin3 = Math.min(i20, i15) - Math.max(i19, i14);
                            if (viewM13578I.hasFocusable()) {
                                if (iMin3 <= iMin) {
                                    if (iMin3 == iMin) {
                                    }
                                    i13 = iMin;
                                }
                                i13 = iMin;
                            } else if (view4 == null) {
                                i13 = iMin;
                                if (!this.f33757c.m13370b(viewM13578I) || !this.f33758d.m13370b(viewM13578I)) {
                                    if (iMin3 <= iMin2) {
                                        if (iMin3 == iMin2) {
                                            if (z10 == (i19 > i16)) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                i13 = iMin;
                            }
                            i18 += i11;
                            c9420u2 = c9420u;
                            c9425z2 = c9425z;
                            viewM13447F = view3;
                            iM13579J = i12;
                        } else {
                            i13 = iMin;
                            i12 = iM13579J;
                        }
                        if (viewM13578I.hasFocusable()) {
                            int i21 = c9387b2.f33566e;
                            iMin = Math.min(i20, i15) - Math.max(i19, i14);
                            view4 = viewM13578I;
                            i17 = i21;
                            view5 = view2;
                        } else {
                            int i22 = c9387b2.f33566e;
                            view5 = viewM13578I;
                            i16 = i22;
                            iMin = i13;
                            iMin2 = Math.min(i20, i15) - Math.max(i19, i14);
                        }
                        i18 += i11;
                        c9420u2 = c9420u;
                        c9425z2 = c9425z;
                        viewM13447F = view3;
                        iM13579J = i12;
                    } else {
                        if (view4 != null) {
                            break;
                        }
                        view3 = viewM13447F;
                        i13 = iMin;
                        i12 = iM13579J;
                    }
                    view5 = view2;
                    iMin = i13;
                    i18 += i11;
                    c9420u2 = c9420u;
                    c9425z2 = c9425z;
                    viewM13447F = view3;
                    iM13579J = i12;
                }
                return view4 != null ? view4 : view2;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: i1 */
    public final View mo13346i1(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z, boolean z10, boolean z11) {
        int i10;
        int iM13579J;
        int iM13579J2 = m13579J();
        int i11 = 1;
        if (z11) {
            iM13579J = m13579J() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iM13579J2;
            iM13579J = 0;
        }
        int iM13638b = c9425z.m13638b();
        m13394a1();
        int iMo13797k = this.f33588T.mo13797k();
        int iMo13793g = this.f33588T.mo13793g();
        View view = null;
        View view2 = null;
        while (iM13579J != i10) {
            View viewM13578I = m13578I(iM13579J);
            int iM13566V = RecyclerView.AbstractC9413n.m13566V(viewM13578I);
            if (iM13566V >= 0 && iM13566V < iM13638b && m13330E1(iM13566V, c9420u, c9425z) == 0) {
                if (((RecyclerView.C9414o) viewM13578I.getLayoutParams()).f33774a.m13521j()) {
                    if (view2 == null) {
                        view2 = viewM13578I;
                    }
                } else {
                    if (this.f33588T.mo13791e(viewM13578I) < iMo13793g && this.f33588T.mo13788b(viewM13578I) >= iMo13797k) {
                        return viewM13578I;
                    }
                    if (view == null) {
                        view = viewM13578I;
                    }
                }
            }
            iM13579J += i11;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: k0 */
    public final void mo13347k0(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z, C25281j c25281j) {
        super.mo13347k0(c9420u, c9425z, c25281j);
        c25281j.m31342h(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: m0 */
    public final void mo13348m0(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z, View view, C25281j c25281j) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C9387b)) {
            m13596l0(view, c25281j);
            return;
        }
        C9387b c9387b = (C9387b) layoutParams;
        int iM13329D1 = m13329D1(c9387b.f33774a.m13515d(), c9420u, c9425z);
        if (this.f33586M == 0) {
            c25281j.m31344j(C25281j.e.m31356a(c9387b.f33566e, c9387b.f33567f, iM13329D1, 1, false, false));
        } else {
            c25281j.m31344j(C25281j.e.m31356a(iM13329D1, 1, c9387b.f33566e, c9387b.f33567f, false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: n0 */
    public final void mo13349n0(int i10, int i11) {
        this.f33564n0.m13368g();
        this.f33564n0.f33569b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: o0 */
    public final void mo13350o0() {
        this.f33564n0.m13368g();
        this.f33564n0.f33569b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: o1 */
    public final void mo13351o1(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z, LinearLayoutManager.C9394c c9394c, LinearLayoutManager.C9393b c9393b) {
        int i10;
        int i11;
        int i12;
        int iMo13790d;
        int paddingLeft;
        int paddingTop;
        int iMo13790d2;
        int iM13559K;
        int iM13559K2;
        boolean z10;
        int i13;
        View viewM13432b;
        int iMo13796j = this.f33588T.mo13796j();
        boolean z11 = iMo13796j != 1073741824;
        int i14 = m13579J() > 0 ? this.f33560j0[this.f33559i0] : 0;
        if (z11) {
            m13339I1();
        }
        boolean z12 = c9394c.f33615e == 1;
        int iM13330E1 = this.f33559i0;
        if (!z12) {
            iM13330E1 = m13330E1(c9394c.f33614d, c9420u, c9425z) + m13332F1(c9394c.f33614d, c9420u, c9425z);
        }
        int i15 = 0;
        while (i15 < this.f33559i0 && (i13 = c9394c.f33614d) >= 0 && i13 < c9425z.m13638b() && iM13330E1 > 0) {
            int i16 = c9394c.f33614d;
            int iM13332F1 = m13332F1(i16, c9420u, c9425z);
            if (iM13332F1 > this.f33559i0) {
                throw new IllegalArgumentException(C1592m.m2677b(this.f33559i0, " spans.", C0004e.m31d("Item at position ", i16, " requires ", iM13332F1, " spans but GridLayoutManager has only ")));
            }
            iM13330E1 -= iM13332F1;
            if (iM13330E1 < 0 || (viewM13432b = c9394c.m13432b(c9420u)) == null) {
                break;
            }
            this.f33561k0[i15] = viewM13432b;
            i15++;
        }
        if (i15 == 0) {
            c9393b.f33608b = true;
            return;
        }
        if (z12) {
            i12 = 1;
            i11 = i15;
            i10 = 0;
        } else {
            i10 = i15 - 1;
            i11 = -1;
            i12 = -1;
        }
        int i17 = 0;
        while (i10 != i11) {
            View view = this.f33561k0[i10];
            C9387b c9387b = (C9387b) view.getLayoutParams();
            int iM13332F2 = m13332F1(RecyclerView.AbstractC9413n.m13566V(view), c9420u, c9425z);
            c9387b.f33567f = iM13332F2;
            c9387b.f33566e = i17;
            i17 += iM13332F2;
            i10 += i12;
        }
        float f10 = 0.0f;
        int i18 = 0;
        for (int i19 = 0; i19 < i15; i19++) {
            View view2 = this.f33561k0[i19];
            if (c9394c.f33621k != null) {
                z10 = false;
                if (z12) {
                    m13598n(view2, -1, true);
                } else {
                    m13598n(view2, 0, true);
                }
            } else if (z12) {
                m13597m(view2);
                z10 = false;
            } else {
                z10 = false;
                m13598n(view2, 0, false);
            }
            m13600q(this.f33565o0, view2);
            m13335G1(view2, iMo13796j, z10);
            int iMo13789c = this.f33588T.mo13789c(view2);
            if (iMo13789c > i18) {
                i18 = iMo13789c;
            }
            float fMo13790d = (this.f33588T.mo13790d(view2) * 1.0f) / ((C9387b) view2.getLayoutParams()).f33567f;
            if (fMo13790d > f10) {
                f10 = fMo13790d;
            }
        }
        if (z11) {
            m13324A1(Math.max(Math.round(f10 * this.f33559i0), i14));
            i18 = 0;
            for (int i20 = 0; i20 < i15; i20++) {
                View view3 = this.f33561k0[i20];
                m13335G1(view3, C16311C.BUFFER_FLAG_ENCRYPTED, true);
                int iMo13789c2 = this.f33588T.mo13789c(view3);
                if (iMo13789c2 > i18) {
                    i18 = iMo13789c2;
                }
            }
        }
        for (int i21 = 0; i21 < i15; i21++) {
            View view4 = this.f33561k0[i21];
            if (this.f33588T.mo13789c(view4) != i18) {
                C9387b c9387b2 = (C9387b) view4.getLayoutParams();
                Rect rect = c9387b2.f33775b;
                int i22 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c9387b2).topMargin + ((ViewGroup.MarginLayoutParams) c9387b2).bottomMargin;
                int i23 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c9387b2).leftMargin + ((ViewGroup.MarginLayoutParams) c9387b2).rightMargin;
                int iM13328C1 = m13328C1(c9387b2.f33566e, c9387b2.f33567f);
                if (this.f33586M == 1) {
                    iM13559K2 = RecyclerView.AbstractC9413n.m13559K(false, iM13328C1, C16311C.BUFFER_FLAG_ENCRYPTED, i23, ((ViewGroup.MarginLayoutParams) c9387b2).width);
                    iM13559K = View.MeasureSpec.makeMeasureSpec(i18 - i22, C16311C.BUFFER_FLAG_ENCRYPTED);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i18 - i23, C16311C.BUFFER_FLAG_ENCRYPTED);
                    iM13559K = RecyclerView.AbstractC9413n.m13559K(false, iM13328C1, C16311C.BUFFER_FLAG_ENCRYPTED, i22, ((ViewGroup.MarginLayoutParams) c9387b2).height);
                    iM13559K2 = iMakeMeasureSpec;
                }
                if (m13586Q0(view4, iM13559K2, iM13559K, (RecyclerView.C9414o) view4.getLayoutParams())) {
                    view4.measure(iM13559K2, iM13559K);
                }
            }
        }
        c9393b.f33607a = i18;
        if (this.f33586M != 1) {
            if (c9394c.f33616f == -1) {
                int i24 = c9394c.f33612b;
                paddingLeft = i24 - i18;
                iMo13790d = i24;
            } else {
                int i25 = c9394c.f33612b;
                iMo13790d = i25 + i18;
                paddingLeft = i25;
            }
            paddingTop = 0;
            iMo13790d2 = 0;
        } else if (c9394c.f33616f == -1) {
            iMo13790d2 = c9394c.f33612b;
            paddingTop = iMo13790d2 - i18;
            paddingLeft = 0;
            iMo13790d = 0;
        } else {
            int i26 = c9394c.f33612b;
            paddingTop = i26;
            iMo13790d = 0;
            iMo13790d2 = i26 + i18;
            paddingLeft = 0;
        }
        for (int i27 = 0; i27 < i15; i27++) {
            View view5 = this.f33561k0[i27];
            C9387b c9387b3 = (C9387b) view5.getLayoutParams();
            if (this.f33586M != 1) {
                paddingTop = getPaddingTop() + this.f33560j0[c9387b3.f33566e];
                iMo13790d2 = this.f33588T.mo13790d(view5) + paddingTop;
            } else if (m13409n1()) {
                int paddingLeft2 = getPaddingLeft() + this.f33560j0[this.f33559i0 - c9387b3.f33566e];
                iMo13790d = paddingLeft2;
                paddingLeft = paddingLeft2 - this.f33588T.mo13790d(view5);
            } else {
                paddingLeft = getPaddingLeft() + this.f33560j0[c9387b3.f33566e];
                iMo13790d = this.f33588T.mo13790d(view5) + paddingLeft;
            }
            RecyclerView.AbstractC9413n.m13569b0(view5, paddingLeft, paddingTop, iMo13790d, iMo13790d2);
            if (c9387b3.f33774a.m13521j() || c9387b3.f33774a.m13524m()) {
                c9393b.f33609c = true;
            }
            c9393b.f33610d = view5.hasFocusable() | c9393b.f33610d;
        }
        Arrays.fill(this.f33561k0, (Object) null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: p0 */
    public final void mo13352p0(int i10, int i11) {
        this.f33564n0.m13368g();
        this.f33564n0.f33569b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: p1 */
    public final void mo13353p1(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z, LinearLayoutManager.C9392a c9392a, int i10) {
        m13339I1();
        if (c9425z.m13638b() > 0 && !c9425z.f33814g) {
            boolean z10 = i10 == 1;
            int iM13330E1 = m13330E1(c9392a.f33603b, c9420u, c9425z);
            if (z10) {
                while (iM13330E1 > 0) {
                    int i11 = c9392a.f33603b;
                    if (i11 <= 0) {
                        break;
                    }
                    int i12 = i11 - 1;
                    c9392a.f33603b = i12;
                    iM13330E1 = m13330E1(i12, c9420u, c9425z);
                }
            } else {
                int iM13638b = c9425z.m13638b() - 1;
                int i13 = c9392a.f33603b;
                while (i13 < iM13638b) {
                    int i14 = i13 + 1;
                    int iM13330E2 = m13330E1(i14, c9420u, c9425z);
                    if (iM13330E2 <= iM13330E1) {
                        break;
                    }
                    i13 = i14;
                    iM13330E1 = iM13330E2;
                }
                c9392a.f33603b = i13;
            }
        }
        m13326B1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: q0 */
    public final void mo13354q0(int i10, int i11) {
        this.f33564n0.m13368g();
        this.f33564n0.f33569b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: s0 */
    public final void mo13355s0(RecyclerView recyclerView, int i10, int i11) {
        this.f33564n0.m13368g();
        this.f33564n0.f33569b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: t */
    public final boolean mo13356t(RecyclerView.C9414o c9414o) {
        return c9414o instanceof C9387b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: t0 */
    public void mo13357t0(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        boolean z10 = c9425z.f33814g;
        SparseIntArray sparseIntArray = this.f33563m0;
        SparseIntArray sparseIntArray2 = this.f33562l0;
        if (z10) {
            int iM13579J = m13579J();
            for (int i10 = 0; i10 < iM13579J; i10++) {
                C9387b c9387b = (C9387b) m13578I(i10).getLayoutParams();
                int iM13515d = c9387b.f33774a.m13515d();
                sparseIntArray2.put(iM13515d, c9387b.f33567f);
                sparseIntArray.put(iM13515d, c9387b.f33566e);
            }
        }
        super.mo13357t0(c9420u, c9425z);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: u0 */
    public final void mo13358u0(RecyclerView.C9425z c9425z) {
        super.mo13358u0(c9425z);
        this.f33558h0 = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: w1 */
    public final void mo13359w1(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.mo13359w1(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: y */
    public final int mo13360y(RecyclerView.C9425z c9425z) {
        return m13389X0(c9425z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: z */
    public final int mo13361z(RecyclerView.C9425z c9425z) {
        return m13390Y0(c9425z);
    }

    public GridLayoutManager(int i10, int i11) {
        super(i11);
        this.f33558h0 = false;
        this.f33559i0 = -1;
        this.f33562l0 = new SparseIntArray();
        this.f33563m0 = new SparseIntArray();
        this.f33564n0 = new C9386a();
        this.f33565o0 = new Rect();
        m13337H1(i10);
    }

    public GridLayoutManager(int i10) {
        super(1);
        this.f33558h0 = false;
        this.f33559i0 = -1;
        this.f33562l0 = new SparseIntArray();
        this.f33563m0 = new SparseIntArray();
        this.f33564n0 = new C9386a();
        this.f33565o0 = new Rect();
        m13337H1(i10);
    }
}
