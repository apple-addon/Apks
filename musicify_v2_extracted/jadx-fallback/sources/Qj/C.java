package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C implements Qj.InterfaceC1832g<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g f15932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f15933b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1", f = "Errors.kt", l = {113, 115}, m = "collect")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f15934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15935b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.C f15936c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Qj.C f15937d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Qj.InterfaceC1833h f15938e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.lang.Throwable f15939f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f15940g;

        public a(Qj.C r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f15936c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f15934a = r2
                int r2 = r1.f15935b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f15935b = r2
                Qj.C r2 = r1.f15936c
                r0 = 0
                java.lang.Object r1 = r2.collect(r0, r1)
                return r1
        }
    }

    public C(Qj.InterfaceC1832g r1, p308oi.r r2) {
            r0 = this;
            r0.<init>()
            r0.f15932a = r1
            gi.i r2 = (p150gi.i) r2
            r0.f15933b = r2
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Object> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            r11 = this;
            boolean r0 = r13 instanceof Qj.C.a
            if (r0 == 0) goto L13
            r0 = r13
            Qj.C$a r0 = (Qj.C.a) r0
            int r1 = r0.f15935b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15935b = r1
            goto L18
        L13:
            Qj.C$a r0 = new Qj.C$a
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.f15934a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15935b
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L46
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            long r11 = r0.f15940g
            java.lang.Throwable r2 = r0.f15939f
            Qj.h r5 = r0.f15938e
            Qj.C r6 = r0.f15937d
            p020ai.r.b(r13)
            goto L80
        L32:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3a:
            long r11 = r0.f15940g
            Qj.h r2 = r0.f15938e
            Qj.C r5 = r0.f15937d
            p020ai.r.b(r13)
            r6 = r5
            r5 = r2
            goto L63
        L46:
            p020ai.r.b(r13)
            r5 = 0
        L4b:
            Qj.g r13 = r11.f15932a
            r0.f15937d = r11
            r0.f15938e = r12
            r2 = 0
            r0.f15939f = r2
            r0.f15940g = r5
            r0.f15935b = r4
            java.io.Serializable r13 = com.apple.android.music.library3.Q0.i(r13, r12, r0)
            if (r13 != r1) goto L5f
            goto L7f
        L5f:
            r9 = r5
            r6 = r11
            r5 = r12
            r11 = r9
        L63:
            r2 = r13
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            if (r2 == 0) goto L92
            gi.i r13 = r6.f15933b
            java.lang.Long r7 = new java.lang.Long
            r7.<init>(r11)
            r0.f15937d = r6
            r0.f15938e = r5
            r0.f15939f = r2
            r0.f15940g = r11
            r0.f15935b = r3
            java.lang.Object r13 = r13.invoke(r5, r2, r7, r0)
            if (r13 != r1) goto L80
        L7f:
            return r1
        L80:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L91
            r7 = 1
            long r11 = r11 + r7
            r13 = r4
        L8c:
            r9 = r11
            r12 = r5
            r11 = r6
            r5 = r9
            goto L94
        L91:
            throw r2
        L92:
            r13 = 0
            goto L8c
        L94:
            if (r13 != 0) goto L4b
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
