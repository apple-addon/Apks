package p438V0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import com.apple.android.music.library3.librarypin.C13018p;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p315P0.C4569o;
import p419U0.C6544d;

/* JADX INFO: renamed from: V0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6982b implements InterfaceC7016x {

    /* JADX INFO: renamed from: a */
    public Canvas f23514a = C6984c.f23518a;

    /* JADX INFO: renamed from: b */
    public Rect f23515b;

    /* JADX INFO: renamed from: c */
    public Rect f23516c;

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: a */
    public final void mo9406a(float f10, float f11) {
        this.f23514a.translate(f10, f11);
    }

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: b */
    public final void mo9407b(float f10, float f11) {
        this.f23514a.scale(f10, f11);
    }

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: c */
    public final void mo9408c(float f10, float f11, float f12, float f13, InterfaceC6976W interfaceC6976W) {
        this.f23514a.drawRect(f10, f11, f12, f13, interfaceC6976W.mo9376d());
    }

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: d */
    public final void mo9409d(float f10, float f11, float f12, float f13, float f14, float f15, boolean z10, InterfaceC6976W interfaceC6976W) {
        this.f23514a.drawArc(f10, f11, f12, f13, f14, f15, z10, interfaceC6976W.mo9376d());
    }

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: e */
    public final void mo9410e(InterfaceC6969O interfaceC6969O, long j10, long j11, long j12, long j13, InterfaceC6976W interfaceC6976W) {
        if (this.f23515b == null) {
            this.f23515b = new Rect();
            this.f23516c = new Rect();
        }
        Canvas canvas = this.f23514a;
        Bitmap bitmapM9432a = C6994h.m9432a(interfaceC6969O);
        Rect rect = this.f23515b;
        C19981l.m26522d(rect);
        int i10 = (int) (j10 >> 32);
        rect.left = i10;
        int i11 = (int) (j10 & 4294967295L);
        rect.top = i11;
        rect.right = i10 + ((int) (j11 >> 32));
        rect.bottom = i11 + ((int) (j11 & 4294967295L));
        Unit unit = Unit.f64582a;
        Rect rect2 = this.f23516c;
        C19981l.m26522d(rect2);
        int i12 = (int) (j12 >> 32);
        rect2.left = i12;
        int i13 = (int) (j12 & 4294967295L);
        rect2.top = i13;
        rect2.right = i12 + ((int) (j13 >> 32));
        rect2.bottom = i13 + ((int) (j13 & 4294967295L));
        canvas.drawBitmap(bitmapM9432a, rect, rect2, interfaceC6976W.mo9376d());
    }

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: f */
    public final void mo9411f(float f10, float f11, float f12, float f13, int i10) {
        this.f23514a.clipRect(f10, f11, f12, f13, i10 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: g */
    public final void mo9412g() {
        this.f23514a.restore();
    }

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: h */
    public final void mo9413h(InterfaceC6969O interfaceC6969O, long j10, InterfaceC6976W interfaceC6976W) {
        this.f23514a.drawBitmap(C6994h.m9432a(interfaceC6969O), Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), interfaceC6976W.mo9376d());
    }

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: i */
    public final void mo9414i() {
        this.f23514a.enableZ();
    }

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: j */
    public final void mo9415j(InterfaceC6977X interfaceC6977X, int i10) {
        Canvas canvas = this.f23514a;
        if (!(interfaceC6977X instanceof C7000k)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((C7000k) interfaceC6977X).f23584a, i10 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: k */
    public final void mo9416k(float f10, float f11, float f12, float f13, float f14, float f15, InterfaceC6976W interfaceC6976W) {
        this.f23514a.drawRoundRect(f10, f11, f12, f13, f14, f15, interfaceC6976W.mo9376d());
    }

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: l */
    public final void mo9417l(long j10, long j11, InterfaceC6976W interfaceC6976W) {
        this.f23514a.drawLine(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)), interfaceC6976W.mo9376d());
    }

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: m */
    public final void mo9418m(float f10) {
        this.f23514a.rotate(f10);
    }

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: n */
    public final void mo9419n(C6544d c6544d, InterfaceC6976W interfaceC6976W) {
        Canvas canvas = this.f23514a;
        Paint paintMo9376d = interfaceC6976W.mo9376d();
        canvas.saveLayer(c6544d.f22021a, c6544d.f22022b, c6544d.f22023c, c6544d.f22024d, paintMo9376d, 31);
    }

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: o */
    public final void mo9420o(InterfaceC6977X interfaceC6977X, InterfaceC6976W interfaceC6976W) {
        Canvas canvas = this.f23514a;
        if (!(interfaceC6977X instanceof C7000k)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((C7000k) interfaceC6977X).f23584a, interfaceC6976W.mo9376d());
    }

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: p */
    public final void mo9421p() {
        this.f23514a.disableZ();
    }

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: q */
    public final void mo9422q(float[] fArr) {
        if (C13018p.m16748k(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        C4569o.m6873n(matrix, fArr);
        this.f23514a.concat(matrix);
    }

    @Override // p438V0.InterfaceC7016x
    public final void save() {
        this.f23514a.save();
    }

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: t */
    public final void mo9423t(float f10, long j10, InterfaceC6976W interfaceC6976W) {
        this.f23514a.drawCircle(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), f10, interfaceC6976W.mo9376d());
    }

    @Override // p438V0.InterfaceC7016x
    /* JADX INFO: renamed from: u */
    public final void mo9424u(float f10, float f11, float f12, float f13, InterfaceC6976W interfaceC6976W) {
        this.f23514a.drawOval(f10, f11, f12, f13, interfaceC6976W.mo9376d());
    }
}
