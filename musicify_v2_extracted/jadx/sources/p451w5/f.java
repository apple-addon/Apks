package p451w5;

import F.C1093a;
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
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p253m2.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends p451w5.e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f80274k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f80275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuffColorFilter f80276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorFilter f80277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f80278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f80279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f80280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Matrix f80281h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f80282j;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends e {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p253m2.d f80283d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p253m2.d f80285f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f80284e = 0.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f80286g = 1.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f80287h = 1.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f80288i = 0.0f;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f80289j = 1.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f80290k = 0.0f;
        public Paint.Cap l = Paint.Cap.BUTT;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Paint.Join f80291m = Paint.Join.MITER;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f80292n = 4.0f;

        @Override // w5.f.d
        public final boolean a() {
            return this.f80285f.b() || this.f80283d.b();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x001c  */
        @Override // w5.f.d
        public final boolean b(int[] iArr) {
            boolean z10;
            p253m2.d dVar = this.f80285f;
            boolean z11 = false;
            if (dVar.b()) {
                ColorStateList colorStateList = dVar.f65042b;
                int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
                if (colorForState != dVar.f65043c) {
                    dVar.f65043c = colorForState;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            p253m2.d dVar2 = this.f80283d;
            if (dVar2.b()) {
                ColorStateList colorStateList2 = dVar2.f65042b;
                int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
                if (colorForState2 != dVar2.f65043c) {
                    dVar2.f65043c = colorForState2;
                    z11 = true;
                }
            }
            return z10 | z11;
        }

        public float getFillAlpha() {
            return this.f80287h;
        }

        public int getFillColor() {
            return this.f80285f.f65043c;
        }

        public float getStrokeAlpha() {
            return this.f80286g;
        }

        public int getStrokeColor() {
            return this.f80283d.f65043c;
        }

        public float getStrokeWidth() {
            return this.f80284e;
        }

        public float getTrimPathEnd() {
            return this.f80289j;
        }

        public float getTrimPathOffset() {
            return this.f80290k;
        }

        public float getTrimPathStart() {
            return this.f80288i;
        }

        public void setFillAlpha(float f10) {
            this.f80287h = f10;
        }

        public void setFillColor(int i10) {
            this.f80285f.f65043c = i10;
        }

        public void setStrokeAlpha(float f10) {
            this.f80286g = f10;
        }

        public void setStrokeColor(int i10) {
            this.f80283d.f65043c = i10;
        }

        public void setStrokeWidth(float f10) {
            this.f80284e = f10;
        }

        public void setTrimPathEnd(float f10) {
            this.f80289j = f10;
        }

        public void setTrimPathOffset(float f10) {
            this.f80290k = f10;
        }

        public void setTrimPathStart(float f10) {
            this.f80288i = f10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d {
        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f80322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C0863f f80323b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorStateList f80324c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public PorterDuff.Mode f80325d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f80326e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Bitmap f80327f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ColorStateList f80328g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public PorterDuff.Mode f80329h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f80330i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f80331j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f80332k;
        public Paint l;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f80322a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new f(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new f(this);
        }
    }

    public f() {
        this.f80279f = true;
        this.f80280g = new float[9];
        this.f80281h = new Matrix();
        this.f80282j = new Rect();
        g gVar = new g();
        gVar.f80324c = null;
        gVar.f80325d = f80274k;
        gVar.f80323b = new C0863f();
        this.f80275b = gVar;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f80273a;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f80282j;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f80277d;
        if (colorFilter == null) {
            colorFilter = this.f80276c;
        }
        Matrix matrix = this.f80281h;
        canvas.getMatrix(matrix);
        float[] fArr = this.f80280g;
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
        int iMin = Math.min(C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, iWidth);
        int iMin2 = Math.min(C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, iHeight);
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
        g gVar = this.f80275b;
        Bitmap bitmap = gVar.f80327f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != gVar.f80327f.getHeight()) {
            gVar.f80327f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            gVar.f80332k = true;
        }
        if (this.f80279f) {
            g gVar2 = this.f80275b;
            if (gVar2.f80332k || gVar2.f80328g != gVar2.f80324c || gVar2.f80329h != gVar2.f80325d || gVar2.f80331j != gVar2.f80326e || gVar2.f80330i != gVar2.f80323b.getRootAlpha()) {
                g gVar3 = this.f80275b;
                gVar3.f80327f.eraseColor(0);
                Canvas canvas2 = new Canvas(gVar3.f80327f);
                C0863f c0863f = gVar3.f80323b;
                c0863f.a(c0863f.f80314g, C0863f.f80307p, canvas2, iMin, iMin2);
                g gVar4 = this.f80275b;
                gVar4.f80328g = gVar4.f80324c;
                gVar4.f80329h = gVar4.f80325d;
                gVar4.f80330i = gVar4.f80323b.getRootAlpha();
                gVar4.f80331j = gVar4.f80326e;
                gVar4.f80332k = false;
            }
        } else {
            g gVar5 = this.f80275b;
            gVar5.f80327f.eraseColor(0);
            Canvas canvas3 = new Canvas(gVar5.f80327f);
            C0863f c0863f2 = gVar5.f80323b;
            c0863f2.a(c0863f2.f80314g, C0863f.f80307p, canvas3, iMin, iMin2);
        }
        g gVar6 = this.f80275b;
        if (gVar6.f80323b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (gVar6.l == null) {
                Paint paint2 = new Paint();
                gVar6.l = paint2;
                paint2.setFilterBitmap(true);
            }
            gVar6.l.setAlpha(gVar6.f80323b.getRootAlpha());
            gVar6.l.setColorFilter(colorFilter);
            paint = gVar6.l;
        }
        canvas.drawBitmap(gVar6.f80327f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f80273a;
        return drawable != null ? drawable.getAlpha() : this.f80275b.f80323b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.f80275b.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f80273a;
        return drawable != null ? drawable.getColorFilter() : this.f80277d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f80273a != null) {
            return new h(this.f80273a.getConstantState());
        }
        this.f80275b.f80322a = getChangingConfigurations();
        return this.f80275b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f80273a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f80275b.f80323b.f80316i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f80273a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f80275b.f80323b.f80315h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f80273a;
        return drawable != null ? drawable.isAutoMirrored() : this.f80275b.f80326e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        g gVar = this.f80275b;
        if (gVar == null) {
            return false;
        }
        C0863f c0863f = gVar.f80323b;
        if (c0863f.f80320n == null) {
            c0863f.f80320n = Boolean.valueOf(c0863f.f80314g.a());
        }
        if (c0863f.f80320n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.f80275b.f80324c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f80278e && super.mutate() == this) {
            g gVar = this.f80275b;
            g gVar2 = new g();
            gVar2.f80324c = null;
            gVar2.f80325d = f80274k;
            if (gVar != null) {
                gVar2.f80322a = gVar.f80322a;
                C0863f c0863f = new C0863f(gVar.f80323b);
                gVar2.f80323b = c0863f;
                if (gVar.f80323b.f80312e != null) {
                    c0863f.f80312e = new Paint(gVar.f80323b.f80312e);
                }
                if (gVar.f80323b.f80311d != null) {
                    gVar2.f80323b.f80311d = new Paint(gVar.f80323b.f80311d);
                }
                gVar2.f80324c = gVar.f80324c;
                gVar2.f80325d = gVar.f80325d;
                gVar2.f80326e = gVar.f80326e;
            }
            this.f80275b = gVar2;
            this.f80278e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        g gVar = this.f80275b;
        ColorStateList colorStateList = gVar.f80324c;
        if (colorStateList == null || (mode = gVar.f80325d) == null) {
            z10 = false;
        } else {
            this.f80276c = a(colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        C0863f c0863f = gVar.f80323b;
        if (c0863f.f80320n == null) {
            c0863f.f80320n = Boolean.valueOf(c0863f.f80314g.a());
        }
        if (c0863f.f80320n.booleanValue()) {
            boolean zB = gVar.f80323b.f80314g.b(iArr);
            gVar.f80332k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z10;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f80275b.f80323b.getRootAlpha() != i10) {
            this.f80275b.f80323b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.setAutoMirrored(z10);
        } else {
            this.f80275b.f80326e = z10;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f80277d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            p292o2.a.a(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        g gVar = this.f80275b;
        if (gVar.f80324c != colorStateList) {
            gVar.f80324c = colorStateList;
            this.f80276c = a(colorStateList, gVar.f80325d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        g gVar = this.f80275b;
        if (gVar.f80325d != mode) {
            gVar.f80325d = mode;
            this.f80276c = a(gVar.f80324c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f80273a;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f80333a;

        public h(Drawable.ConstantState constantState) {
            this.f80333a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            return this.f80333a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f80333a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            f fVar = new f();
            fVar.f80273a = (VectorDrawable) this.f80333a.newDrawable();
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            f fVar = new f();
            fVar.f80273a = (VectorDrawable) this.f80333a.newDrawable(resources);
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            f fVar = new f();
            fVar.f80273a = (VectorDrawable) this.f80333a.newDrawable(resources, theme);
            return fVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public n2.d.a[] f80304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f80305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f80306c;

        public e() {
            this.f80304a = null;
            this.f80306c = 0;
        }

        public n2.d.a[] getPathData() {
            return this.f80304a;
        }

        public String getPathName() {
            return this.f80305b;
        }

        public void setPathData(n2.d.a[] aVarArr) {
            n2.d.a[] aVarArr2 = this.f80304a;
            boolean z10 = false;
            if (aVarArr2 != null && aVarArr != null && aVarArr2.length == aVarArr.length) {
                int i10 = 0;
                while (true) {
                    if (i10 >= aVarArr2.length) {
                        z10 = true;
                        break;
                    }
                    n2.d.a aVar = aVarArr2[i10];
                    char c10 = aVar.f65675a;
                    n2.d.a aVar2 = aVarArr[i10];
                    if (c10 != aVar2.f65675a || aVar.f65676b.length != aVar2.f65676b.length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            if (!z10) {
                this.f80304a = p272n2.d.c(aVarArr);
                return;
            }
            n2.d.a[] aVarArr3 = this.f80304a;
            for (int i11 = 0; i11 < aVarArr.length; i11++) {
                aVarArr3[i11].f65675a = aVarArr[i11].f65675a;
                int i12 = 0;
                while (true) {
                    float[] fArr = aVarArr[i11].f65676b;
                    if (i12 < fArr.length) {
                        aVarArr3[i11].f65676b[i12] = fArr[i12];
                        i12++;
                    }
                }
            }
        }

        public e(e eVar) {
            this.f80304a = null;
            this.f80306c = 0;
            this.f80305b = eVar.f80305b;
            this.f80304a = p272n2.d.c(eVar.f80304a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C0863f c0863f;
        boolean z10;
        int i10;
        int i11;
        int i12;
        boolean z11;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.f80273a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        g gVar = this.f80275b;
        gVar.f80323b = new C0863f();
        TypedArray typedArrayE = i.e(resources, theme, attributeSet, p451w5.a.f80253a);
        g gVar2 = this.f80275b;
        C0863f c0863f2 = gVar2.f80323b;
        int i13 = !i.d(xmlPullParser, "tintMode") ? -1 : typedArrayE.getInt(6, -1);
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
        gVar2.f80325d = mode;
        ColorStateList colorStateListB = i.b(typedArrayE, xmlPullParser, theme);
        if (colorStateListB != null) {
            gVar2.f80324c = colorStateListB;
        }
        boolean z12 = gVar2.f80326e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z12 = typedArrayE.getBoolean(5, z12);
        }
        gVar2.f80326e = z12;
        float f10 = c0863f2.f80317j;
        boolean z13 = false;
        int i15 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f10 = typedArrayE.getFloat(7, f10);
        }
        c0863f2.f80317j = f10;
        float f11 = c0863f2.f80318k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f11 = typedArrayE.getFloat(8, f11);
        }
        c0863f2.f80318k = f11;
        if (c0863f2.f80317j <= 0.0f) {
            throw new XmlPullParserException(typedArrayE.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f11 > 0.0f) {
            c0863f2.f80315h = typedArrayE.getDimension(3, c0863f2.f80315h);
            int i16 = 2;
            float dimension = typedArrayE.getDimension(2, c0863f2.f80316i);
            c0863f2.f80316i = dimension;
            if (c0863f2.f80315h <= 0.0f) {
                throw new XmlPullParserException(typedArrayE.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > 0.0f) {
                float alpha = c0863f2.getAlpha();
                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                    alpha = typedArrayE.getFloat(4, alpha);
                }
                c0863f2.setAlpha(alpha);
                String string = typedArrayE.getString(0);
                if (string != null) {
                    c0863f2.f80319m = string;
                    c0863f2.f80321o.put(string, c0863f2);
                }
                typedArrayE.recycle();
                gVar.f80322a = getChangingConfigurations();
                gVar.f80332k = true;
                g gVar3 = this.f80275b;
                C0863f c0863f3 = gVar3.f80323b;
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.push(c0863f3.f80314g);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z14 = true;
                while (eventType != i15 && (xmlPullParser.getDepth() >= depth || eventType != i14)) {
                    if (eventType == i16) {
                        String name = xmlPullParser.getName();
                        c cVar = (c) arrayDeque.peek();
                        boolean zEquals = "path".equals(name);
                        C1093a<String, Object> c1093a = c0863f3.f80321o;
                        c0863f = c0863f3;
                        if (zEquals) {
                            b bVar = new b();
                            TypedArray typedArrayE2 = i.e(resources, theme, attributeSet, p451w5.a.f80255c);
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                String string2 = typedArrayE2.getString(0);
                                if (string2 != null) {
                                    bVar.f80305b = string2;
                                }
                                String string3 = typedArrayE2.getString(2);
                                if (string3 != null) {
                                    bVar.f80304a = p272n2.d.b(string3);
                                }
                                bVar.f80285f = i.c(typedArrayE2, xmlPullParser, theme, "fillColor", 1);
                                float f12 = bVar.f80287h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                    f12 = typedArrayE2.getFloat(12, f12);
                                }
                                bVar.f80287h = f12;
                                int i17 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayE2.getInt(8, -1) : -1;
                                Paint.Cap cap2 = bVar.l;
                                if (i17 == 0) {
                                    cap = Paint.Cap.BUTT;
                                } else if (i17 != 1) {
                                    cap = i17 != 2 ? cap2 : Paint.Cap.SQUARE;
                                } else {
                                    cap = Paint.Cap.ROUND;
                                }
                                bVar.l = cap;
                                int i18 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayE2.getInt(9, -1) : -1;
                                Paint.Join join2 = bVar.f80291m;
                                if (i18 == 0) {
                                    join = Paint.Join.MITER;
                                } else if (i18 != 1) {
                                    join = i18 != 2 ? join2 : Paint.Join.BEVEL;
                                } else {
                                    join = Paint.Join.ROUND;
                                }
                                bVar.f80291m = join;
                                float f13 = bVar.f80292n;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                    f13 = typedArrayE2.getFloat(10, f13);
                                }
                                bVar.f80292n = f13;
                                bVar.f80283d = i.c(typedArrayE2, xmlPullParser, theme, "strokeColor", 3);
                                float f14 = bVar.f80286g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                    f14 = typedArrayE2.getFloat(11, f14);
                                }
                                bVar.f80286g = f14;
                                float f15 = bVar.f80284e;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                    f15 = typedArrayE2.getFloat(4, f15);
                                }
                                bVar.f80284e = f15;
                                float f16 = bVar.f80289j;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                    f16 = typedArrayE2.getFloat(6, f16);
                                }
                                bVar.f80289j = f16;
                                float f17 = bVar.f80290k;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                    f17 = typedArrayE2.getFloat(7, f17);
                                }
                                bVar.f80290k = f17;
                                float f18 = bVar.f80288i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                    f18 = typedArrayE2.getFloat(5, f18);
                                }
                                bVar.f80288i = f18;
                                int i19 = bVar.f80306c;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                    i19 = typedArrayE2.getInt(13, i19);
                                }
                                bVar.f80306c = i19;
                            }
                            typedArrayE2.recycle();
                            cVar.f80294b.add(bVar);
                            if (bVar.getPathName() != null) {
                                c1093a.put(bVar.getPathName(), bVar);
                            }
                            gVar3.f80322a = gVar3.f80322a;
                            z11 = false;
                            i12 = 1;
                            z14 = false;
                        } else {
                            depth = depth;
                            if ("clip-path".equals(name)) {
                                a aVar = new a();
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                    TypedArray typedArrayE3 = i.e(resources, theme, attributeSet, p451w5.a.f80256d);
                                    String string4 = typedArrayE3.getString(0);
                                    if (string4 != null) {
                                        aVar.f80305b = string4;
                                    }
                                    String string5 = typedArrayE3.getString(1);
                                    if (string5 != null) {
                                        aVar.f80304a = p272n2.d.b(string5);
                                    }
                                    aVar.f80306c = !i.d(xmlPullParser, "fillType") ? 0 : typedArrayE3.getInt(2, 0);
                                    typedArrayE3.recycle();
                                }
                                cVar.f80294b.add(aVar);
                                if (aVar.getPathName() != null) {
                                    c1093a.put(aVar.getPathName(), aVar);
                                }
                                gVar3.f80322a = gVar3.f80322a;
                            } else if ("group".equals(name)) {
                                c cVar2 = new c();
                                TypedArray typedArrayE4 = i.e(resources, theme, attributeSet, p451w5.a.f80254b);
                                float f19 = cVar2.f80295c;
                                if (i.d(xmlPullParser, "rotation")) {
                                    f19 = typedArrayE4.getFloat(5, f19);
                                }
                                cVar2.f80295c = f19;
                                i12 = 1;
                                cVar2.f80296d = typedArrayE4.getFloat(1, cVar2.f80296d);
                                cVar2.f80297e = typedArrayE4.getFloat(2, cVar2.f80297e);
                                float f20 = cVar2.f80298f;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                    f20 = typedArrayE4.getFloat(3, f20);
                                }
                                cVar2.f80298f = f20;
                                float f21 = cVar2.f80299g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                    f21 = typedArrayE4.getFloat(4, f21);
                                }
                                cVar2.f80299g = f21;
                                float f22 = cVar2.f80300h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                    f22 = typedArrayE4.getFloat(6, f22);
                                }
                                cVar2.f80300h = f22;
                                float f23 = cVar2.f80301i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                    f23 = typedArrayE4.getFloat(7, f23);
                                }
                                cVar2.f80301i = f23;
                                z11 = false;
                                String string6 = typedArrayE4.getString(0);
                                if (string6 != null) {
                                    cVar2.f80303k = string6;
                                }
                                cVar2.c();
                                typedArrayE4.recycle();
                                cVar.f80294b.add(cVar2);
                                arrayDeque.push(cVar2);
                                if (cVar2.getGroupName() != null) {
                                    c1093a.put(cVar2.getGroupName(), cVar2);
                                }
                                gVar3.f80322a = gVar3.f80322a;
                            }
                            z11 = false;
                            i12 = 1;
                        }
                        z10 = z11;
                        i10 = i12;
                        i11 = 3;
                    } else {
                        c0863f = c0863f3;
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
                    c0863f3 = c0863f;
                    depth = depth;
                    i16 = 2;
                }
                if (!z14) {
                    this.f80276c = a(gVar.f80324c, gVar.f80325d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(typedArrayE.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(typedArrayE.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f80293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<d> f80294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f80295c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f80296d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f80297e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f80298f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f80299g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f80300h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f80301i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Matrix f80302j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f80303k;

        public c() {
            this.f80293a = new Matrix();
            this.f80294b = new ArrayList<>();
            this.f80295c = 0.0f;
            this.f80296d = 0.0f;
            this.f80297e = 0.0f;
            this.f80298f = 1.0f;
            this.f80299g = 1.0f;
            this.f80300h = 0.0f;
            this.f80301i = 0.0f;
            this.f80302j = new Matrix();
            this.f80303k = null;
        }

        @Override // w5.f.d
        public final boolean a() {
            int i10 = 0;
            while (true) {
                ArrayList<d> arrayList = this.f80294b;
                if (i10 >= arrayList.size()) {
                    return false;
                }
                if (arrayList.get(i10).a()) {
                    return true;
                }
                i10++;
            }
        }

        @Override // w5.f.d
        public final boolean b(int[] iArr) {
            int i10 = 0;
            boolean zB = false;
            while (true) {
                ArrayList<d> arrayList = this.f80294b;
                if (i10 >= arrayList.size()) {
                    return zB;
                }
                zB |= arrayList.get(i10).b(iArr);
                i10++;
            }
        }

        public final void c() {
            Matrix matrix = this.f80302j;
            matrix.reset();
            matrix.postTranslate(-this.f80296d, -this.f80297e);
            matrix.postScale(this.f80298f, this.f80299g);
            matrix.postRotate(this.f80295c, 0.0f, 0.0f);
            matrix.postTranslate(this.f80300h + this.f80296d, this.f80301i + this.f80297e);
        }

        public String getGroupName() {
            return this.f80303k;
        }

        public Matrix getLocalMatrix() {
            return this.f80302j;
        }

        public float getPivotX() {
            return this.f80296d;
        }

        public float getPivotY() {
            return this.f80297e;
        }

        public float getRotation() {
            return this.f80295c;
        }

        public float getScaleX() {
            return this.f80298f;
        }

        public float getScaleY() {
            return this.f80299g;
        }

        public float getTranslateX() {
            return this.f80300h;
        }

        public float getTranslateY() {
            return this.f80301i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f80296d) {
                this.f80296d = f10;
                c();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f80297e) {
                this.f80297e = f10;
                c();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f80295c) {
                this.f80295c = f10;
                c();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f80298f) {
                this.f80298f = f10;
                c();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f80299g) {
                this.f80299g = f10;
                c();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f80300h) {
                this.f80300h = f10;
                c();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f80301i) {
                this.f80301i = f10;
                c();
            }
        }

        public c(c cVar, C1093a<String, Object> c1093a) {
            e aVar;
            this.f80293a = new Matrix();
            this.f80294b = new ArrayList<>();
            this.f80295c = 0.0f;
            this.f80296d = 0.0f;
            this.f80297e = 0.0f;
            this.f80298f = 1.0f;
            this.f80299g = 1.0f;
            this.f80300h = 0.0f;
            this.f80301i = 0.0f;
            Matrix matrix = new Matrix();
            this.f80302j = matrix;
            this.f80303k = null;
            this.f80295c = cVar.f80295c;
            this.f80296d = cVar.f80296d;
            this.f80297e = cVar.f80297e;
            this.f80298f = cVar.f80298f;
            this.f80299g = cVar.f80299g;
            this.f80300h = cVar.f80300h;
            this.f80301i = cVar.f80301i;
            String str = cVar.f80303k;
            this.f80303k = str;
            if (str != null) {
                c1093a.put(str, this);
            }
            matrix.set(cVar.f80302j);
            ArrayList<d> arrayList = cVar.f80294b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                d dVar = arrayList.get(i10);
                if (dVar instanceof c) {
                    this.f80294b.add(new c((c) dVar, c1093a));
                } else {
                    if (dVar instanceof b) {
                        b bVar = (b) dVar;
                        b bVar2 = new b(bVar);
                        bVar2.f80284e = 0.0f;
                        bVar2.f80286g = 1.0f;
                        bVar2.f80287h = 1.0f;
                        bVar2.f80288i = 0.0f;
                        bVar2.f80289j = 1.0f;
                        bVar2.f80290k = 0.0f;
                        bVar2.l = Paint.Cap.BUTT;
                        bVar2.f80291m = Paint.Join.MITER;
                        bVar2.f80292n = 4.0f;
                        bVar2.f80283d = bVar.f80283d;
                        bVar2.f80284e = bVar.f80284e;
                        bVar2.f80286g = bVar.f80286g;
                        bVar2.f80285f = bVar.f80285f;
                        bVar2.f80306c = bVar.f80306c;
                        bVar2.f80287h = bVar.f80287h;
                        bVar2.f80288i = bVar.f80288i;
                        bVar2.f80289j = bVar.f80289j;
                        bVar2.f80290k = bVar.f80290k;
                        bVar2.l = bVar.l;
                        bVar2.f80291m = bVar.f80291m;
                        bVar2.f80292n = bVar.f80292n;
                        aVar = bVar2;
                    } else if (dVar instanceof a) {
                        aVar = new a((a) dVar);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.f80294b.add(aVar);
                    String str2 = aVar.f80305b;
                    if (str2 != null) {
                        c1093a.put(str2, aVar);
                    }
                }
            }
        }
    }

    public f(g gVar) {
        this.f80279f = true;
        this.f80280g = new float[9];
        this.f80281h = new Matrix();
        this.f80282j = new Rect();
        this.f80275b = gVar;
        this.f80276c = a(gVar.f80324c, gVar.f80325d);
    }

    /* JADX INFO: renamed from: w5.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0863f {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final Matrix f80307p = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Path f80308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f80309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Matrix f80310c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Paint f80311d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Paint f80312e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public PathMeasure f80313f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final c f80314g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f80315h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f80316i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f80317j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f80318k;
        public int l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f80319m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Boolean f80320n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final C1093a<String, Object> f80321o;

        public C0863f() {
            this.f80310c = new Matrix();
            this.f80315h = 0.0f;
            this.f80316i = 0.0f;
            this.f80317j = 0.0f;
            this.f80318k = 0.0f;
            this.l = 255;
            this.f80319m = null;
            this.f80320n = null;
            this.f80321o = new C1093a<>();
            this.f80314g = new c();
            this.f80308a = new Path();
            this.f80309b = new Path();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(c cVar, Matrix matrix, Canvas canvas, int i10, int i11) {
            char c10;
            float f10;
            int i12;
            c cVar2 = cVar;
            char c11 = 1;
            cVar2.f80293a.set(matrix);
            Matrix matrix2 = cVar2.f80302j;
            Matrix matrix3 = cVar2.f80293a;
            matrix3.preConcat(matrix2);
            canvas.save();
            char c12 = 0;
            int i13 = 0;
            while (true) {
                ArrayList<d> arrayList = cVar2.f80294b;
                if (i13 >= arrayList.size()) {
                    canvas.restore();
                    return;
                }
                d dVar = arrayList.get(i13);
                if (dVar instanceof c) {
                    a((c) dVar, matrix3, canvas, i10, i11);
                } else {
                    if (dVar instanceof e) {
                        e eVar = (e) dVar;
                        float f11 = i10 / this.f80317j;
                        float f12 = i11 / this.f80318k;
                        float fMin = Math.min(f11, f12);
                        Matrix matrix4 = this.f80310c;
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
                            Path path = this.f80308a;
                            path.reset();
                            n2.d.a[] aVarArr = eVar.f80304a;
                            if (aVarArr != null) {
                                n2.d.a.b(aVarArr, path);
                            }
                            Path path2 = this.f80309b;
                            path2.reset();
                            if (eVar instanceof a) {
                                path2.setFillType(eVar.f80306c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                path2.addPath(path, matrix4);
                                canvas.clipPath(path2);
                            } else {
                                b bVar = (b) eVar;
                                float f14 = bVar.f80288i;
                                if (f14 != 0.0f || bVar.f80289j != 1.0f) {
                                    float f15 = bVar.f80290k;
                                    float f16 = (f14 + f15) % 1.0f;
                                    float f17 = (bVar.f80289j + f15) % 1.0f;
                                    if (this.f80313f == null) {
                                        this.f80313f = new PathMeasure();
                                    }
                                    this.f80313f.setPath(path, z11);
                                    float length = this.f80313f.getLength();
                                    float f18 = f16 * length;
                                    float f19 = f17 * length;
                                    path.reset();
                                    if (f18 > f19) {
                                        this.f80313f.getSegment(f18, length, path, z10);
                                        f10 = 0.0f;
                                        this.f80313f.getSegment(0.0f, f19, path, z10);
                                    } else {
                                        f10 = 0.0f;
                                        this.f80313f.getSegment(f18, f19, path, z10);
                                    }
                                    path.rLineTo(f10, f10);
                                }
                                path2.addPath(path, matrix4);
                                p253m2.d dVar2 = bVar.f80285f;
                                float f20 = 255.0f;
                                if ((dVar2.f65041a == null && dVar2.f65043c == 0) ? false : true) {
                                    if (this.f80312e == null) {
                                        i12 = 16777215;
                                        Paint paint = new Paint(1);
                                        this.f80312e = paint;
                                        paint.setStyle(Paint.Style.FILL);
                                    } else {
                                        i12 = 16777215;
                                    }
                                    Paint paint2 = this.f80312e;
                                    Shader shader = dVar2.f65041a;
                                    if (shader != null) {
                                        shader.setLocalMatrix(matrix4);
                                        paint2.setShader(shader);
                                        paint2.setAlpha(Math.round(bVar.f80287h * 255.0f));
                                    } else {
                                        paint2.setShader(null);
                                        paint2.setAlpha(255);
                                        int i14 = dVar2.f65043c;
                                        float f21 = bVar.f80287h;
                                        PorterDuff.Mode mode = f.f80274k;
                                        paint2.setColor((i14 & i12) | (((int) (Color.alpha(i14) * f21)) << 24));
                                    }
                                    paint2.setColorFilter(null);
                                    path2.setFillType(bVar.f80306c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                    canvas.drawPath(path2, paint2);
                                } else {
                                    f20 = 255.0f;
                                    i12 = 16777215;
                                }
                                p253m2.d dVar3 = bVar.f80283d;
                                if (dVar3.f65041a != null || dVar3.f65043c != 0) {
                                    if (this.f80311d == null) {
                                        Paint paint3 = new Paint(1);
                                        this.f80311d = paint3;
                                        paint3.setStyle(Paint.Style.STROKE);
                                    }
                                    Paint paint4 = this.f80311d;
                                    Paint.Join join = bVar.f80291m;
                                    if (join != null) {
                                        paint4.setStrokeJoin(join);
                                    }
                                    Paint.Cap cap = bVar.l;
                                    if (cap != null) {
                                        paint4.setStrokeCap(cap);
                                    }
                                    paint4.setStrokeMiter(bVar.f80292n);
                                    Shader shader2 = dVar3.f65041a;
                                    if (shader2 != null) {
                                        shader2.setLocalMatrix(matrix4);
                                        paint4.setShader(shader2);
                                        paint4.setAlpha(Math.round(bVar.f80286g * f20));
                                    } else {
                                        paint4.setShader(null);
                                        paint4.setAlpha(255);
                                        int i15 = dVar3.f65043c;
                                        float f22 = bVar.f80286g;
                                        PorterDuff.Mode mode2 = f.f80274k;
                                        paint4.setColor((i15 & i12) | (((int) (Color.alpha(i15) * f22)) << 24));
                                    }
                                    paint4.setColorFilter(null);
                                    paint4.setStrokeWidth(bVar.f80284e * fMin * fAbs);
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
            return this.l;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.l = i10;
        }

        public C0863f(C0863f c0863f) {
            this.f80310c = new Matrix();
            this.f80315h = 0.0f;
            this.f80316i = 0.0f;
            this.f80317j = 0.0f;
            this.f80318k = 0.0f;
            this.l = 255;
            this.f80319m = null;
            this.f80320n = null;
            C1093a<String, Object> c1093a = new C1093a<>();
            this.f80321o = c1093a;
            this.f80314g = new c(c0863f.f80314g, c1093a);
            this.f80308a = new Path(c0863f.f80308a);
            this.f80309b = new Path(c0863f.f80309b);
            this.f80315h = c0863f.f80315h;
            this.f80316i = c0863f.f80316i;
            this.f80317j = c0863f.f80317j;
            this.f80318k = c0863f.f80318k;
            this.l = c0863f.l;
            this.f80319m = c0863f.f80319m;
            String str = c0863f.f80319m;
            if (str != null) {
                c1093a.put(str, this);
            }
            this.f80320n = c0863f.f80320n;
        }
    }
}
