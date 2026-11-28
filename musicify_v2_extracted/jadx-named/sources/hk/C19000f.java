package hk;

import p149Gj.C1732w;

/* JADX INFO: renamed from: hk.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19000f implements CharSequence {

    /* JADX INFO: renamed from: a */
    public final char[] f60910a;

    /* JADX INFO: renamed from: b */
    public int f60911b;

    public C19000f(char[] cArr) {
        this.f60910a = cArr;
        this.f60911b = cArr.length;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f60910a[i10];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f60911b;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i10, int i11) {
        return C1732w.m2976u(this.f60910a, i10, Math.min(i11, this.f60911b));
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        int i10 = this.f60911b;
        return C1732w.m2976u(this.f60910a, 0, Math.min(i10, i10));
    }
}
