package p428v0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends android.graphics.drawable.RippleDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f77144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V0.C2558y f77145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Integer f77146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f77147d;

    public l(boolean r5) {
            r4 = this;
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            r1 = 0
            if (r5 == 0) goto L10
            android.graphics.drawable.ColorDrawable r2 = new android.graphics.drawable.ColorDrawable
            r3 = -1
            r2.<init>(r3)
            goto L11
        L10:
            r2 = r1
        L11:
            r4.<init>(r0, r1, r2)
            r4.f77144a = r5
            return
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final android.graphics.Rect getDirtyBounds() {
            r2 = this;
            boolean r0 = r2.f77144a
            if (r0 != 0) goto L7
            r0 = 1
            r2.f77147d = r0
        L7:
            android.graphics.Rect r0 = super.getDirtyBounds()
            r1 = 0
            r2.f77147d = r1
            return r0
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
            r0 = this;
            boolean r0 = r0.f77147d
            return r0
    }
}
