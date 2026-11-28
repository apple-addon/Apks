package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum j implements ej.i.a {
    FINAL(0),
    OPEN(1),
    ABSTRACT(2),
    SEALED(3);

    private static ej.i.b<j> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements ej.i.b<j> {
    }

    j(int i10) {
        this.value = i10;
    }

    @Override // ej.i.a
    public final int getNumber() {
        return this.value;
    }
}
