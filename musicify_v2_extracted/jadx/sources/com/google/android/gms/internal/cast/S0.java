package com.google.android.gms.internal.cast;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S0 extends R0 {
    @Override // com.google.android.gms.internal.cast.R0, com.google.android.gms.internal.cast.N0
    public final void a2(Status status) {
        if (status.a0()) {
            return;
        }
        "disconnect(): Could not unregister listener: status=".concat(String.valueOf(status));
    }
}
