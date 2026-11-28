package com.apple.mediaservices.amskit.purchase.google;

import ai.C8541r;
import android.app.Activity;
import android.text.TextUtils;
import bi.C10083v;
import com.android.billingclient.api.C10475c;
import com.android.billingclient.api.C10476d;
import com.android.billingclient.api.C10477e;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p292Nj.C4068O;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4066N;
import p313Oj.AbstractC4538e;
import p436Uj.C6890q;
import p803oi.InterfaceC21237p;
import p868s6.C23067k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;", "<anonymous>", "(LNj/G;)Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1", m24904f = "GooglePurchaseTask.kt", m24905l = {C13449BR.moduleFcKind, C13449BR.needsInputCode}, m24906m = "invokeSuspend")
public final class GooglePurchaseTask$runPurchase$2$purchaseToken$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super PurchaseToken>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ C10477e $productDetails;
    final /* synthetic */ C10477e.d $subscriptionOfferDetails;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ GooglePurchaseTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GooglePurchaseTask$runPurchase$2$purchaseToken$1(C10477e c10477e, C10477e.d dVar, GooglePurchaseTask googlePurchaseTask, Activity activity, Continuation<? super GooglePurchaseTask$runPurchase$2$purchaseToken$1> continuation) {
        super(2, continuation);
        this.$productDetails = c10477e;
        this.$subscriptionOfferDetails = dVar;
        this.this$0 = googlePurchaseTask;
        this.$activity = activity;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GooglePurchaseTask$runPurchase$2$purchaseToken$1 googlePurchaseTask$runPurchase$2$purchaseToken$1 = new GooglePurchaseTask$runPurchase$2$purchaseToken$1(this.$productDetails, this.$subscriptionOfferDetails, this.this$0, this.$activity, continuation);
        googlePurchaseTask$runPurchase$2$purchaseToken$1.L$0 = obj;
        return googlePurchaseTask$runPurchase$2$purchaseToken$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00c2, code lost:
    
        if (r11 == r0) goto L25;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC4066N interfaceC4066N;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 == 1) {
                interfaceC4066N = (InterfaceC4066N) this.L$0;
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Pair pair = (Pair) obj;
            C10476d c10476d = (C10476d) pair.component1();
            List list = (List) pair.component2();
            GooglePurchaseTaskKt.requireSuccessfulBillingResult(c10476d, "purchase");
            if (list == null) {
                throw new GooglePurchaseError("null purchase list", null, null, 6, null);
            }
            C23067k c23067k = (C23067k) C10083v.m14448d0(list);
            if (c23067k == null) {
                throw new GooglePurchaseError("Purchases list is empty", null, null, 6, null);
            }
            String strM29391a = c23067k.m29391a();
            C19981l.m26524f(strM29391a, "getPurchaseToken(...)");
            return PurchaseToken.m32640boximpl(PurchaseToken.m32641constructorimpl(strM29391a));
        }
        C8541r.m11034b(obj);
        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.L$0;
        C10475c.a aVar = new C10475c.a();
        C10475c.c.a aVar2 = new C10475c.c.a();
        aVar2.f38262c = 0;
        aVar2.f38261b = true;
        aVar.f38253b = aVar2;
        C10475c.b.a aVar3 = new C10475c.b.a();
        C10477e c10477e = this.$productDetails;
        aVar3.f38256a = c10477e;
        if (c10477e.m15039a() != null) {
            c10477e.m15039a().getClass();
            String str = c10477e.m15039a().f38283d;
            if (str != null) {
                aVar3.f38257b = str;
            }
        }
        String str2 = this.$subscriptionOfferDetails.f38296c;
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("offerToken can not be empty");
        }
        aVar3.f38257b = str2;
        if (aVar3.f38256a == null) {
            throw new NullPointerException("ProductDetails is required for constructing ProductDetailsParams.");
        }
        aVar.f38252a = new ArrayList(C0354c.m568l(new C10475c.b(aVar3)));
        C10475c c10475cM15036a = aVar.m15036a();
        this.this$0.purchaseResults.mo6936B();
        C4068O c4068oM6219a = C4101g.m6219a(interfaceC4052G, null, EnumC4056I.UNDISPATCHED, new C15903x80a274b7(this.this$0, null), 1);
        AbstractC4538e abstractC4538e = C6890q.f23247a;
        GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1 googlePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1 = new GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1(this.this$0, this.$activity, c10475cM15036a, null);
        this.L$0 = c4068oM6219a;
        this.label = 1;
        Object objM6224f = C4101g.m6224f(abstractC4538e, googlePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1, this);
        if (objM6224f != enumC18475a) {
            interfaceC4066N = c4068oM6219a;
            obj = objM6224f;
        }
        return enumC18475a;
        C19981l.m26524f(obj, "withContext(...)");
        GooglePurchaseTaskKt.requireSuccessfulBillingResult((C10476d) obj, "launchBillingFlow");
        this.L$0 = null;
        this.label = 2;
        obj = interfaceC4066N.mo6171l(this);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super PurchaseToken> continuation) {
        return ((GooglePurchaseTask$runPurchase$2$purchaseToken$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }
}
