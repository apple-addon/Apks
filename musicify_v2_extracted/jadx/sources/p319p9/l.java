package p319p9;

import I.W0;
import O.z1;
import Sb.C2216j0;
import U5.L;
import U5.M;
import V.C2534z;
import androidx.room.AbstractC2972f;
import androidx.room.w;
import java.util.List;
import p295o5.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f68193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f68194b = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2972f<b> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(c statement, b bVar) {
            b entity = bVar;
            kotlin.jvm.internal.l.g(statement, "statement");
            kotlin.jvm.internal.l.g(entity, "entity");
            String str = entity.f68166a;
            if (str == null) {
                kotlin.jvm.internal.l.m("id");
                throw null;
            }
            statement.J(1, str);
            String str2 = entity.f68167b;
            if (str2 == null) {
                kotlin.jvm.internal.l.m("type");
                throw null;
            }
            statement.J(2, str2);
            statement.J(3, entity.f68168c);
            statement.y(4, entity.f68169d);
            statement.y(5, entity.f68170e);
            Long l = entity.f68171f;
            if (l == null) {
                statement.B(6);
            } else {
                statement.y(6, l.longValue());
            }
            Long l10 = entity.f68172g;
            if (l10 == null) {
                statement.B(7);
            } else {
                statement.y(7, l10.longValue());
            }
            String str3 = entity.f68173h;
            if (str3 == null) {
                statement.B(8);
            } else {
                statement.J(8, str3);
            }
            String str4 = entity.f68174i;
            if (str4 == null) {
                statement.B(9);
            } else {
                statement.J(9, str4);
            }
            Integer num = entity.f68175j;
            if (num == null) {
                statement.B(10);
            } else {
                statement.y(10, num.intValue());
            }
        }

        @Override // androidx.room.AbstractC2972f
        public final String createQuery() {
            return "INSERT OR REPLACE INTO `cached_recommendation` (`id`,`type`,`parentId`,`index`,`urlParamsHash`,`expiration`,`parentExpiration`,`parentMeta`,`data`,`dataSize`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public l(w wVar) {
        this.f68193a = wVar;
    }

    @Override // p319p9.k
    public final void a(String str) {
        p423ue.a.j(this.f68193a, false, true, new C2216j0(str, 8));
    }

    @Override // p319p9.k
    public final List<b> b(String str) {
        return (List) p423ue.a.j(this.f68193a, true, false, new M(str, 2));
    }

    @Override // p319p9.k
    public final b c(String str, String str2) {
        return (b) p423ue.a.j(this.f68193a, true, false, new z1(str, 7, str2));
    }

    @Override // p319p9.k
    public final void clear() {
        p423ue.a.j(this.f68193a, false, true, new W0(9));
    }

    @Override // p319p9.k
    public final void d(List<b> recommendations) {
        kotlin.jvm.internal.l.g(recommendations, "recommendations");
        p423ue.a.j(this.f68193a, false, true, new C2534z(this, 5, recommendations));
    }

    @Override // p319p9.k
    public final void e(String parentId, String type) {
        kotlin.jvm.internal.l.g(parentId, "parentId");
        kotlin.jvm.internal.l.g(type, "type");
        p423ue.a.j(this.f68193a, false, true, new L(parentId, 3, type));
    }
}
