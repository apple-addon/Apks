package p263mc;

/* JADX INFO: renamed from: mc.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.widget.BaseConfigurableWidgetRepository", f = "BaseConfigurableWidgetRepository.kt", l = {72}, m = "getDataSource")
public final class C5483b extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p263mc.AbstractC5489h f65341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f65342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p263mc.AbstractC5489h f65343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f65344d;

    public C5483b(p263mc.AbstractC5489h r1, p150gi.c r2) {
            r0 = this;
            r0.f65343c = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f65342b = r2
            int r2 = r1.f65344d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f65344d = r2
            mc.h r2 = r1.f65343c
            r0 = 0
            java.io.Serializable r1 = r2.a(r0, r1)
            return r1
    }
}
