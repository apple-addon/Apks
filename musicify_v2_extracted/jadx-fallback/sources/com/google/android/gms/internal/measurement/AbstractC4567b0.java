package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4567b0 extends android.database.sqlite.SQLiteOpenHelper {
    public AbstractC4567b0(android.content.Context r3, java.lang.String r4) {
            r2 = this;
            int r0 = com.google.android.gms.internal.measurement.AbstractC4574c0.f53697a
            java.lang.String r0 = ""
            boolean r0 = r4.equals(r0)
            r1 = 0
            if (r0 == 0) goto Lc
            r4 = r1
        Lc:
            r0 = 1
            r2.<init>(r3, r4, r1, r0)
            return
    }
}
