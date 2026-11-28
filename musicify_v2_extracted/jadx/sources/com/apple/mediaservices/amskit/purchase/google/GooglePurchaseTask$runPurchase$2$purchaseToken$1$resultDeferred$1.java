package com.apple.mediaservices.amskit.purchase.google;

import Nj.G;
import Pj.h;
import com.android.billingclient.api.d;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p377s6.C6267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"LNj/G;", "Lkotlin/Pair;", "Lcom/android/billingclient/api/d;", "", "Ls6/k;", "<anonymous>", "(LNj/G;)Lkotlin/Pair;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1", f = "GooglePurchaseTask.kt", l = {BR.minHeightCollapsingToolbar}, m = "invokeSuspend")
public final class GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1 extends i implements p<G, Continuation<? super Pair<? extends d, ? extends List<? extends C6267k>>>, Object> {
    int label;
    final /* synthetic */ GooglePurchaseTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1(GooglePurchaseTask googlePurchaseTask, Continuation<? super GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = googlePurchaseTask;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1(this.this$0, continuation);
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ Object invoke(G g10, Continuation<? super Pair<? extends d, ? extends List<? extends C6267k>>> continuation) {
        return invoke2(g10, (Continuation<? super Pair<d, ? extends List<? extends C6267k>>>) continuation);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        h hVar = this.this$0.purchaseResults;
        this.label = 1;
        Object objF = hVar.F(this);
        return objF == aVar ? aVar : objF;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(G g10, Continuation<? super Pair<d, ? extends List<? extends C6267k>>> continuation) {
        return ((GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }
}
