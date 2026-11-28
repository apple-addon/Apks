package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import java.util.Arrays;
import java.util.WeakHashMap;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f33057h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f33058i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int[] f33059j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public View[] f33060k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final SparseIntArray f33061l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final SparseIntArray f33062m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public c f33063n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final Rect f33064o0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public final int e(int i10, int i11) {
            return i10 % i11;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public final int f(int i10) {
            return 1;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends RecyclerView.o {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33065e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f33066f;

        public b(int i10, int i11) {
            super(i10, i11);
            this.f33065e = -1;
            this.f33066f = 0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseIntArray f33067a = new SparseIntArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparseIntArray f33068b = new SparseIntArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f33069c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f33070d = false;

        public static int a(SparseIntArray sparseIntArray, int i10) {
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

        public final int b(int i10, int i11) {
            if (!this.f33070d) {
                return d(i10, i11);
            }
            SparseIntArray sparseIntArray = this.f33068b;
            int i12 = sparseIntArray.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int iD = d(i10, i11);
            sparseIntArray.put(i10, iD);
            return iD;
        }

        public final int c(int i10, int i11) {
            if (!this.f33069c) {
                return e(i10, i11);
            }
            SparseIntArray sparseIntArray = this.f33067a;
            int i12 = sparseIntArray.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int iE = e(i10, i11);
            sparseIntArray.put(i10, iE);
            return iE;
        }

        public final int d(int i10, int i11) {
            int i12;
            int iF;
            int i13;
            SparseIntArray sparseIntArray;
            int iA;
            if (!this.f33070d || (iA = a((sparseIntArray = this.f33068b), i10)) == -1) {
                i12 = 0;
                iF = 0;
                i13 = 0;
            } else {
                i12 = sparseIntArray.get(iA);
                i13 = iA + 1;
                iF = f(iA) + c(iA, i11);
                if (iF == i11) {
                    i12++;
                    iF = 0;
                }
            }
            int iF2 = f(i10);
            while (i13 < i10) {
                int iF3 = f(i13);
                iF += iF3;
                if (iF == i11) {
                    i12++;
                    iF = 0;
                } else if (iF > i11) {
                    i12++;
                    iF = iF3;
                }
                i13++;
            }
            return iF + iF2 > i11 ? i12 + 1 : i12;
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
        public int e(int r6, int r7) {
            /*
                r5 = this;
                int r0 = r5.f(r6)
                r1 = 0
                if (r0 != r7) goto L8
                goto L35
            L8:
                boolean r2 = r5.f33069c
                if (r2 == 0) goto L1e
                android.util.SparseIntArray r2 = r5.f33067a
                int r3 = a(r2, r6)
                if (r3 < 0) goto L1e
                int r2 = r2.get(r3)
                int r4 = r5.f(r3)
                int r4 = r4 + r2
                goto L2e
            L1e:
                r3 = r1
                r4 = r3
            L20:
                if (r3 >= r6) goto L31
                int r2 = r5.f(r3)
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.c.e(int, int):int");
        }

        public abstract int f(int i10);

        public final void g() {
            this.f33067a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f33057h0 = false;
        this.f33058i0 = -1;
        this.f33061l0 = new SparseIntArray();
        this.f33062m0 = new SparseIntArray();
        this.f33063n0 = new a();
        this.f33064o0 = new Rect();
        H1(RecyclerView.n.W(context, attributeSet, i10, i11).f33266b);
    }

    public final void A1(int i10) {
        int i11;
        int[] iArr = this.f33059j0;
        int i12 = this.f33058i0;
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
        this.f33059j0 = iArr;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int B(RecyclerView.z zVar) {
        return X0(zVar);
    }

    public final void B1() {
        View[] viewArr = this.f33060k0;
        if (viewArr == null || viewArr.length != this.f33058i0) {
            this.f33060k0 = new View[this.f33058i0];
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int C(RecyclerView.z zVar) {
        return Y0(zVar);
    }

    public final int C1(int i10, int i11) {
        if (this.f33085M != 1 || !n1()) {
            int[] iArr = this.f33059j0;
            return iArr[i11 + i10] - iArr[i10];
        }
        int[] iArr2 = this.f33059j0;
        int i12 = this.f33058i0;
        return iArr2[i12 - i10] - iArr2[(i12 - i10) - i11];
    }

    public final int D1(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        if (!zVar.f33309g) {
            return this.f33063n0.b(i10, this.f33058i0);
        }
        int iC = uVar.c(i10);
        if (iC == -1) {
            return 0;
        }
        return this.f33063n0.b(iC, this.f33058i0);
    }

    public final int E1(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        if (!zVar.f33309g) {
            return this.f33063n0.c(i10, this.f33058i0);
        }
        int i11 = this.f33062m0.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iC = uVar.c(i10);
        if (iC == -1) {
            return 0;
        }
        return this.f33063n0.c(iC, this.f33058i0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o F() {
        return this.f33085M == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    public final int F1(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        if (!zVar.f33309g) {
            return this.f33063n0.f(i10);
        }
        int i11 = this.f33061l0.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iC = uVar.c(i10);
        if (iC == -1) {
            return 1;
        }
        return this.f33063n0.f(iC);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o G(Context context, AttributeSet attributeSet) {
        b bVar = new b(context, attributeSet);
        bVar.f33065e = -1;
        bVar.f33066f = 0;
        return bVar;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int G0(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        I1();
        B1();
        return super.G0(i10, uVar, zVar);
    }

    public final void G1(View view, int i10, boolean z10) {
        int iK;
        int iK2;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f33270b;
        int i11 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i12 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int iC1 = C1(bVar.f33065e, bVar.f33066f);
        if (this.f33085M == 1) {
            iK2 = RecyclerView.n.K(false, iC1, i10, i12, ((ViewGroup.MarginLayoutParams) bVar).width);
            iK = RecyclerView.n.K(true, this.f33087T.l(), this.f33262y, i11, ((ViewGroup.MarginLayoutParams) bVar).height);
        } else {
            int iK3 = RecyclerView.n.K(false, iC1, i10, i11, ((ViewGroup.MarginLayoutParams) bVar).height);
            int iK4 = RecyclerView.n.K(true, this.f33087T.l(), this.f33261x, i12, ((ViewGroup.MarginLayoutParams) bVar).width);
            iK = iK3;
            iK2 = iK4;
        }
        RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
        if (z10 ? Q0(view, iK2, iK, oVar) : O0(view, iK2, iK, oVar)) {
            view.measure(iK2, iK);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o H(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            b bVar = new b((ViewGroup.MarginLayoutParams) layoutParams);
            bVar.f33065e = -1;
            bVar.f33066f = 0;
            return bVar;
        }
        b bVar2 = new b(layoutParams);
        bVar2.f33065e = -1;
        bVar2.f33066f = 0;
        return bVar2;
    }

    public final void H1(int i10) {
        if (i10 == this.f33058i0) {
            return;
        }
        this.f33057h0 = true;
        if (i10 < 1) {
            throw new IllegalArgumentException(F9.c.a(i10, "Span count should be at least 1. Provided "));
        }
        this.f33058i0 = i10;
        this.f33063n0.g();
        F0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public int I0(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        I1();
        B1();
        return super.I0(i10, uVar, zVar);
    }

    public final void I1() {
        int paddingBottom;
        int paddingTop;
        if (this.f33085M == 1) {
            paddingBottom = this.f33249H - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            paddingBottom = this.f33250L - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        A1(paddingBottom - paddingTop);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int L(RecyclerView.u uVar, RecyclerView.z zVar) {
        if (this.f33085M == 1) {
            return this.f33058i0;
        }
        if (zVar.b() < 1) {
            return 0;
        }
        return D1(zVar.b() - 1, uVar, zVar) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void L0(Rect rect, int i10, int i11) {
        int iU;
        int iU2;
        if (this.f33059j0 == null) {
            super.L0(rect, i10, i11);
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.f33085M == 1) {
            int iHeight = rect.height() + paddingBottom;
            RecyclerView recyclerView = this.f33252b;
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
            iU2 = RecyclerView.n.u(i11, iHeight, recyclerView.getMinimumHeight());
            int[] iArr = this.f33059j0;
            iU = RecyclerView.n.u(i10, iArr[iArr.length - 1] + paddingRight, this.f33252b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + paddingRight;
            RecyclerView recyclerView2 = this.f33252b;
            WeakHashMap<View, Q> weakHashMap2 = p468x2.E.f82782a;
            iU = RecyclerView.n.u(i10, iWidth, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.f33059j0;
            iU2 = RecyclerView.n.u(i11, iArr2[iArr2.length - 1] + paddingBottom, this.f33252b.getMinimumHeight());
        }
        this.f33252b.setMeasuredDimension(iU, iU2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public boolean T0() {
        return this.f33096c0 == null && !this.f33057h0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void V0(RecyclerView.z zVar, LinearLayoutManager.c cVar, o.b bVar) {
        int i10;
        int iF = this.f33058i0;
        for (int i11 = 0; i11 < this.f33058i0 && (i10 = cVar.f33113d) >= 0 && i10 < zVar.b() && iF > 0; i11++) {
            int i12 = cVar.f33113d;
            bVar.a(i12, Math.max(0, cVar.f33116g));
            iF -= this.f33063n0.f(i12);
            cVar.f33113d += cVar.f33114e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int X(RecyclerView.u uVar, RecyclerView.z zVar) {
        if (this.f33085M == 0) {
            return this.f33058i0;
        }
        if (zVar.b() < 1) {
            return 0;
        }
        return D1(zVar.b() - 1, uVar, zVar) + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e0, code lost:
    
        if (r13 == (r2 > r15)) goto L57;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View i0(android.view.View r23, int r24, androidx.recyclerview.widget.RecyclerView.u r25, androidx.recyclerview.widget.RecyclerView.z r26) {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.i0(android.view.View, int, androidx.recyclerview.widget.RecyclerView$u, androidx.recyclerview.widget.RecyclerView$z):android.view.View");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View i1(RecyclerView.u uVar, RecyclerView.z zVar, boolean z10, boolean z11) {
        int i10;
        int iJ;
        int iJ2 = J();
        int i11 = 1;
        if (z11) {
            iJ = J() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iJ2;
            iJ = 0;
        }
        int iB = zVar.b();
        a1();
        int iK = this.f33087T.k();
        int iG = this.f33087T.g();
        View view = null;
        View view2 = null;
        while (iJ != i10) {
            View viewI = I(iJ);
            int iV = RecyclerView.n.V(viewI);
            if (iV >= 0 && iV < iB && E1(iV, uVar, zVar) == 0) {
                if (((RecyclerView.o) viewI.getLayoutParams()).f33269a.j()) {
                    if (view2 == null) {
                        view2 = viewI;
                    }
                } else {
                    if (this.f33087T.e(viewI) < iG && this.f33087T.b(viewI) >= iK) {
                        return viewI;
                    }
                    if (view == null) {
                        view = viewI;
                    }
                }
            }
            iJ += i11;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void k0(RecyclerView.u uVar, RecyclerView.z zVar, p488y2.j jVar) {
        super.k0(uVar, zVar, jVar);
        jVar.h(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void m0(RecyclerView.u uVar, RecyclerView.z zVar, View view, p488y2.j jVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            l0(view, jVar);
            return;
        }
        b bVar = (b) layoutParams;
        int iD1 = D1(bVar.f33269a.d(), uVar, zVar);
        if (this.f33085M == 0) {
            jVar.j(y2.j.e.a(bVar.f33065e, bVar.f33066f, iD1, 1, false, false));
        } else {
            jVar.j(y2.j.e.a(iD1, 1, bVar.f33065e, bVar.f33066f, false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void n0(int i10, int i11) {
        this.f33063n0.g();
        this.f33063n0.f33068b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void o0() {
        this.f33063n0.g();
        this.f33063n0.f33068b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void o1(RecyclerView.u uVar, RecyclerView.z zVar, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i10;
        int i11;
        int i12;
        int iD;
        int paddingLeft;
        int paddingTop;
        int iD2;
        int iK;
        int iK2;
        boolean z10;
        int i13;
        View viewB;
        int iJ = this.f33087T.j();
        boolean z11 = iJ != 1073741824;
        int i14 = J() > 0 ? this.f33059j0[this.f33058i0] : 0;
        if (z11) {
            I1();
        }
        boolean z12 = cVar.f33114e == 1;
        int iE1 = this.f33058i0;
        if (!z12) {
            iE1 = E1(cVar.f33113d, uVar, zVar) + F1(cVar.f33113d, uVar, zVar);
        }
        int i15 = 0;
        while (i15 < this.f33058i0 && (i13 = cVar.f33113d) >= 0 && i13 < zVar.b() && iE1 > 0) {
            int i16 = cVar.f33113d;
            int iF1 = F1(i16, uVar, zVar);
            if (iF1 > this.f33058i0) {
                throw new IllegalArgumentException(G8.m.b(this.f33058i0, " spans.", A.e.d("Item at position ", i16, " requires ", iF1, " spans but GridLayoutManager has only ")));
            }
            iE1 -= iF1;
            if (iE1 < 0 || (viewB = cVar.b(uVar)) == null) {
                break;
            }
            this.f33060k0[i15] = viewB;
            i15++;
        }
        if (i15 == 0) {
            bVar.f33107b = true;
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
            View view = this.f33060k0[i10];
            b bVar2 = (b) view.getLayoutParams();
            int iF2 = F1(RecyclerView.n.V(view), uVar, zVar);
            bVar2.f33066f = iF2;
            bVar2.f33065e = i17;
            i17 += iF2;
            i10 += i12;
        }
        float f10 = 0.0f;
        int i18 = 0;
        for (int i19 = 0; i19 < i15; i19++) {
            View view2 = this.f33060k0[i19];
            if (cVar.f33120k != null) {
                z10 = false;
                if (z12) {
                    n(view2, -1, true);
                } else {
                    n(view2, 0, true);
                }
            } else if (z12) {
                m(view2);
                z10 = false;
            } else {
                z10 = false;
                n(view2, 0, false);
            }
            q(this.f33064o0, view2);
            G1(view2, iJ, z10);
            int iC = this.f33087T.c(view2);
            if (iC > i18) {
                i18 = iC;
            }
            float fD = (this.f33087T.d(view2) * 1.0f) / ((b) view2.getLayoutParams()).f33066f;
            if (fD > f10) {
                f10 = fD;
            }
        }
        if (z11) {
            A1(Math.max(Math.round(f10 * this.f33058i0), i14));
            i18 = 0;
            for (int i20 = 0; i20 < i15; i20++) {
                View view3 = this.f33060k0[i20];
                G1(view3, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED, true);
                int iC2 = this.f33087T.c(view3);
                if (iC2 > i18) {
                    i18 = iC2;
                }
            }
        }
        for (int i21 = 0; i21 < i15; i21++) {
            View view4 = this.f33060k0[i21];
            if (this.f33087T.c(view4) != i18) {
                b bVar3 = (b) view4.getLayoutParams();
                Rect rect = bVar3.f33270b;
                int i22 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar3).topMargin + ((ViewGroup.MarginLayoutParams) bVar3).bottomMargin;
                int i23 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar3).leftMargin + ((ViewGroup.MarginLayoutParams) bVar3).rightMargin;
                int iC1 = C1(bVar3.f33065e, bVar3.f33066f);
                if (this.f33085M == 1) {
                    iK2 = RecyclerView.n.K(false, iC1, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED, i23, ((ViewGroup.MarginLayoutParams) bVar3).width);
                    iK = View.MeasureSpec.makeMeasureSpec(i18 - i22, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i18 - i23, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED);
                    iK = RecyclerView.n.K(false, iC1, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED, i22, ((ViewGroup.MarginLayoutParams) bVar3).height);
                    iK2 = iMakeMeasureSpec;
                }
                if (Q0(view4, iK2, iK, (RecyclerView.o) view4.getLayoutParams())) {
                    view4.measure(iK2, iK);
                }
            }
        }
        bVar.f33106a = i18;
        if (this.f33085M != 1) {
            if (cVar.f33115f == -1) {
                int i24 = cVar.f33111b;
                paddingLeft = i24 - i18;
                iD = i24;
            } else {
                int i25 = cVar.f33111b;
                iD = i25 + i18;
                paddingLeft = i25;
            }
            paddingTop = 0;
            iD2 = 0;
        } else if (cVar.f33115f == -1) {
            iD2 = cVar.f33111b;
            paddingTop = iD2 - i18;
            paddingLeft = 0;
            iD = 0;
        } else {
            int i26 = cVar.f33111b;
            paddingTop = i26;
            iD = 0;
            iD2 = i26 + i18;
            paddingLeft = 0;
        }
        for (int i27 = 0; i27 < i15; i27++) {
            View view5 = this.f33060k0[i27];
            b bVar4 = (b) view5.getLayoutParams();
            if (this.f33085M != 1) {
                paddingTop = getPaddingTop() + this.f33059j0[bVar4.f33065e];
                iD2 = this.f33087T.d(view5) + paddingTop;
            } else if (n1()) {
                int paddingLeft2 = getPaddingLeft() + this.f33059j0[this.f33058i0 - bVar4.f33065e];
                iD = paddingLeft2;
                paddingLeft = paddingLeft2 - this.f33087T.d(view5);
            } else {
                paddingLeft = getPaddingLeft() + this.f33059j0[bVar4.f33065e];
                iD = this.f33087T.d(view5) + paddingLeft;
            }
            RecyclerView.n.b0(view5, paddingLeft, paddingTop, iD, iD2);
            if (bVar4.f33269a.j() || bVar4.f33269a.m()) {
                bVar.f33108c = true;
            }
            bVar.f33109d = view5.hasFocusable() | bVar.f33109d;
        }
        Arrays.fill(this.f33060k0, (Object) null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void p0(int i10, int i11) {
        this.f33063n0.g();
        this.f33063n0.f33068b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void p1(RecyclerView.u uVar, RecyclerView.z zVar, LinearLayoutManager.a aVar, int i10) {
        I1();
        if (zVar.b() > 0 && !zVar.f33309g) {
            boolean z10 = i10 == 1;
            int iE1 = E1(aVar.f33102b, uVar, zVar);
            if (z10) {
                while (iE1 > 0) {
                    int i11 = aVar.f33102b;
                    if (i11 <= 0) {
                        break;
                    }
                    int i12 = i11 - 1;
                    aVar.f33102b = i12;
                    iE1 = E1(i12, uVar, zVar);
                }
            } else {
                int iB = zVar.b() - 1;
                int i13 = aVar.f33102b;
                while (i13 < iB) {
                    int i14 = i13 + 1;
                    int iE2 = E1(i14, uVar, zVar);
                    if (iE2 <= iE1) {
                        break;
                    }
                    i13 = i14;
                    iE1 = iE2;
                }
                aVar.f33102b = i13;
            }
        }
        B1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void q0(int i10, int i11) {
        this.f33063n0.g();
        this.f33063n0.f33068b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void s0(RecyclerView recyclerView, int i10, int i11) {
        this.f33063n0.g();
        this.f33063n0.f33068b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean t(RecyclerView.o oVar) {
        return oVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public void t0(RecyclerView.u uVar, RecyclerView.z zVar) {
        boolean z10 = zVar.f33309g;
        SparseIntArray sparseIntArray = this.f33062m0;
        SparseIntArray sparseIntArray2 = this.f33061l0;
        if (z10) {
            int iJ = J();
            for (int i10 = 0; i10 < iJ; i10++) {
                b bVar = (b) I(i10).getLayoutParams();
                int iD = bVar.f33269a.d();
                sparseIntArray2.put(iD, bVar.f33066f);
                sparseIntArray.put(iD, bVar.f33065e);
            }
        }
        super.t0(uVar, zVar);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final void u0(RecyclerView.z zVar) {
        super.u0(zVar);
        this.f33057h0 = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void w1(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.w1(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int y(RecyclerView.z zVar) {
        return X0(zVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int z(RecyclerView.z zVar) {
        return Y0(zVar);
    }

    public GridLayoutManager(int i10, int i11) {
        super(i11);
        this.f33057h0 = false;
        this.f33058i0 = -1;
        this.f33061l0 = new SparseIntArray();
        this.f33062m0 = new SparseIntArray();
        this.f33063n0 = new a();
        this.f33064o0 = new Rect();
        H1(i10);
    }

    public GridLayoutManager(int i10) {
        super(1);
        this.f33057h0 = false;
        this.f33058i0 = -1;
        this.f33061l0 = new SparseIntArray();
        this.f33062m0 = new SparseIntArray();
        this.f33063n0 = new a();
        this.f33064o0 = new Rect();
        H1(i10);
    }
}
