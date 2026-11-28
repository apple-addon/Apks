package K;

/* JADX INFO: renamed from: K.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.HoverableNode", f = "Hoverable.kt", l = {114}, m = "emitExit", v = 1)
public final class C1562u0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f9806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K.C1564v0 f9807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9808c;

    public C1562u0(K.C1564v0 r1, p150gi.c r2) {
            r0 = this;
            r0.f9807b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f9806a = r2
            int r2 = r1.f9808c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f9808c = r2
            K.v0 r2 = r1.f9807b
            java.lang.Object r1 = K.C1564v0.s2(r2, r1)
            return r1
    }
}
