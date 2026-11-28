package K2;

/* JADX INFO: renamed from: K2.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2", f = "DataStoreImpl.kt", l = {370, 371}, m = "invokeSuspend")
public final class C1597z extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super K2.C1576d<java.lang.Object>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f10133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f10135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K2.C1585m<java.lang.Object> f10136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10137e;

    public C1597z(K2.C1585m<java.lang.Object> r1, int r2, kotlin.coroutines.Continuation<? super K2.C1597z> r3) {
            r0 = this;
            r0.f10136d = r1
            r0.f10137e = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            K2.z r0 = new K2.z
            K2.m<java.lang.Object> r1 = r2.f10136d
            int r2 = r2.f10137e
            r0.<init>(r1, r2, r4)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r2 = r3.booleanValue()
            r0.f10135c = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super K2.C1576d<java.lang.Object>> r2) {
            r0 = this;
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r1.booleanValue()
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            K2.z r0 = (K2.C1597z) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f10134b
            K2.m<java.lang.Object> r2 = r6.f10136d
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            java.lang.Object r6 = r6.f10133a
            p020ai.r.b(r7)
            goto L46
        L14:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1c:
            boolean r1 = r6.f10135c
            p020ai.r.b(r7)
            goto L32
        L22:
            p020ai.r.b(r7)
            boolean r1 = r6.f10135c
            r6.f10135c = r1
            r6.f10134b = r4
            java.lang.Object r7 = r2.i(r6)
            if (r7 != r0) goto L32
            goto L42
        L32:
            if (r1 == 0) goto L4d
            K2.Y r1 = r2.g()
            r6.f10133a = r7
            r6.f10134b = r3
            java.lang.Integer r6 = r1.getVersion()
            if (r6 != r0) goto L43
        L42:
            return r0
        L43:
            r5 = r7
            r7 = r6
            r6 = r5
        L46:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            goto L52
        L4d:
            int r6 = r6.f10137e
            r5 = r7
            r7 = r6
            r6 = r5
        L52:
            K2.d r0 = new K2.d
            if (r6 == 0) goto L5b
            int r1 = r6.hashCode()
            goto L5c
        L5b:
            r1 = 0
        L5c:
            r0.<init>(r1, r7, r6)
            return r0
    }
}
