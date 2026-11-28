package fk;

/* JADX INFO: renamed from: fk.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4977u implements p044bk.c<Hj.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fk.C4977u f58356a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.g0 f58357b = null;

    static {
            fk.u r0 = new fk.u
            r0.<init>()
            fk.C4977u.f58356a = r0
            fk.g0 r0 = new fk.g0
            java.lang.String r1 = "kotlin.time.Duration"
            dk.d$i r2 = dk.d.i.f56960a
            r0.<init>(r1, r2)
            fk.C4977u.f58357b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r4) {
            r3 = this;
            java.lang.String r3 = "decoder"
            kotlin.jvm.internal.l.g(r4, r3)
            int r3 = Hj.a.f6551d
            java.lang.String r3 = r4.p0()
            java.lang.String r4 = "value"
            kotlin.jvm.internal.l.g(r3, r4)
            long r3 = Gj.C1149a.d(r3)     // Catch: java.lang.IllegalArgumentException -> L1a
            Hj.a r0 = new Hj.a
            r0.<init>(r3)
            return r0
        L1a:
            r4 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Invalid ISO duration string format: '"
            java.lang.String r2 = "'."
            java.lang.String r3 = F9.j.c(r1, r3, r2)
            r0.<init>(r3, r4)
            throw r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.g0 r0 = fk.C4977u.f58357b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r12, java.lang.Object r13) {
            r11 = this;
            Hj.a r13 = (Hj.a) r13
            long r0 = r13.f6552a
            java.lang.String r11 = "encoder"
            kotlin.jvm.internal.l.g(r12, r11)
            int r11 = Hj.a.f6551d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = 0
            int r11 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r11 >= 0) goto L1b
            r13 = 45
            r2.append(r13)
        L1b:
            java.lang.String r13 = "PT"
            r2.append(r13)
            if (r11 >= 0) goto L27
            long r5 = Hj.a.v(r0)
            goto L28
        L27:
            r5 = r0
        L28:
            Hj.c r11 = Hj.c.HOURS
            long r7 = Hj.a.t(r5, r11)
            int r11 = Hj.a.o(r5)
            r9 = r3
            int r3 = Hj.a.q(r5)
            int r4 = Hj.a.p(r5)
            boolean r13 = Hj.a.r(r0)
            if (r13 == 0) goto L46
            r7 = 9999999999999(0x9184e729fff, double:4.940656458412E-311)
        L46:
            int r13 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r0 = 0
            r1 = 1
            if (r13 == 0) goto L4e
            r13 = r1
            goto L4f
        L4e:
            r13 = r0
        L4f:
            if (r3 != 0) goto L56
            if (r4 == 0) goto L54
            goto L56
        L54:
            r5 = r0
            goto L57
        L56:
            r5 = r1
        L57:
            if (r11 != 0) goto L5d
            if (r5 == 0) goto L5e
            if (r13 == 0) goto L5e
        L5d:
            r0 = r1
        L5e:
            if (r13 == 0) goto L68
            r2.append(r7)
            r1 = 72
            r2.append(r1)
        L68:
            if (r0 == 0) goto L72
            r2.append(r11)
            r11 = 77
            r2.append(r11)
        L72:
            if (r5 != 0) goto L78
            if (r13 != 0) goto L80
            if (r0 != 0) goto L80
        L78:
            java.lang.String r6 = "S"
            r7 = 1
            r5 = 9
            Hj.a.e(r2, r3, r4, r5, r6, r7)
        L80:
            java.lang.String r11 = r2.toString()
            r12.D0(r11)
            return
    }
}
