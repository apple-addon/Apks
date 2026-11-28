package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements Ic.m<android.graphics.drawable.Drawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.m<android.graphics.Bitmap> f17138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17139c;

    public p(Ic.m<android.graphics.Bitmap> r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f17138b = r1
            r0.f17139c = r2
            return
    }

    @Override // Ic.m
    public final Kc.v<android.graphics.drawable.Drawable> a(android.content.Context r3, Kc.v<android.graphics.drawable.Drawable> r4, int r5, int r6) {
            r2 = this;
            com.bumptech.glide.c r0 = com.bumptech.glide.c.a(r3)
            Lc.b r0 = r0.f52344a
            java.lang.Object r1 = r4.get()
            android.graphics.drawable.Drawable r1 = (android.graphics.drawable.Drawable) r1
            Rc.e r0 = Rc.o.a(r0, r1, r5, r6)
            if (r0 != 0) goto L30
            boolean r2 = r2.f17139c
            if (r2 != 0) goto L17
            return r4
        L17:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Unable to convert "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r4 = " to a Bitmap"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L30:
            Ic.m<android.graphics.Bitmap> r2 = r2.f17138b
            Kc.v r2 = r2.a(r3, r0, r5, r6)
            boolean r5 = r2.equals(r0)
            if (r5 == 0) goto L40
            r2.b()
            return r4
        L40:
            android.content.res.Resources r3 = r3.getResources()
            Rc.v r4 = new Rc.v
            r4.<init>(r3, r2)
            return r4
    }

    @Override // Ic.f
    public final void b(java.security.MessageDigest r1) {
            r0 = this;
            Ic.m<android.graphics.Bitmap> r0 = r0.f17138b
            r0.b(r1)
            return
    }

    @Override // Ic.f
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Rc.p
            if (r0 == 0) goto Lf
            Rc.p r2 = (Rc.p) r2
            Ic.m<android.graphics.Bitmap> r1 = r1.f17138b
            Ic.m<android.graphics.Bitmap> r2 = r2.f17138b
            boolean r1 = r1.equals(r2)
            return r1
        Lf:
            r1 = 0
            return r1
    }

    @Override // Ic.f
    public final int hashCode() {
            r0 = this;
            Ic.m<android.graphics.Bitmap> r0 = r0.f17138b
            int r0 = r0.hashCode()
            return r0
    }
}
