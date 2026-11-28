package com.google.android.gms.internal.cast;

import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC16635S0 extends BinderC16627R0 {
    @Override // com.google.android.gms.internal.cast.BinderC16627R0, com.google.android.gms.internal.cast.InterfaceC16596N0
    /* JADX INFO: renamed from: a2 */
    public final void mo20446a2(Status status) {
        if (status.m20342a0()) {
            return;
        }
        "disconnect(): Could not unregister listener: status=".concat(String.valueOf(status));
    }
}
