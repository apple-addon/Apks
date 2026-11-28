package p130fj;

import p368ri.a;
import p445vi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends a<Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f58205b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Object obj, w wVar) {
        super(obj);
        this.f58205b = wVar;
    }

    @Override // p368ri.a
    public final void b(l property) {
        kotlin.jvm.internal.l.g(property, "property");
        if (this.f58205b.f58231a) {
            throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
        }
    }
}
