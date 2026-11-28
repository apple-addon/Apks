package p534Zg;

import p229Kg.InterfaceC3319f;

/* JADX INFO: renamed from: Zg.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC8327k implements InterfaceC3319f {
    EVENT_TYPE_UNKNOWN(0),
    SESSION_START(1);

    private final int number;

    EnumC8327k(int i10) {
        this.number = i10;
    }

    @Override // p229Kg.InterfaceC3319f
    public final int getNumber() {
        return this.number;
    }
}
