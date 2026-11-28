package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class StoreError {

    /* JADX INFO: compiled from: MusicApp */
    public enum ErrorCode {
        NoError(0),
        Unknown(1),
        Canceled(2),
        CreateAccount(3),
        InvalidRequestContext(4),
        MissingAccount(5),
        PlatformDenied(6),
        SimulatorDenied(7),
        URLBagKeyNotFound(8),
        MediaPlatformError(9),
        iTunesStoreError(10),
        FairPlayError(100),
        FairPlayGUIDError(101),
        FairPlayImportError(102),
        FairPlayUnexpectedSubscriptionStatusError(103);

        int code;

        ErrorCode(int i10) {
            this.code = i10;
        }

        public int code() {
            return this.code;
        }
    }
}
