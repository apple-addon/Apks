package Ih;

import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w<T, U extends java.util.Collection<? super T>> extends p522zh.m<U> implements Gh.a<U> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ih.d f7821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rh.b f7822b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U extends java.util.Collection<? super T>> implements p522zh.f<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super U> f7823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public zk.c f7824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public U f7825c;

        public a(p522zh.o<? super U> r1, U r2) {
                r0 = this;
                r0.<init>()
                r0.f7823a = r1
                r0.f7825c = r2
                return
        }

        @Override // zk.b
        public final void b() {
                r1 = this;
                Qh.g r0 = Qh.g.CANCELLED
                r1.f7824b = r0
                zh.o<? super U extends java.util.Collection<? super T>> r0 = r1.f7823a
                U extends java.util.Collection<? super T> r1 = r1.f7825c
                r0.onSuccess(r1)
                return
        }

        @Override // zk.b
        public final void c(T r1) {
                r0 = this;
                U extends java.util.Collection<? super T> r0 = r0.f7825c
                r0.add(r1)
                return
        }

        @Override // zk.b
        public final void d(zk.c r3) {
                r2 = this;
                zk.c r0 = r2.f7824b
                boolean r0 = Qh.g.n(r0, r3)
                if (r0 == 0) goto L17
                r2.f7824b = r3
                zh.o<? super U extends java.util.Collection<? super T>> r0 = r2.f7823a
                r0.a(r2)
                r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r3.s(r0)
            L17:
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                zk.c r0 = r1.f7824b
                r0.cancel()
                Qh.g r0 = Qh.g.CANCELLED
                r1.f7824b = r0
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r1 = this;
                zk.c r1 = r1.f7824b
                Qh.g r0 = Qh.g.CANCELLED
                if (r1 != r0) goto L8
                r1 = 1
                return r1
            L8:
                r1 = 0
                return r1
        }

        @Override // zk.b
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                r0 = 0
                r1.f7825c = r0
                Qh.g r0 = Qh.g.CANCELLED
                r1.f7824b = r0
                zh.o<? super U extends java.util.Collection<? super T>> r1 = r1.f7823a
                r1.onError(r2)
                return
        }
    }

    public w(Ih.d r2) {
            r1 = this;
            Rh.b r0 = Rh.b.INSTANCE
            r1.<init>()
            r1.f7821a = r2
            r1.f7822b = r0
            return
    }

    @Override // Gh.a
    public final Ih.v c() {
            r2 = this;
            Ih.v r0 = new Ih.v
            Ih.d r1 = r2.f7821a
            Rh.b r2 = r2.f7822b
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super U> r3) {
            r2 = this;
            Rh.b r0 = r2.f7822b     // Catch: java.lang.Throwable -> L17
            r0.getClass()     // Catch: java.lang.Throwable -> L17
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L17
            r0.<init>()     // Catch: java.lang.Throwable -> L17
            Rh.f$a r1 = Rh.f.f18301a     // Catch: java.lang.Throwable -> L17
            Ih.w$a r1 = new Ih.w$a
            r1.<init>(r3, r0)
            Ih.d r2 = r2.f7821a
            r2.g(r1)
            return
        L17:
            r2 = move-exception
            Bh.b.j(r2)
            Eh.c r0 = Eh.c.INSTANCE
            r3.a(r0)
            r3.onError(r2)
            return
    }
}
