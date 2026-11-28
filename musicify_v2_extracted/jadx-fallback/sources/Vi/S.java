package Vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vi.c0 f24272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<Vi.c0> f24273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f24274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Vi.S f24275d;

    public S() {
            r2 = this;
            bi.x r0 = p042bi.x.f36258a
            r1 = 0
            r2.<init>(r1, r0, r1)
            return
    }

    public S(Vi.c0 r3, java.util.List<Vi.c0> r4, java.lang.String r5) {
            r2 = this;
            java.lang.String r0 = "parametersInfo"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.<init>()
            r2.f24272a = r3
            r2.f24273b = r4
            r2.f24274c = r5
            r0 = 0
            if (r5 == 0) goto L48
            if (r3 == 0) goto L18
            Vi.c0 r3 = r3.a()
            goto L19
        L18:
            r3 = r0
        L19:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r4, r1)
            r5.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
        L2a:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L42
            java.lang.Object r1 = r4.next()
            Vi.c0 r1 = (Vi.c0) r1
            if (r1 == 0) goto L3d
            Vi.c0 r1 = r1.a()
            goto L3e
        L3d:
            r1 = r0
        L3e:
            r5.add(r1)
            goto L2a
        L42:
            Vi.S r4 = new Vi.S
            r4.<init>(r3, r5, r0)
            r0 = r4
        L48:
            r2.f24275d = r0
            return
    }
}
