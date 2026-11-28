package p151H0;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import p111F2.C1236a;

/* JADX INFO: renamed from: H0.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1860p<T> {

    /* JADX INFO: renamed from: a */
    public final AtomicReference<C1862r> f6010a = new AtomicReference<>(C1861q.f6013a);

    /* JADX INFO: renamed from: b */
    public final Object f6011b = new Object();

    /* JADX INFO: renamed from: c */
    public T f6012c;

    /* JADX INFO: renamed from: a */
    public final T m3087a() {
        long jM2153e = C1236a.m2153e();
        if (jM2153e == C1863s.f6017a) {
            return this.f6012c;
        }
        C1862r c1862r = this.f6010a.get();
        int iM3089a = c1862r.m3089a(jM2153e);
        if (iM3089a >= 0) {
            return (T) c1862r.f6016c[iM3089a];
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m3088b(T t9) {
        long jM2153e = C1236a.m2153e();
        if (jM2153e == C1863s.f6017a) {
            this.f6012c = t9;
            return;
        }
        synchronized (this.f6011b) {
            C1862r c1862r = this.f6010a.get();
            int iM3089a = c1862r.m3089a(jM2153e);
            if (iM3089a >= 0) {
                c1862r.f6016c[iM3089a] = t9;
            } else {
                this.f6010a.set(c1862r.m3090b(jM2153e, t9));
                Unit unit = Unit.f64582a;
            }
        }
    }
}
