package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J extends androidx.lifecycle.b0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.fragment.app.J.a f30938g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, androidx.fragment.app.ComponentCallbacksC2867o> f30939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, androidx.fragment.app.J> f30940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, androidx.lifecycle.f0> f30941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f30943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30944f;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.lifecycle.e0.c {
        @Override // androidx.lifecycle.e0.c
        public final <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r1) {
                r0 = this;
                androidx.fragment.app.J r0 = new androidx.fragment.app.J
                r1 = 1
                r0.<init>(r1)
                return r0
        }
    }

    static {
            androidx.fragment.app.J$a r0 = new androidx.fragment.app.J$a
            r0.<init>()
            androidx.fragment.app.J.f30938g = r0
            return
    }

    public J(boolean r2) {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f30939a = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f30940b = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f30941c = r0
            r0 = 0
            r1.f30943e = r0
            r1.f30944f = r0
            r1.f30942d = r2
            return
    }

    public final void a(androidx.fragment.app.ComponentCallbacksC2867o r3) {
            r2 = this;
            boolean r0 = r2.f30944f
            r1 = 2
            if (r0 == 0) goto L9
            androidx.fragment.app.G.M(r1)
            return
        L9:
            java.util.HashMap<java.lang.String, androidx.fragment.app.o> r2 = r2.f30939a
            java.lang.String r0 = r3.mWho
            boolean r0 = r2.containsKey(r0)
            if (r0 == 0) goto L14
            goto L22
        L14:
            java.lang.String r0 = r3.mWho
            r2.put(r0, r3)
            boolean r2 = androidx.fragment.app.G.M(r1)
            if (r2 == 0) goto L22
            r3.toString()
        L22:
            return
    }

    public final void b(java.lang.String r5, boolean r6) {
            r4 = this;
            java.util.HashMap<java.lang.String, androidx.fragment.app.J> r0 = r4.f30940b
            java.lang.Object r1 = r0.get(r5)
            androidx.fragment.app.J r1 = (androidx.fragment.app.J) r1
            if (r1 == 0) goto L39
            if (r6 == 0) goto L33
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.HashMap<java.lang.String, androidx.fragment.app.J> r2 = r1.f30940b
            java.util.Set r2 = r2.keySet()
            r6.addAll(r2)
            java.util.Iterator r6 = r6.iterator()
        L1e:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L33
            java.lang.Object r2 = r6.next()
            java.lang.String r2 = (java.lang.String) r2
            r3 = 3
            androidx.fragment.app.G.M(r3)
            r3 = 1
            r1.b(r2, r3)
            goto L1e
        L33:
            r1.onCleared()
            r0.remove(r5)
        L39:
            java.util.HashMap<java.lang.String, androidx.lifecycle.f0> r4 = r4.f30941c
            java.lang.Object r6 = r4.get(r5)
            androidx.lifecycle.f0 r6 = (androidx.lifecycle.f0) r6
            if (r6 == 0) goto L49
            r6.a()
            r4.remove(r5)
        L49:
            return
    }

    public final void c(androidx.fragment.app.ComponentCallbacksC2867o r3) {
            r2 = this;
            boolean r0 = r2.f30944f
            r1 = 2
            if (r0 == 0) goto L9
            androidx.fragment.app.G.M(r1)
            return
        L9:
            java.util.HashMap<java.lang.String, androidx.fragment.app.o> r2 = r2.f30939a
            java.lang.String r0 = r3.mWho
            java.lang.Object r2 = r2.remove(r0)
            if (r2 == 0) goto L1c
            boolean r2 = androidx.fragment.app.G.M(r1)
            if (r2 == 0) goto L1c
            r3.toString()
        L1c:
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L31
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<androidx.fragment.app.J> r3 = androidx.fragment.app.J.class
            if (r3 == r2) goto L10
            goto L31
        L10:
            androidx.fragment.app.J r5 = (androidx.fragment.app.J) r5
            java.util.HashMap<java.lang.String, androidx.fragment.app.o> r2 = r4.f30939a
            java.util.HashMap<java.lang.String, androidx.fragment.app.o> r3 = r5.f30939a
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L31
            java.util.HashMap<java.lang.String, androidx.fragment.app.J> r2 = r4.f30940b
            java.util.HashMap<java.lang.String, androidx.fragment.app.J> r3 = r5.f30940b
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L31
            java.util.HashMap<java.lang.String, androidx.lifecycle.f0> r4 = r4.f30941c
            java.util.HashMap<java.lang.String, androidx.lifecycle.f0> r5 = r5.f30941c
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L31
            return r0
        L31:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            java.util.HashMap<java.lang.String, androidx.fragment.app.o> r0 = r2.f30939a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.util.HashMap<java.lang.String, androidx.fragment.app.J> r1 = r2.f30940b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.util.HashMap<java.lang.String, androidx.lifecycle.f0> r2 = r2.f30941c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    @Override // androidx.lifecycle.b0
    public final void onCleared() {
            r1 = this;
            r0 = 3
            boolean r0 = androidx.fragment.app.G.M(r0)
            if (r0 == 0) goto La
            r1.toString()
        La:
            r0 = 1
            r1.f30943e = r0
            return
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FragmentManagerViewModel{"
            r0.<init>(r1)
            int r1 = java.lang.System.identityHashCode(r4)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = "} Fragments ("
            r0.append(r1)
            java.util.HashMap<java.lang.String, androidx.fragment.app.o> r1 = r4.f30939a
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        L21:
            boolean r2 = r1.hasNext()
            java.lang.String r3 = ", "
            if (r2 == 0) goto L3a
            java.lang.Object r2 = r1.next()
            r0.append(r2)
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L21
            r0.append(r3)
            goto L21
        L3a:
            java.lang.String r1 = ") Child Non Config ("
            r0.append(r1)
            java.util.HashMap<java.lang.String, androidx.fragment.app.J> r1 = r4.f30940b
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
        L49:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L62
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            r0.append(r2)
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L49
            r0.append(r3)
            goto L49
        L62:
            java.lang.String r1 = ") ViewModelStores ("
            r0.append(r1)
            java.util.HashMap<java.lang.String, androidx.lifecycle.f0> r4 = r4.f30941c
            java.util.Set r4 = r4.keySet()
            java.util.Iterator r4 = r4.iterator()
        L71:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L8a
            java.lang.Object r1 = r4.next()
            java.lang.String r1 = (java.lang.String) r1
            r0.append(r1)
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L71
            r0.append(r3)
            goto L71
        L8a:
            r4 = 41
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
