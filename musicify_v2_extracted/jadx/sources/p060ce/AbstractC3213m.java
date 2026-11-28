package p060ce;

import p038be.C3128q;

/* JADX INFO: renamed from: ce.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3213m {
    public static final int TRANSFER_FAILED_REASON_STORE_SESSION_STATE = 100;
    public static final int TRANSFER_FAILED_REASON_TRANSFER_TIMEOUT = 101;
    public static final int TRANSFER_TYPE_FROM_REMOTE_TO_LOCAL = 1;
    public static final int TRANSFER_TYPE_UNKNOWN = 0;

    public void onTransferring(int i10) {
    }

    public void onTransferFailed(int i10, int i11) {
    }

    public void onTransferred(int i10, C3128q c3128q) {
    }
}
