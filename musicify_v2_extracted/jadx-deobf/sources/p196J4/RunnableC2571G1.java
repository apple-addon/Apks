package p196J4;

import java.util.ArrayList;
import java.util.concurrent.Callable;
import p533Zf.AbstractC8282b;
import p533Zf.C8302v;
import p533Zf.InterfaceFutureC8297q;
import p835qg.ScheduledFutureC22821j;

/* JADX INFO: renamed from: J4.G1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2571G1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8159a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8160b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8161c;

    public /* synthetic */ RunnableC2571G1(Object obj, int i10, Object obj2) {
        this.f8159a = i10;
        this.f8160b = obj;
        this.f8161c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8159a) {
            case 0:
                C8302v c8302v = (C8302v) this.f8160b;
                ArrayList arrayList = (ArrayList) this.f8161c;
                if (c8302v.f28798a instanceof AbstractC8282b.b) {
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        if (arrayList.get(i10) != null) {
                            ((InterfaceFutureC8297q) arrayList.get(i10)).cancel(false);
                        }
                    }
                }
                break;
            default:
                Callable callable = (Callable) this.f8160b;
                ScheduledFutureC22821j scheduledFutureC22821j = ScheduledFutureC22821j.this;
                try {
                    scheduledFutureC22821j.m8597u(callable.call());
                } catch (Exception e10) {
                    scheduledFutureC22821j.mo8598v(e10);
                }
                break;
        }
    }
}
