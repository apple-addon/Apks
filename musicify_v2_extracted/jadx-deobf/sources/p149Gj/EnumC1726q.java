package p149Gj;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Gj.q[], still in use, count: 1, list:
  (r0v1 Gj.q[]) from 0x0054: INVOKE (r0v1 Gj.q[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:85)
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
/* JADX INFO: renamed from: Gj.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC1726q {
    IGNORE_CASE(2),
    MULTILINE(8),
    LITERAL(16),
    UNIX_LINES(1),
    COMMENTS(4),
    DOT_MATCHES_ALL(32),
    CANON_EQ(128);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final int mask;
    private final int value;

    static {
        $ENTRIES = C17167h0.m21477e(enumC1726qArr);
    }

    public EnumC1726q() {
        throw null;
    }

    public EnumC1726q(int i10) {
        super(str, i);
        this.value = i10;
        this.mask = i10;
    }

    public static EnumC1726q valueOf(String str) {
        return (EnumC1726q) Enum.valueOf(EnumC1726q.class, str);
    }

    public static EnumC1726q[] values() {
        return (EnumC1726q[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m2951a() {
        return this.value;
    }
}
