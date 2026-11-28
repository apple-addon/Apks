package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaPlayerException extends java.io.IOException implements java.io.Externalizable {
    public static final int TYPE_CHROMECAST_ERROR = 5;
    public static final int TYPE_CHROMECAST_NEW_DEVICE_CONNECTED = 7;
    public static final int TYPE_CHROMECAST_QUEUE_OVERWRITE = 9;
    public static final int TYPE_DOWNLOAD_LIMIT_EXCEEDED = 8;
    public static final int TYPE_DRM = 2;
    public static final int TYPE_EXPLICIT_VERIFY_AGE = 6;
    public static final int TYPE_FAILED_CONNECTION = 14;
    public static final int TYPE_IO = 1;
    public static final int TYPE_MUSIC_USER_TOKEN_ERROR = 11;
    public static final int TYPE_PLAYBACK_LEASE = 4;
    public static final int TYPE_PLAYBACK_QUEUE = 3;
    public static final int TYPE_REMOTE_PLAY_ERROR = 12;
    public static final int TYPE_UNHANDLED_DIALOG = 13;
    public static final int TYPE_UNKNOWN = 0;
    public static final int TYPE_USER_SUBSCRIPTION_INVALID = 10;
    private boolean canSuppressSequential;
    private java.util.Map<java.lang.String, java.lang.String> extraParams;
    private int type;

    public MediaPlayerException() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.canSuppressSequential = r0
            r0 = 0
            r1.type = r0
            return
    }

    public MediaPlayerException(int r1, java.lang.Throwable r2) {
            r0 = this;
            r0.<init>(r2)
            r2 = 1
            r0.canSuppressSequential = r2
            r0.type = r1
            return
    }

    public boolean getCanSuppressSequential() {
            r0 = this;
            boolean r0 = r0.canSuppressSequential
            return r0
    }

    public java.util.Map<java.lang.String, java.lang.String> getExtraParams() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.extraParams
            return r0
    }

    public int getType() {
            r0 = this;
            int r0 = r0.type
            return r0
    }

    @Override // java.io.Externalizable
    public void readExternal(java.io.ObjectInput r3) throws java.io.IOException, java.lang.ClassNotFoundException {
            r2 = this;
            int r0 = r3.readInt()
            r2.type = r0
            java.lang.Object r0 = r3.readObject()     // Catch: java.io.IOException -> L20
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch: java.io.IOException -> L20
            java.lang.Object r1 = r3.readObject()     // Catch: java.io.IOException -> L20
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.io.IOException -> L20
            r2.extraParams = r1     // Catch: java.io.IOException -> L20
            if (r0 == 0) goto L19
            r2.initCause(r0)     // Catch: java.io.IOException -> L20
        L19:
            boolean r3 = r3.readBoolean()     // Catch: java.io.IOException -> L20
            r2.canSuppressSequential = r3     // Catch: java.io.IOException -> L20
            return
        L20:
            r2 = move-exception
            r2.printStackTrace()
            return
    }

    public void setCanSuppressSequential(boolean r1) {
            r0 = this;
            r0.canSuppressSequential = r1
            return
    }

    public void setParams(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r1.extraParams
            if (r0 != 0) goto Lb
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.extraParams = r0
        Lb:
            java.util.Map<java.lang.String, java.lang.String> r1 = r1.extraParams
            r1.put(r2, r3)
            return
    }

    @Override // java.io.Externalizable
    public void writeExternal(java.io.ObjectOutput r2) throws java.io.IOException {
            r1 = this;
            int r0 = r1.type
            r2.writeInt(r0)
            java.lang.Throwable r0 = r1.getCause()     // Catch: java.io.IOException -> L17
            r2.writeObject(r0)     // Catch: java.io.IOException -> L17
            java.util.Map<java.lang.String, java.lang.String> r0 = r1.extraParams     // Catch: java.io.IOException -> L17
            r2.writeObject(r0)     // Catch: java.io.IOException -> L17
            boolean r1 = r1.canSuppressSequential     // Catch: java.io.IOException -> L17
            r2.writeBoolean(r1)     // Catch: java.io.IOException -> L17
            return
        L17:
            r1 = move-exception
            r1.printStackTrace()
            return
    }
}
