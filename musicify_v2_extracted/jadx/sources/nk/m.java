package nk;

import V0.m0;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import jk.C5162a;
import jk.InterfaceC5166e;
import jk.p;
import jk.u;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5162a f66232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m0 f66233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC5166e f66234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f66235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<? extends Proxy> f66236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f66237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f66238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f66239h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f66240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f66241b;

        public a(ArrayList arrayList) {
            this.f66240a = arrayList;
        }

        public final boolean a() {
            return this.f66241b < this.f66240a.size();
        }
    }

    public m(C5162a c5162a, m0 routeDatabase, InterfaceC5166e call, p eventListener) {
        List<Proxy> listL;
        kotlin.jvm.internal.l.g(routeDatabase, "routeDatabase");
        kotlin.jvm.internal.l.g(call, "call");
        kotlin.jvm.internal.l.g(eventListener, "eventListener");
        this.f66232a = c5162a;
        this.f66233b = routeDatabase;
        this.f66234c = call;
        this.f66235d = eventListener;
        x xVar = x.f36258a;
        this.f66236e = xVar;
        this.f66238g = xVar;
        this.f66239h = new ArrayList();
        u uVar = c5162a.f61331i;
        eventListener.proxySelectStart(call, uVar);
        Proxy proxy = c5162a.f61329g;
        if (proxy != null) {
            listL = Bd.c.l(proxy);
        } else {
            URI uriI = uVar.i();
            if (uriI.getHost() == null) {
                listL = kk.b.l(Proxy.NO_PROXY);
            } else {
                List<Proxy> proxiesOrNull = c5162a.f61330h.select(uriI);
                List<Proxy> list = proxiesOrNull;
                if (list == null || list.isEmpty()) {
                    listL = kk.b.l(Proxy.NO_PROXY);
                } else {
                    kotlin.jvm.internal.l.f(proxiesOrNull, "proxiesOrNull");
                    listL = kk.b.x(proxiesOrNull);
                }
            }
        }
        this.f66236e = listL;
        this.f66237f = 0;
        eventListener.proxySelectEnd(call, uVar, listL);
    }

    public final boolean a() {
        return this.f66237f < this.f66236e.size() || !this.f66239h.isEmpty();
    }
}
