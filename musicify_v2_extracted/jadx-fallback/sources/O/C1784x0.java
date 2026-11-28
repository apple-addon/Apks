package O;

/* JADX INFO: renamed from: O.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$untilNull$1", f = "MouseWheelScrollable.kt", l = {207}, m = "invokeSuspend", v = 1)
public final class C1784x0 extends p150gi.h implements p308oi.p<Fj.k<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f14309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I.C1273x0 f14312d;

    public C1784x0(I.C1273x0 r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f14312d = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            O.x0 r0 = new O.x0
            I.x0 r1 = r1.f14312d
            r0.<init>(r1, r3)
            r0.f14311c = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Fj.k<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Fj.k r1 = (Fj.k) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.x0 r0 = (O.C1784x0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f14310b
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r1 = r4.f14309a
            java.lang.Object r3 = r4.f14311c
            Fj.k r3 = (Fj.k) r3
            p020ai.r.b(r5)
            goto L39
        L13:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L1b:
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.f14311c
            Fj.k r5 = (Fj.k) r5
            r3 = r5
        L23:
            I.x0 r5 = r4.f14312d
            java.lang.Object r1 = r5.invoke()
            if (r1 == 0) goto L38
            r4.f14311c = r3
            r4.f14309a = r1
            r4.f14310b = r2
            fi.a r5 = r3.a(r1, r4)
            if (r5 != r0) goto L39
            return r0
        L38:
            r1 = 0
        L39:
            if (r1 != 0) goto L23
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
