package p386S8;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 S8.b[], still in use, count: 1, list:
  (r0v1 S8.b[]) from 0x0020: INVOKE (r0v1 S8.b[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:33)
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
/* JADX INFO: renamed from: S8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC5753b {
    Full(1379922824),
    Basic(1011340354);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final int value;

    static {
        $ENTRIES = C17167h0.m21477e(enumC5753bArr);
    }

    public EnumC5753b(int i10) {
        super(str, i);
        this.value = i10;
    }

    public static EnumC5753b valueOf(String str) {
        return (EnumC5753b) Enum.valueOf(EnumC5753b.class, str);
    }

    public static EnumC5753b[] values() {
        return (EnumC5753b[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m8302a() {
        return this.value;
    }
}
