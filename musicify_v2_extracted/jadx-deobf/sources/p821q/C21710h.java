package p821q;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: q.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21710h {

    /* JADX INFO: renamed from: a */
    public final C21709g f70521a;

    /* JADX INFO: renamed from: b */
    public ColorStateList f70522b = null;

    /* JADX INFO: renamed from: c */
    public PorterDuff.Mode f70523c = null;

    /* JADX INFO: renamed from: d */
    public boolean f70524d = false;

    /* JADX INFO: renamed from: e */
    public boolean f70525e = false;

    /* JADX INFO: renamed from: f */
    public boolean f70526f;

    public C21710h(C21709g c21709g) {
        this.f70521a = c21709g;
    }

    /* JADX INFO: renamed from: a */
    public final void m28403a() {
        C21709g c21709g = this.f70521a;
        Drawable checkMarkDrawable = c21709g.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f70524d || this.f70525e) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.f70524d) {
                    drawableMutate.setTintList(this.f70522b);
                }
                if (this.f70525e) {
                    drawableMutate.setTintMode(this.f70523c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(c21709g.getDrawableState());
                }
                c21709g.setCheckMarkDrawable(drawableMutate);
            }
        }
    }
}
