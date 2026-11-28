package p446w0;

import K.C1525b0;
import O0.i;
import S.O0;
import kotlin.Unit;
import p308oi.l;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6402f1 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C6472p1 f79128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F0 f79129b;

    public C6402f1(C6472p1 c6472p1, F0 f10) {
        this.f79128a = c6472p1;
        this.f79129b = f10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            i iVarE = O0.e(i.a.f14365a, U0.f78633c);
            C6472p1 c6472p1 = this.f79128a;
            int iA = c6472p1.a();
            boolean zO = interfaceC6988n2.O(c6472p1);
            Object objA = interfaceC6988n2.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new C1525b0(c6472p1, 11);
                interfaceC6988n2.t(objA);
            }
            U0.d(iVarE, iA, (l) objA, this.f79129b, interfaceC6988n2, 6);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
