package p515Yi;

import p626ej.C18321i;

/* JADX INFO: renamed from: Yi.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC8005j implements C18321i.a {
    FINAL(0),
    OPEN(1),
    ABSTRACT(2),
    SEALED(3);

    private static C18321i.b<EnumC8005j> internalValueMap = new a();
    private final int value;

    /* JADX INFO: renamed from: Yi.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements C18321i.b<EnumC8005j> {
    }

    EnumC8005j(int i10) {
        this.value = i10;
    }

    @Override // p626ej.C18321i.a
    public final int getNumber() {
        return this.value;
    }
}
