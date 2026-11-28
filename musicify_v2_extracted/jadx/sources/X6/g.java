package X6;

import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p446w0.C6505u0;
import p446w0.N4;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25879a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25880b;

    public g(String str) {
        this.f25880b = str;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f25879a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC6988n.j()) {
                    interfaceC6988n.I();
                } else {
                    p014ac.g.a(null, (String) this.f25880b, null, 0L, interfaceC6988n, 0);
                }
                break;
            default:
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    N4 n10 = (N4) this.f25880b;
                    l.d(n10);
                    C6505u0.f79792a.invoke(n10, interfaceC6988n2, 0);
                } else {
                    interfaceC6988n2.I();
                }
                break;
        }
        return Unit.f62964a;
    }

    public g(N4 n10) {
        H0.h hVar = C6505u0.f79792a;
        this.f25880b = n10;
    }
}
