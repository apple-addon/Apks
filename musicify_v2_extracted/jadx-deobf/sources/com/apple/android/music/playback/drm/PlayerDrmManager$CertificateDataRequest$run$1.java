package com.apple.android.music.playback.drm;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC18777e(m24903c = "com.apple.android.music.playback.drm.PlayerDrmManager$CertificateDataRequest", m24904f = "PlayerDrmManager.kt", m24905l = {487}, m24906m = "run")
public final class PlayerDrmManager$CertificateDataRequest$run$1 extends AbstractC18775c {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PlayerDrmManager.CertificateDataRequest this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerDrmManager$CertificateDataRequest$run$1(PlayerDrmManager.CertificateDataRequest certificateDataRequest, Continuation<? super PlayerDrmManager$CertificateDataRequest$run$1> continuation) {
        super(continuation);
        this.this$0 = certificateDataRequest;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.run(this);
    }
}
