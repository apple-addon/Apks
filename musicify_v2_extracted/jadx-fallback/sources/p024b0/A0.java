package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A0 implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p311p0.p0 f34141a;

    public A0(p311p0.p0 r1) {
            r0 = this;
            r0.<init>()
            r0.f34141a = r1
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final java.lang.Object invoke(p173i1.E r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r1 = this;
            p0.p0 r1 = r1.f34141a
            p0.p0$a r0 = r1.f67656B
            p0.p0$b r1 = r1.f67655A
            java.lang.Object r1 = p311p0.J.c(r2, r0, r1, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto Lf
            return r1
        Lf:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
