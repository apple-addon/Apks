package qk;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import p242la.C5335f0;
import wk.B;
import wk.C6716f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f74633f = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f74634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C6716f f74635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f74637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d.b f74638e;

    public s(B sink) {
        kotlin.jvm.internal.l.g(sink, "sink");
        this.f74634a = sink;
        C6716f c6716f = new C6716f();
        this.f74635b = c6716f;
        this.f74636c = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        this.f74638e = new d.b(c6716f);
    }

    public final synchronized void a(v peerSettings) throws IOException {
        try {
            kotlin.jvm.internal.l.g(peerSettings, "peerSettings");
            if (this.f74637d) {
                throw new IOException("closed");
            }
            int i10 = this.f74636c;
            int i11 = peerSettings.f74646a;
            if ((i11 & 32) != 0) {
                i10 = peerSettings.f74647b[5];
            }
            this.f74636c = i10;
            if (((i11 & 2) != 0 ? peerSettings.f74647b[1] : -1) != -1) {
                d.b bVar = this.f74638e;
                int i12 = (i11 & 2) != 0 ? peerSettings.f74647b[1] : -1;
                bVar.getClass();
                int iMin = Math.min(i12, C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                int i13 = bVar.f74518d;
                if (i13 != iMin) {
                    if (iMin < i13) {
                        bVar.f74516b = Math.min(bVar.f74516b, iMin);
                    }
                    bVar.f74517c = true;
                    bVar.f74518d = iMin;
                    int i14 = bVar.f74522h;
                    if (iMin < i14) {
                        if (iMin == 0) {
                            c[] cVarArr = bVar.f74519e;
                            C5335f0.v(cVarArr, null, 0, cVarArr.length);
                            bVar.f74520f = bVar.f74519e.length - 1;
                            bVar.f74521g = 0;
                            bVar.f74522h = 0;
                        } else {
                            bVar.a(i14 - iMin);
                        }
                    }
                }
            }
            c(0, 0, 4, 1);
            this.f74634a.flush();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(boolean z10, int i10, C6716f c6716f, int i11) throws IOException {
        if (this.f74637d) {
            throw new IOException("closed");
        }
        c(i10, i11, 0, z10 ? 1 : 0);
        if (i11 > 0) {
            kotlin.jvm.internal.l.d(c6716f);
            this.f74634a.a0(c6716f, i11);
        }
    }

    public final void c(int i10, int i11, int i12, int i13) throws IOException {
        Level level = Level.FINE;
        Logger logger = f74633f;
        if (logger.isLoggable(level)) {
            e.f74523a.getClass();
            logger.fine(e.a(false, i10, i11, i12, i13));
        }
        if (i11 > this.f74636c) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f74636c + ": " + i11).toString());
        }
        if ((Integer.MIN_VALUE & i10) != 0) {
            throw new IllegalArgumentException(F9.c.a(i10, "reserved bit set: ").toString());
        }
        byte[] bArr = kk.b.f62957a;
        B b10 = this.f74634a;
        kotlin.jvm.internal.l.g(b10, "<this>");
        b10.k0((i11 >>> 16) & 255);
        b10.k0((i11 >>> 8) & 255);
        b10.k0(i11 & 255);
        b10.k0(i12 & 255);
        b10.k0(i13 & 255);
        b10.b(i10 & Log.LOG_LEVEL_OFF);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        this.f74637d = true;
        this.f74634a.close();
    }

    public final synchronized void flush() throws IOException {
        if (this.f74637d) {
            throw new IOException("closed");
        }
        this.f74634a.flush();
    }

    public final synchronized void h(int i10, b errorCode, byte[] bArr) throws IOException {
        kotlin.jvm.internal.l.g(errorCode, "errorCode");
        if (this.f74637d) {
            throw new IOException("closed");
        }
        if (errorCode.a() == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        c(0, bArr.length + 8, 7, 0);
        this.f74634a.b(i10);
        this.f74634a.b(errorCode.a());
        if (bArr.length != 0) {
            this.f74634a.W(bArr);
        }
        this.f74634a.flush();
    }

    public final synchronized void i(boolean z10, int i10, ArrayList arrayList) throws IOException {
        if (this.f74637d) {
            throw new IOException("closed");
        }
        this.f74638e.d(arrayList);
        long j10 = this.f74635b.f82414b;
        long jMin = Math.min(this.f74636c, j10);
        int i11 = j10 == jMin ? 4 : 0;
        if (z10) {
            i11 |= 1;
        }
        c(i10, (int) jMin, 1, i11);
        this.f74634a.a0(this.f74635b, jMin);
        if (j10 > jMin) {
            long j11 = j10 - jMin;
            while (j11 > 0) {
                long jMin2 = Math.min(this.f74636c, j11);
                j11 -= jMin2;
                c(i10, (int) jMin2, 9, j11 == 0 ? 4 : 0);
                this.f74634a.a0(this.f74635b, jMin2);
            }
        }
    }

    public final synchronized void j(int i10, int i11, boolean z10) throws IOException {
        if (this.f74637d) {
            throw new IOException("closed");
        }
        c(0, 8, 6, z10 ? 1 : 0);
        this.f74634a.b(i10);
        this.f74634a.b(i11);
        this.f74634a.flush();
    }

    public final synchronized void k(int i10, b errorCode) throws IOException {
        kotlin.jvm.internal.l.g(errorCode, "errorCode");
        if (this.f74637d) {
            throw new IOException("closed");
        }
        if (errorCode.a() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        c(i10, 4, 3, 0);
        this.f74634a.b(errorCode.a());
        this.f74634a.flush();
    }

    public final synchronized void l(int i10, long j10) throws IOException {
        if (this.f74637d) {
            throw new IOException("closed");
        }
        if (j10 == 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j10).toString());
        }
        c(i10, 4, 8, 0);
        this.f74634a.b((int) j10);
        this.f74634a.flush();
    }
}
