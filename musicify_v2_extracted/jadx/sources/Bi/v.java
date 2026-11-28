package Bi;

import com.google.android.gms.internal.measurement.C4609h0;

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
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v {
    UBYTE(dj.b.a.a("kotlin/UByte", false)),
    USHORT(dj.b.a.a("kotlin/UShort", false)),
    UINT(dj.b.a.a("kotlin/UInt", false)),
    ULONG(dj.b.a.a("kotlin/ULong", false));

    private static final /* synthetic */ p169hi.a $ENTRIES;
    private final p087dj.b arrayClassId;
    private final p087dj.b classId;
    private final p087dj.f typeName;

    static {
        $ENTRIES = C4609h0.e(vVarArr);
    }

    public v(p087dj.b bVar) {
        super(str, i);
        this.classId = bVar;
        p087dj.f fVarF = bVar.f();
        this.typeName = fVarF;
        this.arrayClassId = new p087dj.b(bVar.f56893a, p087dj.f.o(fVarF.e() + "Array"));
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) $VALUES.clone();
    }

    public final p087dj.b a() {
        return this.arrayClassId;
    }

    public final p087dj.b e() {
        return this.classId;
    }

    public final p087dj.f g() {
        return this.typeName;
    }
}
