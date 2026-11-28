package p044bk;

import K.K0;
import ek.a;
import fk.AbstractC4957b;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.l;
import p020ai.m;
import p042bi.G;
import p042bi.H;
import p042bi.n;
import p042bi.x;
import p088dk.e;
import p242la.C5335f0;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g<T> extends AbstractC4957b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<T> f36350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<? extends Annotation> f36351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f36352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<d<? extends T>, c<? extends T>> f36353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f36354e;

    public g() {
        throw null;
    }

    public g(d baseClass, d[] dVarArr, c[] cVarArr, Annotation[] annotationArr) {
        l.g(baseClass, "baseClass");
        this.f36350a = baseClass;
        this.f36351b = x.f36258a;
        this.f36352c = p020ai.l.a(m.PUBLICATION, new K0(this, 2));
        if (dVarArr.length != cVarArr.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + baseClass.i() + " should be marked @Serializable");
        }
        Map<d<? extends T>, c<? extends T>> mapY = H.y(n.s0(dVarArr, cVarArr));
        this.f36353d = mapY;
        Set<Map.Entry<d<? extends T>, c<? extends T>>> setEntrySet = mapY.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String strH = ((c) entry.getValue()).getDescriptor().h();
            Object obj = linkedHashMap.get(strH);
            if (obj == null) {
                linkedHashMap.containsKey(strH);
            }
            Map.Entry entry2 = (Map.Entry) obj;
            if (entry2 != null) {
                throw new IllegalStateException(("Multiple sealed subclasses of '" + this.f36350a + "' have the same serial name '" + strH + "': '" + entry2.getKey() + "', '" + entry.getKey() + '\'').toString());
            }
            linkedHashMap.put(strH, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(G.n(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (c) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.f36354e = linkedHashMap2;
        this.f36351b = C5335f0.d(annotationArr);
    }

    @Override // fk.AbstractC4957b
    public final b<T> a(a aVar, String str) {
        c cVar = (c) this.f36354e.get(str);
        return cVar != null ? cVar : aVar.a().R0(str, c());
    }

    @Override // fk.AbstractC4957b
    public final j<T> b(ek.d encoder, T value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        c<? extends T> cVarB = this.f36353d.get(kotlin.jvm.internal.G.f62970a.b(value.getClass()));
        if (cVarB == null) {
            cVarB = super.b(encoder, value);
        }
        if (cVarB != null) {
            return cVarB;
        }
        return null;
    }

    @Override // fk.AbstractC4957b
    public final d<T> c() {
        return this.f36350a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return (e) this.f36352c.getValue();
    }
}
