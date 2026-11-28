package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D0<T> implements Qj.n0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qj.o0 f15945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T4.C2355e f15946b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.SubscribedSharedFlow", f = "Share.kt", l = {412}, m = "collect")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f15947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Qj.D0<T> f15948b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15949c;

        public a(Qj.D0<T> r1, kotlin.coroutines.Continuation<? super Qj.D0.a> r2) {
                r0 = this;
                r0.f15948b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f15947a = r2
                int r2 = r1.f15949c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f15949c = r2
                Qj.D0<T> r2 = r1.f15948b
                r0 = 0
                java.lang.Object r1 = r2.collect(r0, r1)
                return r1
        }
    }

    public D0(Qj.o0 r1, T4.C2355e r2) {
            r0 = this;
            r0.<init>()
            r0.f15945a = r1
            r0.f15946b = r2
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super T> r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            boolean r0 = r6 instanceof Qj.D0.a
            if (r0 == 0) goto L13
            r0 = r6
            Qj.D0$a r0 = (Qj.D0.a) r0
            int r1 = r0.f15949c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15949c = r1
            goto L18
        L13:
            Qj.D0$a r0 = new Qj.D0$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f15947a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15949c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            p020ai.r.b(r6)
            goto L44
        L2f:
            p020ai.r.b(r6)
            Qj.C0 r6 = new Qj.C0
            T4.e r2 = r4.f15946b
            r6.<init>(r5, r2)
            r0.f15949c = r3
            Qj.o0 r4 = r4.f15945a
            fi.a r4 = Qj.o0.l(r4, r6, r0)
            if (r4 != r1) goto L44
            return r1
        L44:
            ai.h r4 = new ai.h
            r4.<init>()
            throw r4
    }

    @Override // Qj.n0
    public final java.util.List<T> d() {
            r0 = this;
            Qj.o0 r0 = r0.f15945a
            java.util.List r0 = r0.d()
            return r0
    }
}
