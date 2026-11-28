package p787o2;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: o2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21040a {
    /* JADX INFO: renamed from: a */
    public static void m27803a(Drawable drawable, int i10) {
        drawable.setTint(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static <T extends Drawable> T m27804b(Drawable drawable) {
        return drawable instanceof InterfaceC21042c ? (T) ((InterfaceC21042c) drawable).m27807a() : drawable;
    }
}
