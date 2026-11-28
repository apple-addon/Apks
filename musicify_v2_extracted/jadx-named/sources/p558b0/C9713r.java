package p558b0;

import ai.InterfaceC8527d;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p048C4.C0558f;
import p064Ck.C0706o;
import p116F7.C1340w;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2081U0;
import p212K.C3018i1;
import p212K.C3039p1;
import p293O.C4271z1;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p438V0.C6997i0;
import p649g1.C18625e;
import p723k0.C19635e;
import p723k0.InterfaceC19634d;
import p740l0.InterfaceC20089o;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p808p1.InterfaceC21442e1;
import p920w0.C23870A5;
import p921w1.C24281v;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: renamed from: b0.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9713r {
    @InterfaceC8527d
    /* JADX INFO: renamed from: a */
    public static final void m14035a(final C19635e c19635e, final InterfaceC4280i interfaceC4280i, final boolean z10, final C25665X c25665x, final C9638T0 c9638t0, final InterfaceC4709k interfaceC4709k, final C6997i0 c6997i0, final C23870A5 c23870a5, final int i10, final char c10, InterfaceC25604n interfaceC25604n, final int i11) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-817513499);
        int i12 = i11 | (c25613qMo31819i.mo31809O(c19635e) ? 4 : 2) | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16) | (c25613qMo31819i.mo31813c(z10) ? 256 : 128) | (c25613qMo31819i.mo31809O(null) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31809O(c25665x) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31809O(c9638t0) ? 1048576 : 524288) | (c25613qMo31819i.mo31809O(null) ? 8388608 : 4194304) | (c25613qMo31819i.mo31797C(null) ? 67108864 : 33554432) | (c25613qMo31819i.mo31809O(interfaceC4709k) ? 536870912 : 268435456);
        int i13 = (c25613qMo31819i.mo31809O(c6997i0) ? 4 : 2) | (c25613qMo31819i.mo31809O(c23870a5) ? 32 : 16) | (c25613qMo31819i.mo31815e(i10) ? 256 : 128) | (c25613qMo31819i.m31910R(c10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if (c25613qMo31819i.mo31829s(i12 & 1, ((306782355 & i12) == 306782354 && (i13 & 1171) == 1170) ? false : true)) {
            m14036b(c19635e, interfaceC4280i, z10, c25665x, c9638t0, interfaceC4709k, c6997i0, c23870a5, i10, c10, C3018i1.m4849b(c25613qMo31819i), c25613qMo31819i, (i12 & 1879048192) | (i12 & 14) | 3072 | (i12 & 112) | (i12 & 896) | (57344 & i12) | (458752 & i12) | (3670016 & i12) | (29360128 & i12) | (234881024 & i12), i13 & 8190);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(interfaceC4280i, z10, c25665x, c9638t0, interfaceC4709k, c6997i0, c23870a5, i10, c10, i11) { // from class: b0.j

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC4280i f35066b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f35067c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C25665X f35068d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C9638T0 f35069e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC4709k f35070f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C6997i0 f35071g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ C23870A5 f35072h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f35073j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ char f35074k;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C6997i0 c6997i1 = this.f35071g;
                    int i14 = this.f35073j;
                    char c11 = this.f35074k;
                    C9713r.m14035a(this.f35065a, this.f35066b, this.f35067c, this.f35068d, this.f35069e, this.f35070f, c6997i1, this.f35072h, i14, c11, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final void m14036b(final C19635e c19635e, final InterfaceC4280i interfaceC4280i, final boolean z10, final C25665X c25665x, final C9638T0 c9638t0, final InterfaceC4709k interfaceC4709k, final C6997i0 c6997i0, final C23870A5 c23870a5, final int i10, final char c10, final C3039p1 c3039p1, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        int i13;
        boolean z11;
        C25665X c25665x2;
        int i14;
        char c11;
        C25613q c25613q;
        boolean zBooleanValue;
        Object obj;
        boolean z12;
        Object obj2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1568790509);
        if ((i11 & 6) == 0) {
            i13 = (c25613qMo31819i.mo31809O(c19635e) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            z11 = z10;
            i13 |= c25613qMo31819i.mo31813c(z11) ? 256 : 128;
        } else {
            z11 = z10;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c25613qMo31819i.mo31813c(false) ? 2048 : 1024;
        }
        int i15 = i11 & 24576;
        int i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
        if (i15 == 0) {
            i13 |= c25613qMo31819i.mo31809O(null) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            c25665x2 = c25665x;
            i13 |= c25613qMo31819i.mo31809O(c25665x2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            c25665x2 = c25665x;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= c25613qMo31819i.mo31809O(c9638t0) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= c25613qMo31819i.mo31809O(null) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= c25613qMo31819i.mo31797C(null) ? 67108864 : 33554432;
        }
        if ((i11 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i13 |= c25613qMo31819i.mo31809O(interfaceC4709k) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i14 = i12 | (c25613qMo31819i.mo31809O(c6997i0) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= (i12 & 64) == 0 ? c25613qMo31819i.mo31809O(c23870a5) : c25613qMo31819i.mo31797C(c23870a5) ? 32 : 16;
        }
        if ((i12 & C13449BR.showDescription) == 0) {
            i14 |= c25613qMo31819i.mo31815e(i10) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            c11 = c10;
            i14 |= c25613qMo31819i.m31910R(c11) ? 2048 : 1024;
        } else {
            c11 = c10;
        }
        if ((i12 & 24576) == 0) {
            if (c25613qMo31819i.mo31809O(c3039p1)) {
                i16 = 16384;
            }
            i14 |= i16;
        }
        int i17 = i14;
        if (c25613qMo31819i.mo31829s(i13 & 1, ((i13 & 306783379) == 306783378 && (i17 & 9363) == 9362) ? false : true)) {
            c25613qMo31819i.m31941z0();
            if ((i11 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            final InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(Character.valueOf(c11), c25613qMo31819i);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C9679f1(interfaceC25623t0M1095j);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final C9679f1 c9679f1 = (C9679f1) objMo31795A;
            boolean zMo31797C = c25613qMo31819i.mo31797C(c9679f1);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C9701n(c9679f1, null);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            C25555V.m31754g(c9679f1, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            if (i10 == 1) {
                c25613qMo31819i.mo31810P(74207180);
                Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
                C0706o c0706o = C9716s.f35193a;
                boolean zMo31809O = c25613qMo31819i.mo31809O(context) | c25613qMo31819i.mo31809O(c0706o);
                Object objMo31795A3 = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A3 == c26305a) {
                    objMo31795A3 = (InterfaceC9671d0) c0706o.invoke(context);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                InterfaceC9671d0 interfaceC9671d0 = (InterfaceC9671d0) objMo31795A3;
                boolean zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC9671d0);
                Object objMo31795A4 = c25613qMo31819i.mo31795A();
                if (zMo31809O2 || objMo31795A4 == c26305a) {
                    objMo31795A4 = C0558f.m1093h(Boolean.valueOf(interfaceC9671d0.mo14019a()));
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A4;
                boolean zMo31809O3 = c25613qMo31819i.mo31809O(interfaceC9671d0);
                Object objMo31795A5 = c25613qMo31819i.mo31795A();
                if (zMo31809O3 || objMo31795A5 == c26305a) {
                    C9722u c9722u = new C9722u(interfaceC9671d0, interfaceC25623t0, Handler.createAsync(Looper.getMainLooper()));
                    c25613qMo31819i.mo31830t(c9722u);
                    objMo31795A5 = c9722u;
                }
                C9722u c9722u2 = (C9722u) objMo31795A5;
                boolean zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC9671d0) | c25613qMo31819i.mo31797C(c9722u2);
                Object objMo31795A6 = c25613qMo31819i.mo31795A();
                if (zMo31797C2 || objMo31795A6 == c26305a) {
                    objMo31795A6 = new C4271z1(interfaceC9671d0, 4, c9722u2);
                    c25613qMo31819i.mo31830t(objMo31795A6);
                }
                C25555V.m31748a(interfaceC9671d0, c9722u2, (InterfaceC21233l) objMo31795A6, c25613qMo31819i);
                zBooleanValue = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-1994543479);
                c25613qMo31819i.m31917Y(false);
                zBooleanValue = false;
            }
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            boolean zMo31813c = c25613qMo31819i.mo31813c(zBooleanValue) | c25613qMo31819i.mo31797C(c9679f1);
            Object objMo31795A7 = c25613qMo31819i.mo31795A();
            if (zMo31813c || objMo31795A7 == c26305a) {
                obj = null;
                objMo31795A7 = new C9704o(zBooleanValue, c9679f1, null);
                c25613qMo31819i.mo31830t(objMo31795A7);
            } else {
                obj = null;
            }
            C25555V.m31754g(boolValueOf, (InterfaceC21237p) objMo31795A7, c25613qMo31819i);
            boolean z13 = (((i17 & 896) ^ C13449BR.showDescription) > 256 && c25613qMo31819i.mo31815e(i10)) || (i17 & C13449BR.showDescription) == 256;
            Object objMo31795A8 = c25613qMo31819i.mo31795A();
            if (z13 || objMo31795A8 == c26305a) {
                z12 = true;
                if (i10 == 1) {
                    obj2 = c9679f1.f35034c;
                } else {
                    obj2 = i10 == 2 ? new InterfaceC20089o() { // from class: b0.k
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p740l0.InterfaceC20089o
                        /* JADX INFO: renamed from: a */
                        public final int mo14018a(int i18, int i19) {
                            return ((Character) interfaceC25623t0M1095j.getValue()).charValue();
                        }
                    } : obj;
                }
                c25613qMo31819i.mo31830t(obj2);
                objMo31795A8 = obj2;
            } else {
                z12 = true;
            }
            final InterfaceC20089o interfaceC20089o = (InterfaceC20089o) objMo31795A8;
            Object objMo31795A9 = c25613qMo31819i.mo31795A();
            if (objMo31795A9 == c26305a) {
                objMo31795A9 = new C2081U0(2);
                c25613qMo31819i.mo31830t(objMo31795A9);
            }
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280i, false, (InterfaceC21233l) objMo31795A9);
            Object objMo31795A10 = c25613qMo31819i.mo31795A();
            if (objMo31795A10 == c26305a) {
                objMo31795A10 = C9707p.f35160a;
                c25613qMo31819i.mo31830t(objMo31795A10);
            }
            final InterfaceC4280i interfaceC4280iMo6436d1 = C18625e.m24760b(interfaceC4280iM30493b, (InterfaceC21233l) objMo31795A10).mo6436d1(zBooleanValue ? c9679f1.f35035d : InterfaceC4280i.a.f14547a);
            c25613q = c25613qMo31819i;
            final boolean z14 = zBooleanValue;
            final C25665X c25665x3 = c25665x2;
            final boolean z15 = z11;
            m14037c(C1853i.m3073c(135148049, z12, new InterfaceC21237p() { // from class: b0.l
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj3, Object obj4) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        C9608J.m13973c(c19635e, interfaceC4280iMo6436d1, z15, z14 ? c9679f1.f35033b : null, c25665x3, c9638t0, InterfaceC19634d.c.f63349b, interfaceC4709k, c6997i0, interfaceC20089o, c23870a5, c3039p1, true, interfaceC25604n2, 100663296, 1572864, C16311C.ROLE_FLAG_EASY_TO_READ);
                    } else {
                        interfaceC25604n2.mo31803I();
                    }
                    return Unit.f64582a;
                }
            }, c25613q), c25613q, 6);
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.m
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    int iM16738m2 = C13017o.m16738m(i12);
                    C6997i0 c6997i1 = c6997i0;
                    char c12 = c10;
                    C3039p1 c3039p2 = c3039p1;
                    C9713r.m14036b(c19635e, interfaceC4280i, z10, c25665x, c9638t0, interfaceC4709k, c6997i1, c23870a5, i10, c12, c3039p2, (InterfaceC25604n) obj3, iM16738m, iM16738m2);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m14037c(C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1141174275);
        if (c25613qMo31819i.mo31829s(i10 & 1, (i10 & 3) != 2)) {
            C25519E1 c25519e1 = C21471o0.f69660q;
            InterfaceC21442e1 interfaceC21442e1 = (InterfaceC21442e1) c25613qMo31819i.mo31835y(c25519e1);
            boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC21442e1);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C9710q(interfaceC21442e1);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C25520F.m31681a(c25519e1.mo31680b((C9710q) objMo31795A), c1852h, c25613qMo31819i, 56);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C1340w(i10, 3, c1852h);
        }
    }
}
