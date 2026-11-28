package fk;

import bi.C10056H;
import dk.AbstractC18176d;
import dk.InterfaceC18177e;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p195J3.C2521r;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18531U<Key, Value, Collection, Builder extends Map<Key, Value>> extends AbstractC18537a<Map.Entry<? extends Key, ? extends Value>, Collection, Builder> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10091c<Key> f59835a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC10091c<Value> f59836b;

    public AbstractC18531U(InterfaceC10091c interfaceC10091c, InterfaceC10091c interfaceC10091c2) {
        this.f59835a = interfaceC10091c;
        this.f59836b = interfaceC10091c2;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: f */
    public final void mo24705f(InterfaceC18338a interfaceC18338a, int i10, Object obj) {
        Map builder = (Map) obj;
        C19981l.m26525g(builder, "builder");
        Object objMo1946i0 = interfaceC18338a.mo1946i0(getDescriptor(), i10, this.f59835a, null);
        int iMo24451v0 = interfaceC18338a.mo24451v0(getDescriptor());
        if (iMo24451v0 != i10 + 1) {
            throw new IllegalArgumentException(C2521r.m4025d(i10, iMo24451v0, "Value must follow key in a map, index for key: ", ", returned index for value: ").toString());
        }
        boolean zContainsKey = builder.containsKey(objMo1946i0);
        InterfaceC10091c<Value> interfaceC10091c = this.f59836b;
        builder.put(objMo1946i0, (!zContainsKey || (interfaceC10091c.getDescriptor().getKind() instanceof AbstractC18176d)) ? interfaceC18338a.mo1946i0(getDescriptor(), iMo24451v0, interfaceC10091c, null) : interfaceC18338a.mo1946i0(getDescriptor(), iMo24451v0, interfaceC10091c, C10056H.m14322q(objMo1946i0, builder)));
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Collection collection) {
        C19981l.m26525g(encoder, "encoder");
        mo24704d(collection);
        InterfaceC18177e descriptor = getDescriptor();
        InterfaceC18339b interfaceC18339bM24456t = encoder.m24456t(descriptor);
        Iterator<Map.Entry<? extends Key, ? extends Value>> itMo24711c = mo24711c(collection);
        int i10 = 0;
        while (itMo24711c.hasNext()) {
            Map.Entry<? extends Key, ? extends Value> next = itMo24711c.next();
            Key key = next.getKey();
            Value value = next.getValue();
            int i11 = i10 + 1;
            interfaceC18339bM24456t.mo3458v(getDescriptor(), i10, this.f59835a, key);
            i10 += 2;
            interfaceC18339bM24456t.mo3458v(getDescriptor(), i11, this.f59836b, value);
        }
        interfaceC18339bM24456t.mo3436c(descriptor);
    }
}
