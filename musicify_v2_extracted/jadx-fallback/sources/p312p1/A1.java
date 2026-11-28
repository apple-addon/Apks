package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1", f = "WindowRecomposer.android.kt", l = {115, 122}, m = "invokeSuspend", v = 1)
public final class A1 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super java.lang.Float>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Pj.j f67767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f67768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f67769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.content.ContentResolver f67770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ android.net.Uri f67771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p312p1.B1 f67772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Pj.c f67773g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f67774h;

    public A1(android.content.ContentResolver r1, android.net.Uri r2, p312p1.B1 r3, Pj.c r4, android.content.Context r5, kotlin.coroutines.Continuation r6) {
            r0 = this;
            r0.f67770d = r1
            r0.f67771e = r2
            r0.f67772f = r3
            r0.f67773g = r4
            r0.f67774h = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            p1.A1 r0 = new p1.A1
            Pj.c r4 = r7.f67773g
            p1.B1 r3 = r7.f67772f
            android.content.ContentResolver r1 = r7.f67770d
            android.net.Uri r2 = r7.f67771e
            android.content.Context r5 = r7.f67774h
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0.f67769c = r8
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super java.lang.Float> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            p1.A1 r0 = (p312p1.A1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f67768b
            p1.B1 r2 = r10.f67772f
            r3 = 2
            r4 = 1
            android.content.ContentResolver r5 = r10.f67770d
            if (r1 == 0) goto L30
            if (r1 == r4) goto L26
            if (r1 != r3) goto L1e
            Pj.j r1 = r10.f67767a
            java.lang.Object r6 = r10.f67769c
            Qj.h r6 = (Qj.InterfaceC1833h) r6
            p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L1c
        L19:
            r11 = r6
            r6 = r1
            goto L44
        L1c:
            r10 = move-exception
            goto L86
        L1e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L26:
            Pj.j r1 = r10.f67767a
            java.lang.Object r6 = r10.f67769c
            Qj.h r6 = (Qj.InterfaceC1833h) r6
            p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L1c
            goto L55
        L30:
            p020ai.r.b(r11)
            java.lang.Object r11 = r10.f67769c
            Qj.h r11 = (Qj.InterfaceC1833h) r11
            android.net.Uri r1 = r10.f67771e
            r6 = 0
            r5.registerContentObserver(r1, r6, r2)
            Pj.c r1 = r10.f67773g     // Catch: java.lang.Throwable -> L1c
            Pj.c$a r6 = new Pj.c$a     // Catch: java.lang.Throwable -> L1c
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L1c
        L44:
            r10.f67769c = r11     // Catch: java.lang.Throwable -> L1c
            r10.f67767a = r6     // Catch: java.lang.Throwable -> L1c
            r10.f67768b = r4     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r1 = r6.a(r10)     // Catch: java.lang.Throwable -> L1c
            if (r1 != r0) goto L51
            goto L7f
        L51:
            r9 = r6
            r6 = r11
            r11 = r1
            r1 = r9
        L55:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1c
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1c
            if (r11 == 0) goto L80
            r1.next()     // Catch: java.lang.Throwable -> L1c
            android.content.Context r11 = r10.f67774h     // Catch: java.lang.Throwable -> L1c
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r7 = "animator_duration_scale"
            r8 = 1065353216(0x3f800000, float:1.0)
            float r11 = android.provider.Settings.Global.getFloat(r11, r7, r8)     // Catch: java.lang.Throwable -> L1c
            java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L1c
            r7.<init>(r11)     // Catch: java.lang.Throwable -> L1c
            r10.f67769c = r6     // Catch: java.lang.Throwable -> L1c
            r10.f67767a = r1     // Catch: java.lang.Throwable -> L1c
            r10.f67768b = r3     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r11 = r6.emit(r7, r10)     // Catch: java.lang.Throwable -> L1c
            if (r11 != r0) goto L19
        L7f:
            return r0
        L80:
            r5.unregisterContentObserver(r2)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L86:
            r5.unregisterContentObserver(r2)
            throw r10
    }
}
