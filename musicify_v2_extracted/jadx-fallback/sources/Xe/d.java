package Xe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends android.util.Property<android.view.ViewGroup, java.lang.Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Xe.d f26361a = null;

    static {
            Xe.d r0 = new Xe.d
            java.lang.Class<java.lang.Float> r1 = java.lang.Float.class
            java.lang.String r2 = "childrenAlpha"
            r0.<init>(r1, r2)
            Xe.d.f26361a = r0
            return
    }

    @Override // android.util.Property
    public final java.lang.Float get(android.view.ViewGroup r1) {
            r0 = this;
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r0 = 2131363846(0x7f0a0806, float:1.8347512E38)
            java.lang.Object r0 = r1.getTag(r0)
            java.lang.Float r0 = (java.lang.Float) r0
            if (r0 == 0) goto Le
            return r0
        Le:
            r0 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
    }

    @Override // android.util.Property
    public final void set(android.view.ViewGroup r3, java.lang.Float r4) {
            r2 = this;
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            java.lang.Float r4 = (java.lang.Float) r4
            float r2 = r4.floatValue()
            r0 = 2131363846(0x7f0a0806, float:1.8347512E38)
            r3.setTag(r0, r4)
            int r4 = r3.getChildCount()
            r0 = 0
        L13:
            if (r0 >= r4) goto L1f
            android.view.View r1 = r3.getChildAt(r0)
            r1.setAlpha(r2)
            int r0 = r0 + 1
            goto L13
        L1f:
            return
    }
}
