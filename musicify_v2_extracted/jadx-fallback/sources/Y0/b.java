package Y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26536b;

    public /* synthetic */ b(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f26535a = r2
            r0.f26536b = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            int r0 = r6.f26535a
            switch(r0) {
                case 0: goto L3b;
                default: goto L5;
            }
        L5:
            e.b r7 = (p089e.C4946b) r7
            java.lang.String r0 = "backEvent"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.Object r6 = r6.f26536b
            e.y r6 = (p089e.y) r6
            e.t r0 = r6.f57048c
            if (r0 != 0) goto L33
            bi.l<e.t> r6 = r6.f57047b
            int r0 = r6.d()
            java.util.ListIterator r6 = r6.listIterator(r0)
        L1e:
            boolean r0 = r6.hasPrevious()
            if (r0 == 0) goto L30
            java.lang.Object r0 = r6.previous()
            r1 = r0
            e.t r1 = (p089e.t) r1
            boolean r1 = r1.f57039a
            if (r1 == 0) goto L1e
            goto L31
        L30:
            r0 = 0
        L31:
            e.t r0 = (p089e.t) r0
        L33:
            if (r0 == 0) goto L38
            r0.c(r7)
        L38:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L3b:
            X0.e r7 = (X0.e) r7
            java.lang.Object r6 = r6.f26536b
            Y0.e r6 = (Y0.e) r6
            V0.k r0 = r6.l
            boolean r1 = r6.f26554n
            if (r1 == 0) goto L6e
            boolean r1 = r6.w
            if (r1 == 0) goto L6e
            if (r0 == 0) goto L6e
            X0.a$b r1 = r7.E1()
            long r2 = r1.d()
            V0.x r4 = r1.a()
            r4.save()
            X0.b r4 = r1.f25374a     // Catch: java.lang.Throwable -> L69
            r5 = 1
            r4.f(r0, r5)     // Catch: java.lang.Throwable -> L69
            r6.d(r7)     // Catch: java.lang.Throwable -> L69
            H.C1151a.i(r1, r2)
            goto L71
        L69:
            r6 = move-exception
            H.C1151a.i(r1, r2)
            throw r6
        L6e:
            r6.d(r7)
        L71:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
