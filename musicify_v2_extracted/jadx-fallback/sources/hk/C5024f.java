package hk;

/* JADX INFO: renamed from: hk.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5024f implements java.lang.CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f59348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f59349b;

    public C5024f(char[] r1) {
            r0 = this;
            r0.<init>()
            r0.f59348a = r1
            int r1 = r1.length
            r0.f59349b = r1
            return
    }

    @Override // java.lang.CharSequence
    public final char charAt(int r1) {
            r0 = this;
            char[] r0 = r0.f59348a
            char r0 = r0[r1]
            return r0
    }

    @Override // java.lang.CharSequence
    public final int length() {
            r0 = this;
            int r0 = r0.f59349b
            return r0
    }

    @Override // java.lang.CharSequence
    public final java.lang.CharSequence subSequence(int r2, int r3) {
            r1 = this;
            int r0 = r1.f59349b
            int r3 = java.lang.Math.min(r3, r0)
            char[] r1 = r1.f59348a
            java.lang.String r1 = Gj.w.u(r1, r2, r3)
            return r1
    }

    @Override // java.lang.CharSequence
    public final java.lang.String toString() {
            r2 = this;
            int r0 = r2.f59349b
            int r0 = java.lang.Math.min(r0, r0)
            char[] r2 = r2.f59348a
            r1 = 0
            java.lang.String r2 = Gj.w.u(r2, r1, r0)
            return r2
    }
}
