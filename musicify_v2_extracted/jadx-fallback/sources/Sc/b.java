package Sc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Kc.v<byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f20622a;

    public b(byte[] r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "Argument must not be null"
            P0.o.h(r2, r0)
            r1.f20622a = r2
            return
    }

    @Override // Kc.v
    public final void b() {
            r0 = this;
            return
    }

    @Override // Kc.v
    public final java.lang.Class<byte[]> c() {
            r0 = this;
            java.lang.Class<byte[]> r0 = byte[].class
            return r0
    }

    @Override // Kc.v
    public final byte[] get() {
            r0 = this;
            byte[] r0 = r0.f20622a
            return r0
    }

    @Override // Kc.v
    public final int getSize() {
            r0 = this;
            byte[] r0 = r0.f20622a
            int r0 = r0.length
            return r0
    }
}
