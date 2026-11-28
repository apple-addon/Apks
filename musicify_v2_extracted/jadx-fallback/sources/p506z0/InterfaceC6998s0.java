package p506z0;

/* JADX INFO: renamed from: z0.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6998s0 extends p506z0.InterfaceC7000t0<java.lang.Long>, p506z0.D1<java.lang.Long> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p506z0.D1
    default java.lang.Long getValue() {
            r2 = this;
            long r0 = r2.m()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }

    @Override // p506z0.D1
    /* bridge */ /* synthetic */ default java.lang.Long getValue() {
            r0 = this;
            java.lang.Long r0 = r0.getValue()
            return r0
    }

    default void i(long r1) {
            r0 = this;
            r0.r(r1)
            return
    }

    long m();

    void r(long r1);

    @Override // p506z0.InterfaceC7000t0
    /* bridge */ /* synthetic */ default void setValue(java.lang.Long r3) {
            r2 = this;
            java.lang.Number r3 = (java.lang.Number) r3
            long r0 = r3.longValue()
            r2.i(r0)
            return
    }
}
