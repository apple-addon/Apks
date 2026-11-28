package p617e7;

import com.apple.mediaservices.amsfacade.ICloudConfig;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import kotlin.coroutines.Continuation;
import p914vb.C23719c;

/* JADX INFO: renamed from: e7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18246b implements ICloudConfig {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18245a f58640a;

    public C18246b(C18245a c18245a) {
        this.f58640a = c18245a;
    }

    @Override // com.apple.mediaservices.amsfacade.ICloudConfig
    public final Object getICloudBagUrl(Continuation<? super String> continuation) {
        return C23719c.f79351a.m30073b("loginOrCreateAccount", continuation);
    }

    @Override // com.apple.mediaservices.amsfacade.ICloudConfig
    public final IdMSBagService.Environment getIdmsEnvironment() {
        this.f58640a.getClass();
        return IdMSBagService.Environment.Production;
    }
}
