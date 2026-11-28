package com.apple.android.music.playback.drm;

import Nj.G;
import Nj.N;
import com.apple.android.music.playback.BR;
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
@e(c = "com.apple.android.music.playback.drm.PlayerDrmManager$provisionKey$licenseKeyData$1", f = "PlayerDrmManager.kt", l = {BR.isLaunchAsLibraryItem}, m = "invokeSuspend")
public final class PlayerDrmManager$provisionKey$licenseKeyData$1 extends i implements p<G, Continuation<? super LicenseKeyData>, Object> {
    final /* synthetic */ N<LicenseKeyData> $deferredLicenseProvisioning;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerDrmManager$provisionKey$licenseKeyData$1(N<LicenseKeyData> n10, Continuation<? super PlayerDrmManager$provisionKey$licenseKeyData$1> continuation) {
        super(2, continuation);
        this.$deferredLicenseProvisioning = n10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerDrmManager$provisionKey$licenseKeyData$1(this.$deferredLicenseProvisioning, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super LicenseKeyData> continuation) {
        return ((PlayerDrmManager$provisionKey$licenseKeyData$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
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
        N<LicenseKeyData> n10 = this.$deferredLicenseProvisioning;
        this.label = 1;
        Object objL = n10.l(this);
        return objL == aVar ? aVar : objL;
    }
}
