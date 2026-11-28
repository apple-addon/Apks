package p903uj;

import bi.C10085x;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p040Bi.C0426q;
import p106Ei.InterfaceC1139e0;
import p456Vi.C7274y;
import p938wj.C24724l;
import tj.InterfaceC23366i;
import tj.InterfaceC23369l;

/* JADX INFO: renamed from: uj.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23575f extends AbstractC23585k {

    /* JADX INFO: renamed from: b */
    public final InterfaceC23366i<a> f78803b;

    /* JADX INFO: renamed from: uj.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Collection<AbstractC23607z> f78804a;

        /* JADX INFO: renamed from: b */
        public List<? extends AbstractC23607z> f78805b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Collection<? extends AbstractC23607z> allSupertypes) {
            C19981l.m26525g(allSupertypes, "allSupertypes");
            this.f78804a = allSupertypes;
            this.f78805b = C0354c.m568l(C24724l.f84208d);
        }
    }

    public AbstractC23575f(InterfaceC23369l storageManager) {
        C19981l.m26525g(storageManager, "storageManager");
        this.f78803b = storageManager.mo29654a(new C0426q(this, 2), new C7274y(this, 1));
    }

    /* JADX INFO: renamed from: g */
    public abstract Collection<AbstractC23607z> mo1237g();

    /* JADX INFO: renamed from: h */
    public AbstractC23607z mo3344h() {
        return null;
    }

    /* JADX INFO: renamed from: i */
    public Collection<AbstractC23607z> mo29907i(boolean z10) {
        return C10085x.f36819a;
    }

    /* JADX INFO: renamed from: k */
    public abstract InterfaceC1139e0 mo1238k();

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final List<AbstractC23607z> mo3337b() {
        return this.f78803b.invoke().f78805b;
    }

    /* JADX INFO: renamed from: n */
    public void mo3346n(AbstractC23607z type) {
        C19981l.m26525g(type, "type");
    }

    /* JADX INFO: renamed from: m */
    public List<AbstractC23607z> mo3345m(List<AbstractC23607z> list) {
        return list;
    }
}
