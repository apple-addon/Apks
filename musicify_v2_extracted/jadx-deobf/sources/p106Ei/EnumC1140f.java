package p106Ei;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Ei.f[], still in use, count: 1, list:
  (r0v1 Ei.f[]) from 0x004d: INVOKE (r0v1 Ei.f[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:78)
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
/* JADX INFO: renamed from: Ei.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC1140f {
    CLASS("class"),
    INTERFACE("interface"),
    ENUM_CLASS("enum class"),
    ENUM_ENTRY(null),
    ANNOTATION_CLASS("annotation class"),
    OBJECT("object");

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final String codeRepresentation;

    static {
        $ENTRIES = C17167h0.m21477e(enumC1140fArr);
    }

    public EnumC1140f(String str) {
        super(str, i);
        this.codeRepresentation = str;
    }

    public static EnumC1140f valueOf(String str) {
        return (EnumC1140f) Enum.valueOf(EnumC1140f.class, str);
    }

    public static EnumC1140f[] values() {
        return (EnumC1140f[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1873a() {
        return this == OBJECT || this == ENUM_ENTRY;
    }
}
