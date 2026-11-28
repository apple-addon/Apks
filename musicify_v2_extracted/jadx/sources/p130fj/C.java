package p130fj;

import Gj.w;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.jvm.internal.l;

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
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class C {
    PLAIN { // from class: fj.C.b
        @Override // p130fj.C
        public final String a(String string) {
            l.g(string, "string");
            return string;
        }
    },
    HTML { // from class: fj.C.a
        @Override // p130fj.C
        public final String a(String string) {
            l.g(string, "string");
            return w.B(w.B(string, "<", "&lt;"), ">", "&gt;");
        }
    };

    private static final /* synthetic */ p169hi.a $ENTRIES;

    static {
        $ENTRIES = C4609h0.e(cArr);
    }

    public C() {
        throw null;
    }

    public static C valueOf(String str) {
        return (C) Enum.valueOf(C.class, str);
    }

    public static C[] values() {
        return (C[]) $VALUES.clone();
    }

    public abstract String a(String str);
}
