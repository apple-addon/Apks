package p438V0;

import android.graphics.Shader;
import kotlin.jvm.internal.C19981l;
import p419U0.C6546f;

/* JADX INFO: renamed from: V0.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6987d0 extends AbstractC7014v {

    /* JADX INFO: renamed from: a */
    public C7005m0 f23543a;

    /* JADX INFO: renamed from: b */
    public long f23544b = 9205357640488583168L;

    @Override // p438V0.AbstractC7014v
    /* JADX INFO: renamed from: a */
    public final void mo9429a(float f10, long j10, InterfaceC6976W interfaceC6976W) {
        C7005m0 c7005m0 = this.f23543a;
        if (c7005m0 == null || !C6546f.m8832a(this.f23544b, j10)) {
            if (C6546f.m8836e(j10)) {
                this.f23543a = null;
                this.f23544b = 9205357640488583168L;
                c7005m0 = null;
            } else {
                c7005m0 = this.f23543a;
                if (c7005m0 == null) {
                    c7005m0 = new C7005m0();
                    this.f23543a = c7005m0;
                }
                c7005m0.f23593a = mo8653b(j10);
                this.f23543a = c7005m0;
                this.f23544b = j10;
            }
        }
        long jMo9373a = interfaceC6976W.mo9373a();
        long j11 = C7017y.f23605b;
        if (!C7017y.m9470c(jMo9373a, j11)) {
            interfaceC6976W.mo9375c(j11);
        }
        if (!C19981l.m26521c(interfaceC6976W.mo9379g(), c7005m0 != null ? (Shader) c7005m0.f23593a : null)) {
            interfaceC6976W.mo9378f(c7005m0 != null ? (Shader) c7005m0.f23593a : null);
        }
        if (interfaceC6976W.getAlpha() == f10) {
            return;
        }
        interfaceC6976W.mo9382r(f10);
    }

    /* JADX INFO: renamed from: b */
    public abstract Shader mo8653b(long j10);
}
