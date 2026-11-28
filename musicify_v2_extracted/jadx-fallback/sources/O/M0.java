package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$scrollBy$2", f = "ScrollExtensions.kt", l = {}, m = "invokeSuspend", v = 1)
public final class M0 extends p150gi.i implements p308oi.p<O.O0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f13802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.C f13803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f13804c;

    public M0(kotlin.jvm.internal.C r1, float r2, kotlin.coroutines.Continuation<? super O.M0> r3) {
            r0 = this;
            r0.f13803b = r1
            r0.f13804c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            O.M0 r0 = new O.M0
            kotlin.jvm.internal.C r1 = r2.f13803b
            float r2 = r2.f13804c
            r0.<init>(r1, r2, r4)
            r0.f13802a = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O.O0 r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O.O0 r1 = (O.O0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.M0 r0 = (O.M0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            java.lang.Object r2 = r1.f13802a
            O.O0 r2 = (O.O0) r2
            float r0 = r1.f13804c
            float r2 = r2.c(r0)
            kotlin.jvm.internal.C r1 = r1.f13803b
            r1.f62966a = r2
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
