package p196J4;

import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p278N4.AbstractC3828i;
import p278N4.C3820a;
import p278N4.C3826g;

/* JADX INFO: renamed from: J4.h2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2713h2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8698a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8699b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8700c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f8701d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f8702e;

    public /* synthetic */ RunnableC2713h2(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f8698a = i10;
        this.f8699b = obj;
        this.f8700c = obj2;
        this.f8701d = obj3;
        this.f8702e = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8698a) {
            case 0:
                C2554D c2554d = (C2554D) this.f8700c;
                C2755o2.b bVar = (C2755o2.b) this.f8701d;
                C2767q2 c2767q2 = (C2767q2) this.f8702e;
                C2755o2 c2755o2 = (C2755o2) this.f8699b;
                try {
                    C2544B c2544b = (C2544B) c2554d.get(0L, TimeUnit.MILLISECONDS);
                    if (c2755o2.m4558e(c2767q2)) {
                        bVar.f9002a.m4480g(bVar.f9003b, false);
                    }
                    c2544b.mo4094Y(bVar);
                } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException unused) {
                    c2755o2.f8986a.m4481h(c2767q2);
                    return;
                }
                break;
            default:
                ((C3820a.a) this.f8700c).m5835a((AbstractC3828i.b) this.f8699b, (C3826g) this.f8701d, (ArrayList) this.f8702e);
                break;
        }
    }
}
