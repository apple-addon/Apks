package p337q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum l extends java.lang.Enum<p337q7.l> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p337q7.l[] $VALUES = null;
    public static final p337q7.l DESELECT_ALL = null;
    public static final p337q7.l NONE = null;
    public static final p337q7.l SELECT_ALL = null;

    static {
            q7.l r0 = new q7.l
            java.lang.String r1 = "SELECT_ALL"
            r2 = 0
            r0.<init>(r1, r2)
            p337q7.l.SELECT_ALL = r0
            q7.l r1 = new q7.l
            java.lang.String r2 = "DESELECT_ALL"
            r3 = 1
            r1.<init>(r2, r3)
            p337q7.l.DESELECT_ALL = r1
            q7.l r2 = new q7.l
            java.lang.String r3 = "NONE"
            r4 = 2
            r2.<init>(r3, r4)
            p337q7.l.NONE = r2
            q7.l[] r0 = new p337q7.l[]{r0, r1, r2}
            p337q7.l.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p337q7.l.$ENTRIES = r0
            return
    }

    public l() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p337q7.l valueOf(java.lang.String r1) {
            java.lang.Class<q7.l> r0 = p337q7.l.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            q7.l r1 = (p337q7.l) r1
            return r1
    }

    public static p337q7.l[] values() {
            q7.l[] r0 = p337q7.l.$VALUES
            java.lang.Object r0 = r0.clone()
            q7.l[] r0 = (p337q7.l[]) r0
            return r0
    }
}
