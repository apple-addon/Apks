package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$4$1", f = "ModalBottomSheet.kt", l = {}, m = "invokeSuspend")
public final class F2 extends p150gi.i implements p308oi.q<Nj.G, java.lang.Float, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ float f78160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Float, kotlin.Unit> f78161b;

    public F2(p308oi.l<? super java.lang.Float, kotlin.Unit> r1, kotlin.coroutines.Continuation<? super p446w0.F2> r2) {
            r0 = this;
            r0.f78161b = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(Nj.G r1, java.lang.Float r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            java.lang.Number r2 = (java.lang.Number) r2
            float r1 = r2.floatValue()
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            w0.F2 r2 = new w0.F2
            oi.l<java.lang.Float, kotlin.Unit> r0 = r0.f78161b
            r2.<init>(r0, r3)
            r2.f78160a = r1
            kotlin.Unit r0 = kotlin.Unit.f62964a
            java.lang.Object r0 = r2.invokeSuspend(r0)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            float r2 = r1.f78160a
            java.lang.Float r0 = new java.lang.Float
            r0.<init>(r2)
            oi.l<java.lang.Float, kotlin.Unit> r1 = r1.f78161b
            r1.invoke(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
