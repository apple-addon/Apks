package p195j3;

/* JADX INFO: renamed from: j3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.session.InteractiveFrameClock$onNewAwaiters$2", f = "InteractiveFrameClock.kt", l = {114, 117}, m = "invokeSuspend", v = 1)
public final class C5086f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.E f60059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.E f60060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p195j3.C5088h f60061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f60062e;

    public C5086f(kotlin.jvm.internal.E r1, kotlin.jvm.internal.E r2, p195j3.C5088h r3, long r4, kotlin.coroutines.Continuation<? super p195j3.C5086f> r6) {
            r0 = this;
            r0.f60059b = r1
            r0.f60060c = r2
            r0.f60061d = r3
            r0.f60062e = r4
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            j3.f r0 = new j3.f
            j3.h r3 = r7.f60061d
            long r4 = r7.f60062e
            kotlin.jvm.internal.E r1 = r7.f60059b
            kotlin.jvm.internal.E r2 = r7.f60060c
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            j3.f r0 = (p195j3.C5086f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f60058a
            j3.h r2 = r9.f60061d
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r10)
            goto L61
        L12:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L1a:
            p020ai.r.b(r10)
            goto L36
        L1e:
            p020ai.r.b(r10)
            kotlin.jvm.internal.E r10 = r9.f60059b
            long r5 = r10.f62968a
            kotlin.jvm.internal.E r10 = r9.f60060c
            long r7 = r10.f62968a
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 < 0) goto L53
            r9.f60058a = r4
            java.lang.Object r10 = p221k8.V.f(r9)
            if (r10 != r0) goto L36
            goto L60
        L36:
            long r9 = r9.f60062e
            z0.e r0 = r2.f60071f
            r0.getClass()
            z0.d r1 = new z0.d
            r1.<init>(r9)
            H0.c<z0.e$a<?>> r0 = r0.f86010b
            r0.b(r1)
            java.lang.Object r0 = r2.f60072g
            monitor-enter(r0)
            r2.f60074j = r9     // Catch: java.lang.Throwable -> L50
            kotlin.Unit r9 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L50
            monitor-exit(r0)
            goto L84
        L50:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
        L53:
            long r7 = r7 - r5
            r4 = 1000000(0xf4240, double:4.940656E-318)
            long r7 = r7 / r4
            r9.f60058a = r3
            java.lang.Object r9 = Nj.S.b(r7, r9)
            if (r9 != r0) goto L61
        L60:
            return r0
        L61:
            Qa.b r9 = r2.f60070e
            java.lang.Object r9 = r9.invoke()
            java.lang.Number r9 = (java.lang.Number) r9
            long r9 = r9.longValue()
            z0.e r0 = r2.f60071f
            r0.getClass()
            z0.d r1 = new z0.d
            r1.<init>(r9)
            H0.c<z0.e$a<?>> r0 = r0.f86010b
            r0.b(r1)
            java.lang.Object r0 = r2.f60072g
            monitor-enter(r0)
            r2.f60074j = r9     // Catch: java.lang.Throwable -> L87
            kotlin.Unit r9 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L87
            monitor-exit(r0)
        L84:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L87:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
    }
}
