package p783nk;

import bi.C10085x;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p438V0.C7005m0;
import p721jk.AbstractC19595p;
import p721jk.C19580a;
import p721jk.C19600u;
import p721jk.InterfaceC19584e;
import p739kk.C19958b;

/* JADX INFO: renamed from: nk.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20921m {

    /* JADX INFO: renamed from: a */
    public final C19580a f67895a;

    /* JADX INFO: renamed from: b */
    public final C7005m0 f67896b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC19584e f67897c;

    /* JADX INFO: renamed from: d */
    public final AbstractC19595p f67898d;

    /* JADX INFO: renamed from: e */
    public final List<? extends Proxy> f67899e;

    /* JADX INFO: renamed from: f */
    public int f67900f;

    /* JADX INFO: renamed from: g */
    public Object f67901g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f67902h;

    /* JADX INFO: renamed from: nk.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final ArrayList f67903a;

        /* JADX INFO: renamed from: b */
        public int f67904b;

        public a(ArrayList arrayList) {
            this.f67903a = arrayList;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m27500a() {
            return this.f67904b < this.f67903a.size();
        }
    }

    public C20921m(C19580a c19580a, C7005m0 routeDatabase, InterfaceC19584e call, AbstractC19595p eventListener) {
        List<Proxy> listM26470l;
        C19981l.m26525g(routeDatabase, "routeDatabase");
        C19981l.m26525g(call, "call");
        C19981l.m26525g(eventListener, "eventListener");
        this.f67895a = c19580a;
        this.f67896b = routeDatabase;
        this.f67897c = call;
        this.f67898d = eventListener;
        C10085x c10085x = C10085x.f36819a;
        this.f67899e = c10085x;
        this.f67901g = c10085x;
        this.f67902h = new ArrayList();
        C19600u c19600u = c19580a.f62922i;
        eventListener.proxySelectStart(call, c19600u);
        Proxy proxy = c19580a.f62920g;
        if (proxy != null) {
            listM26470l = C0354c.m568l(proxy);
        } else {
            URI uriM26046i = c19600u.m26046i();
            if (uriM26046i.getHost() == null) {
                listM26470l = C19958b.m26470l(Proxy.NO_PROXY);
            } else {
                List<Proxy> proxiesOrNull = c19580a.f62921h.select(uriM26046i);
                List<Proxy> list = proxiesOrNull;
                if (list == null || list.isEmpty()) {
                    listM26470l = C19958b.m26470l(Proxy.NO_PROXY);
                } else {
                    C19981l.m26524f(proxiesOrNull, "proxiesOrNull");
                    listM26470l = C19958b.m26482x(proxiesOrNull);
                }
            }
        }
        this.f67899e = listM26470l;
        this.f67900f = 0;
        eventListener.proxySelectEnd(call, c19600u, listM26470l);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m27499a() {
        return this.f67900f < this.f67899e.size() || !this.f67902h.isEmpty();
    }
}
