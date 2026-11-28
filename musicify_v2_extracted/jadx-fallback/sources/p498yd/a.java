package p498yd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends p478xd.n {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final java.lang.String f85206V;

    public a(java.lang.String r12, Bd.q r13, Bd.a r14, p303od.g r15) {
            r11 = this;
            hd.p$b r0 = r13.f1270e
            r2 = 0
            if (r0 != 0) goto L7
        L5:
            r8 = r2
            goto L13
        L7:
            hd.p$a r3 = hd.p.a.ALWAYS
            hd.p$a r4 = r0.f59217a
            if (r4 == r3) goto L5
            hd.p$a r3 = hd.p.a.USE_DEFAULTS
            if (r4 == r3) goto L5
            r2 = 1
            goto L5
        L13:
            if (r0 != 0) goto L19
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L17:
            r9 = r0
            goto L2d
        L19:
            hd.p$a r2 = hd.p.a.ALWAYS
            hd.p$a r0 = r0.f59217a
            if (r0 == r2) goto L2b
            hd.p$a r2 = hd.p.a.NON_NULL
            if (r0 == r2) goto L2b
            hd.p$a r2 = hd.p.a.USE_DEFAULTS
            if (r0 != r2) goto L28
            goto L2b
        L28:
            hd.p$a r0 = p478xd.c.f83786U
            goto L17
        L2b:
            r0 = 0
            goto L17
        L2d:
            r5 = 0
            r6 = 0
            ud.E r2 = r13.f1267b
            r7 = 0
            r10 = 0
            r0 = r11
            r1 = r13
            r3 = r14
            r4 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f85206V = r12
            return
    }

    @Override // p478xd.n
    public final java.lang.Object l(p303od.w r1) throws java.lang.Exception {
            r0 = this;
            qd.e$a r1 = r1.f67410d
            java.util.HashMap r1 = r1.f74280b
            java.lang.String r0 = r0.f85206V
            if (r1 == 0) goto L15
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L15
            java.lang.Object r0 = qd.e.a.f74278d
            if (r1 != r0) goto L14
            r0 = 0
            return r0
        L14:
            return r1
        L15:
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            java.lang.Object r0 = r1.get(r0)
            return r0
    }

    @Override // p478xd.n
    public final p478xd.n m() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Should not be called on this type"
            r1.<init>(r0)
            throw r1
    }
}
