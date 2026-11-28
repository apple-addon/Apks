package p139g7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.bootstrapper.storeapi.StoreApiDialogConnector", f = "StoreApiDialogConnector.kt", l = {137}, m = "reAuthNeeded")
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f58658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p139g7.b f58659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f58660c;

    public c(p139g7.b r1, p150gi.c r2) {
            r0 = this;
            r0.f58659b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f58658a = r2
            int r2 = r1.f58660c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f58660c = r2
            g7.b r2 = r1.f58659b
            java.lang.Object r1 = r2.e(r1)
            return r1
    }
}
