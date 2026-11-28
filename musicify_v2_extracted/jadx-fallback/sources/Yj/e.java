package Yj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.selects.SelectImplementation", f = "Select.kt", l = {453, 456}, m = "doSelectSuspend")
public final class e extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Yj.d f27450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f27451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Yj.d<java.lang.Object> f27452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27453d;

    public e(Yj.d r1, p150gi.c r2) {
            r0 = this;
            r0.f27452c = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f27451b = r2
            int r2 = r1.f27453d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f27453d = r2
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = Yj.d.f27435f
            Yj.d<java.lang.Object> r2 = r1.f27452c
            java.lang.Object r1 = r2.f(r1)
            return r1
    }
}
