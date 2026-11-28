package p127Fi;

import com.google.android.gms.internal.measurement.C17167h0;
import p041Bj.C0433a;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Fi.d[], still in use, count: 1, list:
  (r0v1 Fi.d[]) from 0x006f: INVOKE (r0v1 Fi.d[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:112)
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
/* JADX INFO: renamed from: Fi.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC1438d {
    FIELD(null),
    FILE(null),
    PROPERTY(null),
    PROPERTY_GETTER("get"),
    PROPERTY_SETTER("set"),
    RECEIVER(null),
    CONSTRUCTOR_PARAMETER("param"),
    SETTER_PARAMETER("setparam"),
    PROPERTY_DELEGATE_FIELD("delegate");

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final String renderName;

    static {
        $ENTRIES = C17167h0.m21477e(enumC1438dArr);
    }

    public EnumC1438d(String str) {
        super(str, i);
        this.renderName = str == null ? C0433a.m819o(name()) : str;
    }

    public static EnumC1438d valueOf(String str) {
        return (EnumC1438d) Enum.valueOf(EnumC1438d.class, str);
    }

    public static EnumC1438d[] values() {
        return (EnumC1438d[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final String m2476a() {
        return this.renderName;
    }
}
