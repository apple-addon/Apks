package M2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b<T> implements K2.InterfaceC1577e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N2.i f11965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N2.h f11966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.Context f11967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f11968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p020ai.t f11969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.Set<java.lang.String> f11970f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static final boolean a(android.content.Context r1, java.lang.String r2) {
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r1 = r1.deleteSharedPreferences(r2)
                return r1
        }
    }

    /* JADX INFO: renamed from: M2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.datastore.migrations.SharedPreferencesMigration", f = "SharedPreferencesMigration.android.kt", l = {151}, m = "shouldMigrate")
    public static final class C0111b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public M2.b f11971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f11972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ M2.b<T> f11973c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11974d;

        public C0111b(M2.b r1, p150gi.c r2) {
                r0 = this;
                r0.f11973c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f11972b = r2
                int r2 = r1.f11974d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f11974d = r2
                M2.b<T> r2 = r1.f11973c
                r0 = 0
                java.lang.Object r1 = r2.f(r0, r1)
                return r1
        }
    }

    public b(p308oi.a r1, java.util.Set r2, N2.i r3, N2.h r4, android.content.Context r5, java.lang.String r6) {
            r0 = this;
            r0.<init>()
            r0.f11965a = r3
            r0.f11966b = r4
            r0.f11967c = r5
            r0.f11968d = r6
            ai.t r1 = p020ai.l.b(r1)
            r0.f11969e = r1
            java.util.LinkedHashSet r1 = M2.c.f11975a
            if (r2 != r1) goto L17
            r1 = 0
            goto L1d
        L17:
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Set r1 = p042bi.v.Q0(r2)
        L1d:
            r0.f11970f = r1
            return
    }

    @Override // K2.InterfaceC1577e
    public final kotlin.Unit e() throws java.io.IOException {
            r5 = this;
            ai.t r0 = r5.f11969e
            java.lang.Object r1 = r0.getValue()
            android.content.SharedPreferences r1 = (android.content.SharedPreferences) r1
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.util.Set<java.lang.String> r2 = r5.f11970f
            if (r2 != 0) goto L14
            r1.clear()
            goto L2b
        L14:
            r3 = r2
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L1b:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L2b
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            r1.remove(r4)
            goto L1b
        L2b:
            boolean r1 = r1.commit()
            if (r1 == 0) goto L54
            java.lang.Object r0 = r0.getValue()
            android.content.SharedPreferences r0 = (android.content.SharedPreferences) r0
            java.util.Map r0 = r0.getAll()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L4c
            android.content.Context r0 = r5.f11967c
            if (r0 == 0) goto L4c
            java.lang.String r5 = r5.f11968d
            if (r5 == 0) goto L4c
            M2.b.a.a(r0, r5)
        L4c:
            if (r2 == 0) goto L51
            r2.clear()
        L51:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L54:
            java.io.IOException r5 = new java.io.IOException
            java.lang.String r0 = "Unable to delete migrated keys from SharedPreferences."
            r5.<init>(r0)
            throw r5
    }

    @Override // K2.InterfaceC1577e
    public final java.lang.Object f(T r5, kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
            r4 = this;
            boolean r0 = r6 instanceof M2.b.C0111b
            if (r0 == 0) goto L13
            r0 = r6
            M2.b$b r0 = (M2.b.C0111b) r0
            int r1 = r0.f11974d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11974d = r1
            goto L1a
        L13:
            M2.b$b r0 = new M2.b$b
            gi.c r6 = (p150gi.c) r6
            r0.<init>(r4, r6)
        L1a:
            java.lang.Object r6 = r0.f11972b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f11974d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            M2.b r4 = r0.f11971a
            p020ai.r.b(r6)
            goto L43
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r6)
            r0.f11971a = r4
            r0.f11974d = r3
            N2.i r6 = r4.f11965a
            java.lang.Object r6 = r6.invoke(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            if (r5 != 0) goto L4e
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4e:
            java.util.Set<java.lang.String> r5 = r4.f11970f
            ai.t r4 = r4.f11969e
            r6 = 0
            if (r5 != 0) goto L6d
            java.lang.Object r4 = r4.getValue()
            android.content.SharedPreferences r4 = (android.content.SharedPreferences) r4
            java.util.Map r4 = r4.getAll()
            java.lang.String r5 = "sharedPrefs.all"
            kotlin.jvm.internal.l.f(r4, r5)
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L6b
            goto L99
        L6b:
            r3 = r6
            goto L99
        L6d:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.lang.Object r4 = r4.getValue()
            android.content.SharedPreferences r4 = (android.content.SharedPreferences) r4
            boolean r0 = r5 instanceof java.util.Collection
            if (r0 == 0) goto L83
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L83
            goto L6b
        L83:
            java.util.Iterator r5 = r5.iterator()
        L87:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r5.next()
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r4.contains(r0)
            if (r0 == 0) goto L87
        L99:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            return r4
    }

    @Override // K2.InterfaceC1577e
    public final java.lang.Object g(java.lang.Object r4, K2.C1580h r5) {
            r3 = this;
            M2.d r0 = new M2.d
            ai.t r1 = r3.f11969e
            java.lang.Object r1 = r1.getValue()
            android.content.SharedPreferences r1 = (android.content.SharedPreferences) r1
            java.util.Set<java.lang.String> r2 = r3.f11970f
            r0.<init>(r1, r2)
            N2.h r3 = r3.f11966b
            java.lang.Object r3 = r3.invoke(r0, r4, r5)
            return r3
    }
}
