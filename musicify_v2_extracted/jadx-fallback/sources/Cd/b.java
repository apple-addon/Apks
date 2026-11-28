package Cd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements android.graphics.drawable.Drawable.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Cd.a f2128a;

    public b(Cd.a r1) {
            r0 = this;
            r0.<init>()
            r0.f2128a = r1
            return
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(android.graphics.drawable.Drawable r3) {
            r2 = this;
            java.lang.String r0 = "d"
            kotlin.jvm.internal.l.g(r3, r0)
            Cd.a r2 = r2.f2128a
            z0.C0 r3 = r2.f2123g
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            int r3 = r3 + 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            z0.C0 r0 = r2.f2123g
            r0.setValue(r3)
            java.lang.Object r3 = Cd.c.f2129a
            android.graphics.drawable.Drawable r3 = r2.f2122f
            int r0 = r3.getIntrinsicWidth()
            if (r0 < 0) goto L3d
            int r0 = r3.getIntrinsicHeight()
            if (r0 < 0) goto L3d
            int r0 = r3.getIntrinsicWidth()
            float r0 = (float) r0
            int r3 = r3.getIntrinsicHeight()
            float r3 = (float) r3
            long r0 = J2.a.b(r0, r3)
            goto L42
        L3d:
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
        L42:
            U0.f r3 = new U0.f
            r3.<init>(r0)
            z0.C0 r2 = r2.f2124h
            r2.setValue(r3)
            return
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(android.graphics.drawable.Drawable r1, java.lang.Runnable r2, long r3) {
            r0 = this;
            java.lang.String r0 = "d"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "what"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = Cd.c.f2129a
            java.lang.Object r0 = r0.getValue()
            android.os.Handler r0 = (android.os.Handler) r0
            r0.postAtTime(r2, r3)
            return
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(android.graphics.drawable.Drawable r1, java.lang.Runnable r2) {
            r0 = this;
            java.lang.String r0 = "d"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "what"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = Cd.c.f2129a
            java.lang.Object r0 = r0.getValue()
            android.os.Handler r0 = (android.os.Handler) r0
            r0.removeCallbacks(r2)
            return
    }
}
