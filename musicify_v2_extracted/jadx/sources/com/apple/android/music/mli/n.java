package com.apple.android.music.mli;

import com.apple.android.music.playback.model.PlaybackSource;
import com.google.android.gms.internal.measurement.C4609h0;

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
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n {
    UNKNOWN(PlaybackSource.UNKNOWN),
    STARTED("started"),
    TRANSFERRING("transferring"),
    REQUIRES_REVIEW("requiresReview"),
    REVIEWED("reviewed"),
    COMPLETE("complete");

    private static final /* synthetic */ p169hi.a $ENTRIES;
    private final String value;

    static {
        $ENTRIES = C4609h0.e(nVarArr);
    }

    public n(String str) {
        super(str, i);
        this.value = str;
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) $VALUES.clone();
    }

    public final String a() {
        return this.value;
    }
}
