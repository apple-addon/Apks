package Bf;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class g extends Drawable implements n {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final Paint f1305Z;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Paint f1306H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final Paint f1307L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final Af.a f1308M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final a f1309Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final k f1310T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public PorterDuffColorFilter f1311U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public PorterDuffColorFilter f1312V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f1313W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final RectF f1314X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f1315Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f1316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m.g[] f1317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m.g[] f1318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BitSet f1319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f1321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f1322g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f1323h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f1324j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RectF f1325k;
    public final Region l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Region f1326x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public j f1327y;

    /* JADX INFO: compiled from: MusicApp */
    public class a {
        public a() {
        }
    }

    static {
        Paint paint = new Paint(1);
        f1305Z = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new j());
    }

    public final void b(RectF rectF, Path path) {
        b bVar = this.f1316a;
        this.f1310T.a(bVar.f1329a, bVar.f1337i, rectF, this.f1309Q, path);
        if (this.f1316a.f1336h != 1.0f) {
            Matrix matrix = this.f1321f;
            matrix.reset();
            float f10 = this.f1316a.f1336h;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f1314X, true);
    }

    public final int c(int i10) {
        b bVar = this.f1316a;
        float f10 = bVar.f1340m + 0.0f + bVar.l;
        p305of.a aVar = bVar.f1330b;
        return aVar != null ? aVar.a(f10, i10) : i10;
    }

    public final void d(Canvas canvas) {
        this.f1319d.cardinality();
        int i10 = this.f1316a.f1343p;
        Path path = this.f1322g;
        Af.a aVar = this.f1308M;
        if (i10 != 0) {
            canvas.drawPath(path, aVar.f478a);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            m.g gVar = this.f1317b[i11];
            int i12 = this.f1316a.f1342o;
            Matrix matrix = m.g.f1412b;
            gVar.a(matrix, aVar, i12, canvas);
            this.f1318c[i11].a(matrix, aVar, this.f1316a.f1342o, canvas);
        }
        if (this.f1315Y) {
            b bVar = this.f1316a;
            int iSin = (int) (Math.sin(Math.toRadians(bVar.f1344q)) * ((double) bVar.f1343p));
            int iH = h();
            canvas.translate(-iSin, -iH);
            canvas.drawPath(path, f1305Z);
            canvas.translate(iSin, iH);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint = this.f1306H;
        paint.setColorFilter(this.f1311U);
        int alpha = paint.getAlpha();
        int i10 = this.f1316a.f1339k;
        paint.setAlpha(((i10 + (i10 >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.f1307L;
        paint2.setColorFilter(this.f1312V);
        paint2.setStrokeWidth(this.f1316a.f1338j);
        int alpha2 = paint2.getAlpha();
        int i11 = this.f1316a.f1339k;
        paint2.setAlpha(((i11 + (i11 >>> 7)) * alpha2) >>> 8);
        boolean z10 = this.f1320e;
        Path path = this.f1322g;
        if (z10) {
            float f10 = -(j() ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            j jVar = this.f1316a.f1329a;
            j.a aVarG = jVar.g();
            c bVar = jVar.f1352e;
            if (!(bVar instanceof h)) {
                bVar = new Bf.b(f10, bVar);
            }
            aVarG.f1363e = bVar;
            c bVar2 = jVar.f1353f;
            if (!(bVar2 instanceof h)) {
                bVar2 = new Bf.b(f10, bVar2);
            }
            aVarG.f1364f = bVar2;
            c bVar3 = jVar.f1355h;
            if (!(bVar3 instanceof h)) {
                bVar3 = new Bf.b(f10, bVar3);
            }
            aVarG.f1366h = bVar3;
            c bVar4 = jVar.f1354g;
            if (!(bVar4 instanceof h)) {
                bVar4 = new Bf.b(f10, bVar4);
            }
            aVarG.f1365g = bVar4;
            j jVarA = aVarG.a();
            this.f1327y = jVarA;
            float f11 = this.f1316a.f1337i;
            RectF rectF = this.f1325k;
            rectF.set(g());
            float strokeWidth = j() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            this.f1310T.a(jVarA, f11, rectF, null, this.f1323h);
            b(g(), path);
            this.f1320e = false;
        }
        b bVar5 = this.f1316a;
        int i12 = bVar5.f1341n;
        if (i12 != 1 && bVar5.f1342o > 0) {
            if (i12 == 2) {
                canvas.save();
                b bVar6 = this.f1316a;
                canvas.translate((int) (Math.sin(Math.toRadians(bVar6.f1344q)) * ((double) bVar6.f1343p)), h());
                if (this.f1315Y) {
                    RectF rectF2 = this.f1314X;
                    int iWidth = (int) (rectF2.width() - getBounds().width());
                    int iHeight = (int) (rectF2.height() - getBounds().height());
                    if (iWidth < 0 || iHeight < 0) {
                        throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f1316a.f1342o * 2) + ((int) rectF2.width()) + iWidth, (this.f1316a.f1342o * 2) + ((int) rectF2.height()) + iHeight, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    float f12 = (getBounds().left - this.f1316a.f1342o) - iWidth;
                    float f13 = (getBounds().top - this.f1316a.f1342o) - iHeight;
                    canvas2.translate(-f12, -f13);
                    d(canvas2);
                    canvas.drawBitmap(bitmapCreateBitmap, f12, f13, (Paint) null);
                    bitmapCreateBitmap.recycle();
                    canvas.restore();
                } else {
                    d(canvas);
                    canvas.restore();
                }
            } else if (!bVar5.f1329a.f(g())) {
                path.isConvex();
            }
        }
        b bVar7 = this.f1316a;
        Paint.Style style = bVar7.f1345r;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            e(canvas, paint, path, bVar7.f1329a, g());
        }
        if (j()) {
            f(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final void e(Canvas canvas, Paint paint, Path path, j jVar, RectF rectF) {
        if (!jVar.f(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = jVar.f1353f.a(rectF) * this.f1316a.f1337i;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public void f(Canvas canvas) {
        Paint paint = this.f1307L;
        Path path = this.f1323h;
        j jVar = this.f1327y;
        RectF rectF = this.f1325k;
        rectF.set(g());
        float strokeWidth = j() ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        e(canvas, paint, path, jVar, rectF);
    }

    public final RectF g() {
        RectF rectF = this.f1324j;
        rectF.set(getBounds());
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f1316a.f1339k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f1316a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        b bVar = this.f1316a;
        if (bVar.f1341n == 2) {
            return;
        }
        if (bVar.f1329a.f(g())) {
            outline.setRoundRect(getBounds(), i() * this.f1316a.f1337i);
        } else {
            RectF rectFG = g();
            Path path = this.f1322g;
            b(rectFG, path);
            p284nf.a.C0780a.a(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f1316a.f1335g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // Bf.n
    public final j getShapeAppearanceModel() {
        return this.f1316a.f1329a;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.l;
        region.set(bounds);
        RectF rectFG = g();
        Path path = this.f1322g;
        b(rectFG, path);
        Region region2 = this.f1326x;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final int h() {
        b bVar = this.f1316a;
        return (int) (Math.cos(Math.toRadians(bVar.f1344q)) * ((double) bVar.f1343p));
    }

    public final float i() {
        return this.f1316a.f1329a.f1352e.a(g());
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f1320e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f1316a.f1333e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.f1316a.getClass();
        ColorStateList colorStateList2 = this.f1316a.f1332d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f1316a.f1331c;
        return colorStateList3 != null && colorStateList3.isStateful();
    }

    public final boolean j() {
        Paint.Style style = this.f1316a.f1345r;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f1307L.getStrokeWidth() > 0.0f;
    }

    public final void k(Context context) {
        this.f1316a.f1330b = new p305of.a(context);
        u();
    }

    public final void l(float f10) {
        b bVar = this.f1316a;
        if (bVar.f1340m != f10) {
            bVar.f1340m = f10;
            u();
        }
    }

    public final void m(ColorStateList colorStateList) {
        b bVar = this.f1316a;
        if (bVar.f1331c != colorStateList) {
            bVar.f1331c = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f1316a = new b(this.f1316a);
        return this;
    }

    public final void n(float f10) {
        b bVar = this.f1316a;
        if (bVar.f1337i != f10) {
            bVar.f1337i = f10;
            this.f1320e = true;
            invalidateSelf();
        }
    }

    public final void o() {
        this.f1316a.f1345r = Paint.Style.FILL;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f1320e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z10 = s(iArr) || t();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    public final void p() {
        this.f1308M.a(-12303292);
        this.f1316a.getClass();
        super.invalidateSelf();
    }

    public final void q(int i10) {
        b bVar = this.f1316a;
        if (bVar.f1341n != i10) {
            bVar.f1341n = i10;
            super.invalidateSelf();
        }
    }

    public final void r(ColorStateList colorStateList) {
        b bVar = this.f1316a;
        if (bVar.f1332d != colorStateList) {
            bVar.f1332d = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean s(int[] iArr) {
        boolean z10;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f1316a.f1331c == null || color2 == (colorForState2 = this.f1316a.f1331c.getColorForState(iArr, (color2 = (paint2 = this.f1306H).getColor())))) {
            z10 = false;
        } else {
            paint2.setColor(colorForState2);
            z10 = true;
        }
        if (this.f1316a.f1332d == null || color == (colorForState = this.f1316a.f1332d.getColorForState(iArr, (color = (paint = this.f1307L).getColor())))) {
            return z10;
        }
        paint.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        b bVar = this.f1316a;
        if (bVar.f1339k != i10) {
            bVar.f1339k = i10;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1316a.getClass();
        super.invalidateSelf();
    }

    @Override // Bf.n
    public final void setShapeAppearanceModel(j jVar) {
        this.f1316a.f1329a = jVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f1316a.f1333e = colorStateList;
        t();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        b bVar = this.f1316a;
        if (bVar.f1334f != mode) {
            bVar.f1334f = mode;
            t();
            super.invalidateSelf();
        }
    }

    public final boolean t() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f1311U;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f1312V;
        b bVar = this.f1316a;
        ColorStateList colorStateList = bVar.f1333e;
        PorterDuff.Mode mode = bVar.f1334f;
        Paint paint = this.f1306H;
        if (colorStateList == null || mode == null) {
            int color = paint.getColor();
            int iC = c(color);
            this.f1313W = iC;
            porterDuffColorFilter = iC != color ? new PorterDuffColorFilter(iC, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int iC2 = c(colorStateList.getColorForState(getState(), 0));
            this.f1313W = iC2;
            porterDuffColorFilter = new PorterDuffColorFilter(iC2, mode);
        }
        this.f1311U = porterDuffColorFilter;
        this.f1316a.getClass();
        this.f1312V = null;
        this.f1316a.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.f1311U) && Objects.equals(porterDuffColorFilter3, this.f1312V)) ? false : true;
    }

    public final void u() {
        b bVar = this.f1316a;
        float f10 = bVar.f1340m + 0.0f;
        bVar.f1342o = (int) Math.ceil(0.75f * f10);
        this.f1316a.f1343p = (int) Math.ceil(f10 * 0.25f);
        t();
        super.invalidateSelf();
    }

    public g(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(j.c(context, attributeSet, i10, i11).a());
    }

    public g(j jVar) {
        this(new b(jVar));
    }

    public g(b bVar) {
        k kVar;
        this.f1317b = new m.g[4];
        this.f1318c = new m.g[4];
        this.f1319d = new BitSet(8);
        this.f1321f = new Matrix();
        this.f1322g = new Path();
        this.f1323h = new Path();
        this.f1324j = new RectF();
        this.f1325k = new RectF();
        this.l = new Region();
        this.f1326x = new Region();
        Paint paint = new Paint(1);
        this.f1306H = paint;
        Paint paint2 = new Paint(1);
        this.f1307L = paint2;
        this.f1308M = new Af.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            kVar = k.a.f1381a;
        } else {
            kVar = new k();
        }
        this.f1310T = kVar;
        this.f1314X = new RectF();
        this.f1315Y = true;
        this.f1316a = bVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        t();
        s(getState());
        this.f1309Q = new a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public j f1329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p305of.a f1330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorStateList f1331c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ColorStateList f1332d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ColorStateList f1333e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public PorterDuff.Mode f1334f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Rect f1335g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f1336h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f1337i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f1338j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f1339k;
        public float l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f1340m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f1341n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f1342o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f1343p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f1344q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public Paint.Style f1345r;

        public b(j jVar) {
            this.f1331c = null;
            this.f1332d = null;
            this.f1333e = null;
            this.f1334f = PorterDuff.Mode.SRC_IN;
            this.f1335g = null;
            this.f1336h = 1.0f;
            this.f1337i = 1.0f;
            this.f1339k = 255;
            this.l = 0.0f;
            this.f1340m = 0.0f;
            this.f1341n = 0;
            this.f1342o = 0;
            this.f1343p = 0;
            this.f1344q = 0;
            this.f1345r = Paint.Style.FILL_AND_STROKE;
            this.f1329a = jVar;
            this.f1330b = null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g(this);
            gVar.f1320e = true;
            return gVar;
        }

        public b(b bVar) {
            this.f1331c = null;
            this.f1332d = null;
            this.f1333e = null;
            this.f1334f = PorterDuff.Mode.SRC_IN;
            this.f1335g = null;
            this.f1336h = 1.0f;
            this.f1337i = 1.0f;
            this.f1339k = 255;
            this.l = 0.0f;
            this.f1340m = 0.0f;
            this.f1341n = 0;
            this.f1342o = 0;
            this.f1343p = 0;
            this.f1344q = 0;
            this.f1345r = Paint.Style.FILL_AND_STROKE;
            this.f1329a = bVar.f1329a;
            this.f1330b = bVar.f1330b;
            this.f1338j = bVar.f1338j;
            this.f1331c = bVar.f1331c;
            this.f1332d = bVar.f1332d;
            this.f1334f = bVar.f1334f;
            this.f1333e = bVar.f1333e;
            this.f1339k = bVar.f1339k;
            this.f1336h = bVar.f1336h;
            this.f1343p = bVar.f1343p;
            this.f1341n = bVar.f1341n;
            this.f1337i = bVar.f1337i;
            this.l = bVar.l;
            this.f1340m = bVar.f1340m;
            this.f1342o = bVar.f1342o;
            this.f1344q = bVar.f1344q;
            this.f1345r = bVar.f1345r;
            if (bVar.f1335g != null) {
                this.f1335g = new Rect(bVar.f1335g);
            }
        }
    }
}
