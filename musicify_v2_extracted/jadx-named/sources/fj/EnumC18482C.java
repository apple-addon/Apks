package fj;

import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v1 fj.C[], still in use, count: 1, list:
  (r2v1 fj.C[]) from 0x0019: INVOKE (r2v1 fj.C[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:26)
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
/* JADX INFO: renamed from: fj.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class EnumC18482C {
    PLAIN { // from class: fj.C.b
        @Override // fj.EnumC18482C
        /* JADX INFO: renamed from: a */
        public final String mo24627a(String string) {
            C19981l.m26525g(string, "string");
            return string;
        }
    },
    HTML { // from class: fj.C.a
        @Override // fj.EnumC18482C
        /* JADX INFO: renamed from: a */
        public final String mo24627a(String string) {
            C19981l.m26525g(string, "string");
            return C1732w.m2970B(C1732w.m2970B(string, "<", "&lt;"), ">", "&gt;");
        }
    };

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;

    static {
        $ENTRIES = C17167h0.m21477e(enumC18482CArr);
    }

    public EnumC18482C() {
        throw null;
    }

    public static EnumC18482C valueOf(String str) {
        return (EnumC18482C) Enum.valueOf(EnumC18482C.class, str);
    }

    public static EnumC18482C[] values() {
        return (EnumC18482C[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo24627a(String str);
}
