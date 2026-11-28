package p178i6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p198j6.h f59575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p198j6.f f59576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m6.c.a f59577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p198j6.c f59578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Boolean f59579e;

    public d(p198j6.h r1, p198j6.f r2, m6.c.a r3, p198j6.c r4, java.lang.Boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f59575a = r1
            r0.f59576b = r2
            r0.f59577c = r3
            r0.f59578d = r4
            r0.f59579e = r5
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p178i6.d
            if (r1 == 0) goto L38
            i6.d r4 = (p178i6.d) r4
            r4.getClass()
            j6.h r1 = r3.f59575a
            j6.h r2 = r4.f59575a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L38
            j6.f r1 = r3.f59576b
            j6.f r2 = r4.f59576b
            if (r1 != r2) goto L38
            m6.c$a r1 = r3.f59577c
            m6.c$a r2 = r4.f59577c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L38
            j6.c r1 = r3.f59578d
            j6.c r2 = r4.f59578d
            if (r1 != r2) goto L38
            java.lang.Boolean r3 = r3.f59579e
            java.lang.Boolean r4 = r4.f59579e
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L38
            return r0
        L38:
            r3 = 0
            return r3
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            j6.h r1 = r3.f59575a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            int r1 = r1 * 31
            j6.f r2 = r3.f59576b
            if (r2 == 0) goto L16
            int r2 = r2.hashCode()
            goto L17
        L16:
            r2 = r0
        L17:
            int r1 = r1 + r2
            r2 = 28629151(0x1b4d89f, float:6.6432393E-38)
            int r1 = r1 * r2
            m6.c$a r2 = r3.f59577c
            if (r2 == 0) goto L25
            int r2 = r2.hashCode()
            goto L26
        L25:
            r2 = r0
        L26:
            int r1 = r1 + r2
            int r1 = r1 * 31
            j6.c r2 = r3.f59578d
            if (r2 == 0) goto L32
            int r2 = r2.hashCode()
            goto L33
        L32:
            r2 = r0
        L33:
            int r1 = r1 + r2
            int r1 = r1 * 961
            java.lang.Boolean r3 = r3.f59579e
            if (r3 == 0) goto L3e
            int r0 = r3.hashCode()
        L3e:
            int r1 = r1 + r0
            r3 = 923521(0xe1781, float:1.294129E-39)
            int r1 = r1 * r3
            return r1
    }
}
