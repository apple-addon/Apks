package com.apple.android.music.playback.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\u001a(\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\t\u001a\u00020\b2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Llb/b;", "", "", "", "flagsToUpdate", "Lcom/apple/android/music/playback/lease/model/AccountFlagsStatus;", "updateAccountFlags", "(Llb/b;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "createRequestBody", "(Ljava/util/Map;)[B", "TAG", "Ljava/lang/String;", "SV_MediaPlayback_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UpdateAccountFlagRequestKt {
    private static final java.lang.String TAG = "UpdateAccountFlagRequest";

    /* JADX INFO: renamed from: com.apple.android.music.playback.lease.UpdateAccountFlagRequestKt$updateAccountFlags$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.lease.UpdateAccountFlagRequestKt", f = "UpdateAccountFlagRequest.kt", l = {23}, m = "updateAccountFlags")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;

        public AnonymousClass1(kotlin.coroutines.Continuation<? super com.apple.android.music.playback.lease.UpdateAccountFlagRequestKt.AnonymousClass1> r1) {
                r0 = this;
                r0.<init>(r1)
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
                r2 = 0
                java.lang.Object r1 = com.apple.android.music.playback.lease.UpdateAccountFlagRequestKt.updateAccountFlags(r2, r2, r1)
                return r1
        }
    }

    private static final byte[] createRequestBody(java.util.Map<java.lang.String, java.lang.Boolean> r2) {
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "flags"
            r0.<init>(r1, r2)
            java.util.Map r2 = p042bi.G.o(r0)
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            java.lang.String r2 = r0.toJson(r2)
            java.lang.String r0 = "toJson(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b
            byte[] r2 = r2.getBytes(r0)
            java.lang.String r0 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }

    public static final java.lang.Object updateAccountFlags(p243lb.b r6, java.util.Map<java.lang.String, java.lang.Boolean> r7, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.lease.model.AccountFlagsStatus> r8) {
            boolean r6 = r8 instanceof com.apple.android.music.playback.lease.UpdateAccountFlagRequestKt.AnonymousClass1
            if (r6 == 0) goto L13
            r6 = r8
            com.apple.android.music.playback.lease.UpdateAccountFlagRequestKt$updateAccountFlags$1 r6 = (com.apple.android.music.playback.lease.UpdateAccountFlagRequestKt.AnonymousClass1) r6
            int r0 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r6.label = r0
            goto L18
        L13:
            com.apple.android.music.playback.lease.UpdateAccountFlagRequestKt$updateAccountFlags$1 r6 = new com.apple.android.music.playback.lease.UpdateAccountFlagRequestKt$updateAccountFlags$1
            r6.<init>(r8)
        L18:
            java.lang.Object r8 = r6.result
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            java.lang.Object r6 = r6.L$0
            com.apple.android.music.playback.lease.model.AccountFlagsStatus$Companion r6 = (com.apple.android.music.playback.lease.model.AccountFlagsStatus.Companion) r6
            p020ai.r.b(r8)
            goto L69
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            p020ai.r.b(r8)
            java.util.Objects.toString(r7)
            com.apple.android.music.playback.lease.model.AccountFlagsStatus$Companion r8 = com.apple.android.music.playback.lease.model.AccountFlagsStatus.Companion
            tb.c$a r1 = new tb.c$a
            r1.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Method r3 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r1.e(r3)
            java.lang.String r3 = "account-flags"
            r1.f76189a = r3
            java.lang.String r3 = "Content-Type"
            java.lang.String r4 = "application/json; charset=UTF-8"
            r1.c(r3, r4)
            byte[] r7 = createRequestBody(r7)
            r1.b(r7)
            tb.b r7 = r1.a()
            r6.L$0 = r8
            r6.label = r2
            java.lang.Object r6 = p400tb.c.a(r7, r6)
            if (r6 != r0) goto L66
            return r0
        L66:
            r5 = r8
            r8 = r6
            r6 = r5
        L69:
            tb.f r8 = (p400tb.f) r8
            H1.n.i(r8)
            com.apple.android.music.playback.lease.model.AccountFlagsStatus r6 = r6.toAccountFlagsStatus(r8)
            java.util.Objects.toString(r6)
            return r6
    }
}
