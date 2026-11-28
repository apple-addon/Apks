package com.apple.android.music.player2;

import J3.C1344j;
import K.C1565w;
import S.C2062f1;
import S.C2076l;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p446w0.C3;
import p446w0.D3;
import p446w0.R1;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f47258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f47259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ H.a f47260c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f47261d;

        public a(int i10, boolean z10, H.a aVar, String str) {
            this.f47258a = i10;
            this.f47259b = z10;
            this.f47260c = aVar;
            this.f47261d = str;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p025b1.d dVarB = p411u1.f.b(this.f47258a, interfaceC6988n2, 6);
                H.a aVar = this.f47260c;
                R1.c(dVarB, this.f47261d, C2062f1.n(O0.i.a.f14365a, aVar.f47264b), this.f47259b ? aVar.f47265c : aVar.f47266d, interfaceC6988n2, 0, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x0089  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00de  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void a(O0.i iVar, final int i10, final H.a aVar, p308oi.a<Unit> aVar2, boolean z10, final String contentDescription, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        int i13;
        boolean z11;
        p308oi.a<Unit> aVar3;
        final O0.i iVar2;
        final p308oi.a<Unit> aVar4;
        final boolean z12;
        S0 s0A0;
        int i14;
        kotlin.jvm.internal.l.g(contentDescription, "contentDescription");
        C6994q c6994qI = interfaceC6988n.i(-2034664030);
        int i15 = i12 & 1;
        if (i15 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (c6994qI.O(iVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c6994qI.e(i10) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i13 |= c6994qI.O(aVar) ? 256 : 128;
        }
        int i16 = i12 & 8;
        if (i16 != 0) {
            i13 |= 3072;
        } else if ((i11 & 3072) == 0) {
            i13 |= c6994qI.C(aVar2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i17 = i12 & 16;
        if (i17 == 0) {
            if ((i11 & 24576) == 0) {
                z11 = z10;
                i13 |= c6994qI.c(z11) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((196608 & i11) == 0) {
                if (c6994qI.O(contentDescription)) {
                    i14 = 131072;
                } else {
                    i14 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i13 |= i14;
            }
            if ((74899 & i13) == 74898 || !c6994qI.j()) {
                if (i15 != 0) {
                    iVar = O0.i.a.f14365a;
                }
                O0.i iVar3 = iVar;
                if (i16 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                if (i17 != 0) {
                    z11 = true;
                }
                int i18 = (i13 & 14) | 24576;
                int i19 = i13 >> 3;
                int i20 = i18 | (i19 & 112) | (i19 & 896) | (i19 & 7168);
                p308oi.a<Unit> aVar5 = aVar3;
                boolean z13 = z11;
                c(iVar3, aVar, aVar5, z13, H0.i.c(-100368026, true, new a(i10, z11, aVar, contentDescription), c6994qI), c6994qI, i20);
                iVar2 = iVar3;
                aVar4 = aVar5;
                z12 = z13;
            } else {
                c6994qI.I();
                iVar2 = iVar;
                aVar4 = aVar2;
                z12 = z11;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.player2.D
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        H.a aVar6 = aVar;
                        String str = contentDescription;
                        G.a(iVar2, i10, aVar6, aVar4, z12, str, (InterfaceC6988n) obj, iM, i12);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= 24576;
        z11 = z10;
        if ((196608 & i11) == 0) {
            if (c6994qI.O(contentDescription)) {
                i14 = 131072;
            } else {
                i14 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i13 |= i14;
        }
        if ((74899 & i13) == 74898) {
            if (i15 != 0) {
                iVar = O0.i.a.f14365a;
            }
            O0.i iVar4 = iVar;
            if (i16 != 0) {
                aVar3 = null;
            } else {
                aVar3 = aVar2;
            }
            if (i17 != 0) {
                z11 = true;
            }
            int i110 = (i13 & 14) | 24576;
            int i111 = i13 >> 3;
            int i21 = i110 | (i111 & 112) | (i111 & 896) | (i111 & 7168);
            p308oi.a<Unit> aVar6 = aVar3;
            boolean z14 = z11;
            c(iVar4, aVar, aVar6, z14, H0.i.c(-100368026, true, new a(i10, z11, aVar, contentDescription), c6994qI), c6994qI, i21);
            iVar2 = iVar4;
            aVar4 = aVar6;
            z12 = z14;
        } else {
            if (i15 != 0) {
                iVar = O0.i.a.f14365a;
            }
            O0.i iVar5 = iVar;
            if (i16 != 0) {
                aVar3 = null;
            } else {
                aVar3 = aVar2;
            }
            if (i17 != 0) {
                z11 = true;
            }
            int i112 = (i13 & 14) | 24576;
            int i113 = i13 >> 3;
            int i22 = i112 | (i113 & 112) | (i113 & 896) | (i113 & 7168);
            p308oi.a<Unit> aVar7 = aVar3;
            boolean z15 = z11;
            c(iVar5, aVar, aVar7, z15, H0.i.c(-100368026, true, new a(i10, z11, aVar, contentDescription), c6994qI), c6994qI, i22);
            iVar2 = iVar5;
            aVar4 = aVar7;
            z12 = z15;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.player2.D
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    H.a aVar8 = aVar;
                    String str = contentDescription;
                    G.a(iVar2, i10, aVar8, aVar4, z12, str, (InterfaceC6988n) obj, iM, i12);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(O0.i iVar, H.a aVar, p308oi.a onClick, boolean z10, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        boolean z11;
        final O0.i iVar2;
        final H.a aVar2;
        final p308oi.a aVar3;
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(-1669757371);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(aVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(onClick) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.c(z10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(hVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            z11 = z10;
            aVar3 = onClick;
            aVar2 = aVar;
            iVar2 = iVar;
        } else {
            z11 = z10;
            c(iVar, aVar, onClick, z11, H0.i.c(-1843626239, true, new F(hVar), c6994qI), c6994qI, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168));
            iVar2 = iVar;
            aVar2 = aVar;
            aVar3 = onClick;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final boolean z12 = z11;
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.player2.C
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H.a aVar4 = aVar2;
                    H0.h hVar2 = hVar;
                    G.b(iVar2, aVar4, aVar3, z12, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final O0.i iVar, final H.a aVar, final p308oi.a aVar2, final boolean z10, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-1120047582);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(aVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(aVar2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.c(z10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(hVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        int i12 = i11;
        if ((i12 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.e eVar = O0.c.a.f14343e;
            p003a0.g gVar = p003a0.h.f28635a;
            O0.i iVarF = Kf.f.f(iVar, gVar);
            if (aVar2 != null) {
                D3 d3A = C3.a(0.0f, 2, aVar.f47265c, false);
                c6994qI.P(860263455);
                Object objA = c6994qI.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    objA = C1344j.c(c6994qI);
                }
                c6994qI.Y(false);
                iVarF = K.U.b(iVarF, (Q.k) objA, d3A, z10, null, aVar2, 24);
            }
            O0.i iVarN = C2062f1.n(C1565w.b(iVarF, z10 ? aVar.f47267e.f23313a : aVar.f47268f.f23313a, gVar), aVar.f47263a);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarN, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            I.B0.g((i12 >> 12) & 14, hVar, c6994qI, true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.player2.E
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H.a aVar4 = aVar;
                    H0.h hVar2 = hVar;
                    G.c(iVar, aVar4, aVar2, z10, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
