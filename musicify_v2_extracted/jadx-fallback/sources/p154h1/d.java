package p154h1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", f = "NestedScrollModifier.kt", l = {199}, m = "dispatchPreFling-QWom1Mo", v = 1)
public final class d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f59015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p154h1.b f59016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59017c;

    public d(p154h1.b r1, p150gi.c r2) {
            r0 = this;
            r0.f59016b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            r2.f59015a = r3
            int r3 = r2.f59017c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 | r0
            r2.f59017c = r3
            h1.b r3 = r2.f59016b
            r0 = 0
            java.lang.Object r2 = r3.b(r0, r2)
            return r2
    }
}
