package p024b0;

/* JADX INFO: renamed from: b0.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$1$1", f = "TextFieldCursor.kt", l = {60}, m = "invokeSuspend", v = 1)
public final class C3033p1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p233l0.D f34634b;

    public C3033p1(p233l0.D r1, kotlin.coroutines.Continuation<? super p024b0.C3033p1> r2) {
            r0 = this;
            r0.f34634b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            b0.p1 r1 = new b0.p1
            l0.D r0 = r0.f34634b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            b0.p1 r0 = (p024b0.C3033p1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f34633a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L31
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            r3.f34633a = r2
            l0.D r4 = r3.f34634b
            r4.getClass()
            l0.C r1 = new l0.C
            r2 = 0
            r1.<init>(r4, r2)
            java.lang.Object r3 = Nj.H.e(r1, r3)
            if (r3 != r0) goto L2c
            goto L2e
        L2c:
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L2e:
            if (r3 != r0) goto L31
            return r0
        L31:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
