package hk;

import dk.InterfaceC18177e;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10098j;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18830y;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: hk.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C18977J extends AbstractC18999e {

    /* JADX INFO: renamed from: g */
    public final LinkedHashMap f60839g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18977J(AbstractC18808c json, InterfaceC21233l<? super AbstractC18817l, Unit> nodeConsumer) {
        super(json, nodeConsumer);
        C19981l.m26525g(json, "json");
        C19981l.m26525g(nodeConsumer, "nodeConsumer");
        this.f60839g = new LinkedHashMap();
    }

    @Override // hk.AbstractC18999e
    /* JADX INFO: renamed from: C */
    public AbstractC18817l mo25172C() {
        return new C18830y(this.f60839g);
    }

    @Override // hk.AbstractC18999e
    /* JADX INFO: renamed from: F */
    public void mo25173F(AbstractC18817l element, String key) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(element, "element");
        this.f60839g.put(key, element);
    }

    @Override // p170I.AbstractC2074Q0, p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: Z */
    public final <T> void mo3434Z(InterfaceC18177e descriptor, int i10, InterfaceC10098j<? super T> serializer, T t9) {
        C19981l.m26525g(descriptor, "descriptor");
        C19981l.m26525g(serializer, "serializer");
        if (t9 != null || this.f60907d.f60485e) {
            super.mo3434Z(descriptor, i10, serializer, t9);
        }
    }
}
