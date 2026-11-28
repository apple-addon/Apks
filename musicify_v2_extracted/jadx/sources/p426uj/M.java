package p426uj;

import Bi.m;
import kotlin.jvm.internal.l;
import vj.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f77010a;

    public M(m kotlinBuiltIns) {
        l.g(kotlinBuiltIns, "kotlinBuiltIns");
        H hP = kotlinBuiltIns.p();
        l.f(hP, "getNullableAnyType(...)");
        this.f77010a = hP;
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

    @Override // p426uj.d0
    public final AbstractC6333z getType() {
        return this.f77010a;
    }
}
