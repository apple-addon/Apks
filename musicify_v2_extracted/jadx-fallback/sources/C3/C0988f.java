package C3;

/* JADX INFO: renamed from: C3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0988f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.InterfaceC1001t f1741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.InterfaceC1001t f1742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.C0988f.a<T> f1743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public T f1744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public T f1745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1746f;

    /* JADX INFO: renamed from: C3.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T> {
        void a(T r1, T r2);
    }

    public C0988f(java.lang.Object r2, android.os.Looper r3, android.os.Looper r4, C3.Q r5, C3.C0988f.a r6) {
            r1 = this;
            r1.<init>()
            r0 = 0
            C3.S r3 = r5.createHandler(r3, r0)
            r1.f1741a = r3
            C3.S r3 = r5.createHandler(r4, r0)
            r1.f1742b = r3
            r1.f1744d = r2
            r1.f1745e = r2
            r1.f1743c = r6
            return
    }

    public final void a(java.lang.Runnable r2) {
            r1 = this;
            C3.t r1 = r1.f1741a
            android.os.Looper r0 = r1.getLooper()
            java.lang.Thread r0 = r0.getThread()
            boolean r0 = r0.isAlive()
            if (r0 != 0) goto L11
            return
        L11:
            r1.post(r2)
            return
    }

    public final void b(T r3) {
            r2 = this;
            T r0 = r2.f1744d
            r2.f1744d = r3
            boolean r1 = r0.equals(r3)
            if (r1 != 0) goto Lf
            C3.f$a<T> r2 = r2.f1743c
            r2.a(r0, r3)
        Lf:
            return
    }
}
