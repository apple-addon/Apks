package G3;

import C3.d0;
import F3.B;
import F3.C;
import F3.y;
import android.net.Uri;
import com.google.android.exoplayer2.upstream.cache.ContentMetadata;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements F3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G3.a f4553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F3.f f4554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f4555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F3.f f4556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4557e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Uri f4561i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public F3.n f4562j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public F3.n f4563k;
    public F3.f l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f4564m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f4565n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f4566o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public h f4567p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4568q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4569r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f4570s;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements F3.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public G3.a f4571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public F3.s.a f4572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public F3.p.a f4573c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4574d;

        @Override // F3.f.a
        public final F3.f createDataSource() {
            F3.p.a aVar = this.f4573c;
            F3.f fVarCreateDataSource = aVar != null ? aVar.createDataSource() : null;
            int i10 = this.f4574d;
            G3.a aVar2 = this.f4571a;
            aVar2.getClass();
            return new c(aVar2, fVarCreateDataSource, this.f4572b.createDataSource(), fVarCreateDataSource != null ? new b(aVar2) : null, i10);
        }
    }

    public c(G3.a aVar, F3.f fVar, F3.f fVar2, b bVar, int i10) {
        this.f4553a = aVar;
        this.f4554b = fVar2;
        this.f4558f = (i10 & 2) != 0;
        this.f4559g = false;
        this.f4560h = false;
        if (fVar != null) {
            this.f4556d = fVar;
            this.f4555c = bVar != null ? new B(fVar, bVar) : null;
        } else {
            this.f4556d = y.f3815a;
            this.f4555c = null;
        }
    }

    @Override // F3.f
    public final void a(C c10) {
        c10.getClass();
        this.f4554b.a(c10);
        this.f4556d.a(c10);
    }

    @Override // F3.f
    public final long b(F3.n nVar) throws IOException {
        long j10;
        G3.a aVar = this.f4553a;
        try {
            String string = nVar.f3766h;
            long j11 = nVar.f3764f;
            Uri uri = nVar.f3759a;
            if (string == null) {
                string = uri.toString();
            }
            F3.n.a aVarA = nVar.a();
            aVarA.f3775h = string;
            F3.n nVarA = aVarA.a();
            this.f4562j = nVarA;
            Uri uri2 = nVarA.f3759a;
            byte[] bArr = aVar.getContentMetadata(string).f4614b.get(ContentMetadata.KEY_REDIRECTED_URI);
            Uri uri3 = null;
            String str = bArr != null ? new String(bArr, StandardCharsets.UTF_8) : null;
            if (str != null) {
                uri3 = Uri.parse(str);
            }
            if (uri3 != null) {
                uri2 = uri3;
            }
            this.f4561i = uri2;
            this.f4565n = j11;
            boolean z10 = this.f4558f;
            long j12 = nVar.f3765g;
            boolean z11 = (z10 && this.f4568q) || (this.f4559g && j12 == -1) || (this.f4560h && uri.toString().contains(".m3u8"));
            this.f4569r = z11;
            if (z11) {
                this.f4566o = -1L;
                j10 = -1;
            } else {
                j10 = -1;
                long jA = k.a(aVar.getContentMetadata(string));
                this.f4566o = jA;
                if (jA != -1) {
                    long j13 = jA - j11;
                    this.f4566o = j13;
                    if (j13 < 0) {
                        throw new F3.k(2008);
                    }
                }
            }
            if (j12 != j10) {
                long j14 = this.f4566o;
                this.f4566o = j14 == j10 ? j12 : Math.min(j14, j12);
            }
            long j15 = this.f4566o;
            if (j15 > 0 || j15 == j10) {
                d(nVarA, false);
            }
            return j12 != j10 ? j12 : this.f4566o;
        } catch (Throwable th2) {
            if (this.l == this.f4554b || (th2 instanceof G3.a.C0053a)) {
                this.f4568q = true;
            }
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() throws IOException {
        G3.a aVar = this.f4553a;
        F3.f fVar = this.l;
        if (fVar == null) {
            return;
        }
        try {
            fVar.close();
        } finally {
            this.f4563k = null;
            this.l = null;
            h hVar = this.f4567p;
            if (hVar != null) {
                aVar.c(hVar);
                this.f4567p = null;
            }
        }
    }

    @Override // F3.f
    public final void close() throws IOException {
        this.f4562j = null;
        this.f4561i = null;
        this.f4565n = 0L;
        try {
            c();
        } catch (Throwable th2) {
            if (this.l == this.f4554b || (th2 instanceof G3.a.C0053a)) {
                this.f4568q = true;
            }
            throw th2;
        }
    }

    public final void d(F3.n nVar, boolean z10) throws IOException {
        s sVarD;
        B b10;
        F3.f fVar;
        long j10;
        F3.n nVarA;
        F3.f fVar2;
        String str = nVar.f3766h;
        int i10 = d0.f1720a;
        if (this.f4569r) {
            sVarD = null;
        } else if (this.f4557e) {
            try {
                sVarD = this.f4553a.d(this.f4565n, str, this.f4566o);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            sVarD = this.f4553a.a(this.f4565n, str, this.f4566o);
        }
        B b11 = this.f4555c;
        F3.f fVar3 = this.f4554b;
        G3.a aVar = this.f4553a;
        F3.f fVar4 = this.f4556d;
        if (sVarD == null) {
            F3.n.a aVarA = nVar.a();
            aVarA.f3773f = this.f4565n;
            aVarA.f3774g = this.f4566o;
            nVarA = aVarA.a();
            b10 = b11;
            fVar = fVar3;
            fVar2 = fVar4;
            j10 = -1;
        } else {
            boolean z11 = sVarD.f4584d;
            long jMin = sVarD.f4583c;
            if (z11) {
                Uri uriFromFile = Uri.fromFile(sVarD.f4585e);
                long j11 = this.f4565n;
                j10 = -1;
                long j12 = sVarD.f4582b;
                long j13 = j11 - j12;
                long jMin2 = jMin - j13;
                b10 = b11;
                fVar = fVar3;
                long j14 = this.f4566o;
                if (j14 != -1) {
                    jMin2 = Math.min(jMin2, j14);
                }
                F3.n.a aVarA2 = nVar.a();
                aVarA2.f3768a = uriFromFile;
                aVarA2.f3769b = j12;
                aVarA2.f3773f = j13;
                aVarA2.f3774g = jMin2;
                nVarA = aVarA2.a();
                fVar2 = fVar;
            } else {
                b10 = b11;
                fVar = fVar3;
                j10 = -1;
                if (jMin == -1) {
                    jMin = this.f4566o;
                } else {
                    long j15 = this.f4566o;
                    if (j15 != -1) {
                        jMin = Math.min(jMin, j15);
                    }
                }
                F3.n.a aVarA3 = nVar.a();
                aVarA3.f3773f = this.f4565n;
                aVarA3.f3774g = jMin;
                nVarA = aVarA3.a();
                if (b10 != null) {
                    fVar2 = b10;
                } else {
                    aVar.c(sVarD);
                    fVar2 = fVar4;
                    sVarD = null;
                }
            }
        }
        this.f4570s = (this.f4569r || fVar2 != fVar4) ? Long.MAX_VALUE : this.f4565n + 102400;
        if (z10) {
            F3.m.y(this.l == fVar4);
            if (fVar2 == fVar4) {
                return;
            }
            try {
                c();
            } catch (Throwable th2) {
                if (!sVarD.f4584d) {
                    aVar.c(sVarD);
                }
                throw th2;
            }
        }
        if (sVarD != null && !sVarD.f4584d) {
            this.f4567p = sVarD;
        }
        this.l = fVar2;
        this.f4563k = nVarA;
        this.f4564m = 0L;
        long jB = fVar2.b(nVarA);
        l lVar = new l();
        if (nVarA.f3765g == j10 && jB != j10) {
            this.f4566o = jB;
            lVar.a(Long.valueOf(this.f4565n + jB), ContentMetadata.KEY_CONTENT_LENGTH);
        }
        if (!(this.l == fVar)) {
            Uri uri = fVar2.getUri();
            this.f4561i = uri;
            Uri uri2 = !nVar.f3759a.equals(uri) ? this.f4561i : null;
            if (uri2 == null) {
                lVar.f4611b.add(ContentMetadata.KEY_REDIRECTED_URI);
                lVar.f4610a.remove(ContentMetadata.KEY_REDIRECTED_URI);
            } else {
                lVar.a(uri2.toString(), ContentMetadata.KEY_REDIRECTED_URI);
            }
        }
        if (this.l == b10) {
            aVar.b(str, lVar);
        }
    }

    @Override // F3.f
    public final Map<String, List<String>> getResponseHeaders() {
        return !(this.l == this.f4554b) ? this.f4556d.getResponseHeaders() : Collections.EMPTY_MAP;
    }

    @Override // F3.f
    public final Uri getUri() {
        return this.f4561i;
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        long j10;
        F3.f fVar = this.f4554b;
        if (i11 == 0) {
            return 0;
        }
        if (this.f4566o == 0) {
            return -1;
        }
        F3.n nVar = this.f4562j;
        nVar.getClass();
        F3.n nVar2 = this.f4563k;
        nVar2.getClass();
        try {
            if (this.f4565n >= this.f4570s) {
                d(nVar, true);
            }
            F3.f fVar2 = this.l;
            fVar2.getClass();
            int i13 = fVar2.read(bArr, i10, i11);
            if (i13 != -1) {
                long j11 = i13;
                this.f4565n += j11;
                this.f4564m += j11;
                long j12 = this.f4566o;
                if (j12 == -1) {
                    return i13;
                }
                this.f4566o = j12 - j11;
                return i13;
            }
            F3.f fVar3 = this.l;
            if (!(fVar3 == fVar)) {
                j10 = -1;
                long j13 = nVar2.f3765g;
                if (j13 != -1) {
                    i12 = i13;
                    if (this.f4564m < j13) {
                    }
                } else {
                    i12 = i13;
                }
                String str = nVar.f3766h;
                int i14 = d0.f1720a;
                this.f4566o = 0L;
                if (!(fVar3 == this.f4555c)) {
                    return i12;
                }
                l lVar = new l();
                lVar.a(Long.valueOf(this.f4565n), ContentMetadata.KEY_CONTENT_LENGTH);
                this.f4553a.b(str, lVar);
                return i12;
            }
            i12 = i13;
            j10 = -1;
            long j14 = this.f4566o;
            if (j14 <= 0 && j14 != j10) {
                return i12;
            }
            c();
            d(nVar, false);
            return read(bArr, i10, i11);
        } catch (Throwable th2) {
            if (this.l == fVar || (th2 instanceof G3.a.C0053a)) {
                this.f4568q = true;
            }
            throw th2;
        }
    }
}
