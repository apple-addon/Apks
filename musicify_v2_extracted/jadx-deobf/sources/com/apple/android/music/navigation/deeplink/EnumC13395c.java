package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import androidx.fragment.app.ActivityC9033t;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Unit;
import p116F7.C1325h;
import p170I.C2056H0;
import p418U.C6538x;
import p548a9.C8459p;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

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
/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC13395c {
    SUBSCRIPTION(new C6538x(1), new C1325h(2)),
    SOCIAL_ENABLED(new C2056H0(4), new C8459p(2, (byte) 0));

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final InterfaceC21233l<ActivityC9033t, Boolean> isSatisfied;
    private final InterfaceC21237p<Uri, ActivityC9033t, Unit> onBlocked;

    static {
        $ENTRIES = C17167h0.m21477e(enumC13395cArr);
    }

    public EnumC13395c(InterfaceC21233l interfaceC21233l, InterfaceC21237p interfaceC21237p) {
        super(str, i);
        this.isSatisfied = interfaceC21233l;
        this.onBlocked = interfaceC21237p;
    }

    public static EnumC13395c valueOf(String str) {
        return (EnumC13395c) Enum.valueOf(EnumC13395c.class, str);
    }

    public static EnumC13395c[] values() {
        return (EnumC13395c[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m16989a(Uri uri, ActivityC9033t activityC9033t) {
        if (this.isSatisfied.invoke(activityC9033t).booleanValue()) {
            return true;
        }
        this.onBlocked.invoke(uri, activityC9033t);
        return false;
    }
}
