package com.google.android.exoplayer2.appleextersion;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DecoderInputBufferProcessor implements com.google.android.exoplayer2.drm.appledrm.DrmManager.LicenseKeyListener {
    private static final java.lang.String TAG = "DecoderInputBuffer";
    protected com.google.android.exoplayer2.appleextersion.AppCryptoInfo appCryptoInfo;
    protected com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper decryptorProxyWrapper;
    private final com.google.android.exoplayer2.drm.appledrm.DrmManager drmManager;

    public DecoderInputBufferProcessor(com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper r1, com.google.android.exoplayer2.drm.appledrm.DrmManager r2) {
            r0 = this;
            r0.<init>()
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper r1 = (com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper) r1
            r0.decryptorProxyWrapper = r1
            r0.drmManager = r2
            r2.addLicenseKeyListener(r0)
            return
    }

    private void enqueueDecryptData(com.google.android.exoplayer2.appleextersion.AppCryptoInfo r2) throws com.google.android.exoplayer2.drm.DrmSession.DrmSessionException {
            r1 = this;
            com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper r0 = r1.decryptorProxyWrapper
            r0.destroyDecryptoProxy()
            com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper r1 = r1.decryptorProxyWrapper     // Catch: java.lang.Exception -> Lb
            r1.createDecryptoProxy(r2)     // Catch: java.lang.Exception -> Lb
            return
        Lb:
            r1 = move-exception
            com.google.android.exoplayer2.drm.DrmSession$DrmSessionException r2 = new com.google.android.exoplayer2.drm.DrmSession$DrmSessionException
            r2.<init>(r1)
            throw r2
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager.LicenseKeyListener
    public void onKeyRefreshed(com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r6) {
            r5 = this;
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r6.getPreviousLicenseKeyData()
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r1 = r5.appCryptoInfo
            if (r1 == 0) goto L62
            if (r0 != 0) goto Lb
            goto L62
        Lb:
            byte[] r1 = r1.data1
            java.lang.String r2 = r0.getKey()
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r2 = r2.getBytes(r3)
            boolean r1 = java.util.Arrays.equals(r1, r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r4 = r5.appCryptoInfo
            byte[] r4 = r4.data1
            int r4 = java.util.Arrays.hashCode(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r0 = r0.getKey()
            byte[] r0 = r0.getBytes()
            int r0 = java.util.Arrays.hashCode(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r5, r2, r4, r0, r6}
            java.lang.String r2 = "onKeyRefreshed() for RendererId: %s, isKeyEqual: %b, with matchingHashCodes: oldKey=%d currentRendererKeyToBeReplaced=%d, keyData: %s"
            java.lang.String.format(r2, r0)
            if (r1 == 0) goto L62
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r0 = r5.appCryptoInfo
            byte[] r1 = r0.data1
            java.lang.String r6 = r6.getKey()
            byte[] r6 = r6.getBytes(r3)
            r0.data1 = r6
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r6 = r5.appCryptoInfo     // Catch: com.google.android.exoplayer2.drm.DrmSession.DrmSessionException -> L5a
            r5.enqueueDecryptData(r6)     // Catch: com.google.android.exoplayer2.drm.DrmSession.DrmSessionException -> L5a
            return
        L5a:
            r6 = move-exception
            r6.toString()
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r5 = r5.appCryptoInfo
            r5.data1 = r1
        L62:
            return
    }

    public void process(com.google.android.exoplayer2.decoder.DecoderInputBuffer r5) throws java.lang.RuntimeException, com.google.android.exoplayer2.drm.DrmSession.DrmSessionException {
            r4 = this;
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r0 = r5.appCryptoInfo
            if (r0 != 0) goto L5
            goto L72
        L5:
            boolean r0 = r0.hasValidKeys()
            if (r0 != 0) goto Ld
            r0 = 0
            goto L1e
        Ld:
            com.google.android.exoplayer2.drm.appledrm.DrmManager r0 = r4.drmManager
            java.lang.String r1 = new java.lang.String
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r2 = r5.appCryptoInfo
            byte[] r2 = r2.data1
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8
            r1.<init>(r2, r3)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r0.obtainNewLicense(r1)
        L1e:
            if (r0 == 0) goto L36
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r1 = r5.appCryptoInfo
            java.lang.String r2 = r0.getKey()
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r2 = r2.getBytes(r3)
            r1.data1 = r2
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r1 = r5.appCryptoInfo
            boolean r0 = r0.isOffline()
            r1.persistentKey = r0
        L36:
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r0 = r4.appCryptoInfo
            if (r0 == 0) goto L42
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r1 = r5.appCryptoInfo
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5b
        L42:
            r4.releaseCryptoInfo()
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r0 = new com.google.android.exoplayer2.appleextersion.AppCryptoInfo
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r1 = r5.appCryptoInfo
            r0.<init>(r1)
            r4.appCryptoInfo = r0
            boolean r0 = r0.hasValidKeys()
            if (r0 == 0) goto L5b
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r0 = r4.appCryptoInfo
            int r1 = r0.protectionType
            r4.enqueueDecryptData(r0)
        L5b:
            com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper r0 = r4.decryptorProxyWrapper
            boolean r0 = r0.isDecryptoProxyValid()
            if (r0 == 0) goto L72
            com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper r4 = r4.decryptorProxyWrapper     // Catch: java.lang.Exception -> L6b
            java.nio.ByteBuffer r5 = r5.data     // Catch: java.lang.Exception -> L6b
            r4.decryptSample(r5)     // Catch: java.lang.Exception -> L6b
            return
        L6b:
            r4 = move-exception
            com.google.android.exoplayer2.drm.DrmSession$DrmSessionException r5 = new com.google.android.exoplayer2.drm.DrmSession$DrmSessionException
            r5.<init>(r4)
            throw r5
        L72:
            return
    }

    public void release() {
            r0 = this;
            r0.releaseCryptoInfo()
            r0.releaseDcryptor()
            return
    }

    public void releaseCryptoInfo() {
            r1 = this;
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r0 = r1.appCryptoInfo
            if (r0 == 0) goto La
            r0.reset()
            r0 = 0
            r1.appCryptoInfo = r0
        La:
            return
    }

    public void releaseDcryptor() {
            r0 = this;
            com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper r0 = r0.decryptorProxyWrapper
            r0.destroyDecryptoProxy()
            return
    }
}
