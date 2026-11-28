package p446w0;

import Aa.g;
import C4.f;
import E1.L;
import H0.h;
import L0.c;
import L0.d;
import L0.u;
import O0.i;
import R4.b;
import S.O0;
import S.T0;
import T0.A;
import T0.D;
import com.apple.android.music.collection.mediaapi.fragment.X0;
import com.apple.android.music.library3.librarypin.o;
import com.google.android.exoplayer2.C;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Unit;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p447w1.v;
import p466x0.M;
import p466x0.T;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;
import p506z0.V;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T0 f78046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f78047b = 16;

    static {
        float f10 = 24;
        f78046a = O0.b(f10, 10, f10, 0.0f, 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final i iVar, Long l, final l lVar, final M m10, final h hVar, final h hVar2, final int i10, final E0 e10, final T t9, final Locale locale, final F0 f10, final A a10, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        int i13;
        Long l10;
        C6994q c6994q;
        Object obj;
        final InterfaceC7000t0 interfaceC7000t0;
        T t10;
        M m11;
        Locale locale2;
        C6994q c6994qI = interfaceC6988n.i(1456309913);
        int i14 = i11 | (c6994qI.O(iVar) ? 4 : 2);
        if ((i11 & 48) == 0) {
            i14 |= c6994qI.O(l) ? 32 : 16;
        }
        int i15 = i14 | (c6994qI.C(lVar) ? 256 : 128) | (c6994qI.C(m10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(e10) ? 8388608 : 4194304) | (c6994qI.O(t9) ? 67108864 : 33554432) | (c6994qI.C(locale) ? 536870912 : 268435456);
        if ((i12 & 6) == 0) {
            i13 = i12 | (c6994qI.O(f10) ? 4 : 2);
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= c6994qI.O(a10) ? 32 : 16;
        }
        int i16 = i13;
        if (c6994qI.s(i15 & 1, ((306783379 & i15) == 306783378 && (i16 & 19) == 18) ? false : true)) {
            Object[] objArr = new Object[0];
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new b(5);
                c6994qI.t(objA);
            }
            final InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) d.c(Arrays.copyOf(objArr, 0), new u(new c(0), new g(2)), (a) objA, c6994qI, 3456, 0);
            Object[] objArr2 = {(L) interfaceC7000t1.getValue()};
            int i17 = 29360128 & i15;
            int i18 = 234881024 & i15;
            boolean zO = (i17 == 8388608) | c6994qI.O(interfaceC7000t1) | c6994qI.C(m10) | (i18 == 67108864) | c6994qI.C(locale);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                obj = new a() { // from class: w0.x0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.a
                    public final Object invoke() {
                        String strA;
                        InterfaceC7000t0 interfaceC7000t2 = interfaceC7000t1;
                        if (((L) interfaceC7000t2.getValue()).f3071a.f86347b.length() > 0) {
                            String str = ((L) interfaceC7000t2.getValue()).f3071a.f86347b;
                            T t11 = t9;
                            M m12 = m10;
                            String str2 = t11.f82562c;
                            Locale locale3 = locale;
                            strA = e10.a(m12.i(str, str2, locale3), i10, locale3);
                        } else {
                            strA = "";
                        }
                        return f.h(strA);
                    }
                };
                interfaceC7000t1 = interfaceC7000t1;
                c6994qI.t(obj);
            } else {
                obj = objA2;
            }
            InterfaceC7000t0 interfaceC7000t2 = (InterfaceC7000t0) d.d(objArr2, (a) obj, c6994qI, 0);
            boolean zQ = Gj.A.Q((CharSequence) interfaceC7000t2.getValue());
            float f11 = f78047b;
            if (!zQ) {
                T0 t0G = B5.g();
                f11 -= t0G.f18673e + t0G.f18671c;
            }
            float f12 = f11;
            L l11 = (L) interfaceC7000t1.getValue();
            boolean zO2 = ((i15 & 896) == 256) | (i18 == 67108864) | c6994qI.O(interfaceC7000t1) | c6994qI.O(interfaceC7000t2) | c6994qI.C(m10) | c6994qI.C(locale) | (i17 == 8388608);
            Object objA3 = c6994qI.A();
            if (zO2 || objA3 == c0912a) {
                interfaceC7000t0 = interfaceC7000t2;
                final InterfaceC7000t0 interfaceC7000t3 = interfaceC7000t1;
                l lVar2 = new l() { // from class: w0.y0
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        L l12 = (L) obj2;
                        int length = l12.f3071a.f86347b.length();
                        String str = t9.f82562c;
                        if (length <= str.length()) {
                            C7015c c7015c = l12.f3071a;
                            String str2 = c7015c.f86347b;
                            for (int i19 = 0; i19 < str2.length(); i19++) {
                                if (Character.isDigit(str2.charAt(i19))) {
                                }
                            }
                            interfaceC7000t3.setValue(l12);
                            String string = Gj.A.k0(c7015c.f86347b).toString();
                            int length2 = string.length();
                            InterfaceC7000t0 interfaceC7000t4 = interfaceC7000t0;
                            l lVar3 = lVar;
                            Long lValueOf = null;
                            if (length2 != 0 && string.length() >= str.length()) {
                                M m12 = m10;
                                Locale locale3 = locale;
                                p466x0.L lI = m12.i(string, str, locale3);
                                interfaceC7000t4.setValue(e10.a(lI, i10, locale3));
                                if (((CharSequence) interfaceC7000t4.getValue()).length() == 0 && lI != null) {
                                    lValueOf = Long.valueOf(lI.f82545d);
                                }
                                lVar3.invoke(lValueOf);
                            } else {
                                interfaceC7000t4.setValue("");
                                lVar3.invoke(null);
                            }
                        }
                        return Unit.f62964a;
                    }
                };
                t10 = t9;
                m11 = m10;
                interfaceC7000t1 = interfaceC7000t3;
                locale2 = locale;
                c6994qI.t(lVar2);
                objA3 = lVar2;
            } else {
                t10 = t9;
                m11 = m10;
                interfaceC7000t0 = interfaceC7000t2;
                locale2 = locale;
            }
            l lVar3 = (l) objA3;
            InterfaceC7000t0 interfaceC7000t4 = interfaceC7000t0;
            InterfaceC7000t0 interfaceC7000t5 = interfaceC7000t1;
            i iVarJ = O0.j(iVar, 0.0f, 0.0f, 0.0f, f12, 7);
            boolean zO3 = c6994qI.O(interfaceC7000t4);
            Object objA4 = c6994qI.A();
            if (zO3 || objA4 == c0912a) {
                objA4 = new X0(interfaceC7000t4, 1);
                c6994qI.t(objA4);
            }
            i iVarB = v.b(iVarJ, false, (l) objA4);
            i iVarA = i.a.f14365a;
            if (a10 != null) {
                iVarA = D.a(iVarA, a10);
            }
            C6432j3.a(l11, lVar3, iVarB.d1(iVarA), false, null, hVar, hVar2, H0.i.c(-357881838, true, new A0(interfaceC7000t4), c6994qI), !Gj.A.Q((CharSequence) interfaceC7000t4.getValue()), new C6479q1(t10), new p024b0.T0(0, 3, 7, 113), null, true, 0, 0, null, f10.f78156y, c6994qI, 14155776);
            c6994q = c6994qI;
            Unit unit = Unit.f62964a;
            boolean z10 = (i16 & 112) == 32;
            Object objA5 = c6994q.A();
            if (z10 || objA5 == c0912a) {
                objA5 = new B0(a10, null);
                c6994q.t(objA5);
            }
            V.g(unit, (p) objA5, c6994q);
            boolean zC = ((i15 & 112) == 32) | c6994q.C(m11) | (i18 == 67108864) | c6994q.C(locale2) | c6994q.O(interfaceC7000t5);
            Object objA6 = c6994q.A();
            if (zC || objA6 == c0912a) {
                l10 = l;
                C0 c10 = new C0(l10, m11, t10, locale2, interfaceC7000t5, null);
                c6994q.t(c10);
                objA6 = c10;
            } else {
                l10 = l;
            }
            V.g(l10, (p) objA6, c6994q);
        } else {
            l10 = l;
            c6994q = c6994qI;
            c6994q.I();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            final Long l12 = l10;
            s0A0.f85921d = new p() { // from class: w0.z0
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = o.m(i11 | 1);
                    int iM2 = o.m(i12);
                    h hVar3 = hVar;
                    h hVar4 = hVar2;
                    E0 e11 = e10;
                    T t11 = t9;
                    F0 f13 = f10;
                    A a11 = a10;
                    D0.a(iVar, l12, lVar, m10, hVar3, hVar4, i10, e11, t11, locale, f13, a11, (InterfaceC6988n) obj2, iM, iM2);
                    return Unit.f62964a;
                }
            };
        }
    }
}
