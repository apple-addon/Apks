package p097e7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements com.apple.mediaservices.amsfacade.ICloudConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p097e7.a f57125a;

    public b(p097e7.a r1) {
            r0 = this;
            r0.<init>()
            r0.f57125a = r1
            return
    }

    @Override // com.apple.mediaservices.amsfacade.ICloudConfig
    public final java.lang.Object getICloudBagUrl(kotlin.coroutines.Continuation<? super java.lang.String> r2) {
            r1 = this;
            vb.c r1 = p438vb.c.f77592a
            java.lang.String r0 = "loginOrCreateAccount"
            java.lang.Object r1 = r1.b(r0, r2)
            return r1
    }

    @Override // com.apple.mediaservices.amsfacade.ICloudConfig
    public final com.apple.mediaservices.amskit.idms.IdMSBagService.Environment getIdmsEnvironment() {
            r0 = this;
            e7.a r0 = r0.f57125a
            r0.getClass()
            com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r0 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.Production
            return r0
    }
}
