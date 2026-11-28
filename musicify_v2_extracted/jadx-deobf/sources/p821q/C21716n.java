package p821q;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import java.util.WeakHashMap;
import p041Bj.C0433a;
import p701j.C19253a;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: q.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21716n {

    /* JADX INFO: renamed from: a */
    public final ImageView f70553a;

    /* JADX INFO: renamed from: b */
    public C21693V f70554b;

    /* JADX INFO: renamed from: c */
    public int f70555c = 0;

    public C21716n(ImageView imageView) {
        this.f70553a = imageView;
    }

    /* JADX INFO: renamed from: a */
    public final void m28421a() {
        C21693V c21693v;
        ImageView imageView = this.f70553a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            C21678F.m28336a(drawable);
        }
        if (drawable == null || (c21693v = this.f70554b) == null) {
            return;
        }
        C21712j.m28409e(drawable, c21693v, imageView.getDrawableState());
    }

    /* JADX INFO: renamed from: b */
    public final void m28422b(AttributeSet attributeSet, int i10) {
        int resourceId;
        ImageView imageView = this.f70553a;
        Context context = imageView.getContext();
        int[] iArr = C19253a.f61517f;
        C21695X c21695xM28380f = C21695X.m28380f(context, attributeSet, iArr, i10);
        Context context2 = imageView.getContext();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.i.m30959b(imageView, context2, iArr, attributeSet, c21695xM28380f.f70481b, i10, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = c21695xM28380f.f70481b;
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = C0433a.m810f(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                C21678F.m28336a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(c21695xM28380f.m28381a(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(C21678F.m28338c(typedArray.getInt(3, -1), null));
            }
        } finally {
            c21695xM28380f.m28385g();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m28423c(int i10) {
        ImageView imageView = this.f70553a;
        if (i10 != 0) {
            Drawable drawableM810f = C0433a.m810f(imageView.getContext(), i10);
            if (drawableM810f != null) {
                C21678F.m28336a(drawableM810f);
            }
            imageView.setImageDrawable(drawableM810f);
        } else {
            imageView.setImageDrawable(null);
        }
        m28421a();
    }
}
