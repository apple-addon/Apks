package fk;

import dk.InterfaceC18177e;
import fk.AbstractC18544d0;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18548f0<Element, Array, Builder extends AbstractC18544d0<Array>> extends AbstractC18567p<Element, Array, Builder> {

    /* JADX INFO: renamed from: b */
    public final C18546e0 f59864b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC18548f0(InterfaceC10091c<Element> primitiveSerializer) {
        super(primitiveSerializer);
        C19981l.m26525g(primitiveSerializer, "primitiveSerializer");
        this.f59864b = new C18546e0(primitiveSerializer.getDescriptor());
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: a */
    public final Object mo24709a() {
        return mo24706g(mo24707j());
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: b */
    public final int mo24710b(Object obj) {
        AbstractC18544d0 abstractC18544d0 = (AbstractC18544d0) obj;
        C19981l.m26525g(abstractC18544d0, "<this>");
        return abstractC18544d0.mo24715d();
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: c */
    public final Iterator<Element> mo24711c(Array array) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // fk.AbstractC18537a, p569bk.InterfaceC10090b
    public final Array deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        return (Array) m24717e(decoder);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return this.f59864b;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: h */
    public final Object mo24712h(Object obj) {
        AbstractC18544d0 abstractC18544d0 = (AbstractC18544d0) obj;
        C19981l.m26525g(abstractC18544d0, "<this>");
        return abstractC18544d0.mo24713a();
    }

    @Override // fk.AbstractC18567p
    /* JADX INFO: renamed from: i */
    public final void mo24716i(Object obj, int i10, Object obj2) {
        C19981l.m26525g((AbstractC18544d0) obj, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    /* JADX INFO: renamed from: j */
    public abstract Array mo24707j();

    /* JADX INFO: renamed from: k */
    public abstract void mo24708k(InterfaceC18339b interfaceC18339b, Array array, int i10);

    @Override // fk.AbstractC18567p, p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Array array) {
        C19981l.m26525g(encoder, "encoder");
        int iMo24704d = mo24704d(array);
        C18546e0 c18546e0 = this.f59864b;
        InterfaceC18339b interfaceC18339bM24456t = encoder.m24456t(c18546e0);
        mo24708k(interfaceC18339bM24456t, array, iMo24704d);
        interfaceC18339bM24456t.mo3436c(c18546e0);
    }
}
