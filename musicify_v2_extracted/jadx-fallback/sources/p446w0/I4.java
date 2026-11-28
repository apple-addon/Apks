package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.SliderKt$SliderImpl$drag$1$1", f = "Slider.kt", l = {}, m = "invokeSuspend")
public final class I4 extends p150gi.i implements p308oi.q<Nj.G, java.lang.Float, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.M4 f78287a;

    public I4(p446w0.M4 r1, kotlin.coroutines.Continuation<? super p446w0.I4> r2) {
            r0 = this;
            r0.f78287a = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(Nj.G r1, java.lang.Float r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            java.lang.Number r2 = (java.lang.Number) r2
            r2.floatValue()
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            w0.I4 r1 = new w0.I4
            w0.M4 r0 = r0.f78287a
            r1.<init>(r0, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            java.lang.Object r0 = r1.invokeSuspend(r0)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            w0.M4 r1 = r1.f78287a
            Aa.f r1 = r1.f78397o
            r1.invoke()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
