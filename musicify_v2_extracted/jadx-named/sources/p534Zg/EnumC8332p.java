package p534Zg;

import p229Kg.InterfaceC3319f;

/* JADX INFO: renamed from: Zg.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC8332p implements InterfaceC3319f {
    LOG_ENVIRONMENT_UNKNOWN(0),
    LOG_ENVIRONMENT_AUTOPUSH(1),
    LOG_ENVIRONMENT_STAGING(2),
    LOG_ENVIRONMENT_PROD(3);

    private final int number;

    EnumC8332p(int i10) {
        this.number = i10;
    }

    @Override // p229Kg.InterfaceC3319f
    public final int getNumber() {
        return this.number;
    }
}
