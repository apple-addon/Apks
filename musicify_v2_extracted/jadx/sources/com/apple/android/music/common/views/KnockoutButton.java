package com.apple.android.music.common.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/common/views/KnockoutButton;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KnockoutButton extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f42355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f42356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap f42357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bitmap f42358d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KnockoutButton(Context context) {
        this(context, null, 6, 0);
        kotlin.jvm.internal.l.g(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        kotlin.jvm.internal.l.g(canvas, "canvas");
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public final void draw(Canvas canvas) {
        Bitmap bitmapCreateBitmap;
        Bitmap bitmapCreateBitmap2;
        kotlin.jvm.internal.l.g(canvas, "canvas");
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        Bitmap bitmap = this.f42357c;
        boolean z10 = true;
        if (bitmap != null && bitmap.getWidth() == getWidth() && bitmap.getHeight() == getHeight()) {
            z10 = false;
        }
        if (z10) {
            Bitmap bitmap2 = this.f42357c;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            this.f42357c = bitmapCreateBitmap;
        } else {
            bitmapCreateBitmap = this.f42357c;
            if (bitmapCreateBitmap == null) {
                bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
                this.f42357c = bitmapCreateBitmap;
            }
        }
        if (z10 || (bitmapCreateBitmap2 = this.f42358d) == null) {
            Bitmap bitmap3 = this.f42358d;
            if (bitmap3 != null) {
                bitmap3.recycle();
            }
            bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            this.f42358d = bitmapCreateBitmap2;
        } else if (bitmapCreateBitmap2 == null) {
            bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            this.f42358d = bitmapCreateBitmap2;
        }
        bitmapCreateBitmap.eraseColor(0);
        bitmapCreateBitmap2.eraseColor(0);
        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
        Canvas canvas3 = new Canvas(bitmapCreateBitmap2);
        Drawable background = getBackground();
        if (background != null) {
            background.setBounds(0, 0, getWidth(), getHeight());
            background.draw(canvas2);
        }
        super.dispatchDraw(canvas3);
        canvas2.drawBitmap(bitmapCreateBitmap2, 0.0f, 0.0f, this.f42355a);
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.f42356b);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.f42357c;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmap2 = this.f42358d;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.f42357c = null;
        this.f42358d = null;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 <= 0 || i11 <= 0) {
            return;
        }
        Bitmap bitmap = this.f42357c;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmap2 = this.f42358d;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.f42357c = Bitmap.createBitmap(i10, i11, config);
        this.f42358d = Bitmap.createBitmap(i10, i11, config);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KnockoutButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        kotlin.jvm.internal.l.g(context, "context");
    }

    public /* synthetic */ KnockoutButton(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KnockoutButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.l.g(context, "context");
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f42355a = paint;
        this.f42356b = new Paint(3);
        setLayerType(1, null);
        setWillNotDraw(false);
    }
}
