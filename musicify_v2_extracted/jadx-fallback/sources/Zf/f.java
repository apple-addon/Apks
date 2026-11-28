package Zf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f<I, O, F, T> extends Zf.i.a<O> implements java.lang.Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f28420k = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Zf.q<? extends I> f28421h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Tf.e f28422j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<I, O> extends Zf.f<I, O, Tf.e<? super I, ? extends O>, O> {
    }

    @Override // Zf.b
    public final void c() {
            r5 = this;
            Zf.q<? extends I> r0 = r5.f28421h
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
            r5.f28421h = r0
            r5.f28422j = r0
            return
    }

    @Override // Zf.b
    public final java.lang.String j() {
            r4 = this;
            Zf.q<? extends I> r0 = r4.f28421h
            Tf.e r1 = r4.f28422j
            java.lang.String r4 = super.j()
            if (r0 == 0) goto L2b
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r2 = r0.length()
            int r2 = r2 + 16
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            java.lang.String r2 = "inputFuture=["
            r3.append(r2)
            r3.append(r0)
            java.lang.String r0 = "], "
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            goto L2d
        L2b:
            java.lang.String r0 = ""
        L2d:
            if (r1 == 0) goto L58
            java.lang.String r4 = java.lang.String.valueOf(r1)
            r1 = 11
            int r1 = A.c.c(r1, r0)
            int r2 = r4.length()
            int r2 = r2 + r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = "function=["
            r1.append(r0)
            r1.append(r4)
            java.lang.String r4 = "]"
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            return r4
        L58:
            if (r4 == 0) goto L6f
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r1 = r4.length()
            if (r1 == 0) goto L69
            java.lang.String r4 = r0.concat(r4)
            return r4
        L69:
            java.lang.String r4 = new java.lang.String
            r4.<init>(r0)
            return r4
        L6f:
            r4 = 0
            return r4
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            Zf.q<? extends I> r0 = r6.f28421h
            Tf.e r1 = r6.f28422j
            java.lang.Object r2 = r6.f28391a
            boolean r2 = r2 instanceof Zf.b.C0323b
            r3 = 1
            r4 = 0
            if (r0 != 0) goto Le
            r5 = r3
            goto Lf
        Le:
            r5 = r4
        Lf:
            r2 = r2 | r5
            if (r1 != 0) goto L13
            goto L14
        L13:
            r3 = r4
        L14:
            r2 = r2 | r3
            if (r2 == 0) goto L18
            return
        L18:
            r2 = 0
            r6.f28421h = r2
            boolean r3 = r0.isCancelled()
            if (r3 == 0) goto L25
            r6.n(r0)
            return
        L25:
            java.lang.Object r0 = Zf.m.i1(r0)     // Catch: java.lang.Error -> L40 java.lang.RuntimeException -> L45 java.util.concurrent.ExecutionException -> L4a java.util.concurrent.CancellationException -> L53
            java.lang.Object r0 = r1.apply(r0)     // Catch: java.lang.Throwable -> L35
            r6.f28422j = r2
            Zf.f$a r6 = (Zf.f.a) r6
            r6.l(r0)
            return
        L35:
            r0 = move-exception
            r6.m(r0)     // Catch: java.lang.Throwable -> L3c
            r6.f28422j = r2
            return
        L3c:
            r0 = move-exception
            r6.f28422j = r2
            throw r0
        L40:
            r0 = move-exception
            r6.m(r0)
            return
        L45:
            r0 = move-exception
            r6.m(r0)
            return
        L4a:
            r0 = move-exception
            java.lang.Throwable r0 = r0.getCause()
            r6.m(r0)
            return
        L53:
            r6.cancel(r4)
            return
    }
}
