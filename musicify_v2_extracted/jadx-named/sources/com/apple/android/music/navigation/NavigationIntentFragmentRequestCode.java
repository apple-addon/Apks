package com.apple.android.music.navigation;

import ai.InterfaceC8527d;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment;
import com.apple.android.music.settings.fragment.C14796c;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "DIALOG_NOTIFICATIONS_UPSELL", "APPLE_REDEEM_CODE_DIALOG", "SETTINGS_DIAGNOSTICS", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public enum NavigationIntentFragmentRequestCode {
    DIALOG_NOTIFICATIONS_UPSELL,
    APPLE_REDEEM_CODE_DIALOG,
    SETTINGS_DIAGNOSTICS;

    private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: com.apple.android.music.navigation.NavigationIntentFragmentRequestCode$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {

        /* JADX INFO: renamed from: com.apple.android.music.navigation.NavigationIntentFragmentRequestCode$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f46804a;

            static {
                int[] iArr = new int[NavigationIntentFragmentRequestCode.values().length];
                try {
                    iArr[NavigationIntentFragmentRequestCode.DIALOG_NOTIFICATIONS_UPSELL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[NavigationIntentFragmentRequestCode.APPLE_REDEEM_CODE_DIALOG.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[NavigationIntentFragmentRequestCode.SETTINGS_DIAGNOSTICS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f46804a = iArr;
            }
        }
    }

    public static InterfaceC18961a<NavigationIntentFragmentRequestCode> getEntries() {
        return $ENTRIES;
    }

    public static final ComponentCallbacksC9028o getFragmentForRequestCode(NavigationIntentFragmentRequestCode navigationIntentFragmentRequestCode) {
        INSTANCE.getClass();
        int i10 = navigationIntentFragmentRequestCode == null ? -1 : Companion.a.f46804a[navigationIntentFragmentRequestCode.ordinal()];
        if (i10 == 1) {
            return new NotificationsUpsellFragment();
        }
        if (i10 == 2) {
            return new GiftCardRedeemDialog();
        }
        if (i10 == 3) {
            return new C14796c();
        }
        throw new RuntimeException("Unable to get a fragment for request code " + navigationIntentFragmentRequestCode);
    }
}
