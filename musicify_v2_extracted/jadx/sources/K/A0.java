package K;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A0 {
    /* JADX WARN: Code duplicated, block: B:101:0x0119  */
    /* JADX WARN: Code duplicated, block: B:102:0x011b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0122 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x0124  */
    /* JADX WARN: Code duplicated, block: B:108:0x0137  */
    /* JADX WARN: Code duplicated, block: B:111:0x0156  */
    /* JADX WARN: Code duplicated, block: B:114:0x0179  */
    /* JADX WARN: Code duplicated, block: B:115:0x017d  */
    /* JADX WARN: Code duplicated, block: B:117:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:120:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:46:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x0096  */
    /* JADX WARN: Code duplicated, block: B:61:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x00de  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:89:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:95:0x0100  */
    /* JADX WARN: Code duplicated, block: B:96:0x0107  */
    /* JADX WARN: Code duplicated, block: B:99:0x010d  */
    public static final void a(final Z0.c cVar, final String str, O0.i iVar, O0.c cVar2, InterfaceC5453k interfaceC5453k, float f10, V0.r rVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        O0.i iVar2;
        int i13;
        int i14;
        int i15;
        InterfaceC5453k interfaceC5453k2;
        int i16;
        int i17;
        float f11;
        int i18;
        int i19;
        V0.r rVar2;
        int i20;
        int i21;
        boolean z10;
        final O0.i iVar3;
        final InterfaceC5453k interfaceC5453k3;
        final float f12;
        final V0.r rVar3;
        final O0.c cVar3;
        p506z0.S0 s0A0;
        O0.i iVarB;
        O0.i iVar4;
        O0.c cVar4;
        InterfaceC5453k interfaceC5453k4;
        float f13;
        V0.r rVar4;
        InterfaceC6988n.a.C0912a c0912a;
        Object objA;
        o1.E.a aVar;
        boolean z11;
        Object objA2;
        C6994q c6994qI = interfaceC6988n.i(1142754848);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? c6994qI.O(cVar) : c6994qI.C(cVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(str) ? 32 : 16;
        }
        int i22 = i11 & 4;
        if (i22 == 0) {
            if ((i10 & BR.showDescription) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    if (c6994qI.O(cVar2)) {
                        i14 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i14 = 1024;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 16;
                if (i15 != 0) {
                    if ((i10 & 24576) == 0) {
                        interfaceC5453k2 = interfaceC5453k;
                        if (c6994qI.O(interfaceC5453k2)) {
                            i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i16;
                    }
                    i17 = i11 & 32;
                    if (i17 != 0) {
                        if ((196608 & i10) == 0) {
                            f11 = f10;
                            if (c6994qI.d(f11)) {
                                i18 = 131072;
                            } else {
                                i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            }
                            i12 |= i18;
                        }
                        i19 = i11 & 64;
                        if (i19 != 0) {
                            if ((1572864 & i10) == 0) {
                                rVar2 = rVar;
                                if (c6994qI.O(rVar2)) {
                                    i20 = 1048576;
                                } else {
                                    i20 = 524288;
                                }
                                i12 |= i20;
                            }
                            i21 = i12;
                            if ((i12 & 599187) != 599186) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (c6994qI.s(i21 & 1, z10)) {
                                iVarB = O0.i.a.f14365a;
                                if (i22 != 0) {
                                    iVar4 = iVarB;
                                } else {
                                    iVar4 = iVar2;
                                }
                                if (i13 != 0) {
                                    cVar4 = O0.c.a.f14343e;
                                } else {
                                    cVar4 = cVar2;
                                }
                                if (i15 != 0) {
                                    interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                                } else {
                                    interfaceC5453k4 = interfaceC5453k2;
                                }
                                if (i17 != 0) {
                                    f13 = 1.0f;
                                } else {
                                    f13 = f11;
                                }
                                if (i19 != 0) {
                                    rVar4 = null;
                                } else {
                                    rVar4 = rVar2;
                                }
                                c0912a = InterfaceC6988n.a.f86081a;
                                if (str != null) {
                                    c6994qI.P(1899222916);
                                    if ((i21 & 112) == 32) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    objA2 = c6994qI.A();
                                    if (z11 || objA2 == c0912a) {
                                        objA2 = new C1566w0(str, 0);
                                        c6994qI.t(objA2);
                                    }
                                    iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                                    c6994qI.Y(false);
                                } else {
                                    c6994qI.P(1899381698);
                                    c6994qI.Y(false);
                                }
                                O0.i iVarG = Kf.f.g(iVar4.d1(iVarB));
                                O0.i iVar5 = iVar4;
                                O0.c cVar5 = cVar4;
                                O0.i iVarA = S0.r.a(iVarG, cVar, cVar5, interfaceC5453k4, f13, rVar4, 2);
                                objA = c6994qI.A();
                                if (objA == c0912a) {
                                    objA = C1572z0.f9855a;
                                    c6994qI.t(objA);
                                }
                                InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA;
                                int iHashCode = Long.hashCode(c6994qI.f86140T);
                                O0.i iVarC = O0.h.c(iVarA, c6994qI);
                                p506z0.J0 j0T = c6994qI.T();
                                InterfaceC5563g.f66765I.getClass();
                                aVar = InterfaceC5563g.a.f66767b;
                                c6994qI.G();
                                if (c6994qI.f86139S) {
                                    c6994qI.H(aVar);
                                } else {
                                    c6994qI.r();
                                }
                                H1.c(interfaceC5434a0, InterfaceC5563g.a.f66771f, c6994qI);
                                H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                                H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                                H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                                c6994qI.Y(true);
                                f12 = f13;
                                rVar3 = rVar4;
                                cVar3 = cVar5;
                                interfaceC5453k3 = interfaceC5453k4;
                                iVar3 = iVar5;
                            } else {
                                c6994qI.I();
                                iVar3 = iVar2;
                                interfaceC5453k3 = interfaceC5453k2;
                                f12 = f11;
                                rVar3 = rVar2;
                                cVar3 = cVar2;
                            }
                            s0A0 = c6994qI.a0();
                            if (s0A0 != null) {
                                s0A0.f85921d = new p308oi.p() { // from class: K.x0
                                    @Override // p308oi.p
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                        V0.r rVar5 = rVar3;
                                        A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                                        return Unit.f62964a;
                                    }
                                };
                            }
                        }
                        i12 |= 1572864;
                        rVar2 = rVar;
                        i21 = i12;
                        if ((i12 & 599187) != 599186) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (c6994qI.s(i21 & 1, z10)) {
                            iVarB = O0.i.a.f14365a;
                            if (i22 != 0) {
                                iVar4 = iVarB;
                            } else {
                                iVar4 = iVar2;
                            }
                            if (i13 != 0) {
                                cVar4 = O0.c.a.f14343e;
                            } else {
                                cVar4 = cVar2;
                            }
                            if (i15 != 0) {
                                interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                            } else {
                                interfaceC5453k4 = interfaceC5453k2;
                            }
                            if (i17 != 0) {
                                f13 = 1.0f;
                            } else {
                                f13 = f11;
                            }
                            if (i19 != 0) {
                                rVar4 = null;
                            } else {
                                rVar4 = rVar2;
                            }
                            c0912a = InterfaceC6988n.a.f86081a;
                            if (str != null) {
                                c6994qI.P(1899222916);
                                if ((i21 & 112) == 32) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                objA2 = c6994qI.A();
                                if (z11) {
                                    objA2 = new C1566w0(str, 0);
                                    c6994qI.t(objA2);
                                } else {
                                    objA2 = new C1566w0(str, 0);
                                    c6994qI.t(objA2);
                                }
                                iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                                c6994qI.Y(false);
                            } else {
                                c6994qI.P(1899381698);
                                c6994qI.Y(false);
                            }
                            O0.i iVarG2 = Kf.f.g(iVar4.d1(iVarB));
                            O0.i iVar6 = iVar4;
                            O0.c cVar6 = cVar4;
                            O0.i iVarA2 = S0.r.a(iVarG2, cVar, cVar6, interfaceC5453k4, f13, rVar4, 2);
                            objA = c6994qI.A();
                            if (objA == c0912a) {
                                objA = C1572z0.f9855a;
                                c6994qI.t(objA);
                            }
                            InterfaceC5434a0 interfaceC5434a1 = (InterfaceC5434a0) objA;
                            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                            O0.i iVarC2 = O0.h.c(iVarA2, c6994qI);
                            p506z0.J0 j0T2 = c6994qI.T();
                            InterfaceC5563g.f66765I.getClass();
                            aVar = InterfaceC5563g.a.f66767b;
                            c6994qI.G();
                            if (c6994qI.f86139S) {
                                c6994qI.H(aVar);
                            } else {
                                c6994qI.r();
                            }
                            H1.c(interfaceC5434a1, InterfaceC5563g.a.f66771f, c6994qI);
                            H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994qI);
                            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
                            H1.a(c6994qI, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
                            c6994qI.Y(true);
                            f12 = f13;
                            rVar3 = rVar4;
                            cVar3 = cVar6;
                            interfaceC5453k3 = interfaceC5453k4;
                            iVar3 = iVar6;
                        } else {
                            c6994qI.I();
                            iVar3 = iVar2;
                            interfaceC5453k3 = interfaceC5453k2;
                            f12 = f11;
                            rVar3 = rVar2;
                            cVar3 = cVar2;
                        }
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p308oi.p() { // from class: K.x0
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                    V0.r rVar5 = rVar3;
                                    A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                                    return Unit.f62964a;
                                }
                            };
                        }
                    }
                    i12 |= 196608;
                    f11 = f10;
                    i19 = i11 & 64;
                    if (i19 != 0) {
                        if ((1572864 & i10) == 0) {
                            rVar2 = rVar;
                            if (c6994qI.O(rVar2)) {
                                i20 = 1048576;
                            } else {
                                i20 = 524288;
                            }
                            i12 |= i20;
                        }
                        i21 = i12;
                        if ((i12 & 599187) != 599186) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (c6994qI.s(i21 & 1, z10)) {
                            iVarB = O0.i.a.f14365a;
                            if (i22 != 0) {
                                iVar4 = iVarB;
                            } else {
                                iVar4 = iVar2;
                            }
                            if (i13 != 0) {
                                cVar4 = O0.c.a.f14343e;
                            } else {
                                cVar4 = cVar2;
                            }
                            if (i15 != 0) {
                                interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                            } else {
                                interfaceC5453k4 = interfaceC5453k2;
                            }
                            if (i17 != 0) {
                                f13 = 1.0f;
                            } else {
                                f13 = f11;
                            }
                            if (i19 != 0) {
                                rVar4 = null;
                            } else {
                                rVar4 = rVar2;
                            }
                            c0912a = InterfaceC6988n.a.f86081a;
                            if (str != null) {
                                c6994qI.P(1899222916);
                                if ((i21 & 112) == 32) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                objA2 = c6994qI.A();
                                if (z11) {
                                    objA2 = new C1566w0(str, 0);
                                    c6994qI.t(objA2);
                                } else {
                                    objA2 = new C1566w0(str, 0);
                                    c6994qI.t(objA2);
                                }
                                iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                                c6994qI.Y(false);
                            } else {
                                c6994qI.P(1899381698);
                                c6994qI.Y(false);
                            }
                            O0.i iVarG3 = Kf.f.g(iVar4.d1(iVarB));
                            O0.i iVar7 = iVar4;
                            O0.c cVar7 = cVar4;
                            O0.i iVarA3 = S0.r.a(iVarG3, cVar, cVar7, interfaceC5453k4, f13, rVar4, 2);
                            objA = c6994qI.A();
                            if (objA == c0912a) {
                                objA = C1572z0.f9855a;
                                c6994qI.t(objA);
                            }
                            InterfaceC5434a0 interfaceC5434a2 = (InterfaceC5434a0) objA;
                            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                            O0.i iVarC3 = O0.h.c(iVarA3, c6994qI);
                            p506z0.J0 j0T3 = c6994qI.T();
                            InterfaceC5563g.f66765I.getClass();
                            aVar = InterfaceC5563g.a.f66767b;
                            c6994qI.G();
                            if (c6994qI.f86139S) {
                                c6994qI.H(aVar);
                            } else {
                                c6994qI.r();
                            }
                            H1.c(interfaceC5434a2, InterfaceC5563g.a.f66771f, c6994qI);
                            H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994qI);
                            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                            H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994qI);
                            H1.a(c6994qI, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
                            c6994qI.Y(true);
                            f12 = f13;
                            rVar3 = rVar4;
                            cVar3 = cVar7;
                            interfaceC5453k3 = interfaceC5453k4;
                            iVar3 = iVar7;
                        } else {
                            c6994qI.I();
                            iVar3 = iVar2;
                            interfaceC5453k3 = interfaceC5453k2;
                            f12 = f11;
                            rVar3 = rVar2;
                            cVar3 = cVar2;
                        }
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p308oi.p() { // from class: K.x0
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                    V0.r rVar5 = rVar3;
                                    A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                                    return Unit.f62964a;
                                }
                            };
                        }
                    }
                    i12 |= 1572864;
                    rVar2 = rVar;
                    i21 = i12;
                    if ((i12 & 599187) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i21 & 1, z10)) {
                        iVarB = O0.i.a.f14365a;
                        if (i22 != 0) {
                            iVar4 = iVarB;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i13 != 0) {
                            cVar4 = O0.c.a.f14343e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i15 != 0) {
                            interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                        } else {
                            interfaceC5453k4 = interfaceC5453k2;
                        }
                        if (i17 != 0) {
                            f13 = 1.0f;
                        } else {
                            f13 = f11;
                        }
                        if (i19 != 0) {
                            rVar4 = null;
                        } else {
                            rVar4 = rVar2;
                        }
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (str != null) {
                            c6994qI.P(1899222916);
                            if ((i21 & 112) == 32) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            objA2 = c6994qI.A();
                            if (z11) {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            } else {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            }
                            iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                            c6994qI.Y(false);
                        } else {
                            c6994qI.P(1899381698);
                            c6994qI.Y(false);
                        }
                        O0.i iVarG4 = Kf.f.g(iVar4.d1(iVarB));
                        O0.i iVar8 = iVar4;
                        O0.c cVar8 = cVar4;
                        O0.i iVarA4 = S0.r.a(iVarG4, cVar, cVar8, interfaceC5453k4, f13, rVar4, 2);
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = C1572z0.f9855a;
                            c6994qI.t(objA);
                        }
                        InterfaceC5434a0 interfaceC5434a3 = (InterfaceC5434a0) objA;
                        int iHashCode4 = Long.hashCode(c6994qI.f86140T);
                        O0.i iVarC4 = O0.h.c(iVarA4, c6994qI);
                        p506z0.J0 j0T4 = c6994qI.T();
                        InterfaceC5563g.f66765I.getClass();
                        aVar = InterfaceC5563g.a.f66767b;
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a3, InterfaceC5563g.a.f66771f, c6994qI);
                        H1.c(j0T4, InterfaceC5563g.a.f66770e, c6994qI);
                        H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC4, InterfaceC5563g.a.f66769d, c6994qI);
                        H1.a(c6994qI, Integer.valueOf(iHashCode4), InterfaceC5563g.a.f66772g);
                        c6994qI.Y(true);
                        f12 = f13;
                        rVar3 = rVar4;
                        cVar3 = cVar8;
                        interfaceC5453k3 = interfaceC5453k4;
                        iVar3 = iVar8;
                    } else {
                        c6994qI.I();
                        iVar3 = iVar2;
                        interfaceC5453k3 = interfaceC5453k2;
                        f12 = f11;
                        rVar3 = rVar2;
                        cVar3 = cVar2;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: K.x0
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                V0.r rVar5 = rVar3;
                                A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i12 |= 24576;
                interfaceC5453k2 = interfaceC5453k;
                i17 = i11 & 32;
                if (i17 != 0) {
                    if ((196608 & i10) == 0) {
                        f11 = f10;
                        if (c6994qI.d(f11)) {
                            i18 = 131072;
                        } else {
                            i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i18;
                    }
                    i19 = i11 & 64;
                    if (i19 != 0) {
                        if ((1572864 & i10) == 0) {
                            rVar2 = rVar;
                            if (c6994qI.O(rVar2)) {
                                i20 = 1048576;
                            } else {
                                i20 = 524288;
                            }
                            i12 |= i20;
                        }
                        i21 = i12;
                        if ((i12 & 599187) != 599186) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (c6994qI.s(i21 & 1, z10)) {
                            iVarB = O0.i.a.f14365a;
                            if (i22 != 0) {
                                iVar4 = iVarB;
                            } else {
                                iVar4 = iVar2;
                            }
                            if (i13 != 0) {
                                cVar4 = O0.c.a.f14343e;
                            } else {
                                cVar4 = cVar2;
                            }
                            if (i15 != 0) {
                                interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                            } else {
                                interfaceC5453k4 = interfaceC5453k2;
                            }
                            if (i17 != 0) {
                                f13 = 1.0f;
                            } else {
                                f13 = f11;
                            }
                            if (i19 != 0) {
                                rVar4 = null;
                            } else {
                                rVar4 = rVar2;
                            }
                            c0912a = InterfaceC6988n.a.f86081a;
                            if (str != null) {
                                c6994qI.P(1899222916);
                                if ((i21 & 112) == 32) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                objA2 = c6994qI.A();
                                if (z11) {
                                    objA2 = new C1566w0(str, 0);
                                    c6994qI.t(objA2);
                                } else {
                                    objA2 = new C1566w0(str, 0);
                                    c6994qI.t(objA2);
                                }
                                iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                                c6994qI.Y(false);
                            } else {
                                c6994qI.P(1899381698);
                                c6994qI.Y(false);
                            }
                            O0.i iVarG5 = Kf.f.g(iVar4.d1(iVarB));
                            O0.i iVar9 = iVar4;
                            O0.c cVar9 = cVar4;
                            O0.i iVarA5 = S0.r.a(iVarG5, cVar, cVar9, interfaceC5453k4, f13, rVar4, 2);
                            objA = c6994qI.A();
                            if (objA == c0912a) {
                                objA = C1572z0.f9855a;
                                c6994qI.t(objA);
                            }
                            InterfaceC5434a0 interfaceC5434a4 = (InterfaceC5434a0) objA;
                            int iHashCode5 = Long.hashCode(c6994qI.f86140T);
                            O0.i iVarC5 = O0.h.c(iVarA5, c6994qI);
                            p506z0.J0 j0T5 = c6994qI.T();
                            InterfaceC5563g.f66765I.getClass();
                            aVar = InterfaceC5563g.a.f66767b;
                            c6994qI.G();
                            if (c6994qI.f86139S) {
                                c6994qI.H(aVar);
                            } else {
                                c6994qI.r();
                            }
                            H1.c(interfaceC5434a4, InterfaceC5563g.a.f66771f, c6994qI);
                            H1.c(j0T5, InterfaceC5563g.a.f66770e, c6994qI);
                            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                            H1.c(iVarC5, InterfaceC5563g.a.f66769d, c6994qI);
                            H1.a(c6994qI, Integer.valueOf(iHashCode5), InterfaceC5563g.a.f66772g);
                            c6994qI.Y(true);
                            f12 = f13;
                            rVar3 = rVar4;
                            cVar3 = cVar9;
                            interfaceC5453k3 = interfaceC5453k4;
                            iVar3 = iVar9;
                        } else {
                            c6994qI.I();
                            iVar3 = iVar2;
                            interfaceC5453k3 = interfaceC5453k2;
                            f12 = f11;
                            rVar3 = rVar2;
                            cVar3 = cVar2;
                        }
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p308oi.p() { // from class: K.x0
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                    V0.r rVar5 = rVar3;
                                    A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                                    return Unit.f62964a;
                                }
                            };
                        }
                    }
                    i12 |= 1572864;
                    rVar2 = rVar;
                    i21 = i12;
                    if ((i12 & 599187) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i21 & 1, z10)) {
                        iVarB = O0.i.a.f14365a;
                        if (i22 != 0) {
                            iVar4 = iVarB;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i13 != 0) {
                            cVar4 = O0.c.a.f14343e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i15 != 0) {
                            interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                        } else {
                            interfaceC5453k4 = interfaceC5453k2;
                        }
                        if (i17 != 0) {
                            f13 = 1.0f;
                        } else {
                            f13 = f11;
                        }
                        if (i19 != 0) {
                            rVar4 = null;
                        } else {
                            rVar4 = rVar2;
                        }
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (str != null) {
                            c6994qI.P(1899222916);
                            if ((i21 & 112) == 32) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            objA2 = c6994qI.A();
                            if (z11) {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            } else {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            }
                            iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                            c6994qI.Y(false);
                        } else {
                            c6994qI.P(1899381698);
                            c6994qI.Y(false);
                        }
                        O0.i iVarG6 = Kf.f.g(iVar4.d1(iVarB));
                        O0.i iVar10 = iVar4;
                        O0.c cVar10 = cVar4;
                        O0.i iVarA6 = S0.r.a(iVarG6, cVar, cVar10, interfaceC5453k4, f13, rVar4, 2);
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = C1572z0.f9855a;
                            c6994qI.t(objA);
                        }
                        InterfaceC5434a0 interfaceC5434a5 = (InterfaceC5434a0) objA;
                        int iHashCode6 = Long.hashCode(c6994qI.f86140T);
                        O0.i iVarC6 = O0.h.c(iVarA6, c6994qI);
                        p506z0.J0 j0T6 = c6994qI.T();
                        InterfaceC5563g.f66765I.getClass();
                        aVar = InterfaceC5563g.a.f66767b;
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a5, InterfaceC5563g.a.f66771f, c6994qI);
                        H1.c(j0T6, InterfaceC5563g.a.f66770e, c6994qI);
                        H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC6, InterfaceC5563g.a.f66769d, c6994qI);
                        H1.a(c6994qI, Integer.valueOf(iHashCode6), InterfaceC5563g.a.f66772g);
                        c6994qI.Y(true);
                        f12 = f13;
                        rVar3 = rVar4;
                        cVar3 = cVar10;
                        interfaceC5453k3 = interfaceC5453k4;
                        iVar3 = iVar10;
                    } else {
                        c6994qI.I();
                        iVar3 = iVar2;
                        interfaceC5453k3 = interfaceC5453k2;
                        f12 = f11;
                        rVar3 = rVar2;
                        cVar3 = cVar2;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: K.x0
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                V0.r rVar5 = rVar3;
                                A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i12 |= 196608;
                f11 = f10;
                i19 = i11 & 64;
                if (i19 != 0) {
                    if ((1572864 & i10) == 0) {
                        rVar2 = rVar;
                        if (c6994qI.O(rVar2)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i12 |= i20;
                    }
                    i21 = i12;
                    if ((i12 & 599187) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i21 & 1, z10)) {
                        iVarB = O0.i.a.f14365a;
                        if (i22 != 0) {
                            iVar4 = iVarB;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i13 != 0) {
                            cVar4 = O0.c.a.f14343e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i15 != 0) {
                            interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                        } else {
                            interfaceC5453k4 = interfaceC5453k2;
                        }
                        if (i17 != 0) {
                            f13 = 1.0f;
                        } else {
                            f13 = f11;
                        }
                        if (i19 != 0) {
                            rVar4 = null;
                        } else {
                            rVar4 = rVar2;
                        }
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (str != null) {
                            c6994qI.P(1899222916);
                            if ((i21 & 112) == 32) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            objA2 = c6994qI.A();
                            if (z11) {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            } else {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            }
                            iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                            c6994qI.Y(false);
                        } else {
                            c6994qI.P(1899381698);
                            c6994qI.Y(false);
                        }
                        O0.i iVarG7 = Kf.f.g(iVar4.d1(iVarB));
                        O0.i iVar11 = iVar4;
                        O0.c cVar11 = cVar4;
                        O0.i iVarA7 = S0.r.a(iVarG7, cVar, cVar11, interfaceC5453k4, f13, rVar4, 2);
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = C1572z0.f9855a;
                            c6994qI.t(objA);
                        }
                        InterfaceC5434a0 interfaceC5434a6 = (InterfaceC5434a0) objA;
                        int iHashCode7 = Long.hashCode(c6994qI.f86140T);
                        O0.i iVarC7 = O0.h.c(iVarA7, c6994qI);
                        p506z0.J0 j0T7 = c6994qI.T();
                        InterfaceC5563g.f66765I.getClass();
                        aVar = InterfaceC5563g.a.f66767b;
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a6, InterfaceC5563g.a.f66771f, c6994qI);
                        H1.c(j0T7, InterfaceC5563g.a.f66770e, c6994qI);
                        H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC7, InterfaceC5563g.a.f66769d, c6994qI);
                        H1.a(c6994qI, Integer.valueOf(iHashCode7), InterfaceC5563g.a.f66772g);
                        c6994qI.Y(true);
                        f12 = f13;
                        rVar3 = rVar4;
                        cVar3 = cVar11;
                        interfaceC5453k3 = interfaceC5453k4;
                        iVar3 = iVar11;
                    } else {
                        c6994qI.I();
                        iVar3 = iVar2;
                        interfaceC5453k3 = interfaceC5453k2;
                        f12 = f11;
                        rVar3 = rVar2;
                        cVar3 = cVar2;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: K.x0
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                V0.r rVar5 = rVar3;
                                A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i12 |= 1572864;
                rVar2 = rVar;
                i21 = i12;
                if ((i12 & 599187) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i21 & 1, z10)) {
                    iVarB = O0.i.a.f14365a;
                    if (i22 != 0) {
                        iVar4 = iVarB;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i13 != 0) {
                        cVar4 = O0.c.a.f14343e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i15 != 0) {
                        interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                    } else {
                        interfaceC5453k4 = interfaceC5453k2;
                    }
                    if (i17 != 0) {
                        f13 = 1.0f;
                    } else {
                        f13 = f11;
                    }
                    if (i19 != 0) {
                        rVar4 = null;
                    } else {
                        rVar4 = rVar2;
                    }
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (str != null) {
                        c6994qI.P(1899222916);
                        if ((i21 & 112) == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objA2 = c6994qI.A();
                        if (z11) {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        }
                        iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(1899381698);
                        c6994qI.Y(false);
                    }
                    O0.i iVarG8 = Kf.f.g(iVar4.d1(iVarB));
                    O0.i iVar12 = iVar4;
                    O0.c cVar12 = cVar4;
                    O0.i iVarA8 = S0.r.a(iVarG8, cVar, cVar12, interfaceC5453k4, f13, rVar4, 2);
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = C1572z0.f9855a;
                        c6994qI.t(objA);
                    }
                    InterfaceC5434a0 interfaceC5434a7 = (InterfaceC5434a0) objA;
                    int iHashCode8 = Long.hashCode(c6994qI.f86140T);
                    O0.i iVarC8 = O0.h.c(iVarA8, c6994qI);
                    p506z0.J0 j0T8 = c6994qI.T();
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a7, InterfaceC5563g.a.f66771f, c6994qI);
                    H1.c(j0T8, InterfaceC5563g.a.f66770e, c6994qI);
                    H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC8, InterfaceC5563g.a.f66769d, c6994qI);
                    H1.a(c6994qI, Integer.valueOf(iHashCode8), InterfaceC5563g.a.f66772g);
                    c6994qI.Y(true);
                    f12 = f13;
                    rVar3 = rVar4;
                    cVar3 = cVar12;
                    interfaceC5453k3 = interfaceC5453k4;
                    iVar3 = iVar12;
                } else {
                    c6994qI.I();
                    iVar3 = iVar2;
                    interfaceC5453k3 = interfaceC5453k2;
                    f12 = f11;
                    rVar3 = rVar2;
                    cVar3 = cVar2;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: K.x0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            V0.r rVar5 = rVar3;
                            A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 3072;
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 24576) == 0) {
                    interfaceC5453k2 = interfaceC5453k;
                    if (c6994qI.O(interfaceC5453k2)) {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 32;
                if (i17 != 0) {
                    if ((196608 & i10) == 0) {
                        f11 = f10;
                        if (c6994qI.d(f11)) {
                            i18 = 131072;
                        } else {
                            i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i18;
                    }
                    i19 = i11 & 64;
                    if (i19 != 0) {
                        if ((1572864 & i10) == 0) {
                            rVar2 = rVar;
                            if (c6994qI.O(rVar2)) {
                                i20 = 1048576;
                            } else {
                                i20 = 524288;
                            }
                            i12 |= i20;
                        }
                        i21 = i12;
                        if ((i12 & 599187) != 599186) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (c6994qI.s(i21 & 1, z10)) {
                            iVarB = O0.i.a.f14365a;
                            if (i22 != 0) {
                                iVar4 = iVarB;
                            } else {
                                iVar4 = iVar2;
                            }
                            if (i13 != 0) {
                                cVar4 = O0.c.a.f14343e;
                            } else {
                                cVar4 = cVar2;
                            }
                            if (i15 != 0) {
                                interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                            } else {
                                interfaceC5453k4 = interfaceC5453k2;
                            }
                            if (i17 != 0) {
                                f13 = 1.0f;
                            } else {
                                f13 = f11;
                            }
                            if (i19 != 0) {
                                rVar4 = null;
                            } else {
                                rVar4 = rVar2;
                            }
                            c0912a = InterfaceC6988n.a.f86081a;
                            if (str != null) {
                                c6994qI.P(1899222916);
                                if ((i21 & 112) == 32) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                objA2 = c6994qI.A();
                                if (z11) {
                                    objA2 = new C1566w0(str, 0);
                                    c6994qI.t(objA2);
                                } else {
                                    objA2 = new C1566w0(str, 0);
                                    c6994qI.t(objA2);
                                }
                                iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                                c6994qI.Y(false);
                            } else {
                                c6994qI.P(1899381698);
                                c6994qI.Y(false);
                            }
                            O0.i iVarG9 = Kf.f.g(iVar4.d1(iVarB));
                            O0.i iVar13 = iVar4;
                            O0.c cVar13 = cVar4;
                            O0.i iVarA9 = S0.r.a(iVarG9, cVar, cVar13, interfaceC5453k4, f13, rVar4, 2);
                            objA = c6994qI.A();
                            if (objA == c0912a) {
                                objA = C1572z0.f9855a;
                                c6994qI.t(objA);
                            }
                            InterfaceC5434a0 interfaceC5434a8 = (InterfaceC5434a0) objA;
                            int iHashCode9 = Long.hashCode(c6994qI.f86140T);
                            O0.i iVarC9 = O0.h.c(iVarA9, c6994qI);
                            p506z0.J0 j0T9 = c6994qI.T();
                            InterfaceC5563g.f66765I.getClass();
                            aVar = InterfaceC5563g.a.f66767b;
                            c6994qI.G();
                            if (c6994qI.f86139S) {
                                c6994qI.H(aVar);
                            } else {
                                c6994qI.r();
                            }
                            H1.c(interfaceC5434a8, InterfaceC5563g.a.f66771f, c6994qI);
                            H1.c(j0T9, InterfaceC5563g.a.f66770e, c6994qI);
                            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                            H1.c(iVarC9, InterfaceC5563g.a.f66769d, c6994qI);
                            H1.a(c6994qI, Integer.valueOf(iHashCode9), InterfaceC5563g.a.f66772g);
                            c6994qI.Y(true);
                            f12 = f13;
                            rVar3 = rVar4;
                            cVar3 = cVar13;
                            interfaceC5453k3 = interfaceC5453k4;
                            iVar3 = iVar13;
                        } else {
                            c6994qI.I();
                            iVar3 = iVar2;
                            interfaceC5453k3 = interfaceC5453k2;
                            f12 = f11;
                            rVar3 = rVar2;
                            cVar3 = cVar2;
                        }
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p308oi.p() { // from class: K.x0
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                    V0.r rVar5 = rVar3;
                                    A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                                    return Unit.f62964a;
                                }
                            };
                        }
                    }
                    i12 |= 1572864;
                    rVar2 = rVar;
                    i21 = i12;
                    if ((i12 & 599187) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i21 & 1, z10)) {
                        iVarB = O0.i.a.f14365a;
                        if (i22 != 0) {
                            iVar4 = iVarB;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i13 != 0) {
                            cVar4 = O0.c.a.f14343e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i15 != 0) {
                            interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                        } else {
                            interfaceC5453k4 = interfaceC5453k2;
                        }
                        if (i17 != 0) {
                            f13 = 1.0f;
                        } else {
                            f13 = f11;
                        }
                        if (i19 != 0) {
                            rVar4 = null;
                        } else {
                            rVar4 = rVar2;
                        }
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (str != null) {
                            c6994qI.P(1899222916);
                            if ((i21 & 112) == 32) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            objA2 = c6994qI.A();
                            if (z11) {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            } else {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            }
                            iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                            c6994qI.Y(false);
                        } else {
                            c6994qI.P(1899381698);
                            c6994qI.Y(false);
                        }
                        O0.i iVarG10 = Kf.f.g(iVar4.d1(iVarB));
                        O0.i iVar14 = iVar4;
                        O0.c cVar14 = cVar4;
                        O0.i iVarA10 = S0.r.a(iVarG10, cVar, cVar14, interfaceC5453k4, f13, rVar4, 2);
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = C1572z0.f9855a;
                            c6994qI.t(objA);
                        }
                        InterfaceC5434a0 interfaceC5434a9 = (InterfaceC5434a0) objA;
                        int iHashCode10 = Long.hashCode(c6994qI.f86140T);
                        O0.i iVarC10 = O0.h.c(iVarA10, c6994qI);
                        p506z0.J0 j0T10 = c6994qI.T();
                        InterfaceC5563g.f66765I.getClass();
                        aVar = InterfaceC5563g.a.f66767b;
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a9, InterfaceC5563g.a.f66771f, c6994qI);
                        H1.c(j0T10, InterfaceC5563g.a.f66770e, c6994qI);
                        H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC10, InterfaceC5563g.a.f66769d, c6994qI);
                        H1.a(c6994qI, Integer.valueOf(iHashCode10), InterfaceC5563g.a.f66772g);
                        c6994qI.Y(true);
                        f12 = f13;
                        rVar3 = rVar4;
                        cVar3 = cVar14;
                        interfaceC5453k3 = interfaceC5453k4;
                        iVar3 = iVar14;
                    } else {
                        c6994qI.I();
                        iVar3 = iVar2;
                        interfaceC5453k3 = interfaceC5453k2;
                        f12 = f11;
                        rVar3 = rVar2;
                        cVar3 = cVar2;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: K.x0
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                V0.r rVar5 = rVar3;
                                A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i12 |= 196608;
                f11 = f10;
                i19 = i11 & 64;
                if (i19 != 0) {
                    if ((1572864 & i10) == 0) {
                        rVar2 = rVar;
                        if (c6994qI.O(rVar2)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i12 |= i20;
                    }
                    i21 = i12;
                    if ((i12 & 599187) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i21 & 1, z10)) {
                        iVarB = O0.i.a.f14365a;
                        if (i22 != 0) {
                            iVar4 = iVarB;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i13 != 0) {
                            cVar4 = O0.c.a.f14343e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i15 != 0) {
                            interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                        } else {
                            interfaceC5453k4 = interfaceC5453k2;
                        }
                        if (i17 != 0) {
                            f13 = 1.0f;
                        } else {
                            f13 = f11;
                        }
                        if (i19 != 0) {
                            rVar4 = null;
                        } else {
                            rVar4 = rVar2;
                        }
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (str != null) {
                            c6994qI.P(1899222916);
                            if ((i21 & 112) == 32) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            objA2 = c6994qI.A();
                            if (z11) {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            } else {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            }
                            iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                            c6994qI.Y(false);
                        } else {
                            c6994qI.P(1899381698);
                            c6994qI.Y(false);
                        }
                        O0.i iVarG11 = Kf.f.g(iVar4.d1(iVarB));
                        O0.i iVar15 = iVar4;
                        O0.c cVar15 = cVar4;
                        O0.i iVarA11 = S0.r.a(iVarG11, cVar, cVar15, interfaceC5453k4, f13, rVar4, 2);
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = C1572z0.f9855a;
                            c6994qI.t(objA);
                        }
                        InterfaceC5434a0 interfaceC5434a10 = (InterfaceC5434a0) objA;
                        int iHashCode11 = Long.hashCode(c6994qI.f86140T);
                        O0.i iVarC11 = O0.h.c(iVarA11, c6994qI);
                        p506z0.J0 j0T11 = c6994qI.T();
                        InterfaceC5563g.f66765I.getClass();
                        aVar = InterfaceC5563g.a.f66767b;
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a10, InterfaceC5563g.a.f66771f, c6994qI);
                        H1.c(j0T11, InterfaceC5563g.a.f66770e, c6994qI);
                        H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC11, InterfaceC5563g.a.f66769d, c6994qI);
                        H1.a(c6994qI, Integer.valueOf(iHashCode11), InterfaceC5563g.a.f66772g);
                        c6994qI.Y(true);
                        f12 = f13;
                        rVar3 = rVar4;
                        cVar3 = cVar15;
                        interfaceC5453k3 = interfaceC5453k4;
                        iVar3 = iVar15;
                    } else {
                        c6994qI.I();
                        iVar3 = iVar2;
                        interfaceC5453k3 = interfaceC5453k2;
                        f12 = f11;
                        rVar3 = rVar2;
                        cVar3 = cVar2;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: K.x0
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                V0.r rVar5 = rVar3;
                                A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i12 |= 1572864;
                rVar2 = rVar;
                i21 = i12;
                if ((i12 & 599187) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i21 & 1, z10)) {
                    iVarB = O0.i.a.f14365a;
                    if (i22 != 0) {
                        iVar4 = iVarB;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i13 != 0) {
                        cVar4 = O0.c.a.f14343e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i15 != 0) {
                        interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                    } else {
                        interfaceC5453k4 = interfaceC5453k2;
                    }
                    if (i17 != 0) {
                        f13 = 1.0f;
                    } else {
                        f13 = f11;
                    }
                    if (i19 != 0) {
                        rVar4 = null;
                    } else {
                        rVar4 = rVar2;
                    }
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (str != null) {
                        c6994qI.P(1899222916);
                        if ((i21 & 112) == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objA2 = c6994qI.A();
                        if (z11) {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        }
                        iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(1899381698);
                        c6994qI.Y(false);
                    }
                    O0.i iVarG12 = Kf.f.g(iVar4.d1(iVarB));
                    O0.i iVar16 = iVar4;
                    O0.c cVar16 = cVar4;
                    O0.i iVarA12 = S0.r.a(iVarG12, cVar, cVar16, interfaceC5453k4, f13, rVar4, 2);
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = C1572z0.f9855a;
                        c6994qI.t(objA);
                    }
                    InterfaceC5434a0 interfaceC5434a11 = (InterfaceC5434a0) objA;
                    int iHashCode12 = Long.hashCode(c6994qI.f86140T);
                    O0.i iVarC12 = O0.h.c(iVarA12, c6994qI);
                    p506z0.J0 j0T12 = c6994qI.T();
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a11, InterfaceC5563g.a.f66771f, c6994qI);
                    H1.c(j0T12, InterfaceC5563g.a.f66770e, c6994qI);
                    H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC12, InterfaceC5563g.a.f66769d, c6994qI);
                    H1.a(c6994qI, Integer.valueOf(iHashCode12), InterfaceC5563g.a.f66772g);
                    c6994qI.Y(true);
                    f12 = f13;
                    rVar3 = rVar4;
                    cVar3 = cVar16;
                    interfaceC5453k3 = interfaceC5453k4;
                    iVar3 = iVar16;
                } else {
                    c6994qI.I();
                    iVar3 = iVar2;
                    interfaceC5453k3 = interfaceC5453k2;
                    f12 = f11;
                    rVar3 = rVar2;
                    cVar3 = cVar2;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: K.x0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            V0.r rVar5 = rVar3;
                            A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 24576;
            interfaceC5453k2 = interfaceC5453k;
            i17 = i11 & 32;
            if (i17 != 0) {
                if ((196608 & i10) == 0) {
                    f11 = f10;
                    if (c6994qI.d(f11)) {
                        i18 = 131072;
                    } else {
                        i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i18;
                }
                i19 = i11 & 64;
                if (i19 != 0) {
                    if ((1572864 & i10) == 0) {
                        rVar2 = rVar;
                        if (c6994qI.O(rVar2)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i12 |= i20;
                    }
                    i21 = i12;
                    if ((i12 & 599187) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i21 & 1, z10)) {
                        iVarB = O0.i.a.f14365a;
                        if (i22 != 0) {
                            iVar4 = iVarB;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i13 != 0) {
                            cVar4 = O0.c.a.f14343e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i15 != 0) {
                            interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                        } else {
                            interfaceC5453k4 = interfaceC5453k2;
                        }
                        if (i17 != 0) {
                            f13 = 1.0f;
                        } else {
                            f13 = f11;
                        }
                        if (i19 != 0) {
                            rVar4 = null;
                        } else {
                            rVar4 = rVar2;
                        }
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (str != null) {
                            c6994qI.P(1899222916);
                            if ((i21 & 112) == 32) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            objA2 = c6994qI.A();
                            if (z11) {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            } else {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            }
                            iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                            c6994qI.Y(false);
                        } else {
                            c6994qI.P(1899381698);
                            c6994qI.Y(false);
                        }
                        O0.i iVarG13 = Kf.f.g(iVar4.d1(iVarB));
                        O0.i iVar17 = iVar4;
                        O0.c cVar17 = cVar4;
                        O0.i iVarA13 = S0.r.a(iVarG13, cVar, cVar17, interfaceC5453k4, f13, rVar4, 2);
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = C1572z0.f9855a;
                            c6994qI.t(objA);
                        }
                        InterfaceC5434a0 interfaceC5434a12 = (InterfaceC5434a0) objA;
                        int iHashCode13 = Long.hashCode(c6994qI.f86140T);
                        O0.i iVarC13 = O0.h.c(iVarA13, c6994qI);
                        p506z0.J0 j0T13 = c6994qI.T();
                        InterfaceC5563g.f66765I.getClass();
                        aVar = InterfaceC5563g.a.f66767b;
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a12, InterfaceC5563g.a.f66771f, c6994qI);
                        H1.c(j0T13, InterfaceC5563g.a.f66770e, c6994qI);
                        H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC13, InterfaceC5563g.a.f66769d, c6994qI);
                        H1.a(c6994qI, Integer.valueOf(iHashCode13), InterfaceC5563g.a.f66772g);
                        c6994qI.Y(true);
                        f12 = f13;
                        rVar3 = rVar4;
                        cVar3 = cVar17;
                        interfaceC5453k3 = interfaceC5453k4;
                        iVar3 = iVar17;
                    } else {
                        c6994qI.I();
                        iVar3 = iVar2;
                        interfaceC5453k3 = interfaceC5453k2;
                        f12 = f11;
                        rVar3 = rVar2;
                        cVar3 = cVar2;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: K.x0
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                V0.r rVar5 = rVar3;
                                A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i12 |= 1572864;
                rVar2 = rVar;
                i21 = i12;
                if ((i12 & 599187) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i21 & 1, z10)) {
                    iVarB = O0.i.a.f14365a;
                    if (i22 != 0) {
                        iVar4 = iVarB;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i13 != 0) {
                        cVar4 = O0.c.a.f14343e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i15 != 0) {
                        interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                    } else {
                        interfaceC5453k4 = interfaceC5453k2;
                    }
                    if (i17 != 0) {
                        f13 = 1.0f;
                    } else {
                        f13 = f11;
                    }
                    if (i19 != 0) {
                        rVar4 = null;
                    } else {
                        rVar4 = rVar2;
                    }
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (str != null) {
                        c6994qI.P(1899222916);
                        if ((i21 & 112) == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objA2 = c6994qI.A();
                        if (z11) {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        }
                        iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(1899381698);
                        c6994qI.Y(false);
                    }
                    O0.i iVarG14 = Kf.f.g(iVar4.d1(iVarB));
                    O0.i iVar18 = iVar4;
                    O0.c cVar18 = cVar4;
                    O0.i iVarA14 = S0.r.a(iVarG14, cVar, cVar18, interfaceC5453k4, f13, rVar4, 2);
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = C1572z0.f9855a;
                        c6994qI.t(objA);
                    }
                    InterfaceC5434a0 interfaceC5434a13 = (InterfaceC5434a0) objA;
                    int iHashCode14 = Long.hashCode(c6994qI.f86140T);
                    O0.i iVarC14 = O0.h.c(iVarA14, c6994qI);
                    p506z0.J0 j0T14 = c6994qI.T();
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a13, InterfaceC5563g.a.f66771f, c6994qI);
                    H1.c(j0T14, InterfaceC5563g.a.f66770e, c6994qI);
                    H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC14, InterfaceC5563g.a.f66769d, c6994qI);
                    H1.a(c6994qI, Integer.valueOf(iHashCode14), InterfaceC5563g.a.f66772g);
                    c6994qI.Y(true);
                    f12 = f13;
                    rVar3 = rVar4;
                    cVar3 = cVar18;
                    interfaceC5453k3 = interfaceC5453k4;
                    iVar3 = iVar18;
                } else {
                    c6994qI.I();
                    iVar3 = iVar2;
                    interfaceC5453k3 = interfaceC5453k2;
                    f12 = f11;
                    rVar3 = rVar2;
                    cVar3 = cVar2;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: K.x0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            V0.r rVar5 = rVar3;
                            A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 196608;
            f11 = f10;
            i19 = i11 & 64;
            if (i19 != 0) {
                if ((1572864 & i10) == 0) {
                    rVar2 = rVar;
                    if (c6994qI.O(rVar2)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i12 |= i20;
                }
                i21 = i12;
                if ((i12 & 599187) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i21 & 1, z10)) {
                    iVarB = O0.i.a.f14365a;
                    if (i22 != 0) {
                        iVar4 = iVarB;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i13 != 0) {
                        cVar4 = O0.c.a.f14343e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i15 != 0) {
                        interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                    } else {
                        interfaceC5453k4 = interfaceC5453k2;
                    }
                    if (i17 != 0) {
                        f13 = 1.0f;
                    } else {
                        f13 = f11;
                    }
                    if (i19 != 0) {
                        rVar4 = null;
                    } else {
                        rVar4 = rVar2;
                    }
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (str != null) {
                        c6994qI.P(1899222916);
                        if ((i21 & 112) == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objA2 = c6994qI.A();
                        if (z11) {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        }
                        iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(1899381698);
                        c6994qI.Y(false);
                    }
                    O0.i iVarG15 = Kf.f.g(iVar4.d1(iVarB));
                    O0.i iVar19 = iVar4;
                    O0.c cVar19 = cVar4;
                    O0.i iVarA15 = S0.r.a(iVarG15, cVar, cVar19, interfaceC5453k4, f13, rVar4, 2);
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = C1572z0.f9855a;
                        c6994qI.t(objA);
                    }
                    InterfaceC5434a0 interfaceC5434a14 = (InterfaceC5434a0) objA;
                    int iHashCode15 = Long.hashCode(c6994qI.f86140T);
                    O0.i iVarC15 = O0.h.c(iVarA15, c6994qI);
                    p506z0.J0 j0T15 = c6994qI.T();
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a14, InterfaceC5563g.a.f66771f, c6994qI);
                    H1.c(j0T15, InterfaceC5563g.a.f66770e, c6994qI);
                    H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC15, InterfaceC5563g.a.f66769d, c6994qI);
                    H1.a(c6994qI, Integer.valueOf(iHashCode15), InterfaceC5563g.a.f66772g);
                    c6994qI.Y(true);
                    f12 = f13;
                    rVar3 = rVar4;
                    cVar3 = cVar19;
                    interfaceC5453k3 = interfaceC5453k4;
                    iVar3 = iVar19;
                } else {
                    c6994qI.I();
                    iVar3 = iVar2;
                    interfaceC5453k3 = interfaceC5453k2;
                    f12 = f11;
                    rVar3 = rVar2;
                    cVar3 = cVar2;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: K.x0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            V0.r rVar5 = rVar3;
                            A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 1572864;
            rVar2 = rVar;
            i21 = i12;
            if ((i12 & 599187) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i21 & 1, z10)) {
                iVarB = O0.i.a.f14365a;
                if (i22 != 0) {
                    iVar4 = iVarB;
                } else {
                    iVar4 = iVar2;
                }
                if (i13 != 0) {
                    cVar4 = O0.c.a.f14343e;
                } else {
                    cVar4 = cVar2;
                }
                if (i15 != 0) {
                    interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                } else {
                    interfaceC5453k4 = interfaceC5453k2;
                }
                if (i17 != 0) {
                    f13 = 1.0f;
                } else {
                    f13 = f11;
                }
                if (i19 != 0) {
                    rVar4 = null;
                } else {
                    rVar4 = rVar2;
                }
                c0912a = InterfaceC6988n.a.f86081a;
                if (str != null) {
                    c6994qI.P(1899222916);
                    if ((i21 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objA2 = c6994qI.A();
                    if (z11) {
                        objA2 = new C1566w0(str, 0);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new C1566w0(str, 0);
                        c6994qI.t(objA2);
                    }
                    iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(1899381698);
                    c6994qI.Y(false);
                }
                O0.i iVarG16 = Kf.f.g(iVar4.d1(iVarB));
                O0.i iVar110 = iVar4;
                O0.c cVar110 = cVar4;
                O0.i iVarA16 = S0.r.a(iVarG16, cVar, cVar110, interfaceC5453k4, f13, rVar4, 2);
                objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = C1572z0.f9855a;
                    c6994qI.t(objA);
                }
                InterfaceC5434a0 interfaceC5434a15 = (InterfaceC5434a0) objA;
                int iHashCode16 = Long.hashCode(c6994qI.f86140T);
                O0.i iVarC16 = O0.h.c(iVarA16, c6994qI);
                p506z0.J0 j0T16 = c6994qI.T();
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a15, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T16, InterfaceC5563g.a.f66770e, c6994qI);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC16, InterfaceC5563g.a.f66769d, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode16), InterfaceC5563g.a.f66772g);
                c6994qI.Y(true);
                f12 = f13;
                rVar3 = rVar4;
                cVar3 = cVar110;
                interfaceC5453k3 = interfaceC5453k4;
                iVar3 = iVar110;
            } else {
                c6994qI.I();
                iVar3 = iVar2;
                interfaceC5453k3 = interfaceC5453k2;
                f12 = f11;
                rVar3 = rVar2;
                cVar3 = cVar2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: K.x0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        V0.r rVar5 = rVar3;
                        A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        iVar2 = iVar;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                if (c6994qI.O(cVar2)) {
                    i14 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 24576) == 0) {
                    interfaceC5453k2 = interfaceC5453k;
                    if (c6994qI.O(interfaceC5453k2)) {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 32;
                if (i17 != 0) {
                    if ((196608 & i10) == 0) {
                        f11 = f10;
                        if (c6994qI.d(f11)) {
                            i18 = 131072;
                        } else {
                            i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i18;
                    }
                    i19 = i11 & 64;
                    if (i19 != 0) {
                        if ((1572864 & i10) == 0) {
                            rVar2 = rVar;
                            if (c6994qI.O(rVar2)) {
                                i20 = 1048576;
                            } else {
                                i20 = 524288;
                            }
                            i12 |= i20;
                        }
                        i21 = i12;
                        if ((i12 & 599187) != 599186) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (c6994qI.s(i21 & 1, z10)) {
                            iVarB = O0.i.a.f14365a;
                            if (i22 != 0) {
                                iVar4 = iVarB;
                            } else {
                                iVar4 = iVar2;
                            }
                            if (i13 != 0) {
                                cVar4 = O0.c.a.f14343e;
                            } else {
                                cVar4 = cVar2;
                            }
                            if (i15 != 0) {
                                interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                            } else {
                                interfaceC5453k4 = interfaceC5453k2;
                            }
                            if (i17 != 0) {
                                f13 = 1.0f;
                            } else {
                                f13 = f11;
                            }
                            if (i19 != 0) {
                                rVar4 = null;
                            } else {
                                rVar4 = rVar2;
                            }
                            c0912a = InterfaceC6988n.a.f86081a;
                            if (str != null) {
                                c6994qI.P(1899222916);
                                if ((i21 & 112) == 32) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                objA2 = c6994qI.A();
                                if (z11) {
                                    objA2 = new C1566w0(str, 0);
                                    c6994qI.t(objA2);
                                } else {
                                    objA2 = new C1566w0(str, 0);
                                    c6994qI.t(objA2);
                                }
                                iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                                c6994qI.Y(false);
                            } else {
                                c6994qI.P(1899381698);
                                c6994qI.Y(false);
                            }
                            O0.i iVarG17 = Kf.f.g(iVar4.d1(iVarB));
                            O0.i iVar111 = iVar4;
                            O0.c cVar111 = cVar4;
                            O0.i iVarA17 = S0.r.a(iVarG17, cVar, cVar111, interfaceC5453k4, f13, rVar4, 2);
                            objA = c6994qI.A();
                            if (objA == c0912a) {
                                objA = C1572z0.f9855a;
                                c6994qI.t(objA);
                            }
                            InterfaceC5434a0 interfaceC5434a16 = (InterfaceC5434a0) objA;
                            int iHashCode17 = Long.hashCode(c6994qI.f86140T);
                            O0.i iVarC17 = O0.h.c(iVarA17, c6994qI);
                            p506z0.J0 j0T17 = c6994qI.T();
                            InterfaceC5563g.f66765I.getClass();
                            aVar = InterfaceC5563g.a.f66767b;
                            c6994qI.G();
                            if (c6994qI.f86139S) {
                                c6994qI.H(aVar);
                            } else {
                                c6994qI.r();
                            }
                            H1.c(interfaceC5434a16, InterfaceC5563g.a.f66771f, c6994qI);
                            H1.c(j0T17, InterfaceC5563g.a.f66770e, c6994qI);
                            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                            H1.c(iVarC17, InterfaceC5563g.a.f66769d, c6994qI);
                            H1.a(c6994qI, Integer.valueOf(iHashCode17), InterfaceC5563g.a.f66772g);
                            c6994qI.Y(true);
                            f12 = f13;
                            rVar3 = rVar4;
                            cVar3 = cVar111;
                            interfaceC5453k3 = interfaceC5453k4;
                            iVar3 = iVar111;
                        } else {
                            c6994qI.I();
                            iVar3 = iVar2;
                            interfaceC5453k3 = interfaceC5453k2;
                            f12 = f11;
                            rVar3 = rVar2;
                            cVar3 = cVar2;
                        }
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p308oi.p() { // from class: K.x0
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                    V0.r rVar5 = rVar3;
                                    A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                                    return Unit.f62964a;
                                }
                            };
                        }
                    }
                    i12 |= 1572864;
                    rVar2 = rVar;
                    i21 = i12;
                    if ((i12 & 599187) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i21 & 1, z10)) {
                        iVarB = O0.i.a.f14365a;
                        if (i22 != 0) {
                            iVar4 = iVarB;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i13 != 0) {
                            cVar4 = O0.c.a.f14343e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i15 != 0) {
                            interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                        } else {
                            interfaceC5453k4 = interfaceC5453k2;
                        }
                        if (i17 != 0) {
                            f13 = 1.0f;
                        } else {
                            f13 = f11;
                        }
                        if (i19 != 0) {
                            rVar4 = null;
                        } else {
                            rVar4 = rVar2;
                        }
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (str != null) {
                            c6994qI.P(1899222916);
                            if ((i21 & 112) == 32) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            objA2 = c6994qI.A();
                            if (z11) {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            } else {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            }
                            iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                            c6994qI.Y(false);
                        } else {
                            c6994qI.P(1899381698);
                            c6994qI.Y(false);
                        }
                        O0.i iVarG18 = Kf.f.g(iVar4.d1(iVarB));
                        O0.i iVar112 = iVar4;
                        O0.c cVar112 = cVar4;
                        O0.i iVarA18 = S0.r.a(iVarG18, cVar, cVar112, interfaceC5453k4, f13, rVar4, 2);
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = C1572z0.f9855a;
                            c6994qI.t(objA);
                        }
                        InterfaceC5434a0 interfaceC5434a17 = (InterfaceC5434a0) objA;
                        int iHashCode18 = Long.hashCode(c6994qI.f86140T);
                        O0.i iVarC18 = O0.h.c(iVarA18, c6994qI);
                        p506z0.J0 j0T18 = c6994qI.T();
                        InterfaceC5563g.f66765I.getClass();
                        aVar = InterfaceC5563g.a.f66767b;
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a17, InterfaceC5563g.a.f66771f, c6994qI);
                        H1.c(j0T18, InterfaceC5563g.a.f66770e, c6994qI);
                        H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC18, InterfaceC5563g.a.f66769d, c6994qI);
                        H1.a(c6994qI, Integer.valueOf(iHashCode18), InterfaceC5563g.a.f66772g);
                        c6994qI.Y(true);
                        f12 = f13;
                        rVar3 = rVar4;
                        cVar3 = cVar112;
                        interfaceC5453k3 = interfaceC5453k4;
                        iVar3 = iVar112;
                    } else {
                        c6994qI.I();
                        iVar3 = iVar2;
                        interfaceC5453k3 = interfaceC5453k2;
                        f12 = f11;
                        rVar3 = rVar2;
                        cVar3 = cVar2;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: K.x0
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                V0.r rVar5 = rVar3;
                                A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i12 |= 196608;
                f11 = f10;
                i19 = i11 & 64;
                if (i19 != 0) {
                    if ((1572864 & i10) == 0) {
                        rVar2 = rVar;
                        if (c6994qI.O(rVar2)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i12 |= i20;
                    }
                    i21 = i12;
                    if ((i12 & 599187) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i21 & 1, z10)) {
                        iVarB = O0.i.a.f14365a;
                        if (i22 != 0) {
                            iVar4 = iVarB;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i13 != 0) {
                            cVar4 = O0.c.a.f14343e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i15 != 0) {
                            interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                        } else {
                            interfaceC5453k4 = interfaceC5453k2;
                        }
                        if (i17 != 0) {
                            f13 = 1.0f;
                        } else {
                            f13 = f11;
                        }
                        if (i19 != 0) {
                            rVar4 = null;
                        } else {
                            rVar4 = rVar2;
                        }
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (str != null) {
                            c6994qI.P(1899222916);
                            if ((i21 & 112) == 32) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            objA2 = c6994qI.A();
                            if (z11) {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            } else {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            }
                            iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                            c6994qI.Y(false);
                        } else {
                            c6994qI.P(1899381698);
                            c6994qI.Y(false);
                        }
                        O0.i iVarG19 = Kf.f.g(iVar4.d1(iVarB));
                        O0.i iVar113 = iVar4;
                        O0.c cVar113 = cVar4;
                        O0.i iVarA19 = S0.r.a(iVarG19, cVar, cVar113, interfaceC5453k4, f13, rVar4, 2);
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = C1572z0.f9855a;
                            c6994qI.t(objA);
                        }
                        InterfaceC5434a0 interfaceC5434a18 = (InterfaceC5434a0) objA;
                        int iHashCode19 = Long.hashCode(c6994qI.f86140T);
                        O0.i iVarC19 = O0.h.c(iVarA19, c6994qI);
                        p506z0.J0 j0T19 = c6994qI.T();
                        InterfaceC5563g.f66765I.getClass();
                        aVar = InterfaceC5563g.a.f66767b;
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a18, InterfaceC5563g.a.f66771f, c6994qI);
                        H1.c(j0T19, InterfaceC5563g.a.f66770e, c6994qI);
                        H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC19, InterfaceC5563g.a.f66769d, c6994qI);
                        H1.a(c6994qI, Integer.valueOf(iHashCode19), InterfaceC5563g.a.f66772g);
                        c6994qI.Y(true);
                        f12 = f13;
                        rVar3 = rVar4;
                        cVar3 = cVar113;
                        interfaceC5453k3 = interfaceC5453k4;
                        iVar3 = iVar113;
                    } else {
                        c6994qI.I();
                        iVar3 = iVar2;
                        interfaceC5453k3 = interfaceC5453k2;
                        f12 = f11;
                        rVar3 = rVar2;
                        cVar3 = cVar2;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: K.x0
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                V0.r rVar5 = rVar3;
                                A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i12 |= 1572864;
                rVar2 = rVar;
                i21 = i12;
                if ((i12 & 599187) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i21 & 1, z10)) {
                    iVarB = O0.i.a.f14365a;
                    if (i22 != 0) {
                        iVar4 = iVarB;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i13 != 0) {
                        cVar4 = O0.c.a.f14343e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i15 != 0) {
                        interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                    } else {
                        interfaceC5453k4 = interfaceC5453k2;
                    }
                    if (i17 != 0) {
                        f13 = 1.0f;
                    } else {
                        f13 = f11;
                    }
                    if (i19 != 0) {
                        rVar4 = null;
                    } else {
                        rVar4 = rVar2;
                    }
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (str != null) {
                        c6994qI.P(1899222916);
                        if ((i21 & 112) == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objA2 = c6994qI.A();
                        if (z11) {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        }
                        iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(1899381698);
                        c6994qI.Y(false);
                    }
                    O0.i iVarG110 = Kf.f.g(iVar4.d1(iVarB));
                    O0.i iVar114 = iVar4;
                    O0.c cVar114 = cVar4;
                    O0.i iVarA110 = S0.r.a(iVarG110, cVar, cVar114, interfaceC5453k4, f13, rVar4, 2);
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = C1572z0.f9855a;
                        c6994qI.t(objA);
                    }
                    InterfaceC5434a0 interfaceC5434a19 = (InterfaceC5434a0) objA;
                    int iHashCode110 = Long.hashCode(c6994qI.f86140T);
                    O0.i iVarC110 = O0.h.c(iVarA110, c6994qI);
                    p506z0.J0 j0T110 = c6994qI.T();
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a19, InterfaceC5563g.a.f66771f, c6994qI);
                    H1.c(j0T110, InterfaceC5563g.a.f66770e, c6994qI);
                    H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC110, InterfaceC5563g.a.f66769d, c6994qI);
                    H1.a(c6994qI, Integer.valueOf(iHashCode110), InterfaceC5563g.a.f66772g);
                    c6994qI.Y(true);
                    f12 = f13;
                    rVar3 = rVar4;
                    cVar3 = cVar114;
                    interfaceC5453k3 = interfaceC5453k4;
                    iVar3 = iVar114;
                } else {
                    c6994qI.I();
                    iVar3 = iVar2;
                    interfaceC5453k3 = interfaceC5453k2;
                    f12 = f11;
                    rVar3 = rVar2;
                    cVar3 = cVar2;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: K.x0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            V0.r rVar5 = rVar3;
                            A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 24576;
            interfaceC5453k2 = interfaceC5453k;
            i17 = i11 & 32;
            if (i17 != 0) {
                if ((196608 & i10) == 0) {
                    f11 = f10;
                    if (c6994qI.d(f11)) {
                        i18 = 131072;
                    } else {
                        i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i18;
                }
                i19 = i11 & 64;
                if (i19 != 0) {
                    if ((1572864 & i10) == 0) {
                        rVar2 = rVar;
                        if (c6994qI.O(rVar2)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i12 |= i20;
                    }
                    i21 = i12;
                    if ((i12 & 599187) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i21 & 1, z10)) {
                        iVarB = O0.i.a.f14365a;
                        if (i22 != 0) {
                            iVar4 = iVarB;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i13 != 0) {
                            cVar4 = O0.c.a.f14343e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i15 != 0) {
                            interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                        } else {
                            interfaceC5453k4 = interfaceC5453k2;
                        }
                        if (i17 != 0) {
                            f13 = 1.0f;
                        } else {
                            f13 = f11;
                        }
                        if (i19 != 0) {
                            rVar4 = null;
                        } else {
                            rVar4 = rVar2;
                        }
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (str != null) {
                            c6994qI.P(1899222916);
                            if ((i21 & 112) == 32) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            objA2 = c6994qI.A();
                            if (z11) {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            } else {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            }
                            iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                            c6994qI.Y(false);
                        } else {
                            c6994qI.P(1899381698);
                            c6994qI.Y(false);
                        }
                        O0.i iVarG111 = Kf.f.g(iVar4.d1(iVarB));
                        O0.i iVar115 = iVar4;
                        O0.c cVar115 = cVar4;
                        O0.i iVarA111 = S0.r.a(iVarG111, cVar, cVar115, interfaceC5453k4, f13, rVar4, 2);
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = C1572z0.f9855a;
                            c6994qI.t(objA);
                        }
                        InterfaceC5434a0 interfaceC5434a110 = (InterfaceC5434a0) objA;
                        int iHashCode111 = Long.hashCode(c6994qI.f86140T);
                        O0.i iVarC111 = O0.h.c(iVarA111, c6994qI);
                        p506z0.J0 j0T111 = c6994qI.T();
                        InterfaceC5563g.f66765I.getClass();
                        aVar = InterfaceC5563g.a.f66767b;
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a110, InterfaceC5563g.a.f66771f, c6994qI);
                        H1.c(j0T111, InterfaceC5563g.a.f66770e, c6994qI);
                        H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC111, InterfaceC5563g.a.f66769d, c6994qI);
                        H1.a(c6994qI, Integer.valueOf(iHashCode111), InterfaceC5563g.a.f66772g);
                        c6994qI.Y(true);
                        f12 = f13;
                        rVar3 = rVar4;
                        cVar3 = cVar115;
                        interfaceC5453k3 = interfaceC5453k4;
                        iVar3 = iVar115;
                    } else {
                        c6994qI.I();
                        iVar3 = iVar2;
                        interfaceC5453k3 = interfaceC5453k2;
                        f12 = f11;
                        rVar3 = rVar2;
                        cVar3 = cVar2;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: K.x0
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                V0.r rVar5 = rVar3;
                                A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i12 |= 1572864;
                rVar2 = rVar;
                i21 = i12;
                if ((i12 & 599187) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i21 & 1, z10)) {
                    iVarB = O0.i.a.f14365a;
                    if (i22 != 0) {
                        iVar4 = iVarB;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i13 != 0) {
                        cVar4 = O0.c.a.f14343e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i15 != 0) {
                        interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                    } else {
                        interfaceC5453k4 = interfaceC5453k2;
                    }
                    if (i17 != 0) {
                        f13 = 1.0f;
                    } else {
                        f13 = f11;
                    }
                    if (i19 != 0) {
                        rVar4 = null;
                    } else {
                        rVar4 = rVar2;
                    }
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (str != null) {
                        c6994qI.P(1899222916);
                        if ((i21 & 112) == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objA2 = c6994qI.A();
                        if (z11) {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        }
                        iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(1899381698);
                        c6994qI.Y(false);
                    }
                    O0.i iVarG112 = Kf.f.g(iVar4.d1(iVarB));
                    O0.i iVar116 = iVar4;
                    O0.c cVar116 = cVar4;
                    O0.i iVarA112 = S0.r.a(iVarG112, cVar, cVar116, interfaceC5453k4, f13, rVar4, 2);
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = C1572z0.f9855a;
                        c6994qI.t(objA);
                    }
                    InterfaceC5434a0 interfaceC5434a111 = (InterfaceC5434a0) objA;
                    int iHashCode112 = Long.hashCode(c6994qI.f86140T);
                    O0.i iVarC112 = O0.h.c(iVarA112, c6994qI);
                    p506z0.J0 j0T112 = c6994qI.T();
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a111, InterfaceC5563g.a.f66771f, c6994qI);
                    H1.c(j0T112, InterfaceC5563g.a.f66770e, c6994qI);
                    H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC112, InterfaceC5563g.a.f66769d, c6994qI);
                    H1.a(c6994qI, Integer.valueOf(iHashCode112), InterfaceC5563g.a.f66772g);
                    c6994qI.Y(true);
                    f12 = f13;
                    rVar3 = rVar4;
                    cVar3 = cVar116;
                    interfaceC5453k3 = interfaceC5453k4;
                    iVar3 = iVar116;
                } else {
                    c6994qI.I();
                    iVar3 = iVar2;
                    interfaceC5453k3 = interfaceC5453k2;
                    f12 = f11;
                    rVar3 = rVar2;
                    cVar3 = cVar2;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: K.x0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            V0.r rVar5 = rVar3;
                            A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 196608;
            f11 = f10;
            i19 = i11 & 64;
            if (i19 != 0) {
                if ((1572864 & i10) == 0) {
                    rVar2 = rVar;
                    if (c6994qI.O(rVar2)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i12 |= i20;
                }
                i21 = i12;
                if ((i12 & 599187) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i21 & 1, z10)) {
                    iVarB = O0.i.a.f14365a;
                    if (i22 != 0) {
                        iVar4 = iVarB;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i13 != 0) {
                        cVar4 = O0.c.a.f14343e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i15 != 0) {
                        interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                    } else {
                        interfaceC5453k4 = interfaceC5453k2;
                    }
                    if (i17 != 0) {
                        f13 = 1.0f;
                    } else {
                        f13 = f11;
                    }
                    if (i19 != 0) {
                        rVar4 = null;
                    } else {
                        rVar4 = rVar2;
                    }
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (str != null) {
                        c6994qI.P(1899222916);
                        if ((i21 & 112) == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objA2 = c6994qI.A();
                        if (z11) {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        }
                        iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(1899381698);
                        c6994qI.Y(false);
                    }
                    O0.i iVarG113 = Kf.f.g(iVar4.d1(iVarB));
                    O0.i iVar117 = iVar4;
                    O0.c cVar117 = cVar4;
                    O0.i iVarA113 = S0.r.a(iVarG113, cVar, cVar117, interfaceC5453k4, f13, rVar4, 2);
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = C1572z0.f9855a;
                        c6994qI.t(objA);
                    }
                    InterfaceC5434a0 interfaceC5434a112 = (InterfaceC5434a0) objA;
                    int iHashCode113 = Long.hashCode(c6994qI.f86140T);
                    O0.i iVarC113 = O0.h.c(iVarA113, c6994qI);
                    p506z0.J0 j0T113 = c6994qI.T();
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a112, InterfaceC5563g.a.f66771f, c6994qI);
                    H1.c(j0T113, InterfaceC5563g.a.f66770e, c6994qI);
                    H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC113, InterfaceC5563g.a.f66769d, c6994qI);
                    H1.a(c6994qI, Integer.valueOf(iHashCode113), InterfaceC5563g.a.f66772g);
                    c6994qI.Y(true);
                    f12 = f13;
                    rVar3 = rVar4;
                    cVar3 = cVar117;
                    interfaceC5453k3 = interfaceC5453k4;
                    iVar3 = iVar117;
                } else {
                    c6994qI.I();
                    iVar3 = iVar2;
                    interfaceC5453k3 = interfaceC5453k2;
                    f12 = f11;
                    rVar3 = rVar2;
                    cVar3 = cVar2;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: K.x0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            V0.r rVar5 = rVar3;
                            A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 1572864;
            rVar2 = rVar;
            i21 = i12;
            if ((i12 & 599187) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i21 & 1, z10)) {
                iVarB = O0.i.a.f14365a;
                if (i22 != 0) {
                    iVar4 = iVarB;
                } else {
                    iVar4 = iVar2;
                }
                if (i13 != 0) {
                    cVar4 = O0.c.a.f14343e;
                } else {
                    cVar4 = cVar2;
                }
                if (i15 != 0) {
                    interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                } else {
                    interfaceC5453k4 = interfaceC5453k2;
                }
                if (i17 != 0) {
                    f13 = 1.0f;
                } else {
                    f13 = f11;
                }
                if (i19 != 0) {
                    rVar4 = null;
                } else {
                    rVar4 = rVar2;
                }
                c0912a = InterfaceC6988n.a.f86081a;
                if (str != null) {
                    c6994qI.P(1899222916);
                    if ((i21 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objA2 = c6994qI.A();
                    if (z11) {
                        objA2 = new C1566w0(str, 0);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new C1566w0(str, 0);
                        c6994qI.t(objA2);
                    }
                    iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(1899381698);
                    c6994qI.Y(false);
                }
                O0.i iVarG114 = Kf.f.g(iVar4.d1(iVarB));
                O0.i iVar118 = iVar4;
                O0.c cVar118 = cVar4;
                O0.i iVarA114 = S0.r.a(iVarG114, cVar, cVar118, interfaceC5453k4, f13, rVar4, 2);
                objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = C1572z0.f9855a;
                    c6994qI.t(objA);
                }
                InterfaceC5434a0 interfaceC5434a113 = (InterfaceC5434a0) objA;
                int iHashCode114 = Long.hashCode(c6994qI.f86140T);
                O0.i iVarC114 = O0.h.c(iVarA114, c6994qI);
                p506z0.J0 j0T114 = c6994qI.T();
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a113, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T114, InterfaceC5563g.a.f66770e, c6994qI);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC114, InterfaceC5563g.a.f66769d, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode114), InterfaceC5563g.a.f66772g);
                c6994qI.Y(true);
                f12 = f13;
                rVar3 = rVar4;
                cVar3 = cVar118;
                interfaceC5453k3 = interfaceC5453k4;
                iVar3 = iVar118;
            } else {
                c6994qI.I();
                iVar3 = iVar2;
                interfaceC5453k3 = interfaceC5453k2;
                f12 = f11;
                rVar3 = rVar2;
                cVar3 = cVar2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: K.x0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        V0.r rVar5 = rVar3;
                        A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 3072;
        i15 = i11 & 16;
        if (i15 != 0) {
            if ((i10 & 24576) == 0) {
                interfaceC5453k2 = interfaceC5453k;
                if (c6994qI.O(interfaceC5453k2)) {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i16;
            }
            i17 = i11 & 32;
            if (i17 != 0) {
                if ((196608 & i10) == 0) {
                    f11 = f10;
                    if (c6994qI.d(f11)) {
                        i18 = 131072;
                    } else {
                        i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i18;
                }
                i19 = i11 & 64;
                if (i19 != 0) {
                    if ((1572864 & i10) == 0) {
                        rVar2 = rVar;
                        if (c6994qI.O(rVar2)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i12 |= i20;
                    }
                    i21 = i12;
                    if ((i12 & 599187) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i21 & 1, z10)) {
                        iVarB = O0.i.a.f14365a;
                        if (i22 != 0) {
                            iVar4 = iVarB;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i13 != 0) {
                            cVar4 = O0.c.a.f14343e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i15 != 0) {
                            interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                        } else {
                            interfaceC5453k4 = interfaceC5453k2;
                        }
                        if (i17 != 0) {
                            f13 = 1.0f;
                        } else {
                            f13 = f11;
                        }
                        if (i19 != 0) {
                            rVar4 = null;
                        } else {
                            rVar4 = rVar2;
                        }
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (str != null) {
                            c6994qI.P(1899222916);
                            if ((i21 & 112) == 32) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            objA2 = c6994qI.A();
                            if (z11) {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            } else {
                                objA2 = new C1566w0(str, 0);
                                c6994qI.t(objA2);
                            }
                            iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                            c6994qI.Y(false);
                        } else {
                            c6994qI.P(1899381698);
                            c6994qI.Y(false);
                        }
                        O0.i iVarG115 = Kf.f.g(iVar4.d1(iVarB));
                        O0.i iVar119 = iVar4;
                        O0.c cVar119 = cVar4;
                        O0.i iVarA115 = S0.r.a(iVarG115, cVar, cVar119, interfaceC5453k4, f13, rVar4, 2);
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = C1572z0.f9855a;
                            c6994qI.t(objA);
                        }
                        InterfaceC5434a0 interfaceC5434a114 = (InterfaceC5434a0) objA;
                        int iHashCode115 = Long.hashCode(c6994qI.f86140T);
                        O0.i iVarC115 = O0.h.c(iVarA115, c6994qI);
                        p506z0.J0 j0T115 = c6994qI.T();
                        InterfaceC5563g.f66765I.getClass();
                        aVar = InterfaceC5563g.a.f66767b;
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a114, InterfaceC5563g.a.f66771f, c6994qI);
                        H1.c(j0T115, InterfaceC5563g.a.f66770e, c6994qI);
                        H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC115, InterfaceC5563g.a.f66769d, c6994qI);
                        H1.a(c6994qI, Integer.valueOf(iHashCode115), InterfaceC5563g.a.f66772g);
                        c6994qI.Y(true);
                        f12 = f13;
                        rVar3 = rVar4;
                        cVar3 = cVar119;
                        interfaceC5453k3 = interfaceC5453k4;
                        iVar3 = iVar119;
                    } else {
                        c6994qI.I();
                        iVar3 = iVar2;
                        interfaceC5453k3 = interfaceC5453k2;
                        f12 = f11;
                        rVar3 = rVar2;
                        cVar3 = cVar2;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: K.x0
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                                V0.r rVar5 = rVar3;
                                A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i12 |= 1572864;
                rVar2 = rVar;
                i21 = i12;
                if ((i12 & 599187) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i21 & 1, z10)) {
                    iVarB = O0.i.a.f14365a;
                    if (i22 != 0) {
                        iVar4 = iVarB;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i13 != 0) {
                        cVar4 = O0.c.a.f14343e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i15 != 0) {
                        interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                    } else {
                        interfaceC5453k4 = interfaceC5453k2;
                    }
                    if (i17 != 0) {
                        f13 = 1.0f;
                    } else {
                        f13 = f11;
                    }
                    if (i19 != 0) {
                        rVar4 = null;
                    } else {
                        rVar4 = rVar2;
                    }
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (str != null) {
                        c6994qI.P(1899222916);
                        if ((i21 & 112) == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objA2 = c6994qI.A();
                        if (z11) {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        }
                        iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(1899381698);
                        c6994qI.Y(false);
                    }
                    O0.i iVarG116 = Kf.f.g(iVar4.d1(iVarB));
                    O0.i iVar1110 = iVar4;
                    O0.c cVar1110 = cVar4;
                    O0.i iVarA116 = S0.r.a(iVarG116, cVar, cVar1110, interfaceC5453k4, f13, rVar4, 2);
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = C1572z0.f9855a;
                        c6994qI.t(objA);
                    }
                    InterfaceC5434a0 interfaceC5434a115 = (InterfaceC5434a0) objA;
                    int iHashCode116 = Long.hashCode(c6994qI.f86140T);
                    O0.i iVarC116 = O0.h.c(iVarA116, c6994qI);
                    p506z0.J0 j0T116 = c6994qI.T();
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a115, InterfaceC5563g.a.f66771f, c6994qI);
                    H1.c(j0T116, InterfaceC5563g.a.f66770e, c6994qI);
                    H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC116, InterfaceC5563g.a.f66769d, c6994qI);
                    H1.a(c6994qI, Integer.valueOf(iHashCode116), InterfaceC5563g.a.f66772g);
                    c6994qI.Y(true);
                    f12 = f13;
                    rVar3 = rVar4;
                    cVar3 = cVar1110;
                    interfaceC5453k3 = interfaceC5453k4;
                    iVar3 = iVar1110;
                } else {
                    c6994qI.I();
                    iVar3 = iVar2;
                    interfaceC5453k3 = interfaceC5453k2;
                    f12 = f11;
                    rVar3 = rVar2;
                    cVar3 = cVar2;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: K.x0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            V0.r rVar5 = rVar3;
                            A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 196608;
            f11 = f10;
            i19 = i11 & 64;
            if (i19 != 0) {
                if ((1572864 & i10) == 0) {
                    rVar2 = rVar;
                    if (c6994qI.O(rVar2)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i12 |= i20;
                }
                i21 = i12;
                if ((i12 & 599187) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i21 & 1, z10)) {
                    iVarB = O0.i.a.f14365a;
                    if (i22 != 0) {
                        iVar4 = iVarB;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i13 != 0) {
                        cVar4 = O0.c.a.f14343e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i15 != 0) {
                        interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                    } else {
                        interfaceC5453k4 = interfaceC5453k2;
                    }
                    if (i17 != 0) {
                        f13 = 1.0f;
                    } else {
                        f13 = f11;
                    }
                    if (i19 != 0) {
                        rVar4 = null;
                    } else {
                        rVar4 = rVar2;
                    }
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (str != null) {
                        c6994qI.P(1899222916);
                        if ((i21 & 112) == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objA2 = c6994qI.A();
                        if (z11) {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        }
                        iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(1899381698);
                        c6994qI.Y(false);
                    }
                    O0.i iVarG117 = Kf.f.g(iVar4.d1(iVarB));
                    O0.i iVar1111 = iVar4;
                    O0.c cVar1111 = cVar4;
                    O0.i iVarA117 = S0.r.a(iVarG117, cVar, cVar1111, interfaceC5453k4, f13, rVar4, 2);
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = C1572z0.f9855a;
                        c6994qI.t(objA);
                    }
                    InterfaceC5434a0 interfaceC5434a116 = (InterfaceC5434a0) objA;
                    int iHashCode117 = Long.hashCode(c6994qI.f86140T);
                    O0.i iVarC117 = O0.h.c(iVarA117, c6994qI);
                    p506z0.J0 j0T117 = c6994qI.T();
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a116, InterfaceC5563g.a.f66771f, c6994qI);
                    H1.c(j0T117, InterfaceC5563g.a.f66770e, c6994qI);
                    H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC117, InterfaceC5563g.a.f66769d, c6994qI);
                    H1.a(c6994qI, Integer.valueOf(iHashCode117), InterfaceC5563g.a.f66772g);
                    c6994qI.Y(true);
                    f12 = f13;
                    rVar3 = rVar4;
                    cVar3 = cVar1111;
                    interfaceC5453k3 = interfaceC5453k4;
                    iVar3 = iVar1111;
                } else {
                    c6994qI.I();
                    iVar3 = iVar2;
                    interfaceC5453k3 = interfaceC5453k2;
                    f12 = f11;
                    rVar3 = rVar2;
                    cVar3 = cVar2;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: K.x0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            V0.r rVar5 = rVar3;
                            A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 1572864;
            rVar2 = rVar;
            i21 = i12;
            if ((i12 & 599187) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i21 & 1, z10)) {
                iVarB = O0.i.a.f14365a;
                if (i22 != 0) {
                    iVar4 = iVarB;
                } else {
                    iVar4 = iVar2;
                }
                if (i13 != 0) {
                    cVar4 = O0.c.a.f14343e;
                } else {
                    cVar4 = cVar2;
                }
                if (i15 != 0) {
                    interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                } else {
                    interfaceC5453k4 = interfaceC5453k2;
                }
                if (i17 != 0) {
                    f13 = 1.0f;
                } else {
                    f13 = f11;
                }
                if (i19 != 0) {
                    rVar4 = null;
                } else {
                    rVar4 = rVar2;
                }
                c0912a = InterfaceC6988n.a.f86081a;
                if (str != null) {
                    c6994qI.P(1899222916);
                    if ((i21 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objA2 = c6994qI.A();
                    if (z11) {
                        objA2 = new C1566w0(str, 0);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new C1566w0(str, 0);
                        c6994qI.t(objA2);
                    }
                    iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(1899381698);
                    c6994qI.Y(false);
                }
                O0.i iVarG118 = Kf.f.g(iVar4.d1(iVarB));
                O0.i iVar1112 = iVar4;
                O0.c cVar1112 = cVar4;
                O0.i iVarA118 = S0.r.a(iVarG118, cVar, cVar1112, interfaceC5453k4, f13, rVar4, 2);
                objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = C1572z0.f9855a;
                    c6994qI.t(objA);
                }
                InterfaceC5434a0 interfaceC5434a117 = (InterfaceC5434a0) objA;
                int iHashCode118 = Long.hashCode(c6994qI.f86140T);
                O0.i iVarC118 = O0.h.c(iVarA118, c6994qI);
                p506z0.J0 j0T118 = c6994qI.T();
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a117, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T118, InterfaceC5563g.a.f66770e, c6994qI);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC118, InterfaceC5563g.a.f66769d, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode118), InterfaceC5563g.a.f66772g);
                c6994qI.Y(true);
                f12 = f13;
                rVar3 = rVar4;
                cVar3 = cVar1112;
                interfaceC5453k3 = interfaceC5453k4;
                iVar3 = iVar1112;
            } else {
                c6994qI.I();
                iVar3 = iVar2;
                interfaceC5453k3 = interfaceC5453k2;
                f12 = f11;
                rVar3 = rVar2;
                cVar3 = cVar2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: K.x0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        V0.r rVar5 = rVar3;
                        A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 24576;
        interfaceC5453k2 = interfaceC5453k;
        i17 = i11 & 32;
        if (i17 != 0) {
            if ((196608 & i10) == 0) {
                f11 = f10;
                if (c6994qI.d(f11)) {
                    i18 = 131072;
                } else {
                    i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i18;
            }
            i19 = i11 & 64;
            if (i19 != 0) {
                if ((1572864 & i10) == 0) {
                    rVar2 = rVar;
                    if (c6994qI.O(rVar2)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i12 |= i20;
                }
                i21 = i12;
                if ((i12 & 599187) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i21 & 1, z10)) {
                    iVarB = O0.i.a.f14365a;
                    if (i22 != 0) {
                        iVar4 = iVarB;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i13 != 0) {
                        cVar4 = O0.c.a.f14343e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i15 != 0) {
                        interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                    } else {
                        interfaceC5453k4 = interfaceC5453k2;
                    }
                    if (i17 != 0) {
                        f13 = 1.0f;
                    } else {
                        f13 = f11;
                    }
                    if (i19 != 0) {
                        rVar4 = null;
                    } else {
                        rVar4 = rVar2;
                    }
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (str != null) {
                        c6994qI.P(1899222916);
                        if ((i21 & 112) == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objA2 = c6994qI.A();
                        if (z11) {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new C1566w0(str, 0);
                            c6994qI.t(objA2);
                        }
                        iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(1899381698);
                        c6994qI.Y(false);
                    }
                    O0.i iVarG119 = Kf.f.g(iVar4.d1(iVarB));
                    O0.i iVar1113 = iVar4;
                    O0.c cVar1113 = cVar4;
                    O0.i iVarA119 = S0.r.a(iVarG119, cVar, cVar1113, interfaceC5453k4, f13, rVar4, 2);
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = C1572z0.f9855a;
                        c6994qI.t(objA);
                    }
                    InterfaceC5434a0 interfaceC5434a118 = (InterfaceC5434a0) objA;
                    int iHashCode119 = Long.hashCode(c6994qI.f86140T);
                    O0.i iVarC119 = O0.h.c(iVarA119, c6994qI);
                    p506z0.J0 j0T119 = c6994qI.T();
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a118, InterfaceC5563g.a.f66771f, c6994qI);
                    H1.c(j0T119, InterfaceC5563g.a.f66770e, c6994qI);
                    H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC119, InterfaceC5563g.a.f66769d, c6994qI);
                    H1.a(c6994qI, Integer.valueOf(iHashCode119), InterfaceC5563g.a.f66772g);
                    c6994qI.Y(true);
                    f12 = f13;
                    rVar3 = rVar4;
                    cVar3 = cVar1113;
                    interfaceC5453k3 = interfaceC5453k4;
                    iVar3 = iVar1113;
                } else {
                    c6994qI.I();
                    iVar3 = iVar2;
                    interfaceC5453k3 = interfaceC5453k2;
                    f12 = f11;
                    rVar3 = rVar2;
                    cVar3 = cVar2;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: K.x0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            V0.r rVar5 = rVar3;
                            A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 1572864;
            rVar2 = rVar;
            i21 = i12;
            if ((i12 & 599187) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i21 & 1, z10)) {
                iVarB = O0.i.a.f14365a;
                if (i22 != 0) {
                    iVar4 = iVarB;
                } else {
                    iVar4 = iVar2;
                }
                if (i13 != 0) {
                    cVar4 = O0.c.a.f14343e;
                } else {
                    cVar4 = cVar2;
                }
                if (i15 != 0) {
                    interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                } else {
                    interfaceC5453k4 = interfaceC5453k2;
                }
                if (i17 != 0) {
                    f13 = 1.0f;
                } else {
                    f13 = f11;
                }
                if (i19 != 0) {
                    rVar4 = null;
                } else {
                    rVar4 = rVar2;
                }
                c0912a = InterfaceC6988n.a.f86081a;
                if (str != null) {
                    c6994qI.P(1899222916);
                    if ((i21 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objA2 = c6994qI.A();
                    if (z11) {
                        objA2 = new C1566w0(str, 0);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new C1566w0(str, 0);
                        c6994qI.t(objA2);
                    }
                    iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(1899381698);
                    c6994qI.Y(false);
                }
                O0.i iVarG1110 = Kf.f.g(iVar4.d1(iVarB));
                O0.i iVar1114 = iVar4;
                O0.c cVar1114 = cVar4;
                O0.i iVarA1110 = S0.r.a(iVarG1110, cVar, cVar1114, interfaceC5453k4, f13, rVar4, 2);
                objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = C1572z0.f9855a;
                    c6994qI.t(objA);
                }
                InterfaceC5434a0 interfaceC5434a119 = (InterfaceC5434a0) objA;
                int iHashCode1110 = Long.hashCode(c6994qI.f86140T);
                O0.i iVarC1110 = O0.h.c(iVarA1110, c6994qI);
                p506z0.J0 j0T1110 = c6994qI.T();
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a119, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T1110, InterfaceC5563g.a.f66770e, c6994qI);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC1110, InterfaceC5563g.a.f66769d, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode1110), InterfaceC5563g.a.f66772g);
                c6994qI.Y(true);
                f12 = f13;
                rVar3 = rVar4;
                cVar3 = cVar1114;
                interfaceC5453k3 = interfaceC5453k4;
                iVar3 = iVar1114;
            } else {
                c6994qI.I();
                iVar3 = iVar2;
                interfaceC5453k3 = interfaceC5453k2;
                f12 = f11;
                rVar3 = rVar2;
                cVar3 = cVar2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: K.x0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        V0.r rVar5 = rVar3;
                        A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 196608;
        f11 = f10;
        i19 = i11 & 64;
        if (i19 != 0) {
            if ((1572864 & i10) == 0) {
                rVar2 = rVar;
                if (c6994qI.O(rVar2)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i12 |= i20;
            }
            i21 = i12;
            if ((i12 & 599187) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i21 & 1, z10)) {
                iVarB = O0.i.a.f14365a;
                if (i22 != 0) {
                    iVar4 = iVarB;
                } else {
                    iVar4 = iVar2;
                }
                if (i13 != 0) {
                    cVar4 = O0.c.a.f14343e;
                } else {
                    cVar4 = cVar2;
                }
                if (i15 != 0) {
                    interfaceC5453k4 = InterfaceC5453k.a.f64980b;
                } else {
                    interfaceC5453k4 = interfaceC5453k2;
                }
                if (i17 != 0) {
                    f13 = 1.0f;
                } else {
                    f13 = f11;
                }
                if (i19 != 0) {
                    rVar4 = null;
                } else {
                    rVar4 = rVar2;
                }
                c0912a = InterfaceC6988n.a.f86081a;
                if (str != null) {
                    c6994qI.P(1899222916);
                    if ((i21 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objA2 = c6994qI.A();
                    if (z11) {
                        objA2 = new C1566w0(str, 0);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new C1566w0(str, 0);
                        c6994qI.t(objA2);
                    }
                    iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(1899381698);
                    c6994qI.Y(false);
                }
                O0.i iVarG1111 = Kf.f.g(iVar4.d1(iVarB));
                O0.i iVar1115 = iVar4;
                O0.c cVar1115 = cVar4;
                O0.i iVarA1111 = S0.r.a(iVarG1111, cVar, cVar1115, interfaceC5453k4, f13, rVar4, 2);
                objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = C1572z0.f9855a;
                    c6994qI.t(objA);
                }
                InterfaceC5434a0 interfaceC5434a1110 = (InterfaceC5434a0) objA;
                int iHashCode1111 = Long.hashCode(c6994qI.f86140T);
                O0.i iVarC1111 = O0.h.c(iVarA1111, c6994qI);
                p506z0.J0 j0T1111 = c6994qI.T();
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a1110, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T1111, InterfaceC5563g.a.f66770e, c6994qI);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC1111, InterfaceC5563g.a.f66769d, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode1111), InterfaceC5563g.a.f66772g);
                c6994qI.Y(true);
                f12 = f13;
                rVar3 = rVar4;
                cVar3 = cVar1115;
                interfaceC5453k3 = interfaceC5453k4;
                iVar3 = iVar1115;
            } else {
                c6994qI.I();
                iVar3 = iVar2;
                interfaceC5453k3 = interfaceC5453k2;
                f12 = f11;
                rVar3 = rVar2;
                cVar3 = cVar2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: K.x0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        V0.r rVar5 = rVar3;
                        A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 1572864;
        rVar2 = rVar;
        i21 = i12;
        if ((i12 & 599187) != 599186) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c6994qI.s(i21 & 1, z10)) {
            iVarB = O0.i.a.f14365a;
            if (i22 != 0) {
                iVar4 = iVarB;
            } else {
                iVar4 = iVar2;
            }
            if (i13 != 0) {
                cVar4 = O0.c.a.f14343e;
            } else {
                cVar4 = cVar2;
            }
            if (i15 != 0) {
                interfaceC5453k4 = InterfaceC5453k.a.f64980b;
            } else {
                interfaceC5453k4 = interfaceC5453k2;
            }
            if (i17 != 0) {
                f13 = 1.0f;
            } else {
                f13 = f11;
            }
            if (i19 != 0) {
                rVar4 = null;
            } else {
                rVar4 = rVar2;
            }
            c0912a = InterfaceC6988n.a.f86081a;
            if (str != null) {
                c6994qI.P(1899222916);
                if ((i21 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objA2 = c6994qI.A();
                if (z11) {
                    objA2 = new C1566w0(str, 0);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new C1566w0(str, 0);
                    c6994qI.t(objA2);
                }
                iVarB = p447w1.v.b(iVarB, false, (p308oi.l) objA2);
                c6994qI.Y(false);
            } else {
                c6994qI.P(1899381698);
                c6994qI.Y(false);
            }
            O0.i iVarG1112 = Kf.f.g(iVar4.d1(iVarB));
            O0.i iVar1116 = iVar4;
            O0.c cVar1116 = cVar4;
            O0.i iVarA1112 = S0.r.a(iVarG1112, cVar, cVar1116, interfaceC5453k4, f13, rVar4, 2);
            objA = c6994qI.A();
            if (objA == c0912a) {
                objA = C1572z0.f9855a;
                c6994qI.t(objA);
            }
            InterfaceC5434a0 interfaceC5434a1111 = (InterfaceC5434a0) objA;
            int iHashCode1112 = Long.hashCode(c6994qI.f86140T);
            O0.i iVarC1112 = O0.h.c(iVarA1112, c6994qI);
            p506z0.J0 j0T1112 = c6994qI.T();
            InterfaceC5563g.f66765I.getClass();
            aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a1111, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T1112, InterfaceC5563g.a.f66770e, c6994qI);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC1112, InterfaceC5563g.a.f66769d, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode1112), InterfaceC5563g.a.f66772g);
            c6994qI.Y(true);
            f12 = f13;
            rVar3 = rVar4;
            cVar3 = cVar1116;
            interfaceC5453k3 = interfaceC5453k4;
            iVar3 = iVar1116;
        } else {
            c6994qI.I();
            iVar3 = iVar2;
            interfaceC5453k3 = interfaceC5453k2;
            f12 = f11;
            rVar3 = rVar2;
            cVar3 = cVar2;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: K.x0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    V0.r rVar5 = rVar3;
                    A0.a(cVar, str, iVar3, cVar3, interfaceC5453k3, f12, rVar5, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(p025b1.d dVar, String str, O0.i iVar, V0.r rVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        InterfaceC5453k.a.e eVar = InterfaceC5453k.a.f64980b;
        a(p025b1.o.b(dVar, interfaceC6988n), str, iVar, O0.c.a.f14343e, eVar, 1.0f, rVar, interfaceC6988n, (i10 & 112) | 8 | (i10 & 896) | (i10 & 7168) | (i10 & 57344), 0);
    }

    public static final void c(V0.O o10, String str, O0.i iVar, InterfaceC5453k interfaceC5453k, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        O0.e eVar = O0.c.a.f14343e;
        if ((i11 & 16) != 0) {
            interfaceC5453k = InterfaceC5453k.a.f64980b;
        }
        InterfaceC5453k interfaceC5453k2 = interfaceC5453k;
        boolean zO = interfaceC6988n.O(o10);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            objA = Z0.b.a(o10, 1);
            interfaceC6988n.t(objA);
        }
        a((Z0.a) objA, str, iVar, eVar, interfaceC5453k2, 1.0f, null, interfaceC6988n, (i10 & 896) | 56 | (57344 & i10), 0);
    }
}
