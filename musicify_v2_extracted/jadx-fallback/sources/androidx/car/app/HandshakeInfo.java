package androidx.car.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class HandshakeInfo {
    private final int mHostCarAppApiLevel;
    private final java.lang.String mHostPackageName;

    private HandshakeInfo() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mHostPackageName = r0
            r0 = 0
            r1.mHostCarAppApiLevel = r0
            return
    }

    public HandshakeInfo(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.mHostPackageName = r1
            r0.mHostCarAppApiLevel = r2
            return
    }

    public int getHostCarAppApiLevel() {
            r0 = this;
            int r0 = r0.mHostCarAppApiLevel
            return r0
    }

    public java.lang.String getHostPackageName() {
            r0 = this;
            java.lang.String r0 = r0.mHostPackageName
            java.util.Objects.requireNonNull(r0)
            return r0
    }
}
