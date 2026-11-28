package p221k8;

import F7.C1123b;
import O0.i;
import Rb.n;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.f;
import p036bc.g;
import p308oi.p;
import p446w0.C6443l0;
import p446w0.G1;
import p446w0.S5;
import p446w0.V3;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: k8.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5230u0 {

    /* JADX INFO: renamed from: k8.u0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f62531a;

        public a(String str) {
            this.f62531a = str;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                S5.b(this.f62531a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) interfaceC6988n2.y(n.f17010e)).f35717u.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131070);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:56:0x012c  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    public static final void a(final String label, final boolean z10, final p308oi.a<Unit> onClick, i iVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        i iVar2;
        boolean z11;
        Object objA;
        C6994q c6994q;
        final i iVar3;
        S0 s0A0;
        l.g(label, "label");
        l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(-1232350434);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(label) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.c(z10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(onClick) ? 256 : 128;
        }
        int i13 = i11 & 8;
        if (i13 == 0) {
            if ((i10 & 3072) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i12 & 1171) == 1170 || !c6994qI.j()) {
                if (i13 != 0) {
                    iVar2 = i.a.f14365a;
                }
                float f10 = G1.f78194a;
                E1 e10 = n.f17009d;
                i iVar4 = iVar2;
                V3 v3A = G1.a(((p036bc.a) c6994qI.y(e10)).f35666y, ((p036bc.a) c6994qI.y(e10)).f35667z, 0L, ((p036bc.a) c6994qI.y(e10)).f35623J, ((p036bc.a) c6994qI.y(e10)).l, ((p036bc.a) c6994qI.y(e10)).f35623J, c6994qI, 2428);
                p003a0.g gVar = ((f) c6994qI.y(n.f17011f)).f35686k;
                i iVarB = ExtensionsKt.b(iVar4, "concert_hub_filter_bottom_sheet_chip", c6994qI);
                c6994qI.P(-1928904821);
                if ((i12 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objA = c6994qI.A();
                if (z11 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C1123b(onClick, 6);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                c6994q = c6994qI;
                C6443l0.b(z10, (p308oi.a) objA, H0.i.c(523002129, true, new a(label), c6994qI), iVarB, false, null, gVar, v3A, null, null, c6994q, ((i12 >> 3) & 14) | BR.showDescription, 3696);
                iVar3 = iVar4;
            } else {
                c6994qI.I();
                c6994q = c6994qI;
                iVar3 = iVar2;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: k8.t0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        i iVar5 = iVar3;
                        C5230u0.a(label, z10, onClick, iVar5, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 3072;
        iVar2 = iVar;
        if ((i12 & 1171) == 1170) {
            if (i13 != 0) {
                iVar2 = i.a.f14365a;
            }
            float f11 = G1.f78194a;
            E1 e11 = n.f17009d;
            i iVar5 = iVar2;
            V3 v3A2 = G1.a(((p036bc.a) c6994qI.y(e11)).f35666y, ((p036bc.a) c6994qI.y(e11)).f35667z, 0L, ((p036bc.a) c6994qI.y(e11)).f35623J, ((p036bc.a) c6994qI.y(e11)).l, ((p036bc.a) c6994qI.y(e11)).f35623J, c6994qI, 2428);
            p003a0.g gVar2 = ((f) c6994qI.y(n.f17011f)).f35686k;
            i iVarB2 = ExtensionsKt.b(iVar5, "concert_hub_filter_bottom_sheet_chip", c6994qI);
            c6994qI.P(-1928904821);
            if ((i12 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            objA = c6994qI.A();
            if (z11) {
                objA = new C1123b(onClick, 6);
                c6994qI.t(objA);
            } else {
                objA = new C1123b(onClick, 6);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            C6443l0.b(z10, (p308oi.a) objA, H0.i.c(523002129, true, new a(label), c6994qI), iVarB2, false, null, gVar2, v3A2, null, null, c6994q, ((i12 >> 3) & 14) | BR.showDescription, 3696);
            iVar3 = iVar5;
        } else {
            if (i13 != 0) {
                iVar2 = i.a.f14365a;
            }
            float f12 = G1.f78194a;
            E1 e12 = n.f17009d;
            i iVar6 = iVar2;
            V3 v3A3 = G1.a(((p036bc.a) c6994qI.y(e12)).f35666y, ((p036bc.a) c6994qI.y(e12)).f35667z, 0L, ((p036bc.a) c6994qI.y(e12)).f35623J, ((p036bc.a) c6994qI.y(e12)).l, ((p036bc.a) c6994qI.y(e12)).f35623J, c6994qI, 2428);
            p003a0.g gVar3 = ((f) c6994qI.y(n.f17011f)).f35686k;
            i iVarB3 = ExtensionsKt.b(iVar6, "concert_hub_filter_bottom_sheet_chip", c6994qI);
            c6994qI.P(-1928904821);
            if ((i12 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            objA = c6994qI.A();
            if (z11) {
                objA = new C1123b(onClick, 6);
                c6994qI.t(objA);
            } else {
                objA = new C1123b(onClick, 6);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            C6443l0.b(z10, (p308oi.a) objA, H0.i.c(523002129, true, new a(label), c6994qI), iVarB3, false, null, gVar3, v3A3, null, null, c6994q, ((i12 >> 3) & 14) | BR.showDescription, 3696);
            iVar3 = iVar6;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: k8.t0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    i iVar7 = iVar3;
                    C5230u0.a(label, z10, onClick, iVar7, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
