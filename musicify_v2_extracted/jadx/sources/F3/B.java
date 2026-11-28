package F3;

import C3.d0;
import android.net.Uri;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f3708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G3.b f3709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f3711d;

    public B(f fVar, G3.b bVar) {
        this.f3708a = fVar;
        bVar.getClass();
        this.f3709b = bVar;
    }

    @Override // F3.f
    public final void a(C c10) {
        c10.getClass();
        this.f3708a.a(c10);
    }

    @Override // F3.f
    public final long b(n nVar) throws IOException {
        long jB = this.f3708a.b(nVar);
        this.f3711d = jB;
        if (jB == 0) {
            return 0L;
        }
        if (nVar.f3765g == -1 && jB != -1) {
            nVar = nVar.b(0L, jB);
        }
        this.f3710c = true;
        G3.b bVar = this.f3709b;
        bVar.getClass();
        nVar.f3766h.getClass();
        long j10 = nVar.f3765g;
        int i10 = nVar.f3767i;
        if (j10 == -1 && (i10 & 2) == 2) {
            bVar.f4546d = null;
        } else {
            bVar.f4546d = nVar;
            bVar.f4547e = (i10 & 4) == 4 ? bVar.f4544b : Long.MAX_VALUE;
            bVar.f4551i = 0L;
            try {
                bVar.c(nVar);
            } catch (IOException e10) {
                throw new G3.b.a(e10);
            }
        }
        return this.f3711d;
    }

    @Override // F3.f
    public final void close() throws IOException {
        G3.b bVar = this.f3709b;
        try {
            this.f3708a.close();
        } finally {
            if (this.f3710c) {
                this.f3710c = false;
                bVar.a();
            }
        }
    }

    @Override // F3.f
    public final Map<String, List<String>> getResponseHeaders() {
        return this.f3708a.getResponseHeaders();
    }

    @Override // F3.f
    public final Uri getUri() {
        return this.f3708a.getUri();
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f3711d == 0) {
            return -1;
        }
        int i12 = this.f3708a.read(bArr, i10, i11);
        if (i12 > 0) {
            G3.b bVar = this.f3709b;
            n nVar = bVar.f4546d;
            if (nVar != null) {
                int i13 = 0;
                while (i13 < i12) {
                    try {
                        if (bVar.f4550h == bVar.f4547e) {
                            bVar.b();
                            bVar.c(nVar);
                        }
                        int iMin = (int) Math.min(i12 - i13, bVar.f4547e - bVar.f4550h);
                        OutputStream outputStream = bVar.f4549g;
                        int i14 = d0.f1720a;
                        outputStream.write(bArr, i10 + i13, iMin);
                        i13 += iMin;
                        long j10 = iMin;
                        bVar.f4550h += j10;
                        bVar.f4551i += j10;
                    } catch (IOException e10) {
                        throw new G3.b.a(e10);
                    }
                }
            }
            long j11 = this.f3711d;
            if (j11 != -1) {
                this.f3711d = j11 - ((long) i12);
            }
        }
        return i12;
    }
}
