package fk;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i0<ElementKlass, Element extends ElementKlass> extends AbstractC4973p<Element, Element[], ArrayList<Element>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p445vi.d<ElementKlass> f58322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4959c f58323c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(p445vi.d<ElementKlass> kClass, p044bk.c<Element> eSerializer) {
        super(eSerializer);
        kotlin.jvm.internal.l.g(kClass, "kClass");
        kotlin.jvm.internal.l.g(eSerializer, "eSerializer");
        this.f58322b = kClass;
        p088dk.e elementDesc = eSerializer.getDescriptor();
        kotlin.jvm.internal.l.g(elementDesc, "elementDesc");
        this.f58323c = new C4959c(elementDesc);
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
    public final Iterator c(Object obj) {
        Object[] objArr = (Object[]) obj;
        kotlin.jvm.internal.l.g(objArr, "<this>");
        return D1.c.s(objArr);
    }

    @Override // fk.AbstractC4955a
    public final int d(Object obj) {
        Object[] objArr = (Object[]) obj;
        kotlin.jvm.internal.l.g(objArr, "<this>");
        return objArr.length;
    }

    @Override // fk.AbstractC4955a
    public final Object g(Object obj) {
        kotlin.jvm.internal.l.g(null, "<this>");
        C5335f0.d(null);
        throw null;
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return this.f58323c;
    }

    @Override // fk.AbstractC4955a
    public final Object h(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        kotlin.jvm.internal.l.g(arrayList, "<this>");
        p445vi.d<ElementKlass> eClass = this.f58322b;
        kotlin.jvm.internal.l.g(eClass, "eClass");
        Object objNewInstance = Array.newInstance((Class<?>) p287ni.a.h(eClass), arrayList.size());
        kotlin.jvm.internal.l.e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        Object[] array = arrayList.toArray((Object[]) objNewInstance);
        kotlin.jvm.internal.l.f(array, "toArray(...)");
        return array;
    }

    @Override // fk.AbstractC4973p
    public final void i(Object obj, int i10, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        kotlin.jvm.internal.l.g(arrayList, "<this>");
        arrayList.add(i10, obj2);
    }
}
