package p426uj;

import Fi.g;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: uj.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6325q extends g0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f77073d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f77074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g0 f77075c;

    public C6325q(g0 g0Var, g0 g0Var2) {
        this.f77074b = g0Var;
        this.f77075c = g0Var2;
    }

    @Override // p426uj.g0
    public final boolean a() {
        return this.f77074b.a() || this.f77075c.a();
    }

    @Override // p426uj.g0
    public final boolean b() {
        return this.f77074b.b() || this.f77075c.b();
    }

    @Override // p426uj.g0
    public final g c(g annotations) {
        l.g(annotations, "annotations");
        return this.f77075c.c(this.f77074b.c(annotations));
    }

    @Override // p426uj.g0
    public final d0 d(AbstractC6333z abstractC6333z) {
        d0 d0VarD = this.f77074b.d(abstractC6333z);
        return d0VarD == null ? this.f77075c.d(abstractC6333z) : d0VarD;
    }

    @Override // p426uj.g0
    public final AbstractC6333z f(AbstractC6333z topLevelType, p0 position) {
        l.g(topLevelType, "topLevelType");
        l.g(position, "position");
        return this.f77075c.f(this.f77074b.f(topLevelType, position), position);
    }
}
