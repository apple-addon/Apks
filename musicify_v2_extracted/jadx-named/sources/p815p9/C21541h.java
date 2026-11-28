package p815p9;

import androidx.room.AbstractC9487f;
import androidx.room.AbstractC9504w;
import com.apple.android.music.collection.mediaapi.fragment.C10984h0;
import com.apple.android.music.common.fragment.C11890h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0414e;
import p067D1.C0747b;
import p170I.C2060J0;
import p212K.C3009f1;
import p293O.C4189X0;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p899ue.C23512a;

/* JADX INFO: renamed from: p9.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21541h implements InterfaceC21536c {

    /* JADX INFO: renamed from: a */
    public final AbstractC9504w f69876a;

    /* JADX INFO: renamed from: b */
    public final a f69877b = new a();

    /* JADX INFO: renamed from: p9.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9487f<C21534a> {
        @Override // androidx.room.AbstractC9487f
        public final void bind(InterfaceC21052c statement, C21534a c21534a) {
            C21534a entity = c21534a;
            C19981l.m26525g(statement, "statement");
            C19981l.m26525g(entity, "entity");
            String str = entity.f69846a;
            if (str == null) {
                C19981l.m26531m("id");
                throw null;
            }
            statement.mo13840J(1, str);
            statement.mo13840J(2, entity.m28225a());
            statement.mo13848y(3, entity.f69848c);
            Long l = entity.f69849d;
            if (l == null) {
                statement.mo13838B(4);
            } else {
                statement.mo13848y(4, l.longValue());
            }
            String str2 = entity.f69850e;
            if (str2 == null) {
                statement.mo13838B(5);
            } else {
                statement.mo13840J(5, str2);
            }
            Integer num = entity.f69851f;
            if (num == null) {
                statement.mo13838B(6);
            } else {
                statement.mo13848y(6, num.intValue());
            }
            String str3 = entity.f69852g;
            if (str3 == null) {
                statement.mo13838B(7);
            } else {
                statement.mo13840J(7, str3);
            }
        }

        @Override // androidx.room.AbstractC9487f
        public final String createQuery() {
            return "INSERT OR REPLACE INTO `cached_entity` (`id`,`type`,`urlParamsHash`,`expiration`,`data`,`dataSize`,`customPath`) VALUES (?,?,?,?,?,?,?)";
        }
    }

    public C21541h(AbstractC9504w abstractC9504w) {
        this.f69876a = abstractC9504w;
    }

    @Override // p815p9.InterfaceC21536c
    /* JADX INFO: renamed from: a */
    public final void mo28226a(C21534a entity) {
        C19981l.m26525g(entity, "entity");
        C23512a.m29830j(this.f69876a, false, true, new C11890h(this, 2, entity));
    }

    @Override // p815p9.InterfaceC21536c
    /* JADX INFO: renamed from: b */
    public final Long mo28227b() {
        return (Long) C23512a.m29830j(this.f69876a, true, false, new C10984h0(4));
    }

    @Override // p815p9.InterfaceC21536c
    /* JADX INFO: renamed from: c */
    public final void mo28228c(final String type, final List ids) {
        C19981l.m26525g(ids, "ids");
        C19981l.m26525g(type, "type");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DELETE FROM cached_entity WHERE id IN (");
        final int size = ids.size();
        C0747b.m1360c(size, sb2);
        sb2.append(") AND type = ");
        sb2.append("?");
        final String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        C23512a.m29830j(this.f69876a, false, true, new InterfaceC21233l() { // from class: p9.f
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) throws Exception {
                List list = ids;
                int i10 = size;
                String str = type;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0(string);
                try {
                    Iterator it = list.iterator();
                    int i11 = 1;
                    while (it.hasNext()) {
                        interfaceC21052cMo24558J0.mo13840J(i11, (String) it.next());
                        i11++;
                    }
                    interfaceC21052cMo24558J0.mo13840J(i10 + 1, str);
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Unit.f64582a;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            }
        });
    }

    @Override // p815p9.InterfaceC21536c
    public final void clear() {
        C23512a.m29830j(this.f69876a, false, true, new C2060J0(9));
    }

    @Override // p815p9.InterfaceC21536c
    /* JADX INFO: renamed from: d */
    public final List mo28229d(final String type, final List ids) {
        C19981l.m26525g(ids, "ids");
        C19981l.m26525g(type, "type");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT * FROM cached_entity WHERE id IN (");
        final int size = ids.size();
        C0747b.m1360c(size, sb2);
        sb2.append(") AND type = ");
        sb2.append("?");
        final String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return (List) C23512a.m29830j(this.f69876a, true, false, new InterfaceC21233l() { // from class: p9.g
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) throws Exception {
                List list = ids;
                int i10 = size;
                String str = type;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0(string);
                try {
                    Iterator it = list.iterator();
                    int i11 = 1;
                    while (it.hasNext()) {
                        interfaceC21052cMo24558J0.mo13840J(i11, (String) it.next());
                        i11++;
                    }
                    interfaceC21052cMo24558J0.mo13840J(i10 + 1, str);
                    int iM737f = C0414e.m737f(interfaceC21052cMo24558J0, "id");
                    int iM737f2 = C0414e.m737f(interfaceC21052cMo24558J0, "type");
                    int iM737f3 = C0414e.m737f(interfaceC21052cMo24558J0, "urlParamsHash");
                    int iM737f4 = C0414e.m737f(interfaceC21052cMo24558J0, "expiration");
                    int iM737f5 = C0414e.m737f(interfaceC21052cMo24558J0, "data");
                    int iM737f6 = C0414e.m737f(interfaceC21052cMo24558J0, "dataSize");
                    int iM737f7 = C0414e.m737f(interfaceC21052cMo24558J0, "customPath");
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC21052cMo24558J0.mo13839H0()) {
                        C21534a c21534a = new C21534a();
                        String strMo13849y0 = interfaceC21052cMo24558J0.mo13849y0(iM737f);
                        C19981l.m26525g(strMo13849y0, "<set-?>");
                        c21534a.f69846a = strMo13849y0;
                        String strMo13849y1 = interfaceC21052cMo24558J0.mo13849y0(iM737f2);
                        C19981l.m26525g(strMo13849y1, "<set-?>");
                        c21534a.f69847b = strMo13849y1;
                        c21534a.f69848c = (int) interfaceC21052cMo24558J0.mo13845n0(iM737f3);
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f4)) {
                            c21534a.f69849d = null;
                        } else {
                            c21534a.f69849d = Long.valueOf(interfaceC21052cMo24558J0.mo13845n0(iM737f4));
                        }
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f5)) {
                            c21534a.f69850e = null;
                        } else {
                            c21534a.f69850e = interfaceC21052cMo24558J0.mo13849y0(iM737f5);
                        }
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f6)) {
                            c21534a.f69851f = null;
                        } else {
                            c21534a.f69851f = Integer.valueOf((int) interfaceC21052cMo24558J0.mo13845n0(iM737f6));
                        }
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f7)) {
                            c21534a.f69852g = null;
                        } else {
                            c21534a.f69852g = interfaceC21052cMo24558J0.mo13849y0(iM737f7);
                        }
                        arrayList.add(c21534a);
                    }
                    return arrayList;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            }
        });
    }

    @Override // p815p9.InterfaceC21536c
    /* JADX INFO: renamed from: e */
    public final C21534a mo28230e(final int i10, final String id2, final String type) {
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(type, "type");
        return (C21534a) C23512a.m29830j(this.f69876a, true, false, new InterfaceC21233l() { // from class: p9.e
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) throws Exception {
                String str = id2;
                String str2 = type;
                int i11 = i10;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT * FROM cached_entity WHERE id = ? AND type = ? AND urlParamsHash = ?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    interfaceC21052cMo24558J0.mo13840J(2, str2);
                    interfaceC21052cMo24558J0.mo13848y(3, i11);
                    int iM737f = C0414e.m737f(interfaceC21052cMo24558J0, "id");
                    int iM737f2 = C0414e.m737f(interfaceC21052cMo24558J0, "type");
                    int iM737f3 = C0414e.m737f(interfaceC21052cMo24558J0, "urlParamsHash");
                    int iM737f4 = C0414e.m737f(interfaceC21052cMo24558J0, "expiration");
                    int iM737f5 = C0414e.m737f(interfaceC21052cMo24558J0, "data");
                    int iM737f6 = C0414e.m737f(interfaceC21052cMo24558J0, "dataSize");
                    int iM737f7 = C0414e.m737f(interfaceC21052cMo24558J0, "customPath");
                    C21534a c21534a = null;
                    if (interfaceC21052cMo24558J0.mo13839H0()) {
                        C21534a c21534a2 = new C21534a();
                        String strMo13849y0 = interfaceC21052cMo24558J0.mo13849y0(iM737f);
                        C19981l.m26525g(strMo13849y0, "<set-?>");
                        c21534a2.f69846a = strMo13849y0;
                        String strMo13849y1 = interfaceC21052cMo24558J0.mo13849y0(iM737f2);
                        C19981l.m26525g(strMo13849y1, "<set-?>");
                        c21534a2.f69847b = strMo13849y1;
                        c21534a2.f69848c = (int) interfaceC21052cMo24558J0.mo13845n0(iM737f3);
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f4)) {
                            c21534a2.f69849d = null;
                        } else {
                            c21534a2.f69849d = Long.valueOf(interfaceC21052cMo24558J0.mo13845n0(iM737f4));
                        }
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f5)) {
                            c21534a2.f69850e = null;
                        } else {
                            c21534a2.f69850e = interfaceC21052cMo24558J0.mo13849y0(iM737f5);
                        }
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f6)) {
                            c21534a2.f69851f = null;
                        } else {
                            c21534a2.f69851f = Integer.valueOf((int) interfaceC21052cMo24558J0.mo13845n0(iM737f6));
                        }
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f7)) {
                            c21534a2.f69852g = null;
                        } else {
                            c21534a2.f69852g = interfaceC21052cMo24558J0.mo13849y0(iM737f7);
                        }
                        c21534a = c21534a2;
                    }
                    return c21534a;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            }
        });
    }

    @Override // p815p9.InterfaceC21536c
    /* JADX INFO: renamed from: f */
    public final void mo28231f(List<C21534a> users) {
        C19981l.m26525g(users, "users");
        C23512a.m29830j(this.f69876a, false, true, new C4189X0(this, 5, users));
    }

    @Override // p815p9.InterfaceC21536c
    /* JADX INFO: renamed from: g */
    public final List<C21534a> mo28232g() {
        return (List) C23512a.m29830j(this.f69876a, true, false, new C3009f1(6));
    }

    @Override // p815p9.InterfaceC21536c
    /* JADX INFO: renamed from: h */
    public final C21534a mo28233h(final int i10, final String customPath) {
        C19981l.m26525g(customPath, "customPath");
        return (C21534a) C23512a.m29830j(this.f69876a, true, false, new InterfaceC21233l() { // from class: p9.d
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) throws Exception {
                String str = customPath;
                int i11 = i10;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT * FROM cached_entity WHERE customPath = ? AND urlParamsHash = ?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    interfaceC21052cMo24558J0.mo13848y(2, i11);
                    int iM737f = C0414e.m737f(interfaceC21052cMo24558J0, "id");
                    int iM737f2 = C0414e.m737f(interfaceC21052cMo24558J0, "type");
                    int iM737f3 = C0414e.m737f(interfaceC21052cMo24558J0, "urlParamsHash");
                    int iM737f4 = C0414e.m737f(interfaceC21052cMo24558J0, "expiration");
                    int iM737f5 = C0414e.m737f(interfaceC21052cMo24558J0, "data");
                    int iM737f6 = C0414e.m737f(interfaceC21052cMo24558J0, "dataSize");
                    int iM737f7 = C0414e.m737f(interfaceC21052cMo24558J0, "customPath");
                    C21534a c21534a = null;
                    if (interfaceC21052cMo24558J0.mo13839H0()) {
                        C21534a c21534a2 = new C21534a();
                        String strMo13849y0 = interfaceC21052cMo24558J0.mo13849y0(iM737f);
                        C19981l.m26525g(strMo13849y0, "<set-?>");
                        c21534a2.f69846a = strMo13849y0;
                        String strMo13849y1 = interfaceC21052cMo24558J0.mo13849y0(iM737f2);
                        C19981l.m26525g(strMo13849y1, "<set-?>");
                        c21534a2.f69847b = strMo13849y1;
                        c21534a2.f69848c = (int) interfaceC21052cMo24558J0.mo13845n0(iM737f3);
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f4)) {
                            c21534a2.f69849d = null;
                        } else {
                            c21534a2.f69849d = Long.valueOf(interfaceC21052cMo24558J0.mo13845n0(iM737f4));
                        }
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f5)) {
                            c21534a2.f69850e = null;
                        } else {
                            c21534a2.f69850e = interfaceC21052cMo24558J0.mo13849y0(iM737f5);
                        }
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f6)) {
                            c21534a2.f69851f = null;
                        } else {
                            c21534a2.f69851f = Integer.valueOf((int) interfaceC21052cMo24558J0.mo13845n0(iM737f6));
                        }
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f7)) {
                            c21534a2.f69852g = null;
                        } else {
                            c21534a2.f69852g = interfaceC21052cMo24558J0.mo13849y0(iM737f7);
                        }
                        c21534a = c21534a2;
                    }
                    return c21534a;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            }
        });
    }
}
