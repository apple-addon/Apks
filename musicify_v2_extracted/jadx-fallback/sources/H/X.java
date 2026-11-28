package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.c f5707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<O1.l, O1.l> f5708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I.E<O1.l> f5709c;

    public X(I.E r1, O0.c r2, p308oi.l r3) {
            r0 = this;
            r0.<init>()
            r0.f5707a = r2
            r0.f5708b = r3
            r0.f5709c = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof H.X
            if (r1 != 0) goto L9
            goto L2b
        L9:
            H.X r4 = (H.X) r4
            O0.c r1 = r4.f5707a
            O0.c r2 = r3.f5707a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 != 0) goto L16
            goto L2b
        L16:
            oi.l<O1.l, O1.l> r1 = r3.f5708b
            oi.l<O1.l, O1.l> r2 = r4.f5708b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L21
            goto L2b
        L21:
            I.E<O1.l> r3 = r3.f5709c
            I.E<O1.l> r4 = r4.f5709c
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L2d
        L2b:
            r3 = 0
            return r3
        L2d:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            O0.c r0 = r2.f5707a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            oi.l<O1.l, O1.l> r1 = r2.f5708b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            I.E<O1.l> r2 = r2.f5709c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            int r2 = r2 * 31
            r0 = 1
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ChangeSize(alignment="
            r0.<init>(r1)
            O0.c r1 = r2.f5707a
            r0.append(r1)
            java.lang.String r1 = ", size="
            r0.append(r1)
            oi.l<O1.l, O1.l> r1 = r2.f5708b
            r0.append(r1)
            java.lang.String r1 = ", animationSpec="
            r0.append(r1)
            I.E<O1.l> r2 = r2.f5709c
            r0.append(r2)
            java.lang.String r2 = ", clip=true)"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
