package p960xj;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 xj.q[], still in use, count: 1, list:
  (r0v1 xj.q[]) from 0x002a: INVOKE (r0v1 xj.q[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:43)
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
/* JADX INFO: renamed from: xj.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC25206q {
    IN("in"),
    OUT("out"),
    INV("");

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final String presentation;

    static {
        $ENTRIES = C17167h0.m21477e(enumC25206qArr);
    }

    public EnumC25206q(String str) {
        super(str, i);
        this.presentation = str;
    }

    public static EnumC25206q valueOf(String str) {
        return (EnumC25206q) Enum.valueOf(EnumC25206q.class, str);
    }

    public static EnumC25206q[] values() {
        return (EnumC25206q[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.presentation;
    }
}
