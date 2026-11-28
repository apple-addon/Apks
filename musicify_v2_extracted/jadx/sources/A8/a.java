package A8;

import Ak.E;
import Ak.G;
import Ak.InterfaceC0950d;
import Ak.InterfaceC0952f;
import J3.C1334e;
import com.apple.android.music.download.g;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import jk.D;
import jk.F;
import kotlin.jvm.internal.l;
import p202ja.J;
import p379s8.j;
import p514z8.d;
import p514z8.e;
import p514z8.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements f, InterfaceC0952f<F> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f.e f355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H8.b f356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f362h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f.c f363j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Xh.c f364k;
    public final AtomicBoolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public InterfaceC0950d<F> f365x;

    public a(f.e type, H8.b bVar, String str, String str2, String str3, String str4, e eVar) {
        l.g(type, "type");
        this.f355a = type;
        this.f356b = bVar;
        this.f357c = str;
        this.f358d = str2;
        this.f359e = str3;
        this.f360f = str4;
        this.f361g = eVar;
        this.f363j = f.c.IDLE;
        this.f364k = Xh.c.p();
        this.l = new AtomicBoolean(false);
    }

    @Override // p514z8.f
    public final void a(f.c state) {
        l.g(state, "state");
        this.f363j = state;
    }

    @Override // p514z8.f
    public final H8.b b() {
        return this.f356b;
    }

    @Override // Ak.InterfaceC0952f
    public final void c(InterfaceC0950d<F> call, Throwable th2) {
        l.g(call, "call");
        th2.getMessage();
        n(this.f363j, f.c.ERROR);
    }

    @Override // p514z8.f
    public final void cancel() {
        InterfaceC0950d<F> interfaceC0950d = this.f365x;
        if (interfaceC0950d != null) {
            interfaceC0950d.L();
        }
        Objects.toString(interfaceC0950d);
        InterfaceC0950d<F> interfaceC0950d2 = this.f365x;
        if (interfaceC0950d2 != null) {
            interfaceC0950d2.cancel();
        }
        if (this.f363j != f.c.COMPLETED) {
            j(new File(k()), "DWBase Cancel");
        }
        n(this.f363j, f.c.CANCELLED);
    }

    @Override // p514z8.f
    public abstract long d();

    @Override // p514z8.f
    public final void f() {
        String str;
        this.l.weakCompareAndSet(true, false);
        long jD = d();
        if (jD > 0) {
            str = "bytes=" + jD + "-";
        } else {
            str = null;
        }
        G g10 = c.f366a;
        InterfaceC0950d<F> interfaceC0950dA = c.a(this.f358d, str);
        this.f365x = interfaceC0950dA;
        if (interfaceC0950dA != null) {
            interfaceC0950dA.l0(this);
        }
    }

    @Override // Ak.InterfaceC0952f
    public final void g(InterfaceC0950d<F> call, E<F> e10) {
        l.g(call, "call");
        D d10 = e10.f622a;
        n(this.f363j, f.c.DOWNLOADING);
        if (!d10.c()) {
            n(this.f363j, f.c.ERROR);
            return;
        }
        try {
            if (l(e10)) {
                n(this.f363j, f.c.COMPLETED);
                return;
            }
            Objects.toString(this.f363j);
            f.c cVar = this.f363j;
            if (cVar != f.c.PAUSED) {
                n(cVar, f.c.ERROR);
            }
        } catch (Exception e11) {
            e11.getMessage();
            n(this.f363j, f.c.ERROR);
        }
    }

    @Override // p514z8.f
    public final Xh.c i() {
        return this.f364k;
    }

    @Override // p514z8.f
    public final String id() {
        return this.f357c;
    }

    public abstract void j(File file, String str);

    public final String k() {
        return this.f360f + File.separator + this.f359e;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x017b A[Catch: Exception -> 0x0173, TryCatch #8 {Exception -> 0x0173, blocks: (B:91:0x0142, B:94:0x014a, B:96:0x0150, B:99:0x0157, B:100:0x0172, B:103:0x0175, B:105:0x017b, B:108:0x0182, B:109:0x019d, B:110:0x019e, B:115:0x01c6, B:116:0x01e1), top: B:143:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c6 A[Catch: Exception -> 0x0173, TRY_ENTER, TryCatch #8 {Exception -> 0x0173, blocks: (B:91:0x0142, B:94:0x014a, B:96:0x0150, B:99:0x0157, B:100:0x0172, B:103:0x0175, B:105:0x017b, B:108:0x0182, B:109:0x019d, B:110:0x019e, B:115:0x01c6, B:116:0x01e1), top: B:143:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:122:0x0202  */
    /* JADX WARN: Code duplicated, block: B:123:0x0204 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:127:0x0209  */
    /* JADX WARN: Code duplicated, block: B:129:0x020e  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:85:0x0111  */
    /* JADX WARN: Code duplicated, block: B:87:0x011f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0133  */
    /* JADX WARN: Code duplicated, block: B:94:0x014a A[Catch: Exception -> 0x0173, TRY_ENTER, TryCatch #8 {Exception -> 0x0173, blocks: (B:91:0x0142, B:94:0x014a, B:96:0x0150, B:99:0x0157, B:100:0x0172, B:103:0x0175, B:105:0x017b, B:108:0x0182, B:109:0x019d, B:110:0x019e, B:115:0x01c6, B:116:0x01e1), top: B:143:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0150 A[Catch: Exception -> 0x0173, TryCatch #8 {Exception -> 0x0173, blocks: (B:91:0x0142, B:94:0x014a, B:96:0x0150, B:99:0x0157, B:100:0x0172, B:103:0x0175, B:105:0x017b, B:108:0x0182, B:109:0x019d, B:110:0x019e, B:115:0x01c6, B:116:0x01e1), top: B:143:0x0142 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:115:0x01c6, please report this as an issue */
    public final boolean l(E<F> e10) throws Exception {
        long j10;
        FileOutputStream fileOutputStream;
        d dVar;
        H8.b bVar;
        p514z8.a aVar;
        File file;
        long jCurrentTimeMillis;
        File file2;
        byte[] bArr;
        long length;
        long j11;
        InputStream inputStreamA;
        g gVarC = J.c();
        g gVar = g.SDCARD;
        int i10 = 0;
        if (gVarC == gVar && !j.h()) {
            return false;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String strK = k();
        F f10 = e10.f623b;
        boolean z10 = e10.f622a.f61296d == 206;
        long size = -1;
        InputStream inputStream = null;
        try {
            try {
                if (gVarC == gVar) {
                    try {
                        try {
                            if (!j.h()) {
                                jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                j10 = 0;
                            }
                        } catch (IOException e11) {
                            e = e11;
                            jCurrentTimeMillis2 = jCurrentTimeMillis2;
                            fileOutputStream = null;
                            j10 = 0;
                        }
                        if (size > j10) {
                            if (this.f363j != f.c.PAUSED) {
                                throw new Exception("SHOULD NOT BE IN PAUSED STATE");
                            }
                            dVar = (d) this;
                            bVar = dVar.f356b;
                            if (J.c() == g.SDCARD || j.h()) {
                                aVar = dVar.f87267y;
                                String str = aVar.f87255i;
                                if (l.c(aVar.f87257k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS) || aVar.f87261p == null) {
                                    file = new File(C1334e.a(aVar.f87256j, File.separator, aVar.f87255i));
                                } else {
                                    file = new File(C1334e.a(aVar.f87256j, File.separator, aVar.f87261p));
                                }
                                try {
                                    if (!file.exists()) {
                                        throw new SecurityException("ERROR exists() " + aVar.f87256j + "/" + aVar.f87255i);
                                    }
                                    if (!file.canRead() && !file.setReadable(true)) {
                                        throw new SecurityException("ERROR setReadable() " + aVar.f87256j + "/" + aVar.f87255i);
                                    }
                                    if (!file.canWrite() && !file.setWritable(true)) {
                                        throw new SecurityException("ERROR setWritable() " + aVar.f87256j + "/" + aVar.f87255i);
                                    }
                                    d.o(file, aVar);
                                    aVar.f87254h = size;
                                    bVar.setFileSize(size / ((long) 1024));
                                    bVar.f6190y = file.getAbsolutePath();
                                } catch (Exception e12) {
                                    dVar.j(file, "Catch Ex:" + e12.getMessage());
                                    throw e12;
                                }
                            }
                            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                            if (jCurrentTimeMillis <= j10) {
                                jCurrentTimeMillis = 1;
                            }
                            long j12 = (size * ((long) 8)) / jCurrentTimeMillis;
                            k();
                        }
                        if (size > j10) {
                            return true;
                        }
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = null;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        throw th;
                    }
                }
                fileOutputStream = new FileOutputStream(file2, z10);
                long j13 = 0;
                while (true) {
                    try {
                        try {
                            if (this.l.get()) {
                                jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                throw new IOException("PAUSE");
                            }
                            int i11 = inputStreamA != null ? inputStreamA.read(bArr) : -1;
                            if (i11 == -1) {
                                fileOutputStream.flush();
                                size = z10 ? fileOutputStream.getChannel().size() : j13;
                                if (inputStreamA != null) {
                                    inputStreamA.close();
                                }
                                fileOutputStream.close();
                                jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                break;
                            }
                            fileOutputStream.write(bArr, i10, i11);
                            jCurrentTimeMillis2 = jCurrentTimeMillis2;
                            j13 += (long) i11;
                            try {
                                m(j13 + length, j11);
                                jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                i10 = 0;
                            } catch (IOException e13) {
                                e = e13;
                            }
                            e = e13;
                        } catch (IOException e14) {
                            e = e14;
                            jCurrentTimeMillis2 = jCurrentTimeMillis2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStream = inputStreamA;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        throw th;
                    }
                    inputStream = inputStreamA;
                    try {
                        e.getMessage();
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        throw th;
                    }
                }
            } catch (IOException e15) {
                e = e15;
                jCurrentTimeMillis2 = jCurrentTimeMillis2;
                fileOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
            }
            file2 = new File(strK);
            bArr = new byte[4096];
            long jB = f10 != null ? f10.b() : 0L;
            length = file2.length();
            if (length > 0) {
                jB += length;
            }
            j10 = 0;
            j11 = jB;
            if (f10 != null) {
                try {
                    inputStreamA = f10.a();
                } catch (IOException e16) {
                    e = e16;
                    fileOutputStream = null;
                }
            } else {
                inputStreamA = null;
            }
        } catch (IOException e17) {
            e = e17;
            j10 = 0;
        }
        if (size > j10) {
            if (this.f363j != f.c.PAUSED) {
                throw new Exception("SHOULD NOT BE IN PAUSED STATE");
            }
            dVar = (d) this;
            bVar = dVar.f356b;
            if (J.c() == g.SDCARD) {
                aVar = dVar.f87267y;
                String str2 = aVar.f87255i;
                if (l.c(aVar.f87257k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS)) {
                    file = new File(C1334e.a(aVar.f87256j, File.separator, aVar.f87255i));
                } else {
                    file = new File(C1334e.a(aVar.f87256j, File.separator, aVar.f87255i));
                }
                if (!file.exists()) {
                    throw new SecurityException("ERROR exists() " + aVar.f87256j + "/" + aVar.f87255i);
                }
                if (!file.canRead()) {
                    throw new SecurityException("ERROR setReadable() " + aVar.f87256j + "/" + aVar.f87255i);
                }
                if (!file.canWrite()) {
                    throw new SecurityException("ERROR setWritable() " + aVar.f87256j + "/" + aVar.f87255i);
                }
                d.o(file, aVar);
                aVar.f87254h = size;
                bVar.setFileSize(size / ((long) 1024));
                bVar.f6190y = file.getAbsolutePath();
            } else {
                aVar = dVar.f87267y;
                String str3 = aVar.f87255i;
                if (l.c(aVar.f87257k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS)) {
                    file = new File(C1334e.a(aVar.f87256j, File.separator, aVar.f87255i));
                } else {
                    file = new File(C1334e.a(aVar.f87256j, File.separator, aVar.f87255i));
                }
                if (!file.exists()) {
                    throw new SecurityException("ERROR exists() " + aVar.f87256j + "/" + aVar.f87255i);
                }
                if (!file.canRead()) {
                    throw new SecurityException("ERROR setReadable() " + aVar.f87256j + "/" + aVar.f87255i);
                }
                if (!file.canWrite()) {
                    throw new SecurityException("ERROR setWritable() " + aVar.f87256j + "/" + aVar.f87255i);
                }
                d.o(file, aVar);
                aVar.f87254h = size;
                bVar.setFileSize(size / ((long) 1024));
                bVar.f6190y = file.getAbsolutePath();
            }
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            if (jCurrentTimeMillis <= j10) {
                jCurrentTimeMillis = 1;
            }
            long j14 = (size * ((long) 8)) / jCurrentTimeMillis;
            k();
        }
        if (size > j10) {
            return true;
        }
        return false;
    }

    public final void m(long j10, long j11) {
        e eVar = this.f361g;
        if (eVar.f87269b) {
            Xh.c cVar = this.f364k;
            if (cVar.q()) {
                double d10 = (j10 * 100.0d) / j11;
                if (j10 == j11 || d10 > this.f362h + eVar.f87270c) {
                    this.f362h = d10;
                    cVar.c(new f.b(this.f357c, this.f356b, j10, j11));
                }
            }
        }
    }

    public final void n(f.c cVar, f.c cVar2) {
        this.f363j = cVar2;
        if (this.f361g.f87268a) {
            Xh.c cVar3 = this.f364k;
            if (cVar3.q()) {
                cVar3.c(new f.d(this.f357c, this.f356b, cVar, cVar2));
            }
        }
    }

    @Override // p514z8.f
    public final void pause() {
        InterfaceC0950d<F> interfaceC0950d = this.f365x;
        if (interfaceC0950d != null) {
            interfaceC0950d.cancel();
        }
        this.l.weakCompareAndSet(false, true);
        InterfaceC0950d<F> interfaceC0950d2 = this.f365x;
        if (interfaceC0950d2 != null) {
            interfaceC0950d2.L();
        }
        Objects.toString(interfaceC0950d2);
        n(this.f363j, f.c.PAUSED);
    }

    @Override // p514z8.f
    public final void run() {
        G g10 = c.f366a;
        InterfaceC0950d<F> interfaceC0950dA = c.a(this.f358d, null);
        this.f365x = interfaceC0950dA;
        if (interfaceC0950dA != null) {
            interfaceC0950dA.l0(this);
        }
        Objects.toString(this.f365x);
    }

    @Override // p514z8.f
    public final f.c state() {
        return this.f363j;
    }

    @Override // p514z8.f
    public final f.e type() {
        return this.f355a;
    }
}
