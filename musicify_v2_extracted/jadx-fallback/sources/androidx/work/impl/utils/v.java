package androidx.work.impl.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34134d;

    public /* synthetic */ v(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f34131a = r4
            r0.f34132b = r1
            r0.f34133c = r2
            r0.f34134d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            int r0 = r4.f34131a
            switch(r0) {
                case 0: goto L2c;
                case 1: goto L17;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f34132b
            kotlin.jvm.internal.E r0 = (kotlin.jvm.internal.E) r0
            java.lang.Object r1 = r4.f34133c
            m0.q r1 = (p251m0.q) r1
            java.lang.Object r4 = r4.f34134d
            kotlin.jvm.internal.E r4 = (kotlin.jvm.internal.E) r4
            p251m0.q.h(r0, r4, r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L17:
            java.lang.Object r0 = r4.f34132b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r1 = r4.f34133c
            j8.C r1 = (p200j8.C) r1
            r0.invoke(r1)
            java.lang.Object r4 = r4.f34134d
            oi.l r4 = (p308oi.l) r4
            r4.invoke(r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L2c:
            java.lang.Object r0 = r4.f34132b
            androidx.work.impl.utils.w r0 = (androidx.work.impl.utils.w) r0
            r0.getClass()
            java.lang.Object r1 = r4.f34133c
            java.util.UUID r1 = (java.util.UUID) r1
            java.lang.String r2 = r1.toString()
            M5.r r3 = M5.r.a()
            r1.toString()
            java.lang.Object r4 = r4.f34134d
            androidx.work.b r4 = (androidx.work.b) r4
            java.util.Objects.toString(r4)
            r3.getClass()
            androidx.work.impl.WorkDatabase r0 = r0.f34135a
            r0.beginTransaction()
            U5.A r1 = r0.g()     // Catch: java.lang.Throwable -> L6e
            U5.z r1 = r1.i(r2)     // Catch: java.lang.Throwable -> L6e
            if (r1 == 0) goto L7f
            M5.C$b r1 = r1.f22170b     // Catch: java.lang.Throwable -> L6e
            M5.C$b r3 = M5.C.b.RUNNING     // Catch: java.lang.Throwable -> L6e
            if (r1 != r3) goto L70
            U5.v r1 = new U5.v     // Catch: java.lang.Throwable -> L6e
            r1.<init>(r2, r4)     // Catch: java.lang.Throwable -> L6e
            U5.w r4 = r0.f()     // Catch: java.lang.Throwable -> L6e
            r4.c(r1)     // Catch: java.lang.Throwable -> L6e
            goto L77
        L6e:
            r4 = move-exception
            goto L87
        L70:
            M5.r r4 = M5.r.a()     // Catch: java.lang.Throwable -> L6e
            r4.getClass()     // Catch: java.lang.Throwable -> L6e
        L77:
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L6e
            r0.endTransaction()
            r4 = 0
            return r4
        L7f:
            java.lang.String r4 = "Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result."
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L6e
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L6e
            throw r1     // Catch: java.lang.Throwable -> L6e
        L87:
            M5.r r1 = M5.r.a()     // Catch: java.lang.Throwable -> L8f
            r1.getClass()     // Catch: java.lang.Throwable -> L8f
            throw r4     // Catch: java.lang.Throwable -> L8f
        L8f:
            r4 = move-exception
            r0.endTransaction()
            throw r4
    }
}
