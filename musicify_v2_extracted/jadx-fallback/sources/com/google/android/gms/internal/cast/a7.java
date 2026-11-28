package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a7 implements com.google.android.gms.internal.cast.h7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.h7[] f53062a;

    public a7(com.google.android.gms.internal.cast.h7... r1) {
            r0 = this;
            r0.<init>()
            r0.f53062a = r1
            return
    }

    @Override // com.google.android.gms.internal.cast.h7
    public final boolean b(java.lang.Class r4) {
            r3 = this;
            r0 = 0
            r1 = r0
        L2:
            r2 = 2
            if (r1 >= r2) goto L14
            com.google.android.gms.internal.cast.h7[] r2 = r3.f53062a
            r2 = r2[r1]
            boolean r2 = r2.b(r4)
            if (r2 == 0) goto L11
            r3 = 1
            return r3
        L11:
            int r1 = r1 + 1
            goto L2
        L14:
            return r0
    }

    @Override // com.google.android.gms.internal.cast.h7
    public final com.google.android.gms.internal.cast.g7 c(java.lang.Class r4) {
            r3 = this;
            r0 = 0
        L1:
            r1 = 2
            if (r0 >= r1) goto L16
            com.google.android.gms.internal.cast.h7[] r1 = r3.f53062a
            r1 = r1[r0]
            boolean r2 = r1.b(r4)
            if (r2 == 0) goto L13
            com.google.android.gms.internal.cast.g7 r3 = r1.c(r4)
            return r3
        L13:
            int r0 = r0 + 1
            goto L1
        L16:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.lang.String r4 = r4.getName()
            java.lang.String r0 = "No factory is available for message type: "
            java.lang.String r4 = r0.concat(r4)
            r3.<init>(r4)
            throw r3
    }
}
