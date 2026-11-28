package com.google.android.gms.internal.play_billing;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4825v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f54174a;

    static {
        byte[] bArr = new byte[0];
        f54174a = bArr;
        ByteBuffer.wrap(bArr);
    }

    public static int a(int i10, int i11, int i12, byte[] bArr) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }
}
