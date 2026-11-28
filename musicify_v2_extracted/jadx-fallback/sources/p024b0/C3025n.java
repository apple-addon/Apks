package p024b0;

/* JADX INFO: renamed from: b0.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$1$1", f = "BasicSecureTextField.kt", l = {145}, m = "invokeSuspend", v = 1)
public final class C3025n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p024b0.C3003f1 f34611b;

    public C3025n(p024b0.C3003f1 r1, kotlin.coroutines.Continuation<? super p024b0.C3025n> r2) {
            r0 = this;
            r0.f34611b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            b0.n r1 = new b0.n
            b0.f1 r0 = r0.f34611b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            b0.n r0 = (p024b0.C3025n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f34610a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L34
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            r4.f34610a = r2
            b0.f1 r5 = r4.f34611b
            Pj.c r1 = r5.f34507e
            Qj.c r1 = com.apple.android.music.library3.Q0.m(r1)
            b0.d1 r2 = new b0.d1
            r3 = 0
            r2.<init>(r5, r3)
            java.lang.Object r4 = com.apple.android.music.library3.Q0.k(r1, r2, r4)
            if (r4 != r0) goto L2f
            goto L31
        L2f:
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L31:
            if (r4 != r0) goto L34
            return r0
        L34:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
