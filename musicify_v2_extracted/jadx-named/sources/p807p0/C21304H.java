package p807p0;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import kotlin.jvm.internal.C19960B;
import p127Fi.C1443i;
import p803oi.InterfaceC21222a;
import p985z1.C25659Q;
import p985z1.C25664W;
import p985z1.C25688s;

/* JADX INFO: renamed from: p0.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21304H {
    /* JADX INFO: renamed from: a */
    public static final C21300D m28059a(C21329d0 c21329d0, InterfaceC21344l interfaceC21344l) {
        boolean z10 = c21329d0.m28084a() == EnumC21348n.CROSSED;
        C21297B c21297b = c21329d0.f69269c;
        return new C21300D(m28061c(c21297b, z10, true, 1, interfaceC21344l), m28061c(c21297b, z10, false, 1, interfaceC21344l), z10);
    }

    /* JADX INFO: renamed from: b */
    public static final C21300D.a m28060b(final C21329d0 c21329d0, final C21297B c21297b, C21300D.a aVar) {
        EnumC21348n enumC21348n;
        boolean z10 = c21329d0.f69267a;
        final int i10 = z10 ? c21297b.f69171a : c21297b.f69172b;
        c21297b.getClass();
        EnumC8536m enumC8536m = EnumC8536m.NONE;
        final InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(enumC8536m, new C21302F(c21297b, i10));
        int i11 = c21297b.f69171a;
        int i12 = c21297b.f69172b;
        final int i13 = z10 ? i12 : i11;
        InterfaceC8534k interfaceC8534kM11030a2 = C8535l.m11030a(enumC8536m, new InterfaceC21222a() { // from class: p0.G
            /* JADX WARN: Type inference failed for: r2v0, types: [ai.k, java.lang.Object] */
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                int iIntValue = ((Number) interfaceC8534kM11030a.getValue()).intValue();
                C21329d0 c21329d1 = c21329d0;
                boolean z11 = c21329d1.m28084a() == EnumC21348n.CROSSED;
                C21297B c21297b2 = c21297b;
                C25659Q c25659q = c21297b2.f69174d;
                int i14 = i10;
                long jM31980k = c25659q.m31980k(i14);
                int i15 = C25664W.f88246c;
                int iM31977h = (int) (jM31980k >> 32);
                C25659Q c25659q2 = c21297b2.f69174d;
                C25688s c25688s = c25659q2.f88232b;
                int iM32039d = c25688s.m32039d(iM31977h);
                int i16 = c25688s.f88320f;
                if (iM32039d != iIntValue) {
                    iM31977h = iIntValue >= i16 ? c25659q2.m31977h(i16 - 1) : c25659q2.m31977h(iIntValue);
                }
                int iM32038c = (int) (jM31980k & 4294967295L);
                if (c25688s.m32039d(iM32038c) != iIntValue) {
                    iM32038c = iIntValue >= i16 ? c25688s.m32038c(i16 - 1, false) : c25688s.m32038c(iIntValue, false);
                }
                int i17 = i13;
                if (iM31977h == i17) {
                    return c21297b2.m28056a(iM32038c);
                }
                if (iM32038c == i17) {
                    return c21297b2.m28056a(iM31977h);
                }
                if (!(c21329d1.f69267a ^ z11) ? i14 >= iM31977h : i14 > iM32038c) {
                    iM31977h = iM32038c;
                }
                return c21297b2.m28056a(iM31977h);
            }
        });
        if (1 != aVar.f69182c) {
            return (C21300D.a) interfaceC8534kM11030a2.getValue();
        }
        int i14 = c21297b.f69173c;
        if (i10 == i14) {
            return aVar;
        }
        C25659Q c25659q = c21297b.f69174d;
        if (((Number) interfaceC8534kM11030a.getValue()).intValue() != c25659q.f88232b.m32039d(i14)) {
            return (C21300D.a) interfaceC8534kM11030a2.getValue();
        }
        int i15 = aVar.f69181b;
        long jM31980k = c25659q.m31980k(i15);
        if (i14 != -1) {
            if (i10 != i14) {
                if (i11 < i12) {
                    enumC21348n = EnumC21348n.NOT_CROSSED;
                } else {
                    enumC21348n = i11 > i12 ? EnumC21348n.CROSSED : EnumC21348n.COLLAPSED;
                }
                if (!(z10 ^ (enumC21348n == EnumC21348n.CROSSED))) {
                }
            }
            return c21297b.m28056a(i10);
        }
        int i16 = C25664W.f88246c;
        return (i15 == ((int) (jM31980k >> 32)) || i15 == ((int) (jM31980k & 4294967295L))) ? (C21300D.a) interfaceC8534kM11030a2.getValue() : c21297b.m28056a(i10);
    }

    /* JADX INFO: renamed from: c */
    public static final C21300D.a m28061c(C21297B c21297b, boolean z10, boolean z11, int i10, InterfaceC21344l interfaceC21344l) {
        long j10;
        int i11 = z11 ? c21297b.f69171a : c21297b.f69172b;
        c21297b.getClass();
        if (i10 != 1) {
            return c21297b.m28056a(i11);
        }
        long jMo28058a = interfaceC21344l.mo28058a(c21297b, i11);
        if (z10 ^ z11) {
            int i12 = C25664W.f88246c;
            j10 = jMo28058a >> 32;
        } else {
            int i13 = C25664W.f88246c;
            j10 = 4294967295L & jMo28058a;
        }
        return c21297b.m28056a((int) j10);
    }

    /* JADX INFO: renamed from: d */
    public static final C21300D.a m28062d(C21300D.a aVar, C21297B c21297b, int i10) {
        return new C21300D.a(c21297b.f69174d.m31970a(i10), i10, aVar.f69182c);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0006  */
    /* JADX INFO: renamed from: e */
    public static final C21300D m28063e(C21300D c21300d, C21329d0 c21329d0) {
        boolean z10;
        boolean z11 = false;
        C21297B c21297b = c21329d0.f69269c;
        if (c21300d == null) {
            z10 = true;
        } else {
            C21300D.a aVar = c21300d.f69177a;
            long j10 = aVar.f69182c;
            C21300D.a aVar2 = c21300d.f69178b;
            if (j10 != aVar2.f69182c) {
                boolean z12 = c21300d.f69179c;
                if ((z12 ? aVar : aVar2).f69181b == 0) {
                    if (z12) {
                        aVar = aVar2;
                    }
                    if (c21297b.f69174d.f88231a.f88221a.f88265b.length() == aVar.f69181b) {
                        new C19960B().f64583a = true;
                        z10 = true;
                    }
                }
                z10 = false;
            } else if (aVar.f69181b == aVar2.f69181b) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (!z10) {
            return c21300d;
        }
        String str = c21297b.f69174d.f88231a.f88221a.f88265b;
        C21300D c21300d2 = c21329d0.f69268b;
        if (c21300d2 == null) {
            return c21300d;
        }
        if (str.length() == 0) {
            return c21300d;
        }
        String str2 = c21297b.f69174d.f88231a.f88221a.f88265b;
        int length = str2.length();
        boolean z13 = c21329d0.f69267a;
        int i10 = c21297b.f69171a;
        if (i10 == 0) {
            int iM2487g = C1443i.m2487g(0, str2);
            return z13 ? C21300D.m28057a(c21300d, m28062d(c21300d.f69177a, c21297b, iM2487g), null, true, 2) : C21300D.m28057a(c21300d, null, m28062d(c21300d.f69178b, c21297b, iM2487g), false, 1);
        }
        if (i10 == length) {
            int iM2488h = C1443i.m2488h(length, str2);
            return z13 ? C21300D.m28057a(c21300d, m28062d(c21300d.f69177a, c21297b, iM2488h), null, false, 2) : C21300D.m28057a(c21300d, null, m28062d(c21300d.f69178b, c21297b, iM2488h), true, 1);
        }
        if (c21300d2 != null && c21300d2.f69179c) {
            z11 = true;
        }
        int iM2488h2 = z13 ^ z11 ? C1443i.m2488h(i10, str2) : C1443i.m2487g(i10, str2);
        return z13 ? C21300D.m28057a(c21300d, m28062d(c21300d.f69177a, c21297b, iM2488h2), null, z11, 2) : C21300D.m28057a(c21300d, null, m28062d(c21300d.f69178b, c21297b, iM2488h2), z11, 1);
    }
}
