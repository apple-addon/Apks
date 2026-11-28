package com.apple.mediaservices.amskit.datastorage;

import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Metadata;
import p169hi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "None", "EncodeTimeAsEpochSeconds", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum EncodeOptions {
    None(AppleMediaServicesCore.EncodeOptions.None.value),
    EncodeTimeAsEpochSeconds(AppleMediaServicesCore.EncodeOptions.EncodeTimeAsEpochSeconds.value);

    private static final /* synthetic */ a $ENTRIES = C4609h0.e(values());
    private final byte value;

    EncodeOptions(byte b10) {
        this.value = b10;
    }

    public static a<EncodeOptions> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: getValue$AMSKit_fullRelease, reason: from getter */
    public final byte getValue() {
        return this.value;
    }
}
