package p085Dj;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Dj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0904a {

    /* JADX INFO: Add missing generic type declarations: [N] */
    /* JADX INFO: renamed from: Dj.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<N> extends b<N, Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21233l f2976a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean[] f2977b;

        public a(InterfaceC21233l interfaceC21233l, boolean[] zArr) {
            this.f2976a = interfaceC21233l;
            this.f2977b = zArr;
        }

        @Override // p085Dj.C0904a.d
        /* JADX INFO: renamed from: a */
        public final Object mo1555a() {
            return Boolean.valueOf(this.f2977b[0]);
        }

        @Override // p085Dj.C0904a.d
        /* JADX INFO: renamed from: c */
        public final boolean mo1556c(N n10) {
            boolean zBooleanValue = ((Boolean) this.f2976a.invoke(n10)).booleanValue();
            boolean[] zArr = this.f2977b;
            if (zBooleanValue) {
                zArr[0] = true;
            }
            return !zArr[0];
        }
    }

    /* JADX INFO: renamed from: Dj.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c<N> {
        /* JADX INFO: renamed from: d */
        Iterable<? extends N> mo1099d(N n10);
    }

    /* JADX INFO: renamed from: Dj.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d<N, R> {
        /* JADX INFO: renamed from: a */
        R mo1555a();

        /* JADX INFO: renamed from: b */
        void mo1562b(N n10);

        /* JADX INFO: renamed from: c */
        boolean mo1556c(N n10);
    }

    /* JADX INFO: renamed from: Dj.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e<N> {

        /* JADX INFO: renamed from: a */
        public final HashSet f2978a = new HashSet();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m1558a(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case 23:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case 19:
            case 24:
                objArr[0] = "visited";
                break;
            case 3:
            case 6:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case 4:
            case 7:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (i10) {
            case 7:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: b */
    public static Object m1559b(Collection collection, c cVar, b bVar) {
        e eVar = new e();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            m1560c(it.next(), cVar, eVar, bVar);
        }
        return bVar.mo1555a();
    }

    /* JADX INFO: renamed from: c */
    public static void m1560c(Object obj, c cVar, e eVar, b bVar) {
        if (obj == null) {
            m1558a(22);
            throw null;
        }
        if (eVar.f2978a.add(obj) && bVar.mo1556c(obj)) {
            Iterator it = cVar.mo1099d(obj).iterator();
            while (it.hasNext()) {
                m1560c(it.next(), cVar, eVar, bVar);
            }
            bVar.mo1562b(obj);
        }
    }

    /* JADX INFO: renamed from: d */
    public static <N> Boolean m1561d(Collection<N> collection, c<N> cVar, InterfaceC21233l<N, Boolean> interfaceC21233l) {
        if (interfaceC21233l != null) {
            return (Boolean) m1559b(collection, cVar, new a(interfaceC21233l, new boolean[1]));
        }
        m1558a(9);
        throw null;
    }

    /* JADX INFO: renamed from: Dj.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<N, R> implements d<N, R> {
        @Override // p085Dj.C0904a.d
        /* JADX INFO: renamed from: b */
        public void mo1562b(N n10) {
        }
    }
}
