package p162hb;

import E1.M;
import F7.C1124c;
import J3.A;
import J3.C1344j;
import J3.C1366x;
import K.U;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import O1.q;
import Q.k;
import Rb.C1872a;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.Y0;
import Sb.G1;
import Sb.K2;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.g;
import p183ib.b;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p446w0.C1;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public static final void a(String str, int i10, C2558y c2558y, final String str2, final String str3, final boolean z10, a<Unit> aVar, a<Unit> aVar2, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        String str4;
        int i13;
        int i14;
        int i15;
        C2558y c2558y2;
        int i16;
        a<Unit> aVar3;
        int i17;
        a<Unit> aVar4;
        int i18;
        InterfaceC5563g.a.C0784a c0784a;
        e.a aVar5;
        int i19;
        InterfaceC5563g.a.e eVar;
        e.a aVar6;
        InterfaceC5563g.a.e eVar2;
        E.a aVar7;
        InterfaceC5563g.a.c cVar;
        InterfaceC5563g.a.d dVar;
        C2558y c2558y3;
        String str5;
        i.a aVar8;
        boolean z11;
        boolean z12;
        final a<Unit> aVar9;
        final String str6;
        final C2558y c2558y4;
        final a<Unit> aVar10;
        final int i20;
        C6994q c6994qI = interfaceC6988n.i(-1739478901);
        int i21 = i12 & 1;
        if (i21 != 0) {
            i13 = i11 | 6;
            str4 = str;
        } else {
            str4 = str;
            i13 = i11 | (c6994qI.O(str4) ? 4 : 2);
        }
        int i22 = i12 & 2;
        if (i22 != 0) {
            i15 = i13 | 48;
            i14 = i10;
        } else {
            i14 = i10;
            i15 = i13 | (c6994qI.e(i14) ? 32 : 16);
        }
        int i23 = i12 & 4;
        if (i23 != 0) {
            i16 = i15 | BR.showDescription;
            c2558y2 = c2558y;
        } else {
            c2558y2 = c2558y;
            i16 = i15 | (c6994qI.O(c2558y2) ? 256 : 128);
        }
        int i24 = i16 | (c6994qI.O(str2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(str3) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.c(z10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE);
        int i25 = i12 & 64;
        if (i25 != 0) {
            i17 = i24 | 1572864;
            aVar3 = aVar;
        } else {
            aVar3 = aVar;
            i17 = i24 | (c6994qI.C(aVar3) ? 1048576 : 524288);
        }
        int i26 = i12 & 128;
        if (i26 != 0) {
            i18 = i17 | 12582912;
            aVar4 = aVar2;
        } else {
            aVar4 = aVar2;
            i18 = i17 | (c6994qI.C(aVar4) ? 8388608 : 4194304);
        }
        int i27 = i18;
        if ((i27 & 4793491) == 4793490 && c6994qI.j()) {
            c6994qI.I();
            str6 = str4;
            i20 = i14;
            c2558y4 = c2558y2;
            aVar9 = aVar3;
            aVar10 = aVar4;
        } else {
            String str7 = i21 != 0 ? null : str4;
            int i28 = i22 != 0 ? -1 : i14;
            C2558y c2558y5 = i23 != 0 ? null : c2558y2;
            if (i25 != 0) {
                aVar3 = null;
            }
            a<Unit> aVar11 = i26 != 0 ? null : aVar4;
            i.a aVar12 = i.a.f14365a;
            c6994qI.P(-2078916653);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C1344j.c(c6994qI);
            }
            k kVar = (k) objA;
            c6994qI.Y(false);
            c6994qI.P(-2078922437);
            boolean z13 = (i27 & 3670016) == 1048576;
            Object objA2 = c6994qI.A();
            if (z13 || objA2 == c0912a) {
                objA2 = new C1124c(aVar3, 10);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            i iVarD = U.d(aVar12, kVar, null, false, aVar11, (a) objA2, BR.topBody);
            C2057e.l lVar = C2057e.f18733c;
            e.a aVar13 = c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar, aVar13, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarD, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            a<Unit> aVar14 = aVar3;
            E.a aVar15 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar15);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar2 = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar2, c6994qI);
            InterfaceC5563g.a.e eVar3 = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar3, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a2 = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a2);
            InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar2, c6994qI);
            c6994qI.P(-1602404224);
            if (z10) {
                float f10 = (str7 == null && i28 == -1) ? a.f59120b : (a.f59120b * 2) + a.f59119a;
                eVar = eVar3;
                aVar5 = aVar13;
                i19 = i28;
                c0784a = c0784a2;
                C1.a(C2062f1.f(O0.j(aVar12, f10, 0.0f, a.f59120b, 0.0f, 10), M.f(c6994qI, R.dimen.line_divider_stroke)), 0.0f, C1872a.c(c6994qI), c6994qI, 0, 2);
            } else {
                c0784a = c0784a2;
                aVar5 = aVar13;
                i19 = i28;
                eVar = eVar3;
            }
            c6994qI.Y(false);
            i iVarH = C2062f1.h(C2062f1.e(aVar12, 1.0f), a.f59123e, 0.0f, 2);
            float f11 = a.f59120b;
            i iVarG = O0.g(iVarH, f11, a.f59121c);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14349k, c6994qI, 48);
            InterfaceC5563g.a.e eVar4 = eVar;
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(iVarG, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar15);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, cVar2, c6994qI);
            H1.c(j0T2, eVar4, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar2, c6994qI);
            if (i19 != -1) {
                c6994qI.P(868023100);
                aVar6 = aVar5;
                eVar2 = eVar4;
                R1.b(p411u1.c.a(i19, c6994qI, (i27 >> 3) & 14), null, C2062f1.n(aVar12, a.f59119a), C2558y.f23311i, c6994qI, 3512, 0);
                c6994qI = c6994qI;
                M.c(C2062f1.s(aVar12, f11), c6994qI);
                c6994qI.Y(false);
                aVar7 = aVar15;
                cVar = cVar2;
                dVar = dVar2;
                c2558y3 = c2558y5;
                str5 = str7;
            } else {
                aVar6 = aVar5;
                eVar2 = eVar4;
                if (str7 != 0) {
                    c6994qI.P(868466431);
                    C2558y c2558y6 = c2558y5;
                    String str8 = str7;
                    aVar7 = aVar15;
                    cVar = cVar2;
                    dVar = dVar2;
                    G1.a(C2062f1.n(aVar12, a.f59119a), str8, null, 1.0f, p003a0.h.f28635a, false, p199j7.a.SPECIFIC_RECTANGLE.a(), c2558y6, null, null, R.drawable.placeholder_artist, null, c6994qI, ((i27 << 3) & 112) | 3078 | ((i27 << 15) & 29360128), 6, 2852);
                    str5 = str8;
                    c2558y3 = c2558y6;
                    c6994qI = c6994qI;
                    M.c(C2062f1.s(aVar12, f11), c6994qI);
                    c6994qI.Y(false);
                } else {
                    aVar7 = aVar15;
                    cVar = cVar2;
                    dVar = dVar2;
                    c2558y3 = c2558y5;
                    str5 = str7;
                    c6994qI.P(869013240);
                    c6994qI.Y(false);
                }
            }
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            C2103z c2103zA2 = C2099x.a(lVar, aVar6, c6994qI, 0);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            i iVarC3 = h.c(c2100x0, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar7);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA2, cVar, c6994qI);
            H1.c(j0T3, eVar2, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC3, dVar, c6994qI);
            c6994qI.P(-908007621);
            if (str2 != null) {
                C6994q c6994q = c6994qI;
                aVar8 = aVar12;
                S5.b(str2, null, ((p036bc.a) c6994qI.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((g) c6994qI.y(n.f17010e)).l.d(c6994qI), c6994q, (i27 >> 9) & 14, 24960, 110586);
                c6994qI = c6994q;
                z11 = false;
            } else {
                aVar8 = aVar12;
                z11 = false;
            }
            c6994qI.Y(z11);
            c6994qI.P(-907995085);
            if (str3 != null) {
                C6994q c6994q2 = c6994qI;
                S5.b(str3, O0.j(aVar8, 0.0f, a.f59122d, 0.0f, 0.0f, 13), ((p036bc.a) c6994qI.y(n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 2, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).w.d(c6994qI), c6994q2, ((i27 >> 12) & 14) | 48, BR.showDescription, 126968);
                c6994qI = c6994q2;
                z12 = false;
            } else {
                z12 = z11;
            }
            c6994qI.Y(z12);
            c6994qI.Y(true);
            c6994qI.Y(true);
            c6994qI.Y(true);
            aVar9 = aVar14;
            str6 = str5;
            c2558y4 = c2558y3;
            aVar10 = aVar11;
            i20 = i19;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str6, i20, c2558y4, str2, str3, z10, aVar9, aVar10, i11, i12) { // from class: hb.f

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f59141a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ int f59142b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C2558y f59143c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f59144d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f59145e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f59146f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ a f59147g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ a f59148h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ int f59149j;

                {
                    this.f59149j = i12;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    a aVar16 = this.f59148h;
                    int i29 = this.f59149j;
                    j.a(this.f59141a, this.f59142b, this.f59143c, this.f59144d, this.f59145e, this.f59146f, this.f59147g, aVar16, (InterfaceC6988n) obj, iM, i29);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final String str, final String str2, final ArrayList creditItems, final p onCreditArtistClicked, final p onCreditArtistLongClicked, InterfaceC6988n interfaceC6988n, final int i10) {
        l.g(creditItems, "creditItems");
        l.g(onCreditArtistClicked, "onCreditArtistClicked");
        l.g(onCreditArtistLongClicked, "onCreditArtistLongClicked");
        C6994q c6994qI = interfaceC6988n.i(-784275038);
        if (((i10 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.O(str2) ? 32 : 16) | (c6994qI.C(creditItems) ? 256 : 128) | (c6994qI.C(onCreditArtistClicked) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(onCreditArtistLongClicked) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ)) & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            K2.a(null, H0.i.c(-1590469295, true, new g(str), c6994qI), H0.i.c(1842193840, true, new h(str2), c6994qI), H0.i.c(979889679, true, new i(creditItems, onCreditArtistClicked, onCreditArtistLongClicked), c6994qI), 0L, false, c6994qI, 3504, 49);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, str2, creditItems, onCreditArtistClicked, onCreditArtistLongClicked, i10) { // from class: hb.b

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f59127a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f59128b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ ArrayList f59129c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p f59130d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ p f59131e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    p pVar = this.f59130d;
                    p pVar2 = this.f59131e;
                    j.b(this.f59127a, this.f59128b, this.f59129c, pVar, pVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final ArrayList arrayList, final p pVar, final p pVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        int i12;
        int i13;
        boolean z10;
        C6994q c6994qI = interfaceC6988n.i(437574917);
        int i14 = 32;
        int i15 = 256;
        int i16 = (c6994qI.C(arrayList) ? 4 : 2) | i10 | (c6994qI.C(pVar) ? 32 : 16) | (c6994qI.C(pVar2) ? 256 : 128);
        if ((i16 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i.a aVar = i.a.f14365a;
            boolean z11 = false;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(aVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(1509204175);
            final int i17 = 0;
            for (Object obj : arrayList) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                b bVar = (b) obj;
                if (bVar instanceof b.c) {
                    c6994qI.P(1411549743);
                    b.c cVar = (b.c) bVar;
                    String str = cVar.f59757d;
                    boolean z12 = i17 != 0 ? true : z11;
                    c6994qI.P(461186731);
                    boolean zC = ((i16 & 112) == i14 ? true : z11) | c6994qI.C(bVar) | c6994qI.e(i17);
                    Object objA = c6994qI.A();
                    InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                    if (zC || objA == c0912a) {
                        final b.c cVar2 = (b.c) bVar;
                        objA = new a() { // from class: hb.c
                            @Override // p308oi.a
                            public final Object invoke() {
                                pVar.invoke(cVar2, Integer.valueOf(i17));
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(objA);
                    }
                    a aVar3 = (a) objA;
                    c6994qI.Y(z11);
                    c6994qI.P(461191535);
                    boolean zC2 = ((i16 & 896) == i15 ? true : z11) | c6994qI.C(bVar) | c6994qI.e(i17);
                    Object objA2 = c6994qI.A();
                    if (zC2 || objA2 == c0912a) {
                        final b.c cVar3 = (b.c) bVar;
                        objA2 = new a() { // from class: hb.d
                            @Override // p308oi.a
                            public final Object invoke() {
                                pVar2.invoke(cVar3, Integer.valueOf(i17));
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(objA2);
                    }
                    c6994qI.Y(z11);
                    i11 = i16;
                    z10 = z11;
                    i12 = 32;
                    i13 = 256;
                    a(str, 0, cVar.f59758e, cVar.f59759f, cVar.f59760g, z12, aVar3, (a) objA2, c6994qI, 0, 2);
                    c6994qI.Y(z10);
                } else {
                    i11 = i16;
                    i12 = i14;
                    i13 = i15;
                    z10 = z11;
                    if (bVar instanceof b.C0706b) {
                        c6994qI.P(1412227465);
                        b.C0706b c0706b = (b.C0706b) bVar;
                        a(null, c0706b.f59751a, null, q.s(c6994qI, c0706b.f59752b), q.s(c6994qI, c0706b.f59753c), i17 != 0 ? true : z10, null, null, c6994qI, 0, BR.indicatorColor);
                        c6994qI.Y(z10);
                    } else {
                        if (!(bVar instanceof b.a)) {
                            throw A.a(461174482, c6994qI, z10);
                        }
                        c6994qI.P(1412597357);
                        b.a aVar4 = (b.a) bVar;
                        a(null, 0, null, aVar4.f59749b, aVar4.f59750c, i17 != 0 ? true : z10, null, null, c6994qI, 0, BR.invitee_first_name);
                        c6994qI.Y(z10);
                    }
                }
                z11 = z10;
                i17 = i18;
                i14 = i12;
                i16 = i11;
                i15 = i13;
            }
            c6994qI.Y(z11);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(arrayList, pVar, pVar2, i10) { // from class: hb.e

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ ArrayList f59138a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p f59139b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p f59140c;

                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = o.m(1);
                    p pVar3 = this.f59139b;
                    p pVar4 = this.f59140c;
                    j.c(this.f59138a, pVar3, pVar4, (InterfaceC6988n) obj2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
