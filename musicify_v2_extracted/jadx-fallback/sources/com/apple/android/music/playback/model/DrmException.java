package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DrmException extends java.lang.Exception {
    public static final int ERROR_CODE_DRM_SINF_FORMAT = -42017;
    public static final int ERROR_CODE_ITEM_REVOKED = -42584;
    public static final int ERROR_CODE_SUBSCRIPTION_EXPIRED = -42587;
    public static final int ERROR_CODE_SUBSCRIPTION_KEY_MISSING = -42585;
    private final int componentErrorCode;
    private final int errorCode;
    private final java.lang.String errorMessage;
    private long itemPersistentId;

    public DrmException(int r4, int r5, java.lang.String r6) {
            r3 = this;
            java.lang.String r0 = "DRM ErrorCode: "
            java.lang.String r1 = " componentCode "
            java.lang.String r2 = " message "
            java.lang.StringBuilder r0 = A.e.d(r0, r4, r1, r5, r2)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            r3.<init>(r0)
            r3.errorCode = r4
            r3.componentErrorCode = r5
            r3.errorMessage = r6
            r4 = 0
            r3.itemPersistentId = r4
            return
    }

    public int getComponentErrorCode() {
            r0 = this;
            int r0 = r0.componentErrorCode
            return r0
    }

    public int getErrorCode() {
            r0 = this;
            int r0 = r0.errorCode
            return r0
    }

    public long getItemPersistentId() {
            r2 = this;
            long r0 = r2.itemPersistentId
            return r0
    }

    public void setItemPersistentId(long r1) {
            r0 = this;
            r0.itemPersistentId = r1
            return
    }
}
