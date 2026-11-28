package p291Ni;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Ni.F[], still in use, count: 1, list:
  (r0v1 Ni.F[]) from 0x002a: INVOKE (r0v1 Ni.F[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:43)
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
/* JADX INFO: renamed from: Ni.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4007F {
    IGNORE("ignore"),
    WARN("warn"),
    STRICT("strict");

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    public static final a Companion = new a();
    private final String description;

    /* JADX INFO: renamed from: Ni.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        $ENTRIES = C17167h0.m21477e(new EnumC4007F[]{r0, r1, r2});
    }

    public EnumC4007F(String str) {
        super(str, i);
        this.description = str;
    }

    public static EnumC4007F valueOf(String str) {
        return (EnumC4007F) Enum.valueOf(EnumC4007F.class, str);
    }

    public static EnumC4007F[] values() {
        return (EnumC4007F[]) $VALUES.clone();
    }

    public final String getDescription() {
        return this.description;
    }
}
