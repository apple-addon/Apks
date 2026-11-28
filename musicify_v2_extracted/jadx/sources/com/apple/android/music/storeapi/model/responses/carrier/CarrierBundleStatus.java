package com.apple.android.music.storeapi.model.responses.carrier;

import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Metadata;
import p169hi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;", "", "<init>", "(Ljava/lang/String;I)V", "CONFIRMED", "DENIED", "FAILED", "HEADER_ENRICHEMENT", "MANUAL", "REPEAT", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum CarrierBundleStatus {
    CONFIRMED,
    DENIED,
    FAILED,
    HEADER_ENRICHEMENT,
    MANUAL,
    REPEAT;

    private static final /* synthetic */ a $ENTRIES = C4609h0.e(values());

    public static a<CarrierBundleStatus> getEntries() {
        return $ENTRIES;
    }
}
