package p386S8;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 S8.d[], still in use, count: 1, list:
  (r0v1 S8.d[]) from 0x002d: INVOKE (r0v1 S8.d[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:46)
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
/* JADX INFO: renamed from: S8.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC5755d {
    Low(1379922824),
    Medium(724506826),
    High(1011340354);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final int value;

    static {
        $ENTRIES = C17167h0.m21477e(enumC5755dArr);
    }

    public EnumC5755d(int i10) {
        super(str, i);
        this.value = i10;
    }

    public static EnumC5755d valueOf(String str) {
        return (EnumC5755d) Enum.valueOf(EnumC5755d.class, str);
    }

    public static EnumC5755d[] values() {
        return (EnumC5755d[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m8304a() {
        return this.value;
    }
}
