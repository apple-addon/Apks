package com.apple.android.music.commerce.billing.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 #2\u00020\u0001:\u0001#J\u0010\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H&J\u0010\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H&J\u001c\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b0\u0003H&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003H&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003H&J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H&J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H&J\"\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\nH&J\u0012\u0010\u0018\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\nH&J\u001c\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\nH\u0016J`\u0010\u001b\u001a\u0004\u0018\u00010\u001c2&\u0010\u001d\u001a\"\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001ej\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u0001` 2&\u0010!\u001a\"\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001ej\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u0001` H\u0096@¢\u0006\u0002\u0010\"¨\u0006$À\u0006\u0003"}, d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;", "", "getOffersLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "getDefaultOfferLiveData", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "getPageAction", "Lkotlin/Pair;", "", "Landroid/os/Bundle;", "getSkuDetailsLiveData", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "getIsReadyLiveData", "", "getPurchaseResultLiveData", "getPCResultLiveData", "launchBillingFlow", "", "activity", "Landroid/app/Activity;", "newSku", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "params", "launchPCFlow", "getStudentVerificationStatus", "Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;", "updateUnidaysStatus", "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "headerParams", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "bodyParams", "(Ljava/util/HashMap;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PartnerBillingViewModelApi {
    public static final com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion Companion = null;
    public static final int PAGE_ACTION_CLOSE = 1;
    public static final int PAGE_ACTION_DIALOG = 105;
    public static final int PAGE_ACTION_HIDE_LOADER = 104;
    public static final int PAGE_ACTION_LAUNCH_STUDENT_FLOW = 3;
    public static final int PAGE_ACTION_REFRESH = 2;
    public static final int PAGE_ACTION_SHOW_LOADER = 103;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion;", "", "<init>", "()V", "PAGE_ACTION_CLOSE", "", "PAGE_ACTION_REFRESH", "PAGE_ACTION_LAUNCH_STUDENT_FLOW", "PAGE_ACTION_SHOW_LOADER", "PAGE_ACTION_HIDE_LOADER", "PAGE_ACTION_DIALOG", "VerificationStatus", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion $$INSTANCE = null;
        public static final int PAGE_ACTION_CLOSE = 1;
        public static final int PAGE_ACTION_DIALOG = 105;
        public static final int PAGE_ACTION_HIDE_LOADER = 104;
        public static final int PAGE_ACTION_LAUNCH_STUDENT_FLOW = 3;
        public static final int PAGE_ACTION_REFRESH = 2;
        public static final int PAGE_ACTION_SHOW_LOADER = 103;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;", "", "<init>", "(Ljava/lang/String;I)V", "STUDENT_PRE_VERIFIED", "STUDENT_VERIFIED", "STUDENT_NEEDS_VERIFICATION", "NON_STUDENT", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final enum VerificationStatus extends java.lang.Enum<com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus> {
            private static final /* synthetic */ p169hi.a $ENTRIES = null;
            private static final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus[] $VALUES = null;
            public static final com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus NON_STUDENT = null;
            public static final com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus STUDENT_NEEDS_VERIFICATION = null;
            public static final com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus STUDENT_PRE_VERIFIED = null;
            public static final com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus STUDENT_VERIFIED = null;

            private static final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus[] $values() {
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r0 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_PRE_VERIFIED
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r1 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_VERIFIED
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r2 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_NEEDS_VERIFICATION
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r3 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.NON_STUDENT
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus[] r0 = new com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus[]{r0, r1, r2, r3}
                    return r0
            }

            static {
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r0 = new com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus
                    java.lang.String r1 = "STUDENT_PRE_VERIFIED"
                    r2 = 0
                    r0.<init>(r1, r2)
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_PRE_VERIFIED = r0
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r0 = new com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus
                    java.lang.String r1 = "STUDENT_VERIFIED"
                    r2 = 1
                    r0.<init>(r1, r2)
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_VERIFIED = r0
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r0 = new com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus
                    java.lang.String r1 = "STUDENT_NEEDS_VERIFICATION"
                    r2 = 2
                    r0.<init>(r1, r2)
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_NEEDS_VERIFICATION = r0
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r0 = new com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus
                    java.lang.String r1 = "NON_STUDENT"
                    r2 = 3
                    r0.<init>(r1, r2)
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.NON_STUDENT = r0
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus[] r0 = $values()
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.$VALUES = r0
                    hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.$ENTRIES = r0
                    return
            }

            private VerificationStatus(java.lang.String r1, int r2) {
                    r0 = this;
                    r0.<init>(r1, r2)
                    return
            }

            public static p169hi.a<com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus> getEntries() {
                    hi.a r0 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.$ENTRIES
                    return r0
            }

            public static com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus valueOf(java.lang.String r1) {
                    java.lang.Class<com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus> r0 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r1 = (com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus) r1
                    return r1
            }

            public static com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus[] values() {
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus[] r0 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.$VALUES
                    java.lang.Object r0 = r0.clone()
                    com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus[] r0 = (com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus[]) r0
                    return r0
            }
        }

        static {
                com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion r0 = new com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion
                r0.<init>()
                com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus getStudentVerificationStatus(com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi r0, com.apple.android.music.commerce.model.FuseSkuDetails r1, android.os.Bundle r2) {
                com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r0 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.access$getStudentVerificationStatus$jd(r0, r1, r2)
                return r0
        }

        @java.lang.Deprecated
        public static java.lang.Object updateUnidaysStatus(com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi r0, java.util.HashMap<java.lang.String, java.lang.String> r1, java.util.HashMap<java.lang.String, java.lang.String> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse> r3) {
                java.lang.Object r0 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.access$updateUnidaysStatus$jd(r0, r1, r2, r3)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$updateUnidaysStatus$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi", f = "PartnerBillingViewModelApi.kt", l = {95}, m = "updateUnidaysStatus$suspendImpl")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi this$0;

        public AnonymousClass1(com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.AnonymousClass1> r2) {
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
                com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.updateUnidaysStatus$suspendImpl(r2, r0, r0, r1)
                return r1
        }
    }

    static {
            com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion r0 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.$$INSTANCE
            com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion = r0
            return
    }

    static /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus access$getStudentVerificationStatus$jd(com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi r0, com.apple.android.music.commerce.model.FuseSkuDetails r1, android.os.Bundle r2) {
            com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r0 = super.getStudentVerificationStatus(r1, r2)
            return r0
    }

    static /* synthetic */ java.lang.Object access$updateUnidaysStatus$jd(com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi r0, java.util.HashMap r1, java.util.HashMap r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = super.updateUnidaysStatus(r1, r2, r3)
            return r0
    }

    static java.lang.Object updateUnidaysStatus$suspendImpl(com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi r8, java.util.HashMap<java.lang.String, java.lang.String> r9, java.util.HashMap<java.lang.String, java.lang.String> r10, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse> r11) {
            boolean r0 = r11 instanceof com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r11
            com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$updateUnidaysStatus$1 r0 = (com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$updateUnidaysStatus$1 r0 = new com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$updateUnidaysStatus$1
            r0.<init>(r8, r11)
            goto L12
        L1a:
            java.lang.Object r8 = r7.result
            fi.a r11 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r7.label
            r1 = 1
            if (r0 == 0) goto L31
            if (r0 != r1) goto L29
            p020ai.r.b(r8)
            goto L79
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            p020ai.r.b(r8)
            if (r10 == 0) goto L7c
            java.lang.String r8 = "ud_s"
            java.lang.Object r8 = r10.get(r8)
            r3 = r8
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L7c
            boolean r8 = Gj.A.Q(r3)
            if (r8 == 0) goto L48
            goto L7c
        L48:
            java.lang.String r8 = "ud_h"
            java.lang.Object r8 = r10.get(r8)
            r4 = r8
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r8 = "ud_t"
            java.lang.Object r8 = r10.get(r8)
            r5 = r8
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r8 = "type"
            java.lang.Object r8 = r10.get(r8)
            r6 = r8
            java.lang.String r6 = (java.lang.String) r6
            r8 = r1
            J7.b r1 = new J7.b
            com.apple.android.music.AppleMusicApplication r10 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r10 = com.apple.android.music.AppleMusicApplication.a.a()
            r1.<init>(r10)
            r7.label = r8
            r2 = r9
            java.lang.Object r8 = r1.updateUnidaysStatus(r2, r3, r4, r5, r6, r7)
            if (r8 != r11) goto L79
            return r11
        L79:
            com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r8 = (com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse) r8
            return r8
        L7c:
            r8 = 0
            return r8
    }

    androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.CommerceOffer> getDefaultOfferLiveData();

    androidx.lifecycle.MutableLiveData<java.lang.Boolean> getIsReadyLiveData();

    androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.CommerceOffersResponse> getOffersLiveData();

    androidx.lifecycle.MutableLiveData<java.lang.Integer> getPCResultLiveData();

    androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, android.os.Bundle>> getPageAction();

    androidx.lifecycle.MutableLiveData<java.lang.Integer> getPurchaseResultLiveData();

    androidx.lifecycle.MutableLiveData<com.apple.android.music.commerce.model.FuseSkuDetailsResponse> getSkuDetailsLiveData();

    default com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus getStudentVerificationStatus(com.apple.android.music.commerce.model.FuseSkuDetails r1, android.os.Bundle r2) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.isStudent()
        L5:
            java.util.Objects.toString(r2)
            if (r1 == 0) goto Lf
            boolean r0 = r1.isStudent()
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 == 0) goto L2b
            if (r2 == 0) goto L28
            java.lang.String r0 = "pageParams"
            java.io.Serializable r0 = r2.getSerializable(r0)
            boolean r1 = r0 instanceof java.util.HashMap
            if (r1 == 0) goto L21
            java.util.HashMap r0 = (java.util.HashMap) r0
            goto L22
        L21:
            r0 = 0
        L22:
            if (r0 != 0) goto L25
            goto L28
        L25:
            com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r0 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_VERIFIED
            return r0
        L28:
            com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r0 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.STUDENT_NEEDS_VERIFICATION
            return r0
        L2b:
            com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$Companion$VerificationStatus r0 = com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi.Companion.VerificationStatus.NON_STUDENT
            return r0
    }

    void launchBillingFlow(android.app.Activity r1, com.apple.android.music.commerce.model.FuseSkuDetails r2, android.os.Bundle r3);

    void launchPCFlow(android.os.Bundle r1);

    default java.lang.Object updateUnidaysStatus(java.util.HashMap<java.lang.String, java.lang.String> r1, java.util.HashMap<java.lang.String, java.lang.String> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse> r3) {
            r0 = this;
            java.lang.Object r0 = updateUnidaysStatus$suspendImpl(r0, r1, r2, r3)
            return r0
    }
}
