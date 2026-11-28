package hk;

/* JADX INFO: renamed from: hk.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5035q extends C5033o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f59368c;

    public C5035q(H h3, boolean z10) {
        super(h3);
        this.f59368c = z10;
    }

    @Override // hk.C5033o
    public final void d(byte b10) {
        if (this.f59368c) {
            j(String.valueOf(b10 & 255));
        } else {
            h(String.valueOf(b10 & 255));
        }
    }

    @Override // hk.C5033o
    public final void f(int i10) {
        boolean z10 = this.f59368c;
        String unsignedString = Integer.toUnsignedString(i10);
        if (z10) {
            j(unsignedString);
        } else {
            h(unsignedString);
        }
    }

    @Override // hk.C5033o
    public final void g(long j10) {
        boolean z10 = this.f59368c;
        String unsignedString = Long.toUnsignedString(j10);
        if (z10) {
            j(unsignedString);
        } else {
            h(unsignedString);
        }
    }

    @Override // hk.C5033o
    public final void i(short s10) {
        if (this.f59368c) {
            j(String.valueOf(s10 & 65535));
        } else {
            h(String.valueOf(s10 & 65535));
        }
    }
}
