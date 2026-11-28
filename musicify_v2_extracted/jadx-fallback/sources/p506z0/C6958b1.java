package p506z0;

/* JADX INFO: renamed from: z0.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6958b1 extends p426uj.AbstractC6315g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p426uj.AbstractC6315g f86002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86003b;

    public C6958b1(p426uj.AbstractC6315g r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f86002a = r1
            r0.f86003b = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p506z0.C6958b1
            if (r0 == 0) goto L18
            z0.b1 r3 = (p506z0.C6958b1) r3
            uj.g r0 = r3.f86002a
            uj.g r1 = r2.f86002a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L18
            int r3 = r3.f86003b
            int r2 = r2.f86003b
            if (r3 != r2) goto L18
            r2 = 1
            return r2
        L18:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f86003b
            int r0 = r0 * 31
            uj.g r1 = r1.f86002a
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }
}
