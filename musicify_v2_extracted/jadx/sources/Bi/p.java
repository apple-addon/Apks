package Bi;

import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Set;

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
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");

    private static final /* synthetic */ p169hi.a $ENTRIES;
    public static final a Companion;
    public static final Set<p> NUMBER_TYPES;
    private final p020ai.k arrayTypeFqName$delegate;
    private final p087dj.f arrayTypeName;
    private final p020ai.k typeFqName$delegate;
    private final p087dj.f typeName;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        p pVar = CHAR;
        p pVar2 = BYTE;
        p pVar3 = SHORT;
        p pVar4 = INT;
        p pVar5 = FLOAT;
        p pVar6 = LONG;
        p pVar7 = DOUBLE;
        $ENTRIES = C4609h0.e(pVarArr);
        Companion = new a();
        NUMBER_TYPES = p042bi.n.q0(new p[]{pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7});
    }

    public p(String str) {
        super(str, i);
        this.typeName = p087dj.f.o(str);
        this.arrayTypeName = p087dj.f.o(str.concat("Array"));
        p020ai.m mVar = p020ai.m.PUBLICATION;
        this.typeFqName$delegate = p020ai.l.a(mVar, new n(this, 0));
        this.arrayTypeFqName$delegate = p020ai.l.a(mVar, new o(this));
    }

    public static p087dj.c a(p pVar) {
        return s.l.a(pVar.typeName);
    }

    public static p087dj.c e(p pVar) {
        return s.l.a(pVar.arrayTypeName);
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) $VALUES.clone();
    }

    public final p087dj.c g() {
        return (p087dj.c) this.arrayTypeFqName$delegate.getValue();
    }

    public final p087dj.f n() {
        return this.arrayTypeName;
    }

    public final p087dj.c o() {
        return (p087dj.c) this.typeFqName$delegate.getValue();
    }

    public final p087dj.f p() {
        return this.typeName;
    }
}
