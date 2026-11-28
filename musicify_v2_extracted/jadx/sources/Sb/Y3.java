package Sb;

import S.C2062f1;
import S.C2076l;
import S.C2086q;
import com.apple.android.music.R;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Y3 implements p308oi.q<String, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f19969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f19970b;

    public Y3(long j10, float f10) {
        this.f19969a = f10;
        this.f19970b = j10;
    }

    @Override // p308oi.q
    public final Unit invoke(String str, InterfaceC6988n interfaceC6988n, Integer num) {
        String it = str;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(it, "it");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarC = C2062f1.c(aVar, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC2 = O0.h.c(iVarC, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            p506z0.H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            p506z0.H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            p446w0.R1.c(p411u1.f.b(R.drawable.ic_chevron_bold_asset_composable, interfaceC6988n2, 54), null, S.D0.c(C2086q.f18836a.a(C2062f1.n(aVar, p411u1.f.b(R.drawable.ic_chevron_bold_asset_composable, interfaceC6988n2, 54).f34823c * this.f19969a), O0.c.a.f14345g), 0.0f, C2157a4.f20041c, 1), this.f19970b, interfaceC6988n2, 48, 0);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
