package p345qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.SuppressLint({"RestrictedApi"})
public final class j<V> extends T1.b<V> implements java.util.concurrent.ScheduledFuture<V> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.concurrent.ScheduledFuture<?> f74360h;

    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p345qg.j f74361a;

        public a(p345qg.j r1) {
                r0 = this;
                r0.<init>()
                r0.f74361a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        java.util.concurrent.ScheduledFuture a(qg.j.a r1);
    }

    public j(qg.j.b<V> r2) {
            r1 = this;
            r1.<init>()
            qg.j$a r0 = new qg.j$a
            r0.<init>(r1)
            java.util.concurrent.ScheduledFuture r2 = r2.a(r0)
            r1.f74360h = r2
            return
    }

    @Override // java.lang.Comparable
    public final int compareTo(java.util.concurrent.Delayed r1) {
            r0 = this;
            java.util.concurrent.Delayed r1 = (java.util.concurrent.Delayed) r1
            java.util.concurrent.ScheduledFuture<?> r0 = r0.f74360h
            int r0 = r0.compareTo(r1)
            return r0
    }

    @Override // T1.b
    public final void e() {
            r2 = this;
            java.util.concurrent.ScheduledFuture<?> r0 = r2.f74360h
            java.lang.Object r2 = r2.f20761a
            boolean r1 = r2 instanceof T1.b.C0207b
            if (r1 == 0) goto L10
            T1.b$b r2 = (T1.b.C0207b) r2
            boolean r2 = r2.f20766a
            if (r2 == 0) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            r0.cancel(r2)
            return
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(java.util.concurrent.TimeUnit r1) {
            r0 = this;
            java.util.concurrent.ScheduledFuture<?> r0 = r0.f74360h
            long r0 = r0.getDelay(r1)
            return r0
    }
}
