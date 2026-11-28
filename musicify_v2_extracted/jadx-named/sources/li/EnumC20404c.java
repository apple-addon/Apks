package li;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: li.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC20404c {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC20404c[] $VALUES;
    public static final EnumC20404c BOTTOM_UP;
    public static final EnumC20404c TOP_DOWN;

    static {
        EnumC20404c enumC20404c = new EnumC20404c("TOP_DOWN", 0);
        TOP_DOWN = enumC20404c;
        EnumC20404c enumC20404c2 = new EnumC20404c("BOTTOM_UP", 1);
        BOTTOM_UP = enumC20404c2;
        EnumC20404c[] enumC20404cArr = {enumC20404c, enumC20404c2};
        $VALUES = enumC20404cArr;
        $ENTRIES = C17167h0.m21477e(enumC20404cArr);
    }

    public EnumC20404c() {
        throw null;
    }

    public static EnumC20404c valueOf(String str) {
        return (EnumC20404c) Enum.valueOf(EnumC20404c.class, str);
    }

    public static EnumC20404c[] values() {
        return (EnumC20404c[]) $VALUES.clone();
    }
}
