package p480X2;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: X2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7602e implements InterfaceC7594E {

    /* JADX INFO: renamed from: a */
    public final Bitmap f25856a;

    public C7602e(Bitmap bitmap) {
        this.f25856a = bitmap;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BitmapImageProvider(bitmap=Bitmap(");
        Bitmap bitmap = this.f25856a;
        sb2.append(bitmap.getWidth());
        sb2.append("px x ");
        sb2.append(bitmap.getHeight());
        sb2.append("px))");
        return sb2.toString();
    }
}
