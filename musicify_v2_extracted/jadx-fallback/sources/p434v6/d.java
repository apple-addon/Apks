package p434v6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum d extends java.lang.Enum<p434v6.d> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p434v6.d[] $VALUES = null;
    public static final v6.d.a Companion = null;
    public static final p434v6.d DELETE_FILES_FROM_PLAYLIST = null;
    public static final p434v6.d FULL_PLAYLIST_REMOVED = null;
    public static final p434v6.d ML_ITEM_REMOVED = null;
    public static final p434v6.d MUTATED_PLAYLIST = null;
    public static final p434v6.d PINS_UPDATED = null;
    public static final p434v6.d PLAYLIST_EDIT = null;
    public static final p434v6.d REPOSITION = null;
    public static final p434v6.d UPDATED_PLAYLIST = null;
    private static final p434v6.d[] allValues = null;
    private final int type;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            v6.d r0 = new v6.d
            java.lang.String r1 = "UPDATED_PLAYLIST"
            r2 = 0
            r0.<init>(r1, r2, r2)
            p434v6.d.UPDATED_PLAYLIST = r0
            v6.d r1 = new v6.d
            java.lang.String r2 = "PLAYLIST_EDIT"
            r3 = 1
            r1.<init>(r2, r3, r3)
            p434v6.d.PLAYLIST_EDIT = r1
            v6.d r2 = new v6.d
            java.lang.String r3 = "REPOSITION"
            r4 = 2
            r2.<init>(r3, r4, r4)
            p434v6.d.REPOSITION = r2
            v6.d r3 = new v6.d
            java.lang.String r4 = "ML_ITEM_REMOVED"
            r5 = 3
            r3.<init>(r4, r5, r5)
            p434v6.d.ML_ITEM_REMOVED = r3
            v6.d r4 = new v6.d
            java.lang.String r5 = "FULL_PLAYLIST_REMOVED"
            r6 = 4
            r4.<init>(r5, r6, r6)
            p434v6.d.FULL_PLAYLIST_REMOVED = r4
            v6.d r5 = new v6.d
            java.lang.String r6 = "DELETE_FILES_FROM_PLAYLIST"
            r7 = 5
            r5.<init>(r6, r7, r7)
            p434v6.d.DELETE_FILES_FROM_PLAYLIST = r5
            v6.d r6 = new v6.d
            java.lang.String r7 = "MUTATED_PLAYLIST"
            r8 = 6
            r6.<init>(r7, r8, r8)
            p434v6.d.MUTATED_PLAYLIST = r6
            v6.d r7 = new v6.d
            java.lang.String r8 = "PINS_UPDATED"
            r9 = 7
            r7.<init>(r8, r9, r9)
            p434v6.d.PINS_UPDATED = r7
            v6.d[] r0 = new p434v6.d[]{r0, r1, r2, r3, r4, r5, r6, r7}
            p434v6.d.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p434v6.d.$ENTRIES = r0
            v6.d$a r0 = new v6.d$a
            r0.<init>()
            p434v6.d.Companion = r0
            v6.d[] r0 = values()
            p434v6.d.allValues = r0
            return
    }

    public d(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.type = r3
            return
    }

    public static final /* synthetic */ p434v6.d[] a() {
            v6.d[] r0 = p434v6.d.allValues
            return r0
    }

    public static p434v6.d valueOf(java.lang.String r1) {
            java.lang.Class<v6.d> r0 = p434v6.d.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            v6.d r1 = (p434v6.d) r1
            return r1
    }

    public static p434v6.d[] values() {
            v6.d[] r0 = p434v6.d.$VALUES
            java.lang.Object r0 = r0.clone()
            v6.d[] r0 = (p434v6.d[]) r0
            return r0
    }

    public final int e() {
            r0 = this;
            int r0 = r0.type
            return r0
    }
}
