package p163Hd;

import android.content.Context;
import java.util.concurrent.Executor;
import p027B5.C0242c;
import p106Ei.C1118N;
import p106Ei.C1122S;
import p184Id.C2378j;
import p184Id.C2380l;
import p205Jd.C2863a;
import p205Jd.C2865c;
import p266Md.C3703d;
import p286Nd.C3983m;
import p286Nd.C3986p;
import p307Od.C4482m;
import p307Od.C4483n;
import p535Zh.InterfaceC8343a;
import sa.C23136d;

/* JADX INFO: renamed from: Hd.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1950m {

    /* JADX INFO: renamed from: a */
    public Context f6333a;

    /* JADX INFO: renamed from: a */
    public final C1951n m3259a() {
        Context context = this.f6333a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        C1951n c1951n = new C1951n();
        c1951n.f6334a = C2863a.m4711a(C1954q.a.f6342a);
        C2865c c2865c = new C2865c(context);
        c1951n.f6335b = c2865c;
        c1951n.f6336c = C2863a.m4711a(new C2380l(c2865c, new C2378j(c2865c)));
        C2865c c2865c2 = c1951n.f6335b;
        c1951n.f6337d = new C23136d(c2865c2);
        InterfaceC8343a<C4482m> interfaceC8343aM4711a = C2863a.m4711a(new C4483n(c1951n.f6337d, C2863a.m4711a(new C0242c(c2865c2, 2))));
        c1951n.f6338e = interfaceC8343aM4711a;
        C1118N c1118n = new C1118N();
        C2865c c2865c3 = c1951n.f6335b;
        C1122S c1122s = new C1122S(c2865c3, interfaceC8343aM4711a, c1118n, 1);
        InterfaceC8343a<Executor> interfaceC8343a = c1951n.f6334a;
        InterfaceC8343a interfaceC8343a2 = c1951n.f6336c;
        c1951n.f6339f = C2863a.m4711a(new C1963z(new C3703d(interfaceC8343a, interfaceC8343a2, c1122s, interfaceC8343aM4711a, interfaceC8343aM4711a), new C3983m(c2865c3, interfaceC8343a2, interfaceC8343aM4711a, c1122s, interfaceC8343a, interfaceC8343aM4711a, interfaceC8343aM4711a), new C3986p(interfaceC8343a, interfaceC8343aM4711a, c1122s, interfaceC8343aM4711a)));
        return c1951n;
    }
}
