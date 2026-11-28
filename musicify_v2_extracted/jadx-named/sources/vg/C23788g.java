package vg;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: vg.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23788g {

    /* JADX INFO: renamed from: b */
    public static final String f79576b = C23789h.m30155i(UUID.randomUUID().toString() + System.currentTimeMillis());

    /* JADX INFO: renamed from: c */
    public static final AtomicLong f79577c = new AtomicLong(0);

    /* JADX INFO: renamed from: a */
    public final String f79578a;

    public C23788g() {
        long time = new Date().getTime();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt((int) (time / 1000));
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        byte[] bArrArray = byteBufferAllocate.array();
        byte b10 = bArrArray[0];
        byte b11 = bArrArray[1];
        byte b12 = bArrArray[2];
        byte b13 = bArrArray[3];
        byte[] bArrM30146a = m30146a(time % 1000);
        byte b14 = bArrM30146a[0];
        byte b15 = bArrM30146a[1];
        byte[] bArrM30146a2 = m30146a(f79577c.incrementAndGet());
        byte b16 = bArrM30146a2[0];
        byte b17 = bArrM30146a2[1];
        byte[] bArrM30146a3 = m30146a(Integer.valueOf(Process.myPid()).shortValue());
        String strM30152f = C23789h.m30152f(new byte[]{b10, b11, b12, b13, b14, b15, b16, b17, bArrM30146a3[0], bArrM30146a3[1]});
        Locale locale = Locale.US;
        this.f79578a = String.format(locale, "%s%s%s%s", strM30152f.substring(0, 12), strM30152f.substring(12, 16), strM30152f.subSequence(16, 20), f79576b.substring(0, 12)).toUpperCase(locale);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m30146a(long j10) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.putShort((short) j10);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        return byteBufferAllocate.array();
    }

    public final String toString() {
        return this.f79578a;
    }
}
