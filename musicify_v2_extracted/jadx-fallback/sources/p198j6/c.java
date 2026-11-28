package p198j6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum c extends java.lang.Enum<p198j6.c> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p198j6.c[] $VALUES = null;
    public static final p198j6.c AUTOMATIC = null;
    public static final p198j6.c EXACT = null;
    public static final p198j6.c INEXACT = null;

    static {
            j6.c r0 = new j6.c
            java.lang.String r1 = "EXACT"
            r2 = 0
            r0.<init>(r1, r2)
            p198j6.c.EXACT = r0
            j6.c r1 = new j6.c
            java.lang.String r2 = "INEXACT"
            r3 = 1
            r1.<init>(r2, r3)
            p198j6.c.INEXACT = r1
            j6.c r2 = new j6.c
            java.lang.String r3 = "AUTOMATIC"
            r4 = 2
            r2.<init>(r3, r4)
            p198j6.c.AUTOMATIC = r2
            j6.c[] r0 = new p198j6.c[]{r0, r1, r2}
            p198j6.c.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p198j6.c.$ENTRIES = r0
            return
    }

    public c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p198j6.c valueOf(java.lang.String r1) {
            java.lang.Class<j6.c> r0 = p198j6.c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            j6.c r1 = (p198j6.c) r1
            return r1
    }

    public static p198j6.c[] values() {
            j6.c[] r0 = p198j6.c.$VALUES
            java.lang.Object r0 = r0.clone()
            j6.c[] r0 = (p198j6.c[]) r0
            return r0
    }
}
