package p518zd;

/* JADX INFO: renamed from: zd.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7066g extends p518zd.T<java.nio.ByteBuffer> {
    @Override // p303od.l
    public final void f(java.lang.Object r2, com.fasterxml.jackson.core.f r3, p303od.w r4) throws java.io.IOException {
            r1 = this;
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            boolean r1 = r2.hasArray()
            if (r1 == 0) goto L1d
            byte[] r1 = r2.array()
            int r4 = r2.arrayOffset()
            int r2 = r2.limit()
            r3.getClass()
            com.fasterxml.jackson.core.a r0 = com.fasterxml.jackson.core.b.f52460b
            r3.j(r0, r1, r4, r2)
            return
        L1d:
            java.nio.ByteBuffer r1 = r2.asReadOnlyBuffer()
            int r2 = r1.position()
            if (r2 <= 0) goto L2a
            r1.rewind()
        L2a:
            Bd.f r2 = new Bd.f
            r2.<init>(r1)
            int r1 = r1.remaining()
            r3.getClass()
            com.fasterxml.jackson.core.a r4 = com.fasterxml.jackson.core.b.f52460b
            r3.i(r4, r2, r1)
            r2.close()
            return
    }
}
