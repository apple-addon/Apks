package p219K6;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 K6.a[], still in use, count: 1, list:
  (r0v1 K6.a[]) from 0x0056: INVOKE (r0v1 K6.a[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:87)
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
/* JADX INFO: renamed from: K6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3240a {
    SESSION(0),
    ANTHEM_NETWORK(1),
    ANTHEM_INIT(2),
    ANTHEM_QUERY(3),
    ANTHEM_QUICK_ACTION_ADD(4),
    ANTHEM_QUICK_ACTION_REFRESH(5),
    ANTHEM_QUICK_ACTION_REORDER(6),
    ANTHEM_QUICK_ACTION_TITLE(7);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final int errorType;

    static {
        $ENTRIES = C17167h0.m21477e(enumC3240aArr);
    }

    public EnumC3240a(int i10) {
        super(str, i);
        this.errorType = i10;
    }

    public static EnumC3240a valueOf(String str) {
        return (EnumC3240a) Enum.valueOf(EnumC3240a.class, str);
    }

    public static EnumC3240a[] values() {
        return (EnumC3240a[]) $VALUES.clone();
    }
}
