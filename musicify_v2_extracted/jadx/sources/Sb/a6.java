package Sb;

import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2100x0;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a6 {
    public static final void a(O0.i.a aVar, final long j10, final p140g8.a aVar2, final String buttonText, final int i10, final p308oi.a onButtonClicked, InterfaceC6988n interfaceC6988n, final int i11) {
        O0.i.a aVar3;
        final O0.i.a aVar4;
        kotlin.jvm.internal.l.g(buttonText, "buttonText");
        kotlin.jvm.internal.l.g(onButtonClicked, "onButtonClicked");
        C6994q c6994qI = interfaceC6988n.i(1047217251);
        int i12 = i11 | 6 | (c6994qI.f(j10) ? 32 : 16) | (c6994qI.C(aVar2) ? 256 : 128) | (c6994qI.O(buttonText) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(onButtonClicked) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i12) == 74898 && c6994qI.j()) {
            c6994qI.I();
            aVar4 = aVar;
        } else {
            c6994qI.z0();
            int i13 = i11 & 1;
            O0.i.a aVar5 = O0.i.a.f14365a;
            if (i13 == 0 || c6994qI.g0()) {
                aVar3 = aVar5;
            } else {
                c6994qI.I();
                aVar3 = aVar;
            }
            c6994qI.Z();
            float f10 = 2;
            float f11 = ((((Configuration) c6994qI.y(AndroidCompositionLocals_androidKt.f29971a)).screenWidthDp - (((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b * f10)) - b6.f20055a) / f10;
            O0.i iVarE = C2062f1.e(aVar3, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar6 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar6);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            int i14 = ((i12 >> 9) & 14) | ((i12 >> 12) & 112) | 3072;
            int i15 = i12 << 12;
            C2293u1.a(buttonText, onButtonClicked, C2062f1.s(aVar5, f11), Integer.valueOf(i10), 0L, j10, aVar2, false, c6994qI, i14 | (458752 & i15) | (i15 & 3670016), 144);
            c6994qI.Y(true);
            aVar4 = aVar3;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(j10, aVar2, buttonText, i10, onButtonClicked, i11) { // from class: Sb.Z5

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f20007b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p140g8.a f20008c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f20009d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f20010e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f20011f;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(24577);
                    p140g8.a aVar7 = this.f20008c;
                    int i16 = this.f20010e;
                    p308oi.a aVar8 = this.f20011f;
                    a6.a(this.f20006a, this.f20007b, aVar7, this.f20009d, i16, aVar8, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:35:0x0085  */
    /* JADX WARN: Code duplicated, block: B:38:0x008e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0091  */
    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:68:0x011d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0121  */
    /* JADX WARN: Code duplicated, block: B:73:0x014d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0159  */
    /* JADX WARN: Code duplicated, block: B:77:0x015c  */
    /* JADX WARN: Code duplicated, block: B:81:0x019f  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:90:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public static final void b(O0.i iVar, long j10, p140g8.a aVar, final String leftButtonText, final String rightButtonText, final int i10, final int i11, final p308oi.a<Unit> onLeftButtonClicked, final p308oi.a<Unit> onRightButtonClicked, InterfaceC6988n interfaceC6988n, final int i12, final int i13) {
        final O0.i iVar2;
        int i14;
        long j11;
        p140g8.a aVar2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        O0.i.a aVar3;
        o1.E.a aVar4;
        float f10;
        float f11;
        final long j12;
        final p140g8.a aVar5;
        p506z0.S0 s0A0;
        kotlin.jvm.internal.l.g(leftButtonText, "leftButtonText");
        kotlin.jvm.internal.l.g(rightButtonText, "rightButtonText");
        kotlin.jvm.internal.l.g(onLeftButtonClicked, "onLeftButtonClicked");
        kotlin.jvm.internal.l.g(onRightButtonClicked, "onRightButtonClicked");
        C6994q c6994qI = interfaceC6988n.i(1122581035);
        int i21 = i13 & 1;
        if (i21 != 0) {
            i14 = i12 | 6;
            iVar2 = iVar;
        } else {
            iVar2 = iVar;
            i14 = i12 | (c6994qI.O(iVar2) ? 4 : 2);
        }
        if ((i13 & 2) == 0) {
            j11 = j10;
            int i22 = c6994qI.f(j11) ? 32 : 16;
            int i23 = i14 | i22;
            if ((i13 & 4) == 0) {
                aVar2 = aVar;
                int i24 = c6994qI.C(aVar2) ? 256 : 128;
                int i25 = i23 | i24;
                if (c6994qI.O(leftButtonText)) {
                    i15 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i15 = 1024;
                }
                int i26 = i25 | i15;
                if (c6994qI.O(rightButtonText)) {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                int i27 = i26 | i16;
                if (c6994qI.C(onLeftButtonClicked)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                int i28 = i27 | i17;
                if (c6994qI.C(onRightButtonClicked)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i19 = i28 | i18;
                if ((38347923 & i19) == 38347922 || !c6994qI.j()) {
                    c6994qI.z0();
                    i20 = i12 & 1;
                    aVar3 = O0.i.a.f14365a;
                    if (i20 != 0 || c6994qI.g0()) {
                        if (i21 != 0) {
                            iVar2 = aVar3;
                        }
                        if ((i13 & 2) != 0) {
                            j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x;
                            i19 &= -113;
                        }
                        if ((i13 & 4) != 0) {
                            i19 &= -897;
                            aVar2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u;
                        }
                    } else {
                        c6994qI.I();
                        if ((i13 & 2) != 0) {
                            i19 &= -113;
                        }
                        if ((i13 & 4) != 0) {
                            i19 &= -897;
                        }
                    }
                    O0.i iVar3 = iVar2;
                    int i29 = i19;
                    p140g8.a aVar6 = aVar2;
                    long j13 = j11;
                    c6994qI.Z();
                    C2047a1 c2047a1A = S.Y0.a(C2057e.f18731a, O0.c.a.f14348j, c6994qI, 0);
                    int iHashCode = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T = c6994qI.T();
                    O0.i iVarC = O0.h.c(iVar3, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar4 = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar4);
                    } else {
                        c6994qI.r();
                    }
                    p506z0.H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
                    p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                    p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                    if (1.0f <= 0.0d) {
                        T.a.a("invalid weight; must be greater than zero");
                    }
                    if (1.0f > Float.MAX_VALUE) {
                        f10 = Float.MAX_VALUE;
                    } else {
                        f10 = 1.0f;
                    }
                    int i30 = i29 << 12;
                    int i31 = i30 & 458752;
                    int i32 = i30 & 3670016;
                    C2293u1.a(leftButtonText, onLeftButtonClicked, new C2100x0(f10, true), Integer.valueOf(i10), 0L, j13, aVar6, false, c6994qI, ((i29 >> 9) & 14) | ((i29 >> 18) & 112) | 3072 | i31 | i32, 144);
                    E1.M.c(C2062f1.s(aVar3, b6.f20055a), c6994qI);
                    if (1.0f <= 0.0d) {
                        T.a.a("invalid weight; must be greater than zero");
                    }
                    if (1.0f > Float.MAX_VALUE) {
                        f11 = Float.MAX_VALUE;
                    } else {
                        f11 = 1.0f;
                    }
                    C2293u1.a(rightButtonText, onRightButtonClicked, new C2100x0(f11, true), Integer.valueOf(i11), 0L, j13, aVar6, false, c6994qI, ((i29 >> 12) & 14) | ((i29 >> 21) & 112) | 3072 | i31 | i32, 144);
                    c6994qI.Y(true);
                    j12 = j13;
                    aVar5 = aVar6;
                    iVar2 = iVar3;
                } else {
                    c6994qI.I();
                    j12 = j11;
                    aVar5 = aVar2;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p(j12, aVar5, leftButtonText, rightButtonText, i10, i11, onLeftButtonClicked, onRightButtonClicked, i12, i13) { // from class: Sb.Y5

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ long f19979b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ p140g8.a f19980c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ String f19981d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ String f19982e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ int f19983f;

                        /* JADX INFO: renamed from: g, reason: collision with root package name */
                        public final /* synthetic */ int f19984g;

                        /* JADX INFO: renamed from: h, reason: collision with root package name */
                        public final /* synthetic */ p308oi.a f19985h;

                        /* JADX INFO: renamed from: j, reason: collision with root package name */
                        public final /* synthetic */ p308oi.a f19986j;

                        /* JADX INFO: renamed from: k, reason: collision with root package name */
                        public final /* synthetic */ int f19987k;

                        {
                            this.f19987k = i13;
                        }

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(1769473);
                            p308oi.a aVar7 = this.f19986j;
                            int i33 = this.f19987k;
                            a6.b(this.f19978a, this.f19979b, this.f19980c, this.f19981d, this.f19982e, this.f19983f, this.f19984g, this.f19985h, aVar7, (InterfaceC6988n) obj, iM, i33);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            aVar2 = aVar;
            int i210 = i23 | i24;
            if (c6994qI.O(leftButtonText)) {
                i15 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i15 = 1024;
            }
            int i211 = i210 | i15;
            if (c6994qI.O(rightButtonText)) {
                i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            }
            int i212 = i211 | i16;
            if (c6994qI.C(onLeftButtonClicked)) {
                i17 = 8388608;
            } else {
                i17 = 4194304;
            }
            int i213 = i212 | i17;
            if (c6994qI.C(onRightButtonClicked)) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i19 = i213 | i18;
            if ((38347923 & i19) == 38347922) {
                c6994qI.z0();
                i20 = i12 & 1;
                aVar3 = O0.i.a.f14365a;
                if (i20 != 0) {
                    if (i21 != 0) {
                        iVar2 = aVar3;
                    }
                    if ((i13 & 2) != 0) {
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x;
                        i19 &= -113;
                    }
                    if ((i13 & 4) != 0) {
                        i19 &= -897;
                        aVar2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u;
                    }
                } else {
                    if (i21 != 0) {
                        iVar2 = aVar3;
                    }
                    if ((i13 & 2) != 0) {
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x;
                        i19 &= -113;
                    }
                    if ((i13 & 4) != 0) {
                        i19 &= -897;
                        aVar2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u;
                    }
                }
                O0.i iVar4 = iVar2;
                int i214 = i19;
                p140g8.a aVar7 = aVar2;
                long j14 = j11;
                c6994qI.Z();
                C2047a1 c2047a1A2 = S.Y0.a(C2057e.f18731a, O0.c.a.f14348j, c6994qI, 0);
                int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T2 = c6994qI.T();
                O0.i iVarC2 = O0.h.c(iVar4, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar4 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar4);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(c2047a1A2, InterfaceC5563g.a.f66771f, c6994qI);
                p506z0.H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994qI);
                p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f10 = Float.MAX_VALUE;
                } else {
                    f10 = 1.0f;
                }
                int i33 = i214 << 12;
                int i34 = i33 & 458752;
                int i35 = i33 & 3670016;
                C2293u1.a(leftButtonText, onLeftButtonClicked, new C2100x0(f10, true), Integer.valueOf(i10), 0L, j14, aVar7, false, c6994qI, ((i214 >> 9) & 14) | ((i214 >> 18) & 112) | 3072 | i34 | i35, 144);
                E1.M.c(C2062f1.s(aVar3, b6.f20055a), c6994qI);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f11 = Float.MAX_VALUE;
                } else {
                    f11 = 1.0f;
                }
                C2293u1.a(rightButtonText, onRightButtonClicked, new C2100x0(f11, true), Integer.valueOf(i11), 0L, j14, aVar7, false, c6994qI, ((i214 >> 12) & 14) | ((i214 >> 21) & 112) | 3072 | i34 | i35, 144);
                c6994qI.Y(true);
                j12 = j14;
                aVar5 = aVar7;
                iVar2 = iVar4;
            } else {
                c6994qI.z0();
                i20 = i12 & 1;
                aVar3 = O0.i.a.f14365a;
                if (i20 != 0) {
                    if (i21 != 0) {
                        iVar2 = aVar3;
                    }
                    if ((i13 & 2) != 0) {
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x;
                        i19 &= -113;
                    }
                    if ((i13 & 4) != 0) {
                        i19 &= -897;
                        aVar2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u;
                    }
                } else {
                    if (i21 != 0) {
                        iVar2 = aVar3;
                    }
                    if ((i13 & 2) != 0) {
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x;
                        i19 &= -113;
                    }
                    if ((i13 & 4) != 0) {
                        i19 &= -897;
                        aVar2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u;
                    }
                }
                O0.i iVar5 = iVar2;
                int i215 = i19;
                p140g8.a aVar8 = aVar2;
                long j15 = j11;
                c6994qI.Z();
                C2047a1 c2047a1A3 = S.Y0.a(C2057e.f18731a, O0.c.a.f14348j, c6994qI, 0);
                int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T3 = c6994qI.T();
                O0.i iVarC3 = O0.h.c(iVar5, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar4 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar4);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(c2047a1A3, InterfaceC5563g.a.f66771f, c6994qI);
                p506z0.H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994qI);
                p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994qI);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f10 = Float.MAX_VALUE;
                } else {
                    f10 = 1.0f;
                }
                int i36 = i215 << 12;
                int i37 = i36 & 458752;
                int i38 = i36 & 3670016;
                C2293u1.a(leftButtonText, onLeftButtonClicked, new C2100x0(f10, true), Integer.valueOf(i10), 0L, j15, aVar8, false, c6994qI, ((i215 >> 9) & 14) | ((i215 >> 18) & 112) | 3072 | i37 | i38, 144);
                E1.M.c(C2062f1.s(aVar3, b6.f20055a), c6994qI);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f11 = Float.MAX_VALUE;
                } else {
                    f11 = 1.0f;
                }
                C2293u1.a(rightButtonText, onRightButtonClicked, new C2100x0(f11, true), Integer.valueOf(i11), 0L, j15, aVar8, false, c6994qI, ((i215 >> 12) & 14) | ((i215 >> 21) & 112) | 3072 | i37 | i38, 144);
                c6994qI.Y(true);
                j12 = j15;
                aVar5 = aVar8;
                iVar2 = iVar5;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p(j12, aVar5, leftButtonText, rightButtonText, i10, i11, onLeftButtonClicked, onRightButtonClicked, i12, i13) { // from class: Sb.Y5

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ long f19979b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ p140g8.a f19980c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ String f19981d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ String f19982e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ int f19983f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    public final /* synthetic */ int f19984g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    public final /* synthetic */ p308oi.a f19985h;

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    public final /* synthetic */ p308oi.a f19986j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    public final /* synthetic */ int f19987k;

                    {
                        this.f19987k = i13;
                    }

                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(1769473);
                        p308oi.a aVar9 = this.f19986j;
                        int i39 = this.f19987k;
                        a6.b(this.f19978a, this.f19979b, this.f19980c, this.f19981d, this.f19982e, this.f19983f, this.f19984g, this.f19985h, aVar9, (InterfaceC6988n) obj, iM, i39);
                        return Unit.f62964a;
                    }
                };
            }
        }
        j11 = j10;
        int i216 = i14 | i22;
        if ((i13 & 4) == 0) {
            aVar2 = aVar;
            if (c6994qI.C(aVar2)) {
            }
            int i217 = i216 | i24;
            if (c6994qI.O(leftButtonText)) {
                i15 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i15 = 1024;
            }
            int i218 = i217 | i15;
            if (c6994qI.O(rightButtonText)) {
                i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            }
            int i219 = i218 | i16;
            if (c6994qI.C(onLeftButtonClicked)) {
                i17 = 8388608;
            } else {
                i17 = 4194304;
            }
            int i2110 = i219 | i17;
            if (c6994qI.C(onRightButtonClicked)) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i19 = i2110 | i18;
            if ((38347923 & i19) == 38347922) {
                c6994qI.z0();
                i20 = i12 & 1;
                aVar3 = O0.i.a.f14365a;
                if (i20 != 0) {
                    if (i21 != 0) {
                        iVar2 = aVar3;
                    }
                    if ((i13 & 2) != 0) {
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x;
                        i19 &= -113;
                    }
                    if ((i13 & 4) != 0) {
                        i19 &= -897;
                        aVar2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u;
                    }
                } else {
                    if (i21 != 0) {
                        iVar2 = aVar3;
                    }
                    if ((i13 & 2) != 0) {
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x;
                        i19 &= -113;
                    }
                    if ((i13 & 4) != 0) {
                        i19 &= -897;
                        aVar2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u;
                    }
                }
                O0.i iVar6 = iVar2;
                int i2111 = i19;
                p140g8.a aVar9 = aVar2;
                long j16 = j11;
                c6994qI.Z();
                C2047a1 c2047a1A4 = S.Y0.a(C2057e.f18731a, O0.c.a.f14348j, c6994qI, 0);
                int iHashCode4 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T4 = c6994qI.T();
                O0.i iVarC4 = O0.h.c(iVar6, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar4 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar4);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(c2047a1A4, InterfaceC5563g.a.f66771f, c6994qI);
                p506z0.H1.c(j0T4, InterfaceC5563g.a.f66770e, c6994qI);
                p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode4), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC4, InterfaceC5563g.a.f66769d, c6994qI);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f10 = Float.MAX_VALUE;
                } else {
                    f10 = 1.0f;
                }
                int i39 = i2111 << 12;
                int i310 = i39 & 458752;
                int i311 = i39 & 3670016;
                C2293u1.a(leftButtonText, onLeftButtonClicked, new C2100x0(f10, true), Integer.valueOf(i10), 0L, j16, aVar9, false, c6994qI, ((i2111 >> 9) & 14) | ((i2111 >> 18) & 112) | 3072 | i310 | i311, 144);
                E1.M.c(C2062f1.s(aVar3, b6.f20055a), c6994qI);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f11 = Float.MAX_VALUE;
                } else {
                    f11 = 1.0f;
                }
                C2293u1.a(rightButtonText, onRightButtonClicked, new C2100x0(f11, true), Integer.valueOf(i11), 0L, j16, aVar9, false, c6994qI, ((i2111 >> 12) & 14) | ((i2111 >> 21) & 112) | 3072 | i310 | i311, 144);
                c6994qI.Y(true);
                j12 = j16;
                aVar5 = aVar9;
                iVar2 = iVar6;
            } else {
                c6994qI.z0();
                i20 = i12 & 1;
                aVar3 = O0.i.a.f14365a;
                if (i20 != 0) {
                    if (i21 != 0) {
                        iVar2 = aVar3;
                    }
                    if ((i13 & 2) != 0) {
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x;
                        i19 &= -113;
                    }
                    if ((i13 & 4) != 0) {
                        i19 &= -897;
                        aVar2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u;
                    }
                } else {
                    if (i21 != 0) {
                        iVar2 = aVar3;
                    }
                    if ((i13 & 2) != 0) {
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x;
                        i19 &= -113;
                    }
                    if ((i13 & 4) != 0) {
                        i19 &= -897;
                        aVar2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u;
                    }
                }
                O0.i iVar7 = iVar2;
                int i2112 = i19;
                p140g8.a aVar10 = aVar2;
                long j17 = j11;
                c6994qI.Z();
                C2047a1 c2047a1A5 = S.Y0.a(C2057e.f18731a, O0.c.a.f14348j, c6994qI, 0);
                int iHashCode5 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T5 = c6994qI.T();
                O0.i iVarC5 = O0.h.c(iVar7, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar4 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar4);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(c2047a1A5, InterfaceC5563g.a.f66771f, c6994qI);
                p506z0.H1.c(j0T5, InterfaceC5563g.a.f66770e, c6994qI);
                p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode5), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC5, InterfaceC5563g.a.f66769d, c6994qI);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f10 = Float.MAX_VALUE;
                } else {
                    f10 = 1.0f;
                }
                int i312 = i2112 << 12;
                int i313 = i312 & 458752;
                int i314 = i312 & 3670016;
                C2293u1.a(leftButtonText, onLeftButtonClicked, new C2100x0(f10, true), Integer.valueOf(i10), 0L, j17, aVar10, false, c6994qI, ((i2112 >> 9) & 14) | ((i2112 >> 18) & 112) | 3072 | i313 | i314, 144);
                E1.M.c(C2062f1.s(aVar3, b6.f20055a), c6994qI);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f11 = Float.MAX_VALUE;
                } else {
                    f11 = 1.0f;
                }
                C2293u1.a(rightButtonText, onRightButtonClicked, new C2100x0(f11, true), Integer.valueOf(i11), 0L, j17, aVar10, false, c6994qI, ((i2112 >> 12) & 14) | ((i2112 >> 21) & 112) | 3072 | i313 | i314, 144);
                c6994qI.Y(true);
                j12 = j17;
                aVar5 = aVar10;
                iVar2 = iVar7;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p(j12, aVar5, leftButtonText, rightButtonText, i10, i11, onLeftButtonClicked, onRightButtonClicked, i12, i13) { // from class: Sb.Y5

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ long f19979b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ p140g8.a f19980c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ String f19981d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ String f19982e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ int f19983f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    public final /* synthetic */ int f19984g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    public final /* synthetic */ p308oi.a f19985h;

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    public final /* synthetic */ p308oi.a f19986j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    public final /* synthetic */ int f19987k;

                    {
                        this.f19987k = i13;
                    }

                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(1769473);
                        p308oi.a aVar11 = this.f19986j;
                        int i315 = this.f19987k;
                        a6.b(this.f19978a, this.f19979b, this.f19980c, this.f19981d, this.f19982e, this.f19983f, this.f19984g, this.f19985h, aVar11, (InterfaceC6988n) obj, iM, i315);
                        return Unit.f62964a;
                    }
                };
            }
        }
        aVar2 = aVar;
        int i2113 = i216 | i24;
        if (c6994qI.O(leftButtonText)) {
            i15 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        } else {
            i15 = 1024;
        }
        int i2114 = i2113 | i15;
        if (c6994qI.O(rightButtonText)) {
            i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        } else {
            i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        int i2115 = i2114 | i16;
        if (c6994qI.C(onLeftButtonClicked)) {
            i17 = 8388608;
        } else {
            i17 = 4194304;
        }
        int i2116 = i2115 | i17;
        if (c6994qI.C(onRightButtonClicked)) {
            i18 = 67108864;
        } else {
            i18 = 33554432;
        }
        i19 = i2116 | i18;
        if ((38347923 & i19) == 38347922) {
            c6994qI.z0();
            i20 = i12 & 1;
            aVar3 = O0.i.a.f14365a;
            if (i20 != 0) {
                if (i21 != 0) {
                    iVar2 = aVar3;
                }
                if ((i13 & 2) != 0) {
                    j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x;
                    i19 &= -113;
                }
                if ((i13 & 4) != 0) {
                    i19 &= -897;
                    aVar2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u;
                }
            } else {
                if (i21 != 0) {
                    iVar2 = aVar3;
                }
                if ((i13 & 2) != 0) {
                    j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x;
                    i19 &= -113;
                }
                if ((i13 & 4) != 0) {
                    i19 &= -897;
                    aVar2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u;
                }
            }
            O0.i iVar8 = iVar2;
            int i2117 = i19;
            p140g8.a aVar11 = aVar2;
            long j18 = j11;
            c6994qI.Z();
            C2047a1 c2047a1A6 = S.Y0.a(C2057e.f18731a, O0.c.a.f14348j, c6994qI, 0);
            int iHashCode6 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T6 = c6994qI.T();
            O0.i iVarC6 = O0.h.c(iVar8, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2047a1A6, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T6, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode6), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC6, InterfaceC5563g.a.f66769d, c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f10 = Float.MAX_VALUE;
            } else {
                f10 = 1.0f;
            }
            int i315 = i2117 << 12;
            int i316 = i315 & 458752;
            int i317 = i315 & 3670016;
            C2293u1.a(leftButtonText, onLeftButtonClicked, new C2100x0(f10, true), Integer.valueOf(i10), 0L, j18, aVar11, false, c6994qI, ((i2117 >> 9) & 14) | ((i2117 >> 18) & 112) | 3072 | i316 | i317, 144);
            E1.M.c(C2062f1.s(aVar3, b6.f20055a), c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f11 = Float.MAX_VALUE;
            } else {
                f11 = 1.0f;
            }
            C2293u1.a(rightButtonText, onRightButtonClicked, new C2100x0(f11, true), Integer.valueOf(i11), 0L, j18, aVar11, false, c6994qI, ((i2117 >> 12) & 14) | ((i2117 >> 21) & 112) | 3072 | i316 | i317, 144);
            c6994qI.Y(true);
            j12 = j18;
            aVar5 = aVar11;
            iVar2 = iVar8;
        } else {
            c6994qI.z0();
            i20 = i12 & 1;
            aVar3 = O0.i.a.f14365a;
            if (i20 != 0) {
                if (i21 != 0) {
                    iVar2 = aVar3;
                }
                if ((i13 & 2) != 0) {
                    j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x;
                    i19 &= -113;
                }
                if ((i13 & 4) != 0) {
                    i19 &= -897;
                    aVar2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u;
                }
            } else {
                if (i21 != 0) {
                    iVar2 = aVar3;
                }
                if ((i13 & 2) != 0) {
                    j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x;
                    i19 &= -113;
                }
                if ((i13 & 4) != 0) {
                    i19 &= -897;
                    aVar2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u;
                }
            }
            O0.i iVar9 = iVar2;
            int i2118 = i19;
            p140g8.a aVar12 = aVar2;
            long j19 = j11;
            c6994qI.Z();
            C2047a1 c2047a1A7 = S.Y0.a(C2057e.f18731a, O0.c.a.f14348j, c6994qI, 0);
            int iHashCode7 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T7 = c6994qI.T();
            O0.i iVarC7 = O0.h.c(iVar9, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2047a1A7, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T7, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode7), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC7, InterfaceC5563g.a.f66769d, c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f10 = Float.MAX_VALUE;
            } else {
                f10 = 1.0f;
            }
            int i318 = i2118 << 12;
            int i319 = i318 & 458752;
            int i3110 = i318 & 3670016;
            C2293u1.a(leftButtonText, onLeftButtonClicked, new C2100x0(f10, true), Integer.valueOf(i10), 0L, j19, aVar12, false, c6994qI, ((i2118 >> 9) & 14) | ((i2118 >> 18) & 112) | 3072 | i319 | i3110, 144);
            E1.M.c(C2062f1.s(aVar3, b6.f20055a), c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f11 = Float.MAX_VALUE;
            } else {
                f11 = 1.0f;
            }
            C2293u1.a(rightButtonText, onRightButtonClicked, new C2100x0(f11, true), Integer.valueOf(i11), 0L, j19, aVar12, false, c6994qI, ((i2118 >> 12) & 14) | ((i2118 >> 21) & 112) | 3072 | i319 | i3110, 144);
            c6994qI.Y(true);
            j12 = j19;
            aVar5 = aVar12;
            iVar2 = iVar9;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(j12, aVar5, leftButtonText, rightButtonText, i10, i11, onLeftButtonClicked, onRightButtonClicked, i12, i13) { // from class: Sb.Y5

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f19979b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p140g8.a f19980c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f19981d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f19982e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ int f19983f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ int f19984g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f19985h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f19986j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ int f19987k;

                {
                    this.f19987k = i13;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1769473);
                    p308oi.a aVar13 = this.f19986j;
                    int i3111 = this.f19987k;
                    a6.b(this.f19978a, this.f19979b, this.f19980c, this.f19981d, this.f19982e, this.f19983f, this.f19984g, this.f19985h, aVar13, (InterfaceC6988n) obj, iM, i3111);
                    return Unit.f62964a;
                }
            };
        }
    }
}
