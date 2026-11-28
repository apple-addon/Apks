package p293O;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import p022B0.C0212c;
import p292Nj.InterfaceC4107j;
import p356R.C4907d;
import p902ui.C23535f;
import p902ui.C23539j;

/* JADX INFO: renamed from: O.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4248s {

    /* JADX INFO: renamed from: a */
    public final C0212c<C4260w.a> f14411a = new C0212c<>(0, new C4260w.a[16]);

    /* JADX INFO: renamed from: a */
    public final void m6417a(CancellationException cancellationException) {
        C0212c<C4260w.a> c0212c = this.f14411a;
        int i10 = c0212c.f734c;
        InterfaceC4107j[] interfaceC4107jArr = new InterfaceC4107j[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            interfaceC4107jArr[i11] = c0212c.f732a[i11].f14467b;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            interfaceC4107jArr[i12].mo6231q(cancellationException);
        }
        if (c0212c.f734c == 0) {
            return;
        }
        C4907d.m7141c("uncancelled requests present");
    }

    /* JADX INFO: renamed from: b */
    public final void m6418b() {
        C0212c<C4260w.a> c0212c = this.f14411a;
        C23535f c23535fM29866n = C23539j.m29866n(0, c0212c.f734c);
        int i10 = c23535fM29866n.f78732a;
        int i11 = c23535fM29866n.f78733b;
        if (i10 <= i11) {
            while (true) {
                c0212c.f732a[i10].f14467b.resumeWith(Unit.f64582a);
                if (i10 == i11) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        c0212c.m408o();
    }
}
