package p478xd;

import com.fasterxml.jackson.core.f;
import java.util.Map;
import p303od.c;
import p303od.l;
import p303od.w;
import p422ud.g;
import p518zd.C7078t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f83778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f83779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l<Object> f83780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C7078t f83781d;

    public a(c.a aVar, g gVar, l lVar) {
        this.f83779b = gVar;
        this.f83778a = aVar;
        this.f83780c = lVar;
        if (lVar instanceof C7078t) {
            this.f83781d = (C7078t) lVar;
        }
    }

    public final void a(Object obj, f fVar, w wVar) throws Exception {
        g gVar = this.f83779b;
        Object objK1 = gVar.k1(obj);
        if (objK1 == null) {
            return;
        }
        if (objK1 instanceof Map) {
            C7078t c7078t = this.f83781d;
            if (c7078t != null) {
                c7078t.s((Map) objK1, fVar, wVar);
                return;
            } else {
                this.f83780c.f(objK1, fVar, wVar);
                return;
            }
        }
        wVar.u("Value returned by 'any-getter' " + gVar.getName() + "() not java.util.Map but " + objK1.getClass().getName());
        throw null;
    }
}
