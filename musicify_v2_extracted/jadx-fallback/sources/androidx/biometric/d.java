package androidx.biometric;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.biometric.f f29848a;

    public d(androidx.biometric.f r1) {
            r0 = this;
            r0.<init>()
            r0.f29848a = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r0 = this;
            androidx.biometric.f r0 = r0.f29848a
            androidx.biometric.BiometricViewModel r0 = r0.f29851a
            androidx.biometric.g r0 = r0.getClientCallback()
            r0.getClass()
            return
    }
}
