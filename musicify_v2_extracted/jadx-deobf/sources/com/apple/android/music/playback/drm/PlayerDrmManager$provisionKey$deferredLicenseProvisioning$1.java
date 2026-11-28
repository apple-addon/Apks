package com.apple.android.music.playback.drm;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.drm.exceptions.DrmCertificateException;
import com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException;
import com.apple.android.music.playback.drm.session.SVFootHillSessionController;
import com.google.android.exoplayer2.drm.appledrm.LicenseKeyData;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "<anonymous>", "(LNj/G;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1", m24904f = "PlayerDrmManager.kt", m24905l = {C13449BR.isExplicit}, m24906m = "invokeSuspend")
public final class PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super LicenseKeyData>, Object> {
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

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1(this.this$0, this.$assetId, this.$licenseServerUrl, this.$licenseKeyUri, this.$keyServerProtocol, this.$keyVersion, this.$certificateUrl, this.$licenseKeyDir, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super LicenseKeyData> continuation) {
        return ((PlayerDrmManager$provisionKey$deferredLicenseProvisioning$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws DrmCertificateException, DrmLicenseKeyException {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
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
        return objProvisionLicenseKey == enumC18475a ? enumC18475a : objProvisionLicenseKey;
    }
}
