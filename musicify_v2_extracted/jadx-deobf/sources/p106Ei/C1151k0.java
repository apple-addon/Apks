package p106Ei;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.p586ui.modal.C15376H0;
import com.apple.android.music.p586ui.modal.C15378I0;
import com.apple.android.music.p586ui.modal.C15384L0;
import com.apple.android.music.p586ui.modal.C15388N0;
import com.apple.android.music.p586ui.modal.EnumC15469u0;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17096X5;
import com.google.android.gms.internal.measurement.EnumC17038P2;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17089W5;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19961C;
import kotlin.jvm.internal.C19981l;
import mc.C20609F;
import mc.C20640o;
import mc.InterfaceC20626a;
import mc.InterfaceC20648w;
import mc.InterfaceC20649x;
import p010Aa.C0100f;
import p032Ba.C0278A;
import p048C4.C0558f;
import p106Ei.C1151k0;
import p128Fj.C1456e;
import p128Fj.C1457f;
import p128Fj.C1467p;
import p128Fj.C1470s;
import p128Fj.C1471t;
import p128Fj.C1474w;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2044B0;
import p195J3.C2448C;
import p206Je.AbstractC2876K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p295O1.C4292f;
import p295O1.InterfaceC4289c;
import p296O2.C4315j;
import p368Rb.C5068n;
import p371Re.EnumC5177M3;
import p371Re.InterfaceC5193Q;
import p377S.C5559T0;
import p377S.C5640w1;
import p377S.C5643x1;
import p379S1.C5684H;
import p379S1.C5707j;
import p389Sb.C6157v;
import p420U1.InterfaceC6570o;
import p568bc.C9916a;
import p659gj.C18789h;
import p738kj.C19953b;
import p738kj.C19955d;
import p757m1.InterfaceC20506Z;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p817pc.C21578I;
import p887u0.C23383b;
import p887u0.C23394m;
import p903uj.AbstractC23547H;
import p903uj.InterfaceC23563Y;
import p903uj.InterfaceC23572d0;
import p938wj.C24724l;
import p958xh.C25151Q;
import p958xh.C25156W;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25579e1;
import p984z0.C25613q;
import p984z0.C25641z0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import sc.C23170k;

/* JADX INFO: renamed from: Ei.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1151k0 implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3448a;

    public /* synthetic */ C1151k0(int i10) {
        this.f3448a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final long m1879b(float f10, float f11) {
        return (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    /* JADX INFO: renamed from: c */
    public static final void m1880c(final InterfaceC21222a onDismiss, final InterfaceC21222a interfaceC21222a, long j10, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        int i12;
        long j11;
        int i13;
        C25151Q c25151q;
        int i14;
        final InterfaceC25623t0 interfaceC25623t0;
        boolean z10;
        final long j12;
        C19981l.m26525g(onDismiss, "onDismiss");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1370040395);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(onDismiss) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            j12 = j10;
        } else {
            c25613qMo31819i.m31941z0();
            int i15 = i10 & 1;
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (i15 == 0 || c25613qMo31819i.m31925g0()) {
                i12 = i11 & (-897);
                j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
            } else {
                c25613qMo31819i.mo31803I();
                i12 = i11 & (-897);
                j11 = j10;
            }
            c25613qMo31819i.m31918Z();
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == c26305a) {
                C25549S c25549s = C25555V.f87862a;
                objMo31795A = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            final InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A;
            C6157v.f20766a.getClass();
            C5559T0 c5559t0M8447g = C6157v.m8447g(false, c25613qMo31819i, 54, 0);
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            float fMo8153a = C5643x1.m8246b(C5640w1.a.m8242c(c25613qMo31819i).f19112e, c25613qMo31819i).mo8153a();
            Configuration configuration = (Configuration) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30408a);
            c25613qMo31819i.mo31810P(-394046585);
            boolean zMo31809O = c25613qMo31819i.mo31809O(configuration);
            final float f10 = c5559t0M8447g.f18912c;
            boolean zMo31814d = zMo31809O | c25613qMo31819i.mo31814d(f10) | c25613qMo31819i.mo31814d(fMo8153a);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31814d || objMo31795A2 == c26305a) {
                C4292f c4292f = new C4292f(((configuration.screenHeightDp - f10) - fMo8153a) - C15388N0.f52117a);
                c25613qMo31819i.mo31830t(c4292f);
                objMo31795A2 = c4292f;
            }
            float f11 = ((C4292f) objMo31795A2).f14580a;
            c25613qMo31819i.m31917Y(false);
            EnumC15469u0 enumC15469u0 = EnumC15469u0.COLLAPSED;
            c25613qMo31819i.mo31810P(-394037519);
            boolean zMo31814d2 = c25613qMo31819i.mo31814d(f10);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31814d2 || objMo31795A3 == c26305a) {
                objMo31795A3 = new InterfaceC21233l() { // from class: com.apple.android.music.ui.modal.E0
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C25156W rememberBottomSheetState = (C25156W) obj;
                        C19981l.m26525g(rememberBottomSheetState, "$this$rememberBottomSheetState");
                        rememberBottomSheetState.m31289a(EnumC15469u0.COLLAPSED, rememberBottomSheetState.f85844a);
                        rememberBottomSheetState.m31289a(EnumC15469u0.EXPANDED, rememberBottomSheetState.f85845b.mo6312A1(f10));
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C25151Q c25151qM6556k = C4315j.m6556k(enumC15469u0, (InterfaceC21233l) objMo31795A3, null, null, c25613qMo31819i, 60);
            c25613qMo31819i.mo31810P(-394031869);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (objMo31795A4 == c26305a) {
                objMo31795A4 = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objMo31795A4;
            Object objM3855d = C2448C.m3855d(-394029981, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            InterfaceC25623t0 interfaceC25623t2 = (InterfaceC25623t0) objM3855d;
            c25613qMo31819i.m31917Y(false);
            Object objM31288b = c25151qM6556k.m31288b();
            c25613qMo31819i.mo31810P(-394019867);
            int i16 = i12 & 14;
            int i17 = i12 & 112;
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(c25151qM6556k) | (i16 == 4) | (i17 == 32);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A5 == c26305a) {
                i13 = i17;
                c25151q = c25151qM6556k;
                i14 = 32;
                interfaceC25623t0 = interfaceC25623t2;
                z10 = false;
                C15376H0 c15376h0 = new C15376H0(c25151q, interfaceC25623t1, onDismiss, interfaceC21222a, interfaceC25623t0, null);
                c25613qMo31819i.mo31830t(c15376h0);
                objMo31795A5 = c15376h0;
            } else {
                i13 = i17;
                c25151q = c25151qM6556k;
                interfaceC25623t0 = interfaceC25623t2;
                i14 = 32;
                z10 = false;
            }
            c25613qMo31819i.m31917Y(z10);
            C25555V.m31754g(objM31288b, (InterfaceC21237p) objMo31795A5, c25613qMo31819i);
            Unit unit = Unit.f64582a;
            c25613qMo31819i.mo31810P(-394010916);
            boolean zMo31809O3 = c25613qMo31819i.mo31809O(c25151q);
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            if (zMo31809O3 || objMo31795A6 == c26305a) {
                objMo31795A6 = new C15378I0(c25151q, null);
                c25613qMo31819i.mo31830t(objMo31795A6);
            }
            c25613qMo31819i.m31917Y(z10);
            C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A6, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-394006818);
            boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC4052G) | c25613qMo31819i.mo31809O(c25151q) | (i16 == 4 ? true : z10) | (i13 == i14 ? true : z10);
            Object objMo31795A7 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A7 == c26305a) {
                final C25151Q c25151q2 = c25151q;
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: com.apple.android.music.ui.modal.F0
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        C4101g.m6221c(interfaceC4052G, null, null, new C15386M0(c25151q2, zBooleanValue, onDismiss, interfaceC21222a, interfaceC25623t0, null), 3);
                        return Unit.f64582a;
                    }
                };
                c25151q = c25151q2;
                c25613qMo31819i.mo31830t(interfaceC21233l);
                objMo31795A7 = interfaceC21233l;
            }
            InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A7;
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.mo31810P(-394000580);
            boolean zMo31809O4 = c25613qMo31819i.mo31809O(interfaceC21233l2);
            Object objMo31795A8 = c25613qMo31819i.mo31795A();
            if (zMo31809O4 || objMo31795A8 == c26305a) {
                objMo31795A8 = new C0100f(interfaceC21233l2, 10);
                c25613qMo31819i.mo31830t(objMo31795A8);
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A8;
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.mo31810P(-393998499);
            boolean zMo31809O5 = c25613qMo31819i.mo31809O(interfaceC21233l2);
            Object objMo31795A9 = c25613qMo31819i.mo31795A();
            if (zMo31809O5 || objMo31795A9 == c26305a) {
                objMo31795A9 = new C0278A(interfaceC21233l2, 7);
                c25613qMo31819i.mo31830t(objMo31795A9);
            }
            c25613qMo31819i.m31917Y(z10);
            C5707j.m8286a(interfaceC21222a2, new C5684H(false, false, null, false, false, 39), C1853i.m3073c(-1772340020, true, new C15384L0(interfaceC21222a2, c25151q, j11, c1852h, f11, (InterfaceC21222a) objMo31795A9), c25613qMo31819i), c25613qMo31819i, C13449BR.textColorOverride);
            j12 = j11;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.ui.modal.G0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    C1151k0.m1880c(onDismiss, interfaceC21222a, j12, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final float m1881d(long j10, long j11) {
        return Math.min(Float.intBitsToFloat((int) (j11 >> 32)) / Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)) / Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    /* JADX INFO: renamed from: e */
    public static boolean m1882e(Bundle bundle, Bundle bundle2) {
        if (bundle == bundle2) {
            return true;
        }
        if (bundle == null) {
            bundle2.getClass();
            return bundle2.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1;
        }
        if (bundle2 == null) {
            return bundle.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1;
        }
        bundle2.getClass();
        return bundle.getInt("android.media.browse.extra.PAGE", -1) == bundle2.getInt("android.media.browse.extra.PAGE", -1) && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1);
    }

    /* JADX INFO: renamed from: f */
    public static final C1122S m1883f(AbstractC23547H abstractC23547H, InterfaceC1146i interfaceC1146i, int i10) {
        if (interfaceC1146i == null || C24724l.m30719f(interfaceC1146i)) {
            return null;
        }
        int size = interfaceC1146i.mo1230n().size() + i10;
        if (interfaceC1146i.mo1216A()) {
            List<InterfaceC23572d0> listSubList = abstractC23547H.mo25158y().subList(i10, size);
            InterfaceC1150k interfaceC1150kMo1223d = interfaceC1146i.mo1223d();
            return new C1122S(interfaceC1146i, listSubList, m1883f(abstractC23547H, interfaceC1150kMo1223d instanceof InterfaceC1146i ? (InterfaceC1146i) interfaceC1150kMo1223d : null, size));
        }
        if (size != abstractC23547H.mo25158y().size()) {
            C18789h.m24939o(interfaceC1146i);
        }
        return new C1122S(interfaceC1146i, abstractC23547H.mo25158y().subList(i10, abstractC23547H.mo25158y().size()), null);
    }

    /* JADX INFO: renamed from: g */
    public static final List m1884g(InterfaceC1146i interfaceC1146i) {
        List<InterfaceC1143g0> parameters;
        Object next;
        InterfaceC23563Y interfaceC23563YMo1227i;
        C19981l.m26525g(interfaceC1146i, "<this>");
        List<InterfaceC1143g0> listMo1230n = interfaceC1146i.mo1230n();
        C19981l.m26524f(listMo1230n, "getDeclaredTypeParameters(...)");
        if (!interfaceC1146i.mo1216A() && !(interfaceC1146i.mo1223d() instanceof InterfaceC1130a)) {
            return listMo1230n;
        }
        int i10 = C19955d.f64569a;
        C19953b c19953b = C19953b.f64568a;
        List listM2521M = C1471t.m2521M(new C1457f(new C1456e(new C1474w(C1471t.m2509A(C1467p.m2508x(c19953b, interfaceC1146i), 1), C1145h0.f3445a), true, C1147i0.f3446a), C1149j0.f3447a, C1470s.f4524a));
        Iterator it = C1471t.m2509A(C1467p.m2508x(c19953b, interfaceC1146i), 1).iterator();
        do {
            parameters = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof InterfaceC1138e));
        InterfaceC1138e interfaceC1138e = (InterfaceC1138e) next;
        if (interfaceC1138e != null && (interfaceC23563YMo1227i = interfaceC1138e.mo1227i()) != null) {
            parameters = interfaceC23563YMo1227i.getParameters();
        }
        if (parameters == null) {
            parameters = C10085x.f36819a;
        }
        if (listM2521M.isEmpty() && parameters.isEmpty()) {
            List<InterfaceC1143g0> listMo1230n2 = interfaceC1146i.mo1230n();
            C19981l.m26524f(listMo1230n2, "getDeclaredTypeParameters(...)");
            return listMo1230n2;
        }
        ArrayList<InterfaceC1143g0> arrayListM14465u0 = C10083v.m14465u0(parameters, listM2521M);
        ArrayList arrayList = new ArrayList(C10077p.m14397A(arrayListM14465u0, 10));
        for (InterfaceC1143g0 interfaceC1143g0 : arrayListM14465u0) {
            C19981l.m26522d(interfaceC1143g0);
            arrayList.add(new C1134c(interfaceC1143g0, interfaceC1146i, listMo1230n.size()));
        }
        return C10083v.m14465u0(arrayList, listMo1230n);
    }

    /* JADX INFO: renamed from: h */
    public static final String m1885h(InterfaceC20506Z interfaceC20506Z) {
        Object objMo27064d = interfaceC20506Z.mo27064d();
        InterfaceC6570o interfaceC6570o = objMo27064d instanceof InterfaceC6570o ? (InterfaceC6570o) objMo27064d : null;
        if (interfaceC6570o != null) {
            return interfaceC6570o.m8873a();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static final C23394m m1886i(final boolean z10, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n) {
        float f10 = C23383b.f78086a;
        float f11 = C23383b.f78087b;
        if (C4292f.m6471a(f10, 0) <= 0) {
            throw new IllegalArgumentException("The refresh trigger must be greater than zero!");
        }
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            C25549S c25549s = C25555V.f87862a;
            Object c25579e1 = new C25579e1(interfaceC25604n.mo31826p());
            interfaceC25604n.mo31830t(c25579e1);
            objMo31795A = c25579e1;
        }
        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A;
        InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(interfaceC21222a, interfaceC25604n);
        final C19961C c19961c = new C19961C();
        final C19961C c19961c2 = new C19961C();
        InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h);
        c19961c.f64584a = interfaceC4289c.mo6312A1(f10);
        c19961c2.f64584a = interfaceC4289c.mo6312A1(f11);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC4052G);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A2 == obj) {
            objMo31795A2 = new C23394m(interfaceC4052G, interfaceC25623t0M1095j, c19961c2.f64584a, c19961c.f64584a);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        final C23394m c23394m = (C23394m) objMo31795A2;
        boolean zMo31797C = interfaceC25604n.mo31797C(c23394m) | interfaceC25604n.mo31813c(z10) | interfaceC25604n.mo31814d(c19961c.f64584a) | interfaceC25604n.mo31814d(c19961c2.f64584a);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A3 == obj) {
            objMo31795A3 = new InterfaceC21222a() { // from class: u0.n
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    C23394m c23394m2 = c23394m;
                    boolean zM29689b = c23394m2.m29689b();
                    InterfaceC4052G interfaceC4052G2 = c23394m2.f78124a;
                    C25641z0 c25641z0 = c23394m2.f78131h;
                    boolean z11 = z10;
                    if (zM29689b != z11) {
                        c23394m2.f78127d.setValue(Boolean.valueOf(z11));
                        c23394m2.f78129f.mo31896o(0.0f);
                        C4101g.m6221c(interfaceC4052G2, null, null, new C23393l(c23394m2, z11 ? c25641z0.mo31756a() : 0.0f, null), 3);
                    }
                    c23394m2.f78130g.mo31896o(c19961c.f64584a);
                    float f12 = c19961c2.f64584a;
                    if (c25641z0.mo31756a() != f12) {
                        c25641z0.mo31896o(f12);
                        if (c23394m2.m29689b()) {
                            C4101g.m6221c(interfaceC4052G2, null, null, new C23393l(c23394m2, f12, null), 3);
                        }
                    }
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        C25549S c25549s2 = C25555V.f87862a;
        interfaceC25604n.mo31798D((InterfaceC21222a) objMo31795A3);
        return c23394m;
    }

    /* JADX INFO: renamed from: j */
    public static final C23170k m1887j(InterfaceC20626a interfaceC20626a) {
        Integer num;
        C19981l.m26525g(interfaceC20626a, "<this>");
        String title = interfaceC20626a.getTitle();
        Integer numValueOf = null;
        InterfaceC20649x interfaceC20649x = interfaceC20626a instanceof InterfaceC20649x ? (InterfaceC20649x) interfaceC20626a : null;
        String subtitle = interfaceC20649x != null ? interfaceC20649x.getSubtitle() : null;
        InterfaceC20648w interfaceC20648w = interfaceC20626a instanceof InterfaceC20648w ? (InterfaceC20648w) interfaceC20626a : null;
        String caption = interfaceC20648w != null ? interfaceC20648w.getCaption() : null;
        String artworkUrl = interfaceC20626a.getArtworkUrl();
        C20640o c20640o = interfaceC20626a instanceof C20640o ? (C20640o) interfaceC20626a : null;
        Integer numValueOf2 = (c20640o == null || (num = c20640o.f67059h) == null) ? null : Integer.valueOf(num.intValue() + 1);
        boolean z10 = interfaceC20626a instanceof C20609F;
        C20609F c20609f = z10 ? (C20609F) interfaceC20626a : null;
        if (c20609f != null) {
            Integer num2 = c20609f.f66873h;
            if (num2 != null && num2.intValue() == 1) {
                numValueOf = Integer.valueOf(R.drawable.library_pins_play);
            } else if (num2 != null && num2.intValue() == 2) {
                numValueOf = Integer.valueOf(R.drawable.library_pins_shuffle);
            }
        }
        return new C23170k(title, subtitle, caption, artworkUrl, numValueOf2, numValueOf, interfaceC20626a.isExplicit(), z10 && ((C20609F) interfaceC20626a).f66869d.getContentType() == 6, C21578I.m28283c(interfaceC20626a.mo27167a()));
    }

    /* JADX INFO: renamed from: k */
    public static final ArrayList m1888k(int i10, List list) {
        List listM14420G0 = C10083v.m14420G0(list, i10);
        ArrayList arrayList = new ArrayList(C10077p.m14397A(listM14420G0, 10));
        Iterator it = listM14420G0.iterator();
        while (it.hasNext()) {
            arrayList.add(m1887j((InterfaceC20626a) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public static String m1889l(AbstractC2876K abstractC2876K) {
        StringBuilder sb2 = new StringBuilder(abstractC2876K.mo4718f());
        for (int i10 = 0; i10 < abstractC2876K.mo4718f(); i10++) {
            byte bMo4716d = abstractC2876K.mo4716d(i10);
            if (bMo4716d == 34) {
                sb2.append("\\\"");
            } else if (bMo4716d == 39) {
                sb2.append("\\'");
            } else if (bMo4716d != 92) {
                switch (bMo4716d) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bMo4716d < 32 || bMo4716d > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo4716d >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo4716d >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo4716d & 7) + 48));
                        } else {
                            sb2.append((char) bMo4716d);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ AbstractMap.SimpleImmutableEntry m1890m(EnumC17038P2 enumC17038P2, EnumC5177M3 enumC5177M3) {
        Objects.requireNonNull(enumC17038P2);
        Objects.requireNonNull(enumC5177M3);
        return new AbstractMap.SimpleImmutableEntry(enumC17038P2, enumC5177M3);
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f3448a) {
            case 4:
                return Boolean.valueOf(((InterfaceC17089W5) C17096X5.f55101b.get()).mo21375a());
            default:
                return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20937m());
        }
    }
}
