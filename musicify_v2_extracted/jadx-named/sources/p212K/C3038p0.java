package p212K;

import android.graphics.Canvas;
import android.widget.EdgeEffect;
import p377S.C5559T0;
import p419U0.C6546f;
import p438V0.C6984c;
import p478X0.C7564a;
import p683i1.C19057T;
import p786o1.AbstractC21012m;
import p786o1.C20962H;
import p786o1.InterfaceC21022r;
import p837qi.C22829a;

/* JADX INFO: renamed from: K.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3038p0 extends AbstractC21012m implements InterfaceC21022r {

    /* JADX INFO: renamed from: Q */
    public final C3022k f9867Q;

    /* JADX INFO: renamed from: T */
    public final C3011g0 f9868T;

    /* JADX INFO: renamed from: U */
    public final C5559T0 f9869U;

    public C3038p0(C19057T c19057t, C3022k c3022k, C3011g0 c3011g0, C5559T0 c5559t0) {
        this.f9867Q = c3022k;
        this.f9868T = c3011g0;
        this.f9869U = c5559t0;
        m27774r2(c19057t);
    }

    /* JADX INFO: renamed from: u2 */
    public static boolean m4862u2(float f10, long j10, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f10);
        canvas.translate(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: i */
    public final void mo4790i(C20962H c20962h) {
        boolean zM4862u2;
        char c10;
        long j10;
        C7564a c7564a = c20962h.f68192a;
        long jMo10050c = c7564a.mo10050c();
        C3022k c3022k = this.f9867Q;
        c3022k.m4858l(jMo10050c);
        if (C6546f.m8836e(c7564a.mo10050c())) {
            c20962h.mo10035Z1();
            return;
        }
        c20962h.mo10035Z1();
        c3022k.f9826d.getValue();
        Canvas canvasM9427b = C6984c.m9427b(c7564a.f25710b.m10019a());
        C3011g0 c3011g0 = this.f9868T;
        boolean zM4839f = C3011g0.m4839f(c3011g0.f9794f);
        C5559T0 c5559t0 = this.f9869U;
        if (zM4839f) {
            zM4862u2 = m4862u2(270.0f, (((long) Float.floatToRawIntBits(c20962h.mo6312A1(c5559t0.mo8155c(c20962h.getLayoutDirection())))) & 4294967295L) | (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (c7564a.mo10050c() & 4294967295L)))) << 32), c3011g0.m4843c(), canvasM9427b);
        } else {
            zM4862u2 = false;
        }
        if (C3011g0.m4839f(c3011g0.f9792d)) {
            c10 = ' ';
            j10 = 4294967295L;
            zM4862u2 = m4862u2(0.0f, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(c20962h.mo6312A1(c5559t0.f18912c))) & 4294967295L), c3011g0.m4845e(), canvasM9427b) || zM4862u2;
        } else {
            c10 = ' ';
            j10 = 4294967295L;
        }
        if (C3011g0.m4839f(c3011g0.f9795g)) {
            zM4862u2 = m4862u2(90.0f, (((long) Float.floatToRawIntBits(c20962h.mo6312A1(c5559t0.mo8154b(c20962h.getLayoutDirection())) + (-((float) C22829a.m29134b(Float.intBitsToFloat((int) (c7564a.mo10050c() >> c10))))))) & j10) | (((long) Float.floatToRawIntBits(0.0f)) << c10), c3011g0.m4844d(), canvasM9427b) || zM4862u2;
        }
        if (C3011g0.m4839f(c3011g0.f9793e)) {
            EdgeEffect edgeEffectM4842b = c3011g0.m4842b();
            zM4862u2 = m4862u2(180.0f, (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (c7564a.mo10050c() >> c10)))) << c10) | (((long) Float.floatToRawIntBits((-Float.intBitsToFloat((int) (c7564a.mo10050c() & j10))) + c20962h.mo6312A1(c5559t0.f18914e))) & j10), edgeEffectM4842b, canvasM9427b) || zM4862u2;
        }
        if (zM4862u2) {
            c3022k.m4853c();
        }
    }
}
