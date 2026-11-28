package J4;

import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: J4.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1407h2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8604e;

    public /* synthetic */ RunnableC1407h2(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f8600a = i10;
        this.f8601b = obj;
        this.f8602c = obj2;
        this.f8603d = obj3;
        this.f8604e = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8600a) {
            case 0:
                D d10 = (D) this.f8602c;
                C1442o2.b bVar = (C1442o2.b) this.f8603d;
                C1452q2 c1452q2 = (C1452q2) this.f8604e;
                C1442o2 c1442o2 = (C1442o2) this.f8601b;
                try {
                    B b10 = (B) d10.get(0L, TimeUnit.MILLISECONDS);
                    if (c1442o2.e(c1452q2)) {
                        bVar.f8895a.g(bVar.f8896b, false);
                    }
                    b10.Y(bVar);
                } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException unused) {
                    c1442o2.f8880a.h(c1452q2);
                    return;
                }
                break;
            default:
                ((N4.a.C0122a) this.f8602c).a((N4.i.b) this.f8601b, (N4.g) this.f8603d, (ArrayList) this.f8604e);
                break;
        }
    }
}
