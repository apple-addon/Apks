package p972y9;

import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p135G5.C1557m;
import p152H1.C1878n;
import p170I.C2124k1;
import p195J3.C2446B;
import p292Nj.C4111l;
import p326Pb.C4604f;
import p456Vi.C7231K;
import p721jk.AbstractC19574C;
import p721jk.C19572A;
import p721jk.C19582c;
import p721jk.C19600u;
import p721jk.C19604y;
import p783nk.C20913e;
import p929w9.C24478b;

/* JADX INFO: renamed from: y9.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25345k {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f87006c = 0;

    /* JADX INFO: renamed from: a */
    public final String f87007a;

    /* JADX INFO: renamed from: b */
    public final C19604y f87008b;

    static {
        C19965G.f64588a.mo26494b(C25345k.class).mo26515i();
    }

    public C25345k() {
        this(null, false, null, null, 255);
    }

    /* JADX INFO: renamed from: a */
    public final Object m31386a(String str, String str2, boolean z10, LinkedHashMap linkedHashMap, Map map, AbstractC19574C abstractC19574C, AbstractC18775c abstractC18775c) {
        C19600u c19600uM26048b;
        C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18775c));
        c4111l.m6245s();
        if (!z10) {
            str = C2446B.m3847a(new StringBuilder(), this.f87007a, str);
        }
        C19981l.m26525g(str, "<this>");
        try {
            C19600u.a aVar = new C19600u.a();
            aVar.m26050d(null, str);
            c19600uM26048b = aVar.m26048b();
        } catch (IllegalArgumentException unused) {
            c19600uM26048b = null;
        }
        C19600u.a aVarM26043f = c19600uM26048b != null ? c19600uM26048b.m26043f() : null;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                String str4 = (String) entry.getValue();
                if (aVarM26043f != null) {
                    aVarM26043f.m26047a(str3, str4);
                }
            }
        }
        if (aVarM26043f == null) {
            throw new IllegalArgumentException("Invalid URL");
        }
        C19600u c19600uM26048b2 = aVarM26043f.m26048b();
        C19572A.a aVar2 = new C19572A.a();
        aVar2.f62873a = c19600uM26048b2;
        aVar2.m25968f(str2, abstractC19574C);
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            aVar2.m25963a((String) entry2.getKey(), (String) entry2.getValue());
        }
        C20913e c20913eMo25998a = this.f87008b.mo25998a(aVar2.m25964b());
        c4111l.m6247u(new C7231K(c20913eMo25998a, 2));
        c20913eMo25998a.mo25997z0(new C1557m(c4111l));
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    public C25345k(String str, boolean z10, C24478b c24478b, C19582c c19582c, int i10) {
        String str2 = (i10 & 1) != 0 ? "https://amp-api.music.apple.com/" : str;
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        boolean z11 = (i10 & 4) != 0 ? false : z10;
        C24478b c24478b2 = (i10 & 8) != 0 ? null : c24478b;
        C19582c c19582c2 = (i10 & 16) != 0 ? null : c19582c;
        long j10 = (i10 & 32) != 0 ? 10L : 60L;
        long j11 = (i10 & 64) != 0 ? 10L : 30L;
        long j12 = (i10 & 128) != 0 ? 10L : 30L;
        C19981l.m26525g(executorService, "executorService");
        this.f87007a = str2;
        C19604y.a aVar = new C19604y.a();
        C25338d c25338d = new C25338d();
        ArrayList arrayList = aVar.f63121c;
        arrayList.add(c25338d);
        aVar.f63122d.add(new C25335a());
        arrayList.add(new C25337c());
        aVar.f63120b = new C2124k1(5, TimeUnit.MINUTES);
        aVar.f63128j = c24478b2 == null ? new C24478b() : c24478b2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.m26066a(j10, timeUnit);
        aVar.m26067b(j11, timeUnit);
        aVar.m26068c(j12, timeUnit);
        if (c19582c2 != null) {
            aVar.f63129k = c19582c2;
        }
        if (z11) {
            C1878n.m3122e();
            if (C4604f.m6906a()) {
                Proxy proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress("10.0.2.2", 8888));
                if (!C19981l.m26521c(proxy, aVar.f63131m)) {
                    aVar.f63118C = null;
                }
                aVar.f63131m = proxy;
            }
        }
        this.f87008b = new C19604y(aVar);
    }
}
