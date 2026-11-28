package p130fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends p368ri.a<java.lang.Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p130fj.w f58205b;

    public v(java.lang.Object r1, p130fj.w r2) {
            r0 = this;
            r0.f58205b = r2
            r0.<init>(r1)
            return
    }

    @Override // p368ri.a
    public final void b(p445vi.l r2) {
            r1 = this;
            java.lang.String r0 = "property"
            kotlin.jvm.internal.l.g(r2, r0)
            fj.w r1 = r1.f58205b
            boolean r1 = r1.f58231a
            if (r1 != 0) goto Lc
            return
        Lc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Cannot modify readonly DescriptorRendererOptions"
            r1.<init>(r2)
            throw r1
    }
}
