package p786o1;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: o1.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC21036y {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC21036y[] $VALUES;
    public static final EnumC21036y LookaheadMeasurement;
    public static final EnumC21036y LookaheadPlacement;
    public static final EnumC21036y Measurement;
    public static final EnumC21036y Placement;

    static {
        EnumC21036y enumC21036y = new EnumC21036y("LookaheadMeasurement", 0);
        LookaheadMeasurement = enumC21036y;
        EnumC21036y enumC21036y2 = new EnumC21036y("LookaheadPlacement", 1);
        LookaheadPlacement = enumC21036y2;
        EnumC21036y enumC21036y3 = new EnumC21036y("Measurement", 2);
        Measurement = enumC21036y3;
        EnumC21036y enumC21036y4 = new EnumC21036y("Placement", 3);
        Placement = enumC21036y4;
        EnumC21036y[] enumC21036yArr = {enumC21036y, enumC21036y2, enumC21036y3, enumC21036y4};
        $VALUES = enumC21036yArr;
        $ENTRIES = C17167h0.m21477e(enumC21036yArr);
    }

    public EnumC21036y() {
        throw null;
    }

    public static EnumC21036y valueOf(String str) {
        return (EnumC21036y) Enum.valueOf(EnumC21036y.class, str);
    }

    public static EnumC21036y[] values() {
        return (EnumC21036y[]) $VALUES.clone();
    }
}
