package p311p0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: p0.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5632o {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC5632o[] $VALUES;
    public static final EnumC5632o Cancel;
    public static final EnumC5632o Drag;
    public static final EnumC5632o Timeout;
    public static final EnumC5632o Up;

    static {
        EnumC5632o enumC5632o = new EnumC5632o("Up", 0);
        Up = enumC5632o;
        EnumC5632o enumC5632o2 = new EnumC5632o("Drag", 1);
        Drag = enumC5632o2;
        EnumC5632o enumC5632o3 = new EnumC5632o("Timeout", 2);
        Timeout = enumC5632o3;
        EnumC5632o enumC5632o4 = new EnumC5632o("Cancel", 3);
        Cancel = enumC5632o4;
        EnumC5632o[] enumC5632oArr = {enumC5632o, enumC5632o2, enumC5632o3, enumC5632o4};
        $VALUES = enumC5632oArr;
        $ENTRIES = C4609h0.e(enumC5632oArr);
    }

    public EnumC5632o() {
        throw null;
    }

    public static EnumC5632o valueOf(String str) {
        return (EnumC5632o) Enum.valueOf(EnumC5632o.class, str);
    }

    public static EnumC5632o[] values() {
        return (EnumC5632o[]) $VALUES.clone();
    }
}
