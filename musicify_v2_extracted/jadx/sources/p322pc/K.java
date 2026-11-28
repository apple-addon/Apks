package p322pc;

import kotlin.Unit;
import p263mc.InterfaceC5482a;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class K implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f68383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5482a f68384b;

    public K(float f10, InterfaceC5482a interfaceC5482a) {
        this.f68383a = f10;
        this.f68384b = interfaceC5482a;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            I.a(this.f68383a, this.f68384b, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
