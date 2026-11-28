package A8;

import Ak.A;
import Ak.C0948b;
import Ak.C0949c;
import Ak.F;
import Ak.G;
import Ak.InterfaceC0950d;
import Ak.InterfaceC0951e;
import Ak.InterfaceC0954h;
import Gj.v;
import I.k1;
import java.lang.reflect.Proxy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import jk.u;
import jk.y;
import p202ja.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G f366a;

    static {
        y.a aVar = new y.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.a(30L, timeUnit);
        aVar.b(30L, timeUnit);
        aVar.c(15L, timeUnit);
        Integer numQ = v.q((String) B.b().d(B.f60388o, "5"));
        aVar.f61524b = new k1(numQ != null ? numQ.intValue() : 5, TimeUnit.MINUTES);
        y yVar = new y(aVar);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        u.a aVar2 = new u.a();
        aVar2.d(null, "https://is2-ssl.mzstatic.com");
        u uVarB = aVar2.b();
        ArrayList arrayList3 = uVarB.f61457f;
        if (!"".equals(arrayList3.get(arrayList3.size() - 1))) {
            throw new IllegalArgumentException("baseUrl must end in /: " + uVarB);
        }
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(5);
        Objects.requireNonNull(executorServiceNewFixedThreadPool, "executor == null");
        C0949c c0949c = A.f573b;
        ArrayList arrayList4 = new ArrayList(arrayList2);
        List<? extends InterfaceC0951e.a> listA = c0949c.a(executorServiceNewFixedThreadPool);
        arrayList4.addAll(listA);
        List<? extends InterfaceC0954h.a> listB = c0949c.b();
        ArrayList arrayList5 = new ArrayList(arrayList.size() + 1 + listB.size());
        arrayList5.add(new C0948b());
        arrayList5.addAll(arrayList);
        arrayList5.addAll(listB);
        List listUnmodifiableList = Collections.unmodifiableList(arrayList5);
        List listUnmodifiableList2 = Collections.unmodifiableList(arrayList4);
        listA.size();
        f366a = new G(yVar, uVarB, listUnmodifiableList, listUnmodifiableList2, executorServiceNewFixedThreadPool);
    }

    public static InterfaceC0950d a(String str, String str2) {
        G g10 = f366a;
        g10.getClass();
        if (!b.class.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(b.class);
        while (!arrayDeque.isEmpty()) {
            Class cls = (Class) arrayDeque.removeFirst();
            if (cls.getTypeParameters().length != 0) {
                StringBuilder sb2 = new StringBuilder("Type parameters are unsupported on ");
                sb2.append(cls.getName());
                if (cls != b.class) {
                    sb2.append(" which is an interface of ");
                    sb2.append(b.class.getName());
                }
                throw new IllegalArgumentException(sb2.toString());
            }
            Collections.addAll(arrayDeque, cls.getInterfaces());
        }
        return ((b) Proxy.newProxyInstance(b.class.getClassLoader(), new Class[]{b.class}, new F(g10))).a(str, str2);
    }
}
