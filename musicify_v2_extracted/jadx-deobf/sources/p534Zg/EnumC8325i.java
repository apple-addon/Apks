package p534Zg;

import p229Kg.InterfaceC3319f;

/* JADX INFO: renamed from: Zg.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC8325i implements InterfaceC3319f {
    COLLECTION_UNKNOWN(0),
    COLLECTION_SDK_NOT_INSTALLED(1),
    COLLECTION_ENABLED(2),
    COLLECTION_DISABLED(3),
    COLLECTION_DISABLED_REMOTE(4),
    COLLECTION_SAMPLED(5);

    private final int number;

    EnumC8325i(int i10) {
        this.number = i10;
    }

    @Override // p229Kg.InterfaceC3319f
    public final int getNumber() {
        return this.number;
    }
}
