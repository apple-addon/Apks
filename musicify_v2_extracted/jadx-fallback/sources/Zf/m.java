package Zf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends p082de.AbstractC4927f {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<V> implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Zf.q f28424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Zf.l<? super V> f28425b;

        public a(Zf.q r1, Zf.l r2) {
                r0 = this;
                r0.<init>()
                r0.f28424a = r1
                r0.f28425b = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                Zf.q r0 = r2.f28424a
                boolean r1 = r0 instanceof p018ag.a
                Zf.l<? super V> r2 = r2.f28425b
                if (r1 == 0) goto L15
                r1 = r0
                ag.a r1 = (p018ag.a) r1
                java.lang.Throwable r1 = r1.a()
                if (r1 == 0) goto L15
                r2.a(r1)
                return
            L15:
                java.lang.Object r0 = Zf.m.i1(r0)     // Catch: java.lang.Throwable -> L1d java.util.concurrent.ExecutionException -> L22
                r2.onSuccess(r0)
                return
            L1d:
                r0 = move-exception
                r2.a(r0)
                return
            L22:
                r0 = move-exception
                java.lang.Throwable r0 = r0.getCause()
                r2.a(r0)
                return
        }

        public final java.lang.String toString() {
                r3 = this;
                Tf.g$a r0 = new Tf.g$a
                java.lang.Class<Zf.m$a> r1 = Zf.m.a.class
                java.lang.String r1 = r1.getSimpleName()
                r0.<init>(r1)
                Tf.g$a$a r1 = new Tf.g$a$a
                r1.<init>()
                Tf.g$a$a r2 = r0.f21491c
                r2.f21493b = r1
                r0.f21491c = r1
                Zf.l<? super V> r3 = r3.f28425b
                r1.f21492a = r3
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    public static Zf.a.C0322a h1(Zf.f.a r2, Tf.e r3, java.util.concurrent.Executor r4) {
            int r0 = Zf.a.l
            Zf.a$a r0 = new Zf.a$a
            r0.<init>()
            r0.f28384h = r2
            java.lang.Class<java.lang.Throwable> r1 = java.lang.Throwable.class
            r0.f28385j = r1
            r0.f28386k = r3
            r4.getClass()
            Zf.h r3 = Zf.h.INSTANCE
            if (r4 != r3) goto L17
            goto L1d
        L17:
            Zf.s r3 = new Zf.s
            r3.<init>(r4, r0)
            r4 = r3
        L1d:
            r2.o(r0, r4)
            return r0
    }

    public static <V> V i1(java.util.concurrent.Future<V> r2) throws java.util.concurrent.ExecutionException {
            boolean r0 = r2.isDone()
            if (r0 == 0) goto Lb
            java.lang.Object r2 = Zf.x.a(r2)
            return r2
        Lb:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r1 = "Future was expected to be done: %s"
            java.lang.String r2 = Bd.c.k(r1, r2)
            r0.<init>(r2)
            throw r0
    }

    public static Zf.o j1(java.lang.Object r1) {
            if (r1 != 0) goto L5
            Zf.o r1 = Zf.o.f28426b
            return r1
        L5:
            Zf.o r0 = new Zf.o
            r0.<init>(r1)
            return r0
    }

    public static Zf.f.a k1(Zf.q r1, Tf.e r2, java.util.concurrent.Executor r3) {
            int r0 = Zf.f.f28420k
            Zf.f$a r0 = new Zf.f$a
            r0.<init>()
            r1.getClass()
            r0.f28421h = r1
            r0.f28422j = r2
            r3.getClass()
            Zf.h r2 = Zf.h.INSTANCE
            if (r3 != r2) goto L16
            goto L1c
        L16:
            Zf.s r2 = new Zf.s
            r2.<init>(r3, r0)
            r3 = r2
        L1c:
            r1.o(r0, r3)
            return r0
    }
}
