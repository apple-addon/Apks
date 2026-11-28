package p190ij;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends p190ij.r {
    @Override // p190ij.g
    public final p426uj.AbstractC6333z a(Ei.D r1) {
            r0 = this;
            java.lang.String r0 = "module"
            kotlin.jvm.internal.l.g(r1, r0)
            Bi.m r0 = r1.j()
            r0.getClass()
            Bi.p r1 = Bi.p.CHAR
            uj.H r0 = r0.t(r1)
            return r0
    }

    @Override // p190ij.g
    public final java.lang.String toString() {
            r3 = this;
            T r3 = r3.f59905a
            r0 = r3
            java.lang.Character r0 = (java.lang.Character) r0
            char r0 = r0.charValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Character r3 = (java.lang.Character) r3
            char r3 = r3.charValue()
            switch(r3) {
                case 8: goto L49;
                case 9: goto L46;
                case 10: goto L43;
                case 11: goto L16;
                case 12: goto L40;
                case 13: goto L3d;
                default: goto L16;
            }
        L16:
            int r1 = java.lang.Character.getType(r3)
            byte r1 = (byte) r1
            if (r1 == 0) goto L3a
            r2 = 13
            if (r1 == r2) goto L3a
            r2 = 14
            if (r1 == r2) goto L3a
            r2 = 15
            if (r1 == r2) goto L3a
            r2 = 16
            if (r1 == r2) goto L3a
            r2 = 18
            if (r1 == r2) goto L3a
            r2 = 19
            if (r1 == r2) goto L3a
            java.lang.String r3 = java.lang.String.valueOf(r3)
            goto L4b
        L3a:
            java.lang.String r3 = "?"
            goto L4b
        L3d:
            java.lang.String r3 = "\\r"
            goto L4b
        L40:
            java.lang.String r3 = "\\f"
            goto L4b
        L43:
            java.lang.String r3 = "\\n"
            goto L4b
        L46:
            java.lang.String r3 = "\\t"
            goto L4b
        L49:
            java.lang.String r3 = "\\b"
        L4b:
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r3}
            r0 = 2
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r0)
            java.lang.String r0 = "\\u%04X ('%s')"
            java.lang.String r3 = java.lang.String.format(r0, r3)
            return r3
    }
}
