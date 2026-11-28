package p378s7;

import E1.M;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.O0;
import S.Y0;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p025b1.d;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.q;
import p411u1.f;
import p446w0.R1;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements q<i, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f75432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f75433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f75434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f75435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f75436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ X f75437f;

    public s(float f10, String str, long j10, float f11, String str2, X x10) {
        this.f75432a = f10;
        this.f75433b = str;
        this.f75434c = j10;
        this.f75435d = f11;
        this.f75436e = str2;
        this.f75437f = x10;
    }

    @Override // p308oi.q
    public final Unit invoke(i iVar, InterfaceC6988n interfaceC6988n, Integer num) {
        i contentModifier = iVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(contentModifier, "contentModifier");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(contentModifier) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            i iVarH = O0.h(C2062f1.d(contentModifier, 1.0f), this.f75432a, 0.0f, 2);
            C2047a1 c2047a1A = Y0.a(C2057e.f18735e, c.a.f14349k, interfaceC6988n2, 54);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = h.c(iVarH, interfaceC6988n2);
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
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            d dVarB = f.b(R.drawable.button_icon_play_knockout, interfaceC6988n2, 6);
            String str = this.f75433b;
            long j10 = this.f75434c;
            R1.c(dVarB, str, null, j10, interfaceC6988n2, 0, 4);
            M.c(C2062f1.s(i.a.f14365a, this.f75435d), interfaceC6988n2);
            S5.b(this.f75436e, null, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, this.f75437f, interfaceC6988n2, 0, 0, 131066);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
