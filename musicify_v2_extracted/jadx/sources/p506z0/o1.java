package p506z0;

import Ag.b;
import F.A;
import F.B;
import F.C;
import F.C1106n;
import F.H;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.x;
import p242la.C5335f0;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f86087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f86088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f86089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<C6953a> f86090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap<C6953a, C6954a0> f86091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public B<C> f86092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f86093g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f86094h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f86095i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f86096j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f86097k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f86098m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f86099n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f86100o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b f86101p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b f86102q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final b f86103r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public B<H<Object>> f86104s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f86105t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f86106u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f86107v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public A f86108x;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public static List a(o1 o1Var, int i10, o1 o1Var2, boolean z10, boolean z11, boolean z12) {
            List list;
            List list2;
            boolean zK;
            List list3;
            int i11;
            C6953a c6953aT;
            List list4;
            int iU = o1Var.u(i10);
            int i12 = i10 + iU;
            int iF = o1Var.f(i10);
            int iF2 = o1Var.f(i12);
            int i13 = iF2 - iF;
            boolean z13 = i10 >= 0 && (o1Var.f86088b[(o1Var.r(i10) * 5) + 1] & 201326592) != 0;
            o1Var2.w(iU);
            o1Var2.x(i13, o1Var2.f86105t);
            if (o1Var.f86093g < i12) {
                o1Var.B(i12);
            }
            if (o1Var.f86097k < iF2) {
                o1Var.C(iF2, i12);
            }
            int[] iArr = o1Var2.f86088b;
            int i14 = o1Var2.f86105t;
            int i15 = i14 * 5;
            C5335f0.f(i15, i10 * 5, i12 * 5, o1Var.f86088b, iArr);
            Object[] objArr = o1Var2.f86089c;
            int i16 = o1Var2.f86095i;
            System.arraycopy(o1Var.f86089c, iF, objArr, i16, i13);
            int i17 = o1Var2.f86107v;
            iArr[i15 + 2] = i17;
            int i18 = i14 - i10;
            int i19 = i14 + iU;
            int iG = i16 - o1Var2.g(i14, iArr);
            int i20 = o1Var2.f86098m;
            int i21 = o1Var2.l;
            int length = objArr.length;
            boolean z14 = z13;
            int i22 = i20;
            int i23 = i14;
            while (i23 < i19) {
                if (i23 != i14) {
                    int i24 = (i23 * 5) + 2;
                    iArr[i24] = iArr[i24] + i18;
                }
                int[] iArr2 = iArr;
                iArr2[(i23 * 5) + 4] = o1.i(o1Var2.g(i23, iArr) + iG, i22 < i23 ? 0 : o1Var2.f86097k, i21, length);
                if (i23 == i22) {
                    i22++;
                }
                i23++;
                i14 = i14;
                iArr = iArr2;
            }
            int[] iArr3 = iArr;
            o1Var2.f86098m = i22;
            int iB = n1.b(o1Var.f86090d, i10, o1Var.p());
            int iB2 = n1.b(o1Var.f86090d, i12, o1Var.p());
            if (iB < iB2) {
                ArrayList<C6953a> arrayList = o1Var.f86090d;
                ArrayList arrayList2 = new ArrayList(iB2 - iB);
                for (int i25 = iB; i25 < iB2; i25++) {
                    C6953a c6953a = arrayList.get(i25);
                    c6953a.f85995a += i18;
                    arrayList2.add(c6953a);
                }
                o1Var2.f86090d.addAll(n1.b(o1Var2.f86090d, o1Var2.f86105t, o1Var2.p()), arrayList2);
                arrayList.subList(iB, iB2).clear();
                list = arrayList2;
            } else {
                list = x.f36258a;
            }
            List list5 = list;
            if (!list5.isEmpty()) {
                HashMap<C6953a, C6954a0> map = o1Var.f86091e;
                HashMap<C6953a, C6954a0> map2 = o1Var2.f86091e;
                if (map != null && map2 != null) {
                    int size = list5.size();
                    for (int i26 = 0; i26 < size; i26++) {
                        C6953a c6953a2 = (C6953a) list.get(i26);
                        C6954a0 c6954a0 = map.get(c6953a2);
                        if (c6954a0 != null) {
                            map.remove(c6953a2);
                            map2.put(c6953a2, c6954a0);
                        }
                    }
                }
            }
            int i27 = o1Var2.f86107v;
            C6954a0 c6954a0Q = o1Var2.Q(i17);
            if (c6954a0Q != null) {
                int i28 = i27 + 1;
                int i29 = o1Var2.f86105t;
                int i30 = -1;
                while (i28 < i29) {
                    i30 = i28;
                    i28 = o1Var2.f86088b[(i28 * 5) + 3] + i28;
                }
                ArrayList<Object> arrayList3 = c6954a0Q.f85996a;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<>();
                    c6954a0Q.f85996a = arrayList3;
                }
                if (i30 >= 0 && (c6953aT = o1Var2.T(i30)) != null) {
                    int size2 = arrayList3.size();
                    int i31 = 0;
                    List list6 = list;
                    while (true) {
                        if (i31 >= size2) {
                            list3 = list6;
                            i11 = -1;
                            break;
                        }
                        Object obj = arrayList3.get(i31);
                        if (l.c(obj, c6953aT)) {
                            list4 = list6;
                        } else {
                            list4 = list6;
                            if (!(obj instanceof C6954a0) || !((C6954a0) obj).a(c6953aT)) {
                                i31++;
                                list6 = list4;
                            }
                        }
                        i11 = i31;
                        list3 = list4;
                        break;
                    }
                }
                list3 = list;
                i11 = 0;
                arrayList3.add(i11, o1Var2.b(i29));
                list2 = list3;
            } else {
                list2 = list;
            }
            int iG2 = o1Var.G(i10, o1Var.f86088b);
            if (!z12) {
                zK = false;
            } else if (z10) {
                boolean z15 = iG2 >= 0;
                if (z15) {
                    o1Var.R();
                    o1Var.a(iG2 - o1Var.f86105t);
                    o1Var.R();
                }
                o1Var.a(i10 - o1Var.f86105t);
                boolean zJ = o1Var.J();
                if (z15) {
                    o1Var.O();
                    o1Var.j();
                    o1Var.O();
                    o1Var.j();
                }
                zK = zJ;
            } else {
                zK = o1Var.K(i10, iU);
                o1Var.L(iF, i13, i10 - 1);
            }
            if (zK) {
                C7003v.a("Unexpectedly removed anchors");
            }
            int i32 = o1Var2.f86100o;
            int i33 = iArr3[i15 + 1];
            o1Var2.f86100o = i32 + ((1073741824 & i33) == 0 ? i33 & 67108863 : 1);
            if (z11) {
                o1Var2.f86105t = i19;
                o1Var2.f86095i = i16 + i13;
            }
            if (z14) {
                o1Var2.W(i17);
            }
            return list2;
        }
    }

    public o1(l1 l1Var) {
        this.f86087a = l1Var;
        int[] iArr = l1Var.f86067a;
        this.f86088b = iArr;
        Object[] objArr = l1Var.f86069c;
        this.f86089c = objArr;
        this.f86090d = l1Var.f86075j;
        this.f86091e = l1Var.f86076k;
        this.f86092f = l1Var.l;
        int i10 = l1Var.f86068b;
        this.f86093g = i10;
        this.f86094h = (iArr.length / 5) - i10;
        int i11 = l1Var.f86070d;
        this.f86097k = i11;
        this.l = objArr.length - i11;
        this.f86098m = i10;
        this.f86101p = new b();
        this.f86102q = new b();
        this.f86103r = new b();
        this.f86106u = i10;
        this.f86107v = -1;
    }

    public static int i(int i10, int i11, int i12, int i13) {
        return i10 > i11 ? -(((i13 - i12) - i10) + 1) : i10;
    }

    public static void z(o1 o1Var) {
        int i10 = o1Var.f86107v;
        int iR = o1Var.r(i10);
        int[] iArr = o1Var.f86088b;
        int i11 = (iR * 5) + 1;
        int i12 = iArr[i11];
        if ((i12 & 134217728) != 0) {
            return;
        }
        int i13 = (i12 & (-134217729)) | 134217728;
        iArr[i11] = i13;
        if ((67108864 & i13) != 0) {
            return;
        }
        o1Var.W(o1Var.G(i10, iArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(l1 l1Var, int i10) {
        if (this.f86099n <= 0) {
            C7003v.a("Check failed");
        }
        boolean z10 = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i10 == 0 && this.f86105t == 0 && this.f86087a.f86068b == 0) {
            int[] iArr = l1Var.f86067a;
            int i11 = iArr[(i10 * 5) + 3];
            int i12 = l1Var.f86068b;
            if (i11 == i12) {
                int[] iArr2 = this.f86088b;
                Object[] objArr3 = this.f86089c;
                ArrayList<C6953a> arrayList = this.f86090d;
                HashMap<C6953a, C6954a0> map = this.f86091e;
                B<C> b10 = this.f86092f;
                Object[] objArr4 = l1Var.f86069c;
                int i13 = l1Var.f86070d;
                HashMap<C6953a, C6954a0> map2 = l1Var.f86076k;
                B<C> b11 = l1Var.l;
                this.f86088b = iArr;
                this.f86089c = objArr4;
                this.f86090d = l1Var.f86075j;
                this.f86093g = i12;
                this.f86094h = (iArr.length / 5) - i12;
                this.f86097k = i13;
                this.l = objArr4.length - i13;
                this.f86098m = i12;
                this.f86091e = map2;
                this.f86092f = b11;
                l1Var.f86067a = iArr2;
                l1Var.f86068b = objArr2 == true ? 1 : 0;
                l1Var.f86069c = objArr3;
                l1Var.f86070d = objArr == true ? 1 : 0;
                l1Var.f86075j = arrayList;
                l1Var.f86076k = map;
                l1Var.l = b10;
                return;
            }
        }
        o1 o1VarG = l1Var.g();
        try {
            a.a(o1VarG, i10, this, true, true, false);
            boolean z11 = true;
        } finally {
            o1VarG.e(z10);
        }
    }

    public final void B(int i10) {
        C6953a c6953a;
        int i11;
        C6953a c6953a2;
        int i12;
        int i13;
        int i14 = this.f86094h;
        int i15 = this.f86093g;
        if (i15 != i10) {
            if (!this.f86090d.isEmpty()) {
                int iO = o() - this.f86094h;
                if (i15 < i10) {
                    for (int iB = n1.b(this.f86090d, i15, iO); iB < this.f86090d.size() && (i12 = (c6953a2 = this.f86090d.get(iB)).f85995a) < 0 && (i13 = i12 + iO) < i10; iB++) {
                        c6953a2.f85995a = i13;
                    }
                } else {
                    for (int iB2 = n1.b(this.f86090d, i10, iO); iB2 < this.f86090d.size() && (i11 = (c6953a = this.f86090d.get(iB2)).f85995a) >= 0; iB2++) {
                        c6953a.f85995a = -(iO - i11);
                    }
                }
            }
            if (i14 > 0) {
                int[] iArr = this.f86088b;
                int i16 = i10 * 5;
                int i17 = i14 * 5;
                int i18 = i15 * 5;
                if (i10 < i15) {
                    C5335f0.f(i17 + i16, i16, i18, iArr, iArr);
                } else {
                    C5335f0.f(i18, i18 + i17, i16 + i17, iArr, iArr);
                }
            }
            if (i10 < i15) {
                i15 = i10 + i14;
            }
            int iO2 = o();
            if (i15 >= iO2) {
                C7003v.a("Check failed");
            }
            while (i15 < iO2) {
                int i19 = (i15 * 5) + 2;
                int i20 = this.f86088b[i19];
                int iP = i20 > -2 ? i20 : (p() + i20) - (-2);
                if (iP >= i10) {
                    iP = -((p() - iP) - (-2));
                }
                if (iP != i20) {
                    this.f86088b[i19] = iP;
                }
                i15++;
                if (i15 == i10) {
                    i15 += i14;
                }
            }
        }
        this.f86093g = i10;
    }

    public final void C(int i10, int i11) {
        int i12 = this.l;
        int i13 = this.f86097k;
        int i14 = this.f86098m;
        if (i13 != i10) {
            Object[] objArr = this.f86089c;
            if (i10 < i13) {
                System.arraycopy(objArr, i10, objArr, i10 + i12, i13 - i10);
            } else {
                int i15 = i13 + i12;
                System.arraycopy(objArr, i15, objArr, i13, (i10 + i12) - i15);
            }
        }
        int iMin = Math.min(i11 + 1, p());
        if (i14 != iMin) {
            int length = this.f86089c.length - i12;
            if (iMin < i14) {
                int iR = r(iMin);
                int iR2 = r(i14);
                int i16 = this.f86093g;
                while (iR < iR2) {
                    int i17 = (iR * 5) + 4;
                    int i18 = this.f86088b[i17];
                    if (!(i18 >= 0)) {
                        C7003v.a("Unexpected anchor value, expected a positive anchor");
                    }
                    this.f86088b[i17] = -((length - i18) + 1);
                    iR++;
                    if (iR == i16) {
                        iR += this.f86094h;
                    }
                }
            } else {
                int iR3 = r(i14);
                int iR4 = r(iMin);
                while (iR3 < iR4) {
                    int i19 = (iR3 * 5) + 4;
                    int i20 = this.f86088b[i19];
                    if (!(i20 < 0)) {
                        C7003v.a("Unexpected anchor value, expected a negative anchor");
                    }
                    this.f86088b[i19] = i20 + length + 1;
                    iR3++;
                    if (iR3 == this.f86093g) {
                        iR3 += this.f86094h;
                    }
                }
            }
            this.f86098m = iMin;
        }
        this.f86097k = i10;
    }

    public final List D(C6953a c6953a, o1 o1Var) {
        if (!(o1Var.f86099n > 0)) {
            C7003v.a("Check failed");
        }
        if (this.f86099n != 0) {
            C7003v.a("Check failed");
        }
        if (!c6953a.a()) {
            C7003v.a("Check failed");
        }
        int iC = c(c6953a) + 1;
        int i10 = this.f86105t;
        if (i10 > iC || iC >= this.f86106u) {
            C7003v.a("Check failed");
        }
        int iG = G(iC, this.f86088b);
        int iU = u(iC);
        int iF = y(iC) ? 1 : F(iC);
        List listA = a.a(this, iC, o1Var, false, false, true);
        W(iG);
        boolean z10 = iF > 0;
        while (iG >= i10) {
            int iR = r(iG);
            int[] iArr = this.f86088b;
            int i11 = iR * 5;
            int i12 = i11 + 3;
            iArr[i12] = iArr[i12] - iU;
            if (z10) {
                int i13 = iArr[i11 + 1];
                if ((1073741824 & i13) != 0) {
                    z10 = false;
                } else {
                    n1.d(iR, (i13 & 67108863) - iF, iArr);
                }
            }
            iG = G(iG, this.f86088b);
        }
        if (z10) {
            if (this.f86100o < iF) {
                C7003v.a("Check failed");
            }
            this.f86100o -= iF;
        }
        return listA;
    }

    public final Object E(int i10) {
        int iR = r(i10);
        int[] iArr = this.f86088b;
        if ((iArr[(iR * 5) + 1] & com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED) != 0) {
            return this.f86089c[h(g(iR, iArr))];
        }
        return null;
    }

    public final int F(int i10) {
        return this.f86088b[(r(i10) * 5) + 1] & 67108863;
    }

    public final int G(int i10, int[] iArr) {
        int i11 = iArr[(r(i10) * 5) + 2];
        return i11 > -2 ? i11 : (p() + i11) - (-2);
    }

    public final Object H(Object obj) {
        if (this.f86099n > 0) {
            x(1, this.f86107v);
        }
        Object[] objArr = this.f86089c;
        int i10 = this.f86095i;
        this.f86095i = i10 + 1;
        Object obj2 = objArr[h(i10)];
        if (this.f86095i > this.f86096j) {
            C7003v.a("Writing to an invalid slot");
        }
        this.f86089c[h(this.f86095i - 1)] = obj;
        return obj2;
    }

    public final void I() {
        int i10;
        A a10 = this.f86108x;
        if (a10 != null) {
            while (a10.f3637b != 0) {
                int iB = L0.b(a10);
                int iR = r(iB);
                int iU = iB + 1;
                int iU2 = u(iB) + iB;
                while (true) {
                    if (iU >= iU2) {
                        i10 = 0;
                        break;
                    } else {
                        if ((this.f86088b[(r(iU) * 5) + 1] & 201326592) != 0) {
                            i10 = 1;
                            break;
                        }
                        iU += u(iU);
                    }
                }
                int[] iArr = this.f86088b;
                int i11 = (iR * 5) + 1;
                int i12 = iArr[i11];
                if (((67108864 & i12) == 0 ? 0 : 1) != i10) {
                    iArr[i11] = (i10 << 26) | ((-67108865) & i12);
                    int iG = G(iB, iArr);
                    if (iG >= 0) {
                        L0.a(a10, iG);
                    }
                }
            }
        }
    }

    public final boolean J() {
        C6953a c6953aT;
        if (!(this.f86099n == 0)) {
            C7003v.a("Cannot remove group while inserting");
        }
        int i10 = this.f86105t;
        int i11 = this.f86095i;
        int iG = g(r(i10), this.f86088b);
        int iN = N();
        C6954a0 c6954a0Q = Q(this.f86107v);
        if (c6954a0Q != null && (c6953aT = T(i10)) != null) {
            c6954a0Q.c(c6953aT);
        }
        A a10 = this.f86108x;
        if (a10 != null) {
            while (true) {
                int i12 = a10.f3637b;
                if (i12 == 0) {
                    break;
                }
                if (i12 == 0) {
                    E.a.n("IntList is empty.");
                    throw null;
                }
                if (a10.f3636a[0] < i10) {
                    break;
                }
                L0.b(a10);
            }
        }
        boolean zK = K(i10, this.f86105t - i10);
        L(iG, this.f86095i - iG, i10 - 1);
        this.f86105t = i10;
        this.f86095i = i11;
        this.f86100o -= iN;
        return zK;
    }

    public final boolean K(int i10, int i11) {
        boolean z10 = false;
        if (i11 > 0) {
            ArrayList<C6953a> arrayList = this.f86090d;
            B(i10);
            if (!arrayList.isEmpty()) {
                HashMap<C6953a, C6954a0> map = this.f86091e;
                int i12 = i10 + i11;
                int iB = n1.b(this.f86090d, i12, o() - this.f86094h);
                if (iB >= this.f86090d.size()) {
                    iB--;
                }
                int i13 = iB + 1;
                int i14 = 0;
                while (iB >= 0) {
                    C6953a c6953a = this.f86090d.get(iB);
                    int iC = c(c6953a);
                    if (iC < i10) {
                        break;
                    }
                    if (iC < i12) {
                        c6953a.f85995a = Integer.MIN_VALUE;
                        if (map != null) {
                            map.remove(c6953a);
                        }
                        if (i14 == 0) {
                            i14 = iB + 1;
                        }
                        i13 = iB;
                    }
                    iB--;
                }
                z10 = i13 < i14;
                if (z10) {
                    this.f86090d.subList(i13, i14).clear();
                }
            }
            this.f86093g = i10;
            this.f86094h += i11;
            int i15 = this.f86098m;
            if (i15 > i10) {
                this.f86098m = Math.max(i10, i15 - i11);
            }
            int i16 = this.f86106u;
            if (i16 >= this.f86093g) {
                this.f86106u = i16 - i11;
            }
            int i17 = this.f86107v;
            if (i17 >= 0 && (this.f86088b[(r(i17) * 5) + 1] & 67108864) != 0) {
                W(i17);
            }
        }
        return z10;
    }

    public final void L(int i10, int i11, int i12) {
        if (i11 > 0) {
            int i13 = this.l;
            int i14 = i10 + i11;
            C(i14, i12);
            this.f86097k = i10;
            this.l = i13 + i11;
            Arrays.fill(this.f86089c, i10, i14, (Object) null);
            int i15 = this.f86096j;
            if (i15 >= i10) {
                this.f86096j = i15 - i11;
            }
        }
    }

    public final Object M(int i10, int i11, Object obj) {
        int iP = P(r(i10), this.f86088b);
        int iG = g(r(i10 + 1), this.f86088b);
        int i12 = iP + i11;
        if (i12 < iP || i12 >= iG) {
            C7003v.a("Write to an invalid slot index " + i11 + " for group " + i10);
        }
        int iH = h(i12);
        Object[] objArr = this.f86089c;
        Object obj2 = objArr[iH];
        objArr[iH] = obj;
        return obj2;
    }

    public final int N() {
        int iR = r(this.f86105t);
        int iA = n1.a(iR, this.f86088b) + this.f86105t;
        this.f86105t = iA;
        this.f86095i = g(r(iA), this.f86088b);
        int i10 = this.f86088b[(iR * 5) + 1];
        if ((1073741824 & i10) != 0) {
            return 1;
        }
        return i10 & 67108863;
    }

    public final void O() {
        int i10 = this.f86106u;
        this.f86105t = i10;
        this.f86095i = g(r(i10), this.f86088b);
    }

    public final int P(int i10, int[] iArr) {
        if (i10 >= o()) {
            return this.f86089c.length - this.l;
        }
        int iC = n1.c(i10, iArr);
        return iC < 0 ? (this.f86089c.length - this.l) + iC + 1 : iC;
    }

    public final C6954a0 Q(int i10) {
        C6953a c6953aT;
        HashMap<C6953a, C6954a0> map = this.f86091e;
        if (map == null || (c6953aT = T(i10)) == null) {
            return null;
        }
        return map.get(c6953aT);
    }

    public final void R() {
        if (this.f86099n != 0) {
            C7003v.a("Key must be supplied when inserting");
        }
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        S(0, c0912a, c0912a, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S(int i10, Object obj, Object obj2, boolean z10) {
        int i11;
        C6954a0 c6954a0Q;
        int i12 = this.f86107v;
        Object[] objArr = this.f86099n > 0;
        this.f86103r.c(this.f86100o);
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objArr == true) {
            int i13 = this.f86105t;
            int iG = g(r(i13), this.f86088b);
            w(1);
            this.f86095i = iG;
            this.f86096j = iG;
            int iR = r(i13);
            int i14 = obj != c0912a ? 1 : 0;
            int i15 = (z10 || obj2 == c0912a) ? 0 : 1;
            int i16 = i(iG, this.f86097k, this.l, this.f86089c.length);
            if (i16 >= 0 && this.f86098m < i13) {
                i16 = -(((this.f86089c.length - this.l) - i16) + 1);
            }
            int[] iArr = this.f86088b;
            int i17 = this.f86107v;
            int i18 = iR * 5;
            iArr[i18] = i10;
            iArr[i18 + 1] = ((z10 ? 1 : 0) << 30) | (i14 << 29) | (i15 << 28);
            iArr[i18 + 2] = i17;
            iArr[i18 + 3] = 0;
            iArr[i18 + 4] = i16;
            int i19 = (z10 ? 1 : 0) + i14 + i15;
            if (i19 > 0) {
                x(i19, i13);
                Object[] objArr2 = this.f86089c;
                int i20 = this.f86095i;
                if (z10) {
                    objArr2[i20] = obj2;
                    i20++;
                }
                if (i14 != 0) {
                    objArr2[i20] = obj;
                    i20++;
                }
                if (i15 != 0) {
                    objArr2[i20] = obj2;
                    i20++;
                }
                this.f86095i = i20;
            }
            this.f86100o = 0;
            i11 = i13 + 1;
            this.f86107v = i13;
            this.f86105t = i11;
            if (i12 >= 0 && (c6954a0Q = Q(i12)) != null) {
                C6954a0 c6954a0B = c6954a0Q.b();
                C6953a c6953aB = b(i13);
                ArrayList<Object> arrayList = c6954a0B.f85996a;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                c6954a0B.f85996a = arrayList;
                arrayList.add(c6953aB);
            }
        } else {
            this.f86101p.c(i12);
            this.f86102q.c((o() - this.f86094h) - this.f86106u);
            int i21 = this.f86105t;
            int iR2 = r(i21);
            if (!l.c(obj2, c0912a)) {
                if (z10) {
                    X(this.f86105t, obj2);
                } else {
                    V(obj2);
                }
            }
            this.f86095i = P(iR2, this.f86088b);
            this.f86096j = g(r(this.f86105t + 1), this.f86088b);
            int[] iArr2 = this.f86088b;
            int i22 = iR2 * 5;
            this.f86100o = iArr2[i22 + 1] & 67108863;
            this.f86107v = i21;
            this.f86105t = i21 + 1;
            i11 = i21 + iArr2[i22 + 3];
        }
        this.f86106u = i11;
    }

    public final C6953a T(int i10) {
        ArrayList<C6953a> arrayList;
        int iE;
        if (i10 < 0 || i10 >= p() || (iE = n1.e((arrayList = this.f86090d), i10, p())) < 0) {
            return null;
        }
        return arrayList.get(iE);
    }

    public final void U(Object obj) {
        if (this.f86099n <= 0 || this.f86095i == this.f86097k) {
            H(obj);
            return;
        }
        B<H<Object>> b10 = this.f86104s;
        if (b10 == null) {
            b10 = new B<>();
        }
        this.f86104s = b10;
        int i10 = this.f86107v;
        H<Object> hB = b10.b(i10);
        if (hB == null) {
            hB = new H<>((Object) null);
            b10.i(i10, hB);
        }
        hB.g(obj);
    }

    public final void V(Object obj) {
        int iR = r(this.f86105t);
        int i10 = (iR * 5) + 1;
        if ((this.f86088b[i10] & 268435456) == 0) {
            C7003v.a("Updating the data of a group that was not created with a data slot");
        }
        Object[] objArr = this.f86089c;
        int[] iArr = this.f86088b;
        objArr[h(Integer.bitCount(iArr[i10] >> 29) + g(iR, iArr))] = obj;
    }

    public final void W(int i10) {
        if (i10 >= 0) {
            A a10 = this.f86108x;
            if (a10 == null) {
                a10 = new A();
                this.f86108x = a10;
            }
            L0.a(a10, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final void X(int i10, Object obj) {
        boolean z10;
        int iR = r(i10);
        int[] iArr = this.f86088b;
        if (iR < iArr.length) {
            z10 = (iArr[(iR * 5) + 1] & com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED) != 0;
        }
        if (!z10) {
            C7003v.a("Updating the node of a group at " + i10 + " that was not created with as a node group");
        }
        this.f86089c[h(g(iR, this.f86088b))] = obj;
    }

    public final void a(int i10) {
        boolean z10 = false;
        if (!(i10 >= 0)) {
            C7003v.a("Cannot seek backwards");
        }
        if (!(this.f86099n <= 0)) {
            K0.b("Cannot call seek() while inserting");
        }
        if (i10 == 0) {
            return;
        }
        int i11 = this.f86105t + i10;
        if (i11 >= this.f86107v && i11 <= this.f86106u) {
            z10 = true;
        }
        if (!z10) {
            C7003v.a("Cannot seek outside the current group (" + this.f86107v + '-' + this.f86106u + ')');
        }
        this.f86105t = i11;
        int iG = g(r(i11), this.f86088b);
        this.f86095i = iG;
        this.f86096j = iG;
    }

    public final C6953a b(int i10) {
        ArrayList<C6953a> arrayList = this.f86090d;
        int iE = n1.e(arrayList, i10, p());
        if (iE >= 0) {
            return arrayList.get(iE);
        }
        if (i10 > this.f86093g) {
            i10 = -(p() - i10);
        }
        C6953a c6953a = new C6953a(i10);
        arrayList.add(-(iE + 1), c6953a);
        return c6953a;
    }

    public final int c(C6953a c6953a) {
        int i10 = c6953a.f85995a;
        return i10 < 0 ? p() + i10 : i10;
    }

    public final void d() {
        int i10 = this.f86099n;
        this.f86099n = i10 + 1;
        if (i10 == 0) {
            this.f86102q.c((o() - this.f86094h) - this.f86106u);
        }
    }

    public final void e(boolean z10) {
        this.w = true;
        if (z10 && this.f86101p.f489a == 0) {
            B(p());
            C(this.f86089c.length - this.l, this.f86093g);
            int i10 = this.f86097k;
            Arrays.fill(this.f86089c, i10, this.l + i10, (Object) null);
            I();
        }
        int[] iArr = this.f86088b;
        int i11 = this.f86093g;
        Object[] objArr = this.f86089c;
        int i12 = this.f86097k;
        ArrayList<C6953a> arrayList = this.f86090d;
        HashMap<C6953a, C6954a0> map = this.f86091e;
        B<C> b10 = this.f86092f;
        l1 l1Var = this.f86087a;
        l1Var.getClass();
        if (!l1Var.f86073g) {
            K0.a("Unexpected writer close()");
        }
        l1Var.f86073g = false;
        l1Var.f86067a = iArr;
        l1Var.f86068b = i11;
        l1Var.f86069c = objArr;
        l1Var.f86070d = i12;
        l1Var.f86075j = arrayList;
        l1Var.f86076k = map;
        l1Var.l = b10;
    }

    public final int f(int i10) {
        return g(r(i10), this.f86088b);
    }

    public final int g(int i10, int[] iArr) {
        if (i10 >= o()) {
            return this.f86089c.length - this.l;
        }
        int i11 = iArr[(i10 * 5) + 4];
        return i11 < 0 ? (this.f86089c.length - this.l) + i11 + 1 : i11;
    }

    public final int h(int i10) {
        return (this.l * (i10 < this.f86097k ? 0 : 1)) + i10;
    }

    public final void j() {
        H<Object> hB;
        boolean z10 = this.f86099n > 0;
        int i10 = this.f86105t;
        int i11 = this.f86106u;
        int i12 = this.f86107v;
        int iR = r(i12);
        int i13 = this.f86100o;
        int i14 = i10 - i12;
        int i15 = iR * 5;
        int i16 = i15 + 1;
        boolean z11 = (this.f86088b[i16] & com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED) != 0;
        b bVar = this.f86103r;
        if (z10) {
            B<H<Object>> b10 = this.f86104s;
            if (b10 != null && (hB = b10.b(i12)) != null) {
                Object[] objArr = hB.f3526a;
                int i17 = hB.f3527b;
                for (int i18 = 0; i18 < i17; i18++) {
                    H(objArr[i18]);
                }
                b10.g(i12);
            }
            int[] iArr = this.f86088b;
            iArr[i15 + 3] = i14;
            n1.d(iR, i13, iArr);
            int iB = bVar.b();
            if (z11) {
                i13 = 1;
            }
            this.f86100o = iB + i13;
            int iG = G(i12, this.f86088b);
            this.f86107v = iG;
            int iP = iG < 0 ? p() : r(iG + 1);
            int iG2 = iP >= 0 ? g(iP, this.f86088b) : 0;
            this.f86095i = iG2;
            this.f86096j = iG2;
            return;
        }
        if (i10 != i11) {
            C7003v.a("Expected to be at the end of a group");
        }
        int[] iArr2 = this.f86088b;
        int i19 = i15 + 3;
        int i20 = iArr2[i19];
        int i21 = iArr2[i16] & 67108863;
        iArr2[i19] = i14;
        n1.d(iR, i13, iArr2);
        int iB2 = this.f86101p.b();
        this.f86106u = (o() - this.f86094h) - this.f86102q.b();
        this.f86107v = iB2;
        int iG3 = G(i12, this.f86088b);
        int iB3 = bVar.b();
        this.f86100o = iB3;
        if (iG3 == iB2) {
            this.f86100o = iB3 + (z11 ? 0 : i13 - i21);
            return;
        }
        int i22 = i14 - i20;
        int i23 = z11 ? 0 : i13 - i21;
        if (i22 != 0 || i23 != 0) {
            while (iG3 != 0 && iG3 != iB2 && (i23 != 0 || i22 != 0)) {
                int iR2 = r(iG3);
                if (i22 != 0) {
                    int[] iArr3 = this.f86088b;
                    int i24 = (iR2 * 5) + 3;
                    iArr3[i24] = iArr3[i24] + i22;
                }
                if (i23 != 0) {
                    int[] iArr4 = this.f86088b;
                    n1.d(iR2, (iArr4[(iR2 * 5) + 1] & 67108863) + i23, iArr4);
                }
                int[] iArr5 = this.f86088b;
                if ((iArr5[(iR2 * 5) + 1] & com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED) != 0) {
                    i23 = 0;
                }
                iG3 = G(iG3, iArr5);
            }
        }
        this.f86100o += i23;
    }

    public final void k() {
        if (this.f86099n <= 0) {
            K0.b("Unbalanced begin/end insert");
        }
        int i10 = this.f86099n - 1;
        this.f86099n = i10;
        if (i10 == 0) {
            if (this.f86103r.f489a != this.f86101p.f489a) {
                C7003v.a("startGroup/endGroup mismatch while inserting");
            }
            this.f86106u = (o() - this.f86094h) - this.f86102q.b();
        }
    }

    public final void l(int i10) {
        boolean z10 = false;
        if (!(this.f86099n <= 0)) {
            C7003v.a("Cannot call ensureStarted() while inserting");
        }
        int i11 = this.f86107v;
        if (i11 != i10) {
            if (i10 >= i11 && i10 < this.f86106u) {
                z10 = true;
            }
            if (!z10) {
                C7003v.a("Started group at " + i10 + " must be a subgroup of the group at " + i11);
            }
            int i12 = this.f86105t;
            int i13 = this.f86095i;
            int i14 = this.f86096j;
            this.f86105t = i10;
            R();
            this.f86105t = i12;
            this.f86095i = i13;
            this.f86096j = i14;
        }
    }

    public final void m(int i10, int i11, int i12) {
        if (i10 >= this.f86093g) {
            i10 = -((p() - i10) + 2);
        }
        while (i12 < i11) {
            this.f86088b[(r(i12) * 5) + 2] = i10;
            int i13 = this.f86088b[(r(i12) * 5) + 3] + i12;
            m(i12, i13, i12 + 1);
            i12 = i13;
        }
    }

    public final void n(int i10, p<? super Integer, Object, Unit> pVar) {
        int i11;
        int i12;
        int i13;
        int i14;
        int iG = G(i10, this.f86088b);
        int iP = p();
        int iU = u(i10) + i10;
        int i15 = i10;
        C c10 = null;
        A a10 = null;
        while (i15 < iU) {
            int iF = f(i15);
            int i16 = i15 + 1;
            int iF2 = f(i16);
            while (iF < iF2) {
                Object obj = this.f86089c[h(iF)];
                if (!(obj instanceof C6964d1) || (i14 = ((C6964d1) obj).f86008b) < 0) {
                    i13 = iG;
                    pVar.invoke(Integer.valueOf(iF), obj);
                } else {
                    int iU2 = u(i15) + i15;
                    int i17 = i16;
                    int i18 = 0;
                    while (i17 < iU2 && i18 < i14) {
                        int iR = r(i17);
                        int i19 = iG;
                        int[] iArr = this.f86088b;
                        int i20 = iR * 5;
                        i17 = iArr[i20 + 3] + i17;
                        if (i17 < iU2 && (iArr[i20 + 1] & 536870912) == 0) {
                            i18++;
                        }
                        iG = i19;
                    }
                    i13 = iG;
                    if (c10 == null) {
                        int[] iArr2 = C1106n.f3649a;
                        c10 = new C((Object) null);
                    }
                    if (a10 == null) {
                        a10 = new A();
                    }
                    c10.b(i17);
                    a10.e(i17);
                    a10.e(iF);
                }
                iF++;
                iG = i13;
            }
            int i21 = iG;
            iG = i16 < iP ? G(i16, this.f86088b) : -1;
            if (iG != i15) {
                int iG2 = i21;
                while (true) {
                    if (a10 == null || c10 == null || !c10.e(i15)) {
                        i11 = iP;
                    } else {
                        int i22 = a10.f3637b;
                        int i23 = i22 / 2;
                        int i24 = 0;
                        int i25 = 0;
                        while (i24 < i23) {
                            int i26 = i24 * 2;
                            int i27 = iP;
                            int iB = a10.b(i26);
                            if (iB == i15) {
                                int iB2 = a10.b(i26 + 1);
                                pVar.invoke(Integer.valueOf(iB2), this.f86089c[h(iB2)]);
                            } else if (i26 != i25) {
                                int i28 = i25 + 1;
                                a10.i(i25, iB);
                                i25 += 2;
                                a10.i(i28, a10.b(i26 + 1));
                            } else {
                                i25 += 2;
                            }
                            i24++;
                            pVar = pVar;
                            iP = i27;
                        }
                        i11 = iP;
                        if (i25 != i22) {
                            if (i25 < 0 || i25 > (i12 = a10.f3637b) || i22 < 0 || i22 > i12) {
                                E.a.m("Index must be between 0 and size");
                                throw null;
                            }
                            if (i22 < i25) {
                                E.a.l("The end index must be < start index");
                                throw null;
                            }
                            if (i22 != i25) {
                                if (i22 < i12) {
                                    int[] iArr3 = a10.f3636a;
                                    C5335f0.f(i25, i22, i12, iArr3, iArr3);
                                }
                                a10.f3637b -= i22 - i25;
                            }
                        }
                    }
                    if (i15 == i10 || iG2 == iG) {
                        break;
                    }
                    i15 = iG2;
                    iP = i11;
                    iG2 = G(iG2, this.f86088b);
                    pVar = pVar;
                }
            } else {
                i11 = iP;
            }
            i15 = i16;
            iP = i11;
        }
    }

    public final int o() {
        return this.f86088b.length / 5;
    }

    public final int p() {
        return o() - this.f86094h;
    }

    public final Object q(int i10) {
        int iR = r(i10);
        int[] iArr = this.f86088b;
        int i11 = (iR * 5) + 1;
        if ((iArr[i11] & 268435456) == 0) {
            return InterfaceC6988n.a.f86081a;
        }
        return this.f86089c[Integer.bitCount(iArr[i11] >> 29) + g(iR, iArr)];
    }

    public final int r(int i10) {
        return (this.f86094h * (i10 < this.f86093g ? 0 : 1)) + i10;
    }

    public final int s(int i10) {
        return this.f86088b[r(i10) * 5];
    }

    public final Object t(int i10) {
        int iR = r(i10);
        int[] iArr = this.f86088b;
        int i11 = iR * 5;
        int i12 = iArr[i11 + 1];
        if ((536870912 & i12) == 0) {
            return null;
        }
        return this.f86089c[Integer.bitCount(i12 >> 30) + iArr[i11 + 4]];
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f86105t + " end=" + this.f86106u + " size = " + p() + " gap=" + this.f86093g + '-' + (this.f86093g + this.f86094h) + ')';
    }

    public final int u(int i10) {
        return n1.a(r(i10), this.f86088b);
    }

    public final boolean v(int i10, int i11) {
        int iO;
        int iU;
        if (i11 == this.f86107v) {
            iO = this.f86106u;
        } else {
            b bVar = this.f86101p;
            if (i11 > bVar.a(0)) {
                iU = u(i11);
            } else {
                int[] iArr = (int[]) bVar.f490b;
                int iMin = Math.min(iArr.length, bVar.f489a);
                int i12 = 0;
                while (true) {
                    if (i12 >= iMin) {
                        i12 = -1;
                        break;
                    }
                    if (iArr[i12] == i11) {
                        break;
                    }
                    i12++;
                }
                if (i12 < 0) {
                    iU = u(i11);
                } else {
                    iO = (o() - this.f86094h) - ((int[]) this.f86102q.f490b)[i12];
                }
            }
            iO = iU + i11;
        }
        return i10 > i11 && i10 < iO;
    }

    public final void w(int i10) {
        if (i10 > 0) {
            int i11 = this.f86105t;
            B(i11);
            int i12 = this.f86093g;
            int i13 = this.f86094h;
            int[] iArr = this.f86088b;
            int length = iArr.length / 5;
            int i14 = length - i13;
            if (i13 < i10) {
                int iMax = Math.max(Math.max(length * 2, i14 + i10), 32);
                int[] iArr2 = new int[iMax * 5];
                int i15 = iMax - i14;
                C5335f0.f(0, 0, i12 * 5, iArr, iArr2);
                C5335f0.f((i12 + i15) * 5, (i13 + i12) * 5, length * 5, iArr, iArr2);
                this.f86088b = iArr2;
                i13 = i15;
            }
            int i16 = this.f86106u;
            if (i16 >= i12) {
                this.f86106u = i16 + i10;
            }
            int i17 = i12 + i10;
            this.f86093g = i17;
            this.f86094h = i13 - i10;
            int i18 = i(i14 > 0 ? f(i11 + i10) : 0, this.f86098m >= i12 ? this.f86097k : 0, this.l, this.f86089c.length);
            for (int i19 = i12; i19 < i17; i19++) {
                this.f86088b[(i19 * 5) + 4] = i18;
            }
            int i20 = this.f86098m;
            if (i20 >= i12) {
                this.f86098m = i20 + i10;
            }
        }
    }

    public final void x(int i10, int i11) {
        if (i10 > 0) {
            C(this.f86095i, i11);
            int i12 = this.f86097k;
            int i13 = this.l;
            if (i13 < i10) {
                Object[] objArr = this.f86089c;
                int length = objArr.length;
                int i14 = length - i13;
                int iMax = Math.max(Math.max(length * 2, i14 + i10), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i15 = 0; i15 < iMax; i15++) {
                    objArr2[i15] = null;
                }
                int i16 = iMax - i14;
                int i17 = i13 + i12;
                System.arraycopy(objArr, 0, objArr2, 0, i12);
                System.arraycopy(objArr, i17, objArr2, i12 + i16, length - i17);
                this.f86089c = objArr2;
                i13 = i16;
            }
            int i18 = this.f86096j;
            if (i18 >= i12) {
                this.f86096j = i18 + i10;
            }
            this.f86097k = i12 + i10;
            this.l = i13 - i10;
        }
    }

    public final boolean y(int i10) {
        return (this.f86088b[(r(i10) * 5) + 1] & com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED) != 0;
    }
}
