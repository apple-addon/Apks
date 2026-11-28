package p292o2;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static void a(Drawable drawable, int i10) {
        drawable.setTint(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends Drawable> T b(Drawable drawable) {
        return drawable instanceof c ? (T) ((c) drawable).a() : drawable;
    }
}
