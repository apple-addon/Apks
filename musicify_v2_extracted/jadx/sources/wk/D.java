package wk;

import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f82380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f82381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f82382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f82383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f82384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public D f82385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public D f82386g;

    public D() {
        this.f82380a = new byte[com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ];
        this.f82384e = true;
        this.f82383d = false;
    }

    public final D a() {
        D d10 = this.f82385f;
        if (d10 == this) {
            d10 = null;
        }
        D d11 = this.f82386g;
        kotlin.jvm.internal.l.d(d11);
        d11.f82385f = this.f82385f;
        D d12 = this.f82385f;
        kotlin.jvm.internal.l.d(d12);
        d12.f82386g = this.f82386g;
        this.f82385f = null;
        this.f82386g = null;
        return d10;
    }

    public final void b(D segment) {
        kotlin.jvm.internal.l.g(segment, "segment");
        segment.f82386g = this;
        segment.f82385f = this.f82385f;
        D d10 = this.f82385f;
        kotlin.jvm.internal.l.d(d10);
        d10.f82386g = segment;
        this.f82385f = segment;
    }

    public final D c() {
        this.f82383d = true;
        return new D(this.f82380a, this.f82381b, this.f82382c, true);
    }

    public final void d(D sink, int i10) {
        kotlin.jvm.internal.l.g(sink, "sink");
        if (!sink.f82384e) {
            throw new IllegalStateException("only owner can write");
        }
        int i11 = sink.f82382c;
        int i12 = i11 + i10;
        byte[] bArr = sink.f82380a;
        if (i12 > 8192) {
            if (sink.f82383d) {
                throw new IllegalArgumentException();
            }
            int i13 = sink.f82381b;
            if (i12 - i13 > 8192) {
                throw new IllegalArgumentException();
            }
            C5335f0.h(0, bArr, i13, bArr, i11);
            sink.f82382c -= sink.f82381b;
            sink.f82381b = 0;
        }
        int i14 = sink.f82382c;
        int i15 = this.f82381b;
        C5335f0.h(i14, this.f82380a, i15, bArr, i15 + i10);
        sink.f82382c += i10;
        this.f82381b += i10;
    }

    public D(byte[] data, int i10, int i11, boolean z10) {
        kotlin.jvm.internal.l.g(data, "data");
        this.f82380a = data;
        this.f82381b = i10;
        this.f82382c = i11;
        this.f82383d = z10;
        this.f82384e = false;
    }
}
