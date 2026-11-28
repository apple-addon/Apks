package p109ej;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum y extends java.lang.Enum<p109ej.y> {
    private static final /* synthetic */ p109ej.y[] $VALUES = null;
    public static final p109ej.y BOOLEAN = null;
    public static final p109ej.y BYTE_STRING = null;
    public static final p109ej.y DOUBLE = null;
    public static final p109ej.y ENUM = null;
    public static final p109ej.y FLOAT = null;
    public static final p109ej.y INT = null;
    public static final p109ej.y LONG = null;
    public static final p109ej.y MESSAGE = null;
    public static final p109ej.y STRING = null;
    private final java.lang.Object defaultDefault;

    static {
            ej.y r0 = new ej.y
            r1 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            java.lang.String r3 = "INT"
            r0.<init>(r3, r1, r2)
            p109ej.y.INT = r0
            ej.y r1 = new ej.y
            r2 = 0
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r3 = "LONG"
            r4 = 1
            r1.<init>(r3, r4, r2)
            p109ej.y.LONG = r1
            ej.y r2 = new ej.y
            r3 = 0
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            java.lang.String r4 = "FLOAT"
            r5 = 2
            r2.<init>(r4, r5, r3)
            p109ej.y.FLOAT = r2
            ej.y r3 = new ej.y
            r4 = 0
            java.lang.Double r4 = java.lang.Double.valueOf(r4)
            java.lang.String r5 = "DOUBLE"
            r6 = 3
            r3.<init>(r5, r6, r4)
            p109ej.y.DOUBLE = r3
            ej.y r4 = new ej.y
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            java.lang.String r6 = "BOOLEAN"
            r7 = 4
            r4.<init>(r6, r7, r5)
            p109ej.y.BOOLEAN = r4
            ej.y r5 = new ej.y
            java.lang.String r6 = ""
            java.lang.String r7 = "STRING"
            r8 = 5
            r5.<init>(r7, r8, r6)
            p109ej.y.STRING = r5
            ej.y r6 = new ej.y
            ej.o r7 = p109ej.c.f57350a
            java.lang.String r8 = "BYTE_STRING"
            r9 = 6
            r6.<init>(r8, r9, r7)
            p109ej.y.BYTE_STRING = r6
            ej.y r7 = new ej.y
            java.lang.String r8 = "ENUM"
            r9 = 7
            r10 = 0
            r7.<init>(r8, r9, r10)
            p109ej.y.ENUM = r7
            ej.y r8 = new ej.y
            java.lang.String r9 = "MESSAGE"
            r11 = 8
            r8.<init>(r9, r11, r10)
            p109ej.y.MESSAGE = r8
            ej.y[] r0 = new p109ej.y[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
            p109ej.y.$VALUES = r0
            return
    }

    public y(java.lang.String r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.defaultDefault = r3
            return
    }

    public static p109ej.y valueOf(java.lang.String r1) {
            java.lang.Class<ej.y> r0 = p109ej.y.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            ej.y r1 = (p109ej.y) r1
            return r1
    }

    public static p109ej.y[] values() {
            ej.y[] r0 = p109ej.y.$VALUES
            java.lang.Object r0 = r0.clone()
            ej.y[] r0 = (p109ej.y[]) r0
            return r0
    }
}
