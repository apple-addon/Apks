package p024b0;

import E1.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a2 implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f34467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34469c;

    public a2(B b10, int i10, int i11) {
        this.f34467a = b10;
        this.f34468b = i10;
        this.f34469c = i11;
    }

    @Override // E1.B
    public final int a(int i10) {
        int iA = this.f34467a.a(i10);
        if (i10 >= 0 && i10 <= this.f34469c) {
            b2.c(iA, this.f34468b, i10);
        }
        return iA;
    }

    @Override // E1.B
    public final int b(int i10) {
        int iB = this.f34467a.b(i10);
        if (i10 >= 0 && i10 <= this.f34468b) {
            b2.b(iB, this.f34469c, i10);
        }
        return iB;
    }
}
