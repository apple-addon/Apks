package p939wk;

import kotlin.jvm.internal.C19981l;
import p047C3.C0496J;

/* JADX INFO: renamed from: wk.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24726A implements InterfaceC24734I {

    /* JADX INFO: renamed from: a */
    public final InterfaceC24744h f84211a;

    /* JADX INFO: renamed from: b */
    public final C24742f f84212b;

    /* JADX INFO: renamed from: c */
    public C24729D f84213c;

    /* JADX INFO: renamed from: d */
    public int f84214d;

    /* JADX INFO: renamed from: e */
    public boolean f84215e;

    /* JADX INFO: renamed from: f */
    public long f84216f;

    public C24726A(InterfaceC24744h interfaceC24744h) {
        this.f84211a = interfaceC24744h;
        C24742f c24742fMo30734g = interfaceC24744h.mo30734g();
        this.f84212b = c24742fMo30734g;
        C24729D c24729d = c24742fMo30734g.f84258a;
        this.f84213c = c24729d;
        this.f84214d = c24729d != null ? c24729d.f84225b : -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f84215e = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r5.f84225b) goto L15;
     */
    @Override // p939wk.InterfaceC24734I
    /* JADX INFO: renamed from: m0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo395m0(C24742f sink, long j10) {
        C24729D c24729d;
        C19981l.m26525g(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(C0496J.m865b(j10, "byteCount < 0: ").toString());
        }
        if (this.f84215e) {
            throw new IllegalStateException("closed");
        }
        C24729D c24729d2 = this.f84213c;
        C24742f c24742f = this.f84212b;
        if (c24729d2 != null) {
            C24729D c24729d3 = c24742f.f84258a;
            if (c24729d2 == c24729d3) {
                int i10 = this.f84214d;
                C19981l.m26522d(c24729d3);
            }
            throw new IllegalStateException("Peek source is invalid because upstream source was used");
        }
        if (j10 == 0) {
            return 0L;
        }
        if (!this.f84211a.mo30746s(this.f84216f + 1)) {
            return -1L;
        }
        if (this.f84213c == null && (c24729d = c24742f.f84258a) != null) {
            this.f84213c = c24729d;
            this.f84214d = c24729d.f84225b;
        }
        long jMin = Math.min(j10, c24742f.f84259b - this.f84216f);
        this.f84212b.m30792c(sink, this.f84216f, jMin);
        this.f84216f += jMin;
        return jMin;
    }

    @Override // p939wk.InterfaceC24734I
    /* JADX INFO: renamed from: q */
    public final C24735J mo26910q() {
        return this.f84211a.mo26910q();
    }
}
