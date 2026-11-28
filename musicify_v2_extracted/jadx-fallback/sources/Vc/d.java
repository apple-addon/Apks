package Vc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends Tc.c<Vc.c> {
    @Override // Tc.c, Kc.r
    public final void a() {
            r0 = this;
            T extends android.graphics.drawable.Drawable r0 = r0.f21451a
            Vc.c r0 = (Vc.c) r0
            Vc.c$a r0 = r0.f24119a
            Vc.f r0 = r0.f24129a
            android.graphics.Bitmap r0 = r0.l
            r0.prepareToDraw()
            return
    }

    @Override // Kc.v
    public final void b() {
            r6 = this;
            T extends android.graphics.drawable.Drawable r6 = r6.f21451a
            Vc.c r6 = (Vc.c) r6
            r6.stop()
            r0 = 1
            r6.f24122d = r0
            Vc.c$a r6 = r6.f24119a
            Vc.f r6 = r6.f24129a
            java.util.ArrayList r1 = r6.f24133c
            r1.clear()
            android.graphics.Bitmap r1 = r6.l
            r2 = 0
            if (r1 == 0) goto L1f
            Lc.b r3 = r6.f24135e
            r3.c(r1)
            r6.l = r2
        L1f:
            r1 = 0
            r6.f24136f = r1
            Vc.f$a r1 = r6.f24139i
            com.bumptech.glide.l r3 = r6.f24134d
            if (r1 == 0) goto L2d
            r3.n(r1)
            r6.f24139i = r2
        L2d:
            Vc.f$a r1 = r6.f24141k
            if (r1 == 0) goto L36
            r3.n(r1)
            r6.f24141k = r2
        L36:
            Vc.f$a r1 = r6.f24143n
            if (r1 == 0) goto L3f
            r3.n(r1)
            r6.f24143n = r2
        L3f:
            Gc.e r1 = r6.f24131a
            r1.l = r2
            byte[] r3 = r1.f5288i
            Gc.a$a r4 = r1.f5282c
            if (r3 == 0) goto L54
            r5 = r4
            Vc.b r5 = (Vc.b) r5
            Lc.g r5 = r5.f24118b
            if (r5 != 0) goto L51
            goto L54
        L51:
            r5.h(r3)
        L54:
            int[] r3 = r1.f5289j
            if (r3 == 0) goto L63
            r5 = r4
            Vc.b r5 = (Vc.b) r5
            Lc.g r5 = r5.f24118b
            if (r5 != 0) goto L60
            goto L63
        L60:
            r5.h(r3)
        L63:
            android.graphics.Bitmap r3 = r1.f5291m
            if (r3 == 0) goto L6f
            r5 = r4
            Vc.b r5 = (Vc.b) r5
            Lc.b r5 = r5.f24117a
            r5.c(r3)
        L6f:
            r1.f5291m = r2
            r1.f5283d = r2
            r1.f5297s = r2
            byte[] r1 = r1.f5284e
            if (r1 == 0) goto L83
            Vc.b r4 = (Vc.b) r4
            Lc.g r2 = r4.f24118b
            if (r2 != 0) goto L80
            goto L83
        L80:
            r2.h(r1)
        L83:
            r6.f24140j = r0
            return
    }

    @Override // Kc.v
    public final java.lang.Class<Vc.c> c() {
            r0 = this;
            java.lang.Class<Vc.c> r0 = Vc.c.class
            return r0
    }

    @Override // Kc.v
    public final int getSize() {
            r3 = this;
            T extends android.graphics.drawable.Drawable r3 = r3.f21451a
            Vc.c r3 = (Vc.c) r3
            Vc.c$a r3 = r3.f24119a
            Vc.f r3 = r3.f24129a
            Gc.e r0 = r3.f24131a
            java.nio.ByteBuffer r1 = r0.f5283d
            int r1 = r1.limit()
            byte[] r2 = r0.f5288i
            int r2 = r2.length
            int r1 = r1 + r2
            int[] r0 = r0.f5289j
            int r0 = r0.length
            int r0 = r0 * 4
            int r0 = r0 + r1
            int r3 = r3.f24144o
            int r0 = r0 + r3
            return r0
    }
}
