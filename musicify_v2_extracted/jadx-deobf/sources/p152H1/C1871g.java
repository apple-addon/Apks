package p152H1;

import ai.C8537n;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import kotlin.jvm.internal.C19981l;
import p047C3.C0514b;
import p048C4.C0558f;
import p112F3.C1255m;
import p127Fi.C1443i;
import p214K1.C3077i;
import p419U0.C6546f;
import p438V0.AbstractC6987d0;
import p438V0.AbstractC7014v;
import p438V0.C6989e0;
import p438V0.C6996i;
import p438V0.C6997i0;
import p438V0.C7017y;
import p438V0.InterfaceC6976W;
import p478X0.AbstractC7569f;
import p478X0.C7572i;
import p478X0.C7573j;
import p803oi.InterfaceC21222a;
import p984z0.C25538M;

/* JADX INFO: renamed from: H1.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1871g extends TextPaint {

    /* JADX INFO: renamed from: a */
    public C6996i f6035a;

    /* JADX INFO: renamed from: b */
    public C3077i f6036b;

    /* JADX INFO: renamed from: c */
    public int f6037c;

    /* JADX INFO: renamed from: d */
    public C6989e0 f6038d;

    /* JADX INFO: renamed from: e */
    public C7017y f6039e;

    /* JADX INFO: renamed from: f */
    public AbstractC7014v f6040f;

    /* JADX INFO: renamed from: g */
    public C25538M f6041g;

    /* JADX INFO: renamed from: h */
    public C6546f f6042h;

    /* JADX INFO: renamed from: i */
    public AbstractC7569f f6043i;

    /* JADX INFO: renamed from: a */
    public final InterfaceC6976W m3110a() {
        C6996i c6996i = this.f6035a;
        if (c6996i != null) {
            return c6996i;
        }
        C6996i c6996i2 = new C6996i(this);
        this.f6035a = c6996i2;
        return c6996i2;
    }

    /* JADX INFO: renamed from: b */
    public final void m3111b(int i10) {
        if (i10 == this.f6037c) {
            return;
        }
        ((C6996i) m3110a()).mo9377e(i10);
        this.f6037c = i10;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX INFO: renamed from: c */
    public final void m3112c(final AbstractC7014v abstractC7014v, final long j10, float f10) {
        if (abstractC7014v == null) {
            this.f6041g = null;
            this.f6040f = null;
            this.f6042h = null;
            setShader(null);
            return;
        }
        if (abstractC7014v instanceof C6997i0) {
            m3113d(C0514b.m952k(((C6997i0) abstractC7014v).f23578a, f10));
            return;
        }
        if (!(abstractC7014v instanceof AbstractC6987d0)) {
            throw new C8537n();
        }
        if (C19981l.m26521c(this.f6040f, abstractC7014v)) {
            C6546f c6546f = this.f6042h;
            if (!(c6546f == null ? false : C6546f.m8832a(c6546f.f22033a, j10))) {
                if (j10 != 9205357640488583168L) {
                    this.f6040f = abstractC7014v;
                    this.f6042h = new C6546f(j10);
                    this.f6041g = C0558f.m1091f(new InterfaceC21222a() { // from class: H1.f
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            return ((AbstractC6987d0) abstractC7014v).mo8653b(j10);
                        }
                    });
                }
            }
        } else {
            if (j10 != 9205357640488583168L) {
                this.f6040f = abstractC7014v;
                this.f6042h = new C6546f(j10);
                this.f6041g = C0558f.m1091f(new InterfaceC21222a() { // from class: H1.f
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return ((AbstractC6987d0) abstractC7014v).mo8653b(j10);
                    }
                });
            }
        }
        InterfaceC6976W interfaceC6976WM3110a = m3110a();
        C25538M c25538m = this.f6041g;
        ((C6996i) interfaceC6976WM3110a).mo9378f(c25538m != null ? (Shader) c25538m.getValue() : null);
        this.f6039e = null;
        C1443i.m2491k(this, f10);
    }

    /* JADX INFO: renamed from: d */
    public final void m3113d(long j10) {
        C7017y c7017y = this.f6039e;
        if (c7017y == null ? false : C7017y.m9470c(c7017y.f23614a, j10)) {
            return;
        }
        if (j10 != 16) {
            this.f6039e = new C7017y(j10);
            setColor(C1255m.m2187L(j10));
            this.f6041g = null;
            this.f6040f = null;
            this.f6042h = null;
            setShader(null);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3114e(AbstractC7569f abstractC7569f) {
        if (abstractC7569f == null || C19981l.m26521c(this.f6043i, abstractC7569f)) {
            return;
        }
        this.f6043i = abstractC7569f;
        if (abstractC7569f.equals(C7572i.f25725a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(abstractC7569f instanceof C7573j)) {
            throw new C8537n();
        }
        ((C6996i) m3110a()).mo9381i(1);
        C7573j c7573j = (C7573j) abstractC7569f;
        ((C6996i) m3110a()).m9440p(c7573j.f25726a);
        ((C6996i) m3110a()).m9439o(c7573j.f25727b);
        ((C6996i) m3110a()).m9438n(c7573j.f25729d);
        ((C6996i) m3110a()).m9437m(c7573j.f25728c);
        ((C6996i) m3110a()).f23574a.setPathEffect(null);
    }

    /* JADX INFO: renamed from: f */
    public final void m3115f(C6989e0 c6989e0) {
        if (c6989e0 == null || C19981l.m26521c(this.f6038d, c6989e0)) {
            return;
        }
        this.f6038d = c6989e0;
        if (c6989e0.equals(C6989e0.f23546d)) {
            clearShadowLayer();
            return;
        }
        C6989e0 c6989e1 = this.f6038d;
        float f10 = c6989e1.f23549c;
        if (f10 == 0.0f) {
            f10 = Float.MIN_VALUE;
        }
        setShadowLayer(f10, Float.intBitsToFloat((int) (c6989e1.f23548b >> 32)), Float.intBitsToFloat((int) (this.f6038d.f23548b & 4294967295L)), C1255m.m2187L(this.f6038d.f23547a));
    }

    /* JADX INFO: renamed from: g */
    public final void m3116g(C3077i c3077i) {
        if (c3077i == null || C19981l.m26521c(this.f6036b, c3077i)) {
            return;
        }
        this.f6036b = c3077i;
        int i10 = c3077i.f9990a;
        setUnderlineText((i10 | 1) == i10);
        C3077i c3077i2 = this.f6036b;
        c3077i2.getClass();
        int i11 = c3077i2.f9990a;
        setStrikeThruText((i11 | 2) == i11);
    }
}
