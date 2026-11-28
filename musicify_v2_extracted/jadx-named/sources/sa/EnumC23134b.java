package sa;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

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
/* JADX INFO: renamed from: sa.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC23134b {
    Head(0),
    Last(2),
    Specified(3);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private String afterContentItemId;
    private String beforeContentItemId;
    private final int value;

    static {
        $ENTRIES = C17167h0.m21477e(enumC23134bArr);
    }

    public EnumC23134b() {
        throw null;
    }

    public EnumC23134b(int i10) {
        super(str, i);
        this.value = i10;
        this.beforeContentItemId = null;
        this.afterContentItemId = null;
    }

    public static EnumC23134b valueOf(String str) {
        return (EnumC23134b) Enum.valueOf(EnumC23134b.class, str);
    }

    public static EnumC23134b[] values() {
        return (EnumC23134b[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final String m29434a() {
        return this.afterContentItemId;
    }

    /* JADX INFO: renamed from: e */
    public final String m29435e() {
        return this.beforeContentItemId;
    }

    /* JADX INFO: renamed from: g */
    public final int m29436g() {
        return this.value;
    }

    /* JADX INFO: renamed from: n */
    public final void m29437n(String str) {
        this.afterContentItemId = str;
    }
}
