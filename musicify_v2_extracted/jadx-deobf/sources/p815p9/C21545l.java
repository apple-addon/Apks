package p815p9;

import androidx.room.AbstractC9487f;
import androidx.room.AbstractC9504w;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p170I.C2085W0;
import p293O.C4271z1;
import p389Sb.C6074j0;
import p424U5.C6628L;
import p424U5.C6629M;
import p437V.C6954z;
import p790o5.InterfaceC21052c;
import p899ue.C23512a;

/* JADX INFO: renamed from: p9.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21545l implements InterfaceC21544k {

    /* JADX INFO: renamed from: a */
    public final AbstractC9504w f69880a;

    /* JADX INFO: renamed from: b */
    public final a f69881b = new a();

    /* JADX INFO: renamed from: p9.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9487f<C21535b> {
        @Override // androidx.room.AbstractC9487f
        public final void bind(InterfaceC21052c statement, C21535b c21535b) {
            C21535b entity = c21535b;
            C19981l.m26525g(statement, "statement");
            C19981l.m26525g(entity, "entity");
            String str = entity.f69853a;
            if (str == null) {
                C19981l.m26531m("id");
                throw null;
            }
            statement.mo13840J(1, str);
            String str2 = entity.f69854b;
            if (str2 == null) {
                C19981l.m26531m("type");
                throw null;
            }
            statement.mo13840J(2, str2);
            statement.mo13840J(3, entity.f69855c);
            statement.mo13848y(4, entity.f69856d);
            statement.mo13848y(5, entity.f69857e);
            Long l = entity.f69858f;
            if (l == null) {
                statement.mo13838B(6);
            } else {
                statement.mo13848y(6, l.longValue());
            }
            Long l10 = entity.f69859g;
            if (l10 == null) {
                statement.mo13838B(7);
            } else {
                statement.mo13848y(7, l10.longValue());
            }
            String str3 = entity.f69860h;
            if (str3 == null) {
                statement.mo13838B(8);
            } else {
                statement.mo13840J(8, str3);
            }
            String str4 = entity.f69861i;
            if (str4 == null) {
                statement.mo13838B(9);
            } else {
                statement.mo13840J(9, str4);
            }
            Integer num = entity.f69862j;
            if (num == null) {
                statement.mo13838B(10);
            } else {
                statement.mo13848y(10, num.intValue());
            }
        }

        @Override // androidx.room.AbstractC9487f
        public final String createQuery() {
            return "INSERT OR REPLACE INTO `cached_recommendation` (`id`,`type`,`parentId`,`index`,`urlParamsHash`,`expiration`,`parentExpiration`,`parentMeta`,`data`,`dataSize`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public C21545l(AbstractC9504w abstractC9504w) {
        this.f69880a = abstractC9504w;
    }

    @Override // p815p9.InterfaceC21544k
    /* JADX INFO: renamed from: a */
    public final void mo28234a(String str) {
        C23512a.m29830j(this.f69880a, false, true, new C6074j0(str, 8));
    }

    @Override // p815p9.InterfaceC21544k
    /* JADX INFO: renamed from: b */
    public final List<C21535b> mo28235b(String str) {
        return (List) C23512a.m29830j(this.f69880a, true, false, new C6629M(str, 2));
    }

    @Override // p815p9.InterfaceC21544k
    /* JADX INFO: renamed from: c */
    public final C21535b mo28236c(String str, String str2) {
        return (C21535b) C23512a.m29830j(this.f69880a, true, false, new C4271z1(str, 7, str2));
    }

    @Override // p815p9.InterfaceC21544k
    public final void clear() {
        C23512a.m29830j(this.f69880a, false, true, new C2085W0(9));
    }

    @Override // p815p9.InterfaceC21544k
    /* JADX INFO: renamed from: d */
    public final void mo28237d(List<C21535b> recommendations) {
        C19981l.m26525g(recommendations, "recommendations");
        C23512a.m29830j(this.f69880a, false, true, new C6954z(this, 5, recommendations));
    }

    @Override // p815p9.InterfaceC21544k
    /* JADX INFO: renamed from: e */
    public final void mo28238e(String parentId, String type) {
        C19981l.m26525g(parentId, "parentId");
        C19981l.m26525g(type, "type");
        C23512a.m29830j(this.f69880a, false, true, new C6628L(parentId, 3, type));
    }
}
