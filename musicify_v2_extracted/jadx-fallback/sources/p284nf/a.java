package p284nf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: nf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0780a {
        public static void a(android.graphics.Outline r0, android.graphics.Path r1) {
                r0.setPath(r1)
                return
        }
    }

    public static android.content.res.ColorStateList a(android.graphics.drawable.Drawable r1) {
            boolean r0 = r1 instanceof android.graphics.drawable.ColorDrawable
            if (r0 == 0) goto Lf
            android.graphics.drawable.ColorDrawable r1 = (android.graphics.drawable.ColorDrawable) r1
            int r1 = r1.getColor()
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            return r1
        Lf:
            boolean r0 = r1 instanceof android.graphics.drawable.ColorStateListDrawable
            if (r0 == 0) goto L1a
            android.graphics.drawable.ColorStateListDrawable r1 = (android.graphics.drawable.ColorStateListDrawable) r1
            android.content.res.ColorStateList r1 = r1.getColorStateList()
            return r1
        L1a:
            r1 = 0
            return r1
    }
}
