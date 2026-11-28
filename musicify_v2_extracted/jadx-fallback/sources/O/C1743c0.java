package O;

/* JADX INFO: renamed from: O.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.DraggableNode$drag$2", f = "Draggable.kt", l = {317}, m = "invokeSuspend", v = 1)
public final class C1743c0 extends p150gi.i implements p308oi.p<O.X, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f13960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O.T.b.a f13961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O.C1745d0 f13962d;

    public C1743c0(O.T.b.a r1, O.C1745d0 r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f13961c = r1
            r0.f13962d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            O.c0 r0 = new O.c0
            O.T$b$a r1 = r2.f13961c
            O.d0 r2 = r2.f13962d
            r0.<init>(r1, r2, r4)
            r0.f13960b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O.X r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O.X r1 = (O.X) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.c0 r0 = (O.C1743c0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f13959a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L2f
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f13960b
            O.X r6 = (O.X) r6
            O.b0 r1 = new O.b0
            O.d0 r3 = r5.f13962d
            r4 = 0
            r1.<init>(r6, r4, r3)
            r5.f13959a = r2
            O.T$b$a r6 = r5.f13961c
            java.lang.Object r5 = r6.invoke(r1, r5)
            if (r5 != r0) goto L2f
            return r0
        L2f:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
