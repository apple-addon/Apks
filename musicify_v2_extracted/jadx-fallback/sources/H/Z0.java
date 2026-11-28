package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1", f = "AnimationModifier.kt", l = {242}, m = "invokeSuspend", v = 1)
public final class Z0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H.Y0.a f5729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f5730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f5731d;

    public Z0(H.Y0.a r1, long r2, H.Y0 r4, kotlin.coroutines.Continuation<? super H.Z0> r5) {
            r0 = this;
            r0.f5729b = r1
            r0.f5730c = r2
            r0.f5731d = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            H.Z0 r0 = new H.Z0
            long r2 = r6.f5730c
            H.Y0 r4 = r6.f5731d
            H.Y0$a r1 = r6.f5729b
            r5 = r8
            r0.<init>(r1, r2, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            H.Z0 r0 = (H.Z0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f5728a
            H.Y0$a r2 = r10.f5729b
            H.Y0 r3 = r10.f5731d
            r4 = 1
            if (r1 == 0) goto L19
            if (r1 != r4) goto L11
            p020ai.r.b(r11)
            goto L34
        L11:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L19:
            p020ai.r.b(r11)
            O1.l r5 = new O1.l
            long r6 = r10.f5730c
            r5.<init>(r6)
            I.l<O1.l> r6 = r3.f5713L
            r10.f5728a = r4
            r7 = 0
            r9 = 12
            I.c<O1.l, I.p> r4 = r2.f5719a
            r8 = r10
            java.lang.Object r11 = I.C1231c.c(r4, r5, r6, r7, r8, r9)
            if (r11 != r0) goto L34
            return r0
        L34:
            I.j r11 = (I.C1245j) r11
            I.i r10 = r11.f6778b
            I.i r11 = I.EnumC1243i.Finished
            if (r10 != r11) goto L3f
            r3.getClass()
        L3f:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
