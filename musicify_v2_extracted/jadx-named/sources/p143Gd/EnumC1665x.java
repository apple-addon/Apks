package p143Gd;

import android.util.SparseArray;

/* JADX INFO: renamed from: Gd.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC1665x {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4),
    UNRECOGNIZED(-1);

    private static final SparseArray<EnumC1665x> valueMap;
    private final int value;

    static {
        EnumC1665x enumC1665x = DEFAULT;
        EnumC1665x enumC1665x2 = UNMETERED_ONLY;
        EnumC1665x enumC1665x3 = UNMETERED_OR_DAILY;
        EnumC1665x enumC1665x4 = FAST_IF_RADIO_AWAKE;
        EnumC1665x enumC1665x5 = NEVER;
        EnumC1665x enumC1665x6 = UNRECOGNIZED;
        SparseArray<EnumC1665x> sparseArray = new SparseArray<>();
        valueMap = sparseArray;
        sparseArray.put(0, enumC1665x);
        sparseArray.put(1, enumC1665x2);
        sparseArray.put(2, enumC1665x3);
        sparseArray.put(3, enumC1665x4);
        sparseArray.put(4, enumC1665x5);
        sparseArray.put(-1, enumC1665x6);
    }

    EnumC1665x(int i10) {
        this.value = i10;
    }
}
