package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4825v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f54174a = null;

    static {
            r0 = 0
            byte[] r0 = new byte[r0]
            com.google.android.gms.internal.play_billing.C4825v1.f54174a = r0
            java.nio.ByteBuffer.wrap(r0)
            return
    }

    public static int a(int r2, int r3, int r4, byte[] r5) {
            r0 = r3
        L1:
            int r1 = r3 + r4
            if (r0 >= r1) goto Ld
            int r2 = r2 * 31
            r1 = r5[r0]
            int r2 = r2 + r1
            int r0 = r0 + 1
            goto L1
        Ld:
            return r2
    }
}
