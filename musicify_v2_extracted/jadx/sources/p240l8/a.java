package p240l8;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 l8.a[], still in use, count: 1, list:
  (r0v1 l8.a[]) from 0x0061: INVOKE (r0v1 l8.a[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:98)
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
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    CONCERN_TYPE_SHARED_PLAYLIST("PUBLIC_PLAYLIST", "CONCERN_NOT_LISTED"),
    CONCERN_TYPE_PROFILE("SOCIAL_PROFILE", "CONCERN_NOT_LISTED"),
    CONCERN_TYPE_LYRICS("LYRICS", "LYRICS_NOT_LISTED"),
    CONCERN_TYPE_CREDITS("CREDITS", "CONCERN_NOT_LISTED"),
    CONCERN_TYPE_CREDIT_ARTIST("CREDIT_ARTISTS", "CONCERN_NOT_LISTED"),
    CONCERN_TYPE_QUERY_CONTEXT("QUERY_CONTEXT", "CONCERN_NOT_LISTED"),
    CONCERN_TYPE_PLAYLIST_EDIT("PLAYLIST-EDIT", "CONCERN_NOT_LISTED");

    private static final /* synthetic */ p169hi.a $ENTRIES;
    private final String concernActionItemType;
    private final String freeFormTextId;

    static {
        $ENTRIES = C4609h0.e(aVarArr);
    }

    public a(String str, String str2) {
        super(str, i);
        this.concernActionItemType = str;
        this.freeFormTextId = str2;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final String a() {
        return this.concernActionItemType;
    }
}
