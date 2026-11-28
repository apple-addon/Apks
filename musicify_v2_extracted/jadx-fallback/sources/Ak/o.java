package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o<ResponseT, ReturnT> extends Ak.H<ReturnT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ak.D f669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jk.InterfaceC5166e.a f670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ak.InterfaceC0954h<jk.F, ResponseT> f671c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<ResponseT, ReturnT> extends Ak.o<ResponseT, ReturnT> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Ak.InterfaceC0951e<ResponseT, ReturnT> f672d;

        public a(Ak.D r1, jk.InterfaceC5166e.a r2, Ak.InterfaceC0954h<jk.F, ResponseT> r3, Ak.InterfaceC0951e<ResponseT, ReturnT> r4) {
                r0 = this;
                r0.<init>(r1, r2, r3)
                r0.f672d = r4
                return
        }

        @Override // Ak.o
        public final java.lang.Object c(Ak.v r1, java.lang.Object[] r2) {
                r0 = this;
                Ak.e<ResponseT, ReturnT> r0 = r0.f672d
                java.lang.Object r0 = r0.b(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<ResponseT> extends Ak.o<ResponseT, java.lang.Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Ak.InterfaceC0951e<ResponseT, Ak.InterfaceC0950d<ResponseT>> f673d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f674e;

        public b(Ak.D r1, jk.InterfaceC5166e.a r2, Ak.InterfaceC0954h r3, Ak.InterfaceC0951e r4, boolean r5) {
                r0 = this;
                r0.<init>(r1, r2, r3)
                r0.f673d = r4
                r0.f674e = r5
                return
        }

        @Override // Ak.o
        public final java.lang.Object c(Ak.v r2, java.lang.Object[] r3) {
                r1 = this;
                Ak.e<ResponseT, Ak.d<ResponseT>> r0 = r1.f673d
                java.lang.Object r2 = r0.b(r2)
                Ak.d r2 = (Ak.InterfaceC0950d) r2
                int r0 = r3.length
                int r0 = r0 + (-1)
                r3 = r3[r0]
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                boolean r1 = r1.f674e     // Catch: java.lang.Throwable -> L22 java.lang.Throwable -> L28
                if (r1 == 0) goto L1d
                java.lang.String r1 = "null cannot be cast to non-null type retrofit2.Call<kotlin.Unit?>"
                kotlin.jvm.internal.l.e(r2, r1)     // Catch: java.lang.Throwable -> L22 java.lang.Throwable -> L28
                java.lang.Object r1 = Ak.q.b(r2, r3)     // Catch: java.lang.Throwable -> L22 java.lang.Throwable -> L28
                return r1
            L1d:
                java.lang.Object r1 = Ak.q.a(r2, r3)     // Catch: java.lang.Throwable -> L22 java.lang.Throwable -> L28
                return r1
            L22:
                r1 = move-exception
                fi.a r1 = Ak.q.c(r1, r3)
                return r1
            L28:
                r1 = move-exception
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<ResponseT> extends Ak.o<ResponseT, java.lang.Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Ak.InterfaceC0951e<ResponseT, Ak.InterfaceC0950d<ResponseT>> f675d;

        public c(Ak.D r1, jk.InterfaceC5166e.a r2, Ak.InterfaceC0954h<jk.F, ResponseT> r3, Ak.InterfaceC0951e<ResponseT, Ak.InterfaceC0950d<ResponseT>> r4) {
                r0 = this;
                r0.<init>(r1, r2, r3)
                r0.f675d = r4
                return
        }

        @Override // Ak.o
        public final java.lang.Object c(Ak.v r3, java.lang.Object[] r4) {
                r2 = this;
                Ak.e<ResponseT, Ak.d<ResponseT>> r2 = r2.f675d
                java.lang.Object r2 = r2.b(r3)
                Ak.d r2 = (Ak.InterfaceC0950d) r2
                int r3 = r4.length
                r0 = 1
                int r3 = r3 - r0
                r3 = r4[r3]
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                Nj.l r4 = new Nj.l     // Catch: java.lang.Exception -> L33
                kotlin.coroutines.Continuation r1 = com.apple.android.music.library3.W.c(r3)     // Catch: java.lang.Exception -> L33
                r4.<init>(r0, r1)     // Catch: java.lang.Exception -> L33
                r4.s()     // Catch: java.lang.Exception -> L33
                Ak.r r0 = new Ak.r     // Catch: java.lang.Exception -> L33
                r1 = 0
                r0.<init>(r2, r1)     // Catch: java.lang.Exception -> L33
                r4.u(r0)     // Catch: java.lang.Exception -> L33
                Ak.s r0 = new Ak.s     // Catch: java.lang.Exception -> L33
                r0.<init>(r4)     // Catch: java.lang.Exception -> L33
                r2.l0(r0)     // Catch: java.lang.Exception -> L33
                java.lang.Object r2 = r4.r()     // Catch: java.lang.Exception -> L33
                fi.a r3 = p129fi.a.COROUTINE_SUSPENDED     // Catch: java.lang.Exception -> L33
                return r2
            L33:
                r2 = move-exception
                fi.a r2 = Ak.q.c(r2, r3)
                return r2
        }
    }

    public o(Ak.D r1, jk.InterfaceC5166e.a r2, Ak.InterfaceC0954h<jk.F, ResponseT> r3) {
            r0 = this;
            r0.<init>()
            r0.f669a = r1
            r0.f670b = r2
            r0.f671c = r3
            return
    }

    @Override // Ak.H
    public final java.lang.Object a(java.lang.Object[] r7, java.lang.Object r8) {
            r6 = this;
            Ak.v r0 = new Ak.v
            Ak.h<jk.F, ResponseT> r5 = r6.f671c
            Ak.D r1 = r6.f669a
            jk.e$a r4 = r6.f670b
            r3 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Object r6 = r6.c(r0, r3)
            return r6
    }

    public abstract java.lang.Object c(Ak.v r1, java.lang.Object[] r2);
}
