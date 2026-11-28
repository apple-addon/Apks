package com.apple.android.music.commerce.billing.viewmodel;

import Gj.A;
import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.commerce.model.CommerceOffer;
import com.apple.android.music.commerce.model.CommerceOffersResponse;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse;
import com.google.android.gms.internal.measurement.C4609h0;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 #2\u00020\u0001:\u0001#J\u0010\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H&J\u0010\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H&J\u001c\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b0\u0003H&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003H&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003H&J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H&J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H&J\"\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\nH&J\u0012\u0010\u0018\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\nH&J\u001c\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\nH\u0016J`\u0010\u001b\u001a\u0004\u0018\u00010\u001c2&\u0010\u001d\u001a\"\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001ej\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u0001` 2&\u0010!\u001a\"\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001ej\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u0001` H\u0096@¢\u0006\u0002\u0010\"¨\u0006$À\u0006\u0003"}, d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;", "", "getOffersLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "getDefaultOfferLiveData", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "getPageAction", "Lkotlin/Pair;", "", "Landroid/os/Bundle;", "getSkuDetailsLiveData", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "getIsReadyLiveData", "", "getPurchaseResultLiveData", "getPCResultLiveData", "launchBillingFlow", "", "activity", "Landroid/app/Activity;", "newSku", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "params", "launchPCFlow", "getStudentVerificationStatus", "Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;", "updateUnidaysStatus", "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "headerParams", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "bodyParams", "(Ljava/util/HashMap;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PartnerBillingViewModelApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int PAGE_ACTION_CLOSE = 1;
    public static final int PAGE_ACTION_DIALOG = 105;
    public static final int PAGE_ACTION_HIDE_LOADER = 104;
    public static final int PAGE_ACTION_LAUNCH_STUDENT_FLOW = 3;
    public static final int PAGE_ACTION_REFRESH = 2;
    public static final int PAGE_ACTION_SHOW_LOADER = 103;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion;", "", "<init>", "()V", "PAGE_ACTION_CLOSE", "", "PAGE_ACTION_REFRESH", "PAGE_ACTION_LAUNCH_STUDENT_FLOW", "PAGE_ACTION_SHOW_LOADER", "PAGE_ACTION_HIDE_LOADER", "PAGE_ACTION_DIALOG", "VerificationStatus", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int PAGE_ACTION_CLOSE = 1;
        public static final int PAGE_ACTION_DIALOG = 105;
        public static final int PAGE_ACTION_HIDE_LOADER = 104;
        public static final int PAGE_ACTION_LAUNCH_STUDENT_FLOW = 3;
        public static final int PAGE_ACTION_REFRESH = 2;
        public static final int PAGE_ACTION_SHOW_LOADER = 103;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;", "", "<init>", "(Ljava/lang/String;I)V", "STUDENT_PRE_VERIFIED", "STUDENT_VERIFIED", "STUDENT_NEEDS_VERIFICATION", "NON_STUDENT", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public enum VerificationStatus {
            STUDENT_PRE_VERIFIED,
            STUDENT_VERIFIED,
            STUDENT_NEEDS_VERIFICATION,
            NON_STUDENT;

            private static final /* synthetic */ p169hi.a $ENTRIES = C4609h0.e(values());

            public static p169hi.a<VerificationStatus> getEntries() {
                return $ENTRIES;
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Companion.VerificationStatus getStudentVerificationStatus(PartnerBillingViewModelApi partnerBillingViewModelApi, FuseSkuDetails fuseSkuDetails, Bundle bundle) {
            return PartnerBillingViewModelApi.super.getStudentVerificationStatus(fuseSkuDetails, bundle);
        }

        @Deprecated
        public static Object updateUnidaysStatus(PartnerBillingViewModelApi partnerBillingViewModelApi, HashMap<String, String> map, HashMap<String, String> map2, Continuation<? super UpdateUnidaysStatusResponse> continuation) {
            return PartnerBillingViewModelApi.super.updateUnidaysStatus(map, map2, continuation);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi$updateUnidaysStatus$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.commerce.billing.viewmodel.PartnerBillingViewModelApi", f = "PartnerBillingViewModelApi.kt", l = {95}, m = "updateUnidaysStatus$suspendImpl")
    public static final class AnonymousClass1 extends c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PartnerBillingViewModelApi.updateUnidaysStatus$suspendImpl(PartnerBillingViewModelApi.this, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    static Object updateUnidaysStatus$suspendImpl(PartnerBillingViewModelApi partnerBillingViewModelApi, HashMap<String, String> map, HashMap<String, String> map2, Continuation<? super UpdateUnidaysStatusResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        String str;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = partnerBillingViewModelApi.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = partnerBillingViewModelApi.new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objUpdateUnidaysStatus = anonymousClass2.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass2.label;
        if (i11 == 0) {
            r.b(objUpdateUnidaysStatus);
            if (map2 == null || (str = map2.get("ud_s")) == null || A.Q(str)) {
                return null;
            }
            String str2 = map2.get("ud_h");
            String str3 = map2.get("ud_t");
            String str4 = map2.get("type");
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            J7.b bVar = new J7.b(AppleMusicApplication.a.a());
            anonymousClass2.label = 1;
            objUpdateUnidaysStatus = bVar.updateUnidaysStatus(map, str, str2, str3, str4, anonymousClass2);
            if (objUpdateUnidaysStatus == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objUpdateUnidaysStatus);
        }
        return (UpdateUnidaysStatusResponse) objUpdateUnidaysStatus;
    }

    MutableLiveData<CommerceOffer> getDefaultOfferLiveData();

    MutableLiveData<Boolean> getIsReadyLiveData();

    MutableLiveData<CommerceOffersResponse> getOffersLiveData();

    MutableLiveData<Integer> getPCResultLiveData();

    MutableLiveData<Pair<Integer, Bundle>> getPageAction();

    MutableLiveData<Integer> getPurchaseResultLiveData();

    MutableLiveData<FuseSkuDetailsResponse> getSkuDetailsLiveData();

    default Companion.VerificationStatus getStudentVerificationStatus(FuseSkuDetails newSku, Bundle params) {
        if (newSku != null) {
            newSku.isStudent();
        }
        Objects.toString(params);
        if (!(newSku != null ? newSku.isStudent() : false)) {
            return Companion.VerificationStatus.NON_STUDENT;
        }
        if (params != null) {
            Serializable serializable = params.getSerializable("pageParams");
            if ((serializable instanceof HashMap ? (HashMap) serializable : null) != null) {
                return Companion.VerificationStatus.STUDENT_VERIFIED;
            }
        }
        return Companion.VerificationStatus.STUDENT_NEEDS_VERIFICATION;
    }

    void launchBillingFlow(Activity activity, FuseSkuDetails newSku, Bundle params);

    void launchPCFlow(Bundle params);

    default Object updateUnidaysStatus(HashMap<String, String> map, HashMap<String, String> map2, Continuation<? super UpdateUnidaysStatusResponse> continuation) {
        return updateUnidaysStatus$suspendImpl(this, map, map2, continuation);
    }
}
