package p507z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.L f86319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p507z1.L f86320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p507z1.L f86321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p507z1.L f86322d;

    public S() {
            r2 = this;
            r0 = 15
            r1 = 0
            r2.<init>(r1, r0)
            return
    }

    public /* synthetic */ S(p507z1.L r2, int r3) {
            r1 = this;
            r3 = r3 & 1
            r0 = 0
            if (r3 == 0) goto L6
            r2 = r0
        L6:
            r1.<init>(r2, r0, r0, r0)
            return
    }

    public S(p507z1.L r1, p507z1.L r2, p507z1.L r3, p507z1.L r4) {
            r0 = this;
            r0.<init>()
            r0.f86319a = r1
            r0.f86320b = r2
            r0.f86321c = r3
            r0.f86322d = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L3b
            boolean r2 = r5 instanceof p507z1.S
            if (r2 != 0) goto Lc
            goto L3b
        Lc:
            z1.S r5 = (p507z1.S) r5
            z1.L r2 = r5.f86319a
            z1.L r3 = r4.f86319a
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 != 0) goto L19
            return r1
        L19:
            z1.L r2 = r4.f86320b
            z1.L r3 = r5.f86320b
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L24
            return r1
        L24:
            z1.L r2 = r4.f86321c
            z1.L r3 = r5.f86321c
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            z1.L r4 = r4.f86322d
            z1.L r5 = r5.f86322d
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L3a
            return r1
        L3a:
            return r0
        L3b:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            z1.L r1 = r3.f86319a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            int r1 = r1 * 31
            z1.L r2 = r3.f86320b
            if (r2 == 0) goto L16
            int r2 = r2.hashCode()
            goto L17
        L16:
            r2 = r0
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            z1.L r2 = r3.f86321c
            if (r2 == 0) goto L23
            int r2 = r2.hashCode()
            goto L24
        L23:
            r2 = r0
        L24:
            int r1 = r1 + r2
            int r1 = r1 * 31
            z1.L r3 = r3.f86322d
            if (r3 == 0) goto L2f
            int r0 = r3.hashCode()
        L2f:
            int r1 = r1 + r0
            return r1
    }
}
