package p330q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: renamed from: q.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5736o extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5725d f68861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5735n f68862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f68863c;

    public C5736o(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C5725d c5725d = this.f68861a;
        if (c5725d != null) {
            c5725d.a();
        }
        C5735n c5735n = this.f68862b;
        if (c5735n != null) {
            c5735n.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C5725d c5725d = this.f68861a;
        if (c5725d != null) {
            return c5725d.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C5725d c5725d = this.f68861a;
        if (c5725d != null) {
            return c5725d.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        V v9;
        C5735n c5735n = this.f68862b;
        if (c5735n == null || (v9 = c5735n.f68859b) == null) {
            return null;
        }
        return v9.f68781a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        V v9;
        C5735n c5735n = this.f68862b;
        if (c5735n == null || (v9 = c5735n.f68859b) == null) {
            return null;
        }
        return v9.f68782b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(this.f68862b.f68858a.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C5725d c5725d = this.f68861a;
        if (c5725d != null) {
            c5725d.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C5725d c5725d = this.f68861a;
        if (c5725d != null) {
            c5725d.f(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C5735n c5735n = this.f68862b;
        if (c5735n != null) {
            c5735n.a();
        }
    }

    @Override // android.widget.ImageView, com.apple.android.music.common.InterfaceC3450b
    public void setImageDrawable(Drawable drawable) {
        C5735n c5735n = this.f68862b;
        if (c5735n != null && drawable != null && !this.f68863c) {
            c5735n.f68860c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (c5735n != null) {
            c5735n.a();
            if (this.f68863c) {
                return;
            }
            ImageView imageView = c5735n.f68858a;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(c5735n.f68860c);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i10) {
        super.setImageLevel(i10);
        this.f68863c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        C5735n c5735n = this.f68862b;
        if (c5735n != null) {
            c5735n.c(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C5735n c5735n = this.f68862b;
        if (c5735n != null) {
            c5735n.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C5725d c5725d = this.f68861a;
        if (c5725d != null) {
            c5725d.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C5725d c5725d = this.f68861a;
        if (c5725d != null) {
            c5725d.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C5735n c5735n = this.f68862b;
        if (c5735n != null) {
            if (c5735n.f68859b == null) {
                c5735n.f68859b = new V();
            }
            V v9 = c5735n.f68859b;
            v9.f68781a = colorStateList;
            v9.f68784d = true;
            c5735n.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C5735n c5735n = this.f68862b;
        if (c5735n != null) {
            if (c5735n.f68859b == null) {
                c5735n.f68859b = new V();
            }
            V v9 = c5735n.f68859b;
            v9.f68782b = mode;
            v9.f68783c = true;
            c5735n.a();
        }
    }

    public C5736o(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5736o(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        U.a(context);
        this.f68863c = false;
        S.a(this, getContext());
        C5725d c5725d = new C5725d(this);
        this.f68861a = c5725d;
        c5725d.d(attributeSet, i10);
        C5735n c5735n = new C5735n(this);
        this.f68862b = c5735n;
        c5735n.b(attributeSet, i10);
    }
}
