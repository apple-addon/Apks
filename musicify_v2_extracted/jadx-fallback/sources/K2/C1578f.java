package K2;

/* JADX INFO: renamed from: K2.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataMigrationInitializer$Companion$getInitializer$1", f = "DataMigrationInitializer.kt", l = {33}, m = "invokeSuspend")
public final class C1578f extends p150gi.i implements p308oi.p<K2.X<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f9986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.List<K2.InterfaceC1577e<java.lang.Object>> f9987c;

    public C1578f(java.util.List<? extends K2.InterfaceC1577e<java.lang.Object>> r1, kotlin.coroutines.Continuation<? super K2.C1578f> r2) {
            r0 = this;
            r0.f9987c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            K2.f r0 = new K2.f
            java.util.List<K2.e<java.lang.Object>> r1 = r1.f9987c
            r0.<init>(r1, r3)
            r0.f9986b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(K2.X<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            K2.X r1 = (K2.X) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            K2.f r0 = (K2.C1578f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f9985a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L27
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            java.lang.Object r4 = r3.f9986b
            K2.X r4 = (K2.X) r4
            r3.f9985a = r2
            java.util.List<K2.e<java.lang.Object>> r1 = r3.f9987c
            java.lang.Object r3 = Gj.C1149a.e(r1, r4, r3)
            if (r3 != r0) goto L27
            return r0
        L27:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
