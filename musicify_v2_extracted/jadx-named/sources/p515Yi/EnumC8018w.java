package p515Yi;

import p626ej.C18321i;

/* JADX INFO: renamed from: Yi.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC8018w implements C18321i.a {
    INTERNAL(0),
    PRIVATE(1),
    PROTECTED(2),
    PUBLIC(3),
    PRIVATE_TO_THIS(4),
    LOCAL(5);

    private static C18321i.b<EnumC8018w> internalValueMap = new a();
    private final int value;

    /* JADX INFO: renamed from: Yi.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements C18321i.b<EnumC8018w> {
    }

    EnumC8018w(int i10) {
        this.value = i10;
    }

    @Override // p626ej.C18321i.a
    public final int getNumber() {
        return this.value;
    }
}
