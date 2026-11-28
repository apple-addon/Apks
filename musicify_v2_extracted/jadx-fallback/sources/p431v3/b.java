package p431v3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b<D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.loader.app.LoaderManagerImpl.LoaderInfo f77218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f77219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f77220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f77221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f77222f;

    /* JADX INFO: compiled from: MusicApp */
    public interface a<D> {
        void onLoadComplete(p431v3.b<D> r1, D r2);
    }

    public final void a() {
            r4 = this;
            v3.a r4 = (p431v3.a) r4
            v3.a<D>$a r0 = r4.f77214h
            if (r0 == 0) goto L45
            boolean r0 = r4.f77219c
            r1 = 1
            if (r0 != 0) goto L1d
            if (r0 == 0) goto L1b
            r4.a()
            v3.a$a r0 = new v3.a$a
            r0.<init>(r4)
            r4.f77214h = r0
            r4.b()
            goto L1d
        L1b:
            r4.f77222f = r1
        L1d:
            v3.a<D>$a r0 = r4.f77215i
            r2 = 0
            if (r0 == 0) goto L2a
            v3.a<D>$a r0 = r4.f77214h
            r0.getClass()
            r4.f77214h = r2
            return
        L2a:
            v3.a<D>$a r0 = r4.f77214h
            r0.getClass()
            v3.a<D>$a r0 = r4.f77214h
            java.util.concurrent.atomic.AtomicBoolean r3 = r0.f77226c
            r3.set(r1)
            v3.c$b r0 = r0.f77224a
            r1 = 0
            boolean r0 = r0.cancel(r1)
            if (r0 == 0) goto L43
            v3.a<D>$a r0 = r4.f77214h
            r4.f77215i = r0
        L43:
            r4.f77214h = r2
        L45:
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 64
            r0.<init>(r1)
            java.lang.Class r1 = r3.getClass()
            java.lang.String r2 = r1.getSimpleName()
            r0.append(r2)
            java.lang.String r2 = "{"
            r0.append(r2)
            int r1 = java.lang.System.identityHashCode(r1)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = " id="
            r0.append(r1)
            int r3 = r3.f77217a
            java.lang.String r1 = "}"
            java.lang.String r3 = G8.m.b(r3, r1, r0)
            return r3
    }
}
