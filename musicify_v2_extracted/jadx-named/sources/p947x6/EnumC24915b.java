package p947x6;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 x6.b[], still in use, count: 1, list:
  (r0v1 x6.b[]) from 0x0036: INVOKE (r0v1 x6.b[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:55)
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
/* JADX INFO: renamed from: x6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC24915b {
    NOT_JOINED("available"),
    PENDING("pending"),
    JOINED("active"),
    UKNOWN("");

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final String status;

    static {
        $ENTRIES = C17167h0.m21477e(enumC24915bArr);
    }

    public EnumC24915b(String str) {
        super(str, i);
        this.status = str;
    }

    public static EnumC24915b valueOf(String str) {
        return (EnumC24915b) Enum.valueOf(EnumC24915b.class, str);
    }

    public static EnumC24915b[] values() {
        return (EnumC24915b[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final String m31104a() {
        return this.status;
    }
}
