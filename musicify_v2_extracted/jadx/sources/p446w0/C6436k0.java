package p446w0;

import H0.h;
import V0.C2558y;
import kotlin.Unit;
import p308oi.p;
import p506z0.F;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6436k0 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f79304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f79305b;

    public C6436k0(long j10, h hVar) {
        this.f79304a = j10;
        this.f79305b = hVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            F.a(C6519w0.f79895a.b(new C2558y(this.f79304a)), this.f79305b, interfaceC6988n2, 8);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
