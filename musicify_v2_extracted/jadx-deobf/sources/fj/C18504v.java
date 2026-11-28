package fj;

import kotlin.jvm.internal.C19981l;
import p858ri.AbstractC22997a;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: fj.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18504v extends AbstractC22997a<Object> {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18505w f59753b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18504v(Object obj, C18505w c18505w) {
        super(obj);
        this.f59753b = c18505w;
    }

    @Override // p858ri.AbstractC22997a
    /* JADX INFO: renamed from: b */
    public final void mo24702b(InterfaceC23823l property) {
        C19981l.m26525g(property, "property");
        if (this.f59753b.f59779a) {
            throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
        }
    }
}
