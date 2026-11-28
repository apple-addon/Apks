package p138G8;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 G8.A[], still in use, count: 1, list:
  (r0v1 G8.A[]) from 0x0043: INVOKE (r0v1 G8.A[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:68)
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
/* JADX INFO: renamed from: G8.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC1579A {
    NONE(-1),
    IDLE(0),
    PREPARED(1),
    DOWNLOADING(2),
    DOWNLOADED(3),
    PAUSED(4);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final int state;

    static {
        $ENTRIES = C17167h0.m21477e(enumC1579AArr);
    }

    public EnumC1579A(int i10) {
        super(str, i);
        this.state = i10;
    }

    public static EnumC1579A valueOf(String str) {
        return (EnumC1579A) Enum.valueOf(EnumC1579A.class, str);
    }

    public static EnumC1579A[] values() {
        return (EnumC1579A[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m2674a() {
        return this.state;
    }
}
