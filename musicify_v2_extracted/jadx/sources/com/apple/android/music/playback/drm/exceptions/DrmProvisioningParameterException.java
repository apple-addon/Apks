package com.apple.android.music.playback.drm.exceptions;

import com.apple.mediaservices.amskit.AMSException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/exceptions/DrmProvisioningParameterException;", "Ljava/io/IOException;", AMSException.ErrorDescription, "", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DrmProvisioningParameterException extends IOException {
    /* JADX WARN: Multi-variable type inference failed */
    public DrmProvisioningParameterException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public /* synthetic */ DrmProvisioningParameterException(String str, Throwable th2, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : th2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrmProvisioningParameterException(String description, Throwable th2) {
        super(description, th2);
        l.g(description, "description");
    }
}
