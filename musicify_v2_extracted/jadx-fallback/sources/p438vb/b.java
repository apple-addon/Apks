package p438vb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.operations.icloud.ICloudBagProvider", f = "ICloudExtensions.kt", l = {115}, m = "fetchBag")
public final class b extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f77589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p438vb.c f77590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f77591c;

    public b(p438vb.c r1, p150gi.c r2) {
            r0 = this;
            r0.f77590b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f77589a = r2
            int r2 = r1.f77591c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f77591c = r2
            vb.c r2 = r1.f77590b
            java.lang.Object r1 = r2.a(r1)
            return r1
    }
}
