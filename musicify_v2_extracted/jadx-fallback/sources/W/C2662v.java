package W;

/* JADX INFO: renamed from: W.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1", f = "LazyLayoutItemAnimation.kt", l = {204}, m = "invokeSuspend", v = 1)
public final class C2662v extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W.C2659s f24625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I.C1250l0 f24626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Y0.e f24627d;

    public C2662v(W.C2659s r1, I.C1250l0 r2, Y0.e r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f24625b = r1
            r0.f24626c = r2
            r0.f24627d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            W.v r3 = new W.v
            W.s r0 = r2.f24625b
            I.l0 r1 = r2.f24626c
            Y0.e r2 = r2.f24627d
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            W.v r0 = (W.C2662v) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            r1 = 0
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r10.f24624a
            W.s r3 = r10.f24625b
            r4 = 1
            if (r2 == 0) goto L1b
            if (r2 != r4) goto L13
            p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L10
            goto L3b
        L10:
            r0 = move-exception
            r10 = r0
            goto L48
        L13:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1b:
            p020ai.r.b(r11)
            r11 = r4
            I.c<java.lang.Float, I.o> r4 = r3.f24594p     // Catch: java.lang.Throwable -> L10
            java.lang.Float r5 = new java.lang.Float     // Catch: java.lang.Throwable -> L10
            r2 = 0
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L10
            I.l0 r6 = r10.f24626c     // Catch: java.lang.Throwable -> L10
            Y0.e r2 = r10.f24627d     // Catch: java.lang.Throwable -> L10
            W.u r7 = new W.u     // Catch: java.lang.Throwable -> L10
            r7.<init>(r2, r1, r3)     // Catch: java.lang.Throwable -> L10
            r10.f24624a = r11     // Catch: java.lang.Throwable -> L10
            r9 = 4
            r8 = r10
            java.lang.Object r10 = I.C1231c.c(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L10
            if (r10 != r0) goto L3b
            return r0
        L3b:
            z0.C0 r10 = r3.f24590k     // Catch: java.lang.Throwable -> L10
            java.lang.Boolean r11 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L10
            r10.setValue(r11)     // Catch: java.lang.Throwable -> L10
            r3.e(r1)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L48:
            int r11 = W.C2659s.f24579t
            r3.e(r1)
            throw r10
    }
}
