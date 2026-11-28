package p446w0;

import kotlin.Unit;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.z5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6545z5 implements q<K5, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f80042a;

    /* JADX WARN: Multi-variable type inference failed */
    public C6545z5(p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
        this.f80042a = pVar;
    }

    @Override // p308oi.q
    public final Unit invoke(K5 k10, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 17) != 16)) {
            this.f80042a.invoke(interfaceC6988n2, 0);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
