package Bf;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f1384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f1385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public float f1386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f1387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f1388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f1389f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f1390g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1391h;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f1392c;

        public a(c cVar) {
            this.f1392c = cVar;
        }

        @Override // Bf.m.g
        public final void a(Matrix matrix, Af.a aVar, int i10, Canvas canvas) {
            c cVar = this.f1392c;
            float f10 = cVar.f1401f;
            float f11 = cVar.f1402g;
            RectF rectF = new RectF(cVar.f1397b, cVar.f1398c, cVar.f1399d, cVar.f1400e);
            aVar.getClass();
            boolean z10 = f11 < 0.0f;
            Path path = aVar.f484g;
            int[] iArr = Af.a.f477k;
            if (z10) {
                iArr[0] = 0;
                iArr[1] = aVar.f483f;
                iArr[2] = aVar.f482e;
                iArr[3] = aVar.f481d;
            } else {
                path.rewind();
                path.moveTo(rectF.centerX(), rectF.centerY());
                path.arcTo(rectF, f10, f11);
                path.close();
                float f12 = -i10;
                rectF.inset(f12, f12);
                iArr[0] = 0;
                iArr[1] = aVar.f481d;
                iArr[2] = aVar.f482e;
                iArr[3] = aVar.f483f;
            }
            float fWidth = rectF.width() / 2.0f;
            if (fWidth <= 0.0f) {
                return;
            }
            float f13 = 1.0f - (i10 / fWidth);
            float[] fArr = Af.a.l;
            fArr[1] = f13;
            fArr[2] = ((1.0f - f13) / 2.0f) + f13;
            RadialGradient radialGradient = new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP);
            Paint paint = aVar.f479b;
            paint.setShader(radialGradient);
            canvas.save();
            canvas.concat(matrix);
            canvas.scale(1.0f, rectF.height() / rectF.width());
            if (!z10) {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
                canvas.drawPath(path, aVar.f485h);
            }
            canvas.drawArc(rectF, f10, f11, true, paint);
            canvas.restore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final e f1393c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f1394d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f1395e;

        public b(e eVar, float f10, float f11) {
            this.f1393c = eVar;
            this.f1394d = f10;
            this.f1395e = f11;
        }

        @Override // Bf.m.g
        public final void a(Matrix matrix, Af.a aVar, int i10, Canvas canvas) {
            e eVar = this.f1393c;
            float f10 = eVar.f1410c;
            float f11 = this.f1395e;
            float f12 = eVar.f1409b;
            float f13 = this.f1394d;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f10 - f11, f12 - f13), 0.0f);
            Matrix matrix2 = this.f1413a;
            matrix2.set(matrix);
            matrix2.preTranslate(f13, f11);
            matrix2.preRotate(b());
            aVar.getClass();
            rectF.bottom += i10;
            rectF.offset(0.0f, -i10);
            int[] iArr = Af.a.f475i;
            iArr[0] = aVar.f483f;
            iArr[1] = aVar.f482e;
            iArr[2] = aVar.f481d;
            Paint paint = aVar.f480c;
            float f14 = rectF.left;
            paint.setShader(new LinearGradient(f14, rectF.top, f14, rectF.bottom, iArr, Af.a.f476j, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, paint);
            canvas.restore();
        }

        public final float b() {
            e eVar = this.f1393c;
            return (float) Math.toDegrees(Math.atan((eVar.f1410c - this.f1395e) / (eVar.f1409b - this.f1394d)));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends f {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final RectF f1396h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public final float f1397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public final float f1398c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public final float f1399d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public final float f1400e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Deprecated
        public float f1401f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public float f1402g;

        public c(float f10, float f11, float f12, float f13) {
            this.f1397b = f10;
            this.f1398c = f11;
            this.f1399d = f12;
            this.f1400e = f13;
        }

        @Override // Bf.m.f
        public final void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f1411a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f1396h;
            rectF.set(this.f1397b, this.f1398c, this.f1399d, this.f1400e);
            path.arcTo(rectF, this.f1401f, this.f1402g, false);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f1403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1404c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1405d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f1406e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f1407f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f1408g;

        @Override // Bf.m.f
        public final void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f1411a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.cubicTo(this.f1403b, this.f1404c, this.f1405d, this.f1406e, this.f1407f, this.f1408g);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f1409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1410c;

        @Override // Bf.m.f
        public final void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f1411a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f1409b, this.f1410c);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f1411a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Matrix f1412b = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f1413a = new Matrix();

        public abstract void a(Matrix matrix, Af.a aVar, int i10, Canvas canvas);
    }

    public m() {
        f(0.0f, 270.0f, 0.0f);
    }

    public final void a(float f10, float f11, float f12, float f13, float f14, float f15) {
        c cVar = new c(f10, f11, f12, f13);
        cVar.f1401f = f14;
        cVar.f1402g = f15;
        this.f1389f.add(cVar);
        a aVar = new a(cVar);
        float f16 = f14 + f15;
        boolean z10 = f15 < 0.0f;
        if (z10) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        float f17 = z10 ? (180.0f + f16) % 360.0f : f16;
        b(f14);
        this.f1390g.add(aVar);
        this.f1387d = f17;
        double d10 = f16;
        this.f1385b = (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))) + ((f10 + f12) * 0.5f);
        this.f1386c = (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))) + ((f11 + f13) * 0.5f);
    }

    public final void b(float f10) {
        float f11 = this.f1387d;
        if (f11 == f10) {
            return;
        }
        float f12 = ((f10 - f11) + 360.0f) % 360.0f;
        if (f12 > 180.0f) {
            return;
        }
        float f13 = this.f1385b;
        float f14 = this.f1386c;
        c cVar = new c(f13, f14, f13, f14);
        cVar.f1401f = this.f1387d;
        cVar.f1402g = f12;
        this.f1390g.add(new a(cVar));
        this.f1387d = f10;
    }

    public final void c(Matrix matrix, Path path) {
        ArrayList arrayList = this.f1389f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((f) arrayList.get(i10)).a(matrix, path);
        }
    }

    public final void d(float f10, float f11, float f12, float f13, float f14, float f15) {
        d dVar = new d();
        dVar.f1403b = f10;
        dVar.f1404c = f11;
        dVar.f1405d = f12;
        dVar.f1406e = f13;
        dVar.f1407f = f14;
        dVar.f1408g = f15;
        this.f1389f.add(dVar);
        this.f1391h = true;
        this.f1385b = f14;
        this.f1386c = f15;
    }

    public final void e(float f10, float f11) {
        e eVar = new e();
        eVar.f1409b = f10;
        eVar.f1410c = f11;
        this.f1389f.add(eVar);
        b bVar = new b(eVar, this.f1385b, this.f1386c);
        float fB = bVar.b() + 270.0f;
        float fB2 = bVar.b() + 270.0f;
        b(fB);
        this.f1390g.add(bVar);
        this.f1387d = fB2;
        this.f1385b = f10;
        this.f1386c = f11;
    }

    public final void f(float f10, float f11, float f12) {
        this.f1384a = f10;
        this.f1385b = 0.0f;
        this.f1386c = f10;
        this.f1387d = f11;
        this.f1388e = (f11 + f12) % 360.0f;
        this.f1389f.clear();
        this.f1390g.clear();
        this.f1391h = false;
    }
}
