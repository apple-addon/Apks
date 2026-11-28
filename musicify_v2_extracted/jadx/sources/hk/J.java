package hk;

import gk.AbstractC5005c;
import java.util.LinkedHashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class J extends AbstractC5023e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f59278g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(AbstractC5005c json, p308oi.l<? super gk.l, Unit> nodeConsumer) {
        super(json, nodeConsumer);
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(nodeConsumer, "nodeConsumer");
        this.f59278g = new LinkedHashMap();
    }

    @Override // hk.AbstractC5023e
    public gk.l C() {
        return new gk.y(this.f59278g);
    }

    @Override // hk.AbstractC5023e
    public void F(gk.l element, String key) {
        kotlin.jvm.internal.l.g(key, "key");
        kotlin.jvm.internal.l.g(element, "element");
        this.f59278g.put(key, element);
    }

    @Override // I.Q0, ek.b
    public final <T> void Z(p088dk.e descriptor, int i10, p044bk.j<? super T> serializer, T t9) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        kotlin.jvm.internal.l.g(serializer, "serializer");
        if (t9 != null || this.f59345d.f58925e) {
            super.Z(descriptor, i10, serializer, t9);
        }
    }
}
