package Bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum p extends java.lang.Enum<Bi.p> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Bi.p[] $VALUES = null;
    public static final Bi.p BOOLEAN = null;
    public static final Bi.p BYTE = null;
    public static final Bi.p CHAR = null;
    public static final Bi.p.a Companion = null;
    public static final Bi.p DOUBLE = null;
    public static final Bi.p FLOAT = null;
    public static final Bi.p INT = null;
    public static final Bi.p LONG = null;
    public static final java.util.Set<Bi.p> NUMBER_TYPES = null;
    public static final Bi.p SHORT = null;
    private final p020ai.k arrayTypeFqName$delegate;
    private final p087dj.f arrayTypeName;
    private final p020ai.k typeFqName$delegate;
    private final p087dj.f typeName;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            Bi.p r0 = new Bi.p
            java.lang.String r1 = "Boolean"
            java.lang.String r2 = "BOOLEAN"
            r3 = 0
            r0.<init>(r2, r3, r1)
            Bi.p.BOOLEAN = r0
            Bi.p r1 = new Bi.p
            java.lang.String r2 = "Char"
            java.lang.String r3 = "CHAR"
            r4 = 1
            r1.<init>(r3, r4, r2)
            Bi.p.CHAR = r1
            Bi.p r2 = new Bi.p
            java.lang.String r3 = "Byte"
            java.lang.String r4 = "BYTE"
            r5 = 2
            r2.<init>(r4, r5, r3)
            Bi.p.BYTE = r2
            Bi.p r3 = new Bi.p
            java.lang.String r4 = "Short"
            java.lang.String r5 = "SHORT"
            r6 = 3
            r3.<init>(r5, r6, r4)
            Bi.p.SHORT = r3
            Bi.p r4 = new Bi.p
            java.lang.String r5 = "Int"
            java.lang.String r6 = "INT"
            r7 = 4
            r4.<init>(r6, r7, r5)
            Bi.p.INT = r4
            Bi.p r5 = new Bi.p
            java.lang.String r6 = "Float"
            java.lang.String r7 = "FLOAT"
            r8 = 5
            r5.<init>(r7, r8, r6)
            Bi.p.FLOAT = r5
            Bi.p r6 = new Bi.p
            java.lang.String r7 = "Long"
            java.lang.String r8 = "LONG"
            r9 = 6
            r6.<init>(r8, r9, r7)
            Bi.p.LONG = r6
            Bi.p r7 = new Bi.p
            java.lang.String r8 = "Double"
            java.lang.String r9 = "DOUBLE"
            r10 = 7
            r7.<init>(r9, r10, r8)
            Bi.p.DOUBLE = r7
            Bi.p[] r0 = new Bi.p[]{r0, r1, r2, r3, r4, r5, r6, r7}
            Bi.p.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Bi.p.$ENTRIES = r0
            Bi.p$a r0 = new Bi.p$a
            r0.<init>()
            Bi.p.Companion = r0
            r8 = r5
            r9 = r6
            r10 = r7
            r5 = r2
            r6 = r3
            r7 = r4
            r4 = r1
            Bi.p[] r0 = new Bi.p[]{r4, r5, r6, r7, r8, r9, r10}
            java.util.Set r0 = p042bi.n.q0(r0)
            Bi.p.NUMBER_TYPES = r0
            return
    }

    public p(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            dj.f r1 = p087dj.f.o(r3)
            r0.typeName = r1
            java.lang.String r1 = "Array"
            java.lang.String r1 = r3.concat(r1)
            dj.f r1 = p087dj.f.o(r1)
            r0.arrayTypeName = r1
            ai.m r1 = p020ai.m.PUBLICATION
            Bi.n r2 = new Bi.n
            r3 = 0
            r2.<init>(r0, r3)
            ai.k r2 = p020ai.l.a(r1, r2)
            r0.typeFqName$delegate = r2
            Bi.o r2 = new Bi.o
            r2.<init>(r0)
            ai.k r1 = p020ai.l.a(r1, r2)
            r0.arrayTypeFqName$delegate = r1
            return
    }

    public static p087dj.c a(Bi.p r1) {
            dj.c r0 = Bi.s.l
            dj.f r1 = r1.typeName
            dj.c r1 = r0.a(r1)
            return r1
    }

    public static p087dj.c e(Bi.p r1) {
            dj.c r0 = Bi.s.l
            dj.f r1 = r1.arrayTypeName
            dj.c r1 = r0.a(r1)
            return r1
    }

    public static Bi.p valueOf(java.lang.String r1) {
            java.lang.Class<Bi.p> r0 = Bi.p.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Bi.p r1 = (Bi.p) r1
            return r1
    }

    public static Bi.p[] values() {
            Bi.p[] r0 = Bi.p.$VALUES
            java.lang.Object r0 = r0.clone()
            Bi.p[] r0 = (Bi.p[]) r0
            return r0
    }

    public final p087dj.c g() {
            r0 = this;
            ai.k r0 = r0.arrayTypeFqName$delegate
            java.lang.Object r0 = r0.getValue()
            dj.c r0 = (p087dj.c) r0
            return r0
    }

    public final p087dj.f n() {
            r0 = this;
            dj.f r0 = r0.arrayTypeName
            return r0
    }

    public final p087dj.c o() {
            r0 = this;
            ai.k r0 = r0.typeFqName$delegate
            java.lang.Object r0 = r0.getValue()
            dj.c r0 = (p087dj.c) r0
            return r0
    }

    public final p087dj.f p() {
            r0 = this;
            dj.f r0 = r0.typeName
            return r0
    }
}
