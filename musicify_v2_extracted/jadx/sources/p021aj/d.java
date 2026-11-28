package p021aj;

import Yi.n;
import Yi.o;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.u;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f29177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f29178b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29179a;

        static {
            int[] iArr = new int[n.c.EnumC0306c.values().length];
            try {
                iArr[n.c.EnumC0306c.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n.c.EnumC0306c.PACKAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n.c.EnumC0306c.LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f29179a = iArr;
        }
    }

    public d(o strings, n qualifiedNames) {
        l.g(strings, "strings");
        l.g(qualifiedNames, "qualifiedNames");
        this.f29177a = strings;
        this.f29178b = qualifiedNames;
    }

    @Override // p021aj.c
    public final boolean a(int i10) {
        return d(i10).f29121c.booleanValue();
    }

    @Override // p021aj.c
    public final String b(int i10) {
        u<List<String>, List<String>, Boolean> uVarD = d(i10);
        List<String> list = uVarD.f29119a;
        String strJ0 = v.j0(uVarD.f29120b, ".", null, null, null, 62);
        if (list.isEmpty()) {
            return strJ0;
        }
        return v.j0(list, "/", null, null, null, 62) + '/' + strJ0;
    }

    @Override // p021aj.c
    public final String c(int i10) {
        String str = (String) this.f29177a.f27282b.get(i10);
        l.f(str, "getString(...)");
        return str;
    }

    public final u<List<String>, List<String>, Boolean> d(int i10) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z10 = false;
        while (i10 != -1) {
            n.c cVar = this.f29178b.f27261b.get(i10);
            String str = (String) this.f29177a.f27282b.get(cVar.f27271d);
            n.c.EnumC0306c enumC0306c = cVar.f27272e;
            l.d(enumC0306c);
            int i11 = a.f29179a[enumC0306c.ordinal()];
            if (i11 == 1) {
                linkedList2.addFirst(str);
            } else if (i11 == 2) {
                linkedList.addFirst(str);
            } else {
                if (i11 != 3) {
                    throw new p020ai.n();
                }
                linkedList2.addFirst(str);
                z10 = true;
            }
            i10 = cVar.f27270c;
        }
        return new u<>(linkedList, linkedList2, Boolean.valueOf(z10));
    }
}
