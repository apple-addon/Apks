package com.apple.android.music.viewmodel;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g LIBRARY_EDIT_CATEGORIES;
    public static final g LIBRARY_EDIT_PINS;
    public static final g LIBRARY_EDIT_SHOW_ACTION_SHEET_BOTTOM;
    public static final g LIBRARY_PINS_FORCE_NEW_QUERY;

    static {
        g gVar = new g("LIBRARY_EDIT_PINS", 0);
        LIBRARY_EDIT_PINS = gVar;
        g gVar2 = new g("LIBRARY_EDIT_CATEGORIES", 1);
        LIBRARY_EDIT_CATEGORIES = gVar2;
        g gVar3 = new g("LIBRARY_EDIT_SHOW_ACTION_SHEET_BOTTOM", 2);
        LIBRARY_EDIT_SHOW_ACTION_SHEET_BOTTOM = gVar3;
        g gVar4 = new g("LIBRARY_PINS_FORCE_NEW_QUERY", 3);
        LIBRARY_PINS_FORCE_NEW_QUERY = gVar4;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4};
        $VALUES = gVarArr;
        $ENTRIES = C4609h0.e(gVarArr);
    }

    public g() {
        throw null;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }
}
