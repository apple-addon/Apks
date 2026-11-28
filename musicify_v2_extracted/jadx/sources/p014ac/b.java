package p014ac;

import O0.i;
import Rb.n;
import S.InterfaceC2050b1;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.g;
import p308oi.p;
import p308oi.q;
import p446w0.L;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f28971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f28972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ X f28973c;

        public a(String str, long j10, X x10) {
            this.f28971a = str;
            this.f28972b = j10;
            this.f28973c = x10;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2050b1 TextButton = interfaceC2050b1;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(TextButton, "$this$TextButton");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                S5.b(this.f28971a, null, this.f28972b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, this.f28973c, interfaceC6988n2, 0, 0, 131066);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    /* JADX WARN: Code duplicated, block: B:45:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x009c  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public static final void a(final String text, final p308oi.a<Unit> onClick, i iVar, long j10, X x10, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        i iVar2;
        int i12;
        long j11;
        int i13;
        final i iVar3;
        long j12;
        long j13;
        int i14;
        X xD;
        final X x11;
        final long j14;
        S0 s0A0;
        l.g(text, "text");
        l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(-1897159209);
        int i15 = i10 | (c6994qI.O(text) ? 4 : 2);
        if ((i10 & 48) == 0) {
            i15 |= c6994qI.C(onClick) ? 32 : 16;
        }
        int i16 = i11 & 4;
        if (i16 != 0) {
            i12 = i15 | BR.showDescription;
            iVar2 = iVar;
        } else {
            iVar2 = iVar;
            i12 = i15 | (c6994qI.O(iVar2) ? 256 : 128);
        }
        if ((i11 & 8) == 0) {
            j11 = j10;
            int i17 = c6994qI.f(j11) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            i13 = i12 | i17 | C.ROLE_FLAG_EASY_TO_READ;
            if ((i13 & 9363) == 9362 || !c6994qI.j()) {
                c6994qI.z0();
                if ((i10 & 1) != 0 || c6994qI.g0()) {
                    if (i16 != 0) {
                        iVar3 = i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if ((i11 & 8) != 0) {
                        j12 = ((p036bc.a) c6994qI.y(n.f17009d)).f35623J;
                        i13 &= -7169;
                    } else {
                        j12 = j11;
                    }
                    j13 = j12;
                    i14 = i13 & (-57345);
                    xD = ((g) c6994qI.y(n.f17010e)).f35716t.d(c6994qI);
                } else {
                    c6994qI.I();
                    if ((i11 & 8) != 0) {
                        i13 &= -7169;
                    }
                    iVar3 = iVar2;
                    j13 = j11;
                    i14 = i13 & (-57345);
                    xD = x10;
                }
                c6994qI.Z();
                int i18 = i14 >> 3;
                L.c(onClick, iVar3, false, null, null, null, H0.i.c(-372311238, true, new a(text, j13, xD), c6994qI), c6994qI, (i18 & 14) | C.ENCODING_PCM_32BIT | (i18 & 112), 508);
                x11 = xD;
                j14 = j13;
            } else {
                c6994qI.I();
                iVar3 = iVar2;
                j14 = j11;
                x11 = x10;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: ac.a
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        X x12 = x11;
                        b.a(text, onClick, iVar3, j14, x12, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        j11 = j10;
        i13 = i12 | i17 | C.ROLE_FLAG_EASY_TO_READ;
        if ((i13 & 9363) == 9362) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i16 != 0) {
                    iVar3 = i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if ((i11 & 8) != 0) {
                    j12 = ((p036bc.a) c6994qI.y(n.f17009d)).f35623J;
                    i13 &= -7169;
                } else {
                    j12 = j11;
                }
                j13 = j12;
                i14 = i13 & (-57345);
                xD = ((g) c6994qI.y(n.f17010e)).f35716t.d(c6994qI);
            } else {
                if (i16 != 0) {
                    iVar3 = i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if ((i11 & 8) != 0) {
                    j12 = ((p036bc.a) c6994qI.y(n.f17009d)).f35623J;
                    i13 &= -7169;
                } else {
                    j12 = j11;
                }
                j13 = j12;
                i14 = i13 & (-57345);
                xD = ((g) c6994qI.y(n.f17010e)).f35716t.d(c6994qI);
            }
            c6994qI.Z();
            int i19 = i14 >> 3;
            L.c(onClick, iVar3, false, null, null, null, H0.i.c(-372311238, true, new a(text, j13, xD), c6994qI), c6994qI, (i19 & 14) | C.ENCODING_PCM_32BIT | (i19 & 112), 508);
            x11 = xD;
            j14 = j13;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i16 != 0) {
                    iVar3 = i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if ((i11 & 8) != 0) {
                    j12 = ((p036bc.a) c6994qI.y(n.f17009d)).f35623J;
                    i13 &= -7169;
                } else {
                    j12 = j11;
                }
                j13 = j12;
                i14 = i13 & (-57345);
                xD = ((g) c6994qI.y(n.f17010e)).f35716t.d(c6994qI);
            } else {
                if (i16 != 0) {
                    iVar3 = i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if ((i11 & 8) != 0) {
                    j12 = ((p036bc.a) c6994qI.y(n.f17009d)).f35623J;
                    i13 &= -7169;
                } else {
                    j12 = j11;
                }
                j13 = j12;
                i14 = i13 & (-57345);
                xD = ((g) c6994qI.y(n.f17010e)).f35716t.d(c6994qI);
            }
            c6994qI.Z();
            int i110 = i14 >> 3;
            L.c(onClick, iVar3, false, null, null, null, H0.i.c(-372311238, true, new a(text, j13, xD), c6994qI), c6994qI, (i110 & 14) | C.ENCODING_PCM_32BIT | (i110 & 112), 508);
            x11 = xD;
            j14 = j13;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: ac.a
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    X x12 = x11;
                    b.a(text, onClick, iVar3, j14, x12, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
