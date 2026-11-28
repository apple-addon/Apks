package p446w0;

import F9.f;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.C2076l;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.utils.C4153i;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.a;
import p036bc.g;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M3 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f78383b;

    public /* synthetic */ M3(Object obj, int i10) {
        this.f78382a = i10;
        this.f78383b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f78382a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    i.a aVar = i.a.f14365a;
                    InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
                    int iK = interfaceC6988n.K();
                    J0 j0Q = interfaceC6988n.q();
                    i iVarC = h.c(aVar, interfaceC6988n);
                    InterfaceC5563g.f66765I.getClass();
                    E.a aVar2 = InterfaceC5563g.a.f66767b;
                    if (interfaceC6988n.k() == null) {
                        K.g();
                        throw null;
                    }
                    interfaceC6988n.G();
                    if (interfaceC6988n.g()) {
                        interfaceC6988n.H(aVar2);
                    } else {
                        interfaceC6988n.r();
                    }
                    H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n);
                    H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
                    InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                    if (interfaceC6988n.g() || !l.c(interfaceC6988n.A(), Integer.valueOf(iK))) {
                        f.d(iK, interfaceC6988n, iK, bVar);
                    }
                    H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
                    ((H0.h) this.f78383b).invoke(interfaceC6988n, 0);
                    interfaceC6988n.u();
                } else {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            default:
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC6988n2.j()) {
                    interfaceC6988n2.I();
                } else {
                    MediaEntity mediaEntity = (MediaEntity) this.f78383b;
                    Attributes attributes = mediaEntity.getAttributes();
                    String strP = null;
                    Integer year = attributes != null ? attributes.getYear() : null;
                    Attributes attributes2 = mediaEntity.getAttributes();
                    if (l.c(attributes2 != null ? attributes2.getPeriod() : null, "all-time")) {
                        strP = mediaEntity.getTitle();
                    } else if (year != null) {
                        strP = C4153i.p(year.intValue());
                    }
                    String str = strP;
                    if (str != null) {
                        S5.b(str, null, ((a) interfaceC6988n2.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) interfaceC6988n2.y(n.f17010e)).l.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131066);
                    }
                }
                return Unit.f62964a;
        }
    }
}
