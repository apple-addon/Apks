package com.apple.android.music.playback.model;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaPlayerException extends IOException implements Externalizable {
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
    private Map<String, String> extraParams;
    private int type;

    public MediaPlayerException() {
        this.canSuppressSequential = true;
        this.type = 0;
    }

    public boolean getCanSuppressSequential() {
        return this.canSuppressSequential;
    }

    public Map<String, String> getExtraParams() {
        return this.extraParams;
    }

    public int getType() {
        return this.type;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        this.type = objectInput.readInt();
        try {
            Throwable th2 = (Throwable) objectInput.readObject();
            this.extraParams = (HashMap) objectInput.readObject();
            if (th2 != null) {
                initCause(th2);
            }
            this.canSuppressSequential = objectInput.readBoolean();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public void setCanSuppressSequential(boolean z10) {
        this.canSuppressSequential = z10;
    }

    public void setParams(String str, String str2) {
        if (this.extraParams == null) {
            this.extraParams = new HashMap();
        }
        this.extraParams.put(str, str2);
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeInt(this.type);
        try {
            objectOutput.writeObject(getCause());
            objectOutput.writeObject(this.extraParams);
            objectOutput.writeBoolean(this.canSuppressSequential);
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public MediaPlayerException(int i10, Throwable th2) {
        super(th2);
        this.canSuppressSequential = true;
        this.type = i10;
    }
}
