package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.SuppressLint({"HandlerLeak"})
public final class l extends Ge.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f61167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p206je.C5158e f61168b;

    public l(p206je.C5158e r1, android.content.Context r2) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f61168b = r1
            android.os.Looper r1 = android.os.Looper.myLooper()
            if (r1 != 0) goto L10
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            goto L14
        L10:
            android.os.Looper r1 = android.os.Looper.myLooper()
        L14:
            r0.<init>(r1)
            android.content.Context r1 = r2.getApplicationContext()
            r0.f61167a = r1
            return
    }

    @Override // android.os.Handler
    public final void handleMessage(android.os.Message r5) {
            r4 = this;
            int r5 = r5.what
            r0 = 1
            if (r5 == r0) goto L15
            java.lang.String r4 = java.lang.String.valueOf(r5)
            int r4 = r4.length()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            int r4 = r4 + 39
            r5.<init>(r4)
            return
        L15:
            int r5 = p206je.C5159f.f61154a
            je.e r1 = r4.f61168b
            android.content.Context r4 = r4.f61167a
            int r5 = r1.b(r4, r5)
            java.util.concurrent.atomic.AtomicBoolean r2 = p206je.i.f61157a
            if (r5 == r0) goto L2e
            r0 = 2
            if (r5 == r0) goto L2e
            r0 = 3
            if (r5 == r0) goto L2e
            r0 = 9
            if (r5 == r0) goto L2e
            return
        L2e:
            java.lang.String r0 = "n"
            android.content.Intent r0 = r1.a(r5, r4, r0)
            if (r0 != 0) goto L38
            r0 = 0
            goto L3f
        L38:
            r2 = 201326592(0xc000000, float:9.8607613E-32)
            r3 = 0
            android.app.PendingIntent r0 = android.app.PendingIntent.getActivity(r4, r3, r0, r2)
        L3f:
            r1.f(r4, r5, r0)
            return
    }
}
