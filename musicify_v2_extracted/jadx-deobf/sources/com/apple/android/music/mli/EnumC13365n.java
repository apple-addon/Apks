package com.apple.android.music.mli;

import com.apple.android.music.playback.model.PlaybackSource;
import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.apple.android.music.mli.n[], still in use, count: 1, list:
  (r0v1 com.apple.android.music.mli.n[]) from 0x004e: INVOKE (r0v1 com.apple.android.music.mli.n[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:79)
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
/* JADX INFO: renamed from: com.apple.android.music.mli.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC13365n {
    UNKNOWN(PlaybackSource.UNKNOWN),
    STARTED("started"),
    TRANSFERRING("transferring"),
    REQUIRES_REVIEW("requiresReview"),
    REVIEWED("reviewed"),
    COMPLETE("complete");

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final String value;

    static {
        $ENTRIES = C17167h0.m21477e(enumC13365nArr);
    }

    public EnumC13365n(String str) {
        super(str, i);
        this.value = str;
    }

    public static EnumC13365n valueOf(String str) {
        return (EnumC13365n) Enum.valueOf(EnumC13365n.class, str);
    }

    public static EnumC13365n[] values() {
        return (EnumC13365n[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final String m16965a() {
        return this.value;
    }
}
