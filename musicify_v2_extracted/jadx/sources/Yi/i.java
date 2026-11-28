package Yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum i implements ej.i.a {
    DECLARATION(0),
    FAKE_OVERRIDE(1),
    DELEGATION(2),
    SYNTHESIZED(3);

    private static ej.i.b<i> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements ej.i.b<i> {
    }

    i(int i10) {
        this.value = i10;
    }

    @Override // ej.i.a
    public final int getNumber() {
        return this.value;
    }
}
