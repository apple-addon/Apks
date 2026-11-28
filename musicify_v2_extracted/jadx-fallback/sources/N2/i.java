package N2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getShouldRunMigration$1", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
public final class i extends p150gi.i implements p308oi.p<O2.e, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f12675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.Set<java.lang.String> f12676b;

    public i(java.util.Set<java.lang.String> r1, kotlin.coroutines.Continuation<? super N2.i> r2) {
            r0 = this;
            r0.f12676b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            N2.i r0 = new N2.i
            java.util.Set<java.lang.String> r1 = r1.f12676b
            r0.<init>(r1, r3)
            r0.f12675a = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O2.e r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
            r0 = this;
            O2.e r1 = (O2.e) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            N2.i r0 = (N2.i) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r4)
            java.lang.Object r4 = r3.f12675a
            O2.e r4 = (O2.e) r4
            java.util.Map r4 = r4.a()
            java.util.Set r4 = r4.keySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r4, r1)
            r0.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
        L22:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L34
            java.lang.Object r1 = r4.next()
            O2.e$a r1 = (O2.e.a) r1
            java.lang.String r1 = r1.f14422a
            r0.add(r1)
            goto L22
        L34:
            java.util.LinkedHashSet r4 = N2.j.f12677a
            r1 = 1
            java.util.Set<java.lang.String> r3 = r3.f12676b
            if (r3 != r4) goto L3c
            goto L64
        L3c:
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r4 = r3 instanceof java.util.Collection
            r2 = 0
            if (r4 == 0) goto L4e
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L4e
        L4c:
            r1 = r2
            goto L64
        L4e:
            java.util.Iterator r3 = r3.iterator()
        L52:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L4c
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            boolean r4 = r0.contains(r4)
            if (r4 != 0) goto L52
        L64:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
            return r3
    }
}
