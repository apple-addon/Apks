package Sb;

import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import V0.C2541g;
import android.graphics.drawable.Drawable;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M2 {
    public static final void a(final Drawable appDrawable, final float f10, final String str, final p308oi.a<Unit> onClicked, InterfaceC6988n interfaceC6988n, final int i10) {
        kotlin.jvm.internal.l.g(appDrawable, "appDrawable");
        kotlin.jvm.internal.l.g(onClicked, "onClicked");
        C6994q c6994qI = interfaceC6988n.i(300233);
        int i11 = i10 | (c6994qI.C(appDrawable) ? 4 : 2) | (c6994qI.d(f10) ? 32 : 16) | (c6994qI.O(str) ? 256 : 128) | (c6994qI.C(onClicked) ? 2048 : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarS = C2062f1.s(aVar, f10);
            c6994qI.P(1128082587);
            boolean z10 = (i11 & 7168) == 2048;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new Ck.e0(onClicked, 3);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarC = K.U.c(iVarS, false, null, null, (p308oi.a) objA, 15);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14351n, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarC, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            K.A0.c(new C2541g(p292o2.b.b(appDrawable, 0, 0, 7)), null, S.O0.j(aVar, 0.0f, C2274r3.f20438a, 0.0f, C2274r3.f20439b, 5), null, c6994qI, BR.textColorOverride, BR.isProfileEditMode);
            p446w0.S5.b(str, null, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 2, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35689B.d(c6994qI), c6994qI, (i11 >> 6) & 14, 196608, 97274);
            c6994qI = c6994qI;
            c6994qI.Y(true);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(appDrawable, f10, str, onClicked, i10) { // from class: Sb.L2

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Drawable f19613a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ float f19614b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f19615c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f19616d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    String str2 = this.f19615c;
                    p308oi.a aVar3 = this.f19616d;
                    M2.a(this.f19613a, this.f19614b, str2, aVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
