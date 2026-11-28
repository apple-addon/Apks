package com.apple.mediaservices.amskit.purchase.commerceapi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a1\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;", "T", "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;", "Lkotlin/Function0;", "", "lazyMessage", "requireSuccessfulCommerceResponse", "(Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;Loi/a;)Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;", "Lgk/c;", "commerceJson", "Lgk/c;", "getCommerceJson", "()Lgk/c;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CommerceBaseResponseKt {
    private static final gk.AbstractC5005c commerceJson = null;

    static {
            Bc.d r0 = new Bc.d
            r1 = 2
            r0.<init>(r1)
            gk.r r0 = gk.s.a(r0)
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponseKt.commerceJson = r0
            return
    }

    public static /* synthetic */ kotlin.Unit a(gk.g r0) {
            kotlin.Unit r0 = commerceJson$lambda$0(r0)
            return r0
    }

    private static final kotlin.Unit commerceJson$lambda$0(gk.g r1) {
            java.lang.String r0 = "$this$Json"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1
            r1.f58912c = r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static final gk.AbstractC5005c getCommerceJson() {
            gk.c r0 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponseKt.commerceJson
            return r0
    }

    public static final <T extends com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse> com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Result requireSuccessfulCommerceResponse(com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Result r20, p308oi.a<java.lang.String> r21) {
            r1 = r20
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "lazyMessage"
            r2 = r21
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$Companion r0 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse.Companion
            com.apple.mediaservices.amskit.network.HTTPResponse r3 = r1.getHttpResponse()
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1 r4 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1
            r4.<init>(r3)
            com.apple.mediaservices.amskit.AMSException r10 = r3.successfulStatusCodeOrError$AMSKit_fullRelease()
            r0 = 1
            r5 = 0
            if (r10 == 0) goto L85
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "Response returned unsuccessful status code "
            r4.<init>(r6)
            int r6 = r3.getStatusCode()
            r4.append(r6)
            java.lang.String r6 = r4.toString()
            com.apple.mediaservices.amskit.bindings.Expected r3 = r3.getDecodedObject()     // Catch: java.lang.Throwable -> L4f com.apple.mediaservices.amskit.AMSException -> L51
            java.lang.Object r3 = r3.getOrThrow()     // Catch: java.lang.Throwable -> L4f com.apple.mediaservices.amskit.AMSException -> L51
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r3     // Catch: java.lang.Throwable -> L4f com.apple.mediaservices.amskit.AMSException -> L51
            gk.c r4 = getCommerceJson()     // Catch: java.lang.Throwable -> L4f com.apple.mediaservices.amskit.AMSException -> L51
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r3, r5, r0, r5)     // Catch: java.lang.Throwable -> L4f com.apple.mediaservices.amskit.AMSException -> L51
            ik.c r0 = r4.f58901b     // Catch: java.lang.Throwable -> L4f com.apple.mediaservices.amskit.AMSException -> L51
            kotlin.jvm.internal.l.l()     // Catch: java.lang.Throwable -> L4f com.apple.mediaservices.amskit.AMSException -> L51
            throw r5     // Catch: java.lang.Throwable -> L4f com.apple.mediaservices.amskit.AMSException -> L51
        L4c:
            r16 = r0
            goto L53
        L4f:
            r0 = move-exception
            goto L4c
        L51:
            r0 = move-exception
            goto L6a
        L53:
            com.apple.mediaservices.amskit.AMSException r11 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r12 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
            com.apple.mediaservices.amskit.AMSException$Category r13 = com.apple.mediaservices.amskit.AMSException.Category.Jni
            r15 = 0
            r17 = 0
            java.lang.String r14 = "unknown jni error"
            r18 = 40
            r19 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r2.failure(r11)
            goto L6e
        L6a:
            com.apple.mediaservices.amskit.bindings.Expected r0 = r2.failure(r0)
        L6e:
            java.lang.Object r0 = r0.getOrNull()
            r7 = r0
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse r7 = (com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse) r7
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException r5 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException
            r11 = 12
            r12 = 0
            r8 = 0
            r9 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r2.failure(r5)
            goto L163
        L85:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r6 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r7 = r3.getDecodedObject()     // Catch: java.lang.Throwable -> La0 com.apple.mediaservices.amskit.AMSException -> La2
            java.lang.Object r7 = r7.getOrThrow()     // Catch: java.lang.Throwable -> La0 com.apple.mediaservices.amskit.AMSException -> La2
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r7 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r7     // Catch: java.lang.Throwable -> La0 com.apple.mediaservices.amskit.AMSException -> La2
            gk.c r8 = getCommerceJson()     // Catch: java.lang.Throwable -> La0 com.apple.mediaservices.amskit.AMSException -> La2
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r7, r5, r0, r5)     // Catch: java.lang.Throwable -> La0 com.apple.mediaservices.amskit.AMSException -> La2
            ik.c r0 = r8.f58901b     // Catch: java.lang.Throwable -> La0 com.apple.mediaservices.amskit.AMSException -> La2
            kotlin.jvm.internal.l.l()     // Catch: java.lang.Throwable -> La0 com.apple.mediaservices.amskit.AMSException -> La2
            throw r5     // Catch: java.lang.Throwable -> La0 com.apple.mediaservices.amskit.AMSException -> La2
        L9e:
            r12 = r0
            goto La4
        La0:
            r0 = move-exception
            goto L9e
        La2:
            r0 = move-exception
            goto Lb9
        La4:
            com.apple.mediaservices.amskit.AMSException r7 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r8 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
            com.apple.mediaservices.amskit.AMSException$Category r9 = com.apple.mediaservices.amskit.AMSException.Category.Jni
            r11 = 0
            r13 = 0
            java.lang.String r10 = "unknown jni error"
            r14 = 40
            r15 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r6.failure(r7)
            goto Lbd
        Lb9:
            com.apple.mediaservices.amskit.bindings.Expected r0 = r6.failure(r0)
        Lbd:
            boolean r6 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r6 == 0) goto L124
            com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0
            java.lang.Object r0 = r0.getValue()
            r8 = r0
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse r8 = (com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse) r8
            boolean r0 = r8.hasError()
            if (r0 == 0) goto L11d
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.Object r2 = r2.invoke()
            java.lang.String r2 = (java.lang.String) r2
            r3.append(r2)
            java.lang.String r2 = " failed "
            r3.append(r2)
            java.lang.String r2 = r8.getError()
            r3.append(r2)
            java.lang.String r2 = "/["
            r3.append(r2)
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError[] r9 = r8.getErrors()
            if (r9 == 0) goto L101
            r12 = 0
            r13 = 0
            r10 = 0
            r11 = 0
            r14 = 63
            java.lang.String r5 = p042bi.n.b0(r9, r10, r11, r12, r13, r14)
        L101:
            r2 = 93
            java.lang.String r7 = H.C1151a.f(r3, r5, r2)
            java.lang.Object r2 = r4.invoke()
            r10 = r2
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r10 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r10
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException r6 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException
            r9 = 0
            r11 = 0
            r12 = 20
            r13 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.failure(r6)
            goto L163
        L11d:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.success(r8)
            goto L163
        L124:
            boolean r5 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r5 == 0) goto L167
            com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0
            r0.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException r5 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.Object r2 = r2.invoke()
            java.lang.String r2 = (java.lang.String) r2
            r6.append(r2)
            java.lang.String r2 = " json parse failed. HTTP status code = "
            r6.append(r2)
            int r2 = r3.getStatusCode()
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            java.lang.Object r2 = r4.invoke()
            r9 = r2
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r9 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r9
            r8 = 0
            r10 = 0
            r7 = 0
            r11 = 22
            r12 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.failure(r5)
        L163:
            r0.getOrThrow()
            return r1
        L167:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }
}
