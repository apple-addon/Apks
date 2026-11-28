package com.apple.android.music.commerce.billing.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\f\u001a\u00020\u000b2\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;", "Lcom/apple/android/music/commerce/billing/network/ITunesRetrofitApi;", "Ly9/k;", "okHttpService", "<init>", "(Ly9/k;)V", "", "", "headerParams", "clientId", "scope", "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;", "getBabyToken", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ly9/k;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ITunesOkHttpApiImpl implements com.apple.android.music.commerce.billing.network.ITunesRetrofitApi {
    public static final int $stable = 8;
    private final p495y9.k okHttpService;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl", f = "ITunesOkHttpApiImpl.kt", l = {60, 75, 78, 78}, m = "getBabyToken")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl this$0;

        public AnonymousClass1(com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.getBabyToken(r0, r0, r0, r1)
                return r1
        }
    }

    public ITunesOkHttpApiImpl(p495y9.k r2) {
            r1 = this;
            java.lang.String r0 = "okHttpService"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.okHttpService = r2
            return
    }

    @Override // com.apple.android.music.commerce.billing.network.ITunesRetrofitApi
    public java.lang.Object getBabyToken(java.util.Map<java.lang.String, java.lang.String> r18, java.lang.String r19, java.lang.String r20, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse> r21) {
            r17 = this;
            r0 = r17
            r1 = r19
            r2 = r20
            r3 = r21
            boolean r4 = r3 instanceof com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl.AnonymousClass1
            if (r4 == 0) goto L1c
            r4 = r3
            com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$1 r4 = (com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl.AnonymousClass1) r4
            int r5 = r4.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.label = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$1 r4 = new com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.result
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.label
            java.lang.String r13 = "POST"
            r14 = 4
            r15 = 3
            r6 = 2
            r7 = 1
            if (r5 == 0) goto L85
            if (r5 == r7) goto L70
            if (r5 == r6) goto L50
            if (r5 == r15) goto L49
            if (r5 == r14) goto L40
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L40:
            java.lang.Object r0 = r12.L$0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L1da
        L49:
            java.lang.Object r0 = r12.L$0
            p020ai.r.b(r3)
            goto L196
        L50:
            java.lang.Object r0 = r12.L$2
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.Object r0 = r12.L$1
            r2 = r0
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r0 = r12.L$0
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L66 java.lang.Exception -> L6b
            r0 = r2
            r2 = 0
            goto L164
        L66:
            r0 = move-exception
            r3 = r2
            r2 = 0
            goto L1ad
        L6b:
            r0 = move-exception
            r3 = r2
            r2 = 0
            goto L1a3
        L70:
            java.lang.Object r0 = r12.L$2
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r12.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r12.L$0
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r5 = r3
            r3 = r6
            r6 = r2
            r2 = 0
            goto L132
        L85:
            p020ai.r.b(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.lang.String r9 = "client_id"
            java.lang.String r10 = "value"
            kotlin.jvm.internal.l.g(r1, r10)
            r11 = 0
            java.lang.String r6 = " \"':;<=>@[]^`{}|/\\?#&!$(),~"
            r8 = 91
            java.lang.String r9 = jk.u.b.a(r11, r11, r8, r9, r6)
            r3.add(r9)
            java.lang.String r1 = jk.u.b.a(r11, r11, r8, r1, r6)
            r5.add(r1)
            java.lang.String r1 = "scope"
            kotlin.jvm.internal.l.g(r2, r10)
            java.lang.String r1 = jk.u.b.a(r11, r11, r8, r1, r6)
            r3.add(r1)
            java.lang.String r1 = jk.u.b.a(r11, r11, r8, r2, r6)
            r5.add(r1)
            jk.q r11 = new jk.q
            r11.<init>(r3, r5)
            x9.d1 r1 = p474x9.C6790d1.f83404a
            y9.k r5 = r0.okHttpService
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto Ld7
            java.lang.String r0 = r0.getDirectAuthorizationCodeUrl()
            if (r0 != 0) goto Ld5
            goto Ld7
        Ld5:
            r6 = r0
            goto Lda
        Ld7:
            java.lang.String r0 = "https://auth.itunes.apple.com/auth/v1/oauth/direct-authorization-code"
            goto Ld5
        Lda:
            java.lang.String r0 = "POST "
            java.lang.String r0 = r0.concat(r6)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r18 == 0) goto L114
            java.util.Set r2 = r18.entrySet()
            java.util.Iterator r2 = r2.iterator()
        Lef:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L114
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r8 = r3.getKey()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r3 = r3.getValue()
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto Lef
            boolean r10 = Gj.A.Q(r3)
            if (r10 == 0) goto L110
            goto Lef
        L110:
            r9.put(r8, r3)
            goto Lef
        L114:
            r1.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            r12.L$0 = r1
            java.lang.String r2 = "POST"
            r12.L$1 = r2
            r12.L$2 = r0
            r12.label = r7
            r8 = 1
            r10 = 0
            r7 = r2
            r2 = 0
            r3 = 2
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto L130
            goto L1d9
        L130:
            r6 = r1
            r1 = r7
        L132:
            jk.D r5 = (jk.D) r5
            if (r5 == 0) goto L147
            int r7 = r5.f61296d     // Catch: java.lang.Throwable -> L19f java.lang.Exception -> L1a1
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L19f java.lang.Exception -> L1a1
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L19f java.lang.Exception -> L1a1
            goto L148
        L13e:
            r3 = r1
            r1 = r5
            r5 = r6
            goto L1ad
        L143:
            r3 = r1
            r1 = r5
            r5 = r6
            goto L1a3
        L147:
            r8 = r2
        L148:
            Xj.c r7 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L19f java.lang.Exception -> L1a1
            Xj.b r7 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L19f java.lang.Exception -> L1a1
            com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1 r9 = new com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1     // Catch: java.lang.Throwable -> L19f java.lang.Exception -> L1a1
            r9.<init>(r5, r0, r8, r2)     // Catch: java.lang.Throwable -> L19f java.lang.Exception -> L1a1
            r12.L$0 = r6     // Catch: java.lang.Throwable -> L19f java.lang.Exception -> L1a1
            r12.L$1 = r1     // Catch: java.lang.Throwable -> L19f java.lang.Exception -> L1a1
            r12.L$2 = r5     // Catch: java.lang.Throwable -> L19f java.lang.Exception -> L1a1
            r12.label = r3     // Catch: java.lang.Throwable -> L19f java.lang.Exception -> L1a1
            java.lang.Object r3 = Nj.C1699g.f(r7, r9, r12)     // Catch: java.lang.Throwable -> L19f java.lang.Exception -> L1a1
            if (r3 != r4) goto L161
            goto L1d9
        L161:
            r0 = r1
            r1 = r5
            r5 = r6
        L164:
            boolean r0 = r13.equals(r0)
            if (r0 == 0) goto L199
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L199
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$2 r5 = new com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$2
            r5.<init>(r1, r2)
            r12.L$0 = r3
            r12.L$1 = r2
            r12.L$2 = r2
            r12.label = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L191
            goto L1d9
        L191:
            r16 = r3
            r3 = r0
            r0 = r16
        L196:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L199:
            if (r1 == 0) goto L19e
            r1.close()
        L19e:
            return r3
        L19f:
            r0 = move-exception
            goto L13e
        L1a1:
            r0 = move-exception
            goto L143
        L1a3:
            r5.getClass()     // Catch: java.lang.Throwable -> L1ac
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L1ac
            r0.getMessage()     // Catch: java.lang.Throwable -> L1ac
            throw r0     // Catch: java.lang.Throwable -> L1ac
        L1ac:
            r0 = move-exception
        L1ad:
            boolean r3 = r13.equals(r3)
            if (r3 == 0) goto L1dd
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L1dd
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$3 r5 = new com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$3
            r5.<init>(r1, r2)
            r12.L$0 = r0
            r12.L$1 = r2
            r12.L$2 = r2
            r12.label = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L1da
        L1d9:
            return r4
        L1da:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1e2
        L1dd:
            if (r1 == 0) goto L1e2
            r1.close()
        L1e2:
            throw r0
    }
}
