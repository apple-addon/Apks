package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum j extends java.lang.Enum<Yi.j> implements ej.i.a {
    private static final /* synthetic */ Yi.j[] $VALUES = null;
    public static final Yi.j ABSTRACT = null;
    public static final Yi.j FINAL = null;
    public static final Yi.j OPEN = null;
    public static final Yi.j SEALED = null;
    private static ej.i.b<Yi.j> internalValueMap;
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements ej.i.b<Yi.j> {
    }

    static {
            Yi.j r0 = new Yi.j
            java.lang.String r1 = "FINAL"
            r2 = 0
            r0.<init>(r1, r2, r2)
            Yi.j.FINAL = r0
            Yi.j r1 = new Yi.j
            java.lang.String r2 = "OPEN"
            r3 = 1
            r1.<init>(r2, r3, r3)
            Yi.j.OPEN = r1
            Yi.j r2 = new Yi.j
            java.lang.String r3 = "ABSTRACT"
            r4 = 2
            r2.<init>(r3, r4, r4)
            Yi.j.ABSTRACT = r2
            Yi.j r3 = new Yi.j
            java.lang.String r4 = "SEALED"
            r5 = 3
            r3.<init>(r4, r5, r5)
            Yi.j.SEALED = r3
            Yi.j[] r0 = new Yi.j[]{r0, r1, r2, r3}
            Yi.j.$VALUES = r0
            Yi.j$a r0 = new Yi.j$a
            r0.<init>()
            Yi.j.internalValueMap = r0
            return
    }

    public j(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static Yi.j valueOf(java.lang.String r1) {
            java.lang.Class<Yi.j> r0 = Yi.j.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Yi.j r1 = (Yi.j) r1
            return r1
    }

    public static Yi.j[] values() {
            Yi.j[] r0 = Yi.j.$VALUES
            java.lang.Object r0 = r0.clone()
            Yi.j[] r0 = (Yi.j[]) r0
            return r0
    }

    @Override // ej.i.a
    public final int getNumber() {
            r0 = this;
            int r0 = r0.value
            return r0
    }
}
