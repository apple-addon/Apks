package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.C16311C;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17268v3 {

    /* JADX INFO: renamed from: a */
    public static final Charset f55346a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f55347b;

    static {
        Charset.forName(C16311C.ASCII_NAME);
        f55346a = Charset.forName(C16311C.UTF8_NAME);
        Charset.forName(C16311C.ISO88591_NAME);
        byte[] bArr = new byte[0];
        f55347b = bArr;
        ByteBuffer.wrap(bArr);
        int length = bArr.length;
        try {
            if (length < 0) {
                throw C16941B3.m20740b();
            }
            int i10 = (0 - 0) + length;
            if (i10 < 0) {
                throw C16941B3.m20741c();
            }
            if (i10 > Integer.MAX_VALUE) {
                throw C16941B3.m20742d();
            }
        } catch (C16941B3 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m21732a(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }
}
