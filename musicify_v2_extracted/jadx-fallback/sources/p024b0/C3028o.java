package p024b0;

/* JADX INFO: renamed from: b0.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$2$1", f = "BasicSecureTextField.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C3028o extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f34618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p024b0.C3003f1 f34619b;

    public C3028o(boolean r1, p024b0.C3003f1 r2, kotlin.coroutines.Continuation<? super p024b0.C3028o> r3) {
            r0 = this;
            r0.f34618a = r1
            r0.f34619b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            b0.o r2 = new b0.o
            boolean r0 = r1.f34618a
            b0.f1 r1 = r1.f34619b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            b0.o r0 = (p024b0.C3028o) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            boolean r2 = r1.f34618a
            if (r2 != 0) goto L11
            b0.f1 r1 = r1.f34619b
            b0.b1 r1 = r1.f34504b
            r2 = -1
            r1.b(r2)
        L11:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
