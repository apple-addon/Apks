package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p003a0.g f68934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p003a0.g f68935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p003a0.g f68936c;

    public C0() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public C0(int r3) {
            r2 = this;
            r3 = 4
            float r0 = (float) r3
            a0.g r0 = p003a0.h.a(r0)
            float r3 = (float) r3
            a0.g r3 = p003a0.h.a(r3)
            r1 = 0
            float r1 = (float) r1
            a0.g r1 = p003a0.h.a(r1)
            r2.<init>()
            r2.f68934a = r0
            r2.f68935b = r3
            r2.f68936c = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L2c
        L3:
            boolean r0 = r3 instanceof p331q0.C0
            if (r0 != 0) goto L8
            goto L2a
        L8:
            q0.C0 r3 = (p331q0.C0) r3
            a0.g r0 = r3.f68934a
            a0.g r1 = r2.f68934a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L2a
        L15:
            a0.g r0 = r2.f68935b
            a0.g r1 = r3.f68935b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L2a
        L20:
            a0.g r2 = r2.f68936c
            a0.g r3 = r3.f68936c
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L2c
        L2a:
            r2 = 0
            return r2
        L2c:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            a0.g r0 = r2.f68934a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            a0.g r1 = r2.f68935b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            a0.g r2 = r2.f68936c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Shapes(small="
            r0.<init>(r1)
            a0.g r1 = r2.f68934a
            r0.append(r1)
            java.lang.String r1 = ", medium="
            r0.append(r1)
            a0.g r1 = r2.f68935b
            r0.append(r1)
            java.lang.String r1 = ", large="
            r0.append(r1)
            a0.g r2 = r2.f68936c
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
