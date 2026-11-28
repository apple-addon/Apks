package p506z0;

/* JADX INFO: renamed from: z0.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6996r0 extends InterfaceC7000t0<Integer>, D1<Integer> {
    void f(int i10);

    default void k(int i10) {
        f(i10);
    }

    int p();

    @Override // p506z0.InterfaceC7000t0
    /* bridge */ /* synthetic */ default void setValue(Integer num) {
        k(num.intValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p506z0.D1
    default Integer getValue() {
        return Integer.valueOf(p());
    }
}
