package wk;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f82438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f82439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Inflater f82440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f82441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CRC32 f82442e;

    public p(I source) {
        kotlin.jvm.internal.l.g(source, "source");
        C c10 = new C(source);
        this.f82439b = c10;
        Inflater inflater = new Inflater(true);
        this.f82440c = inflater;
        this.f82441d = new q(c10, inflater);
        this.f82442e = new CRC32();
    }

    public static void a(int i10, int i11, String str) throws IOException {
        if (i11 != i10) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i11), Integer.valueOf(i10)}, 3)));
        }
    }

    public final void b(C6716f c6716f, long j10, long j11) {
        D d10 = c6716f.f82413a;
        kotlin.jvm.internal.l.d(d10);
        while (true) {
            int i10 = d10.f82382c;
            int i11 = d10.f82381b;
            if (j10 < i10 - i11) {
                break;
            }
            j10 -= (long) (i10 - i11);
            d10 = d10.f82385f;
            kotlin.jvm.internal.l.d(d10);
        }
        while (j11 > 0) {
            int i12 = (int) (((long) d10.f82381b) + j10);
            int iMin = (int) Math.min(d10.f82382c - i12, j11);
            this.f82442e.update(d10.f82380a, i12, iMin);
            j11 -= (long) iMin;
            d10 = d10.f82385f;
            kotlin.jvm.internal.l.d(d10);
            j10 = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f82441d.close();
    }

    @Override // wk.I
    public final long m0(C6716f sink, long j10) throws IOException {
        p pVar = this;
        kotlin.jvm.internal.l.g(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(C3.J.b(j10, "byteCount < 0: ").toString());
        }
        if (j10 == 0) {
            return 0L;
        }
        byte b10 = pVar.f82438a;
        CRC32 crc32 = pVar.f82442e;
        C c10 = pVar.f82439b;
        if (b10 == 0) {
            c10.p(10L);
            C6716f c6716f = c10.f82377b;
            byte bI = c6716f.i(3L);
            boolean z10 = ((bI >> 1) & 1) == 1;
            if (z10) {
                pVar.b(c10.f82377b, 0L, 10L);
            }
            a(8075, c10.l(), "ID1ID2");
            c10.r(8L);
            if (((bI >> 2) & 1) == 1) {
                c10.p(2L);
                if (z10) {
                    b(c10.f82377b, 0L, 2L);
                }
                long jW = c6716f.w() & 65535;
                c10.p(jW);
                if (z10) {
                    b(c10.f82377b, 0L, jW);
                }
                c10.r(jW);
            }
            if (((bI >> 3) & 1) == 1) {
                long jB = c10.b(0L, Long.MAX_VALUE, (byte) 0);
                if (jB == -1) {
                    throw new EOFException();
                }
                if (z10) {
                    b(c10.f82377b, 0L, jB + 1);
                }
                c10.r(jB + 1);
            }
            if (((bI >> 4) & 1) == 1) {
                long jB2 = c10.b(0L, Long.MAX_VALUE, (byte) 0);
                if (jB2 == -1) {
                    throw new EOFException();
                }
                if (z10) {
                    pVar = this;
                    pVar.b(c10.f82377b, 0L, jB2 + 1);
                } else {
                    pVar = this;
                }
                c10.r(jB2 + 1);
            } else {
                pVar = this;
            }
            if (z10) {
                a(c10.m(), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            pVar.f82438a = (byte) 1;
        }
        if (pVar.f82438a == 1) {
            long j11 = sink.f82414b;
            long jM0 = pVar.f82441d.m0(sink, j10);
            if (jM0 != -1) {
                pVar.b(sink, j11, jM0);
                return jM0;
            }
            pVar.f82438a = (byte) 2;
        }
        if (pVar.f82438a == 2) {
            a(c10.j(), (int) crc32.getValue(), "CRC");
            a(c10.j(), (int) pVar.f82440c.getBytesWritten(), "ISIZE");
            pVar.f82438a = (byte) 3;
            if (!c10.a()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // wk.I
    public final J q() {
        return this.f82439b.f82376a.q();
    }
}
