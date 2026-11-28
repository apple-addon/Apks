package p552aj;

import ai.C8537n;
import ai.C8544u;
import bi.C10083v;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p515Yi.C8009n;
import p515Yi.C8010o;

/* JADX INFO: renamed from: aj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8553d implements InterfaceC8552c {

    /* JADX INFO: renamed from: a */
    public final C8010o f29593a;

    /* JADX INFO: renamed from: b */
    public final C8009n f29594b;

    /* JADX INFO: renamed from: aj.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f29595a;

        static {
            int[] iArr = new int[C8009n.c.EnumC26076c.values().length];
            try {
                iArr[C8009n.c.EnumC26076c.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C8009n.c.EnumC26076c.PACKAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C8009n.c.EnumC26076c.LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f29595a = iArr;
        }
    }

    public C8553d(C8010o strings, C8009n qualifiedNames) {
        C19981l.m26525g(strings, "strings");
        C19981l.m26525g(qualifiedNames, "qualifiedNames");
        this.f29593a = strings;
        this.f29594b = qualifiedNames;
    }

    @Override // p552aj.InterfaceC8552c
    /* JADX INFO: renamed from: a */
    public final boolean mo11041a(int i10) {
        return m11044d(i10).f29535c.booleanValue();
    }

    @Override // p552aj.InterfaceC8552c
    /* JADX INFO: renamed from: b */
    public final String mo11042b(int i10) {
        C8544u<List<String>, List<String>, Boolean> c8544uM11044d = m11044d(i10);
        List<String> list = c8544uM11044d.f29533a;
        String strM14454j0 = C10083v.m14454j0(c8544uM11044d.f29534b, ".", null, null, null, 62);
        if (list.isEmpty()) {
            return strM14454j0;
        }
        return C10083v.m14454j0(list, "/", null, null, null, 62) + '/' + strM14454j0;
    }

    @Override // p552aj.InterfaceC8552c
    /* JADX INFO: renamed from: c */
    public final String mo11043c(int i10) {
        String str = (String) this.f29593a.f27660b.get(i10);
        C19981l.m26524f(str, "getString(...)");
        return str;
    }

    /* JADX INFO: renamed from: d */
    public final C8544u<List<String>, List<String>, Boolean> m11044d(int i10) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z10 = false;
        while (i10 != -1) {
            C8009n.c cVar = this.f29594b.f27639b.get(i10);
            String str = (String) this.f29593a.f27660b.get(cVar.f27649d);
            C8009n.c.EnumC26076c enumC26076c = cVar.f27650e;
            C19981l.m26522d(enumC26076c);
            int i11 = a.f29595a[enumC26076c.ordinal()];
            if (i11 == 1) {
                linkedList2.addFirst(str);
            } else if (i11 == 2) {
                linkedList.addFirst(str);
            } else {
                if (i11 != 3) {
                    throw new C8537n();
                }
                linkedList2.addFirst(str);
                z10 = true;
            }
            i10 = cVar.f27648c;
        }
        return new C8544u<>(linkedList, linkedList2, Boolean.valueOf(z10));
    }
}
