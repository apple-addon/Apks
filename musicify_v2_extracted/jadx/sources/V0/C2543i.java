package V0;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: renamed from: V0.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2543i implements W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f23273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23274b = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Shader f23275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C2559z f23276d;

    public C2543i(Paint paint) {
        this.f23273a = paint;
    }

    @Override // V0.W
    public final long a() {
        return F3.m.c(this.f23273a.getColor());
    }

    @Override // V0.W
    public final void b(int i10) {
        this.f23273a.setFilterBitmap(!(i10 == 0));
    }

    @Override // V0.W
    public final void c(long j10) {
        this.f23273a.setColor(F3.m.L(j10));
    }

    @Override // V0.W
    public final Paint d() {
        return this.f23273a;
    }

    @Override // V0.W
    public final void e(int i10) {
        if (this.f23274b == i10) {
            return;
        }
        this.f23274b = i10;
        this.f23273a.setBlendMode(C2535a.a(i10));
    }

    @Override // V0.W
    public final void f(Shader shader) {
        this.f23275c = shader;
        this.f23273a.setShader(shader);
    }

    @Override // V0.W
    public final Shader g() {
        return this.f23275c;
    }

    @Override // V0.W
    public final float getAlpha() {
        return this.f23273a.getAlpha() / 255.0f;
    }

    @Override // V0.W
    public final void h() {
        this.f23273a.setAntiAlias(true);
    }

    @Override // V0.W
    public final void i(int i10) {
        this.f23273a.setStyle(i10 == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public final int j() {
        Paint.Cap strokeCap = this.f23273a.getStrokeCap();
        int i10 = strokeCap == null ? -1 : C2544j.a.f23278a[strokeCap.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 != 2) {
            return i10 != 3 ? 0 : 2;
        }
        return 1;
    }

    public final int k() {
        Paint.Join strokeJoin = this.f23273a.getStrokeJoin();
        int i10 = strokeJoin == null ? -1 : C2544j.a.f23279b[strokeJoin.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 != 2) {
            return i10 != 3 ? 0 : 1;
        }
        return 2;
    }

    public final void l(C2559z c2559z) {
        this.f23276d = c2559z;
        this.f23273a.setColorFilter(c2559z != null ? c2559z.f23314a : null);
    }

    public final void m(int i10) {
        Paint.Cap cap;
        if (i10 == 2) {
            cap = Paint.Cap.SQUARE;
        } else if (i10 == 1) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = i10 == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        this.f23273a.setStrokeCap(cap);
    }

    public final void n(int i10) {
        Paint.Join join;
        if (i10 == 0) {
            join = Paint.Join.MITER;
        } else if (i10 == 2) {
            join = Paint.Join.BEVEL;
        } else {
            join = i10 == 1 ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        this.f23273a.setStrokeJoin(join);
    }

    public final void o(float f10) {
        this.f23273a.setStrokeMiter(f10);
    }

    public final void p(float f10) {
        this.f23273a.setStrokeWidth(f10);
    }

    @Override // V0.W
    public final void r(float f10) {
        this.f23273a.setAlpha((int) Math.rint(f10 * 255.0f));
    }
}
