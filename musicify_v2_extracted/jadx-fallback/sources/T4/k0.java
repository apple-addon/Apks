package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.SeparatorState", f = "Separators.kt", l = {214, 216, 217}, m = "onEvent")
public final class k0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.paging.i0 f21001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f21002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.i0<java.lang.Object, java.lang.Object> f21003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21004d;

    public k0(androidx.paging.i0 r1, p150gi.c r2) {
            r0 = this;
            r0.f21003c = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f21002b = r2
            int r2 = r1.f21004d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f21004d = r2
            androidx.paging.i0<java.lang.Object, java.lang.Object> r2 = r1.f21003c
            r0 = 0
            java.lang.Object r1 = r2.a(r0, r1)
            return r1
    }
}
