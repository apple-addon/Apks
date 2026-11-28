package V0;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: renamed from: V0.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2545k implements X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f23283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RectF f23284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f23285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Matrix f23286d;

    public C2545k() {
        this(0);
    }

    @Override // V0.X
    public final void A(U0.e eVar, X.a aVar) {
        if (this.f23284b == null) {
            this.f23284b = new RectF();
        }
        RectF rectF = this.f23284b;
        kotlin.jvm.internal.l.d(rectF);
        rectF.set(eVar.f21749a, eVar.f21750b, eVar.f21751c, eVar.f21752d);
        if (this.f23285c == null) {
            this.f23285c = new float[8];
        }
        float[] fArr = this.f23285c;
        kotlin.jvm.internal.l.d(fArr);
        long j10 = eVar.f21753e;
        fArr[0] = Float.intBitsToFloat((int) (j10 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j10 & 4294967295L));
        long j11 = eVar.f21754f;
        fArr[2] = Float.intBitsToFloat((int) (j11 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j11 & 4294967295L));
        long j12 = eVar.f21755g;
        fArr[4] = Float.intBitsToFloat((int) (j12 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j12 & 4294967295L));
        long j13 = eVar.f21756h;
        fArr[6] = Float.intBitsToFloat((int) (j13 >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j13 & 4294967295L));
        RectF rectF2 = this.f23284b;
        kotlin.jvm.internal.l.d(rectF2);
        float[] fArr2 = this.f23285c;
        kotlin.jvm.internal.l.d(fArr2);
        this.f23283a.addRoundRect(rectF2, fArr2, C2547m.b(aVar));
    }

    @Override // V0.X
    public final void C(long j10) {
        Matrix matrix = this.f23286d;
        if (matrix == null) {
            this.f23286d = new Matrix();
        } else {
            kotlin.jvm.internal.l.d(matrix);
            matrix.reset();
        }
        Matrix matrix2 = this.f23286d;
        kotlin.jvm.internal.l.d(matrix2);
        matrix2.setTranslate(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
        Matrix matrix3 = this.f23286d;
        kotlin.jvm.internal.l.d(matrix3);
        this.f23283a.transform(matrix3);
    }

    @Override // V0.X
    public final void D(float f10, float f11, float f12, float f13) {
        this.f23283a.rQuadTo(f10, f11, f12, f13);
    }

    @Override // V0.X
    public final void E(U0.d dVar, X.a aVar) {
        boolean zIsNaN = Float.isNaN(dVar.f21745a);
        float f10 = dVar.f21748d;
        float f11 = dVar.f21747c;
        float f12 = dVar.f21746b;
        if (zIsNaN || Float.isNaN(f12) || Float.isNaN(f11) || Float.isNaN(f10)) {
            C2547m.c("Invalid rectangle, make sure no value is NaN");
        }
        if (this.f23284b == null) {
            this.f23284b = new RectF();
        }
        RectF rectF = this.f23284b;
        kotlin.jvm.internal.l.d(rectF);
        rectF.set(dVar.f21745a, f12, f11, f10);
        RectF rectF2 = this.f23284b;
        kotlin.jvm.internal.l.d(rectF2);
        this.f23283a.addRect(rectF2, C2547m.b(aVar));
    }

    @Override // V0.X
    public final void G(U0.d dVar, X.a aVar) {
        if (this.f23284b == null) {
            this.f23284b = new RectF();
        }
        RectF rectF = this.f23284b;
        kotlin.jvm.internal.l.d(rectF);
        rectF.set(dVar.f21745a, dVar.f21746b, dVar.f21747c, dVar.f21748d);
        RectF rectF2 = this.f23284b;
        kotlin.jvm.internal.l.d(rectF2);
        this.f23283a.addOval(rectF2, C2547m.b(aVar));
    }

    @Override // V0.X
    public final int I() {
        return this.f23283a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
    }

    @Override // V0.X
    public final void J(float f10, float f11) {
        this.f23283a.moveTo(f10, f11);
    }

    @Override // V0.X
    public final void K(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f23283a.cubicTo(f10, f11, f12, f13, f14, f15);
    }

    @Override // V0.X
    public final void L(float f10, float f11) {
        this.f23283a.rLineTo(f10, f11);
    }

    @Override // V0.X
    public final void M(float f10, float f11) {
        this.f23283a.lineTo(f10, f11);
    }

    public final U0.d a() {
        if (this.f23284b == null) {
            this.f23284b = new RectF();
        }
        RectF rectF = this.f23284b;
        kotlin.jvm.internal.l.d(rectF);
        this.f23283a.computeBounds(rectF, true);
        return new U0.d(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final boolean b(X x10, X x11, int i10) {
        Path.Op op;
        if (i10 == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i10 == 1) {
            op = Path.Op.INTERSECT;
        } else if (i10 == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i10 == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(x10 instanceof C2545k)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((C2545k) x10).f23283a;
        if (x11 instanceof C2545k) {
            return this.f23283a.op(path, ((C2545k) x11).f23283a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // V0.X
    public final void close() {
        this.f23283a.close();
    }

    @Override // V0.X
    public final void reset() {
        this.f23283a.reset();
    }

    @Override // V0.X
    public final void t() {
        this.f23283a.rewind();
    }

    @Override // V0.X
    public final void u(float f10, float f11) {
        this.f23283a.rMoveTo(f10, f11);
    }

    @Override // V0.X
    public final void v(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f23283a.rCubicTo(f10, f11, f12, f13, f14, f15);
    }

    @Override // V0.X
    public final void w(float f10, float f11, float f12, float f13) {
        this.f23283a.quadTo(f10, f11, f12, f13);
    }

    @Override // V0.X
    public final void x(float f10, float f11, float f12, float f13) {
        this.f23283a.rQuadTo(f10, f11, f12, f13);
    }

    @Override // V0.X
    public final void y(int i10) {
        this.f23283a.setFillType(i10 == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    @Override // V0.X
    public final void z(float f10, float f11, float f12, float f13) {
        this.f23283a.quadTo(f10, f11, f12, f13);
    }

    public C2545k(Path path) {
        this.f23283a = path;
    }

    public /* synthetic */ C2545k(int i10) {
        this(new Path());
    }
}
