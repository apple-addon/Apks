package fk;

import dk.InterfaceC18177e;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import ni.C20883a;
import p067D1.C0748c;
import p569bk.InterfaceC10091c;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: fk.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18554i0<ElementKlass, Element extends ElementKlass> extends AbstractC18567p<Element, Element[], ArrayList<Element>> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC23815d<ElementKlass> f59873b;

    /* JADX INFO: renamed from: c */
    public final C18541c f59874c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18554i0(InterfaceC23815d<ElementKlass> kClass, InterfaceC10091c<Element> eSerializer) {
        super(eSerializer);
        C19981l.m26525g(kClass, "kClass");
        C19981l.m26525g(eSerializer, "eSerializer");
        this.f59873b = kClass;
        InterfaceC18177e elementDesc = eSerializer.getDescriptor();
        C19981l.m26525g(elementDesc, "elementDesc");
        this.f59874c = new C18541c(elementDesc);
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: a */
    public final Object mo24709a() {
        return new ArrayList();
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: b */
    public final int mo24710b(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        C19981l.m26525g(arrayList, "<this>");
        return arrayList.size();
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: c */
    public final Iterator mo24711c(Object obj) {
        Object[] objArr = (Object[]) obj;
        C19981l.m26525g(objArr, "<this>");
        return C0748c.m1378s(objArr);
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: d */
    public final int mo24704d(Object obj) {
        Object[] objArr = (Object[]) obj;
        C19981l.m26525g(objArr, "<this>");
        return objArr.length;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: g */
    public final Object mo24706g(Object obj) {
        C19981l.m26525g(null, "<this>");
        C20236f0.m26722d(null);
        throw null;
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return this.f59874c;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: h */
    public final Object mo24712h(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        C19981l.m26525g(arrayList, "<this>");
        InterfaceC23815d<ElementKlass> eClass = this.f59873b;
        C19981l.m26525g(eClass, "eClass");
        Object objNewInstance = Array.newInstance((Class<?>) C20883a.m27451h(eClass), arrayList.size());
        C19981l.m26523e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        Object[] array = arrayList.toArray((Object[]) objNewInstance);
        C19981l.m26524f(array, "toArray(...)");
        return array;
    }

    @Override // fk.AbstractC18567p
    /* JADX INFO: renamed from: i */
    public final void mo24716i(Object obj, int i10, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        C19981l.m26525g(arrayList, "<this>");
        arrayList.add(i10, obj2);
    }
}
