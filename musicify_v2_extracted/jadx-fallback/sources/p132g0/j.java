package p132g0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements p308oi.s {
    @Override // p308oi.s
    public final java.lang.Object k(java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
            r1 = this;
            e0.g r2 = (p090e0.g) r2
            i0.h r3 = (p172i0.h) r3
            oi.a r4 = (p308oi.a) r4
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r1 = r6.intValue()
            r6 = r1 & 6
            if (r6 != 0) goto L26
            r6 = r1 & 8
            if (r6 != 0) goto L1b
            boolean r6 = r5.O(r2)
            goto L1f
        L1b:
            boolean r6 = r5.C(r2)
        L1f:
            if (r6 == 0) goto L23
            r6 = 4
            goto L24
        L23:
            r6 = 2
        L24:
            r6 = r6 | r1
            goto L27
        L26:
            r6 = r1
        L27:
            r0 = r1 & 48
            if (r0 != 0) goto L40
            r0 = r1 & 64
            if (r0 != 0) goto L34
            boolean r0 = r5.O(r3)
            goto L38
        L34:
            boolean r0 = r5.C(r3)
        L38:
            if (r0 == 0) goto L3d
            r0 = 32
            goto L3f
        L3d:
            r0 = 16
        L3f:
            r6 = r6 | r0
        L40:
            r1 = r1 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L50
            boolean r1 = r5.C(r4)
            if (r1 == 0) goto L4d
            r1 = 256(0x100, float:3.59E-43)
            goto L4f
        L4d:
            r1 = 128(0x80, float:1.8E-43)
        L4f:
            r6 = r6 | r1
        L50:
            r1 = r6 & 1171(0x493, float:1.641E-42)
            r0 = 1170(0x492, float:1.64E-42)
            if (r1 == r0) goto L58
            r1 = 1
            goto L59
        L58:
            r1 = 0
        L59:
            r0 = r6 & 1
            boolean r1 = r5.s(r0, r1)
            if (r1 == 0) goto L67
            r1 = r6 & 1022(0x3fe, float:1.432E-42)
            p132g0.o.c(r2, r3, r4, r5, r1)
            goto L6a
        L67:
            r5.I()
        L6a:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
