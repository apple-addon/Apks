package p292Nj;

import ai.C8541r;

/* JADX INFO: renamed from: Nj.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4053G0<T> extends AbstractC4134w0 {

    /* JADX INFO: renamed from: e */
    public final C4136x0.a f13739e;

    public C4053G0(C4136x0.a aVar) {
        this.f13739e = aVar;
    }

    @Override // p292Nj.AbstractC4134w0
    /* JADX INFO: renamed from: i */
    public final boolean mo6140i() {
        return false;
    }

    @Override // p292Nj.AbstractC4134w0
    /* JADX INFO: renamed from: j */
    public final void mo6141j(Throwable th2) {
        Object obj = C4136x0.f13840a.get(m6275h());
        boolean z10 = obj instanceof C4129u;
        C4136x0.a aVar = this.f13739e;
        if (z10) {
            aVar.resumeWith(C8541r.m11033a(((C4129u) obj).f13836a));
        } else {
            aVar.resumeWith(C4138y0.m6305a(obj));
        }
    }
}
