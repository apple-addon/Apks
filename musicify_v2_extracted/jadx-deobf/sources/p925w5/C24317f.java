package p925w5;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p108F.C1199a;
import p758m2.C20562d;
import p758m2.C20567i;
import p771n2.C20730d;
import p787o2.C21040a;

/* JADX INFO: renamed from: w5.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24317f extends AbstractC24316e {

    /* JADX INFO: renamed from: k */
    public static final PorterDuff.Mode f82101k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b */
    public g f82102b;

    /* JADX INFO: renamed from: c */
    public PorterDuffColorFilter f82103c;

    /* JADX INFO: renamed from: d */
    public ColorFilter f82104d;

    /* JADX INFO: renamed from: e */
    public boolean f82105e;

    /* JADX INFO: renamed from: f */
    public boolean f82106f;

    /* JADX INFO: renamed from: g */
    public final float[] f82107g;

    /* JADX INFO: renamed from: h */
    public final Matrix f82108h;

    /* JADX INFO: renamed from: j */
    public final Rect f82109j;

    /* JADX INFO: renamed from: w5.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends e {
    }

    /* JADX INFO: renamed from: w5.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends e {

        /* JADX INFO: renamed from: d */
        public C20562d f82110d;

        /* JADX INFO: renamed from: f */
        public C20562d f82112f;

        /* JADX INFO: renamed from: e */
        public float f82111e = 0.0f;

        /* JADX INFO: renamed from: g */
        public float f82113g = 1.0f;

        /* JADX INFO: renamed from: h */
        public float f82114h = 1.0f;

        /* JADX INFO: renamed from: i */
        public float f82115i = 0.0f;

        /* JADX INFO: renamed from: j */
        public float f82116j = 1.0f;

        /* JADX INFO: renamed from: k */
        public float f82117k = 0.0f;

        /* JADX INFO: renamed from: l */
        public Paint.Cap f82118l = Paint.Cap.BUTT;

        /* JADX INFO: renamed from: m */
        public Paint.Join f82119m = Paint.Join.MITER;

        /* JADX INFO: renamed from: n */
        public float f82120n = 4.0f;

        @Override // p925w5.C24317f.d
        /* JADX INFO: renamed from: a */
        public final boolean mo30527a() {
            return this.f82112f.m27108b() || this.f82110d.m27108b();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x001c  */
        @Override // p925w5.C24317f.d
        /* JADX INFO: renamed from: b */
        public final boolean mo30528b(int[] iArr) {
            boolean z10;
            C20562d c20562d = this.f82112f;
            boolean z11 = false;
            if (c20562d.m27108b()) {
                ColorStateList colorStateList = c20562d.f66693b;
                int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
                if (colorForState != c20562d.f66694c) {
                    c20562d.f66694c = colorForState;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            C20562d c20562d2 = this.f82110d;
            if (c20562d2.m27108b()) {
                ColorStateList colorStateList2 = c20562d2.f66693b;
                int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
                if (colorForState2 != c20562d2.f66694c) {
                    c20562d2.f66694c = colorForState2;
                    z11 = true;
                }
            }
            return z10 | z11;
        }

        public float getFillAlpha() {
            return this.f82114h;
        }

        public int getFillColor() {
            return this.f82112f.f66694c;
        }

        public float getStrokeAlpha() {
            return this.f82113g;
        }

        public int getStrokeColor() {
            return this.f82110d.f66694c;
        }

        public float getStrokeWidth() {
            return this.f82111e;
        }

        public float getTrimPathEnd() {
            return this.f82116j;
        }

        public float getTrimPathOffset() {
            return this.f82117k;
        }

        public float getTrimPathStart() {
            return this.f82115i;
        }

        public void setFillAlpha(float f10) {
            this.f82114h = f10;
        }

        public void setFillColor(int i10) {
            this.f82112f.f66694c = i10;
        }

        public void setStrokeAlpha(float f10) {
            this.f82113g = f10;
        }

        public void setStrokeColor(int i10) {
            this.f82110d.f66694c = i10;
        }

        public void setStrokeWidth(float f10) {
            this.f82111e = f10;
        }

        public void setTrimPathEnd(float f10) {
            this.f82116j = f10;
        }

        public void setTrimPathOffset(float f10) {
            this.f82117k = f10;
        }

        public void setTrimPathStart(float f10) {
            this.f82115i = f10;
        }
    }

    /* JADX INFO: renamed from: w5.f$d */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d {
        /* JADX INFO: renamed from: a */
        public boolean mo30527a() {
            return false;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo30528b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: renamed from: w5.f$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        public int f82151a;

        /* JADX INFO: renamed from: b */
        public f f82152b;

        /* JADX INFO: renamed from: c */
        public ColorStateList f82153c;

        /* JADX INFO: renamed from: d */
        public PorterDuff.Mode f82154d;

        /* JADX INFO: renamed from: e */
        public boolean f82155e;

        /* JADX INFO: renamed from: f */
        public Bitmap f82156f;

        /* JADX INFO: renamed from: g */
        public ColorStateList f82157g;

        /* JADX INFO: renamed from: h */
        public PorterDuff.Mode f82158h;

        /* JADX INFO: renamed from: i */
        public int f82159i;

        /* JADX INFO: renamed from: j */
        public boolean f82160j;

        /* JADX INFO: renamed from: k */
        public boolean f82161k;

        /* JADX INFO: renamed from: l */
        public Paint f82162l;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f82151a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new C24317f(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new C24317f(this);
        }
    }

    public C24317f() {
        this.f82106f = true;
        this.f82107g = new float[9];
        this.f82108h = new Matrix();
        this.f82109j = new Rect();
        g gVar = new g();
        gVar.f82153c = null;
        gVar.f82154d = f82101k;
        gVar.f82152b = new f();
        this.f82102b = gVar;
    }

    /* JADX INFO: renamed from: a */
    public final PorterDuffColorFilter m30526a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f82100a;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f82109j;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f82104d;
        if (colorFilter == null) {
            colorFilter = this.f82103c;
        }
        Matrix matrix = this.f82108h;
        canvas.getMatrix(matrix);
        float[] fArr = this.f82107g;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, iWidth);
        int iMin2 = Math.min(C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        g gVar = this.f82102b;
        Bitmap bitmap = gVar.f82156f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != gVar.f82156f.getHeight()) {
            gVar.f82156f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            gVar.f82161k = true;
        }
        if (this.f82106f) {
            g gVar2 = this.f82102b;
            if (gVar2.f82161k || gVar2.f82157g != gVar2.f82153c || gVar2.f82158h != gVar2.f82154d || gVar2.f82160j != gVar2.f82155e || gVar2.f82159i != gVar2.f82152b.getRootAlpha()) {
                g gVar3 = this.f82102b;
                gVar3.f82156f.eraseColor(0);
                Canvas canvas2 = new Canvas(gVar3.f82156f);
                f fVar = gVar3.f82152b;
                fVar.m30530a(fVar.f82142g, f.f82135p, canvas2, iMin, iMin2);
                g gVar4 = this.f82102b;
                gVar4.f82157g = gVar4.f82153c;
                gVar4.f82158h = gVar4.f82154d;
                gVar4.f82159i = gVar4.f82152b.getRootAlpha();
                gVar4.f82160j = gVar4.f82155e;
                gVar4.f82161k = false;
            }
        } else {
            g gVar5 = this.f82102b;
            gVar5.f82156f.eraseColor(0);
            Canvas canvas3 = new Canvas(gVar5.f82156f);
            f fVar2 = gVar5.f82152b;
            fVar2.m30530a(fVar2.f82142g, f.f82135p, canvas3, iMin, iMin2);
        }
        g gVar6 = this.f82102b;
        if (gVar6.f82152b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (gVar6.f82162l == null) {
                Paint paint2 = new Paint();
                gVar6.f82162l = paint2;
                paint2.setFilterBitmap(true);
            }
            gVar6.f82162l.setAlpha(gVar6.f82152b.getRootAlpha());
            gVar6.f82162l.setColorFilter(colorFilter);
            paint = gVar6.f82162l;
        }
        canvas.drawBitmap(gVar6.f82156f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f82100a;
        return drawable != null ? drawable.getAlpha() : this.f82102b.f82152b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.f82102b.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f82100a;
        return drawable != null ? drawable.getColorFilter() : this.f82104d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f82100a != null) {
            return new h(this.f82100a.getConstantState());
        }
        this.f82102b.f82151a = getChangingConfigurations();
        return this.f82102b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f82100a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f82102b.f82152b.f82144i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f82100a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f82102b.f82152b.f82143h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f82100a;
        return drawable != null ? drawable.isAutoMirrored() : this.f82102b.f82155e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        g gVar = this.f82102b;
        if (gVar == null) {
            return false;
        }
        f fVar = gVar.f82152b;
        if (fVar.f82149n == null) {
            fVar.f82149n = Boolean.valueOf(fVar.f82142g.mo30527a());
        }
        if (fVar.f82149n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.f82102b.f82153c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f82105e && super.mutate() == this) {
            g gVar = this.f82102b;
            g gVar2 = new g();
            gVar2.f82153c = null;
            gVar2.f82154d = f82101k;
            if (gVar != null) {
                gVar2.f82151a = gVar.f82151a;
                f fVar = new f(gVar.f82152b);
                gVar2.f82152b = fVar;
                if (gVar.f82152b.f82140e != null) {
                    fVar.f82140e = new Paint(gVar.f82152b.f82140e);
                }
                if (gVar.f82152b.f82139d != null) {
                    gVar2.f82152b.f82139d = new Paint(gVar.f82152b.f82139d);
                }
                gVar2.f82153c = gVar.f82153c;
                gVar2.f82154d = gVar.f82154d;
                gVar2.f82155e = gVar.f82155e;
            }
            this.f82102b = gVar2;
            this.f82105e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        g gVar = this.f82102b;
        ColorStateList colorStateList = gVar.f82153c;
        if (colorStateList == null || (mode = gVar.f82154d) == null) {
            z10 = false;
        } else {
            this.f82103c = m30526a(colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        f fVar = gVar.f82152b;
        if (fVar.f82149n == null) {
            fVar.f82149n = Boolean.valueOf(fVar.f82142g.mo30527a());
        }
        if (fVar.f82149n.booleanValue()) {
            boolean zMo30528b = gVar.f82152b.f82142g.mo30528b(iArr);
            gVar.f82161k |= zMo30528b;
            if (zMo30528b) {
                invalidateSelf();
                return true;
            }
        }
        return z10;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f82102b.f82152b.getRootAlpha() != i10) {
            this.f82102b.f82152b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.setAutoMirrored(z10);
        } else {
            this.f82102b.f82155e = z10;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f82104d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            C21040a.m27803a(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        g gVar = this.f82102b;
        if (gVar.f82153c != colorStateList) {
            gVar.f82153c = colorStateList;
            this.f82103c = m30526a(colorStateList, gVar.f82154d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        g gVar = this.f82102b;
        if (gVar.f82154d != mode) {
            gVar.f82154d = mode;
            this.f82103c = m30526a(gVar.f82153c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f82100a;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: w5.f$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        public final Drawable.ConstantState f82163a;

        public h(Drawable.ConstantState constantState) {
            this.f82163a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            return this.f82163a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f82163a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            C24317f c24317f = new C24317f();
            c24317f.f82100a = (VectorDrawable) this.f82163a.newDrawable();
            return c24317f;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            C24317f c24317f = new C24317f();
            c24317f.f82100a = (VectorDrawable) this.f82163a.newDrawable(resources);
            return c24317f;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C24317f c24317f = new C24317f();
            c24317f.f82100a = (VectorDrawable) this.f82163a.newDrawable(resources, theme);
            return c24317f;
        }
    }

    /* JADX INFO: renamed from: w5.f$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e extends d {

        /* JADX INFO: renamed from: a */
        public C20730d.a[] f82132a;

        /* JADX INFO: renamed from: b */
        public String f82133b;

        /* JADX INFO: renamed from: c */
        public int f82134c;

        public e() {
            this.f82132a = null;
            this.f82134c = 0;
        }

        public C20730d.a[] getPathData() {
            return this.f82132a;
        }

        public String getPathName() {
            return this.f82133b;
        }

        public void setPathData(C20730d.a[] aVarArr) {
            C20730d.a[] aVarArr2 = this.f82132a;
            boolean z10 = false;
            if (aVarArr2 != null && aVarArr != null && aVarArr2.length == aVarArr.length) {
                int i10 = 0;
                while (true) {
                    if (i10 >= aVarArr2.length) {
                        z10 = true;
                        break;
                    }
                    C20730d.a aVar = aVarArr2[i10];
                    char c10 = aVar.f67331a;
                    C20730d.a aVar2 = aVarArr[i10];
                    if (c10 != aVar2.f67331a || aVar.f67332b.length != aVar2.f67332b.length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            if (!z10) {
                this.f82132a = C20730d.m27299c(aVarArr);
                return;
            }
            C20730d.a[] aVarArr3 = this.f82132a;
            for (int i11 = 0; i11 < aVarArr.length; i11++) {
                aVarArr3[i11].f67331a = aVarArr[i11].f67331a;
                int i12 = 0;
                while (true) {
                    float[] fArr = aVarArr[i11].f67332b;
                    if (i12 < fArr.length) {
                        aVarArr3[i11].f67332b[i12] = fArr[i12];
                        i12++;
                    }
                }
            }
        }

        public e(e eVar) {
            this.f82132a = null;
            this.f82134c = 0;
            this.f82133b = eVar.f82133b;
            this.f82132a = C20730d.m27299c(eVar.f82132a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        f fVar;
        boolean z10;
        int i10;
        int i11;
        int i12;
        boolean z11;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.f82100a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        g gVar = this.f82102b;
        gVar.f82152b = new f();
        TypedArray typedArrayM27121e = C20567i.m27121e(resources, theme, attributeSet, C24312a.f82080a);
        g gVar2 = this.f82102b;
        f fVar2 = gVar2.f82152b;
        int i13 = !C20567i.m27120d(xmlPullParser, "tintMode") ? -1 : typedArrayM27121e.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i14 = 3;
        if (i13 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i13 != 5) {
            if (i13 != 9) {
                switch (i13) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        gVar2.f82154d = mode;
        ColorStateList colorStateListM27118b = C20567i.m27118b(typedArrayM27121e, xmlPullParser, theme);
        if (colorStateListM27118b != null) {
            gVar2.f82153c = colorStateListM27118b;
        }
        boolean z12 = gVar2.f82155e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z12 = typedArrayM27121e.getBoolean(5, z12);
        }
        gVar2.f82155e = z12;
        float f10 = fVar2.f82145j;
        boolean z13 = false;
        int i15 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f10 = typedArrayM27121e.getFloat(7, f10);
        }
        fVar2.f82145j = f10;
        float f11 = fVar2.f82146k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f11 = typedArrayM27121e.getFloat(8, f11);
        }
        fVar2.f82146k = f11;
        if (fVar2.f82145j <= 0.0f) {
            throw new XmlPullParserException(typedArrayM27121e.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f11 > 0.0f) {
            fVar2.f82143h = typedArrayM27121e.getDimension(3, fVar2.f82143h);
            int i16 = 2;
            float dimension = typedArrayM27121e.getDimension(2, fVar2.f82144i);
            fVar2.f82144i = dimension;
            if (fVar2.f82143h <= 0.0f) {
                throw new XmlPullParserException(typedArrayM27121e.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > 0.0f) {
                float alpha = fVar2.getAlpha();
                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                    alpha = typedArrayM27121e.getFloat(4, alpha);
                }
                fVar2.setAlpha(alpha);
                String string = typedArrayM27121e.getString(0);
                if (string != null) {
                    fVar2.f82148m = string;
                    fVar2.f82150o.put(string, fVar2);
                }
                typedArrayM27121e.recycle();
                gVar.f82151a = getChangingConfigurations();
                gVar.f82161k = true;
                g gVar3 = this.f82102b;
                f fVar3 = gVar3.f82152b;
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.push(fVar3.f82142g);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z14 = true;
                while (eventType != i15 && (xmlPullParser.getDepth() >= depth || eventType != i14)) {
                    if (eventType == i16) {
                        String name = xmlPullParser.getName();
                        c cVar = (c) arrayDeque.peek();
                        boolean zEquals = "path".equals(name);
                        C1199a<String, Object> c1199a = fVar3.f82150o;
                        fVar = fVar3;
                        if (zEquals) {
                            b bVar = new b();
                            TypedArray typedArrayM27121e2 = C20567i.m27121e(resources, theme, attributeSet, C24312a.f82082c);
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                String string2 = typedArrayM27121e2.getString(0);
                                if (string2 != null) {
                                    bVar.f82133b = string2;
                                }
                                String string3 = typedArrayM27121e2.getString(2);
                                if (string3 != null) {
                                    bVar.f82132a = C20730d.m27298b(string3);
                                }
                                bVar.f82112f = C20567i.m27119c(typedArrayM27121e2, xmlPullParser, theme, "fillColor", 1);
                                float f12 = bVar.f82114h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                    f12 = typedArrayM27121e2.getFloat(12, f12);
                                }
                                bVar.f82114h = f12;
                                int i17 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayM27121e2.getInt(8, -1) : -1;
                                Paint.Cap cap2 = bVar.f82118l;
                                if (i17 == 0) {
                                    cap = Paint.Cap.BUTT;
                                } else if (i17 != 1) {
                                    cap = i17 != 2 ? cap2 : Paint.Cap.SQUARE;
                                } else {
                                    cap = Paint.Cap.ROUND;
                                }
                                bVar.f82118l = cap;
                                int i18 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayM27121e2.getInt(9, -1) : -1;
                                Paint.Join join2 = bVar.f82119m;
                                if (i18 == 0) {
                                    join = Paint.Join.MITER;
                                } else if (i18 != 1) {
                                    join = i18 != 2 ? join2 : Paint.Join.BEVEL;
                                } else {
                                    join = Paint.Join.ROUND;
                                }
                                bVar.f82119m = join;
                                float f13 = bVar.f82120n;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                    f13 = typedArrayM27121e2.getFloat(10, f13);
                                }
                                bVar.f82120n = f13;
                                bVar.f82110d = C20567i.m27119c(typedArrayM27121e2, xmlPullParser, theme, "strokeColor", 3);
                                float f14 = bVar.f82113g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                    f14 = typedArrayM27121e2.getFloat(11, f14);
                                }
                                bVar.f82113g = f14;
                                float f15 = bVar.f82111e;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                    f15 = typedArrayM27121e2.getFloat(4, f15);
                                }
                                bVar.f82111e = f15;
                                float f16 = bVar.f82116j;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                    f16 = typedArrayM27121e2.getFloat(6, f16);
                                }
                                bVar.f82116j = f16;
                                float f17 = bVar.f82117k;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                    f17 = typedArrayM27121e2.getFloat(7, f17);
                                }
                                bVar.f82117k = f17;
                                float f18 = bVar.f82115i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                    f18 = typedArrayM27121e2.getFloat(5, f18);
                                }
                                bVar.f82115i = f18;
                                int i19 = bVar.f82134c;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                    i19 = typedArrayM27121e2.getInt(13, i19);
                                }
                                bVar.f82134c = i19;
                            }
                            typedArrayM27121e2.recycle();
                            cVar.f82122b.add(bVar);
                            if (bVar.getPathName() != null) {
                                c1199a.put(bVar.getPathName(), bVar);
                            }
                            gVar3.f82151a = gVar3.f82151a;
                            z11 = false;
                            i12 = 1;
                            z14 = false;
                        } else {
                            depth = depth;
                            if ("clip-path".equals(name)) {
                                a aVar = new a();
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                    TypedArray typedArrayM27121e3 = C20567i.m27121e(resources, theme, attributeSet, C24312a.f82083d);
                                    String string4 = typedArrayM27121e3.getString(0);
                                    if (string4 != null) {
                                        aVar.f82133b = string4;
                                    }
                                    String string5 = typedArrayM27121e3.getString(1);
                                    if (string5 != null) {
                                        aVar.f82132a = C20730d.m27298b(string5);
                                    }
                                    aVar.f82134c = !C20567i.m27120d(xmlPullParser, "fillType") ? 0 : typedArrayM27121e3.getInt(2, 0);
                                    typedArrayM27121e3.recycle();
                                }
                                cVar.f82122b.add(aVar);
                                if (aVar.getPathName() != null) {
                                    c1199a.put(aVar.getPathName(), aVar);
                                }
                                gVar3.f82151a = gVar3.f82151a;
                            } else if ("group".equals(name)) {
                                c cVar2 = new c();
                                TypedArray typedArrayM27121e4 = C20567i.m27121e(resources, theme, attributeSet, C24312a.f82081b);
                                float f19 = cVar2.f82123c;
                                if (C20567i.m27120d(xmlPullParser, "rotation")) {
                                    f19 = typedArrayM27121e4.getFloat(5, f19);
                                }
                                cVar2.f82123c = f19;
                                i12 = 1;
                                cVar2.f82124d = typedArrayM27121e4.getFloat(1, cVar2.f82124d);
                                cVar2.f82125e = typedArrayM27121e4.getFloat(2, cVar2.f82125e);
                                float f20 = cVar2.f82126f;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                    f20 = typedArrayM27121e4.getFloat(3, f20);
                                }
                                cVar2.f82126f = f20;
                                float f21 = cVar2.f82127g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                    f21 = typedArrayM27121e4.getFloat(4, f21);
                                }
                                cVar2.f82127g = f21;
                                float f22 = cVar2.f82128h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                    f22 = typedArrayM27121e4.getFloat(6, f22);
                                }
                                cVar2.f82128h = f22;
                                float f23 = cVar2.f82129i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                    f23 = typedArrayM27121e4.getFloat(7, f23);
                                }
                                cVar2.f82129i = f23;
                                z11 = false;
                                String string6 = typedArrayM27121e4.getString(0);
                                if (string6 != null) {
                                    cVar2.f82131k = string6;
                                }
                                cVar2.m30529c();
                                typedArrayM27121e4.recycle();
                                cVar.f82122b.add(cVar2);
                                arrayDeque.push(cVar2);
                                if (cVar2.getGroupName() != null) {
                                    c1199a.put(cVar2.getGroupName(), cVar2);
                                }
                                gVar3.f82151a = gVar3.f82151a;
                            }
                            z11 = false;
                            i12 = 1;
                        }
                        z10 = z11;
                        i10 = i12;
                        i11 = 3;
                    } else {
                        fVar = fVar3;
                        z10 = z13;
                        depth = depth;
                        i10 = 1;
                        i11 = i14;
                        if (eventType == i11 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    i14 = i11;
                    i15 = i10;
                    z13 = z10;
                    fVar3 = fVar;
                    depth = depth;
                    i16 = 2;
                }
                if (!z14) {
                    this.f82103c = m30526a(gVar.f82153c, gVar.f82154d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(typedArrayM27121e.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(typedArrayM27121e.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    /* JADX INFO: renamed from: w5.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends d {

        /* JADX INFO: renamed from: a */
        public final Matrix f82121a;

        /* JADX INFO: renamed from: b */
        public final ArrayList<d> f82122b;

        /* JADX INFO: renamed from: c */
        public float f82123c;

        /* JADX INFO: renamed from: d */
        public float f82124d;

        /* JADX INFO: renamed from: e */
        public float f82125e;

        /* JADX INFO: renamed from: f */
        public float f82126f;

        /* JADX INFO: renamed from: g */
        public float f82127g;

        /* JADX INFO: renamed from: h */
        public float f82128h;

        /* JADX INFO: renamed from: i */
        public float f82129i;

        /* JADX INFO: renamed from: j */
        public final Matrix f82130j;

        /* JADX INFO: renamed from: k */
        public String f82131k;

        public c() {
            this.f82121a = new Matrix();
            this.f82122b = new ArrayList<>();
            this.f82123c = 0.0f;
            this.f82124d = 0.0f;
            this.f82125e = 0.0f;
            this.f82126f = 1.0f;
            this.f82127g = 1.0f;
            this.f82128h = 0.0f;
            this.f82129i = 0.0f;
            this.f82130j = new Matrix();
            this.f82131k = null;
        }

        @Override // p925w5.C24317f.d
        /* JADX INFO: renamed from: a */
        public final boolean mo30527a() {
            int i10 = 0;
            while (true) {
                ArrayList<d> arrayList = this.f82122b;
                if (i10 >= arrayList.size()) {
                    return false;
                }
                if (arrayList.get(i10).mo30527a()) {
                    return true;
                }
                i10++;
            }
        }

        @Override // p925w5.C24317f.d
        /* JADX INFO: renamed from: b */
        public final boolean mo30528b(int[] iArr) {
            int i10 = 0;
            boolean zMo30528b = false;
            while (true) {
                ArrayList<d> arrayList = this.f82122b;
                if (i10 >= arrayList.size()) {
                    return zMo30528b;
                }
                zMo30528b |= arrayList.get(i10).mo30528b(iArr);
                i10++;
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m30529c() {
            Matrix matrix = this.f82130j;
            matrix.reset();
            matrix.postTranslate(-this.f82124d, -this.f82125e);
            matrix.postScale(this.f82126f, this.f82127g);
            matrix.postRotate(this.f82123c, 0.0f, 0.0f);
            matrix.postTranslate(this.f82128h + this.f82124d, this.f82129i + this.f82125e);
        }

        public String getGroupName() {
            return this.f82131k;
        }

        public Matrix getLocalMatrix() {
            return this.f82130j;
        }

        public float getPivotX() {
            return this.f82124d;
        }

        public float getPivotY() {
            return this.f82125e;
        }

        public float getRotation() {
            return this.f82123c;
        }

        public float getScaleX() {
            return this.f82126f;
        }

        public float getScaleY() {
            return this.f82127g;
        }

        public float getTranslateX() {
            return this.f82128h;
        }

        public float getTranslateY() {
            return this.f82129i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f82124d) {
                this.f82124d = f10;
                m30529c();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f82125e) {
                this.f82125e = f10;
                m30529c();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f82123c) {
                this.f82123c = f10;
                m30529c();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f82126f) {
                this.f82126f = f10;
                m30529c();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f82127g) {
                this.f82127g = f10;
                m30529c();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f82128h) {
                this.f82128h = f10;
                m30529c();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f82129i) {
                this.f82129i = f10;
                m30529c();
            }
        }

        public c(c cVar, C1199a<String, Object> c1199a) {
            e aVar;
            this.f82121a = new Matrix();
            this.f82122b = new ArrayList<>();
            this.f82123c = 0.0f;
            this.f82124d = 0.0f;
            this.f82125e = 0.0f;
            this.f82126f = 1.0f;
            this.f82127g = 1.0f;
            this.f82128h = 0.0f;
            this.f82129i = 0.0f;
            Matrix matrix = new Matrix();
            this.f82130j = matrix;
            this.f82131k = null;
            this.f82123c = cVar.f82123c;
            this.f82124d = cVar.f82124d;
            this.f82125e = cVar.f82125e;
            this.f82126f = cVar.f82126f;
            this.f82127g = cVar.f82127g;
            this.f82128h = cVar.f82128h;
            this.f82129i = cVar.f82129i;
            String str = cVar.f82131k;
            this.f82131k = str;
            if (str != null) {
                c1199a.put(str, this);
            }
            matrix.set(cVar.f82130j);
            ArrayList<d> arrayList = cVar.f82122b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                d dVar = arrayList.get(i10);
                if (dVar instanceof c) {
                    this.f82122b.add(new c((c) dVar, c1199a));
                } else {
                    if (dVar instanceof b) {
                        b bVar = (b) dVar;
                        b bVar2 = new b(bVar);
                        bVar2.f82111e = 0.0f;
                        bVar2.f82113g = 1.0f;
                        bVar2.f82114h = 1.0f;
                        bVar2.f82115i = 0.0f;
                        bVar2.f82116j = 1.0f;
                        bVar2.f82117k = 0.0f;
                        bVar2.f82118l = Paint.Cap.BUTT;
                        bVar2.f82119m = Paint.Join.MITER;
                        bVar2.f82120n = 4.0f;
                        bVar2.f82110d = bVar.f82110d;
                        bVar2.f82111e = bVar.f82111e;
                        bVar2.f82113g = bVar.f82113g;
                        bVar2.f82112f = bVar.f82112f;
                        bVar2.f82134c = bVar.f82134c;
                        bVar2.f82114h = bVar.f82114h;
                        bVar2.f82115i = bVar.f82115i;
                        bVar2.f82116j = bVar.f82116j;
                        bVar2.f82117k = bVar.f82117k;
                        bVar2.f82118l = bVar.f82118l;
                        bVar2.f82119m = bVar.f82119m;
                        bVar2.f82120n = bVar.f82120n;
                        aVar = bVar2;
                    } else if (dVar instanceof a) {
                        aVar = new a((a) dVar);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.f82122b.add(aVar);
                    String str2 = aVar.f82133b;
                    if (str2 != null) {
                        c1199a.put(str2, aVar);
                    }
                }
            }
        }
    }

    public C24317f(g gVar) {
        this.f82106f = true;
        this.f82107g = new float[9];
        this.f82108h = new Matrix();
        this.f82109j = new Rect();
        this.f82102b = gVar;
        this.f82103c = m30526a(gVar.f82153c, gVar.f82154d);
    }

    /* JADX INFO: renamed from: w5.f$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f {

        /* JADX INFO: renamed from: p */
        public static final Matrix f82135p = new Matrix();

        /* JADX INFO: renamed from: a */
        public final Path f82136a;

        /* JADX INFO: renamed from: b */
        public final Path f82137b;

        /* JADX INFO: renamed from: c */
        public final Matrix f82138c;

        /* JADX INFO: renamed from: d */
        public Paint f82139d;

        /* JADX INFO: renamed from: e */
        public Paint f82140e;

        /* JADX INFO: renamed from: f */
        public PathMeasure f82141f;

        /* JADX INFO: renamed from: g */
        public final c f82142g;

        /* JADX INFO: renamed from: h */
        public float f82143h;

        /* JADX INFO: renamed from: i */
        public float f82144i;

        /* JADX INFO: renamed from: j */
        public float f82145j;

        /* JADX INFO: renamed from: k */
        public float f82146k;

        /* JADX INFO: renamed from: l */
        public int f82147l;

        /* JADX INFO: renamed from: m */
        public String f82148m;

        /* JADX INFO: renamed from: n */
        public Boolean f82149n;

        /* JADX INFO: renamed from: o */
        public final C1199a<String, Object> f82150o;

        public f() {
            this.f82138c = new Matrix();
            this.f82143h = 0.0f;
            this.f82144i = 0.0f;
            this.f82145j = 0.0f;
            this.f82146k = 0.0f;
            this.f82147l = 255;
            this.f82148m = null;
            this.f82149n = null;
            this.f82150o = new C1199a<>();
            this.f82142g = new c();
            this.f82136a = new Path();
            this.f82137b = new Path();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m30530a(c cVar, Matrix matrix, Canvas canvas, int i10, int i11) {
            char c10;
            float f10;
            int i12;
            c cVar2 = cVar;
            char c11 = 1;
            cVar2.f82121a.set(matrix);
            Matrix matrix2 = cVar2.f82130j;
            Matrix matrix3 = cVar2.f82121a;
            matrix3.preConcat(matrix2);
            canvas.save();
            char c12 = 0;
            int i13 = 0;
            while (true) {
                ArrayList<d> arrayList = cVar2.f82122b;
                if (i13 >= arrayList.size()) {
                    canvas.restore();
                    return;
                }
                d dVar = arrayList.get(i13);
                if (dVar instanceof c) {
                    m30530a((c) dVar, matrix3, canvas, i10, i11);
                } else {
                    if (dVar instanceof e) {
                        e eVar = (e) dVar;
                        float f11 = i10 / this.f82145j;
                        float f12 = i11 / this.f82146k;
                        float fMin = Math.min(f11, f12);
                        Matrix matrix4 = this.f82138c;
                        matrix4.set(matrix3);
                        matrix4.postScale(f11, f12);
                        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                        matrix3.mapVectors(fArr);
                        float fHypot = (float) Math.hypot(fArr[c12], fArr[c11]);
                        boolean z10 = c11;
                        boolean z11 = c12;
                        float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                        float f13 = (fArr[z11 ? 1 : 0] * fArr[3]) - (fArr[z10 ? 1 : 0] * fArr[2]);
                        float fMax = Math.max(fHypot, fHypot2);
                        float fAbs = fMax > 0.0f ? Math.abs(f13) / fMax : 0.0f;
                        if (fAbs != 0.0f) {
                            eVar.getClass();
                            Path path = this.f82136a;
                            path.reset();
                            C20730d.a[] aVarArr = eVar.f82132a;
                            if (aVarArr != null) {
                                C20730d.a.m27301b(aVarArr, path);
                            }
                            Path path2 = this.f82137b;
                            path2.reset();
                            if (eVar instanceof a) {
                                path2.setFillType(eVar.f82134c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                path2.addPath(path, matrix4);
                                canvas.clipPath(path2);
                            } else {
                                b bVar = (b) eVar;
                                float f14 = bVar.f82115i;
                                if (f14 != 0.0f || bVar.f82116j != 1.0f) {
                                    float f15 = bVar.f82117k;
                                    float f16 = (f14 + f15) % 1.0f;
                                    float f17 = (bVar.f82116j + f15) % 1.0f;
                                    if (this.f82141f == null) {
                                        this.f82141f = new PathMeasure();
                                    }
                                    this.f82141f.setPath(path, z11);
                                    float length = this.f82141f.getLength();
                                    float f18 = f16 * length;
                                    float f19 = f17 * length;
                                    path.reset();
                                    if (f18 > f19) {
                                        this.f82141f.getSegment(f18, length, path, z10);
                                        f10 = 0.0f;
                                        this.f82141f.getSegment(0.0f, f19, path, z10);
                                    } else {
                                        f10 = 0.0f;
                                        this.f82141f.getSegment(f18, f19, path, z10);
                                    }
                                    path.rLineTo(f10, f10);
                                }
                                path2.addPath(path, matrix4);
                                C20562d c20562d = bVar.f82112f;
                                float f20 = 255.0f;
                                if ((c20562d.f66692a == null && c20562d.f66694c == 0) ? false : true) {
                                    if (this.f82140e == null) {
                                        i12 = 16777215;
                                        Paint paint = new Paint(1);
                                        this.f82140e = paint;
                                        paint.setStyle(Paint.Style.FILL);
                                    } else {
                                        i12 = 16777215;
                                    }
                                    Paint paint2 = this.f82140e;
                                    Shader shader = c20562d.f66692a;
                                    if (shader != null) {
                                        shader.setLocalMatrix(matrix4);
                                        paint2.setShader(shader);
                                        paint2.setAlpha(Math.round(bVar.f82114h * 255.0f));
                                    } else {
                                        paint2.setShader(null);
                                        paint2.setAlpha(255);
                                        int i14 = c20562d.f66694c;
                                        float f21 = bVar.f82114h;
                                        PorterDuff.Mode mode = C24317f.f82101k;
                                        paint2.setColor((i14 & i12) | (((int) (Color.alpha(i14) * f21)) << 24));
                                    }
                                    paint2.setColorFilter(null);
                                    path2.setFillType(bVar.f82134c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                    canvas.drawPath(path2, paint2);
                                } else {
                                    f20 = 255.0f;
                                    i12 = 16777215;
                                }
                                C20562d c20562d2 = bVar.f82110d;
                                if (c20562d2.f66692a != null || c20562d2.f66694c != 0) {
                                    if (this.f82139d == null) {
                                        Paint paint3 = new Paint(1);
                                        this.f82139d = paint3;
                                        paint3.setStyle(Paint.Style.STROKE);
                                    }
                                    Paint paint4 = this.f82139d;
                                    Paint.Join join = bVar.f82119m;
                                    if (join != null) {
                                        paint4.setStrokeJoin(join);
                                    }
                                    Paint.Cap cap = bVar.f82118l;
                                    if (cap != null) {
                                        paint4.setStrokeCap(cap);
                                    }
                                    paint4.setStrokeMiter(bVar.f82120n);
                                    Shader shader2 = c20562d2.f66692a;
                                    if (shader2 != null) {
                                        shader2.setLocalMatrix(matrix4);
                                        paint4.setShader(shader2);
                                        paint4.setAlpha(Math.round(bVar.f82113g * f20));
                                    } else {
                                        paint4.setShader(null);
                                        paint4.setAlpha(255);
                                        int i15 = c20562d2.f66694c;
                                        float f22 = bVar.f82113g;
                                        PorterDuff.Mode mode2 = C24317f.f82101k;
                                        paint4.setColor((i15 & i12) | (((int) (Color.alpha(i15) * f22)) << 24));
                                    }
                                    paint4.setColorFilter(null);
                                    paint4.setStrokeWidth(bVar.f82111e * fMin * fAbs);
                                    canvas.drawPath(path2, paint4);
                                }
                            }
                        }
                        c10 = 1;
                    }
                    i13++;
                    cVar2 = cVar;
                    c11 = c10;
                    c12 = 0;
                }
                c10 = c11;
                i13++;
                cVar2 = cVar;
                c11 = c10;
                c12 = 0;
            }
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f82147l;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f82147l = i10;
        }

        public f(f fVar) {
            this.f82138c = new Matrix();
            this.f82143h = 0.0f;
            this.f82144i = 0.0f;
            this.f82145j = 0.0f;
            this.f82146k = 0.0f;
            this.f82147l = 255;
            this.f82148m = null;
            this.f82149n = null;
            C1199a<String, Object> c1199a = new C1199a<>();
            this.f82150o = c1199a;
            this.f82142g = new c(fVar.f82142g, c1199a);
            this.f82136a = new Path(fVar.f82136a);
            this.f82137b = new Path(fVar.f82137b);
            this.f82143h = fVar.f82143h;
            this.f82144i = fVar.f82144i;
            this.f82145j = fVar.f82145j;
            this.f82146k = fVar.f82146k;
            this.f82147l = fVar.f82147l;
            this.f82148m = fVar.f82148m;
            String str = fVar.f82148m;
            if (str != null) {
                c1199a.put(str, this);
            }
            this.f82149n = fVar.f82149n;
        }
    }
}
