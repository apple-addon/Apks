package p290o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p290o0.l f66375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p290o0.k f66376b;

    public j(p290o0.l r1, p290o0.k r2) {
            r0 = this;
            r0.<init>()
            r0.f66375a = r1
            r0.f66376b = r2
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final java.lang.Object invoke(p173i1.E r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r1 = this;
            o0.l r0 = r1.f66375a
            o0.k r1 = r1.f66376b
            java.lang.Object r1 = p311p0.J.c(r2, r0, r1, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto Ld
            return r1
        Ld:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
