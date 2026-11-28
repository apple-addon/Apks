package com.apple.mediaservices.amskit.purchase.commerceapi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0017\u0018\u0000 *2\u00020\u0001:\u0002*+B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBI\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010'R\u0013\u0010)\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b(\u0010$¨\u0006,"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;", "", "", "responseCode", "", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;", "errors", "", "error", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;", "dialog", "<init>", "(Ljava/lang/Integer;[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lek/b;Ldk/e;)V", "", "hasError", "()Z", "Ljava/lang/Integer;", "getResponseCode", "()Ljava/lang/Integer;", "[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;", "getErrors", "()[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;", "Ljava/lang/String;", "getError", "()Ljava/lang/String;", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;", "getDialog", "()Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;", "getUserPresentableError", "userPresentableError", "Companion", "$serializer", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public class CommerceBaseResponse {
    private static final p020ai.k<p044bk.c<java.lang.Object>>[] $childSerializers = null;
    public static final com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse.Companion Companion = null;
    private final com.apple.mediaservices.amskit.purchase.commerceapi.ErrorDialog dialog;
    private final java.lang.String error;
    private final com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError[] errors;
    private final java.lang.Integer responseCode;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082\b¢\u0006\u0004\b\t\u0010\nJ;\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;", "T", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "response", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "parseJson", "(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lkotlin/Function0;", "", "lazyMessage", "parseFromSuccessfulResponse$AMSKit_fullRelease", "(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Loi/a;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "parseFromSuccessfulResponse", "Lbk/c;", "serializer", "()Lbk/c;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private final <T extends com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse> com.apple.mediaservices.amskit.bindings.Expected<T> parseJson(com.apple.mediaservices.amskit.network.HTTPResponse r10) {
                r9 = this;
                com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.bindings.Expected r10 = r10.getDecodedObject()     // Catch: java.lang.Throwable -> L1d com.apple.mediaservices.amskit.AMSException -> L20
                java.lang.Object r10 = r10.getOrThrow()     // Catch: java.lang.Throwable -> L1d com.apple.mediaservices.amskit.AMSException -> L20
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r10 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r10     // Catch: java.lang.Throwable -> L1d com.apple.mediaservices.amskit.AMSException -> L20
                gk.c r0 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponseKt.getCommerceJson()     // Catch: java.lang.Throwable -> L1d com.apple.mediaservices.amskit.AMSException -> L20
                r1 = 1
                r2 = 0
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r10, r2, r1, r2)     // Catch: java.lang.Throwable -> L1d com.apple.mediaservices.amskit.AMSException -> L20
                ik.c r10 = r0.f58901b     // Catch: java.lang.Throwable -> L1d com.apple.mediaservices.amskit.AMSException -> L20
                kotlin.jvm.internal.l.l()     // Catch: java.lang.Throwable -> L1d com.apple.mediaservices.amskit.AMSException -> L20
                throw r2     // Catch: java.lang.Throwable -> L1d com.apple.mediaservices.amskit.AMSException -> L20
            L1b:
                r5 = r10
                goto L23
            L1d:
                r0 = move-exception
                r10 = r0
                goto L1b
            L20:
                r0 = move-exception
                r10 = r0
                goto L38
            L23:
                com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
                com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Jni
                r4 = 0
                r6 = 0
                java.lang.String r3 = "unknown jni error"
                r7 = 40
                r8 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r0)
                goto L3c
            L38:
                com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r10)
            L3c:
                return r9
        }

        public final <T extends com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse> com.apple.mediaservices.amskit.bindings.Expected<T> parseFromSuccessfulResponse$AMSKit_fullRelease(com.apple.mediaservices.amskit.network.HTTPResponse r20, p308oi.a<java.lang.String> r21) {
                r19 = this;
                r1 = r20
                java.lang.String r0 = "response"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "lazyMessage"
                r2 = r21
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1 r3 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1
                r3.<init>(r1)
                com.apple.mediaservices.amskit.AMSException r9 = r1.successfulStatusCodeOrError$AMSKit_fullRelease()
                r0 = 1
                r4 = 0
                if (r9 == 0) goto L7f
                com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r5 = "Response returned unsuccessful status code "
                r3.<init>(r5)
                int r5 = r1.getStatusCode()
                r3.append(r5)
                java.lang.String r5 = r3.toString()
                com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$Companion r3 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse.Companion
                com.apple.mediaservices.amskit.bindings.Expected r1 = r1.getDecodedObject()     // Catch: java.lang.Throwable -> L4a com.apple.mediaservices.amskit.AMSException -> L4c
                java.lang.Object r1 = r1.getOrThrow()     // Catch: java.lang.Throwable -> L4a com.apple.mediaservices.amskit.AMSException -> L4c
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r1     // Catch: java.lang.Throwable -> L4a com.apple.mediaservices.amskit.AMSException -> L4c
                gk.c r3 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponseKt.getCommerceJson()     // Catch: java.lang.Throwable -> L4a com.apple.mediaservices.amskit.AMSException -> L4c
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r1, r4, r0, r4)     // Catch: java.lang.Throwable -> L4a com.apple.mediaservices.amskit.AMSException -> L4c
                ik.c r0 = r3.f58901b     // Catch: java.lang.Throwable -> L4a com.apple.mediaservices.amskit.AMSException -> L4c
                kotlin.jvm.internal.l.l()     // Catch: java.lang.Throwable -> L4a com.apple.mediaservices.amskit.AMSException -> L4c
                throw r4     // Catch: java.lang.Throwable -> L4a com.apple.mediaservices.amskit.AMSException -> L4c
            L48:
                r15 = r0
                goto L4e
            L4a:
                r0 = move-exception
                goto L48
            L4c:
                r0 = move-exception
                goto L65
            L4e:
                com.apple.mediaservices.amskit.AMSException r10 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r11 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
                com.apple.mediaservices.amskit.AMSException$Category r12 = com.apple.mediaservices.amskit.AMSException.Category.Jni
                r14 = 0
                r16 = 0
                java.lang.String r13 = "unknown jni error"
                r17 = 40
                r18 = 0
                r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
                com.apple.mediaservices.amskit.bindings.Expected r0 = r2.failure(r10)
                goto L69
            L65:
                com.apple.mediaservices.amskit.bindings.Expected r0 = r2.failure(r0)
            L69:
                java.lang.Object r0 = r0.getOrNull()
                r6 = r0
                com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse r6 = (com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse) r6
                com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException r4 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException
                r10 = 12
                r11 = 0
                r7 = 0
                r8 = 0
                r4.<init>(r5, r6, r7, r8, r9, r10, r11)
                com.apple.mediaservices.amskit.bindings.Expected r0 = r2.failure(r4)
                return r0
            L7f:
                com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.bindings.Expected r6 = r1.getDecodedObject()     // Catch: java.lang.Throwable -> L9a com.apple.mediaservices.amskit.AMSException -> L9c
                java.lang.Object r6 = r6.getOrThrow()     // Catch: java.lang.Throwable -> L9a com.apple.mediaservices.amskit.AMSException -> L9c
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r6 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r6     // Catch: java.lang.Throwable -> L9a com.apple.mediaservices.amskit.AMSException -> L9c
                gk.c r7 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponseKt.getCommerceJson()     // Catch: java.lang.Throwable -> L9a com.apple.mediaservices.amskit.AMSException -> L9c
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r6, r4, r0, r4)     // Catch: java.lang.Throwable -> L9a com.apple.mediaservices.amskit.AMSException -> L9c
                ik.c r0 = r7.f58901b     // Catch: java.lang.Throwable -> L9a com.apple.mediaservices.amskit.AMSException -> L9c
                kotlin.jvm.internal.l.l()     // Catch: java.lang.Throwable -> L9a com.apple.mediaservices.amskit.AMSException -> L9c
                throw r4     // Catch: java.lang.Throwable -> L9a com.apple.mediaservices.amskit.AMSException -> L9c
            L98:
                r11 = r0
                goto L9e
            L9a:
                r0 = move-exception
                goto L98
            L9c:
                r0 = move-exception
                goto Lb3
            L9e:
                com.apple.mediaservices.amskit.AMSException r6 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r7 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
                com.apple.mediaservices.amskit.AMSException$Category r8 = com.apple.mediaservices.amskit.AMSException.Category.Jni
                r10 = 0
                r12 = 0
                java.lang.String r9 = "unknown jni error"
                r13 = 40
                r14 = 0
                r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14)
                com.apple.mediaservices.amskit.bindings.Expected r0 = r5.failure(r6)
                goto Lb7
            Lb3:
                com.apple.mediaservices.amskit.bindings.Expected r0 = r5.failure(r0)
            Lb7:
                boolean r5 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r5 == 0) goto L11e
                com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0
                java.lang.Object r0 = r0.getValue()
                r7 = r0
                com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse r7 = (com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse) r7
                boolean r0 = r7.hasError()
                if (r0 == 0) goto L117
                com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.Object r2 = r2.invoke()
                java.lang.String r2 = (java.lang.String) r2
                r1.append(r2)
                java.lang.String r2 = " failed "
                r1.append(r2)
                java.lang.String r2 = r7.getError()
                r1.append(r2)
                java.lang.String r2 = "/["
                r1.append(r2)
                com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError[] r8 = r7.getErrors()
                if (r8 == 0) goto Lfb
                r11 = 0
                r12 = 0
                r9 = 0
                r10 = 0
                r13 = 63
                java.lang.String r4 = p042bi.n.b0(r8, r9, r10, r11, r12, r13)
            Lfb:
                r2 = 93
                java.lang.String r6 = H.C1151a.f(r1, r4, r2)
                java.lang.Object r1 = r3.invoke()
                r9 = r1
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r9 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r9
                com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException r5 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException
                r8 = 0
                r10 = 0
                r11 = 20
                r12 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11, r12)
                com.apple.mediaservices.amskit.bindings.Expected r0 = r0.failure(r5)
                return r0
            L117:
                com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.bindings.Expected r0 = r0.success(r7)
                return r0
            L11e:
                boolean r4 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r4 == 0) goto L15e
                com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0
                r0.getException()
                com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException r4 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.Object r2 = r2.invoke()
                java.lang.String r2 = (java.lang.String) r2
                r5.append(r2)
                java.lang.String r2 = " json parse failed. HTTP status code = "
                r5.append(r2)
                int r1 = r1.getStatusCode()
                r5.append(r1)
                java.lang.String r5 = r5.toString()
                java.lang.Object r1 = r3.invoke()
                r8 = r1
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r8 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r8
                r7 = 0
                r9 = 0
                r6 = 0
                r10 = 22
                r11 = 0
                r4.<init>(r5, r6, r7, r8, r9, r10, r11)
                com.apple.mediaservices.amskit.bindings.Expected r0 = r0.failure(r4)
                return r0
            L15e:
                ai.n r0 = new ai.n
                r0.<init>()
                throw r0
        }

        public final p044bk.c<com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse> serializer() {
                r0 = this;
                com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$$serializer r0 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            r0 = 4
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$Companion r1 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$Companion
            r2 = 0
            r1.<init>(r2)
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse.Companion = r1
            ai.m r1 = p020ai.m.PUBLICATION
            Rb.e r3 = new Rb.e
            r3.<init>(r0)
            ai.k r1 = p020ai.l.a(r1, r3)
            ai.k[] r0 = new p020ai.k[r0]
            r3 = 0
            r0[r3] = r2
            r3 = 1
            r0[r3] = r1
            r1 = 2
            r0[r1] = r2
            r1 = 3
            r0[r1] = r2
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse.$childSerializers = r0
            return
    }

    public CommerceBaseResponse() {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public /* synthetic */ CommerceBaseResponse(int r2, java.lang.Integer r3, com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError[] r4, java.lang.String r5, com.apple.mediaservices.amskit.purchase.commerceapi.ErrorDialog r6, fk.k0 r7) {
            r1 = this;
            r1.<init>()
            r7 = r2 & 1
            r0 = 0
            if (r7 != 0) goto Lb
            r1.responseCode = r0
            goto Ld
        Lb:
            r1.responseCode = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.errors = r0
            goto L16
        L14:
            r1.errors = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.error = r0
            goto L1f
        L1d:
            r1.error = r5
        L1f:
            r2 = r2 & 8
            if (r2 != 0) goto L26
            r1.dialog = r0
            return
        L26:
            r1.dialog = r6
            return
    }

    public CommerceBaseResponse(java.lang.Integer r1, com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError[] r2, java.lang.String r3, com.apple.mediaservices.amskit.purchase.commerceapi.ErrorDialog r4) {
            r0 = this;
            r0.<init>()
            r0.responseCode = r1
            r0.errors = r2
            r0.error = r3
            r0.dialog = r4
            return
    }

    public /* synthetic */ CommerceBaseResponse(java.lang.Integer r2, com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError[] r3, java.lang.String r4, com.apple.mediaservices.amskit.purchase.commerceapi.ErrorDialog r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r7 = r6 & 4
            if (r7 == 0) goto L10
            r4 = r0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            r5 = r0
        L15:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    private static final p044bk.c _childSerializers$_anonymous_() {
            fk.i0 r0 = new fk.i0
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError> r2 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError.class
            vi.d r1 = r1.b(r2)
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError$$serializer r2 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError$$serializer.INSTANCE
            r0.<init>(r1, r2)
            return r0
    }

    public static /* synthetic */ p044bk.c a() {
            bk.c r0 = _childSerializers$_anonymous_()
            return r0
    }

    public static final /* synthetic */ p020ai.k[] access$get$childSerializers$cp() {
            ai.k<bk.c<java.lang.Object>>[] r0 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self(com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse r4, ek.b r5, p088dk.e r6) {
            ai.k<bk.c<java.lang.Object>>[] r0 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.Integer r1 = r4.responseCode
            if (r1 == 0) goto L15
        Ld:
            fk.J r1 = fk.J.f58272a
            java.lang.Integer r2 = r4.responseCode
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError[] r1 = r4.errors
            if (r1 == 0) goto L2e
        L20:
            r1 = 1
            r0 = r0[r1]
            java.lang.Object r0 = r0.getValue()
            bk.j r0 = (p044bk.j) r0
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError[] r2 = r4.errors
            r5.Z(r6, r1, r0, r2)
        L2e:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L35
            goto L39
        L35:
            java.lang.String r0 = r4.error
            if (r0 == 0) goto L41
        L39:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r4.error
            r2 = 2
            r5.Z(r6, r2, r0, r1)
        L41:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L48
            goto L4c
        L48:
            com.apple.mediaservices.amskit.purchase.commerceapi.ErrorDialog r0 = r4.dialog
            if (r0 == 0) goto L54
        L4c:
            com.apple.mediaservices.amskit.purchase.commerceapi.ErrorDialog$$serializer r0 = com.apple.mediaservices.amskit.purchase.commerceapi.ErrorDialog$$serializer.INSTANCE
            com.apple.mediaservices.amskit.purchase.commerceapi.ErrorDialog r4 = r4.dialog
            r1 = 3
            r5.Z(r6, r1, r0, r4)
        L54:
            return
    }

    public final com.apple.mediaservices.amskit.purchase.commerceapi.ErrorDialog getDialog() {
            r0 = this;
            com.apple.mediaservices.amskit.purchase.commerceapi.ErrorDialog r0 = r0.dialog
            return r0
    }

    public final java.lang.String getError() {
            r0 = this;
            java.lang.String r0 = r0.error
            return r0
    }

    public final com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError[] getErrors() {
            r0 = this;
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError[] r0 = r0.errors
            return r0
    }

    public final java.lang.Integer getResponseCode() {
            r0 = this;
            java.lang.Integer r0 = r0.responseCode
            return r0
    }

    public final java.lang.String getUserPresentableError() {
            r0 = this;
            java.lang.String r0 = r0.error
            return r0
    }

    public final boolean hasError() {
            r2 = this;
            java.lang.String r0 = r2.error
            r1 = 1
            if (r0 != 0) goto L15
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError[] r2 = r2.errors
            r0 = 0
            if (r2 == 0) goto L14
            int r2 = r2.length
            if (r2 != 0) goto Lf
            r2 = r1
            goto L10
        Lf:
            r2 = r0
        L10:
            r2 = r2 ^ r1
            if (r2 != r1) goto L14
            goto L15
        L14:
            return r0
        L15:
            return r1
    }
}
