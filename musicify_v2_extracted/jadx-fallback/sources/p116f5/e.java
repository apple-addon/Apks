package p116f5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements p295o5.a, Zj.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p295o5.a f57928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zj.a f57929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p108ei.e f57930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Throwable f57931d;

    public e(p295o5.a r3) {
            r2 = this;
            Zj.c r0 = Zj.d.a()
            java.lang.String r1 = "delegate"
            kotlin.jvm.internal.l.g(r3, r1)
            r2.<init>()
            r2.f57928a = r3
            r2.f57929b = r0
            return
    }

    @Override // p295o5.a
    public final p295o5.c J0(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "sql"
            kotlin.jvm.internal.l.g(r2, r0)
            o5.a r1 = r1.f57928a
            o5.c r1 = r1.J0(r2)
            return r1
    }

    @Override // Zj.a
    public final java.lang.Object a(kotlin.coroutines.Continuation r1) {
            r0 = this;
            Zj.a r0 = r0.f57929b
            java.lang.Object r0 = r0.a(r1)
            return r0
    }

    @Override // Zj.a
    public final void b(java.lang.Object r1) {
            r0 = this;
            r1 = 0
            Zj.a r0 = r0.f57929b
            r0.b(r1)
            return
    }

    public final void c(java.lang.StringBuilder r5) {
            r4 = this;
            ei.e r0 = r4.f57930c
            r1 = 10
            if (r0 != 0) goto L14
            java.lang.Throwable r0 = r4.f57931d
            if (r0 == 0) goto Lb
            goto L14
        Lb:
            java.lang.String r4 = "\t\tStatus: Free connection"
            r5.append(r4)
            r5.append(r1)
            return
        L14:
            java.lang.String r0 = "\t\tStatus: Acquired connection"
            r5.append(r0)
            r5.append(r1)
            ei.e r0 = r4.f57930c
            if (r0 == 0) goto L34
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "\t\tCoroutine: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r5.append(r0)
            r5.append(r1)
        L34:
            java.lang.Throwable r4 = r4.f57931d
            if (r4 == 0) goto L7b
            java.lang.String r0 = "\t\tAcquired:"
            r5.append(r0)
            r5.append(r1)
            java.lang.String r4 = L0.a.w(r4)
            Gj.z r0 = new Gj.z
            r0.<init>(r4)
            java.util.List r4 = Fj.t.M(r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r0 = 1
            java.util.List r4 = p042bi.v.V(r4, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L5a:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r4.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "\t\t"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r5.append(r0)
            r5.append(r1)
            goto L5a
        L7b:
            return
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
            r0 = this;
            o5.a r0 = r0.f57928a
            r0.close()
            return
    }

    public final java.lang.String toString() {
            r0 = this;
            o5.a r0 = r0.f57928a
            java.lang.String r0 = r0.toString()
            return r0
    }
}
