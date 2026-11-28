package p911v6;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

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
/* JADX INFO: renamed from: v6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC23673d {
    UPDATED_PLAYLIST(0),
    PLAYLIST_EDIT(1),
    REPOSITION(2),
    ML_ITEM_REMOVED(3),
    FULL_PLAYLIST_REMOVED(4),
    DELETE_FILES_FROM_PLAYLIST(5),
    MUTATED_PLAYLIST(6),
    PINS_UPDATED(7);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final int type;
    public static final a Companion = new a();
    private static final EnumC23673d[] allValues = values();

    /* JADX INFO: renamed from: v6.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        $ENTRIES = C17167h0.m21477e(new EnumC23673d[]{r0, r1, r2, r3, r4, r5, r6, r7});
    }

    public EnumC23673d(int i10) {
        super(str, i);
        this.type = i10;
    }

    public static EnumC23673d valueOf(String str) {
        return (EnumC23673d) Enum.valueOf(EnumC23673d.class, str);
    }

    public static EnumC23673d[] values() {
        return (EnumC23673d[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: e */
    public final int m30045e() {
        return this.type;
    }
}
