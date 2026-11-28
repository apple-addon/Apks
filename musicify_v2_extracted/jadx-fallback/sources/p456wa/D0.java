package p456wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D0<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1833h f81876a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayUtil$transformTopBackgroundShaderOnListScroll$1$1$invokeSuspend$$inlined$filter$1$2", f = "ReplayUtil.kt", l = {50}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f81877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f81878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p456wa.D0 f81879c;

        public a(p456wa.D0 r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f81879c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f81877a = r2
                int r2 = r1.f81878b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f81878b = r2
                wa.D0 r2 = r1.f81879c
                r0 = 0
                java.lang.Object r1 = r2.emit(r0, r1)
                return r1
        }
    }

    public D0(Qj.InterfaceC1833h r1) {
            r0 = this;
            r0.<init>()
            r0.f81876a = r1
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
            r4 = this;
            boolean r0 = r6 instanceof wa.D0.a
            if (r0 == 0) goto L13
            r0 = r6
            wa.D0$a r0 = (wa.D0.a) r0
            int r1 = r0.f81878b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f81878b = r1
            goto L18
        L13:
            wa.D0$a r0 = new wa.D0$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f81877a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f81878b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L50
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            r6 = r5
            kotlin.Pair r6 = (kotlin.Pair) r6
            java.lang.Object r6 = r6.component1()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 != 0) goto L50
            r0.f81878b = r3
            Qj.h r4 = r4.f81876a
            java.lang.Object r4 = r4.emit(r5, r0)
            if (r4 != r1) goto L50
            return r1
        L50:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
