package p503Y5;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import p118F9.C1363i;
import p118F9.C1364j;
import p688i6.C19102g;

/* JADX INFO: renamed from: Y5.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7931n {

    /* JADX INFO: renamed from: a */
    public static final a f27142a = new a();

    /* JADX INFO: renamed from: Y5.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC7930m {
        @Override // p503Y5.InterfaceC7930m
        /* JADX INFO: renamed from: a */
        public final int mo10395a(Object obj) {
            if (!(obj instanceof C19102g)) {
                if (obj != null) {
                    return obj.hashCode();
                }
                return 0;
            }
            C19102g c19102g = (C19102g) obj;
            int iHashCode = (c19102g.f61154b.hashCode() + (c19102g.f61153a.hashCode() * 31)) * 29791;
            String str = c19102g.f61156d;
            return c19102g.f61177y.f61219a.hashCode() + ((c19102g.f61158f.hashCode() + ((c19102g.f61176x.hashCode() + ((c19102g.f61175w.hashCode() + ((c19102g.f61169q.hashCode() + ((c19102g.f61168p.hashCode() + ((c19102g.f61167o.hashCode() + C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(C1364j.m2296b((C1363i.m2293d((c19102g.f61157e.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31)) * 961, 31, c19102g.f61159g) + Arrays.hashCode(c19102g.f61161i.f63044a)) * 31, 31, c19102g.f61163k), 31, c19102g.f61164l), 31, c19102g.f61165m), 31, c19102g.f61166n)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        }

        @Override // p503Y5.InterfaceC7930m
        /* JADX INFO: renamed from: b */
        public final boolean mo10396b(Object obj, Object obj2) {
            if (obj == obj2) {
                return true;
            }
            if (!(obj instanceof C19102g) || !(obj2 instanceof C19102g)) {
                return C19981l.m26521c(obj, obj2);
            }
            C19102g c19102g = (C19102g) obj;
            C19102g c19102g2 = (C19102g) obj2;
            return C19981l.m26521c(c19102g.f61153a, c19102g2.f61153a) && C19981l.m26521c(c19102g.f61154b, c19102g2.f61154b) && C19981l.m26521c(c19102g.f61156d, c19102g2.f61156d) && c19102g.f61157e == c19102g2.f61157e && C19981l.m26521c(c19102g.f61159g, c19102g2.f61159g) && C19981l.m26521c(c19102g.f61161i, c19102g2.f61161i) && c19102g.f61163k == c19102g2.f61163k && c19102g.f61164l == c19102g2.f61164l && c19102g.f61165m == c19102g2.f61165m && c19102g.f61166n == c19102g2.f61166n && c19102g.f61167o == c19102g2.f61167o && c19102g.f61168p == c19102g2.f61168p && c19102g.f61169q == c19102g2.f61169q && C19981l.m26521c(c19102g.f61175w, c19102g2.f61175w) && c19102g.f61176x == c19102g2.f61176x && c19102g.f61158f == c19102g2.f61158f && C19981l.m26521c(c19102g.f61177y, c19102g2.f61177y);
        }
    }
}
