package p478xd;

import java.lang.reflect.Member;
import java.util.Collections;
import java.util.List;
import p303od.u;
import p422ud.g;
import p422ud.n;
import p498yd.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c[] f83802i = new c[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f83803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u f83804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<c> f83805c = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c[] f83806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f83807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f83808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f83809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f83810h;

    public e(n nVar) {
        this.f83803a = nVar;
    }

    public final d a() {
        c[] cVarArr;
        List<c> list = this.f83805c;
        if (list == null || list.isEmpty()) {
            if (this.f83807e == null && this.f83810h == null) {
                return null;
            }
            cVarArr = f83802i;
        } else {
            List<c> list2 = this.f83805c;
            cVarArr = (c[]) list2.toArray(new c[list2.size()]);
            if (this.f83804b.g(p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                for (c cVar : cVarArr) {
                    u uVar = this.f83804b;
                    cVar.getClass();
                    boolean zG = uVar.g(p303od.n.OVERRIDE_PUBLIC_ACCESS_MODIFIERS);
                    Member memberJ1 = cVar.f83797h.j1();
                    if (memberJ1 != null) {
                        Bd.g.c(memberJ1, zG);
                    }
                }
            }
        }
        c[] cVarArr2 = this.f83806d;
        if (cVarArr2 != null && cVarArr2.length != this.f83805c.size()) {
            throw new IllegalStateException(String.format("Mismatch between `properties` size (%d), `filteredProperties` (%s): should have as many (or `null` for latter)", Integer.valueOf(this.f83805c.size()), Integer.valueOf(this.f83806d.length)));
        }
        a aVar = this.f83807e;
        if (aVar != null) {
            boolean zG2 = this.f83804b.g(p303od.n.OVERRIDE_PUBLIC_ACCESS_MODIFIERS);
            Member memberJ2 = aVar.f83779b.j1();
            if (memberJ2 != null) {
                Bd.g.c(memberJ2, zG2);
            }
        }
        if (this.f83809g != null && this.f83804b.g(p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
            g gVar = this.f83809g;
            boolean zG3 = this.f83804b.g(p303od.n.OVERRIDE_PUBLIC_ACCESS_MODIFIERS);
            Member memberJ3 = gVar.j1();
            if (memberJ3 != null) {
                Bd.g.c(memberJ3, zG3);
            }
        }
        return new d(this.f83803a.f67365a, this, cVarArr, this.f83806d);
    }
}
