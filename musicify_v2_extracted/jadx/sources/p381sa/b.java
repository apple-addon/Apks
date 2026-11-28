package p381sa;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 sa.b[], still in use, count: 1, list:
  (r0v1 sa.b[]) from 0x0025: INVOKE (r0v1 sa.b[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:38)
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
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    Head(0),
    Last(2),
    Specified(3);

    private static final /* synthetic */ a $ENTRIES;
    private String afterContentItemId;
    private String beforeContentItemId;
    private final int value;

    static {
        $ENTRIES = C4609h0.e(bVarArr);
    }

    public b() {
        throw null;
    }

    public b(int i10) {
        super(str, i);
        this.value = i10;
        this.beforeContentItemId = null;
        this.afterContentItemId = null;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public final String a() {
        return this.afterContentItemId;
    }

    public final String e() {
        return this.beforeContentItemId;
    }

    public final int g() {
        return this.value;
    }

    public final void n(String str) {
        this.afterContentItemId = str;
    }
}
