package Rc;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f17140b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(Ic.f.f7587a);

    @Override // Ic.f
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f17140b);
    }

    @Override // Rc.f
    public final Bitmap c(Lc.b bVar, Bitmap bitmap, int i10, int i11) {
        return B.b(bVar, bitmap, i10, i11);
    }

    @Override // Ic.f
    public final boolean equals(Object obj) {
        return obj instanceof r;
    }

    @Override // Ic.f
    public final int hashCode() {
        return 1572326941;
    }
}
