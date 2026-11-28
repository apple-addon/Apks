package p456wa;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 wa.b[], still in use, count: 1, list:
  (r0v1 wa.b[]) from 0x001e: INVOKE (r0v1 wa.b[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:31)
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
/* JADX INFO: renamed from: wa.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC6668b {
    DARK("dark"),
    LIGHT("light");

    private static final /* synthetic */ a $ENTRIES;
    private final String value;

    static {
        $ENTRIES = C4609h0.e(enumC6668bArr);
    }

    public EnumC6668b(String str) {
        super(str, i);
        this.value = str;
    }

    public static EnumC6668b valueOf(String str) {
        return (EnumC6668b) Enum.valueOf(EnumC6668b.class, str);
    }

    public static EnumC6668b[] values() {
        return (EnumC6668b[]) $VALUES.clone();
    }

    public final String a() {
        return this.value;
    }
}
