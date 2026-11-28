package hk;

import gk.AbstractC5005c;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends AbstractC5023e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public gk.l f59270g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(AbstractC5005c json, p308oi.l<? super gk.l, Unit> nodeConsumer) {
        super(json, nodeConsumer);
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(nodeConsumer, "nodeConsumer");
        ((ArrayList) this.f6668a).add("primitive");
    }

    @Override // hk.AbstractC5023e
    public final gk.l C() {
        gk.l lVar = this.f59270g;
        if (lVar != null) {
            return lVar;
        }
        throw new IllegalArgumentException("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
    }

    @Override // hk.AbstractC5023e
    public final void F(gk.l element, String key) {
        kotlin.jvm.internal.l.g(key, "key");
        kotlin.jvm.internal.l.g(element, "element");
        if (key != "primitive") {
            throw new IllegalArgumentException("This output can only consume primitives with 'primitive' tag");
        }
        if (this.f59270g != null) {
            throw new IllegalArgumentException("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
        }
        this.f59270g = element;
        this.f59344c.invoke(element);
    }
}
