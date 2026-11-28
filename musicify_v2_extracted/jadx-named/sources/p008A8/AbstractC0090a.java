package p008A8;

import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C19981l;
import p020Ak.C0176E;
import p020Ak.C0178G;
import p020Ak.InterfaceC0186d;
import p020Ak.InterfaceC0188f;
import p159H8.C1909b;
import p195J3.C2495e;
import p494Xh.C7847c;
import p712ja.C19383J;
import p721jk.AbstractC19577F;
import p721jk.C19575D;
import p870s8.C23128j;
import p992z8.C25755a;
import p992z8.C25758d;
import p992z8.C25759e;
import p992z8.InterfaceC25760f;

/* JADX INFO: renamed from: A8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0090a implements InterfaceC25760f, InterfaceC0188f<AbstractC19577F> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25760f.e f318a;

    /* JADX INFO: renamed from: b */
    public final C1909b f319b;

    /* JADX INFO: renamed from: c */
    public final String f320c;

    /* JADX INFO: renamed from: d */
    public final String f321d;

    /* JADX INFO: renamed from: e */
    public final String f322e;

    /* JADX INFO: renamed from: f */
    public final String f323f;

    /* JADX INFO: renamed from: g */
    public final C25759e f324g;

    /* JADX INFO: renamed from: h */
    public double f325h;

    /* JADX INFO: renamed from: j */
    public InterfaceC25760f.c f326j;

    /* JADX INFO: renamed from: k */
    public final C7847c f327k;

    /* JADX INFO: renamed from: l */
    public final AtomicBoolean f328l;

    /* JADX INFO: renamed from: x */
    public InterfaceC0186d<AbstractC19577F> f329x;

    public AbstractC0090a(InterfaceC25760f.e type, C1909b c1909b, String str, String str2, String str3, String str4, C25759e c25759e) {
        C19981l.m26525g(type, "type");
        this.f318a = type;
        this.f319b = c1909b;
        this.f320c = str;
        this.f321d = str2;
        this.f322e = str3;
        this.f323f = str4;
        this.f324g = c25759e;
        this.f326j = InterfaceC25760f.c.IDLE;
        this.f327k = C7847c.m10290p();
        this.f328l = new AtomicBoolean(false);
    }

    @Override // p992z8.InterfaceC25760f
    /* JADX INFO: renamed from: a */
    public final void mo229a(InterfaceC25760f.c state) {
        C19981l.m26525g(state, "state");
        this.f326j = state;
    }

    @Override // p992z8.InterfaceC25760f
    /* JADX INFO: renamed from: b */
    public final C1909b mo230b() {
        return this.f319b;
    }

    @Override // p020Ak.InterfaceC0188f
    /* JADX INFO: renamed from: c */
    public final void mo231c(InterfaceC0186d<AbstractC19577F> call, Throwable th2) {
        C19981l.m26525g(call, "call");
        th2.getMessage();
        m241n(this.f326j, InterfaceC25760f.c.ERROR);
    }

    @Override // p992z8.InterfaceC25760f
    public final void cancel() {
        InterfaceC0186d<AbstractC19577F> interfaceC0186d = this.f329x;
        if (interfaceC0186d != null) {
            interfaceC0186d.mo376L();
        }
        Objects.toString(interfaceC0186d);
        InterfaceC0186d<AbstractC19577F> interfaceC0186d2 = this.f329x;
        if (interfaceC0186d2 != null) {
            interfaceC0186d2.cancel();
        }
        if (this.f326j != InterfaceC25760f.c.COMPLETED) {
            mo237j(new File(m238k()), "DWBase Cancel");
        }
        m241n(this.f326j, InterfaceC25760f.c.CANCELLED);
    }

    @Override // p992z8.InterfaceC25760f
    /* JADX INFO: renamed from: d */
    public abstract long mo232d();

    @Override // p992z8.InterfaceC25760f
    /* JADX INFO: renamed from: f */
    public final void mo233f() {
        String str;
        this.f328l.weakCompareAndSet(true, false);
        long jMo232d = mo232d();
        if (jMo232d > 0) {
            str = "bytes=" + jMo232d + "-";
        } else {
            str = null;
        }
        C0178G c0178g = C0092c.f330a;
        InterfaceC0186d<AbstractC19577F> interfaceC0186dM243a = C0092c.m243a(this.f321d, str);
        this.f329x = interfaceC0186dM243a;
        if (interfaceC0186dM243a != null) {
            interfaceC0186dM243a.mo378l0(this);
        }
    }

    @Override // p020Ak.InterfaceC0188f
    /* JADX INFO: renamed from: g */
    public final void mo234g(InterfaceC0186d<AbstractC19577F> call, C0176E<AbstractC19577F> c0176e) {
        C19981l.m26525g(call, "call");
        C19575D c19575d = c0176e.f599a;
        m241n(this.f326j, InterfaceC25760f.c.DOWNLOADING);
        if (!c19575d.m25975c()) {
            m241n(this.f326j, InterfaceC25760f.c.ERROR);
            return;
        }
        try {
            if (m239l(c0176e)) {
                m241n(this.f326j, InterfaceC25760f.c.COMPLETED);
                return;
            }
            Objects.toString(this.f326j);
            InterfaceC25760f.c cVar = this.f326j;
            if (cVar != InterfaceC25760f.c.PAUSED) {
                m241n(cVar, InterfaceC25760f.c.ERROR);
            }
        } catch (Exception e10) {
            e10.getMessage();
            m241n(this.f326j, InterfaceC25760f.c.ERROR);
        }
    }

    @Override // p992z8.InterfaceC25760f
    /* JADX INFO: renamed from: i */
    public final C7847c mo235i() {
        return this.f327k;
    }

    @Override // p992z8.InterfaceC25760f
    /* JADX INFO: renamed from: id */
    public final String mo236id() {
        return this.f320c;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo237j(File file, String str);

    /* JADX INFO: renamed from: k */
    public final String m238k() {
        return this.f323f + File.separator + this.f322e;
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
    /* JADX INFO: renamed from: l */
    public final boolean m239l(C0176E<AbstractC19577F> c0176e) throws Exception {
        long j10;
        FileOutputStream fileOutputStream;
        C25758d c25758d;
        C1909b c1909b;
        C25755a c25755a;
        File file;
        long jCurrentTimeMillis;
        File file2;
        byte[] bArr;
        long length;
        long j11;
        InputStream inputStreamM25980a;
        EnumC12368g enumC12368gM25687c = C19383J.m25687c();
        EnumC12368g enumC12368g = EnumC12368g.SDCARD;
        int i10 = 0;
        if (enumC12368gM25687c == enumC12368g && !C23128j.m29427h()) {
            return false;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String strM238k = m238k();
        AbstractC19577F abstractC19577F = c0176e.f600b;
        boolean z10 = c0176e.f599a.f62885d == 206;
        long size = -1;
        InputStream inputStream = null;
        try {
            try {
                if (enumC12368gM25687c == enumC12368g) {
                    try {
                        try {
                            if (!C23128j.m29427h()) {
                                jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                j10 = 0;
                            }
                        } catch (IOException e10) {
                            e = e10;
                            jCurrentTimeMillis2 = jCurrentTimeMillis2;
                            fileOutputStream = null;
                            j10 = 0;
                        }
                        if (size > j10) {
                            if (this.f326j != InterfaceC25760f.c.PAUSED) {
                                throw new Exception("SHOULD NOT BE IN PAUSED STATE");
                            }
                            c25758d = (C25758d) this;
                            c1909b = c25758d.f319b;
                            if (C19383J.m25687c() == EnumC12368g.SDCARD || C23128j.m29427h()) {
                                c25755a = c25758d.f89213y;
                                String str = c25755a.f89200i;
                                if (C19981l.m26521c(c25755a.f89202k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS) || c25755a.f89207p == null) {
                                    file = new File(C2495e.m3980a(c25755a.f89201j, File.separator, c25755a.f89200i));
                                } else {
                                    file = new File(C2495e.m3980a(c25755a.f89201j, File.separator, c25755a.f89207p));
                                }
                                try {
                                    if (!file.exists()) {
                                        throw new SecurityException("ERROR exists() " + c25755a.f89201j + "/" + c25755a.f89200i);
                                    }
                                    if (!file.canRead() && !file.setReadable(true)) {
                                        throw new SecurityException("ERROR setReadable() " + c25755a.f89201j + "/" + c25755a.f89200i);
                                    }
                                    if (!file.canWrite() && !file.setWritable(true)) {
                                        throw new SecurityException("ERROR setWritable() " + c25755a.f89201j + "/" + c25755a.f89200i);
                                    }
                                    C25758d.m32181o(file, c25755a);
                                    c25755a.f89199h = size;
                                    c1909b.setFileSize(size / ((long) 1024));
                                    c1909b.f6244y = file.getAbsolutePath();
                                } catch (Exception e11) {
                                    c25758d.mo237j(file, "Catch Ex:" + e11.getMessage());
                                    throw e11;
                                }
                            }
                            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                            if (jCurrentTimeMillis <= j10) {
                                jCurrentTimeMillis = 1;
                            }
                            long j12 = (size * ((long) 8)) / jCurrentTimeMillis;
                            m238k();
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
                            if (this.f328l.get()) {
                                jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                throw new IOException("PAUSE");
                            }
                            int i11 = inputStreamM25980a != null ? inputStreamM25980a.read(bArr) : -1;
                            if (i11 == -1) {
                                fileOutputStream.flush();
                                size = z10 ? fileOutputStream.getChannel().size() : j13;
                                if (inputStreamM25980a != null) {
                                    inputStreamM25980a.close();
                                }
                                fileOutputStream.close();
                                jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                break;
                            }
                            fileOutputStream.write(bArr, i10, i11);
                            jCurrentTimeMillis2 = jCurrentTimeMillis2;
                            j13 += (long) i11;
                            try {
                                m240m(j13 + length, j11);
                                jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                i10 = 0;
                            } catch (IOException e12) {
                                e = e12;
                            }
                            e = e12;
                        } catch (IOException e13) {
                            e = e13;
                            jCurrentTimeMillis2 = jCurrentTimeMillis2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStream = inputStreamM25980a;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        throw th;
                    }
                    inputStream = inputStreamM25980a;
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
            } catch (IOException e14) {
                e = e14;
                jCurrentTimeMillis2 = jCurrentTimeMillis2;
                fileOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
            }
            file2 = new File(strM238k);
            bArr = new byte[4096];
            long jMo392b = abstractC19577F != null ? abstractC19577F.mo392b() : 0L;
            length = file2.length();
            if (length > 0) {
                jMo392b += length;
            }
            j10 = 0;
            j11 = jMo392b;
            if (abstractC19577F != null) {
                try {
                    inputStreamM25980a = abstractC19577F.m25980a();
                } catch (IOException e15) {
                    e = e15;
                    fileOutputStream = null;
                }
            } else {
                inputStreamM25980a = null;
            }
        } catch (IOException e16) {
            e = e16;
            j10 = 0;
        }
        if (size > j10) {
            if (this.f326j != InterfaceC25760f.c.PAUSED) {
                throw new Exception("SHOULD NOT BE IN PAUSED STATE");
            }
            c25758d = (C25758d) this;
            c1909b = c25758d.f319b;
            if (C19383J.m25687c() == EnumC12368g.SDCARD) {
                c25755a = c25758d.f89213y;
                String str2 = c25755a.f89200i;
                if (C19981l.m26521c(c25755a.f89202k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS)) {
                    file = new File(C2495e.m3980a(c25755a.f89201j, File.separator, c25755a.f89200i));
                } else {
                    file = new File(C2495e.m3980a(c25755a.f89201j, File.separator, c25755a.f89200i));
                }
                if (!file.exists()) {
                    throw new SecurityException("ERROR exists() " + c25755a.f89201j + "/" + c25755a.f89200i);
                }
                if (!file.canRead()) {
                    throw new SecurityException("ERROR setReadable() " + c25755a.f89201j + "/" + c25755a.f89200i);
                }
                if (!file.canWrite()) {
                    throw new SecurityException("ERROR setWritable() " + c25755a.f89201j + "/" + c25755a.f89200i);
                }
                C25758d.m32181o(file, c25755a);
                c25755a.f89199h = size;
                c1909b.setFileSize(size / ((long) 1024));
                c1909b.f6244y = file.getAbsolutePath();
            } else {
                c25755a = c25758d.f89213y;
                String str3 = c25755a.f89200i;
                if (C19981l.m26521c(c25755a.f89202k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS)) {
                    file = new File(C2495e.m3980a(c25755a.f89201j, File.separator, c25755a.f89200i));
                } else {
                    file = new File(C2495e.m3980a(c25755a.f89201j, File.separator, c25755a.f89200i));
                }
                if (!file.exists()) {
                    throw new SecurityException("ERROR exists() " + c25755a.f89201j + "/" + c25755a.f89200i);
                }
                if (!file.canRead()) {
                    throw new SecurityException("ERROR setReadable() " + c25755a.f89201j + "/" + c25755a.f89200i);
                }
                if (!file.canWrite()) {
                    throw new SecurityException("ERROR setWritable() " + c25755a.f89201j + "/" + c25755a.f89200i);
                }
                C25758d.m32181o(file, c25755a);
                c25755a.f89199h = size;
                c1909b.setFileSize(size / ((long) 1024));
                c1909b.f6244y = file.getAbsolutePath();
            }
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            if (jCurrentTimeMillis <= j10) {
                jCurrentTimeMillis = 1;
            }
            long j14 = (size * ((long) 8)) / jCurrentTimeMillis;
            m238k();
        }
        if (size > j10) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final void m240m(long j10, long j11) {
        C25759e c25759e = this.f324g;
        if (c25759e.f89215b) {
            C7847c c7847c = this.f327k;
            if (c7847c.m10291q()) {
                double d10 = (j10 * 100.0d) / j11;
                if (j10 == j11 || d10 > this.f325h + c25759e.f89216c) {
                    this.f325h = d10;
                    c7847c.mo1744c(new InterfaceC25760f.b(this.f320c, this.f319b, j10, j11));
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m241n(InterfaceC25760f.c cVar, InterfaceC25760f.c cVar2) {
        this.f326j = cVar2;
        if (this.f324g.f89214a) {
            C7847c c7847c = this.f327k;
            if (c7847c.m10291q()) {
                c7847c.mo1744c(new InterfaceC25760f.d(this.f320c, this.f319b, cVar, cVar2));
            }
        }
    }

    @Override // p992z8.InterfaceC25760f
    public final void pause() {
        InterfaceC0186d<AbstractC19577F> interfaceC0186d = this.f329x;
        if (interfaceC0186d != null) {
            interfaceC0186d.cancel();
        }
        this.f328l.weakCompareAndSet(false, true);
        InterfaceC0186d<AbstractC19577F> interfaceC0186d2 = this.f329x;
        if (interfaceC0186d2 != null) {
            interfaceC0186d2.mo376L();
        }
        Objects.toString(interfaceC0186d2);
        m241n(this.f326j, InterfaceC25760f.c.PAUSED);
    }

    @Override // p992z8.InterfaceC25760f
    public final void run() {
        C0178G c0178g = C0092c.f330a;
        InterfaceC0186d<AbstractC19577F> interfaceC0186dM243a = C0092c.m243a(this.f321d, null);
        this.f329x = interfaceC0186dM243a;
        if (interfaceC0186dM243a != null) {
            interfaceC0186dM243a.mo378l0(this);
        }
        Objects.toString(this.f329x);
    }

    @Override // p992z8.InterfaceC25760f
    public final InterfaceC25760f.c state() {
        return this.f326j;
    }

    @Override // p992z8.InterfaceC25760f
    public final InterfaceC25760f.e type() {
        return this.f318a;
    }
}
