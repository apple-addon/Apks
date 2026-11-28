package S5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S5.f<java.lang.Object> f19122a;

    public e(S5.f<java.lang.Object> r1) {
            r0 = this;
            r0.f19122a = r1
            r0.<init>()
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r2, android.content.Intent r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "intent"
            kotlin.jvm.internal.l.g(r3, r2)
            S5.f<java.lang.Object> r1 = r1.f19122a
            r1.f(r3)
            return
    }
}
