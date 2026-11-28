package p052c6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m extends p052c6.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z5.p f36599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f36600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z5.f f36601c;

    public m(Z5.p r1, java.lang.String r2, Z5.f r3) {
            r0 = this;
            r0.<init>()
            r0.f36599a = r1
            r0.f36600b = r2
            r0.f36601c = r3
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p052c6.m
            if (r1 == 0) goto L25
            c6.m r4 = (p052c6.m) r4
            Z5.p r1 = r4.f36599a
            Z5.p r2 = r3.f36599a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L25
            java.lang.String r1 = r3.f36600b
            java.lang.String r2 = r4.f36600b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L25
            Z5.f r3 = r3.f36601c
            Z5.f r4 = r4.f36601c
            if (r3 != r4) goto L25
            return r0
        L25:
            r3 = 0
            return r3
    }

    public final int hashCode() {
            r2 = this;
            Z5.p r0 = r2.f36599a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r2.f36600b
            if (r1 == 0) goto L11
            int r1 = r1.hashCode()
            goto L12
        L11:
            r1 = 0
        L12:
            int r0 = r0 + r1
            int r0 = r0 * 31
            Z5.f r2 = r2.f36601c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
    }
}
