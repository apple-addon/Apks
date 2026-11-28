package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.B f15959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1833h<T> f15960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f15961c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", f = "Limit.kt", l = {34, 35, 37}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.G f15962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Object f15963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f15964c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Qj.G<T> f15965d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15966e;

        public a(Qj.G<? super T> r1, kotlin.coroutines.Continuation<? super Qj.G.a> r2) {
                r0 = this;
                r0.f15965d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f15964c = r2
                int r2 = r1.f15966e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f15966e = r2
                Qj.G<T> r2 = r1.f15965d
                r0 = 0
                java.lang.Object r1 = r2.emit(r0, r1)
                return r1
        }
    }

    public G(kotlin.jvm.internal.B r1, Qj.InterfaceC1833h<? super T> r2, p308oi.p<? super T, ? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r3) {
            r0 = this;
            r0.<init>()
            r0.f15959a = r1
            r0.f15960b = r2
            gi.i r3 = (p150gi.i) r3
            r0.f15961c = r3
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(T r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            boolean r0 = r8 instanceof Qj.G.a
            if (r0 == 0) goto L13
            r0 = r8
            Qj.G$a r0 = (Qj.G.a) r0
            int r1 = r0.f15966e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15966e = r1
            goto L18
        L13:
            Qj.G$a r0 = new Qj.G$a
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f15964c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15966e
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L41
            if (r2 == r5) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            p020ai.r.b(r8)
            goto L83
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            java.lang.Object r7 = r0.f15963b
            Qj.G r6 = r0.f15962a
            p020ai.r.b(r8)
            goto L67
        L3d:
            p020ai.r.b(r8)
            goto L55
        L41:
            p020ai.r.b(r8)
            kotlin.jvm.internal.B r8 = r6.f15959a
            boolean r8 = r8.f62965a
            if (r8 == 0) goto L58
            r0.f15966e = r5
            Qj.h<T> r6 = r6.f15960b
            java.lang.Object r6 = r6.emit(r7, r0)
            if (r6 != r1) goto L55
            goto L82
        L55:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L58:
            r0.f15962a = r6
            r0.f15963b = r7
            r0.f15966e = r4
            gi.i r8 = r6.f15961c
            java.lang.Object r8 = r8.invoke(r7, r0)
            if (r8 != r1) goto L67
            goto L82
        L67:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L86
            kotlin.jvm.internal.B r8 = r6.f15959a
            r8.f62965a = r5
            r8 = 0
            r0.f15962a = r8
            r0.f15963b = r8
            r0.f15966e = r3
            Qj.h<T> r6 = r6.f15960b
            java.lang.Object r6 = r6.emit(r7, r0)
            if (r6 != r1) goto L83
        L82:
            return r1
        L83:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L86:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
