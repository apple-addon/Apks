package p697ih;

/* JADX INFO: renamed from: ih.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC19214b {
    TERMINATOR(new int[]{0, 0, 0}, 0),
    NUMERIC(new int[]{10, 12, 14}, 1),
    ALPHANUMERIC(new int[]{9, 11, 13}, 2),
    STRUCTURED_APPEND(new int[]{0, 0, 0}, 3),
    BYTE(new int[]{8, 16, 16}, 4),
    ECI(new int[]{0, 0, 0}, 7),
    KANJI(new int[]{8, 10, 12}, 8),
    FNC1_FIRST_POSITION(new int[]{0, 0, 0}, 5),
    FNC1_SECOND_POSITION(new int[]{0, 0, 0}, 9),
    HANZI(new int[]{8, 10, 12}, 13);

    private final int bits;
    private final int[] characterCountBitsForVersions;

    EnumC19214b(int[] iArr, int i10) {
        this.characterCountBitsForVersions = iArr;
        this.bits = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m25594a() {
        return this.bits;
    }

    /* JADX INFO: renamed from: e */
    public final int m25595e(C19215c c19215c) {
        char c10;
        int i10 = c19215c.f61460a;
        if (i10 <= 9) {
            c10 = 0;
        } else {
            c10 = i10 <= 26 ? (char) 1 : (char) 2;
        }
        return this.characterCountBitsForVersions[c10];
    }
}
