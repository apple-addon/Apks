package p839qk;

import bi.C10083v;
import com.google.android.exoplayer2.util.Log;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p118F9.C1357c;
import p195J3.C2446B;
import p195J3.C2519q;
import p195J3.C2521r;
import p739kk.C19958b;
import p902ui.C23533d;
import p902ui.C23539j;
import p939wk.C24728C;
import p939wk.C24735J;
import p939wk.C24742f;
import p939wk.C24745i;
import p939wk.InterfaceC24734I;

/* JADX INFO: renamed from: qk.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22887q implements Closeable {

    /* JADX INFO: renamed from: d */
    public static final Logger f76316d;

    /* JADX INFO: renamed from: a */
    public final C24728C f76317a;

    /* JADX INFO: renamed from: b */
    public final b f76318b;

    /* JADX INFO: renamed from: c */
    public final C22874d.a f76319c;

    /* JADX INFO: renamed from: qk.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static int m29198a(int i10, int i11, int i12) throws IOException {
            if ((i11 & 8) != 0) {
                i10--;
            }
            if (i12 <= i10) {
                return i10 - i12;
            }
            throw new IOException(C2521r.m4025d(i12, i10, "PROTOCOL_ERROR padding ", " > remaining length "));
        }
    }

    static {
        Logger logger = Logger.getLogger(C22875e.class.getName());
        C19981l.m26524f(logger, "getLogger(Http2::class.java.name)");
        f76316d = logger;
    }

    public C22887q(C24728C source) {
        C19981l.m26525g(source, "source");
        this.f76317a = source;
        b bVar = new b(source);
        this.f76318b = bVar;
        this.f76319c = new C22874d.a(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:241:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0102  */
    /* JADX WARN: Code duplicated, block: B:62:0x0106  */
    /* JADX WARN: Code duplicated, block: B:69:0x012e  */
    /* JADX WARN: Code duplicated, block: B:78:0x014b  */
    /* JADX INFO: renamed from: a */
    public final boolean m29195a(boolean z10, C22876f.c cVar) throws IOException {
        EnumC22872b enumC22872b;
        C24745i debugData;
        C22876f c22876f;
        int i10;
        C24728C c24728c = this.f76317a;
        try {
            c24728c.m30744p(9L);
            int iM26478t = C19958b.m26478t(c24728c);
            if (iM26478t > 16384) {
                throw new IOException(C1357c.m2282a(iM26478t, "FRAME_SIZE_ERROR: "));
            }
            int iM30733c = c24728c.m30733c() & 255;
            byte bM30733c = c24728c.m30733c();
            int i11 = bM30733c & 255;
            int iM30737i = c24728c.m30737i();
            int i12 = iM30737i & Log.LOG_LEVEL_OFF;
            Level level = Level.FINE;
            Logger logger = f76316d;
            if (logger.isLoggable(level)) {
                C22875e.f76239a.getClass();
                logger.fine(C22875e.m29182a(true, i12, iM26478t, iM30733c, i11));
            }
            if (z10 && iM30733c != 4) {
                StringBuilder sb2 = new StringBuilder("Expected a SETTINGS frame but was ");
                C22875e.f76239a.getClass();
                String[] strArr = C22875e.f76241c;
                sb2.append(iM30733c < strArr.length ? strArr[iM30733c] : C19958b.m26467i("0x%02x", Integer.valueOf(iM30733c)));
                throw new IOException(sb2.toString());
            }
            EnumC22872b enumC22872b2 = null;
            switch (iM30733c) {
                case 0:
                    if (i12 == 0) {
                        throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
                    }
                    boolean z11 = (bM30733c & 1) != 0;
                    if ((bM30733c & 32) != 0) {
                        throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
                    }
                    int iM30733c2 = (bM30733c & 8) != 0 ? c24728c.m30733c() & 255 : 0;
                    cVar.m29192a(z11, i12, c24728c, a.m29198a(iM26478t, i11, iM30733c2));
                    c24728c.m30745r(iM30733c2);
                    return true;
                case 1:
                    if (i12 == 0) {
                        throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
                    }
                    boolean z12 = (bM30733c & 1) != 0;
                    int iM30733c3 = (8 & bM30733c) != 0 ? c24728c.m30733c() & 255 : 0;
                    if ((bM30733c & 32) != 0) {
                        m29197c(cVar, i12);
                        iM26478t -= 5;
                    }
                    cVar.m29193b(i12, m29196b(a.m29198a(iM26478t, i11, iM30733c3), iM30733c3, i11, i12), z12);
                    return true;
                case 2:
                    if (iM26478t != 5) {
                        throw new IOException(C2519q.m4021d(iM26478t, "TYPE_PRIORITY length: ", " != 5"));
                    }
                    if (i12 == 0) {
                        throw new IOException("TYPE_PRIORITY streamId == 0");
                    }
                    m29197c(cVar, i12);
                    return true;
                case 3:
                    if (iM26478t != 4) {
                        throw new IOException(C2519q.m4021d(iM26478t, "TYPE_RST_STREAM length: ", " != 4"));
                    }
                    if (i12 == 0) {
                        throw new IOException("TYPE_RST_STREAM streamId == 0");
                    }
                    int iM30737i2 = c24728c.m30737i();
                    EnumC22872b.Companion.getClass();
                    EnumC22872b[] enumC22872bArrValues = EnumC22872b.values();
                    int length = enumC22872bArrValues.length;
                    int i13 = 0;
                    while (true) {
                        if (i13 < length) {
                            enumC22872b = enumC22872bArrValues[i13];
                            if (enumC22872b.m29170a() != iM30737i2) {
                                i13++;
                            }
                        } else {
                            enumC22872b = null;
                        }
                    }
                    if (enumC22872b == null) {
                        throw new IOException(C1357c.m2282a(iM30737i2, "TYPE_RST_STREAM unexpected error code: "));
                    }
                    C22876f c22876f2 = C22876f.this;
                    c22876f2.getClass();
                    if (i12 == 0 || (iM30737i & 1) != 0) {
                        C22888r c22888rM29186h = c22876f2.m29186h(i12);
                        if (c22888rM29186h != null) {
                            c22888rM29186h.m29208j(enumC22872b);
                        }
                        return true;
                    }
                    c22876f2.f76265j.m27270c(new C22884n(c22876f2.f76259c + '[' + i12 + "] onReset", c22876f2, i12, enumC22872b), 0L);
                    return true;
                case 4:
                    if (i12 != 0) {
                        throw new IOException("TYPE_SETTINGS streamId != 0");
                    }
                    if ((bM30733c & 1) != 0) {
                        if (iM26478t != 0) {
                            throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                        }
                        return true;
                    }
                    if (iM26478t % 6 != 0) {
                        throw new IOException(C1357c.m2282a(iM26478t, "TYPE_SETTINGS length % 6 != 0: "));
                    }
                    C22892v c22892v = new C22892v();
                    C23533d c23533dM29865m = C23539j.m29865m(6, C23539j.m29866n(0, iM26478t));
                    int i14 = c23533dM29865m.f78732a;
                    int i15 = c23533dM29865m.f78733b;
                    int i16 = c23533dM29865m.f78734c;
                    if ((i16 > 0 && i14 <= i15) || (i16 < 0 && i15 <= i14)) {
                        while (true) {
                            short sM30740l = c24728c.m30740l();
                            byte[] bArr = C19958b.f64575a;
                            int i17 = sM30740l & 65535;
                            int iM30737i3 = c24728c.m30737i();
                            if (i17 != 2) {
                                if (i17 == 3) {
                                    i17 = 4;
                                } else if (i17 == 4) {
                                    if (iM30737i3 < 0) {
                                        throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                    }
                                    i17 = 7;
                                } else if (i17 == 5 && (iM30737i3 < 16384 || iM30737i3 > 16777215)) {
                                    throw new IOException(C1357c.m2282a(iM30737i3, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                                }
                            } else if (iM30737i3 != 0 && iM30737i3 != 1) {
                                throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                            }
                            c22892v.m29222c(i17, iM30737i3);
                            if (i14 != i15) {
                                i14 += i16;
                            }
                        }
                    }
                    C22876f c22876f3 = C22876f.this;
                    c22876f3.f76264h.m27270c(new C22880j(C2446B.m3847a(new StringBuilder(), c22876f3.f76259c, " applyAndAckSettings"), cVar, c22892v), 0L);
                    return true;
                case 5:
                    if (i12 == 0) {
                        throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
                    }
                    int iM30733c4 = (bM30733c & 8) != 0 ? c24728c.m30733c() & 255 : 0;
                    cVar.m29194c(c24728c.m30737i() & Log.LOG_LEVEL_OFF, m29196b(a.m29198a(iM26478t - 4, i11, iM30733c4), iM30733c4, i11, i12));
                    return true;
                case 6:
                    if (iM26478t != 8) {
                        throw new IOException(C1357c.m2282a(iM26478t, "TYPE_PING length != 8: "));
                    }
                    if (i12 != 0) {
                        throw new IOException("TYPE_PING streamId != 0");
                    }
                    int iM30737i4 = c24728c.m30737i();
                    int iM30737i5 = c24728c.m30737i();
                    if ((bM30733c & 1) == 0) {
                        C22876f.this.f76264h.m27270c(new C22879i(C2446B.m3847a(new StringBuilder(), C22876f.this.f76259c, " ping"), C22876f.this, iM30737i4, iM30737i5), 0L);
                        return true;
                    }
                    C22876f c22876f4 = C22876f.this;
                    synchronized (c22876f4) {
                        try {
                            if (iM30737i4 == 1) {
                                c22876f4.f76268x++;
                            } else if (iM30737i4 != 2) {
                                if (iM30737i4 == 3) {
                                    c22876f4.notifyAll();
                                }
                                Unit unit = Unit.f64582a;
                            } else {
                                c22876f4.f76245H++;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return true;
                case 7:
                    if (iM26478t < 8) {
                        throw new IOException(C1357c.m2282a(iM26478t, "TYPE_GOAWAY length < 8: "));
                    }
                    if (i12 != 0) {
                        throw new IOException("TYPE_GOAWAY streamId != 0");
                    }
                    int iM30737i6 = c24728c.m30737i();
                    int iM30737i7 = c24728c.m30737i();
                    int i18 = iM26478t - 8;
                    EnumC22872b.Companion.getClass();
                    for (EnumC22872b enumC22872b3 : EnumC22872b.values()) {
                        if (enumC22872b3.m29170a() == iM30737i7) {
                            enumC22872b2 = enumC22872b3;
                            if (enumC22872b2 != null) {
                                throw new IOException(C1357c.m2282a(iM30737i7, "TYPE_GOAWAY unexpected error code: "));
                            }
                            debugData = C24745i.f84261d;
                            if (i18 > 0) {
                                debugData = c24728c.m30735h(i18);
                            }
                            C19981l.m26525g(debugData, "debugData");
                            debugData.mo30760n();
                            c22876f = C22876f.this;
                            synchronized (c22876f) {
                                Object[] array = c22876f.f76258b.values().toArray(new C22888r[0]);
                                c22876f.f76262f = true;
                                Unit unit2 = Unit.f64582a;
                            }
                            for (C22888r c22888r : (C22888r[]) array) {
                                if (c22888r.f76326a <= iM30737i6 && c22888r.m29205g()) {
                                    c22888r.m29208j(EnumC22872b.REFUSED_STREAM);
                                    C22876f.this.m29186h(c22888r.f76326a);
                                }
                            }
                            return true;
                        }
                    }
                    if (enumC22872b2 != null) {
                        throw new IOException(C1357c.m2282a(iM30737i7, "TYPE_GOAWAY unexpected error code: "));
                    }
                    debugData = C24745i.f84261d;
                    if (i18 > 0) {
                        debugData = c24728c.m30735h(i18);
                    }
                    C19981l.m26525g(debugData, "debugData");
                    debugData.mo30760n();
                    c22876f = C22876f.this;
                    synchronized (c22876f) {
                        Object[] array2 = c22876f.f76258b.values().toArray(new C22888r[0]);
                        c22876f.f76262f = true;
                        Unit unit3 = Unit.f64582a;
                        while (i10 < r2) {
                            if (c22888r.f76326a <= iM30737i6) {
                            }
                        }
                        return true;
                    }
                case 8:
                    if (iM26478t != 4) {
                        throw new IOException(C1357c.m2282a(iM26478t, "TYPE_WINDOW_UPDATE length !=4: "));
                    }
                    long jM30737i = ((long) c24728c.m30737i()) & 2147483647L;
                    if (jM30737i == 0) {
                        throw new IOException("windowSizeIncrement was 0");
                    }
                    if (i12 == 0) {
                        C22876f c22876f5 = C22876f.this;
                        synchronized (c22876f5) {
                            c22876f5.f76252W += jM30737i;
                            c22876f5.notifyAll();
                            Unit unit4 = Unit.f64582a;
                        }
                        return true;
                    }
                    C22888r c22888rM29185c = C22876f.this.m29185c(i12);
                    if (c22888rM29185c != null) {
                        synchronized (c22888rM29185c) {
                            c22888rM29185c.f76331f += jM30737i;
                            if (jM30737i > 0) {
                                c22888rM29185c.notifyAll();
                            }
                            Unit unit5 = Unit.f64582a;
                        }
                        return true;
                    }
                    return true;
                default:
                    c24728c.m30745r(iM26478t);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final List<C22873c> m29196b(int i10, int i11, int i12, int i13) throws IOException {
        b bVar = this.f76318b;
        bVar.f76324e = i10;
        bVar.f76321b = i10;
        bVar.f76325f = i11;
        bVar.f76322c = i12;
        bVar.f76323d = i13;
        while (true) {
            C22874d.a aVar = this.f76319c;
            C24728C c24728c = aVar.f76226c;
            boolean zM30731a = c24728c.m30731a();
            ArrayList arrayList = aVar.f76225b;
            if (zM30731a) {
                List<C22873c> listM14426M0 = C10083v.m14426M0(arrayList);
                arrayList.clear();
                return listM14426M0;
            }
            byte bM30733c = c24728c.m30733c();
            byte[] bArr = C19958b.f64575a;
            int i14 = bM30733c & 255;
            if (i14 == 128) {
                throw new IOException("index == 0");
            }
            if ((bM30733c & 128) == 128) {
                int iM29176e = aVar.m29176e(i14, 127);
                int i15 = iM29176e - 1;
                if (i15 >= 0) {
                    C22873c[] c22873cArr = C22874d.f76222a;
                    if (i15 <= c22873cArr.length - 1) {
                        arrayList.add(c22873cArr[i15]);
                    }
                }
                int length = aVar.f76228e + 1 + (i15 - C22874d.f76222a.length);
                if (length >= 0) {
                    C22873c[] c22873cArr2 = aVar.f76227d;
                    if (length < c22873cArr2.length) {
                        C22873c c22873c = c22873cArr2[length];
                        C19981l.m26522d(c22873c);
                        arrayList.add(c22873c);
                    }
                }
                throw new IOException(C1357c.m2282a(iM29176e, "Header index too large "));
            }
            if (i14 == 64) {
                C22873c[] c22873cArr3 = C22874d.f76222a;
                C24745i c24745iM29175d = aVar.m29175d();
                C22874d.m29171a(c24745iM29175d);
                aVar.m29174c(new C22873c(c24745iM29175d, aVar.m29175d()));
            } else if ((bM30733c & 64) == 64) {
                aVar.m29174c(new C22873c(aVar.m29173b(aVar.m29176e(i14, 63) - 1), aVar.m29175d()));
            } else if ((bM30733c & 32) == 32) {
                int iM29176e2 = aVar.m29176e(i14, 31);
                aVar.f76224a = iM29176e2;
                if (iM29176e2 < 0 || iM29176e2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + aVar.f76224a);
                }
                int i16 = aVar.f76230g;
                if (iM29176e2 < i16) {
                    if (iM29176e2 == 0) {
                        C22873c[] c22873cArr4 = aVar.f76227d;
                        C20236f0.m26740v(c22873cArr4, null, 0, c22873cArr4.length);
                        aVar.f76228e = aVar.f76227d.length - 1;
                        aVar.f76229f = 0;
                        aVar.f76230g = 0;
                    } else {
                        aVar.m29172a(i16 - iM29176e2);
                    }
                }
            } else if (i14 == 16 || i14 == 0) {
                C22873c[] c22873cArr5 = C22874d.f76222a;
                C24745i c24745iM29175d2 = aVar.m29175d();
                C22874d.m29171a(c24745iM29175d2);
                arrayList.add(new C22873c(c24745iM29175d2, aVar.m29175d()));
            } else {
                arrayList.add(new C22873c(aVar.m29173b(aVar.m29176e(i14, 15) - 1), aVar.m29175d()));
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m29197c(C22876f.c cVar, int i10) throws IOException {
        C24728C c24728c = this.f76317a;
        c24728c.m30737i();
        c24728c.m30733c();
        byte[] bArr = C19958b.f64575a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f76317a.close();
    }

    /* JADX INFO: renamed from: qk.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC24734I {

        /* JADX INFO: renamed from: a */
        public final C24728C f76320a;

        /* JADX INFO: renamed from: b */
        public int f76321b;

        /* JADX INFO: renamed from: c */
        public int f76322c;

        /* JADX INFO: renamed from: d */
        public int f76323d;

        /* JADX INFO: renamed from: e */
        public int f76324e;

        /* JADX INFO: renamed from: f */
        public int f76325f;

        public b(C24728C source) {
            C19981l.m26525g(source, "source");
            this.f76320a = source;
        }

        @Override // p939wk.InterfaceC24734I
        /* JADX INFO: renamed from: m0 */
        public final long mo395m0(C24742f sink, long j10) throws IOException {
            int i10;
            int iM30737i;
            C19981l.m26525g(sink, "sink");
            do {
                int i11 = this.f76324e;
                C24728C c24728c = this.f76320a;
                if (i11 == 0) {
                    c24728c.m30745r(this.f76325f);
                    this.f76325f = 0;
                    if ((this.f76322c & 4) == 0) {
                        i10 = this.f76323d;
                        int iM26478t = C19958b.m26478t(c24728c);
                        this.f76324e = iM26478t;
                        this.f76321b = iM26478t;
                        int iM30733c = c24728c.m30733c() & 255;
                        this.f76322c = c24728c.m30733c() & 255;
                        Logger logger = C22887q.f76316d;
                        if (logger.isLoggable(Level.FINE)) {
                            C22875e c22875e = C22875e.f76239a;
                            int i12 = this.f76323d;
                            int i13 = this.f76321b;
                            int i14 = this.f76322c;
                            c22875e.getClass();
                            logger.fine(C22875e.m29182a(true, i12, i13, iM30733c, i14));
                        }
                        iM30737i = c24728c.m30737i() & Log.LOG_LEVEL_OFF;
                        this.f76323d = iM30737i;
                        if (iM30733c != 9) {
                            throw new IOException(iM30733c + " != TYPE_CONTINUATION");
                        }
                    }
                } else {
                    long jMo395m0 = c24728c.mo395m0(sink, Math.min(j10, i11));
                    if (jMo395m0 != -1) {
                        this.f76324e -= (int) jMo395m0;
                        return jMo395m0;
                    }
                }
                return -1L;
            } while (iM30737i == i10);
            throw new IOException("TYPE_CONTINUATION streamId changed");
        }

        @Override // p939wk.InterfaceC24734I
        /* JADX INFO: renamed from: q */
        public final C24735J mo26910q() {
            return this.f76320a.f84220a.mo26910q();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
        }
    }
}
