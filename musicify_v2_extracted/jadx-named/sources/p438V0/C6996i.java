package p438V0;

import android.graphics.Paint;
import android.graphics.Shader;
import p112F3.C1255m;

/* JADX INFO: renamed from: V0.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6996i implements InterfaceC6976W {

    /* JADX INFO: renamed from: a */
    public final Paint f23574a;

    /* JADX INFO: renamed from: b */
    public int f23575b = 3;

    /* JADX INFO: renamed from: c */
    public Shader f23576c;

    /* JADX INFO: renamed from: d */
    public C7018z f23577d;

    public C6996i(Paint paint) {
        this.f23574a = paint;
    }

    @Override // p438V0.InterfaceC6976W
    /* JADX INFO: renamed from: a */
    public final long mo9373a() {
        return C1255m.m2189c(this.f23574a.getColor());
    }

    @Override // p438V0.InterfaceC6976W
    /* JADX INFO: renamed from: b */
    public final void mo9374b(int i10) {
        this.f23574a.setFilterBitmap(!(i10 == 0));
    }

    @Override // p438V0.InterfaceC6976W
    /* JADX INFO: renamed from: c */
    public final void mo9375c(long j10) {
        this.f23574a.setColor(C1255m.m2187L(j10));
    }

    @Override // p438V0.InterfaceC6976W
    /* JADX INFO: renamed from: d */
    public final Paint mo9376d() {
        return this.f23574a;
    }

    @Override // p438V0.InterfaceC6976W
    /* JADX INFO: renamed from: e */
    public final void mo9377e(int i10) {
        if (this.f23575b == i10) {
            return;
        }
        this.f23575b = i10;
        this.f23574a.setBlendMode(C6980a.m9405a(i10));
    }

    @Override // p438V0.InterfaceC6976W
    /* JADX INFO: renamed from: f */
    public final void mo9378f(Shader shader) {
        this.f23576c = shader;
        this.f23574a.setShader(shader);
    }

    @Override // p438V0.InterfaceC6976W
    /* JADX INFO: renamed from: g */
    public final Shader mo9379g() {
        return this.f23576c;
    }

    @Override // p438V0.InterfaceC6976W
    public final float getAlpha() {
        return this.f23574a.getAlpha() / 255.0f;
    }

    @Override // p438V0.InterfaceC6976W
    /* JADX INFO: renamed from: h */
    public final void mo9380h() {
        this.f23574a.setAntiAlias(true);
    }

    @Override // p438V0.InterfaceC6976W
    /* JADX INFO: renamed from: i */
    public final void mo9381i(int i10) {
        this.f23574a.setStyle(i10 == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    /* JADX INFO: renamed from: j */
    public final int m9434j() {
        Paint.Cap strokeCap = this.f23574a.getStrokeCap();
        int i10 = strokeCap == null ? -1 : C6998j.a.f23579a[strokeCap.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 != 2) {
            return i10 != 3 ? 0 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: k */
    public final int m9435k() {
        Paint.Join strokeJoin = this.f23574a.getStrokeJoin();
        int i10 = strokeJoin == null ? -1 : C6998j.a.f23580b[strokeJoin.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 != 2) {
            return i10 != 3 ? 0 : 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: l */
    public final void m9436l(C7018z c7018z) {
        this.f23577d = c7018z;
        this.f23574a.setColorFilter(c7018z != null ? c7018z.f23615a : null);
    }

    /* JADX INFO: renamed from: m */
    public final void m9437m(int i10) {
        Paint.Cap cap;
        if (i10 == 2) {
            cap = Paint.Cap.SQUARE;
        } else if (i10 == 1) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = i10 == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        this.f23574a.setStrokeCap(cap);
    }

    /* JADX INFO: renamed from: n */
    public final void m9438n(int i10) {
        Paint.Join join;
        if (i10 == 0) {
            join = Paint.Join.MITER;
        } else if (i10 == 2) {
            join = Paint.Join.BEVEL;
        } else {
            join = i10 == 1 ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        this.f23574a.setStrokeJoin(join);
    }

    /* JADX INFO: renamed from: o */
    public final void m9439o(float f10) {
        this.f23574a.setStrokeMiter(f10);
    }

    /* JADX INFO: renamed from: p */
    public final void m9440p(float f10) {
        this.f23574a.setStrokeWidth(f10);
    }

    @Override // p438V0.InterfaceC6976W
    /* JADX INFO: renamed from: r */
    public final void mo9382r(float f10) {
        this.f23574a.setAlpha((int) Math.rint(f10 * 255.0f));
    }
}
