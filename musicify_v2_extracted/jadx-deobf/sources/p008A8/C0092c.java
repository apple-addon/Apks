package p008A8;

import java.lang.reflect.Proxy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import p020Ak.C0172A;
import p020Ak.C0177F;
import p020Ak.C0178G;
import p020Ak.C0184b;
import p020Ak.C0185c;
import p020Ak.InterfaceC0186d;
import p020Ak.InterfaceC0187e;
import p020Ak.InterfaceC0190h;
import p149Gj.C1731v;
import p170I.C2124k1;
import p712ja.C19367B;
import p721jk.C19600u;
import p721jk.C19604y;

/* JADX INFO: renamed from: A8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0092c {

    /* JADX INFO: renamed from: a */
    public static final C0178G f330a;

    static {
        C19604y.a aVar = new C19604y.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.m26066a(30L, timeUnit);
        aVar.m26067b(30L, timeUnit);
        aVar.m26068c(15L, timeUnit);
        Integer numM2967q = C1731v.m2967q((String) C19367B.m25674b().m25679d(C19367B.f61960o, "5"));
        aVar.f63120b = new C2124k1(numM2967q != null ? numM2967q.intValue() : 5, TimeUnit.MINUTES);
        C19604y c19604y = new C19604y(aVar);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C19600u.a aVar2 = new C19600u.a();
        aVar2.m26050d(null, "https://is2-ssl.mzstatic.com");
        C19600u c19600uM26048b = aVar2.m26048b();
        ArrayList arrayList3 = c19600uM26048b.f63052f;
        if (!"".equals(arrayList3.get(arrayList3.size() - 1))) {
            throw new IllegalArgumentException("baseUrl must end in /: " + c19600uM26048b);
        }
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(5);
        Objects.requireNonNull(executorServiceNewFixedThreadPool, "executor == null");
        C0185c c0185c = C0172A.f547b;
        ArrayList arrayList4 = new ArrayList(arrayList2);
        List<? extends InterfaceC0187e.a> listMo374a = c0185c.mo374a(executorServiceNewFixedThreadPool);
        arrayList4.addAll(listMo374a);
        List<? extends InterfaceC0190h.a> listMo375b = c0185c.mo375b();
        ArrayList arrayList5 = new ArrayList(arrayList.size() + 1 + listMo375b.size());
        arrayList5.add(new C0184b());
        arrayList5.addAll(arrayList);
        arrayList5.addAll(listMo375b);
        List listUnmodifiableList = Collections.unmodifiableList(arrayList5);
        List listUnmodifiableList2 = Collections.unmodifiableList(arrayList4);
        listMo374a.size();
        f330a = new C0178G(c19604y, c19600uM26048b, listUnmodifiableList, listUnmodifiableList2, executorServiceNewFixedThreadPool);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC0186d m243a(String str, String str2) {
        C0178G c0178g = f330a;
        c0178g.getClass();
        if (!InterfaceC0091b.class.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(InterfaceC0091b.class);
        while (!arrayDeque.isEmpty()) {
            Class cls = (Class) arrayDeque.removeFirst();
            if (cls.getTypeParameters().length != 0) {
                StringBuilder sb2 = new StringBuilder("Type parameters are unsupported on ");
                sb2.append(cls.getName());
                if (cls != InterfaceC0091b.class) {
                    sb2.append(" which is an interface of ");
                    sb2.append(InterfaceC0091b.class.getName());
                }
                throw new IllegalArgumentException(sb2.toString());
            }
            Collections.addAll(arrayDeque, cls.getInterfaces());
        }
        return ((InterfaceC0091b) Proxy.newProxyInstance(InterfaceC0091b.class.getClassLoader(), new Class[]{InterfaceC0091b.class}, new C0177F(c0178g))).m242a(str, str2);
    }
}
