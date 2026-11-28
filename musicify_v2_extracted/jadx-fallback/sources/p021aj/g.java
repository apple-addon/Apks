package p021aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<Yi.p> f29180a;

    public g(Yi.s r7) {
            r6 = this;
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.l.g(r7, r0)
            r6.<init>()
            java.util.List<Yi.p> r0 = r7.f27379c
            int r1 = r7.f27378b
            r2 = 1
            r1 = r1 & r2
            if (r1 != r2) goto L66
            int r7 = r7.f27380d
            java.lang.String r1 = "getTypeList(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r0, r3)
            r1.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
            r3 = 0
        L29:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L65
            java.lang.Object r4 = r0.next()
            int r5 = r3 + 1
            if (r3 < 0) goto L60
            Yi.p r4 = (Yi.p) r4
            if (r3 < r7) goto L5b
            r4.getClass()
            Yi.p$c r3 = Yi.p.l(r4)
            int r4 = r3.f27324d
            r4 = r4 | 2
            r3.f27324d = r4
            r3.f27326f = r2
            Yi.p r4 = r3.g()
            boolean r3 = r4.isInitialized()
            if (r3 == 0) goto L55
            goto L5b
        L55:
            ej.v r6 = new ej.v
            r6.<init>()
            throw r6
        L5b:
            r1.add(r4)
            r3 = r5
            goto L29
        L60:
            p042bi.o.z()
            r6 = 0
            throw r6
        L65:
            r0 = r1
        L66:
            java.lang.String r7 = "run(...)"
            kotlin.jvm.internal.l.f(r0, r7)
            r6.f29180a = r0
            return
    }

    public final Yi.p a(int r1) {
            r0 = this;
            java.util.List<Yi.p> r0 = r0.f29180a
            java.lang.Object r0 = r0.get(r1)
            Yi.p r0 = (Yi.p) r0
            return r0
    }
}
