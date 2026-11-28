package com.apple.mediaservices.amskit.purchase.google;

import ai.C8541r;
import com.android.billingclient.api.C10476d;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p334Pj.InterfaceC4682h;
import p803oi.InterfaceC21237p;
import p868s6.C23067k;

/* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m26487d2 = {"LNj/G;", "Lkotlin/Pair;", "Lcom/android/billingclient/api/d;", "", "Ls6/k;", "<anonymous>", "(LNj/G;)Lkotlin/Pair;"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1", m24904f = "GooglePurchaseTask.kt", m24905l = {C13449BR.minHeightCollapsingToolbar}, m24906m = "invokeSuspend")
public final class C15903x80a274b7 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Pair<? extends C10476d, ? extends List<? extends C23067k>>>, Object> {
    int label;
    final /* synthetic */ GooglePurchaseTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15903x80a274b7(GooglePurchaseTask googlePurchaseTask, Continuation<? super C15903x80a274b7> continuation) {
        super(2, continuation);
        this.this$0 = googlePurchaseTask;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15903x80a274b7(this.this$0, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Pair<? extends C10476d, ? extends List<? extends C23067k>>> continuation) {
        return invoke2(interfaceC4052G, (Continuation<? super Pair<C10476d, ? extends List<? extends C23067k>>>) continuation);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        InterfaceC4682h interfaceC4682h = this.this$0.purchaseResults;
        this.label = 1;
        Object objMo6939F = interfaceC4682h.mo6939F(this);
        return objMo6939F == enumC18475a ? enumC18475a : objMo6939F;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(InterfaceC4052G interfaceC4052G, Continuation<? super Pair<C10476d, ? extends List<? extends C23067k>>> continuation) {
        return ((C15903x80a274b7) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }
}
