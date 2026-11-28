package Zg;

/* JADX INFO: renamed from: Zg.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC2817i implements Kg.f {
    COLLECTION_UNKNOWN(0),
    COLLECTION_SDK_NOT_INSTALLED(1),
    COLLECTION_ENABLED(2),
    COLLECTION_DISABLED(3),
    COLLECTION_DISABLED_REMOTE(4),
    COLLECTION_SAMPLED(5);

    private final int number;

    EnumC2817i(int i10) {
        this.number = i10;
    }

    @Override // Kg.f
    public final int getNumber() {
        return this.number;
    }
}
