package com.apple.android.music.utils;

import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.apple.android.music.utils.A0[], still in use, count: 1, list:
  (r0v1 com.apple.android.music.utils.A0[]) from 0x0047: INVOKE (r0v1 com.apple.android.music.utils.A0[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:72)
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
/* JADX INFO: renamed from: com.apple.android.music.utils.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC15481A0 {
    CAMERA(R.string.select_image_dialog_camera),
    FILE(R.string.select_image_dialog_file),
    REMOVE(R.string.select_image_dialog_remove),
    NAME(R.string.select_image_dialog_name),
    CANCEL(R.string.select_image_dialog_cancel);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    public static final a Companion = new a();
    private final int value;

    /* JADX INFO: renamed from: com.apple.android.music.utils.A0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        $ENTRIES = C17167h0.m21477e(new EnumC15481A0[]{r0, r1, r2, r3, r4});
    }

    public EnumC15481A0(int i10) {
        super(str, i);
        this.value = i10;
    }

    public static EnumC15481A0 valueOf(String str) {
        return (EnumC15481A0) Enum.valueOf(EnumC15481A0.class, str);
    }

    public static EnumC15481A0[] values() {
        return (EnumC15481A0[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m19269a() {
        return this.value;
    }
}
