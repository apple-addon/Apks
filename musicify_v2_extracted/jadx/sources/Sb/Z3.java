package Sb;

import J3.C1344j;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import com.apple.android.music.playback.BR;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Z3 {
    /* JADX WARN: Code duplicated, block: B:101:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:102:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:106:0x0272  */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4 A[PHI: r3 r9 r10
      0x00d4: PHI (r3v13 Sb.U3) = (r3v10 Sb.U3), (r3v9 Sb.U3), (r3v9 Sb.U3) binds: [B:79:0x00e5, B:71:0x00d0, B:72:0x00d2] A[DONT_GENERATE, DONT_INLINE]
      0x00d4: PHI (r9v26 O0.i) = (r9v4 O0.i), (r9v3 O0.i), (r9v3 O0.i) binds: [B:79:0x00e5, B:71:0x00d0, B:72:0x00d2] A[DONT_GENERATE, DONT_INLINE]
      0x00d4: PHI (r10v23 int) = (r10v14 int), (r10v13 int), (r10v24 int) binds: [B:79:0x00e5, B:71:0x00d0, B:72:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00da  */
    /* JADX WARN: Code duplicated, block: B:78:0x00df  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:85:0x0153  */
    /* JADX WARN: Code duplicated, block: B:88:0x0177  */
    /* JADX WARN: Code duplicated, block: B:91:0x0190  */
    /* JADX WARN: Code duplicated, block: B:92:0x0192  */
    /* JADX WARN: Code duplicated, block: B:95:0x0199 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:98:0x01a0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(O0.i iVar, final String title, U3 u9, final boolean z10, p308oi.a aVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        O0.i iVar2;
        int i12;
        final U3 u3A;
        p308oi.a aVar2;
        int i13;
        O0.i.a aVar3;
        O0.i iVar3;
        p308oi.a aVar4;
        C7015c.b bVar;
        Map mapO;
        Object objA;
        Object obj;
        boolean z11;
        Object objA2;
        p308oi.a aVar5;
        ?? r10;
        o1.E.a aVar6;
        final p308oi.a aVar7;
        final O0.i iVar4;
        C6994q c6994q;
        p506z0.S0 s0A0;
        kotlin.jvm.internal.l.g(title, "title");
        C6994q c6994qI = interfaceC6988n.i(-928596582);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
            iVar2 = iVar;
        } else if ((i10 & 6) == 0) {
            iVar2 = iVar;
            i12 = (c6994qI.O(iVar2) ? 4 : 2) | i10;
        } else {
            iVar2 = iVar;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(title) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(null) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                u3A = u9;
                int i15 = c6994qI.O(u3A) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
                i12 |= i15;
            } else {
                u3A = u9;
            }
            i12 |= i15;
        } else {
            u3A = u9;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c6994qI.c(z10) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        int i16 = i11 & 32;
        if (i16 == 0) {
            if ((196608 & i10) == 0) {
                aVar2 = aVar;
                i12 |= c6994qI.C(aVar2) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((74899 & i12) == 74898 || !c6994qI.j()) {
                c6994qI.z0();
                i13 = i10 & 1;
                aVar3 = O0.i.a.f14365a;
                if (i13 != 0 || c6994qI.g0()) {
                    if (i14 != 0) {
                        iVar2 = aVar3;
                    }
                    if ((i11 & 8) != 0) {
                        u3A = V3.a(c6994qI);
                        i12 &= -7169;
                    }
                    if (i16 != 0) {
                        iVar3 = iVar2;
                        aVar4 = null;
                    }
                    c6994qI.Z();
                    bVar = new C7015c.b();
                    bVar.c(title);
                    mapO = p042bi.y.f36259a;
                    c6994qI.P(-1047834322);
                    if (z10) {
                        float f10 = C2157a4.f20039a;
                        bVar.f86350a.append((char) 8239);
                        float f11 = 1;
                        mapO = p042bi.G.o(new Pair("chevron-id", new p024b0.L0(new p507z1.A(1, O1.q.p(8589934592L, f11), O1.q.p(8589934592L, f11)), new H0.h(-731606624, new Y3(u3A.f19857b, ((O1.c) c6994qI.y(C5675o0.f67966h)).y1()), true))));
                        p024b0.M0.a(bVar, "chevron-id");
                    }
                    Map map = mapO;
                    c6994qI.Y(false);
                    O0.i iVarJ = S.O0.j(iVar3, 0.0f, C2157a4.f20039a, 0.0f, 0.0f, 13);
                    O0.i iVar5 = iVar3;
                    c6994qI.P(-1047814401);
                    objA = c6994qI.A();
                    obj = InterfaceC6988n.a.f86081a;
                    if (objA == obj) {
                        objA = C1344j.c(c6994qI);
                    }
                    Q.k kVar = (Q.k) objA;
                    c6994qI.Y(false);
                    c6994qI.P(-1047811503);
                    if ((458752 & i12) == 131072) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objA2 = c6994qI.A();
                    if (!z11 || objA2 == obj) {
                        aVar5 = aVar4;
                        r10 = 0;
                        objA2 = new W3(0, aVar5);
                        c6994qI.t(objA2);
                    } else {
                        r10 = 0;
                        aVar5 = aVar4;
                    }
                    c6994qI.Y(r10);
                    O0.i iVarB = K.U.b(iVarJ, kVar, null, false, null, (p308oi.a) objA2, 28);
                    C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, r10);
                    int iHashCode = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T = c6994qI.T();
                    O0.i iVarC = O0.h.c(iVarB, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar6 = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar6);
                    } else {
                        c6994qI.r();
                    }
                    p506z0.H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
                    p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                    p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                    p446w0.S5.c(bVar.i(), null, u3A.f19856a, 0L, 0L, null, 0L, 0, false, 0, 0, map, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35703f.d(c6994qI), c6994qI, 0, 0, 196602);
                    C6994q c6994q2 = c6994qI;
                    c6994q2.P(203608137);
                    E1.M.c(C2062f1.f(aVar3, C2157a4.f20040b), c6994q2);
                    c6994q2.Y(false);
                    c6994q2.Y(true);
                    aVar7 = aVar5;
                    iVar4 = iVar5;
                    c6994q = c6994q2;
                } else {
                    c6994qI.I();
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                }
                iVar3 = iVar2;
                aVar4 = aVar2;
                c6994qI.Z();
                bVar = new C7015c.b();
                bVar.c(title);
                mapO = p042bi.y.f36259a;
                c6994qI.P(-1047834322);
                if (z10) {
                    float f12 = C2157a4.f20039a;
                    bVar.f86350a.append((char) 8239);
                    float f13 = 1;
                    mapO = p042bi.G.o(new Pair("chevron-id", new p024b0.L0(new p507z1.A(1, O1.q.p(8589934592L, f13), O1.q.p(8589934592L, f13)), new H0.h(-731606624, new Y3(u3A.f19857b, ((O1.c) c6994qI.y(C5675o0.f67966h)).y1()), true))));
                    p024b0.M0.a(bVar, "chevron-id");
                }
                Map map2 = mapO;
                c6994qI.Y(false);
                O0.i iVarJ2 = S.O0.j(iVar3, 0.0f, C2157a4.f20039a, 0.0f, 0.0f, 13);
                O0.i iVar6 = iVar3;
                c6994qI.P(-1047814401);
                objA = c6994qI.A();
                obj = InterfaceC6988n.a.f86081a;
                if (objA == obj) {
                    objA = C1344j.c(c6994qI);
                }
                Q.k kVar2 = (Q.k) objA;
                c6994qI.Y(false);
                c6994qI.P(-1047811503);
                if ((458752 & i12) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objA2 = c6994qI.A();
                if (z11) {
                    aVar5 = aVar4;
                    r10 = 0;
                    objA2 = new W3(0, aVar5);
                    c6994qI.t(objA2);
                } else {
                    aVar5 = aVar4;
                    r10 = 0;
                    objA2 = new W3(0, aVar5);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(r10);
                O0.i iVarB2 = K.U.b(iVarJ2, kVar2, null, false, null, (p308oi.a) objA2, 28);
                C2103z c2103zA2 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, r10);
                int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T2 = c6994qI.T();
                O0.i iVarC2 = O0.h.c(iVarB2, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar6 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar6);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(c2103zA2, InterfaceC5563g.a.f66771f, c6994qI);
                p506z0.H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994qI);
                p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
                p446w0.S5.c(bVar.i(), null, u3A.f19856a, 0L, 0L, null, 0L, 0, false, 0, 0, map2, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35703f.d(c6994qI), c6994qI, 0, 0, 196602);
                C6994q c6994q3 = c6994qI;
                c6994q3.P(203608137);
                E1.M.c(C2062f1.f(aVar3, C2157a4.f20040b), c6994q3);
                c6994q3.Y(false);
                c6994q3.Y(true);
                aVar7 = aVar5;
                iVar4 = iVar6;
                c6994q = c6994q3;
            } else {
                c6994qI.I();
                c6994q = c6994qI;
                iVar4 = iVar2;
                aVar7 = aVar2;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.X3
                    @Override // p308oi.p
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        p308oi.a aVar8 = aVar7;
                        Z3.a(iVar4, title, u3A, z10, aVar8, (InterfaceC6988n) obj2, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 196608;
        aVar2 = aVar;
        if ((74899 & i12) == 74898) {
            c6994qI.z0();
            i13 = i10 & 1;
            aVar3 = O0.i.a.f14365a;
            if (i13 != 0) {
                if (i14 != 0) {
                    iVar2 = aVar3;
                }
                if ((i11 & 8) != 0) {
                    u3A = V3.a(c6994qI);
                    i12 &= -7169;
                }
                if (i16 != 0) {
                    iVar3 = iVar2;
                    aVar4 = null;
                } else {
                    iVar3 = iVar2;
                    aVar4 = aVar2;
                }
            } else {
                if (i14 != 0) {
                    iVar2 = aVar3;
                }
                if ((i11 & 8) != 0) {
                    u3A = V3.a(c6994qI);
                    i12 &= -7169;
                }
                if (i16 != 0) {
                    iVar3 = iVar2;
                    aVar4 = null;
                } else {
                    iVar3 = iVar2;
                    aVar4 = aVar2;
                }
            }
            c6994qI.Z();
            bVar = new C7015c.b();
            bVar.c(title);
            mapO = p042bi.y.f36259a;
            c6994qI.P(-1047834322);
            if (z10) {
                float f14 = C2157a4.f20039a;
                bVar.f86350a.append((char) 8239);
                float f15 = 1;
                mapO = p042bi.G.o(new Pair("chevron-id", new p024b0.L0(new p507z1.A(1, O1.q.p(8589934592L, f15), O1.q.p(8589934592L, f15)), new H0.h(-731606624, new Y3(u3A.f19857b, ((O1.c) c6994qI.y(C5675o0.f67966h)).y1()), true))));
                p024b0.M0.a(bVar, "chevron-id");
            }
            Map map3 = mapO;
            c6994qI.Y(false);
            O0.i iVarJ3 = S.O0.j(iVar3, 0.0f, C2157a4.f20039a, 0.0f, 0.0f, 13);
            O0.i iVar7 = iVar3;
            c6994qI.P(-1047814401);
            objA = c6994qI.A();
            obj = InterfaceC6988n.a.f86081a;
            if (objA == obj) {
                objA = C1344j.c(c6994qI);
            }
            Q.k kVar3 = (Q.k) objA;
            c6994qI.Y(false);
            c6994qI.P(-1047811503);
            if ((458752 & i12) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            objA2 = c6994qI.A();
            if (z11) {
                aVar5 = aVar4;
                r10 = 0;
                objA2 = new W3(0, aVar5);
                c6994qI.t(objA2);
            } else {
                aVar5 = aVar4;
                r10 = 0;
                objA2 = new W3(0, aVar5);
                c6994qI.t(objA2);
            }
            c6994qI.Y(r10);
            O0.i iVarB3 = K.U.b(iVarJ3, kVar3, null, false, null, (p308oi.a) objA2, 28);
            C2103z c2103zA3 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, r10);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T3 = c6994qI.T();
            O0.i iVarC3 = O0.h.c(iVarB3, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar6 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar6);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2103zA3, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994qI);
            p446w0.S5.c(bVar.i(), null, u3A.f19856a, 0L, 0L, null, 0L, 0, false, 0, 0, map3, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35703f.d(c6994qI), c6994qI, 0, 0, 196602);
            C6994q c6994q4 = c6994qI;
            c6994q4.P(203608137);
            E1.M.c(C2062f1.f(aVar3, C2157a4.f20040b), c6994q4);
            c6994q4.Y(false);
            c6994q4.Y(true);
            aVar7 = aVar5;
            iVar4 = iVar7;
            c6994q = c6994q4;
        } else {
            c6994qI.z0();
            i13 = i10 & 1;
            aVar3 = O0.i.a.f14365a;
            if (i13 != 0) {
                if (i14 != 0) {
                    iVar2 = aVar3;
                }
                if ((i11 & 8) != 0) {
                    u3A = V3.a(c6994qI);
                    i12 &= -7169;
                }
                if (i16 != 0) {
                    iVar3 = iVar2;
                    aVar4 = null;
                } else {
                    iVar3 = iVar2;
                    aVar4 = aVar2;
                }
            } else {
                if (i14 != 0) {
                    iVar2 = aVar3;
                }
                if ((i11 & 8) != 0) {
                    u3A = V3.a(c6994qI);
                    i12 &= -7169;
                }
                if (i16 != 0) {
                    iVar3 = iVar2;
                    aVar4 = null;
                } else {
                    iVar3 = iVar2;
                    aVar4 = aVar2;
                }
            }
            c6994qI.Z();
            bVar = new C7015c.b();
            bVar.c(title);
            mapO = p042bi.y.f36259a;
            c6994qI.P(-1047834322);
            if (z10) {
                float f16 = C2157a4.f20039a;
                bVar.f86350a.append((char) 8239);
                float f17 = 1;
                mapO = p042bi.G.o(new Pair("chevron-id", new p024b0.L0(new p507z1.A(1, O1.q.p(8589934592L, f17), O1.q.p(8589934592L, f17)), new H0.h(-731606624, new Y3(u3A.f19857b, ((O1.c) c6994qI.y(C5675o0.f67966h)).y1()), true))));
                p024b0.M0.a(bVar, "chevron-id");
            }
            Map map4 = mapO;
            c6994qI.Y(false);
            O0.i iVarJ4 = S.O0.j(iVar3, 0.0f, C2157a4.f20039a, 0.0f, 0.0f, 13);
            O0.i iVar8 = iVar3;
            c6994qI.P(-1047814401);
            objA = c6994qI.A();
            obj = InterfaceC6988n.a.f86081a;
            if (objA == obj) {
                objA = C1344j.c(c6994qI);
            }
            Q.k kVar4 = (Q.k) objA;
            c6994qI.Y(false);
            c6994qI.P(-1047811503);
            if ((458752 & i12) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            objA2 = c6994qI.A();
            if (z11) {
                aVar5 = aVar4;
                r10 = 0;
                objA2 = new W3(0, aVar5);
                c6994qI.t(objA2);
            } else {
                aVar5 = aVar4;
                r10 = 0;
                objA2 = new W3(0, aVar5);
                c6994qI.t(objA2);
            }
            c6994qI.Y(r10);
            O0.i iVarB4 = K.U.b(iVarJ4, kVar4, null, false, null, (p308oi.a) objA2, 28);
            C2103z c2103zA4 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, r10);
            int iHashCode4 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T4 = c6994qI.T();
            O0.i iVarC4 = O0.h.c(iVarB4, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar6 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar6);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2103zA4, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T4, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode4), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC4, InterfaceC5563g.a.f66769d, c6994qI);
            p446w0.S5.c(bVar.i(), null, u3A.f19856a, 0L, 0L, null, 0L, 0, false, 0, 0, map4, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35703f.d(c6994qI), c6994qI, 0, 0, 196602);
            C6994q c6994q5 = c6994qI;
            c6994q5.P(203608137);
            E1.M.c(C2062f1.f(aVar3, C2157a4.f20040b), c6994q5);
            c6994q5.Y(false);
            c6994q5.Y(true);
            aVar7 = aVar5;
            iVar4 = iVar8;
            c6994q = c6994q5;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.X3
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    p308oi.a aVar8 = aVar7;
                    Z3.a(iVar4, title, u3A, z10, aVar8, (InterfaceC6988n) obj2, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
