package p173i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", f = "SuspendingPointerInputFilter.kt", l = {860}, m = "withTimeoutOrNull", v = 1)
public final class S<T> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f59453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1.T.a<java.lang.Object> f59454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59455c;

    public S(i1.T.a r1, p150gi.a r2) {
            r0 = this;
            r0.f59454b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            r3.f59453a = r4
            int r4 = r3.f59455c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 | r0
            r3.f59455c = r4
            r4 = 0
            i1.T$a<java.lang.Object> r0 = r3.f59454b
            r1 = 0
            java.lang.Object r3 = r0.J(r1, r4, r3)
            return r3
    }
}
