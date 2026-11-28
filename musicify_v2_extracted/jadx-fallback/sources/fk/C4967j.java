package fk;

/* JADX INFO: renamed from: fk.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4967j extends fk.f0<java.lang.Byte, byte[], fk.C4966i> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final fk.C4967j f58324c = null;

    static {
            fk.j r0 = new fk.j
            fk.k r1 = fk.C4968k.f58328a
            r0.<init>(r1)
            fk.C4967j.f58324c = r0
            return
    }

    @Override // fk.AbstractC4955a
    public final int d(java.lang.Object r1) {
            r0 = this;
            byte[] r1 = (byte[]) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length
            return r0
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a r2, int r3, java.lang.Object r4) {
            r1 = this;
            fk.i r4 = (fk.C4966i) r4
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r4, r0)
            fk.e0 r1 = r1.f58313b
            byte r1 = r2.B0(r1, r3)
            fk.d0.c(r4)
            byte[] r2 = r4.f58320a
            int r3 = r4.f58321b
            int r0 = r3 + 1
            r4.f58321b = r0
            r2[r3] = r1
            return
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object g(java.lang.Object r1) {
            r0 = this;
            byte[] r1 = (byte[]) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            fk.i r0 = new fk.i
            r0.<init>()
            r0.f58320a = r1
            int r1 = r1.length
            r0.f58321b = r1
            r1 = 10
            r0.b(r1)
            return r0
    }

    @Override // fk.f0
    public final byte[] j() {
            r0 = this;
            r0 = 0
            byte[] r0 = new byte[r0]
            return r0
    }

    @Override // fk.f0
    public final void k(ek.b r4, byte[] r5, int r6) {
            r3 = this;
            byte[] r5 = (byte[]) r5
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "content"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 0
        Ld:
            if (r0 >= r6) goto L19
            r1 = r5[r0]
            fk.e0 r2 = r3.f58313b
            r4.y0(r2, r0, r1)
            int r0 = r0 + 1
            goto Ld
        L19:
            return
    }
}
