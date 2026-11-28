package p697ih;

/* JADX INFO: renamed from: ih.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC19213a {
    L(1),
    M(0),
    Q(3),
    H(2);

    private static final EnumC19213a[] FOR_BITS;
    private final int bits;

    static {
        EnumC19213a enumC19213a = L;
        EnumC19213a enumC19213a2 = M;
        EnumC19213a enumC19213a3 = Q;
        FOR_BITS = new EnumC19213a[]{enumC19213a2, enumC19213a, H, enumC19213a3};
    }

    EnumC19213a(int i10) {
        this.bits = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m25593a() {
        return this.bits;
    }
}
