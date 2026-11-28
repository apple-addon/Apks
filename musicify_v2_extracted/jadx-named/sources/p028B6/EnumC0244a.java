package p028B6;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 B6.a[], still in use, count: 1, list:
  (r0v1 B6.a[]) from 0x0038: INVOKE (r0v1 B6.a[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:57)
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
/* JADX INFO: renamed from: B6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0244a {
    Undefined(0),
    NotACollaborator(1),
    PendingApproval(2),
    ActiveCollaborator(3),
    Host(4);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final int status;

    static {
        $ENTRIES = C17167h0.m21477e(enumC0244aArr);
    }

    public EnumC0244a(int i10) {
        super(str, i);
        this.status = i10;
    }

    public static EnumC0244a valueOf(String str) {
        return (EnumC0244a) Enum.valueOf(EnumC0244a.class, str);
    }

    public static EnumC0244a[] values() {
        return (EnumC0244a[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m508a() {
        return this.status;
    }
}
