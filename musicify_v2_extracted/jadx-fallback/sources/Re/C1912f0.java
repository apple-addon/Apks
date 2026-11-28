package Re;

/* JADX INFO: renamed from: Re.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1912f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReference<java.lang.String[]> f17821b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReference<java.lang.String[]> f17822c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReference<java.lang.String[]> f17823d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ee.g f17824a;

    static {
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            Re.C1912f0.f17821b = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            Re.C1912f0.f17822c = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            Re.C1912f0.f17823d = r0
            return
    }

    public C1912f0(Ee.g r1) {
            r0 = this;
            r0.<init>()
            r0.f17824a = r1
            return
    }

    public static java.lang.String d(java.lang.String r3, java.lang.String[] r4, java.lang.String[] r5, java.util.concurrent.atomic.AtomicReference<java.lang.String[]> r6) {
            p283ne.C5538m.h(r6)
            int r0 = r4.length
            int r1 = r5.length
            r2 = 0
            if (r0 != r1) goto La
            r0 = 1
            goto Lb
        La:
            r0 = r2
        Lb:
            p283ne.C5538m.b(r0)
        Le:
            int r0 = r4.length
            if (r2 >= r0) goto L57
            r0 = r4[r2]
            boolean r0 = java.util.Objects.equals(r3, r0)
            if (r0 == 0) goto L54
            monitor-enter(r6)
            java.lang.Object r3 = r6.get()     // Catch: java.lang.Throwable -> L29
            java.lang.String[] r3 = (java.lang.String[]) r3     // Catch: java.lang.Throwable -> L29
            if (r3 != 0) goto L2b
            int r3 = r5.length     // Catch: java.lang.Throwable -> L29
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L29
            r6.set(r3)     // Catch: java.lang.Throwable -> L29
            goto L2b
        L29:
            r3 = move-exception
            goto L52
        L2b:
            r0 = r3[r2]     // Catch: java.lang.Throwable -> L29
            if (r0 != 0) goto L4e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L29
            r0.<init>()     // Catch: java.lang.Throwable -> L29
            r5 = r5[r2]     // Catch: java.lang.Throwable -> L29
            r0.append(r5)     // Catch: java.lang.Throwable -> L29
            java.lang.String r5 = "("
            r0.append(r5)     // Catch: java.lang.Throwable -> L29
            r4 = r4[r2]     // Catch: java.lang.Throwable -> L29
            r0.append(r4)     // Catch: java.lang.Throwable -> L29
            java.lang.String r4 = ")"
            r0.append(r4)     // Catch: java.lang.Throwable -> L29
            java.lang.String r4 = r0.toString()     // Catch: java.lang.Throwable -> L29
            r3[r2] = r4     // Catch: java.lang.Throwable -> L29
        L4e:
            r3 = r3[r2]     // Catch: java.lang.Throwable -> L29
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L29
            return r3
        L52:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L29
            throw r3
        L54:
            int r2 = r2 + 1
            goto Le
        L57:
            return r3
    }

    public final java.lang.String a(Re.G r4) {
            r3 = this;
            Ee.g r0 = r3.f17824a
            boolean r1 = r0.a()
            if (r1 != 0) goto Ld
            java.lang.String r3 = r4.toString()
            return r3
        Ld:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "origin="
            r1.<init>(r2)
            java.lang.String r2 = r4.f17261c
            r1.append(r2)
            java.lang.String r2 = ",name="
            r1.append(r2)
            java.lang.String r2 = r4.f17259a
            java.lang.String r2 = r3.c(r2)
            r1.append(r2)
            java.lang.String r2 = ",params="
            r1.append(r2)
            Re.F r4 = r4.f17260b
            if (r4 != 0) goto L32
            r3 = 0
            goto L47
        L32:
            boolean r0 = r0.a()
            if (r0 != 0) goto L3f
            android.os.Bundle r3 = r4.f17241a
            java.lang.String r3 = r3.toString()
            goto L47
        L3f:
            android.os.Bundle r4 = r4.b0()
            java.lang.String r3 = r3.b(r4)
        L47:
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }

    public final java.lang.String b(android.os.Bundle r6) {
            r5 = this;
            if (r6 != 0) goto L4
            r5 = 0
            return r5
        L4:
            Ee.g r0 = r5.f17824a
            boolean r0 = r0.a()
            if (r0 != 0) goto L11
            java.lang.String r5 = r6.toString()
            return r5
        L11:
            java.lang.String r0 = "Bundle[{"
            java.lang.StringBuilder r0 = G3.f.c(r0)
            java.util.Set r1 = r6.keySet()
            java.util.Iterator r1 = r1.iterator()
        L1f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L77
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            int r3 = r0.length()
            r4 = 8
            if (r3 == r4) goto L38
            java.lang.String r3 = ", "
            r0.append(r3)
        L38:
            java.lang.String r3 = r5.f(r2)
            r0.append(r3)
            java.lang.String r3 = "="
            r0.append(r3)
            java.lang.Object r2 = r6.get(r2)
            boolean r3 = r2 instanceof android.os.Bundle
            if (r3 == 0) goto L55
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r2 = r5.e(r2)
            goto L73
        L55:
            boolean r3 = r2 instanceof java.lang.Object[]
            if (r3 == 0) goto L60
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            java.lang.String r2 = r5.e(r2)
            goto L73
        L60:
            boolean r3 = r2 instanceof java.util.ArrayList
            if (r3 == 0) goto L6f
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.lang.Object[] r2 = r2.toArray()
            java.lang.String r2 = r5.e(r2)
            goto L73
        L6f:
            java.lang.String r2 = java.lang.String.valueOf(r2)
        L73:
            r0.append(r2)
            goto L1f
        L77:
            java.lang.String r5 = "}]"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
    }

    public final java.lang.String c(java.lang.String r3) {
            r2 = this;
            if (r3 != 0) goto L4
            r2 = 0
            return r2
        L4:
            Ee.g r2 = r2.f17824a
            boolean r2 = r2.a()
            if (r2 != 0) goto Ld
            return r3
        Ld:
            java.lang.String[] r2 = Re.D1.f17222d
            java.lang.String[] r0 = Re.D1.f17220b
            java.util.concurrent.atomic.AtomicReference<java.lang.String[]> r1 = Re.C1912f0.f17821b
            java.lang.String r2 = d(r3, r2, r0, r1)
            return r2
    }

    public final java.lang.String e(java.lang.Object[] r7) {
            r6 = this;
            if (r7 != 0) goto L5
            java.lang.String r6 = "[]"
            return r6
        L5:
            java.lang.String r0 = "["
            java.lang.StringBuilder r0 = G3.f.c(r0)
            int r1 = r7.length
            r2 = 0
        Ld:
            if (r2 >= r1) goto L34
            r3 = r7[r2]
            boolean r4 = r3 instanceof android.os.Bundle
            if (r4 == 0) goto L1c
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.lang.String r3 = r6.b(r3)
            goto L20
        L1c:
            java.lang.String r3 = java.lang.String.valueOf(r3)
        L20:
            if (r3 == 0) goto L31
            int r4 = r0.length()
            r5 = 1
            if (r4 == r5) goto L2e
            java.lang.String r4 = ", "
            r0.append(r4)
        L2e:
            r0.append(r3)
        L31:
            int r2 = r2 + 1
            goto Ld
        L34:
            java.lang.String r6 = "]"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
    }

    public final java.lang.String f(java.lang.String r3) {
            r2 = this;
            if (r3 != 0) goto L4
            r2 = 0
            return r2
        L4:
            Ee.g r2 = r2.f17824a
            boolean r2 = r2.a()
            if (r2 != 0) goto Ld
            return r3
        Ld:
            java.lang.String[] r2 = Re.B1.f17186c
            java.lang.String[] r0 = Re.B1.f17185b
            java.util.concurrent.atomic.AtomicReference<java.lang.String[]> r1 = Re.C1912f0.f17822c
            java.lang.String r2 = d(r3, r2, r0, r1)
            return r2
    }

    public final java.lang.String g(java.lang.String r3) {
            r2 = this;
            if (r3 != 0) goto L4
            r2 = 0
            return r2
        L4:
            Ee.g r2 = r2.f17824a
            boolean r2 = r2.a()
            if (r2 != 0) goto Ld
            return r3
        Ld:
            java.lang.String r2 = "_exp_"
            boolean r2 = r3.startsWith(r2)
            if (r2 == 0) goto L1e
            java.lang.String r2 = "experiment_id("
            java.lang.String r0 = ")"
            java.lang.String r2 = F9.j.c(r2, r3, r0)
            return r2
        L1e:
            java.lang.String[] r2 = Re.F1.f17245c
            java.lang.String[] r0 = Re.F1.f17244b
            java.util.concurrent.atomic.AtomicReference<java.lang.String[]> r1 = Re.C1912f0.f17823d
            java.lang.String r2 = d(r3, r2, r0, r1)
            return r2
    }
}
