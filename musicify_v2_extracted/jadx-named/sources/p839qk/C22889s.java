package p839qk;

import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p118F9.C1357c;
import p739kk.C19958b;
import p939wk.C24727B;
import p939wk.C24742f;

/* JADX INFO: renamed from: qk.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22889s implements Closeable {

    /* JADX INFO: renamed from: f */
    public static final Logger f76351f = Logger.getLogger(C22875e.class.getName());

    /* JADX INFO: renamed from: a */
    public final C24727B f76352a;

    /* JADX INFO: renamed from: b */
    public final C24742f f76353b;

    /* JADX INFO: renamed from: c */
    public int f76354c;

    /* JADX INFO: renamed from: d */
    public boolean f76355d;

    /* JADX INFO: renamed from: e */
    public final C22874d.b f76356e;

    public C22889s(C24727B sink) {
        C19981l.m26525g(sink, "sink");
        this.f76352a = sink;
        C24742f c24742f = new C24742f();
        this.f76353b = c24742f;
        this.f76354c = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        this.f76356e = new C22874d.b(c24742f);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m29212a(C22892v peerSettings) throws IOException {
        try {
            C19981l.m26525g(peerSettings, "peerSettings");
            if (this.f76355d) {
                throw new IOException("closed");
            }
            int i10 = this.f76354c;
            int i11 = peerSettings.f76364a;
            if ((i11 & 32) != 0) {
                i10 = peerSettings.f76365b[5];
            }
            this.f76354c = i10;
            if (((i11 & 2) != 0 ? peerSettings.f76365b[1] : -1) != -1) {
                C22874d.b bVar = this.f76356e;
                int i12 = (i11 & 2) != 0 ? peerSettings.f76365b[1] : -1;
                bVar.getClass();
                int iMin = Math.min(i12, C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                int i13 = bVar.f76234d;
                if (i13 != iMin) {
                    if (iMin < i13) {
                        bVar.f76232b = Math.min(bVar.f76232b, iMin);
                    }
                    bVar.f76233c = true;
                    bVar.f76234d = iMin;
                    int i14 = bVar.f76238h;
                    if (iMin < i14) {
                        if (iMin == 0) {
                            C22873c[] c22873cArr = bVar.f76235e;
                            C20236f0.m26740v(c22873cArr, null, 0, c22873cArr.length);
                            bVar.f76236f = bVar.f76235e.length - 1;
                            bVar.f76237g = 0;
                            bVar.f76238h = 0;
                        } else {
                            bVar.m29177a(i14 - iMin);
                        }
                    }
                }
            }
            m29214c(0, 0, 4, 1);
            this.f76352a.flush();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m29213b(boolean z10, int i10, C24742f c24742f, int i11) throws IOException {
        if (this.f76355d) {
            throw new IOException("closed");
        }
        m29214c(i10, i11, 0, z10 ? 1 : 0);
        if (i11 > 0) {
            C19981l.m26522d(c24742f);
            this.f76352a.mo10959a0(c24742f, i11);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m29214c(int i10, int i11, int i12, int i13) throws IOException {
        Level level = Level.FINE;
        Logger logger = f76351f;
        if (logger.isLoggable(level)) {
            C22875e.f76239a.getClass();
            logger.fine(C22875e.m29182a(false, i10, i11, i12, i13));
        }
        if (i11 > this.f76354c) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f76354c + ": " + i11).toString());
        }
        if ((Integer.MIN_VALUE & i10) != 0) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "reserved bit set: ").toString());
        }
        byte[] bArr = C19958b.f64575a;
        C24727B c24727b = this.f76352a;
        C19981l.m26525g(c24727b, "<this>");
        c24727b.mo30727k0((i11 >>> 16) & 255);
        c24727b.mo30727k0((i11 >>> 8) & 255);
        c24727b.mo30727k0(i11 & 255);
        c24727b.mo30727k0(i12 & 255);
        c24727b.mo30727k0(i13 & 255);
        c24727b.m30725b(i10 & Log.LOG_LEVEL_OFF);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        this.f76355d = true;
        this.f76352a.close();
    }

    public final synchronized void flush() throws IOException {
        if (this.f76355d) {
            throw new IOException("closed");
        }
        this.f76352a.flush();
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m29215h(int i10, EnumC22872b errorCode, byte[] bArr) throws IOException {
        C19981l.m26525g(errorCode, "errorCode");
        if (this.f76355d) {
            throw new IOException("closed");
        }
        if (errorCode.m29170a() == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        m29214c(0, bArr.length + 8, 7, 0);
        this.f76352a.m30725b(i10);
        this.f76352a.m30725b(errorCode.m29170a());
        if (bArr.length != 0) {
            this.f76352a.mo30721W(bArr);
        }
        this.f76352a.flush();
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m29216i(boolean z10, int i10, ArrayList arrayList) throws IOException {
        if (this.f76355d) {
            throw new IOException("closed");
        }
        this.f76356e.m29180d(arrayList);
        long j10 = this.f76353b.f84259b;
        long jMin = Math.min(this.f76354c, j10);
        int i11 = j10 == jMin ? 4 : 0;
        if (z10) {
            i11 |= 1;
        }
        m29214c(i10, (int) jMin, 1, i11);
        this.f76352a.mo10959a0(this.f76353b, jMin);
        if (j10 > jMin) {
            long j11 = j10 - jMin;
            while (j11 > 0) {
                long jMin2 = Math.min(this.f76354c, j11);
                j11 -= jMin2;
                m29214c(i10, (int) jMin2, 9, j11 == 0 ? 4 : 0);
                this.f76352a.mo10959a0(this.f76353b, jMin2);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m29217j(int i10, int i11, boolean z10) throws IOException {
        if (this.f76355d) {
            throw new IOException("closed");
        }
        m29214c(0, 8, 6, z10 ? 1 : 0);
        this.f76352a.m30725b(i10);
        this.f76352a.m30725b(i11);
        this.f76352a.flush();
    }

    /* JADX INFO: renamed from: k */
    public final synchronized void m29218k(int i10, EnumC22872b errorCode) throws IOException {
        C19981l.m26525g(errorCode, "errorCode");
        if (this.f76355d) {
            throw new IOException("closed");
        }
        if (errorCode.m29170a() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        m29214c(i10, 4, 3, 0);
        this.f76352a.m30725b(errorCode.m29170a());
        this.f76352a.flush();
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m29219l(int i10, long j10) throws IOException {
        if (this.f76355d) {
            throw new IOException("closed");
        }
        if (j10 == 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j10).toString());
        }
        m29214c(i10, 4, 8, 0);
        this.f76352a.m30725b((int) j10);
        this.f76352a.flush();
    }
}
