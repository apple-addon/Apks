package p222K9;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: K9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3245b {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC3245b[] $VALUES;
    public static final EnumC3245b IDEAS;
    public static final EnumC3245b INITIALIZE;
    public static final EnumC3245b MOVE;
    public static final EnumC3245b QUERY;
    public static final EnumC3245b REDO;
    public static final EnumC3245b UNDO;

    static {
        EnumC3245b enumC3245b = new EnumC3245b("INITIALIZE", 0);
        INITIALIZE = enumC3245b;
        EnumC3245b enumC3245b2 = new EnumC3245b("IDEAS", 1);
        IDEAS = enumC3245b2;
        EnumC3245b enumC3245b3 = new EnumC3245b("QUERY", 2);
        QUERY = enumC3245b3;
        EnumC3245b enumC3245b4 = new EnumC3245b("UNDO", 3);
        UNDO = enumC3245b4;
        EnumC3245b enumC3245b5 = new EnumC3245b("REDO", 4);
        REDO = enumC3245b5;
        EnumC3245b enumC3245b6 = new EnumC3245b("MOVE", 5);
        MOVE = enumC3245b6;
        EnumC3245b[] enumC3245bArr = {enumC3245b, enumC3245b2, enumC3245b3, enumC3245b4, enumC3245b5, enumC3245b6};
        $VALUES = enumC3245bArr;
        $ENTRIES = C17167h0.m21477e(enumC3245bArr);
    }

    public EnumC3245b() {
        throw null;
    }

    public static EnumC3245b valueOf(String str) {
        return (EnumC3245b) Enum.valueOf(EnumC3245b.class, str);
    }

    public static EnumC3245b[] values() {
        return (EnumC3245b[]) $VALUES.clone();
    }
}
