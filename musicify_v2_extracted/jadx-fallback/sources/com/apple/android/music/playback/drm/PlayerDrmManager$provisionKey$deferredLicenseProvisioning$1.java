package com.apple.android.music.playback.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "<anonymous>", "(LNj/G;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1", f = "PlayerDrmManager.kt", l = {223}, m = "invokeSuspend")
public final class PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.google.android.exoplayer2.drm.appledrm.LicenseKeyData>, java.lang.Object> {
    final /* synthetic */ java.lang.String $assetId;
    final /* synthetic */ java.lang.String $certificateUrl;
    final /* synthetic */ java.lang.String $keyServerProtocol;
    final /* synthetic */ java.lang.String $keyVersion;
    final /* synthetic */ java.lang.String $licenseKeyDir;
    final /* synthetic */ java.lang.String $licenseKeyUri;
    final /* synthetic */ java.lang.String $licenseServerUrl;
    int label;
    final /* synthetic */ com.apple.android.music.playback.drm.PlayerDrmManager this$0;

    public PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1(com.apple.android.music.playback.drm.PlayerDrmManager r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1> r9) {
            r0 = this;
            r0.this$0 = r1
            r0.$assetId = r2
            r0.$licenseServerUrl = r3
            r0.$licenseKeyUri = r4
            r0.$keyServerProtocol = r5
            r0.$keyVersion = r6
            r0.$certificateUrl = r7
            r0.$licenseKeyDir = r8
            r1 = 2
            r0.<init>(r1, r9)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r11, kotlin.coroutines.Continuation<?> r12) {
            r10 = this;
            com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1 r0 = new com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1
            com.apple.android.music.playback.drm.PlayerDrmManager r1 = r10.this$0
            java.lang.String r2 = r10.$assetId
            java.lang.String r3 = r10.$licenseServerUrl
            java.lang.String r4 = r10.$licenseKeyUri
            java.lang.String r5 = r10.$keyServerProtocol
            java.lang.String r6 = r10.$keyVersion
            java.lang.String r7 = r10.$certificateUrl
            java.lang.String r8 = r10.$licenseKeyDir
            r9 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1 r0 = (com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r13)
            return r13
        Ld:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L15:
            p020ai.r.b(r13)
            com.apple.android.music.playback.drm.PlayerDrmManager r13 = r12.this$0
            com.apple.android.music.playback.drm.session.SVFootHillSessionController r3 = com.apple.android.music.playback.drm.PlayerDrmManager.access$getDrmSession$p(r13)
            java.lang.String r4 = r12.$assetId
            java.lang.String r5 = r12.$licenseServerUrl
            java.lang.String r6 = r12.$licenseKeyUri
            java.lang.String r7 = r12.$keyServerProtocol
            java.lang.String r8 = r12.$keyVersion
            java.lang.String r9 = r12.$certificateUrl
            java.lang.String r10 = r12.$licenseKeyDir
            r12.label = r2
            r11 = r12
            java.lang.Object r12 = r3.provisionLicenseKey(r4, r5, r6, r7, r8, r9, r10, r11)
            if (r12 != r0) goto L36
            return r0
        L36:
            return r12
    }
}
