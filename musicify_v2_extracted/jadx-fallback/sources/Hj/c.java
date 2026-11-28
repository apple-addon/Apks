package Hj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum c extends java.lang.Enum<Hj.c> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Hj.c[] $VALUES = null;
    public static final Hj.c DAYS = null;
    public static final Hj.c HOURS = null;
    public static final Hj.c MICROSECONDS = null;
    public static final Hj.c MILLISECONDS = null;
    public static final Hj.c MINUTES = null;
    public static final Hj.c NANOSECONDS = null;
    public static final Hj.c SECONDS = null;
    private final java.util.concurrent.TimeUnit timeUnit;

    static {
            Hj.c r0 = new Hj.c
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
            java.lang.String r2 = "NANOSECONDS"
            r3 = 0
            r0.<init>(r2, r3, r1)
            Hj.c.NANOSECONDS = r0
            Hj.c r1 = new Hj.c
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MICROSECONDS
            java.lang.String r3 = "MICROSECONDS"
            r4 = 1
            r1.<init>(r3, r4, r2)
            Hj.c.MICROSECONDS = r1
            Hj.c r2 = new Hj.c
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.lang.String r4 = "MILLISECONDS"
            r5 = 2
            r2.<init>(r4, r5, r3)
            Hj.c.MILLISECONDS = r2
            Hj.c r3 = new Hj.c
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.SECONDS
            java.lang.String r5 = "SECONDS"
            r6 = 3
            r3.<init>(r5, r6, r4)
            Hj.c.SECONDS = r3
            Hj.c r4 = new Hj.c
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MINUTES
            java.lang.String r6 = "MINUTES"
            r7 = 4
            r4.<init>(r6, r7, r5)
            Hj.c.MINUTES = r4
            Hj.c r5 = new Hj.c
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.HOURS
            java.lang.String r7 = "HOURS"
            r8 = 5
            r5.<init>(r7, r8, r6)
            Hj.c.HOURS = r5
            Hj.c r6 = new Hj.c
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.DAYS
            java.lang.String r8 = "DAYS"
            r9 = 6
            r6.<init>(r8, r9, r7)
            Hj.c.DAYS = r6
            Hj.c[] r0 = new Hj.c[]{r0, r1, r2, r3, r4, r5, r6}
            Hj.c.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Hj.c.$ENTRIES = r0
            return
    }

    public c(java.lang.String r1, int r2, java.util.concurrent.TimeUnit r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.timeUnit = r3
            return
    }

    public static Hj.c valueOf(java.lang.String r1) {
            java.lang.Class<Hj.c> r0 = Hj.c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Hj.c r1 = (Hj.c) r1
            return r1
    }

    public static Hj.c[] values() {
            Hj.c[] r0 = Hj.c.$VALUES
            java.lang.Object r0 = r0.clone()
            Hj.c[] r0 = (Hj.c[]) r0
            return r0
    }

    public final java.util.concurrent.TimeUnit a() {
            r0 = this;
            java.util.concurrent.TimeUnit r0 = r0.timeUnit
            return r0
    }
}
