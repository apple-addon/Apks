package com.apple.mediaservices.amsfacade;

import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/apple/mediaservices/amsfacade/DialogHandler;", "", "presentAuthDialog", "", "type", "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;", "(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openUrl", "", "url", "Ljava/net/URL;", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DialogHandler {
    Object openUrl(URL url, Continuation<? super Unit> continuation);

    Object presentAuthDialog(AmsApi.AuthType authType, Continuation<? super Boolean> continuation);
}
