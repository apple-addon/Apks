package p196J4;

import java.util.concurrent.atomic.AtomicBoolean;
import p399T1.C6265c;
import p533Zf.InterfaceFutureC8297q;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: J4.W1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2650W1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8414a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8415b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8416c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f8417d;

    public /* synthetic */ RunnableC2650W1(Object obj, Object obj2, Object obj3, int i10) {
        this.f8414a = i10;
        this.f8415b = obj;
        this.f8416c = obj2;
        this.f8417d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8414a) {
            case 0:
                C2677b2 c2677b2 = (C2677b2) this.f8415b;
                c2677b2.getClass();
                C2788u<?> c2788u = (C2788u) C2677b2.m4313J((InterfaceFutureC8297q) this.f8416c);
                if (c2788u != null) {
                    c2677b2.m4315E((C2767q2.e) this.f8417d, c2788u);
                }
                break;
            default:
                C6265c.a aVar = (C6265c.a) this.f8416c;
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) this.f8417d;
                if (!((AtomicBoolean) this.f8415b).get()) {
                    try {
                        aVar.m8605a(interfaceC21222a.invoke());
                    } catch (Throwable th2) {
                        aVar.m8607c(th2);
                    }
                    break;
                }
                break;
        }
    }
}
