package com.apple.android.music.common.coil;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.apple.android.music.common.coil.a[], still in use, count: 1, list:
  (r0v1 com.apple.android.music.common.coil.a[]) from 0x001e: INVOKE (r0v1 com.apple.android.music.common.coil.a[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:31)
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
/* JADX INFO: renamed from: com.apple.android.music.common.coil.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC11823a {
    JPG("jpg"),
    PNG("png");

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final String text;

    static {
        $ENTRIES = C17167h0.m21477e(enumC11823aArr);
    }

    public EnumC11823a(String str) {
        super(str, i);
        this.text = str;
    }

    public static EnumC11823a valueOf(String str) {
        return (EnumC11823a) Enum.valueOf(EnumC11823a.class, str);
    }

    public static EnumC11823a[] values() {
        return (EnumC11823a[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final String m16011a() {
        return this.text;
    }
}
