package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum r extends java.lang.Enum<T4.r> {
    private static final /* synthetic */ T4.r[] $VALUES = null;
    public static final T4.r ITEM_TO_PLACEHOLDER = null;
    public static final T4.r PLACEHOLDER_POSITION_CHANGE = null;
    public static final T4.r PLACEHOLDER_TO_ITEM = null;

    static {
            T4.r r0 = new T4.r
            java.lang.String r1 = "ITEM_TO_PLACEHOLDER"
            r2 = 0
            r0.<init>(r1, r2)
            T4.r.ITEM_TO_PLACEHOLDER = r0
            T4.r r1 = new T4.r
            java.lang.String r2 = "PLACEHOLDER_TO_ITEM"
            r3 = 1
            r1.<init>(r2, r3)
            T4.r.PLACEHOLDER_TO_ITEM = r1
            T4.r r2 = new T4.r
            java.lang.String r3 = "PLACEHOLDER_POSITION_CHANGE"
            r4 = 2
            r2.<init>(r3, r4)
            T4.r.PLACEHOLDER_POSITION_CHANGE = r2
            T4.r[] r0 = new T4.r[]{r0, r1, r2}
            T4.r.$VALUES = r0
            return
    }

    public r() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static T4.r valueOf(java.lang.String r1) {
            java.lang.Class<T4.r> r0 = T4.r.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            T4.r r1 = (T4.r) r1
            return r1
    }

    public static T4.r[] values() {
            T4.r[] r0 = T4.r.$VALUES
            java.lang.Object r0 = r0.clone()
            T4.r[] r0 = (T4.r[]) r0
            return r0
    }
}
