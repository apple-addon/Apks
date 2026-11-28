package Ih;

import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v<T, U extends java.util.Collection<? super T>> extends Ih.b<T, U> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rh.b f7819c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U extends java.util.Collection<? super T>> extends Qh.c<U> implements p522zh.f<T> {
        private static final long serialVersionUID = -8134157938864266736L;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public zk.c f7820c;

        @Override // zk.b
        public final void b() {
                r1 = this;
                T r0 = r1.f15859b
                r1.e(r0)
                return
        }

        @Override // zk.b
        public final void c(T r1) {
                r0 = this;
                T r0 = r0.f15859b
                java.util.Collection r0 = (java.util.Collection) r0
                if (r0 == 0) goto L9
                r0.add(r1)
            L9:
                return
        }

        @Override // zk.c
        public final void cancel() {
                r1 = this;
                r0 = 4
                r1.set(r0)
                r0 = 0
                r1.f15859b = r0
                zk.c r1 = r1.f7820c
                r1.cancel()
                return
        }

        @Override // zk.b
        public final void d(zk.c r3) {
                r2 = this;
                zk.c r0 = r2.f7820c
                boolean r0 = Qh.g.n(r0, r3)
                if (r0 == 0) goto L17
                r2.f7820c = r3
                zh.f r0 = r2.f15858a
                r0.d(r2)
                r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r3.s(r0)
            L17:
                return
        }

        @Override // zk.b
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                r0 = 0
                r1.f15859b = r0
                zh.f r1 = r1.f15858a
                r1.onError(r2)
                return
        }
    }

    public v(Ih.d r1, Rh.b r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f7819c = r2
            return
    }

    @Override // p522zh.c
    public final void h(p522zh.f r3) {
            r2 = this;
            Rh.b r0 = r2.f7819c     // Catch: java.lang.Throwable -> L19
            r0.getClass()     // Catch: java.lang.Throwable -> L19
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L19
            r0.<init>()     // Catch: java.lang.Throwable -> L19
            Rh.f$a r1 = Rh.f.f18301a     // Catch: java.lang.Throwable -> L19
            Ih.v$a r1 = new Ih.v$a
            r1.<init>(r3)
            r1.f15859b = r0
            zh.c<T> r2 = r2.f7640b
            r2.g(r1)
            return
        L19:
            r2 = move-exception
            Bh.b.j(r2)
            Qh.d.a(r2, r3)
            return
    }
}
