package com.apple.android.music.playback.drm;

import Nj.G;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.drm.exceptions.DrmCertificateException;
import com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException;
import com.apple.android.music.playback.drm.session.SVFootHillSessionController;
import com.google.android.exoplayer2.drm.appledrm.LicenseKeyData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "<anonymous>", "(LNj/G;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1", f = "PlayerDrmManager.kt", l = {BR.isExplicit}, m = "invokeSuspend")
public final class PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1 extends i implements p<G, Continuation<? super LicenseKeyData>, Object> {
    final /* synthetic */ String $assetId;
    final /* synthetic */ String $certificateUrl;
    final /* synthetic */ String $keyServerProtocol;
    final /* synthetic */ String $keyVersion;
    final /* synthetic */ String $licenseKeyDir;
    final /* synthetic */ String $licenseKeyUri;
    final /* synthetic */ String $licenseServerUrl;
    int label;
    final /* synthetic */ PlayerDrmManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1(PlayerDrmManager playerDrmManager, String str, String str2, String str3, String str4, String str5, String str6, String str7, Continuation<? super PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1> continuation) {
        super(2, continuation);
        this.this$0 = playerDrmManager;
        this.$assetId = str;
        this.$licenseServerUrl = str2;
        this.$licenseKeyUri = str3;
        this.$keyServerProtocol = str4;
        this.$keyVersion = str5;
        this.$certificateUrl = str6;
        this.$licenseKeyDir = str7;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1(this.this$0, this.$assetId, this.$licenseServerUrl, this.$licenseKeyUri, this.$keyServerProtocol, this.$keyVersion, this.$certificateUrl, this.$licenseKeyDir, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super LicenseKeyData> continuation) {
        return ((PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws DrmCertificateException, DrmLicenseKeyException {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        SVFootHillSessionController sVFootHillSessionController = this.this$0.drmSession;
        String str = this.$assetId;
        String str2 = this.$licenseServerUrl;
        String str3 = this.$licenseKeyUri;
        String str4 = this.$keyServerProtocol;
        String str5 = this.$keyVersion;
        String str6 = this.$certificateUrl;
        String str7 = this.$licenseKeyDir;
        this.label = 1;
        Object objProvisionLicenseKey = sVFootHillSessionController.provisionLicenseKey(str, str2, str3, str4, str5, str6, str7, this);
        return objProvisionLicenseKey == aVar ? aVar : objProvisionLicenseKey;
    }
}
