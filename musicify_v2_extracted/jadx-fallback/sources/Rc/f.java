package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class f implements Ic.m<android.graphics.Bitmap> {
    public f() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // Ic.m
    public final Kc.v<android.graphics.Bitmap> a(android.content.Context r3, Kc.v<android.graphics.Bitmap> r4, int r5, int r6) {
            r2 = this;
            boolean r0 = p103ed.l.i(r5, r6)
            if (r0 == 0) goto L30
            com.bumptech.glide.c r3 = com.bumptech.glide.c.a(r3)
            Lc.b r3 = r3.f52344a
            java.lang.Object r0 = r4.get()
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r5 != r1) goto L1a
            int r5 = r0.getWidth()
        L1a:
            if (r6 != r1) goto L20
            int r6 = r0.getHeight()
        L20:
            android.graphics.Bitmap r2 = r2.c(r3, r0, r5, r6)
            boolean r5 = r0.equals(r2)
            if (r5 == 0) goto L2b
            return r4
        L2b:
            Rc.e r2 = Rc.C1885e.d(r3, r2)
            return r2
        L30:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Cannot apply transformation on width: "
            java.lang.String r4 = " or height: "
            java.lang.String r0 = " less than or equal to zero and not Target.SIZE_ORIGINAL"
            java.lang.String r3 = B3.b.a(r3, r5, r4, r6, r0)
            r2.<init>(r3)
            throw r2
    }

    public abstract android.graphics.Bitmap c(Lc.b r1, android.graphics.Bitmap r2, int r3, int r4);
}
