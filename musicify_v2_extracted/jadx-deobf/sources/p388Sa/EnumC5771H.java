package p388Sa;

import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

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
/* JADX INFO: renamed from: Sa.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC5771H {
    INTERNAL_FEATURES(R.string.debug_settings_internal_features, Integer.valueOf(R.string.debug_settings_internal_features_description), Integer.valueOf(R.string.debug_settings_internal_features_placeholder)),
    JINGLE_IP(R.string.debug_insert_ip, null, null);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final Integer placeholderRes;
    private final Integer subtitleRes;
    private final int titleRes;

    static {
        $ENTRIES = C17167h0.m21477e(enumC5771HArr);
    }

    public EnumC5771H(int i10, Integer num, Integer num2) {
        super(str, i);
        this.titleRes = i10;
        this.subtitleRes = num;
        this.placeholderRes = num2;
    }

    public static EnumC5771H valueOf(String str) {
        return (EnumC5771H) Enum.valueOf(EnumC5771H.class, str);
    }

    public static EnumC5771H[] values() {
        return (EnumC5771H[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final Integer m8306a() {
        return this.placeholderRes;
    }

    /* JADX INFO: renamed from: e */
    public final Integer m8307e() {
        return this.subtitleRes;
    }

    /* JADX INFO: renamed from: g */
    public final int m8308g() {
        return this.titleRes;
    }
}
