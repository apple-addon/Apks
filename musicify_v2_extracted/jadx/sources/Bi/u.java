package Bi;

import com.google.android.gms.internal.measurement.C4609h0;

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
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u {
    UBYTEARRAY(dj.b.a.a("kotlin/UByteArray", false)),
    USHORTARRAY(dj.b.a.a("kotlin/UShortArray", false)),
    UINTARRAY(dj.b.a.a("kotlin/UIntArray", false)),
    ULONGARRAY(dj.b.a.a("kotlin/ULongArray", false));

    private static final /* synthetic */ p169hi.a $ENTRIES;
    private final p087dj.b classId;
    private final p087dj.f typeName;

    static {
        $ENTRIES = C4609h0.e(uVarArr);
    }

    public u(p087dj.b bVar) {
        super(str, i);
        this.classId = bVar;
        this.typeName = bVar.f();
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) $VALUES.clone();
    }

    public final p087dj.f a() {
        return this.typeName;
    }
}
