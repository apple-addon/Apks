package K;

import android.graphics.Matrix;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: K.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1557s {
    public static final void a(O0.i iVar, final boolean z10, final p308oi.l lVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final O0.i iVar2;
        int i12;
        C6994q c6994qI = interfaceC6988n.i(217541314);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i13 = i11 | 48;
        if ((i10 & BR.showDescription) == 0) {
            i13 = i11 | BR.hideTitle;
        }
        int i14 = i13 | 3072;
        if ((i10 & 24576) == 0) {
            i14 |= c6994qI.C(lVar) ? 16384 : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if (c6994qI.s(i14 & 1, (i14 & 9363) != 9362)) {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                i12 = i14 & (-897);
                z10 = true;
            } else {
                c6994qI.I();
                i12 = i14 & (-897);
            }
            c6994qI.Z();
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                p506z0.S s10 = p506z0.V.f85954a;
                objA = I.B0.f(c6994qI.p(), c6994qI);
            }
            Nj.G g10 = (Nj.G) objA;
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new TextureViewSurfaceTextureListenerC1546m(g10);
                new Matrix();
                c6994qI.t(objA2);
            }
            TextureViewSurfaceTextureListenerC1546m textureViewSurfaceTextureListenerC1546m = (TextureViewSurfaceTextureListenerC1546m) objA2;
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = new C1550o(0);
                c6994qI.t(objA3);
            }
            p308oi.l lVar2 = (p308oi.l) objA3;
            Object objA4 = c6994qI.A();
            if (objA4 == c0912a) {
                objA4 = new C1552p(0);
                c6994qI.t(objA4);
            }
            p308oi.l lVar3 = (p308oi.l) objA4;
            boolean zF = ((i12 & 112) == 32) | ((57344 & i12) == 16384) | c6994qI.f(0L) | c6994qI.C(textureViewSurfaceTextureListenerC1546m) | c6994qI.C(null);
            Object objA5 = c6994qI.A();
            if (zF || objA5 == c0912a) {
                objA5 = new C1554q(textureViewSurfaceTextureListenerC1546m, lVar, z10);
                c6994qI.t(objA5);
            }
            iVar2 = iVar;
            R1.e.a(lVar2, iVar2, lVar3, null, (p308oi.l) objA5, c6994qI, ((i12 << 3) & 112) | BR.showMoreOptionsButton, 8);
        } else {
            iVar2 = iVar;
            c6994qI.I();
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: K.r
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    boolean z11 = z10;
                    p308oi.l lVar4 = lVar;
                    C1557s.a(iVar2, z11, lVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
