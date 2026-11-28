package p821q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: renamed from: q.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C21717o extends ImageView {

    /* JADX INFO: renamed from: a */
    public final C21704d f70556a;

    /* JADX INFO: renamed from: b */
    public final C21716n f70557b;

    /* JADX INFO: renamed from: c */
    public boolean f70558c;

    public C21717o(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C21704d c21704d = this.f70556a;
        if (c21704d != null) {
            c21704d.m28392a();
        }
        C21716n c21716n = this.f70557b;
        if (c21716n != null) {
            c21716n.m28421a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C21704d c21704d = this.f70556a;
        if (c21704d != null) {
            return c21704d.m28393b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C21704d c21704d = this.f70556a;
        if (c21704d != null) {
            return c21704d.m28394c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C21693V c21693v;
        C21716n c21716n = this.f70557b;
        if (c21716n == null || (c21693v = c21716n.f70554b) == null) {
            return null;
        }
        return c21693v.f70476a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C21693V c21693v;
        C21716n c21716n = this.f70557b;
        if (c21716n == null || (c21693v = c21716n.f70554b) == null) {
            return null;
        }
        return c21693v.f70477b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(this.f70557b.f70553a.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C21704d c21704d = this.f70556a;
        if (c21704d != null) {
            c21704d.m28396e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C21704d c21704d = this.f70556a;
        if (c21704d != null) {
            c21704d.m28397f(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C21716n c21716n = this.f70557b;
        if (c21716n != null) {
            c21716n.m28421a();
        }
    }

    @Override // android.widget.ImageView, com.apple.android.music.common.InterfaceC11819b
    public void setImageDrawable(Drawable drawable) {
        C21716n c21716n = this.f70557b;
        if (c21716n != null && drawable != null && !this.f70558c) {
            c21716n.f70555c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (c21716n != null) {
            c21716n.m28421a();
            if (this.f70558c) {
                return;
            }
            ImageView imageView = c21716n.f70553a;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(c21716n.f70555c);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i10) {
        super.setImageLevel(i10);
        this.f70558c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        C21716n c21716n = this.f70557b;
        if (c21716n != null) {
            c21716n.m28423c(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C21716n c21716n = this.f70557b;
        if (c21716n != null) {
            c21716n.m28421a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C21704d c21704d = this.f70556a;
        if (c21704d != null) {
            c21704d.m28399h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C21704d c21704d = this.f70556a;
        if (c21704d != null) {
            c21704d.m28400i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C21716n c21716n = this.f70557b;
        if (c21716n != null) {
            if (c21716n.f70554b == null) {
                c21716n.f70554b = new C21693V();
            }
            C21693V c21693v = c21716n.f70554b;
            c21693v.f70476a = colorStateList;
            c21693v.f70479d = true;
            c21716n.m28421a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C21716n c21716n = this.f70557b;
        if (c21716n != null) {
            if (c21716n.f70554b == null) {
                c21716n.f70554b = new C21693V();
            }
            C21693V c21693v = c21716n.f70554b;
            c21693v.f70477b = mode;
            c21693v.f70478c = true;
            c21716n.m28421a();
        }
    }

    public C21717o(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21717o(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C21692U.m28378a(context);
        this.f70558c = false;
        C21690S.m28373a(this, getContext());
        C21704d c21704d = new C21704d(this);
        this.f70556a = c21704d;
        c21704d.m28395d(attributeSet, i10);
        C21716n c21716n = new C21716n(this);
        this.f70557b = c21716n;
        c21716n.m28422b(attributeSet, i10);
    }
}
