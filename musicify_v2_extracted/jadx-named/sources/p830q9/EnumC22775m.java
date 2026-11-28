package p830q9;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 q9.m[], still in use, count: 1, list:
  (r0v1 q9.m[]) from 0x0024: INVOKE (r0v1 q9.m[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:37)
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
/* JADX INFO: renamed from: q9.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC22775m {
    Undefined(0),
    AnyoneWithLink(1),
    InviteOnly(2);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final int type;

    static {
        $ENTRIES = C17167h0.m21477e(enumC22775mArr);
    }

    public EnumC22775m(int i10) {
        super(str, i);
        this.type = i10;
    }

    public static EnumC22775m valueOf(String str) {
        return (EnumC22775m) Enum.valueOf(EnumC22775m.class, str);
    }

    public static EnumC22775m[] values() {
        return (EnumC22775m[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m29114a() {
        return this.type;
    }
}
