package hk;

import dk.InterfaceC18177e;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18809d;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: hk.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18979L extends AbstractC18999e {

    /* JADX INFO: renamed from: g */
    public final ArrayList<AbstractC18817l> f60843g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18979L(AbstractC18808c json, InterfaceC21233l<? super AbstractC18817l, Unit> nodeConsumer) {
        super(json, nodeConsumer);
        C19981l.m26525g(json, "json");
        C19981l.m26525g(nodeConsumer, "nodeConsumer");
        this.f60843g = new ArrayList<>();
    }

    @Override // hk.AbstractC18999e
    /* JADX INFO: renamed from: C */
    public final AbstractC18817l mo25172C() {
        return new C18809d(this.f60843g);
    }

    @Override // hk.AbstractC18999e
    /* JADX INFO: renamed from: F */
    public final void mo25173F(AbstractC18817l element, String key) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(element, "element");
        this.f60843g.add(Integer.parseInt(key), element);
    }

    @Override // hk.AbstractC18999e, p170I.AbstractC2074Q0
    /* JADX INFO: renamed from: b */
    public final String mo3435b(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return String.valueOf(i10);
    }
}
