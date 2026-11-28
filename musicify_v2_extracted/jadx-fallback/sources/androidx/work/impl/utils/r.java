package androidx.work.impl.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.impl.utils.WorkForegroundKt$workForeground$2", f = "WorkForeground.kt", l = {42, 50}, m = "invokeSuspend")
public final class r extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Void>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.work.c f34119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U5.z f34120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.utils.u f34121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f34122e;

    public r(androidx.work.c r1, U5.z r2, androidx.work.impl.utils.u r3, android.content.Context r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f34119b = r1
            r0.f34120c = r2
            r0.f34121d = r3
            r0.f34122e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            androidx.work.impl.utils.r r0 = new androidx.work.impl.utils.r
            androidx.work.impl.utils.u r3 = r6.f34121d
            androidx.work.c r1 = r6.f34119b
            U5.z r2 = r6.f34120c
            android.content.Context r4 = r6.f34122e
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Void> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.work.impl.utils.r r0 = (androidx.work.impl.utils.r) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f34118a
            androidx.work.c r2 = r5.f34119b
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r6)
            return r6
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            p020ai.r.b(r6)
            goto L33
        L1e:
            p020ai.r.b(r6)
            Zf.q r6 = r2.getForegroundInfoAsync()
            java.lang.String r1 = "getForegroundInfoAsync(...)"
            kotlin.jvm.internal.l.f(r6, r1)
            r5.f34118a = r4
            java.lang.Object r6 = N5.p0.a(r6, r2, r5)
            if (r6 != r0) goto L33
            goto L56
        L33:
            M5.k r6 = (M5.k) r6
            U5.z r1 = r5.f34120c
            if (r6 == 0) goto L58
            int r1 = androidx.work.impl.utils.s.f34123a
            M5.r r1 = M5.r.a()
            r1.getClass()
            java.util.UUID r1 = r2.getId()
            androidx.work.impl.utils.u r2 = r5.f34121d
            android.content.Context r4 = r5.f34122e
            T1.c$d r6 = r2.a(r4, r1, r6)
            r5.f34118a = r3
            java.lang.Object r5 = p221k8.V.b(r6, r5)
            if (r5 != r0) goto L57
        L56:
            return r0
        L57:
            return r5
        L58:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Worker was marked important ("
            r5.<init>(r6)
            java.lang.String r6 = r1.f22171c
            java.lang.String r0 = ") but did not provide ForegroundInfo"
            java.lang.String r5 = J3.B.a(r5, r6, r0)
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r5)
            throw r6
    }
}
