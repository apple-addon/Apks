package vg;

/* JADX INFO: renamed from: vg.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC23768F {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);


    /* JADX INFO: renamed from: id */
    private final int f79526id;

    EnumC23768F(int i10) {
        this.f79526id = i10;
    }

    public final int getId() {
        return this.f79526id;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f79526id);
    }
}
