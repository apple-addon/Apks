package com.google.android.exoplayer2.drm.appledrm;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.google.android.gms.internal.measurement.C17167h0;
import java.io.IOException;
import kotlin.Metadata;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001:\u0003\u001d\u001e\u001fJ\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH&J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\rH&J\b\u0010\u0010\u001a\u00020\u0011H&JN\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\rH&J\u0012\u0010\u001a\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\rH&J\u0012\u0010\u001b\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\rH&J\b\u0010\u001c\u001a\u00020\u0003H&¨\u0006 "}, m26487d2 = {"Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;", "", "addLicenseKeyListener", "", "listener", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;", "removeLicenseKeyListener", "addStatusListener", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;", "removeStatusListener", "hasNewLicense", "", "key", "", "obtainNewLicense", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "currentStatus", "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;", "provisionKey", "assetId", "licenseServerUrl", "licenseKeyUri", "keyServerProtocol", "keyVersion", "certificateUrl", "licenseKeyDir", "acquireSource", "releaseSource", "release", "Status", "LicenseKeyListener", "StatusListener", "ExoPlayerCore_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface DrmManager {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m26487d2 = {"Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$LicenseKeyListener;", "", "onKeyRefreshed", "", "licenseKeyData", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "ExoPlayerCore_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public interface LicenseKeyListener {
        void onKeyRefreshed(LicenseKeyData licenseKeyData);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m26487d2 = {"Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "INITIALIZING", "INITIALIZED", "READY", "RELEASED", "ERROR", "ExoPlayerCore_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Status {
        IDLE,
        INITIALIZING,
        INITIALIZED,
        READY,
        RELEASED,
        ERROR;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<Status> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m26487d2 = {"Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$StatusListener;", "", "onDrmStatusChanged", "", EmojiClass.COLUMN_EMOJI_STATUS, "Lcom/google/android/exoplayer2/drm/appledrm/DrmManager$Status;", "ExoPlayerCore_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public interface StatusListener {
        void onDrmStatusChanged(Status status);
    }

    void acquireSource(String assetId);

    void addLicenseKeyListener(LicenseKeyListener listener);

    void addStatusListener(StatusListener listener);

    Status currentStatus();

    boolean hasNewLicense(String key);

    LicenseKeyData obtainNewLicense(String key);

    LicenseKeyData provisionKey(String assetId, String licenseServerUrl, String licenseKeyUri, String keyServerProtocol, String keyVersion, String certificateUrl, String licenseKeyDir) throws IOException;

    void release();

    void releaseSource(String assetId);

    void removeLicenseKeyListener(LicenseKeyListener listener);

    void removeStatusListener(StatusListener listener);
}
