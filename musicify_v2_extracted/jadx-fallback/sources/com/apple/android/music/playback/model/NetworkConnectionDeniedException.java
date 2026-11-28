package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class NetworkConnectionDeniedException extends java.io.IOException implements java.io.Externalizable {
    private static final java.lang.String TAG = "NetworkException";
    private android.os.Bundle bundle;

    public NetworkConnectionDeniedException() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.bundle = r0
            return
    }

    public NetworkConnectionDeniedException(java.lang.String r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.bundle = r1
            return
    }

    public NetworkConnectionDeniedException(java.lang.String r1, android.os.Bundle r2) {
            r0 = this;
            r0.<init>(r1)
            r0.bundle = r2
            return
    }

    public NetworkConnectionDeniedException(java.lang.String r1, java.lang.Throwable r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = 0
            r0.bundle = r1
            return
    }

    public NetworkConnectionDeniedException(java.lang.Throwable r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.bundle = r1
            return
    }

    public android.os.Bundle getBundle() {
            r0 = this;
            android.os.Bundle r0 = r0.bundle
            return r0
    }

    @Override // java.io.Externalizable
    public void readExternal(java.io.ObjectInput r1) throws java.lang.ClassNotFoundException, java.io.IOException {
            r0 = this;
            java.lang.Object r1 = r1.readObject()     // Catch: java.lang.Exception -> L9
            android.os.Bundle r1 = (android.os.Bundle) r1     // Catch: java.lang.Exception -> L9
            r0.bundle = r1     // Catch: java.lang.Exception -> L9
            return
        L9:
            r0 = move-exception
            r0.getMessage()
            return
    }

    @Override // java.io.Externalizable
    public void writeExternal(java.io.ObjectOutput r1) throws java.io.IOException {
            r0 = this;
            android.os.Bundle r0 = r0.bundle     // Catch: java.lang.Exception -> L6
            r1.writeObject(r0)     // Catch: java.lang.Exception -> L6
            return
        L6:
            r0 = move-exception
            r0.getMessage()
            return
    }
}
