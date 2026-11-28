package Sa;

import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Sa.H[], still in use, count: 1, list:
  (r0v1 Sa.H[]) from 0x0030: INVOKE (r0v1 Sa.H[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:49)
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
/* JADX INFO: loaded from: classes3.dex */
public final class H {
    INTERNAL_FEATURES(R.string.debug_settings_internal_features, Integer.valueOf(R.string.debug_settings_internal_features_description), Integer.valueOf(R.string.debug_settings_internal_features_placeholder)),
    JINGLE_IP(R.string.debug_insert_ip, null, null);

    private static final /* synthetic */ p169hi.a $ENTRIES;
    private final Integer placeholderRes;
    private final Integer subtitleRes;
    private final int titleRes;

    static {
        $ENTRIES = C4609h0.e(hArr);
    }

    public H(int i10, Integer num, Integer num2) {
        super(str, i);
        this.titleRes = i10;
        this.subtitleRes = num;
        this.placeholderRes = num2;
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) $VALUES.clone();
    }

    public final Integer a() {
        return this.placeholderRes;
    }

    public final Integer e() {
        return this.subtitleRes;
    }

    public final int g() {
        return this.titleRes;
    }
}
