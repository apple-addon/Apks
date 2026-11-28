package Sb;

import S.C2047a1;
import S.C2057e;
import S.C2100x0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class P3 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i f19688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f19690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f19691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f19692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f19693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> f19694g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<Integer, List<? extends MediaEntity>, Unit> f19695h;

    /* JADX WARN: Multi-variable type inference failed */
    public P3(O0.i iVar, int i10, float f10, int i11, List<? extends MediaEntity> list, String str, p308oi.q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> qVar, p308oi.p<? super Integer, ? super List<? extends MediaEntity>, Unit> pVar) {
        this.f19688a = iVar;
        this.f19689b = i10;
        this.f19690c = f10;
        this.f19691d = i11;
        this.f19692e = list;
        this.f19693f = str;
        this.f19694g = qVar;
        this.f19695h = pVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        int i10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            int i11 = this.f19689b;
            O0.i iVarJ = S.O0.j(this.f19688a, 0.0f, i11 > 0 ? this.f19690c : 0, 0.0f, 0.0f, 13);
            C2057e.k kVar = C2057e.f18731a;
            C2047a1 c2047a1A = S.Y0.a(C2057e.g(((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35818c), O0.c.a.f14348j, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarJ, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar);
            } else {
                interfaceC6988n2.r();
            }
            p506z0.H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            p506z0.H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            p506z0.H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            interfaceC6988n2.P(1779745804);
            int i12 = 0;
            while (true) {
                int i13 = this.f19691d;
                if (i12 >= i13) {
                    break;
                }
                int i14 = (i13 * i11) + i12;
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                C2100x0 c2100x0 = new C2100x0(1.0f, true);
                List<MediaEntity> list = this.f19692e;
                if (i14 < list.size()) {
                    interfaceC6988n2.P(-662239038);
                    i10 = i12;
                    ((Zb.g) interfaceC6988n2.y(Rb.n.f17013h)).a(c2100x0, i14, list, W8.d.Stacked, i11 > 0, this.f19693f, this.f19694g, this.f19695h, false, interfaceC6988n2, 100666368);
                    interfaceC6988n2.J();
                } else {
                    i10 = i12;
                    interfaceC6988n2.P(-661585899);
                    E1.M.c(c2100x0, interfaceC6988n2);
                    interfaceC6988n2.J();
                }
                i12 = i10 + 1;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
