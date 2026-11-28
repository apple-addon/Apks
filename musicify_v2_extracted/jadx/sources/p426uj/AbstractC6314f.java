package p426uj;

import Bd.c;
import Bi.q;
import Ei.e0;
import Vi.C2627y;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.x;
import p408tj.i;

/* JADX INFO: renamed from: uj.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6314f extends AbstractC6319k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i<a> f77047b;

    /* JADX INFO: renamed from: uj.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Collection<AbstractC6333z> f77048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<? extends AbstractC6333z> f77049b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Collection<? extends AbstractC6333z> allSupertypes) {
            l.g(allSupertypes, "allSupertypes");
            this.f77048a = allSupertypes;
            this.f77049b = c.l(wj.l.f82364d);
        }
    }

    public AbstractC6314f(p408tj.l storageManager) {
        l.g(storageManager, "storageManager");
        this.f77047b = storageManager.a(new q(this, 2), new C2627y(this, 1));
    }

    public abstract Collection<AbstractC6333z> g();

    public AbstractC6333z h() {
        return null;
    }

    public Collection<AbstractC6333z> i(boolean z10) {
        return x.f36258a;
    }

    public abstract e0 k();

    @Override // p426uj.Y
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final List<AbstractC6333z> b() {
        return this.f77047b.invoke().f77049b;
    }

    public void n(AbstractC6333z type) {
        l.g(type, "type");
    }

    public List<AbstractC6333z> m(List<AbstractC6333z> list) {
        return list;
    }
}
