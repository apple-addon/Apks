package Rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Rj.x.a f18541a = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.q<Qj.InterfaceC1833h<? super java.lang.Object>, java.lang.Object, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Rj.x.a f18542a = null;

        static {
                Rj.x$a r0 = new Rj.x$a
                java.lang.String r4 = "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"
                r5 = 0
                r1 = 3
                java.lang.Class<Qj.h> r2 = Qj.InterfaceC1833h.class
                java.lang.String r3 = "emit"
                r0.<init>(r1, r2, r3, r4, r5)
                Rj.x.a.f18542a = r0
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super java.lang.Object> r1, java.lang.Object r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                java.lang.Object r0 = r1.emit(r2, r3)
                return r0
        }
    }

    static {
            Rj.x$a r0 = Rj.x.a.f18542a
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>"
            kotlin.jvm.internal.l.e(r0, r1)
            r1 = 3
            kotlin.jvm.internal.J.d(r1, r0)
            Rj.x.f18541a = r0
            return
    }
}
