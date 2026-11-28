package p710j8;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j8.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC19337K {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC19337K[] $VALUES;
    public static final EnumC19337K ADMINISTRATIVE_AREA;
    public static final EnumC19337K LOCALITY;

    static {
        EnumC19337K enumC19337K = new EnumC19337K("LOCALITY", 0);
        LOCALITY = enumC19337K;
        EnumC19337K enumC19337K2 = new EnumC19337K("ADMINISTRATIVE_AREA", 1);
        ADMINISTRATIVE_AREA = enumC19337K2;
        EnumC19337K[] enumC19337KArr = {enumC19337K, enumC19337K2};
        $VALUES = enumC19337KArr;
        $ENTRIES = C17167h0.m21477e(enumC19337KArr);
    }

    public EnumC19337K() {
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC18961a<EnumC19337K> m25659a() {
        return $ENTRIES;
    }

    public static EnumC19337K valueOf(String str) {
        return (EnumC19337K) Enum.valueOf(EnumC19337K.class, str);
    }

    public static EnumC19337K[] values() {
        return (EnumC19337K[]) $VALUES.clone();
    }
}
