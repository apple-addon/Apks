package com.apple.mediaservices.amsuikit.pageview.endpoints;

import ai.C8537n;
import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.applemediaservices.amsuikit.C15686R;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000e\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0014B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;", "errorCode", "", "carrierName", "", "e", "message", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V", "getLocalizedErrorMessage", "(Lz0/n;I)Ljava/lang/String;", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;", "getErrorCode", "()Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;", "Ljava/lang/String;", "getCarrierName", "()Ljava/lang/String;", "ErrorCode", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ChannelLinkError extends Exception {
    public static final int $stable = 8;
    private final String carrierName;
    private final ErrorCode errorCode;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0002\b\u0010j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;", "", "<init>", "(Ljava/lang/String;I)V", "GeneralError", "MaxAttemptExceed", "WrongOtp", "SendingTooFrequent", "SessionExpired", "VerificationFailed", "ContactApple", "getLocalizedErrorMessage", "", "context", "Landroid/content/Context;", "carrierName", "getLocalizedErrorMessage$AMSUIKit_release", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum ErrorCode {
        GeneralError,
        MaxAttemptExceed,
        WrongOtp,
        SendingTooFrequent,
        SessionExpired,
        VerificationFailed,
        ContactApple;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ErrorCode.values().length];
                try {
                    iArr[ErrorCode.GeneralError.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ErrorCode.MaxAttemptExceed.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ErrorCode.WrongOtp.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ErrorCode.SendingTooFrequent.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ErrorCode.SessionExpired.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ErrorCode.VerificationFailed.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[ErrorCode.ContactApple.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public static InterfaceC18961a<ErrorCode> getEntries() {
            return $ENTRIES;
        }

        public final String getLocalizedErrorMessage$AMSUIKit_release(Context context, String carrierName) {
            String string;
            String string2;
            C19981l.m26525g(context, "context");
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    String string3 = context.getString(C15686R.string.error_general_error);
                    C19981l.m26524f(string3, "getString(...)");
                    return string3;
                case 2:
                    String string4 = context.getString(C15686R.string.error_max_attempt_exceed);
                    C19981l.m26524f(string4, "getString(...)");
                    return string4;
                case 3:
                    String string5 = context.getString(C15686R.string.error_wrong_otp);
                    C19981l.m26524f(string5, "getString(...)");
                    return string5;
                case 4:
                    String string6 = context.getString(C15686R.string.error_sending_too_frequent);
                    C19981l.m26524f(string6, "getString(...)");
                    return string6;
                case 5:
                    String string7 = context.getString(C15686R.string.error_session_expired);
                    C19981l.m26524f(string7, "getString(...)");
                    return string7;
                case 6:
                    return (carrierName == null || (string = context.getString(C15686R.string.error_verification_failed, carrierName)) == null) ? GeneralError.getLocalizedErrorMessage$AMSUIKit_release(context, null) : string;
                case 7:
                    return (carrierName == null || (string2 = context.getString(C15686R.string.error_contact_apple, carrierName)) == null) ? GeneralError.getLocalizedErrorMessage$AMSUIKit_release(context, null) : string2;
                default:
                    throw new C8537n();
            }
        }
    }

    public /* synthetic */ ChannelLinkError(ErrorCode errorCode, String str, Throwable th2, String str2, int i10, C19976g c19976g) {
        this(errorCode, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : th2, (i10 & 8) != 0 ? errorCode.toString() : str2);
    }

    public final String getCarrierName() {
        return this.carrierName;
    }

    public final ErrorCode getErrorCode() {
        return this.errorCode;
    }

    public final String getLocalizedErrorMessage(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-938464187);
        String localizedErrorMessage$AMSUIKit_release = this.errorCode.getLocalizedErrorMessage$AMSUIKit_release((Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b), this.carrierName);
        interfaceC25604n.mo31804J();
        return localizedErrorMessage$AMSUIKit_release;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelLinkError(ErrorCode errorCode, String str, Throwable th2, String message) {
        super(message, th2);
        C19981l.m26525g(errorCode, "errorCode");
        C19981l.m26525g(message, "message");
        this.errorCode = errorCode;
        this.carrierName = str;
    }
}
