package hk;

/* JADX INFO: renamed from: hk.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5024f implements CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f59348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f59349b;

    public C5024f(char[] cArr) {
        this.f59348a = cArr;
        this.f59349b = cArr.length;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f59348a[i10];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f59349b;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i10, int i11) {
        return Gj.w.u(this.f59348a, i10, Math.min(i11, this.f59349b));
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        int i10 = this.f59349b;
        return Gj.w.u(this.f59348a, 0, Math.min(i10, i10));
    }
}
