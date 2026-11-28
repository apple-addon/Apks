package p392t2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p<T> implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p392t2.i f75865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p392t2.j f75866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.os.Handler f75867c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p392t2.j f75868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f75869b;

        public a(p392t2.j r1, java.lang.Object r2) {
                r0 = this;
                r0.<init>()
                r0.f75868a = r1
                r0.f75869b = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                t2.j r0 = r1.f75868a
                java.lang.Object r1 = r1.f75869b
                r0.accept(r1)
                return
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            t2.i r0 = r3.f75865a     // Catch: java.lang.Exception -> L7
            java.lang.Object r0 = r0.call()     // Catch: java.lang.Exception -> L7
            goto L8
        L7:
            r0 = 0
        L8:
            t2.p$a r1 = new t2.p$a
            t2.j r2 = r3.f75866b
            r1.<init>(r2, r0)
            android.os.Handler r3 = r3.f75867c
            r3.post(r1)
            return
    }
}
