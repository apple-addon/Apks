package Ci;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum c extends java.lang.Enum<Ci.c> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Ci.c[] $VALUES = null;
    public static final Ci.c.a Companion = null;
    public static final Ci.c Function = null;
    public static final Ci.c KFunction = null;
    public static final Ci.c KSuspendFunction = null;
    public static final Ci.c SuspendFunction = null;
    public static final Ci.c UNKNOWN = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            Ci.c r0 = new Ci.c
            java.lang.String r1 = "Function"
            r2 = 0
            r0.<init>(r1, r2)
            Ci.c.Function = r0
            Ci.c r1 = new Ci.c
            java.lang.String r2 = "SuspendFunction"
            r3 = 1
            r1.<init>(r2, r3)
            Ci.c.SuspendFunction = r1
            Ci.c r2 = new Ci.c
            java.lang.String r3 = "KFunction"
            r4 = 2
            r2.<init>(r3, r4)
            Ci.c.KFunction = r2
            Ci.c r3 = new Ci.c
            java.lang.String r4 = "KSuspendFunction"
            r5 = 3
            r3.<init>(r4, r5)
            Ci.c.KSuspendFunction = r3
            Ci.c r4 = new Ci.c
            java.lang.String r5 = "UNKNOWN"
            r6 = 4
            r4.<init>(r5, r6)
            Ci.c.UNKNOWN = r4
            Ci.c[] r0 = new Ci.c[]{r0, r1, r2, r3, r4}
            Ci.c.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Ci.c.$ENTRIES = r0
            Ci.c$a r0 = new Ci.c$a
            r0.<init>()
            Ci.c.Companion = r0
            return
    }

    public c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Ci.c valueOf(java.lang.String r1) {
            java.lang.Class<Ci.c> r0 = Ci.c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ci.c r1 = (Ci.c) r1
            return r1
    }

    public static Ci.c[] values() {
            Ci.c[] r0 = Ci.c.$VALUES
            java.lang.Object r0 = r0.clone()
            Ci.c[] r0 = (Ci.c[]) r0
            return r0
    }
}
