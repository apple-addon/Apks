package E7;

/* JADX INFO: renamed from: E7.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1067a<T> implements p182ia.a.InterfaceC0705a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q9.f f3200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Sa.J f3201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O4.z f3202c;

    public C1067a(Q9.f r1, Sa.J r2, O4.z r3) {
            r0 = this;
            r0.<init>()
            r0.f3200a = r1
            r0.f3201b = r2
            r0.f3202c = r3
            return
    }

    public final void a() {
            r2 = this;
            Q9.f r0 = r2.f3200a
            java.lang.Object r0 = r0.invoke()
            if (r0 != 0) goto L9
            goto L1d
        L9:
            ia.a r1 = p182ia.a.f59741a
            r1.getClass()
            J4.x r1 = p182ia.a.f59746f
            if (r1 != 0) goto L13
            goto L1d
        L13:
            O4.z r1 = r2.f3202c
            r1.invoke()
            Sa.J r2 = r2.f3201b     // Catch: java.lang.Exception -> L1d
            r2.invoke(r0)     // Catch: java.lang.Exception -> L1d
        L1d:
            return
    }

    @Override // p182ia.a.InterfaceC0705a
    public final void onBrowserConnected(J4.C1483x r2) {
            r1 = this;
            java.lang.String r0 = "mediaBrowser"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.a()
            return
    }
}
