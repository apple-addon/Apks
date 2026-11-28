package com.apple.android.music.playback.drm;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.apple.android.music.playback.drm.PlayerDrmManager$LicenseKeyRequest", f = "PlayerDrmManager.kt", l = {529}, m = "run")
public final class PlayerDrmManager$LicenseKeyRequest$run$1 extends c {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PlayerDrmManager.LicenseKeyRequest this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerDrmManager$LicenseKeyRequest$run$1(PlayerDrmManager.LicenseKeyRequest licenseKeyRequest, Continuation<? super PlayerDrmManager$LicenseKeyRequest$run$1> continuation) {
        super(continuation);
        this.this$0 = licenseKeyRequest;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.run(this);
    }
}
