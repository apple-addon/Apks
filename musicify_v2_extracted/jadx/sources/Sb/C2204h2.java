package Sb;

import K.C1565w;
import S.C2062f1;
import S.C2076l;
import U.InterfaceC2404d;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2204h2 implements p308oi.r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.settings2.model.b.a f20187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O2.e f20188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p202ja.E0 f20189c;

    public C2204h2(com.apple.android.music.settings2.model.b.a aVar, O2.e eVar, p202ja.E0 e10) {
        this.f20187a = aVar;
        this.f20188b = eVar;
        this.f20189c = e10;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        V0.f0 f0VarB;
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
            boolean z10 = iIntValue == 0;
            com.apple.android.music.settings2.model.b.a aVar = this.f20187a;
            boolean z11 = iIntValue == aVar.f49937c.size() - 1;
            float f10 = E1.M.f(interfaceC6988n2, R.dimen.settings_list_item_horizontal_padding);
            O0.i.a aVar2 = O0.i.a.f14365a;
            interfaceC6988n2.P(1416992204);
            boolean z12 = z10 && z11;
            float f11 = E1.M.f(interfaceC6988n2, R.dimen.corner_radius_xl);
            V0.a0.a aVar3 = V0.a0.f23213a;
            if (z12) {
                f0VarB = p003a0.h.a(f11);
            } else if (z10) {
                f0VarB = p003a0.h.b(f11, f11, 0.0f, 0.0f, 12);
            } else {
                f0VarB = z11 ? p003a0.h.b(0.0f, 0.0f, f11, f11, 3) : aVar3;
            }
            interfaceC6988n2.J();
            O0.i iVarF = Kf.f.f(aVar2, f0VarB);
            p506z0.E1 e10 = Rb.n.f17009d;
            O0.i iVarB = C1565w.b(iVarF, ((p036bc.a) interfaceC6988n2.y(e10)).f35659q, aVar3);
            List<com.apple.android.music.settings2.model.b.AbstractC0601b> list = aVar.f49937c;
            C2273r2.a(list.get(iIntValue), this.f20188b, this.f20189c, iVarB, interfaceC6988n2, 0, 0);
            if (!z11 && aVar.f49939e && list.get(iIntValue).b()) {
                float f12 = E1.M.f(interfaceC6988n2, R.dimen.horizontal_divider_thickness);
                O0.i iVarF2 = C2062f1.f(aVar2, f12);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                p506z0.J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC = O0.h.c(iVarF2, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    Nj.K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar4);
                } else {
                    interfaceC6988n2.r();
                }
                p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                p506z0.H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                p506z0.H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                p446w0.C1.a(null, f12, ((p036bc.a) interfaceC6988n2.y(e10)).f35659q, interfaceC6988n2, 0, 1);
                p446w0.C1.a(S.O0.j(aVar2, f10, 0.0f, aVar.f49940f, 0.0f, 10), f12, ((p036bc.a) interfaceC6988n2.y(e10)).f35620G, interfaceC6988n2, 0, 0);
                interfaceC6988n2.u();
            }
        }
        return Unit.f62964a;
    }
}
