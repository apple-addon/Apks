package K;

import V0.C2537c;
import android.graphics.Canvas;
import android.widget.EdgeEffect;
import p291o1.AbstractC5575m;

/* JADX INFO: renamed from: K.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1553p0 extends AbstractC5575m implements p291o1.r {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final C1542k f9755Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final C1535g0 f9756T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final S.T0 f9757U;

    public C1553p0(p173i1.T t9, C1542k c1542k, C1535g0 c1535g0, S.T0 t10) {
        this.f9755Q = c1542k;
        this.f9756T = c1535g0;
        this.f9757U = t10;
        r2(t9);
    }

    public static boolean u2(float f10, long j10, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f10);
        canvas.translate(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // p291o1.r
    public final void i(p291o1.H h3) {
        boolean zU2;
        char c10;
        long j10;
        X0.a aVar = h3.f66522a;
        long jC = aVar.c();
        C1542k c1542k = this.f9755Q;
        c1542k.l(jC);
        if (U0.f.e(aVar.c())) {
            h3.Z1();
            return;
        }
        h3.Z1();
        c1542k.f9714d.getValue();
        Canvas canvasB = C2537c.b(aVar.f25367b.a());
        C1535g0 c1535g0 = this.f9756T;
        boolean zF = C1535g0.f(c1535g0.f9682f);
        S.T0 t9 = this.f9757U;
        if (zF) {
            zU2 = u2(270.0f, (((long) Float.floatToRawIntBits(h3.A1(t9.c(h3.getLayoutDirection())))) & 4294967295L) | (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (aVar.c() & 4294967295L)))) << 32), c1535g0.c(), canvasB);
        } else {
            zU2 = false;
        }
        if (C1535g0.f(c1535g0.f9680d)) {
            c10 = ' ';
            j10 = 4294967295L;
            zU2 = u2(0.0f, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(h3.A1(t9.f18671c))) & 4294967295L), c1535g0.e(), canvasB) || zU2;
        } else {
            c10 = ' ';
            j10 = 4294967295L;
        }
        if (C1535g0.f(c1535g0.f9683g)) {
            zU2 = u2(90.0f, (((long) Float.floatToRawIntBits(h3.A1(t9.b(h3.getLayoutDirection())) + (-((float) p347qi.a.b(Float.intBitsToFloat((int) (aVar.c() >> c10))))))) & j10) | (((long) Float.floatToRawIntBits(0.0f)) << c10), c1535g0.d(), canvasB) || zU2;
        }
        if (C1535g0.f(c1535g0.f9681e)) {
            EdgeEffect edgeEffectB = c1535g0.b();
            zU2 = u2(180.0f, (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (aVar.c() >> c10)))) << c10) | (((long) Float.floatToRawIntBits((-Float.intBitsToFloat((int) (aVar.c() & j10))) + h3.A1(t9.f18673e))) & j10), edgeEffectB, canvasB) || zU2;
        }
        if (zU2) {
            c1542k.c();
        }
    }
}
