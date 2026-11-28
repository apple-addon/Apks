package H1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final boolean a(p507z1.X r2) {
            z1.D r2 = r2.f86333c
            if (r2 == 0) goto L10
            z1.B r2 = r2.f86240b
            if (r2 == 0) goto L10
            z1.m r0 = new z1.m
            int r2 = r2.f86237b
            r0.<init>(r2)
            goto L11
        L10:
            r0 = 0
        L11:
            r2 = 0
            r1 = 1
            if (r0 != 0) goto L16
            goto L1b
        L16:
            int r0 = r0.f86381a
            if (r0 != r1) goto L1b
            r2 = r1
        L1b:
            r2 = r2 ^ r1
            return r2
    }
}
