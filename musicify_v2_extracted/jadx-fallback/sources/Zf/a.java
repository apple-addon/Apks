package Zf;

import java.lang.Throwable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<V, X extends java.lang.Throwable, F, T> extends Zf.i.a<V> implements java.lang.Runnable {
    public static final /* synthetic */ int l = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Zf.f.a f28384h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.Class<X> f28385j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Tf.e f28386k;

    /* JADX INFO: renamed from: Zf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0322a<V, X extends java.lang.Throwable> extends Zf.a<V, X, Tf.e<? super X, ? extends V>, V> {
    }

    @Override // Zf.b
    public final void c() {
            r5 = this;
            Zf.f$a r0 = r5.f28384h
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L8
            r3 = r2
            goto L9
        L8:
            r3 = r1
        L9:
            java.lang.Object r4 = r5.f28391a
            boolean r4 = r4 instanceof Zf.b.C0323b
            r3 = r3 & r4
            if (r3 == 0) goto L20
            java.lang.Object r3 = r5.f28391a
            boolean r4 = r3 instanceof Zf.b.C0323b
            if (r4 == 0) goto L1d
            Zf.b$b r3 = (Zf.b.C0323b) r3
            boolean r3 = r3.f28396a
            if (r3 == 0) goto L1d
            r1 = r2
        L1d:
            r0.cancel(r1)
        L20:
            r0 = 0
            r5.f28384h = r0
            r5.f28385j = r0
            r5.f28386k = r0
            return
    }

    @Override // Zf.b
    public final java.lang.String j() {
            r5 = this;
            Zf.f$a r0 = r5.f28384h
            java.lang.Class<X extends java.lang.Throwable> r1 = r5.f28385j
            Tf.e r2 = r5.f28386k
            java.lang.String r5 = super.j()
            if (r0 == 0) goto L2d
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r3 = r0.length()
            int r3 = r3 + 16
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r3)
            java.lang.String r3 = "inputFuture=["
            r4.append(r3)
            r4.append(r0)
            java.lang.String r0 = "], "
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            goto L2f
        L2d:
            java.lang.String r0 = ""
        L2f:
            if (r1 == 0) goto L67
            if (r2 == 0) goto L67
            java.lang.String r5 = java.lang.String.valueOf(r1)
            java.lang.String r1 = java.lang.String.valueOf(r2)
            r2 = 29
            int r2 = A.c.c(r2, r0)
            int r3 = r5.length()
            int r3 = r3 + r2
            int r2 = r1.length()
            int r2 = r2 + r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            r3.append(r0)
            java.lang.String r0 = "exceptionType=["
            r3.append(r0)
            r3.append(r5)
            java.lang.String r5 = "], fallback=["
            r3.append(r5)
            java.lang.String r5 = "]"
            java.lang.String r5 = J3.B.a(r3, r1, r5)
            return r5
        L67:
            if (r5 == 0) goto L7e
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r1 = r5.length()
            if (r1 == 0) goto L78
            java.lang.String r5 = r0.concat(r5)
            return r5
        L78:
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0)
            return r5
        L7e:
            r5 = 0
            return r5
    }

    @Override // java.lang.Runnable
    public final void run() {
            r9 = this;
            Zf.f$a r0 = r9.f28384h
            java.lang.Class<X extends java.lang.Throwable> r1 = r9.f28385j
            Tf.e r2 = r9.f28386k
            r3 = 0
            r4 = 1
            if (r0 != 0) goto Lc
            r5 = r4
            goto Ld
        Lc:
            r5 = r3
        Ld:
            if (r1 != 0) goto L11
            r6 = r4
            goto L12
        L11:
            r6 = r3
        L12:
            r5 = r5 | r6
            if (r2 != 0) goto L16
            r3 = r4
        L16:
            r3 = r3 | r5
            if (r3 != 0) goto Laa
            java.lang.Object r3 = r9.f28391a
            boolean r3 = r3 instanceof Zf.b.C0323b
            if (r3 == 0) goto L21
            goto Laa
        L21:
            r3 = 0
            r9.f28384h = r3
            if (r0 == 0) goto L2b
            java.lang.Throwable r4 = r0.a()     // Catch: java.lang.Throwable -> L33 java.util.concurrent.ExecutionException -> L36
            goto L2c
        L2b:
            r4 = r3
        L2c:
            if (r4 != 0) goto L34
            java.lang.Object r5 = Zf.m.i1(r0)     // Catch: java.lang.Throwable -> L33 java.util.concurrent.ExecutionException -> L36
            goto L7d
        L33:
            r4 = move-exception
        L34:
            r5 = r3
            goto L7d
        L36:
            r4 = move-exception
            java.lang.Throwable r5 = r4.getCause()
            if (r5 != 0) goto L7b
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.Class r6 = r0.getClass()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r7 = r6.length()
            int r7 = r7 + 35
            int r8 = r4.length()
            int r8 = r8 + r7
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r8)
            java.lang.String r8 = "Future type "
            r7.append(r8)
            r7.append(r6)
            java.lang.String r6 = " threw "
            r7.append(r6)
            r7.append(r4)
            java.lang.String r4 = " without a cause"
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            r5.<init>(r4)
        L7b:
            r4 = r5
            goto L34
        L7d:
            if (r4 != 0) goto L83
            r9.l(r5)
            return
        L83:
            boolean r1 = r1.isInstance(r4)
            if (r1 != 0) goto L8d
            r9.n(r0)
            return
        L8d:
            java.lang.Object r0 = r2.apply(r4)     // Catch: java.lang.Throwable -> L9b
            r9.f28385j = r3
            r9.f28386k = r3
            Zf.a$a r9 = (Zf.a.C0322a) r9
            r9.l(r0)
            goto Laa
        L9b:
            r0 = move-exception
            r9.m(r0)     // Catch: java.lang.Throwable -> La4
            r9.f28385j = r3
            r9.f28386k = r3
            return
        La4:
            r0 = move-exception
            r9.f28385j = r3
            r9.f28386k = r3
            throw r0
        Laa:
            return
    }
}
