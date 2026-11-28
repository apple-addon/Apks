package com.apple.android.music.navigation.deeplink;

import F7.C1129h;
import I.H0;
import android.net.Uri;
import androidx.fragment.app.ActivityC2871t;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Unit;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.apple.android.music.navigation.deeplink.c[], still in use, count: 1, list:
  (r0v1 com.apple.android.music.navigation.deeplink.c[]) from 0x0033: INVOKE (r0v1 com.apple.android.music.navigation.deeplink.c[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:52)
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
/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3834c {
    SUBSCRIPTION(new U.x(1), new C1129h(2)),
    SOCIAL_ENABLED(new H0(4), new p011a9.p(2, (byte) 0));

    private static final /* synthetic */ p169hi.a $ENTRIES;
    private final p308oi.l<ActivityC2871t, Boolean> isSatisfied;
    private final p308oi.p<Uri, ActivityC2871t, Unit> onBlocked;

    static {
        $ENTRIES = C4609h0.e(enumC3834cArr);
    }

    public EnumC3834c(p308oi.l lVar, p308oi.p pVar) {
        super(str, i);
        this.isSatisfied = lVar;
        this.onBlocked = pVar;
    }

    public static EnumC3834c valueOf(String str) {
        return (EnumC3834c) Enum.valueOf(EnumC3834c.class, str);
    }

    public static EnumC3834c[] values() {
        return (EnumC3834c[]) $VALUES.clone();
    }

    public final boolean a(Uri uri, ActivityC2871t activityC2871t) {
        if (this.isSatisfied.invoke(activityC2871t).booleanValue()) {
            return true;
        }
        this.onBlocked.invoke(uri, activityC2871t);
        return false;
    }
}
