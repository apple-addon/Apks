package p200j8;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ K[] $VALUES;
    public static final K ADMINISTRATIVE_AREA;
    public static final K LOCALITY;

    static {
        K k10 = new K("LOCALITY", 0);
        LOCALITY = k10;
        K k11 = new K("ADMINISTRATIVE_AREA", 1);
        ADMINISTRATIVE_AREA = k11;
        K[] kArr = {k10, k11};
        $VALUES = kArr;
        $ENTRIES = C4609h0.e(kArr);
    }

    public K() {
        throw null;
    }

    public static a<K> a() {
        return $ENTRIES;
    }

    public static K valueOf(String str) {
        return (K) Enum.valueOf(K.class, str);
    }

    public static K[] values() {
        return (K[]) $VALUES.clone();
    }
}
