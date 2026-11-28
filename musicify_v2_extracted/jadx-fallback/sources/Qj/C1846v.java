package Qj;

/* JADX INFO: renamed from: Qj.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1846v implements Qj.InterfaceC1832g<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g f16220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16221b;

    /* JADX INFO: renamed from: Qj.v$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {110, 117, 124}, m = "collect")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f16222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16223b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.C1846v f16224c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.Object f16225d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Qj.InterfaceC1833h f16226e;

        public a(Qj.C1846v r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f16224c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f16222a = r2
                int r2 = r1.f16223b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f16223b = r2
                Qj.v r2 = r1.f16224c
                r0 = 0
                java.lang.Object r1 = r2.collect(r0, r1)
                return r1
        }
    }

    public C1846v(Qj.InterfaceC1832g r1, p308oi.q r2) {
            r0 = this;
            r0.<init>()
            r0.f16220a = r1
            gi.i r2 = (p150gi.i) r2
            r0.f16221b = r2
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Object> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r8 = this;
            boolean r0 = r10 instanceof Qj.C1846v.a
            if (r0 == 0) goto L13
            r0 = r10
            Qj.v$a r0 = (Qj.C1846v.a) r0
            int r1 = r0.f16223b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16223b = r1
            goto L18
        L13:
            Qj.v$a r0 = new Qj.v$a
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f16222a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16223b
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L53
            if (r2 == r5) goto L44
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r8 = r0.f16225d
            Rj.w r8 = (Rj.w) r8
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L32
            goto L7e
        L32:
            r9 = move-exception
            goto L86
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            java.lang.Object r8 = r0.f16225d
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            p020ai.r.b(r10)
            goto L9e
        L44:
            Qj.h r9 = r0.f16226e
            java.lang.Object r8 = r0.f16225d
            Qj.v r8 = (Qj.C1846v) r8
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L4e
            goto L65
        L4e:
            r9 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
            goto L8a
        L53:
            p020ai.r.b(r10)
            Qj.g r10 = r8.f16220a     // Catch: java.lang.Throwable -> L4e
            r0.f16225d = r8     // Catch: java.lang.Throwable -> L4e
            r0.f16226e = r9     // Catch: java.lang.Throwable -> L4e
            r0.f16223b = r5     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r10 = r10.collect(r9, r0)     // Catch: java.lang.Throwable -> L4e
            if (r10 != r1) goto L65
            goto L9d
        L65:
            Rj.w r10 = new Rj.w
            ei.e r2 = r0.getContext()
            r10.<init>(r9, r2)
            gi.i r8 = r8.f16221b     // Catch: java.lang.Throwable -> L84
            r0.f16225d = r10     // Catch: java.lang.Throwable -> L84
            r0.f16226e = r6     // Catch: java.lang.Throwable -> L84
            r0.f16223b = r3     // Catch: java.lang.Throwable -> L84
            java.lang.Object r8 = r8.invoke(r10, r6, r0)     // Catch: java.lang.Throwable -> L84
            if (r8 != r1) goto L7d
            goto L9d
        L7d:
            r8 = r10
        L7e:
            r8.releaseIntercepted()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L84:
            r9 = move-exception
            r8 = r10
        L86:
            r8.releaseIntercepted()
            throw r9
        L8a:
            Qj.E0 r10 = new Qj.E0
            r10.<init>(r8)
            gi.i r9 = r9.f16221b
            r0.f16225d = r8
            r0.f16226e = r6
            r0.f16223b = r4
            java.lang.Object r9 = com.google.android.gms.internal.measurement.C4625j2.c(r10, r9, r8, r0)
            if (r9 != r1) goto L9e
        L9d:
            return r1
        L9e:
            throw r8
    }
}
