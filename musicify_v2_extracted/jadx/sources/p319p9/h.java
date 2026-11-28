package p319p9;

import Bi.e;
import D1.b;
import I.J0;
import K.f1;
import O.X0;
import androidx.room.AbstractC2972f;
import androidx.room.w;
import com.apple.android.music.collection.mediaapi.fragment.C3286h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p295o5.a;
import p295o5.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f68189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f68190b = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2972f<p319p9.a> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(c statement, p319p9.a aVar) {
            p319p9.a entity = aVar;
            l.g(statement, "statement");
            l.g(entity, "entity");
            String str = entity.f68159a;
            if (str == null) {
                l.m("id");
                throw null;
            }
            statement.J(1, str);
            statement.J(2, entity.a());
            statement.y(3, entity.f68161c);
            Long l = entity.f68162d;
            if (l == null) {
                statement.B(4);
            } else {
                statement.y(4, l.longValue());
            }
            String str2 = entity.f68163e;
            if (str2 == null) {
                statement.B(5);
            } else {
                statement.J(5, str2);
            }
            Integer num = entity.f68164f;
            if (num == null) {
                statement.B(6);
            } else {
                statement.y(6, num.intValue());
            }
            String str3 = entity.f68165g;
            if (str3 == null) {
                statement.B(7);
            } else {
                statement.J(7, str3);
            }
        }

        @Override // androidx.room.AbstractC2972f
        public final String createQuery() {
            return "INSERT OR REPLACE INTO `cached_entity` (`id`,`type`,`urlParamsHash`,`expiration`,`data`,`dataSize`,`customPath`) VALUES (?,?,?,?,?,?,?)";
        }
    }

    public h(w wVar) {
        this.f68189a = wVar;
    }

    @Override // p319p9.c
    public final void a(p319p9.a entity) {
        l.g(entity, "entity");
        p423ue.a.j(this.f68189a, false, true, new com.apple.android.music.common.fragment.h(this, 2, entity));
    }

    @Override // p319p9.c
    public final Long b() {
        return (Long) p423ue.a.j(this.f68189a, true, false, new C3286h0(4));
    }

    @Override // p319p9.c
    public final void c(final String type, final List ids) {
        l.g(ids, "ids");
        l.g(type, "type");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DELETE FROM cached_entity WHERE id IN (");
        final int size = ids.size();
        b.c(size, sb2);
        sb2.append(") AND type = ");
        sb2.append("?");
        final String string = sb2.toString();
        l.f(string, "toString(...)");
        p423ue.a.j(this.f68189a, false, true, new p308oi.l() { // from class: p9.f
            @Override // p308oi.l
            public final Object invoke(Object obj) throws Exception {
                List list = ids;
                int i10 = size;
                String str = type;
                a _connection = (a) obj;
                l.g(_connection, "_connection");
                c cVarJ0 = _connection.J0(string);
                try {
                    Iterator it = list.iterator();
                    int i11 = 1;
                    while (it.hasNext()) {
                        cVarJ0.J(i11, (String) it.next());
                        i11++;
                    }
                    cVarJ0.J(i10 + 1, str);
                    cVarJ0.H0();
                    return Unit.f62964a;
                } finally {
                    cVarJ0.close();
                }
            }
        });
    }

    @Override // p319p9.c
    public final void clear() {
        p423ue.a.j(this.f68189a, false, true, new J0(9));
    }

    @Override // p319p9.c
    public final List d(final String type, final List ids) {
        l.g(ids, "ids");
        l.g(type, "type");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT * FROM cached_entity WHERE id IN (");
        final int size = ids.size();
        b.c(size, sb2);
        sb2.append(") AND type = ");
        sb2.append("?");
        final String string = sb2.toString();
        l.f(string, "toString(...)");
        return (List) p423ue.a.j(this.f68189a, true, false, new p308oi.l() { // from class: p9.g
            @Override // p308oi.l
            public final Object invoke(Object obj) throws Exception {
                List list = ids;
                int i10 = size;
                String str = type;
                a _connection = (a) obj;
                l.g(_connection, "_connection");
                c cVarJ0 = _connection.J0(string);
                try {
                    Iterator it = list.iterator();
                    int i11 = 1;
                    while (it.hasNext()) {
                        cVarJ0.J(i11, (String) it.next());
                        i11++;
                    }
                    cVarJ0.J(i10 + 1, str);
                    int iF = e.f(cVarJ0, "id");
                    int iF2 = e.f(cVarJ0, "type");
                    int iF3 = e.f(cVarJ0, "urlParamsHash");
                    int iF4 = e.f(cVarJ0, "expiration");
                    int iF5 = e.f(cVarJ0, "data");
                    int iF6 = e.f(cVarJ0, "dataSize");
                    int iF7 = e.f(cVarJ0, "customPath");
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ0.H0()) {
                        a aVar = new a();
                        String strY0 = cVarJ0.y0(iF);
                        l.g(strY0, "<set-?>");
                        aVar.f68159a = strY0;
                        String strY1 = cVarJ0.y0(iF2);
                        l.g(strY1, "<set-?>");
                        aVar.f68160b = strY1;
                        aVar.f68161c = (int) cVarJ0.n0(iF3);
                        if (cVarJ0.N(iF4)) {
                            aVar.f68162d = null;
                        } else {
                            aVar.f68162d = Long.valueOf(cVarJ0.n0(iF4));
                        }
                        if (cVarJ0.N(iF5)) {
                            aVar.f68163e = null;
                        } else {
                            aVar.f68163e = cVarJ0.y0(iF5);
                        }
                        if (cVarJ0.N(iF6)) {
                            aVar.f68164f = null;
                        } else {
                            aVar.f68164f = Integer.valueOf((int) cVarJ0.n0(iF6));
                        }
                        if (cVarJ0.N(iF7)) {
                            aVar.f68165g = null;
                        } else {
                            aVar.f68165g = cVarJ0.y0(iF7);
                        }
                        arrayList.add(aVar);
                    }
                    return arrayList;
                } finally {
                    cVarJ0.close();
                }
            }
        });
    }

    @Override // p319p9.c
    public final p319p9.a e(final int i10, final String id2, final String type) {
        l.g(id2, "id");
        l.g(type, "type");
        return (p319p9.a) p423ue.a.j(this.f68189a, true, false, new p308oi.l() { // from class: p9.e
            @Override // p308oi.l
            public final Object invoke(Object obj) throws Exception {
                String str = id2;
                String str2 = type;
                int i11 = i10;
                a _connection = (a) obj;
                l.g(_connection, "_connection");
                c cVarJ0 = _connection.J0("SELECT * FROM cached_entity WHERE id = ? AND type = ? AND urlParamsHash = ?");
                try {
                    cVarJ0.J(1, str);
                    cVarJ0.J(2, str2);
                    cVarJ0.y(3, i11);
                    int iF = Bi.e.f(cVarJ0, "id");
                    int iF2 = Bi.e.f(cVarJ0, "type");
                    int iF3 = Bi.e.f(cVarJ0, "urlParamsHash");
                    int iF4 = Bi.e.f(cVarJ0, "expiration");
                    int iF5 = Bi.e.f(cVarJ0, "data");
                    int iF6 = Bi.e.f(cVarJ0, "dataSize");
                    int iF7 = Bi.e.f(cVarJ0, "customPath");
                    a aVar = null;
                    if (cVarJ0.H0()) {
                        a aVar2 = new a();
                        String strY0 = cVarJ0.y0(iF);
                        l.g(strY0, "<set-?>");
                        aVar2.f68159a = strY0;
                        String strY1 = cVarJ0.y0(iF2);
                        l.g(strY1, "<set-?>");
                        aVar2.f68160b = strY1;
                        aVar2.f68161c = (int) cVarJ0.n0(iF3);
                        if (cVarJ0.N(iF4)) {
                            aVar2.f68162d = null;
                        } else {
                            aVar2.f68162d = Long.valueOf(cVarJ0.n0(iF4));
                        }
                        if (cVarJ0.N(iF5)) {
                            aVar2.f68163e = null;
                        } else {
                            aVar2.f68163e = cVarJ0.y0(iF5);
                        }
                        if (cVarJ0.N(iF6)) {
                            aVar2.f68164f = null;
                        } else {
                            aVar2.f68164f = Integer.valueOf((int) cVarJ0.n0(iF6));
                        }
                        if (cVarJ0.N(iF7)) {
                            aVar2.f68165g = null;
                        } else {
                            aVar2.f68165g = cVarJ0.y0(iF7);
                        }
                        aVar = aVar2;
                    }
                    return aVar;
                } finally {
                    cVarJ0.close();
                }
            }
        });
    }

    @Override // p319p9.c
    public final void f(List<p319p9.a> users) {
        l.g(users, "users");
        p423ue.a.j(this.f68189a, false, true, new X0(this, 5, users));
    }

    @Override // p319p9.c
    public final List<p319p9.a> g() {
        return (List) p423ue.a.j(this.f68189a, true, false, new f1(6));
    }

    @Override // p319p9.c
    public final p319p9.a h(final int i10, final String customPath) {
        l.g(customPath, "customPath");
        return (p319p9.a) p423ue.a.j(this.f68189a, true, false, new p308oi.l() { // from class: p9.d
            @Override // p308oi.l
            public final Object invoke(Object obj) throws Exception {
                String str = customPath;
                int i11 = i10;
                a _connection = (a) obj;
                l.g(_connection, "_connection");
                c cVarJ0 = _connection.J0("SELECT * FROM cached_entity WHERE customPath = ? AND urlParamsHash = ?");
                try {
                    cVarJ0.J(1, str);
                    cVarJ0.y(2, i11);
                    int iF = e.f(cVarJ0, "id");
                    int iF2 = e.f(cVarJ0, "type");
                    int iF3 = e.f(cVarJ0, "urlParamsHash");
                    int iF4 = e.f(cVarJ0, "expiration");
                    int iF5 = e.f(cVarJ0, "data");
                    int iF6 = e.f(cVarJ0, "dataSize");
                    int iF7 = e.f(cVarJ0, "customPath");
                    a aVar = null;
                    if (cVarJ0.H0()) {
                        a aVar2 = new a();
                        String strY0 = cVarJ0.y0(iF);
                        l.g(strY0, "<set-?>");
                        aVar2.f68159a = strY0;
                        String strY1 = cVarJ0.y0(iF2);
                        l.g(strY1, "<set-?>");
                        aVar2.f68160b = strY1;
                        aVar2.f68161c = (int) cVarJ0.n0(iF3);
                        if (cVarJ0.N(iF4)) {
                            aVar2.f68162d = null;
                        } else {
                            aVar2.f68162d = Long.valueOf(cVarJ0.n0(iF4));
                        }
                        if (cVarJ0.N(iF5)) {
                            aVar2.f68163e = null;
                        } else {
                            aVar2.f68163e = cVarJ0.y0(iF5);
                        }
                        if (cVarJ0.N(iF6)) {
                            aVar2.f68164f = null;
                        } else {
                            aVar2.f68164f = Integer.valueOf((int) cVarJ0.n0(iF6));
                        }
                        if (cVarJ0.N(iF7)) {
                            aVar2.f68165g = null;
                        } else {
                            aVar2.f68165g = cVarJ0.y0(iF7);
                        }
                        aVar = aVar2;
                    }
                    return aVar;
                } finally {
                    cVarJ0.close();
                }
            }
        });
    }
}
