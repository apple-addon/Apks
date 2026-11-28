package fk;

import dk.InterfaceC18177e;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;

/* JADX INFO: renamed from: fk.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18525N<E> extends AbstractC18569q<E, Set<? extends E>, LinkedHashSet<E>> {

    /* JADX INFO: renamed from: b */
    public final C18524M f59825b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18525N(InterfaceC10091c<E> eSerializer) {
        super(eSerializer);
        C19981l.m26525g(eSerializer, "eSerializer");
        InterfaceC18177e elementDesc = eSerializer.getDescriptor();
        C19981l.m26525g(elementDesc, "elementDesc");
        this.f59825b = new C18524M(elementDesc);
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: a */
    public final Object mo24709a() {
        return new LinkedHashSet();
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: b */
    public final int mo24710b(Object obj) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
        C19981l.m26525g(linkedHashSet, "<this>");
        return linkedHashSet.size();
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: g */
    public final Object mo24706g(Object obj) {
        C19981l.m26525g(null, "<this>");
        return new LinkedHashSet((Collection) null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return this.f59825b;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: h */
    public final Object mo24712h(Object obj) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
        C19981l.m26525g(linkedHashSet, "<this>");
        return linkedHashSet;
    }

    @Override // fk.AbstractC18567p
    /* JADX INFO: renamed from: i */
    public final void mo24716i(Object obj, int i10, Object obj2) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
        C19981l.m26525g(linkedHashSet, "<this>");
        linkedHashSet.add(obj2);
    }
}
