package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y implements Ic.k<android.net.Uri, android.graphics.Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Tc.e f17165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lc.b f17166b;

    public y(Tc.e r1, Lc.b r2) {
            r0 = this;
            r0.<init>()
            r0.f17165a = r1
            r0.f17166b = r2
            return
    }

    @Override // Ic.k
    public final boolean a(android.net.Uri r1, Ic.i r2) throws java.io.IOException {
            r0 = this;
            android.net.Uri r1 = (android.net.Uri) r1
            java.lang.String r0 = "android.resource"
            java.lang.String r1 = r1.getScheme()
            boolean r0 = r0.equals(r1)
            return r0
    }

    @Override // Ic.k
    public final Kc.v<android.graphics.Bitmap> b(android.net.Uri r2, int r3, int r4, Ic.i r5) throws java.io.IOException {
            r1 = this;
            android.net.Uri r2 = (android.net.Uri) r2
            Tc.e r0 = r1.f17165a
            Kc.v r2 = r0.c(r2, r5)
            if (r2 != 0) goto Lc
            r1 = 0
            return r1
        Lc:
            Tc.c r2 = (Tc.c) r2
            java.lang.Object r2 = r2.get()
            android.graphics.drawable.Drawable r2 = (android.graphics.drawable.Drawable) r2
            Lc.b r1 = r1.f17166b
            Rc.e r1 = Rc.o.a(r1, r2, r3, r4)
            return r1
    }
}
