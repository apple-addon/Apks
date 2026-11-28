package p730k7;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: k7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC19685c {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC19685c[] $VALUES;
    public static final EnumC19685c BUTTON;
    public static final EnumC19685c CONTEXTUAL_MENU_ITEM;

    static {
        EnumC19685c enumC19685c = new EnumC19685c("BUTTON", 0);
        BUTTON = enumC19685c;
        EnumC19685c enumC19685c2 = new EnumC19685c("CONTEXTUAL_MENU_ITEM", 1);
        CONTEXTUAL_MENU_ITEM = enumC19685c2;
        EnumC19685c[] enumC19685cArr = {enumC19685c, enumC19685c2};
        $VALUES = enumC19685cArr;
        $ENTRIES = C17167h0.m21477e(enumC19685cArr);
    }

    public EnumC19685c() {
        throw null;
    }

    public static EnumC19685c valueOf(String str) {
        return (EnumC19685c) Enum.valueOf(EnumC19685c.class, str);
    }

    public static EnumC19685c[] values() {
        return (EnumC19685c[]) $VALUES.clone();
    }
}
