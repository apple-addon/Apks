package fk;

import java.util.Iterator;

/* JADX INFO: renamed from: fk.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4973p<Element, Collection, Builder> extends AbstractC4955a<Element, Collection, Builder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p044bk.c<Element> f58342a;

    public AbstractC4973p(p044bk.c cVar) {
        this.f58342a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fk.AbstractC4955a
    public void f(ek.a aVar, int i10, Object obj) {
        i(obj, i10, aVar.i0(getDescriptor(), i10, this.f58342a, null));
    }

    public abstract void i(Builder builder, int i10, Element element);

    @Override // p044bk.j
    public void serialize(ek.d encoder, Collection collection) {
        kotlin.jvm.internal.l.g(encoder, "encoder");
        int iD = d(collection);
        p088dk.e descriptor = getDescriptor();
        ek.b bVarT = encoder.t(descriptor);
        Iterator<Element> itC = c(collection);
        for (int i10 = 0; i10 < iD; i10++) {
            bVarT.v(getDescriptor(), i10, this.f58342a, itC.next());
        }
        bVarT.c(descriptor);
    }
}
