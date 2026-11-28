package p271n1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface f extends p291o1.InterfaceC5569j {
    default java.lang.Object K1(p271n1.h r10) {
            r9 = this;
            O0.i$c r0 = r9.g()
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Ld
            java.lang.String r0 = "ModifierLocal accessed from an unattached node"
            p234l1.a.a(r0)
        Ld:
            O0.i$c r0 = r9.g()
            boolean r0 = r0.f14366H
            if (r0 != 0) goto L1a
            java.lang.String r0 = "visitAncestors called on an unattached node"
            p234l1.a.b(r0)
        L1a:
            O0.i$c r0 = r9.g()
            O0.i$c r0 = r0.f14371e
            o1.E r9 = p291o1.C5571k.g(r9)
        L24:
            if (r9 == 0) goto La9
            o1.b0 r1 = r9.f66494i0
            O0.i$c r1 = r1.f66680f
            int r1 = r1.f14370d
            r1 = r1 & 32
            r2 = 0
            if (r1 == 0) goto L98
        L31:
            if (r0 == 0) goto L98
            int r1 = r0.f14369c
            r1 = r1 & 32
            if (r1 == 0) goto L95
            r1 = r0
            r3 = r2
        L3b:
            if (r1 == 0) goto L95
            boolean r4 = r1 instanceof p271n1.f
            if (r4 == 0) goto L56
            n1.f r1 = (p271n1.f) r1
            de.f r4 = r1.e0()
            boolean r4 = r4.H0(r10)
            if (r4 == 0) goto L90
            de.f r9 = r1.e0()
            java.lang.Object r9 = r9.O0(r10)
            return r9
        L56:
            int r4 = r1.f14369c
            r4 = r4 & 32
            if (r4 == 0) goto L90
            boolean r4 = r1 instanceof p291o1.AbstractC5575m
            if (r4 == 0) goto L90
            r4 = r1
            o1.m r4 = (p291o1.AbstractC5575m) r4
            O0.i$c r4 = r4.f66782M
            r5 = 0
            r6 = r5
        L67:
            r7 = 1
            if (r4 == 0) goto L8d
            int r8 = r4.f14369c
            r8 = r8 & 32
            if (r8 == 0) goto L8a
            int r6 = r6 + 1
            if (r6 != r7) goto L76
            r1 = r4
            goto L8a
        L76:
            if (r3 != 0) goto L81
            B0.c r3 = new B0.c
            r7 = 16
            O0.i$c[] r7 = new O0.i.c[r7]
            r3.<init>(r5, r7)
        L81:
            if (r1 == 0) goto L87
            r3.e(r1)
            r1 = r2
        L87:
            r3.e(r4)
        L8a:
            O0.i$c r4 = r4.f14372f
            goto L67
        L8d:
            if (r6 != r7) goto L90
            goto L3b
        L90:
            O0.i$c r1 = p291o1.C5571k.b(r3)
            goto L3b
        L95:
            O0.i$c r0 = r0.f14371e
            goto L31
        L98:
            o1.E r9 = r9.H()
            if (r9 == 0) goto La6
            o1.b0 r0 = r9.f66494i0
            if (r0 == 0) goto La6
            o1.I0 r0 = r0.f66679e
            goto L24
        La6:
            r0 = r2
            goto L24
        La9:
            oi.a<T> r9 = r10.f65660a
            java.lang.Object r9 = r9.invoke()
            return r9
    }

    default p082de.AbstractC4927f e0() {
            r0 = this;
            n1.b r0 = p271n1.b.f65659b
            return r0
    }
}
