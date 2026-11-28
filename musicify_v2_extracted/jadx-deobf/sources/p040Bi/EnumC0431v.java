package p040Bi;

import com.google.android.gms.internal.measurement.C17167h0;
import dj.C18163b;
import dj.C18167f;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Bi.v[], still in use, count: 1, list:
  (r0v1 Bi.v[]) from 0x0046: INVOKE (r0v1 Bi.v[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:71)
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
/* JADX INFO: renamed from: Bi.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC0431v {
    UBYTE(C18163b.a.m24166a("kotlin/UByte", false)),
    USHORT(C18163b.a.m24166a("kotlin/UShort", false)),
    UINT(C18163b.a.m24166a("kotlin/UInt", false)),
    ULONG(C18163b.a.m24166a("kotlin/ULong", false));

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final C18163b arrayClassId;
    private final C18163b classId;
    private final C18167f typeName;

    static {
        $ENTRIES = C17167h0.m21477e(enumC0431vArr);
    }

    public EnumC0431v(C18163b c18163b) {
        super(str, i);
        this.classId = c18163b;
        C18167f c18167fM24164f = c18163b.m24164f();
        this.typeName = c18167fM24164f;
        this.arrayClassId = new C18163b(c18163b.f58402a, C18167f.m24182o(c18167fM24164f.m24185e() + "Array"));
    }

    public static EnumC0431v valueOf(String str) {
        return (EnumC0431v) Enum.valueOf(EnumC0431v.class, str);
    }

    public static EnumC0431v[] values() {
        return (EnumC0431v[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final C18163b m802a() {
        return this.arrayClassId;
    }

    /* JADX INFO: renamed from: e */
    public final C18163b m803e() {
        return this.classId;
    }

    /* JADX INFO: renamed from: g */
    public final C18167f m804g() {
        return this.typeName;
    }
}
