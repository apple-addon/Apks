package p133G3;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.cache.ContentMetadata;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p047C3.C0519d0;
import p112F3.C1240B;
import p112F3.C1253k;
import p112F3.C1255m;
import p112F3.C1256n;
import p112F3.C1258p;
import p112F3.C1261s;
import p112F3.C1267y;
import p112F3.InterfaceC1241C;
import p112F3.InterfaceC1248f;

/* JADX INFO: renamed from: G3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1488c implements InterfaceC1248f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1486a f4573a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1248f f4574b;

    /* JADX INFO: renamed from: c */
    public final C1240B f4575c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1248f f4576d;

    /* JADX INFO: renamed from: e */
    public final boolean f4577e = false;

    /* JADX INFO: renamed from: f */
    public final boolean f4578f;

    /* JADX INFO: renamed from: g */
    public final boolean f4579g;

    /* JADX INFO: renamed from: h */
    public final boolean f4580h;

    /* JADX INFO: renamed from: i */
    public Uri f4581i;

    /* JADX INFO: renamed from: j */
    public C1256n f4582j;

    /* JADX INFO: renamed from: k */
    public C1256n f4583k;

    /* JADX INFO: renamed from: l */
    public InterfaceC1248f f4584l;

    /* JADX INFO: renamed from: m */
    public long f4585m;

    /* JADX INFO: renamed from: n */
    public long f4586n;

    /* JADX INFO: renamed from: o */
    public long f4587o;

    /* JADX INFO: renamed from: p */
    public C1493h f4588p;

    /* JADX INFO: renamed from: q */
    public boolean f4589q;

    /* JADX INFO: renamed from: r */
    public boolean f4590r;

    /* JADX INFO: renamed from: s */
    public long f4591s;

    /* JADX INFO: renamed from: G3.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC1248f.a {

        /* JADX INFO: renamed from: a */
        public InterfaceC1486a f4592a;

        /* JADX INFO: renamed from: b */
        public C1261s.a f4593b;

        /* JADX INFO: renamed from: c */
        public C1258p.a f4594c;

        /* JADX INFO: renamed from: d */
        public int f4595d;

        @Override // p112F3.InterfaceC1248f.a
        public final InterfaceC1248f createDataSource() {
            C1258p.a aVar = this.f4594c;
            InterfaceC1248f interfaceC1248fCreateDataSource = aVar != null ? aVar.createDataSource() : null;
            int i10 = this.f4595d;
            InterfaceC1486a interfaceC1486a = this.f4592a;
            interfaceC1486a.getClass();
            return new C1488c(interfaceC1486a, interfaceC1248fCreateDataSource, this.f4593b.createDataSource(), interfaceC1248fCreateDataSource != null ? new C1487b(interfaceC1486a) : null, i10);
        }
    }

    public C1488c(InterfaceC1486a interfaceC1486a, InterfaceC1248f interfaceC1248f, InterfaceC1248f interfaceC1248f2, C1487b c1487b, int i10) {
        this.f4573a = interfaceC1486a;
        this.f4574b = interfaceC1248f2;
        this.f4578f = (i10 & 2) != 0;
        this.f4579g = false;
        this.f4580h = false;
        if (interfaceC1248f != null) {
            this.f4576d = interfaceC1248f;
            this.f4575c = c1487b != null ? new C1240B(interfaceC1248f, c1487b) : null;
        } else {
            this.f4576d = C1267y.f3827a;
            this.f4575c = null;
        }
    }

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: a */
    public final void mo2165a(InterfaceC1241C interfaceC1241C) {
        interfaceC1241C.getClass();
        this.f4574b.mo2165a(interfaceC1241C);
        this.f4576d.mo2165a(interfaceC1241C);
    }

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: b */
    public final long mo2166b(C1256n c1256n) throws IOException {
        long j10;
        InterfaceC1486a interfaceC1486a = this.f4573a;
        try {
            String string = c1256n.f3777h;
            long j11 = c1256n.f3775f;
            Uri uri = c1256n.f3770a;
            if (string == null) {
                string = uri.toString();
            }
            C1256n.a aVarM2213a = c1256n.m2213a();
            aVarM2213a.f3786h = string;
            C1256n c1256nM2215a = aVarM2213a.m2215a();
            this.f4582j = c1256nM2215a;
            Uri uri2 = c1256nM2215a.f3770a;
            byte[] bArr = interfaceC1486a.getContentMetadata(string).f4635b.get(ContentMetadata.KEY_REDIRECTED_URI);
            Uri uri3 = null;
            String str = bArr != null ? new String(bArr, StandardCharsets.UTF_8) : null;
            if (str != null) {
                uri3 = Uri.parse(str);
            }
            if (uri3 != null) {
                uri2 = uri3;
            }
            this.f4581i = uri2;
            this.f4586n = j11;
            boolean z10 = this.f4578f;
            long j12 = c1256n.f3776g;
            boolean z11 = (z10 && this.f4589q) || (this.f4579g && j12 == -1) || (this.f4580h && uri.toString().contains(".m3u8"));
            this.f4590r = z11;
            if (z11) {
                this.f4587o = -1L;
                j10 = -1;
            } else {
                j10 = -1;
                long jM2578a = InterfaceC1496k.m2578a(interfaceC1486a.getContentMetadata(string));
                this.f4587o = jM2578a;
                if (jM2578a != -1) {
                    long j13 = jM2578a - j11;
                    this.f4587o = j13;
                    if (j13 < 0) {
                        throw new C1253k(2008);
                    }
                }
            }
            if (j12 != j10) {
                long j14 = this.f4587o;
                this.f4587o = j14 == j10 ? j12 : Math.min(j14, j12);
            }
            long j15 = this.f4587o;
            if (j15 > 0 || j15 == j10) {
                m2555d(c1256nM2215a, false);
            }
            return j12 != j10 ? j12 : this.f4587o;
        } catch (Throwable th2) {
            if (this.f4584l == this.f4574b || (th2 instanceof InterfaceC1486a.a)) {
                this.f4589q = true;
            }
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final void m2554c() throws IOException {
        InterfaceC1486a interfaceC1486a = this.f4573a;
        InterfaceC1248f interfaceC1248f = this.f4584l;
        if (interfaceC1248f == null) {
            return;
        }
        try {
            interfaceC1248f.close();
        } finally {
            this.f4583k = null;
            this.f4584l = null;
            C1493h c1493h = this.f4588p;
            if (c1493h != null) {
                interfaceC1486a.mo2546c(c1493h);
                this.f4588p = null;
            }
        }
    }

    @Override // p112F3.InterfaceC1248f
    public final void close() throws IOException {
        this.f4582j = null;
        this.f4581i = null;
        this.f4586n = 0L;
        try {
            m2554c();
        } catch (Throwable th2) {
            if (this.f4584l == this.f4574b || (th2 instanceof InterfaceC1486a.a)) {
                this.f4589q = true;
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2555d(C1256n c1256n, boolean z10) throws IOException {
        C1504s c1504sMo2547d;
        C1240B c1240b;
        InterfaceC1248f interfaceC1248f;
        long j10;
        C1256n c1256nM2215a;
        InterfaceC1248f interfaceC1248f2;
        String str = c1256n.f3777h;
        int i10 = C0519d0.f1713a;
        if (this.f4590r) {
            c1504sMo2547d = null;
        } else if (this.f4577e) {
            try {
                c1504sMo2547d = this.f4573a.mo2547d(this.f4586n, str, this.f4587o);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            c1504sMo2547d = this.f4573a.mo2544a(this.f4586n, str, this.f4587o);
        }
        C1240B c1240b2 = this.f4575c;
        InterfaceC1248f interfaceC1248f3 = this.f4574b;
        InterfaceC1486a interfaceC1486a = this.f4573a;
        InterfaceC1248f interfaceC1248f4 = this.f4576d;
        if (c1504sMo2547d == null) {
            C1256n.a aVarM2213a = c1256n.m2213a();
            aVarM2213a.f3784f = this.f4586n;
            aVarM2213a.f3785g = this.f4587o;
            c1256nM2215a = aVarM2213a.m2215a();
            c1240b = c1240b2;
            interfaceC1248f = interfaceC1248f3;
            interfaceC1248f2 = interfaceC1248f4;
            j10 = -1;
        } else {
            boolean z11 = c1504sMo2547d.f4605d;
            long jMin = c1504sMo2547d.f4604c;
            if (z11) {
                Uri uriFromFile = Uri.fromFile(c1504sMo2547d.f4606e);
                long j11 = this.f4586n;
                j10 = -1;
                long j12 = c1504sMo2547d.f4603b;
                long j13 = j11 - j12;
                long jMin2 = jMin - j13;
                c1240b = c1240b2;
                interfaceC1248f = interfaceC1248f3;
                long j14 = this.f4587o;
                if (j14 != -1) {
                    jMin2 = Math.min(jMin2, j14);
                }
                C1256n.a aVarM2213a2 = c1256n.m2213a();
                aVarM2213a2.f3779a = uriFromFile;
                aVarM2213a2.f3780b = j12;
                aVarM2213a2.f3784f = j13;
                aVarM2213a2.f3785g = jMin2;
                c1256nM2215a = aVarM2213a2.m2215a();
                interfaceC1248f2 = interfaceC1248f;
            } else {
                c1240b = c1240b2;
                interfaceC1248f = interfaceC1248f3;
                j10 = -1;
                if (jMin == -1) {
                    jMin = this.f4587o;
                } else {
                    long j15 = this.f4587o;
                    if (j15 != -1) {
                        jMin = Math.min(jMin, j15);
                    }
                }
                C1256n.a aVarM2213a3 = c1256n.m2213a();
                aVarM2213a3.f3784f = this.f4586n;
                aVarM2213a3.f3785g = jMin;
                c1256nM2215a = aVarM2213a3.m2215a();
                if (c1240b != null) {
                    interfaceC1248f2 = c1240b;
                } else {
                    interfaceC1486a.mo2546c(c1504sMo2547d);
                    interfaceC1248f2 = interfaceC1248f4;
                    c1504sMo2547d = null;
                }
            }
        }
        this.f4591s = (this.f4590r || interfaceC1248f2 != interfaceC1248f4) ? Long.MAX_VALUE : this.f4586n + 102400;
        if (z10) {
            C1255m.m2211y(this.f4584l == interfaceC1248f4);
            if (interfaceC1248f2 == interfaceC1248f4) {
                return;
            }
            try {
                m2554c();
            } catch (Throwable th2) {
                if (!c1504sMo2547d.f4605d) {
                    interfaceC1486a.mo2546c(c1504sMo2547d);
                }
                throw th2;
            }
        }
        if (c1504sMo2547d != null && !c1504sMo2547d.f4605d) {
            this.f4588p = c1504sMo2547d;
        }
        this.f4584l = interfaceC1248f2;
        this.f4583k = c1256nM2215a;
        this.f4585m = 0L;
        long jMo2166b = interfaceC1248f2.mo2166b(c1256nM2215a);
        C1497l c1497l = new C1497l();
        if (c1256nM2215a.f3776g == j10 && jMo2166b != j10) {
            this.f4587o = jMo2166b;
            c1497l.m2579a(Long.valueOf(this.f4586n + jMo2166b), ContentMetadata.KEY_CONTENT_LENGTH);
        }
        if (!(this.f4584l == interfaceC1248f)) {
            Uri uri = interfaceC1248f2.getUri();
            this.f4581i = uri;
            Uri uri2 = !c1256n.f3770a.equals(uri) ? this.f4581i : null;
            if (uri2 == null) {
                c1497l.f4632b.add(ContentMetadata.KEY_REDIRECTED_URI);
                c1497l.f4631a.remove(ContentMetadata.KEY_REDIRECTED_URI);
            } else {
                c1497l.m2579a(uri2.toString(), ContentMetadata.KEY_REDIRECTED_URI);
            }
        }
        if (this.f4584l == c1240b) {
            interfaceC1486a.mo2545b(str, c1497l);
        }
    }

    @Override // p112F3.InterfaceC1248f
    public final Map<String, List<String>> getResponseHeaders() {
        return !(this.f4584l == this.f4574b) ? this.f4576d.getResponseHeaders() : Collections.EMPTY_MAP;
    }

    @Override // p112F3.InterfaceC1248f
    public final Uri getUri() {
        return this.f4581i;
    }

    @Override // p987z3.InterfaceC25734m
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        long j10;
        InterfaceC1248f interfaceC1248f = this.f4574b;
        if (i11 == 0) {
            return 0;
        }
        if (this.f4587o == 0) {
            return -1;
        }
        C1256n c1256n = this.f4582j;
        c1256n.getClass();
        C1256n c1256n2 = this.f4583k;
        c1256n2.getClass();
        try {
            if (this.f4586n >= this.f4591s) {
                m2555d(c1256n, true);
            }
            InterfaceC1248f interfaceC1248f2 = this.f4584l;
            interfaceC1248f2.getClass();
            int i13 = interfaceC1248f2.read(bArr, i10, i11);
            if (i13 != -1) {
                long j11 = i13;
                this.f4586n += j11;
                this.f4585m += j11;
                long j12 = this.f4587o;
                if (j12 == -1) {
                    return i13;
                }
                this.f4587o = j12 - j11;
                return i13;
            }
            InterfaceC1248f interfaceC1248f3 = this.f4584l;
            if (!(interfaceC1248f3 == interfaceC1248f)) {
                j10 = -1;
                long j13 = c1256n2.f3776g;
                if (j13 != -1) {
                    i12 = i13;
                    if (this.f4585m < j13) {
                    }
                } else {
                    i12 = i13;
                }
                String str = c1256n.f3777h;
                int i14 = C0519d0.f1713a;
                this.f4587o = 0L;
                if (!(interfaceC1248f3 == this.f4575c)) {
                    return i12;
                }
                C1497l c1497l = new C1497l();
                c1497l.m2579a(Long.valueOf(this.f4586n), ContentMetadata.KEY_CONTENT_LENGTH);
                this.f4573a.mo2545b(str, c1497l);
                return i12;
            }
            i12 = i13;
            j10 = -1;
            long j14 = this.f4587o;
            if (j14 <= 0 && j14 != j10) {
                return i12;
            }
            m2554c();
            m2555d(c1256n, false);
            return read(bArr, i10, i11);
        } catch (Throwable th2) {
            if (this.f4584l == interfaceC1248f || (th2 instanceof InterfaceC1486a.a)) {
                this.f4589q = true;
            }
            throw th2;
        }
    }
}
