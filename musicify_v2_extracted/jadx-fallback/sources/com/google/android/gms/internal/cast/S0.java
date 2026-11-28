package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S0 extends com.google.android.gms.internal.cast.R0 {
    @Override // com.google.android.gms.internal.cast.R0, com.google.android.gms.internal.cast.N0
    public final void a2(com.google.android.gms.common.api.Status r1) {
            r0 = this;
            boolean r0 = r1.a0()
            if (r0 != 0) goto Lf
            java.lang.String r0 = java.lang.String.valueOf(r1)
            java.lang.String r1 = "disconnect(): Could not unregister listener: status="
            r1.concat(r0)
        Lf:
            return
    }
}
