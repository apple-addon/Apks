package com.apple.mediaservices.amskit.purchase.commerceapi;

import ai.C8537n;
import bi.C10075n;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p034Bc.C0351d;
import p150H.C1787a;
import p660gk.AbstractC18808c;
import p660gk.C18812g;
import p660gk.C18824s;
import p700ik.C19249c;
import p803oi.InterfaceC21222a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a1\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;", "T", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;", "Lkotlin/Function0;", "", "lazyMessage", "requireSuccessfulCommerceResponse", "(Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;Loi/a;)Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;", "Lgk/c;", "commerceJson", "Lgk/c;", "getCommerceJson", "()Lgk/c;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CommerceBaseResponseKt {
    private static final AbstractC18808c commerceJson = C18824s.m25077a(new C0351d(2));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit commerceJson$lambda$0(C18812g Json) {
        C19981l.m26525g(Json, "$this$Json");
        Json.f60472c = true;
        return Unit.f64582a;
    }

    public static final AbstractC18808c getCommerceJson() {
        return commerceJson;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:33:0x011d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0124  */
    /* JADX WARN: Code duplicated, block: B:36:0x0128  */
    /* JADX WARN: Code duplicated, block: B:39:0x0167  */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0128, please report this as an issue */
    public static final <T extends CommerceBaseResponse> ExecuteHTTPRequestTask.Result requireSuccessfulCommerceResponse(ExecuteHTTPRequestTask.Result result, InterfaceC21222a<String> lazyMessage) {
        Expected expectedFailure;
        Expected expectedFailure2;
        CommerceBaseResponse commerceBaseResponse;
        Expected expectedFailure3;
        C19981l.m26525g(result, "<this>");
        C19981l.m26525g(lazyMessage, "lazyMessage");
        CommerceBaseResponse.Companion companion = CommerceBaseResponse.INSTANCE;
        HTTPResponse httpResponse = result.getHttpResponse();
        C15897x3f4a16ec c15897x3f4a16ec = new C15897x3f4a16ec(httpResponse);
        AMSException aMSExceptionSuccessfulStatusCodeOrError$AMSKit_fullRelease = httpResponse.successfulStatusCodeOrError$AMSKit_fullRelease();
        if (aMSExceptionSuccessfulStatusCodeOrError$AMSKit_fullRelease != null) {
            Expected.Companion companion2 = Expected.INSTANCE;
            String str = "Response returned unsuccessful status code " + httpResponse.getStatusCode();
            try {
                AMSAnyMap orThrow = httpResponse.getDecodedObject().getOrThrow();
                AbstractC18808c commerceJson2 = getCommerceJson();
                AMSAnyMap.toJson$default(orThrow, null, 1, null);
                C19249c c19249c = commerceJson2.f60461b;
                C19981l.m26530l();
                throw null;
            } catch (AMSException e10) {
                expectedFailure3 = companion2.failure(e10);
                expectedFailure2 = companion2.failure(new CommerceException(str, (CommerceBaseResponse) expectedFailure3.getOrNull(), null, null, aMSExceptionSuccessfulStatusCodeOrError$AMSKit_fullRelease, 12, null));
                expectedFailure2.getOrThrow();
                return result;
            } catch (Throwable th2) {
                expectedFailure3 = companion2.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C19976g) null));
                expectedFailure2 = companion2.failure(new CommerceException(str, (CommerceBaseResponse) expectedFailure3.getOrNull(), null, null, aMSExceptionSuccessfulStatusCodeOrError$AMSKit_fullRelease, 12, null));
                expectedFailure2.getOrThrow();
                return result;
            }
        }
        Expected.Companion companion3 = Expected.INSTANCE;
        try {
            AMSAnyMap orThrow2 = httpResponse.getDecodedObject().getOrThrow();
            AbstractC18808c commerceJson3 = getCommerceJson();
            AMSAnyMap.toJson$default(orThrow2, null, 1, null);
            C19249c c19249c2 = commerceJson3.f60461b;
            C19981l.m26530l();
            throw null;
        } catch (AMSException e11) {
            expectedFailure = companion3.failure(e11);
            if (expectedFailure instanceof Expected.Success) {
                commerceBaseResponse = (CommerceBaseResponse) ((Expected.Success) expectedFailure).getValue();
                if (commerceBaseResponse.hasError()) {
                    Expected.Companion companion4 = Expected.INSTANCE;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(lazyMessage.invoke());
                    sb2.append(" failed ");
                    sb2.append(commerceBaseResponse.getError());
                    sb2.append("/[");
                    CommerceError[] errors = commerceBaseResponse.getErrors();
                    expectedFailure2 = companion4.failure(new CommerceException(C1787a.m3020f(sb2, errors != null ? C10075n.m14368b0(errors, null, null, null, null, 63) : null, ']'), commerceBaseResponse, null, c15897x3f4a16ec.invoke(), null, 20, null));
                } else {
                    expectedFailure2 = Expected.INSTANCE.success(commerceBaseResponse);
                }
            } else {
                if (expectedFailure instanceof Expected.Failure) {
                    throw new C8537n();
                }
                ((Expected.Failure) expectedFailure).getException();
                expectedFailure2 = Expected.INSTANCE.failure(new CommerceException(lazyMessage.invoke() + " json parse failed. HTTP status code = " + httpResponse.getStatusCode(), null, null, c15897x3f4a16ec.invoke(), null, 22, null));
            }
            expectedFailure2.getOrThrow();
            return result;
        } catch (Throwable th3) {
            expectedFailure = companion3.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th3, (AMSAnyMap) null, 40, (C19976g) null));
            if (expectedFailure instanceof Expected.Success) {
                commerceBaseResponse = (CommerceBaseResponse) ((Expected.Success) expectedFailure).getValue();
                if (commerceBaseResponse.hasError()) {
                    Expected.Companion companion5 = Expected.INSTANCE;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(lazyMessage.invoke());
                    sb3.append(" failed ");
                    sb3.append(commerceBaseResponse.getError());
                    sb3.append("/[");
                    CommerceError[] errors2 = commerceBaseResponse.getErrors();
                    if (errors2 != null) {
                    }
                    expectedFailure2 = companion5.failure(new CommerceException(C1787a.m3020f(sb3, errors2 != null ? C10075n.m14368b0(errors2, null, null, null, null, 63) : null, ']'), commerceBaseResponse, null, c15897x3f4a16ec.invoke(), null, 20, null));
                } else {
                    expectedFailure2 = Expected.INSTANCE.success(commerceBaseResponse);
                }
            } else {
                if (expectedFailure instanceof Expected.Failure) {
                    throw new C8537n();
                }
                ((Expected.Failure) expectedFailure).getException();
                expectedFailure2 = Expected.INSTANCE.failure(new CommerceException(lazyMessage.invoke() + " json parse failed. HTTP status code = " + httpResponse.getStatusCode(), null, null, c15897x3f4a16ec.invoke(), null, 22, null));
            }
            expectedFailure2.getOrThrow();
            return result;
        }
        expectedFailure2.getOrThrow();
        return result;
    }
}
