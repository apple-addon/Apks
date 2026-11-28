package p311p0;

import Fi.i;
import kotlin.jvm.internal.B;
import p020ai.k;
import p020ai.l;
import p020ai.m;
import p308oi.a;
import p507z1.C7030s;
import p507z1.Q;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H {
    public static final D a(d0 d0Var, InterfaceC5629l interfaceC5629l) {
        boolean z10 = d0Var.a() == EnumC5631n.CROSSED;
        B b10 = d0Var.f67589c;
        return new D(c(b10, z10, true, 1, interfaceC5629l), c(b10, z10, false, 1, interfaceC5629l), z10);
    }

    public static final D.a b(final d0 d0Var, final B b10, D.a aVar) {
        EnumC5631n enumC5631n;
        boolean z10 = d0Var.f67587a;
        final int i10 = z10 ? b10.f67491a : b10.f67492b;
        b10.getClass();
        m mVar = m.NONE;
        final k kVarA = l.a(mVar, new F(b10, i10));
        int i11 = b10.f67491a;
        int i12 = b10.f67492b;
        final int i13 = z10 ? i12 : i11;
        k kVarA2 = l.a(mVar, new a() { // from class: p0.G
            /* JADX WARN: Type inference failed for: r2v0, types: [ai.k, java.lang.Object] */
            @Override // p308oi.a
            public final Object invoke() {
                int iIntValue = ((Number) kVarA.getValue()).intValue();
                d0 d0Var2 = d0Var;
                boolean z11 = d0Var2.a() == EnumC5631n.CROSSED;
                B b11 = b10;
                Q q2 = b11.f67494d;
                int i14 = i10;
                long jK = q2.k(i14);
                int i15 = W.f86328c;
                int iH = (int) (jK >> 32);
                Q q10 = b11.f67494d;
                C7030s c7030s = q10.f86314b;
                int iD = c7030s.d(iH);
                int i16 = c7030s.f86402f;
                if (iD != iIntValue) {
                    iH = iIntValue >= i16 ? q10.h(i16 - 1) : q10.h(iIntValue);
                }
                int iC = (int) (jK & 4294967295L);
                if (c7030s.d(iC) != iIntValue) {
                    iC = iIntValue >= i16 ? c7030s.c(i16 - 1, false) : c7030s.c(iIntValue, false);
                }
                int i17 = i13;
                if (iH == i17) {
                    return b11.a(iC);
                }
                if (iC == i17) {
                    return b11.a(iH);
                }
                if (!(d0Var2.f67587a ^ z11) ? i14 >= iH : i14 > iC) {
                    iH = iC;
                }
                return b11.a(iH);
            }
        });
        if (1 != aVar.f67502c) {
            return (D.a) kVarA2.getValue();
        }
        int i14 = b10.f67493c;
        if (i10 == i14) {
            return aVar;
        }
        Q q2 = b10.f67494d;
        if (((Number) kVarA.getValue()).intValue() != q2.f86314b.d(i14)) {
            return (D.a) kVarA2.getValue();
        }
        int i15 = aVar.f67501b;
        long jK = q2.k(i15);
        if (i14 != -1) {
            if (i10 != i14) {
                if (i11 < i12) {
                    enumC5631n = EnumC5631n.NOT_CROSSED;
                } else {
                    enumC5631n = i11 > i12 ? EnumC5631n.CROSSED : EnumC5631n.COLLAPSED;
                }
                if (!(z10 ^ (enumC5631n == EnumC5631n.CROSSED))) {
                }
            }
            return b10.a(i10);
        }
        int i16 = W.f86328c;
        return (i15 == ((int) (jK >> 32)) || i15 == ((int) (jK & 4294967295L))) ? (D.a) kVarA2.getValue() : b10.a(i10);
    }

    public static final D.a c(B b10, boolean z10, boolean z11, int i10, InterfaceC5629l interfaceC5629l) {
        long j10;
        int i11 = z11 ? b10.f67491a : b10.f67492b;
        b10.getClass();
        if (i10 != 1) {
            return b10.a(i11);
        }
        long jA = interfaceC5629l.a(b10, i11);
        if (z10 ^ z11) {
            int i12 = W.f86328c;
            j10 = jA >> 32;
        } else {
            int i13 = W.f86328c;
            j10 = 4294967295L & jA;
        }
        return b10.a((int) j10);
    }

    public static final D.a d(D.a aVar, B b10, int i10) {
        return new D.a(b10.f67494d.a(i10), i10, aVar.f67502c);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0006  */
    public static final D e(D d10, d0 d0Var) {
        boolean z10;
        boolean z11 = false;
        B b10 = d0Var.f67589c;
        if (d10 == null) {
            z10 = true;
        } else {
            D.a aVar = d10.f67497a;
            long j10 = aVar.f67502c;
            D.a aVar2 = d10.f67498b;
            if (j10 != aVar2.f67502c) {
                boolean z12 = d10.f67499c;
                if ((z12 ? aVar : aVar2).f67501b == 0) {
                    if (z12) {
                        aVar = aVar2;
                    }
                    if (b10.f67494d.f86313a.f86303a.f86347b.length() == aVar.f67501b) {
                        new B().f62965a = true;
                        z10 = true;
                    }
                }
                z10 = false;
            } else if (aVar.f67501b == aVar2.f67501b) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (!z10) {
            return d10;
        }
        String str = b10.f67494d.f86313a.f86303a.f86347b;
        D d11 = d0Var.f67588b;
        if (d11 == null) {
            return d10;
        }
        if (str.length() == 0) {
            return d10;
        }
        String str2 = b10.f67494d.f86313a.f86303a.f86347b;
        int length = str2.length();
        boolean z13 = d0Var.f67587a;
        int i10 = b10.f67491a;
        if (i10 == 0) {
            int iG = i.g(0, str2);
            return z13 ? D.a(d10, d(d10.f67497a, b10, iG), null, true, 2) : D.a(d10, null, d(d10.f67498b, b10, iG), false, 1);
        }
        if (i10 == length) {
            int iH = i.h(length, str2);
            return z13 ? D.a(d10, d(d10.f67497a, b10, iH), null, false, 2) : D.a(d10, null, d(d10.f67498b, b10, iH), true, 1);
        }
        if (d11 != null && d11.f67499c) {
            z11 = true;
        }
        int iH2 = z13 ^ z11 ? i.h(i10, str2) : i.g(i10, str2);
        return z13 ? D.a(d10, d(d10.f67497a, b10, iH2), null, z11, 2) : D.a(d10, null, d(d10.f67498b, b10, iH2), z11, 1);
    }
}
