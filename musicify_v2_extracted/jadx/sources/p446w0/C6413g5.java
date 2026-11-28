package p446w0;

import S.InterfaceC2050b1;
import kotlin.Unit;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.g5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6413g5 implements q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f79171a;

    public C6413g5(String str) {
        this.f79171a = str;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 17) != 16)) {
            S5.b(this.f79171a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 0, 0, 262142);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
