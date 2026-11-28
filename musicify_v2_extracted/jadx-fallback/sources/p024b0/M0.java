package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M0 {
    public static void a(p507z1.C7015c.b r5, java.lang.String r6) {
            java.lang.String r0 = "�"
            int r1 = r0.length()
            if (r1 <= 0) goto L9
            goto Le
        L9:
            java.lang.String r1 = "alternateText can't be an empty string."
            R.d.a(r1)
        Le:
            z1.c$b$a r1 = new z1.c$b$a
            z1.N r2 = new z1.N
            r2.<init>(r6)
            java.lang.StringBuilder r6 = r5.f86350a
            int r6 = r6.length()
            r3 = 4
            r4 = 0
            r1.<init>(r2, r6, r4, r3)
            java.util.ArrayList r6 = r5.f86351b
            r6.add(r1)
            java.util.ArrayList r2 = r5.f86352c
            r2.add(r1)
            r6.size()
            r5.c(r0)
            r5.e()
            return
    }
}
