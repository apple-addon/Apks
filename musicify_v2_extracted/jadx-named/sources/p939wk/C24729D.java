package p939wk;

import com.google.android.exoplayer2.C16311C;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;

/* JADX INFO: renamed from: wk.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24729D {

    /* JADX INFO: renamed from: a */
    public final byte[] f84224a;

    /* JADX INFO: renamed from: b */
    public int f84225b;

    /* JADX INFO: renamed from: c */
    public int f84226c;

    /* JADX INFO: renamed from: d */
    public boolean f84227d;

    /* JADX INFO: renamed from: e */
    public final boolean f84228e;

    /* JADX INFO: renamed from: f */
    public C24729D f84229f;

    /* JADX INFO: renamed from: g */
    public C24729D f84230g;

    public C24729D() {
        this.f84224a = new byte[C16311C.ROLE_FLAG_EASY_TO_READ];
        this.f84228e = true;
        this.f84227d = false;
    }

    /* JADX INFO: renamed from: a */
    public final C24729D m30749a() {
        C24729D c24729d = this.f84229f;
        if (c24729d == this) {
            c24729d = null;
        }
        C24729D c24729d2 = this.f84230g;
        C19981l.m26522d(c24729d2);
        c24729d2.f84229f = this.f84229f;
        C24729D c24729d3 = this.f84229f;
        C19981l.m26522d(c24729d3);
        c24729d3.f84230g = this.f84230g;
        this.f84229f = null;
        this.f84230g = null;
        return c24729d;
    }

    /* JADX INFO: renamed from: b */
    public final void m30750b(C24729D segment) {
        C19981l.m26525g(segment, "segment");
        segment.f84230g = this;
        segment.f84229f = this.f84229f;
        C24729D c24729d = this.f84229f;
        C19981l.m26522d(c24729d);
        c24729d.f84230g = segment;
        this.f84229f = segment;
    }

    /* JADX INFO: renamed from: c */
    public final C24729D m30751c() {
        this.f84227d = true;
        return new C24729D(this.f84224a, this.f84225b, this.f84226c, true);
    }

    /* JADX INFO: renamed from: d */
    public final void m30752d(C24729D sink, int i10) {
        C19981l.m26525g(sink, "sink");
        if (!sink.f84228e) {
            throw new IllegalStateException("only owner can write");
        }
        int i11 = sink.f84226c;
        int i12 = i11 + i10;
        byte[] bArr = sink.f84224a;
        if (i12 > 8192) {
            if (sink.f84227d) {
                throw new IllegalArgumentException();
            }
            int i13 = sink.f84225b;
            if (i12 - i13 > 8192) {
                throw new IllegalArgumentException();
            }
            C20236f0.m26726h(0, bArr, i13, bArr, i11);
            sink.f84226c -= sink.f84225b;
            sink.f84225b = 0;
        }
        int i14 = sink.f84226c;
        int i15 = this.f84225b;
        C20236f0.m26726h(i14, this.f84224a, i15, bArr, i15 + i10);
        sink.f84226c += i10;
        this.f84225b += i10;
    }

    public C24729D(byte[] data, int i10, int i11, boolean z10) {
        C19981l.m26525g(data, "data");
        this.f84224a = data;
        this.f84225b = i10;
        this.f84226c = i11;
        this.f84227d = z10;
        this.f84228e = false;
    }
}
