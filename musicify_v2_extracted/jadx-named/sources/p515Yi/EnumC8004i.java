package p515Yi;

import p626ej.C18321i;

/* JADX INFO: renamed from: Yi.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC8004i implements C18321i.a {
    DECLARATION(0),
    FAKE_OVERRIDE(1),
    DELEGATION(2),
    SYNTHESIZED(3);

    private static C18321i.b<EnumC8004i> internalValueMap = new a();
    private final int value;

    /* JADX INFO: renamed from: Yi.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements C18321i.b<EnumC8004i> {
    }

    EnumC8004i(int i10) {
        this.value = i10;
    }

    @Override // p626ej.C18321i.a
    public final int getNumber() {
        return this.value;
    }
}
