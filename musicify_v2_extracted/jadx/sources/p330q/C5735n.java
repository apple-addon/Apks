package p330q;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import java.util.WeakHashMap;
import p191j.a;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: renamed from: q.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5735n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f68858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V f68859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68860c = 0;

    public C5735n(ImageView imageView) {
        this.f68858a = imageView;
    }

    public final void a() {
        V v9;
        ImageView imageView = this.f68858a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            F.a(drawable);
        }
        if (drawable == null || (v9 = this.f68859b) == null) {
            return;
        }
        C5731j.e(drawable, v9, imageView.getDrawableState());
    }

    public final void b(AttributeSet attributeSet, int i10) {
        int resourceId;
        ImageView imageView = this.f68858a;
        Context context = imageView.getContext();
        int[] iArr = a.f59949f;
        X xF = X.f(context, attributeSet, iArr, i10);
        Context context2 = imageView.getContext();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.i.b(imageView, context2, iArr, attributeSet, xF.f68786b, i10, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = xF.f68786b;
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = Bj.a.f(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                F.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(xF.a(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(F.c(typedArray.getInt(3, -1), null));
            }
        } finally {
            xF.g();
        }
    }

    public final void c(int i10) {
        ImageView imageView = this.f68858a;
        if (i10 != 0) {
            Drawable drawableF = Bj.a.f(imageView.getContext(), i10);
            if (drawableF != null) {
                F.a(drawableF);
            }
            imageView.setImageDrawable(drawableF);
        } else {
            imageView.setImageDrawable(null);
        }
        a();
    }
}
