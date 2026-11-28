package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$textContextMenuToolbarHandlerNode$2", f = "TextFieldCoreModifier.kt", l = {}, m = "invokeSuspend", v = 1)
public final class R0 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p233l0.P0 f63102a;

    public R0(p233l0.P0 r1, kotlin.coroutines.Continuation<? super p233l0.R0> r2) {
            r0 = this;
            r0.f63102a = r1
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
            r1 = this;
            l0.R0 r0 = new l0.R0
            l0.P0 r1 = r1.f63102a
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            l0.R0 r0 = (p233l0.R0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            l0.P0 r1 = r1.f63102a
            m0.q r1 = r1.f63080W
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            z0.C0 r1 = r1.f64759u
            r1.setValue(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
