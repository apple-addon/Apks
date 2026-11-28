package Ni;

import com.google.android.gms.internal.measurement.C4609h0;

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
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F {
    IGNORE("ignore"),
    WARN("warn"),
    STRICT("strict");

    private static final /* synthetic */ p169hi.a $ENTRIES;
    public static final a Companion = new a();
    private final String description;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        $ENTRIES = C4609h0.e(new F[]{r0, r1, r2});
    }

    public F(String str) {
        super(str, i);
        this.description = str;
    }

    public static F valueOf(String str) {
        return (F) Enum.valueOf(F.class, str);
    }

    public static F[] values() {
        return (F[]) $VALUES.clone();
    }

    public final String getDescription() {
        return this.description;
    }
}
