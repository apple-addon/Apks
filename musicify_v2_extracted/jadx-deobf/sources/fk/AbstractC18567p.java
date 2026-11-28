package fk;

import dk.InterfaceC18177e;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18567p<Element, Collection, Builder> extends AbstractC18537a<Element, Collection, Builder> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10091c<Element> f59893a;

    public AbstractC18567p(InterfaceC10091c interfaceC10091c) {
        this.f59893a = interfaceC10091c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: f */
    public void mo24705f(InterfaceC18338a interfaceC18338a, int i10, Object obj) {
        mo24716i(obj, i10, interfaceC18338a.mo1946i0(getDescriptor(), i10, this.f59893a, null));
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo24716i(Builder builder, int i10, Element element);

    @Override // p569bk.InterfaceC10098j
    public void serialize(InterfaceC18341d encoder, Collection collection) {
        C19981l.m26525g(encoder, "encoder");
        int iMo24704d = mo24704d(collection);
        InterfaceC18177e descriptor = getDescriptor();
        InterfaceC18339b interfaceC18339bM24456t = encoder.m24456t(descriptor);
        Iterator<Element> itMo24711c = mo24711c(collection);
        for (int i10 = 0; i10 < iMo24704d; i10++) {
            interfaceC18339bM24456t.mo3458v(getDescriptor(), i10, this.f59893a, itMo24711c.next());
        }
        interfaceC18339bM24456t.mo3436c(descriptor);
    }
}
