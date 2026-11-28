package p330q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;
import p191j.a;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: renamed from: q.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5742v extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C5741u f68873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f68874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f68875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f68876g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f68877h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f68878i;

    public C5742v(C5741u c5741u) {
        super(c5741u);
        this.f68875f = null;
        this.f68876g = null;
        this.f68877h = false;
        this.f68878i = false;
        this.f68873d = c5741u;
    }

    @Override // p330q.r
    public final void a(AttributeSet attributeSet, int i10) {
        super.a(attributeSet, i10);
        C5741u c5741u = this.f68873d;
        Context context = c5741u.getContext();
        int[] iArr = a.f59950g;
        X xF = X.f(context, attributeSet, iArr, i10);
        Context context2 = c5741u.getContext();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.i.b(c5741u, context2, iArr, attributeSet, xF.f68786b, i10, 0);
        Drawable drawableC = xF.c(0);
        if (drawableC != null) {
            c5741u.setThumb(drawableC);
        }
        Drawable drawableB = xF.b(1);
        Drawable drawable = this.f68874e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f68874e = drawableB;
        if (drawableB != null) {
            drawableB.setCallback(c5741u);
            drawableB.setLayoutDirection(c5741u.getLayoutDirection());
            if (drawableB.isStateful()) {
                drawableB.setState(c5741u.getDrawableState());
            }
            c();
        }
        c5741u.invalidate();
        TypedArray typedArray = xF.f68786b;
        if (typedArray.hasValue(3)) {
            this.f68876g = F.c(typedArray.getInt(3, -1), this.f68876g);
            this.f68878i = true;
        }
        if (typedArray.hasValue(2)) {
            this.f68875f = xF.a(2);
            this.f68877h = true;
        }
        xF.g();
        c();
    }

    public final void c() {
        Drawable drawable = this.f68874e;
        if (drawable != null) {
            if (this.f68877h || this.f68878i) {
                Drawable drawableMutate = drawable.mutate();
                this.f68874e = drawableMutate;
                if (this.f68877h) {
                    drawableMutate.setTintList(this.f68875f);
                }
                if (this.f68878i) {
                    this.f68874e.setTintMode(this.f68876g);
                }
                if (this.f68874e.isStateful()) {
                    this.f68874e.setState(this.f68873d.getDrawableState());
                }
            }
        }
    }

    public final void d(Canvas canvas) {
        if (this.f68874e != null) {
            C5741u c5741u = this.f68873d;
            int max = c5741u.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f68874e.getIntrinsicWidth();
                int intrinsicHeight = this.f68874e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f68874e.setBounds(-i10, -i11, i10, i11);
                float width = ((c5741u.getWidth() - c5741u.getPaddingLeft()) - c5741u.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(c5741u.getPaddingLeft(), c5741u.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f68874e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
