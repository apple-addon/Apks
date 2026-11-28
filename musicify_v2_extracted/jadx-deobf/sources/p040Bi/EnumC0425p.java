package p040Bi;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import bi.C10075n;
import com.google.android.gms.internal.measurement.C17167h0;
import dj.C18164c;
import dj.C18167f;
import java.util.Set;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Bi.p[], still in use, count: 1, list:
  (r0v1 Bi.p[]) from 0x0066: INVOKE (r0v1 Bi.p[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:103)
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
/* JADX INFO: renamed from: Bi.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC0425p {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    public static final a Companion;
    public static final Set<EnumC0425p> NUMBER_TYPES;
    private final InterfaceC8534k arrayTypeFqName$delegate;
    private final C18167f arrayTypeName;
    private final InterfaceC8534k typeFqName$delegate;
    private final C18167f typeName;

    /* JADX INFO: renamed from: Bi.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        EnumC0425p enumC0425p = CHAR;
        EnumC0425p enumC0425p2 = BYTE;
        EnumC0425p enumC0425p3 = SHORT;
        EnumC0425p enumC0425p4 = INT;
        EnumC0425p enumC0425p5 = FLOAT;
        EnumC0425p enumC0425p6 = LONG;
        EnumC0425p enumC0425p7 = DOUBLE;
        $ENTRIES = C17167h0.m21477e(enumC0425pArr);
        Companion = new a();
        NUMBER_TYPES = C10075n.m14383q0(new EnumC0425p[]{enumC0425p, enumC0425p2, enumC0425p3, enumC0425p4, enumC0425p5, enumC0425p6, enumC0425p7});
    }

    public EnumC0425p(String str) {
        super(str, i);
        this.typeName = C18167f.m24182o(str);
        this.arrayTypeName = C18167f.m24182o(str.concat("Array"));
        EnumC8536m enumC8536m = EnumC8536m.PUBLICATION;
        this.typeFqName$delegate = C8535l.m11030a(enumC8536m, new C0423n(this, 0));
        this.arrayTypeFqName$delegate = C8535l.m11030a(enumC8536m, new C0424o(this));
    }

    /* JADX INFO: renamed from: a */
    public static C18164c m791a(EnumC0425p enumC0425p) {
        return C0428s.f1476l.m24168a(enumC0425p.typeName);
    }

    /* JADX INFO: renamed from: e */
    public static C18164c m792e(EnumC0425p enumC0425p) {
        return C0428s.f1476l.m24168a(enumC0425p.arrayTypeName);
    }

    public static EnumC0425p valueOf(String str) {
        return (EnumC0425p) Enum.valueOf(EnumC0425p.class, str);
    }

    public static EnumC0425p[] values() {
        return (EnumC0425p[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: g */
    public final C18164c m793g() {
        return (C18164c) this.arrayTypeFqName$delegate.getValue();
    }

    /* JADX INFO: renamed from: n */
    public final C18167f m794n() {
        return this.arrayTypeName;
    }

    /* JADX INFO: renamed from: o */
    public final C18164c m795o() {
        return (C18164c) this.typeFqName$delegate.getValue();
    }

    /* JADX INFO: renamed from: p */
    public final C18167f m796p() {
        return this.typeName;
    }
}
