package p190ij;

import Bi.m;
import Bi.s;
import Ei.D;
import java.util.List;
import p308oi.l;
import p426uj.AbstractC6333z;

/* JADX INFO: renamed from: ij.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C5079b extends g<List<? extends g<?>>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l<D, AbstractC6333z> f59902b;

    /* JADX WARN: Multi-variable type inference failed */
    public C5079b(List<? extends g<?>> list, l<? super D, ? extends AbstractC6333z> lVar) {
        super(list);
        this.f59902b = lVar;
    }

    @Override // p190ij.g
    public final AbstractC6333z a(D module) {
        kotlin.jvm.internal.l.g(module, "module");
        AbstractC6333z abstractC6333zInvoke = this.f59902b.invoke(module);
        if (!m.z(abstractC6333zInvoke) && !m.G(abstractC6333zInvoke) && !m.C(abstractC6333zInvoke, s.a.f1515W.f56897a) && !m.C(abstractC6333zInvoke, s.a.f1516X.f56897a) && !m.C(abstractC6333zInvoke, s.a.f1517Y.f56897a)) {
            m.C(abstractC6333zInvoke, s.a.f1518Z.f56897a);
        }
        return abstractC6333zInvoke;
    }
}
