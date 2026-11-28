package V0;

import android.graphics.Shader;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 extends AbstractC2555v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m0 f23242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f23243b = 9205357640488583168L;

    @Override // V0.AbstractC2555v
    public final void a(float f10, long j10, W w) {
        m0 m0Var = this.f23242a;
        if (m0Var == null || !U0.f.a(this.f23243b, j10)) {
            if (U0.f.e(j10)) {
                this.f23242a = null;
                this.f23243b = 9205357640488583168L;
                m0Var = null;
            } else {
                m0Var = this.f23242a;
                if (m0Var == null) {
                    m0Var = new m0();
                    this.f23242a = m0Var;
                }
                m0Var.f23292a = b(j10);
                this.f23242a = m0Var;
                this.f23243b = j10;
            }
        }
        long jA = w.a();
        long j11 = C2558y.f23304b;
        if (!C2558y.c(jA, j11)) {
            w.c(j11);
        }
        if (!kotlin.jvm.internal.l.c(w.g(), m0Var != null ? (Shader) m0Var.f23292a : null)) {
            w.f(m0Var != null ? (Shader) m0Var.f23292a : null);
        }
        if (w.getAlpha() == f10) {
            return;
        }
        w.r(f10);
    }

    public abstract Shader b(long j10);
}
