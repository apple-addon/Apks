package Ub;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.effects.AnimatedTextEffectsKt$AnimatedTextShimmer$1$1", f = "AnimatedTextEffects.kt", l = {96, 99}, m = "invokeSuspend")
public final class o extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f22603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p507z1.C7015c f22604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f22605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I.M f22606e;

    public o(boolean r1, p507z1.C7015c r2, I.C1231c r3, I.M r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f22603b = r1
            r0.f22604c = r2
            r0.f22605d = r3
            r0.f22606e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            Ub.o r0 = new Ub.o
            boolean r1 = r6.f22603b
            z1.c r2 = r6.f22604c
            I.c<java.lang.Float, I.o> r3 = r6.f22605d
            I.M r4 = r6.f22606e
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Ub.o r0 = (Ub.o) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f22602a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r12)
            goto L73
        L10:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L18:
            p020ai.r.b(r12)
            goto L75
        L1c:
            p020ai.r.b(r12)
            boolean r12 = r11.f22603b
            z1.c r1 = r11.f22604c
            java.lang.String r4 = "ShimmerAnimation"
            if (r12 == 0) goto L50
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r2 = "Starting text shimmer animation - text "
            r12.<init>(r2)
            r12.append(r1)
            java.lang.String r12 = r12.toString()
            com.google.android.exoplayer2.util.Log.d(r4, r12)
            java.lang.Float r6 = new java.lang.Float
            r12 = 1065353216(0x3f800000, float:1.0)
            r6.<init>(r12)
            r11.f22602a = r3
            r8 = 0
            r10 = 12
            I.c<java.lang.Float, I.o> r5 = r11.f22605d
            I.M r7 = r11.f22606e
            r9 = r11
            java.lang.Object r11 = I.C1231c.c(r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L75
            goto L72
        L50:
            r9 = r11
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Stopping text shimmer animation - text "
            r11.<init>(r12)
            r11.append(r1)
            java.lang.String r11 = r11.toString()
            com.google.android.exoplayer2.util.Log.d(r4, r11)
            java.lang.Float r11 = new java.lang.Float
            r12 = 0
            r11.<init>(r12)
            r9.f22602a = r2
            I.c<java.lang.Float, I.o> r12 = r9.f22605d
            java.lang.Object r11 = r12.e(r11, r9)
            if (r11 != r0) goto L73
        L72:
            return r0
        L73:
            kotlin.Unit r11 = kotlin.Unit.f62964a
        L75:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
