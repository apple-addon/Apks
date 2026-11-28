package J4;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8324d;

    public /* synthetic */ W1(Object obj, Object obj2, Object obj3, int i10) {
        this.f8321a = i10;
        this.f8322b = obj;
        this.f8323c = obj2;
        this.f8324d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8321a) {
            case 0:
                C1377b2 c1377b2 = (C1377b2) this.f8322b;
                c1377b2.getClass();
                C1468u<?> c1468u = (C1468u) C1377b2.J((Zf.q) this.f8323c);
                if (c1468u != null) {
                    c1377b2.E((C1452q2.e) this.f8324d, c1468u);
                }
                break;
            default:
                T1.c.a aVar = (T1.c.a) this.f8323c;
                p308oi.a aVar2 = (p308oi.a) this.f8324d;
                if (!((AtomicBoolean) this.f8322b).get()) {
                    try {
                        aVar.a(aVar2.invoke());
                    } catch (Throwable th2) {
                        aVar.c(th2);
                    }
                    break;
                }
                break;
        }
    }
}
