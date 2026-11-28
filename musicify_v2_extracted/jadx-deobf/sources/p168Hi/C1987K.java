package p168Hi;

import hk.C19001g;
import hk.C19002h;
import hk.C19008n;
import java.io.InputStream;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1711b;
import p452Ve.AbstractC7201k;
import p452Ve.InterfaceC7195e;
import p582ce.BinderC10305V;

/* JADX INFO: renamed from: Hi.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1987K implements InterfaceC7195e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6456a;

    /* JADX INFO: renamed from: b */
    public final Object f6457b;

    public /* synthetic */ C1987K(Object obj, int i10) {
        this.f6456a = i10;
        this.f6457b = obj;
    }

    /* JADX INFO: renamed from: a */
    public void m3289a() {
        C19008n c19008n = (C19008n) this.f6457b;
        c19008n.getClass();
        C19002h c19002h = C19002h.f60913c;
        byte[] bArrArray = c19008n.f60924c.array();
        C19981l.m26524f(bArrArray, "array(...)");
        c19002h.getClass();
        synchronized (c19002h) {
            try {
                int i10 = c19002h.f60915b;
                if (bArrArray.length + i10 < C19001g.f60912a) {
                    c19002h.f60915b = i10 + (bArrArray.length / 2);
                    c19002h.f60914a.addLast(bArrArray);
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p452Ve.InterfaceC7195e
    /* JADX INFO: renamed from: b */
    public void mo388b(AbstractC7201k abstractC7201k) {
        switch (this.f6456a) {
            case 1:
                ((BinderC10305V) this.f6457b).f37795f.m14797o("launchApplication", abstractC7201k);
                break;
            default:
                ((CountDownLatch) this.f6457b).countDown();
                break;
        }
    }

    public C1987K(InputStream inputStream) {
        this.f6456a = 2;
        this.f6457b = new C19008n(inputStream, C1711b.f5563b);
    }
}
