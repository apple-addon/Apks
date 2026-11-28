package p782nj;

import bi.C10085x;
import dj.C18167f;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p067D1.C0767v;
import p085Dj.C0907d;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1168v;
import p168Hi.AbstractC2008d;
import p271Mi.EnumC3767c;
import p271Mi.InterfaceC3765a;
import p803oi.InterfaceC21233l;
import tj.C23360c;
import tj.InterfaceC23366i;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: nj.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC20892g extends AbstractC20898m {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f67785d = {C19965G.f64588a.mo26499g(new C19993x(AbstractC20892g.class, "allDescriptors", "getAllDescriptors()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: b */
    public final AbstractC2008d f67786b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23366i f67787c;

    public AbstractC20892g(C23360c storageManager, AbstractC2008d abstractC2008d) {
        C19981l.m26525g(storageManager, "storageManager");
        this.f67786b = abstractC2008d;
        this.f67787c = new C23360c.h(storageManager, new C20890e(this, 0));
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: b */
    public final Collection mo3365b(C18167f name, EnumC3767c location) {
        Collection collection;
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        List list = (List) C0767v.m1395f(this.f67787c, f67785d[0]);
        if (list.isEmpty()) {
            collection = C10085x.f36819a;
        } else {
            C0907d c0907d = new C0907d();
            for (Object obj : list) {
                if ((obj instanceof InterfaceC1124U) && C19981l.m26521c(((InterfaceC1124U) obj).getName(), name)) {
                    c0907d.add(obj);
                }
            }
            collection = c0907d;
        }
        return collection;
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: d */
    public final Collection<InterfaceC1150k> mo3318d(C20889d kindFilter, InterfaceC21233l<? super C18167f, Boolean> interfaceC21233l) {
        C19981l.m26525g(kindFilter, "kindFilter");
        if (!kindFilter.m27460a(C20889d.f67771n.f67778b)) {
            return C10085x.f36819a;
        }
        return (List) C0767v.m1395f(this.f67787c, f67785d[0]);
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: f */
    public final Collection<InterfaceC1131a0> mo3367f(C18167f name, InterfaceC3765a location) {
        Collection<InterfaceC1131a0> collection;
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        List list = (List) C0767v.m1395f(this.f67787c, f67785d[0]);
        if (list.isEmpty()) {
            collection = C10085x.f36819a;
        } else {
            C0907d c0907d = new C0907d();
            for (Object obj : list) {
                if ((obj instanceof InterfaceC1131a0) && C19981l.m26521c(((InterfaceC1131a0) obj).getName(), name)) {
                    c0907d.add(obj);
                }
            }
            collection = c0907d;
        }
        return collection;
    }

    /* JADX INFO: renamed from: h */
    public abstract List<InterfaceC1168v> mo1240h();
}
