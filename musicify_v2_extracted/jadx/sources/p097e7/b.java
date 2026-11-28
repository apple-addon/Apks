package p097e7;

import com.apple.mediaservices.amsfacade.ICloudConfig;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import kotlin.coroutines.Continuation;
import p438vb.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements ICloudConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f57125a;

    public b(a aVar) {
        this.f57125a = aVar;
    }

    @Override // com.apple.mediaservices.amsfacade.ICloudConfig
    public final Object getICloudBagUrl(Continuation<? super String> continuation) {
        return c.f77592a.b("loginOrCreateAccount", continuation);
    }

    @Override // com.apple.mediaservices.amsfacade.ICloudConfig
    public final IdMSBagService.Environment getIdmsEnvironment() {
        this.f57125a.getClass();
        return IdMSBagService.Environment.Production;
    }
}
