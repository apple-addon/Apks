package Sb;

import S.C2062f1;
import android.graphics.drawable.ColorDrawable;
import com.apple.android.music.R;
import p252m1.InterfaceC5453k;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2162b2 {
    public static final void a(Sa.M artwork, O0.i iVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        O0.i iVar2;
        kotlin.jvm.internal.l.g(artwork, "artwork");
        C6994q c6994qI = interfaceC6988n.i(-407759444);
        if ((((c6994qI.O(artwork) ? 4 : 2) | i10 | 48) & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
            iVar2 = iVar;
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            float f10 = E1.M.f(c6994qI, R.dimen.small_list_image_height);
            float f11 = 1.0f;
            boolean z10 = artwork.f19220c;
            if (!z10) {
                float f12 = artwork.f19219b;
                if (f12 > 0.0f) {
                    f11 = f12;
                }
            }
            O1.c cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(cVar.A1(f10 * f11))) << 32) | (((long) Float.floatToRawIntBits(cVar.A1(f10))) & 4294967295L);
            int iL = F3.m.L(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x);
            c6994qI.P(-951257608);
            boolean zE = c6994qI.e(iL);
            Object objA = c6994qI.A();
            if (zE || objA == InterfaceC6988n.a.f86081a) {
                objA = new ColorDrawable(iL);
                c6994qI.t(objA);
            }
            ColorDrawable colorDrawable = (ColorDrawable) objA;
            c6994qI.Y(false);
            O0.i iVarA = S.J0.a(C2062f1.f(aVar, f10), f11, false);
            c6994qI.P(-951250684);
            p003a0.g gVar = z10 ? p003a0.h.f28635a : ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35680e;
            c6994qI.Y(false);
            c6994q = c6994qI;
            iVar2 = aVar;
            F0.a(Kf.f.f(iVarA, gVar), f11, artwork.f19218a, p199j7.a.SPECIFIC_RECTANGLE.a(), null, InterfaceC5453k.a.f64979a, colorDrawable, null, 0, null, null, new U0.f(jFloatToRawIntBits), null, c6994q, 196608, 0, 6032);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2155a2(i10, 0, artwork, iVar2);
        }
    }
}
