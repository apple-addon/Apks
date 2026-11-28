package p348qj;

import Ei.D;
import Ei.H;
import Fi.b;
import Fi.c;
import Yi.m;
import kotlin.jvm.internal.l;
import p021aj.e;
import p190ij.g;
import p369rj.a;
import p426uj.AbstractC6333z;

/* JADX INFO: renamed from: qj.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6242e extends AbstractC6238a<b> implements InterfaceC6241d<b, g<?>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C6243f f74427b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6242e(D module, H h3, a protocol) {
        super(protocol);
        l.g(module, "module");
        l.g(protocol, "protocol");
        this.f74427b = new C6243f(module, h3);
    }

    @Override // p348qj.InterfaceC6241d
    public final g<?> e(H h3, m proto, AbstractC6333z abstractC6333z) {
        l.g(proto, "proto");
        return null;
    }

    @Override // p348qj.InterfaceC6241d
    public final g<?> g(H h3, m proto, AbstractC6333z abstractC6333z) {
        l.g(proto, "proto");
        Yi.a.b.c cVar = (Yi.a.b.c) e.a(proto, this.f74420a.f68623i);
        if (cVar == null) {
            return null;
        }
        return this.f74427b.c(abstractC6333z, cVar, h3.f74392a);
    }

    public final c l(Yi.a proto, p021aj.c nameResolver) {
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        return this.f74427b.a(proto, nameResolver);
    }
}
