package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum a0 extends java.lang.Enum<hk.a0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ hk.a0[] $VALUES = null;
    public static final hk.a0 LIST = null;
    public static final hk.a0 MAP = null;
    public static final hk.a0 OBJ = null;
    public static final hk.a0 POLY_OBJ = null;
    public final char begin;
    public final char end;

    static {
            hk.a0 r0 = new hk.a0
            java.lang.String r1 = "OBJ"
            r2 = 0
            r3 = 123(0x7b, float:1.72E-43)
            r4 = 125(0x7d, float:1.75E-43)
            r0.<init>(r1, r2, r3, r4)
            hk.a0.OBJ = r0
            hk.a0 r1 = new hk.a0
            java.lang.String r2 = "LIST"
            r5 = 1
            r6 = 91
            r7 = 93
            r1.<init>(r2, r5, r6, r7)
            hk.a0.LIST = r1
            hk.a0 r2 = new hk.a0
            java.lang.String r5 = "MAP"
            r8 = 2
            r2.<init>(r5, r8, r3, r4)
            hk.a0.MAP = r2
            hk.a0 r3 = new hk.a0
            java.lang.String r4 = "POLY_OBJ"
            r5 = 3
            r3.<init>(r4, r5, r6, r7)
            hk.a0.POLY_OBJ = r3
            hk.a0[] r0 = new hk.a0[]{r0, r1, r2, r3}
            hk.a0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            hk.a0.$ENTRIES = r0
            return
    }

    public a0(java.lang.String r1, int r2, char r3, char r4) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.begin = r3
            r0.end = r4
            return
    }

    public static p169hi.a<hk.a0> a() {
            hi.a r0 = hk.a0.$ENTRIES
            return r0
    }

    public static hk.a0 valueOf(java.lang.String r1) {
            java.lang.Class<hk.a0> r0 = hk.a0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            hk.a0 r1 = (hk.a0) r1
            return r1
    }

    public static hk.a0[] values() {
            hk.a0[] r0 = hk.a0.$VALUES
            java.lang.Object r0 = r0.clone()
            hk.a0[] r0 = (hk.a0[]) r0
            return r0
    }
}
