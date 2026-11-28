package hk;

import gk.AbstractC5005c;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D extends AbstractC5020b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final gk.l f59269g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(AbstractC5005c json, gk.l value, String str) {
        super(json, value, str);
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(value, "value");
        this.f59269g = value;
        ((ArrayList) this.f3470c).add("primitive");
    }

    @Override // ek.a
    public final int v0(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return 0;
    }

    @Override // hk.AbstractC5020b
    public final gk.l x(String tag) {
        kotlin.jvm.internal.l.g(tag, "tag");
        if (tag == "primitive") {
            return this.f59269g;
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
    }

    @Override // hk.AbstractC5020b
    public final gk.l z() {
        return this.f59269g;
    }
}
