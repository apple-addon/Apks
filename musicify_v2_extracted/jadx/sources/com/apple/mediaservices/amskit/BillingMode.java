package com.apple.mediaservices.amskit;

import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Metadata;
import p169hi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/mediaservices/amskit/BillingMode;", "", "<init>", "(Ljava/lang/String;I)V", "PlayStore", "Apple", "None", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum BillingMode {
    PlayStore,
    Apple,
    None;

    private static final /* synthetic */ a $ENTRIES = C4609h0.e(values());

    public static a<BillingMode> getEntries() {
        return $ENTRIES;
    }
}
