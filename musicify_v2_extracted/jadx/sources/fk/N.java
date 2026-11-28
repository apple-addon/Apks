package fk;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N<E> extends AbstractC4974q<E, Set<? extends E>, LinkedHashSet<E>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M f58275b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(p044bk.c<E> eSerializer) {
        super(eSerializer);
        kotlin.jvm.internal.l.g(eSerializer, "eSerializer");
        p088dk.e elementDesc = eSerializer.getDescriptor();
        kotlin.jvm.internal.l.g(elementDesc, "elementDesc");
        this.f58275b = new M(elementDesc);
    }

    @Override // fk.AbstractC4955a
    public final Object a() {
        return new LinkedHashSet();
    }

    @Override // fk.AbstractC4955a
    public final int b(Object obj) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
        kotlin.jvm.internal.l.g(linkedHashSet, "<this>");
        return linkedHashSet.size();
    }

    @Override // fk.AbstractC4955a
    public final Object g(Object obj) {
        kotlin.jvm.internal.l.g(null, "<this>");
        return new LinkedHashSet((Collection) null);
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return this.f58275b;
    }

    @Override // fk.AbstractC4955a
    public final Object h(Object obj) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
        kotlin.jvm.internal.l.g(linkedHashSet, "<this>");
        return linkedHashSet;
    }

    @Override // fk.AbstractC4973p
    public final void i(Object obj, int i10, Object obj2) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
        kotlin.jvm.internal.l.g(linkedHashSet, "<this>");
        linkedHashSet.add(obj2);
    }
}
