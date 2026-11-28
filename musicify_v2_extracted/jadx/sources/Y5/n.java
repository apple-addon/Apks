package Y5;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26778a = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements m {
        @Override // Y5.m
        public final int a(Object obj) {
            if (!(obj instanceof p178i6.g)) {
                if (obj != null) {
                    return obj.hashCode();
                }
                return 0;
            }
            p178i6.g gVar = (p178i6.g) obj;
            int iHashCode = (gVar.f59591b.hashCode() + (gVar.f59590a.hashCode() * 31)) * 29791;
            String str = gVar.f59593d;
            return gVar.f59612y.f59651a.hashCode() + ((gVar.f59595f.hashCode() + ((gVar.f59611x.hashCode() + ((gVar.w.hashCode() + ((gVar.f59605q.hashCode() + ((gVar.f59604p.hashCode() + ((gVar.f59603o.hashCode() + F9.j.b(F9.j.b(F9.j.b(F9.j.b((F9.i.d((gVar.f59594e.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31)) * 961, 31, gVar.f59596g) + Arrays.hashCode(gVar.f59598i.f61449a)) * 31, 31, gVar.f59600k), 31, gVar.l), 31, gVar.f59601m), 31, gVar.f59602n)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        }

        @Override // Y5.m
        public final boolean b(Object obj, Object obj2) {
            if (obj == obj2) {
                return true;
            }
            if (!(obj instanceof p178i6.g) || !(obj2 instanceof p178i6.g)) {
                return kotlin.jvm.internal.l.c(obj, obj2);
            }
            p178i6.g gVar = (p178i6.g) obj;
            p178i6.g gVar2 = (p178i6.g) obj2;
            return kotlin.jvm.internal.l.c(gVar.f59590a, gVar2.f59590a) && kotlin.jvm.internal.l.c(gVar.f59591b, gVar2.f59591b) && kotlin.jvm.internal.l.c(gVar.f59593d, gVar2.f59593d) && gVar.f59594e == gVar2.f59594e && kotlin.jvm.internal.l.c(gVar.f59596g, gVar2.f59596g) && kotlin.jvm.internal.l.c(gVar.f59598i, gVar2.f59598i) && gVar.f59600k == gVar2.f59600k && gVar.l == gVar2.l && gVar.f59601m == gVar2.f59601m && gVar.f59602n == gVar2.f59602n && gVar.f59603o == gVar2.f59603o && gVar.f59604p == gVar2.f59604p && gVar.f59605q == gVar2.f59605q && kotlin.jvm.internal.l.c(gVar.w, gVar2.w) && gVar.f59611x == gVar2.f59611x && gVar.f59595f == gVar2.f59595f && kotlin.jvm.internal.l.c(gVar.f59612y, gVar2.f59612y);
        }
    }
}
