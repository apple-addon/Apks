package V0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import kotlin.Unit;

/* JADX INFO: renamed from: V0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2536b implements InterfaceC2557x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Canvas f23214a = C2537c.f23218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f23215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f23216c;

    @Override // V0.InterfaceC2557x
    public final void a(float f10, float f11) {
        this.f23214a.translate(f10, f11);
    }

    @Override // V0.InterfaceC2557x
    public final void b(float f10, float f11) {
        this.f23214a.scale(f10, f11);
    }

    @Override // V0.InterfaceC2557x
    public final void c(float f10, float f11, float f12, float f13, W w) {
        this.f23214a.drawRect(f10, f11, f12, f13, w.d());
    }

    @Override // V0.InterfaceC2557x
    public final void d(float f10, float f11, float f12, float f13, float f14, float f15, boolean z10, W w) {
        this.f23214a.drawArc(f10, f11, f12, f13, f14, f15, z10, w.d());
    }

    @Override // V0.InterfaceC2557x
    public final void e(O o10, long j10, long j11, long j12, long j13, W w) {
        if (this.f23215b == null) {
            this.f23215b = new Rect();
            this.f23216c = new Rect();
        }
        Canvas canvas = this.f23214a;
        Bitmap bitmapA = C2542h.a(o10);
        Rect rect = this.f23215b;
        kotlin.jvm.internal.l.d(rect);
        int i10 = (int) (j10 >> 32);
        rect.left = i10;
        int i11 = (int) (j10 & 4294967295L);
        rect.top = i11;
        rect.right = i10 + ((int) (j11 >> 32));
        rect.bottom = i11 + ((int) (j11 & 4294967295L));
        Unit unit = Unit.f62964a;
        Rect rect2 = this.f23216c;
        kotlin.jvm.internal.l.d(rect2);
        int i12 = (int) (j12 >> 32);
        rect2.left = i12;
        int i13 = (int) (j12 & 4294967295L);
        rect2.top = i13;
        rect2.right = i12 + ((int) (j13 >> 32));
        rect2.bottom = i13 + ((int) (j13 & 4294967295L));
        canvas.drawBitmap(bitmapA, rect, rect2, w.d());
    }

    @Override // V0.InterfaceC2557x
    public final void f(float f10, float f11, float f12, float f13, int i10) {
        this.f23214a.clipRect(f10, f11, f12, f13, i10 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // V0.InterfaceC2557x
    public final void g() {
        this.f23214a.restore();
    }

    @Override // V0.InterfaceC2557x
    public final void h(O o10, long j10, W w) {
        this.f23214a.drawBitmap(C2542h.a(o10), Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), w.d());
    }

    @Override // V0.InterfaceC2557x
    public final void i() {
        this.f23214a.enableZ();
    }

    @Override // V0.InterfaceC2557x
    public final void j(X x10, int i10) {
        Canvas canvas = this.f23214a;
        if (!(x10 instanceof C2545k)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((C2545k) x10).f23283a, i10 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // V0.InterfaceC2557x
    public final void k(float f10, float f11, float f12, float f13, float f14, float f15, W w) {
        this.f23214a.drawRoundRect(f10, f11, f12, f13, f14, f15, w.d());
    }

    @Override // V0.InterfaceC2557x
    public final void l(long j10, long j11, W w) {
        this.f23214a.drawLine(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)), w.d());
    }

    @Override // V0.InterfaceC2557x
    public final void m(float f10) {
        this.f23214a.rotate(f10);
    }

    @Override // V0.InterfaceC2557x
    public final void n(U0.d dVar, W w) {
        Canvas canvas = this.f23214a;
        Paint paintD = w.d();
        canvas.saveLayer(dVar.f21745a, dVar.f21746b, dVar.f21747c, dVar.f21748d, paintD, 31);
    }

    @Override // V0.InterfaceC2557x
    public final void o(X x10, W w) {
        Canvas canvas = this.f23214a;
        if (!(x10 instanceof C2545k)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((C2545k) x10).f23283a, w.d());
    }

    @Override // V0.InterfaceC2557x
    public final void p() {
        this.f23214a.disableZ();
    }

    @Override // V0.InterfaceC2557x
    public final void q(float[] fArr) {
        if (com.apple.android.music.library3.librarypin.p.k(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        P0.o.n(matrix, fArr);
        this.f23214a.concat(matrix);
    }

    @Override // V0.InterfaceC2557x
    public final void save() {
        this.f23214a.save();
    }

    @Override // V0.InterfaceC2557x
    public final void t(float f10, long j10, W w) {
        this.f23214a.drawCircle(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), f10, w.d());
    }

    @Override // V0.InterfaceC2557x
    public final void u(float f10, float f11, float f12, float f13, W w) {
        this.f23214a.drawOval(f10, f11, f12, f13, w.d());
    }
}
