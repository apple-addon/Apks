package p880t7;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 t7.a[], still in use, count: 1, list:
  (r0v1 t7.a[]) from 0x0026: INVOKE (r0v1 t7.a[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:39)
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
/* JADX INFO: renamed from: t7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC23291a {
    Uber(0.1945f, 0.4908f),
    Standard(0.1258f, 0.437f);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final float end;
    private final float start;

    static {
        $ENTRIES = C17167h0.m21477e(enumC23291aArr);
    }

    public EnumC23291a(float f10, float f11) {
        super(str, i);
        this.start = f10;
        this.end = f11;
    }

    public static EnumC23291a valueOf(String str) {
        return (EnumC23291a) Enum.valueOf(EnumC23291a.class, str);
    }

    public static EnumC23291a[] values() {
        return (EnumC23291a[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final float m29603a() {
        return this.end;
    }

    /* JADX INFO: renamed from: e */
    public final float m29604e() {
        return this.start;
    }
}
