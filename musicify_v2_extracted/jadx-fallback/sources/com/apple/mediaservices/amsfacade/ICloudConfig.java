package com.apple.mediaservices.amsfacade;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/apple/mediaservices/amsfacade/ICloudConfig;", "", "getIdmsEnvironment", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "getICloudBagUrl", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ICloudConfig {
    java.lang.Object getICloudBagUrl(kotlin.coroutines.Continuation<? super java.lang.String> r1);

    com.apple.mediaservices.amskit.idms.IdMSBagService.Environment getIdmsEnvironment();
}
