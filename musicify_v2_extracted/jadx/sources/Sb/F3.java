package Sb;

import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2100x0;
import U.InterfaceC2404d;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F3 implements p308oi.r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f19475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O0.i f19476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O0.i f19477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f19478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> f19479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<Integer, List<? extends MediaEntity>, Unit> f19480g;

    /* JADX WARN: Multi-variable type inference failed */
    public F3(int i10, List<? extends MediaEntity> list, O0.i iVar, O0.i iVar2, String str, p308oi.q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> qVar, p308oi.p<? super Integer, ? super List<? extends MediaEntity>, Unit> pVar) {
        this.f19474a = i10;
        this.f19475b = list;
        this.f19476c = iVar;
        this.f19477d = iVar2;
        this.f19478e = str;
        this.f19479f = qVar;
        this.f19480g = pVar;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        boolean z10;
        int i10;
        int i11;
        boolean z11 = true;
        InterfaceC2404d items = interfaceC2404d;
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        kotlin.jvm.internal.l.g(items, "$this$items");
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & BR.footerAction) == 144 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(582272025);
            O0.i.a aVar = O0.i.a.f14365a;
            if (iIntValue > 0) {
                E1.M.c(C2062f1.f(aVar, ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35823h), interfaceC6988n2);
            }
            interfaceC6988n2.J();
            int i12 = this.f19474a;
            int i13 = iIntValue * i12;
            int iMin = Math.min((i13 + i12) - 1, p042bi.o.s(this.f19475b));
            C2057e.k kVar = C2057e.f18731a;
            int i14 = 0;
            C2047a1 c2047a1A = S.Y0.a(C2057e.g(((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35818c), O0.c.a.f14348j, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(this.f19476c, interfaceC6988n2);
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
            p506z0.H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            p506z0.H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            p506z0.H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            interfaceC6988n2.P(-1893009796);
            float f10 = 1.0f;
            if (i13 <= iMin) {
                int i15 = i13;
                while (true) {
                    Zb.g gVar = (Zb.g) interfaceC6988n2.y(Rb.n.f17013h);
                    O0.i iVar = this.f19477d;
                    if (f10 <= 0.0d) {
                        T.a.a("invalid weight; must be greater than zero");
                    }
                    i11 = i14;
                    z10 = z11;
                    i10 = iMin;
                    gVar.a(iVar.d1(new C2100x0(f10 > Float.MAX_VALUE ? Float.MAX_VALUE : f10, z11)), i15, this.f19475b, W8.d.Stacked, false, this.f19478e, this.f19479f, this.f19480g, false, interfaceC6988n2, 100690944);
                    if (i15 == i10) {
                        break;
                    }
                    i15++;
                    iMin = i10;
                    i14 = i11;
                    z11 = z10 ? 1 : 0;
                    f10 = 1.0f;
                }
            } else {
                z10 = true;
                i10 = iMin;
                i11 = 0;
            }
            interfaceC6988n2.J();
            int i16 = i12 - ((i10 - i13) + 1);
            interfaceC6988n2.P(-1892987010);
            int i17 = i11;
            while (i17 < i16) {
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                boolean z12 = z10;
                E1.M.c(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, z12), interfaceC6988n2);
                i17 += z12 ? 1 : 0;
                z10 = z12 ? 1 : 0;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
