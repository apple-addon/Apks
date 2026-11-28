package p506z0;

/* JADX INFO: renamed from: z0.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6996r0 extends p506z0.InterfaceC7000t0<java.lang.Integer>, p506z0.D1<java.lang.Integer> {
    void f(int r1);

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p506z0.D1
    default java.lang.Integer getValue() {
            r0 = this;
            int r0 = r0.p()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    @Override // p506z0.D1
    /* bridge */ /* synthetic */ default java.lang.Integer getValue() {
            r0 = this;
            java.lang.Integer r0 = r0.getValue()
            return r0
    }

    default void k(int r1) {
            r0 = this;
            r0.f(r1)
            return
    }

    int p();

    @Override // p506z0.InterfaceC7000t0
    /* bridge */ /* synthetic */ default void setValue(java.lang.Integer r1) {
            r0 = this;
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r0.k(r1)
            return
    }
}
