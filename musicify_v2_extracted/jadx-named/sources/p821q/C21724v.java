package p821q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;
import p701j.C19253a;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: q.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21724v extends C21720r {

    /* JADX INFO: renamed from: d */
    public final C21723u f70568d;

    /* JADX INFO: renamed from: e */
    public Drawable f70569e;

    /* JADX INFO: renamed from: f */
    public ColorStateList f70570f;

    /* JADX INFO: renamed from: g */
    public PorterDuff.Mode f70571g;

    /* JADX INFO: renamed from: h */
    public boolean f70572h;

    /* JADX INFO: renamed from: i */
    public boolean f70573i;

    public C21724v(C21723u c21723u) {
        super(c21723u);
        this.f70570f = null;
        this.f70571g = null;
        this.f70572h = false;
        this.f70573i = false;
        this.f70568d = c21723u;
    }

    @Override // p821q.C21720r
    /* JADX INFO: renamed from: a */
    public final void mo28424a(AttributeSet attributeSet, int i10) {
        super.mo28424a(attributeSet, i10);
        C21723u c21723u = this.f70568d;
        Context context = c21723u.getContext();
        int[] iArr = C19253a.f61518g;
        C21695X c21695xM28380f = C21695X.m28380f(context, attributeSet, iArr, i10);
        Context context2 = c21723u.getContext();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.i.m30959b(c21723u, context2, iArr, attributeSet, c21695xM28380f.f70481b, i10, 0);
        Drawable drawableM28383c = c21695xM28380f.m28383c(0);
        if (drawableM28383c != null) {
            c21723u.setThumb(drawableM28383c);
        }
        Drawable drawableM28382b = c21695xM28380f.m28382b(1);
        Drawable drawable = this.f70569e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f70569e = drawableM28382b;
        if (drawableM28382b != null) {
            drawableM28382b.setCallback(c21723u);
            drawableM28382b.setLayoutDirection(c21723u.getLayoutDirection());
            if (drawableM28382b.isStateful()) {
                drawableM28382b.setState(c21723u.getDrawableState());
            }
            m28428c();
        }
        c21723u.invalidate();
        TypedArray typedArray = c21695xM28380f.f70481b;
        if (typedArray.hasValue(3)) {
            this.f70571g = C21678F.m28338c(typedArray.getInt(3, -1), this.f70571g);
            this.f70573i = true;
        }
        if (typedArray.hasValue(2)) {
            this.f70570f = c21695xM28380f.m28381a(2);
            this.f70572h = true;
        }
        c21695xM28380f.m28385g();
        m28428c();
    }

    /* JADX INFO: renamed from: c */
    public final void m28428c() {
        Drawable drawable = this.f70569e;
        if (drawable != null) {
            if (this.f70572h || this.f70573i) {
                Drawable drawableMutate = drawable.mutate();
                this.f70569e = drawableMutate;
                if (this.f70572h) {
                    drawableMutate.setTintList(this.f70570f);
                }
                if (this.f70573i) {
                    this.f70569e.setTintMode(this.f70571g);
                }
                if (this.f70569e.isStateful()) {
                    this.f70569e.setState(this.f70568d.getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m28429d(Canvas canvas) {
        if (this.f70569e != null) {
            C21723u c21723u = this.f70568d;
            int max = c21723u.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f70569e.getIntrinsicWidth();
                int intrinsicHeight = this.f70569e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f70569e.setBounds(-i10, -i11, i10, i11);
                float width = ((c21723u.getWidth() - c21723u.getPaddingLeft()) - c21723u.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(c21723u.getPaddingLeft(), c21723u.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f70569e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
