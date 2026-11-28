package p311p0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ C[] $VALUES;
    public static final C EditableText;
    public static final C StaticText;

    static {
        C c10 = new C("EditableText", 0);
        EditableText = c10;
        C c11 = new C("StaticText", 1);
        StaticText = c11;
        C[] cArr = {c10, c11};
        $VALUES = cArr;
        $ENTRIES = C4609h0.e(cArr);
    }

    public C() {
        throw null;
    }

    public static C valueOf(String str) {
        return (C) Enum.valueOf(C.class, str);
    }

    public static C[] values() {
        return (C[]) $VALUES.clone();
    }
}
