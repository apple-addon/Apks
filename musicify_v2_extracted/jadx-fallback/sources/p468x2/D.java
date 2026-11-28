package p468x2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D extends x2.E.b<java.lang.Boolean> {
    @Override // x2.E.b
    public final java.lang.Boolean a(android.view.View r1) {
            r0 = this;
            boolean r0 = x2.E.h.b(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // x2.E.b
    public final void b(android.view.View r1, java.lang.Boolean r2) {
            r0 = this;
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            x2.E.h.d(r1, r0)
            return
    }

    @Override // x2.E.b
    public final boolean d(java.lang.Boolean r2, java.lang.Boolean r3) {
            r1 = this;
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            r1 = 1
            r0 = 0
            if (r2 == 0) goto L10
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L10
            r2 = r1
            goto L11
        L10:
            r2 = r0
        L11:
            if (r3 == 0) goto L1b
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L1b
            r3 = r1
            goto L1c
        L1b:
            r3 = r0
        L1c:
            if (r2 != r3) goto L1f
            r0 = r1
        L1f:
            r1 = r1 ^ r0
            return r1
    }
}
