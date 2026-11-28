package hk;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 hk.a0[], still in use, count: 1, list:
  (r0v1 hk.a0[]) from 0x0036: INVOKE (r0v1 hk.a0[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:55)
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
/* JADX INFO: renamed from: hk.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC18994a0 {
    OBJ('{', '}'),
    LIST('[', ']'),
    MAP('{', '}'),
    POLY_OBJ('[', ']');

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    public final char begin;
    public final char end;

    static {
        $ENTRIES = C17167h0.m21477e(enumC18994a0Arr);
    }

    public EnumC18994a0(char c10, char c11) {
        super(str, i);
        this.begin = c10;
        this.end = c11;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC18961a<EnumC18994a0> m25224a() {
        return $ENTRIES;
    }

    public static EnumC18994a0 valueOf(String str) {
        return (EnumC18994a0) Enum.valueOf(EnumC18994a0.class, str);
    }

    public static EnumC18994a0[] values() {
        return (EnumC18994a0[]) $VALUES.clone();
    }
}
