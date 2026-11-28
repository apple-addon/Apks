package com.apple.mediaservices.amskit.purchase.google;

import ai.C8541r;
import com.android.billingclient.api.C10476d;
import com.android.billingclient.api.C10477e;
import com.apple.mediaservices.amskit.AMSErrorCode;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p292Nj.InterfaceC4107j;
import p803oi.InterfaceC21222a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a-\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a1\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0082\b\u0082\u0002\b\n\u0006\b\u0000\u001a\u0002\u0010\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a9\u0010\u001b\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0018*\b\u0012\u0004\u0012\u00028\u00000\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001d\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m26487d2 = {"Lcom/android/billingclient/api/e;", "Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;", "offerTag", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lkotlin/Pair;", "Lcom/android/billingclient/api/e$d;", "Lcom/android/billingclient/api/e$b;", "getOfferByTag-RCouACE", "(Lcom/android/billingclient/api/e;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "getOfferByTag", "Lcom/android/billingclient/api/d;", "billingResult", "", "context", "", "requireSuccessfulBillingResult", "(Lcom/android/billingclient/api/d;Ljava/lang/String;)V", "", "value", "Lkotlin/Function0;", "", "lazyMessage", "requireOrPurchaseError", "(ZLoi/a;)V", "T", "LNj/j;", "result", "resumeWithBillingErrorCheck", "(LNj/j;Lcom/android/billingclient/api/d;Ljava/lang/String;Ljava/lang/Object;)V", "TAG", "Ljava/lang/String;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GooglePurchaseTaskKt {
    private static final String TAG = "GooglePurchaseTask";

    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX INFO: renamed from: getOfferByTag-RCouACE, reason: not valid java name */
    public static final Expected<Pair<C10477e.d, C10477e.b>> m32625getOfferByTagRCouACE(C10477e getOfferByTag, String str) {
        Object next;
        C10477e.d dVar;
        Object next2;
        C19981l.m26525g(getOfferByTag, "$this$getOfferByTag");
        Expected.Companion companion = Expected.INSTANCE;
        Object obj = null;
        ArrayList arrayList = getOfferByTag.f38278j;
        try {
            if (str != null) {
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                    } while (!((C10477e.d) next2).f38298e.contains(str));
                    dVar = (C10477e.d) next2;
                } else {
                    dVar = null;
                }
            } else if (arrayList != null) {
                Iterator it2 = arrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!((C10477e.d) next).f38298e.isEmpty());
                dVar = (C10477e.d) next;
            } else {
                dVar = null;
            }
            if (dVar == null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("subscriptionOfferDetails not found with tag=");
                sb2.append((Object) (str == null ? "null" : OfferTag.m32638toStringimpl(str)));
                throw new GooglePurchaseError(sb2.toString().toString(), null, null, 6, null);
            }
            ArrayList arrayList2 = dVar.f38297d.f38293a;
            C19981l.m26524f(arrayList2, "getPricingPhaseList(...)");
            Iterator it3 = arrayList2.iterator();
            if (it3.hasNext()) {
                Object next3 = it3.next();
                if (it3.hasNext()) {
                    long j10 = ((C10477e.b) next3).f38288b;
                    do {
                        Object next4 = it3.next();
                        long j11 = ((C10477e.b) next4).f38288b;
                        if (j10 > j11) {
                            next3 = next4;
                            j10 = j11;
                        }
                    } while (it3.hasNext());
                }
                obj = next3;
            }
            C10477e.b bVar = (C10477e.b) obj;
            if (bVar != null) {
                return companion.success(new Pair(dVar, bVar));
            }
            throw new GooglePurchaseError("PricingPhase not found", null, null, 6, null);
        } catch (AMSException e10) {
            return companion.failure(e10);
        } catch (Throwable th2) {
            return companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C19976g) null));
        }
    }

    private static final void requireOrPurchaseError(boolean z10, InterfaceC21222a<? extends Object> interfaceC21222a) {
        if (z10) {
            return;
        }
        throw new GooglePurchaseError(interfaceC21222a.invoke().toString(), null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requireSuccessfulBillingResult(C10476d c10476d, String str) {
        int i10 = c10476d.f38263a;
        if (i10 != 0) {
            if (i10 == 1) {
                throw new GooglePurchaseError(c10476d, str, AMSErrorCode.Generic.UserCancelled, null, 8, null);
            }
            throw new GooglePurchaseError(c10476d, str, null, null, 12, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> void resumeWithBillingErrorCheck(InterfaceC4107j<? super T> interfaceC4107j, C10476d c10476d, String str, T t9) {
        int i10 = c10476d.f38263a;
        if (i10 == 0 && t9 != null) {
            interfaceC4107j.resumeWith(t9);
            return;
        }
        if (i10 == 1) {
            interfaceC4107j.resumeWith(C8541r.m11033a(new GooglePurchaseError(c10476d, str, AMSErrorCode.Generic.UserCancelled, null, 8, null)));
        } else if (t9 == null) {
            interfaceC4107j.resumeWith(C8541r.m11033a(new GooglePurchaseError(c10476d, C0002c.m10d(str, " succeeded but returned null"), null, null, 12, null)));
        } else {
            interfaceC4107j.resumeWith(C8541r.m11033a(new GooglePurchaseError(c10476d, str, null, null, 12, null)));
        }
    }
}
