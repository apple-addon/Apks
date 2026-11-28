package p290o0;

import Bd.c;
import D1.f;
import D1.g;
import F7.m;
import F9.j;
import O0.i;
import R.d;
import S.C2064g0;
import S.C2090s0;
import U5.G;
import V0.AbstractC2555v;
import V0.C;
import V0.C2558y;
import V0.InterfaceC2557x;
import V0.e0;
import android.os.Trace;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.h;
import p024b0.C3021l1;
import p252m1.C5435b;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5472u;
import p252m1.Z;
import p252m1.y0;
import p291o1.B;
import p291o1.C5571k;
import p291o1.G0;
import p291o1.r;
import p447w1.C6546a;
import p447w1.C6561p;
import p447w1.D;
import p447w1.H;
import p447w1.K;
import p447w1.L;
import p507z1.C7014b;
import p507z1.C7015c;
import p507z1.InterfaceC7034w;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q extends i.c implements B, r, G0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f66428L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public X f66429M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public f.a f66430Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f66431T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f66432U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f66433V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f66434W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public C f66435X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public HashMap f66436Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public f f66437Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public g f66438a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public a f66439b0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f66440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f66441b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f66442c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public f f66443d = null;

        public a(String str, String str2) {
            this.f66440a = str;
            this.f66441b = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(this.f66440a, aVar.f66440a) && l.c(this.f66441b, aVar.f66441b) && this.f66442c == aVar.f66442c && l.c(this.f66443d, aVar.f66443d);
        }

        public final int hashCode() {
            int iB = j.b(J3.C.a(this.f66440a.hashCode() * 31, 31, this.f66441b), 31, this.f66442c);
            f fVar = this.f66443d;
            return iB + (fVar == null ? 0 : fVar.hashCode());
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("TextSubstitution(layoutCache=");
            sb2.append(this.f66443d);
            sb2.append(", isShowingSubstitution=");
            return I8.a.a(sb2, this.f66442c, ')');
        }
    }

    @Override // p291o1.G0
    public final void I0(L l) {
        g gVar = this.f66438a0;
        if (gVar == null) {
            gVar = new g(this, 7);
            this.f66438a0 = gVar;
        }
        C7015c c7015c = new C7015c(this.f66428L);
        p445vi.l<Object>[] lVarArr = H.f80111a;
        l.d(D.f80051B, c.l(c7015c));
        a aVar = this.f66439b0;
        if (aVar != null) {
            boolean z10 = aVar.f66442c;
            K<Boolean> k10 = D.f80053D;
            p445vi.l<Object>[] lVarArr2 = H.f80111a;
            p445vi.l<Object> lVar = lVarArr2[17];
            l.d(k10, Boolean.valueOf(z10));
            C7015c c7015c2 = new C7015c(aVar.f66441b);
            K<C7015c> k11 = D.f80052C;
            p445vi.l<Object> lVar2 = lVarArr2[16];
            l.d(k11, c7015c2);
        }
        l.d(C6561p.l, new C6546a(null, new C2064g0(this, 7)));
        l.d(C6561p.f80164m, new C6546a(null, new G(this, 11)));
        l.d(C6561p.f80165n, new C6546a(null, new m(this, 13)));
        H.b(l, gVar);
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // p291o1.B
    public final int h(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        f fVarR2;
        a aVar = this.f66439b0;
        if (aVar == null) {
            fVarR2 = r2();
        } else {
            if (!aVar.f66442c) {
                aVar = null;
            }
            if (aVar == null || (fVarR2 = aVar.f66443d) == null) {
                fVarR2 = r2();
            }
        }
        fVarR2.d(l);
        return C3021l1.a(fVarR2.e(l.getLayoutDirection()).c());
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0016  */
    @Override // p291o1.r
    public final void i(p291o1.H h3) {
        f fVarR2;
        if (this.f14366H) {
            a aVar = this.f66439b0;
            if (aVar == null) {
                fVarR2 = r2();
            } else {
                if (!aVar.f66442c) {
                    aVar = null;
                }
                if (aVar == null || (fVarR2 = aVar.f66443d) == null) {
                    fVarR2 = r2();
                }
            }
            C7014b c7014b = fVarR2.f66348j;
            if (c7014b == null) {
                d.b("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=" + this.f66437Z + ", textSubstitution=" + this.f66439b0 + ')');
                throw new h();
            }
            InterfaceC2557x interfaceC2557xA = h3.f66522a.f25367b.a();
            boolean z10 = fVarR2.f66349k;
            if (z10) {
                long j10 = fVarR2.l;
                interfaceC2557xA.save();
                interfaceC2557xA.f(0.0f, 0.0f, (int) (j10 >> 32), (int) (j10 & 4294967295L), 1);
            }
            try {
                p507z1.L l = this.f66429M.f86331a;
                K1.i iVar = l.f86292m;
                if (iVar == null) {
                    iVar = K1.i.f9875b;
                }
                K1.i iVar2 = iVar;
                e0 e0Var = l.f86293n;
                if (e0Var == null) {
                    e0Var = e0.f23245d;
                }
                e0 e0Var2 = e0Var;
                X0.f fVar = l.f86295p;
                if (fVar == null) {
                    fVar = X0.i.f25382a;
                }
                X0.f fVar2 = fVar;
                AbstractC2555v abstractC2555vD = l.f86281a.d();
                if (abstractC2555vD != null) {
                    c7014b.l(interfaceC2557xA, abstractC2555vD, this.f66429M.f86331a.f86281a.getAlpha(), e0Var2, iVar2, fVar2);
                } else {
                    C c10 = this.f66435X;
                    long jA = c10 != null ? c10.a() : C2558y.f23311i;
                    if (jA == 16) {
                        jA = this.f66429M.b() != 16 ? this.f66429M.b() : C2558y.f23304b;
                    }
                    c7014b.k(interfaceC2557xA, jA, e0Var2, iVar2, fVar2);
                }
            } finally {
                if (z10) {
                    interfaceC2557xA.g();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // p291o1.B
    public final int k(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        f fVarR2;
        a aVar = this.f66439b0;
        if (aVar == null) {
            fVarR2 = r2();
        } else {
            if (!aVar.f66442c) {
                aVar = null;
            }
            if (aVar == null || (fVarR2 = aVar.f66443d) == null) {
                fVarR2 = r2();
            }
        }
        fVarR2.d(l);
        return fVarR2.a(i10, l.getLayoutDirection());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // p291o1.B
    public final int n(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        f fVarR2;
        a aVar = this.f66439b0;
        if (aVar == null) {
            fVarR2 = r2();
        } else {
            if (!aVar.f66442c) {
                aVar = null;
            }
            if (aVar == null || (fVarR2 = aVar.f66443d) == null) {
                fVarR2 = r2();
            }
        }
        fVarR2.d(l);
        return fVarR2.a(i10, l.getLayoutDirection());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0015 A[Catch: all -> 0x0092, TryCatch #0 {all -> 0x0092, blocks: (B:3:0x0005, B:5:0x0009, B:10:0x0011, B:13:0x0019, B:15:0x0028, B:16:0x002b, B:18:0x0036, B:20:0x0042, B:21:0x0049, B:22:0x006b, B:12:0x0015), top: B:28:0x0005 }] */
    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10) {
        f fVarR2;
        Trace.beginSection("TextStringSimpleNode::measure");
        try {
            a aVar = this.f66439b0;
            if (aVar == null) {
                fVarR2 = r2();
            } else {
                if (!aVar.f66442c) {
                    aVar = null;
                }
                if (aVar == null || (fVarR2 = aVar.f66443d) == null) {
                    fVarR2 = r2();
                }
            }
            fVarR2.d(interfaceC5440d0);
            boolean zB = fVarR2.b(j10, interfaceC5440d0.getLayoutDirection());
            InterfaceC7034w interfaceC7034w = fVarR2.f66351n;
            if (interfaceC7034w != null) {
                interfaceC7034w.a();
            }
            Unit unit = Unit.f62964a;
            C7014b c7014b = fVarR2.f66348j;
            l.d(c7014b);
            long j11 = fVarR2.l;
            if (zB) {
                C5571k.e(this, 2).C1();
                HashMap map = this.f66436Y;
                if (map == null) {
                    map = new HashMap(2);
                    this.f66436Y = map;
                }
                map.put(C5435b.f64951a, Integer.valueOf(Math.round(c7014b.c())));
                map.put(C5435b.f64952b, Integer.valueOf(Math.round(c7014b.f())));
            }
            int i10 = (int) (j11 >> 32);
            int i11 = (int) (j11 & 4294967295L);
            y0 y0VarZ = z10.z(O1.a.C0145a.b(i10, i10, i11, i11));
            HashMap map2 = this.f66436Y;
            l.d(map2);
            return interfaceC5440d0.G0(i10, i11, map2, new C2090s0(1, y0VarZ));
        } finally {
            Trace.endSection();
        }
    }

    public final f r2() {
        if (this.f66437Z == null) {
            this.f66437Z = new f(this.f66428L, this.f66429M, this.f66430Q, this.f66431T, this.f66432U, this.f66433V, this.f66434W);
        }
        f fVar = this.f66437Z;
        l.d(fVar);
        return fVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    @Override // p291o1.B
    public final int s(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        f fVarR2;
        a aVar = this.f66439b0;
        if (aVar == null) {
            fVarR2 = r2();
        } else {
            if (!aVar.f66442c) {
                aVar = null;
            }
            if (aVar == null || (fVarR2 = aVar.f66443d) == null) {
                fVarR2 = r2();
            }
        }
        fVarR2.d(l);
        return C3021l1.a(fVarR2.e(l.getLayoutDirection()).b());
    }
}
