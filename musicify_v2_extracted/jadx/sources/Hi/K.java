package Hi;

import Gj.C1150b;
import Ve.InterfaceC2602e;
import hk.C5025g;
import hk.C5026h;
import hk.C5032n;
import java.io.InputStream;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K implements InterfaceC2602e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6400b;

    public /* synthetic */ K(Object obj, int i10) {
        this.f6399a = i10;
        this.f6400b = obj;
    }

    public void a() {
        C5032n c5032n = (C5032n) this.f6400b;
        c5032n.getClass();
        C5026h c5026h = C5026h.f59351c;
        byte[] bArrArray = c5032n.f59362c.array();
        kotlin.jvm.internal.l.f(bArrArray, "array(...)");
        c5026h.getClass();
        synchronized (c5026h) {
            try {
                int i10 = c5026h.f59353b;
                if (bArrArray.length + i10 < C5025g.f59350a) {
                    c5026h.f59353b = i10 + (bArrArray.length / 2);
                    c5026h.f59352a.addLast(bArrArray);
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Ve.InterfaceC2602e
    public void b(Ve.k kVar) {
        switch (this.f6399a) {
            case 1:
                ((p060ce.V) this.f6400b).f37216f.o("launchApplication", kVar);
                break;
            default:
                ((CountDownLatch) this.f6400b).countDown();
                break;
        }
    }

    public K(InputStream inputStream) {
        this.f6399a = 2;
        this.f6400b = new C5032n(inputStream, C1150b.f5517b);
    }
}
