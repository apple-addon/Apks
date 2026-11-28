package com.apple.android.music.collection.mediaapi.viewmodel;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 com.apple.android.music.collection.mediaapi.viewmodel.h[], still in use, count: 1, list:
  (r0v3 com.apple.android.music.collection.mediaapi.viewmodel.h[]) from 0x00a2: INVOKE (r0v3 com.apple.android.music.collection.mediaapi.viewmodel.h[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:163)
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
/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC11154h {
    EMPTY_PERSONALMIX(2),
    TRACKACTION_ML_NOT_READY(3),
    CONTAINER_REMOVED_FROM_LIB(4),
    GENERIC_ERROR_WITH_RETRY(5),
    GENERIC_ERROR_WITHOUT_RETRY(6),
    TRACKACTION_SHOW_UPSELL(7),
    COLLAB_JOIN_ERROR_EXPIRED_INVITATION(8),
    COLLAB_JOIN_ERROR_UNAVAILABLE(9),
    COLLAB_JOIN_ERROR_MAX_USERS(10),
    COLLAB_JOIN_ERROR_MAX_PENDING(11),
    COLLAB_JOIN_ERROR_GENERIC(12),
    COLLAB_START_ERROR_GENERIC(13),
    COLLAB_JOIN_ERROR_U13(14),
    CONTENT_NOT_AVAILABLE(15);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final int error;

    static {
        $ENTRIES = C17167h0.m21477e(enumC11154hArr);
    }

    public EnumC11154h(int i10) {
        super(str, i);
        this.error = i10;
    }

    public static EnumC11154h valueOf(String str) {
        return (EnumC11154h) Enum.valueOf(EnumC11154h.class, str);
    }

    public static EnumC11154h[] values() {
        return (EnumC11154h[]) $VALUES.clone();
    }
}
