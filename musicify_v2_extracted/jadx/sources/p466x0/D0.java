package p466x0;

import H0.h;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D0 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f82481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X f82482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f82483c;

    public D0(long j10, X x10, h hVar) {
        this.f82481a = j10;
        this.f82482b = x10;
        this.f82483c = hVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            G0.b(this.f82481a, this.f82482b, this.f82483c, interfaceC6988n2, 0);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
