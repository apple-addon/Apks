package p242la;

import E1.M;
import G5.d;
import G5.e;
import G5.f;
import Gj.A;
import I.W;
import I.e1;
import J3.C1366x;
import K.C1565w;
import O0.c;
import O0.h;
import O0.i;
import O1.q;
import Rb.C1872a;
import Rb.I;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2093u;
import S.C2099x;
import S.C2103z;
import S.D0;
import S.O0;
import S.Y0;
import Sb.F0;
import Sb.O1;
import Sb.R2;
import Sb.V1;
import Sb.V2;
import V0.C2558y;
import V0.L;
import V0.a0;
import V0.d0;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p020ai.n;
import p042bi.x;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p268mh.C5511h;
import p268mh.C5525w;
import p268mh.InterfaceC5519p;
import p268mh.z;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j2 f63742a = new j2(18);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j2 f63743b = new j2(16);

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f63744a;

        static {
            int[] iArr = new int[i2.values().length];
            try {
                iArr[i2.Portrait.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i2.Landscape.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f63744a = iArr;
        }
    }

    public static final void a(long j10, C5382v0 c5382v0, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final long j11 = j10;
        final C5382v0 c5382v1 = c5382v0;
        C6994q c6994qI = interfaceC6988n.i(-632925257);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c6994qI.f(j11) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(c5382v1) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            long jB = C2558y.b(C2558y.f23307e, 0.15f);
            long jB2 = C2558y.b(j11, 0.15f);
            i.a aVar = i.a.f14365a;
            i iVarE = C2062f1.e(aVar, 1.0f);
            C2047a1 c2047a1A = Y0.a(C2057e.f18735e, c.a.f14349k, c6994qI, 54);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(1744394977);
            int i12 = i11 & 112;
            boolean z10 = i12 == 32;
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z10 || objA == c0912a) {
                objA = new d(c5382v1, 7);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            String strS = q.s(c6994qI, R.string.ax_artist_information_button);
            float f10 = g2.f63972a;
            int i13 = (i11 << 9) & 7168;
            int i14 = i13 | 196656;
            C5376t0.a((p308oi.a) objA, R.drawable.artist_headerbutton_info, strS, j11, jB, f10, null, c5382v1.l, c6994qI, i14, 64);
            float f11 = g2.f63974c;
            M.c(C2062f1.s(aVar, f11), c6994qI);
            c6994qI.P(1744410625);
            boolean z11 = i12 == 32;
            Object objA2 = c6994qI.A();
            if (z11 || objA2 == c0912a) {
                objA2 = new e(c5382v0, 8);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            C5376t0.a((p308oi.a) objA2, R.drawable.artist_headerbutton_play, q.s(c6994qI, R.string.play_button), j10, jB2, g2.f63973b, null, false, c6994qI, i14, 192);
            M.c(C2062f1.s(aVar, f11), c6994qI);
            c6994qI.P(1744424261);
            boolean z12 = i12 == 32;
            Object objA3 = c6994qI.A();
            if (z12 || objA3 == c0912a) {
                c5382v1 = c5382v0;
                objA3 = new f(c5382v1, 10);
                c6994qI.t(objA3);
            } else {
                c5382v1 = c5382v0;
            }
            p308oi.a aVar3 = (p308oi.a) objA3;
            c6994qI.Y(false);
            boolean z13 = c5382v1.f64202k;
            int i15 = z13 ? R.drawable.ic_navbar_favorite_selected : R.drawable.ic_navbar_favorite;
            String strC = z13 ? W.c(c6994qI, -1757230214, R.string.undo_favorite_button, c6994qI, false) : W.c(c6994qI, -1757148033, R.string.favorite_button, c6994qI, false);
            int i16 = i15;
            j11 = j10;
            C5376t0.a(aVar3, i16, strC, j11, jB, f10, null, c5382v1.f64203m, c6994qI, i13 | 196608, 64);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: la.J0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM = o.m(i10 | 1);
                    T0.a(j11, c5382v1, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final C5382v0 c5382v0, final i2 i2Var, i.a aVar, final float f10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        i2 i2Var2;
        float f11;
        String str;
        final i.a aVar2;
        C6994q c6994qI = interfaceC6988n.i(839545906);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(c5382v0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i2Var2 = i2Var;
            i11 |= c6994qI.O(i2Var2) ? 32 : 16;
        } else {
            i2Var2 = i2Var;
        }
        int i12 = i11 | BR.showDescription;
        if ((i10 & 3072) == 0) {
            f11 = f10;
            i12 |= c6994qI.d(f11) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            f11 = f10;
        }
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
        } else {
            i.a aVar3 = i.a.f14365a;
            String str2 = c5382v0.f64193b;
            boolean z10 = ((str2 == null || A.Q(str2)) && ((str = c5382v0.f64195d) == null || A.Q(str))) ? false : true;
            c6994qI.P(302345740);
            long jA = z10 ? C1872a.a(0L, c6994qI, 1) : C2558y.f23310h;
            c6994qI.Y(false);
            i iVarV = C2062f1.v(C2062f1.e(aVar3, 1.0f), c.a.f14348j, 2);
            c6994qI.P(302380345);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new e1(7);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            i iVarA = L.a(iVarV, (l) objA);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarA, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            int i13 = i12 & 14;
            int i14 = i12 << 3;
            c(c5382v0, jA, i2Var2, C2062f1.e(C1565w.b(aVar3, jA, a0.f23213a), 1.0f), f11, c6994qI, i13 | (i14 & 896) | (i14 & 57344));
            c6994qI.Y(true);
            aVar2 = aVar3;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: la.L0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    i.a aVar5 = aVar2;
                    float f12 = f10;
                    T0.b(c5382v0, i2Var, aVar5, f12, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final C5382v0 c5382v0, final long j10, final i2 i2Var, final i iVar, final float f10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        j2 j2Var;
        C6994q c6994qI = interfaceC6988n.i(-298290113);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(c5382v0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.f(j10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(i2Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(iVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.d(f10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            String str = c5382v0.f64193b;
            boolean z10 = str == null || A.Q(str);
            String str2 = c5382v0.f64195d;
            boolean z11 = str2 == null || A.Q(str2);
            if (z10 && z11) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: la.E0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i10 | 1);
                            i iVar2 = iVar;
                            float f11 = f10;
                            T0.c(c5382v0, j10, i2Var, iVar2, f11, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            int i12 = a.f63744a[i2Var.ordinal()];
            if (i12 == 1) {
                j2Var = f63742a;
            } else {
                if (i12 != 2) {
                    throw new n();
                }
                j2Var = f63743b;
            }
            C2093u.a(C2062f1.u(C2062f1.e(iVar, 1.0f), c.a.f14348j, true), null, H0.i.c(625120789, true, new S0(j2Var, f10, c5382v0, j10), c6994qI), c6994qI, 3072, 6);
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p() { // from class: la.K0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    i iVar2 = iVar;
                    float f11 = f10;
                    T0.c(c5382v0, j10, i2Var, iVar2, f11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(final C5382v0 c5382v0, i.a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        String str;
        final i.a aVar2;
        long j10;
        int i11;
        C6994q c6994qI = interfaceC6988n.i(1483248731);
        int i12 = i10 | (c6994qI.O(c5382v0) ? 4 : 2) | 48;
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
        } else {
            i.a aVar3 = i.a.f14365a;
            long jB = C1872a.b(c6994qI);
            String str2 = c5382v0.f64196e;
            boolean z10 = str2 == null || A.Q(str2);
            String str3 = c5382v0.f64193b;
            boolean z11 = str3 == null || A.Q(str3);
            C5525w c5525wM = Gj.f.m(c6994qI);
            i iVarE = C2062f1.e(aVar3, 1.0f);
            O0.e eVar = c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar2, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            i iVarA = C2086q.f18836a.a(C2062f1.e(aVar3, 1.0f), c.a.f14340b);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14351n, c6994qI, 48);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(iVarA, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar2, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            M.c(C2062f1.f(aVar3, K1.f63609a), c6994qI);
            c6994qI.P(-205565075);
            String str4 = c5382v0.f64204n;
            if (z11) {
                str = str4;
                aVar2 = aVar3;
                j10 = jB;
                i11 = 1;
            } else {
                i iVarF = Kf.f.f(C2062f1.n(aVar3, K1.f63610b), p003a0.h.f28635a);
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar, false);
                int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                J0 j0T3 = c6994qI.T();
                i iVarC3 = h.c(iVarF, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar4);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D2, cVar, c6994qI);
                H1.c(j0T3, eVar2, c6994qI);
                C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC3, dVar, c6994qI);
                str = str4;
                aVar2 = aVar3;
                j10 = jB;
                i11 = 1;
                F0.a(C2062f1.d(aVar3, 1.0f), 0.0f, c5382v0.f64193b, null, null, InterfaceC5453k.a.f64979a, null, null, 0, null, p411u1.c.a(c5382v0.f64197f, c6994qI, 0), null, null, c6994qI, 196614, 8, 7130);
                c6994qI = c6994qI;
                c6994qI.Y(true);
                M.c(C2062f1.f(aVar2, str != null ? K1.f63612d : K1.f63611c), c6994qI);
            }
            c6994qI.Y(false);
            c6994qI.P(-205536157);
            if (str != null) {
                C5376t0.c(null, str, c5525wM, c5382v0.f64205o, c6994qI, 0);
                M.c(C2062f1.f(aVar2, K1.f63613e), c6994qI);
            }
            c6994qI.Y(false);
            if (z10) {
                String str5 = c5382v0.f64198g;
                if (str5 == null || A.Q(str5)) {
                    c6994qI.P(-2075357056);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(-2075432975);
                    C5376t0.b(0, null, str5, c6994qI);
                    c6994qI.Y(false);
                }
            } else {
                c6994qI.P(-2076262504);
                i iVarH = C2062f1.h(C2062f1.s(aVar2, g2.f63975d), 0.0f, g2.f63976e, i11);
                InterfaceC5453k.a.e eVar3 = InterfaceC5453k.a.f64980b;
                C6994q c6994q = c6994qI;
                F0.a(iVarH, 3.0f, c5382v0.f64196e, p199j7.a.BOUNDED_BOX.a(), com.apple.android.music.common.coil.a.PNG.a(), eVar3, null, null, 0, null, null, null, null, c6994q, 221238, 0, 8128);
                c6994qI = c6994q;
                c6994qI.Y(false);
            }
            M.c(C2062f1.f(aVar2, K1.f63614f), c6994qI);
            a(j10, c5382v0, c6994qI, (i12 << 3) & 112);
            c6994qI.Y(true);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(aVar2, i10) { // from class: la.H0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i.a f63560b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    T0.d(this.f63559a, this.f63560b, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void e(final MediaEntity mediaEntity, final String str, final String str2, final boolean z10, final boolean z11, final String str3, final p308oi.a aVar, final p308oi.a aVar2, final p308oi.a aVar3, final p308oi.a aVar4, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        String str4;
        boolean z12;
        boolean z13;
        String str5;
        p308oi.a aVar5;
        p308oi.a aVar6;
        p308oi.a aVar7;
        p308oi.a aVar8;
        C6994q c6994qI = interfaceC6988n.i(-1284858221);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(mediaEntity) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(str) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            str4 = str2;
            i11 |= c6994qI.O(str4) ? 256 : 128;
        } else {
            str4 = str2;
        }
        if ((i10 & 3072) == 0) {
            z12 = z10;
            i11 |= c6994qI.c(z12) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            z12 = z10;
        }
        if ((i10 & 24576) == 0) {
            z13 = z11;
            i11 |= c6994qI.c(z13) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        } else {
            z13 = z11;
        }
        if ((196608 & i10) == 0) {
            str5 = str3;
            i11 |= c6994qI.O(str5) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            str5 = str3;
        }
        if ((1572864 & i10) == 0) {
            aVar5 = aVar;
            i11 |= c6994qI.C(aVar5) ? 1048576 : 524288;
        } else {
            aVar5 = aVar;
        }
        if ((12582912 & i10) == 0) {
            aVar6 = aVar2;
            i11 |= c6994qI.C(aVar6) ? 8388608 : 4194304;
        } else {
            aVar6 = aVar2;
        }
        if ((100663296 & i10) == 0) {
            aVar7 = aVar3;
            i11 |= c6994qI.C(aVar7) ? 67108864 : 33554432;
        } else {
            aVar7 = aVar3;
        }
        if ((805306368 & i10) == 0) {
            aVar8 = aVar4;
            i11 |= c6994qI.C(aVar8) ? 536870912 : 268435456;
        } else {
            aVar8 = aVar4;
        }
        if ((i11 & 306783379) == 306783378 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            d(new C5382v0(mediaEntity != null ? mediaEntity.getId() : null, str, null, null, str4, mediaEntity != null ? mediaEntity.getTitle() : null, aVar5, aVar6, aVar7, z12, mediaEntity != null && C5335f0.C(mediaEntity), z13, str5, aVar8, 12), null, c6994qI, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: la.F0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    a aVar9 = aVar3;
                    a aVar10 = aVar4;
                    T0.e(mediaEntity, str, str2, z10, z11, str3, aVar, aVar2, aVar9, aVar10, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void f(final C5525w c5525w, final float f10, final float f11, final float f12, final long j10, InterfaceC6988n interfaceC6988n, final int i10) {
        float f13;
        float f14;
        C5525w c5525w2;
        float fSqrt;
        long j11;
        C6994q c6994qI = interfaceC6988n.i(680306655);
        int i11 = i10 | (c6994qI.O(c5525w) ? 4 : 2) | (c6994qI.d(f10) ? 32 : 16) | (c6994qI.d(f11) ? 256 : 128) | (c6994qI.d(f12) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.f(j10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            f14 = f11;
            f13 = f12;
            j11 = j10;
            c5525w2 = c5525w;
        } else {
            if (!I.e(c6994qI)) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p(f10, f11, f12, j10, i10) { // from class: la.O0

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ float f63697b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ float f63698c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ float f63699d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ long f63700e;

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(1);
                            C5525w c5525w3 = this.f63696a;
                            float f15 = this.f63699d;
                            long j12 = this.f63700e;
                            T0.f(c5525w3, this.f63697b, this.f63698c, f15, j12, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            O1.c cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
            float f15 = ((Configuration) c6994qI.y(AndroidCompositionLocals_androidKt.f29971a)).screenHeightDp;
            float f16 = f10 * 2.0f;
            float fA1 = cVar.A1(f16);
            float fA2 = cVar.A1(f11);
            float f17 = C5365p0.f64118a;
            float f18 = fA1 * 0.4f;
            float f19 = (fA2 / 2.0f) / 2.0f;
            float f20 = (f18 * f18) - (f19 * f19);
            float fR1 = cVar.r1(f20 > 0.0f ? (float) Math.sqrt(f20) : 0.0f);
            O1.f fVar = new O1.f(((O1.f) o.k(new O1.f(f15), new O1.f(f12 + h2.f64001b))).f14397a - fR1);
            float f21 = 0;
            O1.f fVar2 = new O1.f(f21);
            if (fVar.compareTo(fVar2) < 0) {
                fVar = fVar2;
            }
            float f22 = fVar.f14397a;
            if (O1.f.a(f22, f21) <= 0) {
                S0 s0A1 = c6994qI.a0();
                if (s0A1 != null) {
                    s0A1.f85921d = new p(f10, f11, f12, j10, i10) { // from class: la.P0

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ float f63703b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ float f63704c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ float f63705d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ long f63706e;

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(1);
                            C5525w c5525w3 = this.f63702a;
                            float f23 = this.f63705d;
                            long j12 = this.f63706e;
                            T0.f(c5525w3, this.f63703b, this.f63704c, f23, j12, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            f13 = f12;
            f14 = f11;
            c5525w2 = c5525w;
            O1.f fVar3 = (O1.f) o.k(new O1.f(f13), new O1.f(f15));
            c6994qI.P(-1332417730);
            int i12 = i11 & 112;
            boolean zO = c6994qI.O(cVar) | (i12 == 32) | c6994qI.d(fR1) | c6994qI.d(f22);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                float fA3 = cVar.A1(f22);
                Pair[] pairArr = (Pair[]) h2.f64000a.toArray(new Pair[0]);
                objA = C5365p0.e((Pair[]) Arrays.copyOf(pairArr, pairArr.length), fA3 > 0.0f ? (-cVar.A1(fR1)) / fA3 : 0.0f, fA3 > 0.0f ? cVar.A1(f16) / fA3 : 0.0f);
                c6994qI.t(objA);
            }
            d0 d0Var = (d0) objA;
            c6994qI.Y(false);
            c6994qI.P(-1332361910);
            boolean zO2 = c6994qI.O(cVar);
            float f23 = fVar3.f14397a;
            boolean zD = zO2 | c6994qI.d(f23) | (i12 == 32) | ((i11 & 896) == 256);
            Object objA2 = c6994qI.A();
            if (zD || objA2 == c0912a) {
                List<Pair<Float, C2558y>> list = h2.f64000a;
                float fA4 = cVar.A1(f23);
                float fA5 = cVar.A1(f14);
                float fA6 = cVar.A1(f16);
                if (fA6 <= 0.0f) {
                    fSqrt = 0.0f;
                } else {
                    float f24 = (fA5 / 2.0f) / 2.0f;
                    fSqrt = ((float) Math.sqrt((f24 * f24) + (fA4 * fA4))) / fA6;
                }
                float f25 = C5365p0.f(fSqrt, list);
                List<Pair<Float, C2558y>> list2 = C5322b.f63858a;
                objA2 = C5365p0.g(cVar.A1(339.19998f * f25));
                c6994qI.t(objA2);
            }
            InterfaceC5519p interfaceC5519p = (InterfaceC5519p) objA2;
            c6994qI.Y(false);
            c6994qI.P(-1332334215);
            boolean z10 = (57344 & i11) == 16384;
            Object objA3 = c6994qI.A();
            if (z10 || objA3 == c0912a) {
                List<Pair<Float, C2558y>> list3 = C5322b.f63858a;
                j11 = j10;
                objA3 = C2558y.c(j11, C2558y.f23310h) ? x.f36258a : Bd.c.l(new z(C2558y.b(j11, 0.65f)));
                c6994qI.t(objA3);
            } else {
                j11 = j10;
            }
            List list4 = (List) objA3;
            c6994qI.Y(false);
            i iVarF = C2062f1.f(D0.c(C2062f1.e(i.a.f14365a, 1.0f), 0.0f, fR1, 1), f22);
            c6994qI.P(-1332309150);
            boolean zC = c6994qI.C(interfaceC5519p) | c6994qI.C(list4) | c6994qI.O(d0Var);
            Object objA4 = c6994qI.A();
            if (zC || objA4 == c0912a) {
                objA4 = new p221k8.I(interfaceC5519p, list4, d0Var, 1);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            C2076l.a(C5511h.b(iVarF, c5525w2, null, (l) objA4, 2), c6994qI, 0);
        }
        S0 s0A2 = c6994qI.a0();
        if (s0A2 != null) {
            final C5525w c5525w3 = c5525w2;
            final long j12 = j11;
            final float f26 = f14;
            final float f27 = f13;
            s0A2.f85921d = new p(f10, f26, f27, j12, i10) { // from class: la.Q0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ float f63715b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f63716c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f63717d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f63718e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    C5525w c5525w4 = this.f63714a;
                    float f28 = this.f63717d;
                    long j13 = this.f63718e;
                    T0.f(c5525w4, this.f63715b, this.f63716c, f28, j13, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void g(final float f10, final int i10, final MediaEntity mediaEntity, final String str, final i2 orientation, final m2 m2Var, InterfaceC6988n interfaceC6988n) {
        int i11;
        float f11;
        kotlin.jvm.internal.l.g(orientation, "orientation");
        C6994q c6994qI = interfaceC6988n.i(1379428401);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(mediaEntity) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(m2Var) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(orientation) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(str) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            f11 = f10;
            i11 |= c6994qI.d(f11) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        } else {
            f11 = f10;
        }
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            String id2 = mediaEntity != null ? mediaEntity.getId() : null;
            Attributes attributes = mediaEntity != null ? mediaEntity.getAttributes() : null;
            Map<String, Relationship> views = mediaEntity != null ? mediaEntity.getViews() : null;
            c6994qI.P(-59979471);
            boolean zO = ((i11 & 112) == 32) | c6994qI.O(id2) | c6994qI.O(attributes) | c6994qI.O(views) | ((i11 & 7168) == 2048);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                String title = null;
                String id3 = mediaEntity != null ? mediaEntity.getId() : null;
                if (mediaEntity != null) {
                    title = mediaEntity.getTitle();
                }
                C5382v0 c5382v0 = new C5382v0(id3, m2Var.f64076a, m2Var.f64077b, str, null, title, null, null, null, false, mediaEntity != null && C5335f0.C(mediaEntity), false, null, null, 30608);
                c6994qI.t(c5382v0);
                objA = c5382v0;
            }
            c6994qI.Y(false);
            b((C5382v0) objA, orientation, null, f11, c6994qI, (i11 >> 3) & 7280);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: la.I0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    m2 m2Var2 = m2Var;
                    String str2 = str;
                    T0.g(f10, iM, mediaEntity, str2, orientation, m2Var2, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void h(final C5525w c5525w, final C5382v0 c5382v0, final float f10, final i2 orientation, InterfaceC6988n interfaceC6988n, final int i10) {
        j2 j2Var;
        float f11;
        InterfaceC5563g.a.d dVar;
        i.a aVar;
        InterfaceC5563g.a.e eVar;
        kotlin.jvm.internal.l.g(orientation, "orientation");
        C6994q c6994qI = interfaceC6988n.i(1757355896);
        int i11 = i10 | (c6994qI.O(c5525w) ? 4 : 2) | (c6994qI.O(c5382v0) ? 32 : 16) | (c6994qI.d(f10) ? 256 : 128);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            String str = c5382v0.f64196e;
            boolean z10 = str == null || A.Q(str);
            long jB = C1872a.b(c6994qI);
            int[] iArr = a.f63744a;
            int i12 = iArr[orientation.ordinal()];
            if (i12 == 1) {
                j2Var = f63742a;
            } else {
                if (i12 != 2) {
                    throw new n();
                }
                j2Var = f63743b;
            }
            j2 j2Var2 = j2Var;
            int i13 = iArr[orientation.ordinal()];
            if (i13 == 1) {
                f11 = g2.f63977f + f10 + g2.f63973b;
            } else {
                if (i13 != 2) {
                    throw new n();
                }
                f11 = f10 - g2.f63979h;
            }
            O1.f fVar = new O1.f(f11);
            O1.f fVar2 = new O1.f(g2.f63980i);
            if (fVar.compareTo(fVar2) < 0) {
                fVar = fVar2;
            }
            i.a aVar2 = i.a.f14365a;
            i iVarF = C2062f1.f(C2062f1.e(aVar2, 1.0f), fVar.f14397a);
            C2103z c2103zA = C2099x.a(C2057e.f18734d, c.a.f14351n, c6994qI, 54);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarF, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar2, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar2, c6994qI);
            c6994qI.P(334748460);
            String str2 = c5382v0.f64204n;
            if (str2 != null) {
                aVar = aVar2;
                dVar = dVar2;
                eVar = eVar2;
                C5376t0.c(null, str2, c5525w, c5382v0.f64205o, c6994qI, (i11 << 6) & 896);
                M.c(C2062f1.f(aVar, j2Var2.f64027a), c6994qI);
            } else {
                dVar = dVar2;
                aVar = aVar2;
                eVar = eVar2;
            }
            c6994qI.Y(false);
            if (z10) {
                String str3 = c5382v0.f64198g;
                if (str3 == null || A.Q(str3)) {
                    c6994qI.P(1788691128);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(1788405711);
                    i iVarH = O0.h(aVar, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b, 0.0f, 2);
                    InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14343e, false);
                    int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T2 = c6994qI.T();
                    i iVarC2 = h.c(iVarH, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar3);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D, cVar, c6994qI);
                    H1.c(j0T2, eVar, c6994qI);
                    C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC2, dVar, c6994qI);
                    C5376t0.b(0, null, str3, c6994qI);
                    c6994qI.Y(true);
                    c6994qI.Y(false);
                }
            } else {
                c6994qI.P(1787623240);
                i iVarH2 = C2062f1.h(C2062f1.s(aVar, g2.f63975d), 0.0f, g2.f63976e, 1);
                InterfaceC5453k.a.e eVar3 = InterfaceC5453k.a.f64980b;
                F0.a(iVarH2, 3.0f, c5382v0.f64196e, p199j7.a.BOUNDED_BOX.a(), com.apple.android.music.common.coil.a.PNG.a(), eVar3, null, null, 0, null, null, null, null, c6994qI, 221238, 0, 8128);
                c6994qI = c6994qI;
                c6994qI.Y(false);
            }
            M.c(C2062f1.f(aVar, g2.f63978g), c6994qI);
            a(jB, c5382v0, c6994qI, i11 & 112);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(c5382v0, f10, orientation, i10) { // from class: la.G0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C5382v0 f63548b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f63549c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ i2 f63550d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(3073);
                    T0.h(this.f63547a, this.f63548b, this.f63549c, this.f63550d, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void i(C5382v0 c5382v0, final String str, final float f10, final float f11, final float f12, final C5525w c5525w, final R2 r10, final p308oi.a aVar, final l lVar, float f13, final Y0.e eVar, final Y0.e eVar2, final p308oi.a aVar2, final boolean z10, final InterfaceC5453k interfaceC5453k, final float f14, InterfaceC6988n interfaceC6988n, final int i10) {
        C5525w c5525w2;
        i iVarK;
        C5382v0 c5382v1;
        i.a aVar3;
        boolean z11;
        C6994q c6994q;
        int i11;
        float f15;
        int i12;
        boolean z12;
        float f16 = f13;
        C6994q c6994qI = interfaceC6988n.i(1174425074);
        int i13 = i10 | (c6994qI.O(c5382v0) ? 4 : 2) | (c6994qI.O(str) ? 32 : 16) | (c6994qI.d(f10) ? 256 : 128) | (c6994qI.d(f11) ? 2048 : 1024);
        boolean zD = c6994qI.d(f12);
        int i14 = C.ROLE_FLAG_EASY_TO_READ;
        int i15 = i13 | (zD ? 16384 : 8192);
        boolean zO = c6994qI.O(c5525w);
        int i16 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
        int i17 = i15 | (zO ? 131072 : 65536) | (c6994qI.O(r10) ? 1048576 : 524288) | (c6994qI.C(aVar) ? 8388608 : 4194304) | (c6994qI.C(lVar) ? 67108864 : 33554432) | (c6994qI.d(f16) ? 536870912 : 268435456);
        int i18 = 72 | (c6994qI.C(eVar) ? 4 : 2) | (c6994qI.C(eVar2) ? 32 : 16) | (c6994qI.C(aVar2) ? 256 : 128) | (c6994qI.c(z10) ? 2048 : 1024);
        if (c6994qI.O(interfaceC5453k)) {
            i14 = 16384;
        }
        int i19 = i18 | i14;
        if (c6994qI.d(f14)) {
            i16 = 131072;
        }
        int i20 = i19 | i16;
        if ((i17 & 306783379) == 306783378 && (74899 & i20) == 74898 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
            c5382v1 = c5382v0;
        } else {
            i.a aVar4 = i.a.f14365a;
            i iVarE = C2062f1.e(aVar4, 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar5 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar3 = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar3, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            i iVarF = C2062f1.f(C2062f1.e(aVar4, 1.0f), f10);
            c6994qI.P(145348081);
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z10) {
                c6994qI.P(145350721);
                boolean z13 = ((i20 & 14) == 4 || c6994qI.C(eVar)) | ((i20 & 896) == 256) | ((i20 & 112) == 32 || c6994qI.C(eVar2));
                Object objA = c6994qI.A();
                if (z13 || objA == c0912a) {
                    objA = new Ck.A(eVar, aVar2, eVar2, 1);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                c5525w2 = c5525w;
                iVarK = Gj.f.k(S0.l.b(aVar4, (l) objA), c5525w2, 0.0f, 6);
            } else {
                c5525w2 = c5525w;
                iVarK = aVar4;
            }
            c6994qI.Y(false);
            i iVarD1 = iVarF.d1(iVarK);
            if (str != null) {
                c6994qI.P(212076671);
                i iVarG = Kf.f.g(iVarD1);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14343e, false);
                int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                J0 j0T2 = c6994qI.T();
                i iVarC2 = h.c(iVarG, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar5);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D, cVar, c6994qI);
                H1.c(j0T2, eVar3, c6994qI);
                C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC2, dVar, c6994qI);
                f16 = f13;
                i iVarA = S.J0.a(C2062f1.f(aVar4, f16), 2.0f, true);
                c6994qI.P(1060367845);
                boolean z14 = (i20 & 458752) == 131072;
                Object objA2 = c6994qI.A();
                if (z14 || objA2 == c0912a) {
                    objA2 = new l() { // from class: la.M0
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            V0.M graphicsLayer = (V0.M) obj;
                            kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                            C5365p0.l(graphicsLayer, f14);
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                c5382v1 = c5382v0;
                aVar3 = aVar4;
                i11 = i20;
                f15 = 1.0f;
                V1.a(L.a(iVarA, (l) objA2), str, c5382v1.f64198g, c5382v1.f64192a, "EditorialHero", O1.PlainTexture, lVar, c6994qI, (i17 & 112) | 221184 | ((i17 >> 6) & 3670016), 0);
                i12 = 6;
                V2.a(r10, c5382v1.f64197f, interfaceC5453k, C2062f1.d(aVar3, 1.0f), aVar, c6994qI, ((i17 >> 18) & 14) | 3072 | ((i11 >> 6) & 896) | ((i17 >> 9) & 57344));
                c6994q = c6994qI;
                z12 = true;
                c6994q.Y(true);
                z11 = false;
                c6994q.Y(false);
            } else {
                c5382v1 = c5382v0;
                f16 = f13;
                aVar3 = aVar4;
                z11 = false;
                c6994q = c6994qI;
                i11 = i20;
                f15 = 1.0f;
                i12 = 6;
                z12 = true;
                c6994q.P(214946837);
                V2.a(r10, c5382v1.f64197f, interfaceC5453k, iVarD1, aVar, c6994q, ((i17 >> 18) & 14) | ((i11 >> 6) & 896) | ((i17 >> 9) & 57344));
                c6994q.Y(false);
            }
            c6994q.P(145501988);
            if (z10) {
                i iVarK2 = Gj.f.k(C2062f1.e(aVar3, f15), c5525w2, 0.0f, i12);
                Y0.i iVar = Y0.e.f26541y;
                int i21 = i17 >> 3;
                C5365p0.d(eVar2, f10, f11, f12, iVarK2, c6994q, ((i11 >> 3) & 14) | 8 | (i21 & 112) | (i21 & 896) | (i21 & 7168));
            }
            c6994q.Y(z11);
            c6994q.Y(z12);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            final C5382v0 c5382v2 = c5382v1;
            final float f17 = f16;
            s0A0.f85921d = new p(str, f10, f11, f12, c5525w, r10, aVar, lVar, f17, eVar, eVar2, aVar2, z10, interfaceC5453k, f14, i10) { // from class: la.N0

                /* JADX INFO: renamed from: H, reason: collision with root package name */
                public final /* synthetic */ boolean f63660H;

                /* JADX INFO: renamed from: L, reason: collision with root package name */
                public final /* synthetic */ InterfaceC5453k f63661L;

                /* JADX INFO: renamed from: M, reason: collision with root package name */
                public final /* synthetic */ float f63662M;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f63664b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f63665c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f63666d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ float f63667e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ C5525w f63668f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ R2 f63669g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ a f63670h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ l f63671j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ float f63672k;
                public final /* synthetic */ Y0.e l;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                public final /* synthetic */ Y0.e f63673x;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                public final /* synthetic */ a f63674y;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    C5525w c5525w3 = this.f63668f;
                    R2 r11 = this.f63669g;
                    InterfaceC5453k interfaceC5453k2 = this.f63661L;
                    float f18 = this.f63662M;
                    T0.i(this.f63663a, this.f63664b, this.f63665c, this.f63666d, this.f63667e, c5525w3, r11, this.f63670h, this.f63671j, this.f63672k, this.l, this.f63673x, this.f63674y, this.f63660H, interfaceC5453k2, f18, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
