package com.apple.mediaservices.amskit.purchase.google;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a-\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a1\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0082\b\u0082\u0002\b\n\u0006\b\u0000\u001a\u0002\u0010\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a9\u0010\u001b\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0018*\b\u0012\u0004\u0012\u00028\u00000\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001d\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/android/billingclient/api/e;", "Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;", "offerTag", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lkotlin/Pair;", "Lcom/android/billingclient/api/e$d;", "Lcom/android/billingclient/api/e$b;", "getOfferByTag-RCouACE", "(Lcom/android/billingclient/api/e;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "getOfferByTag", "Lcom/android/billingclient/api/d;", "billingResult", "", "context", "", "requireSuccessfulBillingResult", "(Lcom/android/billingclient/api/d;Ljava/lang/String;)V", "", "value", "Lkotlin/Function0;", "", "lazyMessage", "requireOrPurchaseError", "(ZLoi/a;)V", "T", "LNj/j;", "result", "resumeWithBillingErrorCheck", "(LNj/j;Lcom/android/billingclient/api/d;Ljava/lang/String;Ljava/lang/Object;)V", "TAG", "Ljava/lang/String;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GooglePurchaseTaskKt {
    private static final java.lang.String TAG = "GooglePurchaseTask";

    public static final /* synthetic */ void access$requireSuccessfulBillingResult(com.android.billingclient.api.d r0, java.lang.String r1) {
            requireSuccessfulBillingResult(r0, r1)
            return
    }

    public static final /* synthetic */ void access$resumeWithBillingErrorCheck(Nj.InterfaceC1705j r0, com.android.billingclient.api.d r1, java.lang.String r2, java.lang.Object r3) {
            resumeWithBillingErrorCheck(r0, r1, r2, r3)
            return
    }

    /* JADX INFO: renamed from: getOfferByTag-RCouACE, reason: not valid java name */
    public static final com.apple.mediaservices.amskit.bindings.Expected<kotlin.Pair<com.android.billingclient.api.e.d, com.android.billingclient.api.e.b>> m320getOfferByTagRCouACE(com.android.billingclient.api.e r11, java.lang.String r12) {
            java.lang.String r0 = "$this$getOfferByTag"
            kotlin.jvm.internal.l.g(r11, r0)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            r0 = 0
            java.util.ArrayList r11 = r11.f37687j
            if (r12 == 0) goto L36
            if (r11 == 0) goto L56
            java.util.Iterator r11 = r11.iterator()     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
        L12:
            boolean r2 = r11.hasNext()     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            if (r2 == 0) goto L32
            java.lang.Object r2 = r11.next()     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            r3 = r2
            com.android.billingclient.api.e$d r3 = (com.android.billingclient.api.e.d) r3     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            java.util.ArrayList r3 = r3.f37707e     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            boolean r3 = r3.contains(r12)     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            if (r3 == 0) goto L12
            goto L33
        L28:
            r7 = r11
            goto Ld6
        L2b:
            r0 = move-exception
            r11 = r0
            goto L28
        L2e:
            r0 = move-exception
            r11 = r0
            goto Leb
        L32:
            r2 = r0
        L33:
            com.android.billingclient.api.e$d r2 = (com.android.billingclient.api.e.d) r2     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            goto L57
        L36:
            if (r11 == 0) goto L56
            java.util.Iterator r11 = r11.iterator()     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
        L3c:
            boolean r2 = r11.hasNext()     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            if (r2 == 0) goto L52
            java.lang.Object r2 = r11.next()     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            r3 = r2
            com.android.billingclient.api.e$d r3 = (com.android.billingclient.api.e.d) r3     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            java.util.ArrayList r3 = r3.f37707e     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            if (r3 == 0) goto L3c
            goto L53
        L52:
            r2 = r0
        L53:
            com.android.billingclient.api.e$d r2 = (com.android.billingclient.api.e.d) r2     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            goto L57
        L56:
            r2 = r0
        L57:
            if (r2 == 0) goto Lae
            com.android.billingclient.api.e$c r11 = r2.f37706d     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            java.util.ArrayList r11 = r11.f37702a     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            java.lang.String r12 = "getPricingPhaseList(...)"
            kotlin.jvm.internal.l.f(r11, r12)     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            java.util.Iterator r11 = r11.iterator()     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            boolean r12 = r11.hasNext()     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            if (r12 != 0) goto L6d
            goto L94
        L6d:
            java.lang.Object r12 = r11.next()     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            boolean r0 = r11.hasNext()     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            if (r0 != 0) goto L79
        L77:
            r0 = r12
            goto L94
        L79:
            r0 = r12
            com.android.billingclient.api.e$b r0 = (com.android.billingclient.api.e.b) r0     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            long r3 = r0.f37697b     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
        L7e:
            java.lang.Object r0 = r11.next()     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            r5 = r0
            com.android.billingclient.api.e$b r5 = (com.android.billingclient.api.e.b) r5     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            long r5 = r5.f37697b     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 <= 0) goto L8d
            r12 = r0
            r3 = r5
        L8d:
            boolean r0 = r11.hasNext()     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            if (r0 != 0) goto L7e
            goto L77
        L94:
            com.android.billingclient.api.e$b r0 = (com.android.billingclient.api.e.b) r0     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            if (r0 == 0) goto La2
            kotlin.Pair r11 = new kotlin.Pair     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            r11.<init>(r2, r0)     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            com.apple.mediaservices.amskit.bindings.Expected r11 = r1.success(r11)     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            return r11
        La2:
            java.lang.String r3 = "PricingPhase not found"
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError r2 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            r6 = 6
            r7 = 0
            r4 = 0
            r5 = 0
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            throw r2     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
        Lae:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            r11.<init>()     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            java.lang.String r0 = "subscriptionOfferDetails not found with tag="
            r11.append(r0)     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            if (r12 != 0) goto Lbd
            java.lang.String r12 = "null"
            goto Lc1
        Lbd:
            java.lang.String r12 = com.apple.mediaservices.amskit.purchase.google.OfferTag.m333toStringimpl(r12)     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
        Lc1:
            r11.append(r12)     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            java.lang.String r3 = r11.toString()     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError r2 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            r6 = 6
            r7 = 0
            r4 = 0
            r5 = 0
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
            throw r2     // Catch: java.lang.Throwable -> L2b com.apple.mediaservices.amskit.AMSException -> L2e
        Ld6:
            com.apple.mediaservices.amskit.AMSException r2 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r3 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
            com.apple.mediaservices.amskit.AMSException$Category r4 = com.apple.mediaservices.amskit.AMSException.Category.Jni
            r6 = 0
            r8 = 0
            java.lang.String r5 = "unknown jni error"
            r9 = 40
            r10 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            com.apple.mediaservices.amskit.bindings.Expected r11 = r1.failure(r2)
            goto Lef
        Leb:
            com.apple.mediaservices.amskit.bindings.Expected r11 = r1.failure(r11)
        Lef:
            return r11
    }

    private static final void requireOrPurchaseError(boolean r6, p308oi.a<? extends java.lang.Object> r7) {
            if (r6 == 0) goto L3
            return
        L3:
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError r0 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError
            java.lang.Object r6 = r7.invoke()
            java.lang.String r1 = r6.toString()
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
    }

    private static final void requireSuccessfulBillingResult(com.android.billingclient.api.d r10, java.lang.String r11) {
            int r0 = r10.f37672a
            if (r0 == 0) goto L25
            r1 = 1
            if (r0 == r1) goto L14
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError r2 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError
            r7 = 12
            r8 = 0
            r5 = 0
            r6 = 0
            r3 = r10
            r4 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8)
            throw r2
        L14:
            r3 = r10
            r4 = r11
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError r10 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError
            com.apple.mediaservices.amskit.AMSErrorCode$Generic r6 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.UserCancelled
            r8 = 8
            r9 = 0
            r7 = 0
            r5 = r4
            r4 = r3
            r3 = r10
            r3.<init>(r4, r5, r6, r7, r8, r9)
            throw r3
        L25:
            return
    }

    private static final <T> void resumeWithBillingErrorCheck(Nj.InterfaceC1705j<? super T> r9, com.android.billingclient.api.d r10, java.lang.String r11, T r12) {
            int r0 = r10.f37672a
            if (r0 != 0) goto La
            if (r12 == 0) goto La
            r9.resumeWith(r12)
            return
        La:
            r1 = 1
            if (r0 != r1) goto L22
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError r2 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError
            com.apple.mediaservices.amskit.AMSErrorCode$Generic r5 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.UserCancelled
            r8 = 0
            r6 = 0
            r7 = 8
            r3 = r10
            r4 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8)
            ai.q$a r10 = p020ai.r.a(r2)
            r9.resumeWith(r10)
            return
        L22:
            r1 = r10
            r2 = r11
            if (r12 != 0) goto L3e
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError r0 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError
            java.lang.String r10 = " succeeded but returned null"
            java.lang.String r2 = A.c.d(r2, r10)
            r3 = 0
            r4 = 0
            r5 = 12
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            ai.q$a r10 = p020ai.r.a(r0)
            r9.resumeWith(r10)
            return
        L3e:
            com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError r0 = new com.apple.mediaservices.amskit.purchase.google.GooglePurchaseError
            r3 = 0
            r4 = 0
            r5 = 12
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            ai.q$a r10 = p020ai.r.a(r0)
            r9.resumeWith(r10)
            return
    }
}
