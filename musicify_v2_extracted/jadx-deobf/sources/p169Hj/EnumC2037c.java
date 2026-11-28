package p169Hj;

import com.google.android.gms.internal.measurement.C17167h0;
import java.util.concurrent.TimeUnit;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Hj.c[], still in use, count: 1, list:
  (r0v1 Hj.c[]) from 0x005a: INVOKE (r0v1 Hj.c[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:91)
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
/* JADX INFO: renamed from: Hj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC2037c {
    NANOSECONDS(TimeUnit.NANOSECONDS),
    MICROSECONDS(TimeUnit.MICROSECONDS),
    MILLISECONDS(TimeUnit.MILLISECONDS),
    SECONDS(TimeUnit.SECONDS),
    MINUTES(TimeUnit.MINUTES),
    HOURS(TimeUnit.HOURS),
    DAYS(TimeUnit.DAYS);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final TimeUnit timeUnit;

    static {
        $ENTRIES = C17167h0.m21477e(enumC2037cArr);
    }

    public EnumC2037c(TimeUnit timeUnit) {
        super(str, i);
        this.timeUnit = timeUnit;
    }

    public static EnumC2037c valueOf(String str) {
        return (EnumC2037c) Enum.valueOf(EnumC2037c.class, str);
    }

    public static EnumC2037c[] values() {
        return (EnumC2037c[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final TimeUnit m3382a() {
        return this.timeUnit;
    }
}
