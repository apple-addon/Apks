package p220k7;

import Ba.j0;
import E1.M;
import Ei.k0;
import O0.i;
import O1.h;
import O1.q;
import Rb.C1873b;
import Rb.C1874c;
import Sb.C2173d;
import Sb.U4;
import U0.d;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p268mh.C5525w;
import p308oi.a;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i {
    /* JADX WARN: Code duplicated, block: B:49:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    public static final void a(final d dVar, final a<Unit> onDismiss, final C5525w c5525w, final String message, O0.i iVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        O0.i iVar2;
        long jB;
        C1873b c1873bA;
        float f10;
        final O0.i iVar3;
        S0 s0A0;
        l.g(onDismiss, "onDismiss");
        l.g(message, "message");
        C6994q c6994qI = interfaceC6988n.i(823710825);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(dVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(onDismiss) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(c5525w) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c6994qI.O(message) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i13 = i11 & 16;
        if (i13 == 0) {
            if ((i10 & 24576) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((i12 & 9363) == 9362 || !c6994qI.j()) {
                if (i13 != 0) {
                    iVar2 = O0.i.a.f14365a;
                }
                String strS = q.s(c6994qI, R.string.tooltip_classical_title);
                jB = C2558y.f23310h;
                c1873bA = C1874c.a(c6994qI);
                if (c1873bA != null) {
                    if (c1873bA.f16991a) {
                        f10 = j0.f1145c;
                    } else {
                        f10 = j0.f1144b;
                    }
                    jB = C2558y.b(c1873bA.f16992b, f10);
                }
                C2173d.a(dVar, onDismiss, strS, message, iVar2, new U4(c5525w, jB), null, new h(k0.b(M.f(c6994qI, R.dimen.tooltip_image_width), M.f(c6994qI, R.dimen.tooltip_image_height))), p003a0.h.f28635a, c6994qI, (i12 & 14) | 12607488 | (i12 & 112) | (i12 & 7168) | ((i12 << 3) & 458752));
            } else {
                c6994qI.I();
            }
            iVar3 = iVar2;
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: k7.h
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        d dVar2 = dVar;
                        C5525w c5525w2 = c5525w;
                        i iVar4 = iVar3;
                        i.a(dVar2, onDismiss, c5525w2, message, iVar4, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 24576;
        iVar2 = iVar;
        if ((i12 & 9363) == 9362) {
            if (i13 != 0) {
                iVar2 = O0.i.a.f14365a;
            }
            String strS2 = q.s(c6994qI, R.string.tooltip_classical_title);
            jB = C2558y.f23310h;
            c1873bA = C1874c.a(c6994qI);
            if (c1873bA != null) {
                if (c1873bA.f16991a) {
                    f10 = j0.f1145c;
                } else {
                    f10 = j0.f1144b;
                }
                jB = C2558y.b(c1873bA.f16992b, f10);
            }
            C2173d.a(dVar, onDismiss, strS2, message, iVar2, new U4(c5525w, jB), null, new h(k0.b(M.f(c6994qI, R.dimen.tooltip_image_width), M.f(c6994qI, R.dimen.tooltip_image_height))), p003a0.h.f28635a, c6994qI, (i12 & 14) | 12607488 | (i12 & 112) | (i12 & 7168) | ((i12 << 3) & 458752));
        } else {
            if (i13 != 0) {
                iVar2 = O0.i.a.f14365a;
            }
            String strS3 = q.s(c6994qI, R.string.tooltip_classical_title);
            jB = C2558y.f23310h;
            c1873bA = C1874c.a(c6994qI);
            if (c1873bA != null) {
                if (c1873bA.f16991a) {
                    f10 = j0.f1145c;
                } else {
                    f10 = j0.f1144b;
                }
                jB = C2558y.b(c1873bA.f16992b, f10);
            }
            C2173d.a(dVar, onDismiss, strS3, message, iVar2, new U4(c5525w, jB), null, new h(k0.b(M.f(c6994qI, R.dimen.tooltip_image_width), M.f(c6994qI, R.dimen.tooltip_image_height))), p003a0.h.f28635a, c6994qI, (i12 & 14) | 12607488 | (i12 & 112) | (i12 & 7168) | ((i12 << 3) & 458752));
        }
        iVar3 = iVar2;
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: k7.h
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    d dVar2 = dVar;
                    C5525w c5525w2 = c5525w;
                    i iVar4 = iVar3;
                    i.a(dVar2, onDismiss, c5525w2, message, iVar4, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
