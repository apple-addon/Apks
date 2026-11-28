package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.StorageConnectionKt$readData$2", f = "StorageConnection.kt", l = {74}, m = "invokeSuspend")
public final class m0 extends p150gi.i implements p308oi.q<K2.b0<java.lang.Object>, java.lang.Boolean, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ K2.b0 f10061b;

    @Override // p308oi.q
    public final java.lang.Object invoke(K2.b0<java.lang.Object> r1, java.lang.Boolean r2, kotlin.coroutines.Continuation<java.lang.Object> r3) {
            r0 = this;
            K2.b0 r1 = (K2.b0) r1
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r2.getClass()
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            K2.m0 r0 = new K2.m0
            r2 = 3
            r0.<init>(r2, r3)
            r0.f10061b = r1
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f10060a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            return r4
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            K2.b0 r4 = r3.f10061b
            r3.f10060a = r2
            java.lang.Object r3 = r4.d(r3)
            if (r3 != r0) goto L23
            return r0
        L23:
            return r3
    }
}
