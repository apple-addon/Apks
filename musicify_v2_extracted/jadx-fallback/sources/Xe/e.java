package Xe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends android.util.Property<android.graphics.drawable.Drawable, java.lang.Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Xe.e f26362a = null;

    static {
            Xe.e r0 = new Xe.e
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            java.lang.String r2 = "drawableAlphaCompat"
            r0.<init>(r1, r2)
            java.util.WeakHashMap r1 = new java.util.WeakHashMap
            r1.<init>()
            Xe.e.f26362a = r0
            return
    }

    @Override // android.util.Property
    public final java.lang.Integer get(android.graphics.drawable.Drawable r1) {
            r0 = this;
            android.graphics.drawable.Drawable r1 = (android.graphics.drawable.Drawable) r1
            int r0 = r1.getAlpha()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    @Override // android.util.Property
    public final void set(android.graphics.drawable.Drawable r1, java.lang.Integer r2) {
            r0 = this;
            android.graphics.drawable.Drawable r1 = (android.graphics.drawable.Drawable) r1
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r0 = r2.intValue()
            r1.setAlpha(r0)
            return
    }
}
