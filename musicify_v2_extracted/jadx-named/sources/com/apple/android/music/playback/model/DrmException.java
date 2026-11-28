package com.apple.android.music.playback.model;

import p000A.C0004e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DrmException extends Exception {
    public static final int ERROR_CODE_DRM_SINF_FORMAT = -42017;
    public static final int ERROR_CODE_ITEM_REVOKED = -42584;
    public static final int ERROR_CODE_SUBSCRIPTION_EXPIRED = -42587;
    public static final int ERROR_CODE_SUBSCRIPTION_KEY_MISSING = -42585;
    private final int componentErrorCode;
    private final int errorCode;
    private final String errorMessage;
    private long itemPersistentId;

    /* JADX WARN: Illegal instructions before constructor call */
    public DrmException(int i10, int i11, String str) {
        StringBuilder sbM31d = C0004e.m31d("DRM ErrorCode: ", i10, " componentCode ", i11, " message ");
        sbM31d.append(str);
        super(sbM31d.toString());
        this.errorCode = i10;
        this.componentErrorCode = i11;
        this.errorMessage = str;
        this.itemPersistentId = 0L;
    }

    public int getComponentErrorCode() {
        return this.componentErrorCode;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public long getItemPersistentId() {
        return this.itemPersistentId;
    }

    public void setItemPersistentId(long j10) {
        this.itemPersistentId = j10;
    }
}
