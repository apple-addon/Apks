package p438V0;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import kotlin.jvm.internal.C19981l;
import p419U0.C6544d;
import p419U0.C6545e;

/* JADX INFO: renamed from: V0.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7000k implements InterfaceC6977X {

    /* JADX INFO: renamed from: a */
    public final Path f23584a;

    /* JADX INFO: renamed from: b */
    public RectF f23585b;

    /* JADX INFO: renamed from: c */
    public float[] f23586c;

    /* JADX INFO: renamed from: d */
    public Matrix f23587d;

    public C7000k() {
        this(0);
    }

    @Override // p438V0.InterfaceC6977X
    /* JADX INFO: renamed from: A */
    public final void mo9386A(C6545e c6545e, InterfaceC6977X.a aVar) {
        if (this.f23585b == null) {
            this.f23585b = new RectF();
        }
        RectF rectF = this.f23585b;
        C19981l.m26522d(rectF);
        rectF.set(c6545e.f22025a, c6545e.f22026b, c6545e.f22027c, c6545e.f22028d);
        if (this.f23586c == null) {
            this.f23586c = new float[8];
        }
        float[] fArr = this.f23586c;
        C19981l.m26522d(fArr);
        long j10 = c6545e.f22029e;
        fArr[0] = Float.intBitsToFloat((int) (j10 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j10 & 4294967295L));
        long j11 = c6545e.f22030f;
        fArr[2] = Float.intBitsToFloat((int) (j11 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j11 & 4294967295L));
        long j12 = c6545e.f22031g;
        fArr[4] = Float.intBitsToFloat((int) (j12 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j12 & 4294967295L));
        long j13 = c6545e.f22032h;
        fArr[6] = Float.intBitsToFloat((int) (j13 >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j13 & 4294967295L));
        RectF rectF2 = this.f23585b;
        C19981l.m26522d(rectF2);
        float[] fArr2 = this.f23586c;
        C19981l.m26522d(fArr2);
        this.f23584a.addRoundRect(rectF2, fArr2, C7004m.m9450b(aVar));
    }

    @Override // p438V0.InterfaceC6977X
    /* JADX INFO: renamed from: C */
    public final void mo9387C(long j10) {
        Matrix matrix = this.f23587d;
        if (matrix == null) {
            this.f23587d = new Matrix();
        } else {
            C19981l.m26522d(matrix);
            matrix.reset();
        }
        Matrix matrix2 = this.f23587d;
        C19981l.m26522d(matrix2);
        matrix2.setTranslate(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
        Matrix matrix3 = this.f23587d;
        C19981l.m26522d(matrix3);
        this.f23584a.transform(matrix3);
    }

    @Override // p438V0.InterfaceC6977X
    /* JADX INFO: renamed from: D */
    public final void mo9388D(float f10, float f11, float f12, float f13) {
        this.f23584a.rQuadTo(f10, f11, f12, f13);
    }

    @Override // p438V0.InterfaceC6977X
    /* JADX INFO: renamed from: E */
    public final void mo9389E(C6544d c6544d, InterfaceC6977X.a aVar) {
        boolean zIsNaN = Float.isNaN(c6544d.f22021a);
        float f10 = c6544d.f22024d;
        float f11 = c6544d.f22023c;
        float f12 = c6544d.f22022b;
        if (zIsNaN || Float.isNaN(f12) || Float.isNaN(f11) || Float.isNaN(f10)) {
            C7004m.m9451c("Invalid rectangle, make sure no value is NaN");
        }
        if (this.f23585b == null) {
            this.f23585b = new RectF();
        }
        RectF rectF = this.f23585b;
        C19981l.m26522d(rectF);
        rectF.set(c6544d.f22021a, f12, f11, f10);
        RectF rectF2 = this.f23585b;
        C19981l.m26522d(rectF2);
        this.f23584a.addRect(rectF2, C7004m.m9450b(aVar));
    }

    @Override // p438V0.InterfaceC6977X
    /* JADX INFO: renamed from: G */
    public final void mo9390G(C6544d c6544d, InterfaceC6977X.a aVar) {
        if (this.f23585b == null) {
            this.f23585b = new RectF();
        }
        RectF rectF = this.f23585b;
        C19981l.m26522d(rectF);
        rectF.set(c6544d.f22021a, c6544d.f22022b, c6544d.f22023c, c6544d.f22024d);
        RectF rectF2 = this.f23585b;
        C19981l.m26522d(rectF2);
        this.f23584a.addOval(rectF2, C7004m.m9450b(aVar));
    }

    @Override // p438V0.InterfaceC6977X
    /* JADX INFO: renamed from: I */
    public final int mo9391I() {
        return this.f23584a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
    }

    @Override // p438V0.InterfaceC6977X
    /* JADX INFO: renamed from: J */
    public final void mo9392J(float f10, float f11) {
        this.f23584a.moveTo(f10, f11);
    }

    @Override // p438V0.InterfaceC6977X
    /* JADX INFO: renamed from: K */
    public final void mo9393K(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f23584a.cubicTo(f10, f11, f12, f13, f14, f15);
    }

    @Override // p438V0.InterfaceC6977X
    /* JADX INFO: renamed from: L */
    public final void mo9394L(float f10, float f11) {
        this.f23584a.rLineTo(f10, f11);
    }

    @Override // p438V0.InterfaceC6977X
    /* JADX INFO: renamed from: M */
    public final void mo9395M(float f10, float f11) {
        this.f23584a.lineTo(f10, f11);
    }

    /* JADX INFO: renamed from: a */
    public final C6544d m9442a() {
        if (this.f23585b == null) {
            this.f23585b = new RectF();
        }
        RectF rectF = this.f23585b;
        C19981l.m26522d(rectF);
        this.f23584a.computeBounds(rectF, true);
        return new C6544d(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m9443b(InterfaceC6977X interfaceC6977X, InterfaceC6977X interfaceC6977X2, int i10) {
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
        if (!(interfaceC6977X instanceof C7000k)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((C7000k) interfaceC6977X).f23584a;
        if (interfaceC6977X2 instanceof C7000k) {
            return this.f23584a.op(path, ((C7000k) interfaceC6977X2).f23584a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // p438V0.InterfaceC6977X
    public final void close() {
        this.f23584a.close();
    }

    @Override // p438V0.InterfaceC6977X
    public final void reset() {
        this.f23584a.reset();
    }

    @Override // p438V0.InterfaceC6977X
    /* JADX INFO: renamed from: t */
    public final void mo9396t() {
        this.f23584a.rewind();
    }

    @Override // p438V0.InterfaceC6977X
    /* JADX INFO: renamed from: u */
    public final void mo9397u(float f10, float f11) {
        this.f23584a.rMoveTo(f10, f11);
    }

    @Override // p438V0.InterfaceC6977X
    /* JADX INFO: renamed from: v */
    public final void mo9398v(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f23584a.rCubicTo(f10, f11, f12, f13, f14, f15);
    }

    @Override // p438V0.InterfaceC6977X
    /* JADX INFO: renamed from: w */
    public final void mo9399w(float f10, float f11, float f12, float f13) {
        this.f23584a.quadTo(f10, f11, f12, f13);
    }

    @Override // p438V0.InterfaceC6977X
    /* JADX INFO: renamed from: x */
    public final void mo9400x(float f10, float f11, float f12, float f13) {
        this.f23584a.rQuadTo(f10, f11, f12, f13);
    }

    @Override // p438V0.InterfaceC6977X
    /* JADX INFO: renamed from: y */
    public final void mo9401y(int i10) {
        this.f23584a.setFillType(i10 == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    @Override // p438V0.InterfaceC6977X
    /* JADX INFO: renamed from: z */
    public final void mo9402z(float f10, float f11, float f12, float f13) {
        this.f23584a.quadTo(f10, f11, f12, f13);
    }

    public C7000k(Path path) {
        this.f23584a = path;
    }

    public /* synthetic */ C7000k(int i10) {
        this(new Path());
    }
}
