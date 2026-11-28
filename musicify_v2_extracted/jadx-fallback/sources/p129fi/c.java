package p129fi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p f58173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.coroutines.Continuation f58174c;

    public c(kotlin.coroutines.Continuation r1, p108ei.e r2, p308oi.p r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f58173b = r3
            r0.f58174c = r4
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f58172a
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L16
            if (r0 != r2) goto Le
            r3.f58172a = r1
            p020ai.r.b(r4)
            return r4
        Le:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "This coroutine had already completed"
            r3.<init>(r4)
            throw r3
        L16:
            r3.f58172a = r2
            p020ai.r.b(r4)
            oi.p r4 = r3.f58173b
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>"
            kotlin.jvm.internal.l.e(r4, r0)
            kotlin.jvm.internal.J.d(r1, r4)
            kotlin.coroutines.Continuation r0 = r3.f58174c
            java.lang.Object r3 = r4.invoke(r0, r3)
            return r3
    }
}
