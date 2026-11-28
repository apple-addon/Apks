package p710j8;

import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 j8.y[], still in use, count: 1, list:
  (r0v1 j8.y[]) from 0x0047: INVOKE (r0v1 j8.y[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:72)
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
/* JADX INFO: renamed from: j8.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC19362y {
    Today(R.string.today),
    Tomorrow(R.string.tomorrow),
    ThisWeekend(R.string.this_weekend),
    NextWeekend(R.string.next_weekend),
    ThisMonth(R.string.this_month);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final int resId;

    static {
        $ENTRIES = C17167h0.m21477e(enumC19362yArr);
    }

    public EnumC19362y(int i10) {
        super(str, i);
        this.resId = i10;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC18961a<EnumC19362y> m25664a() {
        return $ENTRIES;
    }

    public static EnumC19362y valueOf(String str) {
        return (EnumC19362y) Enum.valueOf(EnumC19362y.class, str);
    }

    public static EnumC19362y[] values() {
        return (EnumC19362y[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: e */
    public final int m25665e() {
        return this.resId;
    }
}
