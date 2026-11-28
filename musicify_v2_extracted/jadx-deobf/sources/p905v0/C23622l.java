package p905v0;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import p438V0.C7017y;

/* JADX INFO: renamed from: v0.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23622l extends RippleDrawable {

    /* JADX INFO: renamed from: a */
    public final boolean f78900a;

    /* JADX INFO: renamed from: b */
    public C7017y f78901b;

    /* JADX INFO: renamed from: c */
    public Integer f78902c;

    /* JADX INFO: renamed from: d */
    public boolean f78903d;

    public C23622l(boolean z10) {
        super(ColorStateList.valueOf(-16777216), null, z10 ? new ColorDrawable(-1) : null);
        this.f78900a = z10;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.f78900a) {
            this.f78903d = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.f78903d = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.f78903d;
    }
}
