package Dg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Dg.j {
    public static Dg.d b(p133g1.c r10) {
            Dg.d$b r3 = new Dg.d$b
            r10 = 8
            r3.<init>(r10)
            Dg.d$a r4 = new Dg.d$a
            r10 = 1
            r0 = 0
            r4.<init>(r10, r0, r0)
            long r0 = java.lang.System.currentTimeMillis()
            r10 = 3600000(0x36ee80, float:5.044674E-39)
            long r5 = (long) r10
            long r1 = r0 + r5
            Dg.d r0 = new Dg.d
            r7 = 4608083138725491507(0x3ff3333333333333, double:1.2)
            r9 = 60
            r5 = 4621819117588971520(0x4024000000000000, double:10.0)
            r0.<init>(r1, r3, r4, r5, r7, r9)
            return r0
    }

    @Override // Dg.j
    public final Dg.d a(p133g1.c r1, org.json.JSONObject r2) {
            r0 = this;
            Dg.d r0 = b(r1)
            return r0
    }
}
