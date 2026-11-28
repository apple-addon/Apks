package com.google.android.gms.internal.measurement;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4709v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f53901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f53902b;

    static {
        Charset.forName(com.google.android.exoplayer2.C.ASCII_NAME);
        f53901a = Charset.forName(com.google.android.exoplayer2.C.UTF8_NAME);
        Charset.forName(com.google.android.exoplayer2.C.ISO88591_NAME);
        byte[] bArr = new byte[0];
        f53902b = bArr;
        ByteBuffer.wrap(bArr);
        int length = bArr.length;
        try {
            if (length < 0) {
                throw B3.b();
            }
            int i10 = (0 - 0) + length;
            if (i10 < 0) {
                throw B3.c();
            }
            if (i10 > Integer.MAX_VALUE) {
                throw B3.d();
            }
        } catch (B3 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int a(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }
}
