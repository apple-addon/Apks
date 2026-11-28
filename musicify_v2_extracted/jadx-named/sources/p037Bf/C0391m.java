package p037Bf;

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
import p015Af.C0132a;

/* JADX INFO: renamed from: Bf.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0391m {

    /* JADX INFO: renamed from: a */
    @Deprecated
    public float f1372a;

    /* JADX INFO: renamed from: b */
    @Deprecated
    public float f1373b;

    /* JADX INFO: renamed from: c */
    @Deprecated
    public float f1374c;

    /* JADX INFO: renamed from: d */
    @Deprecated
    public float f1375d;

    /* JADX INFO: renamed from: e */
    @Deprecated
    public float f1376e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f1377f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final ArrayList f1378g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public boolean f1379h;

    /* JADX INFO: renamed from: Bf.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends g {

        /* JADX INFO: renamed from: c */
        public final c f1380c;

        public a(c cVar) {
            this.f1380c = cVar;
        }

        @Override // p037Bf.C0391m.g
        /* JADX INFO: renamed from: a */
        public final void mo692a(Matrix matrix, C0132a c0132a, int i10, Canvas canvas) {
            c cVar = this.f1380c;
            float f10 = cVar.f1389f;
            float f11 = cVar.f1390g;
            RectF rectF = new RectF(cVar.f1385b, cVar.f1386c, cVar.f1387d, cVar.f1388e);
            c0132a.getClass();
            boolean z10 = f11 < 0.0f;
            Path path = c0132a.f456g;
            int[] iArr = C0132a.f448k;
            if (z10) {
                iArr[0] = 0;
                iArr[1] = c0132a.f455f;
                iArr[2] = c0132a.f454e;
                iArr[3] = c0132a.f453d;
            } else {
                path.rewind();
                path.moveTo(rectF.centerX(), rectF.centerY());
                path.arcTo(rectF, f10, f11);
                path.close();
                float f12 = -i10;
                rectF.inset(f12, f12);
                iArr[0] = 0;
                iArr[1] = c0132a.f453d;
                iArr[2] = c0132a.f454e;
                iArr[3] = c0132a.f455f;
            }
            float fWidth = rectF.width() / 2.0f;
            if (fWidth <= 0.0f) {
                return;
            }
            float f13 = 1.0f - (i10 / fWidth);
            float[] fArr = C0132a.f449l;
            fArr[1] = f13;
            fArr[2] = ((1.0f - f13) / 2.0f) + f13;
            RadialGradient radialGradient = new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP);
            Paint paint = c0132a.f451b;
            paint.setShader(radialGradient);
            canvas.save();
            canvas.concat(matrix);
            canvas.scale(1.0f, rectF.height() / rectF.width());
            if (!z10) {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
                canvas.drawPath(path, c0132a.f457h);
            }
            canvas.drawArc(rectF, f10, f11, true, paint);
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: Bf.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends g {

        /* JADX INFO: renamed from: c */
        public final e f1381c;

        /* JADX INFO: renamed from: d */
        public final float f1382d;

        /* JADX INFO: renamed from: e */
        public final float f1383e;

        public b(e eVar, float f10, float f11) {
            this.f1381c = eVar;
            this.f1382d = f10;
            this.f1383e = f11;
        }

        @Override // p037Bf.C0391m.g
        /* JADX INFO: renamed from: a */
        public final void mo692a(Matrix matrix, C0132a c0132a, int i10, Canvas canvas) {
            e eVar = this.f1381c;
            float f10 = eVar.f1398c;
            float f11 = this.f1383e;
            float f12 = eVar.f1397b;
            float f13 = this.f1382d;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f10 - f11, f12 - f13), 0.0f);
            Matrix matrix2 = this.f1401a;
            matrix2.set(matrix);
            matrix2.preTranslate(f13, f11);
            matrix2.preRotate(m699b());
            c0132a.getClass();
            rectF.bottom += i10;
            rectF.offset(0.0f, -i10);
            int[] iArr = C0132a.f446i;
            iArr[0] = c0132a.f455f;
            iArr[1] = c0132a.f454e;
            iArr[2] = c0132a.f453d;
            Paint paint = c0132a.f452c;
            float f14 = rectF.left;
            paint.setShader(new LinearGradient(f14, rectF.top, f14, rectF.bottom, iArr, C0132a.f447j, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, paint);
            canvas.restore();
        }

        /* JADX INFO: renamed from: b */
        public final float m699b() {
            e eVar = this.f1381c;
            return (float) Math.toDegrees(Math.atan((eVar.f1398c - this.f1383e) / (eVar.f1397b - this.f1382d)));
        }
    }

    /* JADX INFO: renamed from: Bf.m$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends f {

        /* JADX INFO: renamed from: h */
        public static final RectF f1384h = new RectF();

        /* JADX INFO: renamed from: b */
        @Deprecated
        public final float f1385b;

        /* JADX INFO: renamed from: c */
        @Deprecated
        public final float f1386c;

        /* JADX INFO: renamed from: d */
        @Deprecated
        public final float f1387d;

        /* JADX INFO: renamed from: e */
        @Deprecated
        public final float f1388e;

        /* JADX INFO: renamed from: f */
        @Deprecated
        public float f1389f;

        /* JADX INFO: renamed from: g */
        @Deprecated
        public float f1390g;

        public c(float f10, float f11, float f12, float f13) {
            this.f1385b = f10;
            this.f1386c = f11;
            this.f1387d = f12;
            this.f1388e = f13;
        }

        @Override // p037Bf.C0391m.f
        /* JADX INFO: renamed from: a */
        public final void mo700a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f1399a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f1384h;
            rectF.set(this.f1385b, this.f1386c, this.f1387d, this.f1388e);
            path.arcTo(rectF, this.f1389f, this.f1390g, false);
            path.transform(matrix);
        }
    }

    /* JADX INFO: renamed from: Bf.m$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends f {

        /* JADX INFO: renamed from: b */
        public float f1391b;

        /* JADX INFO: renamed from: c */
        public float f1392c;

        /* JADX INFO: renamed from: d */
        public float f1393d;

        /* JADX INFO: renamed from: e */
        public float f1394e;

        /* JADX INFO: renamed from: f */
        public float f1395f;

        /* JADX INFO: renamed from: g */
        public float f1396g;

        @Override // p037Bf.C0391m.f
        /* JADX INFO: renamed from: a */
        public final void mo700a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f1399a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.cubicTo(this.f1391b, this.f1392c, this.f1393d, this.f1394e, this.f1395f, this.f1396g);
            path.transform(matrix);
        }
    }

    /* JADX INFO: renamed from: Bf.m$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e extends f {

        /* JADX INFO: renamed from: b */
        public float f1397b;

        /* JADX INFO: renamed from: c */
        public float f1398c;

        @Override // p037Bf.C0391m.f
        /* JADX INFO: renamed from: a */
        public final void mo700a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f1399a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f1397b, this.f1398c);
            path.transform(matrix);
        }
    }

    /* JADX INFO: renamed from: Bf.m$f */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class f {

        /* JADX INFO: renamed from: a */
        public final Matrix f1399a = new Matrix();

        /* JADX INFO: renamed from: a */
        public abstract void mo700a(Matrix matrix, Path path);
    }

    /* JADX INFO: renamed from: Bf.m$g */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g {

        /* JADX INFO: renamed from: b */
        public static final Matrix f1400b = new Matrix();

        /* JADX INFO: renamed from: a */
        public final Matrix f1401a = new Matrix();

        /* JADX INFO: renamed from: a */
        public abstract void mo692a(Matrix matrix, C0132a c0132a, int i10, Canvas canvas);
    }

    public C0391m() {
        m698f(0.0f, 270.0f, 0.0f);
    }

    /* JADX INFO: renamed from: a */
    public final void m693a(float f10, float f11, float f12, float f13, float f14, float f15) {
        c cVar = new c(f10, f11, f12, f13);
        cVar.f1389f = f14;
        cVar.f1390g = f15;
        this.f1377f.add(cVar);
        a aVar = new a(cVar);
        float f16 = f14 + f15;
        boolean z10 = f15 < 0.0f;
        if (z10) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        float f17 = z10 ? (180.0f + f16) % 360.0f : f16;
        m694b(f14);
        this.f1378g.add(aVar);
        this.f1375d = f17;
        double d10 = f16;
        this.f1373b = (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))) + ((f10 + f12) * 0.5f);
        this.f1374c = (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))) + ((f11 + f13) * 0.5f);
    }

    /* JADX INFO: renamed from: b */
    public final void m694b(float f10) {
        float f11 = this.f1375d;
        if (f11 == f10) {
            return;
        }
        float f12 = ((f10 - f11) + 360.0f) % 360.0f;
        if (f12 > 180.0f) {
            return;
        }
        float f13 = this.f1373b;
        float f14 = this.f1374c;
        c cVar = new c(f13, f14, f13, f14);
        cVar.f1389f = this.f1375d;
        cVar.f1390g = f12;
        this.f1378g.add(new a(cVar));
        this.f1375d = f10;
    }

    /* JADX INFO: renamed from: c */
    public final void m695c(Matrix matrix, Path path) {
        ArrayList arrayList = this.f1377f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((f) arrayList.get(i10)).mo700a(matrix, path);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m696d(float f10, float f11, float f12, float f13, float f14, float f15) {
        d dVar = new d();
        dVar.f1391b = f10;
        dVar.f1392c = f11;
        dVar.f1393d = f12;
        dVar.f1394e = f13;
        dVar.f1395f = f14;
        dVar.f1396g = f15;
        this.f1377f.add(dVar);
        this.f1379h = true;
        this.f1373b = f14;
        this.f1374c = f15;
    }

    /* JADX INFO: renamed from: e */
    public final void m697e(float f10, float f11) {
        e eVar = new e();
        eVar.f1397b = f10;
        eVar.f1398c = f11;
        this.f1377f.add(eVar);
        b bVar = new b(eVar, this.f1373b, this.f1374c);
        float fM699b = bVar.m699b() + 270.0f;
        float fM699b2 = bVar.m699b() + 270.0f;
        m694b(fM699b);
        this.f1378g.add(bVar);
        this.f1375d = fM699b2;
        this.f1373b = f10;
        this.f1374c = f11;
    }

    /* JADX INFO: renamed from: f */
    public final void m698f(float f10, float f11, float f12) {
        this.f1372a = f10;
        this.f1373b = 0.0f;
        this.f1374c = f10;
        this.f1375d = f11;
        this.f1376e = (f11 + f12) % 360.0f;
        this.f1377f.clear();
        this.f1378g.clear();
        this.f1379h = false;
    }
}
