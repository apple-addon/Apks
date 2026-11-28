package Qj;

/* JADX INFO: renamed from: Qj.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1826c0<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1833h<p042bi.A<? extends T>> f16081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.D f16082b;

    /* JADX INFO: renamed from: Qj.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$1$1", f = "Transform.kt", l = {67}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f16083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Qj.C1826c0<T> f16084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f16085c;

        public a(Qj.C1826c0<? super T> r1, kotlin.coroutines.Continuation<? super Qj.C1826c0.a> r2) {
                r0 = this;
                r0.f16084b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f16083a = r2
                int r2 = r1.f16085c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f16085c = r2
                Qj.c0<T> r2 = r1.f16084b
                r0 = 0
                java.lang.Object r1 = r2.emit(r0, r1)
                return r1
        }
    }

    public C1826c0(Qj.InterfaceC1833h<? super p042bi.A<? extends T>> r1, kotlin.jvm.internal.D r2) {
            r0 = this;
            r0.<init>()
            r0.f16081a = r1
            r0.f16082b = r2
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(T r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            boolean r0 = r8 instanceof Qj.C1826c0.a
            if (r0 == 0) goto L13
            r0 = r8
            Qj.c0$a r0 = (Qj.C1826c0.a) r0
            int r1 = r0.f16085c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16085c = r1
            goto L18
        L13:
            Qj.c0$a r0 = new Qj.c0$a
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f16083a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16085c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r8)
            goto L4c
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            p020ai.r.b(r8)
            bi.A r8 = new bi.A
            kotlin.jvm.internal.D r2 = r6.f16082b
            int r4 = r2.f62967a
            int r5 = r4 + 1
            r2.f62967a = r5
            if (r4 < 0) goto L4f
            r8.<init>(r4, r7)
            r0.f16085c = r3
            Qj.h<bi.A<? extends T>> r6 = r6.f16081a
            java.lang.Object r6 = r6.emit(r8, r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L4f:
            java.lang.ArithmeticException r6 = new java.lang.ArithmeticException
            java.lang.String r7 = "Index overflow has happened"
            r6.<init>(r7)
            throw r6
    }
}
