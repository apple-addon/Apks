package p435v7;

import B7.f;
import E1.M;
import F3.m;
import G4.C1135c;
import H.W;
import H0.h;
import I.B0;
import I.C1251m;
import J3.C1366x;
import O0.e;
import O0.i;
import R6.b;
import Rb.C1874c;
import Rb.C1875d;
import Rb.n;
import S.B;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2093u;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.Y0;
import S.z1;
import Sa.C2140n;
import Sb.W0;
import com.apple.android.music.collection2.fragment.c;
import com.apple.android.music.library3.J;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.g;
import p221k8.i2;
import p252m1.InterfaceC5434a0;
import p258m7.d;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p446w0.C1;
import p447w1.v;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.C7015c;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f77433a = v.a(b.d(i.a.f14365a, 0.0f), new z1(8));

    public static final void a(final i iVar, final F f10, final boolean z10, final h hVar, final h hVar2, final h hVar3, final h hVar4, final h hVar5, final a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(1838849322);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(f10) ? 32 : 16) | (c6994qI.c(z10) ? 256 : 128) | (c6994qI.C(hVar4) ? 1048576 : 524288) | (c6994qI.C(hVar5) ? 8388608 : 4194304) | (c6994qI.C(aVar) ? 67108864 : 33554432);
        if ((38347923 & i11) == 38347922 && c6994qI.j()) {
            c6994qI.I();
        } else {
            G g10 = f10.f77434a;
            if (z10 && g10 == G.Compact) {
                c6994qI.P(578437473);
                int i12 = i11 & 126;
                int i13 = i11 >> 3;
                i(iVar, f10, hVar, hVar2, hVar3, hVar4, hVar5, aVar, c6994qI, (3670016 & i13) | i12 | 28032 | (458752 & i13) | (i13 & 29360128));
                c6994qI = c6994qI;
                c6994qI.Y(false);
            } else if (g10 == G.Compact) {
                c6994qI.P(578453286);
                int i14 = i11 >> 6;
                g(iVar, f10, hVar, hVar2, hVar3, hVar5, aVar, c6994qI, (i11 & 126) | 28032 | (i14 & 458752) | (i14 & 3670016));
                c6994qI = c6994qI;
                c6994qI.Y(false);
            } else if (g10 == G.Wide) {
                c6994qI.P(578467104);
                j(iVar, f10, hVar, hVar2, hVar3, hVar5, c6994qI, (i11 & 126) | 28032 | ((i11 >> 6) & 458752));
                c6994qI.Y(false);
            } else {
                c6994qI.P(752892801);
                c6994qI.Y(false);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(f10, z10, hVar, hVar2, hVar3, hVar4, hVar5, aVar, i10) { // from class: v7.y

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ F f77554b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f77555c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ h f77556d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ h f77557e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ h f77558f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ h f77559g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ h f77560h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ a f77561j;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(224257);
                    F f11 = this.f77554b;
                    h hVar6 = this.f77556d;
                    h hVar7 = this.f77557e;
                    h hVar8 = this.f77560h;
                    a aVar2 = this.f77561j;
                    E.a(this.f77553a, f11, this.f77555c, hVar6, hVar7, this.f77558f, this.f77559g, hVar8, aVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(i iVar, C7015c c7015c, F f10, c cVar, InterfaceC6988n interfaceC6988n, int i10) {
        i iVar2;
        C6994q c6994qI = interfaceC6988n.i(-1437242685);
        int i11 = i10 | 6 | (c6994qI.O(c7015c) ? 32 : 16) | (c6994qI.O(f10) ? 256 : 128);
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
        } else {
            iVar2 = i.a.f14365a;
            C1875d c1875dB = C1874c.b(c6994qI);
            d.a aVar = c1875dB.f16994d;
            long jC = m.c(aVar.f65136b);
            long jC2 = m.c(aVar.f65135a);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVar2, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
            H h3 = f10.f77441h;
            M.c(C2062f1.f(iVar2, h3.f77450e), c6994qI);
            c6994qI.P(-686516789);
            W0.a(null, c7015c, jC, jC2, c1875dB.f16992b, 2, ((g) c6994qI.y(n.f17010e)).f35716t.d(c6994qI), cVar, c6994qI, (i11 & 112) | 12779520, 1);
            c6994qI.Y(false);
            c6994qI.P(2056075743);
            if (f10.f77434a == G.Wide) {
                M.c(C2062f1.f(iVar2, h3.f77451f), c6994qI);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new J(iVar2, c7015c, f10, cVar, i10, 1);
        }
    }

    public static final void c(final F f10, final i iVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(600470157);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(f10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (i13 != 0) {
                iVar = i.a.f14365a;
            }
            i iVar2 = iVar;
            u uVar = f10.f77445m;
            C1.a(C2062f1.e(O0.j(iVar2, 0.0f, uVar.f77538b, 0.0f, 0.0f, 13), 1.0f), uVar.f77537a, m.c(C1874c.b(c6994qI).f16994d.f65144j), c6994qI, 0, 0);
            iVar = iVar2;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: v7.x
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    E.c(f10, iVar, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(F f10, B7.c callbacks, f metadata, h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        l.g(callbacks, "callbacks");
        l.g(metadata, "metadata");
        C6994q c6994qI = interfaceC6988n.i(683347392);
        if ((((c6994qI.O(f10) ? 4 : 2) | i10 | (c6994qI.O(metadata) ? 256 : 128)) & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            f(metadata.f944a, f10.f77442i.f77455a, metadata.f946c, metadata.f947d, metadata.f948e, c6994qI, 0);
            i.a aVar = i.a.f14365a;
            H h3 = f10.f77441h;
            M.c(C2062f1.f(aVar, h3.f77448c), c6994qI);
            e(metadata.f945b, metadata.f948e, 0L, f10.f77443j, callbacks.f927a, c6994qI, 0);
            c6994qI = c6994qI;
            if (hVar != null) {
                M.c(C2062f1.f(aVar, h3.f77449d), c6994qI);
                hVar.invoke(c6994qI, 0);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new i2(f10, callbacks, metadata, hVar, i10, 1);
        }
    }

    public static final void e(final String str, final boolean z10, long j10, final I i10, final Aa.f fVar, InterfaceC6988n interfaceC6988n, final int i11) {
        final long jC;
        final long j11;
        C6994q c6994qI = interfaceC6988n.i(-184388853);
        if (((i11 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.c(z10) ? 32 : 16) | 128 | (c6994qI.O(i10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(fVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ)) & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            j11 = j10;
        } else {
            c6994qI.z0();
            if ((i11 & 1) == 0 || c6994qI.g0()) {
                jC = m.c(C1874c.b(c6994qI).f16994d.f65135a);
            } else {
                c6994qI.I();
                jC = j10;
            }
            c6994qI.Z();
            if (str.length() == 0) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p(str, z10, jC, i10, fVar, i11) { // from class: v7.A

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ String f77410a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ boolean f77411b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ long f77412c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ I f77413d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ Aa.f f77414e;

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(1);
                            String str2 = this.f77410a;
                            I i12 = this.f77413d;
                            Aa.f fVar2 = this.f77414e;
                            E.e(str2, this.f77411b, this.f77412c, i12, fVar2, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            long j12 = jC;
            j11 = j12;
            C2093u.a(null, null, H0.i.c(2024384097, true, new D(str, i10, z10, fVar, j12), c6994qI), c6994qI, 3072, 7);
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p(str, z10, j11, i10, fVar, i11) { // from class: v7.B

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f77415a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f77416b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f77417c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ I f77418d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Aa.f f77419e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    String str2 = this.f77415a;
                    I i12 = this.f77418d;
                    Aa.f fVar2 = this.f77419e;
                    E.e(str2, this.f77416b, this.f77417c, i12, fVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void f(final String str, final X x10, final boolean z10, final boolean z11, final boolean z12, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-581963260);
        int i11 = i10 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.O(x10) ? 32 : 16) | (c6994qI.e(2) ? 256 : 128) | (c6994qI.c(z10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.c(z11) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.c(z12) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i11) == 74898 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            d.a aVar = C1874c.b(c6994qI).f16994d;
            long jC = m.c(aVar.f65135a);
            long jC2 = m.c(aVar.f65136b);
            i iVarB = ExtensionsKt.b(i.a.f14365a, "com.apple.android.music:id/collection_header_title", c6994qI);
            if (z12) {
                iVarB = iVarB.d1(f77433a);
            }
            int i12 = (i11 << 3) & 8176;
            int i13 = i11 << 15;
            c6994q = c6994qI;
            Xb.f.a(iVarB, str, x10, 2, 0, jC, jC2, jC2, z10, z11, null, c6994q, i12 | (234881024 & i13) | (i13 & 1879048192), 1040);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, x10, z10, z11, z12, i10) { // from class: v7.v

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f77539a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ X f77540b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f77541c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f77542d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f77543e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    String str2 = this.f77539a;
                    X x11 = this.f77540b;
                    boolean z13 = this.f77542d;
                    boolean z14 = this.f77543e;
                    E.f(str2, x11, this.f77541c, z13, z14, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void g(final i iVar, F f10, final h hVar, final h hVar2, final h hVar3, h hVar4, final a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C2057e.l lVar;
        i.a aVar2;
        final h hVar5;
        final F f11 = f10;
        C6994q c6994qI = interfaceC6988n.i(1217762586);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(f11) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(hVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(hVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(hVar3) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(hVar4) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.C(aVar) ? 1048576 : 524288;
        }
        int i12 = i11;
        if ((599187 & i12) == 599186 && c6994qI.j()) {
            c6994qI.I();
            hVar5 = hVar4;
        } else {
            i iVarW = C2062f1.w(iVar, null, 3);
            C2057e.l lVar2 = C2057e.f18733c;
            e.a aVar3 = O0.c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar2, aVar3, c6994qI, 6);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarW, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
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
            c6994qI.P(303473078);
            i.a aVar5 = i.a.f14365a;
            if (hVar3 != null) {
                i iVarV = C2062f1.v(C2062f1.e(aVar5, 1.0f), null, 3);
                Boolean bool = Boolean.FALSE;
                Integer numValueOf2 = Integer.valueOf(((i12 >> 3) & 7168) | ((i12 >> 12) & 896) | 54);
                aVar2 = aVar5;
                lVar = lVar2;
                hVar3.k(iVarV, bool, aVar, c6994qI, numValueOf2);
            } else {
                lVar = lVar2;
                aVar2 = aVar5;
            }
            c6994qI.Y(false);
            i iVarH = O0.h(C2062f1.e(aVar2, 1.0f), f11.f77438e, 0.0f, 2);
            C2103z c2103zA2 = C2099x.a(lVar, aVar3, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = O0.h.c(iVarH, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA2, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            h(C2062f1.v(C2062f1.e(aVar2, 1.0f), null, 3), f11, hVar, hVar2, c6994qI, (i12 & 112) | 6 | (i12 & 896) | (i12 & 7168));
            f11 = f11;
            c6994qI = c6994qI;
            c6994qI.P(606725091);
            if (hVar4 == null) {
                hVar5 = hVar4;
            } else {
                hVar5 = hVar4;
                hVar5.invoke(c6994qI, Integer.valueOf((i12 >> 15) & 14));
            }
            c6994qI.Y(false);
            c(f11, null, c6994qI, (i12 >> 3) & 14, 2);
            c6994qI.Y(true);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: v7.C
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    F f12 = f11;
                    h hVar6 = hVar;
                    h hVar7 = hVar2;
                    h hVar8 = hVar5;
                    a aVar6 = aVar;
                    E.g(iVar, f12, hVar6, hVar7, hVar3, hVar8, aVar6, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void h(final i iVar, final F f10, final h hVar, final h hVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(1261339617);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(f10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(hVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(hVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i iVarA = W.a(C2062f1.e(iVar, 1.0f), C1251m.e(0.0f, 0.0f, null, 7), 2);
            e.a aVar = f10.f77436c;
            C2057e.l lVar = C2057e.f18733c;
            C2103z c2103zA = C2099x.a(lVar, aVar, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarA, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
            i iVarJ = O0.j(C2062f1.v(C2062f1.e(i.a.f14365a, 1.0f), null, 3), 0.0f, f10.f77441h.f77447b, 0.0f, 0.0f, 13);
            C2103z c2103zA2 = C2099x.a(lVar, aVar, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = O0.h.c(iVarJ, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA2, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            hVar.invoke(B.f18549a, c6994qI, Integer.valueOf(((i11 >> 3) & 112) | 6));
            c6994qI.Y(true);
            B0.g((i11 >> 9) & 14, hVar2, c6994qI, true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: v7.w
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    F f11 = f10;
                    h hVar3 = hVar;
                    h hVar4 = hVar2;
                    E.h(iVar, f11, hVar3, hVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void i(final i iVar, F f10, final h hVar, final h hVar2, final h hVar3, final h hVar4, h hVar5, final a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        InterfaceC5563g.a.e eVar;
        float f11;
        final h hVar6;
        final F f12 = f10;
        C6994q c6994qI = interfaceC6988n.i(-1732098281);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(f12) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(hVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(hVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(hVar3) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(hVar4) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.C(hVar5) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.C(aVar) ? 8388608 : 4194304;
        }
        int i12 = i11;
        if ((4793491 & i12) == 4793490 && c6994qI.j()) {
            c6994qI.I();
            hVar6 = hVar5;
        } else {
            i iVarE = C2062f1.e(iVar, 1.0f);
            C2057e.l lVar = C2057e.f18733c;
            e.a aVar2 = O0.c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar, aVar2, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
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
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            i.a aVar4 = i.a.f14365a;
            i iVarA = S.J0.a(C2062f1.e(aVar4, 1.0f), 0.75f, false);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = O0.h.c(iVarA, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            H1.c(j0T2, eVar2, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            c6994qI.P(-2138018241);
            if (hVar3 != null) {
                i iVarB = c2086q.b();
                Boolean bool = Boolean.TRUE;
                Integer numValueOf2 = Integer.valueOf(((i12 >> 15) & 896) | 48 | ((i12 >> 3) & 7168));
                eVar = eVar2;
                f11 = 1.0f;
                hVar3.k(iVarB, bool, aVar, c6994qI, numValueOf2);
                c6994qI = c6994qI;
            } else {
                eVar = eVar2;
                f11 = 1.0f;
            }
            c6994qI.Y(false);
            c6994qI.P(-2138013678);
            if (hVar4 != null) {
                hVar4.invoke(c2086q.b(), c6994qI, Integer.valueOf((i12 >> 12) & 112));
            }
            c6994qI.Y(false);
            i iVarA2 = c2086q.a(C2062f1.e(r18, f11), O0.c.a.f14346h);
            float f13 = f12.f77438e;
            i iVarH = O0.h(iVarA2, f13, 0.0f, 2);
            C2103z c2103zA2 = C2099x.a(lVar, aVar2, c6994qI, 0);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            i iVarC3 = O0.h.c(iVarH, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA2, cVar, c6994qI);
            InterfaceC5563g.a.e eVar3 = eVar;
            H1.c(j0T3, eVar3, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC3, dVar, c6994qI);
            h(C2062f1.v(C2062f1.e(r18, 1.0f), null, 3), f12, hVar, hVar2, c6994qI, (i12 & 896) | (i12 & 112) | 6 | (i12 & 7168));
            f12 = f12;
            c6994qI.Y(true);
            c6994qI.Y(true);
            i iVarH2 = O0.h(C2062f1.e(aVar4, 1.0f), f13, 0.0f, 2);
            C2103z c2103zA3 = C2099x.a(lVar, aVar2, c6994qI, 0);
            int iHashCode4 = Long.hashCode(c6994qI.f86140T);
            J0 j0T4 = c6994qI.T();
            i iVarC4 = O0.h.c(iVarH2, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA3, cVar, c6994qI);
            H1.c(j0T4, eVar3, c6994qI);
            C1366x.f(iHashCode4, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC4, dVar, c6994qI);
            c6994qI.P(-2137982010);
            if (hVar5 == null) {
                hVar6 = hVar5;
            } else {
                hVar6 = hVar5;
                hVar6.invoke(c6994qI, Integer.valueOf((i12 >> 18) & 14));
                Unit unit = Unit.f62964a;
            }
            c6994qI.Y(false);
            c(f12, null, c6994qI, (i12 >> 3) & 14, 2);
            c6994qI.Y(true);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: v7.z
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    F f14 = f12;
                    h hVar7 = hVar;
                    h hVar8 = hVar2;
                    h hVar9 = hVar6;
                    a aVar5 = aVar;
                    E.i(iVar, f14, hVar7, hVar8, hVar3, hVar4, hVar9, aVar5, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void j(i iVar, F f10, h hVar, h hVar2, h hVar3, h hVar4, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        InterfaceC5563g.a.d dVar;
        float f11;
        boolean z10;
        h hVar5;
        h hVar6;
        C6994q c6994qI = interfaceC6988n.i(-1580613827);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(f10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(hVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(hVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(hVar3) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(hVar4) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i12 = i11;
        if ((74899 & i12) == 74898 && c6994qI.j()) {
            c6994qI.I();
            hVar5 = hVar4;
            hVar6 = hVar2;
        } else {
            i iVarE = C2062f1.e(iVar, 1.0f);
            C2057e.l lVar = C2057e.f18733c;
            C2103z c2103zA = C2099x.a(lVar, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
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
            InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar2, c6994qI);
            i.a aVar2 = i.a.f14365a;
            i iVarJ = O0.j(C2062f1.e(aVar2, 1.0f), 0.0f, 0.0f, 0.0f, f10.f77439f, 7);
            float f12 = f10.f77444k.f77533b;
            i iVarH = C2062f1.h(iVarJ, f12, 0.0f, 2);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14348j, c6994qI, 48);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = O0.h.c(iVarH, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar2, c6994qI);
            c6994qI.P(-131307422);
            if (hVar3 != null) {
                i iVarF = C2062f1.f(C2062f1.w(aVar2, null, 3), f12);
                Boolean bool = Boolean.FALSE;
                c6994qI.P(-131301360);
                Object objA = c6994qI.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    objA = new C2140n(5);
                    c6994qI.t(objA);
                }
                z10 = false;
                c6994qI.Y(false);
                dVar = dVar2;
                f11 = 1.0f;
                hVar3.k(iVarF, bool, (a) objA, c6994qI, Integer.valueOf(((i12 >> 3) & 7168) | BR.textColorOverride));
            } else {
                dVar = dVar2;
                f11 = 1.0f;
                z10 = false;
            }
            c6994qI.Y(z10);
            if (f11 <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            i iVarA = W.a(O0.j(new C2100x0(f11, true), 0.0f, 0.0f, f10.f77438e, 0.0f, 11), C1251m.e(0.0f, 0.0f, null, 7), 2);
            e.a aVar3 = f10.f77436c;
            C2103z c2103zA2 = C2099x.a(lVar, aVar3, c6994qI, 0);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            i iVarC3 = O0.h.c(iVarA, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA2, cVar, c6994qI);
            H1.c(j0T3, eVar, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
            InterfaceC5563g.a.d dVar3 = dVar;
            H1.c(iVarC3, dVar3, c6994qI);
            i iVarH2 = C2062f1.h(C2062f1.e(aVar2, f11), f10.f77440g, 0.0f, 2);
            C2103z c2103zA3 = C2099x.a(C2057e.f18735e, aVar3, c6994qI, 6);
            int iHashCode4 = Long.hashCode(c6994qI.f86140T);
            J0 j0T4 = c6994qI.T();
            i iVarC4 = O0.h.c(iVarH2, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA3, cVar, c6994qI);
            H1.c(j0T4, eVar, c6994qI);
            C1366x.f(iHashCode4, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC4, dVar3, c6994qI);
            int i13 = i12 >> 3;
            hVar.invoke(B.f18549a, c6994qI, Integer.valueOf((i13 & 112) | 6));
            c6994qI.Y(true);
            c6994qI.P(-571658469);
            if (hVar4 == null) {
                hVar5 = hVar4;
            } else {
                hVar5 = hVar4;
                hVar5.invoke(c6994qI, Integer.valueOf((i12 >> 15) & 14));
                Unit unit = Unit.f62964a;
            }
            c6994qI.Y(false);
            hVar6 = hVar2;
            C1135c.e((i12 >> 9) & 14, hVar6, c6994qI, true, true);
            c(f10, O0.h(aVar2, f10.f77438e, 0.0f, 2), c6994qI, i13 & 14, 0);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new H0.g(iVar, f10, hVar, hVar6, hVar3, hVar5, i10);
        }
    }
}
