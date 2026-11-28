package H0;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<r> f5964a = new AtomicReference<>(q.f5967a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5965b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f5966c;

    public final T a() {
        long jE = F2.a.e();
        if (jE == s.f5971a) {
            return this.f5966c;
        }
        r rVar = this.f5964a.get();
        int iA = rVar.a(jE);
        if (iA >= 0) {
            return (T) rVar.f5970c[iA];
        }
        return null;
    }

    public final void b(T t9) {
        long jE = F2.a.e();
        if (jE == s.f5971a) {
            this.f5966c = t9;
            return;
        }
        synchronized (this.f5965b) {
            r rVar = this.f5964a.get();
            int iA = rVar.a(jE);
            if (iA >= 0) {
                rVar.f5970c[iA] = t9;
            } else {
                this.f5964a.set(rVar.b(jE, t9));
                Unit unit = Unit.f62964a;
            }
        }
    }
}
