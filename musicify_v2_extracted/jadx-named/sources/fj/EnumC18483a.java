package fj;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 fj.a[], still in use, count: 1, list:
  (r0v1 fj.a[]) from 0x0025: INVOKE (r0v1 fj.a[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:38)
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
/* JADX INFO: renamed from: fj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC18483a {
    NO_ARGUMENTS(3),
    UNLESS_EMPTY(2),
    ALWAYS_PARENTHESIZED(true, true);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final boolean includeAnnotationArguments;
    private final boolean includeEmptyAnnotationArguments;

    static {
        $ENTRIES = C17167h0.m21477e(enumC18483aArr);
    }

    public EnumC18483a(boolean z10, boolean z11) {
        super(str, i);
        this.includeAnnotationArguments = z10;
        this.includeEmptyAnnotationArguments = z11;
    }

    public static EnumC18483a valueOf(String str) {
        return (EnumC18483a) Enum.valueOf(EnumC18483a.class, str);
    }

    public static EnumC18483a[] values() {
        return (EnumC18483a[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m24628a() {
        return this.includeAnnotationArguments;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m24629e() {
        return this.includeEmptyAnnotationArguments;
    }

    public /* synthetic */ EnumC18483a(int i10) {
        this((i10 & 1) == 0, false);
    }
}
