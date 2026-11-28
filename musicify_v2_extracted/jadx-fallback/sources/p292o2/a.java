package p292o2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static void a(android.graphics.drawable.Drawable r0, int r1) {
            r0.setTint(r1)
            return
    }

    public static <T extends android.graphics.drawable.Drawable> T b(android.graphics.drawable.Drawable r1) {
            boolean r0 = r1 instanceof p292o2.c
            if (r0 == 0) goto La
            o2.c r1 = (p292o2.c) r1
            android.graphics.drawable.Drawable r1 = r1.a()
        La:
            return r1
    }
}
