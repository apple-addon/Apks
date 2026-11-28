package p330q;

/* JADX INFO: renamed from: q.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5723b extends android.graphics.drawable.Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.widget.ActionBarContainer f68803a;

    public C5723b(androidx.appcompat.widget.ActionBarContainer r1) {
            r0 = this;
            r0.<init>()
            r0.f68803a = r1
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r2) {
            r1 = this;
            androidx.appcompat.widget.ActionBarContainer r1 = r1.f68803a
            boolean r0 = r1.f29523h
            if (r0 == 0) goto Le
            android.graphics.drawable.Drawable r1 = r1.f29522g
            if (r1 == 0) goto L20
            r1.draw(r2)
            return
        Le:
            android.graphics.drawable.Drawable r0 = r1.f29520e
            if (r0 == 0) goto L15
            r0.draw(r2)
        L15:
            android.graphics.drawable.Drawable r0 = r1.f29521f
            if (r0 == 0) goto L20
            boolean r1 = r1.f29524j
            if (r1 == 0) goto L20
            r0.draw(r2)
        L20:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(android.graphics.Outline r2) {
            r1 = this;
            androidx.appcompat.widget.ActionBarContainer r1 = r1.f68803a
            boolean r0 = r1.f29523h
            if (r0 == 0) goto L10
            android.graphics.drawable.Drawable r0 = r1.f29522g
            if (r0 == 0) goto L17
            android.graphics.drawable.Drawable r1 = r1.f29520e
            r1.getOutline(r2)
            return
        L10:
            android.graphics.drawable.Drawable r1 = r1.f29520e
            if (r1 == 0) goto L17
            r1.getOutline(r2)
        L17:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r1) {
            r0 = this;
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(android.graphics.ColorFilter r1) {
            r0 = this;
            return
    }
}
