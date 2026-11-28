package androidx.biometric;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f29850b;

    public e(androidx.biometric.f r1, androidx.biometric.h r2) {
            r0 = this;
            r2 = 0
            r0.f29849a = r2
            r0.<init>()
            r0.f29850b = r1
            return
    }

    public e(p245le.O r2) {
            r1 = this;
            r0 = 1
            r1.f29849a = r0
            r1.<init>()
            java.util.Objects.requireNonNull(r2)
            r1.f29850b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            int r0 = r3.f29849a
            switch(r0) {
                case 0: goto L16;
                default: goto L5;
            }
        L5:
            je.b r0 = new je.b
            r1 = 0
            r2 = 4
            r0.<init>(r2, r1, r1)
            java.lang.Object r3 = r3.f29850b
            le.O r3 = (p245le.O) r3
            le.B r3 = r3.l
            r3.b(r0)
            return
        L16:
            java.lang.Object r3 = r3.f29850b
            androidx.biometric.f r3 = (androidx.biometric.f) r3
            androidx.biometric.BiometricViewModel r3 = r3.f29851a
            androidx.biometric.g r3 = r3.getClientCallback()
            r3.getClass()
            return
    }
}
