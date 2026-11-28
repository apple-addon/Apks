package Vi;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f24282a = new LinkedHashMap();

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f24283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Z f24284b;

        /* JADX INFO: renamed from: Vi.Z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class C0253a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f24285a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f24286b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final ArrayList f24287c = new ArrayList();

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public Pair<String, c0> f24288d = new Pair<>("V", null);

            public C0253a(a aVar, String str, String str2) {
                this.f24285a = str;
                this.f24286b = str2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void a(String type, C2611h... c2611hArr) {
                c0 c0Var;
                kotlin.jvm.internal.l.g(type, "type");
                ArrayList arrayList = this.f24287c;
                if (c2611hArr.length == 0) {
                    c0Var = null;
                } else {
                    p042bi.B bR0 = p042bi.n.r0(c2611hArr);
                    int iN = p042bi.G.n(p042bi.p.A(bR0, 10));
                    if (iN < 16) {
                        iN = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
                    Iterator it = bR0.iterator();
                    while (true) {
                        p042bi.C c10 = (p042bi.C) it;
                        if (!c10.f36212a.hasNext()) {
                            break;
                        }
                        p042bi.A a10 = (p042bi.A) c10.next();
                        linkedHashMap.put(Integer.valueOf(a10.f36208a), (C2611h) a10.f36209b);
                    }
                    c0Var = new c0(linkedHashMap);
                }
                arrayList.add(new Pair(type, c0Var));
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void b(String type, C2611h... c2611hArr) {
                kotlin.jvm.internal.l.g(type, "type");
                p042bi.B bR0 = p042bi.n.r0(c2611hArr);
                int iN = p042bi.G.n(p042bi.p.A(bR0, 10));
                if (iN < 16) {
                    iN = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
                Iterator it = bR0.iterator();
                while (true) {
                    p042bi.C c10 = (p042bi.C) it;
                    if (!c10.f36212a.hasNext()) {
                        this.f24288d = new Pair<>(type, new c0(linkedHashMap));
                        return;
                    } else {
                        p042bi.A a10 = (p042bi.A) c10.next();
                        linkedHashMap.put(Integer.valueOf(a10.f36208a), (C2611h) a10.f36209b);
                    }
                }
            }

            public final void c(p249lj.c type) {
                kotlin.jvm.internal.l.g(type, "type");
                String strN = type.n();
                kotlin.jvm.internal.l.f(strN, "getDesc(...)");
                this.f24288d = new Pair<>(strN, null);
            }
        }

        public a(Z z10, String className) {
            kotlin.jvm.internal.l.g(className, "className");
            this.f24284b = z10;
            this.f24283a = className;
        }

        public final void a(String str, String str2, p308oi.l<? super C0253a, Unit> lVar) {
            LinkedHashMap linkedHashMap = this.f24284b.f24282a;
            C0253a c0253a = new C0253a(this, str, str2);
            lVar.invoke(c0253a);
            ArrayList arrayList = c0253a.f24287c;
            ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((String) ((Pair) it.next()).getFirst());
            }
            String ret = c0253a.f24288d.getFirst();
            String str3 = c0253a.f24285a;
            kotlin.jvm.internal.l.g(ret, "ret");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append('(');
            sb2.append(p042bi.v.j0(arrayList2, "", null, null, Wi.A.f25068a, 30));
            sb2.append(')');
            if (ret.length() > 1) {
                ret = J3.J.c(';', "L", ret);
            }
            sb2.append(ret);
            String jvmDescriptor = sb2.toString();
            String internalName = this.f24283a;
            kotlin.jvm.internal.l.g(internalName, "internalName");
            kotlin.jvm.internal.l.g(jvmDescriptor, "jvmDescriptor");
            String str4 = internalName + '.' + jvmDescriptor;
            c0 second = c0253a.f24288d.getSecond();
            ArrayList arrayList3 = new ArrayList(p042bi.p.A(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add((c0) ((Pair) it2.next()).getSecond());
            }
            Pair pair = new Pair(str4, new S(second, arrayList3, c0253a.f24286b));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
    }
}
