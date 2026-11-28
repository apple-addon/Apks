package p173i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", f = "SuspendingPointerInputFilter.kt", l = {890}, m = "withTimeout", v = 1)
public final class P<T> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Nj.J0 f59446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f59447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i1.T.a<java.lang.Object> f59448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59449d;

    public P(i1.T.a r1, p150gi.a r2) {
            r0 = this;
            r0.f59448c = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            r3.f59447b = r4
            int r4 = r3.f59449d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 | r0
            r3.f59449d = r4
            r4 = 0
            i1.T$a<java.lang.Object> r0 = r3.f59448c
            r1 = 0
            java.lang.Object r3 = r0.c1(r1, r4, r3)
            return r3
    }
}
