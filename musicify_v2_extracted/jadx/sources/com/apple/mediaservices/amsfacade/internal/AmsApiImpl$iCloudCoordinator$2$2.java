package com.apple.mediaservices.amsfacade.internal;

import com.apple.mediaservices.amsfacade.ICloudConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$iCloudCoordinator$2$2", f = "AmsApiImpl.kt", l = {87}, m = "invokeSuspend")
public final class AmsApiImpl$iCloudCoordinator$2$2 extends i implements l<Continuation<? super String>, Object> {
    int label;
    final /* synthetic */ AmsApiImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AmsApiImpl$iCloudCoordinator$2$2(AmsApiImpl amsApiImpl, Continuation<? super AmsApiImpl$iCloudCoordinator$2$2> continuation) {
        super(1, continuation);
        this.this$0 = amsApiImpl;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AmsApiImpl$iCloudCoordinator$2$2(this.this$0, continuation);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            r.b(obj);
            ICloudConfig iCloudConfig = this.this$0.iCloudConfig;
            if (iCloudConfig == null) {
                return null;
            }
            this.label = 1;
            obj = iCloudConfig.getICloudBagUrl(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return (String) obj;
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super String> continuation) {
        return ((AmsApiImpl$iCloudCoordinator$2$2) create(continuation)).invokeSuspend(Unit.f62964a);
    }
}
