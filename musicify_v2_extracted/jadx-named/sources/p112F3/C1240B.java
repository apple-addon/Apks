package p112F3;

import android.net.Uri;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import p047C3.C0519d0;
import p133G3.C1487b;

/* JADX INFO: renamed from: F3.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1240B implements InterfaceC1248f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1248f f3718a;

    /* JADX INFO: renamed from: b */
    public final C1487b f3719b;

    /* JADX INFO: renamed from: c */
    public boolean f3720c;

    /* JADX INFO: renamed from: d */
    public long f3721d;

    public C1240B(InterfaceC1248f interfaceC1248f, C1487b c1487b) {
        this.f3718a = interfaceC1248f;
        c1487b.getClass();
        this.f3719b = c1487b;
    }

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: a */
    public final void mo2165a(InterfaceC1241C interfaceC1241C) {
        interfaceC1241C.getClass();
        this.f3718a.mo2165a(interfaceC1241C);
    }

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: b */
    public final long mo2166b(C1256n c1256n) throws IOException {
        long jMo2166b = this.f3718a.mo2166b(c1256n);
        this.f3721d = jMo2166b;
        if (jMo2166b == 0) {
            return 0L;
        }
        if (c1256n.f3776g == -1 && jMo2166b != -1) {
            c1256n = c1256n.m2214b(0L, jMo2166b);
        }
        this.f3720c = true;
        C1487b c1487b = this.f3719b;
        c1487b.getClass();
        c1256n.f3777h.getClass();
        long j10 = c1256n.f3776g;
        int i10 = c1256n.f3778i;
        if (j10 == -1 && (i10 & 2) == 2) {
            c1487b.f4566d = null;
        } else {
            c1487b.f4566d = c1256n;
            c1487b.f4567e = (i10 & 4) == 4 ? c1487b.f4564b : Long.MAX_VALUE;
            c1487b.f4571i = 0L;
            try {
                c1487b.m2553c(c1256n);
            } catch (IOException e10) {
                throw new C1487b.a(e10);
            }
        }
        return this.f3721d;
    }

    @Override // p112F3.InterfaceC1248f
    public final void close() throws IOException {
        C1487b c1487b = this.f3719b;
        try {
            this.f3718a.close();
        } finally {
            if (this.f3720c) {
                this.f3720c = false;
                c1487b.m2551a();
            }
        }
    }

    @Override // p112F3.InterfaceC1248f
    public final Map<String, List<String>> getResponseHeaders() {
        return this.f3718a.getResponseHeaders();
    }

    @Override // p112F3.InterfaceC1248f
    public final Uri getUri() {
        return this.f3718a.getUri();
    }

    @Override // p987z3.InterfaceC25734m
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f3721d == 0) {
            return -1;
        }
        int i12 = this.f3718a.read(bArr, i10, i11);
        if (i12 > 0) {
            C1487b c1487b = this.f3719b;
            C1256n c1256n = c1487b.f4566d;
            if (c1256n != null) {
                int i13 = 0;
                while (i13 < i12) {
                    try {
                        if (c1487b.f4570h == c1487b.f4567e) {
                            c1487b.m2552b();
                            c1487b.m2553c(c1256n);
                        }
                        int iMin = (int) Math.min(i12 - i13, c1487b.f4567e - c1487b.f4570h);
                        OutputStream outputStream = c1487b.f4569g;
                        int i14 = C0519d0.f1713a;
                        outputStream.write(bArr, i10 + i13, iMin);
                        i13 += iMin;
                        long j10 = iMin;
                        c1487b.f4570h += j10;
                        c1487b.f4571i += j10;
                    } catch (IOException e10) {
                        throw new C1487b.a(e10);
                    }
                }
            }
            long j11 = this.f3721d;
            if (j11 != -1) {
                this.f3721d = j11 - ((long) i12);
            }
        }
        return i12;
    }
}
