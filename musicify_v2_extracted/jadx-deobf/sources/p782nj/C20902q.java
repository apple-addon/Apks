package p782nj;

import bi.C10083v;
import dj.C18167f;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p067D1.C0767v;
import p084Di.C0887j;
import p085Dj.C0907d;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1144h;
import p155H4.C1893a;
import p271Mi.EnumC3767c;
import p271Mi.InterfaceC3765a;
import p803oi.InterfaceC21233l;
import sj.C23219j;
import tj.C23360c;
import tj.InterfaceC23366i;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: nj.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20902q extends AbstractC20898m {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f67798f;

    /* JADX INFO: renamed from: b */
    public final C23219j f67799b;

    /* JADX INFO: renamed from: c */
    public final boolean f67800c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC23366i f67801d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC23366i f67802e;

    static {
        C19993x c19993x = new C19993x(C20902q.class, "functions", "getFunctions()Ljava/util/List;", 0);
        C19966H c19966h = C19965G.f64588a;
        f67798f = new InterfaceC23823l[]{c19966h.mo26499g(c19993x), C1893a.m3195c(C20902q.class, "properties", "getProperties()Ljava/util/List;", 0, c19966h)};
    }

    public C20902q(C23360c storageManager, C23219j c23219j, boolean z10) {
        C19981l.m26525g(storageManager, "storageManager");
        this.f67799b = c23219j;
        this.f67800c = z10;
        EnumC1140f enumC1140f = EnumC1140f.CLASS;
        this.f67801d = new C23360c.h(storageManager, new C0887j(this, 1));
        this.f67802e = new C23360c.h(storageManager, new C20901p(this, 0));
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: b */
    public final Collection mo3365b(C18167f name, EnumC3767c location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        List list = (List) C0767v.m1395f(this.f67802e, f67798f[1]);
        C0907d c0907d = new C0907d();
        for (Object obj : list) {
            if (C19981l.m26521c(((InterfaceC1124U) obj).getName(), name)) {
                c0907d.add(obj);
            }
        }
        return c0907d;
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: d */
    public final Collection mo3318d(C20889d kindFilter, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(kindFilter, "kindFilter");
        InterfaceC23823l<Object>[] interfaceC23823lArr = f67798f;
        return C10083v.m14465u0((List) C0767v.m1395f(this.f67802e, interfaceC23823lArr[1]), (List) C0767v.m1395f(this.f67801d, interfaceC23823lArr[0]));
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: f */
    public final Collection mo3367f(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        List list = (List) C0767v.m1395f(this.f67801d, f67798f[0]);
        C0907d c0907d = new C0907d();
        for (Object obj : list) {
            if (C19981l.m26521c(((InterfaceC1131a0) obj).getName(), name)) {
                c0907d.add(obj);
            }
        }
        return c0907d;
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: g */
    public final InterfaceC1144h mo8065g(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return null;
    }
}
