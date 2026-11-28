package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList<androidx.fragment.app.ComponentCallbacksC2867o> f30975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, androidx.fragment.app.O> f30976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, android.os.Bundle> f30977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.fragment.app.J f30978d;

    public Q() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f30975a = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f30976b = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f30977c = r0
            return
    }

    public final void a(androidx.fragment.app.ComponentCallbacksC2867o r3) {
            r2 = this;
            java.util.ArrayList<androidx.fragment.app.o> r0 = r2.f30975a
            boolean r0 = r0.contains(r3)
            if (r0 != 0) goto L18
            java.util.ArrayList<androidx.fragment.app.o> r0 = r2.f30975a
            monitor-enter(r0)
            java.util.ArrayList<androidx.fragment.app.o> r2 = r2.f30975a     // Catch: java.lang.Throwable -> L15
            r2.add(r3)     // Catch: java.lang.Throwable -> L15
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            r2 = 1
            r3.mAdded = r2
            return
        L15:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            throw r2
        L18:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Fragment already added: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    public final androidx.fragment.app.ComponentCallbacksC2867o b(java.lang.String r1) {
            r0 = this;
            java.util.HashMap<java.lang.String, androidx.fragment.app.O> r0 = r0.f30976b
            java.lang.Object r0 = r0.get(r1)
            androidx.fragment.app.O r0 = (androidx.fragment.app.O) r0
            if (r0 == 0) goto Ld
            androidx.fragment.app.o r0 = r0.f30964c
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final androidx.fragment.app.ComponentCallbacksC2867o c(java.lang.String r2) {
            r1 = this;
            java.util.HashMap<java.lang.String, androidx.fragment.app.O> r1 = r1.f30976b
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        La:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L21
            java.lang.Object r0 = r1.next()
            androidx.fragment.app.O r0 = (androidx.fragment.app.O) r0
            if (r0 == 0) goto La
            androidx.fragment.app.o r0 = r0.f30964c
            androidx.fragment.app.o r0 = r0.findFragmentByWho(r2)
            if (r0 == 0) goto La
            return r0
        L21:
            r1 = 0
            return r1
    }

    public final java.util.ArrayList d() {
            r2 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.HashMap<java.lang.String, androidx.fragment.app.O> r2 = r2.f30976b
            java.util.Collection r2 = r2.values()
            java.util.Iterator r2 = r2.iterator()
        Lf:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L21
            java.lang.Object r1 = r2.next()
            androidx.fragment.app.O r1 = (androidx.fragment.app.O) r1
            if (r1 == 0) goto Lf
            r0.add(r1)
            goto Lf
        L21:
            return r0
    }

    public final java.util.ArrayList e() {
            r2 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.HashMap<java.lang.String, androidx.fragment.app.O> r2 = r2.f30976b
            java.util.Collection r2 = r2.values()
            java.util.Iterator r2 = r2.iterator()
        Lf:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L28
            java.lang.Object r1 = r2.next()
            androidx.fragment.app.O r1 = (androidx.fragment.app.O) r1
            if (r1 == 0) goto L23
            androidx.fragment.app.o r1 = r1.f30964c
            r0.add(r1)
            goto Lf
        L23:
            r1 = 0
            r0.add(r1)
            goto Lf
        L28:
            return r0
    }

    public final java.util.List<androidx.fragment.app.ComponentCallbacksC2867o> f() {
            r2 = this;
            java.util.ArrayList<androidx.fragment.app.o> r0 = r2.f30975a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            return r2
        Lb:
            java.util.ArrayList<androidx.fragment.app.o> r0 = r2.f30975a
            monitor-enter(r0)
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L17
            java.util.ArrayList<androidx.fragment.app.o> r2 = r2.f30975a     // Catch: java.lang.Throwable -> L17
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            return r1
        L17:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            throw r2
    }

    public final void g(androidx.fragment.app.O r4) {
            r3 = this;
            androidx.fragment.app.o r0 = r4.f30964c
            java.lang.String r1 = r0.mWho
            java.util.HashMap<java.lang.String, androidx.fragment.app.O> r2 = r3.f30976b
            java.lang.Object r1 = r2.get(r1)
            if (r1 == 0) goto Ld
            return
        Ld:
            java.lang.String r1 = r0.mWho
            r2.put(r1, r4)
            boolean r4 = r0.mRetainInstanceChangedWhileDetached
            if (r4 == 0) goto L28
            boolean r4 = r0.mRetainInstance
            if (r4 == 0) goto L20
            androidx.fragment.app.J r3 = r3.f30978d
            r3.a(r0)
            goto L25
        L20:
            androidx.fragment.app.J r3 = r3.f30978d
            r3.c(r0)
        L25:
            r3 = 0
            r0.mRetainInstanceChangedWhileDetached = r3
        L28:
            r3 = 2
            boolean r3 = androidx.fragment.app.G.M(r3)
            if (r3 == 0) goto L32
            r0.toString()
        L32:
            return
    }

    public final void h(androidx.fragment.app.O r3) {
            r2 = this;
            androidx.fragment.app.o r0 = r3.f30964c
            boolean r1 = r0.mRetainInstance
            if (r1 == 0) goto Lb
            androidx.fragment.app.J r1 = r2.f30978d
            r1.c(r0)
        Lb:
            java.util.HashMap<java.lang.String, androidx.fragment.app.O> r2 = r2.f30976b
            java.lang.String r1 = r0.mWho
            java.lang.Object r1 = r2.get(r1)
            if (r1 == r3) goto L16
            goto L2c
        L16:
            java.lang.String r3 = r0.mWho
            r1 = 0
            java.lang.Object r2 = r2.put(r3, r1)
            androidx.fragment.app.O r2 = (androidx.fragment.app.O) r2
            if (r2 != 0) goto L22
            goto L2c
        L22:
            r2 = 2
            boolean r2 = androidx.fragment.app.G.M(r2)
            if (r2 == 0) goto L2c
            r0.toString()
        L2c:
            return
    }

    public final android.os.Bundle i(java.lang.String r1, android.os.Bundle r2) {
            r0 = this;
            java.util.HashMap<java.lang.String, android.os.Bundle> r0 = r0.f30977c
            if (r2 == 0) goto Lb
            java.lang.Object r0 = r0.put(r1, r2)
            android.os.Bundle r0 = (android.os.Bundle) r0
            return r0
        Lb:
            java.lang.Object r0 = r0.remove(r1)
            android.os.Bundle r0 = (android.os.Bundle) r0
            return r0
    }
}
