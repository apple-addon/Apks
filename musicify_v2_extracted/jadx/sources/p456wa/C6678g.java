package p456wa;

import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.C2057e;
import S.C2062f1;
import S.C2086q;
import S.C2099x;
import S.C2103z;
import S.O0;
import Sb.C2240m3;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.replayinapp.q;
import kotlin.Unit;
import p036bc.a;
import p036bc.g;
import p036bc.l;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p507z1.C7015c;
import p507z1.C7026n;
import p507z1.X;

/* JADX INFO: renamed from: wa.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6678g implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f82072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f82073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p<String, String, Unit> f82074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f82075d;

    public C6678g(String str, String str2, p pVar, String str3) {
        this.f82072a = str;
        this.f82073b = str2;
        this.f82074c = pVar;
        this.f82075d = str3;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        String str;
        i.a aVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            C2086q c2086q = C2086q.f18836a;
            i.a aVar2 = i.a.f14365a;
            i iVarA = c2086q.a(aVar2, c.a.f14343e);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14351n, interfaceC6988n2, 48);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = h.c(iVarA, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar3);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            interfaceC6988n2.P(455220029);
            String str2 = this.f82072a;
            if (str2 != null) {
                i iVarS = C2062f1.s(aVar2, ((l) interfaceC6988n2.y(n.f17008c)).f35825j);
                int i10 = C7015c.f86345e;
                C7015c c7015cA = C7026n.a(q.c(str2, interfaceC6988n2), null, 6);
                X xD = ((g) interfaceC6988n2.y(n.f17010e)).f35699b.d(interfaceC6988n2);
                long j10 = ((a) interfaceC6988n2.y(n.f17009d)).f35667z;
                float f10 = C6682i.f82081a;
                aVar = aVar2;
                str = str2;
                S5.c(c7015cA, iVarS, C2558y.b(j10, 0.7f), 0L, 0L, new K1.h(3), 0L, 0, false, 0, 0, null, null, xD, interfaceC6988n2, 0, 0, 261112);
                interfaceC6988n2 = interfaceC6988n2;
            } else {
                str = str2;
                aVar = aVar2;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.P(455239414);
            String str3 = this.f82073b;
            if (str3 != null) {
                i iVarJ = O0.j(aVar, 0.0f, C6682i.f82082b, 0.0f, 0.0f, 13);
                long jB = C2558y.b(((a) interfaceC6988n2.y(n.f17009d)).f35640a, 0.2f);
                interfaceC6988n2.P(455252828);
                final p<String, String, Unit> pVar = this.f82074c;
                boolean zO = interfaceC6988n2.O(pVar);
                final String str4 = this.f82075d;
                final String str5 = str;
                boolean zO2 = zO | interfaceC6988n2.O(str4) | interfaceC6988n2.O(str5);
                Object objA = interfaceC6988n2.A();
                if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new p308oi.a() { // from class: wa.f
                        @Override // p308oi.a
                        public final Object invoke() {
                            pVar.invoke(str4, str5);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                C2240m3.a(iVarJ, str3, R.drawable.button_icon_play_no_horizontal_padding, jB, (p308oi.a) objA, interfaceC6988n2, BR.showMoreOptionsButton);
            }
            InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
            interfaceC6988n3.J();
            interfaceC6988n3.u();
        }
        return Unit.f62964a;
    }
}
