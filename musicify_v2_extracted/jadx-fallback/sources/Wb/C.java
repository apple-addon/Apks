package Wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum C extends java.lang.Enum<Wb.C> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Wb.C[] $VALUES = null;
    public static final Wb.C.a Companion = null;
    public static final Wb.C End = null;
    public static final Wb.C Start = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static Wb.C a(float r2) {
                r0 = 0
                int r1 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r1 <= 0) goto L8
                Wb.C r2 = Wb.C.Start
                return r2
            L8:
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 >= 0) goto Lf
                Wb.C r2 = Wb.C.End
                return r2
            Lf:
                r2 = 0
                return r2
        }
    }

    static {
            Wb.C r0 = new Wb.C
            java.lang.String r1 = "Start"
            r2 = 0
            r0.<init>(r1, r2)
            Wb.C.Start = r0
            Wb.C r1 = new Wb.C
            java.lang.String r2 = "End"
            r3 = 1
            r1.<init>(r2, r3)
            Wb.C.End = r1
            Wb.C[] r0 = new Wb.C[]{r0, r1}
            Wb.C.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Wb.C.$ENTRIES = r0
            Wb.C$a r0 = new Wb.C$a
            r0.<init>()
            Wb.C.Companion = r0
            return
    }

    public C() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Wb.C valueOf(java.lang.String r1) {
            java.lang.Class<Wb.C> r0 = Wb.C.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Wb.C r1 = (Wb.C) r1
            return r1
    }

    public static Wb.C[] values() {
            Wb.C[] r0 = Wb.C.$VALUES
            java.lang.Object r0 = r0.clone()
            Wb.C[] r0 = (Wb.C[]) r0
            return r0
    }
}
