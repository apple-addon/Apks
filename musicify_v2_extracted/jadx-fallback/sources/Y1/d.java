package Y1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends Y1.b {
    static {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = "ConstraintSets"
            r0.add(r1)
            java.lang.String r1 = "Variables"
            r0.add(r1)
            java.lang.String r1 = "Generate"
            r0.add(r1)
            java.lang.String r1 = "Transitions"
            r0.add(r1)
            java.lang.String r1 = "KeyFrames"
            r0.add(r1)
            java.lang.String r1 = "KeyAttributes"
            r0.add(r1)
            java.lang.String r1 = "KeyPositions"
            r0.add(r1)
            java.lang.String r1 = "KeyCycles"
            r0.add(r1)
            return
    }

    @Override // Y1.b, Y1.c
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r3 instanceof Y1.d
            if (r0 == 0) goto L1b
            r0 = r3
            Y1.d r0 = (Y1.d) r0
            java.lang.String r1 = r2.f()
            java.lang.String r0 = r0.f()
            boolean r0 = java.util.Objects.equals(r1, r0)
            if (r0 != 0) goto L1b
            r2 = 0
            return r2
        L1b:
            boolean r2 = super.equals(r3)
            return r2
    }
}
