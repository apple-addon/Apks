package Qj;

/* JADX INFO: renamed from: Qj.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1848x<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.B f16249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1833h<T> f16250b;

    /* JADX INFO: renamed from: Qj.x$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$1$1", f = "Emitters.kt", l = {181}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f16251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Qj.C1848x<T> f16252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f16253c;

        public a(Qj.C1848x<? super T> r1, kotlin.coroutines.Continuation<? super Qj.C1848x.a> r2) {
                r0 = this;
                r0.f16252b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f16251a = r2
                int r2 = r1.f16253c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f16253c = r2
                Qj.x<T> r2 = r1.f16252b
                r0 = 0
                java.lang.Object r1 = r2.emit(r0, r1)
                return r1
        }
    }

    public C1848x(kotlin.jvm.internal.B r1, Qj.InterfaceC1833h<? super T> r2) {
            r0 = this;
            r0.<init>()
            r0.f16249a = r1
            r0.f16250b = r2
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            boolean r0 = r6 instanceof Qj.C1848x.a
            if (r0 == 0) goto L13
            r0 = r6
            Qj.x$a r0 = (Qj.C1848x.a) r0
            int r1 = r0.f16253c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16253c = r1
            goto L18
        L13:
            Qj.x$a r0 = new Qj.x$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f16251a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16253c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L42
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            kotlin.jvm.internal.B r6 = r4.f16249a
            r2 = 0
            r6.f62965a = r2
            r0.f16253c = r3
            Qj.h<T> r4 = r4.f16250b
            java.lang.Object r4 = r4.emit(r5, r0)
            if (r4 != r1) goto L42
            return r1
        L42:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
