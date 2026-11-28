package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollingLogic", f = "Scrollable.kt", l = {857}, m = "doFlingAnimation-QWom1Mo", v = 1)
public final class h1 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.E f14012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O.m1 f14014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14015d;

    public h1(O.m1 r1, p150gi.c r2) {
            r0 = this;
            r0.f14014c = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            r2.f14013b = r3
            int r3 = r2.f14015d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 | r0
            r2.f14015d = r3
            O.m1 r3 = r2.f14014c
            r0 = 0
            java.lang.Object r2 = r3.a(r0, r2)
            return r2
    }
}
