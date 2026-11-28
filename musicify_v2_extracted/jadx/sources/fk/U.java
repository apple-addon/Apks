package fk;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class U<Key, Value, Collection, Builder extends Map<Key, Value>> extends AbstractC4955a<Map.Entry<? extends Key, ? extends Value>, Collection, Builder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p044bk.c<Key> f58285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p044bk.c<Value> f58286b;

    public U(p044bk.c cVar, p044bk.c cVar2) {
        this.f58285a = cVar;
        this.f58286b = cVar2;
    }

    @Override // fk.AbstractC4955a
    public final void f(ek.a aVar, int i10, Object obj) {
        Map builder = (Map) obj;
        kotlin.jvm.internal.l.g(builder, "builder");
        Object objI0 = aVar.i0(getDescriptor(), i10, this.f58285a, null);
        int iV0 = aVar.v0(getDescriptor());
        if (iV0 != i10 + 1) {
            throw new IllegalArgumentException(J3.r.d(i10, iV0, "Value must follow key in a map, index for key: ", ", returned index for value: ").toString());
        }
        boolean zContainsKey = builder.containsKey(objI0);
        p044bk.c<Value> cVar = this.f58286b;
        builder.put(objI0, (!zContainsKey || (cVar.getDescriptor().getKind() instanceof p088dk.d)) ? aVar.i0(getDescriptor(), iV0, cVar, null) : aVar.i0(getDescriptor(), iV0, cVar, p042bi.H.q(objI0, builder)));
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Collection collection) {
        kotlin.jvm.internal.l.g(encoder, "encoder");
        d(collection);
        p088dk.e descriptor = getDescriptor();
        ek.b bVarT = encoder.t(descriptor);
        Iterator<Map.Entry<? extends Key, ? extends Value>> itC = c(collection);
        int i10 = 0;
        while (itC.hasNext()) {
            Map.Entry<? extends Key, ? extends Value> next = itC.next();
            Key key = next.getKey();
            Value value = next.getValue();
            int i11 = i10 + 1;
            bVarT.v(getDescriptor(), i10, this.f58285a, key);
            i10 += 2;
            bVarT.v(getDescriptor(), i11, this.f58286b, value);
        }
        bVarT.c(descriptor);
    }
}
