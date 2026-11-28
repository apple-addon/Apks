package Lc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements a<int[]> {
    @Override // Lc.a
    public final int a() {
        return 4;
    }

    @Override // Lc.a
    public final int b(int[] iArr) {
        return iArr.length;
    }

    @Override // Lc.a
    public final String getTag() {
        return "IntegerArrayPool";
    }

    @Override // Lc.a
    public final int[] newArray(int i10) {
        return new int[i10];
    }
}
