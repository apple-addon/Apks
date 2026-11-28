package p222K9;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 K9.a[], still in use, count: 1, list:
  (r0v1 K9.a[]) from 0x004e: INVOKE (r0v1 K9.a[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:79)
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
/* JADX INFO: renamed from: K9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3244a {
    QUERY("query"),
    ADD("add-tracks"),
    REFRESH("refresh-tracks"),
    REORDER("reorder-tracks"),
    TITLE("generate-title"),
    INIT("");

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final String title;

    static {
        $ENTRIES = C17167h0.m21477e(enumC3244aArr);
    }

    public EnumC3244a(String str) {
        super(str, i);
        this.title = str;
    }

    public static EnumC3244a valueOf(String str) {
        return (EnumC3244a) Enum.valueOf(EnumC3244a.class, str);
    }

    public static EnumC3244a[] values() {
        return (EnumC3244a[]) $VALUES.clone();
    }

    public final String getTitle() {
        return this.title;
    }
}
