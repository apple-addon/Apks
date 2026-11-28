package p456Vi;

import bi.C10049A;
import bi.C10050B;
import bi.C10051C;
import bi.C10055G;
import bi.C10075n;
import bi.C10077p;
import bi.C10083v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p195J3.C2462J;
import p476Wi.C7483A;
import p754lj.EnumC20409c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Vi.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7245Z {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f24601a = new LinkedHashMap();

    /* JADX INFO: renamed from: Vi.Z$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a */
        public final String f24602a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C7245Z f24603b;

        /* JADX INFO: renamed from: Vi.Z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class C26052a {

            /* JADX INFO: renamed from: a */
            public final String f24604a;

            /* JADX INFO: renamed from: b */
            public final String f24605b;

            /* JADX INFO: renamed from: c */
            public final ArrayList f24606c = new ArrayList();

            /* JADX INFO: renamed from: d */
            public Pair<String, C7251c0> f24607d = new Pair<>("V", null);

            public C26052a(a aVar, String str, String str2) {
                this.f24604a = str;
                this.f24605b = str2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: a */
            public final void m9707a(String type, C7257h... c7257hArr) {
                C7251c0 c7251c0;
                C19981l.m26525g(type, "type");
                ArrayList arrayList = this.f24606c;
                if (c7257hArr.length == 0) {
                    c7251c0 = null;
                } else {
                    C10050B c10050bM14384r0 = C10075n.m14384r0(c7257hArr);
                    int iM14317n = C10055G.m14317n(C10077p.m14397A(c10050bM14384r0, 10));
                    if (iM14317n < 16) {
                        iM14317n = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
                    Iterator it = c10050bM14384r0.iterator();
                    while (true) {
                        C10051C c10051c = (C10051C) it;
                        if (!c10051c.f36773a.hasNext()) {
                            break;
                        }
                        C10049A c10049a = (C10049A) c10051c.next();
                        linkedHashMap.put(Integer.valueOf(c10049a.f36769a), (C7257h) c10049a.f36770b);
                    }
                    c7251c0 = new C7251c0(linkedHashMap);
                }
                arrayList.add(new Pair(type, c7251c0));
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: b */
            public final void m9708b(String type, C7257h... c7257hArr) {
                C19981l.m26525g(type, "type");
                C10050B c10050bM14384r0 = C10075n.m14384r0(c7257hArr);
                int iM14317n = C10055G.m14317n(C10077p.m14397A(c10050bM14384r0, 10));
                if (iM14317n < 16) {
                    iM14317n = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
                Iterator it = c10050bM14384r0.iterator();
                while (true) {
                    C10051C c10051c = (C10051C) it;
                    if (!c10051c.f36773a.hasNext()) {
                        this.f24607d = new Pair<>(type, new C7251c0(linkedHashMap));
                        return;
                    } else {
                        C10049A c10049a = (C10049A) c10051c.next();
                        linkedHashMap.put(Integer.valueOf(c10049a.f36769a), (C7257h) c10049a.f36770b);
                    }
                }
            }

            /* JADX INFO: renamed from: c */
            public final void m9709c(EnumC20409c type) {
                C19981l.m26525g(type, "type");
                String strM26904n = type.m26904n();
                C19981l.m26524f(strM26904n, "getDesc(...)");
                this.f24607d = new Pair<>(strM26904n, null);
            }
        }

        public a(C7245Z c7245z, String className) {
            C19981l.m26525g(className, "className");
            this.f24603b = c7245z;
            this.f24602a = className;
        }

        /* JADX INFO: renamed from: a */
        public final void m9706a(String str, String str2, InterfaceC21233l<? super C26052a, Unit> interfaceC21233l) {
            LinkedHashMap linkedHashMap = this.f24603b.f24601a;
            C26052a c26052a = new C26052a(this, str, str2);
            interfaceC21233l.invoke(c26052a);
            ArrayList arrayList = c26052a.f24606c;
            ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((String) ((Pair) it.next()).getFirst());
            }
            String ret = c26052a.f24607d.getFirst();
            String str3 = c26052a.f24604a;
            C19981l.m26525g(ret, "ret");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append('(');
            sb2.append(C10083v.m14454j0(arrayList2, "", null, null, C7483A.f25405a, 30));
            sb2.append(')');
            if (ret.length() > 1) {
                ret = C2462J.m3878c(';', "L", ret);
            }
            sb2.append(ret);
            String jvmDescriptor = sb2.toString();
            String internalName = this.f24602a;
            C19981l.m26525g(internalName, "internalName");
            C19981l.m26525g(jvmDescriptor, "jvmDescriptor");
            String str4 = internalName + '.' + jvmDescriptor;
            C7251c0 second = c26052a.f24607d.getSecond();
            ArrayList arrayList3 = new ArrayList(C10077p.m14397A(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add((C7251c0) ((Pair) it2.next()).getSecond());
            }
            Pair pair = new Pair(str4, new C7238S(second, arrayList3, c26052a.f24605b));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
    }
}
