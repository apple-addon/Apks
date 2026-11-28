package O;

import Nj.InterfaceC1705j;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: renamed from: O.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1773s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B0.c<C1781w.a> f14231a = new B0.c<>(0, new C1781w.a[16]);

    public final void a(CancellationException cancellationException) {
        B0.c<C1781w.a> cVar = this.f14231a;
        int i10 = cVar.f757c;
        InterfaceC1705j[] interfaceC1705jArr = new InterfaceC1705j[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            interfaceC1705jArr[i11] = cVar.f755a[i11].f14286b;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            interfaceC1705jArr[i12].q(cancellationException);
        }
        if (cVar.f757c == 0) {
            return;
        }
        R.d.c("uncancelled requests present");
    }

    public final void b() {
        B0.c<C1781w.a> cVar = this.f14231a;
        p425ui.f fVarN = p425ui.j.n(0, cVar.f757c);
        int i10 = fVarN.f76976a;
        int i11 = fVarN.f76977b;
        if (i10 <= i11) {
            while (true) {
                cVar.f755a[i10].f14286b.resumeWith(Unit.f62964a);
                if (i10 == i11) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        cVar.o();
    }
}
