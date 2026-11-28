package p443vg;

/* JADX INFO: renamed from: vg.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6363s implements Ve.j<java.lang.Boolean, java.lang.Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ve.F f77833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p443vg.u f77834b;

    public C6363s(p443vg.u r1, Ve.F r2) {
            r0 = this;
            r0.<init>()
            r0.f77834b = r1
            r0.f77833a = r2
            return
    }

    @Override // Ve.j
    public final Ve.k<java.lang.Void> a(java.lang.Boolean r5) throws java.lang.Exception {
            r4 = this;
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            java.lang.String r1 = "FirebaseCrashlytics"
            r2 = 0
            vg.u r3 = r4.f77834b
            if (r0 != 0) goto L6a
            r4 = 2
            android.util.Log.isLoggable(r1, r4)
            vg.m r4 = p443vg.u.f77837s
            Bg.g r5 = r3.f77844g
            java.io.File r5 = r5.f1436c
            java.io.File[] r4 = r5.listFiles(r4)
            java.util.List r4 = Bg.g.f(r4)
            java.util.Iterator r4 = r4.iterator()
        L23:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L33
            java.lang.Object r5 = r4.next()
            java.io.File r5 = (java.io.File) r5
            r5.delete()
            goto L23
        L33:
            vg.S r4 = r3.f77849m
            Bg.e r4 = r4.f77787b
            Bg.g r4 = r4.f1430b
            java.io.File r5 = r4.f1438e
            java.io.File[] r5 = r5.listFiles()
            java.util.List r5 = Bg.g.f(r5)
            Bg.e.a(r5)
            java.io.File r5 = r4.f1439f
            java.io.File[] r5 = r5.listFiles()
            java.util.List r5 = Bg.g.f(r5)
            Bg.e.a(r5)
            java.io.File r4 = r4.f1440g
            java.io.File[] r4 = r4.listFiles()
            java.util.List r4 = Bg.g.f(r4)
            Bg.e.a(r4)
            Ve.l<java.lang.Void> r4 = r3.f77853q
            r4.d(r2)
            Ve.F r4 = Ve.n.e(r2)
            return r4
        L6a:
            r0 = 3
            android.util.Log.isLoggable(r1, r0)
            boolean r5 = r5.booleanValue()
            vg.E r0 = r3.f77839b
            if (r5 == 0) goto L8b
            Ve.l<java.lang.Void> r5 = r0.f77763g
            r5.d(r2)
            wg.i r5 = r3.f77842e
            wg.b r5 = r5.f82338a
            vg.r r0 = new vg.r
            r0.<init>(r4)
            Ve.F r4 = r4.f77833a
            Ve.k r4 = r4.q(r5, r0)
            return r4
        L8b:
            r0.getClass()
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "An invalid data collection token was used."
            r4.<init>(r5)
            throw r4
    }
}
