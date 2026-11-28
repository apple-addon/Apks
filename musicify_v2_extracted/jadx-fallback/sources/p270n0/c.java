package p270n0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum c extends java.lang.Enum<p270n0.c> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p270n0.c[] $VALUES = null;
    public static final p270n0.c ClearHistory = null;
    public static final p270n0.c MergeIfPossible = null;
    public static final p270n0.c NeverMerge = null;

    static {
            n0.c r0 = new n0.c
            java.lang.String r1 = "MergeIfPossible"
            r2 = 0
            r0.<init>(r1, r2)
            p270n0.c.MergeIfPossible = r0
            n0.c r1 = new n0.c
            java.lang.String r2 = "ClearHistory"
            r3 = 1
            r1.<init>(r2, r3)
            p270n0.c.ClearHistory = r1
            n0.c r2 = new n0.c
            java.lang.String r3 = "NeverMerge"
            r4 = 2
            r2.<init>(r3, r4)
            p270n0.c.NeverMerge = r2
            n0.c[] r0 = new p270n0.c[]{r0, r1, r2}
            p270n0.c.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p270n0.c.$ENTRIES = r0
            return
    }

    public c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p270n0.c valueOf(java.lang.String r1) {
            java.lang.Class<n0.c> r0 = p270n0.c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            n0.c r1 = (p270n0.c) r1
            return r1
    }

    public static p270n0.c[] values() {
            n0.c[] r0 = p270n0.c.$VALUES
            java.lang.Object r0 = r0.clone()
            n0.c[] r0 = (p270n0.c[]) r0
            return r0
    }
}
