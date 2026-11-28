package p446w0;

/* JADX INFO: renamed from: w0.y2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$1", f = "ModalBottomSheet.kt", l = {178}, m = "invokeSuspend")
public final class C6535y2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f79992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f79993b;

    public C6535y2(I.C1231c<java.lang.Float, I.C1255o> r1, kotlin.coroutines.Continuation<? super p446w0.C6535y2> r2) {
            r0 = this;
            r0.f79993b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            w0.y2 r1 = new w0.y2
            I.c<java.lang.Float, I.o> r0 = r0.f79993b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            w0.y2 r0 = (p446w0.C6535y2) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f79992a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r8)
            goto L2f
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            r8 = r2
            java.lang.Float r2 = new java.lang.Float
            r1 = 0
            r2.<init>(r1)
            r7.f79992a = r8
            r4 = 0
            r6 = 14
            I.c<java.lang.Float, I.o> r1 = r7.f79993b
            r3 = 0
            r5 = r7
            java.lang.Object r7 = I.C1231c.c(r1, r2, r3, r4, r5, r6)
            if (r7 != r0) goto L2f
            return r0
        L2f:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
