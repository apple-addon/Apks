package I;

/* JADX INFO: renamed from: I.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1251m {
    public static I.M a(I.A r2, I.EnumC1242h0 r3, int r4) {
            r4 = r4 & 2
            if (r4 == 0) goto L6
            I.h0 r3 = I.EnumC1242h0.Restart
        L6:
            r4 = 0
            long r0 = (long) r4
            I.M r4 = new I.M
            r4.<init>(r2, r3, r0)
            return r4
    }

    public static final <T> I.X<T> b(p308oi.l<? super I.X.b<T>, kotlin.Unit> r2) {
            I.X r0 = new I.X
            I.X$b r1 = new I.X$b
            r1.<init>()
            r2.invoke(r1)
            r0.<init>(r1)
            return r0
    }

    public static final <T> I.Z<T> c(p308oi.l<? super I.Z.a<T>, kotlin.Unit> r2) {
            I.Z r0 = new I.Z
            I.Z$a r1 = new I.Z$a
            r1.<init>()
            r2.invoke(r1)
            r0.<init>(r1)
            return r0
    }

    public static I.C1246j0 d() {
            I.j0 r0 = new I.j0
            r1 = 0
            r0.<init>(r1)
            return r0
    }

    public static I.C1250l0 e(float r1, float r2, java.lang.Object r3, int r4) {
            r0 = r4 & 1
            if (r0 == 0) goto L6
            r1 = 1065353216(0x3f800000, float:1.0)
        L6:
            r0 = r4 & 2
            if (r0 == 0) goto Ld
            r2 = 1153138688(0x44bb8000, float:1500.0)
        Ld:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            r3 = 0
        L12:
            I.l0 r4 = new I.l0
            r4.<init>(r1, r2, r3)
            return r4
    }

    public static I.R0 f(int r1, int r2, I.B r3, int r4) {
            r0 = r4 & 1
            if (r0 == 0) goto L6
            r1 = 300(0x12c, float:4.2E-43)
        L6:
            r0 = r4 & 2
            if (r0 == 0) goto Lb
            r2 = 0
        Lb:
            r4 = r4 & 4
            if (r4 == 0) goto L11
            I.w r3 = I.D.f6594a
        L11:
            I.R0 r4 = new I.R0
            r4.<init>(r1, r2, r3)
            return r4
    }
}
