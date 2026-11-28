package p037Bf;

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
import nf.C20870a;
import p015Af.C0132a;
import p800of.C21209a;

/* JADX INFO: renamed from: Bf.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C0385g extends Drawable implements InterfaceC0392n {

    /* JADX INFO: renamed from: Z */
    public static final Paint f1288Z;

    /* JADX INFO: renamed from: H */
    public final Paint f1289H;

    /* JADX INFO: renamed from: L */
    public final Paint f1290L;

    /* JADX INFO: renamed from: M */
    public final C0132a f1291M;

    /* JADX INFO: renamed from: Q */
    public final a f1292Q;

    /* JADX INFO: renamed from: T */
    public final C0389k f1293T;

    /* JADX INFO: renamed from: U */
    public PorterDuffColorFilter f1294U;

    /* JADX INFO: renamed from: V */
    public PorterDuffColorFilter f1295V;

    /* JADX INFO: renamed from: W */
    public int f1296W;

    /* JADX INFO: renamed from: X */
    public final RectF f1297X;

    /* JADX INFO: renamed from: Y */
    public boolean f1298Y;

    /* JADX INFO: renamed from: a */
    public b f1299a;

    /* JADX INFO: renamed from: b */
    public final C0391m.g[] f1300b;

    /* JADX INFO: renamed from: c */
    public final C0391m.g[] f1301c;

    /* JADX INFO: renamed from: d */
    public final BitSet f1302d;

    /* JADX INFO: renamed from: e */
    public boolean f1303e;

    /* JADX INFO: renamed from: f */
    public final Matrix f1304f;

    /* JADX INFO: renamed from: g */
    public final Path f1305g;

    /* JADX INFO: renamed from: h */
    public final Path f1306h;

    /* JADX INFO: renamed from: j */
    public final RectF f1307j;

    /* JADX INFO: renamed from: k */
    public final RectF f1308k;

    /* JADX INFO: renamed from: l */
    public final Region f1309l;

    /* JADX INFO: renamed from: x */
    public final Region f1310x;

    /* JADX INFO: renamed from: y */
    public C0388j f1311y;

    /* JADX INFO: renamed from: Bf.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {
        public a() {
        }
    }

    static {
        Paint paint = new Paint(1);
        f1288Z = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public C0385g() {
        this(new C0388j());
    }

    /* JADX INFO: renamed from: b */
    public final void m656b(RectF rectF, Path path) {
        b bVar = this.f1299a;
        this.f1293T.m690a(bVar.f1313a, bVar.f1321i, rectF, this.f1292Q, path);
        if (this.f1299a.f1320h != 1.0f) {
            Matrix matrix = this.f1304f;
            matrix.reset();
            float f10 = this.f1299a.f1320h;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f1297X, true);
    }

    /* JADX INFO: renamed from: c */
    public final int m657c(int i10) {
        b bVar = this.f1299a;
        float f10 = bVar.f1325m + 0.0f + bVar.f1324l;
        C21209a c21209a = bVar.f1314b;
        return c21209a != null ? c21209a.m28009a(f10, i10) : i10;
    }

    /* JADX INFO: renamed from: d */
    public final void m658d(Canvas canvas) {
        this.f1302d.cardinality();
        int i10 = this.f1299a.f1328p;
        Path path = this.f1305g;
        C0132a c0132a = this.f1291M;
        if (i10 != 0) {
            canvas.drawPath(path, c0132a.f450a);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            C0391m.g gVar = this.f1300b[i11];
            int i12 = this.f1299a.f1327o;
            Matrix matrix = C0391m.g.f1400b;
            gVar.mo692a(matrix, c0132a, i12, canvas);
            this.f1301c[i11].mo692a(matrix, c0132a, this.f1299a.f1327o, canvas);
        }
        if (this.f1298Y) {
            b bVar = this.f1299a;
            int iSin = (int) (Math.sin(Math.toRadians(bVar.f1329q)) * ((double) bVar.f1328p));
            int iM662h = m662h();
            canvas.translate(-iSin, -iM662h);
            canvas.drawPath(path, f1288Z);
            canvas.translate(iSin, iM662h);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint = this.f1289H;
        paint.setColorFilter(this.f1294U);
        int alpha = paint.getAlpha();
        int i10 = this.f1299a.f1323k;
        paint.setAlpha(((i10 + (i10 >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.f1290L;
        paint2.setColorFilter(this.f1295V);
        paint2.setStrokeWidth(this.f1299a.f1322j);
        int alpha2 = paint2.getAlpha();
        int i11 = this.f1299a.f1323k;
        paint2.setAlpha(((i11 + (i11 >>> 7)) * alpha2) >>> 8);
        boolean z10 = this.f1303e;
        Path path = this.f1305g;
        if (z10) {
            float f10 = -(m664j() ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            C0388j c0388j = this.f1299a.f1313a;
            C0388j.a aVarM682g = c0388j.m682g();
            InterfaceC0381c c0380b = c0388j.f1337e;
            if (!(c0380b instanceof C0386h)) {
                c0380b = new C0380b(f10, c0380b);
            }
            aVarM682g.f1349e = c0380b;
            InterfaceC0381c c0380b2 = c0388j.f1338f;
            if (!(c0380b2 instanceof C0386h)) {
                c0380b2 = new C0380b(f10, c0380b2);
            }
            aVarM682g.f1350f = c0380b2;
            InterfaceC0381c c0380b3 = c0388j.f1340h;
            if (!(c0380b3 instanceof C0386h)) {
                c0380b3 = new C0380b(f10, c0380b3);
            }
            aVarM682g.f1352h = c0380b3;
            InterfaceC0381c c0380b4 = c0388j.f1339g;
            if (!(c0380b4 instanceof C0386h)) {
                c0380b4 = new C0380b(f10, c0380b4);
            }
            aVarM682g.f1351g = c0380b4;
            C0388j c0388jM684a = aVarM682g.m684a();
            this.f1311y = c0388jM684a;
            float f11 = this.f1299a.f1321i;
            RectF rectF = this.f1308k;
            rectF.set(m661g());
            float strokeWidth = m664j() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            this.f1293T.m690a(c0388jM684a, f11, rectF, null, this.f1306h);
            m656b(m661g(), path);
            this.f1303e = false;
        }
        b bVar = this.f1299a;
        int i12 = bVar.f1326n;
        if (i12 != 1 && bVar.f1327o > 0) {
            if (i12 == 2) {
                canvas.save();
                b bVar2 = this.f1299a;
                canvas.translate((int) (Math.sin(Math.toRadians(bVar2.f1329q)) * ((double) bVar2.f1328p)), m662h());
                if (this.f1298Y) {
                    RectF rectF2 = this.f1297X;
                    int iWidth = (int) (rectF2.width() - getBounds().width());
                    int iHeight = (int) (rectF2.height() - getBounds().height());
                    if (iWidth < 0 || iHeight < 0) {
                        throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f1299a.f1327o * 2) + ((int) rectF2.width()) + iWidth, (this.f1299a.f1327o * 2) + ((int) rectF2.height()) + iHeight, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    float f12 = (getBounds().left - this.f1299a.f1327o) - iWidth;
                    float f13 = (getBounds().top - this.f1299a.f1327o) - iHeight;
                    canvas2.translate(-f12, -f13);
                    m658d(canvas2);
                    canvas.drawBitmap(bitmapCreateBitmap, f12, f13, (Paint) null);
                    bitmapCreateBitmap.recycle();
                    canvas.restore();
                } else {
                    m658d(canvas);
                    canvas.restore();
                }
            } else if (!bVar.f1313a.m681f(m661g())) {
                path.isConvex();
            }
        }
        b bVar3 = this.f1299a;
        Paint.Style style = bVar3.f1330r;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            m659e(canvas, paint, path, bVar3.f1313a, m661g());
        }
        if (m664j()) {
            mo660f(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    /* JADX INFO: renamed from: e */
    public final void m659e(Canvas canvas, Paint paint, Path path, C0388j c0388j, RectF rectF) {
        if (!c0388j.m681f(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fMo650a = c0388j.f1338f.mo650a(rectF) * this.f1299a.f1321i;
            canvas.drawRoundRect(rectF, fMo650a, fMo650a, paint);
        }
    }

    /* JADX INFO: renamed from: f */
    public void mo660f(Canvas canvas) {
        Paint paint = this.f1290L;
        Path path = this.f1306h;
        C0388j c0388j = this.f1311y;
        RectF rectF = this.f1308k;
        rectF.set(m661g());
        float strokeWidth = m664j() ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        m659e(canvas, paint, path, c0388j, rectF);
    }

    /* JADX INFO: renamed from: g */
    public final RectF m661g() {
        RectF rectF = this.f1307j;
        rectF.set(getBounds());
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f1299a.f1323k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f1299a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        b bVar = this.f1299a;
        if (bVar.f1326n == 2) {
            return;
        }
        if (bVar.f1313a.m681f(m661g())) {
            outline.setRoundRect(getBounds(), m663i() * this.f1299a.f1321i);
        } else {
            RectF rectFM661g = m661g();
            Path path = this.f1305g;
            m656b(rectFM661g, path);
            C20870a.a.m27438a(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f1299a.f1319g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // p037Bf.InterfaceC0392n
    public final C0388j getShapeAppearanceModel() {
        return this.f1299a.f1313a;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f1309l;
        region.set(bounds);
        RectF rectFM661g = m661g();
        Path path = this.f1305g;
        m656b(rectFM661g, path);
        Region region2 = this.f1310x;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    /* JADX INFO: renamed from: h */
    public final int m662h() {
        b bVar = this.f1299a;
        return (int) (Math.cos(Math.toRadians(bVar.f1329q)) * ((double) bVar.f1328p));
    }

    /* JADX INFO: renamed from: i */
    public final float m663i() {
        return this.f1299a.f1313a.f1337e.mo650a(m661g());
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f1303e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f1299a.f1317e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.f1299a.getClass();
        ColorStateList colorStateList2 = this.f1299a.f1316d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f1299a.f1315c;
        return colorStateList3 != null && colorStateList3.isStateful();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m664j() {
        Paint.Style style = this.f1299a.f1330r;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f1290L.getStrokeWidth() > 0.0f;
    }

    /* JADX INFO: renamed from: k */
    public final void m665k(Context context) {
        this.f1299a.f1314b = new C21209a(context);
        m675u();
    }

    /* JADX INFO: renamed from: l */
    public final void m666l(float f10) {
        b bVar = this.f1299a;
        if (bVar.f1325m != f10) {
            bVar.f1325m = f10;
            m675u();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m667m(ColorStateList colorStateList) {
        b bVar = this.f1299a;
        if (bVar.f1315c != colorStateList) {
            bVar.f1315c = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f1299a = new b(this.f1299a);
        return this;
    }

    /* JADX INFO: renamed from: n */
    public final void m668n(float f10) {
        b bVar = this.f1299a;
        if (bVar.f1321i != f10) {
            bVar.f1321i = f10;
            this.f1303e = true;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m669o() {
        this.f1299a.f1330r = Paint.Style.FILL;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f1303e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z10 = m673s(iArr) || m674t();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    /* JADX INFO: renamed from: p */
    public final void m670p() {
        this.f1291M.m306a(-12303292);
        this.f1299a.getClass();
        super.invalidateSelf();
    }

    /* JADX INFO: renamed from: q */
    public final void m671q(int i10) {
        b bVar = this.f1299a;
        if (bVar.f1326n != i10) {
            bVar.f1326n = i10;
            super.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m672r(ColorStateList colorStateList) {
        b bVar = this.f1299a;
        if (bVar.f1316d != colorStateList) {
            bVar.f1316d = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m673s(int[] iArr) {
        boolean z10;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f1299a.f1315c == null || color2 == (colorForState2 = this.f1299a.f1315c.getColorForState(iArr, (color2 = (paint2 = this.f1289H).getColor())))) {
            z10 = false;
        } else {
            paint2.setColor(colorForState2);
            z10 = true;
        }
        if (this.f1299a.f1316d == null || color == (colorForState = this.f1299a.f1316d.getColorForState(iArr, (color = (paint = this.f1290L).getColor())))) {
            return z10;
        }
        paint.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        b bVar = this.f1299a;
        if (bVar.f1323k != i10) {
            bVar.f1323k = i10;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1299a.getClass();
        super.invalidateSelf();
    }

    @Override // p037Bf.InterfaceC0392n
    public final void setShapeAppearanceModel(C0388j c0388j) {
        this.f1299a.f1313a = c0388j;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f1299a.f1317e = colorStateList;
        m674t();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        b bVar = this.f1299a;
        if (bVar.f1318f != mode) {
            bVar.f1318f = mode;
            m674t();
            super.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m674t() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f1294U;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f1295V;
        b bVar = this.f1299a;
        ColorStateList colorStateList = bVar.f1317e;
        PorterDuff.Mode mode = bVar.f1318f;
        Paint paint = this.f1289H;
        if (colorStateList == null || mode == null) {
            int color = paint.getColor();
            int iM657c = m657c(color);
            this.f1296W = iM657c;
            porterDuffColorFilter = iM657c != color ? new PorterDuffColorFilter(iM657c, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int iM657c2 = m657c(colorStateList.getColorForState(getState(), 0));
            this.f1296W = iM657c2;
            porterDuffColorFilter = new PorterDuffColorFilter(iM657c2, mode);
        }
        this.f1294U = porterDuffColorFilter;
        this.f1299a.getClass();
        this.f1295V = null;
        this.f1299a.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.f1294U) && Objects.equals(porterDuffColorFilter3, this.f1295V)) ? false : true;
    }

    /* JADX INFO: renamed from: u */
    public final void m675u() {
        b bVar = this.f1299a;
        float f10 = bVar.f1325m + 0.0f;
        bVar.f1327o = (int) Math.ceil(0.75f * f10);
        this.f1299a.f1328p = (int) Math.ceil(f10 * 0.25f);
        m674t();
        super.invalidateSelf();
    }

    public C0385g(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(C0388j.m678c(context, attributeSet, i10, i11).m684a());
    }

    public C0385g(C0388j c0388j) {
        this(new b(c0388j));
    }

    public C0385g(b bVar) {
        C0389k c0389k;
        this.f1300b = new C0391m.g[4];
        this.f1301c = new C0391m.g[4];
        this.f1302d = new BitSet(8);
        this.f1304f = new Matrix();
        this.f1305g = new Path();
        this.f1306h = new Path();
        this.f1307j = new RectF();
        this.f1308k = new RectF();
        this.f1309l = new Region();
        this.f1310x = new Region();
        Paint paint = new Paint(1);
        this.f1289H = paint;
        Paint paint2 = new Paint(1);
        this.f1290L = paint2;
        this.f1291M = new C0132a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            c0389k = C0389k.a.f1369a;
        } else {
            c0389k = new C0389k();
        }
        this.f1293T = c0389k;
        this.f1297X = new RectF();
        this.f1298Y = true;
        this.f1299a = bVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m674t();
        m673s(getState());
        this.f1292Q = new a();
    }

    /* JADX INFO: renamed from: Bf.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        public C0388j f1313a;

        /* JADX INFO: renamed from: b */
        public C21209a f1314b;

        /* JADX INFO: renamed from: c */
        public ColorStateList f1315c;

        /* JADX INFO: renamed from: d */
        public ColorStateList f1316d;

        /* JADX INFO: renamed from: e */
        public ColorStateList f1317e;

        /* JADX INFO: renamed from: f */
        public PorterDuff.Mode f1318f;

        /* JADX INFO: renamed from: g */
        public Rect f1319g;

        /* JADX INFO: renamed from: h */
        public final float f1320h;

        /* JADX INFO: renamed from: i */
        public float f1321i;

        /* JADX INFO: renamed from: j */
        public float f1322j;

        /* JADX INFO: renamed from: k */
        public int f1323k;

        /* JADX INFO: renamed from: l */
        public float f1324l;

        /* JADX INFO: renamed from: m */
        public float f1325m;

        /* JADX INFO: renamed from: n */
        public int f1326n;

        /* JADX INFO: renamed from: o */
        public int f1327o;

        /* JADX INFO: renamed from: p */
        public int f1328p;

        /* JADX INFO: renamed from: q */
        public final int f1329q;

        /* JADX INFO: renamed from: r */
        public Paint.Style f1330r;

        public b(C0388j c0388j) {
            this.f1315c = null;
            this.f1316d = null;
            this.f1317e = null;
            this.f1318f = PorterDuff.Mode.SRC_IN;
            this.f1319g = null;
            this.f1320h = 1.0f;
            this.f1321i = 1.0f;
            this.f1323k = 255;
            this.f1324l = 0.0f;
            this.f1325m = 0.0f;
            this.f1326n = 0;
            this.f1327o = 0;
            this.f1328p = 0;
            this.f1329q = 0;
            this.f1330r = Paint.Style.FILL_AND_STROKE;
            this.f1313a = c0388j;
            this.f1314b = null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C0385g c0385g = new C0385g(this);
            c0385g.f1303e = true;
            return c0385g;
        }

        public b(b bVar) {
            this.f1315c = null;
            this.f1316d = null;
            this.f1317e = null;
            this.f1318f = PorterDuff.Mode.SRC_IN;
            this.f1319g = null;
            this.f1320h = 1.0f;
            this.f1321i = 1.0f;
            this.f1323k = 255;
            this.f1324l = 0.0f;
            this.f1325m = 0.0f;
            this.f1326n = 0;
            this.f1327o = 0;
            this.f1328p = 0;
            this.f1329q = 0;
            this.f1330r = Paint.Style.FILL_AND_STROKE;
            this.f1313a = bVar.f1313a;
            this.f1314b = bVar.f1314b;
            this.f1322j = bVar.f1322j;
            this.f1315c = bVar.f1315c;
            this.f1316d = bVar.f1316d;
            this.f1318f = bVar.f1318f;
            this.f1317e = bVar.f1317e;
            this.f1323k = bVar.f1323k;
            this.f1320h = bVar.f1320h;
            this.f1328p = bVar.f1328p;
            this.f1326n = bVar.f1326n;
            this.f1321i = bVar.f1321i;
            this.f1324l = bVar.f1324l;
            this.f1325m = bVar.f1325m;
            this.f1327o = bVar.f1327o;
            this.f1329q = bVar.f1329q;
            this.f1330r = bVar.f1330r;
            if (bVar.f1319g != null) {
                this.f1319g = new Rect(bVar.f1319g);
            }
        }
    }
}
