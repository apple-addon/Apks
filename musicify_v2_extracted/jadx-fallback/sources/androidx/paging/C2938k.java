package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2938k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.paging.C2939l<T> f32778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zj.c f32779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32780c;

    public C2938k() {
            r1 = this;
            r1.<init>()
            androidx.paging.l r0 = new androidx.paging.l
            r0.<init>()
            r1.f32778a = r0
            Zj.c r0 = Zj.d.a()
            r1.f32779b = r0
            r0 = -1
            r1.f32780c = r0
            return
    }

    public final java.io.Serializable a(p150gi.c r8) {
            r7 = this;
            boolean r0 = r8 instanceof T4.C2368s
            if (r0 == 0) goto L13
            r0 = r8
            T4.s r0 = (T4.C2368s) r0
            int r1 = r0.f21071e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21071e = r1
            goto L18
        L13:
            T4.s r0 = new T4.s
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f21069c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f21071e
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            Zj.c r7 = r0.f21068b
            androidx.paging.k r0 = r0.f21067a
            p020ai.r.b(r8)
            r8 = r7
            r7 = r0
            goto L47
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            p020ai.r.b(r8)
            r0.f21067a = r7
            Zj.c r8 = r7.f32779b
            r0.f21068b = r8
            r0.f21071e = r3
            java.lang.Object r0 = r8.a(r0)
            if (r0 != r1) goto L47
            return r1
        L47:
            r0 = 0
            androidx.paging.l<T> r1 = r7.f32778a     // Catch: java.lang.Throwable -> L83
            java.util.List r1 = r1.b()     // Catch: java.lang.Throwable -> L83
            int r7 = r7.f32780c     // Catch: java.lang.Throwable -> L83
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L83
            int r7 = r7 - r2
            int r7 = r7 + r3
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L83
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L83
            r3 = 10
            int r3 = p042bi.p.A(r1, r3)     // Catch: java.lang.Throwable -> L83
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L83
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L83
            r3 = 0
        L68:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Throwable -> L83
            if (r4 == 0) goto L89
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Throwable -> L83
            int r5 = r3 + 1
            if (r3 < 0) goto L85
            androidx.paging.C r4 = (androidx.paging.C) r4     // Catch: java.lang.Throwable -> L83
            bi.A r6 = new bi.A     // Catch: java.lang.Throwable -> L83
            int r3 = r3 + r7
            r6.<init>(r3, r4)     // Catch: java.lang.Throwable -> L83
            r2.add(r6)     // Catch: java.lang.Throwable -> L83
            r3 = r5
            goto L68
        L83:
            r7 = move-exception
            goto L8d
        L85:
            p042bi.o.z()     // Catch: java.lang.Throwable -> L83
            throw r0     // Catch: java.lang.Throwable -> L83
        L89:
            r8.b(r0)
            return r2
        L8d:
            r8.b(r0)
            throw r7
    }

    public final java.lang.Object b(p042bi.A r5, p150gi.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof T4.C2369t
            if (r0 == 0) goto L13
            r0 = r6
            T4.t r0 = (T4.C2369t) r0
            int r1 = r0.f21083f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21083f = r1
            goto L18
        L13:
            T4.t r0 = new T4.t
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f21081d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f21083f
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            Zj.c r4 = r0.f21080c
            bi.A r5 = r0.f21079b
            androidx.paging.k r0 = r0.f21078a
            p020ai.r.b(r6)
            r6 = r4
            r4 = r0
            goto L4b
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            p020ai.r.b(r6)
            r0.f21078a = r4
            r0.f21079b = r5
            Zj.c r6 = r4.f32779b
            r0.f21080c = r6
            r0.f21083f = r3
            java.lang.Object r0 = r6.a(r0)
            if (r0 != r1) goto L4b
            return r1
        L4b:
            r0 = 0
            int r1 = r5.f36208a     // Catch: java.lang.Throwable -> L61
            r4.f32780c = r1     // Catch: java.lang.Throwable -> L61
            androidx.paging.l<T> r4 = r4.f32778a     // Catch: java.lang.Throwable -> L61
            T r5 = r5.f36209b     // Catch: java.lang.Throwable -> L61
            androidx.paging.C r5 = (androidx.paging.C) r5     // Catch: java.lang.Throwable -> L61
            r4.a(r5)     // Catch: java.lang.Throwable -> L61
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L61
            r6.b(r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L61:
            r4 = move-exception
            r6.b(r0)
            throw r4
    }
}
