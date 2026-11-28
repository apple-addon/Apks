package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f31495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p353r3.b f31496b;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B#\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\nJ\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\rJ\u0006\u0010\u000e\u001a\u00020\fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/lifecycle/SavedStateHandle$SavingStateLiveData;", "T", "Landroidx/lifecycle/MutableLiveData;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "key", "", "value", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Ljava/lang/String;Ljava/lang/Object;)V", "(Landroidx/lifecycle/SavedStateHandle;Ljava/lang/String;)V", "setValue", "", "(Ljava/lang/Object;)V", "detach", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SavingStateLiveData<T> extends androidx.lifecycle.MutableLiveData<T> {
        private androidx.lifecycle.SavedStateHandle handle;
        private java.lang.String key;

        public SavingStateLiveData(androidx.lifecycle.SavedStateHandle r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.key = r3
                r1.handle = r2
                return
        }

        public SavingStateLiveData(androidx.lifecycle.SavedStateHandle r2, java.lang.String r3, T r4) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>(r4)
                r1.key = r3
                r1.handle = r2
                return
        }

        public final void detach() {
                r1 = this;
                r0 = 0
                r1.handle = r0
                return
        }

        @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.H
        public void setValue(T r3) {
                r2 = this;
                androidx.lifecycle.SavedStateHandle r0 = r2.handle
                if (r0 == 0) goto Ld
                r3.b r0 = r0.f31496b
                if (r0 == 0) goto Ld
                java.lang.String r1 = r2.key
                r0.a(r1, r3)
            Ld:
                super.setValue(r3)
                return
        }
    }

    public SavedStateHandle() {
            r2 = this;
            r2.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r2.f31495a = r0
            r3.b r0 = new r3.b
            bi.y r1 = p042bi.y.f36259a
            r0.<init>(r1)
            r2.f31496b = r0
            return
    }

    public SavedStateHandle(p064ci.c r2) {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f31495a = r0
            r3.b r0 = new r3.b
            r0.<init>(r2)
            r1.f31496b = r0
            return
    }

    public final <T> T a(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.b r3 = r3.f31496b
            java.util.LinkedHashMap r0 = r3.f74673a
            java.util.LinkedHashMap r1 = r3.f74676d
            java.lang.Object r2 = r1.get(r4)     // Catch: java.lang.ClassCastException -> L20
            Qj.j0 r2 = (Qj.j0) r2     // Catch: java.lang.ClassCastException -> L20
            if (r2 == 0) goto L1b
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.ClassCastException -> L20
            if (r2 != 0) goto L1a
            goto L1b
        L1a:
            return r2
        L1b:
            java.lang.Object r3 = r0.get(r4)     // Catch: java.lang.ClassCastException -> L20
            return r3
        L20:
            r0.remove(r4)
            java.util.LinkedHashMap r3 = r3.f74675c
            r3.remove(r4)
            r1.remove(r4)
            r3 = 0
            return r3
    }

    public final androidx.lifecycle.SavedStateHandle.SavingStateLiveData b(java.lang.String r4, boolean r5, java.lang.Object r6) {
            r3 = this;
            r3.b r0 = r3.f31496b
            java.util.LinkedHashMap r1 = r0.f74676d
            boolean r1 = r1.containsKey(r4)
            if (r1 != 0) goto L3c
            java.util.LinkedHashMap r1 = r3.f31495a
            java.lang.Object r2 = r1.get(r4)
            if (r2 != 0) goto L39
            java.util.LinkedHashMap r0 = r0.f74673a
            boolean r2 = r0.containsKey(r4)
            if (r2 == 0) goto L25
            androidx.lifecycle.SavedStateHandle$SavingStateLiveData r5 = new androidx.lifecycle.SavedStateHandle$SavingStateLiveData
            java.lang.Object r6 = r0.get(r4)
            r5.<init>(r3, r4, r6)
        L23:
            r2 = r5
            goto L36
        L25:
            if (r5 == 0) goto L30
            r0.put(r4, r6)
            androidx.lifecycle.SavedStateHandle$SavingStateLiveData r5 = new androidx.lifecycle.SavedStateHandle$SavingStateLiveData
            r5.<init>(r3, r4, r6)
            goto L23
        L30:
            androidx.lifecycle.SavedStateHandle$SavingStateLiveData r5 = new androidx.lifecycle.SavedStateHandle$SavingStateLiveData
            r5.<init>(r3, r4)
            goto L23
        L36:
            r1.put(r4, r2)
        L39:
            androidx.lifecycle.SavedStateHandle$SavingStateLiveData r2 = (androidx.lifecycle.SavedStateHandle.SavingStateLiveData) r2
            return r2
        L3c:
            java.lang.String r3 = "StateFlow and LiveData are mutually exclusive for the same key. Please use either 'getMutableStateFlow' or 'getLiveData' for key '"
            java.lang.String r5 = "', but not both."
            java.lang.String r3 = F9.j.c(r3, r4, r5)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public final void c(java.lang.String r3, java.lang.Comparable r4) {
            r2 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r3, r0)
            if (r4 == 0) goto L50
            java.util.List<java.lang.Class<? extends java.lang.Object>> r0 = p353r3.c.f74678a
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L18
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L2f
        L18:
            java.util.Iterator r0 = r0.iterator()
        L1c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r0.next()
            java.lang.Class r1 = (java.lang.Class) r1
            boolean r1 = r1.isInstance(r4)
            if (r1 == 0) goto L1c
            goto L52
        L2f:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Can't put value with type "
            r2.<init>(r3)
            java.lang.Class r3 = r4.getClass()
            r2.append(r3)
            java.lang.String r3 = " into saved state"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L50:
            java.util.List<java.lang.Class<? extends java.lang.Object>> r0 = p353r3.c.f74678a
        L52:
            java.util.LinkedHashMap r0 = r2.f31495a
            java.lang.Object r0 = r0.get(r3)
            boolean r1 = r0 instanceof androidx.lifecycle.MutableLiveData
            if (r1 == 0) goto L5f
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            goto L60
        L5f:
            r0 = 0
        L60:
            if (r0 == 0) goto L65
            r0.setValue(r4)
        L65:
            r3.b r2 = r2.f31496b
            r2.a(r3, r4)
            return
    }
}
