package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import com.apple.android.music.C10587P0;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p041Bj.C0433a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\r\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR.\u0010\"\u001a\u0004\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R.\u0010&\u001a\u0004\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!¨\u0006'"}, m26487d2 = {"Lcom/apple/android/music/common/views/MaskingView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "drawableRes", "", "setMask", "(I)V", "Landroid/graphics/drawable/Drawable;", "input", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/PorterDuff$Mode;", "mode", "setPorterDuffXferMode", "(Landroid/graphics/PorterDuff$Mode;)V", "value", CarrierLinkQueryParameters.ADAM_ID, "Landroid/graphics/drawable/Drawable;", "getDrawableMask", "()Landroid/graphics/drawable/Drawable;", "drawableMask", "b", "Ljava/lang/Integer;", "getMaskWidth", "()Ljava/lang/Integer;", "setMaskWidth", "(Ljava/lang/Integer;)V", "maskWidth", "c", "getMaskHeight", "setMaskHeight", "maskHeight", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MaskingView extends View {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f43580h = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Drawable drawableMask;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Integer maskWidth;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Integer maskHeight;

    /* JADX INFO: renamed from: d */
    public final int f43584d;

    /* JADX INFO: renamed from: e */
    public Bitmap f43585e;

    /* JADX INFO: renamed from: f */
    public final Paint f43586f;

    /* JADX INFO: renamed from: g */
    public PorterDuffXfermode f43587g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaskingView(Context context) {
        super(context);
        C19981l.m26525g(context, "context");
        this.f43584d = C13449BR.duration;
    }

    /* JADX INFO: renamed from: a */
    public static PorterDuffXfermode m16164a(int i10) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        switch (i10) {
            case 0:
                mode = PorterDuff.Mode.ADD;
                break;
            case 1:
                mode = PorterDuff.Mode.CLEAR;
                break;
            case 2:
                mode = PorterDuff.Mode.DARKEN;
                break;
            case 3:
                mode = PorterDuff.Mode.DST;
                break;
            case 4:
                mode = PorterDuff.Mode.DST_ATOP;
                break;
            case 6:
                mode = PorterDuff.Mode.DST_OUT;
                break;
            case 7:
                mode = PorterDuff.Mode.DST_OVER;
                break;
            case 8:
                mode = PorterDuff.Mode.LIGHTEN;
                break;
            case 9:
                mode = PorterDuff.Mode.MULTIPLY;
                break;
            case 10:
                mode = PorterDuff.Mode.OVERLAY;
                break;
            case 11:
                mode = PorterDuff.Mode.SCREEN;
                break;
            case 12:
                mode = PorterDuff.Mode.SRC;
                break;
            case 13:
                mode = PorterDuff.Mode.SRC_ATOP;
                break;
            case 14:
                mode = PorterDuff.Mode.SRC_IN;
                break;
            case 15:
                mode = PorterDuff.Mode.SRC_OUT;
                break;
            case 16:
                mode = PorterDuff.Mode.SRC_OVER;
                break;
            case 17:
                mode = PorterDuff.Mode.XOR;
                break;
        }
        Objects.toString(mode);
        return new PorterDuffXfermode(mode);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:33:0x00af  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d5  */
    /* JADX INFO: renamed from: b */
    public final Bitmap m16165b(Drawable drawable) {
        int iMax;
        int measuredWidth;
        int paddingLeft;
        int i10;
        int iMax2;
        int measuredHeight;
        int paddingTop;
        Bitmap bitmapCreateBitmap = null;
        if (drawable != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            bitmapCreateBitmap = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            C19981l.m26524f(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            if (this.f43584d == 119) {
                drawable.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
            } else {
                Integer maskWidth = getMaskWidth();
                int iIntValue = maskWidth != null ? maskWidth.intValue() : 0;
                Integer maskHeight = getMaskHeight();
                int iIntValue2 = maskHeight != null ? maskHeight.intValue() : 0;
                int i11 = this.f43584d & 7;
                if (i11 != 1) {
                    if (i11 == 3) {
                        iMax = getPaddingLeft();
                    } else if (i11 != 5) {
                        paddingLeft = getPaddingLeft();
                        measuredWidth = getMeasuredWidth() - getPaddingRight();
                    } else {
                        measuredWidth = getMeasuredWidth() - getPaddingRight();
                        paddingLeft = measuredWidth - iIntValue;
                    }
                    i10 = this.f43584d & 112;
                    if (i10 != 16) {
                        if (i10 != 48) {
                            iMax2 = getPaddingTop();
                        } else if (i10 != 80) {
                            paddingTop = getPaddingTop();
                            measuredHeight = getMeasuredHeight() - getPaddingBottom();
                        } else {
                            measuredHeight = getMeasuredHeight() - getPaddingBottom();
                            paddingTop = measuredHeight - iIntValue2;
                        }
                        drawable.setBounds(paddingLeft, paddingTop, measuredWidth, measuredHeight);
                    } else {
                        iMax2 = Integer.max(getPaddingTop(), (getMeasuredHeight() - iIntValue2) / 2);
                    }
                    measuredHeight = iMax2 + iIntValue2;
                    paddingTop = iMax2;
                    drawable.setBounds(paddingLeft, paddingTop, measuredWidth, measuredHeight);
                } else {
                    iMax = Integer.max(getPaddingLeft(), (getMeasuredWidth() - iIntValue) / 2);
                }
                int i12 = iMax;
                measuredWidth = iIntValue + iMax;
                paddingLeft = i12;
                i10 = this.f43584d & 112;
                if (i10 != 16) {
                    if (i10 != 48) {
                        iMax2 = getPaddingTop();
                    } else if (i10 != 80) {
                        paddingTop = getPaddingTop();
                        measuredHeight = getMeasuredHeight() - getPaddingBottom();
                    } else {
                        measuredHeight = getMeasuredHeight() - getPaddingBottom();
                        paddingTop = measuredHeight - iIntValue2;
                    }
                    drawable.setBounds(paddingLeft, paddingTop, measuredWidth, measuredHeight);
                } else {
                    iMax2 = Integer.max(getPaddingTop(), (getMeasuredHeight() - iIntValue2) / 2);
                }
                measuredHeight = iMax2 + iIntValue2;
                paddingTop = iMax2;
                drawable.setBounds(paddingLeft, paddingTop, measuredWidth, measuredHeight);
            }
            drawable.draw(canvas);
        }
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: c */
    public final void m16166c(Bitmap bitmap) {
        if (bitmap != null) {
            Bitmap bitmap2 = this.f43585e;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                bitmap2.recycle();
            }
            this.f43585e = bitmap;
        }
    }

    public final Drawable getDrawableMask() {
        return this.drawableMask;
    }

    public final Integer getMaskHeight() {
        Integer num = this.maskHeight;
        if (num != null) {
            return num;
        }
        Drawable drawable = this.drawableMask;
        if (drawable != null) {
            return Integer.valueOf(drawable.getIntrinsicHeight());
        }
        return null;
    }

    public final Integer getMaskWidth() {
        Integer num = this.maskWidth;
        if (num != null) {
            return num;
        }
        Drawable drawable = this.drawableMask;
        if (drawable != null) {
            return Integer.valueOf(drawable.getIntrinsicWidth());
        }
        return null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        C19981l.m26525g(canvas, "canvas");
        super.onDraw(canvas);
        if (this.f43585e == null || (paint = this.f43586f) == null) {
            return;
        }
        if (paint != null) {
            paint.setXfermode(this.f43587g);
        }
        Bitmap bitmap = this.f43585e;
        C19981l.m26522d(bitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f43586f);
        Paint paint2 = this.f43586f;
        if (paint2 != null) {
            paint2.setXfermode(null);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        Drawable drawable;
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 <= 0 || i11 <= 0 || (drawable = this.drawableMask) == null) {
            return;
        }
        m16166c(m16165b(drawable));
    }

    public final void setMask(Drawable input) {
        if (input != null) {
            this.drawableMask = input;
            if (input instanceof AnimationDrawable) {
                input.setCallback(this);
            }
        }
        m16166c(m16165b(this.drawableMask));
        invalidate();
    }

    public final void setMaskHeight(Integer num) {
        if (C19981l.m26521c(this.maskHeight, num)) {
            return;
        }
        this.maskHeight = num;
        setMask(this.drawableMask);
    }

    public final void setMaskWidth(Integer num) {
        if (C19981l.m26521c(this.maskWidth, num)) {
            return;
        }
        this.maskWidth = num;
        setMask(this.drawableMask);
    }

    public final void setPorterDuffXferMode(PorterDuff.Mode mode) {
        C19981l.m26525g(mode, "mode");
        this.f43587g = new PorterDuffXfermode(mode);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaskingView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(attrs, "attrs");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaskingView(Context context, AttributeSet attrs, int i10) {
        super(context, attrs, i10);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(attrs, "attrs");
        this.f43584d = C13449BR.duration;
        Drawable drawableM810f = null;
        setLayerType(2, null);
        Paint paint = new Paint(7);
        paint.setAntiAlias(false);
        paint.setXfermode(this.f43587g);
        this.f43586f = paint;
        Resources.Theme theme = context.getTheme();
        if (theme != null) {
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attrs, C10587P0.f38771j, 0, 0);
            C19981l.m26524f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
                if (resourceId != -1) {
                    drawableM810f = C0433a.m810f(getContext(), resourceId);
                }
                if (drawableM810f != null) {
                    this.drawableMask = drawableM810f;
                    if (drawableM810f instanceof AnimationDrawable) {
                        drawableM810f.setCallback(this);
                    }
                }
                this.f43587g = m16164a(typedArrayObtainStyledAttributes.getInteger(3, 0));
                Drawable drawable = this.drawableMask;
                if (drawable != null) {
                    this.drawableMask = drawable;
                    if (drawable instanceof AnimationDrawable) {
                        drawable.setCallback(this);
                    }
                }
                if (typedArrayObtainStyledAttributes.getBoolean(0, false)) {
                    Paint paint2 = new Paint(7);
                    paint2.setAntiAlias(true);
                    paint2.setXfermode(this.f43587g);
                    this.f43586f = paint2;
                }
                this.f43584d = typedArrayObtainStyledAttributes.getInteger(2, C13449BR.duration);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC12134g0(viewTreeObserver, this));
    }

    public final void setMask(int drawableRes) {
        if (getContext() != null) {
            setMask(getContext().getDrawable(drawableRes));
        }
    }
}
