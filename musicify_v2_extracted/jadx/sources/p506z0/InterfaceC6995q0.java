package p506z0;

/* JADX INFO: renamed from: z0.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6995q0 extends W, InterfaceC7000t0<Float> {
    @Override // p506z0.W
    float a();

    default void l(float f10) {
        o(f10);
    }

    void o(float f10);

    @Override // p506z0.InterfaceC7000t0
    /* bridge */ /* synthetic */ default void setValue(Float f10) {
        l(f10.floatValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p506z0.D1
    default Float getValue() {
        return Float.valueOf(a());
    }
}
