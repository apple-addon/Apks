package Rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B<T> implements Qj.InterfaceC1833h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p108ei.e f18455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f18456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rj.B.a f18457c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1", f = "ChannelFlow.kt", l = {208}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<T, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f18458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f18459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h<T> f18460c;

        public a(Qj.InterfaceC1833h<? super T> r1, kotlin.coroutines.Continuation<? super Rj.B.a> r2) {
                r0 = this;
                r0.f18460c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Rj.B$a r0 = new Rj.B$a
                Qj.h<T> r1 = r1.f18460c
                r0.<init>(r1, r3)
                r0.f18459b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(java.lang.Object r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Rj.B$a r0 = (Rj.B.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f18458a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.f18459b
                r3.f18458a = r2
                Qj.h<T> r1 = r3.f18460c
                java.lang.Object r3 = r1.emit(r4, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public B(Qj.InterfaceC1833h<? super T> r2, p108ei.e r3) {
            r1 = this;
            r1.<init>()
            r1.f18455a = r3
            java.lang.Object r3 = Uj.C.b(r3)
            r1.f18456b = r3
            Rj.B$a r3 = new Rj.B$a
            r0 = 0
            r3.<init>(r2, r0)
            r1.f18457c = r3
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(T r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            ei.e r0 = r2.f18455a
            java.lang.Object r1 = r2.f18456b
            Rj.B$a r2 = r2.f18457c
            java.lang.Object r2 = E5.c.d(r0, r3, r1, r2, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto Lf
            return r2
        Lf:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
