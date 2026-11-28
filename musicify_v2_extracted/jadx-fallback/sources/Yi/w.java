package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum w extends java.lang.Enum<Yi.w> implements ej.i.a {
    private static final /* synthetic */ Yi.w[] $VALUES = null;
    public static final Yi.w INTERNAL = null;
    public static final Yi.w LOCAL = null;
    public static final Yi.w PRIVATE = null;
    public static final Yi.w PRIVATE_TO_THIS = null;
    public static final Yi.w PROTECTED = null;
    public static final Yi.w PUBLIC = null;
    private static ej.i.b<Yi.w> internalValueMap;
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements ej.i.b<Yi.w> {
    }

    static {
            Yi.w r0 = new Yi.w
            java.lang.String r1 = "INTERNAL"
            r2 = 0
            r0.<init>(r1, r2, r2)
            Yi.w.INTERNAL = r0
            Yi.w r1 = new Yi.w
            java.lang.String r2 = "PRIVATE"
            r3 = 1
            r1.<init>(r2, r3, r3)
            Yi.w.PRIVATE = r1
            Yi.w r2 = new Yi.w
            java.lang.String r3 = "PROTECTED"
            r4 = 2
            r2.<init>(r3, r4, r4)
            Yi.w.PROTECTED = r2
            Yi.w r3 = new Yi.w
            java.lang.String r4 = "PUBLIC"
            r5 = 3
            r3.<init>(r4, r5, r5)
            Yi.w.PUBLIC = r3
            Yi.w r4 = new Yi.w
            java.lang.String r5 = "PRIVATE_TO_THIS"
            r6 = 4
            r4.<init>(r5, r6, r6)
            Yi.w.PRIVATE_TO_THIS = r4
            Yi.w r5 = new Yi.w
            java.lang.String r6 = "LOCAL"
            r7 = 5
            r5.<init>(r6, r7, r7)
            Yi.w.LOCAL = r5
            Yi.w[] r0 = new Yi.w[]{r0, r1, r2, r3, r4, r5}
            Yi.w.$VALUES = r0
            Yi.w$a r0 = new Yi.w$a
            r0.<init>()
            Yi.w.internalValueMap = r0
            return
    }

    public w(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static Yi.w valueOf(java.lang.String r1) {
            java.lang.Class<Yi.w> r0 = Yi.w.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Yi.w r1 = (Yi.w) r1
            return r1
    }

    public static Yi.w[] values() {
            Yi.w[] r0 = Yi.w.$VALUES
            java.lang.Object r0 = r0.clone()
            Yi.w[] r0 = (Yi.w[]) r0
            return r0
    }

    @Override // ej.i.a
    public final int getNumber() {
            r0 = this;
            int r0 = r0.value
            return r0
    }
}
