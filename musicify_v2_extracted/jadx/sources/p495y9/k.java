package p495y9;

import G5.m;
import H1.n;
import I.k1;
import J3.B;
import Nj.C1709l;
import Pb.f;
import Vi.K;
import com.apple.android.music.library3.W;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import jk.A;
import jk.C;
import jk.C5164c;
import jk.u;
import jk.y;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import nk.e;
import p129fi.a;
import p150gi.c;
import p455w9.C6592b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f85114c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f85116b;

    static {
        G.f62970a.b(k.class).i();
    }

    public k() {
        this(null, false, null, null, 255);
    }

    public final Object a(String str, String str2, boolean z10, LinkedHashMap linkedHashMap, Map map, C c10, c cVar) {
        u uVarB;
        C1709l c1709l = new C1709l(1, W.c(cVar));
        c1709l.s();
        if (!z10) {
            str = B.a(new StringBuilder(), this.f85115a, str);
        }
        l.g(str, "<this>");
        try {
            u.a aVar = new u.a();
            aVar.d(null, str);
            uVarB = aVar.b();
        } catch (IllegalArgumentException unused) {
            uVarB = null;
        }
        u.a aVarF = uVarB != null ? uVarB.f() : null;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                String str4 = (String) entry.getValue();
                if (aVarF != null) {
                    aVarF.a(str3, str4);
                }
            }
        }
        if (aVarF == null) {
            throw new IllegalArgumentException("Invalid URL");
        }
        u uVarB2 = aVarF.b();
        A.a aVar2 = new A.a();
        aVar2.f61284a = uVarB2;
        aVar2.f(str2, c10);
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            aVar2.a((String) entry2.getKey(), (String) entry2.getValue());
        }
        e eVarA = this.f85116b.a(aVar2.b());
        c1709l.u(new K(eVarA, 2));
        eVarA.z0(new m(c1709l));
        Object objR = c1709l.r();
        a aVar3 = a.COROUTINE_SUSPENDED;
        return objR;
    }

    public k(String str, boolean z10, C6592b c6592b, C5164c c5164c, int i10) {
        String str2 = (i10 & 1) != 0 ? "https://amp-api.music.apple.com/" : str;
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        boolean z11 = (i10 & 4) != 0 ? false : z10;
        C6592b c6592b2 = (i10 & 8) != 0 ? null : c6592b;
        C5164c c5164c2 = (i10 & 16) != 0 ? null : c5164c;
        long j10 = (i10 & 32) != 0 ? 10L : 60L;
        long j11 = (i10 & 64) != 0 ? 10L : 30L;
        long j12 = (i10 & 128) != 0 ? 10L : 30L;
        l.g(executorService, "executorService");
        this.f85115a = str2;
        y.a aVar = new y.a();
        d dVar = new d();
        ArrayList arrayList = aVar.f61525c;
        arrayList.add(dVar);
        aVar.f61526d.add(new a());
        arrayList.add(new c());
        aVar.f61524b = new k1(5, TimeUnit.MINUTES);
        aVar.f61532j = c6592b2 == null ? new C6592b() : c6592b2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.a(j10, timeUnit);
        aVar.b(j11, timeUnit);
        aVar.c(j12, timeUnit);
        if (c5164c2 != null) {
            aVar.f61533k = c5164c2;
        }
        if (z11) {
            n.e();
            if (f.a()) {
                Proxy proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress("10.0.2.2", 8888));
                if (!l.c(proxy, aVar.f61534m)) {
                    aVar.f61522C = null;
                }
                aVar.f61534m = proxy;
            }
        }
        this.f85116b = new y(aVar);
    }
}
