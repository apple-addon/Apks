package com.apple.mediaservices.amskit.purchase.commerceapi;

import ai.C8535l;
import ai.C8537n;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import bi.C10075n;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18554i0;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p368Rb.C5059e;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p660gk.AbstractC18808c;
import p700ik.C19249c;
import p803oi.InterfaceC21222a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0017\u0018\u0000 *2\u00020\u0001:\u0002*+B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBI\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010'R\u0013\u0010)\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b(\u0010$¨\u0006,"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;", "", "", "responseCode", "", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;", "errors", "", "error", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;", "dialog", "<init>", "(Ljava/lang/Integer;[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lek/b;Ldk/e;)V", "", "hasError", "()Z", "Ljava/lang/Integer;", "getResponseCode", "()Ljava/lang/Integer;", "[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;", "getErrors", "()[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;", "Ljava/lang/String;", "getError", "()Ljava/lang/String;", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;", "getDialog", "()Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;", "getUserPresentableError", "userPresentableError", "Companion", "$serializer", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class CommerceBaseResponse {
    private final ErrorDialog dialog;
    private final String error;
    private final CommerceError[] errors;
    private final Integer responseCode;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC8534k<InterfaceC10091c<Object>>[] $childSerializers = {null, C8535l.m11030a(EnumC8536m.PUBLICATION, new C5059e(4)), null, null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082\b¢\u0006\u0004\b\t\u0010\nJ;\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;", "T", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "response", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "parseJson", "(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lkotlin/Function0;", "", "lazyMessage", "parseFromSuccessfulResponse$AMSKit_fullRelease", "(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Loi/a;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "parseFromSuccessfulResponse", "Lbk/c;", "serializer", "()Lbk/c;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        private final <T extends CommerceBaseResponse> Expected<T> parseJson(HTTPResponse response) {
            Expected.Companion companion = Expected.INSTANCE;
            try {
                AMSAnyMap orThrow = response.getDecodedObject().getOrThrow();
                AbstractC18808c commerceJson = CommerceBaseResponseKt.getCommerceJson();
                AMSAnyMap.toJson$default(orThrow, null, 1, null);
                C19249c c19249c = commerceJson.f60461b;
                C19981l.m26530l();
                throw null;
            } catch (AMSException e10) {
                return companion.failure(e10);
            } catch (Throwable th2) {
                return companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C19976g) null));
            }
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:30:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:32:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:35:0x0117  */
        /* JADX WARN: Code duplicated, block: B:37:0x011e  */
        /* JADX WARN: Code duplicated, block: B:39:0x0122  */
        /* JADX WARN: Code duplicated, block: B:41:0x015e  */
        /* JADX WARN: Instruction removed from duplicated block: B:39:0x0122, please report this as an issue */
        public final <T extends CommerceBaseResponse> Expected<T> parseFromSuccessfulResponse$AMSKit_fullRelease(HTTPResponse response, InterfaceC21222a<String> lazyMessage) {
            Expected expectedFailure;
            CommerceBaseResponse commerceBaseResponse;
            Expected expectedFailure2;
            C19981l.m26525g(response, "response");
            C19981l.m26525g(lazyMessage, "lazyMessage");
            C15897x3f4a16ec c15897x3f4a16ec = new C15897x3f4a16ec(response);
            AMSException aMSExceptionSuccessfulStatusCodeOrError$AMSKit_fullRelease = response.successfulStatusCodeOrError$AMSKit_fullRelease();
            if (aMSExceptionSuccessfulStatusCodeOrError$AMSKit_fullRelease != null) {
                Expected.Companion companion = Expected.INSTANCE;
                String str = "Response returned unsuccessful status code " + response.getStatusCode();
                Companion companion2 = CommerceBaseResponse.INSTANCE;
                try {
                    AMSAnyMap orThrow = response.getDecodedObject().getOrThrow();
                    AbstractC18808c commerceJson = CommerceBaseResponseKt.getCommerceJson();
                    AMSAnyMap.toJson$default(orThrow, null, 1, null);
                    C19249c c19249c = commerceJson.f60461b;
                    C19981l.m26530l();
                    throw null;
                } catch (AMSException e10) {
                    expectedFailure2 = companion.failure(e10);
                    return companion.failure(new CommerceException(str, (CommerceBaseResponse) expectedFailure2.getOrNull(), null, null, aMSExceptionSuccessfulStatusCodeOrError$AMSKit_fullRelease, 12, null));
                } catch (Throwable th2) {
                    expectedFailure2 = companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C19976g) null));
                    return companion.failure(new CommerceException(str, (CommerceBaseResponse) expectedFailure2.getOrNull(), null, null, aMSExceptionSuccessfulStatusCodeOrError$AMSKit_fullRelease, 12, null));
                }
            }
            Expected.Companion companion3 = Expected.INSTANCE;
            try {
                AMSAnyMap orThrow2 = response.getDecodedObject().getOrThrow();
                AbstractC18808c commerceJson2 = CommerceBaseResponseKt.getCommerceJson();
                AMSAnyMap.toJson$default(orThrow2, null, 1, null);
                C19249c c19249c2 = commerceJson2.f60461b;
                C19981l.m26530l();
                throw null;
            } catch (AMSException e11) {
                expectedFailure = companion3.failure(e11);
                if (expectedFailure instanceof Expected.Success) {
                    if (expectedFailure instanceof Expected.Failure) {
                        throw new C8537n();
                    }
                    ((Expected.Failure) expectedFailure).getException();
                    return Expected.INSTANCE.failure(new CommerceException(lazyMessage.invoke() + " json parse failed. HTTP status code = " + response.getStatusCode(), null, null, c15897x3f4a16ec.invoke(), null, 22, null));
                }
                commerceBaseResponse = (CommerceBaseResponse) ((Expected.Success) expectedFailure).getValue();
                if (commerceBaseResponse.hasError()) {
                    return Expected.INSTANCE.success(commerceBaseResponse);
                }
                Expected.Companion companion4 = Expected.INSTANCE;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(lazyMessage.invoke());
                sb2.append(" failed ");
                sb2.append(commerceBaseResponse.getError());
                sb2.append("/[");
                CommerceError[] errors = commerceBaseResponse.getErrors();
                return companion4.failure(new CommerceException(C1787a.m3020f(sb2, errors != null ? C10075n.m14368b0(errors, null, null, null, null, 63) : null, ']'), commerceBaseResponse, null, c15897x3f4a16ec.invoke(), null, 20, null));
            } catch (Throwable th3) {
                expectedFailure = companion3.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th3, (AMSAnyMap) null, 40, (C19976g) null));
                if (expectedFailure instanceof Expected.Success) {
                    if (expectedFailure instanceof Expected.Failure) {
                        throw new C8537n();
                    }
                    ((Expected.Failure) expectedFailure).getException();
                    return Expected.INSTANCE.failure(new CommerceException(lazyMessage.invoke() + " json parse failed. HTTP status code = " + response.getStatusCode(), null, null, c15897x3f4a16ec.invoke(), null, 22, null));
                }
                commerceBaseResponse = (CommerceBaseResponse) ((Expected.Success) expectedFailure).getValue();
                if (commerceBaseResponse.hasError()) {
                    return Expected.INSTANCE.success(commerceBaseResponse);
                }
                Expected.Companion companion5 = Expected.INSTANCE;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(lazyMessage.invoke());
                sb3.append(" failed ");
                sb3.append(commerceBaseResponse.getError());
                sb3.append("/[");
                CommerceError[] errors2 = commerceBaseResponse.getErrors();
                if (errors2 != null) {
                }
                return companion5.failure(new CommerceException(C1787a.m3020f(sb3, errors2 != null ? C10075n.m14368b0(errors2, null, null, null, null, 63) : null, ']'), commerceBaseResponse, null, c15897x3f4a16ec.invoke(), null, 20, null));
            }
        }

        public final InterfaceC10091c<CommerceBaseResponse> serializer() {
            return CommerceBaseResponse$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public CommerceBaseResponse() {
        this((Integer) null, (CommerceError[]) null, (String) null, (ErrorDialog) null, 15, (C19976g) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC10091c _childSerializers$_anonymous_() {
        return new C18554i0(C19965G.f64588a.mo26494b(CommerceError.class), CommerceError$$serializer.INSTANCE);
    }

    public static final /* synthetic */ void write$Self(CommerceBaseResponse self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC8534k<InterfaceC10091c<Object>>[] interfaceC8534kArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.responseCode != null) {
            output.mo3434Z(serialDesc, 0, C18521J.f59822a, self.responseCode);
        }
        if (output.mo24452u0(serialDesc) || self.errors != null) {
            output.mo3434Z(serialDesc, 1, interfaceC8534kArr[1].getValue(), self.errors);
        }
        if (output.mo24452u0(serialDesc) || self.error != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.error);
        }
        if (!output.mo24452u0(serialDesc) && self.dialog == null) {
            return;
        }
        output.mo3434Z(serialDesc, 3, ErrorDialog$$serializer.INSTANCE, self.dialog);
    }

    public final ErrorDialog getDialog() {
        return this.dialog;
    }

    public final String getError() {
        return this.error;
    }

    public final CommerceError[] getErrors() {
        return this.errors;
    }

    public final Integer getResponseCode() {
        return this.responseCode;
    }

    public final String getUserPresentableError() {
        return this.error;
    }

    public final boolean hasError() {
        if (this.error == null) {
            CommerceError[] commerceErrorArr = this.errors;
            if (commerceErrorArr != null) {
                if (!(commerceErrorArr.length == 0)) {
                }
            }
            return false;
        }
        return true;
    }

    public /* synthetic */ CommerceBaseResponse(int i10, Integer num, CommerceError[] commerceErrorArr, String str, ErrorDialog errorDialog, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.responseCode = null;
        } else {
            this.responseCode = num;
        }
        if ((i10 & 2) == 0) {
            this.errors = null;
        } else {
            this.errors = commerceErrorArr;
        }
        if ((i10 & 4) == 0) {
            this.error = null;
        } else {
            this.error = str;
        }
        if ((i10 & 8) == 0) {
            this.dialog = null;
        } else {
            this.dialog = errorDialog;
        }
    }

    public CommerceBaseResponse(Integer num, CommerceError[] commerceErrorArr, String str, ErrorDialog errorDialog) {
        this.responseCode = num;
        this.errors = commerceErrorArr;
        this.error = str;
        this.dialog = errorDialog;
    }

    public /* synthetic */ CommerceBaseResponse(Integer num, CommerceError[] commerceErrorArr, String str, ErrorDialog errorDialog, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : commerceErrorArr, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : errorDialog);
    }
}
