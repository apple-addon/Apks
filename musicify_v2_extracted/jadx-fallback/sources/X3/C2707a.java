package X3;

/* JADX INFO: renamed from: X3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2707a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.nio.ByteBuffer f25576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D3.h.d f25577b;

    public C2707a() {
            r1 = this;
            r1.<init>()
            r0 = 500(0x1f4, float:7.0E-43)
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocateDirect(r0)
            r1.f25576a = r0
            return
    }

    public final void a(java.util.ArrayList r4) {
            r3 = this;
            r0 = 0
        L1:
            int r1 = r4.size()
            if (r0 >= r1) goto L24
            java.lang.Object r1 = r4.get(r0)
            D3.h$c r1 = (D3.h.c) r1
            int r1 = r1.f2624a
            r2 = 1
            if (r1 != r2) goto L21
            java.lang.Object r1 = r4.get(r0)
            D3.h$c r1 = (D3.h.c) r1
            D3.h$d r2 = new D3.h$d     // Catch: D3.h.b -> L1e
            r2.<init>(r1)     // Catch: D3.h.b -> L1e
            goto L1f
        L1e:
            r2 = 0
        L1f:
            r3.f25577b = r2
        L21:
            int r0 = r0 + 1
            goto L1
        L24:
            return
    }
}
