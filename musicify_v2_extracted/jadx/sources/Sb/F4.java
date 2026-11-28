package Sb;

import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F4 implements p308oi.r<X.K, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f19482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f19483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> f19484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<Integer, List<? extends MediaEntity>, Unit> f19485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f19486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f19487g;

    /* JADX WARN: Multi-variable type inference failed */
    public F4(int i10, List<? extends MediaEntity> list, String str, p308oi.q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> qVar, p308oi.p<? super Integer, ? super List<? extends MediaEntity>, Unit> pVar, boolean z10, float f10) {
        this.f19481a = i10;
        this.f19482b = list;
        this.f19483c = str;
        this.f19484d = qVar;
        this.f19485e = pVar;
        this.f19486f = z10;
        this.f19487g = f10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.r
    public final Unit invoke(X.K k10, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        X.K HorizontalPager = k10;
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        kotlin.jvm.internal.l.g(HorizontalPager, "$this$HorizontalPager");
        O0.i iVar = O0.i.a.f14365a;
        int i10 = this.f19481a;
        if (i10 > 1) {
            interfaceC6988n2.P(1930770026);
            int i11 = iIntValue * i10;
            int iS = (i10 + i11) - 1;
            List<MediaEntity> list = this.f19482b;
            if (iS > p042bi.o.s(list)) {
                iS = p042bi.o.s(list);
            }
            if (i11 <= iS) {
                int i12 = 0;
                C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                p506z0.J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC = O0.h.c(iVar, interfaceC6988n2);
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
                p506z0.H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                p506z0.H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                p506z0.H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                interfaceC6988n2.P(1763917948);
                if (i11 <= iS) {
                    int i13 = i11;
                    while (true) {
                        InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
                        int i14 = i12;
                        ((Zb.g) interfaceC6988n2.y(Rb.n.f17013h)).a(iVar, i13, this.f19482b, W8.d.Swiping, i13 > i11 ? 1 : i12, this.f19483c, this.f19484d, this.f19485e, this.f19486f, interfaceC6988n3, 3078);
                        interfaceC6988n2 = interfaceC6988n3;
                        interfaceC6988n2.P(1763941726);
                        if (i13 < iS) {
                            float f10 = this.f19487g;
                            if (O1.f.a(f10, i14) > 0) {
                                E1.M.c(C2062f1.f(iVar, f10), interfaceC6988n2);
                            }
                        }
                        interfaceC6988n2.J();
                        if (i13 == iS) {
                            break;
                        }
                        i13++;
                        i12 = i14;
                    }
                }
                interfaceC6988n2.J();
                interfaceC6988n2.u();
            }
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.P(1932275541);
            ((Zb.g) interfaceC6988n2.y(Rb.n.f17013h)).a(iVar, iIntValue, this.f19482b, W8.d.Swiping, false, this.f19483c, this.f19484d, this.f19485e, this.f19486f, interfaceC6988n2, (iIntValue2 & 112) | 27654);
            interfaceC6988n2.J();
        }
        return Unit.f62964a;
    }
}
