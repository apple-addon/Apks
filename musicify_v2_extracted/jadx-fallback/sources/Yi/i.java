package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum i extends java.lang.Enum<Yi.i> implements ej.i.a {
    private static final /* synthetic */ Yi.i[] $VALUES = null;
    public static final Yi.i DECLARATION = null;
    public static final Yi.i DELEGATION = null;
    public static final Yi.i FAKE_OVERRIDE = null;
    public static final Yi.i SYNTHESIZED = null;
    private static ej.i.b<Yi.i> internalValueMap;
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements ej.i.b<Yi.i> {
    }

    static {
            Yi.i r0 = new Yi.i
            java.lang.String r1 = "DECLARATION"
            r2 = 0
            r0.<init>(r1, r2, r2)
            Yi.i.DECLARATION = r0
            Yi.i r1 = new Yi.i
            java.lang.String r2 = "FAKE_OVERRIDE"
            r3 = 1
            r1.<init>(r2, r3, r3)
            Yi.i.FAKE_OVERRIDE = r1
            Yi.i r2 = new Yi.i
            java.lang.String r3 = "DELEGATION"
            r4 = 2
            r2.<init>(r3, r4, r4)
            Yi.i.DELEGATION = r2
            Yi.i r3 = new Yi.i
            java.lang.String r4 = "SYNTHESIZED"
            r5 = 3
            r3.<init>(r4, r5, r5)
            Yi.i.SYNTHESIZED = r3
            Yi.i[] r0 = new Yi.i[]{r0, r1, r2, r3}
            Yi.i.$VALUES = r0
            Yi.i$a r0 = new Yi.i$a
            r0.<init>()
            Yi.i.internalValueMap = r0
            return
    }

    public i(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static Yi.i valueOf(java.lang.String r1) {
            java.lang.Class<Yi.i> r0 = Yi.i.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Yi.i r1 = (Yi.i) r1
            return r1
    }

    public static Yi.i[] values() {
            Yi.i[] r0 = Yi.i.$VALUES
            java.lang.Object r0 = r0.clone()
            Yi.i[] r0 = (Yi.i[]) r0
            return r0
    }

    @Override // ej.i.a
    public final int getNumber() {
            r0 = this;
            int r0 = r0.value
            return r0
    }
}
