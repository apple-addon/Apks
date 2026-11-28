package G5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$2", f = "WindowInfoTrackerImpl.kt", l = {62}, m = "invokeSuspend")
public final class l extends p150gi.i implements p308oi.p<Pj.t<? super G5.n>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ G5.m f5049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.app.Activity f5050d;

    public l(G5.m r1, android.app.Activity r2, kotlin.coroutines.Continuation<? super G5.l> r3) {
            r0 = this;
            r0.f5049c = r1
            r0.f5050d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            G5.l r0 = new G5.l
            G5.m r1 = r2.f5049c
            android.app.Activity r2 = r2.f5050d
            r0.<init>(r1, r2, r4)
            r0.f5048b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Pj.t<? super G5.n> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Pj.t r1 = (Pj.t) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            G5.l r0 = (G5.l) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f5047a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r8)
            goto L40
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f5048b
            Pj.t r8 = (Pj.t) r8
            G5.j r1 = new G5.j
            r1.<init>(r8)
            G5.m r3 = r7.f5049c
            java.lang.Object r4 = r3.f5051a
            H5.a r4 = (H5.a) r4
            a5.i r5 = new a5.i
            r5.<init>()
            android.app.Activity r6 = r7.f5050d
            r4.a(r6, r5, r1)
            G5.k r4 = new G5.k
            r5 = 0
            r4.<init>(r3, r5, r1)
            r7.f5047a = r2
            java.lang.Object r7 = Pj.r.a(r8, r4, r7)
            if (r7 != r0) goto L40
            return r0
        L40:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
