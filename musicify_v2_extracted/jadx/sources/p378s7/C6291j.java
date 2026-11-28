package p378s7;

import Ck.e0;
import K.U;
import Nj.K;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import S.C2062f1;
import S.C2076l;
import com.apple.android.music.R;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p446w0.R1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: renamed from: s7.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6291j implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f75379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f75380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l<String, Unit> f75381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f75382d;

    /* JADX WARN: Multi-variable type inference failed */
    public C6291j(String str, boolean z10, l<? super String, Unit> lVar, long j10) {
        this.f75379a = str;
        this.f75380b = z10;
        this.f75381c = lVar;
        this.f75382d = j10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else if (this.f75379a.length() > 0) {
            e eVar = c.a.f14343e;
            i iVarC = i.a.f14365a;
            if (this.f75380b) {
                iVarC = C2062f1.c(iVarC, 1.0f);
            }
            i iVar = iVarC;
            interfaceC6988n2.P(805593474);
            l<String, Unit> lVar = this.f75381c;
            boolean zO = interfaceC6988n2.O(lVar);
            Object objA = interfaceC6988n2.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new e0(lVar, 13);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            i iVarC2 = U.c(iVar, false, null, null, (a) objA, 15);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            i iVarC3 = h.c(iVarC2, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC3, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            R1.b(p411u1.c.a(R.drawable.upsell_close_btn, interfaceC6988n2, 6), null, null, this.f75382d, interfaceC6988n2, 56, 4);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
