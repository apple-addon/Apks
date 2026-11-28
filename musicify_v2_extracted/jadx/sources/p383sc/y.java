package p383sc;

import Ba.W;
import E1.M;
import F3.m;
import F9.k;
import Gj.A;
import H0.h;
import I.B0;
import J3.C1366x;
import K.A0;
import Kf.f;
import O0.i;
import O1.q;
import R1.e;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.Y0;
import S.z1;
import Sb.F0;
import T.a;
import V0.C2558y;
import Z0.c;
import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableString;
import android.widget.ImageView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p003a0.g;
import p027b3.j;
import p057cb.D;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p263mc.O;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p302oc.b;
import p308oi.p;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class y {
    public static final void a(final String str, i iVar, final int i10, InterfaceC6988n interfaceC6988n, final int i11) {
        final i modifier = iVar;
        l.g(modifier, "modifier");
        C6994q c6994qI = interfaceC6988n.i(2054919818);
        int i12 = i11 | (c6994qI.O(str) ? 4 : 2);
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.e(i10) ? 32 : 16;
        }
        int i13 = i12 | (c6994qI.O(modifier) ? 256 : 128);
        if ((i13 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c cVarA = p411u1.c.a(i10, c6994qI, (i13 >> 3) & 14);
            InterfaceC5453k.a.C0769a c0769a = InterfaceC5453k.a.f64979a;
            if (str == null || A.Q(str)) {
                c6994qI.P(-153695273);
                A0.a(cVarA, null, iVar, null, c0769a, 0.0f, null, c6994qI, 24632 | (i13 & 896), 104);
                modifier = iVar;
                c6994qI.Y(false);
            } else {
                c6994qI.P(-153506576);
                F0.a(modifier, 0.0f, str, null, null, c0769a, null, null, 0, null, cVarA, null, null, c6994qI, ((i13 >> 6) & 14) | 196608 | ((i13 << 6) & 896), 8, 7130);
                c6994qI.Y(false);
                modifier = iVar;
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: sc.x
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    int i14 = i10;
                    i iVar2 = modifier;
                    y.a(str, iVar2, i14, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0047  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:70:0x015a  */
    /* JADX WARN: Code duplicated, block: B:71:0x015e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0191  */
    /* JADX WARN: Code duplicated, block: B:75:0x0195  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:82:0x0209 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x0215  */
    /* JADX WARN: Code duplicated, block: B:87:0x021c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0254  */
    /* JADX WARN: Code duplicated, block: B:90:0x0258  */
    /* JADX WARN: Code duplicated, block: B:93:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:97:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public static final void b(String str, boolean z10, boolean z11, String str2, h hVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        String str3;
        int i13;
        boolean z12;
        int i14;
        int i15;
        int i16;
        String str4;
        int i17;
        int i18;
        boolean z13;
        q qVar;
        String str5;
        E.a aVar;
        InterfaceC5563g.a.c cVar;
        InterfaceC5563g.a.e eVar;
        InterfaceC5563g.a.b bVar;
        InterfaceC5563g.a.C0784a c0784a;
        InterfaceC5563g.a.d dVar;
        String str6;
        boolean z14;
        String str7;
        String str8;
        String str9;
        final String str10;
        final String str11;
        final boolean z15;
        final boolean z16;
        S0 s0A0;
        int i19;
        final h hVar2 = hVar;
        i.a aVar2 = i.a.f14365a;
        C6994q c6994qI = interfaceC6988n.i(-1610711315);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(aVar2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i20 = i11 & 2;
        if (i20 == 0) {
            if ((i10 & 48) == 0) {
                str3 = str;
                i12 |= c6994qI.O(str3) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & BR.showDescription) == 0) {
                    z12 = z10;
                    if (c6994qI.c(z12)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                i15 = i12 | 3072;
                i16 = i11 & 16;
                if (i16 != 0) {
                    if ((i10 & 24576) == 0) {
                        str4 = str2;
                        if (c6994qI.O(str4)) {
                            i17 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i17 = C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i15 |= i17;
                    }
                    if ((196608 & i10) == 0) {
                        if (c6994qI.C(hVar2)) {
                            i19 = 131072;
                        } else {
                            i19 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i15 |= i19;
                    }
                    i18 = i15;
                    if ((74899 & i18) == 74898 || !c6994qI.j()) {
                        if (i20 != 0) {
                            str3 = null;
                        }
                        if (i13 != 0) {
                            z13 = true;
                        } else {
                            z13 = z12;
                        }
                        if (i16 != 0) {
                            str4 = null;
                        }
                        qVar = (q) c6994qI.y(A.f75595a);
                        i iVarF = f.f(C2062f1.v(C2062f1.e(aVar2, 1.0f), null, 3), p003a0.h.a(b.f67342k));
                        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                        str5 = str3;
                        int iHashCode = Long.hashCode(c6994qI.f86140T);
                        J0 j0T = c6994qI.T();
                        i iVarC = O0.h.c(iVarF, c6994qI);
                        InterfaceC5563g.f66765I.getClass();
                        aVar = InterfaceC5563g.a.f66767b;
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        cVar = InterfaceC5563g.a.f66771f;
                        H1.c(interfaceC5434a0D, cVar, c6994qI);
                        eVar = InterfaceC5563g.a.f66770e;
                        H1.c(j0T, eVar, c6994qI);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        bVar = InterfaceC5563g.a.f66772g;
                        H1.a(c6994qI, numValueOf, bVar);
                        c0784a = InterfaceC5563g.a.f66773h;
                        H1.b(c6994qI, c0784a);
                        dVar = InterfaceC5563g.a.f66769d;
                        H1.c(iVarC, dVar, c6994qI);
                        str6 = str4;
                        z14 = z13;
                        e(R.drawable.appwidget_background, qVar.f75645d, C2086q.f18836a.b(), c6994qI, 6);
                        c6994qI.P(-219945627);
                        i iVarE = C2062f1.e(aVar2, 1.0f);
                        float f10 = b.f67349s;
                        i iVarJ = O0.j(iVarE, 0.0f, f10, f10, 0.0f, 9);
                        InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14341c, false);
                        int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                        J0 j0T2 = c6994qI.T();
                        i iVarC2 = O0.h.c(iVarJ, c6994qI);
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a0D2, cVar, c6994qI);
                        H1.c(j0T2, eVar, c6994qI);
                        C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
                        H1.c(iVarC2, dVar, c6994qI);
                        float f11 = b.f67348r;
                        i iVarN = C2062f1.n(aVar2, f11);
                        InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(O0.c.a.f14343e, false);
                        int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                        J0 j0T3 = c6994qI.T();
                        i iVarC3 = O0.h.c(iVarN, c6994qI);
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a0D3, cVar, c6994qI);
                        H1.c(j0T3, eVar, c6994qI);
                        C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
                        H1.c(iVarC3, dVar, c6994qI);
                        f(R.drawable.ic_widgets_appicon_note, BR.showMoreOptionsButton, qVar.f75644c, C2062f1.n(aVar2, f11 * 0.6f), c6994qI);
                        k.g(c6994qI, true, true, false);
                        i iVarE2 = C2062f1.e(aVar2, 1.0f);
                        C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                        int iHashCode4 = Long.hashCode(c6994qI.f86140T);
                        J0 j0T4 = c6994qI.T();
                        i iVarC4 = O0.h.c(iVarE2, c6994qI);
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(c2103zA, cVar, c6994qI);
                        H1.c(j0T4, eVar, c6994qI);
                        C1366x.f(iHashCode4, c6994qI, bVar, c6994qI, c0784a);
                        H1.c(iVarC4, dVar, c6994qI);
                        c6994qI.P(-1658717228);
                        if (z14 || str5 == null) {
                            str7 = str5;
                        } else {
                            str7 = str5;
                            g(str7, c6994qI, (i18 >> 3) & 14);
                        }
                        c6994qI.Y(false);
                        if (str6 != null) {
                            c6994qI.P(119543366);
                            float f12 = b.f67310F;
                            M.c(C2062f1.f(aVar2, f12), c6994qI);
                            i iVarF2 = O0.f(C2062f1.e(aVar2, 1.0f), f12);
                            InterfaceC5434a0 interfaceC5434a0D4 = C2076l.d(O0.c.a.f14346h, false);
                            int iHashCode5 = Long.hashCode(c6994qI.f86140T);
                            J0 j0T5 = c6994qI.T();
                            i iVarC5 = O0.h.c(iVarF2, c6994qI);
                            c6994qI.G();
                            String str12 = str7;
                            if (c6994qI.f86139S) {
                                c6994qI.H(aVar);
                            } else {
                                c6994qI.r();
                            }
                            H1.c(interfaceC5434a0D4, cVar, c6994qI);
                            H1.c(j0T5, eVar, c6994qI);
                            C1366x.f(iHashCode5, c6994qI, bVar, c6994qI, c0784a);
                            H1.c(iVarC5, dVar, c6994qI);
                            str9 = str6;
                            str8 = str12;
                            S5.b(str9, C2062f1.e(aVar2, 1.0f), qVar.f75643b, q.k(15), null, D1.p.f2518e, null, 0L, null, new K1.h(3), 0L, 0, false, 2, 0, null, null, c6994qI, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                            c6994qI = c6994qI;
                            c6994qI.Y(true);
                            M.c(C2062f1.f(aVar2, f12), c6994qI);
                            c6994qI.Y(false);
                            hVar2 = hVar;
                        } else {
                            str8 = str7;
                            str9 = str6;
                            c6994qI.P(120401074);
                            hVar2 = hVar;
                            B0.g((i18 >> 15) & 14, hVar2, c6994qI, false);
                        }
                        c6994qI.Y(true);
                        c6994qI.Y(true);
                        str10 = str8;
                        str11 = str9;
                        z15 = true;
                        z16 = z14;
                    } else {
                        c6994qI.I();
                        str11 = str4;
                        str10 = str3;
                        z16 = z12;
                        z15 = z11;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: sc.r
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i10 | 1);
                                h hVar3 = hVar2;
                                y.b(str10, z16, z15, str11, hVar3, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i15 = i12 | 27648;
                str4 = str2;
                if ((196608 & i10) == 0) {
                    if (c6994qI.C(hVar2)) {
                        i19 = 131072;
                    } else {
                        i19 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i15 |= i19;
                }
                i18 = i15;
                if ((74899 & i18) == 74898) {
                    if (i20 != 0) {
                        str3 = null;
                    }
                    if (i13 != 0) {
                        z13 = true;
                    } else {
                        z13 = z12;
                    }
                    if (i16 != 0) {
                        str4 = null;
                    }
                    qVar = (q) c6994qI.y(A.f75595a);
                    i iVarF3 = f.f(C2062f1.v(C2062f1.e(aVar2, 1.0f), null, 3), p003a0.h.a(b.f67342k));
                    InterfaceC5434a0 interfaceC5434a0D5 = C2076l.d(O0.c.a.f14339a, false);
                    str5 = str3;
                    int iHashCode6 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T6 = c6994qI.T();
                    i iVarC6 = O0.h.c(iVarF3, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    cVar = InterfaceC5563g.a.f66771f;
                    H1.c(interfaceC5434a0D5, cVar, c6994qI);
                    eVar = InterfaceC5563g.a.f66770e;
                    H1.c(j0T6, eVar, c6994qI);
                    Integer numValueOf2 = Integer.valueOf(iHashCode6);
                    bVar = InterfaceC5563g.a.f66772g;
                    H1.a(c6994qI, numValueOf2, bVar);
                    c0784a = InterfaceC5563g.a.f66773h;
                    H1.b(c6994qI, c0784a);
                    dVar = InterfaceC5563g.a.f66769d;
                    H1.c(iVarC6, dVar, c6994qI);
                    str6 = str4;
                    z14 = z13;
                    e(R.drawable.appwidget_background, qVar.f75645d, C2086q.f18836a.b(), c6994qI, 6);
                    c6994qI.P(-219945627);
                    i iVarE3 = C2062f1.e(aVar2, 1.0f);
                    float f13 = b.f67349s;
                    i iVarJ2 = O0.j(iVarE3, 0.0f, f13, f13, 0.0f, 9);
                    InterfaceC5434a0 interfaceC5434a0D6 = C2076l.d(O0.c.a.f14341c, false);
                    int iHashCode7 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T7 = c6994qI.T();
                    i iVarC7 = O0.h.c(iVarJ2, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D6, cVar, c6994qI);
                    H1.c(j0T7, eVar, c6994qI);
                    C1366x.f(iHashCode7, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC7, dVar, c6994qI);
                    float f14 = b.f67348r;
                    i iVarN2 = C2062f1.n(aVar2, f14);
                    InterfaceC5434a0 interfaceC5434a0D7 = C2076l.d(O0.c.a.f14343e, false);
                    int iHashCode8 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T8 = c6994qI.T();
                    i iVarC8 = O0.h.c(iVarN2, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D7, cVar, c6994qI);
                    H1.c(j0T8, eVar, c6994qI);
                    C1366x.f(iHashCode8, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC8, dVar, c6994qI);
                    f(R.drawable.ic_widgets_appicon_note, BR.showMoreOptionsButton, qVar.f75644c, C2062f1.n(aVar2, f14 * 0.6f), c6994qI);
                    k.g(c6994qI, true, true, false);
                    i iVarE4 = C2062f1.e(aVar2, 1.0f);
                    C2103z c2103zA2 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                    int iHashCode9 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T9 = c6994qI.T();
                    i iVarC9 = O0.h.c(iVarE4, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(c2103zA2, cVar, c6994qI);
                    H1.c(j0T9, eVar, c6994qI);
                    C1366x.f(iHashCode9, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC9, dVar, c6994qI);
                    c6994qI.P(-1658717228);
                    if (z14) {
                        str7 = str5;
                    } else {
                        str7 = str5;
                    }
                    c6994qI.Y(false);
                    if (str6 != null) {
                        c6994qI.P(119543366);
                        float f15 = b.f67310F;
                        M.c(C2062f1.f(aVar2, f15), c6994qI);
                        i iVarF4 = O0.f(C2062f1.e(aVar2, 1.0f), f15);
                        InterfaceC5434a0 interfaceC5434a0D8 = C2076l.d(O0.c.a.f14346h, false);
                        int iHashCode10 = Long.hashCode(c6994qI.f86140T);
                        J0 j0T10 = c6994qI.T();
                        i iVarC10 = O0.h.c(iVarF4, c6994qI);
                        c6994qI.G();
                        String str13 = str7;
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a0D8, cVar, c6994qI);
                        H1.c(j0T10, eVar, c6994qI);
                        C1366x.f(iHashCode10, c6994qI, bVar, c6994qI, c0784a);
                        H1.c(iVarC10, dVar, c6994qI);
                        str9 = str6;
                        str8 = str13;
                        S5.b(str9, C2062f1.e(aVar2, 1.0f), qVar.f75643b, q.k(15), null, D1.p.f2518e, null, 0L, null, new K1.h(3), 0L, 0, false, 2, 0, null, null, c6994qI, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                        c6994qI = c6994qI;
                        c6994qI.Y(true);
                        M.c(C2062f1.f(aVar2, f15), c6994qI);
                        c6994qI.Y(false);
                        hVar2 = hVar;
                    } else {
                        str8 = str7;
                        str9 = str6;
                        c6994qI.P(120401074);
                        hVar2 = hVar;
                        B0.g((i18 >> 15) & 14, hVar2, c6994qI, false);
                    }
                    c6994qI.Y(true);
                    c6994qI.Y(true);
                    str10 = str8;
                    str11 = str9;
                    z15 = true;
                    z16 = z14;
                } else {
                    if (i20 != 0) {
                        str3 = null;
                    }
                    if (i13 != 0) {
                        z13 = true;
                    } else {
                        z13 = z12;
                    }
                    if (i16 != 0) {
                        str4 = null;
                    }
                    qVar = (q) c6994qI.y(A.f75595a);
                    i iVarF5 = f.f(C2062f1.v(C2062f1.e(aVar2, 1.0f), null, 3), p003a0.h.a(b.f67342k));
                    InterfaceC5434a0 interfaceC5434a0D9 = C2076l.d(O0.c.a.f14339a, false);
                    str5 = str3;
                    int iHashCode11 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T11 = c6994qI.T();
                    i iVarC11 = O0.h.c(iVarF5, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    cVar = InterfaceC5563g.a.f66771f;
                    H1.c(interfaceC5434a0D9, cVar, c6994qI);
                    eVar = InterfaceC5563g.a.f66770e;
                    H1.c(j0T11, eVar, c6994qI);
                    Integer numValueOf3 = Integer.valueOf(iHashCode11);
                    bVar = InterfaceC5563g.a.f66772g;
                    H1.a(c6994qI, numValueOf3, bVar);
                    c0784a = InterfaceC5563g.a.f66773h;
                    H1.b(c6994qI, c0784a);
                    dVar = InterfaceC5563g.a.f66769d;
                    H1.c(iVarC11, dVar, c6994qI);
                    str6 = str4;
                    z14 = z13;
                    e(R.drawable.appwidget_background, qVar.f75645d, C2086q.f18836a.b(), c6994qI, 6);
                    c6994qI.P(-219945627);
                    i iVarE5 = C2062f1.e(aVar2, 1.0f);
                    float f16 = b.f67349s;
                    i iVarJ3 = O0.j(iVarE5, 0.0f, f16, f16, 0.0f, 9);
                    InterfaceC5434a0 interfaceC5434a0D10 = C2076l.d(O0.c.a.f14341c, false);
                    int iHashCode12 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T12 = c6994qI.T();
                    i iVarC12 = O0.h.c(iVarJ3, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D10, cVar, c6994qI);
                    H1.c(j0T12, eVar, c6994qI);
                    C1366x.f(iHashCode12, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC12, dVar, c6994qI);
                    float f17 = b.f67348r;
                    i iVarN3 = C2062f1.n(aVar2, f17);
                    InterfaceC5434a0 interfaceC5434a0D11 = C2076l.d(O0.c.a.f14343e, false);
                    int iHashCode13 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T13 = c6994qI.T();
                    i iVarC13 = O0.h.c(iVarN3, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D11, cVar, c6994qI);
                    H1.c(j0T13, eVar, c6994qI);
                    C1366x.f(iHashCode13, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC13, dVar, c6994qI);
                    f(R.drawable.ic_widgets_appicon_note, BR.showMoreOptionsButton, qVar.f75644c, C2062f1.n(aVar2, f17 * 0.6f), c6994qI);
                    k.g(c6994qI, true, true, false);
                    i iVarE6 = C2062f1.e(aVar2, 1.0f);
                    C2103z c2103zA3 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                    int iHashCode14 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T14 = c6994qI.T();
                    i iVarC14 = O0.h.c(iVarE6, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(c2103zA3, cVar, c6994qI);
                    H1.c(j0T14, eVar, c6994qI);
                    C1366x.f(iHashCode14, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC14, dVar, c6994qI);
                    c6994qI.P(-1658717228);
                    if (z14) {
                        str7 = str5;
                    } else {
                        str7 = str5;
                    }
                    c6994qI.Y(false);
                    if (str6 != null) {
                        c6994qI.P(119543366);
                        float f18 = b.f67310F;
                        M.c(C2062f1.f(aVar2, f18), c6994qI);
                        i iVarF6 = O0.f(C2062f1.e(aVar2, 1.0f), f18);
                        InterfaceC5434a0 interfaceC5434a0D12 = C2076l.d(O0.c.a.f14346h, false);
                        int iHashCode15 = Long.hashCode(c6994qI.f86140T);
                        J0 j0T15 = c6994qI.T();
                        i iVarC15 = O0.h.c(iVarF6, c6994qI);
                        c6994qI.G();
                        String str14 = str7;
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a0D12, cVar, c6994qI);
                        H1.c(j0T15, eVar, c6994qI);
                        C1366x.f(iHashCode15, c6994qI, bVar, c6994qI, c0784a);
                        H1.c(iVarC15, dVar, c6994qI);
                        str9 = str6;
                        str8 = str14;
                        S5.b(str9, C2062f1.e(aVar2, 1.0f), qVar.f75643b, q.k(15), null, D1.p.f2518e, null, 0L, null, new K1.h(3), 0L, 0, false, 2, 0, null, null, c6994qI, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                        c6994qI = c6994qI;
                        c6994qI.Y(true);
                        M.c(C2062f1.f(aVar2, f18), c6994qI);
                        c6994qI.Y(false);
                        hVar2 = hVar;
                    } else {
                        str8 = str7;
                        str9 = str6;
                        c6994qI.P(120401074);
                        hVar2 = hVar;
                        B0.g((i18 >> 15) & 14, hVar2, c6994qI, false);
                    }
                    c6994qI.Y(true);
                    c6994qI.Y(true);
                    str10 = str8;
                    str11 = str9;
                    z15 = true;
                    z16 = z14;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: sc.r
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i10 | 1);
                            h hVar3 = hVar2;
                            y.b(str10, z16, z15, str11, hVar3, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= BR.showDescription;
            z12 = z10;
            i15 = i12 | 3072;
            i16 = i11 & 16;
            if (i16 != 0) {
                if ((i10 & 24576) == 0) {
                    str4 = str2;
                    if (c6994qI.O(str4)) {
                        i17 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i17 = C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i15 |= i17;
                }
                if ((196608 & i10) == 0) {
                    if (c6994qI.C(hVar2)) {
                        i19 = 131072;
                    } else {
                        i19 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i15 |= i19;
                }
                i18 = i15;
                if ((74899 & i18) == 74898) {
                    if (i20 != 0) {
                        str3 = null;
                    }
                    if (i13 != 0) {
                        z13 = true;
                    } else {
                        z13 = z12;
                    }
                    if (i16 != 0) {
                        str4 = null;
                    }
                    qVar = (q) c6994qI.y(A.f75595a);
                    i iVarF7 = f.f(C2062f1.v(C2062f1.e(aVar2, 1.0f), null, 3), p003a0.h.a(b.f67342k));
                    InterfaceC5434a0 interfaceC5434a0D13 = C2076l.d(O0.c.a.f14339a, false);
                    str5 = str3;
                    int iHashCode16 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T16 = c6994qI.T();
                    i iVarC16 = O0.h.c(iVarF7, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    cVar = InterfaceC5563g.a.f66771f;
                    H1.c(interfaceC5434a0D13, cVar, c6994qI);
                    eVar = InterfaceC5563g.a.f66770e;
                    H1.c(j0T16, eVar, c6994qI);
                    Integer numValueOf4 = Integer.valueOf(iHashCode16);
                    bVar = InterfaceC5563g.a.f66772g;
                    H1.a(c6994qI, numValueOf4, bVar);
                    c0784a = InterfaceC5563g.a.f66773h;
                    H1.b(c6994qI, c0784a);
                    dVar = InterfaceC5563g.a.f66769d;
                    H1.c(iVarC16, dVar, c6994qI);
                    str6 = str4;
                    z14 = z13;
                    e(R.drawable.appwidget_background, qVar.f75645d, C2086q.f18836a.b(), c6994qI, 6);
                    c6994qI.P(-219945627);
                    i iVarE7 = C2062f1.e(aVar2, 1.0f);
                    float f19 = b.f67349s;
                    i iVarJ4 = O0.j(iVarE7, 0.0f, f19, f19, 0.0f, 9);
                    InterfaceC5434a0 interfaceC5434a0D14 = C2076l.d(O0.c.a.f14341c, false);
                    int iHashCode17 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T17 = c6994qI.T();
                    i iVarC17 = O0.h.c(iVarJ4, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D14, cVar, c6994qI);
                    H1.c(j0T17, eVar, c6994qI);
                    C1366x.f(iHashCode17, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC17, dVar, c6994qI);
                    float f110 = b.f67348r;
                    i iVarN4 = C2062f1.n(aVar2, f110);
                    InterfaceC5434a0 interfaceC5434a0D15 = C2076l.d(O0.c.a.f14343e, false);
                    int iHashCode18 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T18 = c6994qI.T();
                    i iVarC18 = O0.h.c(iVarN4, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D15, cVar, c6994qI);
                    H1.c(j0T18, eVar, c6994qI);
                    C1366x.f(iHashCode18, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC18, dVar, c6994qI);
                    f(R.drawable.ic_widgets_appicon_note, BR.showMoreOptionsButton, qVar.f75644c, C2062f1.n(aVar2, f110 * 0.6f), c6994qI);
                    k.g(c6994qI, true, true, false);
                    i iVarE8 = C2062f1.e(aVar2, 1.0f);
                    C2103z c2103zA4 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                    int iHashCode19 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T19 = c6994qI.T();
                    i iVarC19 = O0.h.c(iVarE8, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(c2103zA4, cVar, c6994qI);
                    H1.c(j0T19, eVar, c6994qI);
                    C1366x.f(iHashCode19, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC19, dVar, c6994qI);
                    c6994qI.P(-1658717228);
                    if (z14) {
                        str7 = str5;
                    } else {
                        str7 = str5;
                    }
                    c6994qI.Y(false);
                    if (str6 != null) {
                        c6994qI.P(119543366);
                        float f111 = b.f67310F;
                        M.c(C2062f1.f(aVar2, f111), c6994qI);
                        i iVarF8 = O0.f(C2062f1.e(aVar2, 1.0f), f111);
                        InterfaceC5434a0 interfaceC5434a0D16 = C2076l.d(O0.c.a.f14346h, false);
                        int iHashCode110 = Long.hashCode(c6994qI.f86140T);
                        J0 j0T110 = c6994qI.T();
                        i iVarC110 = O0.h.c(iVarF8, c6994qI);
                        c6994qI.G();
                        String str15 = str7;
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a0D16, cVar, c6994qI);
                        H1.c(j0T110, eVar, c6994qI);
                        C1366x.f(iHashCode110, c6994qI, bVar, c6994qI, c0784a);
                        H1.c(iVarC110, dVar, c6994qI);
                        str9 = str6;
                        str8 = str15;
                        S5.b(str9, C2062f1.e(aVar2, 1.0f), qVar.f75643b, q.k(15), null, D1.p.f2518e, null, 0L, null, new K1.h(3), 0L, 0, false, 2, 0, null, null, c6994qI, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                        c6994qI = c6994qI;
                        c6994qI.Y(true);
                        M.c(C2062f1.f(aVar2, f111), c6994qI);
                        c6994qI.Y(false);
                        hVar2 = hVar;
                    } else {
                        str8 = str7;
                        str9 = str6;
                        c6994qI.P(120401074);
                        hVar2 = hVar;
                        B0.g((i18 >> 15) & 14, hVar2, c6994qI, false);
                    }
                    c6994qI.Y(true);
                    c6994qI.Y(true);
                    str10 = str8;
                    str11 = str9;
                    z15 = true;
                    z16 = z14;
                } else {
                    if (i20 != 0) {
                        str3 = null;
                    }
                    if (i13 != 0) {
                        z13 = true;
                    } else {
                        z13 = z12;
                    }
                    if (i16 != 0) {
                        str4 = null;
                    }
                    qVar = (q) c6994qI.y(A.f75595a);
                    i iVarF9 = f.f(C2062f1.v(C2062f1.e(aVar2, 1.0f), null, 3), p003a0.h.a(b.f67342k));
                    InterfaceC5434a0 interfaceC5434a0D17 = C2076l.d(O0.c.a.f14339a, false);
                    str5 = str3;
                    int iHashCode111 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T111 = c6994qI.T();
                    i iVarC111 = O0.h.c(iVarF9, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    cVar = InterfaceC5563g.a.f66771f;
                    H1.c(interfaceC5434a0D17, cVar, c6994qI);
                    eVar = InterfaceC5563g.a.f66770e;
                    H1.c(j0T111, eVar, c6994qI);
                    Integer numValueOf5 = Integer.valueOf(iHashCode111);
                    bVar = InterfaceC5563g.a.f66772g;
                    H1.a(c6994qI, numValueOf5, bVar);
                    c0784a = InterfaceC5563g.a.f66773h;
                    H1.b(c6994qI, c0784a);
                    dVar = InterfaceC5563g.a.f66769d;
                    H1.c(iVarC111, dVar, c6994qI);
                    str6 = str4;
                    z14 = z13;
                    e(R.drawable.appwidget_background, qVar.f75645d, C2086q.f18836a.b(), c6994qI, 6);
                    c6994qI.P(-219945627);
                    i iVarE9 = C2062f1.e(aVar2, 1.0f);
                    float f112 = b.f67349s;
                    i iVarJ5 = O0.j(iVarE9, 0.0f, f112, f112, 0.0f, 9);
                    InterfaceC5434a0 interfaceC5434a0D18 = C2076l.d(O0.c.a.f14341c, false);
                    int iHashCode112 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T112 = c6994qI.T();
                    i iVarC112 = O0.h.c(iVarJ5, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D18, cVar, c6994qI);
                    H1.c(j0T112, eVar, c6994qI);
                    C1366x.f(iHashCode112, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC112, dVar, c6994qI);
                    float f113 = b.f67348r;
                    i iVarN5 = C2062f1.n(aVar2, f113);
                    InterfaceC5434a0 interfaceC5434a0D19 = C2076l.d(O0.c.a.f14343e, false);
                    int iHashCode113 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T113 = c6994qI.T();
                    i iVarC113 = O0.h.c(iVarN5, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D19, cVar, c6994qI);
                    H1.c(j0T113, eVar, c6994qI);
                    C1366x.f(iHashCode113, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC113, dVar, c6994qI);
                    f(R.drawable.ic_widgets_appicon_note, BR.showMoreOptionsButton, qVar.f75644c, C2062f1.n(aVar2, f113 * 0.6f), c6994qI);
                    k.g(c6994qI, true, true, false);
                    i iVarE10 = C2062f1.e(aVar2, 1.0f);
                    C2103z c2103zA5 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                    int iHashCode114 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T114 = c6994qI.T();
                    i iVarC114 = O0.h.c(iVarE10, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(c2103zA5, cVar, c6994qI);
                    H1.c(j0T114, eVar, c6994qI);
                    C1366x.f(iHashCode114, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC114, dVar, c6994qI);
                    c6994qI.P(-1658717228);
                    if (z14) {
                        str7 = str5;
                    } else {
                        str7 = str5;
                    }
                    c6994qI.Y(false);
                    if (str6 != null) {
                        c6994qI.P(119543366);
                        float f114 = b.f67310F;
                        M.c(C2062f1.f(aVar2, f114), c6994qI);
                        i iVarF10 = O0.f(C2062f1.e(aVar2, 1.0f), f114);
                        InterfaceC5434a0 interfaceC5434a0D110 = C2076l.d(O0.c.a.f14346h, false);
                        int iHashCode115 = Long.hashCode(c6994qI.f86140T);
                        J0 j0T115 = c6994qI.T();
                        i iVarC115 = O0.h.c(iVarF10, c6994qI);
                        c6994qI.G();
                        String str16 = str7;
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a0D110, cVar, c6994qI);
                        H1.c(j0T115, eVar, c6994qI);
                        C1366x.f(iHashCode115, c6994qI, bVar, c6994qI, c0784a);
                        H1.c(iVarC115, dVar, c6994qI);
                        str9 = str6;
                        str8 = str16;
                        S5.b(str9, C2062f1.e(aVar2, 1.0f), qVar.f75643b, q.k(15), null, D1.p.f2518e, null, 0L, null, new K1.h(3), 0L, 0, false, 2, 0, null, null, c6994qI, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                        c6994qI = c6994qI;
                        c6994qI.Y(true);
                        M.c(C2062f1.f(aVar2, f114), c6994qI);
                        c6994qI.Y(false);
                        hVar2 = hVar;
                    } else {
                        str8 = str7;
                        str9 = str6;
                        c6994qI.P(120401074);
                        hVar2 = hVar;
                        B0.g((i18 >> 15) & 14, hVar2, c6994qI, false);
                    }
                    c6994qI.Y(true);
                    c6994qI.Y(true);
                    str10 = str8;
                    str11 = str9;
                    z15 = true;
                    z16 = z14;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: sc.r
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i10 | 1);
                            h hVar3 = hVar2;
                            y.b(str10, z16, z15, str11, hVar3, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i15 = i12 | 27648;
            str4 = str2;
            if ((196608 & i10) == 0) {
                if (c6994qI.C(hVar2)) {
                    i19 = 131072;
                } else {
                    i19 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i15 |= i19;
            }
            i18 = i15;
            if ((74899 & i18) == 74898) {
                if (i20 != 0) {
                    str3 = null;
                }
                if (i13 != 0) {
                    z13 = true;
                } else {
                    z13 = z12;
                }
                if (i16 != 0) {
                    str4 = null;
                }
                qVar = (q) c6994qI.y(A.f75595a);
                i iVarF11 = f.f(C2062f1.v(C2062f1.e(aVar2, 1.0f), null, 3), p003a0.h.a(b.f67342k));
                InterfaceC5434a0 interfaceC5434a0D111 = C2076l.d(O0.c.a.f14339a, false);
                str5 = str3;
                int iHashCode116 = Long.hashCode(c6994qI.f86140T);
                J0 j0T116 = c6994qI.T();
                i iVarC116 = O0.h.c(iVarF11, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                cVar = InterfaceC5563g.a.f66771f;
                H1.c(interfaceC5434a0D111, cVar, c6994qI);
                eVar = InterfaceC5563g.a.f66770e;
                H1.c(j0T116, eVar, c6994qI);
                Integer numValueOf6 = Integer.valueOf(iHashCode116);
                bVar = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf6, bVar);
                c0784a = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a);
                dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC116, dVar, c6994qI);
                str6 = str4;
                z14 = z13;
                e(R.drawable.appwidget_background, qVar.f75645d, C2086q.f18836a.b(), c6994qI, 6);
                c6994qI.P(-219945627);
                i iVarE11 = C2062f1.e(aVar2, 1.0f);
                float f115 = b.f67349s;
                i iVarJ6 = O0.j(iVarE11, 0.0f, f115, f115, 0.0f, 9);
                InterfaceC5434a0 interfaceC5434a0D112 = C2076l.d(O0.c.a.f14341c, false);
                int iHashCode117 = Long.hashCode(c6994qI.f86140T);
                J0 j0T117 = c6994qI.T();
                i iVarC117 = O0.h.c(iVarJ6, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D112, cVar, c6994qI);
                H1.c(j0T117, eVar, c6994qI);
                C1366x.f(iHashCode117, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC117, dVar, c6994qI);
                float f116 = b.f67348r;
                i iVarN6 = C2062f1.n(aVar2, f116);
                InterfaceC5434a0 interfaceC5434a0D113 = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode118 = Long.hashCode(c6994qI.f86140T);
                J0 j0T118 = c6994qI.T();
                i iVarC118 = O0.h.c(iVarN6, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D113, cVar, c6994qI);
                H1.c(j0T118, eVar, c6994qI);
                C1366x.f(iHashCode118, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC118, dVar, c6994qI);
                f(R.drawable.ic_widgets_appicon_note, BR.showMoreOptionsButton, qVar.f75644c, C2062f1.n(aVar2, f116 * 0.6f), c6994qI);
                k.g(c6994qI, true, true, false);
                i iVarE12 = C2062f1.e(aVar2, 1.0f);
                C2103z c2103zA6 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode119 = Long.hashCode(c6994qI.f86140T);
                J0 j0T119 = c6994qI.T();
                i iVarC119 = O0.h.c(iVarE12, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA6, cVar, c6994qI);
                H1.c(j0T119, eVar, c6994qI);
                C1366x.f(iHashCode119, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC119, dVar, c6994qI);
                c6994qI.P(-1658717228);
                if (z14) {
                    str7 = str5;
                } else {
                    str7 = str5;
                }
                c6994qI.Y(false);
                if (str6 != null) {
                    c6994qI.P(119543366);
                    float f117 = b.f67310F;
                    M.c(C2062f1.f(aVar2, f117), c6994qI);
                    i iVarF12 = O0.f(C2062f1.e(aVar2, 1.0f), f117);
                    InterfaceC5434a0 interfaceC5434a0D114 = C2076l.d(O0.c.a.f14346h, false);
                    int iHashCode1110 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T1110 = c6994qI.T();
                    i iVarC1110 = O0.h.c(iVarF12, c6994qI);
                    c6994qI.G();
                    String str17 = str7;
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D114, cVar, c6994qI);
                    H1.c(j0T1110, eVar, c6994qI);
                    C1366x.f(iHashCode1110, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC1110, dVar, c6994qI);
                    str9 = str6;
                    str8 = str17;
                    S5.b(str9, C2062f1.e(aVar2, 1.0f), qVar.f75643b, q.k(15), null, D1.p.f2518e, null, 0L, null, new K1.h(3), 0L, 0, false, 2, 0, null, null, c6994qI, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                    c6994qI = c6994qI;
                    c6994qI.Y(true);
                    M.c(C2062f1.f(aVar2, f117), c6994qI);
                    c6994qI.Y(false);
                    hVar2 = hVar;
                } else {
                    str8 = str7;
                    str9 = str6;
                    c6994qI.P(120401074);
                    hVar2 = hVar;
                    B0.g((i18 >> 15) & 14, hVar2, c6994qI, false);
                }
                c6994qI.Y(true);
                c6994qI.Y(true);
                str10 = str8;
                str11 = str9;
                z15 = true;
                z16 = z14;
            } else {
                if (i20 != 0) {
                    str3 = null;
                }
                if (i13 != 0) {
                    z13 = true;
                } else {
                    z13 = z12;
                }
                if (i16 != 0) {
                    str4 = null;
                }
                qVar = (q) c6994qI.y(A.f75595a);
                i iVarF13 = f.f(C2062f1.v(C2062f1.e(aVar2, 1.0f), null, 3), p003a0.h.a(b.f67342k));
                InterfaceC5434a0 interfaceC5434a0D115 = C2076l.d(O0.c.a.f14339a, false);
                str5 = str3;
                int iHashCode1111 = Long.hashCode(c6994qI.f86140T);
                J0 j0T1111 = c6994qI.T();
                i iVarC1111 = O0.h.c(iVarF13, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                cVar = InterfaceC5563g.a.f66771f;
                H1.c(interfaceC5434a0D115, cVar, c6994qI);
                eVar = InterfaceC5563g.a.f66770e;
                H1.c(j0T1111, eVar, c6994qI);
                Integer numValueOf7 = Integer.valueOf(iHashCode1111);
                bVar = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf7, bVar);
                c0784a = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a);
                dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC1111, dVar, c6994qI);
                str6 = str4;
                z14 = z13;
                e(R.drawable.appwidget_background, qVar.f75645d, C2086q.f18836a.b(), c6994qI, 6);
                c6994qI.P(-219945627);
                i iVarE13 = C2062f1.e(aVar2, 1.0f);
                float f118 = b.f67349s;
                i iVarJ7 = O0.j(iVarE13, 0.0f, f118, f118, 0.0f, 9);
                InterfaceC5434a0 interfaceC5434a0D116 = C2076l.d(O0.c.a.f14341c, false);
                int iHashCode1112 = Long.hashCode(c6994qI.f86140T);
                J0 j0T1112 = c6994qI.T();
                i iVarC1112 = O0.h.c(iVarJ7, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D116, cVar, c6994qI);
                H1.c(j0T1112, eVar, c6994qI);
                C1366x.f(iHashCode1112, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC1112, dVar, c6994qI);
                float f119 = b.f67348r;
                i iVarN7 = C2062f1.n(aVar2, f119);
                InterfaceC5434a0 interfaceC5434a0D117 = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode1113 = Long.hashCode(c6994qI.f86140T);
                J0 j0T1113 = c6994qI.T();
                i iVarC1113 = O0.h.c(iVarN7, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D117, cVar, c6994qI);
                H1.c(j0T1113, eVar, c6994qI);
                C1366x.f(iHashCode1113, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC1113, dVar, c6994qI);
                f(R.drawable.ic_widgets_appicon_note, BR.showMoreOptionsButton, qVar.f75644c, C2062f1.n(aVar2, f119 * 0.6f), c6994qI);
                k.g(c6994qI, true, true, false);
                i iVarE14 = C2062f1.e(aVar2, 1.0f);
                C2103z c2103zA7 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode1114 = Long.hashCode(c6994qI.f86140T);
                J0 j0T1114 = c6994qI.T();
                i iVarC1114 = O0.h.c(iVarE14, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA7, cVar, c6994qI);
                H1.c(j0T1114, eVar, c6994qI);
                C1366x.f(iHashCode1114, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC1114, dVar, c6994qI);
                c6994qI.P(-1658717228);
                if (z14) {
                    str7 = str5;
                } else {
                    str7 = str5;
                }
                c6994qI.Y(false);
                if (str6 != null) {
                    c6994qI.P(119543366);
                    float f1110 = b.f67310F;
                    M.c(C2062f1.f(aVar2, f1110), c6994qI);
                    i iVarF14 = O0.f(C2062f1.e(aVar2, 1.0f), f1110);
                    InterfaceC5434a0 interfaceC5434a0D118 = C2076l.d(O0.c.a.f14346h, false);
                    int iHashCode1115 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T1115 = c6994qI.T();
                    i iVarC1115 = O0.h.c(iVarF14, c6994qI);
                    c6994qI.G();
                    String str18 = str7;
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D118, cVar, c6994qI);
                    H1.c(j0T1115, eVar, c6994qI);
                    C1366x.f(iHashCode1115, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC1115, dVar, c6994qI);
                    str9 = str6;
                    str8 = str18;
                    S5.b(str9, C2062f1.e(aVar2, 1.0f), qVar.f75643b, q.k(15), null, D1.p.f2518e, null, 0L, null, new K1.h(3), 0L, 0, false, 2, 0, null, null, c6994qI, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                    c6994qI = c6994qI;
                    c6994qI.Y(true);
                    M.c(C2062f1.f(aVar2, f1110), c6994qI);
                    c6994qI.Y(false);
                    hVar2 = hVar;
                } else {
                    str8 = str7;
                    str9 = str6;
                    c6994qI.P(120401074);
                    hVar2 = hVar;
                    B0.g((i18 >> 15) & 14, hVar2, c6994qI, false);
                }
                c6994qI.Y(true);
                c6994qI.Y(true);
                str10 = str8;
                str11 = str9;
                z15 = true;
                z16 = z14;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: sc.r
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        h hVar3 = hVar2;
                        y.b(str10, z16, z15, str11, hVar3, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 48;
        str3 = str;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & BR.showDescription) == 0) {
                z12 = z10;
                if (c6994qI.c(z12)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            i15 = i12 | 3072;
            i16 = i11 & 16;
            if (i16 != 0) {
                if ((i10 & 24576) == 0) {
                    str4 = str2;
                    if (c6994qI.O(str4)) {
                        i17 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i17 = C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i15 |= i17;
                }
                if ((196608 & i10) == 0) {
                    if (c6994qI.C(hVar2)) {
                        i19 = 131072;
                    } else {
                        i19 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i15 |= i19;
                }
                i18 = i15;
                if ((74899 & i18) == 74898) {
                    if (i20 != 0) {
                        str3 = null;
                    }
                    if (i13 != 0) {
                        z13 = true;
                    } else {
                        z13 = z12;
                    }
                    if (i16 != 0) {
                        str4 = null;
                    }
                    qVar = (q) c6994qI.y(A.f75595a);
                    i iVarF15 = f.f(C2062f1.v(C2062f1.e(aVar2, 1.0f), null, 3), p003a0.h.a(b.f67342k));
                    InterfaceC5434a0 interfaceC5434a0D119 = C2076l.d(O0.c.a.f14339a, false);
                    str5 = str3;
                    int iHashCode1116 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T1116 = c6994qI.T();
                    i iVarC1116 = O0.h.c(iVarF15, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    cVar = InterfaceC5563g.a.f66771f;
                    H1.c(interfaceC5434a0D119, cVar, c6994qI);
                    eVar = InterfaceC5563g.a.f66770e;
                    H1.c(j0T1116, eVar, c6994qI);
                    Integer numValueOf8 = Integer.valueOf(iHashCode1116);
                    bVar = InterfaceC5563g.a.f66772g;
                    H1.a(c6994qI, numValueOf8, bVar);
                    c0784a = InterfaceC5563g.a.f66773h;
                    H1.b(c6994qI, c0784a);
                    dVar = InterfaceC5563g.a.f66769d;
                    H1.c(iVarC1116, dVar, c6994qI);
                    str6 = str4;
                    z14 = z13;
                    e(R.drawable.appwidget_background, qVar.f75645d, C2086q.f18836a.b(), c6994qI, 6);
                    c6994qI.P(-219945627);
                    i iVarE15 = C2062f1.e(aVar2, 1.0f);
                    float f1111 = b.f67349s;
                    i iVarJ8 = O0.j(iVarE15, 0.0f, f1111, f1111, 0.0f, 9);
                    InterfaceC5434a0 interfaceC5434a0D1110 = C2076l.d(O0.c.a.f14341c, false);
                    int iHashCode1117 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T1117 = c6994qI.T();
                    i iVarC1117 = O0.h.c(iVarJ8, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D1110, cVar, c6994qI);
                    H1.c(j0T1117, eVar, c6994qI);
                    C1366x.f(iHashCode1117, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC1117, dVar, c6994qI);
                    float f1112 = b.f67348r;
                    i iVarN8 = C2062f1.n(aVar2, f1112);
                    InterfaceC5434a0 interfaceC5434a0D1111 = C2076l.d(O0.c.a.f14343e, false);
                    int iHashCode1118 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T1118 = c6994qI.T();
                    i iVarC1118 = O0.h.c(iVarN8, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D1111, cVar, c6994qI);
                    H1.c(j0T1118, eVar, c6994qI);
                    C1366x.f(iHashCode1118, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC1118, dVar, c6994qI);
                    f(R.drawable.ic_widgets_appicon_note, BR.showMoreOptionsButton, qVar.f75644c, C2062f1.n(aVar2, f1112 * 0.6f), c6994qI);
                    k.g(c6994qI, true, true, false);
                    i iVarE16 = C2062f1.e(aVar2, 1.0f);
                    C2103z c2103zA8 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                    int iHashCode1119 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T1119 = c6994qI.T();
                    i iVarC1119 = O0.h.c(iVarE16, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(c2103zA8, cVar, c6994qI);
                    H1.c(j0T1119, eVar, c6994qI);
                    C1366x.f(iHashCode1119, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC1119, dVar, c6994qI);
                    c6994qI.P(-1658717228);
                    if (z14) {
                        str7 = str5;
                    } else {
                        str7 = str5;
                    }
                    c6994qI.Y(false);
                    if (str6 != null) {
                        c6994qI.P(119543366);
                        float f1113 = b.f67310F;
                        M.c(C2062f1.f(aVar2, f1113), c6994qI);
                        i iVarF16 = O0.f(C2062f1.e(aVar2, 1.0f), f1113);
                        InterfaceC5434a0 interfaceC5434a0D1112 = C2076l.d(O0.c.a.f14346h, false);
                        int iHashCode11110 = Long.hashCode(c6994qI.f86140T);
                        J0 j0T11110 = c6994qI.T();
                        i iVarC11110 = O0.h.c(iVarF16, c6994qI);
                        c6994qI.G();
                        String str19 = str7;
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a0D1112, cVar, c6994qI);
                        H1.c(j0T11110, eVar, c6994qI);
                        C1366x.f(iHashCode11110, c6994qI, bVar, c6994qI, c0784a);
                        H1.c(iVarC11110, dVar, c6994qI);
                        str9 = str6;
                        str8 = str19;
                        S5.b(str9, C2062f1.e(aVar2, 1.0f), qVar.f75643b, q.k(15), null, D1.p.f2518e, null, 0L, null, new K1.h(3), 0L, 0, false, 2, 0, null, null, c6994qI, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                        c6994qI = c6994qI;
                        c6994qI.Y(true);
                        M.c(C2062f1.f(aVar2, f1113), c6994qI);
                        c6994qI.Y(false);
                        hVar2 = hVar;
                    } else {
                        str8 = str7;
                        str9 = str6;
                        c6994qI.P(120401074);
                        hVar2 = hVar;
                        B0.g((i18 >> 15) & 14, hVar2, c6994qI, false);
                    }
                    c6994qI.Y(true);
                    c6994qI.Y(true);
                    str10 = str8;
                    str11 = str9;
                    z15 = true;
                    z16 = z14;
                } else {
                    if (i20 != 0) {
                        str3 = null;
                    }
                    if (i13 != 0) {
                        z13 = true;
                    } else {
                        z13 = z12;
                    }
                    if (i16 != 0) {
                        str4 = null;
                    }
                    qVar = (q) c6994qI.y(A.f75595a);
                    i iVarF17 = f.f(C2062f1.v(C2062f1.e(aVar2, 1.0f), null, 3), p003a0.h.a(b.f67342k));
                    InterfaceC5434a0 interfaceC5434a0D1113 = C2076l.d(O0.c.a.f14339a, false);
                    str5 = str3;
                    int iHashCode11111 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T11111 = c6994qI.T();
                    i iVarC11111 = O0.h.c(iVarF17, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    cVar = InterfaceC5563g.a.f66771f;
                    H1.c(interfaceC5434a0D1113, cVar, c6994qI);
                    eVar = InterfaceC5563g.a.f66770e;
                    H1.c(j0T11111, eVar, c6994qI);
                    Integer numValueOf9 = Integer.valueOf(iHashCode11111);
                    bVar = InterfaceC5563g.a.f66772g;
                    H1.a(c6994qI, numValueOf9, bVar);
                    c0784a = InterfaceC5563g.a.f66773h;
                    H1.b(c6994qI, c0784a);
                    dVar = InterfaceC5563g.a.f66769d;
                    H1.c(iVarC11111, dVar, c6994qI);
                    str6 = str4;
                    z14 = z13;
                    e(R.drawable.appwidget_background, qVar.f75645d, C2086q.f18836a.b(), c6994qI, 6);
                    c6994qI.P(-219945627);
                    i iVarE17 = C2062f1.e(aVar2, 1.0f);
                    float f1114 = b.f67349s;
                    i iVarJ9 = O0.j(iVarE17, 0.0f, f1114, f1114, 0.0f, 9);
                    InterfaceC5434a0 interfaceC5434a0D1114 = C2076l.d(O0.c.a.f14341c, false);
                    int iHashCode11112 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T11112 = c6994qI.T();
                    i iVarC11112 = O0.h.c(iVarJ9, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D1114, cVar, c6994qI);
                    H1.c(j0T11112, eVar, c6994qI);
                    C1366x.f(iHashCode11112, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC11112, dVar, c6994qI);
                    float f1115 = b.f67348r;
                    i iVarN9 = C2062f1.n(aVar2, f1115);
                    InterfaceC5434a0 interfaceC5434a0D1115 = C2076l.d(O0.c.a.f14343e, false);
                    int iHashCode11113 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T11113 = c6994qI.T();
                    i iVarC11113 = O0.h.c(iVarN9, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D1115, cVar, c6994qI);
                    H1.c(j0T11113, eVar, c6994qI);
                    C1366x.f(iHashCode11113, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC11113, dVar, c6994qI);
                    f(R.drawable.ic_widgets_appicon_note, BR.showMoreOptionsButton, qVar.f75644c, C2062f1.n(aVar2, f1115 * 0.6f), c6994qI);
                    k.g(c6994qI, true, true, false);
                    i iVarE18 = C2062f1.e(aVar2, 1.0f);
                    C2103z c2103zA9 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                    int iHashCode11114 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T11114 = c6994qI.T();
                    i iVarC11114 = O0.h.c(iVarE18, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(c2103zA9, cVar, c6994qI);
                    H1.c(j0T11114, eVar, c6994qI);
                    C1366x.f(iHashCode11114, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC11114, dVar, c6994qI);
                    c6994qI.P(-1658717228);
                    if (z14) {
                        str7 = str5;
                    } else {
                        str7 = str5;
                    }
                    c6994qI.Y(false);
                    if (str6 != null) {
                        c6994qI.P(119543366);
                        float f1116 = b.f67310F;
                        M.c(C2062f1.f(aVar2, f1116), c6994qI);
                        i iVarF18 = O0.f(C2062f1.e(aVar2, 1.0f), f1116);
                        InterfaceC5434a0 interfaceC5434a0D1116 = C2076l.d(O0.c.a.f14346h, false);
                        int iHashCode11115 = Long.hashCode(c6994qI.f86140T);
                        J0 j0T11115 = c6994qI.T();
                        i iVarC11115 = O0.h.c(iVarF18, c6994qI);
                        c6994qI.G();
                        String str110 = str7;
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a0D1116, cVar, c6994qI);
                        H1.c(j0T11115, eVar, c6994qI);
                        C1366x.f(iHashCode11115, c6994qI, bVar, c6994qI, c0784a);
                        H1.c(iVarC11115, dVar, c6994qI);
                        str9 = str6;
                        str8 = str110;
                        S5.b(str9, C2062f1.e(aVar2, 1.0f), qVar.f75643b, q.k(15), null, D1.p.f2518e, null, 0L, null, new K1.h(3), 0L, 0, false, 2, 0, null, null, c6994qI, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                        c6994qI = c6994qI;
                        c6994qI.Y(true);
                        M.c(C2062f1.f(aVar2, f1116), c6994qI);
                        c6994qI.Y(false);
                        hVar2 = hVar;
                    } else {
                        str8 = str7;
                        str9 = str6;
                        c6994qI.P(120401074);
                        hVar2 = hVar;
                        B0.g((i18 >> 15) & 14, hVar2, c6994qI, false);
                    }
                    c6994qI.Y(true);
                    c6994qI.Y(true);
                    str10 = str8;
                    str11 = str9;
                    z15 = true;
                    z16 = z14;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: sc.r
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i10 | 1);
                            h hVar3 = hVar2;
                            y.b(str10, z16, z15, str11, hVar3, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i15 = i12 | 27648;
            str4 = str2;
            if ((196608 & i10) == 0) {
                if (c6994qI.C(hVar2)) {
                    i19 = 131072;
                } else {
                    i19 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i15 |= i19;
            }
            i18 = i15;
            if ((74899 & i18) == 74898) {
                if (i20 != 0) {
                    str3 = null;
                }
                if (i13 != 0) {
                    z13 = true;
                } else {
                    z13 = z12;
                }
                if (i16 != 0) {
                    str4 = null;
                }
                qVar = (q) c6994qI.y(A.f75595a);
                i iVarF19 = f.f(C2062f1.v(C2062f1.e(aVar2, 1.0f), null, 3), p003a0.h.a(b.f67342k));
                InterfaceC5434a0 interfaceC5434a0D1117 = C2076l.d(O0.c.a.f14339a, false);
                str5 = str3;
                int iHashCode11116 = Long.hashCode(c6994qI.f86140T);
                J0 j0T11116 = c6994qI.T();
                i iVarC11116 = O0.h.c(iVarF19, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                cVar = InterfaceC5563g.a.f66771f;
                H1.c(interfaceC5434a0D1117, cVar, c6994qI);
                eVar = InterfaceC5563g.a.f66770e;
                H1.c(j0T11116, eVar, c6994qI);
                Integer numValueOf10 = Integer.valueOf(iHashCode11116);
                bVar = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf10, bVar);
                c0784a = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a);
                dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC11116, dVar, c6994qI);
                str6 = str4;
                z14 = z13;
                e(R.drawable.appwidget_background, qVar.f75645d, C2086q.f18836a.b(), c6994qI, 6);
                c6994qI.P(-219945627);
                i iVarE19 = C2062f1.e(aVar2, 1.0f);
                float f1117 = b.f67349s;
                i iVarJ10 = O0.j(iVarE19, 0.0f, f1117, f1117, 0.0f, 9);
                InterfaceC5434a0 interfaceC5434a0D1118 = C2076l.d(O0.c.a.f14341c, false);
                int iHashCode11117 = Long.hashCode(c6994qI.f86140T);
                J0 j0T11117 = c6994qI.T();
                i iVarC11117 = O0.h.c(iVarJ10, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D1118, cVar, c6994qI);
                H1.c(j0T11117, eVar, c6994qI);
                C1366x.f(iHashCode11117, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC11117, dVar, c6994qI);
                float f1118 = b.f67348r;
                i iVarN10 = C2062f1.n(aVar2, f1118);
                InterfaceC5434a0 interfaceC5434a0D1119 = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode11118 = Long.hashCode(c6994qI.f86140T);
                J0 j0T11118 = c6994qI.T();
                i iVarC11118 = O0.h.c(iVarN10, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D1119, cVar, c6994qI);
                H1.c(j0T11118, eVar, c6994qI);
                C1366x.f(iHashCode11118, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC11118, dVar, c6994qI);
                f(R.drawable.ic_widgets_appicon_note, BR.showMoreOptionsButton, qVar.f75644c, C2062f1.n(aVar2, f1118 * 0.6f), c6994qI);
                k.g(c6994qI, true, true, false);
                i iVarE110 = C2062f1.e(aVar2, 1.0f);
                C2103z c2103zA10 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode11119 = Long.hashCode(c6994qI.f86140T);
                J0 j0T11119 = c6994qI.T();
                i iVarC11119 = O0.h.c(iVarE110, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA10, cVar, c6994qI);
                H1.c(j0T11119, eVar, c6994qI);
                C1366x.f(iHashCode11119, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC11119, dVar, c6994qI);
                c6994qI.P(-1658717228);
                if (z14) {
                    str7 = str5;
                } else {
                    str7 = str5;
                }
                c6994qI.Y(false);
                if (str6 != null) {
                    c6994qI.P(119543366);
                    float f1119 = b.f67310F;
                    M.c(C2062f1.f(aVar2, f1119), c6994qI);
                    i iVarF110 = O0.f(C2062f1.e(aVar2, 1.0f), f1119);
                    InterfaceC5434a0 interfaceC5434a0D11110 = C2076l.d(O0.c.a.f14346h, false);
                    int iHashCode111110 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T111110 = c6994qI.T();
                    i iVarC111110 = O0.h.c(iVarF110, c6994qI);
                    c6994qI.G();
                    String str111 = str7;
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D11110, cVar, c6994qI);
                    H1.c(j0T111110, eVar, c6994qI);
                    C1366x.f(iHashCode111110, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC111110, dVar, c6994qI);
                    str9 = str6;
                    str8 = str111;
                    S5.b(str9, C2062f1.e(aVar2, 1.0f), qVar.f75643b, q.k(15), null, D1.p.f2518e, null, 0L, null, new K1.h(3), 0L, 0, false, 2, 0, null, null, c6994qI, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                    c6994qI = c6994qI;
                    c6994qI.Y(true);
                    M.c(C2062f1.f(aVar2, f1119), c6994qI);
                    c6994qI.Y(false);
                    hVar2 = hVar;
                } else {
                    str8 = str7;
                    str9 = str6;
                    c6994qI.P(120401074);
                    hVar2 = hVar;
                    B0.g((i18 >> 15) & 14, hVar2, c6994qI, false);
                }
                c6994qI.Y(true);
                c6994qI.Y(true);
                str10 = str8;
                str11 = str9;
                z15 = true;
                z16 = z14;
            } else {
                if (i20 != 0) {
                    str3 = null;
                }
                if (i13 != 0) {
                    z13 = true;
                } else {
                    z13 = z12;
                }
                if (i16 != 0) {
                    str4 = null;
                }
                qVar = (q) c6994qI.y(A.f75595a);
                i iVarF111 = f.f(C2062f1.v(C2062f1.e(aVar2, 1.0f), null, 3), p003a0.h.a(b.f67342k));
                InterfaceC5434a0 interfaceC5434a0D11111 = C2076l.d(O0.c.a.f14339a, false);
                str5 = str3;
                int iHashCode111111 = Long.hashCode(c6994qI.f86140T);
                J0 j0T111111 = c6994qI.T();
                i iVarC111111 = O0.h.c(iVarF111, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                cVar = InterfaceC5563g.a.f66771f;
                H1.c(interfaceC5434a0D11111, cVar, c6994qI);
                eVar = InterfaceC5563g.a.f66770e;
                H1.c(j0T111111, eVar, c6994qI);
                Integer numValueOf11 = Integer.valueOf(iHashCode111111);
                bVar = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf11, bVar);
                c0784a = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a);
                dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC111111, dVar, c6994qI);
                str6 = str4;
                z14 = z13;
                e(R.drawable.appwidget_background, qVar.f75645d, C2086q.f18836a.b(), c6994qI, 6);
                c6994qI.P(-219945627);
                i iVarE111 = C2062f1.e(aVar2, 1.0f);
                float f11110 = b.f67349s;
                i iVarJ11 = O0.j(iVarE111, 0.0f, f11110, f11110, 0.0f, 9);
                InterfaceC5434a0 interfaceC5434a0D11112 = C2076l.d(O0.c.a.f14341c, false);
                int iHashCode111112 = Long.hashCode(c6994qI.f86140T);
                J0 j0T111112 = c6994qI.T();
                i iVarC111112 = O0.h.c(iVarJ11, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D11112, cVar, c6994qI);
                H1.c(j0T111112, eVar, c6994qI);
                C1366x.f(iHashCode111112, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC111112, dVar, c6994qI);
                float f11111 = b.f67348r;
                i iVarN11 = C2062f1.n(aVar2, f11111);
                InterfaceC5434a0 interfaceC5434a0D11113 = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode111113 = Long.hashCode(c6994qI.f86140T);
                J0 j0T111113 = c6994qI.T();
                i iVarC111113 = O0.h.c(iVarN11, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D11113, cVar, c6994qI);
                H1.c(j0T111113, eVar, c6994qI);
                C1366x.f(iHashCode111113, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC111113, dVar, c6994qI);
                f(R.drawable.ic_widgets_appicon_note, BR.showMoreOptionsButton, qVar.f75644c, C2062f1.n(aVar2, f11111 * 0.6f), c6994qI);
                k.g(c6994qI, true, true, false);
                i iVarE112 = C2062f1.e(aVar2, 1.0f);
                C2103z c2103zA11 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode111114 = Long.hashCode(c6994qI.f86140T);
                J0 j0T111114 = c6994qI.T();
                i iVarC111114 = O0.h.c(iVarE112, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA11, cVar, c6994qI);
                H1.c(j0T111114, eVar, c6994qI);
                C1366x.f(iHashCode111114, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC111114, dVar, c6994qI);
                c6994qI.P(-1658717228);
                if (z14) {
                    str7 = str5;
                } else {
                    str7 = str5;
                }
                c6994qI.Y(false);
                if (str6 != null) {
                    c6994qI.P(119543366);
                    float f11112 = b.f67310F;
                    M.c(C2062f1.f(aVar2, f11112), c6994qI);
                    i iVarF112 = O0.f(C2062f1.e(aVar2, 1.0f), f11112);
                    InterfaceC5434a0 interfaceC5434a0D11114 = C2076l.d(O0.c.a.f14346h, false);
                    int iHashCode111115 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T111115 = c6994qI.T();
                    i iVarC111115 = O0.h.c(iVarF112, c6994qI);
                    c6994qI.G();
                    String str112 = str7;
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D11114, cVar, c6994qI);
                    H1.c(j0T111115, eVar, c6994qI);
                    C1366x.f(iHashCode111115, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC111115, dVar, c6994qI);
                    str9 = str6;
                    str8 = str112;
                    S5.b(str9, C2062f1.e(aVar2, 1.0f), qVar.f75643b, q.k(15), null, D1.p.f2518e, null, 0L, null, new K1.h(3), 0L, 0, false, 2, 0, null, null, c6994qI, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                    c6994qI = c6994qI;
                    c6994qI.Y(true);
                    M.c(C2062f1.f(aVar2, f11112), c6994qI);
                    c6994qI.Y(false);
                    hVar2 = hVar;
                } else {
                    str8 = str7;
                    str9 = str6;
                    c6994qI.P(120401074);
                    hVar2 = hVar;
                    B0.g((i18 >> 15) & 14, hVar2, c6994qI, false);
                }
                c6994qI.Y(true);
                c6994qI.Y(true);
                str10 = str8;
                str11 = str9;
                z15 = true;
                z16 = z14;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: sc.r
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        h hVar3 = hVar2;
                        y.b(str10, z16, z15, str11, hVar3, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        z12 = z10;
        i15 = i12 | 3072;
        i16 = i11 & 16;
        if (i16 != 0) {
            if ((i10 & 24576) == 0) {
                str4 = str2;
                if (c6994qI.O(str4)) {
                    i17 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i17 = C.ROLE_FLAG_EASY_TO_READ;
                }
                i15 |= i17;
            }
            if ((196608 & i10) == 0) {
                if (c6994qI.C(hVar2)) {
                    i19 = 131072;
                } else {
                    i19 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i15 |= i19;
            }
            i18 = i15;
            if ((74899 & i18) == 74898) {
                if (i20 != 0) {
                    str3 = null;
                }
                if (i13 != 0) {
                    z13 = true;
                } else {
                    z13 = z12;
                }
                if (i16 != 0) {
                    str4 = null;
                }
                qVar = (q) c6994qI.y(A.f75595a);
                i iVarF113 = f.f(C2062f1.v(C2062f1.e(aVar2, 1.0f), null, 3), p003a0.h.a(b.f67342k));
                InterfaceC5434a0 interfaceC5434a0D11115 = C2076l.d(O0.c.a.f14339a, false);
                str5 = str3;
                int iHashCode111116 = Long.hashCode(c6994qI.f86140T);
                J0 j0T111116 = c6994qI.T();
                i iVarC111116 = O0.h.c(iVarF113, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                cVar = InterfaceC5563g.a.f66771f;
                H1.c(interfaceC5434a0D11115, cVar, c6994qI);
                eVar = InterfaceC5563g.a.f66770e;
                H1.c(j0T111116, eVar, c6994qI);
                Integer numValueOf12 = Integer.valueOf(iHashCode111116);
                bVar = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf12, bVar);
                c0784a = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a);
                dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC111116, dVar, c6994qI);
                str6 = str4;
                z14 = z13;
                e(R.drawable.appwidget_background, qVar.f75645d, C2086q.f18836a.b(), c6994qI, 6);
                c6994qI.P(-219945627);
                i iVarE113 = C2062f1.e(aVar2, 1.0f);
                float f11113 = b.f67349s;
                i iVarJ12 = O0.j(iVarE113, 0.0f, f11113, f11113, 0.0f, 9);
                InterfaceC5434a0 interfaceC5434a0D11116 = C2076l.d(O0.c.a.f14341c, false);
                int iHashCode111117 = Long.hashCode(c6994qI.f86140T);
                J0 j0T111117 = c6994qI.T();
                i iVarC111117 = O0.h.c(iVarJ12, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D11116, cVar, c6994qI);
                H1.c(j0T111117, eVar, c6994qI);
                C1366x.f(iHashCode111117, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC111117, dVar, c6994qI);
                float f11114 = b.f67348r;
                i iVarN12 = C2062f1.n(aVar2, f11114);
                InterfaceC5434a0 interfaceC5434a0D11117 = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode111118 = Long.hashCode(c6994qI.f86140T);
                J0 j0T111118 = c6994qI.T();
                i iVarC111118 = O0.h.c(iVarN12, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D11117, cVar, c6994qI);
                H1.c(j0T111118, eVar, c6994qI);
                C1366x.f(iHashCode111118, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC111118, dVar, c6994qI);
                f(R.drawable.ic_widgets_appicon_note, BR.showMoreOptionsButton, qVar.f75644c, C2062f1.n(aVar2, f11114 * 0.6f), c6994qI);
                k.g(c6994qI, true, true, false);
                i iVarE114 = C2062f1.e(aVar2, 1.0f);
                C2103z c2103zA12 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode111119 = Long.hashCode(c6994qI.f86140T);
                J0 j0T111119 = c6994qI.T();
                i iVarC111119 = O0.h.c(iVarE114, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA12, cVar, c6994qI);
                H1.c(j0T111119, eVar, c6994qI);
                C1366x.f(iHashCode111119, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC111119, dVar, c6994qI);
                c6994qI.P(-1658717228);
                if (z14) {
                    str7 = str5;
                } else {
                    str7 = str5;
                }
                c6994qI.Y(false);
                if (str6 != null) {
                    c6994qI.P(119543366);
                    float f11115 = b.f67310F;
                    M.c(C2062f1.f(aVar2, f11115), c6994qI);
                    i iVarF114 = O0.f(C2062f1.e(aVar2, 1.0f), f11115);
                    InterfaceC5434a0 interfaceC5434a0D11118 = C2076l.d(O0.c.a.f14346h, false);
                    int iHashCode1111110 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T1111110 = c6994qI.T();
                    i iVarC1111110 = O0.h.c(iVarF114, c6994qI);
                    c6994qI.G();
                    String str113 = str7;
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D11118, cVar, c6994qI);
                    H1.c(j0T1111110, eVar, c6994qI);
                    C1366x.f(iHashCode1111110, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC1111110, dVar, c6994qI);
                    str9 = str6;
                    str8 = str113;
                    S5.b(str9, C2062f1.e(aVar2, 1.0f), qVar.f75643b, q.k(15), null, D1.p.f2518e, null, 0L, null, new K1.h(3), 0L, 0, false, 2, 0, null, null, c6994qI, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                    c6994qI = c6994qI;
                    c6994qI.Y(true);
                    M.c(C2062f1.f(aVar2, f11115), c6994qI);
                    c6994qI.Y(false);
                    hVar2 = hVar;
                } else {
                    str8 = str7;
                    str9 = str6;
                    c6994qI.P(120401074);
                    hVar2 = hVar;
                    B0.g((i18 >> 15) & 14, hVar2, c6994qI, false);
                }
                c6994qI.Y(true);
                c6994qI.Y(true);
                str10 = str8;
                str11 = str9;
                z15 = true;
                z16 = z14;
            } else {
                if (i20 != 0) {
                    str3 = null;
                }
                if (i13 != 0) {
                    z13 = true;
                } else {
                    z13 = z12;
                }
                if (i16 != 0) {
                    str4 = null;
                }
                qVar = (q) c6994qI.y(A.f75595a);
                i iVarF115 = f.f(C2062f1.v(C2062f1.e(aVar2, 1.0f), null, 3), p003a0.h.a(b.f67342k));
                InterfaceC5434a0 interfaceC5434a0D11119 = C2076l.d(O0.c.a.f14339a, false);
                str5 = str3;
                int iHashCode1111111 = Long.hashCode(c6994qI.f86140T);
                J0 j0T1111111 = c6994qI.T();
                i iVarC1111111 = O0.h.c(iVarF115, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                cVar = InterfaceC5563g.a.f66771f;
                H1.c(interfaceC5434a0D11119, cVar, c6994qI);
                eVar = InterfaceC5563g.a.f66770e;
                H1.c(j0T1111111, eVar, c6994qI);
                Integer numValueOf13 = Integer.valueOf(iHashCode1111111);
                bVar = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf13, bVar);
                c0784a = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a);
                dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC1111111, dVar, c6994qI);
                str6 = str4;
                z14 = z13;
                e(R.drawable.appwidget_background, qVar.f75645d, C2086q.f18836a.b(), c6994qI, 6);
                c6994qI.P(-219945627);
                i iVarE115 = C2062f1.e(aVar2, 1.0f);
                float f11116 = b.f67349s;
                i iVarJ13 = O0.j(iVarE115, 0.0f, f11116, f11116, 0.0f, 9);
                InterfaceC5434a0 interfaceC5434a0D111110 = C2076l.d(O0.c.a.f14341c, false);
                int iHashCode1111112 = Long.hashCode(c6994qI.f86140T);
                J0 j0T1111112 = c6994qI.T();
                i iVarC1111112 = O0.h.c(iVarJ13, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D111110, cVar, c6994qI);
                H1.c(j0T1111112, eVar, c6994qI);
                C1366x.f(iHashCode1111112, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC1111112, dVar, c6994qI);
                float f11117 = b.f67348r;
                i iVarN13 = C2062f1.n(aVar2, f11117);
                InterfaceC5434a0 interfaceC5434a0D111111 = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode1111113 = Long.hashCode(c6994qI.f86140T);
                J0 j0T1111113 = c6994qI.T();
                i iVarC1111113 = O0.h.c(iVarN13, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D111111, cVar, c6994qI);
                H1.c(j0T1111113, eVar, c6994qI);
                C1366x.f(iHashCode1111113, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC1111113, dVar, c6994qI);
                f(R.drawable.ic_widgets_appicon_note, BR.showMoreOptionsButton, qVar.f75644c, C2062f1.n(aVar2, f11117 * 0.6f), c6994qI);
                k.g(c6994qI, true, true, false);
                i iVarE116 = C2062f1.e(aVar2, 1.0f);
                C2103z c2103zA13 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode1111114 = Long.hashCode(c6994qI.f86140T);
                J0 j0T1111114 = c6994qI.T();
                i iVarC1111114 = O0.h.c(iVarE116, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA13, cVar, c6994qI);
                H1.c(j0T1111114, eVar, c6994qI);
                C1366x.f(iHashCode1111114, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC1111114, dVar, c6994qI);
                c6994qI.P(-1658717228);
                if (z14) {
                    str7 = str5;
                } else {
                    str7 = str5;
                }
                c6994qI.Y(false);
                if (str6 != null) {
                    c6994qI.P(119543366);
                    float f11118 = b.f67310F;
                    M.c(C2062f1.f(aVar2, f11118), c6994qI);
                    i iVarF116 = O0.f(C2062f1.e(aVar2, 1.0f), f11118);
                    InterfaceC5434a0 interfaceC5434a0D111112 = C2076l.d(O0.c.a.f14346h, false);
                    int iHashCode1111115 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T1111115 = c6994qI.T();
                    i iVarC1111115 = O0.h.c(iVarF116, c6994qI);
                    c6994qI.G();
                    String str114 = str7;
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D111112, cVar, c6994qI);
                    H1.c(j0T1111115, eVar, c6994qI);
                    C1366x.f(iHashCode1111115, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC1111115, dVar, c6994qI);
                    str9 = str6;
                    str8 = str114;
                    S5.b(str9, C2062f1.e(aVar2, 1.0f), qVar.f75643b, q.k(15), null, D1.p.f2518e, null, 0L, null, new K1.h(3), 0L, 0, false, 2, 0, null, null, c6994qI, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                    c6994qI = c6994qI;
                    c6994qI.Y(true);
                    M.c(C2062f1.f(aVar2, f11118), c6994qI);
                    c6994qI.Y(false);
                    hVar2 = hVar;
                } else {
                    str8 = str7;
                    str9 = str6;
                    c6994qI.P(120401074);
                    hVar2 = hVar;
                    B0.g((i18 >> 15) & 14, hVar2, c6994qI, false);
                }
                c6994qI.Y(true);
                c6994qI.Y(true);
                str10 = str8;
                str11 = str9;
                z15 = true;
                z16 = z14;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: sc.r
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        h hVar3 = hVar2;
                        y.b(str10, z16, z15, str11, hVar3, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i15 = i12 | 27648;
        str4 = str2;
        if ((196608 & i10) == 0) {
            if (c6994qI.C(hVar2)) {
                i19 = 131072;
            } else {
                i19 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i15 |= i19;
        }
        i18 = i15;
        if ((74899 & i18) == 74898) {
            if (i20 != 0) {
                str3 = null;
            }
            if (i13 != 0) {
                z13 = true;
            } else {
                z13 = z12;
            }
            if (i16 != 0) {
                str4 = null;
            }
            qVar = (q) c6994qI.y(A.f75595a);
            i iVarF117 = f.f(C2062f1.v(C2062f1.e(aVar2, 1.0f), null, 3), p003a0.h.a(b.f67342k));
            InterfaceC5434a0 interfaceC5434a0D111113 = C2076l.d(O0.c.a.f14339a, false);
            str5 = str3;
            int iHashCode1111116 = Long.hashCode(c6994qI.f86140T);
            J0 j0T1111116 = c6994qI.T();
            i iVarC1111116 = O0.h.c(iVarF117, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D111113, cVar, c6994qI);
            eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T1111116, eVar, c6994qI);
            Integer numValueOf14 = Integer.valueOf(iHashCode1111116);
            bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf14, bVar);
            c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC1111116, dVar, c6994qI);
            str6 = str4;
            z14 = z13;
            e(R.drawable.appwidget_background, qVar.f75645d, C2086q.f18836a.b(), c6994qI, 6);
            c6994qI.P(-219945627);
            i iVarE117 = C2062f1.e(aVar2, 1.0f);
            float f11119 = b.f67349s;
            i iVarJ14 = O0.j(iVarE117, 0.0f, f11119, f11119, 0.0f, 9);
            InterfaceC5434a0 interfaceC5434a0D111114 = C2076l.d(O0.c.a.f14341c, false);
            int iHashCode1111117 = Long.hashCode(c6994qI.f86140T);
            J0 j0T1111117 = c6994qI.T();
            i iVarC1111117 = O0.h.c(iVarJ14, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D111114, cVar, c6994qI);
            H1.c(j0T1111117, eVar, c6994qI);
            C1366x.f(iHashCode1111117, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC1111117, dVar, c6994qI);
            float f111110 = b.f67348r;
            i iVarN14 = C2062f1.n(aVar2, f111110);
            InterfaceC5434a0 interfaceC5434a0D111115 = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode1111118 = Long.hashCode(c6994qI.f86140T);
            J0 j0T1111118 = c6994qI.T();
            i iVarC1111118 = O0.h.c(iVarN14, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D111115, cVar, c6994qI);
            H1.c(j0T1111118, eVar, c6994qI);
            C1366x.f(iHashCode1111118, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC1111118, dVar, c6994qI);
            f(R.drawable.ic_widgets_appicon_note, BR.showMoreOptionsButton, qVar.f75644c, C2062f1.n(aVar2, f111110 * 0.6f), c6994qI);
            k.g(c6994qI, true, true, false);
            i iVarE118 = C2062f1.e(aVar2, 1.0f);
            C2103z c2103zA14 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode1111119 = Long.hashCode(c6994qI.f86140T);
            J0 j0T1111119 = c6994qI.T();
            i iVarC1111119 = O0.h.c(iVarE118, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA14, cVar, c6994qI);
            H1.c(j0T1111119, eVar, c6994qI);
            C1366x.f(iHashCode1111119, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC1111119, dVar, c6994qI);
            c6994qI.P(-1658717228);
            if (z14) {
                str7 = str5;
            } else {
                str7 = str5;
            }
            c6994qI.Y(false);
            if (str6 != null) {
                c6994qI.P(119543366);
                float f111111 = b.f67310F;
                M.c(C2062f1.f(aVar2, f111111), c6994qI);
                i iVarF118 = O0.f(C2062f1.e(aVar2, 1.0f), f111111);
                InterfaceC5434a0 interfaceC5434a0D111116 = C2076l.d(O0.c.a.f14346h, false);
                int iHashCode11111110 = Long.hashCode(c6994qI.f86140T);
                J0 j0T11111110 = c6994qI.T();
                i iVarC11111110 = O0.h.c(iVarF118, c6994qI);
                c6994qI.G();
                String str115 = str7;
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D111116, cVar, c6994qI);
                H1.c(j0T11111110, eVar, c6994qI);
                C1366x.f(iHashCode11111110, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC11111110, dVar, c6994qI);
                str9 = str6;
                str8 = str115;
                S5.b(str9, C2062f1.e(aVar2, 1.0f), qVar.f75643b, q.k(15), null, D1.p.f2518e, null, 0L, null, new K1.h(3), 0L, 0, false, 2, 0, null, null, c6994qI, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                c6994qI = c6994qI;
                c6994qI.Y(true);
                M.c(C2062f1.f(aVar2, f111111), c6994qI);
                c6994qI.Y(false);
                hVar2 = hVar;
            } else {
                str8 = str7;
                str9 = str6;
                c6994qI.P(120401074);
                hVar2 = hVar;
                B0.g((i18 >> 15) & 14, hVar2, c6994qI, false);
            }
            c6994qI.Y(true);
            c6994qI.Y(true);
            str10 = str8;
            str11 = str9;
            z15 = true;
            z16 = z14;
        } else {
            if (i20 != 0) {
                str3 = null;
            }
            if (i13 != 0) {
                z13 = true;
            } else {
                z13 = z12;
            }
            if (i16 != 0) {
                str4 = null;
            }
            qVar = (q) c6994qI.y(A.f75595a);
            i iVarF119 = f.f(C2062f1.v(C2062f1.e(aVar2, 1.0f), null, 3), p003a0.h.a(b.f67342k));
            InterfaceC5434a0 interfaceC5434a0D111117 = C2076l.d(O0.c.a.f14339a, false);
            str5 = str3;
            int iHashCode11111111 = Long.hashCode(c6994qI.f86140T);
            J0 j0T11111111 = c6994qI.T();
            i iVarC11111111 = O0.h.c(iVarF119, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D111117, cVar, c6994qI);
            eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T11111111, eVar, c6994qI);
            Integer numValueOf15 = Integer.valueOf(iHashCode11111111);
            bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf15, bVar);
            c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC11111111, dVar, c6994qI);
            str6 = str4;
            z14 = z13;
            e(R.drawable.appwidget_background, qVar.f75645d, C2086q.f18836a.b(), c6994qI, 6);
            c6994qI.P(-219945627);
            i iVarE119 = C2062f1.e(aVar2, 1.0f);
            float f111112 = b.f67349s;
            i iVarJ15 = O0.j(iVarE119, 0.0f, f111112, f111112, 0.0f, 9);
            InterfaceC5434a0 interfaceC5434a0D111118 = C2076l.d(O0.c.a.f14341c, false);
            int iHashCode11111112 = Long.hashCode(c6994qI.f86140T);
            J0 j0T11111112 = c6994qI.T();
            i iVarC11111112 = O0.h.c(iVarJ15, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D111118, cVar, c6994qI);
            H1.c(j0T11111112, eVar, c6994qI);
            C1366x.f(iHashCode11111112, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC11111112, dVar, c6994qI);
            float f111113 = b.f67348r;
            i iVarN15 = C2062f1.n(aVar2, f111113);
            InterfaceC5434a0 interfaceC5434a0D111119 = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode11111113 = Long.hashCode(c6994qI.f86140T);
            J0 j0T11111113 = c6994qI.T();
            i iVarC11111113 = O0.h.c(iVarN15, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D111119, cVar, c6994qI);
            H1.c(j0T11111113, eVar, c6994qI);
            C1366x.f(iHashCode11111113, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC11111113, dVar, c6994qI);
            f(R.drawable.ic_widgets_appicon_note, BR.showMoreOptionsButton, qVar.f75644c, C2062f1.n(aVar2, f111113 * 0.6f), c6994qI);
            k.g(c6994qI, true, true, false);
            i iVarE1110 = C2062f1.e(aVar2, 1.0f);
            C2103z c2103zA15 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode11111114 = Long.hashCode(c6994qI.f86140T);
            J0 j0T11111114 = c6994qI.T();
            i iVarC11111114 = O0.h.c(iVarE1110, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA15, cVar, c6994qI);
            H1.c(j0T11111114, eVar, c6994qI);
            C1366x.f(iHashCode11111114, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC11111114, dVar, c6994qI);
            c6994qI.P(-1658717228);
            if (z14) {
                str7 = str5;
            } else {
                str7 = str5;
            }
            c6994qI.Y(false);
            if (str6 != null) {
                c6994qI.P(119543366);
                float f111114 = b.f67310F;
                M.c(C2062f1.f(aVar2, f111114), c6994qI);
                i iVarF1110 = O0.f(C2062f1.e(aVar2, 1.0f), f111114);
                InterfaceC5434a0 interfaceC5434a0D1111110 = C2076l.d(O0.c.a.f14346h, false);
                int iHashCode11111115 = Long.hashCode(c6994qI.f86140T);
                J0 j0T11111115 = c6994qI.T();
                i iVarC11111115 = O0.h.c(iVarF1110, c6994qI);
                c6994qI.G();
                String str116 = str7;
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D1111110, cVar, c6994qI);
                H1.c(j0T11111115, eVar, c6994qI);
                C1366x.f(iHashCode11111115, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC11111115, dVar, c6994qI);
                str9 = str6;
                str8 = str116;
                S5.b(str9, C2062f1.e(aVar2, 1.0f), qVar.f75643b, q.k(15), null, D1.p.f2518e, null, 0L, null, new K1.h(3), 0L, 0, false, 2, 0, null, null, c6994qI, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                c6994qI = c6994qI;
                c6994qI.Y(true);
                M.c(C2062f1.f(aVar2, f111114), c6994qI);
                c6994qI.Y(false);
                hVar2 = hVar;
            } else {
                str8 = str7;
                str9 = str6;
                c6994qI.P(120401074);
                hVar2 = hVar;
                B0.g((i18 >> 15) & 14, hVar2, c6994qI, false);
            }
            c6994qI.Y(true);
            c6994qI.Y(true);
            str10 = str8;
            str11 = str9;
            z15 = true;
            z16 = z14;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: sc.r
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar3 = hVar2;
                    y.b(str10, z16, z15, str11, hVar3, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x01a3  */
    public static final void c(k item, InterfaceC6988n interfaceC6988n, int i10) {
        boolean z10;
        boolean z11;
        String string;
        float f10 = b.f67307C;
        l.g(item, "item");
        C6994q c6994qI = interfaceC6988n.i(972379127);
        int i11 = (c6994qI.O(item) ? 4 : 2) | i10;
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            q qVar = (q) c6994qI.y(A.f75595a);
            float f11 = ((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)).getResources().getConfiguration().fontScale;
            i.a aVar = i.a.f14365a;
            float f12 = b.f67343m;
            i iVarF = O0.f(C2062f1.s(aVar, (2 * f12) + f10), f12);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14351n, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarF, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = O0.h.c(aVar, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            a(item.f75619d, h(f10, item.f75623h, c6994qI, 6), item.f75624i, c6994qI, 0);
            c6994qI.P(-674071525);
            if (item.f75621f != null) {
                i iVarN = C2062f1.n(aVar, f10);
                float f13 = b.w;
                i iVarJ = O0.j(iVarN, 0.0f, 0.0f, f13, f13, 3);
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14347i, false);
                int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                J0 j0T3 = c6994qI.T();
                i iVarC3 = O0.h.c(iVarJ, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D2, cVar, c6994qI);
                H1.c(j0T3, eVar, c6994qI);
                C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC3, dVar, c6994qI);
                c6994qI.P(17634262);
                boolean z12 = (i11 & 14) == 4;
                Object objA = c6994qI.A();
                if (z12 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new W(item, 13);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                e.b((p308oi.l) objA, C2062f1.n(aVar, b.f67318N), null, c6994qI, 48, 4);
                z10 = true;
                c6994qI.Y(true);
            } else {
                z10 = true;
            }
            c6994qI.Y(false);
            c6994qI.Y(z10);
            c6994qI.P(-159196859);
            String str = item.f75616a;
            if (str != null) {
                M.c(C2062f1.f(aVar, b.f67352v), c6994qI);
                if (item.f75622g) {
                    O.f65263a.getClass();
                    SpannableString spannableStringB = O.b(str);
                    if (spannableStringB == null || (string = spannableStringB.toString()) == null) {
                        string = str;
                    }
                } else {
                    string = str;
                }
                z11 = false;
                S5.b(string, C2062f1.e(aVar, 1.0f), qVar.f75642a, q.k(12), null, D1.p.f2518e, null, 0L, null, new K1.h(3), 0L, 2, false, f11 > 1.5f ? 3 : 2, 0, null, null, c6994qI, 1597488, BR.showDescription, 240552);
                c6994qI = c6994qI;
            } else {
                z11 = false;
            }
            c6994qI.Y(z11);
            c6994qI.Y(z10);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new j(item, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0362  */
    /* JADX WARN: Code duplicated, block: B:104:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:106:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:110:0x0408  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:34:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:46:0x0134  */
    /* JADX WARN: Code duplicated, block: B:47:0x0138  */
    /* JADX WARN: Code duplicated, block: B:50:0x0151  */
    /* JADX WARN: Code duplicated, block: B:54:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:57:0x0202  */
    /* JADX WARN: Code duplicated, block: B:64:0x0212  */
    /* JADX WARN: Code duplicated, block: B:68:0x021d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0252  */
    /* JADX WARN: Code duplicated, block: B:72:0x0256  */
    /* JADX WARN: Code duplicated, block: B:75:0x0276  */
    /* JADX WARN: Code duplicated, block: B:79:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:82:0x0303  */
    /* JADX WARN: Code duplicated, block: B:84:0x030e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0316  */
    /* JADX WARN: Code duplicated, block: B:88:0x0318  */
    /* JADX WARN: Code duplicated, block: B:89:0x031a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0329  */
    /* JADX WARN: Code duplicated, block: B:95:0x032f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [int] */
    /* JADX WARN: Type inference failed for: r23v3 */
    public static final void d(final k item, float f10, boolean z10, boolean z11, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        float f11;
        int i12;
        boolean z12;
        int i13;
        int i14;
        float f12;
        boolean z13;
        q qVar;
        i.a aVar;
        float f13;
        E.a aVar2;
        InterfaceC5563g.a.c cVar;
        InterfaceC5563g.a.b bVar;
        InterfaceC5563g.a.C0784a c0784a;
        InterfaceC5563g.a.d dVar;
        float f14;
        i.a aVar3;
        q qVar2;
        float f15;
        InterfaceC5563g.a.d dVar2;
        InterfaceC5563g.a.c cVar2;
        String str;
        boolean z14;
        InterfaceC5563g.a.d dVar3;
        String str2;
        String str3;
        boolean z15;
        float f16;
        InterfaceC5563g.a.b bVar2;
        InterfaceC5563g.a.d dVar4;
        InterfaceC5563g.a.C0784a c0784a2;
        q qVar3;
        boolean z16;
        String str4;
        String string;
        final boolean z17;
        final boolean z18;
        final float f17;
        SpannableString spannableStringB;
        Integer num;
        S0 s0A0;
        l.g(item, "item");
        C6994q c6994qI = interfaceC6988n.i(-170437637);
        int i15 = (c6994qI.O(item) ? 4 : 2) | i10;
        int i16 = i11 & 2;
        if (i16 == 0) {
            if ((i10 & 48) == 0) {
                f11 = f10;
                i15 |= c6994qI.d(f11) ? 32 : 16;
            }
            i12 = i11 & 4;
            if (i12 != 0) {
                if ((i10 & BR.showDescription) == 0) {
                    z12 = z10;
                    if (c6994qI.c(z12)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i15 |= i13;
                }
                i14 = i15 | 3072;
                if ((i14 & 1171) == 1170 || !c6994qI.j()) {
                    if (i16 != 0) {
                        f12 = b.f67353x;
                    } else {
                        f12 = f11;
                    }
                    if (i12 != 0) {
                        z13 = false;
                    } else {
                        z13 = z12;
                    }
                    qVar = (q) c6994qI.y(A.f75595a);
                    float f18 = ((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)).getResources().getConfiguration().fontScale;
                    aVar = i.a.f14365a;
                    i iVarE = C2062f1.e(aVar, 1.0f);
                    f13 = b.f67343m;
                    i iVarH = O0.h(iVarE, f13, 0.0f, 2);
                    O0.e.b bVar3 = O0.c.a.f14349k;
                    C2057e.k kVar = C2057e.f18731a;
                    C2047a1 c2047a1A = Y0.a(kVar, bVar3, c6994qI, 48);
                    int iHashCode = Long.hashCode(c6994qI.f86140T);
                    J0 j0T = c6994qI.T();
                    i iVarC = O0.h.c(iVarH, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar2 = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    cVar = InterfaceC5563g.a.f66771f;
                    H1.c(c2047a1A, cVar, c6994qI);
                    InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
                    H1.c(j0T, eVar, c6994qI);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    bVar = InterfaceC5563g.a.f66772g;
                    H1.a(c6994qI, numValueOf, bVar);
                    c0784a = InterfaceC5563g.a.f66773h;
                    H1.b(c6994qI, c0784a);
                    dVar = InterfaceC5563g.a.f66769d;
                    H1.c(iVarC, dVar, c6994qI);
                    f14 = f12;
                    i iVarJ = O0.j(C2062f1.e(aVar, 1.0f), b.f67344n, f13, 0.0f, f13, 4);
                    C2047a1 c2047a1A2 = Y0.a(kVar, bVar3, c6994qI, 48);
                    int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T2 = c6994qI.T();
                    i iVarC2 = O0.h.c(iVarJ, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(c2047a1A2, cVar, c6994qI);
                    H1.c(j0T2, eVar, c6994qI);
                    C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC2, dVar, c6994qI);
                    c6994qI.P(1028170295);
                    if (z13 || (num = item.f75620e) == null) {
                        aVar3 = aVar;
                        qVar2 = qVar;
                        f15 = f13;
                        dVar2 = dVar;
                        cVar2 = cVar;
                    } else {
                        qVar2 = qVar;
                        dVar2 = dVar;
                        aVar3 = aVar;
                        f15 = f13;
                        cVar2 = cVar;
                        S5.b(num.toString(), C2062f1.s(aVar, 18), qVar.f75642a, q.k(15), null, D1.p.f2518e, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, null, c6994qI, 1597488, 0, 261032);
                        c6994qI = c6994qI;
                        M.c(C2062f1.s(aVar3, f15), c6994qI);
                    }
                    c6994qI.Y(false);
                    a(item.f75619d, h(f14, item.f75623h, c6994qI, (i14 >> 3) & 14), item.f75624i, c6994qI, 0);
                    str = item.f75617b;
                    if (str != null || A.Q(str) || f18 >= 1.5f) {
                        z14 = false;
                    } else {
                        z14 = true;
                    }
                    if (1.0f <= 0.0d) {
                        a.a("invalid weight; must be greater than zero");
                    }
                    i iVarJ2 = O0.j(new C2100x0(1.0f, true), b.l, 0.0f, b.f67345o, 0.0f, 10);
                    C2103z c2103zA = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                    int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T3 = c6994qI.T();
                    i iVarC3 = O0.h.c(iVarJ2, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(c2103zA, cVar2, c6994qI);
                    H1.c(j0T3, eVar, c6994qI);
                    C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
                    dVar3 = dVar2;
                    H1.c(iVarC3, dVar3, c6994qI);
                    c6994qI.P(571296869);
                    str2 = item.f75618c;
                    if (str2 != null || r18 > 1.2f) {
                        str3 = str;
                        z15 = true;
                        f16 = f14;
                        bVar2 = bVar;
                        dVar4 = dVar3;
                        c0784a2 = c0784a;
                        qVar3 = qVar2;
                    } else {
                        q qVar4 = qVar2;
                        C6994q c6994q = c6994qI;
                        f16 = f14;
                        c0784a2 = c0784a;
                        bVar2 = bVar;
                        qVar3 = qVar4;
                        str3 = str;
                        dVar4 = dVar3;
                        z15 = true;
                        S5.b(str2, null, qVar4.f75643b, q.k(11), null, D1.p.f2518e, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c6994q, 1597440, 24960, 241578);
                        c6994qI = c6994q;
                    }
                    c6994qI.Y(false);
                    z16 = item.f75622g;
                    str4 = item.f75616a;
                    if (z16) {
                        O.f65263a.getClass();
                        spannableStringB = O.b(str4);
                        if (spannableStringB != null || (string = spannableStringB.toString()) == null) {
                            if (str4 == null) {
                                string = "";
                            } else {
                                string = str4;
                            }
                        }
                    } else if (str4 == null) {
                        string = "";
                    } else {
                        string = str4;
                    }
                    C6994q c6994q2 = c6994qI;
                    S5.b(string, null, qVar3.f75642a, q.k(15), null, D1.p.f2518e, null, 0L, null, null, 0L, 2, false, ((str3 != null || A.Q(str3)) && r18 < 1.5f) ? 2 : z15, 0, null, null, c6994q2, 1597440, BR.showDescription, 241578);
                    c6994qI = c6994q2;
                    c6994qI.P(571333995);
                    if (z14) {
                        l.d(str3);
                        S5.b(str3, null, qVar3.f75643b, q.k(15), null, D1.p.f2517d, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c6994qI, 1597440, 24960, 241578);
                        c6994qI = c6994qI;
                    }
                    c6994qI.Y(false);
                    c6994qI.Y(z15);
                    c6994qI.P(1028258302);
                    i iVarF = O0.f(aVar3, f15);
                    InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                    int iHashCode4 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T4 = c6994qI.T();
                    i iVarC4 = O0.h.c(iVarF, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D, cVar2, c6994qI);
                    H1.c(j0T4, eVar, c6994qI);
                    C1366x.f(iHashCode4, c6994qI, bVar2, c6994qI, c0784a2);
                    H1.c(iVarC4, dVar4, c6994qI);
                    f(R.drawable.appwidget_ellipse_play, BR.showMoreOptionsButton, qVar3.f75643b, C2062f1.n(aVar3, b.f67317M), c6994qI);
                    c6994qI.Y(z15);
                    c6994qI.Y(false);
                    c6994qI.Y(z15);
                    c6994qI.Y(z15);
                    z17 = z15;
                    z18 = z13;
                    f17 = f16;
                } else {
                    c6994qI.I();
                    f17 = f11;
                    z18 = z12;
                    z17 = z11;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: sc.s
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i10 | 1);
                            boolean z19 = z17;
                            y.d(item, f17, z18, z19, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i15 |= BR.showDescription;
            z12 = z10;
            i14 = i15 | 3072;
            if ((i14 & 1171) == 1170) {
                if (i16 != 0) {
                    f12 = b.f67353x;
                } else {
                    f12 = f11;
                }
                if (i12 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                qVar = (q) c6994qI.y(A.f75595a);
                float f19 = ((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)).getResources().getConfiguration().fontScale;
                aVar = i.a.f14365a;
                i iVarE2 = C2062f1.e(aVar, 1.0f);
                f13 = b.f67343m;
                i iVarH2 = O0.h(iVarE2, f13, 0.0f, 2);
                O0.e.b bVar4 = O0.c.a.f14349k;
                C2057e.k kVar2 = C2057e.f18731a;
                C2047a1 c2047a1A3 = Y0.a(kVar2, bVar4, c6994qI, 48);
                int iHashCode5 = Long.hashCode(c6994qI.f86140T);
                J0 j0T5 = c6994qI.T();
                i iVarC5 = O0.h.c(iVarH2, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                cVar = InterfaceC5563g.a.f66771f;
                H1.c(c2047a1A3, cVar, c6994qI);
                InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
                H1.c(j0T5, eVar2, c6994qI);
                Integer numValueOf2 = Integer.valueOf(iHashCode5);
                bVar = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf2, bVar);
                c0784a = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a);
                dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC5, dVar, c6994qI);
                f14 = f12;
                i iVarJ3 = O0.j(C2062f1.e(aVar, 1.0f), b.f67344n, f13, 0.0f, f13, 4);
                C2047a1 c2047a1A4 = Y0.a(kVar2, bVar4, c6994qI, 48);
                int iHashCode6 = Long.hashCode(c6994qI.f86140T);
                J0 j0T6 = c6994qI.T();
                i iVarC6 = O0.h.c(iVarJ3, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(c2047a1A4, cVar, c6994qI);
                H1.c(j0T6, eVar2, c6994qI);
                C1366x.f(iHashCode6, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC6, dVar, c6994qI);
                c6994qI.P(1028170295);
                if (z13) {
                    aVar3 = aVar;
                    qVar2 = qVar;
                    f15 = f13;
                    dVar2 = dVar;
                    cVar2 = cVar;
                } else {
                    aVar3 = aVar;
                    qVar2 = qVar;
                    f15 = f13;
                    dVar2 = dVar;
                    cVar2 = cVar;
                }
                c6994qI.Y(false);
                a(item.f75619d, h(f14, item.f75623h, c6994qI, (i14 >> 3) & 14), item.f75624i, c6994qI, 0);
                str = item.f75617b;
                if (str != null) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (1.0f <= 0.0d) {
                    a.a("invalid weight; must be greater than zero");
                }
                i iVarJ4 = O0.j(new C2100x0(1.0f, true), b.l, 0.0f, b.f67345o, 0.0f, 10);
                C2103z c2103zA2 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                int iHashCode7 = Long.hashCode(c6994qI.f86140T);
                J0 j0T7 = c6994qI.T();
                i iVarC7 = O0.h.c(iVarJ4, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA2, cVar2, c6994qI);
                H1.c(j0T7, eVar2, c6994qI);
                C1366x.f(iHashCode7, c6994qI, bVar, c6994qI, c0784a);
                dVar3 = dVar2;
                H1.c(iVarC7, dVar3, c6994qI);
                c6994qI.P(571296869);
                str2 = item.f75618c;
                if (str2 != null) {
                    str3 = str;
                    z15 = true;
                    f16 = f14;
                    bVar2 = bVar;
                    dVar4 = dVar3;
                    c0784a2 = c0784a;
                    qVar3 = qVar2;
                } else {
                    str3 = str;
                    z15 = true;
                    f16 = f14;
                    bVar2 = bVar;
                    dVar4 = dVar3;
                    c0784a2 = c0784a;
                    qVar3 = qVar2;
                }
                c6994qI.Y(false);
                z16 = item.f75622g;
                str4 = item.f75616a;
                if (z16) {
                    O.f65263a.getClass();
                    spannableStringB = O.b(str4);
                    if (spannableStringB != null) {
                    }
                    if (str4 == null) {
                        string = "";
                    } else {
                        string = str4;
                    }
                } else if (str4 == null) {
                    string = "";
                } else {
                    string = str4;
                }
                C6994q c6994q3 = c6994qI;
                S5.b(string, null, qVar3.f75642a, q.k(15), null, D1.p.f2518e, null, 0L, null, null, 0L, 2, false, ((str3 != null || A.Q(str3)) && r18 < 1.5f) ? 2 : z15, 0, null, null, c6994q3, 1597440, BR.showDescription, 241578);
                c6994qI = c6994q3;
                c6994qI.P(571333995);
                if (z14) {
                    l.d(str3);
                    S5.b(str3, null, qVar3.f75643b, q.k(15), null, D1.p.f2517d, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c6994qI, 1597440, 24960, 241578);
                    c6994qI = c6994qI;
                }
                c6994qI.Y(false);
                c6994qI.Y(z15);
                c6994qI.P(1028258302);
                i iVarF2 = O0.f(aVar3, f15);
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode8 = Long.hashCode(c6994qI.f86140T);
                J0 j0T8 = c6994qI.T();
                i iVarC8 = O0.h.c(iVarF2, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D2, cVar2, c6994qI);
                H1.c(j0T8, eVar2, c6994qI);
                C1366x.f(iHashCode8, c6994qI, bVar2, c6994qI, c0784a2);
                H1.c(iVarC8, dVar4, c6994qI);
                f(R.drawable.appwidget_ellipse_play, BR.showMoreOptionsButton, qVar3.f75643b, C2062f1.n(aVar3, b.f67317M), c6994qI);
                c6994qI.Y(z15);
                c6994qI.Y(false);
                c6994qI.Y(z15);
                c6994qI.Y(z15);
                z17 = z15;
                z18 = z13;
                f17 = f16;
            } else {
                if (i16 != 0) {
                    f12 = b.f67353x;
                } else {
                    f12 = f11;
                }
                if (i12 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                qVar = (q) c6994qI.y(A.f75595a);
                float f110 = ((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)).getResources().getConfiguration().fontScale;
                aVar = i.a.f14365a;
                i iVarE3 = C2062f1.e(aVar, 1.0f);
                f13 = b.f67343m;
                i iVarH3 = O0.h(iVarE3, f13, 0.0f, 2);
                O0.e.b bVar5 = O0.c.a.f14349k;
                C2057e.k kVar3 = C2057e.f18731a;
                C2047a1 c2047a1A5 = Y0.a(kVar3, bVar5, c6994qI, 48);
                int iHashCode9 = Long.hashCode(c6994qI.f86140T);
                J0 j0T9 = c6994qI.T();
                i iVarC9 = O0.h.c(iVarH3, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                cVar = InterfaceC5563g.a.f66771f;
                H1.c(c2047a1A5, cVar, c6994qI);
                InterfaceC5563g.a.e eVar3 = InterfaceC5563g.a.f66770e;
                H1.c(j0T9, eVar3, c6994qI);
                Integer numValueOf3 = Integer.valueOf(iHashCode9);
                bVar = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf3, bVar);
                c0784a = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a);
                dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC9, dVar, c6994qI);
                f14 = f12;
                i iVarJ5 = O0.j(C2062f1.e(aVar, 1.0f), b.f67344n, f13, 0.0f, f13, 4);
                C2047a1 c2047a1A6 = Y0.a(kVar3, bVar5, c6994qI, 48);
                int iHashCode10 = Long.hashCode(c6994qI.f86140T);
                J0 j0T10 = c6994qI.T();
                i iVarC10 = O0.h.c(iVarJ5, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(c2047a1A6, cVar, c6994qI);
                H1.c(j0T10, eVar3, c6994qI);
                C1366x.f(iHashCode10, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC10, dVar, c6994qI);
                c6994qI.P(1028170295);
                if (z13) {
                    aVar3 = aVar;
                    qVar2 = qVar;
                    f15 = f13;
                    dVar2 = dVar;
                    cVar2 = cVar;
                } else {
                    aVar3 = aVar;
                    qVar2 = qVar;
                    f15 = f13;
                    dVar2 = dVar;
                    cVar2 = cVar;
                }
                c6994qI.Y(false);
                a(item.f75619d, h(f14, item.f75623h, c6994qI, (i14 >> 3) & 14), item.f75624i, c6994qI, 0);
                str = item.f75617b;
                if (str != null) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (1.0f <= 0.0d) {
                    a.a("invalid weight; must be greater than zero");
                }
                i iVarJ6 = O0.j(new C2100x0(1.0f, true), b.l, 0.0f, b.f67345o, 0.0f, 10);
                C2103z c2103zA3 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                int iHashCode11 = Long.hashCode(c6994qI.f86140T);
                J0 j0T11 = c6994qI.T();
                i iVarC11 = O0.h.c(iVarJ6, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA3, cVar2, c6994qI);
                H1.c(j0T11, eVar3, c6994qI);
                C1366x.f(iHashCode11, c6994qI, bVar, c6994qI, c0784a);
                dVar3 = dVar2;
                H1.c(iVarC11, dVar3, c6994qI);
                c6994qI.P(571296869);
                str2 = item.f75618c;
                if (str2 != null) {
                    str3 = str;
                    z15 = true;
                    f16 = f14;
                    bVar2 = bVar;
                    dVar4 = dVar3;
                    c0784a2 = c0784a;
                    qVar3 = qVar2;
                } else {
                    str3 = str;
                    z15 = true;
                    f16 = f14;
                    bVar2 = bVar;
                    dVar4 = dVar3;
                    c0784a2 = c0784a;
                    qVar3 = qVar2;
                }
                c6994qI.Y(false);
                z16 = item.f75622g;
                str4 = item.f75616a;
                if (z16) {
                    O.f65263a.getClass();
                    spannableStringB = O.b(str4);
                    if (spannableStringB != null) {
                    }
                    if (str4 == null) {
                        string = "";
                    } else {
                        string = str4;
                    }
                } else if (str4 == null) {
                    string = "";
                } else {
                    string = str4;
                }
                C6994q c6994q4 = c6994qI;
                S5.b(string, null, qVar3.f75642a, q.k(15), null, D1.p.f2518e, null, 0L, null, null, 0L, 2, false, ((str3 != null || A.Q(str3)) && r18 < 1.5f) ? 2 : z15, 0, null, null, c6994q4, 1597440, BR.showDescription, 241578);
                c6994qI = c6994q4;
                c6994qI.P(571333995);
                if (z14) {
                    l.d(str3);
                    S5.b(str3, null, qVar3.f75643b, q.k(15), null, D1.p.f2517d, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c6994qI, 1597440, 24960, 241578);
                    c6994qI = c6994qI;
                }
                c6994qI.Y(false);
                c6994qI.Y(z15);
                c6994qI.P(1028258302);
                i iVarF3 = O0.f(aVar3, f15);
                InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode12 = Long.hashCode(c6994qI.f86140T);
                J0 j0T12 = c6994qI.T();
                i iVarC12 = O0.h.c(iVarF3, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D3, cVar2, c6994qI);
                H1.c(j0T12, eVar3, c6994qI);
                C1366x.f(iHashCode12, c6994qI, bVar2, c6994qI, c0784a2);
                H1.c(iVarC12, dVar4, c6994qI);
                f(R.drawable.appwidget_ellipse_play, BR.showMoreOptionsButton, qVar3.f75643b, C2062f1.n(aVar3, b.f67317M), c6994qI);
                c6994qI.Y(z15);
                c6994qI.Y(false);
                c6994qI.Y(z15);
                c6994qI.Y(z15);
                z17 = z15;
                z18 = z13;
                f17 = f16;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: sc.s
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        boolean z19 = z17;
                        y.d(item, f17, z18, z19, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i15 |= 48;
        f11 = f10;
        i12 = i11 & 4;
        if (i12 != 0) {
            if ((i10 & BR.showDescription) == 0) {
                z12 = z10;
                if (c6994qI.c(z12)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i15 |= i13;
            }
            i14 = i15 | 3072;
            if ((i14 & 1171) == 1170) {
                if (i16 != 0) {
                    f12 = b.f67353x;
                } else {
                    f12 = f11;
                }
                if (i12 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                qVar = (q) c6994qI.y(A.f75595a);
                float f111 = ((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)).getResources().getConfiguration().fontScale;
                aVar = i.a.f14365a;
                i iVarE4 = C2062f1.e(aVar, 1.0f);
                f13 = b.f67343m;
                i iVarH4 = O0.h(iVarE4, f13, 0.0f, 2);
                O0.e.b bVar6 = O0.c.a.f14349k;
                C2057e.k kVar4 = C2057e.f18731a;
                C2047a1 c2047a1A7 = Y0.a(kVar4, bVar6, c6994qI, 48);
                int iHashCode13 = Long.hashCode(c6994qI.f86140T);
                J0 j0T13 = c6994qI.T();
                i iVarC13 = O0.h.c(iVarH4, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                cVar = InterfaceC5563g.a.f66771f;
                H1.c(c2047a1A7, cVar, c6994qI);
                InterfaceC5563g.a.e eVar4 = InterfaceC5563g.a.f66770e;
                H1.c(j0T13, eVar4, c6994qI);
                Integer numValueOf4 = Integer.valueOf(iHashCode13);
                bVar = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf4, bVar);
                c0784a = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a);
                dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC13, dVar, c6994qI);
                f14 = f12;
                i iVarJ7 = O0.j(C2062f1.e(aVar, 1.0f), b.f67344n, f13, 0.0f, f13, 4);
                C2047a1 c2047a1A8 = Y0.a(kVar4, bVar6, c6994qI, 48);
                int iHashCode14 = Long.hashCode(c6994qI.f86140T);
                J0 j0T14 = c6994qI.T();
                i iVarC14 = O0.h.c(iVarJ7, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(c2047a1A8, cVar, c6994qI);
                H1.c(j0T14, eVar4, c6994qI);
                C1366x.f(iHashCode14, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC14, dVar, c6994qI);
                c6994qI.P(1028170295);
                if (z13) {
                    aVar3 = aVar;
                    qVar2 = qVar;
                    f15 = f13;
                    dVar2 = dVar;
                    cVar2 = cVar;
                } else {
                    aVar3 = aVar;
                    qVar2 = qVar;
                    f15 = f13;
                    dVar2 = dVar;
                    cVar2 = cVar;
                }
                c6994qI.Y(false);
                a(item.f75619d, h(f14, item.f75623h, c6994qI, (i14 >> 3) & 14), item.f75624i, c6994qI, 0);
                str = item.f75617b;
                if (str != null) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (1.0f <= 0.0d) {
                    a.a("invalid weight; must be greater than zero");
                }
                i iVarJ8 = O0.j(new C2100x0(1.0f, true), b.l, 0.0f, b.f67345o, 0.0f, 10);
                C2103z c2103zA4 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                int iHashCode15 = Long.hashCode(c6994qI.f86140T);
                J0 j0T15 = c6994qI.T();
                i iVarC15 = O0.h.c(iVarJ8, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA4, cVar2, c6994qI);
                H1.c(j0T15, eVar4, c6994qI);
                C1366x.f(iHashCode15, c6994qI, bVar, c6994qI, c0784a);
                dVar3 = dVar2;
                H1.c(iVarC15, dVar3, c6994qI);
                c6994qI.P(571296869);
                str2 = item.f75618c;
                if (str2 != null) {
                    str3 = str;
                    z15 = true;
                    f16 = f14;
                    bVar2 = bVar;
                    dVar4 = dVar3;
                    c0784a2 = c0784a;
                    qVar3 = qVar2;
                } else {
                    str3 = str;
                    z15 = true;
                    f16 = f14;
                    bVar2 = bVar;
                    dVar4 = dVar3;
                    c0784a2 = c0784a;
                    qVar3 = qVar2;
                }
                c6994qI.Y(false);
                z16 = item.f75622g;
                str4 = item.f75616a;
                if (z16) {
                    O.f65263a.getClass();
                    spannableStringB = O.b(str4);
                    if (spannableStringB != null) {
                    }
                    if (str4 == null) {
                        string = "";
                    } else {
                        string = str4;
                    }
                } else if (str4 == null) {
                    string = "";
                } else {
                    string = str4;
                }
                C6994q c6994q5 = c6994qI;
                S5.b(string, null, qVar3.f75642a, q.k(15), null, D1.p.f2518e, null, 0L, null, null, 0L, 2, false, ((str3 != null || A.Q(str3)) && r18 < 1.5f) ? 2 : z15, 0, null, null, c6994q5, 1597440, BR.showDescription, 241578);
                c6994qI = c6994q5;
                c6994qI.P(571333995);
                if (z14) {
                    l.d(str3);
                    S5.b(str3, null, qVar3.f75643b, q.k(15), null, D1.p.f2517d, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c6994qI, 1597440, 24960, 241578);
                    c6994qI = c6994qI;
                }
                c6994qI.Y(false);
                c6994qI.Y(z15);
                c6994qI.P(1028258302);
                i iVarF4 = O0.f(aVar3, f15);
                InterfaceC5434a0 interfaceC5434a0D4 = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode16 = Long.hashCode(c6994qI.f86140T);
                J0 j0T16 = c6994qI.T();
                i iVarC16 = O0.h.c(iVarF4, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D4, cVar2, c6994qI);
                H1.c(j0T16, eVar4, c6994qI);
                C1366x.f(iHashCode16, c6994qI, bVar2, c6994qI, c0784a2);
                H1.c(iVarC16, dVar4, c6994qI);
                f(R.drawable.appwidget_ellipse_play, BR.showMoreOptionsButton, qVar3.f75643b, C2062f1.n(aVar3, b.f67317M), c6994qI);
                c6994qI.Y(z15);
                c6994qI.Y(false);
                c6994qI.Y(z15);
                c6994qI.Y(z15);
                z17 = z15;
                z18 = z13;
                f17 = f16;
            } else {
                if (i16 != 0) {
                    f12 = b.f67353x;
                } else {
                    f12 = f11;
                }
                if (i12 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                qVar = (q) c6994qI.y(A.f75595a);
                float f112 = ((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)).getResources().getConfiguration().fontScale;
                aVar = i.a.f14365a;
                i iVarE5 = C2062f1.e(aVar, 1.0f);
                f13 = b.f67343m;
                i iVarH5 = O0.h(iVarE5, f13, 0.0f, 2);
                O0.e.b bVar7 = O0.c.a.f14349k;
                C2057e.k kVar5 = C2057e.f18731a;
                C2047a1 c2047a1A9 = Y0.a(kVar5, bVar7, c6994qI, 48);
                int iHashCode17 = Long.hashCode(c6994qI.f86140T);
                J0 j0T17 = c6994qI.T();
                i iVarC17 = O0.h.c(iVarH5, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                cVar = InterfaceC5563g.a.f66771f;
                H1.c(c2047a1A9, cVar, c6994qI);
                InterfaceC5563g.a.e eVar5 = InterfaceC5563g.a.f66770e;
                H1.c(j0T17, eVar5, c6994qI);
                Integer numValueOf5 = Integer.valueOf(iHashCode17);
                bVar = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf5, bVar);
                c0784a = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a);
                dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC17, dVar, c6994qI);
                f14 = f12;
                i iVarJ9 = O0.j(C2062f1.e(aVar, 1.0f), b.f67344n, f13, 0.0f, f13, 4);
                C2047a1 c2047a1A10 = Y0.a(kVar5, bVar7, c6994qI, 48);
                int iHashCode18 = Long.hashCode(c6994qI.f86140T);
                J0 j0T18 = c6994qI.T();
                i iVarC18 = O0.h.c(iVarJ9, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(c2047a1A10, cVar, c6994qI);
                H1.c(j0T18, eVar5, c6994qI);
                C1366x.f(iHashCode18, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC18, dVar, c6994qI);
                c6994qI.P(1028170295);
                if (z13) {
                    aVar3 = aVar;
                    qVar2 = qVar;
                    f15 = f13;
                    dVar2 = dVar;
                    cVar2 = cVar;
                } else {
                    aVar3 = aVar;
                    qVar2 = qVar;
                    f15 = f13;
                    dVar2 = dVar;
                    cVar2 = cVar;
                }
                c6994qI.Y(false);
                a(item.f75619d, h(f14, item.f75623h, c6994qI, (i14 >> 3) & 14), item.f75624i, c6994qI, 0);
                str = item.f75617b;
                if (str != null) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (1.0f <= 0.0d) {
                    a.a("invalid weight; must be greater than zero");
                }
                i iVarJ10 = O0.j(new C2100x0(1.0f, true), b.l, 0.0f, b.f67345o, 0.0f, 10);
                C2103z c2103zA5 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
                int iHashCode19 = Long.hashCode(c6994qI.f86140T);
                J0 j0T19 = c6994qI.T();
                i iVarC19 = O0.h.c(iVarJ10, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA5, cVar2, c6994qI);
                H1.c(j0T19, eVar5, c6994qI);
                C1366x.f(iHashCode19, c6994qI, bVar, c6994qI, c0784a);
                dVar3 = dVar2;
                H1.c(iVarC19, dVar3, c6994qI);
                c6994qI.P(571296869);
                str2 = item.f75618c;
                if (str2 != null) {
                    str3 = str;
                    z15 = true;
                    f16 = f14;
                    bVar2 = bVar;
                    dVar4 = dVar3;
                    c0784a2 = c0784a;
                    qVar3 = qVar2;
                } else {
                    str3 = str;
                    z15 = true;
                    f16 = f14;
                    bVar2 = bVar;
                    dVar4 = dVar3;
                    c0784a2 = c0784a;
                    qVar3 = qVar2;
                }
                c6994qI.Y(false);
                z16 = item.f75622g;
                str4 = item.f75616a;
                if (z16) {
                    O.f65263a.getClass();
                    spannableStringB = O.b(str4);
                    if (spannableStringB != null) {
                    }
                    if (str4 == null) {
                        string = "";
                    } else {
                        string = str4;
                    }
                } else if (str4 == null) {
                    string = "";
                } else {
                    string = str4;
                }
                C6994q c6994q6 = c6994qI;
                S5.b(string, null, qVar3.f75642a, q.k(15), null, D1.p.f2518e, null, 0L, null, null, 0L, 2, false, ((str3 != null || A.Q(str3)) && r18 < 1.5f) ? 2 : z15, 0, null, null, c6994q6, 1597440, BR.showDescription, 241578);
                c6994qI = c6994q6;
                c6994qI.P(571333995);
                if (z14) {
                    l.d(str3);
                    S5.b(str3, null, qVar3.f75643b, q.k(15), null, D1.p.f2517d, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c6994qI, 1597440, 24960, 241578);
                    c6994qI = c6994qI;
                }
                c6994qI.Y(false);
                c6994qI.Y(z15);
                c6994qI.P(1028258302);
                i iVarF5 = O0.f(aVar3, f15);
                InterfaceC5434a0 interfaceC5434a0D5 = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode110 = Long.hashCode(c6994qI.f86140T);
                J0 j0T110 = c6994qI.T();
                i iVarC110 = O0.h.c(iVarF5, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D5, cVar2, c6994qI);
                H1.c(j0T110, eVar5, c6994qI);
                C1366x.f(iHashCode110, c6994qI, bVar2, c6994qI, c0784a2);
                H1.c(iVarC110, dVar4, c6994qI);
                f(R.drawable.appwidget_ellipse_play, BR.showMoreOptionsButton, qVar3.f75643b, C2062f1.n(aVar3, b.f67317M), c6994qI);
                c6994qI.Y(z15);
                c6994qI.Y(false);
                c6994qI.Y(z15);
                c6994qI.Y(z15);
                z17 = z15;
                z18 = z13;
                f17 = f16;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: sc.s
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        boolean z19 = z17;
                        y.d(item, f17, z18, z19, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i15 |= BR.showDescription;
        z12 = z10;
        i14 = i15 | 3072;
        if ((i14 & 1171) == 1170) {
            if (i16 != 0) {
                f12 = b.f67353x;
            } else {
                f12 = f11;
            }
            if (i12 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            qVar = (q) c6994qI.y(A.f75595a);
            float f113 = ((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)).getResources().getConfiguration().fontScale;
            aVar = i.a.f14365a;
            i iVarE6 = C2062f1.e(aVar, 1.0f);
            f13 = b.f67343m;
            i iVarH6 = O0.h(iVarE6, f13, 0.0f, 2);
            O0.e.b bVar8 = O0.c.a.f14349k;
            C2057e.k kVar6 = C2057e.f18731a;
            C2047a1 c2047a1A11 = Y0.a(kVar6, bVar8, c6994qI, 48);
            int iHashCode111 = Long.hashCode(c6994qI.f86140T);
            J0 j0T111 = c6994qI.T();
            i iVarC111 = O0.h.c(iVarH6, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A11, cVar, c6994qI);
            InterfaceC5563g.a.e eVar6 = InterfaceC5563g.a.f66770e;
            H1.c(j0T111, eVar6, c6994qI);
            Integer numValueOf6 = Integer.valueOf(iHashCode111);
            bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf6, bVar);
            c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC111, dVar, c6994qI);
            f14 = f12;
            i iVarJ11 = O0.j(C2062f1.e(aVar, 1.0f), b.f67344n, f13, 0.0f, f13, 4);
            C2047a1 c2047a1A12 = Y0.a(kVar6, bVar8, c6994qI, 48);
            int iHashCode112 = Long.hashCode(c6994qI.f86140T);
            J0 j0T112 = c6994qI.T();
            i iVarC112 = O0.h.c(iVarJ11, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A12, cVar, c6994qI);
            H1.c(j0T112, eVar6, c6994qI);
            C1366x.f(iHashCode112, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC112, dVar, c6994qI);
            c6994qI.P(1028170295);
            if (z13) {
                aVar3 = aVar;
                qVar2 = qVar;
                f15 = f13;
                dVar2 = dVar;
                cVar2 = cVar;
            } else {
                aVar3 = aVar;
                qVar2 = qVar;
                f15 = f13;
                dVar2 = dVar;
                cVar2 = cVar;
            }
            c6994qI.Y(false);
            a(item.f75619d, h(f14, item.f75623h, c6994qI, (i14 >> 3) & 14), item.f75624i, c6994qI, 0);
            str = item.f75617b;
            if (str != null) {
                z14 = false;
            } else {
                z14 = false;
            }
            if (1.0f <= 0.0d) {
                a.a("invalid weight; must be greater than zero");
            }
            i iVarJ12 = O0.j(new C2100x0(1.0f, true), b.l, 0.0f, b.f67345o, 0.0f, 10);
            C2103z c2103zA6 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
            int iHashCode113 = Long.hashCode(c6994qI.f86140T);
            J0 j0T113 = c6994qI.T();
            i iVarC113 = O0.h.c(iVarJ12, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA6, cVar2, c6994qI);
            H1.c(j0T113, eVar6, c6994qI);
            C1366x.f(iHashCode113, c6994qI, bVar, c6994qI, c0784a);
            dVar3 = dVar2;
            H1.c(iVarC113, dVar3, c6994qI);
            c6994qI.P(571296869);
            str2 = item.f75618c;
            if (str2 != null) {
                str3 = str;
                z15 = true;
                f16 = f14;
                bVar2 = bVar;
                dVar4 = dVar3;
                c0784a2 = c0784a;
                qVar3 = qVar2;
            } else {
                str3 = str;
                z15 = true;
                f16 = f14;
                bVar2 = bVar;
                dVar4 = dVar3;
                c0784a2 = c0784a;
                qVar3 = qVar2;
            }
            c6994qI.Y(false);
            z16 = item.f75622g;
            str4 = item.f75616a;
            if (z16) {
                O.f65263a.getClass();
                spannableStringB = O.b(str4);
                if (spannableStringB != null) {
                }
                if (str4 == null) {
                    string = "";
                } else {
                    string = str4;
                }
            } else if (str4 == null) {
                string = "";
            } else {
                string = str4;
            }
            C6994q c6994q7 = c6994qI;
            S5.b(string, null, qVar3.f75642a, q.k(15), null, D1.p.f2518e, null, 0L, null, null, 0L, 2, false, ((str3 != null || A.Q(str3)) && r18 < 1.5f) ? 2 : z15, 0, null, null, c6994q7, 1597440, BR.showDescription, 241578);
            c6994qI = c6994q7;
            c6994qI.P(571333995);
            if (z14) {
                l.d(str3);
                S5.b(str3, null, qVar3.f75643b, q.k(15), null, D1.p.f2517d, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c6994qI, 1597440, 24960, 241578);
                c6994qI = c6994qI;
            }
            c6994qI.Y(false);
            c6994qI.Y(z15);
            c6994qI.P(1028258302);
            i iVarF6 = O0.f(aVar3, f15);
            InterfaceC5434a0 interfaceC5434a0D6 = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode114 = Long.hashCode(c6994qI.f86140T);
            J0 j0T114 = c6994qI.T();
            i iVarC114 = O0.h.c(iVarF6, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D6, cVar2, c6994qI);
            H1.c(j0T114, eVar6, c6994qI);
            C1366x.f(iHashCode114, c6994qI, bVar2, c6994qI, c0784a2);
            H1.c(iVarC114, dVar4, c6994qI);
            f(R.drawable.appwidget_ellipse_play, BR.showMoreOptionsButton, qVar3.f75643b, C2062f1.n(aVar3, b.f67317M), c6994qI);
            c6994qI.Y(z15);
            c6994qI.Y(false);
            c6994qI.Y(z15);
            c6994qI.Y(z15);
            z17 = z15;
            z18 = z13;
            f17 = f16;
        } else {
            if (i16 != 0) {
                f12 = b.f67353x;
            } else {
                f12 = f11;
            }
            if (i12 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            qVar = (q) c6994qI.y(A.f75595a);
            float f114 = ((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)).getResources().getConfiguration().fontScale;
            aVar = i.a.f14365a;
            i iVarE7 = C2062f1.e(aVar, 1.0f);
            f13 = b.f67343m;
            i iVarH7 = O0.h(iVarE7, f13, 0.0f, 2);
            O0.e.b bVar9 = O0.c.a.f14349k;
            C2057e.k kVar7 = C2057e.f18731a;
            C2047a1 c2047a1A13 = Y0.a(kVar7, bVar9, c6994qI, 48);
            int iHashCode115 = Long.hashCode(c6994qI.f86140T);
            J0 j0T115 = c6994qI.T();
            i iVarC115 = O0.h.c(iVarH7, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A13, cVar, c6994qI);
            InterfaceC5563g.a.e eVar7 = InterfaceC5563g.a.f66770e;
            H1.c(j0T115, eVar7, c6994qI);
            Integer numValueOf7 = Integer.valueOf(iHashCode115);
            bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf7, bVar);
            c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC115, dVar, c6994qI);
            f14 = f12;
            i iVarJ13 = O0.j(C2062f1.e(aVar, 1.0f), b.f67344n, f13, 0.0f, f13, 4);
            C2047a1 c2047a1A14 = Y0.a(kVar7, bVar9, c6994qI, 48);
            int iHashCode116 = Long.hashCode(c6994qI.f86140T);
            J0 j0T116 = c6994qI.T();
            i iVarC116 = O0.h.c(iVarJ13, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A14, cVar, c6994qI);
            H1.c(j0T116, eVar7, c6994qI);
            C1366x.f(iHashCode116, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC116, dVar, c6994qI);
            c6994qI.P(1028170295);
            if (z13) {
                aVar3 = aVar;
                qVar2 = qVar;
                f15 = f13;
                dVar2 = dVar;
                cVar2 = cVar;
            } else {
                aVar3 = aVar;
                qVar2 = qVar;
                f15 = f13;
                dVar2 = dVar;
                cVar2 = cVar;
            }
            c6994qI.Y(false);
            a(item.f75619d, h(f14, item.f75623h, c6994qI, (i14 >> 3) & 14), item.f75624i, c6994qI, 0);
            str = item.f75617b;
            if (str != null) {
                z14 = false;
            } else {
                z14 = false;
            }
            if (1.0f <= 0.0d) {
                a.a("invalid weight; must be greater than zero");
            }
            i iVarJ14 = O0.j(new C2100x0(1.0f, true), b.l, 0.0f, b.f67345o, 0.0f, 10);
            C2103z c2103zA7 = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
            int iHashCode117 = Long.hashCode(c6994qI.f86140T);
            J0 j0T117 = c6994qI.T();
            i iVarC117 = O0.h.c(iVarJ14, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA7, cVar2, c6994qI);
            H1.c(j0T117, eVar7, c6994qI);
            C1366x.f(iHashCode117, c6994qI, bVar, c6994qI, c0784a);
            dVar3 = dVar2;
            H1.c(iVarC117, dVar3, c6994qI);
            c6994qI.P(571296869);
            str2 = item.f75618c;
            if (str2 != null) {
                str3 = str;
                z15 = true;
                f16 = f14;
                bVar2 = bVar;
                dVar4 = dVar3;
                c0784a2 = c0784a;
                qVar3 = qVar2;
            } else {
                str3 = str;
                z15 = true;
                f16 = f14;
                bVar2 = bVar;
                dVar4 = dVar3;
                c0784a2 = c0784a;
                qVar3 = qVar2;
            }
            c6994qI.Y(false);
            z16 = item.f75622g;
            str4 = item.f75616a;
            if (z16) {
                O.f65263a.getClass();
                spannableStringB = O.b(str4);
                if (spannableStringB != null) {
                }
                if (str4 == null) {
                    string = "";
                } else {
                    string = str4;
                }
            } else if (str4 == null) {
                string = "";
            } else {
                string = str4;
            }
            C6994q c6994q8 = c6994qI;
            S5.b(string, null, qVar3.f75642a, q.k(15), null, D1.p.f2518e, null, 0L, null, null, 0L, 2, false, ((str3 != null || A.Q(str3)) && r18 < 1.5f) ? 2 : z15, 0, null, null, c6994q8, 1597440, BR.showDescription, 241578);
            c6994qI = c6994q8;
            c6994qI.P(571333995);
            if (z14) {
                l.d(str3);
                S5.b(str3, null, qVar3.f75643b, q.k(15), null, D1.p.f2517d, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c6994qI, 1597440, 24960, 241578);
                c6994qI = c6994qI;
            }
            c6994qI.Y(false);
            c6994qI.Y(z15);
            c6994qI.P(1028258302);
            i iVarF7 = O0.f(aVar3, f15);
            InterfaceC5434a0 interfaceC5434a0D7 = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode118 = Long.hashCode(c6994qI.f86140T);
            J0 j0T118 = c6994qI.T();
            i iVarC118 = O0.h.c(iVarF7, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D7, cVar2, c6994qI);
            H1.c(j0T118, eVar7, c6994qI);
            C1366x.f(iHashCode118, c6994qI, bVar2, c6994qI, c0784a2);
            H1.c(iVarC118, dVar4, c6994qI);
            f(R.drawable.appwidget_ellipse_play, BR.showMoreOptionsButton, qVar3.f75643b, C2062f1.n(aVar3, b.f67317M), c6994qI);
            c6994qI.Y(z15);
            c6994qI.Y(false);
            c6994qI.Y(z15);
            c6994qI.Y(z15);
            z17 = z15;
            z18 = z13;
            f17 = f16;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: sc.s
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    boolean z19 = z17;
                    y.d(item, f17, z18, z19, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void e(final int i10, final C2558y c2558y, i iVar, InterfaceC6988n interfaceC6988n, int i11) {
        i iVar2;
        C6994q c6994qI = interfaceC6988n.i(-1622889428);
        int i12 = (c6994qI.O(c2558y) ? 32 : 16) | i11 | (c6994qI.O(iVar) ? 256 : 128);
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
        } else {
            c6994qI.P(1037344591);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new Q7.b(8);
                c6994qI.t(objA);
            }
            p308oi.l lVar = (p308oi.l) objA;
            c6994qI.Y(false);
            c6994qI.P(1037348629);
            boolean z10 = (i12 & 112) == 32;
            Object objA2 = c6994qI.A();
            if (z10 || objA2 == c0912a) {
                objA2 = new p308oi.l() { // from class: sc.w
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        ImageView imageView = (ImageView) obj;
                        l.g(imageView, "imageView");
                        imageView.setImageResource(i10);
                        C2558y c2558y2 = c2558y;
                        if (c2558y2 != null) {
                            imageView.setColorFilter(m.L(c2558y2.f23313a), PorterDuff.Mode.SRC_IN);
                        } else {
                            imageView.clearColorFilter();
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            iVar2 = iVar;
            e.b(lVar, iVar2, (p308oi.l) objA2, c6994qI, ((i12 >> 3) & 112) | 6, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new D(i10, c2558y, iVar2, i11);
        }
    }

    public static final void f(final int i10, final int i11, final long j10, i iVar, InterfaceC6988n interfaceC6988n) {
        final i iVar2;
        C6994q c6994qI = interfaceC6988n.i(1580915201);
        int i12 = (c6994qI.f(j10) ? 32 : 16) | i11;
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
        } else {
            c6994qI.P(949181918);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new z1(7);
                c6994qI.t(objA);
            }
            p308oi.l lVar = (p308oi.l) objA;
            c6994qI.Y(false);
            c6994qI.P(949185965);
            boolean z10 = (i12 & 112) == 32;
            Object objA2 = c6994qI.A();
            if (z10 || objA2 == c0912a) {
                objA2 = new p308oi.l() { // from class: sc.u
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        ImageView imageView = (ImageView) obj;
                        l.g(imageView, "imageView");
                        imageView.setImageResource(i10);
                        imageView.setColorFilter(m.L(j10), PorterDuff.Mode.SRC_IN);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            e.b(lVar, iVar, (p308oi.l) objA2, c6994qI, 54, 0);
            iVar2 = iVar;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(i10, i11, j10, iVar2) { // from class: sc.v

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f75664a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f75665b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ i f75666c;

                {
                    this.f75665b = j10;
                    this.f75666c = iVar2;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(391);
                    long j11 = this.f75665b;
                    i iVar3 = this.f75666c;
                    y.f(this.f75664a, iM, j11, iVar3, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void g(final String str, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(931903053);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c6994qI.O(str) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            float f10 = ((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)).getResources().getConfiguration().fontScale;
            i.a aVar = i.a.f14365a;
            float f11 = b.f67341j;
            i iVarI = O0.i(aVar, f11, b.f67350t / f10, (2 * f11) + 6, 4);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14348j, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarI, c6994qI);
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
            S5.b(str, null, ((q) c6994qI.y(A.f75595a)).f75644c, q.k(17), null, D1.p.f2518e, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c6994qI, (i11 & 14) | 1597440, 24960, 241578);
            c6994qI = c6994qI;
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: sc.t
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM = o.m(i10 | 1);
                    y.g(str, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final i h(float f10, boolean z10, InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1302846441);
        i iVarI = i(f10, z10 ? p003a0.h.f28635a : p003a0.h.a(b.a(f10) + b.f67306B), interfaceC6988n);
        interfaceC6988n.J();
        return iVarI;
    }

    public static final i i(float f10, g shape, InterfaceC6988n interfaceC6988n) {
        l.g(shape, "shape");
        interfaceC6988n.P(105579300);
        i iVarA = K.E.a(b.f67306B, p411u1.a.a(interfaceC6988n, R.color.appwidget_image_outline_color), f.f(C2062f1.n(i.a.f14365a, f10), shape), shape);
        interfaceC6988n.J();
        return iVarA;
    }
}
