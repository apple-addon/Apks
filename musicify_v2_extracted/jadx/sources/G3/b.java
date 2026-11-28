package G3;

import C3.d0;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G3.a f4543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public F3.n f4546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f4547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public File f4548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public OutputStream f4549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4551i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p f4552j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends G3.a.C0053a {
    }

    public b(G3.a aVar) {
        aVar.getClass();
        this.f4543a = aVar;
        this.f4544b = CacheDataSink.DEFAULT_FRAGMENT_SIZE;
        this.f4545c = CacheDataSink.DEFAULT_BUFFER_SIZE;
    }

    public final void a() throws a {
        if (this.f4546d == null) {
            return;
        }
        try {
            b();
        } catch (IOException e10) {
            throw new a(e10);
        }
    }

    public final void b() throws IOException {
        OutputStream outputStream = this.f4549g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            d0.h(this.f4549g);
            this.f4549g = null;
            File file = this.f4548f;
            this.f4548f = null;
            this.f4543a.commitFile(file, this.f4550h);
        } catch (Throwable th2) {
            d0.h(this.f4549g);
            this.f4549g = null;
            File file2 = this.f4548f;
            this.f4548f = null;
            file2.delete();
            throw th2;
        }
    }

    public final void c(F3.n nVar) throws IOException {
        long j10 = nVar.f3765g;
        long jMin = j10 != -1 ? Math.min(j10 - this.f4551i, this.f4547e) : -1L;
        int i10 = d0.f1720a;
        this.f4548f = this.f4543a.startFile(nVar.f3766h, nVar.f3764f + this.f4551i, jMin);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f4548f);
        int i11 = this.f4545c;
        if (i11 > 0) {
            p pVar = this.f4552j;
            if (pVar == null) {
                this.f4552j = new p(fileOutputStream, i11);
            } else {
                pVar.a(fileOutputStream);
            }
            this.f4549g = this.f4552j;
        } else {
            this.f4549g = fileOutputStream;
        }
        this.f4550h = 0L;
    }
}
