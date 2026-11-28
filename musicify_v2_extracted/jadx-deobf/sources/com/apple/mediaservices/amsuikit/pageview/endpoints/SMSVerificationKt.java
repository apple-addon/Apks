package com.apple.mediaservices.amsuikit.pageview.endpoints;

import ai.C8531h;
import ai.C8537n;
import ai.C8541r;
import android.net.Uri;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask;
import com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.net.URL;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p279N5.C3874b0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p569bk.C10097i;
import p660gk.AbstractC18808c;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u00002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u001aF\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0081@¢\u0006\u0002\u0010\f\u001aF\u0010\r\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0081@¢\u0006\u0002\u0010\f\u001a*\u0010\u000e\u001a\u00020\u000f*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0081@¢\u0006\u0002\u0010\u0011\u001a*\u0010\u0012\u001a\u00020\u000f*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0081@¢\u0006\u0002\u0010\u0011\u001a\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0002\u001a\u0018\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m26487d2 = {"TAG", "", "sendSMS", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "msisdn", "productCode", "carrier", "carrierName", "handlerFactory", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "sessionId", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendSMSInternal", "verifySMS", "", "otp", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifySMSInternal", "handleErrorMessageFromApi", "", "errorMessageKey", "handleSubCodeErrorFromApi", "subCode", "", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SMSVerificationKt {
    private static final String TAG = "SMSVerification";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SubCode.values().length];
            try {
                iArr[SubCode.Success.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SubCode.AlreadyActivated.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SubCode.NotEligible.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SubCode.CancelledSubscription.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$sendSMS$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;", "<anonymous>", "(LNj/G;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$sendSMS$2", m24904f = "SMSVerification.kt", m24905l = {74}, m24906m = "invokeSuspend")
    public static final class C160272 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super PageViewContents.DisplayPage.VerifySMS>, Object> {
        final /* synthetic */ String $carrier;
        final /* synthetic */ String $carrierName;
        final /* synthetic */ PageViewFinanceHandler.Factory $handlerFactory;
        final /* synthetic */ String $msisdn;
        final /* synthetic */ String $productCode;
        final /* synthetic */ String $sessionId;
        final /* synthetic */ PageViewState $this_sendSMS;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C160272(PageViewState pageViewState, String str, String str2, String str3, String str4, PageViewFinanceHandler.Factory factory, String str5, Continuation<? super C160272> continuation) {
            super(2, continuation);
            this.$this_sendSMS = pageViewState;
            this.$msisdn = str;
            this.$productCode = str2;
            this.$carrier = str3;
            this.$carrierName = str4;
            this.$handlerFactory = factory;
            this.$sessionId = str5;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C160272(this.$this_sendSMS, this.$msisdn, this.$productCode, this.$carrier, this.$carrierName, this.$handlerFactory, this.$sessionId, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super PageViewContents.DisplayPage.VerifySMS> continuation) {
            return ((C160272) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws ChannelLinkError {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                PageViewState pageViewState = this.$this_sendSMS;
                String str = this.$msisdn;
                String str2 = this.$productCode;
                String str3 = this.$carrier;
                String str4 = this.$carrierName;
                PageViewFinanceHandler.Factory factory = this.$handlerFactory;
                String str5 = this.$sessionId;
                this.label = 1;
                obj = SMSVerificationKt.sendSMSInternal(pageViewState, str, str2, str3, str4, factory, str5, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return (PageViewContents.DisplayPage.VerifySMS) obj;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$sendSMSInternal$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt", m24904f = "SMSVerification.kt", m24905l = {95, 129, 144}, m24906m = "sendSMSInternal")
    public static final class C160281 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public C160281(Continuation<? super C160281> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SMSVerificationKt.sendSMSInternal(null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$verifySMS$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$verifySMS$2", m24904f = "SMSVerification.kt", m24905l = {C13449BR.isDescriptionVisible}, m24906m = "invokeSuspend")
    public static final class C160292 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ PageViewFinanceHandler.Factory $handlerFactory;
        final /* synthetic */ String $otp;
        final /* synthetic */ PageViewState $this_verifySMS;
        final /* synthetic */ PageViewContents.DisplayPage.VerifySMS $verifySMS;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C160292(PageViewState pageViewState, String str, PageViewContents.DisplayPage.VerifySMS verifySMS, PageViewFinanceHandler.Factory factory, Continuation<? super C160292> continuation) {
            super(2, continuation);
            this.$this_verifySMS = pageViewState;
            this.$otp = str;
            this.$verifySMS = verifySMS;
            this.$handlerFactory = factory;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C160292(this.$this_verifySMS, this.$otp, this.$verifySMS, this.$handlerFactory, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C160292) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                PageViewState pageViewState = this.$this_verifySMS;
                String str = this.$otp;
                PageViewContents.DisplayPage.VerifySMS verifySMS = this.$verifySMS;
                PageViewFinanceHandler.Factory factory = this.$handlerFactory;
                this.label = 1;
                if (SMSVerificationKt.verifySMSInternal(pageViewState, str, verifySMS, factory, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$verifySMSInternal$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt", m24904f = "SMSVerification.kt", m24905l = {C13449BR.isInUberHeader, C13449BR.likeEnabled, C13449BR.maskCornerRadiusBottom}, m24906m = "verifySMSInternal")
    public static final class C160301 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C160301(Continuation<? super C160301> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SMSVerificationKt.verifySMSInternal(null, null, null, null, this);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if (r8.equals(com.apple.mediaservices.amsuikit.pageview.endpoints.APIErrorCodes.SMS_API_ERROR_CODES_SESSION_EXPIRED) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        if (r8.equals(com.apple.mediaservices.amsuikit.pageview.endpoints.APIErrorCodes.SMS_API_ERROR_CODES_VERIFY_MAX_ATTEMPT_EXCEEDS_LIMIT) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        if (r8.equals(com.apple.mediaservices.amsuikit.pageview.endpoints.APIErrorCodes.SMS_API_ERROR_CODES_SEND_MAX_ATTEMPT_EXCEEDS_LIMIT) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        throw new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError(com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.MaxAttemptExceed, null, null, null, 14, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        if (r8.equals(com.apple.mediaservices.amsuikit.pageview.endpoints.APIErrorCodes.SMS_API_ERROR_CODES_VERIFY_INVALID_SESSION) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        throw new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError(com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.SessionExpired, null, null, null, 14, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0011, code lost:
    
        if (r8.equals(com.apple.mediaservices.amsuikit.pageview.endpoints.APIErrorCodes.SMS_API_ERROR_CODES_SEND_INVALID_SESSION) == false) goto L34;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final Void handleErrorMessageFromApi(String str) throws ChannelLinkError {
        if (str != null) {
            switch (str.hashCode()) {
                case -1535279794:
                    if (str.equals(APIErrorCodes.SMS_API_ERROR_CODES_VERIFICATION_FAILED)) {
                        throw new ChannelLinkError(ChannelLinkError.ErrorCode.WrongOtp, null, null, null, 14, null);
                    }
                    break;
                case -154333028:
                    break;
                case 234717111:
                    break;
                case 437001470:
                    if (str.equals(APIErrorCodes.SMS_API_ERROR_CODES_SENDING_TOO_FREQUENT)) {
                        throw new ChannelLinkError(ChannelLinkError.ErrorCode.SendingTooFrequent, null, null, null, 14, null);
                    }
                    break;
                case 1038013480:
                    break;
                case 1266490796:
                    break;
                case 1668836527:
                    break;
            }
        }
        throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, null, null, null, 14, null);
    }

    private static final Void handleSubCodeErrorFromApi(int i10, String str) throws ChannelLinkError {
        SubCode next;
        Iterator<SubCode> it = SubCode.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.getCode() != i10);
        SubCode subCode = next;
        int i11 = subCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[subCode.ordinal()];
        if (i11 == -1) {
            throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, null, null, null, 14, null);
        }
        if (i11 == 1) {
            throw new IllegalStateException("This should never be the case");
        }
        if (i11 == 2) {
            throw new ChannelLinkError(ChannelLinkError.ErrorCode.ContactApple, str, null, null, 12, null);
        }
        if (i11 == 3 || i11 == 4) {
            throw new ChannelLinkError(ChannelLinkError.ErrorCode.VerificationFailed, str, null, null, 12, null);
        }
        throw new C8537n();
    }

    public static final Object sendSMS(PageViewState pageViewState, String str, String str2, String str3, String str4, PageViewFinanceHandler.Factory factory, String str5, Continuation<? super PageViewContents.DisplayPage.VerifySMS> continuation) throws ChannelLinkError {
        return C4101g.m6224f(pageViewState.getScope$AMSUIKit_release().getCoroutineContext(), new C160272(pageViewState, str, str2, str3, str4, factory, str5, null), continuation);
    }

    public static /* synthetic */ Object sendSMS$default(PageViewState pageViewState, String str, String str2, String str3, String str4, PageViewFinanceHandler.Factory factory, String str5, Continuation continuation, int i10, Object obj) throws ChannelLinkError {
        if ((i10 & 32) != 0) {
            str5 = null;
        }
        return sendSMS(pageViewState, str, str2, str3, str4, factory, str5, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0315  */
    /* JADX WARN: Code duplicated, block: B:102:0x0325  */
    /* JADX WARN: Code duplicated, block: B:34:0x017e  */
    /* JADX WARN: Code duplicated, block: B:37:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:40:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:45:0x01f1 A[Catch: all -> 0x020c, TryCatch #3 {all -> 0x020c, blocks: (B:41:0x01cf, B:42:0x01d2, B:43:0x01eb, B:45:0x01f1, B:47:0x01f7, B:50:0x0205, B:55:0x0210, B:57:0x0216, B:59:0x021c, B:61:0x0222, B:64:0x0240, B:65:0x025b, B:66:0x025c, B:68:0x0262, B:70:0x0268, B:72:0x026e, B:74:0x0278, B:75:0x0288, B:76:0x0289, B:77:0x02a4, B:78:0x02a5, B:79:0x02b1, B:84:0x02b8, B:85:0x02d3, B:86:0x02d4, B:87:0x02ef), top: B:118:0x01cf, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x01f7 A[Catch: all -> 0x020c, TryCatch #3 {all -> 0x020c, blocks: (B:41:0x01cf, B:42:0x01d2, B:43:0x01eb, B:45:0x01f1, B:47:0x01f7, B:50:0x0205, B:55:0x0210, B:57:0x0216, B:59:0x021c, B:61:0x0222, B:64:0x0240, B:65:0x025b, B:66:0x025c, B:68:0x0262, B:70:0x0268, B:72:0x026e, B:74:0x0278, B:75:0x0288, B:76:0x0289, B:77:0x02a4, B:78:0x02a5, B:79:0x02b1, B:84:0x02b8, B:85:0x02d3, B:86:0x02d4, B:87:0x02ef), top: B:118:0x01cf, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0210 A[Catch: all -> 0x020c, TryCatch #3 {all -> 0x020c, blocks: (B:41:0x01cf, B:42:0x01d2, B:43:0x01eb, B:45:0x01f1, B:47:0x01f7, B:50:0x0205, B:55:0x0210, B:57:0x0216, B:59:0x021c, B:61:0x0222, B:64:0x0240, B:65:0x025b, B:66:0x025c, B:68:0x0262, B:70:0x0268, B:72:0x026e, B:74:0x0278, B:75:0x0288, B:76:0x0289, B:77:0x02a4, B:78:0x02a5, B:79:0x02b1, B:84:0x02b8, B:85:0x02d3, B:86:0x02d4, B:87:0x02ef), top: B:118:0x01cf, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0216 A[Catch: all -> 0x020c, TryCatch #3 {all -> 0x020c, blocks: (B:41:0x01cf, B:42:0x01d2, B:43:0x01eb, B:45:0x01f1, B:47:0x01f7, B:50:0x0205, B:55:0x0210, B:57:0x0216, B:59:0x021c, B:61:0x0222, B:64:0x0240, B:65:0x025b, B:66:0x025c, B:68:0x0262, B:70:0x0268, B:72:0x026e, B:74:0x0278, B:75:0x0288, B:76:0x0289, B:77:0x02a4, B:78:0x02a5, B:79:0x02b1, B:84:0x02b8, B:85:0x02d3, B:86:0x02d4, B:87:0x02ef), top: B:118:0x01cf, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0222 A[Catch: all -> 0x020c, TRY_LEAVE, TryCatch #3 {all -> 0x020c, blocks: (B:41:0x01cf, B:42:0x01d2, B:43:0x01eb, B:45:0x01f1, B:47:0x01f7, B:50:0x0205, B:55:0x0210, B:57:0x0216, B:59:0x021c, B:61:0x0222, B:64:0x0240, B:65:0x025b, B:66:0x025c, B:68:0x0262, B:70:0x0268, B:72:0x026e, B:74:0x0278, B:75:0x0288, B:76:0x0289, B:77:0x02a4, B:78:0x02a5, B:79:0x02b1, B:84:0x02b8, B:85:0x02d3, B:86:0x02d4, B:87:0x02ef), top: B:118:0x01cf, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0240 A[Catch: all -> 0x020c, TRY_ENTER, TryCatch #3 {all -> 0x020c, blocks: (B:41:0x01cf, B:42:0x01d2, B:43:0x01eb, B:45:0x01f1, B:47:0x01f7, B:50:0x0205, B:55:0x0210, B:57:0x0216, B:59:0x021c, B:61:0x0222, B:64:0x0240, B:65:0x025b, B:66:0x025c, B:68:0x0262, B:70:0x0268, B:72:0x026e, B:74:0x0278, B:75:0x0288, B:76:0x0289, B:77:0x02a4, B:78:0x02a5, B:79:0x02b1, B:84:0x02b8, B:85:0x02d3, B:86:0x02d4, B:87:0x02ef), top: B:118:0x01cf, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code duplicated, block: B:92:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:94:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:96:0x030b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0311  */
    public static final Object sendSMSInternal(PageViewState pageViewState, String str, String str2, String str3, String str4, PageViewFinanceHandler.Factory factory, String str5, Continuation<? super PageViewContents.DisplayPage.VerifySMS> continuation) throws ChannelLinkError {
        C160281 c160281;
        String str6;
        String str7;
        String str8;
        PageViewFinanceHandler.Factory factory2;
        String str9;
        PageViewState pageViewState2;
        String str10;
        Bag bag;
        PageViewState pageViewState3;
        String str11;
        Expected expected;
        String str12;
        String str13;
        String str14;
        Expected expected2;
        String str15;
        AutoCloseable autoCloseable;
        HTTPResponse hTTPResponse;
        SendSMSResponse sendSMSResponse;
        Integer subCode;
        if (continuation instanceof C160281) {
            c160281 = (C160281) continuation;
            int i10 = c160281.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c160281.label = i10 - Integer.MIN_VALUE;
            } else {
                c160281 = new C160281(continuation);
            }
        } else {
            c160281 = new C160281(continuation);
        }
        C160281 c160282 = c160281;
        Object objPerform = c160282.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c160282.label;
        if (i11 == 0) {
            C8541r.m11034b(objPerform);
            BagService bagService$AMSUIKit_release = pageViewState.getBagService$AMSUIKit_release();
            c160282.L$0 = pageViewState;
            c160282.L$1 = str;
            str6 = str2;
            c160282.L$2 = str6;
            str7 = str3;
            c160282.L$3 = str7;
            str8 = str4;
            c160282.L$4 = str8;
            c160282.L$5 = factory;
            c160282.L$6 = str5;
            c160282.label = 1;
            Object objCreateBag$default = BagService.createBag$default(bagService$AMSUIKit_release, null, null, false, c160282, 7, null);
            if (objCreateBag$default != enumC18475a) {
                factory2 = factory;
                str9 = str;
                pageViewState2 = pageViewState;
                objPerform = objCreateBag$default;
                str10 = str5;
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            str10 = (String) c160282.L$6;
            factory2 = (PageViewFinanceHandler.Factory) c160282.L$5;
            String str16 = (String) c160282.L$4;
            String str17 = (String) c160282.L$3;
            String str18 = (String) c160282.L$2;
            str9 = (String) c160282.L$1;
            pageViewState2 = (PageViewState) c160282.L$0;
            C8541r.m11034b(objPerform);
            str8 = str16;
            str7 = str17;
            str6 = str18;
        } else {
            if (i11 == 2) {
                bag = (Bag) c160282.L$6;
                factory2 = (PageViewFinanceHandler.Factory) c160282.L$5;
                String str19 = (String) c160282.L$4;
                String str20 = (String) c160282.L$3;
                String str21 = (String) c160282.L$2;
                str9 = (String) c160282.L$1;
                pageViewState3 = (PageViewState) c160282.L$0;
                C8541r.m11034b(objPerform);
                str8 = str19;
                str7 = str20;
                str6 = str21;
                str11 = str9;
                expected = (Expected) objPerform;
                if (expected instanceof Expected.Success) {
                    if (expected instanceof Expected.Failure) {
                        throw new C8537n();
                    }
                    throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, str8, ((Expected.Failure) expected).getException(), "error encoding send-sms-code request");
                }
                EncodeHTTPRequestTask.Result result = (EncodeHTTPRequestTask.Result) ((Expected.Success) expected).getValue();
                ExecuteHTTPRequestTask.Options.Companion companion = ExecuteHTTPRequestTask.Options.INSTANCE;
                ExecuteHTTPRequestTask.OptionsBuilder optionsBuilder = new ExecuteHTTPRequestTask.OptionsBuilder(bag, pageViewState3.getBundleInfo$AMSUIKit_release());
                optionsBuilder.withHandler(pageViewState3.getAmsKit$AMSUIKit_release(), factory2.make());
                ExecuteHTTPRequestTask.Options optionsBuild = optionsBuilder.build();
                ExecuteHTTPRequestTask executeHTTPRequestTask = ExecuteHTTPRequestTask.INSTANCE;
                AMSKit amsKit$AMSUIKit_release = pageViewState3.getAmsKit$AMSUIKit_release();
                c160282.L$0 = str11;
                c160282.L$1 = str6;
                c160282.L$2 = str7;
                c160282.L$3 = str8;
                c160282.L$4 = null;
                c160282.L$5 = null;
                c160282.L$6 = null;
                c160282.label = 3;
                objPerform = executeHTTPRequestTask.perform(amsKit$AMSUIKit_release, result, optionsBuild, c160282);
                if (objPerform != enumC18475a) {
                    str12 = str6;
                    str13 = str7;
                    str14 = str8;
                }
                return enumC18475a;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str14 = (String) c160282.L$3;
            str13 = (String) c160282.L$2;
            str12 = (String) c160282.L$1;
            str11 = (String) c160282.L$0;
            C8541r.m11034b(objPerform);
        }
        expected2 = (Expected) objPerform;
        if (expected2 instanceof Expected.Success) {
            str15 = str14;
            if (expected2 instanceof Expected.Failure) {
                throw new C8537n();
            }
            throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, str15, ((Expected.Failure) expected2).getException(), "error executing send-sms-code request");
        }
        autoCloseable = (AutoCloseable) ((Expected.Success) expected2).getValue();
        try {
            hTTPResponse = (HTTPResponse) autoCloseable;
            try {
                String strM2978w = C1732w.m2978w(hTTPResponse.getBody());
                AbstractC18808c.a aVar = AbstractC18808c.f60459d;
                aVar.getClass();
                sendSMSResponse = (SendSMSResponse) aVar.m25051b(SendSMSResponse.INSTANCE.serializer(), strM2978w);
                if (hTTPResponse.isStatusCodeSuccessful()) {
                    if (sendSMSResponse.getSubCode() != null) {
                        subCode = sendSMSResponse.getSubCode();
                        int code = SubCode.Success.getCode();
                        if (subCode != null && subCode.intValue() == code) {
                            if (sendSMSResponse.getErrorMessage() == null && sendSMSResponse.getErrorMessageKey() == null) {
                                if (sendSMSResponse.getSessionId() != null) {
                                    throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, null, null, "got a successful response where sessionId is null", 6, null);
                                }
                                sendSMSResponse.getSessionId();
                                String str22 = str11;
                                PageViewContents.DisplayPage.VerifySMS verifySMS = new PageViewContents.DisplayPage.VerifySMS(str22, str12, sendSMSResponse.getSessionId(), str14, str13);
                                C3874b0.m5957b(autoCloseable, null);
                                return verifySMS;
                            }
                        }
                    } else if (sendSMSResponse.getErrorMessage() == null) {
                        if (sendSMSResponse.getSessionId() != null) {
                            throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, null, null, "got a successful response where sessionId is null", 6, null);
                        }
                        sendSMSResponse.getSessionId();
                        String str23 = str11;
                        PageViewContents.DisplayPage.VerifySMS verifySMS2 = new PageViewContents.DisplayPage.VerifySMS(str23, str12, sendSMSResponse.getSessionId(), str14, str13);
                        C3874b0.m5957b(autoCloseable, null);
                        return verifySMS2;
                    }
                }
                String str24 = str14;
                if (sendSMSResponse.getErrorMessageKey() == null || sendSMSResponse.getErrorMessage() != null) {
                    handleErrorMessageFromApi(sendSMSResponse.getErrorMessageKey());
                    throw new C8531h();
                }
                if (sendSMSResponse.getSubCode() == null || sendSMSResponse.getSubCode().intValue() < 0) {
                    throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, null, null, "unknown error", 6, null);
                }
                handleSubCodeErrorFromApi(sendSMSResponse.getSubCode().intValue(), str24);
                throw new C8531h();
            } catch (C10097i e10) {
                throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, str14, e10, null, 8, null);
            } catch (IllegalArgumentException e11) {
                throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, str14, e11, null, 8, null);
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(autoCloseable, th2);
                throw th3;
            }
        }
        Expected expected3 = (Expected) objPerform;
        if (!(expected3 instanceof Expected.Success)) {
            if (!(expected3 instanceof Expected.Failure)) {
                throw new C8537n();
            }
            throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, str8, ((Expected.Failure) expected3).getException(), "failed to load bag");
        }
        Bag bag2 = (Bag) ((Expected.Success) expected3).getValue();
        Expected<URL> expectedUrlForKey = bag2.urlForKey(BagKeys.CHANNEL_SEND_SMS);
        if (!(expectedUrlForKey instanceof Expected.Success)) {
            if (!(expectedUrlForKey instanceof Expected.Failure)) {
                throw new C8537n();
            }
            throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, str8, ((Expected.Failure) expectedUrlForKey).getException(), "failed to get send-sms-code url");
        }
        URL url = (URL) ((Expected.Success) expectedUrlForKey).getValue();
        String deviceId = pageViewState2.getAmsKit$AMSUIKit_release().getDeviceInfo().getDeviceId();
        String externalForm = url.toExternalForm();
        C19981l.m26524f(externalForm, "toExternalForm(...)");
        Uri uriBuild = Uri.parse(externalForm).buildUpon().appendQueryParameter("guid", deviceId).build();
        EncodeHTTPRequestTask.Options.Companion companion2 = EncodeHTTPRequestTask.Options.INSTANCE;
        EncodeHTTPRequestTask.OptionsBuilder optionsBuilder2 = new EncodeHTTPRequestTask.OptionsBuilder(new URL(uriBuild.toString()), bag2, pageViewState2.getBundleInfo$AMSUIKit_release());
        AbstractC18808c.a aVar2 = AbstractC18808c.f60459d;
        SendSMSRequest sendSMSRequest = new SendSMSRequest(str9, str6, str7, str10);
        aVar2.getClass();
        String strM25053d = aVar2.m25053d(SendSMSRequest.INSTANCE.serializer(), sendSMSRequest);
        optionsBuilder2.setMethod(EncodeHTTPRequestTask.IHTTPMethod.Post);
        optionsBuilder2.withBody(strM25053d, new EncodeHTTPRequestTask.Encoding.Raw(AppleHeaderName.ContentTypeApplicationJson));
        optionsBuilder2.setAccount(pageViewState2.getAccount$AMSUIKit_release());
        EncodeHTTPRequestTask.Options optionsBuild2 = optionsBuilder2.build();
        EncodeHTTPRequestTask encodeHTTPRequestTask = EncodeHTTPRequestTask.INSTANCE;
        AMSKit amsKit$AMSUIKit_release2 = pageViewState2.getAmsKit$AMSUIKit_release();
        c160282.L$0 = pageViewState2;
        c160282.L$1 = str9;
        c160282.L$2 = str6;
        c160282.L$3 = str7;
        c160282.L$4 = str8;
        c160282.L$5 = factory2;
        c160282.L$6 = bag2;
        c160282.label = 2;
        Object objPerform2 = encodeHTTPRequestTask.perform(amsKit$AMSUIKit_release2, optionsBuild2, c160282);
        if (objPerform2 != enumC18475a) {
            bag = bag2;
            objPerform = objPerform2;
            pageViewState3 = pageViewState2;
            str11 = str9;
            expected = (Expected) objPerform;
            if (expected instanceof Expected.Success) {
                if (expected instanceof Expected.Failure) {
                    throw new C8537n();
                }
                throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, str8, ((Expected.Failure) expected).getException(), "error encoding send-sms-code request");
            }
            EncodeHTTPRequestTask.Result result2 = (EncodeHTTPRequestTask.Result) ((Expected.Success) expected).getValue();
            ExecuteHTTPRequestTask.Options.Companion companion3 = ExecuteHTTPRequestTask.Options.INSTANCE;
            ExecuteHTTPRequestTask.OptionsBuilder optionsBuilder3 = new ExecuteHTTPRequestTask.OptionsBuilder(bag, pageViewState3.getBundleInfo$AMSUIKit_release());
            optionsBuilder3.withHandler(pageViewState3.getAmsKit$AMSUIKit_release(), factory2.make());
            ExecuteHTTPRequestTask.Options optionsBuild3 = optionsBuilder3.build();
            ExecuteHTTPRequestTask executeHTTPRequestTask2 = ExecuteHTTPRequestTask.INSTANCE;
            AMSKit amsKit$AMSUIKit_release3 = pageViewState3.getAmsKit$AMSUIKit_release();
            c160282.L$0 = str11;
            c160282.L$1 = str6;
            c160282.L$2 = str7;
            c160282.L$3 = str8;
            c160282.L$4 = null;
            c160282.L$5 = null;
            c160282.L$6 = null;
            c160282.label = 3;
            objPerform = executeHTTPRequestTask2.perform(amsKit$AMSUIKit_release3, result2, optionsBuild3, c160282);
            if (objPerform != enumC18475a) {
                str12 = str6;
                str13 = str7;
                str14 = str8;
                expected2 = (Expected) objPerform;
                if (expected2 instanceof Expected.Success) {
                    str15 = str14;
                    if (expected2 instanceof Expected.Failure) {
                        throw new C8537n();
                    }
                    throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, str15, ((Expected.Failure) expected2).getException(), "error executing send-sms-code request");
                }
                autoCloseable = (AutoCloseable) ((Expected.Success) expected2).getValue();
                hTTPResponse = (HTTPResponse) autoCloseable;
                String strM2978w2 = C1732w.m2978w(hTTPResponse.getBody());
                AbstractC18808c.a aVar3 = AbstractC18808c.f60459d;
                aVar3.getClass();
                sendSMSResponse = (SendSMSResponse) aVar3.m25051b(SendSMSResponse.INSTANCE.serializer(), strM2978w2);
                if (hTTPResponse.isStatusCodeSuccessful()) {
                    if (sendSMSResponse.getSubCode() != null) {
                        subCode = sendSMSResponse.getSubCode();
                        int code2 = SubCode.Success.getCode();
                        if (subCode != null) {
                            if (sendSMSResponse.getErrorMessage() == null) {
                                if (sendSMSResponse.getSessionId() != null) {
                                    throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, null, null, "got a successful response where sessionId is null", 6, null);
                                }
                                sendSMSResponse.getSessionId();
                                String str25 = str11;
                                PageViewContents.DisplayPage.VerifySMS verifySMS3 = new PageViewContents.DisplayPage.VerifySMS(str25, str12, sendSMSResponse.getSessionId(), str14, str13);
                                C3874b0.m5957b(autoCloseable, null);
                                return verifySMS3;
                            }
                        }
                    } else if (sendSMSResponse.getErrorMessage() == null) {
                        if (sendSMSResponse.getSessionId() != null) {
                            throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, null, null, "got a successful response where sessionId is null", 6, null);
                        }
                        sendSMSResponse.getSessionId();
                        String str26 = str11;
                        PageViewContents.DisplayPage.VerifySMS verifySMS4 = new PageViewContents.DisplayPage.VerifySMS(str26, str12, sendSMSResponse.getSessionId(), str14, str13);
                        C3874b0.m5957b(autoCloseable, null);
                        return verifySMS4;
                    }
                }
                String str27 = str14;
                if (sendSMSResponse.getErrorMessageKey() == null) {
                }
                handleErrorMessageFromApi(sendSMSResponse.getErrorMessageKey());
                throw new C8531h();
            }
        }
        return enumC18475a;
    }

    public static /* synthetic */ Object sendSMSInternal$default(PageViewState pageViewState, String str, String str2, String str3, String str4, PageViewFinanceHandler.Factory factory, String str5, Continuation continuation, int i10, Object obj) throws ChannelLinkError {
        if ((i10 & 32) != 0) {
            str5 = null;
        }
        return sendSMSInternal(pageViewState, str, str2, str3, str4, factory, str5, continuation);
    }

    public static final Object verifySMS(PageViewState pageViewState, String str, PageViewContents.DisplayPage.VerifySMS verifySMS, PageViewFinanceHandler.Factory factory, Continuation<? super Unit> continuation) throws Throwable {
        Object objM6224f = C4101g.m6224f(pageViewState.getScope$AMSUIKit_release().getCoroutineContext(), new C160292(pageViewState, str, verifySMS, factory, null), continuation);
        return objM6224f == EnumC18475a.COROUTINE_SUSPENDED ? objM6224f : Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0149  */
    /* JADX WARN: Code duplicated, block: B:35:0x0182  */
    /* JADX WARN: Code duplicated, block: B:38:0x0189  */
    /* JADX WARN: Code duplicated, block: B:77:0x0241  */
    /* JADX WARN: Code duplicated, block: B:79:0x0245  */
    /* JADX WARN: Code duplicated, block: B:81:0x0259  */
    /* JADX WARN: Code duplicated, block: B:83:0x025f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0263  */
    /* JADX WARN: Code duplicated, block: B:87:0x0277  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object verifySMSInternal(PageViewState pageViewState, String str, PageViewContents.DisplayPage.VerifySMS verifySMS, PageViewFinanceHandler.Factory factory, Continuation<? super Unit> continuation) throws ChannelLinkError {
        C160301 c160301;
        PageViewState pageViewState2;
        String str2;
        PageViewContents.DisplayPage.VerifySMS verifySMS2;
        PageViewFinanceHandler.Factory factory2;
        Object objCreateBag$default;
        Bag bag;
        PageViewState pageViewState3;
        PageViewFinanceHandler.Factory factory3;
        Expected expected;
        PageViewContents.DisplayPage.VerifySMS verifySMS3;
        Expected expected2;
        AutoCloseable autoCloseable;
        VerySMSResponse verySMSResponse;
        Integer subCode;
        if (continuation instanceof C160301) {
            c160301 = (C160301) continuation;
            int i10 = c160301.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c160301.label = i10 - Integer.MIN_VALUE;
            } else {
                c160301 = new C160301(continuation);
            }
        } else {
            c160301 = new C160301(continuation);
        }
        C160301 c160302 = c160301;
        Object objPerform = c160302.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c160302.label;
        if (i11 == 0) {
            C8541r.m11034b(objPerform);
            BagService bagService$AMSUIKit_release = pageViewState.getBagService$AMSUIKit_release();
            pageViewState2 = pageViewState;
            c160302.L$0 = pageViewState2;
            str2 = str;
            c160302.L$1 = str2;
            verifySMS2 = verifySMS;
            c160302.L$2 = verifySMS2;
            factory2 = factory;
            c160302.L$3 = factory2;
            c160302.label = 1;
            objCreateBag$default = BagService.createBag$default(bagService$AMSUIKit_release, null, null, false, c160302, 7, null);
            if (objCreateBag$default != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            PageViewFinanceHandler.Factory factory4 = (PageViewFinanceHandler.Factory) c160302.L$3;
            PageViewContents.DisplayPage.VerifySMS verifySMS4 = (PageViewContents.DisplayPage.VerifySMS) c160302.L$2;
            String str3 = (String) c160302.L$1;
            PageViewState pageViewState4 = (PageViewState) c160302.L$0;
            C8541r.m11034b(objPerform);
            factory2 = factory4;
            verifySMS2 = verifySMS4;
            str2 = str3;
            objCreateBag$default = objPerform;
            pageViewState2 = pageViewState4;
        } else {
            if (i11 == 2) {
                bag = (Bag) c160302.L$3;
                factory3 = (PageViewFinanceHandler.Factory) c160302.L$2;
                PageViewContents.DisplayPage.VerifySMS verifySMS5 = (PageViewContents.DisplayPage.VerifySMS) c160302.L$1;
                pageViewState3 = (PageViewState) c160302.L$0;
                C8541r.m11034b(objPerform);
                verifySMS2 = verifySMS5;
                expected = (Expected) objPerform;
                if (expected instanceof Expected.Success) {
                    if (expected instanceof Expected.Failure) {
                        throw new C8537n();
                    }
                    throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, verifySMS2.getCarrierName(), ((Expected.Failure) expected).getException(), "verify sms encode task failed");
                }
                EncodeHTTPRequestTask.Result result = (EncodeHTTPRequestTask.Result) ((Expected.Success) expected).getValue();
                ExecuteHTTPRequestTask.Options.Companion companion = ExecuteHTTPRequestTask.Options.INSTANCE;
                ExecuteHTTPRequestTask.OptionsBuilder optionsBuilder = new ExecuteHTTPRequestTask.OptionsBuilder(bag, pageViewState3.getBundleInfo$AMSUIKit_release());
                optionsBuilder.withHandler(pageViewState3.getAmsKit$AMSUIKit_release(), factory3.make());
                ExecuteHTTPRequestTask.Options optionsBuild = optionsBuilder.build();
                ExecuteHTTPRequestTask executeHTTPRequestTask = ExecuteHTTPRequestTask.INSTANCE;
                AMSKit amsKit$AMSUIKit_release = pageViewState3.getAmsKit$AMSUIKit_release();
                c160302.L$0 = verifySMS2;
                c160302.L$1 = null;
                c160302.L$2 = null;
                c160302.L$3 = null;
                c160302.label = 3;
                objPerform = executeHTTPRequestTask.perform(amsKit$AMSUIKit_release, result, optionsBuild, c160302);
                if (objPerform != enumC18475a) {
                    verifySMS3 = verifySMS2;
                }
                return enumC18475a;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            verifySMS3 = (PageViewContents.DisplayPage.VerifySMS) c160302.L$0;
            C8541r.m11034b(objPerform);
        }
        expected2 = (Expected) objPerform;
        if (expected2 instanceof Expected.Success) {
            if (expected2 instanceof Expected.Failure) {
                throw new C8537n();
            }
            throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, verifySMS3.getCarrierName(), ((Expected.Failure) expected2).getException(), "verify sms execute task failed");
        }
        autoCloseable = (AutoCloseable) ((Expected.Success) expected2).getValue();
        try {
            try {
                String strM2978w = C1732w.m2978w(((HTTPResponse) autoCloseable).getBody());
                AbstractC18808c.a aVar = AbstractC18808c.f60459d;
                aVar.getClass();
                verySMSResponse = (VerySMSResponse) aVar.m25051b(VerySMSResponse.INSTANCE.serializer(), strM2978w);
                subCode = verySMSResponse.getSubCode();
                if (subCode != null && subCode.intValue() == 1) {
                    verifySMS3.getSessionId();
                    Unit unit = Unit.f64582a;
                    C3874b0.m5957b(autoCloseable, null);
                    return unit;
                }
                if (verySMSResponse.getErrorMessageKey() == null || verySMSResponse.getErrorMessage() != null) {
                    handleErrorMessageFromApi(verySMSResponse.getErrorMessageKey());
                    throw new C8531h();
                }
                if (verySMSResponse.getSubCode() == null || verySMSResponse.getSubCode().intValue() < 0) {
                    throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, null, null, "unknown error", 6, null);
                }
                handleSubCodeErrorFromApi(verySMSResponse.getSubCode().intValue(), verifySMS3.getCarrierName());
                throw new C8531h();
            } catch (C10097i e10) {
                throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, verifySMS3.getCarrierName(), e10, null, 8, null);
            } catch (IllegalArgumentException e11) {
                throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, verifySMS3.getCarrierName(), e11, null, 8, null);
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(autoCloseable, th2);
                throw th3;
            }
        }
        Expected expected3 = (Expected) objCreateBag$default;
        if (!(expected3 instanceof Expected.Success)) {
            if (!(expected3 instanceof Expected.Failure)) {
                throw new C8537n();
            }
            throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, verifySMS2.getCarrierName(), ((Expected.Failure) expected3).getException(), "failed to load bag");
        }
        bag = (Bag) ((Expected.Success) expected3).getValue();
        Expected<URL> expectedUrlForKey = bag.urlForKey(BagKeys.CHANNEL_VERIFY_SMS);
        if (!(expectedUrlForKey instanceof Expected.Success)) {
            if (!(expectedUrlForKey instanceof Expected.Failure)) {
                throw new C8537n();
            }
            throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, verifySMS2.getCarrierName(), ((Expected.Failure) expectedUrlForKey).getException(), "failed to get send-sms-code url");
        }
        URL url = (URL) ((Expected.Success) expectedUrlForKey).getValue();
        String deviceId = pageViewState2.getAmsKit$AMSUIKit_release().getDeviceInfo().getDeviceId();
        String externalForm = url.toExternalForm();
        C19981l.m26524f(externalForm, "toExternalForm(...)");
        Uri uriBuild = Uri.parse(externalForm).buildUpon().appendQueryParameter("guid", deviceId).build();
        EncodeHTTPRequestTask.Options.Companion companion2 = EncodeHTTPRequestTask.Options.INSTANCE;
        EncodeHTTPRequestTask.OptionsBuilder optionsBuilder2 = new EncodeHTTPRequestTask.OptionsBuilder(new URL(uriBuild.toString()), bag, pageViewState2.getBundleInfo$AMSUIKit_release());
        AbstractC18808c.a aVar2 = AbstractC18808c.f60459d;
        VerySMSRequest verySMSRequest = new VerySMSRequest(verifySMS2.getMsisdn(), verifySMS2.getProductCode(), str2, verifySMS2.getSessionId());
        aVar2.getClass();
        optionsBuilder2.withBody(aVar2.m25053d(VerySMSRequest.INSTANCE.serializer(), verySMSRequest), new EncodeHTTPRequestTask.Encoding.Raw(AppleHeaderName.ContentTypeApplicationJson));
        optionsBuilder2.setMethod(EncodeHTTPRequestTask.IHTTPMethod.Post);
        optionsBuilder2.setAccount(pageViewState2.getAccount$AMSUIKit_release());
        EncodeHTTPRequestTask.Options optionsBuild2 = optionsBuilder2.build();
        EncodeHTTPRequestTask encodeHTTPRequestTask = EncodeHTTPRequestTask.INSTANCE;
        AMSKit amsKit$AMSUIKit_release2 = pageViewState2.getAmsKit$AMSUIKit_release();
        c160302.L$0 = pageViewState2;
        c160302.L$1 = verifySMS2;
        c160302.L$2 = factory2;
        c160302.L$3 = bag;
        c160302.label = 2;
        Object objPerform2 = encodeHTTPRequestTask.perform(amsKit$AMSUIKit_release2, optionsBuild2, c160302);
        if (objPerform2 != enumC18475a) {
            pageViewState3 = pageViewState2;
            objPerform = objPerform2;
            factory3 = factory2;
            expected = (Expected) objPerform;
            if (expected instanceof Expected.Success) {
                if (expected instanceof Expected.Failure) {
                    throw new C8537n();
                }
                throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, verifySMS2.getCarrierName(), ((Expected.Failure) expected).getException(), "verify sms encode task failed");
            }
            EncodeHTTPRequestTask.Result result2 = (EncodeHTTPRequestTask.Result) ((Expected.Success) expected).getValue();
            ExecuteHTTPRequestTask.Options.Companion companion3 = ExecuteHTTPRequestTask.Options.INSTANCE;
            ExecuteHTTPRequestTask.OptionsBuilder optionsBuilder3 = new ExecuteHTTPRequestTask.OptionsBuilder(bag, pageViewState3.getBundleInfo$AMSUIKit_release());
            optionsBuilder3.withHandler(pageViewState3.getAmsKit$AMSUIKit_release(), factory3.make());
            ExecuteHTTPRequestTask.Options optionsBuild3 = optionsBuilder3.build();
            ExecuteHTTPRequestTask executeHTTPRequestTask2 = ExecuteHTTPRequestTask.INSTANCE;
            AMSKit amsKit$AMSUIKit_release3 = pageViewState3.getAmsKit$AMSUIKit_release();
            c160302.L$0 = verifySMS2;
            c160302.L$1 = null;
            c160302.L$2 = null;
            c160302.L$3 = null;
            c160302.label = 3;
            objPerform = executeHTTPRequestTask2.perform(amsKit$AMSUIKit_release3, result2, optionsBuild3, c160302);
            if (objPerform != enumC18475a) {
                verifySMS3 = verifySMS2;
                expected2 = (Expected) objPerform;
                if (expected2 instanceof Expected.Success) {
                    if (expected2 instanceof Expected.Failure) {
                        throw new C8537n();
                    }
                    throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, verifySMS3.getCarrierName(), ((Expected.Failure) expected2).getException(), "verify sms execute task failed");
                }
                autoCloseable = (AutoCloseable) ((Expected.Success) expected2).getValue();
                String strM2978w2 = C1732w.m2978w(((HTTPResponse) autoCloseable).getBody());
                AbstractC18808c.a aVar3 = AbstractC18808c.f60459d;
                aVar3.getClass();
                verySMSResponse = (VerySMSResponse) aVar3.m25051b(VerySMSResponse.INSTANCE.serializer(), strM2978w2);
                subCode = verySMSResponse.getSubCode();
                if (subCode != null) {
                    verifySMS3.getSessionId();
                    Unit unit2 = Unit.f64582a;
                    C3874b0.m5957b(autoCloseable, null);
                    return unit2;
                }
                if (verySMSResponse.getErrorMessageKey() == null) {
                }
                handleErrorMessageFromApi(verySMSResponse.getErrorMessageKey());
                throw new C8531h();
            }
        }
        return enumC18475a;
    }
}
