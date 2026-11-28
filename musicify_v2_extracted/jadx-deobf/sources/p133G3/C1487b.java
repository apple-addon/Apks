package p133G3;

import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p047C3.C0519d0;
import p112F3.C1256n;

/* JADX INFO: renamed from: G3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1487b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1486a f4563a;

    /* JADX INFO: renamed from: b */
    public final long f4564b;

    /* JADX INFO: renamed from: c */
    public final int f4565c;

    /* JADX INFO: renamed from: d */
    public C1256n f4566d;

    /* JADX INFO: renamed from: e */
    public long f4567e;

    /* JADX INFO: renamed from: f */
    public File f4568f;

    /* JADX INFO: renamed from: g */
    public OutputStream f4569g;

    /* JADX INFO: renamed from: h */
    public long f4570h;

    /* JADX INFO: renamed from: i */
    public long f4571i;

    /* JADX INFO: renamed from: j */
    public C1501p f4572j;

    /* JADX INFO: renamed from: G3.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InterfaceC1486a.a {
    }

    public C1487b(InterfaceC1486a interfaceC1486a) {
        interfaceC1486a.getClass();
        this.f4563a = interfaceC1486a;
        this.f4564b = CacheDataSink.DEFAULT_FRAGMENT_SIZE;
        this.f4565c = CacheDataSink.DEFAULT_BUFFER_SIZE;
    }

    /* JADX INFO: renamed from: a */
    public final void m2551a() throws a {
        if (this.f4566d == null) {
            return;
        }
        try {
            m2552b();
        } catch (IOException e10) {
            throw new a(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2552b() throws IOException {
        OutputStream outputStream = this.f4569g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            C0519d0.m994h(this.f4569g);
            this.f4569g = null;
            File file = this.f4568f;
            this.f4568f = null;
            this.f4563a.commitFile(file, this.f4570h);
        } catch (Throwable th2) {
            C0519d0.m994h(this.f4569g);
            this.f4569g = null;
            File file2 = this.f4568f;
            this.f4568f = null;
            file2.delete();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2553c(C1256n c1256n) throws IOException {
        long j10 = c1256n.f3776g;
        long jMin = j10 != -1 ? Math.min(j10 - this.f4571i, this.f4567e) : -1L;
        int i10 = C0519d0.f1713a;
        this.f4568f = this.f4563a.startFile(c1256n.f3777h, c1256n.f3775f + this.f4571i, jMin);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f4568f);
        int i11 = this.f4565c;
        if (i11 > 0) {
            C1501p c1501p = this.f4572j;
            if (c1501p == null) {
                this.f4572j = new C1501p(fileOutputStream, i11);
            } else {
                c1501p.m2582a(fileOutputStream);
            }
            this.f4569g = this.f4572j;
        } else {
            this.f4569g = fileOutputStream;
        }
        this.f4570h = 0L;
    }
}
