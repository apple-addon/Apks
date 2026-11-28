package p389Sb;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Sb.T4[], still in use, count: 1, list:
  (r0v1 Sb.T4[]) from 0x0034: INVOKE (r0v1 Sb.T4[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:53)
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
/* JADX INFO: renamed from: Sb.T4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC5959T4 {
    RED_CARPET("RED_CARPET"),
    PLAYLIST_PLAYGROUND("PLAYLIST_PLAYGROUND"),
    PINS("PINS"),
    NONE("NONE");

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final long expiresAfterDays;

    static {
        $ENTRIES = C17167h0.m21477e(enumC5959T4Arr);
    }

    public EnumC5959T4(String str) {
        super(str, i);
        this.expiresAfterDays = j;
    }

    public static EnumC5959T4 valueOf(String str) {
        return (EnumC5959T4) Enum.valueOf(EnumC5959T4.class, str);
    }

    public static EnumC5959T4[] values() {
        return (EnumC5959T4[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final long m8365a() {
        return this.expiresAfterDays;
    }
}
