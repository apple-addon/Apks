package p447w1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z {
    public static final p447w1.y a(p291o1.E r9, boolean r10) {
            o1.b0 r0 = r9.f66494i0
            O0.i$c r0 = r0.f66680f
            int r1 = r0.f14370d
            r1 = r1 & 8
            r2 = 0
            if (r1 == 0) goto L65
        Lb:
            if (r0 == 0) goto L65
            int r1 = r0.f14369c
            r1 = r1 & 8
            if (r1 == 0) goto L5c
            r1 = r0
            r3 = r2
        L15:
            if (r1 == 0) goto L5c
            boolean r4 = r1 instanceof p291o1.G0
            if (r4 == 0) goto L1d
            r2 = r1
            goto L65
        L1d:
            int r4 = r1.f14369c
            r4 = r4 & 8
            if (r4 == 0) goto L57
            boolean r4 = r1 instanceof p291o1.AbstractC5575m
            if (r4 == 0) goto L57
            r4 = r1
            o1.m r4 = (p291o1.AbstractC5575m) r4
            O0.i$c r4 = r4.f66782M
            r5 = 0
            r6 = r5
        L2e:
            r7 = 1
            if (r4 == 0) goto L54
            int r8 = r4.f14369c
            r8 = r8 & 8
            if (r8 == 0) goto L51
            int r6 = r6 + 1
            if (r6 != r7) goto L3d
            r1 = r4
            goto L51
        L3d:
            if (r3 != 0) goto L48
            B0.c r3 = new B0.c
            r7 = 16
            O0.i$c[] r7 = new O0.i.c[r7]
            r3.<init>(r5, r7)
        L48:
            if (r1 == 0) goto L4e
            r3.e(r1)
            r1 = r2
        L4e:
            r3.e(r4)
        L51:
            O0.i$c r4 = r4.f14372f
            goto L2e
        L54:
            if (r6 != r7) goto L57
            goto L15
        L57:
            O0.i$c r1 = p291o1.C5571k.b(r3)
            goto L15
        L5c:
            int r1 = r0.f14370d
            r1 = r1 & 8
            if (r1 == 0) goto L65
            O0.i$c r0 = r0.f14372f
            goto Lb
        L65:
            kotlin.jvm.internal.l.d(r2)
            o1.G0 r2 = (p291o1.G0) r2
            O0.i$c r0 = r2.g()
            w1.q r1 = r9.u()
            if (r1 != 0) goto L79
            w1.q r1 = new w1.q
            r1.<init>()
        L79:
            w1.y r2 = new w1.y
            r2.<init>(r0, r10, r9, r1)
            return r2
    }
}
