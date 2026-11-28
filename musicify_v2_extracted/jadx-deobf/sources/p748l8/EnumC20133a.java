package p748l8;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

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
/* JADX INFO: renamed from: l8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC20133a {
    CONCERN_TYPE_SHARED_PLAYLIST("PUBLIC_PLAYLIST", "CONCERN_NOT_LISTED"),
    CONCERN_TYPE_PROFILE("SOCIAL_PROFILE", "CONCERN_NOT_LISTED"),
    CONCERN_TYPE_LYRICS("LYRICS", "LYRICS_NOT_LISTED"),
    CONCERN_TYPE_CREDITS("CREDITS", "CONCERN_NOT_LISTED"),
    CONCERN_TYPE_CREDIT_ARTIST("CREDIT_ARTISTS", "CONCERN_NOT_LISTED"),
    CONCERN_TYPE_QUERY_CONTEXT("QUERY_CONTEXT", "CONCERN_NOT_LISTED"),
    CONCERN_TYPE_PLAYLIST_EDIT("PLAYLIST-EDIT", "CONCERN_NOT_LISTED");

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final String concernActionItemType;
    private final String freeFormTextId;

    static {
        $ENTRIES = C17167h0.m21477e(enumC20133aArr);
    }

    public EnumC20133a(String str, String str2) {
        super(str, i);
        this.concernActionItemType = str;
        this.freeFormTextId = str2;
    }

    public static EnumC20133a valueOf(String str) {
        return (EnumC20133a) Enum.valueOf(EnumC20133a.class, str);
    }

    public static EnumC20133a[] values() {
        return (EnumC20133a[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final String m26667a() {
        return this.concernActionItemType;
    }
}
