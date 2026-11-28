package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1", f = "WindowRecomposer.android.kt", l = {228}, m = "invokeSuspend", v = 1)
public final class w1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.U0 f68049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.view.View f68050c;

    public w1(p506z0.U0 r1, android.view.View r2, kotlin.coroutines.Continuation<? super p312p1.w1> r3) {
            r0 = this;
            r0.f68049b = r1
            r0.f68050c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            p1.w1 r2 = new p1.w1
            z0.U0 r0 = r1.f68049b
            android.view.View r1 = r1.f68050c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            p1.w1 r0 = (p312p1.w1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f68048a
            android.view.View r2 = r7.f68050c
            r3 = 2131361994(0x7f0a00ca, float:1.8343756E38)
            r4 = 1
            r5 = 0
            z0.U0 r6 = r7.f68049b
            if (r1 == 0) goto L1f
            if (r1 != r4) goto L17
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L15
            goto L38
        L15:
            r7 = move-exception
            goto L44
        L17:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1f:
            p020ai.r.b(r8)
            r7.f68048a = r4     // Catch: java.lang.Throwable -> L15
            Qj.y0 r8 = r6.f85949v     // Catch: java.lang.Throwable -> L15
            z0.V0 r1 = new z0.V0     // Catch: java.lang.Throwable -> L15
            r4 = 2
            r1.<init>(r4, r5)     // Catch: java.lang.Throwable -> L15
            java.lang.Object r7 = com.apple.android.music.library3.Q0.w(r8, r1, r7)     // Catch: java.lang.Throwable -> L15
            if (r7 != r0) goto L33
            goto L35
        L33:
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L15
        L35:
            if (r7 != r0) goto L38
            return r0
        L38:
            z0.x r7 = p312p1.C1.b(r2)
            if (r7 != r6) goto L41
            r2.setTag(r3, r5)
        L41:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L44:
            z0.x r8 = p312p1.C1.b(r2)
            if (r8 != r6) goto L4d
            r2.setTag(r3, r5)
        L4d:
            throw r7
    }
}
