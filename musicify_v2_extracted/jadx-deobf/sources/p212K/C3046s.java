package p212K;

import android.graphics.Matrix;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p170I.C2044B0;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p358R1.C4926e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: K.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3046s {
    /* JADX INFO: renamed from: a */
    public static final void m4871a(InterfaceC4280i interfaceC4280i, final boolean z10, final InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final InterfaceC4280i interfaceC4280i2;
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(217541314);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i13 = i11 | 48;
        if ((i10 & C13449BR.showDescription) == 0) {
            i13 = i11 | C13449BR.hideTitle;
        }
        int i14 = i13 | 3072;
        if ((i10 & 24576) == 0) {
            i14 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 16384 : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if (c25613qMo31819i.mo31829s(i14 & 1, (i14 & 9363) != 9362)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                i12 = i14 & (-897);
                z10 = true;
            } else {
                c25613qMo31819i.mo31803I();
                i12 = i14 & (-897);
            }
            c25613qMo31819i.m31918Z();
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                C25549S c25549s = C25555V.f87862a;
                objMo31795A = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new TextureViewSurfaceTextureListenerC3028m(interfaceC4052G);
                new Matrix();
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            TextureViewSurfaceTextureListenerC3028m textureViewSurfaceTextureListenerC3028m = (TextureViewSurfaceTextureListenerC3028m) objMo31795A2;
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C3034o(0);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A3;
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (objMo31795A4 == c26305a) {
                objMo31795A4 = new C3037p(0);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            InterfaceC21233l interfaceC21233l3 = (InterfaceC21233l) objMo31795A4;
            boolean zMo31816f = ((i12 & 112) == 32) | ((57344 & i12) == 16384) | c25613qMo31819i.mo31816f(0L) | c25613qMo31819i.mo31797C(textureViewSurfaceTextureListenerC3028m) | c25613qMo31819i.mo31797C(null);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31816f || objMo31795A5 == c26305a) {
                objMo31795A5 = new C3040q(textureViewSurfaceTextureListenerC3028m, interfaceC21233l, z10);
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            interfaceC4280i2 = interfaceC4280i;
            C4926e.m7170a(interfaceC21233l2, interfaceC4280i2, interfaceC21233l3, null, (InterfaceC21233l) objMo31795A5, c25613qMo31819i, ((i12 << 3) & 112) | C13449BR.showMoreOptionsButton, 8);
        } else {
            interfaceC4280i2 = interfaceC4280i;
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: K.r
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    boolean z11 = z10;
                    InterfaceC21233l interfaceC21233l4 = interfaceC21233l;
                    C3046s.m4871a(interfaceC4280i2, z11, interfaceC21233l4, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
