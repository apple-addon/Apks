package p387si;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends p387si.c {
    @Override // p387si.c
    public final int a(int r2) {
            r1 = this;
            java.util.Random r1 = r1.d()
            int r1 = r1.nextInt()
            int r0 = 32 - r2
            int r1 = r1 >>> r0
            int r2 = -r2
            int r2 = r2 >> 31
            r1 = r1 & r2
            return r1
    }

    @Override // p387si.c
    public final int b() {
            r0 = this;
            java.util.Random r0 = r0.d()
            int r0 = r0.nextInt()
            return r0
    }

    public abstract java.util.Random d();

    public final int e(int r1) {
            r0 = this;
            java.util.Random r0 = r0.d()
            int r0 = r0.nextInt(r1)
            return r0
    }
}
