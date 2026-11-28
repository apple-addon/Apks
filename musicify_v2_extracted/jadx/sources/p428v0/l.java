package p428v0;

import V0.C2558y;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends RippleDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f77144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C2558y f77145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f77146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f77147d;

    public l(boolean z10) {
        super(ColorStateList.valueOf(-16777216), null, z10 ? new ColorDrawable(-1) : null);
        this.f77144a = z10;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.f77144a) {
            this.f77147d = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.f77147d = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.f77147d;
    }
}
