package p446w0;

import H0.h;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6421i implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f79218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f79219b;

    public C6421i(p pVar, h hVar) {
        this.f79218a = pVar;
        this.f79219b = hVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            p<InterfaceC6988n, Integer, Unit> pVar = this.f79218a;
            if (pVar == null) {
                interfaceC6988n2.P(-1102039173);
            } else {
                interfaceC6988n2.P(795734342);
                pVar.invoke(interfaceC6988n2, 0);
            }
            interfaceC6988n2.J();
            this.f79219b.invoke(interfaceC6988n2, 0);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
