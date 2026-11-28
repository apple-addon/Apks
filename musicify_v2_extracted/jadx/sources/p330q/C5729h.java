package p330q;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: q.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5729h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5728g f68826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f68827b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f68828c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f68829d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f68830e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f68831f;

    public C5729h(C5728g c5728g) {
        this.f68826a = c5728g;
    }

    public final void a() {
        C5728g c5728g = this.f68826a;
        Drawable checkMarkDrawable = c5728g.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f68829d || this.f68830e) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.f68829d) {
                    drawableMutate.setTintList(this.f68827b);
                }
                if (this.f68830e) {
                    drawableMutate.setTintMode(this.f68828c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(c5728g.getDrawableState());
                }
                c5728g.setCheckMarkDrawable(drawableMutate);
            }
        }
    }
}
