package Ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends p522zh.c<java.lang.Integer> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7800b;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Qh.b<java.lang.Integer> {
        private static final long serialVersionUID = -2252972430506210021L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f7801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f7803c;

        public a(int r2) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f7802b = r0
                r1.f7801a = r2
                return
        }

        public abstract void a();

        public abstract void b(long r1);

        @Override // zk.c
        public final void cancel() {
                r1 = this;
                r0 = 1
                r1.f7803c = r0
                return
        }

        @Override // Th.g
        public final void clear() {
                r1 = this;
                int r0 = r1.f7801a
                r1.f7802b = r0
                return
        }

        @Override // Th.c
        public final int g(int r1) {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // Th.g
        public final boolean isEmpty() {
                r1 = this;
                int r0 = r1.f7802b
                int r1 = r1.f7801a
                if (r0 != r1) goto L8
                r1 = 1
                return r1
            L8:
                r1 = 0
                return r1
        }

        @Override // Th.g
        public final java.lang.Object poll() throws java.lang.Throwable {
                r2 = this;
                int r0 = r2.f7802b
                int r1 = r2.f7801a
                if (r0 != r1) goto L8
                r2 = 0
                return r2
            L8:
                int r1 = r0 + 1
                r2.f7802b = r1
                java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                return r2
        }

        @Override // zk.c
        public final void s(long r5) {
                r4 = this;
                boolean r0 = Qh.g.g(r5)
                if (r0 == 0) goto L20
                long r0 = com.apple.android.music.library3.librarypin.q.d(r4, r5)
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L20
                r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r0 != 0) goto L1d
                r4.a()
                return
            L1d:
                r4.b(r5)
            L20:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Ih.s.a {
        private static final long serialVersionUID = 2587302975077663557L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Th.a<? super java.lang.Integer> f7804d;

        public b(Th.a r1, int r2) {
                r0 = this;
                r0.<init>(r2)
                r0.f7804d = r1
                return
        }

        @Override // Ih.s.a
        public final void a() {
                r4 = this;
                int r0 = r4.f7801a
                Th.a<? super java.lang.Integer> r1 = r4.f7804d
                int r2 = r4.f7802b
            L6:
                if (r2 == r0) goto L17
                boolean r3 = r4.f7803c
                if (r3 == 0) goto Ld
                goto L1b
            Ld:
                java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
                r1.f(r3)
                int r2 = r2 + 1
                goto L6
            L17:
                boolean r4 = r4.f7803c
                if (r4 == 0) goto L1c
            L1b:
                return
            L1c:
                r1.b()
                return
        }

        @Override // Ih.s.a
        public final void b(long r10) {
                r9 = this;
                int r0 = r9.f7801a
                int r1 = r9.f7802b
                Th.a<? super java.lang.Integer> r2 = r9.f7804d
                r3 = 0
            L8:
                r5 = r3
            L9:
                int r7 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
                if (r7 == 0) goto L24
                if (r1 == r0) goto L24
                boolean r7 = r9.f7803c
                if (r7 == 0) goto L14
                goto L41
            L14:
                java.lang.Integer r7 = java.lang.Integer.valueOf(r1)
                boolean r7 = r2.f(r7)
                if (r7 == 0) goto L21
                r7 = 1
                long r5 = r5 + r7
            L21:
                int r1 = r1 + 1
                goto L9
            L24:
                if (r1 != r0) goto L2e
                boolean r9 = r9.f7803c
                if (r9 != 0) goto L41
                r2.b()
                return
            L2e:
                long r10 = r9.get()
                int r7 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
                if (r7 != 0) goto L9
                r9.f7802b = r1
                long r10 = -r5
                long r10 = r9.addAndGet(r10)
                int r5 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
                if (r5 != 0) goto L8
            L41:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Ih.s.a {
        private static final long serialVersionUID = 2587302975077663557L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p522zh.f f7805d;

        public c(p522zh.f r1, int r2) {
                r0 = this;
                r0.<init>(r2)
                r0.f7805d = r1
                return
        }

        @Override // Ih.s.a
        public final void a() {
                r4 = this;
                int r0 = r4.f7801a
                zh.f r1 = r4.f7805d
                int r2 = r4.f7802b
            L6:
                if (r2 == r0) goto L17
                boolean r3 = r4.f7803c
                if (r3 == 0) goto Ld
                goto L1b
            Ld:
                java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
                r1.c(r3)
                int r2 = r2 + 1
                goto L6
            L17:
                boolean r4 = r4.f7803c
                if (r4 == 0) goto L1c
            L1b:
                return
            L1c:
                r1.b()
                return
        }

        @Override // Ih.s.a
        public final void b(long r10) {
                r9 = this;
                int r0 = r9.f7801a
                int r1 = r9.f7802b
                zh.f r2 = r9.f7805d
                r3 = 0
            L8:
                r5 = r3
            L9:
                int r7 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
                if (r7 == 0) goto L21
                if (r1 == r0) goto L21
                boolean r7 = r9.f7803c
                if (r7 == 0) goto L14
                goto L3e
            L14:
                java.lang.Integer r7 = java.lang.Integer.valueOf(r1)
                r2.c(r7)
                r7 = 1
                long r5 = r5 + r7
                int r1 = r1 + 1
                goto L9
            L21:
                if (r1 != r0) goto L2b
                boolean r9 = r9.f7803c
                if (r9 != 0) goto L3e
                r2.b()
                return
            L2b:
                long r10 = r9.get()
                int r7 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
                if (r7 != 0) goto L9
                r9.f7802b = r1
                long r10 = -r5
                long r10 = r9.addAndGet(r10)
                int r5 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
                if (r5 != 0) goto L8
            L3e:
                return
        }
    }

    public s(int r1) {
            r0 = this;
            r0.<init>()
            r0.f7800b = r1
            return
    }

    @Override // p522zh.c
    public final void h(p522zh.f r3) {
            r2 = this;
            boolean r0 = r3 instanceof Th.a
            int r2 = r2.f7800b
            if (r0 == 0) goto L12
            Ih.s$b r0 = new Ih.s$b
            r1 = r3
            Th.a r1 = (Th.a) r1
            r0.<init>(r1, r2)
            r3.d(r0)
            return
        L12:
            Ih.s$c r0 = new Ih.s$c
            r0.<init>(r3, r2)
            r3.d(r0)
            return
    }
}
