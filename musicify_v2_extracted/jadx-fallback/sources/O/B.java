package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2", f = "Scrollable.kt", l = {1048}, m = "invokeSuspend", v = 1)
public final class B extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Float>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.C f13700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public I.C1253n f13701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f13703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ O.C f13704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ O.i1.a f13705f;

    public B(float r1, O.C r2, O.i1.a r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f13703d = r1
            r0.f13704e = r2
            r0.f13705f = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            O.B r3 = new O.B
            O.i1$a r0 = r2.f13705f
            float r1 = r2.f13703d
            O.C r2 = r2.f13704e
            r3.<init>(r1, r2, r0, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Float> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.B r0 = (O.B) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f13702c
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            I.n r0 = r8.f13701b
            kotlin.jvm.internal.C r8 = r8.f13700a
            p020ai.r.b(r9)     // Catch: java.util.concurrent.CancellationException -> L58
            goto L64
        L11:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L19:
            p020ai.r.b(r9)
            float r9 = r8.f13703d
            float r1 = java.lang.Math.abs(r9)
            r3 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L66
            kotlin.jvm.internal.C r1 = new kotlin.jvm.internal.C
            r1.<init>()
            r1.f62966a = r9
            kotlin.jvm.internal.C r3 = new kotlin.jvm.internal.C
            r3.<init>()
            r4 = 28
            r5 = 0
            I.n r9 = Gj.p.b(r5, r9, r4)
            O.C r4 = r8.f13704e     // Catch: java.util.concurrent.CancellationException -> L56
            I.y<java.lang.Float> r5 = r4.f13712a     // Catch: java.util.concurrent.CancellationException -> L56
            O.i1$a r6 = r8.f13705f     // Catch: java.util.concurrent.CancellationException -> L56
            O.A r7 = new O.A     // Catch: java.util.concurrent.CancellationException -> L56
            r7.<init>(r3, r6, r1, r4)     // Catch: java.util.concurrent.CancellationException -> L56
            r8.f13700a = r1     // Catch: java.util.concurrent.CancellationException -> L56
            r8.f13701b = r9     // Catch: java.util.concurrent.CancellationException -> L56
            r8.f13702c = r2     // Catch: java.util.concurrent.CancellationException -> L56
            r2 = 0
            java.lang.Object r8 = I.C1269v0.d(r9, r5, r2, r7, r8)     // Catch: java.util.concurrent.CancellationException -> L56
            if (r8 != r0) goto L54
            return r0
        L54:
            r8 = r1
            goto L64
        L56:
            r0 = r9
            r8 = r1
        L58:
            java.lang.Object r9 = r0.d()
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            r8.f62966a = r9
        L64:
            float r9 = r8.f62966a
        L66:
            java.lang.Float r8 = new java.lang.Float
            r8.<init>(r9)
            return r8
    }
}
