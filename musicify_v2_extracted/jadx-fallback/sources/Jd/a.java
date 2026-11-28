package Jd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a<T> implements Zh.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.Object f9318c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Jd.b f9319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile java.lang.Object f9320b;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            Jd.a.f9318c = r0
            return
    }

    public static Zh.a a(Jd.b r2) {
            boolean r0 = r2 instanceof Jd.a
            if (r0 == 0) goto L5
            return r2
        L5:
            Jd.a r0 = new Jd.a
            r0.<init>()
            java.lang.Object r1 = Jd.a.f9318c
            r0.f9320b = r1
            r0.f9319a = r2
            return r0
    }

    @Override // Zh.a
    public final T get() {
            r5 = this;
            java.lang.Object r0 = r5.f9320b
            java.lang.Object r1 = Jd.a.f9318c
            if (r0 != r1) goto L45
            monitor-enter(r5)
            java.lang.Object r0 = r5.f9320b     // Catch: java.lang.Throwable -> L3f
            if (r0 != r1) goto L41
            Jd.b r0 = r5.f9319a     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r2 = r5.f9320b     // Catch: java.lang.Throwable -> L3f
            if (r2 == r1) goto L39
            if (r2 != r0) goto L18
            goto L39
        L18:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L3f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3f
            java.lang.String r4 = "Scoped provider was invoked recursively returning different results: "
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L3f
            r3.append(r2)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r2 = " & "
            r3.append(r2)     // Catch: java.lang.Throwable -> L3f
            r3.append(r0)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r0 = ". This is likely due to a circular dependency."
            r3.append(r0)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L3f
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L3f
            throw r1     // Catch: java.lang.Throwable -> L3f
        L39:
            r5.f9320b = r0     // Catch: java.lang.Throwable -> L3f
            r1 = 0
            r5.f9319a = r1     // Catch: java.lang.Throwable -> L3f
            goto L41
        L3f:
            r0 = move-exception
            goto L43
        L41:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3f
            return r0
        L43:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3f
            throw r0
        L45:
            return r0
    }
}
