package com.apple.android.music.playback.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "<anonymous>", "(LNj/G;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$licenseKeyData$1", f = "PlayerDrmManager.kt", l = {235}, m = "invokeSuspend")
public final class PlayerDrmManager$provisionKey$licenseKeyData$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.google.android.exoplayer2.drm.appledrm.LicenseKeyData>, java.lang.Object> {
    final /* synthetic */ Nj.N<com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> $deferredLicenseProvisioning;
    int label;

    public PlayerDrmManager$provisionKey$licenseKeyData$1(Nj.N<com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$licenseKeyData$1> r2) {
            r0 = this;
            r0.$deferredLicenseProvisioning = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$licenseKeyData$1 r1 = new com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$licenseKeyData$1
            Nj.N<com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r0 = r0.$deferredLicenseProvisioning
            r1.<init>(r0, r2)
            return r1
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$licenseKeyData$1 r0 = (com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$licenseKeyData$1) r0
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
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            return r4
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            Nj.N<com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r4 = r3.$deferredLicenseProvisioning
            r3.label = r2
            java.lang.Object r3 = r4.l(r3)
            if (r3 != r0) goto L23
            return r0
        L23:
            return r3
    }
}
