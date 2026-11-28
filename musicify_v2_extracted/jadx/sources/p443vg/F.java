package p443vg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum F {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);


    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f77764id;

    F(int i10) {
        this.f77764id = i10;
    }

    public final int getId() {
        return this.f77764id;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f77764id);
    }
}
