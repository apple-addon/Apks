package com.apple.mediaservices.amsfacade.internal;

import ai.C8541r;
import com.apple.mediaservices.amsfacade.ICloudConfig;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, m26487d2 = {"<anonymous>", ""}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$iCloudCoordinator$2$2", m24904f = "AmsApiImpl.kt", m24905l = {87}, m24906m = "invokeSuspend")
public final class AmsApiImpl$iCloudCoordinator$2$2 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super String>, Object> {
    int label;
    final /* synthetic */ AmsApiImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AmsApiImpl$iCloudCoordinator$2$2(AmsApiImpl amsApiImpl, Continuation<? super AmsApiImpl$iCloudCoordinator$2$2> continuation) {
        super(1, continuation);
        this.this$0 = amsApiImpl;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AmsApiImpl$iCloudCoordinator$2$2(this.this$0, continuation);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            ICloudConfig iCloudConfig = this.this$0.iCloudConfig;
            if (iCloudConfig == null) {
                return null;
            }
            this.label = 1;
            obj = iCloudConfig.getICloudBagUrl(this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return (String) obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super String> continuation) {
        return ((AmsApiImpl$iCloudCoordinator$2$2) create(continuation)).invokeSuspend(Unit.f64582a);
    }
}
