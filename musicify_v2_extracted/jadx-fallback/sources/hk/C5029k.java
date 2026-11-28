package hk;

/* JADX INFO: renamed from: hk.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C5029k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p042bi.C3148l<char[]> f59355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f59356b;

    public C5029k() {
            r1 = this;
            r1.<init>()
            bi.l r0 = new bi.l
            r0.<init>()
            r1.f59355a = r0
            return
    }

    public final void a(char[] r4) {
            r3 = this;
            java.lang.String r0 = "array"
            kotlin.jvm.internal.l.g(r4, r0)
            monitor-enter(r3)
            int r0 = r3.f59356b     // Catch: java.lang.Throwable -> L18
            int r1 = r4.length     // Catch: java.lang.Throwable -> L18
            int r1 = r1 + r0
            int r2 = hk.C5025g.f59350a     // Catch: java.lang.Throwable -> L18
            if (r1 >= r2) goto L1a
            int r1 = r4.length     // Catch: java.lang.Throwable -> L18
            int r0 = r0 + r1
            r3.f59356b = r0     // Catch: java.lang.Throwable -> L18
            bi.l<char[]> r0 = r3.f59355a     // Catch: java.lang.Throwable -> L18
            r0.addLast(r4)     // Catch: java.lang.Throwable -> L18
            goto L1a
        L18:
            r4 = move-exception
            goto L1e
        L1a:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L18
            monitor-exit(r3)
            return
        L1e:
            monitor-exit(r3)
            throw r4
    }

    public final char[] b(int r4) {
            r3 = this;
            monitor-enter(r3)
            bi.l<char[]> r0 = r3.f59355a     // Catch: java.lang.Throwable -> L1c
            boolean r1 = r0.isEmpty()     // Catch: java.lang.Throwable -> L1c
            r2 = 0
            if (r1 == 0) goto Lc
            r0 = r2
            goto L10
        Lc:
            java.lang.Object r0 = r0.removeLast()     // Catch: java.lang.Throwable -> L1c
        L10:
            char[] r0 = (char[]) r0     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto L1e
            int r1 = r3.f59356b     // Catch: java.lang.Throwable -> L1c
            int r2 = r0.length     // Catch: java.lang.Throwable -> L1c
            int r1 = r1 - r2
            r3.f59356b = r1     // Catch: java.lang.Throwable -> L1c
            r2 = r0
            goto L1e
        L1c:
            r4 = move-exception
            goto L25
        L1e:
            monitor-exit(r3)
            if (r2 != 0) goto L24
            char[] r3 = new char[r4]
            return r3
        L24:
            return r2
        L25:
            monitor-exit(r3)
            throw r4
    }
}
