package U1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum B extends java.lang.Enum<U1.B> {
    private static final /* synthetic */ U1.B[] $VALUES = null;
    public static final U1.B BOUNDS = null;
    public static final U1.B NONE = null;

    static {
            U1.B r0 = new U1.B
            java.lang.String r1 = "NONE"
            r2 = 0
            r0.<init>(r1, r2)
            U1.B.NONE = r0
            U1.B r1 = new U1.B
            java.lang.String r2 = "BOUNDS"
            r3 = 1
            r1.<init>(r2, r3)
            U1.B.BOUNDS = r1
            U1.B[] r0 = new U1.B[]{r0, r1}
            U1.B.$VALUES = r0
            return
    }

    public B() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static U1.B valueOf(java.lang.String r1) {
            java.lang.Class<U1.B> r0 = U1.B.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            U1.B r1 = (U1.B) r1
            return r1
    }

    public static U1.B[] values() {
            U1.B[] r0 = U1.B.$VALUES
            java.lang.Object r0 = r0.clone()
            U1.B[] r0 = (U1.B[]) r0
            return r0
    }
}
