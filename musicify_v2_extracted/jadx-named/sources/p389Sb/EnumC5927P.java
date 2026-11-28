package p389Sb;

import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Sb.P[], still in use, count: 1, list:
  (r0v1 Sb.P[]) from 0x0048: INVOKE (r0v1 Sb.P[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:73)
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
/* JADX INFO: renamed from: Sb.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC5927P {
    DolbyAtmos(R.drawable.ic_product_header_dolby_atmos_horizontal, null, 4, R.string.ax_dolby_atmos),
    Lossless(R.drawable.ic_product_header_lossless, Integer.valueOf(R.string.player_lossless_indicator), 2, R.string.ax_lossless_badge),
    HiResLossless(R.drawable.ic_product_header_lossless, Integer.valueOf(R.string.player_hi_res_lossless_indicator), 3, R.string.ax_hi_res_lossless_badge);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final int audioVariant;
    private final int contentDescription;
    private final int iconRes;
    private final Integer labelRes;

    static {
        $ENTRIES = C17167h0.m21477e(enumC5927PArr);
    }

    public EnumC5927P(int i10, Integer num, int i11, int i12) {
        super(str, i);
        this.iconRes = i10;
        this.labelRes = num;
        this.audioVariant = i11;
        this.contentDescription = i12;
    }

    public static EnumC5927P valueOf(String str) {
        return (EnumC5927P) Enum.valueOf(EnumC5927P.class, str);
    }

    public static EnumC5927P[] values() {
        return (EnumC5927P[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m8349a() {
        return this.audioVariant;
    }

    /* JADX INFO: renamed from: e */
    public final int m8350e() {
        return this.contentDescription;
    }

    /* JADX INFO: renamed from: g */
    public final int m8351g() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: n */
    public final Integer m8352n() {
        return this.labelRes;
    }
}
