package p506z0;

/* JADX INFO: renamed from: z0.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6995q0 extends p506z0.W, p506z0.InterfaceC7000t0<java.lang.Float> {
    @Override // p506z0.W
    float a();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p506z0.D1
    default java.lang.Float getValue() {
            r0 = this;
            float r0 = r0.a()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
    }

    @Override // p506z0.D1
    /* bridge */ /* synthetic */ default java.lang.Float getValue() {
            r0 = this;
            java.lang.Float r0 = r0.getValue()
            return r0
    }

    default void l(float r1) {
            r0 = this;
            r0.o(r1)
            return
    }

    void o(float r1);

    @Override // p506z0.InterfaceC7000t0
    /* bridge */ /* synthetic */ default void setValue(java.lang.Float r1) {
            r0 = this;
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r0.l(r1)
            return
    }
}
