package p516Yj;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Yj.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC8026h {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC8026h[] $VALUES;
    public static final EnumC8026h ALREADY_SELECTED;
    public static final EnumC8026h CANCELLED;
    public static final EnumC8026h REREGISTER;
    public static final EnumC8026h SUCCESSFUL;

    static {
        EnumC8026h enumC8026h = new EnumC8026h("SUCCESSFUL", 0);
        SUCCESSFUL = enumC8026h;
        EnumC8026h enumC8026h2 = new EnumC8026h("REREGISTER", 1);
        REREGISTER = enumC8026h2;
        EnumC8026h enumC8026h3 = new EnumC8026h("CANCELLED", 2);
        CANCELLED = enumC8026h3;
        EnumC8026h enumC8026h4 = new EnumC8026h("ALREADY_SELECTED", 3);
        ALREADY_SELECTED = enumC8026h4;
        EnumC8026h[] enumC8026hArr = {enumC8026h, enumC8026h2, enumC8026h3, enumC8026h4};
        $VALUES = enumC8026hArr;
        $ENTRIES = C17167h0.m21477e(enumC8026hArr);
    }

    public EnumC8026h() {
        throw null;
    }

    public static EnumC8026h valueOf(String str) {
        return (EnumC8026h) Enum.valueOf(EnumC8026h.class, str);
    }

    public static EnumC8026h[] values() {
        return (EnumC8026h[]) $VALUES.clone();
    }
}
