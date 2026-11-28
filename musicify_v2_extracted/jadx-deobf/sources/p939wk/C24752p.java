package p939wk;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.jvm.internal.C19981l;
import p047C3.C0496J;

/* JADX INFO: renamed from: wk.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24752p implements InterfaceC24734I {

    /* JADX INFO: renamed from: a */
    public byte f84283a;

    /* JADX INFO: renamed from: b */
    public final C24728C f84284b;

    /* JADX INFO: renamed from: c */
    public final Inflater f84285c;

    /* JADX INFO: renamed from: d */
    public final C24753q f84286d;

    /* JADX INFO: renamed from: e */
    public final CRC32 f84287e;

    public C24752p(InterfaceC24734I source) {
        C19981l.m26525g(source, "source");
        C24728C c24728c = new C24728C(source);
        this.f84284b = c24728c;
        Inflater inflater = new Inflater(true);
        this.f84285c = inflater;
        this.f84286d = new C24753q(c24728c, inflater);
        this.f84287e = new CRC32();
    }

    /* JADX INFO: renamed from: a */
    public static void m30830a(int i10, int i11, String str) throws IOException {
        if (i11 != i10) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i11), Integer.valueOf(i10)}, 3)));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m30831b(C24742f c24742f, long j10, long j11) {
        C24729D c24729d = c24742f.f84258a;
        C19981l.m26522d(c24729d);
        while (true) {
            int i10 = c24729d.f84226c;
            int i11 = c24729d.f84225b;
            if (j10 < i10 - i11) {
                break;
            }
            j10 -= (long) (i10 - i11);
            c24729d = c24729d.f84229f;
            C19981l.m26522d(c24729d);
        }
        while (j11 > 0) {
            int i12 = (int) (((long) c24729d.f84225b) + j10);
            int iMin = (int) Math.min(c24729d.f84226c - i12, j11);
            this.f84287e.update(c24729d.f84224a, i12, iMin);
            j11 -= (long) iMin;
            c24729d = c24729d.f84229f;
            C19981l.m26522d(c24729d);
            j10 = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f84286d.close();
    }

    @Override // p939wk.InterfaceC24734I
    /* JADX INFO: renamed from: m0 */
    public final long mo395m0(C24742f sink, long j10) throws IOException {
        C24752p c24752p = this;
        C19981l.m26525g(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(C0496J.m865b(j10, "byteCount < 0: ").toString());
        }
        if (j10 == 0) {
            return 0L;
        }
        byte b10 = c24752p.f84283a;
        CRC32 crc32 = c24752p.f84287e;
        C24728C c24728c = c24752p.f84284b;
        if (b10 == 0) {
            c24728c.m30744p(10L);
            C24742f c24742f = c24728c.f84221b;
            byte bM30797i = c24742f.m30797i(3L);
            boolean z10 = ((bM30797i >> 1) & 1) == 1;
            if (z10) {
                c24752p.m30831b(c24728c.f84221b, 0L, 10L);
            }
            m30830a(8075, c24728c.m30740l(), "ID1ID2");
            c24728c.m30745r(8L);
            if (((bM30797i >> 2) & 1) == 1) {
                c24728c.m30744p(2L);
                if (z10) {
                    m30831b(c24728c.f84221b, 0L, 2L);
                }
                long jM30810w = c24742f.m30810w() & 65535;
                c24728c.m30744p(jM30810w);
                if (z10) {
                    m30831b(c24728c.f84221b, 0L, jM30810w);
                }
                c24728c.m30745r(jM30810w);
            }
            if (((bM30797i >> 3) & 1) == 1) {
                long jM30732b = c24728c.m30732b(0L, Long.MAX_VALUE, (byte) 0);
                if (jM30732b == -1) {
                    throw new EOFException();
                }
                if (z10) {
                    m30831b(c24728c.f84221b, 0L, jM30732b + 1);
                }
                c24728c.m30745r(jM30732b + 1);
            }
            if (((bM30797i >> 4) & 1) == 1) {
                long jM30732b2 = c24728c.m30732b(0L, Long.MAX_VALUE, (byte) 0);
                if (jM30732b2 == -1) {
                    throw new EOFException();
                }
                if (z10) {
                    c24752p = this;
                    c24752p.m30831b(c24728c.f84221b, 0L, jM30732b2 + 1);
                } else {
                    c24752p = this;
                }
                c24728c.m30745r(jM30732b2 + 1);
            } else {
                c24752p = this;
            }
            if (z10) {
                m30830a(c24728c.m30741m(), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            c24752p.f84283a = (byte) 1;
        }
        if (c24752p.f84283a == 1) {
            long j11 = sink.f84259b;
            long jMo395m0 = c24752p.f84286d.mo395m0(sink, j10);
            if (jMo395m0 != -1) {
                c24752p.m30831b(sink, j11, jMo395m0);
                return jMo395m0;
            }
            c24752p.f84283a = (byte) 2;
        }
        if (c24752p.f84283a == 2) {
            m30830a(c24728c.m30738j(), (int) crc32.getValue(), "CRC");
            m30830a(c24728c.m30738j(), (int) c24752p.f84285c.getBytesWritten(), "ISIZE");
            c24752p.f84283a = (byte) 3;
            if (!c24728c.m30731a()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // p939wk.InterfaceC24734I
    /* JADX INFO: renamed from: q */
    public final C24735J mo26910q() {
        return this.f84284b.f84220a.mo26910q();
    }
}
