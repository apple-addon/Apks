package p116f5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.coroutines.Pool", f = "ConnectionPoolImpl.kt", l = {212}, m = "acquire")
public final class g extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p116f5.h f57942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f57943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p116f5.h f57944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f57945d;

    public g(p116f5.h r1, p150gi.c r2) {
            r0 = this;
            r0.f57944c = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f57943b = r2
            int r2 = r1.f57945d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f57945d = r2
            f5.h r2 = r1.f57944c
            java.lang.Object r1 = r2.a(r1)
            return r1
    }
}
