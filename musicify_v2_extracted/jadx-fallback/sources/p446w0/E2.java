package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1", f = "ModalBottomSheet.kt", l = {164}, m = "invokeSuspend")
public final class E2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6461n4 f78099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f78100c;

    public E2(p446w0.C6461n4 r1, float r2, kotlin.coroutines.Continuation<? super p446w0.E2> r3) {
            r0 = this;
            r0.f78099b = r1
            r0.f78100c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            w0.E2 r2 = new w0.E2
            w0.n4 r0 = r1.f78099b
            float r1 = r1.f78100c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            w0.E2 r0 = (p446w0.E2) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f78098a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            goto L70
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            r6.f78098a = r2
            w0.n4 r7 = r6.f78099b
            x0.v<w0.o4> r7 = r7.f79432d
            z0.C0 r1 = r7.f82715g
            java.lang.Object r1 = r1.getValue()
            float r2 = r7.g()
            float r3 = r6.f78100c
            java.lang.Object r2 = r7.c(r2, r3, r1)
            oi.l<T, java.lang.Boolean> r4 = r7.f82712d
            java.lang.Object r4 = r4.invoke(r2)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            r5 = 0
            if (r4 == 0) goto L53
            x0.k r1 = new x0.k
            r1.<init>(r7, r3, r5)
            K.O0 r3 = K.O0.Default
            java.lang.Object r6 = r7.b(r2, r3, r1, r6)
            if (r6 != r0) goto L4b
            goto L4d
        L4b:
            kotlin.Unit r6 = kotlin.Unit.f62964a
        L4d:
            if (r6 != r0) goto L50
            goto L68
        L50:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            goto L68
        L53:
            x0.k r2 = new x0.k
            r2.<init>(r7, r3, r5)
            K.O0 r3 = K.O0.Default
            java.lang.Object r6 = r7.b(r1, r3, r2, r6)
            if (r6 != r0) goto L61
            goto L63
        L61:
            kotlin.Unit r6 = kotlin.Unit.f62964a
        L63:
            if (r6 != r0) goto L66
            goto L68
        L66:
            kotlin.Unit r6 = kotlin.Unit.f62964a
        L68:
            if (r6 != r0) goto L6b
            goto L6d
        L6b:
            kotlin.Unit r6 = kotlin.Unit.f62964a
        L6d:
            if (r6 != r0) goto L70
            return r0
        L70:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
