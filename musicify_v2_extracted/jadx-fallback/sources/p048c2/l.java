package p048c2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends p048c2.m {
    @Override // p048c2.m
    public final void a0(int r6, int r7, int r8, int r9) {
            r5 = this;
            int r0 = r5.f36547B0
            int r1 = r5.f36548C0
            int r2 = r5.f36554x0
            int r3 = r5.f36555y0
            int r0 = r0 + r1
            int r2 = r2 + r3
            int r1 = r5.f36544w0
            r3 = 0
            if (r1 <= 0) goto L21
            c2.e[] r1 = r5.f36543v0
            r1 = r1[r3]
            int r1 = r1.v()
            int r0 = r0 + r1
            c2.e[] r1 = r5.f36543v0
            r1 = r1[r3]
            int r1 = r1.p()
            int r2 = r2 + r1
        L21:
            int r1 = r5.f36436e0
            int r0 = java.lang.Math.max(r1, r0)
            int r1 = r5.f36438f0
            int r1 = java.lang.Math.max(r1, r2)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = 1073741824(0x40000000, float:2.0)
            if (r6 != r4) goto L34
            goto L40
        L34:
            if (r6 != r2) goto L3b
            int r7 = java.lang.Math.min(r0, r7)
            goto L40
        L3b:
            if (r6 != 0) goto L3f
            r7 = r0
            goto L40
        L3f:
            r7 = r3
        L40:
            if (r8 != r4) goto L43
            goto L4f
        L43:
            if (r8 != r2) goto L4a
            int r9 = java.lang.Math.min(r1, r9)
            goto L4f
        L4a:
            if (r8 != 0) goto L4e
            r9 = r1
            goto L4f
        L4e:
            r9 = r3
        L4f:
            r5.f36550E0 = r7
            r5.f36551F0 = r9
            r5.W(r7)
            r5.R(r9)
            int r6 = r5.f36544w0
            if (r6 <= 0) goto L5e
            r3 = 1
        L5e:
            r5.f36549D0 = r3
            return
    }

    @Override // p048c2.e
    public final void f(V1.d r2, boolean r3) {
            r1 = this;
            super.f(r2, r3)
            int r2 = r1.f36544w0
            if (r2 <= 0) goto L29
            c2.e[] r2 = r1.f36543v0
            r3 = 0
            r2 = r2[r3]
            r2.I()
            r0 = 1056964608(0x3f000000, float:0.5)
            r2.f36442h0 = r0
            r2.f36440g0 = r0
            c2.d$a r0 = c2.d.a.LEFT
            r2.i(r0, r1, r0, r3)
            c2.d$a r0 = c2.d.a.RIGHT
            r2.i(r0, r1, r0, r3)
            c2.d$a r0 = c2.d.a.TOP
            r2.i(r0, r1, r0, r3)
            c2.d$a r0 = c2.d.a.BOTTOM
            r2.i(r0, r1, r0, r3)
        L29:
            return
    }
}
