package p312p1;

/* JADX INFO: renamed from: p1.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1", f = "PlatformTextInputModifierNode.kt", l = {230}, m = "startInputMethod", v = 1)
public final class C5655e0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f67903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p312p1.C5661h0.a f67904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f67905c;

    public C5655e0(p312p1.C5661h0.a r1, p150gi.c r2) {
            r0 = this;
            r0.f67904b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f67903a = r2
            int r2 = r1.f67905c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f67905c = r2
            p1.h0$a r2 = r1.f67904b
            r0 = 0
            fi.a r1 = r2.a(r0, r1)
            return r1
    }
}
