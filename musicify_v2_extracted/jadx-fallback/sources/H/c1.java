package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.n f5779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I.E<O1.j> f5780b;

    public c1(p308oi.l<? super O1.l, O1.j> r1, I.E<O1.j> r2) {
            r0 = this;
            r0.<init>()
            kotlin.jvm.internal.n r1 = (kotlin.jvm.internal.n) r1
            r0.f5779a = r1
            r0.f5780b = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof H.c1
            if (r0 != 0) goto L8
            goto L1f
        L8:
            H.c1 r3 = (H.c1) r3
            kotlin.jvm.internal.n r0 = r3.f5779a
            kotlin.jvm.internal.n r1 = r2.f5779a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L15
            goto L1f
        L15:
            I.E<O1.j> r2 = r2.f5780b
            I.E<O1.j> r3 = r3.f5780b
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L21
        L1f:
            r2 = 0
            return r2
        L21:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r1 = this;
            kotlin.jvm.internal.n r0 = r1.f5779a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            I.E<O1.j> r1 = r1.f5780b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Slide(slideOffset="
            r0.<init>(r1)
            kotlin.jvm.internal.n r1 = r2.f5779a
            r0.append(r1)
            java.lang.String r1 = ", animationSpec="
            r0.append(r1)
            I.E<O1.j> r2 = r2.f5780b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
