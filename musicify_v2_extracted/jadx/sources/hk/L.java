package hk;

import gk.AbstractC5005c;
import gk.C5006d;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L extends AbstractC5023e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<gk.l> f59282g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(AbstractC5005c json, p308oi.l<? super gk.l, Unit> nodeConsumer) {
        super(json, nodeConsumer);
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(nodeConsumer, "nodeConsumer");
        this.f59282g = new ArrayList<>();
    }

    @Override // hk.AbstractC5023e
    public final gk.l C() {
        return new C5006d(this.f59282g);
    }

    @Override // hk.AbstractC5023e
    public final void F(gk.l element, String key) {
        kotlin.jvm.internal.l.g(key, "key");
        kotlin.jvm.internal.l.g(element, "element");
        this.f59282g.add(Integer.parseInt(key), element);
    }

    @Override // hk.AbstractC5023e, I.Q0
    public final String b(p088dk.e descriptor, int i10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return String.valueOf(i10);
    }
}
