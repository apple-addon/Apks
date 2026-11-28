package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Ak.InterfaceC0950d<T> f679a;

        public a(Ak.InterfaceC0950d<T> r1) {
                r0 = this;
                r0.f679a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Throwable r1) {
                r0 = this;
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                Ak.d<T> r0 = r0.f679a
                r0.cancel()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Ak.InterfaceC0952f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.C1709l f680a;

        public b(Nj.C1709l r1) {
                r0 = this;
                r0.<init>()
                r0.f680a = r1
                return
        }

        @Override // Ak.InterfaceC0952f
        public final void c(Ak.InterfaceC0950d<T> r2, java.lang.Throwable r3) {
                r1 = this;
                java.lang.String r0 = "call"
                kotlin.jvm.internal.l.g(r2, r0)
                ai.q$a r2 = p020ai.r.a(r3)
                Nj.l r1 = r1.f680a
                r1.resumeWith(r2)
                return
        }

        @Override // Ak.InterfaceC0952f
        public final void g(Ak.InterfaceC0950d<T> r3, Ak.E<T> r4) {
                r2 = this;
                java.lang.String r0 = "call"
                kotlin.jvm.internal.l.g(r3, r0)
                jk.D r0 = r4.f622a
                boolean r0 = r0.c()
                Nj.l r2 = r2.f680a
                if (r0 == 0) goto L60
                T r4 = r4.f623b
                if (r4 != 0) goto L5c
                jk.A r3 = r3.u()
                java.util.Map<java.lang.Class<?>, java.lang.Object> r3 = r3.f61282e
                java.lang.Class<Ak.p> r4 = Ak.p.class
                java.lang.Object r3 = r3.get(r4)
                java.lang.Object r3 = r4.cast(r3)
                kotlin.jvm.internal.l.d(r3)
                Ak.p r3 = (Ak.p) r3
                ai.i r4 = new ai.i
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Response from "
                r0.<init>(r1)
                java.lang.Class<A8.b> r1 = A8.b.class
                java.lang.String r1 = r1.getName()
                r0.append(r1)
                r1 = 46
                r0.append(r1)
                java.lang.reflect.Method r3 = r3.f677b
                java.lang.String r3 = r3.getName()
                r0.append(r3)
                java.lang.String r3 = " was null but response body type was declared as non-null"
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                r4.<init>(r3)
                ai.q$a r3 = p020ai.r.a(r4)
                r2.resumeWith(r3)
                return
            L5c:
                r2.resumeWith(r4)
                return
            L60:
                Ak.n r3 = new Ak.n
                r3.<init>(r4)
                ai.q$a r3 = p020ai.r.a(r3)
                r2.resumeWith(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Ak.InterfaceC0950d<T> f681a;

        public c(Ak.InterfaceC0950d<T> r1) {
                r0 = this;
                r0.f681a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Throwable r1) {
                r0 = this;
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                Ak.d<T> r0 = r0.f681a
                r0.cancel()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> implements Ak.InterfaceC0952f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.C1709l f682a;

        public d(Nj.C1709l r1) {
                r0 = this;
                r0.<init>()
                r0.f682a = r1
                return
        }

        @Override // Ak.InterfaceC0952f
        public final void c(Ak.InterfaceC0950d<T> r2, java.lang.Throwable r3) {
                r1 = this;
                java.lang.String r0 = "call"
                kotlin.jvm.internal.l.g(r2, r0)
                ai.q$a r2 = p020ai.r.a(r3)
                Nj.l r1 = r1.f682a
                r1.resumeWith(r2)
                return
        }

        @Override // Ak.InterfaceC0952f
        public final void g(Ak.InterfaceC0950d<T> r2, Ak.E<T> r3) {
                r1 = this;
                java.lang.String r0 = "call"
                kotlin.jvm.internal.l.g(r2, r0)
                jk.D r2 = r3.f622a
                boolean r2 = r2.c()
                Nj.l r1 = r1.f682a
                if (r2 == 0) goto L15
                T r2 = r3.f623b
                r1.resumeWith(r2)
                return
            L15:
                Ak.n r2 = new Ak.n
                r2.<init>(r3)
                ai.q$a r2 = p020ai.r.a(r2)
                r1.resumeWith(r2)
                return
        }
    }

    public static final <T> java.lang.Object a(Ak.InterfaceC0950d<T> r2, kotlin.coroutines.Continuation<? super T> r3) {
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r1 = 1
            r0.<init>(r1, r3)
            r0.s()
            Ak.q$a r3 = new Ak.q$a
            r3.<init>(r2)
            r0.u(r3)
            Ak.q$b r3 = new Ak.q$b
            r3.<init>(r0)
            r2.l0(r3)
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r2
    }

    public static final <T> java.lang.Object b(Ak.InterfaceC0950d<T> r2, kotlin.coroutines.Continuation<? super T> r3) {
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r1 = 1
            r0.<init>(r1, r3)
            r0.s()
            Ak.q$c r3 = new Ak.q$c
            r3.<init>(r2)
            r0.u(r3)
            Ak.q$d r3 = new Ak.q$d
            r3.<init>(r0)
            r2.l0(r3)
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r2
    }

    public static final p129fi.a c(java.lang.Throwable r4, kotlin.coroutines.Continuation r5) {
            boolean r0 = r5 instanceof Ak.t
            if (r0 == 0) goto L13
            r0 = r5
            Ak.t r0 = (Ak.t) r0
            int r1 = r0.f687b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f687b = r1
            goto L18
        L13:
            Ak.t r0 = new Ak.t
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f686a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f687b
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            p020ai.r.b(r5)
            ai.h r4 = new ai.h
            r4.<init>()
            throw r4
        L34:
            p020ai.r.b(r5)
            r0.f687b = r3
            Xj.c r5 = Nj.Y.f13596a
            ei.e r2 = r0.getContext()
            Ak.u r3 = new Ak.u
            r3.<init>(r0, r4)
            r5.c0(r2, r3)
            return r1
    }
}
