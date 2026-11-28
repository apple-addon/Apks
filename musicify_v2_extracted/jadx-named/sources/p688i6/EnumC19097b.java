package p688i6;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 i6.b[], still in use, count: 1, list:
  (r0v1 i6.b[]) from 0x002e: INVOKE (r0v1 i6.b[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:47)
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
/* JADX INFO: renamed from: i6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC19097b {
    ENABLED(true, true),
    READ_ONLY(true, false),
    WRITE_ONLY(false, true),
    DISABLED(false, false);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final boolean readEnabled;
    private final boolean writeEnabled;

    static {
        $ENTRIES = C17167h0.m21477e(enumC19097bArr);
    }

    public EnumC19097b(boolean z10, boolean z11) {
        super(str, i);
        this.readEnabled = z10;
        this.writeEnabled = z11;
    }

    public static EnumC19097b valueOf(String str) {
        return (EnumC19097b) Enum.valueOf(EnumC19097b.class, str);
    }

    public static EnumC19097b[] values() {
        return (EnumC19097b[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m25305a() {
        return this.readEnabled;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m25306e() {
        return this.writeEnabled;
    }
}
