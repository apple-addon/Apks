package p422ud;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import p164hd.InterfaceC5015i;
import p303od.a;
import p303od.b;
import p303od.g;
import p303od.u;
import p342qd.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Class<?>[] f76798j = new Class[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f76799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f<?> f76800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f76801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C6303a f76802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Class<?>[] f76803f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f76804g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<p> f76805h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v f76806i;

    public n(w wVar) {
        super(wVar.f76837d);
        this.f76799b = wVar;
        u uVar = wVar.f76834a;
        this.f76800c = uVar;
        this.f76801d = uVar.c();
        C6303a c6303a = wVar.f76838e;
        this.f76802e = c6303a;
        a aVar = wVar.f76840g;
        v vVarR = aVar.r(c6303a);
        this.f76806i = vVarR != null ? aVar.s(c6303a, vVarR) : vVarR;
    }

    public static n d(f<?> fVar, g gVar, C6303a c6303a) {
        List list = Collections.EMPTY_LIST;
        return new n(fVar, gVar, c6303a);
    }

    public final List<p> a() {
        if (this.f76805h == null) {
            w wVar = this.f76799b;
            if (!wVar.f76843j) {
                wVar.f();
            }
            this.f76805h = new ArrayList(wVar.f76844k.values());
        }
        return this.f76805h;
    }

    public final InterfaceC5015i.d b() {
        InterfaceC5015i.d dVarH;
        C6303a c6303a = this.f76802e;
        a aVar = this.f76801d;
        if (aVar == null || (dVarH = aVar.h(c6303a)) == null) {
            dVarH = null;
        }
        InterfaceC5015i.d dVarD = this.f76800c.d(c6303a.f76737c);
        if (dVarD != null) {
            return dVarH == null ? dVarD : dVarH.d(dVarD);
        }
        return dVarH;
    }

    public final g c() {
        w wVar = this.f76799b;
        if (wVar != null) {
            if (!wVar.f76843j) {
                wVar.f();
            }
            LinkedList<g> linkedList = wVar.f76848p;
            if (linkedList != null) {
                if (linkedList.size() <= 1) {
                    return wVar.f76848p.get(0);
                }
                wVar.g("Multiple 'as-value' properties defined (%s vs %s)", wVar.f76848p.get(0), wVar.f76848p.get(1));
                throw null;
            }
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(f fVar, g gVar, C6303a c6303a) {
        super(gVar);
        List<p> list = Collections.EMPTY_LIST;
        this.f76799b = null;
        this.f76800c = fVar;
        if (fVar == null) {
            this.f76801d = null;
        } else {
            this.f76801d = fVar.c();
        }
        this.f76802e = c6303a;
        this.f76805h = list;
    }
}
