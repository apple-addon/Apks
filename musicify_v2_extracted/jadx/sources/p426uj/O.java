package p426uj;

import Ei.g0;
import kotlin.jvm.internal.l;
import p020ai.m;
import vj.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f77012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f77013b;

    public O(g0 typeParameter) {
        l.g(typeParameter, "typeParameter");
        this.f77012a = typeParameter;
        this.f77013b = p020ai.l.a(m.PUBLICATION, new N(this));
    }

    @Override // p426uj.d0
    public final d0 a(g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p426uj.d0
    public final boolean b() {
        return true;
    }

    @Override // p426uj.d0
    public final p0 c() {
        return p0.OUT_VARIANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p426uj.d0
    public final AbstractC6333z getType() {
        return (AbstractC6333z) this.f77013b.getValue();
    }
}
