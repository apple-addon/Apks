package Fi;

import Ei.b0;
import java.util.Map;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bi.m f4453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p087dj.c f4454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<p087dj.f, p190ij.g<?>> f4455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f4456d;

    public k(Bi.m builtIns, p087dj.c fqName, Map map) {
        kotlin.jvm.internal.l.g(builtIns, "builtIns");
        kotlin.jvm.internal.l.g(fqName, "fqName");
        this.f4453a = builtIns;
        this.f4454b = fqName;
        this.f4455c = map;
        this.f4456d = p020ai.l.a(p020ai.m.PUBLICATION, new j(this, 0));
    }

    @Override // Fi.b
    public final Map<p087dj.f, p190ij.g<?>> a() {
        return this.f4455c;
    }

    @Override // Fi.b
    public final p087dj.c c() {
        return this.f4454b;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
    @Override // Fi.b
    public final AbstractC6333z getType() {
        Object value = this.f4456d.getValue();
        kotlin.jvm.internal.l.f(value, "getValue(...)");
        return (AbstractC6333z) value;
    }

    @Override // Fi.b
    public final b0 h() {
        return b0.f3431a;
    }
}
