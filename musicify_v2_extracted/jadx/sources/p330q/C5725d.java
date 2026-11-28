package p330q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;
import p191j.a;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: renamed from: q.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5725d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f68809a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f68812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public V f68813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public V f68814f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68811c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5731j f68810b = C5731j.a();

    public C5725d(View view) {
        this.f68809a = view;
    }

    public final void a() {
        View view = this.f68809a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.f68812d != null) {
                if (this.f68814f == null) {
                    this.f68814f = new V();
                }
                V v9 = this.f68814f;
                v9.f68781a = null;
                v9.f68784d = false;
                v9.f68782b = null;
                v9.f68783c = false;
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                ColorStateList colorStateListB = E.d.b(view);
                if (colorStateListB != null) {
                    v9.f68784d = true;
                    v9.f68781a = colorStateListB;
                }
                PorterDuff.Mode modeC = E.d.c(view);
                if (modeC != null) {
                    v9.f68783c = true;
                    v9.f68782b = modeC;
                }
                if (v9.f68784d || v9.f68783c) {
                    C5731j.e(background, v9, view.getDrawableState());
                    return;
                }
            }
            V v10 = this.f68813e;
            if (v10 != null) {
                C5731j.e(background, v10, view.getDrawableState());
                return;
            }
            V v11 = this.f68812d;
            if (v11 != null) {
                C5731j.e(background, v11, view.getDrawableState());
            }
        }
    }

    public final ColorStateList b() {
        V v9 = this.f68813e;
        if (v9 != null) {
            return v9.f68781a;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        V v9 = this.f68813e;
        if (v9 != null) {
            return v9.f68782b;
        }
        return null;
    }

    public final void d(AttributeSet attributeSet, int i10) {
        ColorStateList colorStateListF;
        View view = this.f68809a;
        Context context = view.getContext();
        int[] iArr = a.f59942B;
        X xF = X.f(context, attributeSet, iArr, i10);
        TypedArray typedArray = xF.f68786b;
        View view2 = this.f68809a;
        Context context2 = view2.getContext();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.i.b(view2, context2, iArr, attributeSet, xF.f68786b, i10, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.f68811c = typedArray.getResourceId(0, -1);
                C5731j c5731j = this.f68810b;
                Context context3 = view.getContext();
                int i11 = this.f68811c;
                synchronized (c5731j) {
                    colorStateListF = c5731j.f68840a.f(context3, i11);
                }
                if (colorStateListF != null) {
                    g(colorStateListF);
                }
            }
            if (typedArray.hasValue(1)) {
                E.d.i(view, xF.a(1));
            }
            if (typedArray.hasValue(2)) {
                E.d.j(view, F.c(typedArray.getInt(2, -1), null));
            }
            xF.g();
        } catch (Throwable th2) {
            xF.g();
            throw th2;
        }
    }

    public final void e() {
        this.f68811c = -1;
        g(null);
        a();
    }

    public final void f(int i10) {
        ColorStateList colorStateListF;
        this.f68811c = i10;
        C5731j c5731j = this.f68810b;
        if (c5731j != null) {
            Context context = this.f68809a.getContext();
            synchronized (c5731j) {
                colorStateListF = c5731j.f68840a.f(context, i10);
            }
        } else {
            colorStateListF = null;
        }
        g(colorStateListF);
        a();
    }

    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f68812d == null) {
                this.f68812d = new V();
            }
            V v9 = this.f68812d;
            v9.f68781a = colorStateList;
            v9.f68784d = true;
        } else {
            this.f68812d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (this.f68813e == null) {
            this.f68813e = new V();
        }
        V v9 = this.f68813e;
        v9.f68781a = colorStateList;
        v9.f68784d = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.f68813e == null) {
            this.f68813e = new V();
        }
        V v9 = this.f68813e;
        v9.f68782b = mode;
        v9.f68783c = true;
        a();
    }
}
