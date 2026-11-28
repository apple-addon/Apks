package fk;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: fk.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4962e<E> extends AbstractC4974q<E, List<? extends E>, ArrayList<E>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4961d f58309b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4962e(p044bk.c<E> element) {
        super(element);
        kotlin.jvm.internal.l.g(element, "element");
        this.f58309b = new C4961d(element.getDescriptor());
    }

    @Override // fk.AbstractC4955a
    public final Object a() {
        return new ArrayList();
    }

    @Override // fk.AbstractC4955a
    public final int b(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        kotlin.jvm.internal.l.g(arrayList, "<this>");
        return arrayList.size();
    }

    @Override // fk.AbstractC4955a
    public final Object g(Object obj) {
        kotlin.jvm.internal.l.g(null, "<this>");
        return new ArrayList((Collection) null);
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return this.f58309b;
    }

    @Override // fk.AbstractC4955a
    public final Object h(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        kotlin.jvm.internal.l.g(arrayList, "<this>");
        return arrayList;
    }

    @Override // fk.AbstractC4973p
    public final void i(Object obj, int i10, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        kotlin.jvm.internal.l.g(arrayList, "<this>");
        arrayList.add(i10, obj2);
    }
}
