package Y1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends Y1.c {
    public static Y1.h s(java.lang.String r3) {
            Y1.h r0 = new Y1.h
            char[] r1 = r3.toCharArray()
            r0.<init>(r1)
            r1 = 0
            r0.f26594b = r1
            int r3 = r3.length()
            int r3 = r3 + (-1)
            long r1 = (long) r3
            r0.r(r1)
            return r0
    }

    @Override // Y1.c
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof Y1.h
            if (r1 == 0) goto L1a
            java.lang.String r1 = r3.f()
            r2 = r4
            Y1.h r2 = (Y1.h) r2
            java.lang.String r2 = r2.f()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L1a
            return r0
        L1a:
            boolean r3 = super.equals(r4)
            return r3
    }
}
