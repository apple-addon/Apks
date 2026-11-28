package fk;

import dk.InterfaceC18177e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;

/* JADX INFO: renamed from: fk.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18545e<E> extends AbstractC18569q<E, List<? extends E>, ArrayList<E>> {

    /* JADX INFO: renamed from: b */
    public final C18543d f59860b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18545e(InterfaceC10091c<E> element) {
        super(element);
        C19981l.m26525g(element, "element");
        this.f59860b = new C18543d(element.getDescriptor());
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
    /* JADX INFO: renamed from: g */
    public final Object mo24706g(Object obj) {
        C19981l.m26525g(null, "<this>");
        return new ArrayList((Collection) null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return this.f59860b;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: h */
    public final Object mo24712h(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        C19981l.m26525g(arrayList, "<this>");
        return arrayList;
    }

    @Override // fk.AbstractC18567p
    /* JADX INFO: renamed from: i */
    public final void mo24716i(Object obj, int i10, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        C19981l.m26525g(arrayList, "<this>");
        arrayList.add(i10, obj2);
    }
}
