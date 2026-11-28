package p162hb;

import O0.i;
import Rb.n;
import S.O0;
import kotlin.Unit;
import p036bc.a;
import p308oi.p;
import p446w0.S5;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f59150a;

    public g(String str) {
        this.f59150a = str;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            String str = this.f59150a;
            if (str != null && str.length() != 0) {
                X xD = ((p036bc.g) interfaceC6988n2.y(n.f17010e)).f35707j.d(interfaceC6988n2);
                long j10 = ((a) interfaceC6988n2.y(n.f17009d)).f35614A;
                i.a aVar = i.a.f14365a;
                float f10 = a.f59126h;
                S5.b(this.f59150a, O0.i(aVar, f10, a.f59124f, f10, a.f59125g), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 0, 0, 131064);
            }
        }
        return Unit.f62964a;
    }
}
