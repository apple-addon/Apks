package Vc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Ic.m<Vc.c> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.m<android.graphics.Bitmap> f24130b;

    public e(Ic.m<android.graphics.Bitmap> r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "Argument must not be null"
            P0.o.h(r2, r0)
            r1.f24130b = r2
            return
    }

    @Override // Ic.m
    public final Kc.v<Vc.c> a(android.content.Context r5, Kc.v<Vc.c> r6, int r7, int r8) {
            r4 = this;
            java.lang.Object r0 = r6.get()
            Vc.c r0 = (Vc.c) r0
            com.bumptech.glide.c r1 = com.bumptech.glide.c.a(r5)
            Lc.b r1 = r1.f52344a
            Vc.c$a r2 = r0.f24119a
            Vc.f r2 = r2.f24129a
            android.graphics.Bitmap r2 = r2.l
            Rc.e r3 = new Rc.e
            r3.<init>(r1, r2)
            Ic.m<android.graphics.Bitmap> r4 = r4.f24130b
            Kc.v r5 = r4.a(r5, r3, r7, r8)
            boolean r7 = r3.equals(r5)
            if (r7 != 0) goto L26
            r3.b()
        L26:
            java.lang.Object r5 = r5.get()
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            Vc.c$a r7 = r0.f24119a
            Vc.f r7 = r7.f24129a
            r7.c(r4, r5)
            return r6
    }

    @Override // Ic.f
    public final void b(java.security.MessageDigest r1) {
            r0 = this;
            Ic.m<android.graphics.Bitmap> r0 = r0.f24130b
            r0.b(r1)
            return
    }

    @Override // Ic.f
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Vc.e
            if (r0 == 0) goto Lf
            Vc.e r2 = (Vc.e) r2
            Ic.m<android.graphics.Bitmap> r1 = r1.f24130b
            Ic.m<android.graphics.Bitmap> r2 = r2.f24130b
            boolean r1 = r1.equals(r2)
            return r1
        Lf:
            r1 = 0
            return r1
    }

    @Override // Ic.f
    public final int hashCode() {
            r0 = this;
            Ic.m<android.graphics.Bitmap> r0 = r0.f24130b
            int r0 = r0.hashCode()
            return r0
    }
}
