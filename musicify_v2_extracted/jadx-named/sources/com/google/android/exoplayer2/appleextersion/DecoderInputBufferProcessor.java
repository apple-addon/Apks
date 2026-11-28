package com.google.android.exoplayer2.appleextersion;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.appledrm.DrmManager;
import com.google.android.exoplayer2.drm.appledrm.LicenseKeyData;
import com.google.android.exoplayer2.util.Assertions;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DecoderInputBufferProcessor implements DrmManager.LicenseKeyListener {
    private static final String TAG = "DecoderInputBuffer";
    protected AppCryptoInfo appCryptoInfo;
    protected DecryptoProxyWrapper decryptorProxyWrapper;
    private final DrmManager drmManager;

    public DecoderInputBufferProcessor(DecryptoProxyWrapper decryptoProxyWrapper, DrmManager drmManager) {
        this.decryptorProxyWrapper = (DecryptoProxyWrapper) Assertions.checkNotNull(decryptoProxyWrapper);
        this.drmManager = drmManager;
        drmManager.addLicenseKeyListener(this);
    }

    private void enqueueDecryptData(AppCryptoInfo appCryptoInfo) throws DrmSession.DrmSessionException {
        this.decryptorProxyWrapper.destroyDecryptoProxy();
        try {
            this.decryptorProxyWrapper.createDecryptoProxy(appCryptoInfo);
        } catch (Exception e10) {
            throw new DrmSession.DrmSessionException(e10);
        }
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager.LicenseKeyListener
    public void onKeyRefreshed(LicenseKeyData licenseKeyData) {
        LicenseKeyData previousLicenseKeyData = licenseKeyData.getPreviousLicenseKeyData();
        AppCryptoInfo appCryptoInfo = this.appCryptoInfo;
        if (appCryptoInfo == null || previousLicenseKeyData == null) {
            return;
        }
        byte[] bArr = appCryptoInfo.data1;
        String key = previousLicenseKeyData.getKey();
        Charset charset = StandardCharsets.UTF_8;
        boolean zEquals = Arrays.equals(bArr, key.getBytes(charset));
        String.format("onKeyRefreshed() for RendererId: %s, isKeyEqual: %b, with matchingHashCodes: oldKey=%d currentRendererKeyToBeReplaced=%d, keyData: %s", this, Boolean.valueOf(zEquals), Integer.valueOf(Arrays.hashCode(this.appCryptoInfo.data1)), Integer.valueOf(Arrays.hashCode(previousLicenseKeyData.getKey().getBytes())), licenseKeyData);
        if (zEquals) {
            AppCryptoInfo appCryptoInfo2 = this.appCryptoInfo;
            byte[] bArr2 = appCryptoInfo2.data1;
            appCryptoInfo2.data1 = licenseKeyData.getKey().getBytes(charset);
            try {
                enqueueDecryptData(this.appCryptoInfo);
            } catch (DrmSession.DrmSessionException e10) {
                e10.toString();
                this.appCryptoInfo.data1 = bArr2;
            }
        }
    }

    public void process(DecoderInputBuffer decoderInputBuffer) throws RuntimeException, DrmSession.DrmSessionException {
        AppCryptoInfo appCryptoInfo = decoderInputBuffer.appCryptoInfo;
        if (appCryptoInfo == null) {
            return;
        }
        LicenseKeyData licenseKeyDataObtainNewLicense = !appCryptoInfo.hasValidKeys() ? null : this.drmManager.obtainNewLicense(new String(decoderInputBuffer.appCryptoInfo.data1, StandardCharsets.UTF_8));
        if (licenseKeyDataObtainNewLicense != null) {
            decoderInputBuffer.appCryptoInfo.data1 = licenseKeyDataObtainNewLicense.getKey().getBytes(StandardCharsets.UTF_8);
            decoderInputBuffer.appCryptoInfo.persistentKey = licenseKeyDataObtainNewLicense.isOffline();
        }
        AppCryptoInfo appCryptoInfo2 = this.appCryptoInfo;
        if (appCryptoInfo2 == null || !appCryptoInfo2.equals(decoderInputBuffer.appCryptoInfo)) {
            releaseCryptoInfo();
            AppCryptoInfo appCryptoInfo3 = new AppCryptoInfo(decoderInputBuffer.appCryptoInfo);
            this.appCryptoInfo = appCryptoInfo3;
            if (appCryptoInfo3.hasValidKeys()) {
                AppCryptoInfo appCryptoInfo4 = this.appCryptoInfo;
                int i10 = appCryptoInfo4.protectionType;
                enqueueDecryptData(appCryptoInfo4);
            }
        }
        if (this.decryptorProxyWrapper.isDecryptoProxyValid()) {
            try {
                this.decryptorProxyWrapper.decryptSample(decoderInputBuffer.data);
            } catch (Exception e10) {
                throw new DrmSession.DrmSessionException(e10);
            }
        }
    }

    public void release() {
        releaseCryptoInfo();
        releaseDcryptor();
    }

    public void releaseCryptoInfo() {
        AppCryptoInfo appCryptoInfo = this.appCryptoInfo;
        if (appCryptoInfo != null) {
            appCryptoInfo.reset();
            this.appCryptoInfo = null;
        }
    }

    public void releaseDcryptor() {
        this.decryptorProxyWrapper.destroyDecryptoProxy();
    }
}
