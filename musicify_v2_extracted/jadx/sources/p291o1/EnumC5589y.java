package p291o1;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: o1.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5589y {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC5589y[] $VALUES;
    public static final EnumC5589y LookaheadMeasurement;
    public static final EnumC5589y LookaheadPlacement;
    public static final EnumC5589y Measurement;
    public static final EnumC5589y Placement;

    static {
        EnumC5589y enumC5589y = new EnumC5589y("LookaheadMeasurement", 0);
        LookaheadMeasurement = enumC5589y;
        EnumC5589y enumC5589y2 = new EnumC5589y("LookaheadPlacement", 1);
        LookaheadPlacement = enumC5589y2;
        EnumC5589y enumC5589y3 = new EnumC5589y("Measurement", 2);
        Measurement = enumC5589y3;
        EnumC5589y enumC5589y4 = new EnumC5589y("Placement", 3);
        Placement = enumC5589y4;
        EnumC5589y[] enumC5589yArr = {enumC5589y, enumC5589y2, enumC5589y3, enumC5589y4};
        $VALUES = enumC5589yArr;
        $ENTRIES = C4609h0.e(enumC5589yArr);
    }

    public EnumC5589y() {
        throw null;
    }

    public static EnumC5589y valueOf(String str) {
        return (EnumC5589y) Enum.valueOf(EnumC5589y.class, str);
    }

    public static EnumC5589y[] values() {
        return (EnumC5589y[]) $VALUES.clone();
    }
}
