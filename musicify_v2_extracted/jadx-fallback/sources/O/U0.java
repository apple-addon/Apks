package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2", f = "Scrollable.kt", l = {1119}, m = "invokeSuspend", v = 1)
public final class U0 extends p150gi.i implements p308oi.p<O.B0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f13892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O.m1 f13893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f13894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.C f13895e;

    public U0(O.m1 r1, long r2, kotlin.jvm.internal.C r4, kotlin.coroutines.Continuation<? super O.U0> r5) {
            r0 = this;
            r0.f13893c = r1
            r0.f13894d = r2
            r0.f13895e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            O.U0 r0 = new O.U0
            long r2 = r6.f13894d
            kotlin.jvm.internal.C r4 = r6.f13895e
            O.m1 r1 = r6.f13893c
            r5 = r8
            r0.<init>(r1, r2, r4, r5)
            r0.f13892b = r7
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O.B0 r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O.B0 r1 = (O.B0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.U0 r0 = (O.U0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f13891a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r12)
            goto L39
        Ld:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L15:
            p020ai.r.b(r12)
            java.lang.Object r12 = r11.f13892b
            O.B0 r12 = (O.B0) r12
            O.m1 r1 = r11.f13893c
            long r3 = r11.f13894d
            float r6 = r1.g(r3)
            O.T0 r8 = new O.T0
            kotlin.jvm.internal.C r3 = r11.f13895e
            r8.<init>(r3, r1, r12)
            r11.f13891a = r2
            r7 = 0
            r10 = 12
            r5 = 0
            r9 = r11
            java.lang.Object r11 = I.C1269v0.c(r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L39
            return r0
        L39:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
