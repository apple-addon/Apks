package N2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getMigrationFunction$1", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
public final class h extends p150gi.i implements p308oi.q<M2.d, O2.e, kotlin.coroutines.Continuation<? super O2.e>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ M2.d f12673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ O2.e f12674b;

    @Override // p308oi.q
    public final java.lang.Object invoke(M2.d r2, O2.e r3, kotlin.coroutines.Continuation<? super O2.e> r4) {
            r1 = this;
            M2.d r2 = (M2.d) r2
            O2.e r3 = (O2.e) r3
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            N2.h r1 = new N2.h
            r0 = 3
            r1.<init>(r0, r4)
            r1.f12673a = r2
            r1.f12674b = r3
            kotlin.Unit r2 = kotlin.Unit.f62964a
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r7)
            M2.d r7 = r6.f12673a
            O2.e r6 = r6.f12674b
            java.util.Map r0 = r6.a()
            java.util.Set r0 = r0.keySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L22:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L34
            java.lang.Object r2 = r0.next()
            O2.e$a r2 = (O2.e.a) r2
            java.lang.String r2 = r2.f14422a
            r1.add(r2)
            goto L22
        L34:
            android.content.SharedPreferences r0 = r7.f11976a
            java.util.Map r0 = r0.getAll()
            java.lang.String r2 = "prefs.all"
            kotlin.jvm.internal.l.f(r0, r2)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L4c:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L76
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.util.Set<java.lang.String> r5 = r7.f11977b
            if (r5 == 0) goto L67
            boolean r4 = r5.contains(r4)
            goto L68
        L67:
            r4 = 1
        L68:
            if (r4 == 0) goto L4c
            java.lang.Object r4 = r3.getKey()
            java.lang.Object r3 = r3.getValue()
            r2.put(r4, r3)
            goto L4c
        L76:
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            int r0 = r2.size()
            int r0 = p042bi.G.n(r0)
            r7.<init>(r0)
            java.util.Set r0 = r2.entrySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L8d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Laf
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            boolean r4 = r2 instanceof java.util.Set
            if (r4 == 0) goto Lab
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Set r2 = p042bi.v.R0(r2)
        Lab:
            r7.put(r3, r2)
            goto L8d
        Laf:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        Lbc:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto Le0
            java.lang.Object r2 = r7.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            boolean r3 = r1.contains(r3)
            if (r3 != 0) goto Lbc
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            r0.put(r3, r2)
            goto Lbc
        Le0:
            O2.a r6 = r6.d()
            java.util.Set r7 = r0.entrySet()
            java.util.Iterator r7 = r7.iterator()
        Lec:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L157
            java.lang.Object r0 = r7.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            boolean r2 = r0 instanceof java.lang.Boolean
            if (r2 == 0) goto L10e
            O2.e$a r1 = O2.h.a(r1)
            r6.i(r1, r0)
            goto Lec
        L10e:
            boolean r2 = r0 instanceof java.lang.Float
            if (r2 == 0) goto L120
            java.lang.String r2 = "name"
            kotlin.jvm.internal.l.g(r1, r2)
            O2.e$a r2 = new O2.e$a
            r2.<init>(r1)
            r6.i(r2, r0)
            goto Lec
        L120:
            boolean r2 = r0 instanceof java.lang.Integer
            if (r2 == 0) goto L12c
            O2.e$a r1 = O2.h.b(r1)
            r6.i(r1, r0)
            goto Lec
        L12c:
            boolean r2 = r0 instanceof java.lang.Long
            if (r2 == 0) goto L138
            O2.e$a r1 = O2.h.c(r1)
            r6.i(r1, r0)
            goto Lec
        L138:
            boolean r2 = r0 instanceof java.lang.String
            if (r2 == 0) goto L144
            O2.e$a r1 = O2.h.d(r1)
            r6.i(r1, r0)
            goto Lec
        L144:
            boolean r2 = r0 instanceof java.util.Set
            if (r2 == 0) goto Lec
            O2.e$a r1 = O2.h.e(r1)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>"
            kotlin.jvm.internal.l.e(r0, r2)
            java.util.Set r0 = (java.util.Set) r0
            r6.i(r1, r0)
            goto Lec
        L157:
            O2.a r6 = r6.e()
            return r6
    }
}
