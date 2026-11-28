package qk;

import J3.B;
import J3.C1358q;
import com.google.android.exoplayer2.util.Log;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Unit;
import p242la.C5335f0;
import wk.C;
import wk.C6716f;
import wk.C6719i;
import wk.I;
import wk.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements Closeable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Logger f74599d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f74600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f74601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d.a f74602c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static int a(int i10, int i11, int i12) throws IOException {
            if ((i11 & 8) != 0) {
                i10--;
            }
            if (i12 <= i10) {
                return i10 - i12;
            }
            throw new IOException(J3.r.d(i12, i10, "PROTOCOL_ERROR padding ", " > remaining length "));
        }
    }

    static {
        Logger logger = Logger.getLogger(e.class.getName());
        kotlin.jvm.internal.l.f(logger, "getLogger(Http2::class.java.name)");
        f74599d = logger;
    }

    public q(C source) {
        kotlin.jvm.internal.l.g(source, "source");
        this.f74600a = source;
        b bVar = new b(source);
        this.f74601b = bVar;
        this.f74602c = new d.a(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:241:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0102  */
    /* JADX WARN: Code duplicated, block: B:62:0x0106  */
    /* JADX WARN: Code duplicated, block: B:69:0x012e  */
    /* JADX WARN: Code duplicated, block: B:78:0x014b  */
    public final boolean a(boolean z10, f.c cVar) throws IOException {
        qk.b bVar;
        C6719i debugData;
        f fVar;
        int i10;
        C c10 = this.f74600a;
        try {
            c10.p(9L);
            int iT = kk.b.t(c10);
            if (iT > 16384) {
                throw new IOException(F9.c.a(iT, "FRAME_SIZE_ERROR: "));
            }
            int iC = c10.c() & 255;
            byte bC = c10.c();
            int i11 = bC & 255;
            int i12 = c10.i();
            int i13 = i12 & Log.LOG_LEVEL_OFF;
            Level level = Level.FINE;
            Logger logger = f74599d;
            if (logger.isLoggable(level)) {
                e.f74523a.getClass();
                logger.fine(e.a(true, i13, iT, iC, i11));
            }
            if (z10 && iC != 4) {
                StringBuilder sb2 = new StringBuilder("Expected a SETTINGS frame but was ");
                e.f74523a.getClass();
                String[] strArr = e.f74525c;
                sb2.append(iC < strArr.length ? strArr[iC] : kk.b.i("0x%02x", Integer.valueOf(iC)));
                throw new IOException(sb2.toString());
            }
            qk.b bVar2 = null;
            switch (iC) {
                case 0:
                    if (i13 == 0) {
                        throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
                    }
                    boolean z11 = (bC & 1) != 0;
                    if ((bC & 32) != 0) {
                        throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
                    }
                    int iC2 = (bC & 8) != 0 ? c10.c() & 255 : 0;
                    cVar.a(z11, i13, c10, a.a(iT, i11, iC2));
                    c10.r(iC2);
                    return true;
                case 1:
                    if (i13 == 0) {
                        throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
                    }
                    boolean z12 = (bC & 1) != 0;
                    int iC3 = (8 & bC) != 0 ? c10.c() & 255 : 0;
                    if ((bC & 32) != 0) {
                        c(cVar, i13);
                        iT -= 5;
                    }
                    cVar.b(i13, b(a.a(iT, i11, iC3), iC3, i11, i13), z12);
                    return true;
                case 2:
                    if (iT != 5) {
                        throw new IOException(C1358q.d(iT, "TYPE_PRIORITY length: ", " != 5"));
                    }
                    if (i13 == 0) {
                        throw new IOException("TYPE_PRIORITY streamId == 0");
                    }
                    c(cVar, i13);
                    return true;
                case 3:
                    if (iT != 4) {
                        throw new IOException(C1358q.d(iT, "TYPE_RST_STREAM length: ", " != 4"));
                    }
                    if (i13 == 0) {
                        throw new IOException("TYPE_RST_STREAM streamId == 0");
                    }
                    int i14 = c10.i();
                    qk.b.Companion.getClass();
                    qk.b[] bVarArrValues = qk.b.values();
                    int length = bVarArrValues.length;
                    int i15 = 0;
                    while (true) {
                        if (i15 < length) {
                            bVar = bVarArrValues[i15];
                            if (bVar.a() != i14) {
                                i15++;
                            }
                        } else {
                            bVar = null;
                        }
                    }
                    if (bVar == null) {
                        throw new IOException(F9.c.a(i14, "TYPE_RST_STREAM unexpected error code: "));
                    }
                    f fVar2 = f.this;
                    fVar2.getClass();
                    if (i13 == 0 || (i12 & 1) != 0) {
                        r rVarH = fVar2.h(i13);
                        if (rVarH != null) {
                            rVarH.j(bVar);
                        }
                        return true;
                    }
                    fVar2.f74549j.c(new n(fVar2.f74543c + '[' + i13 + "] onReset", fVar2, i13, bVar), 0L);
                    return true;
                case 4:
                    if (i13 != 0) {
                        throw new IOException("TYPE_SETTINGS streamId != 0");
                    }
                    if ((bC & 1) != 0) {
                        if (iT != 0) {
                            throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                        }
                        return true;
                    }
                    if (iT % 6 != 0) {
                        throw new IOException(F9.c.a(iT, "TYPE_SETTINGS length % 6 != 0: "));
                    }
                    v vVar = new v();
                    p425ui.d dVarM = p425ui.j.m(6, p425ui.j.n(0, iT));
                    int i16 = dVarM.f76976a;
                    int i17 = dVarM.f76977b;
                    int i18 = dVarM.f76978c;
                    if ((i18 > 0 && i16 <= i17) || (i18 < 0 && i17 <= i16)) {
                        while (true) {
                            short sL = c10.l();
                            byte[] bArr = kk.b.f62957a;
                            int i19 = sL & 65535;
                            int i20 = c10.i();
                            if (i19 != 2) {
                                if (i19 == 3) {
                                    i19 = 4;
                                } else if (i19 == 4) {
                                    if (i20 < 0) {
                                        throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                    }
                                    i19 = 7;
                                } else if (i19 == 5 && (i20 < 16384 || i20 > 16777215)) {
                                    throw new IOException(F9.c.a(i20, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                                }
                            } else if (i20 != 0 && i20 != 1) {
                                throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                            }
                            vVar.c(i19, i20);
                            if (i16 != i17) {
                                i16 += i18;
                            }
                        }
                    }
                    f fVar3 = f.this;
                    fVar3.f74548h.c(new j(B.a(new StringBuilder(), fVar3.f74543c, " applyAndAckSettings"), cVar, vVar), 0L);
                    return true;
                case 5:
                    if (i13 == 0) {
                        throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
                    }
                    int iC4 = (bC & 8) != 0 ? c10.c() & 255 : 0;
                    cVar.c(c10.i() & Log.LOG_LEVEL_OFF, b(a.a(iT - 4, i11, iC4), iC4, i11, i13));
                    return true;
                case 6:
                    if (iT != 8) {
                        throw new IOException(F9.c.a(iT, "TYPE_PING length != 8: "));
                    }
                    if (i13 != 0) {
                        throw new IOException("TYPE_PING streamId != 0");
                    }
                    int i21 = c10.i();
                    int i22 = c10.i();
                    if ((bC & 1) == 0) {
                        f.this.f74548h.c(new i(B.a(new StringBuilder(), f.this.f74543c, " ping"), f.this, i21, i22), 0L);
                        return true;
                    }
                    f fVar4 = f.this;
                    synchronized (fVar4) {
                        try {
                            if (i21 == 1) {
                                fVar4.f74551x++;
                            } else if (i21 != 2) {
                                if (i21 == 3) {
                                    fVar4.notifyAll();
                                }
                                Unit unit = Unit.f62964a;
                            } else {
                                fVar4.f74529H++;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return true;
                case 7:
                    if (iT < 8) {
                        throw new IOException(F9.c.a(iT, "TYPE_GOAWAY length < 8: "));
                    }
                    if (i13 != 0) {
                        throw new IOException("TYPE_GOAWAY streamId != 0");
                    }
                    int i23 = c10.i();
                    int i24 = c10.i();
                    int i25 = iT - 8;
                    qk.b.Companion.getClass();
                    for (qk.b bVar3 : qk.b.values()) {
                        if (bVar3.a() == i24) {
                            bVar2 = bVar3;
                            if (bVar2 != null) {
                                throw new IOException(F9.c.a(i24, "TYPE_GOAWAY unexpected error code: "));
                            }
                            debugData = C6719i.f82416d;
                            if (i25 > 0) {
                                debugData = c10.h(i25);
                            }
                            kotlin.jvm.internal.l.g(debugData, "debugData");
                            debugData.n();
                            fVar = f.this;
                            synchronized (fVar) {
                                Object[] array = fVar.f74542b.values().toArray(new r[0]);
                                fVar.f74546f = true;
                                Unit unit2 = Unit.f62964a;
                            }
                            for (r rVar : (r[]) array) {
                                if (rVar.f74609a <= i23 && rVar.g()) {
                                    rVar.j(qk.b.REFUSED_STREAM);
                                    f.this.h(rVar.f74609a);
                                }
                            }
                            return true;
                        }
                    }
                    if (bVar2 != null) {
                        throw new IOException(F9.c.a(i24, "TYPE_GOAWAY unexpected error code: "));
                    }
                    debugData = C6719i.f82416d;
                    if (i25 > 0) {
                        debugData = c10.h(i25);
                    }
                    kotlin.jvm.internal.l.g(debugData, "debugData");
                    debugData.n();
                    fVar = f.this;
                    synchronized (fVar) {
                        Object[] array2 = fVar.f74542b.values().toArray(new r[0]);
                        fVar.f74546f = true;
                        Unit unit3 = Unit.f62964a;
                        while (i10 < r2) {
                            if (rVar.f74609a <= i23) {
                            }
                        }
                        return true;
                    }
                case 8:
                    if (iT != 4) {
                        throw new IOException(F9.c.a(iT, "TYPE_WINDOW_UPDATE length !=4: "));
                    }
                    long jI = ((long) c10.i()) & 2147483647L;
                    if (jI == 0) {
                        throw new IOException("windowSizeIncrement was 0");
                    }
                    if (i13 == 0) {
                        f fVar5 = f.this;
                        synchronized (fVar5) {
                            fVar5.f74536W += jI;
                            fVar5.notifyAll();
                            Unit unit4 = Unit.f62964a;
                        }
                        return true;
                    }
                    r rVarC = f.this.c(i13);
                    if (rVarC != null) {
                        synchronized (rVarC) {
                            rVarC.f74614f += jI;
                            if (jI > 0) {
                                rVarC.notifyAll();
                            }
                            Unit unit5 = Unit.f62964a;
                        }
                        return true;
                    }
                    return true;
                default:
                    c10.r(iT);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final List<c> b(int i10, int i11, int i12, int i13) throws IOException {
        b bVar = this.f74601b;
        bVar.f74607e = i10;
        bVar.f74604b = i10;
        bVar.f74608f = i11;
        bVar.f74605c = i12;
        bVar.f74606d = i13;
        while (true) {
            d.a aVar = this.f74602c;
            C c10 = aVar.f74510c;
            boolean zA = c10.a();
            ArrayList arrayList = aVar.f74509b;
            if (zA) {
                List<c> listM0 = p042bi.v.M0(arrayList);
                arrayList.clear();
                return listM0;
            }
            byte bC = c10.c();
            byte[] bArr = kk.b.f62957a;
            int i14 = bC & 255;
            if (i14 == 128) {
                throw new IOException("index == 0");
            }
            if ((bC & 128) == 128) {
                int iE = aVar.e(i14, 127);
                int i15 = iE - 1;
                if (i15 >= 0) {
                    c[] cVarArr = d.f74506a;
                    if (i15 <= cVarArr.length - 1) {
                        arrayList.add(cVarArr[i15]);
                    }
                }
                int length = aVar.f74512e + 1 + (i15 - d.f74506a.length);
                if (length >= 0) {
                    c[] cVarArr2 = aVar.f74511d;
                    if (length < cVarArr2.length) {
                        c cVar = cVarArr2[length];
                        kotlin.jvm.internal.l.d(cVar);
                        arrayList.add(cVar);
                    }
                }
                throw new IOException(F9.c.a(iE, "Header index too large "));
            }
            if (i14 == 64) {
                c[] cVarArr3 = d.f74506a;
                C6719i c6719iD = aVar.d();
                d.a(c6719iD);
                aVar.c(new c(c6719iD, aVar.d()));
            } else if ((bC & 64) == 64) {
                aVar.c(new c(aVar.b(aVar.e(i14, 63) - 1), aVar.d()));
            } else if ((bC & 32) == 32) {
                int iE2 = aVar.e(i14, 31);
                aVar.f74508a = iE2;
                if (iE2 < 0 || iE2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + aVar.f74508a);
                }
                int i16 = aVar.f74514g;
                if (iE2 < i16) {
                    if (iE2 == 0) {
                        c[] cVarArr4 = aVar.f74511d;
                        C5335f0.v(cVarArr4, null, 0, cVarArr4.length);
                        aVar.f74512e = aVar.f74511d.length - 1;
                        aVar.f74513f = 0;
                        aVar.f74514g = 0;
                    } else {
                        aVar.a(i16 - iE2);
                    }
                }
            } else if (i14 == 16 || i14 == 0) {
                c[] cVarArr5 = d.f74506a;
                C6719i c6719iD2 = aVar.d();
                d.a(c6719iD2);
                arrayList.add(new c(c6719iD2, aVar.d()));
            } else {
                arrayList.add(new c(aVar.b(aVar.e(i14, 15) - 1), aVar.d()));
            }
        }
    }

    public final void c(f.c cVar, int i10) throws IOException {
        C c10 = this.f74600a;
        c10.i();
        c10.c();
        byte[] bArr = kk.b.f62957a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f74600a.close();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements I {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C f74603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f74604b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f74605c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f74606d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f74607e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f74608f;

        public b(C source) {
            kotlin.jvm.internal.l.g(source, "source");
            this.f74603a = source;
        }

        @Override // wk.I
        public final long m0(C6716f sink, long j10) throws IOException {
            int i10;
            int i11;
            kotlin.jvm.internal.l.g(sink, "sink");
            do {
                int i12 = this.f74607e;
                C c10 = this.f74603a;
                if (i12 == 0) {
                    c10.r(this.f74608f);
                    this.f74608f = 0;
                    if ((this.f74605c & 4) == 0) {
                        i10 = this.f74606d;
                        int iT = kk.b.t(c10);
                        this.f74607e = iT;
                        this.f74604b = iT;
                        int iC = c10.c() & 255;
                        this.f74605c = c10.c() & 255;
                        Logger logger = q.f74599d;
                        if (logger.isLoggable(Level.FINE)) {
                            e eVar = e.f74523a;
                            int i13 = this.f74606d;
                            int i14 = this.f74604b;
                            int i15 = this.f74605c;
                            eVar.getClass();
                            logger.fine(e.a(true, i13, i14, iC, i15));
                        }
                        i11 = c10.i() & Log.LOG_LEVEL_OFF;
                        this.f74606d = i11;
                        if (iC != 9) {
                            throw new IOException(iC + " != TYPE_CONTINUATION");
                        }
                    }
                } else {
                    long jM0 = c10.m0(sink, Math.min(j10, i12));
                    if (jM0 != -1) {
                        this.f74607e -= (int) jM0;
                        return jM0;
                    }
                }
                return -1L;
            } while (i11 == i10);
            throw new IOException("TYPE_CONTINUATION streamId changed");
        }

        @Override // wk.I
        public final J q() {
            return this.f74603a.f82376a.q();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
        }
    }
}
