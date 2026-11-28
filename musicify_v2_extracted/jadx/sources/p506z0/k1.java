package p506z0;

import Ag.b;
import J3.C1366x;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f86049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f86050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f86052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f86053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f86054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f86055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f86056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f86057i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f86058j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f86059k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f86060m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f86061n;

    public k1(l1 l1Var) {
        this.f86049a = l1Var;
        this.f86050b = l1Var.f86067a;
        int i10 = l1Var.f86068b;
        this.f86051c = i10;
        this.f86052d = l1Var.f86069c;
        this.f86053e = l1Var.f86070d;
        this.f86056h = i10;
        this.f86057i = -1;
        this.f86058j = new b();
    }

    public final C6953a a(int i10) {
        ArrayList<C6953a> arrayList = this.f86049a.f86075j;
        int iE = n1.e(arrayList, i10, this.f86051c);
        if (iE >= 0) {
            return arrayList.get(iE);
        }
        C6953a c6953a = new C6953a(i10);
        arrayList.add(-(iE + 1), c6953a);
        return c6953a;
    }

    public final Object b(int i10, int[] iArr) {
        int i11 = i10 * 5;
        int i12 = iArr[i11 + 1];
        if ((268435456 & i12) != 0) {
            return this.f86052d[i11 >= iArr.length ? iArr.length : iArr[i11 + 4] + Integer.bitCount(i12 >> 29)];
        }
        return InterfaceC6988n.a.f86081a;
    }

    public final void c() {
        this.f86054f = true;
        l1 l1Var = this.f86049a;
        l1Var.getClass();
        if (this.f86049a != l1Var || l1Var.f86071e <= 0) {
            C7003v.a("Unexpected reader close()");
        }
        l1Var.f86071e--;
        this.f86052d = new Object[0];
    }

    public final boolean d(int i10) {
        return (this.f86050b[(i10 * 5) + 1] & 67108864) != 0;
    }

    public final void e() {
        if (this.f86059k == 0) {
            if (!(this.f86055g == this.f86056h)) {
                C7003v.a("endGroup() not called at the end of a group");
            }
            int i10 = (this.f86057i * 5) + 2;
            int[] iArr = this.f86050b;
            int i11 = iArr[i10];
            this.f86057i = i11;
            int i12 = this.f86051c;
            this.f86056h = i11 < 0 ? i12 : n1.a(i11, iArr) + i11;
            int iB = this.f86058j.b();
            if (iB < 0) {
                this.l = 0;
                this.f86060m = 0;
            } else {
                this.l = iB;
                this.f86060m = i11 >= i12 - 1 ? this.f86053e : iArr[((i11 + 1) * 5) + 4];
            }
        }
    }

    public final Object f() {
        int i10 = this.f86055g;
        if (i10 < this.f86056h) {
            return b(i10, this.f86050b);
        }
        return 0;
    }

    public final int g() {
        int i10 = this.f86055g;
        if (i10 >= this.f86056h) {
            return 0;
        }
        return this.f86050b[i10 * 5];
    }

    public final Object h(int i10, int i11) {
        int[] iArr = this.f86050b;
        int iC = n1.c(i10, iArr);
        int i12 = i10 + 1;
        int i13 = iC + i11;
        return i13 < (i12 < this.f86051c ? iArr[(i12 * 5) + 4] : this.f86053e) ? this.f86052d[i13] : InterfaceC6988n.a.f86081a;
    }

    public final int i(int i10) {
        return this.f86050b[i10 * 5];
    }

    public final boolean j(int i10) {
        return (this.f86050b[(i10 * 5) + 1] & 134217728) != 0;
    }

    public final boolean k(int i10) {
        return (this.f86050b[(i10 * 5) + 1] & 536870912) != 0;
    }

    public final boolean l(int i10) {
        return (this.f86050b[(i10 * 5) + 1] & C.BUFFER_FLAG_ENCRYPTED) != 0;
    }

    public final Object m() {
        int i10;
        if (this.f86059k > 0 || (i10 = this.l) >= this.f86060m) {
            this.f86061n = false;
            return InterfaceC6988n.a.f86081a;
        }
        this.f86061n = true;
        Object[] objArr = this.f86052d;
        this.l = i10 + 1;
        return objArr[i10];
    }

    public final Object n(int i10) {
        int i11 = i10 * 5;
        int[] iArr = this.f86050b;
        int i12 = iArr[i11 + 1] & C.BUFFER_FLAG_ENCRYPTED;
        if (i12 != 0) {
            return i12 != 0 ? this.f86052d[iArr[i11 + 4]] : InterfaceC6988n.a.f86081a;
        }
        return null;
    }

    public final int o(int i10) {
        return this.f86050b[(i10 * 5) + 1] & 67108863;
    }

    public final Object p(int i10, int[] iArr) {
        int i11 = i10 * 5;
        int i12 = iArr[i11 + 1];
        if ((536870912 & i12) == 0) {
            return null;
        }
        return this.f86052d[Integer.bitCount(i12 >> 30) + iArr[i11 + 4]];
    }

    public final int q(int i10) {
        return this.f86050b[(i10 * 5) + 2];
    }

    public final void r(int i10) {
        if (!(this.f86059k == 0)) {
            C7003v.a("Cannot reposition while in an empty region");
        }
        this.f86055g = i10;
        int[] iArr = this.f86050b;
        int i11 = this.f86051c;
        int i12 = i10 < i11 ? iArr[(i10 * 5) + 2] : -1;
        if (i12 != this.f86057i) {
            this.f86057i = i12;
            if (i12 < 0) {
                this.f86056h = i11;
            } else {
                this.f86056h = n1.a(i12, iArr) + i12;
            }
            this.l = 0;
            this.f86060m = 0;
        }
    }

    public final int s() {
        if (!(this.f86059k == 0)) {
            C7003v.a("Cannot skip while in an empty region");
        }
        int i10 = this.f86055g;
        int[] iArr = this.f86050b;
        int i11 = (iArr[(i10 * 5) + 1] & C.BUFFER_FLAG_ENCRYPTED) == 0 ? iArr[(i10 * 5) + 1] & 67108863 : 1;
        this.f86055g = n1.a(i10, iArr) + i10;
        return i11;
    }

    public final void t() {
        if (!(this.f86059k == 0)) {
            C7003v.a("Cannot skip the enclosing group while in an empty region");
        }
        this.f86055g = this.f86056h;
        this.l = 0;
        this.f86060m = 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SlotReader(current=");
        sb2.append(this.f86055g);
        sb2.append(", key=");
        sb2.append(g());
        sb2.append(", parent=");
        sb2.append(this.f86057i);
        sb2.append(", end=");
        return C1366x.d(sb2, this.f86056h, ')');
    }

    public final void u() {
        if (this.f86059k <= 0) {
            int i10 = this.f86057i;
            int i11 = this.f86055g;
            int[] iArr = this.f86050b;
            if (!(iArr[(i11 * 5) + 2] == i10)) {
                K0.a("Invalid slot table detected");
            }
            int i12 = this.l;
            int i13 = this.f86060m;
            b bVar = this.f86058j;
            if (i12 == 0 && i13 == 0) {
                bVar.c(-1);
            } else {
                bVar.c(i12);
            }
            this.f86057i = i11;
            this.f86056h = n1.a(i11, iArr) + i11;
            int i14 = i11 + 1;
            this.f86055g = i14;
            this.l = n1.c(i11, iArr);
            this.f86060m = i11 >= this.f86051c - 1 ? this.f86053e : iArr[(i14 * 5) + 4];
        }
    }
}
