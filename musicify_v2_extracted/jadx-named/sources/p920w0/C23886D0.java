package p920w0;

import com.apple.android.music.collection.mediaapi.fragment.C10947X0;
import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Unit;
import p010Aa.C0101g;
import p048C4.C0558f;
import p089E1.C0952L;
import p149Gj.C1708A;
import p151H0.C1852h;
import p151H0.C1853i;
import p234L0.C3410c;
import p234L0.C3411d;
import p234L0.C3428u;
import p294O0.InterfaceC4280i;
import p361R4.C5005b;
import p377S.C5550O0;
import p377S.C5559T0;
import p398T0.C6219A;
import p398T0.C6222D;
import p558b0.C9638T0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p921w1.C24281v;
import p941x0.AbstractC24786M;
import p941x0.C24785L;
import p941x0.C24792T;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25672c;

/* JADX INFO: renamed from: w0.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23886D0 {

    /* JADX INFO: renamed from: a */
    public static final C5559T0 f79814a;

    /* JADX INFO: renamed from: b */
    public static final float f79815b = 16;

    static {
        float f10 = 24;
        f79814a = C5550O0.m8144b(f10, 10, f10, 0.0f, 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m30276a(final InterfaceC4280i interfaceC4280i, Long l, final InterfaceC21233l interfaceC21233l, final AbstractC24786M abstractC24786M, final C1852h c1852h, final C1852h c1852h2, final int i10, final C23893E0 c23893e0, final C24792T c24792t, final Locale locale, final C23900F0 c23900f0, final C6219A c6219a, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        int i13;
        Long l10;
        C25613q c25613q;
        Object obj;
        final InterfaceC25623t0 interfaceC25623t0;
        C24792T c24792t2;
        AbstractC24786M abstractC24786M2;
        Locale locale2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1456309913);
        int i14 = i11 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2);
        if ((i11 & 48) == 0) {
            i14 |= c25613qMo31819i.mo31809O(l) ? 32 : 16;
        }
        int i15 = i14 | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 256 : 128) | (c25613qMo31819i.mo31797C(abstractC24786M) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(c23893e0) ? 8388608 : 4194304) | (c25613qMo31819i.mo31809O(c24792t) ? 67108864 : 33554432) | (c25613qMo31819i.mo31797C(locale) ? 536870912 : 268435456);
        if ((i12 & 6) == 0) {
            i13 = i12 | (c25613qMo31819i.mo31809O(c23900f0) ? 4 : 2);
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31809O(c6219a) ? 32 : 16;
        }
        int i16 = i13;
        if (c25613qMo31819i.mo31829s(i15 & 1, ((306783379 & i15) == 306783378 && (i16 & 19) == 18) ? false : true)) {
            Object[] objArr = new Object[0];
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C5005b(5);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) C3411d.m5322c(Arrays.copyOf(objArr, 0), new C3428u(new C3410c(0), new C0101g(2)), (InterfaceC21222a) objMo31795A, c25613qMo31819i, 3456, 0);
            Object[] objArr2 = {(C0952L) interfaceC25623t1.getValue()};
            int i17 = 29360128 & i15;
            int i18 = 234881024 & i15;
            boolean zMo31809O = (i17 == 8388608) | c25613qMo31819i.mo31809O(interfaceC25623t1) | c25613qMo31819i.mo31797C(abstractC24786M) | (i18 == 67108864) | c25613qMo31819i.mo31797C(locale);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                obj = new InterfaceC21222a() { // from class: w0.x0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        String strM30282a;
                        InterfaceC25623t0 interfaceC25623t2 = interfaceC25623t1;
                        if (((C0952L) interfaceC25623t2.getValue()).f3074a.f88265b.length() > 0) {
                            String str = ((C0952L) interfaceC25623t2.getValue()).f3074a.f88265b;
                            C24792T c24792t3 = c24792t;
                            AbstractC24786M abstractC24786M3 = abstractC24786M;
                            String str2 = c24792t3.f84407c;
                            Locale locale3 = locale;
                            strM30282a = c23893e0.m30282a(abstractC24786M3.mo30871i(str, str2, locale3), i10, locale3);
                        } else {
                            strM30282a = "";
                        }
                        return C0558f.m1093h(strM30282a);
                    }
                };
                interfaceC25623t1 = interfaceC25623t1;
                c25613qMo31819i.mo31830t(obj);
            } else {
                obj = objMo31795A2;
            }
            InterfaceC25623t0 interfaceC25623t2 = (InterfaceC25623t0) C3411d.m5323d(objArr2, (InterfaceC21222a) obj, c25613qMo31819i, 0);
            boolean zM2860Q = C1708A.m2860Q((CharSequence) interfaceC25623t2.getValue());
            float f10 = f79815b;
            if (!zM2860Q) {
                C5559T0 c5559t0M30267g = C23877B5.m30267g();
                f10 -= c5559t0M30267g.f18914e + c5559t0M30267g.f18912c;
            }
            float f11 = f10;
            C0952L c0952l = (C0952L) interfaceC25623t1.getValue();
            boolean zMo31809O2 = ((i15 & 896) == 256) | (i18 == 67108864) | c25613qMo31819i.mo31809O(interfaceC25623t1) | c25613qMo31819i.mo31809O(interfaceC25623t2) | c25613qMo31819i.mo31797C(abstractC24786M) | c25613qMo31819i.mo31797C(locale) | (i17 == 8388608);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A3 == c26305a) {
                interfaceC25623t0 = interfaceC25623t2;
                final InterfaceC25623t0 interfaceC25623t3 = interfaceC25623t1;
                InterfaceC21233l interfaceC21233l2 = new InterfaceC21233l() { // from class: w0.y0
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) {
                        C0952L c0952l2 = (C0952L) obj2;
                        int length = c0952l2.f3074a.f88265b.length();
                        String str = c24792t.f84407c;
                        if (length <= str.length()) {
                            C25672c c25672c = c0952l2.f3074a;
                            String str2 = c25672c.f88265b;
                            for (int i19 = 0; i19 < str2.length(); i19++) {
                                if (Character.isDigit(str2.charAt(i19))) {
                                }
                            }
                            interfaceC25623t3.setValue(c0952l2);
                            String string = C1708A.m2880k0(c25672c.f88265b).toString();
                            int length2 = string.length();
                            InterfaceC25623t0 interfaceC25623t4 = interfaceC25623t0;
                            InterfaceC21233l interfaceC21233l3 = interfaceC21233l;
                            Long lValueOf = null;
                            if (length2 != 0 && string.length() >= str.length()) {
                                AbstractC24786M abstractC24786M3 = abstractC24786M;
                                Locale locale3 = locale;
                                C24785L c24785lMo30871i = abstractC24786M3.mo30871i(string, str, locale3);
                                interfaceC25623t4.setValue(c23893e0.m30282a(c24785lMo30871i, i10, locale3));
                                if (((CharSequence) interfaceC25623t4.getValue()).length() == 0 && c24785lMo30871i != null) {
                                    lValueOf = Long.valueOf(c24785lMo30871i.f84390d);
                                }
                                interfaceC21233l3.invoke(lValueOf);
                            } else {
                                interfaceC25623t4.setValue("");
                                interfaceC21233l3.invoke(null);
                            }
                        }
                        return Unit.f64582a;
                    }
                };
                c24792t2 = c24792t;
                abstractC24786M2 = abstractC24786M;
                interfaceC25623t1 = interfaceC25623t3;
                locale2 = locale;
                c25613qMo31819i.mo31830t(interfaceC21233l2);
                objMo31795A3 = interfaceC21233l2;
            } else {
                c24792t2 = c24792t;
                abstractC24786M2 = abstractC24786M;
                interfaceC25623t0 = interfaceC25623t2;
                locale2 = locale;
            }
            InterfaceC21233l interfaceC21233l3 = (InterfaceC21233l) objMo31795A3;
            InterfaceC25623t0 interfaceC25623t4 = interfaceC25623t0;
            InterfaceC25623t0 interfaceC25623t5 = interfaceC25623t1;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280i, 0.0f, 0.0f, 0.0f, f11, 7);
            boolean zMo31809O3 = c25613qMo31819i.mo31809O(interfaceC25623t4);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31809O3 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C10947X0(interfaceC25623t4, 1);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM8152j, false, (InterfaceC21233l) objMo31795A4);
            InterfaceC4280i interfaceC4280iM8504a = InterfaceC4280i.a.f14547a;
            if (c6219a != null) {
                interfaceC4280iM8504a = C6222D.m8504a(interfaceC4280iM8504a, c6219a);
            }
            C24121j3.m30384a(c0952l, interfaceC21233l3, interfaceC4280iM30493b.mo6436d1(interfaceC4280iM8504a), false, null, c1852h, c1852h2, C1853i.m3073c(-357881838, true, new C23865A0(interfaceC25623t4), c25613qMo31819i), !C1708A.m2860Q((CharSequence) interfaceC25623t4.getValue()), new C24174q1(c24792t2), new C9638T0(0, 3, 7, 113), null, true, 0, 0, null, c23900f0.f79929y, c25613qMo31819i, 14155776);
            c25613q = c25613qMo31819i;
            Unit unit = Unit.f64582a;
            boolean z10 = (i16 & 112) == 32;
            Object objMo31795A5 = c25613q.mo31795A();
            if (z10 || objMo31795A5 == c26305a) {
                objMo31795A5 = new C23872B0(c6219a, null);
                c25613q.mo31830t(objMo31795A5);
            }
            C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A5, c25613q);
            boolean zMo31797C = ((i15 & 112) == 32) | c25613q.mo31797C(abstractC24786M2) | (i18 == 67108864) | c25613q.mo31797C(locale2) | c25613q.mo31809O(interfaceC25623t5);
            Object objMo31795A6 = c25613q.mo31795A();
            if (zMo31797C || objMo31795A6 == c26305a) {
                l10 = l;
                C23879C0 c23879c0 = new C23879C0(l10, abstractC24786M2, c24792t2, locale2, interfaceC25623t5, null);
                c25613q.mo31830t(c23879c0);
                objMo31795A6 = c23879c0;
            } else {
                l10 = l;
            }
            C25555V.m31754g(l10, (InterfaceC21237p) objMo31795A6, c25613q);
        } else {
            l10 = l;
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            final Long l11 = l10;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.z0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    int iM16738m2 = C13017o.m16738m(i12);
                    C1852h c1852h3 = c1852h;
                    C1852h c1852h4 = c1852h2;
                    C23893E0 c23893e1 = c23893e0;
                    C24792T c24792t3 = c24792t;
                    C23900F0 c23900f1 = c23900f0;
                    C6219A c6219a2 = c6219a;
                    C23886D0.m30276a(interfaceC4280i, l11, interfaceC21233l, abstractC24786M, c1852h3, c1852h4, i10, c23893e1, c24792t3, locale, c23900f1, c6219a2, (InterfaceC25604n) obj2, iM16738m, iM16738m2);
                    return Unit.f64582a;
                }
            };
        }
    }
}
