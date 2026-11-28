package com.apple.mediaservices.amsfacade;

import com.apple.mediaservices.amskit.idms.IdMSBagService;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, m26487d2 = {"Lcom/apple/mediaservices/amsfacade/ICloudConfig;", "", "getIdmsEnvironment", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "getICloudBagUrl", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface ICloudConfig {
    Object getICloudBagUrl(Continuation<? super String> continuation);

    IdMSBagService.Environment getIdmsEnvironment();
}
