package p482xh;

import H0.h;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C extends n implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f83918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f83919b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(h hVar, int i10) {
        super(2);
        this.f83918a = hVar;
        this.f83919b = i10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 11) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            this.f83918a.invoke(Integer.valueOf(this.f83919b), interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
