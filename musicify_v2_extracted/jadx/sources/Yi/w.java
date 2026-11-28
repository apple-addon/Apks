package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum w implements ej.i.a {
    INTERNAL(0),
    PRIVATE(1),
    PROTECTED(2),
    PUBLIC(3),
    PRIVATE_TO_THIS(4),
    LOCAL(5);

    private static ej.i.b<w> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements ej.i.b<w> {
    }

    w(int i10) {
        this.value = i10;
    }

    @Override // ej.i.a
    public final int getNumber() {
        return this.value;
    }
}
