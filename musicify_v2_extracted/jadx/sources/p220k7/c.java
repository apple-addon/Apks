package p220k7;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c BUTTON;
    public static final c CONTEXTUAL_MENU_ITEM;

    static {
        c cVar = new c("BUTTON", 0);
        BUTTON = cVar;
        c cVar2 = new c("CONTEXTUAL_MENU_ITEM", 1);
        CONTEXTUAL_MENU_ITEM = cVar2;
        c[] cVarArr = {cVar, cVar2};
        $VALUES = cVarArr;
        $ENTRIES = C4609h0.e(cVarArr);
    }

    public c() {
        throw null;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}
