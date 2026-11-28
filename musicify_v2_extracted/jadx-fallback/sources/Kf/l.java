package Kf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends android.os.ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ve.l f10990a;

    public l(Kf.p r1, android.os.Handler r2, Ve.l r3) {
            r0 = this;
            r0.f10990a = r3
            java.util.Objects.requireNonNull(r1)
            r0.<init>(r2)
            return
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int r1, android.os.Bundle r2) {
            r0 = this;
            Ve.l r0 = r0.f10990a
            r2 = 1
            if (r1 != r2) goto L12
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            Kf.r r2 = new Kf.r
            r2.<init>(r1)
            r0.d(r2)
            return
        L12:
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            Kf.r r2 = new Kf.r
            r2.<init>(r1)
            r0.d(r2)
            return
    }
}
