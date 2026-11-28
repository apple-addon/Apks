package Sb;

import J3.C1344j;
import Rb.C1872a;
import S.C2051c;
import S.C2062f1;
import S.C2076l;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p446w0.C6522w3;
import p447w1.C6557l;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.f5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2193f5 {
    public static final void a(final boolean z10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        long j10;
        C6994q c6994qI = interfaceC6988n.i(1860451494);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.c(false) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.c(z10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(null) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (z10) {
                c6994qI.P(-1835940555);
                j10 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35616C;
                c6994qI.Y(false);
            } else {
                c6994qI.P(-1835998246);
                j10 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35623J;
                c6994qI.Y(false);
            }
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarN = C2062f1.n(aVar, C2290t5.f20488d);
            boolean z11 = !z10;
            c6994qI.P(2018995579);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C1344j.c(c6994qI);
            }
            Q.k kVar = (Q.k) objA;
            c6994qI.Y(false);
            C6557l c6557l = new C6557l(1);
            c6994qI.P(2018998850);
            boolean z12 = ((i11 & 14) == 4) | ((i11 & 896) == 256);
            Object objA2 = c6994qI.A();
            if (z12 || objA2 == c0912a) {
                objA2 = new Ck.v0(4);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            O0.i iVarB = K.U.b(iVarN, kVar, null, z11, c6557l, (p308oi.a) objA2, 8);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            p446w0.R1.c(p411u1.f.b(R.drawable.playlist_suggestedsong_add, c6994qI, 6), I.W.c(c6994qI, -1404513452, R.string.unselected, c6994qI, false), C2062f1.n(aVar, C2290t5.f20487c), j10, c6994qI, BR.showDescription, 0);
            c6994qI.Y(true);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.d5
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    C2193f5.a(z10, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final float f10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        String string;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(1455089063);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.d(f10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            long jF = C1872a.f(c6994qI);
            long jH = C1872a.h(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35617D, c6994qI, 0);
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            if (f10 <= 0.0f) {
                string = context.getString(R.string.starting_download);
                kotlin.jvm.internal.l.d(string);
            } else {
                string = context.getString(R.string.percentage_downloaded, Integer.valueOf((int) (100 * f10)));
                kotlin.jvm.internal.l.d(string);
            }
            O0.i iVarN = C2062f1.n(O0.i.a.f14365a, C2290t5.f20485a);
            c6994qI.P(-1950968850);
            boolean zO = c6994qI.O(string);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new Ck.k0(string, 2);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarB = p447w1.v.b(iVarN, false, (p308oi.l) objA);
            if (f10 >= 0.0f) {
                c6994qI.P(-350420966);
                float f11 = C2290t5.f20489e;
                float f12 = 0;
                c6994qI.P(-1950964953);
                boolean z10 = (i11 & 14) == 4;
                Object objA2 = c6994qI.A();
                if (z10 || objA2 == c0912a) {
                    objA2 = new p308oi.a() { // from class: Sb.a5
                        @Override // p308oi.a
                        public final Object invoke() {
                            return Float.valueOf(p425ui.j.g(f10, 0.0f, 1.0f));
                        }
                    };
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                c6994q = c6994qI;
                C6522w3.b((p308oi.a) objA2, iVarB, jF, f11, jH, 1, f12, c6994q, 1575936, 0);
                c6994q.Y(false);
            } else {
                c6994qI.P(-350069488);
                C6522w3.a(iVarB, jF, C2290t5.f20489e, jH, 1, 0, c6994qI, 196992, 0);
                c6994q = c6994qI;
                c6994q.Y(false);
            }
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.b5
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    C2193f5.b(f10, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final int i10, final int i11, final boolean z10, InterfaceC6988n interfaceC6988n, final int i12) {
        long jG;
        C6994q c6994qI = interfaceC6988n.i(-1701805128);
        int i13 = (c6994qI.e(i10) ? 4 : 2) | i12 | (c6994qI.e(i11) ? 32 : 16) | (c6994qI.c(z10) ? 256 : 128);
        if ((i13 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (z10) {
                c6994qI.P(1357481010);
                jG = C1872a.h(0L, c6994qI, 1);
                c6994qI.Y(false);
            } else {
                c6994qI.P(1357517900);
                jG = C1872a.g(0L, c6994qI, 1);
                c6994qI.Y(false);
            }
            p446w0.R1.c(p411u1.f.b(i10, c6994qI, ((i13 << 3) & 112) | 6), O1.q.s(c6994qI, i11), C2062f1.n(O0.i.a.f14365a, C2290t5.f20486b), jG, c6994qI, BR.showDescription, 0);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(i10, i11, i12, z10) { // from class: Sb.c5

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f20087a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ int f20088b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f20089c;

                {
                    this.f20089c = z10;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    int i14 = this.f20088b;
                    boolean z11 = this.f20089c;
                    C2193f5.c(this.f20087a, i14, z11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(O0.i iVar, final int i10, final float f10, final int i11, final C2200g5 c2200g5, InterfaceC6988n interfaceC6988n, final int i12, final int i13) {
        int i14;
        int i15;
        final O0.i iVar2;
        Object c2318x5;
        C6994q c6994qI = interfaceC6988n.i(208114876);
        int i16 = i13 & 1;
        if (i16 != 0) {
            i14 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i14 = (c6994qI.O(iVar) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= c6994qI.e(i10) ? 32 : 16;
        }
        if ((i12 & BR.showDescription) == 0) {
            i14 |= c6994qI.d(f10) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i15 = i11;
            i14 |= c6994qI.e(i15) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            i15 = i11;
        }
        if ((i12 & 24576) == 0) {
            i14 |= c6994qI.O(c2200g5) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i13 & 32) != 0) {
            i14 |= 196608;
        } else if ((i12 & 196608) == 0) {
            i14 |= c6994qI.C(null) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i14) == 74898 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
        } else {
            c6994qI.z0();
            if ((i12 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            } else if (i16 != 0) {
                iVar = O0.i.a.f14365a;
            }
            iVar2 = iVar;
            c6994qI.Z();
            if (i10 == 100 || i10 == 0) {
                p506z0.S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.X4
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                            C2200g5 c2200g6 = c2200g5;
                            C2193f5.d(iVar2, i10, f10, i11, c2200g6, (InterfaceC6988n) obj, iM, i13);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            if (i10 != 2) {
                if (i10 == 3) {
                    c2318x5 = new C2318x5(R.drawable.ic_actionitem_downloaded, R.string.downloaded_music);
                } else if (i10 == 4) {
                    c2318x5 = C2311w5.f20541a;
                } else if (i10 != 8) {
                    c2318x5 = i10 != 9 ? C2304v5.f20517a : new C2318x5(R.drawable.ic_actionitem_pause, R.string.download_notification_desc_paused);
                } else {
                    c2318x5 = new C2318x5(R.drawable.ic_actionitem_queued_download, R.string.starting_download);
                }
            } else if (f10 > 0.0f) {
                c2318x5 = C2311w5.f20541a;
            } else {
                c2318x5 = !c2200g5.f20180b ? C2325y5.f20590a : new C2318x5(R.drawable.ic_actionitem_pause, R.string.download_notification_desc_paused);
            }
            C2304v5 c2304v5 = C2304v5.f20517a;
            if (kotlin.jvm.internal.l.c(c2318x5, c2304v5)) {
                p506z0.S0 s0A1 = c6994qI.a0();
                if (s0A1 != null) {
                    final int i17 = i15;
                    s0A1.f85921d = new p308oi.p() { // from class: Sb.Y4
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                            C2200g5 c2200g6 = c2200g5;
                            C2193f5.d(iVar2, i10, f10, i17, c2200g6, (InterfaceC6988n) obj, iM, i13);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            O0.i iVarT = C2062f1.t(iVar2, C2290t5.f20486b, 0.0f, 2);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarT, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            boolean z10 = c2318x5 instanceof C2297u5;
            boolean z11 = c2200g5.f20179a;
            if (z10) {
                c6994qI.P(-335939307);
                a(z11, c6994qI, (i14 >> 9) & 896);
                c6994qI.Y(false);
            } else if (c2318x5 instanceof C2311w5) {
                c6994qI.P(-335931692);
                b(f10, c6994qI, (i14 >> 6) & 14);
                c6994qI.Y(false);
            } else if (c2318x5 instanceof C2325y5) {
                c6994qI.P(-335928988);
                e(c6994qI, 0);
                c6994qI.Y(false);
            } else if (c2318x5 instanceof C2318x5) {
                c6994qI.P(-335926665);
                C2318x5 c2318x6 = (C2318x5) c2318x5;
                c(c2318x6.f20561a, c2318x6.f20562b, z11, c6994qI, 0);
                c6994qI.Y(false);
            } else {
                if (!kotlin.jvm.internal.l.c(c2318x5, c2304v5)) {
                    throw J3.A.a(-335940903, c6994qI, false);
                }
                c6994qI.P(-1823560048);
                c6994qI.Y(false);
            }
            c6994qI.Y(true);
        }
        p506z0.S0 s0A2 = c6994qI.a0();
        if (s0A2 != null) {
            s0A2.f85921d = new p308oi.p() { // from class: Sb.Z4
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                    C2200g5 c2200g6 = c2200g5;
                    C2193f5.d(iVar2, i10, f10, i11, c2200g6, (InterfaceC6988n) obj, iM, i13);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void e(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1896042861);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            long jH = C1872a.h(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35617D, c6994qI, 0);
            long jF = C1872a.f(c6994qI);
            String strS = O1.q.s(c6994qI, R.string.starting_download);
            O0.i iVarN = C2062f1.n(O0.i.a.f14365a, C2290t5.f20485a);
            c6994qI.P(1879088898);
            boolean zO = c6994qI.O(strS);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new C2186e5(strS, 0);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            Tb.c.a(p447w1.v.b(iVarN, false, (p308oi.l) objA), jH, jF, new X0.j(0, 0, ((O1.c) c6994qI.y(C5675o0.f67966h)).A1(C2290t5.f20489e), 0.0f, 30), 0.0f, 0, c6994qI, 4096);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2051c(i10, 1);
        }
    }
}
