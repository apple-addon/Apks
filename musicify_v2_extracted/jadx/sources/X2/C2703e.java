package X2;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: X2.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2703e implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f25511a;

    public C2703e(Bitmap bitmap) {
        this.f25511a = bitmap;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BitmapImageProvider(bitmap=Bitmap(");
        Bitmap bitmap = this.f25511a;
        sb2.append(bitmap.getWidth());
        sb2.append("px x ");
        sb2.append(bitmap.getHeight());
        sb2.append("px))");
        return sb2.toString();
    }
}
