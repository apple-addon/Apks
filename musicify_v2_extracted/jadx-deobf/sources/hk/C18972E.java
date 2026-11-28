package hk;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: hk.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18972E extends AbstractC18999e {

    /* JADX INFO: renamed from: g */
    public AbstractC18817l f60831g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18972E(AbstractC18808c json, InterfaceC21233l<? super AbstractC18817l, Unit> nodeConsumer) {
        super(json, nodeConsumer);
        C19981l.m26525g(json, "json");
        C19981l.m26525g(nodeConsumer, "nodeConsumer");
        ((ArrayList) this.f6733a).add("primitive");
    }

    @Override // hk.AbstractC18999e
    /* JADX INFO: renamed from: C */
    public final AbstractC18817l mo25172C() {
        AbstractC18817l abstractC18817l = this.f60831g;
        if (abstractC18817l != null) {
            return abstractC18817l;
        }
        throw new IllegalArgumentException("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
    }

    @Override // hk.AbstractC18999e
    /* JADX INFO: renamed from: F */
    public final void mo25173F(AbstractC18817l element, String key) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(element, "element");
        if (key != "primitive") {
            throw new IllegalArgumentException("This output can only consume primitives with 'primitive' tag");
        }
        if (this.f60831g != null) {
            throw new IllegalArgumentException("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
        }
        this.f60831g = element;
        this.f60906c.invoke(element);
    }
}
