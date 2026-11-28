package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.platform.AndroidComposeView", f = "AndroidComposeView.android.kt", l = {776}, m = "textInputSession", v = 1)
public final class r extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f68023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.platform.a f68024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68025c;

    public r(androidx.compose.ui.platform.a r1, p150gi.c r2) {
            r0 = this;
            r0.f68024b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f68023a = r2
            int r2 = r1.f68025c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f68025c = r2
            androidx.compose.ui.platform.a r2 = r1.f68024b
            r0 = 0
            fi.a r1 = r2.b(r0, r1)
            return r1
    }
}
