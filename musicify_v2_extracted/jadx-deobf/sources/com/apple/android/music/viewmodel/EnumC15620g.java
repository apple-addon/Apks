package com.apple.android.music.viewmodel;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.viewmodel.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC15620g {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC15620g[] $VALUES;
    public static final EnumC15620g LIBRARY_EDIT_CATEGORIES;
    public static final EnumC15620g LIBRARY_EDIT_PINS;
    public static final EnumC15620g LIBRARY_EDIT_SHOW_ACTION_SHEET_BOTTOM;
    public static final EnumC15620g LIBRARY_PINS_FORCE_NEW_QUERY;

    static {
        EnumC15620g enumC15620g = new EnumC15620g("LIBRARY_EDIT_PINS", 0);
        LIBRARY_EDIT_PINS = enumC15620g;
        EnumC15620g enumC15620g2 = new EnumC15620g("LIBRARY_EDIT_CATEGORIES", 1);
        LIBRARY_EDIT_CATEGORIES = enumC15620g2;
        EnumC15620g enumC15620g3 = new EnumC15620g("LIBRARY_EDIT_SHOW_ACTION_SHEET_BOTTOM", 2);
        LIBRARY_EDIT_SHOW_ACTION_SHEET_BOTTOM = enumC15620g3;
        EnumC15620g enumC15620g4 = new EnumC15620g("LIBRARY_PINS_FORCE_NEW_QUERY", 3);
        LIBRARY_PINS_FORCE_NEW_QUERY = enumC15620g4;
        EnumC15620g[] enumC15620gArr = {enumC15620g, enumC15620g2, enumC15620g3, enumC15620g4};
        $VALUES = enumC15620gArr;
        $ENTRIES = C17167h0.m21477e(enumC15620gArr);
    }

    public EnumC15620g() {
        throw null;
    }

    public static EnumC15620g valueOf(String str) {
        return (EnumC15620g) Enum.valueOf(EnumC15620g.class, str);
    }

    public static EnumC15620g[] values() {
        return (EnumC15620g[]) $VALUES.clone();
    }
}
