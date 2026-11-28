package p954xd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.util.Map;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.InterfaceC21185c;
import p898ud.AbstractC23492g;
import p996zd.C25838t;

/* JADX INFO: renamed from: xd.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25098a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21185c.a f85633a;

    /* JADX INFO: renamed from: b */
    public final AbstractC23492g f85634b;

    /* JADX INFO: renamed from: c */
    public AbstractC21194l<Object> f85635c;

    /* JADX INFO: renamed from: d */
    public C25838t f85636d;

    public C25098a(InterfaceC21185c.a aVar, AbstractC23492g abstractC23492g, AbstractC21194l abstractC21194l) {
        this.f85634b = abstractC23492g;
        this.f85633a = aVar;
        this.f85635c = abstractC21194l;
        if (abstractC21194l instanceof C25838t) {
            this.f85636d = (C25838t) abstractC21194l;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m31191a(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws Exception {
        AbstractC23492g abstractC23492g = this.f85634b;
        Object objMo29753k1 = abstractC23492g.mo29753k1(obj);
        if (objMo29753k1 == null) {
            return;
        }
        if (objMo29753k1 instanceof Map) {
            C25838t c25838t = this.f85636d;
            if (c25838t != null) {
                c25838t.m32235s((Map) objMo29753k1, abstractC16302f, abstractC21205w);
                return;
            } else {
                this.f85635c.mo27947f(objMo29753k1, abstractC16302f, abstractC21205w);
                return;
            }
        }
        abstractC21205w.m27981u("Value returned by 'any-getter' " + abstractC23492g.getName() + "() not java.util.Map but " + objMo29753k1.getClass().getName());
        throw null;
    }
}
