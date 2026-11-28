package Ei;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum B extends java.lang.Enum<Ei.B> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Ei.B[] $VALUES = null;
    public static final Ei.B ABSTRACT = null;
    public static final Ei.B.a Companion = null;
    public static final Ei.B FINAL = null;
    public static final Ei.B OPEN = null;
    public static final Ei.B SEALED = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            Ei.B r0 = new Ei.B
            java.lang.String r1 = "FINAL"
            r2 = 0
            r0.<init>(r1, r2)
            Ei.B.FINAL = r0
            Ei.B r1 = new Ei.B
            java.lang.String r2 = "SEALED"
            r3 = 1
            r1.<init>(r2, r3)
            Ei.B.SEALED = r1
            Ei.B r2 = new Ei.B
            java.lang.String r3 = "OPEN"
            r4 = 2
            r2.<init>(r3, r4)
            Ei.B.OPEN = r2
            Ei.B r3 = new Ei.B
            java.lang.String r4 = "ABSTRACT"
            r5 = 3
            r3.<init>(r4, r5)
            Ei.B.ABSTRACT = r3
            Ei.B[] r0 = new Ei.B[]{r0, r1, r2, r3}
            Ei.B.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Ei.B.$ENTRIES = r0
            Ei.B$a r0 = new Ei.B$a
            r0.<init>()
            Ei.B.Companion = r0
            return
    }

    public B() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Ei.B valueOf(java.lang.String r1) {
            java.lang.Class<Ei.B> r0 = Ei.B.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ei.B r1 = (Ei.B) r1
            return r1
    }

    public static Ei.B[] values() {
            Ei.B[] r0 = Ei.B.$VALUES
            java.lang.Object r0 = r0.clone()
            Ei.B[] r0 = (Ei.B[]) r0
            return r0
    }
}
