package com.google.android.gms.internal.play_billing;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17506v1 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f55619a;

    static {
        byte[] bArr = new byte[0];
        f55619a = bArr;
        ByteBuffer.wrap(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static int m22168a(int i10, int i11, int i12, byte[] bArr) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }
}
