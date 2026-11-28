package p040Bi;

import com.google.android.gms.internal.measurement.C17167h0;
import dj.C18163b;
import dj.C18167f;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Bi.u[], still in use, count: 1, list:
  (r0v1 Bi.u[]) from 0x0046: INVOKE (r0v1 Bi.u[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:71)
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
/* JADX INFO: renamed from: Bi.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC0430u {
    UBYTEARRAY(C18163b.a.m24166a("kotlin/UByteArray", false)),
    USHORTARRAY(C18163b.a.m24166a("kotlin/UShortArray", false)),
    UINTARRAY(C18163b.a.m24166a("kotlin/UIntArray", false)),
    ULONGARRAY(C18163b.a.m24166a("kotlin/ULongArray", false));

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final C18163b classId;
    private final C18167f typeName;

    static {
        $ENTRIES = C17167h0.m21477e(enumC0430uArr);
    }

    public EnumC0430u(C18163b c18163b) {
        super(str, i);
        this.classId = c18163b;
        this.typeName = c18163b.m24164f();
    }

    public static EnumC0430u valueOf(String str) {
        return (EnumC0430u) Enum.valueOf(EnumC0430u.class, str);
    }

    public static EnumC0430u[] values() {
        return (EnumC0430u[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final C18167f m801a() {
        return this.typeName;
    }
}
