package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.Q2;
import com.google.android.gms.internal.measurement.R2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class R2<MessageType extends com.google.android.gms.internal.measurement.Q2<MessageType, BuilderType>, BuilderType extends com.google.android.gms.internal.measurement.R2<MessageType, BuilderType>> implements com.google.android.gms.internal.measurement.V3, java.lang.Cloneable {
    public static void g(int r3, java.util.List r4) {
            int r0 = r4.size()
            int r0 = r0 - r3
            java.lang.String r1 = "Element at index "
            java.lang.String r2 = " is null."
            java.lang.String r0 = J3.C1358q.d(r0, r1, r2)
            int r1 = r4.size()
            int r1 = r1 + (-1)
        L13:
            if (r1 < r3) goto L1b
            r4.remove(r1)
            int r1 = r1 + (-1)
            goto L13
        L1b:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            r3.<init>(r0)
            throw r3
    }
}
