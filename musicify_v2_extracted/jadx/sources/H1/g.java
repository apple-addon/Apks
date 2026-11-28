package H1;

import C3.C0984b;
import V0.AbstractC2555v;
import V0.C2543i;
import V0.C2558y;
import V0.W;
import V0.d0;
import V0.e0;
import V0.i0;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import p506z0.M;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends TextPaint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2543i f5988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public K1.i f5989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e0 f5991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C2558y f5992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AbstractC2555v f5993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public M f5994g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public U0.f f5995h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public X0.f f5996i;

    public final W a() {
        C2543i c2543i = this.f5988a;
        if (c2543i != null) {
            return c2543i;
        }
        C2543i c2543i2 = new C2543i(this);
        this.f5988a = c2543i2;
        return c2543i2;
    }

    public final void b(int i10) {
        if (i10 == this.f5990c) {
            return;
        }
        ((C2543i) a()).e(i10);
        this.f5990c = i10;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    public final void c(final AbstractC2555v abstractC2555v, final long j10, float f10) {
        if (abstractC2555v == null) {
            this.f5994g = null;
            this.f5993f = null;
            this.f5995h = null;
            setShader(null);
            return;
        }
        if (abstractC2555v instanceof i0) {
            d(C0984b.k(((i0) abstractC2555v).f23277a, f10));
            return;
        }
        if (!(abstractC2555v instanceof d0)) {
            throw new p020ai.n();
        }
        if (kotlin.jvm.internal.l.c(this.f5993f, abstractC2555v)) {
            U0.f fVar = this.f5995h;
            if (!(fVar == null ? false : U0.f.a(fVar.f21757a, j10))) {
                if (j10 != 9205357640488583168L) {
                    this.f5993f = abstractC2555v;
                    this.f5995h = new U0.f(j10);
                    this.f5994g = C4.f.f(new p308oi.a() { // from class: H1.f
                        @Override // p308oi.a
                        public final Object invoke() {
                            return ((d0) abstractC2555v).b(j10);
                        }
                    });
                }
            }
        } else {
            if (j10 != 9205357640488583168L) {
                this.f5993f = abstractC2555v;
                this.f5995h = new U0.f(j10);
                this.f5994g = C4.f.f(new p308oi.a() { // from class: H1.f
                    @Override // p308oi.a
                    public final Object invoke() {
                        return ((d0) abstractC2555v).b(j10);
                    }
                });
            }
        }
        W wA = a();
        M m10 = this.f5994g;
        ((C2543i) wA).f(m10 != null ? (Shader) m10.getValue() : null);
        this.f5992e = null;
        Fi.i.k(this, f10);
    }

    public final void d(long j10) {
        C2558y c2558y = this.f5992e;
        if (c2558y == null ? false : C2558y.c(c2558y.f23313a, j10)) {
            return;
        }
        if (j10 != 16) {
            this.f5992e = new C2558y(j10);
            setColor(F3.m.L(j10));
            this.f5994g = null;
            this.f5993f = null;
            this.f5995h = null;
            setShader(null);
        }
    }

    public final void e(X0.f fVar) {
        if (fVar == null || kotlin.jvm.internal.l.c(this.f5996i, fVar)) {
            return;
        }
        this.f5996i = fVar;
        if (fVar.equals(X0.i.f25382a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(fVar instanceof X0.j)) {
            throw new p020ai.n();
        }
        ((C2543i) a()).i(1);
        X0.j jVar = (X0.j) fVar;
        ((C2543i) a()).p(jVar.f25383a);
        ((C2543i) a()).o(jVar.f25384b);
        ((C2543i) a()).n(jVar.f25386d);
        ((C2543i) a()).m(jVar.f25385c);
        ((C2543i) a()).f23273a.setPathEffect(null);
    }

    public final void f(e0 e0Var) {
        if (e0Var == null || kotlin.jvm.internal.l.c(this.f5991d, e0Var)) {
            return;
        }
        this.f5991d = e0Var;
        if (e0Var.equals(e0.f23245d)) {
            clearShadowLayer();
            return;
        }
        e0 e0Var2 = this.f5991d;
        float f10 = e0Var2.f23248c;
        if (f10 == 0.0f) {
            f10 = Float.MIN_VALUE;
        }
        setShadowLayer(f10, Float.intBitsToFloat((int) (e0Var2.f23247b >> 32)), Float.intBitsToFloat((int) (this.f5991d.f23247b & 4294967295L)), F3.m.L(this.f5991d.f23246a));
    }

    public final void g(K1.i iVar) {
        if (iVar == null || kotlin.jvm.internal.l.c(this.f5989b, iVar)) {
            return;
        }
        this.f5989b = iVar;
        int i10 = iVar.f9878a;
        setUnderlineText((i10 | 1) == i10);
        K1.i iVar2 = this.f5989b;
        iVar2.getClass();
        int i11 = iVar2.f9878a;
        setStrikeThruText((i11 | 2) == i11);
    }
}
