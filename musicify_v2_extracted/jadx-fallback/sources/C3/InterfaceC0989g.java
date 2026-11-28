package C3;

/* JADX INFO: renamed from: C3.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0989g {
    default Zf.q<android.graphics.Bitmap> a(p509z3.y r2) {
            r1 = this;
            byte[] r0 = r2.f87179k
            if (r0 == 0) goto L9
            Zf.q r1 = r1.c(r0)
            return r1
        L9:
            android.net.Uri r2 = r2.f87181n
            if (r2 == 0) goto L12
            Zf.q r1 = r1.b(r2)
            return r1
        L12:
            r1 = 0
            return r1
    }

    Zf.q<android.graphics.Bitmap> b(android.net.Uri r1);

    Zf.q<android.graphics.Bitmap> c(byte[] r1);
}
