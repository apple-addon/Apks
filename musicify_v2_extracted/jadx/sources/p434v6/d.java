package p434v6;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 v6.d[], still in use, count: 1, list:
  (r0v1 v6.d[]) from 0x0056: INVOKE (r0v1 v6.d[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:87)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    UPDATED_PLAYLIST(0),
    PLAYLIST_EDIT(1),
    REPOSITION(2),
    ML_ITEM_REMOVED(3),
    FULL_PLAYLIST_REMOVED(4),
    DELETE_FILES_FROM_PLAYLIST(5),
    MUTATED_PLAYLIST(6),
    PINS_UPDATED(7);

    private static final /* synthetic */ p169hi.a $ENTRIES;
    private final int type;
    public static final a Companion = new a();
    private static final d[] allValues = values();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        $ENTRIES = C4609h0.e(new d[]{r0, r1, r2, r3, r4, r5, r6, r7});
    }

    public d(int i10) {
        super(str, i);
        this.type = i10;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    public final int e() {
        return this.type;
    }
}
